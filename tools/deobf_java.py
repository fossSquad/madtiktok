#!/usr/bin/env python3
"""Post-process jadx Java sources: fold Integer.rotate* constants, simplify
obfuscated identity return expressions and opaque identity switch returns."""
import re, pathlib, sys, random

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

# ---------------- tokenizer / parser ----------------
class ParseError(Exception): pass

TOK_RE = re.compile(r'''
    \s*(?:
      (?P<num>0[xX][0-9a-fA-F]+|\d+[lLfFdD]?|\d+\.\d*(?:[eE][+-]?\d+)?[fFdD]?|\.\d+(?:[eE][+-]?\d+)?[fFdD]?)
    | (?P<id>[A-Za-z_$][A-Za-z0-9_$]*)
    | (?P<op>>>>|<<|>>|<=|>=|==|!=|&&|\|\||[+\-*/%&|^~!<>!=?:(),.])
    )''', re.X)

def tokenize(s):
    toks = []
    i = 0
    while i < len(s):
        m = TOK_RE.match(s, i)
        if not m:
            if s[i:].strip() == '': break
            raise ParseError('bad token at %r' % s[i:i+20])
        i = m.end()
        if m.group('num') is not None:
            t = m.group('num')
            if any(c in t for c in 'lLfFdD.') or (not t.lower().startswith('0x') and any(c in t for c in 'eE')):
                raise ParseError('non-int literal '+t)
            v = int(t, 16) if t.lower().startswith('0x') else int(t, 10)
            toks.append(('num', v & MASK))
        elif m.group('id') is not None:
            toks.append(('id', m.group('id')))
        else:
            toks.append(('op', m.group('op')))
    return toks

class Parser:
    def __init__(self, toks):
        self.toks = toks; self.i = 0
    def peek(self):
        return self.toks[self.i] if self.i < len(self.toks) else (None, None)
    def pop(self, kind=None, val=None):
        t = self.peek()
        if t[0] is None: raise ParseError('eof')
        if kind and t[0] != kind: raise ParseError('expected '+str(kind))
        if val is not None and t[1] != val: raise ParseError('expected '+str(val))
        self.i += 1
        return t
    def parse(self):
        e = self.ternary()
        if self.i != len(self.toks): raise ParseError('trailing')
        return e
    def ternary(self):
        c = self.logor()
        if self.peek() == ('op','?'):
            self.pop()
            t = self.ternary()
            self.pop('op',':')
            f = self.ternary()
            return ('tern', c, t, f)
        return c
    def logor(self):
        a = self.logand()
        while self.peek() == ('op','||'):
            self.pop(); b = self.logand(); a = ('bin','||',a,b)
        return a
    def logand(self):
        a = self.bitor()
        while self.peek() == ('op','&&'):
            self.pop(); b = self.bitor(); a = ('bin','&&',a,b)
        return a
    def bitor(self):
        a = self.bitxor()
        while self.peek() == ('op','|'):
            self.pop(); b = self.bitxor(); a = ('bin','|',a,b)
        return a
    def bitxor(self):
        a = self.bitand()
        while self.peek() == ('op','^'):
            self.pop(); b = self.bitand(); a = ('bin','^',a,b)
        return a
    def bitand(self):
        a = self.equality()
        while self.peek() == ('op','&'):
            self.pop(); b = self.equality(); a = ('bin','&',a,b)
        return a
    def equality(self):
        a = self.relational()
        while self.peek() in (('op','=='),('op','!=')):
            op = self.pop()[1]; b = self.relational(); a = ('bin',op,a,b)
        return a
    def relational(self):
        a = self.shift()
        while self.peek() in (('op','<'),('op','>'),('op','<='),('op','>=')):
            op = self.pop()[1]; b = self.shift(); a = ('bin',op,a,b)
        return a
    def shift(self):
        a = self.additive()
        while self.peek() in (('op','<<'),('op','>>'),('op','>>>')):
            op = self.pop()[1]; b = self.additive(); a = ('bin',op,a,b)
        return a
    def additive(self):
        a = self.multiplicative()
        while self.peek() in (('op','+'),('op','-')):
            op = self.pop()[1]; b = self.multiplicative(); a = ('bin',op,a,b)
        return a
    def multiplicative(self):
        a = self.unary()
        while self.peek() in (('op','*'),('op','/'),('op','%')):
            op = self.pop()[1]; b = self.unary(); a = ('bin',op,a,b)
        return a
    def unary(self):
        t = self.peek()
        if t in (('op','-'),('op','+'),('op','~'),('op','!')):
            op = self.pop()[1]
            return ('un', op, self.unary())
        # cast (int) / (byte) etc
        if t == ('op','(') and self.i + 2 < len(self.toks) and self.toks[self.i+1][0]=='id' and self.toks[self.i+1][1] in ('int','long','short','byte','char','boolean') and self.toks[self.i+2]==('op',')'):
            raise ParseError('cast')
        return self.primary()
    def primary(self):
        t = self.peek()
        if t[0] == 'num':
            self.pop(); return ('num', t[1])
        if t[0] == 'id':
            self.pop()
            name = t[1]
            # method call: only Integer.rotateLeft/Right supported
            if self.peek() == ('op','.'):
                self.pop(); mname = self.pop('id')[1]
                if self.peek() != ('op','('): raise ParseError('field access')
                self.pop('op','(')
                args = []
                if self.peek() != ('op',')'):
                    while True:
                        args.append(self.ternary())
                        if self.peek() == ('op',','): self.pop(); continue
                        break
                self.pop('op',')')
                if name == 'Integer' and mname in ('rotateLeft','rotateRight') and len(args)==2:
                    return ('rot', mname, args[0], args[1])
                raise ParseError('unsupported call')
            if self.peek() == ('op','('):
                raise ParseError('call')
            if name == 'true': return ('num', 1)
            if name == 'false': return ('num', 0)
            if name == 'null': raise ParseError('null')
            return ('id', name)
        if t == ('op','('):
            self.pop(); e = self.ternary(); self.pop('op',')'); return e
        raise ParseError('unexpected '+str(t))

def parse_expr(s):
    return Parser(tokenize(s)).parse()

def const_fold(ast):
    k = ast[0]
    if k == 'num' or k == 'id': return ast
    if k == 'un':
        a = const_fold(ast[2])
        if a[0] == 'num':
            op = ast[1]; v = a[1]
            if op == '-': return ('num', u32(-v))
            if op == '+': return a
            if op == '~': return ('num', u32(~v))
            if op == '!': return ('num', 1 if v == 0 else 0)
        return ('un', ast[1], a)
    if k == 'bin':
        op = ast[1]; a = const_fold(ast[2]); b = const_fold(ast[3])
        if a[0] == 'num' and b[0] == 'num':
            av, bv = a[1], b[1]
            try:
                if op == '+': return ('num', u32(av + bv))
                if op == '-': return ('num', u32(av - bv))
                if op == '*': return ('num', u32(av * bv))
                if op == '/':
                    if s32(bv) == 0: raise ParseError('div0')
                    q = abs(s32(av)) // abs(s32(bv))
                    if (s32(av) < 0) ^ (s32(bv) < 0): q = -q
                    return ('num', u32(q))
                if op == '%':
                    if s32(bv) == 0: raise ParseError('div0')
                    q = abs(s32(av)) // abs(s32(bv))
                    if (s32(av) < 0) ^ (s32(bv) < 0): q = -q
                    return ('num', u32(s32(av) - q * s32(bv)))
                if op == '&': return ('num', u32(av & bv))
                if op == '|': return ('num', u32(av | bv))
                if op == '^': return ('num', u32(av ^ bv))
                if op == '<<': return ('num', u32(av << (bv & 31)))
                if op == '>>': return ('num', u32(s32(av) >> (bv & 31)))
                if op == '>>>': return ('num', u32(u32(av) >> (bv & 31)))
                if op in ('==','!=','<','>','<=','>='):
                    if op == '==': r = av == bv
                    elif op == '!=': r = av != bv
                    elif op == '<': r = s32(av) < s32(bv)
                    elif op == '>': r = s32(av) > s32(bv)
                    elif op == '<=': r = s32(av) <= s32(bv)
                    else: r = s32(av) >= s32(bv)
                    return ('num', 1 if r else 0)
                if op == '&&': return ('num', 1 if (av and bv) else 0)
                if op == '||': return ('num', 1 if (av or bv) else 0)
            except ParseError: raise
            if op == '&&': return ('num', 1 if (av and bv) else 0)
            if op == '||': return ('num', 1 if (av or bv) else 0)
        # algebraic identities
        if op == '&&':
            if a == ('num',0) or b == ('num',0): return ('num',0)
            if a == ('num',1): return b
            if b == ('num',1): return a
        if op == '||':
            if a == ('num',1) or b == ('num',1): return ('num',1)
            if a == ('num',0): return b
            if b == ('num',0): return a
        if op == '^' and a == b: return ('num',0)
        if op == '+' and b == ('num',0): return a
        if op == '+' and a == ('num',0): return b
        if op == '-' and b == ('num',0): return a
        if op == '-' and a == b: return ('num',0)
        if op == '*' and b == ('num',1): return a
        if op == '*' and a == ('num',1): return b
        if op == '*' and (a == ('num',0) or b == ('num',0)): return ('num',0)
        if op == '&' and b == ('num',0): return ('num',0)
        if op == '&' and a == ('num',0): return ('num',0)
        if op == '&' and b == ('num',MASK): return a
        if op == '^' and b == ('num',0): return a
        if op == '^' and a == ('num',0): return b
        if op == '|' and b == ('num',0): return a
        if op == '|' and a == ('num',0): return b
        # (x ^ c1) ^ c2 -> x ^ (c1 ^ c2)
        if op == '^' and a[0] == 'bin' and a[1] == '^' and b[0] == 'num' and a[3][0] == 'num':
            return const_fold(('bin','^',a[2],('num', u32(a[3][1] ^ b[1]))))
        return ('bin', op, a, b)
    if k == 'tern':
        c = const_fold(ast[1]); t = const_fold(ast[2]); f = const_fold(ast[3])
        if c[0] == 'num':
            return t if c[1] != 0 else f
        if t == f: return t
        return ('tern', c, t, f)
    if k == 'rot':
        name = ast[1]; a = const_fold(ast[2]); b = const_fold(ast[3])
        if a[0] == 'num' and b[0] == 'num':
            return ('num', rotl(a[1], b[1]) if name == 'rotateLeft' else rotr(a[1], b[1]))
        return ('rot', name, a, b)
    return ast

def collect_ids(ast, ids=None, bools=None, in_cond=False):
    if ids is None: ids = set(); bools = set()
    k = ast[0]
    if k == 'id':
        ids.add(ast[1])
        if in_cond: bools.add(ast[1])
    elif k == 'un': collect_ids(ast[2], ids, bools, in_cond)
    elif k == 'bin':
        collect_ids(ast[2], ids, bools, in_cond); collect_ids(ast[3], ids, bools, in_cond)
    elif k == 'rot':
        collect_ids(ast[2], ids, bools, in_cond); collect_ids(ast[3], ids, bools, in_cond)
    elif k == 'tern':
        collect_ids(ast[1], ids, bools, True)
        collect_ids(ast[2], ids, bools, in_cond); collect_ids(ast[3], ids, bools, in_cond)
    return ids, bools

def eval_ast(ast, env):
    k = ast[0]
    if k == 'num': return ast[1]
    if k == 'id':
        name = ast[1]
        if name in env: return env[name]
        raise ParseError('unknown id '+name)
    if k == 'un':
        a = eval_ast(ast[2], env); op = ast[1]
        if op == '-': return u32(-a)
        if op == '+': return a
        if op == '~': return u32(~a)
        if op == '!': return 1 if a == 0 else 0
    if k == 'rot':
        a = eval_ast(ast[2], env); b = eval_ast(ast[3], env)
        return rotl(a,b) if ast[1]=='rotateLeft' else rotr(a,b)
    if k == 'bin':
        op = ast[1]; a = eval_ast(ast[2], env); b = eval_ast(ast[3], env)
        if op == '+': return u32(a+b)
        if op == '-': return u32(a-b)
        if op == '*': return u32(a*b)
        if op == '/':
            if s32(b)==0: raise ParseError('div0')
            q = abs(s32(a))//abs(s32(b))
            if (s32(a)<0)^(s32(b)<0): q=-q
            return u32(q)
        if op == '%':
            if s32(b)==0: raise ParseError('div0')
            q = abs(s32(a))//abs(s32(b))
            if (s32(a)<0)^(s32(b)<0): q=-q
            return u32(s32(a)-q*s32(b))
        if op == '&': return u32(a&b)
        if op == '|': return u32(a|b)
        if op == '^': return u32(a^b)
        if op == '<<': return u32(a << (b&31))
        if op == '>>': return u32(s32(a) >> (b&31))
        if op == '>>>': return u32(a >> (b&31))
        if op in ('==','!=','<','>','<=','>='):
            if op=='==': r=a==b
            elif op=='!=': r=a!=b
            elif op=='<': r=s32(a)<s32(b)
            elif op=='>': r=s32(a)>s32(b)
            elif op=='<=': r=s32(a)<=s32(b)
            else: r=s32(a)>=s32(b)
            return 1 if r else 0
        if op == '&&': return 1 if (a and b) else 0
        if op == '||': return 1 if (a or b) else 0
    if k == 'tern':
        c = eval_ast(ast[1], env)
        return eval_ast(ast[2], env) if c != 0 else eval_ast(ast[3], env)
    raise ParseError('eval '+k)

def ast_to_str(ast):
    k = ast[0]
    if k == 'num': return str(s32(ast[1]))
    if k == 'id': return ast[1]
    if k == 'un': return ast[1] + ast_to_str(ast[2])
    if k == 'rot': return 'Integer.%s(%s, %s)' % (ast[1], ast_to_str(ast[2]), ast_to_str(ast[3]))
    if k == 'bin': return '(%s %s %s)' % (ast_to_str(ast[2]), ast[1], ast_to_str(ast[3]))
    if k == 'tern': return '(%s ? %s : %s)' % (ast_to_str(ast[1]), ast_to_str(ast[2]), ast_to_str(ast[3]))
    return str(ast)

def ast_size(ast):
    k = ast[0]
    if k in ('num','id'): return 1
    if k == 'un': return 1 + ast_size(ast[2])
    if k == 'rot': return 1 + ast_size(ast[2]) + ast_size(ast[3])
    if k == 'bin': return 1 + ast_size(ast[2]) + ast_size(ast[3])
    if k == 'tern': return 1 + ast_size(ast[1])+ast_size(ast[2])+ast_size(ast[3])
    return 0

def sample_values(ids, bools, n=12):
    rnd = random.Random(12345)
    vals = []
    edge = [0,1,2,3,0xffffffff,0x80000000,0x7fffffff,0x12345678,0xdeadbeef]
    for k in range(n):
        env = {}
        for name in sorted(ids):
            if name in bools:
                env[name] = (k + (1 if k % 2 else 0)) & 1 if k >= 2 else (k % 2)
            else:
                if k < len(edge): env[name] = edge[(k + len(name)) % len(edge)]
                else: env[name] = rnd.getrandbits(32)
        vals.append(env)
    return vals

def substitute(ast, env_ast):
    k = ast[0]
    if k == 'id': return env_ast.get(ast[1], ast)
    if k == 'num': return ast
    if k == 'un': return ('un', ast[1], substitute(ast[2], env_ast))
    if k == 'rot': return ('rot', ast[1], substitute(ast[2], env_ast), substitute(ast[3], env_ast))
    if k == 'bin': return ('bin', ast[1], substitute(ast[2], env_ast), substitute(ast[3], env_ast))
    if k == 'tern': return ('tern', substitute(ast[1], env_ast), substitute(ast[2], env_ast), substitute(ast[3], env_ast))
    return ast

def expand_env_ast(ast, env_ast):
    if not env_ast: return ast
    cur = ast
    for _ in range(16):
        nxt = substitute(cur, env_ast)
        if nxt == cur:
            break
        cur = nxt
    return cur

def simplify_ast(ast, prefer_ids=None):
    ast = const_fold(ast)
    ids, bools = collect_ids(ast)
    if not ids:
        return ast_to_str(ast)
    samples = sample_values(ids, bools)
    try:
        ref_vals = [eval_ast(ast, env) for env in samples]
    except Exception:
        return None
    if ref_vals and len(set(ref_vals)) == 1:
        return str(s32(ref_vals[0]))
    # candidate identifiers present in expression
    cand_ids = list(ids)
    if prefer_ids:
        for c in prefer_ids:
            if c not in cand_ids: cand_ids.append(c)
    for cid in cand_ids:
        try:
            ok = True
            for env, rv in zip(samples, ref_vals):
                e2 = dict(env); e2[cid] = env.get(cid, 0)
                # if cid not in ids, add its sample too
                if cid not in env:
                    e2[cid] = 0 if cid in bools else 0x13579bdf
                if eval_ast(('id',cid), e2) != rv:
                    ok = False; break
            if ok:
                return cid
        except Exception:
            pass
    return ast_to_str(ast)

# ---------------- source scanning helpers ----------------
def mask_code(s):
    # returns mask 1 for code, 0 for strings/comments
    n=len(s); m=bytearray(b'\x01'*n); i=0; state=0
    while i<n:
        c=s[i]
        if state==0:
            if c=='/' and i+1<n and s[i+1]=='/':
                state=1; m[i]=m[i+1]=0; i+=2; continue
            if c=='/' and i+1<n and s[i+1]=='*':
                state=2; m[i]=m[i+1]=0; i+=2; continue
            if c=='"': state=3; m[i]=0; i+=1; continue
            if c=="'": state=4; m[i]=0; i+=1; continue
            i+=1; continue
        elif state==1:
            m[i]=0
            if c=='\n': state=0
            i+=1; continue
        elif state==2:
            m[i]=0
            if c=='*' and i+1<n and s[i+1]=='/': m[i+1]=0; i+=2; state=0; continue
            i+=1; continue
        elif state==3:
            m[i]=0
            if c=='\\' and i+1<n: m[i+1]=0; i+=2; continue
            if c=='"': state=0
            i+=1; continue
        elif state==4:
            m[i]=0
            if c=='\\' and i+1<n: m[i+1]=0; i+=2; continue
            if c=="'": state=0
            i+=1; continue
    return m

def find_matching(s, pos, open_ch, close_ch, mask):
    depth=0; i=pos; n=len(s)
    while i<n:
        if mask[i]:
            c=s[i]
            if c==open_ch: depth+=1
            elif c==close_ch:
                depth-=1
                if depth==0: return i
        i+=1
    return -1

class MethodInfo:
    __slots__ = ('name','ret_type','start','brace_open','end')
    def __init__(self, name, ret_type, start, brace_open, end):
        self.name=name; self.ret_type=ret_type; self.start=start; self.brace_open=brace_open; self.end=end

def build_method_index(s, mask):
    methods = []
    off = 0
    for line in s.splitlines(keepends=True):
        # masked version of line (comments/strings blanked)
        ml = ''.join(ch if mask[off+i] else ' ' for i,ch in enumerate(line))
        stripped = ml.strip()
        if stripped.endswith('{') and '(' in stripped and ')' in stripped:
            head = stripped[:-1].strip()
            # exclude control statements, class declarations, assignments, anonymous classes
            bad = head.startswith(('if ', 'if(', 'for ', 'for(', 'while ', 'while(', 'switch ', 'switch(', 'catch ', 'catch(', 'else', 'try', 'synchronized', 'do ', '}', '{'))
            if not bad and '=' not in head and ' new ' not in (' '+head+' ') and not re.search(r'\b(class|interface|enum)\b', head):
                # handle throws
                h = re.sub(r'\s+throws\s+[\w$., ]+$', '', head)
                if h.endswith(')'):
                    depth=0; op=-1
                    for k in range(len(h)-1, -1, -1):
                        if h[k]==')': depth+=1
                        elif h[k]=='(':
                            depth-=1
                            if depth==0: op=k; break
                    if op > 0:
                        pre = h[:op].strip()
                        toks = pre.split()
                        if len(toks) >= 2:
                            name = toks[-1]
                            ret_type = toks[-2]
                            # handle generic return type tokens maybe
                            if ret_type in ('public','private','protected','static','final','synchronized','abstract','native'):
                                ret_type = None
                            # find brace open offset in original line
                            bo = off + line.rfind('{')
                            # find matching close using mask
                            close = find_matching(s, bo, '{', '}', mask)
                            if close > bo:
                                methods.append(MethodInfo(name, ret_type, off + len(line) - len(line.lstrip()), bo, close))
        off += len(line)
    return methods

import bisect
def method_info_at(methods, pos):
    # methods sorted by brace_open; find innermost containing pos
    if not hasattr(method_info_at, '_cache') or method_info_at._cache[0] is not methods:
        methods_sorted = sorted(methods, key=lambda m: m.brace_open)
        method_info_at._cache = (methods, methods_sorted, [m.brace_open for m in methods_sorted])
    _, ms, starts = method_info_at._cache
    i = bisect.bisect_right(starts, pos) - 1
    cand = None
    while i >= 0:
        m = ms[i]
        if m.brace_open <= pos <= m.end:
            if cand is None or (m.end - m.brace_open) < (cand.end - cand.brace_open):
                cand = m
            # nested candidates may have earlier start; continue until start too far? brace_open sorted; keep checking a few
            # since methods can nest, innermost is the one with largest start that contains pos; since sorted by start, the first containing found scanning backwards is innermost
            if cand is not None and m.brace_open < pos and m.end >= pos:
                # first found from right is innermost; but multiple methods can start at same? continue only for same start
                pass
        i -= 1
        # cannot break based on start; but methods in file non-nested except classes methods? but methods don't nest except anonymous class methods inside method! anonymous class methods ARE nested and start later; first from right containing is innermost indeed.
        if cand is not None:
            break
    return cand

def enclosing_method_ret_type(s, pos, mask):
    mm = method_at(s, pos, mask)
    if not mm: return None
    hdr = mm[0].group(0)
    # token before method name is return type maybe generics; take part between modifiers and name
    name = mm[0].group(1)
    idx = hdr.find(name, hdr.find('(')-len(name)-5)
    # simpler regex
    m = re.search(r'([\w$<>\[\],.]+)\s+' + re.escape(name) + r'\s*\(', hdr)
    if m: return m.group(1).split()[-1]
    return None

def var_type(s, method_start, method_end, name, mask):
    sub = s[method_start:method_end]
    msub = mask[method_start:method_end]
    # search declarations: type name ; or , or = or )
    pat = re.compile(r'(?<![\w$.])(boolean|int|long|short|byte|char)\s+' + re.escape(name) + r'\b')
    for m in pat.finditer(sub):
        if msub[m.start()]: return m.group(1)
    # params
    pat2 = re.compile(r'\(\s*[^)]*\b(boolean|int|long|short|byte|char)\s+' + re.escape(name) + r'\b')
    for m in pat2.finditer(sub):
        if msub[m.start()]: return m.group(1)
    return None

_const_local_cache = {}
def const_locals_for_method(s, mask, mi):
    if mi is None: return {}
    key = (mi.start, mi.end)
    if key in _const_local_cache and _const_local_cache[key][0] is s:
        return _const_local_cache[key][1]
    text = s[mi.start:mi.end]
    mtext = mask[mi.start:mi.end]
    code = ''.join(ch if mtext[i] else ' ' for i,ch in enumerate(text))
    hdr_end = text.find('{') + 1
    header = code[:hdr_end] if hdr_end > 0 else ''
    writes = {}
    write_re = re.compile(r'(?<![\w$.])([A-Za-z_$][\w$]*)\s*(\+\+|--|\+?=|\-?=|\*=|/=|%=|&=|\|=|\^=)(?!=)')
    for m in write_re.finditer(code):
        name = m.group(1); op = m.group(2)
        # skip keywords
        if name in ('if','else','for','while','switch','return','new','throw','case','do','try','catch','finally','instanceof','synchronized'):
            continue
        # skip fields (handled by lookbehind .), but check header param names
        if re.search(r'(?<![\w$])' + re.escape(name) + r'(?![\w$])', header):
            writes.setdefault(name, None); continue
        if writes.get(name, True) is None:
            continue
        if op == '=':
            # find RHS until ; on same logical statement
            semi = code.find(';', m.end())
            if semi < 0: semi = len(code)
            rhs = code[m.end():semi].strip()
            mm = re.match(r'^\(?\s*(-?(?:0x[0-9a-fA-F]+|\d+))\s*\)?$', rhs)
            if mm:
                try:
                    val = int(mm.group(1), 0) & 0xffffffff
                except Exception:
                    val = None
            else:
                val = None
        else:
            val = None
        if name not in writes:
            writes[name] = val
        elif writes[name] != val:
            writes[name] = None
    res = {k:v for k,v in writes.items() if v is not None}
    _const_local_cache[key] = (s, res)
    return res

def subst_const_ast(ast, cmap):
    if not cmap: return ast
    k = ast[0]
    if k == 'id':
        name = ast[1]
        if name in cmap: return ('num', cmap[name])
        return ast
    if k == 'num': return ast
    if k == 'un': return ('un', ast[1], subst_const_ast(ast[2], cmap))
    if k == 'rot': return ('rot', ast[1], subst_const_ast(ast[2], cmap), subst_const_ast(ast[3], cmap))
    if k == 'bin': return ('bin', ast[1], subst_const_ast(ast[2], cmap), subst_const_ast(ast[3], cmap))
    if k == 'tern': return ('tern', subst_const_ast(ast[1], cmap), subst_const_ast(ast[2], cmap), subst_const_ast(ast[3], cmap))
    return ast

def format_for_method(expr_str, ret_type, var_t, candidate_bool):
    # expr_str is simplified candidate or int expression
    if ret_type == 'boolean':
        if candidate_bool or var_t == 'boolean':
            return expr_str
        else:
            if re.match(r'^[A-Za-z_$][\w$]*$', expr_str):
                return expr_str  # likely boolean var; type unknown
            return expr_str
    else:
        if var_t == 'boolean' and re.match(r'^[A-Za-z_$][\w$]*$', expr_str):
            return '(%s ? 1 : 0)' % expr_str
        return expr_str

# ---------------- transforms ----------------
ROT_CONST_RE = re.compile(r'Integer\s*\.\s*(rotateLeft|rotateRight)\s*\(\s*([-+0-9xXa-fA-F\s]+?)\s*,\s*([-+0-9xXa-fA-F\s]+?)\s*\)')

def replace_const_rotates(s):
    def repl(m):
        try:
            a = parse_expr(m.group(2)); b = parse_expr(m.group(3))
            a = const_fold(a); b = const_fold(b)
            if a[0] != 'num' or b[0] != 'num': return m.group(0)
            val = rotl(a[1], b[1]) if m.group(1)=='rotateLeft' else rotr(a[1], b[1])
            return str(s32(val))
        except Exception:
            return m.group(0)
    for _ in range(20):
        ns = ROT_CONST_RE.sub(repl, s)
        if ns == s: break
        s = ns
    return s

def simplify_returns(s, methods):
    # iterate return statements, parse expression, simplify
    mask = mask_code(s)
    out=[]; last=0; changed=False
    ret_re = re.compile(r'\breturn\s+(.+?);', re.S)
    var_cache = {}
    for m in ret_re.finditer(s):
        if not mask[m.start()]: continue
        expr = m.group(1).strip()
        if not re.search(r'Integer\.rotate|\^|>>>|~|\d{3,}', expr):
            continue
        if '(' in expr and 'Integer.rotate' not in expr:
            continue
        if any(ch in expr for ch in '"\''):
            continue
        if re.search(r'\.[A-Za-z_$]', re.sub(r'Integer\s*\.\s*rotate(?:Left|Right)', 'ROT', expr)):
            continue
        try:
            mi = method_info_at(methods, m.start())
            cmap = const_locals_for_method(s, mask, mi)
            ast = parse_expr(expr)
            ast = subst_const_ast(ast, cmap)
            folded = const_fold(ast)
            simp = simplify_ast(folded)
            if simp is None: continue
            if simp == expr: continue
            ids,bools = collect_ids(folded)
            cand_bool = simp in bools
            ret_type = mi.ret_type if mi else None
            var_t = None
            if mi and re.match(r'^[A-Za-z_$][\w$]*$', simp):
                key = (mi.start, simp)
                if key in var_cache: var_t = var_cache[key]
                else:
                    var_t = var_type(s, mi.start, mi.end, simp, mask)
                    var_cache[key] = var_t
            new_expr = format_for_method(simp, ret_type, var_t, cand_bool)
            if ret_type == 'boolean' and re.fullmatch(r'-?\d+', new_expr):
                new_expr = 'true' if int(new_expr) != 0 else 'false'
            if new_expr != expr:
                out.append(s[last:m.start()])
                out.append('return ' + new_expr + ';')
                last = m.end()
                changed = True
        except ParseError:
            continue
        except Exception:
            continue
    out.append(s[last:])
    return ''.join(out), changed

def parse_switch_body(body):
    # returns list of (case_label, statements list) or None if unsupported
    # body excludes outer braces
    lines = body
    # split into case sections by regex on code mask
    mask = mask_code(body)
    case_re = re.compile(r'(?m)^\s*(?:case\s+(-?\d+|[-+]?(?:0x)?[0-9a-fA-F]+)\s*:|default\s*:)')
    matches = list(case_re.finditer(body))
    if not matches: return None
    sections = []
    for idx, m in enumerate(matches):
        lab = m.group(1) if m.group(1) else 'default'
        start = m.end()
        end = matches[idx+1].start() if idx+1 < len(matches) else len(body)
        stmt_text = body[start:end]
        # split statements by semicolons / break;
        stmts = []
        smask = mask_code(stmt_text)
        pos = 0
        for sm in re.finditer(r';', stmt_text):
            if not smask[sm.start()]: continue
            st = stmt_text[pos:sm.start()].strip()
            pos = sm.end()
            if not st: continue
            if st == 'break': continue
            if st.startswith('//'): continue
            stmts.append(st)
        rest = stmt_text[pos:].strip()
        if rest and not rest.startswith('//') and not rest.startswith('/*'):
            # trailing without ; (could be break line leftover); ignore 'break'
            if rest != 'break': 
                if not rest.startswith('break'):
                    stmts.append(rest)
        sections.append((lab, stmts))
    return sections

def local_const_snapshots(s, mask):
    """Run a small forward constant tracker over simple Java statements.
    Returns {line_start_offset: const_map} at each line starting a switch()."""
    snapshots = {}
    gconsts = global_int_consts(s)
    stack = [ [dict(gconsts), set()] ]
    off = 0
    for line in s.splitlines(keepends=True):
        mline = ''.join(ch if mask[off+i] else ' ' for i,ch in enumerate(line))
        stripped = mline.strip()
        if stripped.startswith('switch') and '(' in stripped:
            snapshots[off] = dict(stack[-1][0])
        # method start resets local constants (but keep globals)
        is_method = False
        if ('{' in mline and '(' in mline and ')' in mline and
                re.match(r'^(?:public|private|protected|static|final|abstract|native|synchronized|default)\s', stripped) and
                not stripped.startswith(('if ', 'if(', 'for ', 'for(', 'while ', 'while(', 'switch ', 'switch(', 'catch ', 'catch(', 'else', 'try', 'do ', 'synchronized')) and
                not re.search(r'\b(class|interface|enum)\b', stripped) and '=' not in stripped.split('{')[0]):
            stack = [ [dict(gconsts), set()] ]
            is_method = True
        # process braces in order; if line has control block we don't track inline assignments
        has_brace = '{' in mline or '}' in mline
        if not is_method:
            if has_brace:
                # process closing braces then opening braces
                for ch in mline:
                    if ch == '}':
                        if len(stack) > 1:
                            child_consts, child_mod = stack.pop()
                            parent_consts, parent_mod = stack[-1]
                            for name in child_mod:
                                parent_consts.pop(name, None)
                    elif ch == '{':
                        parent_consts, parent_mod = stack[-1]
                        stack.append([dict(parent_consts), set()])
            else:
                cur_consts, cur_mod = stack[-1]
                st = stripped
                if st and not st.startswith(('//', '/*', '*', 'return', 'throw')):
                    # simple const declaration/assignment
                    mm = re.match(r'^(?:final\s+)?(?:(?:int|short|byte|long|char)\s+)?([A-Za-z_$][\w$]*)\s*=\s*(-?(?:0x[0-9a-fA-F]+|\d+))\s*;$', st)
                    if mm:
                        # ensure single assignment, not == or method call
                        try:
                            cur_consts[mm.group(1)] = int(mm.group(2), 0) & 0xffffffff
                            cur_mod.add(mm.group(1))
                        except Exception:
                            pass
                    else:
                        mw = re.match(r'^(?:final\s+)?(?:[\w$<>\[\],.?]+\s+)?([A-Za-z_$][\w$]*)\s*(?:\+?=|\-?=|\*=|/=|%=|&=|\|=|\^=)', st)
                        if mw:
                            name = mw.group(1)
                            cur_consts.pop(name, None)
                            cur_mod.add(name)
        off += len(line)
    return snapshots

def try_switch_edit(s, m, mask, methods, snapshots=None):
    pos = m.end()-1
    pclose = find_matching(s, pos, '(', ')', mask)
    if pclose < 0: return None
    j = pclose+1
    while j < len(s) and s[j].isspace(): j += 1
    if j >= len(s) or s[j] != '{': return None
    brace_close = find_matching(s, j, '{', '}', mask)
    if brace_close < 0: return None
    body = s[j+1:brace_close]
    sections = parse_switch_body(body)
    if not sections: return None
    after = s[brace_close+1:]
    ma = re.match(r'\s*return\s+(.+?);', after, re.S)
    trail_ast = None; trail_end = None
    if ma:
        try:
            trail_ast = parse_expr(ma.group(1).strip())
        except Exception:
            trail_ast = None
        trail_end = brace_close+1+ma.end()
    mi0 = method_info_at(methods, m.start())
    cmap = dict(const_locals_for_method(s, mask, mi0))
    if snapshots is not None:
        line_start = s.rfind('\n', 0, m.start()) + 1
        # find snapshot key <= m.start() and same line or near preceding switch line
        snap = snapshots.get(line_start)
        if snap is None:
            # switch might not begin line (nested/compact) - find nearest prior line snapshot
            cand = [k for k in snapshots if k <= m.start()]
            if cand:
                snap = snapshots[max(cand)]
        if snap:
            cmap.update(snap)
    cmap.update(preceding_consts(s, mask, m.start()))
    branch_asts = []
    ok = True
    for lab, stmts in sections:
        if not stmts:
            ok = False; break
        env_ast = {}
        ret_ast = None
        for st in stmts:
            if st.startswith('return '):
                try: ret_ast = parse_expr(st[len('return '):].strip())
                except Exception: ok=False; break
                break
            else:
                ma2 = re.match(r'^([A-Za-z_$][\w$]*)\s*=\s*(.+)$', st, re.S)
                if not ma2:
                    ok = False; break
                try:
                    env_ast[ma2.group(1)] = parse_expr(ma2.group(2).strip())
                except Exception:
                    ok = False; break
        if not ok: break
        if ret_ast is None:
            if trail_ast is None:
                ok = False; break
            ret_ast = expand_env_ast(trail_ast, env_ast)
        elif env_ast:
            ret_ast = expand_env_ast(ret_ast, env_ast)
        ret_ast = const_fold(subst_const_ast(ret_ast, cmap))
        branch_asts.append(ret_ast)
    if not ok or not branch_asts: return None
    all_ids=set(); all_bools=set()
    for ba in branch_asts:
        ii,bb = collect_ids(ba)
        all_ids |= ii; all_bools |= bb
    samples = sample_values(all_ids, all_bools, 16)
    try:
        vals = []
        for ba in branch_asts:
            vals.append([eval_ast(ba, env) for env in samples])
        if not all(v == vals[0] for v in vals):
            return None
    except Exception:
        return None
    const_vals = set()
    try:
        for ba in branch_asts:
            for env in samples:
                const_vals.add(eval_ast(ba, env))
        all_const_equal = len(const_vals) == 1
    except Exception:
        all_const_equal = False
    cand = None
    if all_const_equal:
        const_val = next(iter(const_vals))
        mi_c = method_info_at(methods, m.start())
        rt = mi_c.ret_type if mi_c else None
        if rt == 'boolean':
            out_expr = 'true' if const_val != 0 else 'false'
        else:
            out_expr = str(s32(const_val))
        consume_end = brace_close+1
        if ma and s[brace_close+1:brace_close+1+ma.start()].strip()=='':
            consume_end = trail_end
        return (m.start(), consume_end, 'return ' + out_expr + ';')
    for ba in branch_asts:
        ii,_ = collect_ids(ba)
        for cid in sorted(ii):
            try:
                okc = True
                for env in samples:
                    if eval_ast(('id',cid), env) != eval_ast(branch_asts[0], env):
                        okc=False; break
                if okc:
                    cand = cid; break
            except Exception:
                pass
        if cand: break
    if not cand:
        try:
            selast = const_fold(parse_expr(s[m.end():pclose].strip()))
            ii,bb = collect_ids(selast)
            for cid in sorted(ii):
                try:
                    okc = True
                    for env in samples:
                        if eval_ast(('id',cid), env) != eval_ast(branch_asts[0], env):
                            okc=False; break
                    if okc:
                        cand = cid; break
                except Exception: pass
        except Exception: pass
    if not cand: return None
    mi = method_info_at(methods, m.start())
    ret_type = mi.ret_type if mi else None
    var_t = None
    if mi:
        var_t = var_type(s, mi.start, mi.end, cand, mask)
    expr_out = format_for_method(cand, ret_type, var_t, cand in all_bools)
    consume_end = brace_close+1
    if ma and s[brace_close+1:brace_close+1+ma.start()].strip()=='':
        consume_end = trail_end
    return (m.start(), consume_end, 'return ' + expr_out + ';')

def simplify_switches(s, methods):
    mask = mask_code(s)
    snapshots = local_const_snapshots(s, mask)
    edits = []
    occupied = []
    for m in re.finditer(r'\bswitch\s*\(', s):
        if not mask[m.start()]: continue
        ed = try_switch_edit(s, m, mask, methods, snapshots)
        if ed:
            edits.append(ed)
    if not edits: return s, False
    # drop overlapping edits (keep first / outer)
    edits.sort(key=lambda e: e[0])
    filtered = []
    last_end = -1
    for ed in edits:
        if ed[0] < last_end:
            continue
        filtered.append(ed); last_end = ed[1]
    out = []
    last = 0
    for start, end, repl in filtered:
        out.append(s[last:start]); out.append(repl); last = end
    out.append(s[last:])
    return ''.join(out), True

def remove_empty_switches(s):
    mask = mask_code(s)
    out = []; last = 0
    for m in re.finditer(r'\bswitch\s*\(', s):
        if not mask[m.start()]: continue
        pclose = find_matching(s, m.end()-1, '(', ')', mask)
        if pclose < 0: continue
        j = pclose+1
        while j < len(s) and s[j].isspace(): j += 1
        if j >= len(s) or s[j] != '{': continue
        bclose = find_matching(s, j, '{', '}', mask)
        if bclose < 0: continue
        if s[j+1:bclose].strip() == '':
            # remove entire switch including surrounding whitespace line
            start = m.start()
            while start > 0 and s[start-1] in ' \t': start -= 1
            end = bclose+1
            # include trailing newline if line only contains switch
            line_start = s.rfind('\n', 0, start)+1
            if s[line_start:start].strip()=='':
                start = line_start
                if end < len(s) and s[end] == '\n': end += 1
            out.append(s[last:start]); last = end
    out.append(s[last:])
    return ''.join(out), len(out) > 2

def remove_unused_simple_locals(s):
    mask = mask_code(s)
    methods = build_method_index(s, mask)
    edits = []
    # find simple local declarations on their own line
    decl_re = re.compile(r'(?m)^([ \t]*)(?:char|int|short|byte|long|boolean|float|double|String)\s+([A-Za-z_$][\w$]*)(?:\s*=\s*[^;\n]+)?;[ \t]*\n')
    for m in decl_re.finditer(s):
        if not mask[m.start()]: continue
        name = m.group(2)
        mi = method_info_at(methods, m.start())
        if not mi: continue
        body = s[mi.start:mi.end]
        # count occurrences of name
        cnt = len(re.findall(r'(?<![\w$])' + re.escape(name) + r'(?![\w$])', body))
        if cnt == 1:
            # avoid removing if declaration is only statement? fine
            edits.append((m.start(), m.end(), ''))
    if not edits: return s, False
    out=[]; last=0
    for a,b,r in edits:
        out.append(s[last:a]); out.append(r); last=b
    out.append(s[last:])
    return ''.join(out), True

def global_int_consts(s):
    out = {}
    for m in re.finditer(r'\bstatic\s+final\s+(?:int|short|byte)\s+([A-Za-z_$][\w$]*)\s*=\s*(-?(?:0x[0-9a-fA-F]+|\d+))\s*;', s):
        try: out[m.group(1)] = int(m.group(2), 0) & 0xffffffff
        except Exception: pass
    return out

def fold_rotates_with_consts(s):
    mask = mask_code(s)
    gconsts = global_int_consts(s)
    lines = s.splitlines(keepends=True)
    off = 0
    out_lines = []
    consts = {}
    rot_re = re.compile(r'Integer\s*\.\s*(rotateLeft|rotateRight)\s*\(\s*([-\w$.]+)\s*,\s*([-\w$.]+)\s*\)')
    def num_of(tok, cmap):
        if re.fullmatch(r'-?(?:0x[0-9a-fA-F]+|\d+)', tok):
            return int(tok, 0) & 0xffffffff
        if tok in cmap: return cmap[tok]
        if '.' in tok:
            tail = tok.rsplit('.', 1)[-1]
            if tail in cmap: return cmap[tail]
        return None
    def repl_line(line, start_off):
        def repl(m):
            if not mask[start_off + m.start()]:
                return m.group(0)
            a = num_of(m.group(2), consts)
            b = num_of(m.group(3), consts)
            if a is None or b is None:
                return m.group(0)
            v = rotl(a, b) if m.group(1) == 'rotateLeft' else rotr(a, b)
            return str(s32(v))
        for _ in range(4):
            nl = rot_re.sub(repl, line)
            if nl == line: break
            line = nl
        return line
    for line in lines:
        stripped = line.strip()
        # reset local constant map on control-flow / block boundaries
        if any(tok in stripped for tok in ('{', '}', 'if (', 'for (', 'while (', 'switch (', 'case ', 'default:', 'try', 'catch', 'else', 'do ')):
            # still allow a pure assignment line containing no braces
            if not re.match(r'^(?:[A-Za-z_$][\w$]*\s*=\s*[^;{}]+;|(?:final\s+)?(?:int|short|byte|long|char)\s+[A-Za-z_$][\w$]*\s*=\s*[^;{}]+;)$', stripped):
                consts = dict(gconsts)
        new_line = repl_line(line, off)
        # update local consts for simple assignment/declaration lines
        m = re.match(r'^([ \t]*)(?:[A-Za-z_$][\w$]*\s+)?([A-Za-z_$][\w$]*)\s*=\s*(-?(?:0x[0-9a-fA-F]+|\d+))\s*;\s*$', new_line.rstrip('\n'))
        if m and mask[off + m.start(2)]:
            try: consts[m.group(2)] = int(m.group(3), 0) & 0xffffffff
            except Exception: pass
        else:
            # other assignment invalidates assigned variable in trivial case
            m2 = re.match(r'^[ \t]*(?:[A-Za-z_$][\w$]*\s+)?([A-Za-z_$][\w$]*)\s*=', new_line)
            if m2:
                consts.pop(m2.group(1), None)
        out_lines.append(new_line)
        off += len(line)
    return ''.join(out_lines)

def collapse_identical_branches(s):
    changed_any = False
    # block form with braces
    pat_block = re.compile(r'(?m)^([ \t]*)if\s*\(([^\n]*)\)[ \t]*\{[ \t]*\n[ \t]*([A-Za-z_$][\w$]*)\s*=\s*([^;\n]+);[ \t]*\n[ \t]*\}[ \t]*else[ \t]*\{[ \t]*\n[ \t]*\3\s*=\s*\4;[ \t]*\n[ \t]*\}[ \t]*\n?')
    # single-line form
    pat_line = re.compile(r'(?m)^([ \t]*)if\s*\(([^\n]*)\)\s*([A-Za-z_$][\w$]*)\s*=\s*([^;\n]+);[ \t]*else\s+\3\s*=\s*\4;[ \t]*\n?')
    for _ in range(10):
        ns = pat_block.sub(lambda m: f"{m.group(1)}{m.group(3)} = {m.group(4)};\n", s)
        ns = pat_line.sub(lambda m: f"{m.group(1)}{m.group(3)} = {m.group(4)};\n", ns)
        if ns == s: break
        changed_any = True
        s = ns
    return s, changed_any

def preceding_consts(s, mask, pos, limit_lines=60):
    start = s.rfind('\n', 0, pos)
    out = {}
    used = 0
    while start > 0 and used < limit_lines:
        prev = s.rfind('\n', 0, start)
        if prev < 0: prev = 0
        line = s[prev+1:start]
        lstart = prev+1
        st = line.strip()
        if not st or st.startswith(('//', '/*', '*')):
            start = prev; used += 1; continue
        if not mask[lstart + (len(line)-len(line.lstrip()))]:
            start = prev; used += 1; continue
        m = re.match(r'^(?:final\s+)?(?:(?:int|short|byte|long|char)\s+)?([A-Za-z_$][\w$]*)\s*=\s*(-?(?:0x[0-9a-fA-F]+|\d+))\s*;$', st)
        if m:
            name = m.group(1)
            if name not in out:
                try: out[name] = int(m.group(2), 0) & 0xffffffff
                except Exception: pass
            start = prev; used += 1; continue
        break
    return out

def process_file(p):
    s = p.read_text(encoding='utf-8', errors='ignore')
    orig = s
    s = replace_const_rotates(s)
    for _ in range(8):
        changed_any = False
        ns, ch = collapse_identical_branches(s)
        if ch:
            s = ns; changed_any = True
        ns = fold_rotates_with_consts(s)
        if ns != s:
            s = ns; changed_any = True
        mask = mask_code(s)
        methods = build_method_index(s, mask)
        ns, ch = simplify_switches(s, methods)
        if ch:
            s = ns; changed_any = True
        mask = mask_code(s)
        methods = build_method_index(s, mask)
        ns, ch = simplify_returns(s, methods)
        if ch:
            s = ns; changed_any = True
        ns, ch = remove_empty_switches(s)
        if ch:
            s = ns; changed_any = True
        mask = mask_code(s)
        methods = build_method_index(s, mask)
        ns, ch = remove_unused_simple_locals(s)
        if ch:
            s = ns; changed_any = True
        if not changed_any:
            break
    if s != orig:
        p.write_text(s, encoding='utf-8')
        return True
    return False

def main():
    if len(sys.argv) < 2:
        print('usage: java_opt.py <src_dir>'); return 1
    root = pathlib.Path(sys.argv[1])
    n=0; files=0
    for p in sorted(root.rglob('*.java')):
        if '/ai/onnxruntime/' in str(p): continue
        if process_file(p):
            files += 1
    print(f'java_opt: changed {files} files')
    return 0

if __name__ == '__main__':
    sys.exit(main())
