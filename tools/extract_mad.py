#!/usr/bin/env python3
"""Extract MadTikTok mod sources from a patched APK.

Pipeline:
  module   - pull assets/{plugengine,lspatch}/modules/mod.madness.x.apk from
             the outer APK (only the mod module is touched, not TikTok host)
  baksmali - disassemble module classes.dex
  deobf    - deobf_smali.py: decrypt BlackVelvet/BlackWell strings, fold opaque
             branches/switches, inline bridge wrappers, drop synthetic helpers
  assemble - rebuild a clean dex from optimized smali
  jadx     - decompile clean dex to Java
  post     - deobf_java.py, fix_backports.py, normalize_names.py,
             fix_support_classes.py, fix_placeholders.py, clean_jadx.py,
             find_unused_imports.py, check_balance.py

Usage:
  python3 tools/extract_mad.py --apk <mod.apk> --out <dir>
"""
import argparse, json, pathlib, shutil, subprocess, sys, zipfile

TOOLS = pathlib.Path(__file__).resolve().parent
PROJECT = TOOLS.parent
sys.path.insert(0, str(TOOLS))
import env  # noqa: E402


def run(cmd, cwd=None, check=True, capture=False):
    print('$', ' '.join(str(c) for c in cmd), flush=True)
    return subprocess.run([str(c) for c in cmd], cwd=cwd, check=check, text=True,
                          capture_output=capture)


def stage_module(apk: pathlib.Path, out: pathlib.Path):
    mod_dir = out / 'module'
    if mod_dir.exists():
        shutil.rmtree(mod_dir)
    mod_dir.mkdir(parents=True, exist_ok=True)
    with zipfile.ZipFile(apk) as z:
        names = z.namelist()
        candidates = [n for n in names if n.endswith('modules/mod.madness.x.apk')]
        if not candidates:
            raise SystemExit(f'ERROR: mod module APK not found in {apk}')
        # prefer plugengine > lspatch, deterministic
        candidates.sort(key=lambda n: (0 if 'plugengine' in n else 1, n))
        module_entry = candidates[0]
        module_bytes = z.read(module_entry)
        (mod_dir / 'mod.madness.x.apk').write_bytes(module_bytes)
        print(f'module: {module_entry} ({len(module_bytes)} bytes)')
        with zipfile.ZipFile(mod_dir / 'mod.madness.x.apk') as mz:
            for name in mz.namelist():
                if name.endswith('/'):
                    continue
                target = mod_dir / name
                target.parent.mkdir(parents=True, exist_ok=True)
                target.write_bytes(mz.read(name))
                print(f'  module entry: {name} ({mz.getinfo(name).file_size})')
    dex = mod_dir / 'classes.dex'
    if not dex.is_file():
        raise SystemExit('ERROR: module classes.dex missing')
    return dex


def stage_proprietary(apk: pathlib.Path, src: pathlib.Path):
    # mod-specific native library (5.0+: libmadnessmp3.so); host libs are skipped
    if not apk.is_file():
        return
    with zipfile.ZipFile(apk) as z:
        for name in z.namelist():
            if name.startswith('lib/') and name.endswith('/libmadnessmp3.so'):
                dst = src / 'proprietary' / pathlib.Path(name).name
                dst.parent.mkdir(parents=True, exist_ok=True)
                dst.write_bytes(z.read(name))
                print(f'extracted proprietary native lib: {name}')


def stage_assets(apk: pathlib.Path, module_dir: pathlib.Path, src: pathlib.Path):
    """Copy mod-owned assets into src/assets.

    Module assets (xposed_init, extra module files) come from the inner module
    APK; the patched outer APK also carries mod resources under assets/mds/**
    (fonts, icons, flags, ONNX model, sounds) which the module loads via the
    host AssetManager.  Host TikTok assets outside assets/mds are not copied.
    """
    assets_dst = src / 'assets'
    mod_assets = module_dir / 'assets'
    n = 0
    if mod_assets.is_dir():
        for p in sorted(mod_assets.rglob('*')):
            if p.is_file():
                rel = p.relative_to(mod_assets)
                dst = assets_dst / rel
                dst.parent.mkdir(parents=True, exist_ok=True)
                shutil.copy2(p, dst)
                n += 1
    mds = 0
    with zipfile.ZipFile(apk) as z:
        for name in sorted(z.namelist()):
            if name.startswith('assets/mds/') and not name.endswith('/'):
                rel = name[len('assets/'):]
                dst = assets_dst / rel
                dst.parent.mkdir(parents=True, exist_ok=True)
                dst.write_bytes(z.read(name))
                mds += 1
    if n or mds:
        print(f'extracted mod assets: module={n}, assets/mds={mds}')


def stage_jadx(dex: pathlib.Path, out: pathlib.Path, jadx: str):
    jadx_dir = out / 'jadx'
    if jadx_dir.exists():
        shutil.rmtree(jadx_dir)
    proc = subprocess.run([jadx, '-d', str(jadx_dir), '--no-res', str(dex)],
                          text=True, capture_output=True)
    (out / 'jadx.log').write_text(proc.stdout + '\n' + proc.stderr, encoding='utf-8')
    sources = jadx_dir / 'sources'
    count = sum(1 for _ in sources.rglob('*.java')) if sources.is_dir() else 0
    print(f'jadx: exit={proc.returncode}, java files={count}')
    if count == 0:
        raise SystemExit('ERROR: jadx produced no sources')
    return sources


def main() -> int:
    ap = argparse.ArgumentParser(description=__doc__)
    ap.add_argument('--apk', required=True, type=pathlib.Path)
    ap.add_argument('--out', required=True, type=pathlib.Path)
    ap.add_argument('--jadx', default='')
    ap.add_argument('--keep-going', action='store_true')
    args = ap.parse_args()

    java = env.java_path()
    if not java:
        print('ERROR: java not found'); return 1
    jadx = env.jadx_path(args.jadx, project=PROJECT)
    if not jadx:
        print('ERROR: jadx not found (set JADX or pass --jadx)'); return 1
    smali_jar = env.smali_jar()
    baksmali_jar = env.baksmali_jar()
    if not smali_jar or not baksmali_jar:
        print('ERROR: smali.jar / baksmali.jar not found in tools/bin'); return 1

    out = args.out.resolve()
    out.mkdir(parents=True, exist_ok=True)
    dex = stage_module(args.apk, out)

    smali_dir = out / 'smali'
    if smali_dir.exists():
        shutil.rmtree(smali_dir)
    run([java, '-jar', baksmali_jar, 'd', dex, '-o', smali_dir])

    run([sys.executable, TOOLS / 'deobf_smali.py', smali_dir])

    clean_dex = out / 'mod.dex'
    if clean_dex.exists():
        clean_dex.unlink()
    run([java, '-jar', smali_jar, 'assemble', smali_dir, '-o', clean_dex])

    sources = stage_jadx(clean_dex, out, str(jadx))
    src = out / 'src'
    if src.exists():
        shutil.rmtree(src)
    shutil.copytree(sources, src)
    # native mod library from the outer APK (5.0+)
    stage_proprietary(args.apk, src)
    # copy module assets and mod-owned outer assets/mds/**; normalize_names
    # rewrites xposed_init to the normalized entry class
    stage_assets(args.apk, out / 'module', src)

    post_chain = [
        (['deobf_java.py', str(src)], True),
        (['fix_backports.py', str(src)], True),
        (['normalize_names.py', str(src)], True),
        (['fix_support_classes.py', str(src)], True),
        (['fix_placeholders.py', str(src)], True),
        (['clean_jadx.py', '--apply', str(src)], True),
        (['find_unused_imports.py', str(src), '--remove'], True),
        (['check_balance.py', str(src)], True),
    ]
    for argv, needs in post_chain:
        run([sys.executable, TOOLS / argv[0]] + argv[1:], check=not args.keep_going)

    java_files = sorted(src.rglob('*.java'))
    print('=== extraction report ===')
    print(f'out: {out}')
    print(f'java files: {len(java_files)}')
    print(f'lines: {sum(len(p.read_text(encoding="utf-8", errors="ignore").splitlines()) for p in java_files)}')
    return 0


if __name__ == '__main__':
    sys.exit(main())
