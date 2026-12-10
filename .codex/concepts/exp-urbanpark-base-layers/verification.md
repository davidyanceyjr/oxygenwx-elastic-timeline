Urban Park base layer experiment — evidence and verification record
Date: 2026-12-10

Device
- Model: Pixel 3 XL
- Serial: 8AKY0M32X
- Display: 1440x2960
- Package: com.oxygen.weather.timeline, version 0.1.0-prototype (versionCode 1)

Scope
- Replaced only these drawable resources with the matching design_draft PNGs:
  - urban_park_background.png <- UrbanPark-Background-Layer.png
  - urban_park_middleground.png <- UrbanPark-MiddleGround-Layer-with-Tower.png
  - urban_park_foreground_matte.png <- UrbanPark-Foreground-Layer.png
- No app source or test files were edited for this experiment. Other dirty files were present before work began and remain outside this change.

Commands and results
- `python scripts/dev.py workflow` — Scaffold OK.
- `python scripts/dev.py screenshot --output .codex/test-artifacts/exp-urbanpark-base-layers/before-pixel3xl.png` — captured baseline.
- `python scripts/dev.py test` — FAILED: 302 tests completed, 9 failed, 2 skipped. Failures:
  - `DebugOx05AstronomySidecarTest`: assertion failure.
  - `OpenMeteoCatalogSourceTest`: expected 1056, got 672.
  - `ScenePackResourceValidatorTest`: `OX91_PACK_BASELINE_ARTIFACT` is not set.
  - `SharedSceneWeatherDecisionTest`: five cases fail because the OX-18 test catalog window has support/daily values outside its 28-day window.
  - `UrbanParkDateSignTest`: Android `Matrix.setPolyToPoly` is not mocked in the local JVM environment.
  The failing tests do not read the replaced drawable PNGs. No unrelated fixes were made. Full report: `app/build/reports/tests/testDebugUnitTest/index.html`.
- `python scripts/dev.py build` — BUILD SUCCESSFUL.
- `python scripts/dev.py run` — BUILD SUCCESSFUL; streamed install succeeded and `MainActivity` launched.
- `python scripts/dev.py screenshot --output .codex/test-artifacts/exp-urbanpark-base-layers/after-pixel3xl.png` — captured the installed main timeline screen after dismissing the app's restored location-search screen.
- APK resource verification: extracted all three PNG resources from `app/build/outputs/apk/debug/app-debug.apk`; ImageMagick `compare -metric AE` against the source drafts returned `0` differing pixels for each layer.
- `git diff --check` — passed before final board/evidence file creation; rerun at closeout.

Source asset SHA-256
- Foreground: `793d571aee363a2389172d11c3d4fc3c5e14f32bffec063424f958191941e183`
- Middleground: `17a1d636fd2fa2519e4cd6282ee5cf804c63a17bfcc40a3c69486e1280b06db7`
- Background: `518a1f7d051c5d034324ff41ef4c9d9dc9793cad77dfa6d8e1d81efcfae2f85`

Limits
- Unit test suite is not fully green for the reasons listed above.
- The before/after screenshots show the same screen and selected weekday, but system time and dynamic weather values differ.
- Visual evidence covers the installed main screen only; no broader interaction, accessibility, RTL, or motion checks were run.
