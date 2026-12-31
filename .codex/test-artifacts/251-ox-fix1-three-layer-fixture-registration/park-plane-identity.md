# OX-FIX.1 — Installed Urban Park plane identity

Date: 2026-12-30
Device: Pixel 3 XL `8AKY0M32X`, Android 12 (API 31)
Package: `com.oxygen.weather.timeline`, version `0.1.0-prototype` (`versionCode=1`)
Installed package update time: `2026-12-30 14:11:07`
APK: `base.apk`, 20,062,771 bytes
APK SHA-256: `a5209fa55b9d5f801a8bc017cbfd3753a55be176d45d800e5279dcc52ac00786`

## Method

The installed base APK stores PNGs under compact archive entry names. A resource-name listing alone does not identify their contents. The pulled installed APK's compiled resource table was read with Android SDK Build Tools 37.0.0 `aapt2 dump resources`; the table maps the symbolic drawable IDs to the stored ZIP entries shown below. Those entries were extracted from that APK with `unzip -p`. No app was built, installed, or changed for this comparison.

| Plane | Resource ID | Installed APK ZIP entry |
|---|---:|---|
| Background | `0x7f040019` | `res/iX.png` |
| Middleground | `0x7f040025` | `res/PR.png` |
| Foreground | `0x7f040024` | `res/TE.png` |

The exact installed APK path returned by `pm path` was:

```text
/data/app/~~XF3lghLgyDt2Za5l-CWcSg==/com.oxygen.weather.timeline-9CTHbeKavn-RWCpAUSv_9g==/base.apk
```

## Image dimensions, hashes, and comparisons

All installed, bundled, and draft images are 887×1774 pixels. SHA-256 values identify the PNG bytes; pixel identity is established by the `magick compare -metric AE` results below.

| Plane | Installed APK extraction SHA-256 | Bundled app resource SHA-256 | Design draft SHA-256 | Installed vs bundled AE | Installed vs draft AE |
|---|---|---|---|---:|---:|
| Background | `c13ad3e0a1bdfdcee34610dcccb3194356d796494a1676242643e8feb5895877` | `518a1f7d051c5d034324ff41ef4c9d9bdc9793cad77dfa6d8e1d81efcfae2f85` | `6ef4d2fee9cdd1b6f9b8e6a264898f4812ebca28d5ce0d437d20a65b4509fab2` | `0 (0)` | `330952 (0.210323)` |
| Middleground | `40a1790e3318591b8846cbbc473cf6b201b29da7cc451f5f4506d52144e44d38` | `335b83c9f9a7e9fab5e0f6f72c2909b24bc8ce50d7d8e0f79ab672beb9bab0dd` | `335b83c9f9a7e9fab5e0f6f72c2909b24bc8ce50d7d8e0f79ab672beb9bab0dd` | `0 (0)` | `0 (0)` |
| Foreground | `2d8b0bdeac5433e75f4c5cc4d5248158a80713102bbad2a10e1d9ed2403d8bdf` | `793d571aee363a2389172d11c3d4fc3c5e14f32bffec063424f958191941e183` | `93e3205cf33beda68ec6214a347e8df6d838106125bfc280cfe7fd24b6a17b9e` | `0 (0)` | `79755.6 (0.0506855)` |

The installed APK pixels match all three checked-in app resources. The draft Middleground matches the installed pixels; the draft Background and Foreground do not. The installed extraction PNG byte hashes differ from the checked-in source PNG byte hashes despite zero pixel-error counts for all three bundled pairs.

The two draft comparisons with nonzero AE returned exit status 1, as expected for differing pixels. The four zero-AE comparisons returned exit status 0.

## Exact commands

Commands were run from the repository root, `/home/opsman/project_git/oxygenwx-elastic-timeline`.

```sh
adb -s 8AKY0M32X shell getprop ro.product.model
adb -s 8AKY0M32X shell getprop ro.build.version.release
adb -s 8AKY0M32X shell getprop ro.build.version.sdk
adb -s 8AKY0M32X shell dumpsys package com.oxygen.weather.timeline | rg 'versionCode=|versionName=|lastUpdateTime='
adb -s 8AKY0M32X shell pm path com.oxygen.weather.timeline
adb -s 8AKY0M32X pull '/data/app/~~XF3lghLgyDt2Za5l-CWcSg==/com.oxygen.weather.timeline-9CTHbeKavn-RWCpAUSv_9g==/base.apk' /tmp/ox-fix1-251-installed-base.apk
sha256sum /tmp/ox-fix1-251-installed-base.apk
/home/opsman/project_git/oxygenwx-elastic-timeline/.android-sdk/build-tools/37.0.0/aapt2 dump resources /tmp/ox-fix1-251-installed-base.apk | rg -n -A 1 'resource 0x7f040019 drawable/urban_park_background|resource 0x7f040025 drawable/urban_park_middleground|resource 0x7f040024 drawable/urban_park_foreground_matte'
unzip -p /tmp/ox-fix1-251-installed-base.apk res/iX.png > /tmp/ox-fix1-251-planes/installed-background.png
unzip -p /tmp/ox-fix1-251-installed-base.apk res/PR.png > /tmp/ox-fix1-251-planes/installed-middleground.png
unzip -p /tmp/ox-fix1-251-installed-base.apk res/TE.png > /tmp/ox-fix1-251-planes/installed-foreground-matte.png
magick identify -format '%f %wx%h\n' /tmp/ox-fix1-251-planes/installed-background.png /tmp/ox-fix1-251-planes/installed-middleground.png /tmp/ox-fix1-251-planes/installed-foreground-matte.png app/src/main/res/drawable-nodpi/urban_park_background.png app/src/main/res/drawable-nodpi/urban_park_middleground.png app/src/main/res/drawable-nodpi/urban_park_foreground_matte.png design_draft/UrbanPark-Background-Layer.png design_draft/UrbanPark-MiddleGround-Layer.png design_draft/UrbanPark-Foreground-Layer.png
sha256sum /tmp/ox-fix1-251-planes/installed-background.png /tmp/ox-fix1-251-planes/installed-middleground.png /tmp/ox-fix1-251-planes/installed-foreground-matte.png app/src/main/res/drawable-nodpi/urban_park_background.png app/src/main/res/drawable-nodpi/urban_park_middleground.png app/src/main/res/drawable-nodpi/urban_park_foreground_matte.png design_draft/UrbanPark-Background-Layer.png design_draft/UrbanPark-MiddleGround-Layer.png design_draft/UrbanPark-Foreground-Layer.png
magick compare -metric AE /tmp/ox-fix1-251-planes/installed-background.png app/src/main/res/drawable-nodpi/urban_park_background.png null:
magick compare -metric AE /tmp/ox-fix1-251-planes/installed-background.png design_draft/UrbanPark-Background-Layer.png null:
magick compare -metric AE /tmp/ox-fix1-251-planes/installed-middleground.png app/src/main/res/drawable-nodpi/urban_park_middleground.png null:
magick compare -metric AE /tmp/ox-fix1-251-planes/installed-middleground.png design_draft/UrbanPark-MiddleGround-Layer.png null:
magick compare -metric AE /tmp/ox-fix1-251-planes/installed-foreground-matte.png app/src/main/res/drawable-nodpi/urban_park_foreground_matte.png null:
magick compare -metric AE /tmp/ox-fix1-251-planes/installed-foreground-matte.png design_draft/UrbanPark-Foreground-Layer.png null:
```
