# Experimental slice closeout: OX-LUN.1 — Location-aware lunar astronomical model

Date: 2026-12-10

## Workflow record

The owner authorized an experimental reverse sequence: implementation, focused verification, boards, evidence, board approval, then commit and push. The standard board-before-implementation order was intentionally not enforced. No conventional cycle was created; `.codex/current.md` remains `IDLE`. The approval and package fingerprints are recorded here because `scripts/codex_cycle.py approve-board` accepts approvals only for a planned cycle at its BOARDS stage.

The owner approved the displayed behavior board package on 2026-12-10. Approver: **User (product owner, in-session)**.

## Outcome

**OX-LUN.1 — DONE in this experimental record.** Added a deterministic offline lunar model using Astronomy Engine 2.1.19. It calculates topocentric azimuth and geometric elevation, phase angle and cycle fraction, illuminated fraction, waxing/waning trend, and observer-relative bright-limb position angle from catalog coordinates and the selected instant. Typed results are carried in `SceneReading.calculatedLunarState`; provider lunar day and event facts remain separate. Drawing and lunar path behavior were not changed.

## Approved board package

The approved package describes the model boundary, angle and time conventions, provider fact separation, reference tolerances, and unchanged rendering scope. No UI artwork board applies because this slice adds no visible output.

| File | SHA-256 |
| --- | --- |
| `.codex/concepts/OX-LUN.1-lunar-model-behavior-board.dot` | `d4c13b11b83559cb1e19701b202c5269882ce029db64dba8840c48baa4861df7` |
| `.codex/concepts/OX-LUN.1-lunar-model-behavior-board.svg` | `9abad7efbf703ec148e283c1768beea2c50b226957d5cd26502ee09c7260ab77` |
| `.codex/concepts/OX-LUN.1-lunar-model-behavior-board.png` | `1371d5c952dfe7ee6eafaa7b2a85238140d92db2ff9c376001e9343102c0efaa` |
| `.codex/concepts/OX-LUN.1-lunar-model-behavior-contract.md` | `9164912ed110b2e1c360ef15018d0b0b2f5e1a1ee60ca57618761f88bc4ff568` |

## Evidence

Detailed reference values, model outputs, tolerances, device context, and test reports are preserved under `.codex/test-artifacts/204-ox-lun1-lunar-model/README.md`. The pre-implementation Pixel 3 XL capture is `pre-implementation-pixel-reference.png`; it documents the unchanged daytime Urban Park scene and is not post-change visual acceptance.

Independent JPL Horizons DE441 Chicago observer references cover waxing and waning, daytime and nighttime selections, and Moon elevations above and below the geometric horizon. All final comparisons passed the documented tolerances. The selected-instant integration test confirms provider lunar facts remain independent. Repeated evaluation and reversed selection order produce deterministic output; a second observer location produces its own topocentric result.

## Verification performed

- `./gradlew :app:compileDebugKotlin` — passed.
- `./gradlew :app:testDebugUnitTest --rerun-tasks --tests 'com.oxygen.weather.timeline.presentation.scene.LunarPositionTest' --tests 'com.oxygen.weather.timeline.presentation.scene.SemanticScenePlanLunarModelTest' --tests 'com.oxygen.weather.timeline.presentation.scene.SemanticScenePlanSolarPositionTest' --tests 'com.oxygen.weather.timeline.presentation.scene.FirstCityThemeTest' --tests 'com.oxygen.weather.timeline.presentation.scene.FirstCityThemeSolarPathTest'` — passed, 20 tests; 0 failures, 0 errors, 0 skipped.
- `python scripts/dev.py workflow` — passed with the cycle pointer remaining `IDLE`.
- `git diff --check` — passed before closeout staging; it is repeated against the final staged and unstaged changes before commit.

## Limits

No post-change device capture or installed visual acceptance is claimed because calculated lunar values are not connected to drawing or path projection. App-wide accessibility, RTL, TalkBack, and full-suite checks were outside this slice and were not run. The proposed lunar workstream has not been migrated into the canonical roadmap or assigned a conventional cycle ID.
