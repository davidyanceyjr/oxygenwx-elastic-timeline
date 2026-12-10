# Urban Park base layer experiment

This experiment replaced the three base images consumed by the existing Urban Park scene. The approved scope is limited to the image resources and these review/evidence records.

| Scene slot | Resource path | Source image |
|---|---|---|
| Background | `app/src/main/res/drawable-nodpi/urban_park_background.png` | `design_draft/UrbanPark-Background-Layer.png` |
| Middleground | `app/src/main/res/drawable-nodpi/urban_park_middleground.png` | `design_draft/UrbanPark-MiddleGround-Layer-with-Tower.png` |
| Foreground | `app/src/main/res/drawable-nodpi/urban_park_foreground_matte.png` | `design_draft/UrbanPark-Foreground-Layer.png` |

The foreground matte is the foreground resource loaded by `AtmosphericScene.kt`. The separate `urban_park_foreground.png` resource is not referenced by the scene and was left unchanged. The scene continues to draw the same three slots in the same order and runs its existing weather, labels, signs, and timeline passes. No Kotlin, test, or roadmap files were changed for this experiment.

## Boards

- `behavior.dot`, `behavior.svg`, `behavior.png` describe the resource mapping and unchanged rendering/interaction boundary.
- `ui-artwork.svg`, `ui-artwork.png` compare connected-device captures before and after installation and show the three supplied layer files. Both captures show the same timeline screen and selected weekday; dynamic time and weather values differ.

## Evidence

Evidence captures are stored under `.codex/test-artifacts/exp-urbanpark-base-layers/`:

- `before-pixel3xl.png` — baseline capture, Pixel 3 XL, 1440×2960.
- `after-pixel3xl.png` — installed result, same device and display size.
- `verification.md` — exact commands, test summary, asset hashes, and limits.

## Verification result

`python scripts/dev.py build` succeeded. `python scripts/dev.py run` installed and launched the debug build on the connected Pixel 3 XL. `python scripts/dev.py test` ran 302 unit tests; 9 failed and 2 were skipped. The failures are: missing `OX91_PACK_BASELINE_ARTIFACT`; Open-Meteo fixture expected 1056 values but received 672; five OX-18 fixtures have unsupported dates outside the 28-day window; a JVM `UrbanParkDateSignTest` cannot call mocked Android `Matrix.setPolyToPoly`; and one assertion each in the astronomy sidecar and Open-Meteo catalog tests. No failing test references these PNG resources. No source/test fixes were made because they are outside the requested asset-only change.

The screenshot is visual evidence of the installed result, not a claim of broader interaction or accessibility acceptance. System time, current weather values, and the live timeline cursor naturally differ across captures.
