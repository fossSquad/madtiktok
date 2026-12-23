#!/usr/bin/env python3
"""Normalize package/class/artifact names in recovered MadTikTok sources.

- Moves all recovered classes into package me.lazy.
- Renames obfuscated/support names (Fp, LazyHEngine, MXHook, TuxToast, TagMap,
  WeakVals) and the older entry class MadnessX to MadnessXEngine.
- Removes jadx naming artifacts: AnonymousClassN, captured field val$X and
  outer-instance this$N fields, and jadx's iRotateLeft/iRotateRight locals.
- Drops now-redundant imports of the moved classes.
"""
import pathlib, re, shutil, sys

RENAMES = [
    ('MadnessX', 'MadnessXEngine'),
    ('Fp', 'HookTargets'),
    ('LazyHEngine', 'HookUtils'),
    ('MXHook', 'BaseHook'),
    ('TuxToast', 'ToastOverlay'),
    ('TagMap', 'ViewTagMap'),
    ('WeakVals', 'WeakValMap'),
]

def main():
    if len(sys.argv) < 2:
        print('usage: normalize_names.py <src_dir>')
        return 1
    src = pathlib.Path(sys.argv[1])
    # remove Maven-provided ONNX Runtime sources from the reversed tree
    onnx = src / 'ai' / 'onnxruntime'
    if onnx.exists():
        shutil.rmtree(onnx)
    # remove now-empty ai dir if present
    ai = src / 'ai'
    if ai.exists() and not any(ai.iterdir()):
        ai.rmdir()
    files = sorted(src.rglob('*.java'))
    new_dir = src / 'me' / 'lazy'
    new_dir.mkdir(parents=True, exist_ok=True)
    moved = {}
    for p in files:
        stem = p.stem
        for old, new in RENAMES:
            if stem == old or stem.startswith(old + '$'):
                stem = new + stem[len(old):]
                break
        dst = new_dir / (stem + '.java')
        if dst.exists() and dst != p and dst not in moved.values():
            print('WARN duplicate target', dst, p)
        moved[p] = dst
    # rewrite contents before moving (need all file contents for reference check)
    texts = {}
    for p in files:
        t = p.read_text(encoding='utf-8', errors='ignore')
        texts[p] = t
    for p, dst in moved.items():
        p.unlink()
    # process texts
    out_texts = {}
    for p, t in texts.items():
        # package/import cleanup
        t = re.sub(r'(?m)^package\s+[\w.]+;', 'package me.lazy;', t)
        t = re.sub(r'(?m)^import\s+(?:mod\.x|me\.lazy)(?:\.[\w$]+)*;\s*\n', '', t)
        # package prefixes in strings/comments
        t = t.replace('mod.x.', 'me.lazy.')
        t = re.sub(r'\bme\.lazy\.XEngine\.(?:collections|diagnostics)\.', 'me.lazy.', t)
        # class renames (word-boundary; skip already renamed)
        for old, new in RENAMES:
            t = re.sub(r'\b' + re.escape(old) + r'\b', new, t)
        # jadx naming artifacts
        t = re.sub(r'\bAnonymousClass(\d+)\b', r'Anon\1', t)
        t = re.sub(r'\bthis\$(\d+)\b', r'outerInstance\1', t)
        t = re.sub(r'\bval\$([A-Za-z_$][\w$]*)', r'captured_\1', t)
        t = re.sub(r'\biRotate(Right|Left)(\d*)\b', r'rotated\1\2', t)
        t = re.sub(r'\bi(Int|Long|Float|Double|Boolean|Char)Value\b',
                   lambda m: m.group(1).lower() + 'Value', t)
        out_texts[p] = t
    # detect unused empty HookTargets class (Fp in 5.0 is empty and unimported)
    hooktargets_path = next((p for p in out_texts if p.stem == 'Fp'), None)
    if hooktargets_path is not None:
        t = out_texts[hooktargets_path]
        body = re.sub(r'/\*.*?\*/', '', t, flags=re.S)
        refs = 0
        for q, v in out_texts.items():
            if q == hooktargets_path: continue
            v_nostr = re.sub(r'"(?:[^"\\]|\\.)*"', '""', v)
            refs += len(re.findall(r'\bHookTargets\b', v_nostr))
        # after removing the class declaration and private constructor, nothing else should remain
        stripped = re.sub(r'package\s+[\w.]+;', '', body)
        stripped = re.sub(r'public\s+final\s+class\s+HookTargets\s*\{', '', stripped)
        stripped = re.sub(r'private\s+HookTargets\s*\(\s*\)\s*\{\s*\}', '', stripped)
        stripped = stripped.replace('}', '').strip()
        if refs == 0 and not stripped:
            del out_texts[hooktargets_path]
            print('normalize_names: dropped empty unused Fp/HookTargets class')
    # write to new destinations
    for p, t in out_texts.items():
        if p in moved:
            dst = moved[p]
        else:
            dst = new_dir / p.name
        dst.parent.mkdir(parents=True, exist_ok=True)
        dst.write_text(t, encoding='utf-8')
    # clean up old empty package dirs
    for d in [src / 'mod', src / 'me' / 'lazy' / 'XEngine']:
        if d.exists():
            shutil.rmtree(d, ignore_errors=True)
    # update xposed_init asset if present
    xi = src / 'assets' / 'xposed_init'
    if xi.parent.exists():
        xi.parent.mkdir(parents=True, exist_ok=True)
        xi.write_text('me.lazy.MadnessXEngine\n', encoding='utf-8')
    print(f'normalize_names: moved/wrote {len(out_texts)} files into {new_dir}')
    return 0

if __name__ == '__main__':
    sys.exit(main())
