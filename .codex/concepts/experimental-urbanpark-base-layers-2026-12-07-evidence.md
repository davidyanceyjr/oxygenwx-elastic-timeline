# Experimental Urban Park base layer update

Date: 2026-12-07
Device: Pixel 3 XL (`8AKY0M32X`)
Scope: replace only the three scene-plane image resources, install, and inspect the connected device.

## Resource mapping

| Supplied source | Runtime resource | Result |
| --- | --- | --- |
| `design_draft/UrbanPark-Background-Layer.png` | `app/src/main/res/drawable-nodpi/urban_park_background.png` | Same SHA-256 before/after replacement: `e1d96f0401e823a75870ecfc0490fc2d7b538cd16c08ca9dacde0437f061b68e` |
| `design_draft/UrbanPark-MiddleGround-Layer-with-Tower.png` | `app/src/main/res/drawable-nodpi/urban_park_middleground.png` | Updated; SHA-256 `ba3b45d4efd1d2f345a68371bab018bf81c5d96d1bbe8a561fa03d1ca2bf155d` |
| `design_draft/UrbanPark-Foreground-Layer.png` | `app/src/main/res/drawable-nodpi/urban_park_foreground_matte.png` | Updated; SHA-256 `f4bd9a72ecbdf9665da91f19885e810decced9da4cd9654669bbede7558ca116` |

All supplied/runtime resources are 887×1774 RGBA PNGs. `AtmosphericScene.kt` continues to load these existing resource IDs and render them through the unchanged `ScenePlaneStack` order. No Kotlin or interaction code changed. The separate `urban_park_foreground.png` resource is not loaded by this scene and was left untouched.

## Verification and installed evidence

- `python scripts/dev.py workflow` — passed before the experiment; repository cycle state was `IDLE`.
- `python scripts/dev.py test` — **failed**: 285 tests completed, 6 failed, 2 skipped. Failures: three `SimulatedCatalogSourceTest` assertions (including expected 88 / actual 1055), one `DebugOx05AstronomySidecarTest` equality assertion, one `OpenMeteoCatalogMapperTest` decode-result cast, and `ScenePackResourceValidatorTest` requiring unset `OX91_PACK_BASELINE_ARTIFACT`. These are outside the image resource paths; no unrelated code was changed.
- `python scripts/dev.py --serial 8AKY0M32X run` — build succeeded, APK installed, and `MainActivity` launched on the Pixel 3 XL.
- `python scripts/dev.py --serial 8AKY0M32X --output .codex/test-artifacts/experimental-urbanpark-layers/device-before.png screenshot` — captured installed baseline before update.
- `python scripts/dev.py --serial 8AKY0M32X --output .codex/test-artifacts/experimental-urbanpark-layers/device-after.png screenshot` — captured installed scene after update; inspected and confirmed the revised park scenery is rendered.
- `git diff --check` — passed.

Full resolution device captures are kept locally under `.codex/test-artifacts/experimental-urbanpark-layers/` (the repository ignores this directory). The artwork board embeds reduced before/after views so the pushed board remains self-contained.

## Boards

- Behavior: `experimental-urbanpark-base-layers-2026-12-07.dot` with SVG and PNG renders.
- UI artwork: `experimental-urbanpark-base-layers-2026-12-07-artwork.svg` and `.png`.

## Owner review

Approved by the product owner on 2026-12-07 after review of these exact board files:

| Board file | SHA-256 |
| --- | --- |
| `experimental-urbanpark-base-layers-2026-12-07.dot` | `3103051e6c51fc78d1163ac467d1782c47f0366cd6b3ea93e121f7eed310d212` |
| `experimental-urbanpark-base-layers-2026-12-07.svg` | `18a62c7f1e4a28f642fecd869d6b1932b35a54a65a29be594b9dd2152493f9b9` |
| `experimental-urbanpark-base-layers-2026-12-07.png` | `9c78b39e2751a720be64af14e88107d378d17273f9f139716dd8795a08435f77` |
| `experimental-urbanpark-base-layers-2026-12-07-artwork.svg` | `58bdef169bdc0206fd2021bdbb3f311793fa7bab85f0311b54ac0f2caf890380` |
| `experimental-urbanpark-base-layers-2026-12-07-artwork.png` | `6857122476a7475753e4d095bdc912d41f1183d7596d1317231aaa5f0b0558e3` |
