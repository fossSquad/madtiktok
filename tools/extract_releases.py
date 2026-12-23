#!/usr/bin/env python3
"""Extract + deobfuscate + normalize every MadTikTok release APK.

Runs tools/extract_mad.py for each release (in parallel with --jobs).
Usage:
  python3 tools/extract_releases.py [--apks DIR] [--out DIR] [--jadx PATH]
      [--only 1.3,4.3] [--jobs 4] [--force]
"""
import argparse, concurrent.futures, pathlib, subprocess, sys

TOOLS = pathlib.Path(__file__).resolve().parent
PROJECT = TOOLS.parent
DEFAULT_APKS = pathlib.Path.home() / 'Downloads' / 'AyuGram Desktop' / 'ChatExport_2026-12-23' / 'files'

RELEASES = [
    ('1.0', 'Madness-TT-Basic.apk', '46.5.42'),
    ('1.1', 'MadTikTok_v_1_1.apk', '46.8.41'),
    ('1.2', 'Mad_TikTok_v_1_2_Basic.apk', '46.8.41'),
    ('1.3', 'Mad_TikTok_v_1_3.apk', '46.8.41'),
    ('2.0', 'Mad_TikTok_v2_0_47_0_41.apk', '47.0.41'),
    ('2.1', 'Mad_TikTok_v2_1_47_1_41.apk', '47.1.41'),
    ('3.0.1', 'Madness_v3_0_1_47_2_41.apk', '47.2.41'),
    ('3.2', 'Madness_v3_2_0_47_2_41.apk', '47.2.41'),
    ('3.5', 'Madness_TikTok_3_5_0.apk', '47.2.41'),
    ('3.7', 'Madness_TikTok_3_7_0_Prod.apk', '47.4.41'),
    ('4.0', 'Madness_TikTok_4_0_0.apk', '47.5.15'),
    ('4.2', 'Madness_TikTok_4_2_0.apk', '47.5.15'),
    ('4.3', 'Madness_TikTok_4_3_0.apk', '47.7.1'),
    ('5.0', 'Madness_TikTok_5_0.apk', '48.0.3'),
]


def extract_one(version, apk, out, jadx, force, keep_going):
    src = out / version / 'src'
    if src.is_dir() and any(src.rglob('*.java')) and not force:
        return version, 'skip', ''
    log = out / f'{version}.log'
    cmd = [sys.executable, str(TOOLS / 'extract_mad.py'), '--apk', str(apk),
           '--out', str(out / version)]
    if jadx:
        cmd += ['--jadx', jadx]
    if keep_going:
        cmd += ['--keep-going']
    with log.open('w', encoding='utf-8') as fh:
        proc = subprocess.run(cmd, cwd=str(PROJECT), stdout=fh, stderr=subprocess.STDOUT)
    return version, ('done' if proc.returncode == 0 else 'failed'), str(log)


def main() -> int:
    ap = argparse.ArgumentParser(description=__doc__)
    ap.add_argument('--apks', type=pathlib.Path, default=DEFAULT_APKS)
    ap.add_argument('--out', type=pathlib.Path, default=PROJECT.parent / 'madtiktok-releases')
    ap.add_argument('--jadx', default='')
    ap.add_argument('--only', default='')
    ap.add_argument('--jobs', type=int, default=4)
    ap.add_argument('--force', action='store_true')
    ap.add_argument('--keep-going', action='store_true')
    args = ap.parse_args()
    only = set(args.only.split(',')) if args.only else None
    args.out.mkdir(parents=True, exist_ok=True)
    tasks = []
    for ver, name, tt in RELEASES:
        if only and ver not in only:
            continue
        apk = args.apks / name
        if not apk.is_file():
            print(f'[missing] {ver}: {apk}')
            continue
        tasks.append((ver, apk))
    failures = []
    with concurrent.futures.ThreadPoolExecutor(max_workers=max(1, args.jobs)) as ex:
        futs = [ex.submit(extract_one, ver, apk, args.out, args.jadx, args.force, args.keep_going)
                for ver, apk in tasks]
        for fut in concurrent.futures.as_completed(futs):
            ver, status, log = fut.result()
            print(f'[{status}] {ver} {log}', flush=True)
            if status == 'failed':
                failures.append(ver)
    if failures:
        print('failures:', ', '.join(sorted(failures)))
        return 1
    return 0


if __name__ == '__main__':
    sys.exit(main())
