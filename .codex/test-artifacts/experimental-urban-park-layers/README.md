# Experimental Urban Park layer refresh

Date: 2026-12-06

This owner-authorized experiment intentionally implemented and verified the image replacement before refreshing its boards. The supplied layers map to the existing active resources. The Background and Foreground were already byte-identical to their runtime resources; the updated tower Middleground replaced the previous runtime image. No Kotlin or layout files changed. The existing Background → Middleground → Foreground composition and shared transform remain in use.

## Asset mapping and fingerprints

| Supplied source | Active app resource | SHA-256 |
| --- | --- | --- |
| `design_draft/UrbanPark-Background-Layer.png` | `app/src/main/res/drawable-nodpi/urban_park_background.png` | `e1d96f0401e823a75870ecfc0490fc2d7b538cd16c08ca9dacde0437f061b68e` |
| `design_draft/UrbanPark_MiddleGround-Layer-with-Tower.png` | `app/src/main/res/drawable-nodpi/urban_park_middleground.png` | `307d6e5b28d6c5030aeb9998fe80fc06b617e89475bff5ba82ebbc0059cb0337` |
| `design_draft/UrbanPark-Foreground-Layer.png` | `app/src/main/res/drawable-nodpi/urban_park_foreground_matte.png` | `b4e68f6733d9d22670f2081244d0f404f4935358b86dea03973603e5846222fb` |

`urban_park_foreground_matte.png` is the foreground bitmap loaded by `AtmosphericScene.kt` into the scene plane stack. `urban_park_foreground.png` is not used by that active renderer.

## Verification and device evidence

- `python scripts/dev.py test` — failed: 285 tests completed, 6 failed, 2 skipped. Failures occurred in `SimulatedCatalogSourceTest` (3), `DebugOx05AstronomySidecarTest` (1), `OpenMeteoCatalogMapperTest` (1), and `ScenePackResourceValidatorTest` (1). No source code was changed to address failures outside the image-only scope.
- `./gradlew :app:testDebugUnitTest --tests '*UrbanPark*'` — passed.
- `python scripts/dev.py build` — passed (`:app:assembleDebug`).
- `adb install -r app/build/outputs/apk/debug/app-debug.apk` — passed on Pixel 3 XL (`8AKY0M32X`, model `crosshatch`); the app launched successfully.
- The installed capture `after.png` shows the updated tower, existing weather overlays, and timeline. The pre-change reference was captured in `pixel-before.png` in the local experimental evidence directory while the running app displayed the scene.
- `git diff --check` — passed.

No alternate-device, accessibility, or selected-time interaction checks were performed.

## Boards and approval

The behavior board package is `.codex/concepts/experimental-urban-park-layer-refresh.dot` with SVG and PNG renders. The artwork board is `.codex/concepts/experimental-urban-park-layer-refresh-artwork.svg` with a PNG render. Both describe the current supplied assets and installed Pixel result after implementation.

The product owner approved the complete refreshed board package on 2026-12-06 after display. Approval covers this three-resource image refresh. Board fingerprints:

| Board artifact | SHA-256 |
| --- | --- |
| `.codex/concepts/experimental-urban-park-layer-refresh.dot` | `9c1797328700c830367d55ebde8e56dd3b082b7c5c5787237b7dfe2597d3992e` |
| `.codex/concepts/experimental-urban-park-layer-refresh.svg` | `aa81a2b9b06922065fa5895ace93c9d784c92d67a6ab8cf211e2cae19bc8dc94` |
| `.codex/concepts/experimental-urban-park-layer-refresh.png` | `a3eb4a181fa9a3ae7ea30c8d107d3a91b22897ade57b824cd92dcbbb475b99d2` |
| `.codex/concepts/experimental-urban-park-layer-refresh-artwork.svg` | `b59c348fc213887b31bf562c3a287377ce35980f116788cfb8bc89d57bb5280e` |
| `.codex/concepts/experimental-urban-park-layer-refresh-artwork.png` | `d3fde9d51342866130e7fc6cc7657456b60d1608751d5392147e6fd09b1ab47b` |

The installed capture SHA-256 is `a24c651b08689a554db44dab7d98d1d1d47da3ad727691808cc35be1c374d546`.
