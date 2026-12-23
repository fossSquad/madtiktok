#!/usr/bin/env python3
"""Report leftover jadx/obfuscator artifacts in recovered sources."""
import pathlib, re, sys

PATTERNS = {
    'JADX comments': r'JADX',
    'synthetic markers': r'/\*\s*synthetic\s*\*/|\$\$ExternalSynthetic',
    'AnonymousClass names': r'\bAnonymousClass\d+\b',
    'captured fields': r'\b(?:this|val)\$',
    'obfuscator names': r'\b(?:bv\$|BW\$|BV\$|hwjonako|vesvfrtk|rfbqwofu)',
    'Integer.rotate calls': r'\bInteger\.rotate(?:Left|Right)\s*\(',
    'opaque switch & 3': r'switch\s*\([^\n]*&\s*3\s*\)',
    'unresolved ?? types': r'\?\?\s+\w',
}

def main():
    if len(sys.argv) < 2:
        print('usage: check_artifacts.py <src_dir>'); return 1
    root = pathlib.Path(sys.argv[1])
    files = sorted(root.rglob('*.java'))
    bad = 0
    for name, pat in PATTERNS.items():
        hits = []
        rx = re.compile(pat)
        for p in files:
            for i, line in enumerate(p.read_text(encoding='utf-8', errors='ignore').splitlines(), 1):
                if rx.search(line):
                    hits.append((p, i))
        print(f'{name}: {len(hits)}')
        if hits and name in ('JADX comments', 'synthetic markers', 'AnonymousClass names', 'obfuscator names'):
            for p, i in hits[:5]:
                print(f'  {p}:{i}')
        if hits:
            bad += 1
    print(f'files: {len(files)}')
    return 0

if __name__ == '__main__':
    sys.exit(main())
