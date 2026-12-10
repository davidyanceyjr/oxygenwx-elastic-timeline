# Experimental slice closeout: OX-LUN.2 — Correct lunar path mechanics

Date: 2026-12-10

## Workflow record

The owner authorized an experimental reverse sequence: implementation, focused verification, boards, evidence, board approval, then commit and push. The standard board-before-implementation order was intentionally not enforced. No conventional cycle was created; `.codex/current.md` remains `IDLE`. The approval and package fingerprints are recorded here because `scripts/codex_cycle.py approve-board` accepts approvals only for a planned cycle at its BOARDS stage.

The owner approved the complete behavior and UI board package on 2026-12-10. Approver: **User (product owner, in-session)**. The approved implementation choice was calculated geometry from the selected lunar state.

## Outcome

**OX-LUN.2 — DONE in this experimental record.** Lunar cue placement and its existing artistic scale cue now use the typed, selected-time `SceneReading.calculatedLunarState`. A geometric elevation below 0° or missing calculated state omits the cue. Azimuth maps east left and west right continuously through north and south; elevation maps the geometric horizon to the existing scene horizon and zenith to the sky top. Provider rise/set events no longer gate or anchor the path. The existing placeholder Moon, phase artwork, cloud occlusion, and foreground order are preserved.

## Approved board package

The behavior board records the projection contract, visibility boundary, missing-state behavior, provider-fact separation, and unchanged phase artwork and layer order. The UI board maps the selected-time calculated path against installed Pixel captures and identifies the in-scope scene states.

| File | SHA-256 |
| --- | --- |
| `.codex/concepts/OX-LUN.2-lunar-path-behavior-board.dot` | `a6beeecd21fef8a4d84f5f20678d4985eaec88db2867daa0003d1e8fcff6094a` |
| `.codex/concepts/OX-LUN.2-lunar-path-behavior-board.svg` | `4559df7112dd9bfae3cda68cd8f3ab08d565ed7ee4edd7df1463789b46c3de9d` |
| `.codex/concepts/OX-LUN.2-lunar-path-behavior-board.png` | `6dd6eba1ecd68f33b214e0802af925602862c50e48b49f63e3fd2a9c011e23d9` |
| `.codex/concepts/OX-LUN.2-lunar-path-ui-board.svg` | `84115f5335402773864c95c3c1905971a0f4366cc284a095903dc5420647598f` |
| `.codex/concepts/OX-LUN.2-lunar-path-ui-board.png` | `eca3fdcf9317f9b40b78d6eb9e29bc6de4ecfca354fcd0e9bd6a2cfffba0ed00` |

## Evidence

Detailed implementation contract, focused test report, installed states, device details, and limits are preserved at `.codex/test-artifacts/OX-LUN.2-lunar-path/README.md`.

Installed evidence was captured on Pixel 3 XL, Android API 31, serial `8AKY0M32X`. The selected states show a daytime Moon, cloud occlusion, a low evening position partly behind the existing wind banner, and no cue in selected night states. The timeline was scrubbed in both directions. The capture set did not provide a clean installed rise/set or upper-transit view; high-latitude eventless visibility and local-midnight/DST continuity are unit-tested rather than claimed as device acceptance.

## Verification performed

- `./gradlew :app:testDebugUnitTest --rerun-tasks --tests 'com.oxygen.weather.timeline.presentation.scene.LunarPathProjectionTest' --tests 'com.oxygen.weather.timeline.presentation.scene.FirstCityThemeTest' --tests 'com.oxygen.weather.timeline.presentation.scene.FirstCityThemeSolarPathTest' --tests 'com.oxygen.weather.timeline.presentation.scene.SemanticScenePlanLunarModelTest'` — passed; 20 tests, 0 failures, 0 errors, 0 skipped.
- `python scripts/dev.py run --serial 8AKY0M32X` — built and installed the app for the captured device states.
- `git diff --check` — passed before closeout staging; it is repeated against the final staged and unstaged changes before commit.

## Limits

No phase artwork was added or changed. Provider facts, Sun behavior, and cloud/foreground order remain outside the changes. The evidence is slice-scoped and does not claim broad accessibility/system acceptance. The proposed lunar workstream has not been migrated into the canonical roadmap or assigned a conventional cycle ID.
