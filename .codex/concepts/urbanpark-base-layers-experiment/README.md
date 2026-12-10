# Experimental Urban Park base-layer replacement

This experiment replaces the supplied Urban Park base artwork and makes the active renderer draw its middle and foreground planes. The existing background resource already matches the supplied background file byte-for-byte.

## Scope

- Update the background, middle-ground, and foreground app resources from the three named `design_draft` images.
- Keep both foreground resource names synchronized because `CatalogUrbanParkScene` uses `urban_park_foreground_matte` as its rendered foreground.
- Draw the middle and foreground planes in their existing `UrbanParkLayer` passes, leaving existing overlays and layer ordering intact.
- No forecast data, overlay positions, settings, or weather behavior are changed.

## Boards

- `behavior.dot`, `behavior.svg`, `behavior.png`: input-to-resource-to-renderer behavior and ordering.
- `visual-board.svg`: supplied layer artwork and installed device result.

## Board approval

Owner approved this board package on 2026-12-09 for the experimental workflow.
Approval covers these exact files:

- `behavior.dot` — SHA-256 `77047e8028886a4ead4fae8c11f60957aebd56e08ce955d8ef29e93a01fc7c7e`
- `behavior.svg` — SHA-256 `0e04ea9c0cfb94ff3b65c24b3ead68cd4a9368d6516e29caa82500579498d14a`
- `behavior.png` — SHA-256 `e25ebd4547d0a7ad5bf8312c208cb0c3ec8e348669eb43f592c37d2632efab20`
- `visual-board.svg` — SHA-256 `6b086611d06858d8162509a02d6f8378124be81bb11214d2fe59c6fb540d894c`

## Verification and evidence

- `python scripts/dev.py build` — passed.
- `adb install -r app/build/outputs/apk/debug/app-debug.apk` — installed successfully on Pixel 3 XL (`8AKY0M32X`).
- `python scripts/dev.py test` — 302 tests completed, 7 failed, 2 skipped. Failures reported in `SimulatedCatalogSourceTest` (3), `DebugOx05AstronomySidecarTest`, `OpenMeteoCatalogMapperTest`, `ScenePackResourceValidatorTest`, and `UrbanParkDateSignTest`; these do not cover the layer resource copies or new draw calls.
- Installed screen capture: `../../test-artifacts/urbanpark-base-layers-experiment/device-after.png`.
- Before capture: `../../test-artifacts/urbanpark-base-layers-experiment/device-before.png`.
- Screenshot review confirms background, middle-ground, and foreground artwork are visible. Existing forecast/location content remains in its previous positions; some labels now overlay open sky or scenery, as requested no other layout changes.
- Resource identity was checked with SHA-256 against each supplied image. The background source and existing resource were already identical.

The device captures are local test evidence under `.codex/test-artifacts/urbanpark-base-layers-experiment/` and are ignored by Git.
