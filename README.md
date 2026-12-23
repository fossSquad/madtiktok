# MadTikTok (reversed)

deobfuscated and recovered sources for the madness tiktok by `welazyteam`.

made with deepseek v4.1 flash in 5 hours

## aislop use guide

### Requirements

- Python 3.10+ (standard library only)
- JDK (17+; JDK 21 tested)
- jadx 1.5.7 (`JADX=/path/to/jadx` or `--jadx`)
- Android SDK platform jar only for the optional Gradle compile check

### Usage

```bash
# one APK
python3 tools/extract_mad.py --apk /path/to/Madness_TikTok_5_0.apk \
    --out /tmp/mad-5.0 --jadx /path/to/jadx

# all releases
python3 tools/extract_releases.py --apks "/path/to/ChatExport/files" \
    --out /tmp/madtiktok-releases --jadx /path/to/jadx --jobs 2

# rebuild the release git history from extracted releases
python3 tools/commit_releases.py --repo . --releases /tmp/madtiktok-releases
```

### Build check

```bash
gradle compileJava
```
