# Experimental Urban Park neutral layer update

Date: 2026-12-04

## Change

Replaced the three Urban Park runtime base-layer PNGs with the current exports in `design_draft/`:

| Runtime resource | Source export | SHA-256 |
| --- | --- | --- |
| `urban_park_background.png` | `Background-Layer-Nuetral.png` | `44ba18562962b5451599a923797831e53128ed389c66557a05b80361fe58428e` |
| `urban_park_middleground.png` | `MiddleGround-Layer-Nuetral.png` | `e3a4d5d7fd95c1533243bd22446dfd58aa80e3e30a05dff7f9c9f05c32f94d56` |
| `urban_park_foreground_matte.png` | `Foreground-Layer-Nuetral.png` | `bca47a03ad60735576a58f138cbf4c19b8b3e7f6e20f01e9fda1c5b3154c221a` |

Each source and destination pair has identical SHA-256. The assets are 887 × 1774 RGBA PNGs. `AtmosphericScene.kt` already references these resource IDs and preserves the existing background, middleground, foreground order. No Kotlin file changed.

## Verification and installed evidence

- Unit tests: `python scripts/dev.py test` completed 275 tests, with 2 skipped and 6 failed. Failures were three `SimulatedCatalogSourceTest` assertions, one `DebugOx05AstronomySidecarTest` assertion, one `OpenMeteoCatalogMapperTest` class cast, and one `ScenePackResourceValidatorTest` assertion. No failure references the modified drawables; the suite remains red.
- Build: `python scripts/dev.py build` passed.
- Install: `python scripts/dev.py run --serial 8AKY0M32X` passed on Pixel 3 XL (`crosshatch`).
- Captures: `.codex/test-artifacts/experimental-neutral-layers-2026-12-04/pixel-before.png` and `pixel-after.png`. The after capture was taken after the forecast screen settled.
- Boards: `.codex/concepts/experimental-neutral-layers-2026-12-04/behavior-board.dot` with SVG/PNG renders, and `ui-artwork-board.svg` with PNG render.
- Full command/results and limitations: `.codex/test-artifacts/experimental-neutral-layers-2026-12-04/README.md`.

The captures confirm the new assets render on the connected device with the existing scene, forecast facts, and overlays. Weather values and selected day changed between captures, so the board comparison is limited to the background artwork. No interaction, accessibility, RTL, or broad device checks were performed.

This was an owner-authorized experimental workflow reversal. It did not create, activate, or close a roadmap cycle; `.codex/current.md` remains `IDLE`.
