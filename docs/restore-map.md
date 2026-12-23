# Restore map — Madness TikTok recovery notes

## 1. Module packaging and extraction scope

Each patched APK contains the whole vanilla TikTok host in
`assets/{lspatch,plugengine}/origin.apk` and a small Xposed module APK in
`assets/{lspatch,plugengine}/modules/mod.madness.x.apk`. Only the module is
reversed. Every release module is a single `classes.dex` (43 KB in 1.0, 2.97 MB
in 5.0) plus `assets/xposed_init`.

`tools/extract_mad.py` performs:

1. pull `modules/mod.madness.x.apk` → `classes.dex`
2. baksmali → `smali/`
3. `deobf_smali.py` on the smali tree
4. assemble clean dex with smali.jar
5. jadx 1.5.7 (`--no-res`) → Java source
6. `deobf_java.py`, `fix_backports.py`, `normalize_names.py`,
   `fix_support_classes.py`, `fix_placeholders.py`, `clean_jadx.py`,
   `find_unused_imports.py`, `check_balance.py`
7. copy mod assets: module `assets/**` (`xposed_init`, 3.5
   `mds/code-watermark.txt`) and outer APK `assets/mds/**` (mod fonts, icons,
   flags, sounds, `LazyAnnihilator.onnx`, etc.) → `src/assets/**`; copy
   outer `lib/*/libmadnessmp3.so` → `src/proprietary/`.

## 2. Obfuscation engines

| Releases | Engine marker | String decryptor | Identity padding | Bridge wrappers | Seed constants | Decoys |
|---|---|---|---|---|---|---|
| 1.0 | none | — | — | — | — | — |
| 1.1–3.5 | `BV$SECURED$MARK = "Code secured by BlackVelvet Engine."` | `bv$ve$dec$1` | `bv$mix$L1$*` | `bv$br$1$*` | `bv$seed$L1$*` | `BV$D1/D2/TR` throws, opaque rotate branches/switch blocks |
| 3.7–5.0 | `BW$SECURED$MARK = "Code secured by BlackWell Engine."` | per-class `<prefix>d<hex>_1` (5 structural variants) | `<prefix>m1_<hex>` | `<prefix>b1_<hex>` | `<prefix>s1_<hex>` | `BW$D1/D2/TR` throws, opaque rotate branches/switches, identity return arithmetic |

### BlackVelvet / BlackWell string decryptor

Every decryptor has signature `(String;IIIII)String` and implements a
self-contained UTF-16 char-array cipher using `Integer.rotateLeft/Right`.
`deobf_smali.py` parses the decryptor's smali and executes it in a small Python
Dalvik interpreter (only int ops, rotateLeft/Right, char arrays, String
`<init>([C)`/`toCharArray` are needed). Calls with inline constants are replaced
by `const-string`. Calls at merge points whose arguments are constant on every
incoming edge (e.g. localized strings built in if/else diamonds) are hoisted:
each predecessor edge assigns the decoded string to a liveness-safe temporary
register, and the call site becomes `move-object dst, tmp`. Conditional edges
use a generated trampoline block. For 1.2 all 2,519 string calls resolved; for
5.0 all 13,343 resolved with 81 merge-point hoists.

### Control-flow / constant obfuscation

`deobf_smali.py` runs a worklist dataflow over each method with CFG and
try/catch edges:
- folds int arithmetic, `const` propagation and `Integer.rotateLeft/Right`
  calls (including exception-handler state inherited from throwing sites);
- folds `if-*` on constants to `goto`/fallthrough, and `packed/sparse-switch`
  on constants to `goto`;
- removes unreachable instructions, dead catch handlers and unreferenced
  payloads; prunes unreachable labels;
- inlines bridge wrappers by remapping the call target and dropping the trailing
  key argument (choosing `invoke-static/range` when registers exceed v15);
- deletes all decryptor, bridge, identity-mix, seed and synthetic methods/fields
  (validated unreferenced; junk fields include `BV$/BW$`, `seed$`, `s1_<hex>`).

`deobf_java.py` handles remaining variable-dependent opaque identity constructs:
- constant folding of `Integer.rotateLeft/Right(<const>,<const>)`;
- method-wide/global + basic-block constant folding of locals and static final
  int constants;
- sampling-based identity proof for expressions/returns and opaque
  `switch (((x >>> k) ^ x ^ C) & 3)` blocks whose cases all compute the same
  value (including constant-only cases and false/true normalization);
- identical if/else assignment collapsing, empty opaque switch removal, unused
  local declaration removal.

### Names normalization

All recovered classes are flattened from `mod.x` / `me.lazy.XEngine.*` /
`me.lazy.*` into `package me.lazy`:

| Recovered | Normalized |
|---|---|
| `mod.x.MadnessX` / `me.lazy.MadnessXEngine` | `me.lazy.MadnessXEngine` |
| `Fp` / `mod.x.Fp` (`HookTargets` only when it has constants; empty in 5.0) | `me.lazy.HookTargets` (dropped in 5.0) |
| `LazyHEngine` | `me.lazy.HookUtils` |
| `MXHook` | `me.lazy.BaseHook` |
| `TuxToast` | `me.lazy.ToastOverlay` |
| `TagMap` | `me.lazy.ViewTagMap` |
| `WeakVals` | `me.lazy.WeakValMap` |
| `ExactCounters`, `LoadMonitor`, `SpeedLock`, `ViewDiagnostics`, `MadnessAlarmReceiver` | unchanged |

Jadx artifacts removed:
- `/* JADX ... */`, failure comments, provenance comments, raw smali dumps;
- `/** synthetic */` markers and synthetic bridge/backport files;
- `AnonymousClassN` → `AnonN`, `this$N` → `outerInstanceN`,
  `val$foo` → `captured_foo`, `iRotateRight`/`iRotateLeft`/`iIntValue` renamed;
- unused imports and local declarations removed; `src/assets/xposed_init`
  rewritten to `me.lazy.MadnessXEngine`.

### Mod-owned native library

`lib/arm64-v8a/libmadnessmp3.so` appears only in 5.0 (45 KB, unstripped). It is
not obfuscated: `strings` shows the JNI exports
`Java_me_lazy_MadnessXEngine_00024Mp3Export_{openEncoder,frameSamples,encodeFrame,flushEncoder,closeEncoder}`
and the bundled `shine_*` MP3 encoder symbols. It is copied to
`src/proprietary/libmadnessmp3.so` in the 5.0 tree.

### Maven-vendored libraries

- 5.0 bundled `ai.onnxruntime.*` (ONNX Runtime 1.16.3 Java API, including
  `BuildConfig`, `OrtSession`, `OnnxTensor`, providers). All 50 recovered
  ONNX source files are deleted from `src/`; `build.gradle.kts` depends on
  `com.microsoft.onnxruntime:onnxruntime-android:1.16.3`.
- Xposed API `de.robv.android.xposed.*` was never bundled in the module dex;
  declared compile-only in `build.gradle.kts` (`de.robv.android.xposed:api:82`).
- D8 synthetic backports in 4.0–5.0 replaced by `me.lazy.Backports`
  (`divideUnsigned`, `remainderUnsigned`, `parseUnsignedLong`, `join`).
- `ViewTagMap` / `WeakValMap` generics are rebuilt by `fix_support_classes.py`;
  jadx unresolved `??` placeholders are replaced by `fix_placeholders.py`.

## 3. Releases

| Version | TikTok version | APK filename | Telegram post (UTC) |
|---|---|---|---|
| 1.0 | 46.5.42 | `Madness-TT-Basic.apk` | 2026-08-25T19:57:22 |
| 1.1 | 46.8.41 | `MadTikTok_v_1_1.apk` | 2026-08-31T23:23:18 |
| 1.2 | 46.8.41 | `Mad_TikTok_v_1_2_Basic.apk` | 2026-09-05T18:31:04 |
| 1.3 | 46.8.41 | `Mad_TikTok_v_1_3.apk` | 2026-09-10T18:17:02 |
| 2.0 | 47.0.41 | `Mad_TikTok_v2_0_47_0_41.apk` | 2026-09-20T12:22:25 |
| 2.1 | 47.1.41 | `Mad_TikTok_v2_1_47_1_41.apk` | 2026-09-25T12:23:33 |
| 3.0.1 | 47.2.41 | `Madness_v3_0_1_47_2_41.apk` | 2026-10-01T03:59:37 |
| 3.2 | 47.2.41 | `Madness_v3_2_0_47_2_41.apk` | 2026-10-03T23:07:49 |
| 3.5 | 47.2.41 | `Madness_TikTok_3_5_0.apk` | 2026-10-05T12:01:19 |
| 3.7 | 47.4.41 | `Madness_TikTok_3_7_0_Prod.apk` | 2026-10-12T13:27:52 |
| 4.0 | 47.5.15 | `Madness_TikTok_4_0_0.apk` | 2026-10-26T11:18:10 |
| 4.2 | 47.5.15 | `Madness_TikTok_4_2_0.apk` | 2026-10-31T22:44:39 |
| 4.3 | 47.7.1 | `Madness_TikTok_4_3_0.apk` | 2026-11-09T16:00:26 |
| 5.0 | 48.0.3 | `Madness_TikTok_5_0.apk` | 2026-12-04T09:14:24 |

The export contains no 3.0.0 APK (3.0 was announced in the channel); the first
available 3.0.x build in the export is the 3.0.1 snap patch APK, so history
starts 3.0.1. `Madness-TT-Basic.apk` is 1.0.

APK version names come from each patched APK manifest; changelog text in the
Telegram posts occasionally rounds them (e.g. 47.4.4 vs manifest 47.4.41,
47.5 vs 47.5.15, 47.7 vs 47.7.1); commit subjects use exact manifest
`versionName`.

## 4. Pipeline verification

- Every release dex reassembles with smali 2.2.5 after optimization.
- Every extracted tree passes `check_balance.py` (all Java files balanced braces).
- jadx decompilation fallback stubs (`UnsupportedOperationException("Method not
  decompiled: ...")`) remain only where jadx cannot recover a method body; see
  per-release extraction logs (`<release>.log`) in the releases directory.
- `deobf_smali.py` stats and per-release output counts were recorded while
  generating the release commits; `tools/extract_releases.py` reproduces them.

### Mod assets extracted from the outer patched APK

The inner module APK only carries code plus `assets/xposed_init` (and in 3.5
`assets/mds/code-watermark.txt`). The mod-owned resources live next to it in
the patched outer APK under `assets/mds/**` and are loaded by the module through
the host AssetManager (e.g. `mds/LazyAnnihilator.onnx` in 5.0). They are copied
to `src/assets/mds/**` for every release; host TikTok assets outside
`assets/mds` are not copied.

| Version | Module asset files | `assets/mds` files | `assets/mds` bytes |
|---|---:|---:|---:|
| 1.0 | 1 | 0 | 0 |
| 1.1 | 1 | 0 | 0 |
| 1.2 | 1 | 5 | 2580329 |
| 1.3 | 1 | 3 | 2518988 |
| 2.0 | 1 | 5 | 7781168 |
| 2.1 | 1 | 5 | 7294322 |
| 3.0.1 | 1 | 6 | 7340831 |
| 3.2 | 1 | 4 | 4849090 |
| 3.5 | 2 | 5 | 4849141 |
| 3.7 | 1 | 27 | 4968576 |
| 4.0 | 1 | 57 | 5138340 |
| 4.2 | 1 | 338 | 5581615 |
| 4.3 | 1 | 352 | 5641018 |
| 5.0 | 1 | 404 | 14491088 |

## 5. Per-release recovered tree stats

Stubs are jadx fallback methods (`UnsupportedOperationException("Method not decompiled: ...")`)
left where jadx could not recover a method body. `Artifacts` is the
`check_artifacts.py` result (JADX comments, synthetic markers, `AnonymousClass`,
captured fields, obfuscator names, residual `Integer.rotate`, opaque switches,
unresolved `??` types).

| Version | TikTok | Date | Java files | Lines | Stubs | Artifacts |
|---|---|---|---:|---:|---:|---|
| 1.0 | 46.5.42 | 2026-08-25 | 1 | 1789 | 1 | clean |
| 1.1 | 46.8.41 | 2026-08-31 | 2 | 2786 | 1 | clean |
| 1.2 | 46.8.41 | 2026-09-05 | 2 | 4701 | 2 | clean |
| 1.3 | 46.8.41 | 2026-09-10 | 4 | 8065 | 1 | clean |
| 2.0 | 47.0.41 | 2026-09-20 | 4 | 12949 | 3 | clean |
| 2.1 | 47.1.41 | 2026-09-25 | 4 | 13405 | 1 | clean |
| 3.0.1 | 47.2.41 | 2026-10-01 | 7 | 19113 | 1 | clean |
| 3.2 | 47.2.41 | 2026-10-03 | 7 | 19385 | 1 | clean |
| 3.5 | 47.2.41 | 2026-10-05 | 8 | 25606 | 1 | clean |
| 3.7 | 47.4.41 | 2026-10-12 | 7 | 25124 | 2 | clean |
| 4.0 | 47.5.15 | 2026-10-26 | 9 | 30690 | 1 | clean |
| 4.2 | 47.5.15 | 2026-10-31 | 9 | 32264 | 0 | clean |
| 4.3 | 47.7.1 | 2026-11-09 | 9 | 33839 | 2 | clean |
| 5.0 | 48.0.3 | 2026-12-04 | 10 | 44373 | 4 | clean |

`DislikeRequest.run` had one merge-point decrypt call whose funnel touched all
numeric registers; `deobf_smali.py` now extends `.registers` with a fresh local
when parameters are addressed symbolically, resolving it (the resulting string
is `"MadnessX.DislikeRequest.run"`). All 14 release trees report clean
artifacts; only the jadx fallback stubs listed above remain.
