# Experimental Urban Park three-plane refresh — 2026-12-14

Installed the requested `design_draft/` artwork into the existing Urban Park drawable resources. `urban_park_background.png` was already byte-identical to `UrbanPark-Background-Layer.png`; Middleground and Foreground were updated. No renderer, overlay, forecast, or timeline code changed.

| Source | Runtime drawable | SHA-256 |
| --- | --- | --- |
| `design_draft/UrbanPark-Background-Layer.png` | `app/src/main/res/drawable-nodpi/urban_park_background.png` | `6ef4d2fee9cdd1b6f9b8e6a264898f4812ebca28d5ce0d437d20a65b4509fab2` |
| `design_draft/UrbanPark-MiddleGround-Layer-with-Tower.png` | `app/src/main/res/drawable-nodpi/urban_park_middleground.png` | `65f970694a31012c8c8662d4699ded716c2eab3ac1a50471ab972563cb8c16b2` |
| `design_draft/UrbanPark-Foreground-Layer.png` | `app/src/main/res/drawable-nodpi/urban_park_foreground.png` | `34f9fa27f117f5f6f79d1d483c5b1c421f2c8930e8df99a9b1134f61506c3965` |

## Evidence

Pixel 3 XL serial `8AKY0M32X` was already displaying Urban Park before the update. `before.png` and the post-install `after.png` are retained in `.codex/test-artifacts/experimental-urban-park-layers-2026-12-14/`; the after capture shows the requested planes installed with existing scene overlays. Selected forecast instants differ between captures, so data and cloud position are not treated as matched comparisons.

Behavior mapping and visual comparison boards are in `.codex/concepts/EXP-URBAN-PARK-LAYERS-2026-12-14-behavior-board.*` and `.codex/concepts/EXP-URBAN-PARK-LAYERS-2026-12-14-ui-board.*`.

## Verification

- SHA-256 source/runtime comparison: passed for all three planes.
- `python scripts/dev.py run --serial 8AKY0M32X`: passed; debug build, install, and launch succeeded.
- `python scripts/dev.py test`: 344 tests completed, 3 failed, 2 skipped. Failures were `DebugOx05AstronomySidecarTest` (assertion at line 57), `OpenMeteoCatalogSourceTest` (expected 1056, got 672), and `ScenePackResourceValidatorTest` (required `OX91_PACK_BASELINE_ARTIFACT` unset at line 389). None exercises these image resources; no failure was attributed to this replacement.
- `python scripts/dev.py contract`: failed on `.data.debug.DebugLunarPhaseExperimentActivity` in the existing debug manifest, outside the checker allowlist. This experiment made no manifest changes.
- `git diff --check`: passed.
