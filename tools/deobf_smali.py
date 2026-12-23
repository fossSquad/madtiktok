#!/usr/bin/env python3
"""Deobfuscate the MadTikTok Xposed module at the smali level.

Handles both obfuscation engines shipped by Lazy Group:
- BlackVelvet (1.1-3.5): bv$ve$dec$1, bv$mix$L1$*, bv$br$1$*, bv$seed$L1$*
- BlackWell  (3.7-5.0): per-class <prefix>d<hex>_1 decryptors, m1_ identity
  mixers, b1_ bridge wrappers, s1_ seed constants, BW$D1/D2/TR throw decoys

Passes: string decryptor interpreter (UTF-16 Java semantics), CFG dataflow
constant folding, opaque if/switch pruning, dead code/try/payload removal,
bridge wrapper inlining (range-aware), merge-point decrypt hoisting using a
liveness-safe temporary register, synthetic/seed/mix junk removal.
"""
import re, sys, pathlib, json, collections

MASK = 0xFFFFFFFF
def u32(x): return x & MASK
def s32(x):
    x &= MASK
    return x - 0x100000000 if x >= 0x80000000 else x
def rotl(x, n):
    x &= MASK; n &= 31
    return ((x << n) | (x >> ((32 - n) & 31))) & MASK if n else x
def rotr(x, n):
    x &= MASK; n &= 31
    return ((x >> n) | (x << ((32 - n) & 31))) & MASK if n else x

def parse_lit(s):
    s = s.strip()
    neg = s.startswith('-')
    if neg: s = s[1:]
    if s.startswith(('0x','0X')):
        v = int(s, 16)
    elif s.startswith('0b'):
        v = int(s, 2)
    else:
        try: v = int(s, 0)
        except ValueError: v = int(s)
    if neg: v = -v
    return v & MASK

def fmt_lit(v):
    v &= MASK
    sv = s32(v)
    if sv < 0:
        return '-0x%x' % (-sv)
    return '0x%x' % sv

def decode_smali_string(raw):
    out = []
    i = 0; n = len(raw)
    while i < n:
        c = raw[i]
        if c != '\\':
            out.append(c); i += 1; continue
        i += 1
        if i >= n: break
        e = raw[i]; i += 1
        if e == 'u':
            hx = raw[i:i+4]
            if len(hx) < 4: raise ValueError('bad \\u escape: '+raw)
            out.append(chr(int(hx, 16))); i += 4
        elif e == 'n': out.append('\n')
        elif e == 'r': out.append('\r')
        elif e == 't': out.append('\t')
        elif e == 'b': out.append('\b')
        elif e == 'f': out.append('\f')
        elif e in ('"', "'", '\\'): out.append(e)
        elif e.isdigit():
            # octal up to 3 digits (Java)
            oct_s = e
            while i < n and len(oct_s) < 3 and raw[i] in '01234567':
                oct_s += raw[i]; i += 1
            out.append(chr(int(oct_s, 8)))
        else:
            out.append(e)
    return ''.join(out)

def escape_smali_string(s):
    out = []
    i = 0
    for ch in s:
        o = ord(ch)
        if ch == '"': out.append('\\"')
        elif ch == '\\': out.append('\\\\')
        elif ch == '\n': out.append('\\n')
        elif ch == '\r': out.append('\\r')
        elif ch == '\t': out.append('\\t')
        elif 0x20 <= o <= 0x7e: out.append(ch)
        elif o <= 0xFFFF: out.append('\\u%04x' % o)
        else:
            o -= 0x10000
            out.append('\\u%04x\\u%04x' % (0xD800 + (o >> 10), 0xDC00 + (o & 0x3FF)))
    return ''.join(out)

def str_to_units(s):
    b = s.encode('utf-16-le', 'surrogatepass')
    return [b[i] | (b[i+1] << 8) for i in range(0, len(b), 2)]

def units_to_str(units):
    b = bytearray()
    for u in units:
        u &= 0xffff
        b.append(u & 0xff); b.append((u >> 8) & 0xff)
    return bytes(b).decode('utf-16-le', 'surrogatepass')

def strip_comment(line):
    inq = False; esc = False
    for i, c in enumerate(line):
        if inq:
            if esc: esc = False
            elif c == '\\': esc = True
            elif c == '"': inq = False
        else:
            if c == '"': inq = True
            elif c == '#': return line[:i]
    return line

# ---------------- instruction parsing helpers ----------------
INVOKE_RE = re.compile(r'^(invoke-\S+)\s+\{([^}]*)\},\s*(\S+)$')
CSTR_RE = re.compile(r'^(const-string(?:/jumbo)?)\s+([vp]\d+),\s*"((?:[^"\\]|\\.)*)"$')
CONST_RE = re.compile(r'^(const(?:/4|/16|/high16)?)\s+([vp]\d+),\s*(\S+)')
MOVE_RE = re.compile(r'^move(?:-object|-wide)?(?:/\w+)?\s+([vp]\d+),\s*([vp]\d+)$')
IF_REG_RE = re.compile(r'^(if-\w+)\s+([vp]\d+),\s*([vp]\d+),\s*(:\w+)$')
IF_Z_RE = re.compile(r'^(if-\w+z)\s+([vp]\d+),\s*(:\w+)$')
GOTO_RE = re.compile(r'^goto(?:/\w+)?\s+(:\w+)$')
SWITCH_RE = re.compile(r'^(packed-switch|sparse-switch)\s+([vp]\d+),\s*(:\w+)$')

def parse_reg_list(s):
    s = s.strip()
    if '..' in s:
        a, b = [x.strip() for x in s.split('..')]
        def regnum(r): return (r[0], int(r[1:]))
        ta, na = regnum(a); tb, nb = regnum(b)
        if ta != tb or nb < na:
            # cross v/p boundary: expand numbers across v space heuristically
            if ta == 'v' and tb == 'p':
                # unknown split; shouldn't happen for /range? handle v up to p start unknown
                raise ValueError('bad range '+s)
            raise ValueError('bad range '+s)
        if ta == 'p':
            # p registers ordered ascending
            return ['p%d' % k for k in range(na, nb+1)]
        return ['v%d' % k for k in range(na, nb+1)]
    if not s: return []
    return [x.strip() for x in s.split(',')]

def parse_invoke(text):
    m = INVOKE_RE.match(text)
    if not m: return None
    op, rl, target = m.group(1), m.group(2), m.group(3)
    try: regs = parse_reg_list(rl)
    except ValueError: regs = None
    return op, regs, target

def parse_method_sig(sig_line):
    # .method [modifiers] name(params)ret
    s = sig_line
    s = re.sub(r'^\s*\.method\s+', '', s)
    toks = s.rsplit(None, 1)
    if len(toks) == 2:
        mods, msig = toks[0], toks[1]
    else:
        mods, msig = '', toks[0]
    name = msig.split('(',1)[0]
    rest = msig[len(name):]
    return mods, name, rest

def parse_methods_from_text(text):
    # returns list of (start,end, fulltext)
    res = []
    pos = 0
    lines = text.splitlines(keepends=True)
    offsets = []
    off = 0
    for l in lines:
        offsets.append(off); off += len(l)
    i = 0
    n = len(lines)
    while i < n:
        if lines[i].lstrip().startswith('.method '):
            start = offsets[i]
            j = i
            while j < n and not lines[j].strip() == '.end method':
                j += 1
            end = offsets[j] + len(lines[j]) if j < n else len(text)
            res.append((start, end, text[start:end]))
            i = j + 1
        else:
            i += 1
    return res

class Payload:
    def __init__(self, kind, label):
        self.kind = kind  # packed, sparse, array
        self.label = label
        self.low = 0
        self.targets = []  # packed target labels in order
        self.sparse = {}   # key(int signed value)->label
        self.array_lines = []
        self.raw_lines = []
    def target_for(self, key):
        key_u = key & MASK
        if self.kind == 'packed':
            # keys are signed ints; low is smali literal? low in .packed-switch 0x1 (signed maybe)
            idx = key_u - (self.low & MASK)
            # use signed arithmetic difference
            diff = s32(key_u) - s32(self.low & MASK)
            if 0 <= diff < len(self.targets):
                return self.targets[diff]
        elif self.kind == 'sparse':
            return self.sparse.get(s32(key_u))
        return None

class Method:
    _id = 0
    def __init__(self, raw):
        Method._id += 1
        self.id = Method._id
        self.raw = raw
        self.changed = False
        self.parse(raw)

    def parse(self, raw):
        lines = raw.splitlines()
        # remove end line
        if lines and lines[-1].strip() == '.end method':
            lines = lines[:-1]
        # first line .method
        self.header_line = lines[0]
        self.mods, self.name, self.msig = parse_method_sig(self.header_line)
        self.meta = []
        self.instrs = []
        self.labels = {}  # name -> pos in instrs
        self.try_catches = []  # (type or None, start_lbl, end_lbl, handler_lbl)
        self.payloads = collections.OrderedDict()  # label -> Payload
        self.registers = None
        self.ok = True
        i = 1
        n = len(lines)
        in_meta = True
        while i < n:
            line = lines[i]
            s = strip_comment(line).strip()
            if not s:
                i += 1; continue
            if s.startswith('.registers') or s.startswith('.locals'):
                try: self.registers = int(s.split()[1])
                except Exception: pass
                self.meta.append(s)
                i += 1; continue
            if s.startswith('.param') or s.startswith('.annotation') or s.startswith('.end annotation'):
                # keep annotation block lines (may span)
                if s.startswith('.annotation'):
                    while i < n:
                        self.meta.append(lines[i].strip())
                        if lines[i].strip().startswith('.end annotation'):
                            break
                        i += 1
                    i += 1
                else:
                    self.meta.append(s); i += 1
                continue
            if s.startswith(('.line', '.local', '.end local', '.restart', '.prologue', '.epilogue')):
                i += 1; continue
            if s.startswith('.catch'):
                m = re.match(r'^\.catch(?:all)?\s+(?:(L[^;]+;)\s+)?\{:(\w+)\s*\.\.\s*:(\w+)\}\s*:(\w+)$', s)
                if m:
                    self.try_catches.append((m.group(1), m.group(2), m.group(3), m.group(4)))
                else:
                    # maybe catchall
                    m2 = re.match(r'^\.catchall\s+\{:(\w+)\s*\.\.\s*:(\w+)\}\s*:(\w+)$', s)
                    if m2:
                        self.try_catches.append((None, m2.group(1), m2.group(2), m2.group(3)))
                    else:
                        print('WARN bad catch:', s)
                i += 1; continue
            if s.startswith(':') and len(s) > 1 and not any(ch.isspace() for ch in s):
                lbl = s[1:]
                # payload?
                j = i + 1
                while j < n and not strip_comment(lines[j]).strip():
                    j += 1
                nxt = strip_comment(lines[j]).strip() if j < n else ''
                if nxt.startswith('.packed-switch') or nxt.startswith('.sparse-switch') or nxt.startswith('.array-data'):
                    kind = 'packed' if nxt.startswith('.packed-switch') else ('sparse' if nxt.startswith('.sparse-switch') else 'array')
                    pl = Payload(kind, lbl)
                    pl.raw_lines.append(lines[j].rstrip())
                    k = j + 1
                    if kind == 'packed':
                        parts = nxt.split()
                        pl.low = parse_lit(parts[1]) if len(parts) > 1 else 0
                        while k < n and not lines[k].strip().startswith('.end packed-switch'):
                            pl.raw_lines.append(lines[k].rstrip())
                            ls = strip_comment(lines[k]).strip()
                            if ls.startswith(':'): pl.targets.append(ls)
                            k += 1
                        if k < n:
                            pl.raw_lines.append(lines[k].rstrip()); k += 1
                    elif kind == 'sparse':
                        while k < n and not lines[k].strip().startswith('.end sparse-switch'):
                            pl.raw_lines.append(lines[k].rstrip())
                            ls = strip_comment(lines[k]).strip()
                            if '->' in ls:
                                a,b = ls.split('->',1)
                                try: key = s32(parse_lit(a.strip()))
                                except Exception: key = None
                                if key is not None: pl.sparse[key] = b.strip()
                            k += 1
                        if k < n:
                            pl.raw_lines.append(lines[k].rstrip()); k += 1
                    else:
                        while k < n and not lines[k].strip().startswith('.end array-data'):
                            pl.array_lines.append(lines[k].rstrip()); k += 1
                        if k < n:
                            pl.array_lines.append(lines[k].rstrip()); k += 1
                    self.payloads[lbl] = pl
                    i = k
                    continue
                else:
                    # code label
                    self.labels.setdefault(lbl, len(self.instrs))
                    i += 1; continue
            # instruction
            self.instrs.append(s)
            i += 1
        # validate labels / catches? leave

    def emit(self, extra_labels=()):
        lines = [self.header_line]
        for m in self.meta:
            lines.append('    ' + m.strip())
        # labels by position
        labels_by_pos = collections.defaultdict(list)
        label_names = set(extra_labels)
        # labels referenced in instructions / try
        for ins in self.instrs:
            for m in re.finditer(r':(\w+)', ins):
                label_names.add(m.group(1))
        for tc in self.try_catches:
            label_names.update([tc[1], tc[2], tc[3]])
        for lbl, pos in self.labels.items():
            labels_by_pos[pos].append(lbl)
        for idx, ins in enumerate(self.instrs):
            for lbl in labels_by_pos.get(idx, ()): 
                lines.append('')
                lines.append('    :' + lbl)
            lines.append('    ' + ins)
        for lbl in labels_by_pos.get(len(self.instrs), ()):
            lines.append('')
            lines.append('    :' + lbl)
        # try/catch
        for typ, st, en, h in self.try_catches:
            lines.append('')
            if typ is None:
                lines.append('    .catchall {: %s .. :%s} :%s' % (st, en, h) if False else '    .catchall {:%s .. :%s} :%s' % (st, en, h))
            else:
                lines.append('    .catch %s {:%s .. :%s} :%s' % (typ, st, en, h))
        # payloads referenced by kept instructions
        refs = set()
        for ins in self.instrs:
            for m in re.finditer(r':(\w+)', ins):
                refs.add(m.group(1))
        for lbl, pl in self.payloads.items():
            if lbl in refs:
                lines.append('')
                lines.append('    :' + lbl)
                for rl in pl.raw_lines:
                    lines.append('    ' + rl.strip() if not rl.startswith('    ') else rl)
                if pl.kind == 'array':
                    for al in pl.array_lines:
                        lines.append(al if al.startswith('    ') else '    '+al)
        lines.append('.end method')
        return '\n'.join(lines) + '\n'

# compiled decryptor
class Decryptor:
    def __init__(self, cls, name, msig, body_method):
        self.cls = cls; self.name = name; self.msig = msig
        self.m = body_method
        self.cache = {}
        # build label -> pc
        self.lbl = body_method.labels
        self.total = body_method.registers if body_method.registers is not None else 0
        self.params_words = 6
        self.ops = body_method.instrs

    def run(self, cipher_units, args5):
        key = (tuple(cipher_units),) + tuple(args5)
        if key in self.cache: return self.cache[key]
        total = self.total + 1  # params p0.. included in .registers? in smali .registers counts all including params
        total = self.total
        regs = [0] * total
        pbase = total - self.params_words
        regs[pbase] = list(cipher_units)
        for k, v in enumerate(args5):
            regs[pbase + 1 + k] = u32(v)
        def ri(r):
            if r[0] == 'v': return int(r[1:])
            return pbase + int(r[1:])
        pc = 0; pending = None; steps = 0
        ops = self.ops
        while pc < len(ops):
            steps += 1
            if steps > 100000: raise RuntimeError('decrypt loop')
            ins = ops[pc]; pc += 1
            op = ins.split()[0]
            if op.startswith('const-string') or op.startswith('const'):
                m = CONST_RE.match(ins)
                if m:
                    regs[ri(m.group(2))] = parse_lit(m.group(3)); continue
                m = CSTR_RE.match(ins)
                if m:
                    regs[ri(m.group(2))] = list(str_to_units(decode_smali_string(m.group(3)))); continue
                raise RuntimeError('bad const '+ins)
            if op.startswith('const-string'):
                raise RuntimeError('bad conststr '+ins)
            if op.startswith('new-instance'):
                parts = [x.strip() for x in ins[len(op):].split(',',1)]
                regs[ri(parts[0])] = ('new', parts[1]); continue
            if op.startswith('invoke-'):
                pinfo = parse_invoke(ins)
                if not pinfo: raise RuntimeError('bad invoke '+ins)
                iop, rl, target = pinfo
                if iop in ('invoke-static',):
                    if target == 'Ljava/lang/Integer;->rotateLeft(II)I':
                        pending = rotl(regs[ri(rl[0])], regs[ri(rl[1])])
                    elif target == 'Ljava/lang/Integer;->rotateRight(II)I':
                        pending = rotr(regs[ri(rl[0])], regs[ri(rl[1])])
                    else: raise RuntimeError('decryptor unknown static invoke '+target)
                elif target == 'Ljava/lang/String;->toCharArray()[C':
                    v = regs[ri(rl[0])]
                    pending = list(v) if isinstance(v, list) else list(str_to_units(v))
                elif target == 'Ljava/lang/String;-><init>([C)V':
                    arr = regs[ri(rl[1])]
                    regs[ri(rl[0])] = list(arr)
                else:
                    raise RuntimeError('decryptor unknown invoke '+ins)
                continue
            if op.startswith('move-result'):
                dest = ins.split(None,1)[1].strip()
                if pending is None: raise RuntimeError('no pending '+ins)
                regs[ri(dest)] = pending; pending = None; continue
            if op.startswith('move'):
                m = MOVE_RE.match(ins)
                if not m: raise RuntimeError('bad move '+ins)
                regs[ri(m.group(1))] = regs[ri(m.group(2))]; continue
            if op.startswith('array-length'):
                parts = [x.strip() for x in ins[len(op):].split(',')]
                regs[ri(parts[0])] = len(regs[ri(parts[1])]); continue
            if op.startswith('aget-char'):
                parts = [x.strip() for x in ins[len(op):].split(',')]
                arr = regs[ri(parts[1])]; idx = s32(regs[ri(parts[2])])
                regs[ri(parts[0])] = arr[idx] & 0xffff; continue
            if op.startswith('aput-char'):
                parts = [x.strip() for x in ins[len(op):].split(',')]
                arr = regs[ri(parts[1])]; idx = s32(regs[ri(parts[2])])
                arr[idx] = regs[ri(parts[0])] & 0xffff; continue
            if op.startswith('if-'):
                m = IF_REG_RE.match(ins)
                if m:
                    cond, a, b, lbl = m.group(1), ri(m.group(2)), ri(m.group(3)), m.group(4)[1:]
                    av, bv = regs[a], regs[b]
                    take = eval_if(cond, av, bv)
                    if take: pc = self.lbl[lbl]
                    continue
                m = IF_Z_RE.match(ins)
                if m:
                    cond, a, lbl = m.group(1), ri(m.group(2)), m.group(3)[1:]
                    av = regs[a]
                    take = eval_ifz(cond, av)
                    if take: pc = self.lbl[lbl]
                    continue
                raise RuntimeError('bad if '+ins)
            if op.startswith('goto'):
                lbl = ins.split()[-1][1:]
                pc = self.lbl[lbl]; continue
            if op.startswith('return'):
                if op == 'return-object':
                    return regs[ri(ins.split()[1].strip())]
                return None
            # arithmetic
            if op in ('int-to-char',):
                dest, src = [x.strip() for x in ins[len(op):].split(',')]
                regs[ri(dest)] = regs[ri(src)] & 0xffff; continue
            if op.startswith('xor-int/2addr') or op.startswith('add-int/2addr') or op.startswith('mul-int/2addr'):
                base = op.split('/')[0]
                dest, src = [x.strip() for x in ins[len(op):].split(',')]
                di, si = ri(dest), ri(src)
                regs[di] = binop(base, regs[di], regs[si]); continue
            if op.startswith('and-int/lit8') or op.startswith('add-int/lit8') or op.startswith('mul-int/lit8') or op.startswith('ushr-int/lit8') or op.startswith('xor-int/lit8') or op.startswith('shl-int/lit8'):
                base = op.split('/')[0]
                parts = [x.strip() for x in ins[len(op):].split(',')]
                dest, src, lit = parts[0], parts[1], parse_lit(parts[2])
                regs[ri(dest)] = binop(base, regs[ri(src)], lit); continue
            # 3-reg xor-int etc
            in_ops = ('xor-int','add-int','sub-int','mul-int','and-int','or-int','rem-int','div-int','shl-int','shr-int','ushr-int')
            if op in in_ops:
                parts = [x.strip() for x in ins[len(op):].split(',')]
                dest, a, b = parts
                regs[ri(dest)] = binop(op, regs[ri(a)], regs[ri(b)]); continue
            if op.startswith('and-int/2addr') or op.startswith('sub-int/2addr') or op.startswith('xor-int/2addr') or op.startswith('or-int/2addr'):
                base = op.split('/')[0]
                dest, src = [x.strip() for x in ins[len(op):].split(',')]
                regs[ri(dest)] = binop(base, regs[ri(dest)], regs[ri(src)]); continue
            raise RuntimeError('decryptor unknown opcode: '+ins)
        raise RuntimeError('decryptor fell off end')
        # unreachable

def eval_if(cond, a, b):
    # integer comparisons signed/equality
    if cond in ('if-eq','if-ne'):
        res = (a == b)
        return res if cond == 'if-eq' else not res
    if isinstance(a, int) and isinstance(b, int):
        av, bv = s32(a), s32(b)
    else:
        av, bv = a, b
    if cond == 'if-lt': return av < bv
    if cond == 'if-ge': return av >= bv
    if cond == 'if-gt': return av > bv
    if cond == 'if-le': return av <= bv
    raise RuntimeError('cond '+cond)
def eval_ifz(cond, a):
    if isinstance(a, tuple) or isinstance(a, list): return False
    # object zero check: placeholder/new object not null; our values lists non-null
    if cond in ('if-eqz','if-nez'):
        res = (a == 0)
        return res if cond == 'if-eqz' else not res
    av = s32(a)
    if cond == 'if-ltz': return av < 0
    if cond == 'if-gez': return av >= 0
    if cond == 'if-gtz': return av > 0
    if cond == 'if-lez': return av <= 0
    raise RuntimeError('ifz '+cond)

def binop(op, a, b):
    if op in ('xor-int',): return u32(a) ^ u32(b)
    if op in ('and-int',): return u32(a) & u32(b)
    if op in ('or-int',): return u32(a) | u32(b)
    if op in ('add-int',): return u32(a + b)
    if op in ('sub-int',): return u32(a - b)
    if op in ('mul-int',): return u32(a * b)
    if op in ('rem-int',):
        bb = s32(b)
        if bb == 0: raise ZeroDivisionError
        # Java trunc toward zero
        q = abs(s32(a)) // abs(bb)
        if (s32(a) < 0) ^ (bb < 0): q = -q
        return u32(s32(a) - q * bb)
    if op in ('div-int',):
        bb = s32(b)
        if bb == 0: raise ZeroDivisionError
        q = abs(s32(a)) // abs(bb)
        if (s32(a) < 0) ^ (bb < 0): q = -q
        return u32(q)
    if op in ('shl-int',): return u32(u32(a) << (b & 31))
    if op in ('shr-int',): return u32(s32(a) >> (b & 31))
    if op in ('ushr-int',): return u32(u32(a) >> (b & 31))
    raise RuntimeError('binop '+op)


def may_throw(op):
    return (op.startswith(('invoke-','new-instance','new-array','filled-new-array','aget','aput','iget','iput','sget','sput','monitor-','check-cast','throw'))
            or op.startswith(('div-int','rem-int','div-long','rem-long','array-length','fill-array-data')))

# ---------------- dataflow optimizer ----------------
# value types: int (u32), str for string constants
def xfer_state(ins, st):
    """return new state dict or same"""
    op = ins.split()[0]
    m = CONST_RE.match(ins)
    if m and not ins.startswith('const-string'):
        ns = dict(st); ns.pop('__pending__', None); ns[m.group(2)] = parse_lit(m.group(3)); return ns
    m = CSTR_RE.match(ins)
    if m:
        ns = dict(st); ns.pop('__pending__', None); ns[m.group(2)] = decode_smali_string(m.group(3)); return ns
    m = MOVE_RE.match(ins)
    if m:
        ns = dict(st); ns.pop('__pending__', None)
        src = m.group(2)
        if src in st: ns[m.group(1)] = st[src]
        else: ns.pop(m.group(1), None)
        return ns
    if op.startswith('move-result'):
        dest = ins.split(None,1)[1].strip()
        ns = dict(st)
        p = st.get('__pending__', None)
        if p is not None: ns[dest] = p; ns.pop('__pending__', None)
        else: ns.pop(dest, None)
        return ns
    if op.startswith('invoke-'):
        pinfo = parse_invoke(ins)
        if not pinfo:
            return {}
        iop, regs, target = pinfo
        if iop in ('invoke-static','invoke-static/range') and target == 'Ljava/lang/Integer;->rotateLeft(II)I':
            if regs and regs[0] in st and regs[1] in st and isinstance(st[regs[0]], int) and isinstance(st[regs[1]], int):
                ns = dict(st); ns['__pending__'] = rotl(st[regs[0]], st[regs[1]]); return ns
        if iop in ('invoke-static','invoke-static/range') and target == 'Ljava/lang/Integer;->rotateRight(II)I':
            if regs and regs[0] in st and regs[1] in st and isinstance(st[regs[0]], int) and isinstance(st[regs[1]], int):
                ns = dict(st); ns['__pending__'] = rotr(st[regs[0]], st[regs[1]]); return ns
        # other invoke invalidates pending
        if '__pending__' in st:
            ns = dict(st); ns.pop('__pending__', None); return ns
        return st
    # arithmetic
    if op in ARITH_BASE:
        parts = [x.strip() for x in ins[len(op):].split(',')]
        ns = dict(st); ns.pop('__pending__', None)
        dest = parts[0]
        if len(parts) == 3:
            a, b = parts[1], parts[2]
            if a in st and isinstance(st[a], int):
                bv = parse_lit(b) if not b.startswith(('v','p')) else (st.get(b) if isinstance(st.get(b), int) else None)
                if bv is not None:
                    try:
                        ns[dest] = binop(op, st[a], bv)
                        return ns
                    except Exception:
                        pass
        elif len(parts) == 2:
            src = parts[1]
            if op == 'int-to-char':
                if src in st and isinstance(st[src], int):
                    ns[dest] = st[src] & 0xffff; return ns
            if src in st and isinstance(st[src], int):
                # move-like? none
                pass
        ns.pop(dest, None)
        return ns
    if op.endswith('/2addr'):
        base = op.split('/')[0]
        parts = [x.strip() for x in ins[len(op):].split(',')]
        dest, src = parts[0], parts[1]
        ns = dict(st); ns.pop('__pending__', None)
        if dest in st and src in st and isinstance(st[dest], int) and isinstance(st[src], int):
            try:
                ns[dest] = binop(base, st[dest], st[src]); return ns
            except Exception: pass
        ns.pop(dest, None); return ns
    if op.endswith('/lit8') or op.endswith('/lit16'):
        base = op.split('/')[0]
        parts = [x.strip() for x in ins[len(op):].split(',')]
        dest, src, lit = parts[0], parts[1], parse_lit(parts[2])
        ns = dict(st); ns.pop('__pending__', None)
        if src in st and isinstance(st[src], int):
            try:
                ns[dest] = binop(base, st[src], lit); return ns
            except Exception: pass
        ns.pop(dest, None); return ns
    # default: invalidate dest if instruction writes register
    if op in NO_DEST_OPS or op.startswith(('if-','goto','return','throw','invoke-','iput','sput','monitor-','nop','packed-switch','sparse-switch','check-cast','fill-array-data')):
        if '__pending__' in st:
            ns = dict(st); ns.pop('__pending__', None); return ns
        return st
    # wrote first reg?
    parts = ins[len(op):].strip().split(',')
    first = parts[0].strip() if parts else ''
    if re.match(r'^[vp]\d+$', first):
        ns = dict(st); ns.pop('__pending__', None)
        ns.pop(first, None)
        if '-wide' in op or op.startswith('const-wide') or op.startswith(('long-to','double-to','float-to-int')) or op.endswith('-long'):
            # clear next reg
            if first[0] in 'vp':
                try:
                    num = int(first[1:]) + 1
                    ns.pop(first[0] + str(num), None)
                except Exception: pass
        return ns
    if '__pending__' in st:
        ns = dict(st); ns.pop('__pending__', None); return ns
    return st

ARITH_BASE = {'add-int','sub-int','mul-int','div-int','rem-int','and-int','or-int','xor-int','shl-int','shr-int','ushr-int','int-to-char'}
NO_DEST_OPS = set()

class Optimizer:
    def __init__(self):
        self.decryptors = {}  # (cls, name) -> Decryptor
        self.wrappers = {}    # (cls, name) -> dict(target_op,target_ref, mods, msig)
        self.class_of = {}    # path -> cls desc
        self.files = {}
        self.stats = collections.Counter()

    def scan(self, root):
        root = pathlib.Path(root)
        raw_files = {}
        cls_methods = []  # (path, cls, method raw)
        for p in sorted(root.rglob('*.smali')):
            if '/ai/onnxruntime/' in str(p): continue
            t = p.read_text(encoding='utf-8', errors='ignore')
            raw_files[p] = t
            m = re.search(r'^\.class\s+.*?(L[^;\s]+;)', t, re.M)
            cls = m.group(1) if m else ''
            self.class_of[p] = cls
            for a,b,raw in parse_methods_from_text(t):
                mods, name, msig = parse_method_sig(raw.splitlines()[0])
                if 'static' in mods and msig == '(Ljava/lang/String;IIIII)Ljava/lang/String;':
                    if 'synthetic' in mods:
                        bodym = Method(raw)
                        if bodym.ok:
                            try:
                                self.decryptors[(cls, name)] = Decryptor(cls, name, msig, bodym)
                            except Exception as e:
                                print('WARN decryptor parse', p, name, e)
                elif 'synthetic' in mods and ('sparse-switch' in raw or 'packed-switch' in raw) and ('$D1:' in raw or '$D2:' in raw):
                    # wrapper
                    target = self.parse_wrapper(cls, name, msig, raw)
                    if target:
                        self.wrappers[(cls, name)] = target

    def parse_wrapper(self, cls, name, msig, raw):
        # find invoke-static lines that are not constructor of IllegalStateException
        invs = []
        for line in raw.splitlines():
            s = strip_comment(line).strip()
            if s.startswith('invoke-') and 'IllegalStateException' not in s:
                invs.append(s)
        if len(invs) != 1:
            print('WARN wrapper invokes!=1', cls, name, invs[:3]); return None
        pinfo = parse_invoke(invs[0])
        if not pinfo: return None
        iop, regs, target = pinfo
        # check wrapper msig ends with I and target sig removes last I
        # params: parse wrapper param count via descriptor? quick parse
        return {'target_op': iop, 'target_ref': target, 'invoke_line': invs[0]}

    def rewrite_references(self, root):
        # handled inside method optimize; we'll know if method has markers
        pass

    def is_skip_method(self, cls, mods, name, raw):
        if 'synthetic' not in mods: return False
        if 'static' in mods and '(Ljava/lang/String;IIIII)Ljava/lang/String;' in raw.splitlines()[0]:
            return True
        if (cls, name) in self.wrappers:
            return True
        if self.is_mix_name(name):
            return True
        return False

    @staticmethod
    def is_mix_name(name):
        return ('$mix$' in name) or bool(re.search(r'm1_[0-9a-f]+$', name))

    def process(self, root):
        root = pathlib.Path(root)
        self.scan(root)
        print('decryptors:', len(self.decryptors), 'wrappers:', len(self.wrappers))
        # process files
        total_methods = 0; optimized_methods = 0
        # We'll scan files from root again keeping raw text
        for p in sorted(root.rglob('*.smali')):
            if '/ai/onnxruntime/' in str(p): continue
            t = p.read_text(encoding='utf-8', errors='ignore')
            cls = self.class_of[p]
            # process methods from end to start to splice text
            pieces = []
            last = 0
            file_changed = False
            for a,b,raw in parse_methods_from_text(t):
                first = raw.splitlines()[0]
                mods, name, msig = parse_method_sig(first)
                if self.is_skip_method(cls, mods, name, raw):
                    pieces.append(t[last:a]); last = b
                    file_changed = True
                    self.stats['removed_synth_methods'] += 1
                    continue
                # quick check if method needs optimization / call rewrite
                needs = False
                if 'Integer;->rotate' in raw or '(Ljava/lang/String;IIIII)Ljava/lang/String;' in raw:
                    needs = True
                elif any(('->'+mname+'(') in raw for (c,mname) in self.wrappers if c==cls):
                    needs = True
                # decryptor descriptors in other classes? decryptors defined in same class but calls maybe same class only? We check any decrypt invoke via signature
                if not needs and (';->' in raw and '(Ljava/lang/String;IIIII)Ljava/lang/String;' in raw):
                    needs = True
                if needs:
                    total_methods += 1
                    m = Method(raw)
                    try:
                        changed = self.optimize_method(m, cls)
                    except Exception as e:
                        print('ERROR optimizing', p.name, name, e)
                        raise
                    if changed:
                        optimized_methods += 1
                        pieces.append(t[last:a]); pieces.append(m.emit()); last = b
                        file_changed = True
            pieces.append(t[last:])
            nt = ''.join(pieces)
            # remove junk fields left unreferenced
            nt2 = self.remove_junk_fields(nt)
            if nt2 != nt:
                nt = nt2; file_changed = True
            if file_changed:
                p.write_text(nt, encoding='utf-8')
        print('methods needing opt:', total_methods, 'changed:', optimized_methods, 'stats:', dict(self.stats))
        print('stats2', dict(self.stats))

    def remove_junk_fields(self, text):
        lines = text.splitlines(keepends=True)
        out = []; removed = 0
        # find all field declarations matching junk
        fld_re = re.compile(r'^\s*\.field\s+.*?\s+([A-Za-z0-9_$]+):', re.M)
        # only remove if name occurs once in file
        for l in lines:
            m = fld_re.match(l)
            if m:
                name = m.group(1)
                if name in ('BW$SECURED$MARK','THIS_IS_GOVERNMENT_CODE','BV$SECURED$MARK') or 'seed$' in name or re.search(r's1_[0-9a-f]+$', name) or 'seed$L1$' in name:
                    # count occurrences in text
                    if text.count(name) == 1:
                        removed += 1; continue
            out.append(l)
        self.stats['removed_junk_fields'] += removed
        return ''.join(out)

    @staticmethod
    def param_words(msig):
        if not msig.startswith('('): return 0
        desc = msig[1:msig.index(')')]
        i = 0; w = 0
        while i < len(desc):
            c = desc[i]
            if c == '[':
                i += 1
                while i < len(desc) and desc[i] == '[': i += 1
                if i < len(desc) and desc[i] == 'L':
                    j = desc.index(';', i); i = j + 1
                else:
                    i += 1
                w += 1
            elif c == 'L':
                j = desc.index(';', i); i = j + 1; w += 1
            elif c in ('J','D'):
                i += 1; w += 2
            else:
                i += 1; w += 1
        return w

    def method_param_words(self, m):
        return self.param_words(m.msig) + (0 if 'static' in m.mods.split() else 1)

    def ensure_fresh_reg(self, m):
        for idx, line in enumerate(m.meta):
            s = line.strip()
            if s.startswith('.registers'):
                n = int(s.split()[1])
                pw = self.method_param_words(m)
                fresh = 'v%d' % (n - pw)
                m.meta[idx] = '.registers %d' % (n + 1)
                m.registers = n + 1
                return fresh
            if s.startswith('.locals'):
                n = int(s.split()[1])
                fresh = 'v%d' % n
                m.meta[idx] = '.locals %d' % (n + 1)
                m.registers = (m.registers or 0) + 1
                return fresh
        raise RuntimeError('no registers directive')

    def compute_live_out(self, m):
        n = len(m.instrs)
        if n == 0: return []
        label_pos = dict(m.labels)
        try_entries = []
        for typ, st, en, h in m.try_catches:
            if st in label_pos and en in label_pos and h in label_pos:
                try_entries.append((label_pos[st], label_pos[en], label_pos[h]))
        def switch_targets(ins):
            mm = SWITCH_RE.match(ins)
            if not mm: return []
            pl = m.payloads.get(mm.group(3)[1:])
            if not pl: return []
            if pl.kind == 'packed': return [label_pos.get(x[1:], n) for x in pl.targets]
            if pl.kind == 'sparse': return [label_pos.get(x[1:], n) for x in pl.sparse.values() if x.startswith(':')]
            return []
        def succs(i):
            ins = m.instrs[i]; op = ins.split()[0]
            res = []
            if op.startswith(('return','throw')):
                pass
            elif op.startswith('goto'):
                mg = GOTO_RE.match(ins)
                if mg:
                    tp = label_pos.get(mg.group(1)[1:])
                    if tp is not None and tp < n: res.append(tp)
            elif op.startswith('if-'):
                mi = IF_REG_RE.match(ins); mz = IF_Z_RE.match(ins)
                lbl = mi.group(4) if mi else (mz.group(3) if mz else None)
                if lbl:
                    tp = label_pos.get(lbl[1:])
                    if tp is not None and tp < n: res.append(tp)
                if i+1 < n: res.append(i+1)
            elif op.startswith(('packed-switch','sparse-switch')):
                for tp in switch_targets(ins):
                    if tp < n: res.append(tp)
                if i+1 < n: res.append(i+1)
            else:
                if i+1 < n: res.append(i+1)
            for st,en,h in try_entries:
                if st <= i < en and h < n:
                    res.append(h)
            return res
        def expand(r):
            # register tokens and next for wide handled separately
            return r
        def use_def(ins):
            toks = ins.split()
            if not toks: return set(), set()
            op = toks[0]
            rest = ' '.join(toks[1:])
            regs = [x for x in re.findall(r'(?<![A-Za-z0-9_$])([vp]\d+)(?![A-Za-z0-9_$])', rest)]
            wide = ('-wide' in op or op.startswith('const-wide') or 'long' in op or 'double' in op or op.startswith('cmp-long') or op.startswith('cmp-double'))
            def add_next(rs):
                out = set()
                for r in rs:
                    out.add(r)
                    if wide and r[0] in 'vp':
                        try: out.add(r[0] + str(int(r[1:]) + 1))
                        except Exception: pass
                return out
            noright = op.startswith(('if-','goto','monitor','return','throw','invoke-','iput','sput','packed-switch','sparse-switch','nop','check-cast','fill-array-data','filled-new-array'))
            if op == 'nop' or op.startswith('goto') or op.startswith(('packed-switch','sparse-switch')):
                return set(), set()
            if op.startswith('move-result'):
                dest = regs[:1]
                return set(), add_next(dest)
            if op.startswith('const') and not op.startswith('const-string') and not op.startswith('const-class'):
                return set(), add_next(regs[:1])
            if op.startswith('const-string'):
                return set(), set(regs[:1])
            if op.startswith('const-class'):
                return set(), set(regs[:1])
            if op.startswith(('sget','iget')):
                return set(regs[1:]), add_next(regs[:1])
            if op.startswith(('new-instance','new-array')):
                return set(regs[1:]), set(regs[:1])
            if op.startswith(('aput','iput','sput')):
                return add_next(regs), set()
            if op.startswith(('aget',)):
                return add_next(regs[1:]), add_next(regs[:1])
            if op.startswith('array-length'):
                return add_next(regs[1:]), set(regs[:1])
            if op.startswith('instance-of'):
                return add_next(regs[1:]), set(regs[:1])
            if op.startswith('move'):
                if op.startswith('move-exception') or op.startswith('move-result'):
                    return set(), add_next(regs[:1])
                return add_next(regs[1:]), add_next(regs[:1])
            if noright or op.startswith(('return','throw','invoke-','if-','monitor')):
                return add_next(regs), set()
            # arithmetic / unary / cmp / conversions
            if not regs:
                return add_next(regs), set()
            if '/2addr' in op:
                return add_next(regs), add_next(regs[:1])
            # generic dest first, uses rest
            return add_next(regs[1:]), add_next(regs[:1])
        uses = []; defs = []; succ_list = []
        for i in range(n):
            u, d = use_def(m.instrs[i])
            uses.append(u); defs.append(d)
            succ_list.append(succs(i))
        live_in = [set() for _ in range(n)]
        live_out = [set() for _ in range(n)]
        changed = True
        it = 0
        while changed:
            changed = False; it += 1
            if it > 200: break
            for i in range(n-1, -1, -1):
                lo = set()
                for j in succ_list[i]:
                    if j < n: lo |= live_in[j]
                li = uses[i] | (lo - defs[i])
                if lo != live_out[i] or li != live_in[i]:
                    live_out[i] = lo; live_in[i] = li; changed = True
        return live_in, live_out, uses, defs

    @staticmethod
    def instr_mentions_reg(ins, reg):
        # mentions exact textual reg or wide-next pair conservatively
        toks = set(re.findall(r'(?<![A-Za-z0-9_$])([vp]\d+)(?![A-Za-z0-9_$])', ins))
        if reg in toks: return True
        if any(('-wide' in ins or 'const-wide' in ins or 'long' in ins or 'double' in ins) for _ in [0]):
            try:
                if reg[0] in 'vp':
                    prev = reg[0] + str(int(reg[1:]) - 1)
                    if int(reg[1:]) > 0 and prev in toks: return True
            except Exception: pass
        return False

    def find_fresh_reg(self, m, decoded, edges, i, b):
        live_in, live_out, uses, defs = self.compute_live_out(m)
        n = len(m.instrs)
        pw = self.method_param_words(m)
        total = m.registers or 0
        locals_count = total - pw
        dst = m.instrs[i+1].split(None,1)[1].strip()
        cands = ['v%d' % k for k in range(locals_count)]
        # forbid tokens in each edge path p..i-1
        for cand in cands:
            if cand == dst: continue
            ok = True
            # check edge paths and live_out at edge sources
            for (j, kind, p, lbl, val) in decoded:
                for k in range(p, i):
                    if self.instr_mentions_reg(m.instrs[k], cand):
                        ok = False; break
                if not ok: break
                if j is not None:
                    if cand in live_out[j]:
                        ok = False; break
                else:
                    if b < n and cand in live_in[b]:
                        ok = False; break
            if ok:
                return cand
        return None

    def hoist_one_decrypt(self, m, states, cls):
        """Resolve a decryptor call by finding its straight-line funnel region,
        assigning the decoded string on every branch edge entering that region."""
        n = len(m.instrs)
        for i, ins in enumerate(m.instrs):
            op = ins.split()[0]
            if not op.startswith('invoke-'): continue
            pinfo = parse_invoke(ins)
            if not pinfo: continue
            iop, regs, target = pinfo
            mm = re.match(r'^(L[^;]+;)->([^(]+)\(', target)
            if not mm or iop not in ('invoke-static','invoke-static/range'): continue
            dec = self.decryptors.get((mm.group(1), mm.group(2)))
            if not dec or not regs or len(regs) < 6: continue
            st = states[i] if i < len(states) else None
            if st and isinstance(st.get(regs[0]), str) and all(isinstance(st.get(r), int) for r in regs[1:6]):
                continue
            if i+1 >= n or not m.instrs[i+1].startswith('move-result-object'): continue
            dst = m.instrs[i+1].split(None,1)[1].strip()
            label_pos = dict(m.labels)
            def switch_targets(ins2):
                ms = SWITCH_RE.match(ins2)
                if not ms: return []
                pl = m.payloads.get(ms.group(3)[1:])
                if not pl: return []
                if pl.kind == 'packed': return [label_pos.get(x[1:]) for x in pl.targets if label_pos.get(x[1:]) is not None]
                if pl.kind == 'sparse': return [label_pos.get(x[1:]) for x in pl.sparse.values() if x.startswith(':') and label_pos.get(x[1:]) is not None]
                return []
            def succs(k):
                ins2 = m.instrs[k]; op2 = ins2.split()[0]
                if op2.startswith(('return','throw')): return []
                if op2.startswith('goto'):
                    mg = GOTO_RE.match(ins2)
                    if mg:
                        tp = label_pos.get(mg.group(1)[1:])
                        return [tp] if tp is not None and tp < n else []
                    return []
                if op2.startswith('if-'):
                    mi = IF_REG_RE.match(ins2); mz = IF_Z_RE.match(ins2)
                    lbl = mi.group(4) if mi else (mz.group(3) if mz else None)
                    res = []
                    if lbl:
                        tp = label_pos.get(lbl[1:])
                        if tp is not None and tp < n: res.append(tp)
                    if k+1 < n: res.append(k+1)
                    ded=[]
                    for x in res:
                        if x not in ded: ded.append(x)
                    return ded
                if op2.startswith(('packed-switch','sparse-switch')):
                    res = []
                    for tp in switch_targets(ins2):
                        if tp < n and tp not in res: res.append(tp)
                    if k+1 < n and k+1 not in res: res.append(k+1)
                    return res
                return [k+1] if k+1 < n else []
            preds = collections.defaultdict(list)
            for k in range(n):
                for t in succs(k):
                    preds[t].append(k)
            # backward funnel expansion
            region = {i}
            queue = collections.deque([i])
            entries = []
            ok = True
            while queue:
                v = queue.popleft()
                for p in preds.get(v, []):
                    if p in region: continue
                    pop = m.instrs[p].split()[0]
                    if pop.startswith(('if-','packed-switch','sparse-switch')):
                        for s2 in succs(p):
                            if s2 in region and (p, s2) not in entries:
                                entries.append((p, s2))
                    elif pop.startswith('goto'):
                        region.add(p); queue.append(p)
                    elif pop.startswith(('return','throw')):
                        pass
                    else:
                        region.add(p); queue.append(p)
            if 0 in region and (None, 0) not in entries:
                entries.append((None, 0))
            if not entries:
                continue
            # validate region nodes each have exactly one successor inside region (except i)
            for r in region:
                if r == i: continue
                s_in = [t for t in succs(r) if t in region]
                if len(s_in) != 1:
                    ok = False; break
            if not ok: continue
            decoded = []
            for p, s2 in entries:
                if p is None:
                    cur = {}
                else:
                    sp = states[p] if p < n else None
                    if sp is None:
                        ok = False; break
                    cur = dict(sp)
                pos = s2; guard = 0
                while pos != i:
                    guard += 1
                    if guard > 2000:
                        ok = False; break
                    cur = xfer_state(m.instrs[pos], cur)
                    nxt = [t for t in succs(pos) if t in region]
                    if len(nxt) != 1:
                        ok = False; break
                    pos = nxt[0]
                if not ok: break
                units = str_to_units(cur[regs[0]]) if isinstance(cur.get(regs[0]), str) else None
                args = [cur.get(r) for r in regs[1:6]]
                if units is None or not all(isinstance(a, int) for a in args):
                    ok = False; break
                try:
                    res_units = dec.run(units, args)
                    if res_units is None:
                        ok = False; break
                    val = units_to_str(res_units)
                except Exception:
                    ok = False; break
                if any(kind is not None for kind in []):
                    pass
                decoded.append((p, s2, val))
            if not ok: continue
            # choose fresh local register
            live_in, live_out, uses, defs = self.compute_live_out(m)
            pw = self.method_param_words(m)
            total = m.registers or 0
            locals_count = total - pw
            fresh = None
            for k in range(max(0, locals_count-1), -1, -1):
                cand = 'v%d' % k
                if cand == dst: continue
                if cand in live_out[i]: continue
                if any(self.instr_mentions_reg(m.instrs[r], cand) for r in region): continue
                bad = False
                for p, s2, val in decoded:
                    if p is not None and cand in live_out[p]:
                        bad = True; break
                    if p is None and cand in live_in[0]:
                        bad = True; break
                if bad: continue
                fresh = cand; break
            if fresh is None:
                total_orig = m.registers or 0
                cand_fresh = 'v%d' % (total_orig - pw)
                # Adding a local shifts numeric parameter registers; only safe
                # when the body addresses parameters symbolically (pN).
                param_used_numerically = False
                for k in range(max(0, total_orig - pw), total_orig):
                    if any(self.instr_mentions_reg(m.instrs[r], 'v%d' % k) for r in range(n)):
                        param_used_numerically = True; break
                if (total_orig > 0 and total_orig <= 250 and not param_used_numerically
                        and int(cand_fresh[1:]) <= 255
                        and any(line.strip().startswith('.registers') for line in m.meta)):
                    fresh = self.ensure_fresh_reg(m)
                else:
                    continue
            pre = collections.defaultdict(list); post = collections.defaultdict(list)
            rewritten = {}; tramps = []
            for p, s2, val in decoded:
                line = 'const-string %s, "%s"' % (fresh, escape_smali_string(val))
                if p is None:
                    post[0].append(line) if 0 in m.labels.values() else pre[0].append(line)
                    continue
                pop = m.instrs[p].split()[0]
                if pop.startswith('if-'):
                    if s2 == p + 1:
                        pre[s2].append(line)
                    else:
                        # taken branch target: trampoline
                        ifprefix = 'if-'
                        mi = IF_REG_RE.match(m.instrs[p]); mz = IF_Z_RE.match(m.instrs[p])
                        oldlbl = mi.group(4) if mi else mz.group(3)
                        self._tramp_id = getattr(self, '_tramp_id', 0) + 1
                        tl = '__deobf_tramp_%d' % self._tramp_id
                        rewritten[p] = (oldlbl, ':' + tl)
                        tramps.append((tl, line, oldlbl))
                elif pop.startswith(('packed-switch','sparse-switch')):
                    ok = False; break
                else:
                    # shouldn't happen for entry edges
                    ok = False; break
            if not ok:
                continue
            # ensure last instruction terminator for trampoline append
            if tramps and not m.instrs[-1].split()[0].startswith(('return','throw','goto')):
                continue
            total_now = m.registers or 0
            def regnum(reg):
                return int(reg[1:]) if reg.startswith('v') else total_now - self.method_param_words(m) + int(reg[1:])
            need16 = regnum(dst) > 15 or regnum(fresh) > 15
            mvop = 'move-object/from16' if need16 else 'move-object'
            skip = {i+1}
            repl = {i: ['%s %s, %s' % (mvop, dst, fresh)]}
            new_instrs = []
            label_newpos = {}
            for pos in range(n+1):
                new_instrs.extend(pre.get(pos, ()))
                label_newpos[pos] = len(new_instrs)
                new_instrs.extend(post.get(pos, ()))
                if pos < n and pos not in skip:
                    if pos in repl:
                        new_instrs.extend(repl[pos])
                    else:
                        ins2 = m.instrs[pos]
                        if pos in rewritten:
                            oldl, newl = rewritten[pos]
                            if ins2.endswith(' ' + oldl):
                                ins2 = ins2[:-len(oldl)] + newl
                            elif ins2.endswith(', ' + oldl):
                                ins2 = ins2[:-len(oldl)] + newl
                            else:
                                ok = False; break
                        new_instrs.append(ins2)
            if not ok:
                continue
            new_labels = {lbl: label_newpos.get(pos, len(new_instrs)) for lbl, pos in m.labels.items()}
            for tl, line, target_lbl in tramps:
                new_labels[tl] = len(new_instrs)
                new_instrs.append(line)
                new_instrs.append('goto ' + target_lbl)
            m.instrs = new_instrs
            m.labels = new_labels
            self.stats['hoisted_decrypts'] += 1
            return True
        return False

    def optimize_method(self, m, cls):
        orig_raw = m.raw
        # iterate
        for it in range(50):
            changed = False
            # remove trivial fall-through gotos before building the CFG
            self.peephole(m)
            # build edges & do constant propagation
            n = len(m.instrs)
            if n == 0: break
            label_pos = dict(m.labels)
            # payloads map
            def targets_of_switch(ins):
                mm = SWITCH_RE.match(ins)
                if not mm: return None
                pl = m.payloads.get(mm.group(3)[1:])
                if not pl: return None
                if pl.kind == 'packed':
                    return [label_pos.get(x[1:], n) for x in pl.targets]
                elif pl.kind == 'sparse':
                    return [label_pos.get(x[1:], n) for x in pl.sparse.values() if x.startswith(':')]
                return None
            # try edges
            try_entries = []  # (start,end,handler)
            for typ, st, en, h in m.try_catches:
                if st in label_pos and en in label_pos and h in label_pos:
                    try_entries.append((label_pos[st], label_pos[en], label_pos[h]))
            def succs2(i):
                ins = m.instrs[i]
                op = ins.split()[0]
                res = []
                if op.startswith('return') or op.startswith('throw'):
                    pass
                elif op.startswith('goto'):
                    mm = GOTO_RE.match(ins)
                    if mm:
                        tp = label_pos.get(mm.group(1)[1:])
                        if tp is not None and tp < n: res.append(tp)
                elif op.startswith('if-'):
                    mm = IF_REG_RE.match(ins)
                    if mm: lbl = mm.group(4)[1:]
                    else:
                        mm2 = IF_Z_RE.match(ins)
                        lbl = mm2.group(3)[1:] if mm2 else None
                    if lbl is not None:
                        tp = label_pos.get(lbl)
                        if tp is not None and tp < n: res.append(tp)
                    if i+1 < n: res.append(i+1)
                elif op.startswith('packed-switch') or op.startswith('sparse-switch'):
                    tg = targets_of_switch(ins)
                    if tg:
                        for tp in tg:
                            if tp < n: res.append(tp)
                    if i+1 < n: res.append(i+1)
                else:
                    if i+1 < n: res.append(i+1)
                exc = []
                if may_throw(op):
                    for s,e,h in try_entries:
                        if s <= i < e and h < n:
                            exc.append(h)
                return res, exc
            def succs(i):
                a,b = succs2(i)
                return a + b
            # dataflow
            states = [None]*n
            states[0] = {}
            from collections import deque
            q = deque([0])
            inq = {0}
            iter_guard = 0
            while q:
                iter_guard += 1
                if iter_guard > 2000000:
                    raise RuntimeError('dataflow too many iterations')
                i = q.popleft(); inq.discard(i)
                st = states[i]
                # transfer current instruction
                ns = xfer_state(m.instrs[i], st)
                # decrypt/rotate pending etc handled in xfer only for rotate; decryptor special:
                ins = m.instrs[i]
                op = ins.split()[0]
                if op.startswith('invoke-'):
                    pinfo = parse_invoke(ins)
                    if pinfo:
                        iop, regs, target = pinfo
                        mm = re.match(r'^(L[^;]+;)->([^(]+)\(', target)
                        if mm and iop in ('invoke-static','invoke-static/range') and regs:
                            key = (mm.group(1), mm.group(2))
                            dec = self.decryptors.get(key)
                            if dec and len(regs) >= 6:
                                try:
                                    units = str_to_units(st[regs[0]]) if isinstance(st.get(regs[0]), str) else None
                                    args = [st.get(r) for r in regs[1:6]]
                                    if units is not None and all(isinstance(a, int) for a in args):
                                        res_units = dec.run(units, args)
                                        res_str = units_to_str(res_units) if res_units is not None else None
                                        if res_str is not None:
                                            ns = dict(st); ns['__pending__'] = res_str
                                except Exception as e:
                                    pass
                nsucc, esucc = succs2(i)
                for j in nsucc:
                    if j < 0 or j >= n: continue
                    incoming = ns
                    old = states[j]
                    if old is None:
                        states[j] = dict(incoming)
                        if j not in inq: q.append(j); inq.add(j)
                    else:
                        merged = {}
                        for k,v in old.items():
                            if k in incoming and incoming[k] == v:
                                merged[k] = v
                        if merged != old:
                            states[j] = merged
                            if j not in inq: q.append(j); inq.add(j)
                for j in esucc:
                    if j < 0 or j >= n: continue
                    # exception handler entry: state before the throwing instruction
                    incoming = {k:v for k,v in st.items() if k != '__pending__'}
                    old = states[j]
                    if old is None:
                        states[j] = dict(incoming)
                        if j not in inq: q.append(j); inq.add(j)
                    else:
                        merged = {}
                        for k,v in old.items():
                            if k in incoming and incoming[k] == v:
                                merged[k] = v
                        if merged != old:
                            states[j] = merged
                            if j not in inq: q.append(j); inq.add(j)
            # rewrite pass
            new_instrs = []
            remove_next = False
            old_n = len(m.instrs)
            old_to_new = [0] * (old_n + 1)
            for i, ins in enumerate(m.instrs):
                old_to_new[i] = len(new_instrs)
                if remove_next:
                    remove_next = False
                    # should be move-result consumed; drop
                    continue
                st = states[i]
                op = ins.split()[0]
                # skip rewrite if unreachable? keep for now, will prune
                if st is None:
                    new_instrs.append(ins); continue
                # 1. decryptor invoke
                if op.startswith('invoke-'):
                    pinfo = parse_invoke(ins)
                    if pinfo:
                        iop, regs, target = pinfo
                        mm = re.match(r'^(L[^;]+;)->([^(]+)\(', target)
                        if mm and iop in ('invoke-static','invoke-static/range') and regs:
                            key = (mm.group(1), mm.group(2))
                            dec = self.decryptors.get(key)
                            if dec and len(regs) >= 6 and isinstance(st.get(regs[0]), str) and all(isinstance(st.get(r), int) for r in regs[1:6]):
                                res = dec.run(str_to_units(st[regs[0]]), [st[r] for r in regs[1:6]])
                                res_str = units_to_str(res)
                                # next must be move-result-object
                                if i+1 < len(m.instrs) and m.instrs[i+1].startswith('move-result-object'):
                                    dest = m.instrs[i+1].split(None,1)[1].strip()
                                    new_instrs.append('const-string %s, "%s"' % (dest, escape_smali_string(res_str)))
                                    remove_next = True; changed = True; self.stats['decrypted'] += 1
                                    continue
                            # rotate invoke
                            if iop in ('invoke-static','invoke-static/range') and target in ('Ljava/lang/Integer;->rotateLeft(II)I','Ljava/lang/Integer;->rotateRight(II)I') and len(regs)==2 and isinstance(st.get(regs[0]), int) and isinstance(st.get(regs[1]), int):
                                val = rotl(st[regs[0]], st[regs[1]]) if 'Left' in target else rotr(st[regs[0]], st[regs[1]])
                                if i+1 < len(m.instrs) and m.instrs[i+1].startswith('move-result '):
                                    dest = m.instrs[i+1].split(None,1)[1].strip()
                                    new_instrs.append('const %s, %s' % (dest, fmt_lit(val)))
                                    remove_next = True; changed = True; self.stats['rotates'] += 1
                                    continue
                                else:
                                    changed = True; self.stats['rotates'] += 1
                                    continue
                            # wrapper call
                            wkey = (mm.group(1), mm.group(2))
                            if iop in ('invoke-static','invoke-static/range') and wkey in self.wrappers:
                                tgt = self.wrappers[wkey]
                                if regs:
                                    regs2 = regs[:-1]
                                    total_now = m.registers or 0
                                    pw_now = self.method_param_words(m)
                                    def regnum2(reg):
                                        if reg.startswith('v'): return int(reg[1:])
                                        return total_now - pw_now + int(reg[1:])
                                    needs_range = len(regs2) > 5 or any(regnum2(r) > 15 for r in regs2)
                                    if not needs_range:
                                        line = 'invoke-static {' + ', '.join(regs2) + '}, ' + tgt['target_ref']
                                    else:
                                        # try to build a /range if registers are numerically contiguous
                                        nums = [regnum2(r) for r in regs2]
                                        if nums == list(range(nums[0], nums[0]+len(nums))) and regs2:
                                            # need textual range endpoints in same prefix; derive from actual regs
                                            if all(r.startswith('v') for r in regs2):
                                                start_r, end_r = regs2[0], regs2[-1]
                                            else:
                                                # p registers contiguous and ordered
                                                if all(r.startswith('p') for r in regs2):
                                                    start_r, end_r = regs2[0], regs2[-1]
                                                else:
                                                    # mixed v/p range cannot be expressed; fall back non-range (will fail loudly)
                                                    start_r = end_r = None
                                            if start_r is not None:
                                                line = 'invoke-static/range {%s .. %s}, %s' % (start_r, end_r, tgt['target_ref'])
                                            else:
                                                line = 'invoke-static {' + ', '.join(regs2) + '}, ' + tgt['target_ref']
                                        else:
                                            line = 'invoke-static {' + ', '.join(regs2) + '}, ' + tgt['target_ref']
                                    new_instrs.append(line)
                                    changed = True; self.stats['bridges'] += 1
                                    continue
                # 2. arithmetic const fold
                mconst = CONST_RE.match(ins)
                if mconst and not ins.startswith('const-string'):
                    pass
                elif ins.startswith('int-to-char'):
                    parts = [x.strip() for x in ins[len('int-to-char'):].split(',')]
                    if len(parts)==2 and isinstance(st.get(parts[1]), int):
                        new_instrs.append('const %s, %s' % (parts[0], fmt_lit(st[parts[1]] & 0xffff)))
                        changed = True; self.stats['arith'] += 1; continue
                else:
                    folded = False
                    if op in ARITH_BASE and len(ins[len(op):].split(',')) == 3:
                        parts = [x.strip() for x in ins[len(op):].split(',')]
                        dest, a, b = parts
                        va = st.get(a); vb = st.get(b) if not b.startswith(('v','p')) else (st.get(b) if b.startswith(('v','p')) else None)
                        # b could be register
                        if b.startswith(('v','p')): vb = st.get(b)
                        else:
                            try: vb = parse_lit(b)
                            except Exception: vb = None
                        if isinstance(va,int) and isinstance(vb,int):
                            try:
                                val = binop(op, va, vb)
                                new_instrs.append('const %s, %s' % (dest, fmt_lit(val)))
                                changed=True; self.stats['arith']+=1; folded=True
                            except Exception: pass
                    elif op.endswith('/2addr'):
                        base = op.split('/')[0]
                        parts = [x.strip() for x in ins[len(op):].split(',')]
                        if len(parts)==2:
                            dest, src = parts
                            va, vb = st.get(dest), st.get(src)
                            if isinstance(va,int) and isinstance(vb,int):
                                try:
                                    val = binop(base, va, vb)
                                    new_instrs.append('const %s, %s' % (dest, fmt_lit(val)))
                                    changed=True; self.stats['arith']+=1; folded=True
                                except Exception: pass
                    elif op.endswith('/lit8') or op.endswith('/lit16'):
                        base = op.split('/')[0]
                        parts = [x.strip() for x in ins[len(op):].split(',')]
                        if len(parts)==3:
                            dest, src, lit = parts
                            va = st.get(src)
                            if isinstance(va,int):
                                try:
                                    val = binop(base, va, parse_lit(lit))
                                    new_instrs.append('const %s, %s' % (dest, fmt_lit(val)))
                                    changed=True; self.stats['arith']+=1; folded=True
                                except Exception: pass
                    if folded: continue
                # 3. if constant
                if op.startswith('if-'):
                    mm = IF_REG_RE.match(ins); mm2 = IF_Z_RE.match(ins)
                    if mm:
                        a, b, lbl = mm.group(2), mm.group(3), mm.group(4)
                        va, vb = st.get(a), st.get(b)
                        if isinstance(va,int) and isinstance(vb,int):
                            take = eval_if(mm.group(1), va, vb)
                            if take: new_instrs.append('goto %s' % lbl)
                            changed=True; self.stats['if_fold']+=1; continue
                    elif mm2:
                        a, lbl = mm2.group(2), mm2.group(3)
                        va = st.get(a)
                        if isinstance(va,int):
                            take = eval_ifz(mm2.group(1), va)
                            if take: new_instrs.append('goto %s' % lbl)
                            changed=True; self.stats['if_fold']+=1; continue
                # 4. switch constant
                if op.startswith('packed-switch') or op.startswith('sparse-switch'):
                    mm = SWITCH_RE.match(ins)
                    if mm:
                        v = st.get(mm.group(2))
                        pl = m.payloads.get(mm.group(3)[1:])
                        if isinstance(v,int) and pl:
                            tgt = pl.target_for(v)
                            changed=True; self.stats['switch_fold']+=1
                            if tgt: new_instrs.append('goto %s' % tgt)
                            continue
                if op == 'nop':
                    changed=True; self.stats['nops']+=1; continue
                new_instrs.append(ins)
            old_to_new[old_n] = len(new_instrs)
            if changed:
                m.instrs = new_instrs
                m.labels = {lbl: old_to_new[pos] for lbl, pos in m.labels.items()}
                # prune unreachable + remap structure
                self.prune_structure(m, cls)
            else:
                if self.hoist_one_decrypt(m, states, cls):
                    continue
                break
        # peephole goto to next
        m2 = self.peephole(m)
        return m.raw != m.emit() or m.changed

    def peephole(self, m):
        changed = True
        while changed:
            changed = False
            out = []
            for i, ins in enumerate(m.instrs):
                op = ins.split()[0]
                mm = GOTO_RE.match(ins)
                if mm and i+1 < len(m.instrs):
                    lbl = mm.group(1)[1:]
                    if m.labels.get(lbl) == i+1:
                        changed = True; continue
                out.append(ins)
            if changed:
                # need remap labels positions: handle by reparsing labels positions manually
                old_instrs = m.instrs
                keep = []
                for i, ins in enumerate(old_instrs):
                    op = ins.split()[0]; mm = GOTO_RE.match(ins)
                    if mm and i+1 < len(old_instrs) and m.labels.get(mm.group(1)[1:]) == i+1:
                        continue
                    keep.append(i)
                m.instrs = [old_instrs[i] for i in keep]
                # map old positions to new
                posmap = {}
                newidx = 0
                keepset = set(keep)
                for i in range(len(old_instrs)+1):
                    posmap[i] = sum(1 for k in keep if k < i)
                m.labels = {lbl: posmap.get(pos, len(m.instrs)) for lbl, pos in m.labels.items()}
                # try_catches ranges referenced labels unchanged; okay
        return m

    def prune_structure(self, m, cls):
        n = len(m.instrs)
        label_pos = dict(m.labels)
        # payload switch targets
        def targets_of_switch(ins):
            mm = SWITCH_RE.match(ins)
            if not mm: return []
            pl = m.payloads.get(mm.group(3)[1:])
            if not pl: return []
            if pl.kind == 'packed': return [label_pos.get(x[1:], n) for x in pl.targets]
            if pl.kind == 'sparse': return [label_pos.get(x[1:], n) for x in pl.sparse.values() if x.startswith(':')]
            return []
        try_entries = []
        for typ, st, en, h in m.try_catches:
            if st in label_pos and en in label_pos and h in label_pos:
                try_entries.append((label_pos[st], label_pos[en], label_pos[h]))
        # reachability
        reach = set()
        if n:
            stack = [0]; reach.add(0)
            while stack:
                i = stack.pop()
                ins = m.instrs[i]; op = ins.split()[0]
                succ = []
                if op.startswith(('return','throw')):
                    pass
                elif op.startswith('goto'):
                    mm = GOTO_RE.match(ins)
                    if mm:
                        tp = label_pos.get(mm.group(1)[1:])
                        if tp is not None and tp < n: succ.append(tp)
                elif op.startswith('if-'):
                    mm = IF_REG_RE.match(ins); mm2 = IF_Z_RE.match(ins)
                    lbl = mm.group(4)[1:] if mm else (mm2.group(3)[1:] if mm2 else None)
                    if lbl is not None:
                        tp = label_pos.get(lbl)
                        if tp is not None and tp < n: succ.append(tp)
                    if i+1 < n: succ.append(i+1)
                elif op.startswith(('packed-switch','sparse-switch')):
                    for tp in targets_of_switch(ins):
                        if tp < n: succ.append(tp)
                    if i+1 < n: succ.append(i+1)
                else:
                    if i+1 < n: succ.append(i+1)
                if may_throw(op):
                    for s,e,h in try_entries:
                        if s <= i < e and h < n:
                            succ.append(h)
                for j in succ:
                    if j not in reach:
                        reach.add(j); stack.append(j)
        if len(reach) == n:
            return False
        keep = sorted(reach)
        old_instrs = m.instrs
        m.instrs = [old_instrs[i] for i in keep]
        # map positions: for any old boundary pos p -> new pos = count of kept < p
        import bisect
        def map_pos(p):
            return bisect.bisect_left(keep, p)
        m.labels = {lbl: map_pos(pos) for lbl, pos in m.labels.items()}
        # remap try catches, drop empty ranges
        new_tc = []
        for typ, st, en, h in m.try_catches:
            if st in label_pos and en in label_pos and h in label_pos:
                s0 = label_pos[st]; e0 = label_pos[en]
                kept_in = bisect.bisect_left(keep, e0) > bisect.bisect_left(keep, s0)
                if kept_in and map_pos(label_pos[h]) < len(m.instrs):
                    new_tc.append((typ, st, en, h))
        m.try_catches = new_tc
        # remove unreferenced payload labels? keep for now; emit only referenced
        return True

def main():
    if len(sys.argv) < 2:
        print('usage: smali_opt.py <smali_dir>'); return 1
    root = pathlib.Path(sys.argv[1])
    opt = Optimizer()
    opt.process(root)
    return 0

if __name__ == '__main__':
    sys.exit(main())
