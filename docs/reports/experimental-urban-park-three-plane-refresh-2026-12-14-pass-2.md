# Experimental Urban Park artwork refresh — pass 2

The design draft exports changed after the first experimental refresh. Hash comparison showed that Background and Middleground remain unchanged; the updated Foreground export was installed at the existing runtime drawable path. No renderer or other app code changed.

| Source | Runtime drawable | SHA-256 (both files) |
| --- | --- | --- |
| `design_draft/UrbanPark-Background-Layer.png` | `app/src/main/res/drawable-nodpi/urban_park_background.png` | `6ef4d2fee9cdd1b6f9b8e6a264898f4812ebca28d5ce0d437d20a65b4509fab2` |
| `design_draft/UrbanPark-MiddleGround-Layer-with-Tower.png` | `app/src/main/res/drawable-nodpi/urban_park_middleground.png` | `65f970694a31012c8c8662d4699ded716c2eab3ac1a50471ab972563cb8c16b2` |
| `design_draft/UrbanPark-Foreground-Layer.png` | `app/src/main/res/drawable-nodpi/urban_park_foreground.png` | `93e3205cf33beda68ec6214a347e8df6d838106125bfc280cfe7fd24b6a17b9e` |

## Evidence

`before.png` and `after.png` are connected Pixel 3 XL (`8AKY0M32X`) captures retained in `.codex/test-artifacts/experimental-urban-park-layers-2026-12-14-pass-2/`. The first post-install capture was on the launcher and was replaced after relaunching the app; the retained `after.png` shows the resumed Urban Park scene. Selected forecast instants differ, so forecast values and event placements are not matched comparison targets.

Behavior and visual boards: `.codex/concepts/EXP-URBAN-PARK-LAYERS-2026-12-14-pass-2-behavior-board.*` and `.codex/concepts/EXP-URBAN-PARK-LAYERS-2026-12-14-pass-2-ui-board.*`.

## Verification

- Source/runtime SHA-256 comparison: passed for all three planes.
- `python scripts/dev.py run --serial 8AKY0M32X`: passed; debug build, install, and launch succeeded.
- `python scripts/dev.py test`: 344 tests completed, 3 failed, 2 skipped. The same unrelated failures recurred: `DebugOx05AstronomySidecarTest` assertion at line 57; `OpenMeteoCatalogSourceTest` expected 1056 but got 672; `ScenePackResourceValidatorTest` requires the unset `OX91_PACK_BASELINE_ARTIFACT` environment variable at line 389.
- `git diff --check`: passed.

No failure was attributed to the Foreground replacement. See `.codex/test-artifacts/experimental-urban-park-layers-2026-12-14-pass-2/` for captures.
