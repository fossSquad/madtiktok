#!/usr/bin/env python3
"""Build the per-version src/ history from extracted release trees.

Each release is committed with:
  subject: <mod version>-<TikTok version>   (e.g. 3.5-47.2.41)
  body:    the release Telegram post (changelog)
  author/committer: welazyteam <>  (no email)
  dates:   the release post timestamp (UTC)
Only src/ is written/committed in these release commits.

Usage:
  python3 tools/commit_releases.py --repo . --releases DIR
      [--export result.json] [--only 1.3] [--dry-run]
"""
import argparse, json, os, pathlib, shutil, subprocess, sys

TOOLS = pathlib.Path(__file__).resolve().parent
PROJECT = TOOLS.parent
DEFAULT_EXPORT = pathlib.Path.home() / 'Downloads' / 'AyuGram Desktop' / 'ChatExport_2026-12-23' / 'result.json'

RELEASES = [
    ('1.0', '46.5.42', 7),
    ('1.1', '46.8.41', 18),
    ('1.2', '46.8.41', 26),
    ('1.3', '46.8.41', 37),
    ('2.0', '47.0.41', 57),
    ('2.1', '47.1.41', 70),
    ('3.0.1', '47.2.41', 116),
    ('3.2', '47.2.41', 120),
    ('3.5', '47.2.41', 126),
    ('3.7', '47.4.41', 132),
    ('4.0', '47.5.15', 137),
    ('4.2', '47.5.15', 143),
    ('4.3', '47.7.1', 151),
    ('5.0', '48.0.3', 159),
]


def run(cmd, cwd=None, env=None, check=True, capture=True):
    print('$', ' '.join(str(c) for c in cmd), flush=True)
    return subprocess.run([str(c) for c in cmd], cwd=cwd, env=env, check=check,
                          text=True, capture_output=capture)


def load_posts(export_path):
    data = json.loads(pathlib.Path(export_path).read_text(encoding='utf-8'))
    posts = {}
    for m in data.get('messages', []):
        if m.get('type') != 'message':
            continue
        t = m.get('text', '')
        if isinstance(t, list):
            t = ''.join(x if isinstance(x, str) else x.get('text', '') for x in t)
        posts[m.get('id')] = (m.get('date', ''), t.strip())
    return posts


def main() -> int:
    ap = argparse.ArgumentParser(description=__doc__)
    ap.add_argument('--repo', type=pathlib.Path, default=PROJECT)
    ap.add_argument('--releases', type=pathlib.Path, default=PROJECT.parent / 'madtiktok-releases')
    ap.add_argument('--export', type=pathlib.Path, default=DEFAULT_EXPORT)
    ap.add_argument('--only', default='')
    ap.add_argument('--dry-run', action='store_true')
    args = ap.parse_args()
    repo = args.repo.resolve()
    if not (repo / '.git').is_dir():
        print(f'ERROR: {repo} is not a git repo'); return 1
    posts = load_posts(args.export)
    only = set(args.only.split(',')) if args.only else None
    for ver, tt, mid in RELEASES:
        if only and ver not in only:
            continue
        src = args.releases / ver / 'src'
        if not src.is_dir() or not any(src.rglob('*.java')):
            print(f'[missing] {ver}: {src}')
            continue
        date_raw, text = posts.get(mid, ('', ''))
        if not date_raw:
            print(f'WARN: no export post id {mid} for {ver}')
        date = date_raw + '+00:00' if date_raw and '+' not in date_raw and date_raw[-1] != 'Z' else date_raw
        subject = f'{ver}-{tt}'
        body = text.strip()
        if args.dry_run:
            print(f'[dry] {subject} @ {date}: {body[:100]!r}')
            continue
        # replace repo/src with this release tree
        target = repo / 'src'
        if target.exists():
            shutil.rmtree(target)
        shutil.copytree(src, target)
        run(['git', 'add', '-A', 'src'], cwd=repo, capture=False)
        msg = subject + '\n\n' + body + '\n'
        msg_file = repo / '.git' / 'COMMIT_MSG'
        msg_file.write_text(msg, encoding='utf-8')
        env = os.environ.copy()
        env['GIT_AUTHOR_NAME'] = 'welazyteam'
        env['GIT_AUTHOR_EMAIL'] = ''
        env['GIT_COMMITTER_NAME'] = 'welazyteam'
        env['GIT_COMMITTER_EMAIL'] = ''
        if date:
            env['GIT_AUTHOR_DATE'] = date
            env['GIT_COMMITTER_DATE'] = date
        cmd = ['git', '-c', 'commit.gpgsign=false', 'commit', '--allow-empty',
               '--cleanup=verbatim', '-F', str(msg_file)]
        res = run(cmd, cwd=repo, env=env, check=False, capture=True)
        if res.returncode != 0:
            print(res.stdout); print(res.stderr)
            return 1
        print(f'[commit] {subject} @ {date}')
    return 0


if __name__ == '__main__':
    sys.exit(main())
