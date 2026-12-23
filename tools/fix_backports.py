#!/usr/bin/env python3
"""Replace D8 $$ExternalSyntheticBackport* classes with one readable helper.

D8 desugars Java 8 library APIs (Long.divideUnsigned, Long.remainderUnsigned,
Long.parseUnsignedLong, String.join) into synthetic classes.  This script
classifies each synthetic class, deletes the synthetic files, creates
Backports.java in the same package and rewrites call sites to it.
"""
import pathlib, re, sys

BACKPORTS = {
    'divideUnsigned': '''    public static long divideUnsigned(long dividend, long divisor) {
        if (divisor < 0) {
            return (dividend ^ Long.MIN_VALUE) < (divisor ^ Long.MIN_VALUE) ? 0L : 1L;
        }
        if (dividend >= 0) {
            return dividend / divisor;
        }
        long quotient = ((dividend >>> 1) / divisor) << 1;
        long remainder = dividend - (quotient * divisor);
        return quotient + ((remainder ^ Long.MIN_VALUE) < (divisor ^ Long.MIN_VALUE) ? 0L : 1L);
    }
''',
    'remainderUnsigned': '''    public static long remainderUnsigned(long dividend, long divisor) {
        if (divisor < 0) {
            return (dividend ^ Long.MIN_VALUE) < (divisor ^ Long.MIN_VALUE) ? dividend : dividend - divisor;
        }
        if (dividend >= 0) {
            return dividend % divisor;
        }
        long quotient = dividend - ((((dividend >>> 1) / divisor) << 1) * divisor);
        if ((quotient ^ Long.MIN_VALUE) < (divisor ^ Long.MIN_VALUE)) {
            divisor = 0;
        }
        return quotient - divisor;
    }
''',
    'parseUnsignedLong': '''    public static long parseUnsignedLong(CharSequence s, int beginIndex, int endIndex, int radix) {
        int length = endIndex - beginIndex;
        if (length == 0) {
            throw new NumberFormatException("empty string");
        }
        if (radix < 2 || radix > 36) {
            throw new NumberFormatException("illegal radix: " + radix);
        }
        long radixLong = radix;
        long max = divideUnsigned(-1L, radixLong);
        int pos = (s.charAt(beginIndex) != '+' || length <= 1) ? beginIndex : beginIndex + 1;
        long result = 0;
        long limit = 0;
        while (pos < endIndex) {
            int digit = Character.digit(s.charAt(pos), radix);
            if (digit == -1) {
                throw new NumberFormatException(s.toString());
            }
            if (result < limit || result > max
                    || (result == max && digit > (int) remainderUnsigned(-1L, radixLong))) {
                throw new NumberFormatException("Too large for unsigned long: " + s);
            }
            result = (result * radixLong) + digit;
            pos++;
            limit = 0;
        }
        return result;
    }
''',
    'join': '''    public static String join(CharSequence delimiter, Iterable<?> elements) {
        if (delimiter == null) {
            throw new NullPointerException("delimiter");
        }
        StringBuilder sb = new StringBuilder();
        java.util.Iterator<?> it = elements.iterator();
        if (it.hasNext()) {
            while (true) {
                sb.append((CharSequence) it.next());
                if (!it.hasNext()) {
                    break;
                }
                sb.append(delimiter);
            }
        }
        return sb.toString();
    }
''',
}

def classify(text):
    if 'StringBuilder' in text and 'Iterable' in text:
        return 'join'
    if 'parseUnsignedLong' in text or 'NumberFormatException' in text:
        return 'parseUnsignedLong'
    if re.search(r'long\s+\w+\s*\(long\s+\w+,\s*long\s+\w+\)', text):
        if '<< 1' in text or '% divisor' in text or '% j2' in text:
            # distinguish remainder vs divide
            if re.search(r'%\s*\w+', text) and 'return j3 - j2' in text:
                return 'remainderUnsigned'
            if re.search(r'%\s*\w+', text) and 'return quotient - divisor' in text:
                return 'remainderUnsigned'
            # detect by exact body
            if re.search(r'\breturn\s+\w+\s*-\s*\(', text) or 'j3 - j2' in text or 'result - divisor' in text:
                return 'remainderUnsigned'
            if 'return j3 +' in text:
                return 'divideUnsigned'
            if 'return quotient +' in text:
                return 'divideUnsigned'
            # fallback: body containing standalone '%' operator
            if re.search(r'(?<![/*])%(?![=*])', text):
                return 'remainderUnsigned'
            return 'divideUnsigned'
    return None

def main():
    if len(sys.argv) < 2:
        print('usage: fix_backports.py <src_dir>')
        return 1
    root = pathlib.Path(sys.argv[1])
    files = sorted(root.rglob('*.java'))
    mapping = {}
    packages = set()
    remove = []
    for p in files:
        if '$$ExternalSyntheticBackport' not in p.name:
            continue
        text = p.read_text(encoding='utf-8', errors='ignore')
        pm = re.search(r'^package\s+([\w.]+);', text, re.M)
        pkg = pm.group(1) if pm else ''
        cls = p.stem
        kind = classify(text)
        if kind is not None:
            mapping[cls] = kind
            packages.add(pkg)
        remove.append(p)
    if not mapping:
        print('fix_backports: nothing to do')
        return 0
    # rewrite call sites
    changed_files = 0
    for p in files:
        if p in remove:
            continue
        text = p.read_text(encoding='utf-8', errors='ignore')
        new = text
        for cls, kind in mapping.items():
            pat = re.compile(r'(?<![\w$])(?:[\w.]+\.)?' + re.escape(cls) + r'\s*\.\s*m\s*\(')
            new = pat.sub('Backports.' + kind + '(', new)
        if new != text:
            p.write_text(new, encoding='utf-8')
            changed_files += 1
    # delete synthetic files
    for p in remove:
        p.unlink()
    # write Backports.java in each package (only one package per mod)
    for pkg in packages:
        pkg_dir = root
        for part in pkg.split('.'):
            pkg_dir = pkg_dir / part
        pkg_dir.mkdir(parents=True, exist_ok=True)
        methods = []
        for name in ('divideUnsigned', 'remainderUnsigned', 'parseUnsignedLong', 'join'):
            if name in mapping.values():
                methods.append(BACKPORTS[name])
        content = 'package ' + pkg + ';\n\n/** Java 8 unsigned/join API backports used by the mod. */\npublic final class Backports {\n    private Backports() {\n    }\n\n' + '\n'.join(methods) + '}\n'
        (pkg_dir / 'Backports.java').write_text(content, encoding='utf-8')
    print(f'fix_backports: removed {len(remove)} synthetic files, rewrote {changed_files} files, helpers: {sorted(set(mapping.values()))}')
    return 0

if __name__ == '__main__':
    sys.exit(main())
