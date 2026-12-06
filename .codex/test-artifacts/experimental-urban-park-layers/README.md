# Experimental Urban Park layer refresh

Date: 2026-12-06

This experimental task intentionally ran implementation and verification before
the behavior and artwork boards. It replaced only the three active base-layer
resources. No Kotlin or layout files were changed.

## Asset mapping

All supplied PNGs are 887 × 1774 RGBA images. Source and destination SHA-256
values match for each replacement.

| Supplied source | Active app resource | SHA-256 |
| --- | --- | --- |
| `design_draft/UrbanPark-Background-Layer.png` | `app/src/main/res/drawable-nodpi/urban_park_background.png` | `e1d96f0401e823a75870ecfc0490fc2d7b538cd16c08ca9dacde0437f061b68e` |
| `design_draft/UrbanPark_MiddleGround-Layer-with-Tower.png` | `app/src/main/res/drawable-nodpi/urban_park_middleground.png` | `97160d9a304bc58b33b9a4e9f021a98b3944243bfbfeffad8aacd4cc04cc4e1d` |
| `design_draft/UrbanPark-Foreground-Layer.png` | `app/src/main/res/drawable-nodpi/urban_park_foreground_matte.png` | `b4e68f6733d9d22670f2081244d0f404f4935358b86dea03973603e5846222fb` |

The foreground destination is `urban_park_foreground_matte.png` because that
is the foreground bitmap loaded by `AtmosphericScene.kt` into
`ScenePlaneStack`; `urban_park_foreground.png` is not referenced by the active
scene renderer.

## Verification and device evidence

- `python scripts/dev.py test` — **failed**: 285 tests completed, 6 failed, 2
  skipped. The failures were in `SimulatedCatalogSourceTest` (3),
  `DebugOx05AstronomySidecarTest` (1), `OpenMeteoCatalogMapperTest` (1), and
  `ScenePackResourceValidatorTest` (1). The validator failure reported that
  `OX91_PACK_BASELINE_ARTIFACT` was not set. No source code was changed to
  address these failures; they are outside this resource-only change.
- `./gradlew :app:testDebugUnitTest --tests '*UrbanPark*'` — **passed**.
- `python scripts/dev.py build` — **passed** (`:app:assembleDebug`).
- `python scripts/dev.py --serial 8AKY0M32X run` — **passed**; APK installed and
  launched on the connected Pixel 3 XL (`crosshatch`).
- `python scripts/dev.py --serial 8AKY0M32X --output
  .codex/test-artifacts/experimental-urban-park-layers/after.png screenshot` —
  captured the installed scene at 1440 × 2960. The foreground, tower
  middleground, and sky background are visible with existing weather and time
  UI.
- `git diff --check` — **passed**.

The pre-change capture was taken while the app was still loading and is not used
as a scene comparison. The post-install capture is the visual evidence for the
updated layer composition. No interaction, accessibility, or alternate-device
checks were performed.

## Boards

- Behavior board: `.codex/concepts/experimental-urban-park-layer-refresh.dot`
  with SVG and PNG renders.
- Artwork board: `.codex/concepts/experimental-urban-park-layer-refresh-artwork.svg`
  with a PNG render. It shows each supplied layer and the installed device
  capture.

The boards document the result after implementation under the owner-authorized
experimental order. They do not represent a pre-implementation approval gate.

Approval: approved by the product owner after review on 2026-12-06. Approval
covers the complete behavior and artwork package above for this three-resource
refresh. Fingerprints:

| Board artifact | SHA-256 |
| --- | --- |
| `.codex/concepts/experimental-urban-park-layer-refresh.dot` | `742fbe3d3333eef636cdf94cd692721e124608d0c0a081e1a3163f21b25d477e` |
| `.codex/concepts/experimental-urban-park-layer-refresh.svg` | `abcb8b4f96ea4281950ee62c4bc1a65dc8c76b0b230368ce6cafe19d48238ad6` |
| `.codex/concepts/experimental-urban-park-layer-refresh.png` | `21d42834b300e1e3ce186b7f485b57f7130f9c496778396dbcac05d177133ce7` |
| `.codex/concepts/experimental-urban-park-layer-refresh-artwork.svg` | `a6014d4d7f015aa78f561cacf9a8304a255ebcdd88fff9225bc069e0ca2ae9b5` |
| `.codex/concepts/experimental-urban-park-layer-refresh-artwork.png` | `0b99677e16215449e1e97bc208f23916d9ce1b035098d5d53de5f45522a94660` |

No roadmap slice or cycle record was opened for this owner-authorized
experimental task; this evidence record is the approval record for the package.
