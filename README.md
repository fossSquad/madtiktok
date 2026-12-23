# MadTikTok (reversed)

Deobfuscated and recovered Xposed module sources for the Mad TikTok
(Madness TikTok) releases by `welazyteam`.

The repository history contains 14 release commits, one per extracted APK
(1.0 through 5.0). Each release commit has subject `<mod version>-<TikTok version>`,
the original Telegram changelog as its message body, author/committer
`welazyteam <>`, and the Telegram post timestamp as author/commit date.
The release commits touch only `src/`.

## Repository layout

- `src/` — latest recovered source tree (5.0, package `me.lazy`), including
  `assets/xposed_init` and `proprietary/libmadnessmp3.so` (mod-owned native MP3
  wrapper, 5.0 only).
- `tools/` — extraction/deobfuscation pipeline and bundled smali/baksmali jars.
  See `tools/extract_mad.py`, `tools/extract_releases.py`,
  `tools/commit_releases.py`, and the stage scripts in `tools/`.
- `docs/restore-map.md` — reverse-engineering notes: APK layout, BlackVelvet /
  BlackWell obfuscation, rename map, library removal, per-release stats.
- `build.gradle.kts` — Gradle Java library compile setup. `compileOnly`
  dependencies provide Xposed API 82 and ONNX Runtime Android 1.16.3; an
  Android SDK platform jar is auto-discovered for `android.*` types.

## Requirements

- Python 3.10+ (standard library only)
- JDK (17+; JDK 21 tested)
- jadx 1.5.7 (`JADX=/path/to/jadx` or `--jadx`)
- Android SDK platform jar only for the optional Gradle compile check

## Usage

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

## Recovery pipeline

1. Pull only `assets/{plugengine,lspatch}/modules/mod.madness.x.apk` from the
   patched APK (never the TikTok host).
2. Disassemble module `classes.dex` with `baksmali`.
3. `deobf_smali.py` decrypts BlackVelvet/BlackWell strings, folds opaque
   switch/rotate/arithmetic control flow, inlines bridges, removes synthetic
   helpers/decryptors/junk fields, and reassembles a clean dex.
4. Decompile with jadx 1.5.7 (`--no-res`).
5. Post-process: `deobf_java.py`, `fix_backports.py`, `normalize_names.py`,
   `fix_support_classes.py`, `fix_placeholders.py`, `clean_jadx.py`,
   `find_unused_imports.py`, `check_balance.py`.
6. `check_artifacts.py` reports any remaining jadx/obfuscator traces.

## Build check

```bash
gradle compileJava
```

On systems without Gradle installed, use any Gradle 8+ wrapper/distribution.
`ANDROID_HOME`, `ANDROID_SDK_ROOT`, or `ANDROID_JAR` can point at the Android
SDK/platform jar; otherwise `~/Android/Sdk/platforms/android-*/android.jar`
is used when present.
