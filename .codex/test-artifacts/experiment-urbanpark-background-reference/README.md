# Urban Park background resource evidence

Device: Pixel 3 XL (`8AKY0M32X`), package `com.oxygen.weather.timeline`.

- `before.png`: connected-device capture before replacing the background resource.
- `after.png`: connected-device capture after rebuilding, installing, and launching the app.
- Source and app resource SHA-256: `793d571aee363a2389172d11c3d4fc3c5e14f32bffec063424f958191941e183`.
- `python scripts/dev.py test`: 344 tests completed; 3 failed, 2 skipped. The three failures match the prior experiment: `DebugOx05AstronomySidecarTest`, `OpenMeteoCatalogSourceTest`, and `ScenePackResourceValidatorTest` (unset `OX91_PACK_BASELINE_ARTIFACT`).
- `python scripts/dev.py run --serial 8AKY0M32X`: debug build succeeded; install and activity launch succeeded.

The scene screenshot was captured after waiting for the main scene to render. No interaction acceptance is claimed.
