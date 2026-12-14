# Urban Park three layer update evidence

Device: Pixel 3 XL (`8AKY0M32X`), package `com.oxygen.weather.timeline`.

## Resource mapping

- `design_draft/UrbanPark-Background-Layer.png` → `app/src/main/res/drawable-nodpi/urban_park_background.png`, SHA-256 `6ef4d2fee9cdd1b6f9b8e6a264898f4812ebca28d5ce0d437d20a65b4509fab2`.
- `design_draft/UrbanPark-MiddleGround-Layer-with-Tower.png` → `app/src/main/res/drawable-nodpi/urban_park_middleground.png`, SHA-256 `9cdda4785edc77d3c9fae704a2555a9f4a8c0723c89fc4966c867307a020598e`.
- `design_draft/UrbanPark-Foreground-Layer.png` → `app/src/main/res/drawable-nodpi/urban_park_foreground_matte.png`, SHA-256 `793d571aee363a2389172d11c3d4fc3c5e14f32bffec063424f958191941e183`. This already matched the supplied foreground source before this update.
- All three PNGs are 887 × 1774 RGBA. APK resource hashes were checked against the source files.

## Verification

- `python scripts/dev.py workflow`: passed (`Workflow scaffold: OK`; current cycle IDLE).
- `python scripts/dev.py test`: 344 tests completed, 3 failed, 2 skipped. Failures: `DebugOx05AstronomySidecarTest` at line 57, `OpenMeteoCatalogSourceTest` at line 32, and `ScenePackResourceValidatorTest` at line 389.
- `python scripts/dev.py run --serial 8AKY0M32X`: debug build succeeded, streamed install succeeded, and `MainActivity` launched.
- `before.png` and `after.png` are connected-device screenshots. The after capture shows the installed scene. Live forecast values may vary; no interaction checks are claimed.
