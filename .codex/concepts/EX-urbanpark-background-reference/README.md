# Urban Park background resource replacement

Scope: replace only `app/src/main/res/drawable-nodpi/urban_park_background.png` with the contents of `design_draft/UrbanPark-Foreground-Layer.png`. Keep the existing Android drawable resource ID and scene rendering order.

## Board and outcome

- `behavior.dot` with SVG and PNG renders documents the source-to-resource path, existing loader, plane order, and unchanged foreground.
- `ui-artwork.svg` with PNG render compares the previous drawable, the supplied image, and the installed scene.
- The supplied source image is 887 × 1774 RGBA. Its SHA-256 and installed resource SHA-256 are both `793d571aee363a2389172d11c3d4fc3c5e14f32bffec063424f958191941e183`.
- The image filename says “Foreground”, and the image has transparent regions. The request was to update the background reference from that file, so the existing foreground remains layered above it.

## Verification evidence

See `.codex/test-artifacts/experiment-urbanpark-background-reference/README.md` for device, build/install, test results, and before/after screenshots. The new background was installed on Pixel 3 XL (`8AKY0M32X`).

The unit suite completed 344 tests with 3 failures and 2 skips. The same three failures were present in the preceding experiment: `DebugOx05AstronomySidecarTest`, `OpenMeteoCatalogSourceTest`, and `ScenePackResourceValidatorTest` (unset `OX91_PACK_BASELINE_ARTIFACT`). Build, install, and launch succeeded. The screenshot is visual evidence of the installed scene; no interaction acceptance is claimed.
