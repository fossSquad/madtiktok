#!/usr/bin/env python3
"""Remove JADX unresolved-type placeholders (`?? var`) from sources."""
import pathlib, re, sys

def fix_text(t):
    t = re.sub(r'\?\?\s+(\w+)\s*=\s*(-?\d+)\s*;', r'int \1 = \2;', t)
    t = re.sub(r'\?\?\s+OfferLast\b', 'boolean OfferLast', t)
    t = re.sub(r'\?\?\s+Icon\b', 'View Icon', t)
    t = re.sub(r'\?\?\s+(\w+)\s*;', r'Object \1;', t)
    t = re.sub(r'\?\?\s+', 'Object ', t)
    return t

def main():
    if len(sys.argv) < 2:
        print('usage: fix_placeholders.py <src_dir>'); return 1
    root = pathlib.Path(sys.argv[1]); n = 0
    for p in sorted(root.rglob('*.java')):
        t = p.read_text(encoding='utf-8', errors='ignore')
        nt = fix_text(t)
        if nt != t:
            p.write_text(nt, encoding='utf-8'); n += 1
    print(f'fix_placeholders: fixed {n} files')
    return 0

if __name__ == '__main__':
    sys.exit(main())
