# Urban Park neutral base layers experiment

Date: 2026-12-03
Workflow: owner-authorized reverse-order experiment
Status: implemented, built, installed, and captured; broader unit suite has unrelated failures

## Change

Replaced the three image resources used by `CatalogUrbanParkScene` with the updated neutral artwork from `design_draft`:

| Live resource | Source artwork | SHA-256 |
| --- | --- | --- |
| `app/src/main/res/drawable-nodpi/urban_park_background.png` | `design_draft/Background-Layer-Nuetral.png` | `be47d35ffe03327c9f2834d082591e84f3c86ad2cf2d770c3f4e056f45599945` |
| `app/src/main/res/drawable-nodpi/urban_park_middleground.png` | `design_draft/MiddleGround-Layer-Nuetral.png` | `179d8aed3f77e500c79320c31cc904485a04dfb6ac365a26d18fb7b23f55dc31` |
| `app/src/main/res/drawable-nodpi/urban_park_foreground_matte.png` | `design_draft/Foreground-Layer-Nuetral.png` | `01a56828085fa797b662c0585eadaf0e9d5cf2ff13b7345c5bd169321196788a` |

All three source and destination images are 887 × 1774 RGBA PNGs. The live scene already loads these exact resource names in `AtmosphericScene.kt`; this asset swap required no new Kotlin rendering or data-flow change. The existing renderer sky, scene layer order, weather overlays, selected-location inscription, and touch behavior remain the same by design. A separate `AtmosphericScene.kt` edit was present before this task and was preserved; it is not part of this layer-swap change.

## Verification and installed evidence

- `python scripts/dev.py test` — completed 274 tests; 6 failed and 2 were skipped. Failures were in `SimulatedCatalogSourceTest` (three), `DebugOx05AstronomySidecarTest` (one), `OpenMeteoCatalogMapperTest` (one), and `ScenePackResourceValidatorTest` (one). The scene-pack failure requires unset environment variable `OX91_PACK_BASELINE_ARTIFACT`; the other failures concern catalog fixture counts/events and astronomy/mapper expectations, outside this artwork change. Full XML results are in `app/build/test-results/testDebugUnitTest/`.
- `python scripts/dev.py build` — passed (`:app:assembleDebug`).
- `python scripts/dev.py run --serial 8AKY0M32X` — passed; streamed install succeeded on the connected Pixel 3 XL (`crosshatch`).
- `python scripts/dev.py screenshot --serial 8AKY0M32X --output .codex/test-artifacts/192-urban-park-location-contrast/pixel-after-neutral-base-layers.png` — captured after the forecast screen settled. The first immediate capture showed the app loading and was replaced by the settled capture.
- Before reference: `.codex/test-artifacts/192-urban-park-location-contrast/pixel-reference-before.png`.
- After capture: `.codex/test-artifacts/192-urban-park-location-contrast/pixel-after-neutral-base-layers.png`.
- Device was on the Urban Park screen. The after capture shows the updated mural/flag and tank/park composition with live weather facts and location still rendered. No focused touch, timeline-scrub, TalkBack, RTL, or broad device acceptance was performed for this asset-only experiment.

## Boards

- Behavior/code-flow board: `.codex/concepts/neutral-park-base-layers-experiment/behavior-board.dot`, `.svg`, and `.png`.
- UI comparison board: `.codex/concepts/neutral-park-base-layers-experiment/ui-artwork-board.svg` and `.png`.

The boards explain the resource mapping, retained renderer/layer behavior, and installed before/after appearance. They were generated after implementation as requested and displayed locally for review. They are not recorded as an approved package for formal cycle activation.

## Scope and workflow record

The repository pointer remains on the separate PLANNED cycle `192-urban-park-location-contrast` / OX-123. This experiment did not activate or close that cycle and does not claim its acceptance exit. Only the three source artwork PNGs, their three live app resources, the experiment boards, and this report belong to this change. Other pre-existing workspace edits remain outside the commit.
