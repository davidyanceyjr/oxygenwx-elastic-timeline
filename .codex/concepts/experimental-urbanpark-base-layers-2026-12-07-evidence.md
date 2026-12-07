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
