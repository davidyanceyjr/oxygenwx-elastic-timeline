# Experimental slice closeout: OX-LUN.8 — Celestial horizon visibility

Date: 2026-12-13

## Workflow record

The owner authorized the experimental reverse sequence: discuss the slice,
implement it, run focused verification, prepare behavior and UI artwork boards,
document evidence, then approve the board package before commit and push. The
standard board-before-implementation order was not enforced. No conventional
cycle was created; `.codex/current.md` remains `IDLE`, consistent with the
previous OX-LUN.7 experimental record.

The implementation and focused verification are complete. The complete board
package was shown and approved by the product owner on 2026-12-13. Approval is
recorded against the exact fingerprints below. The slice is closed as DONE.

## Outcome

Urban Park Sun and Moon cues continue along their selected-time paths through
negative geometric elevation. A dedicated Sun cue remains available after
sunset independently of the legacy day/night visibility decision. Both cues
are clipped at the scene horizon, while existing clouds, middleground, and
foreground retain their occlusion order. Missing or invalid solar event pairs
still provide no solar path.

## Approved board package

Behavior board and companion contract:

| File | SHA-256 |
| --- | --- |
| `.codex/concepts/OX-LUN.8-horizon-visibility/behavior.dot` | `5d3bc861f6de5c79de2cc599450982f804569d3de4ca2f61e0ba2219ce601dbc` |
| `.codex/concepts/OX-LUN.8-horizon-visibility/behavior.svg` | `4cc3028723e0510f36e81bd375562661f3c5595dd8d4e3ce1b3c02c81b8dbe97` |
| `.codex/concepts/OX-LUN.8-horizon-visibility/behavior.png` | `243f741f1eb1666eee5bb45563c3777e24155c55b44a29032726807a9d8c00c1` |
| `.codex/concepts/OX-LUN.8-horizon-visibility/behavior-contract.md` | `9432beba97bd1853c71e667be971f83d9ed311456b1e818c32694b94971ee181` |

UI artwork board:

| File | SHA-256 |
| --- | --- |
| `.codex/concepts/OX-LUN.8-horizon-visibility/ui-artwork.svg` | `f56e4b645c1bfa413dba828333356ff257c59620f951f8be485f0a4fae1477b2` |
| `.codex/concepts/OX-LUN.8-horizon-visibility/ui-artwork.png` | `861281fa1501917ddfd92a8a943d8c861316a62df220e19d3e9813cce471d568` |

The product owner approved this exact package on 2026-12-13. The UI board compares the
pre-implementation reference, installed Sun descent frame, and fully-below
frame. The crossing cue is subtle under existing foreground occlusion. The
Moon's negative-elevation projection is unit-tested; no distinct installed
Moon crossing is claimed.

## Evidence

Pixel captures, exact commands, and limits are indexed in
`.codex/test-artifacts/OX-LUN.8-horizon-visibility/README.md`.

## Verification performed

- `./gradlew :app:testDebugUnitTest --rerun-tasks --tests 'com.oxygen.weather.timeline.presentation.scene.LunarPathProjectionTest' --tests 'com.oxygen.weather.timeline.presentation.scene.FirstCityThemeSolarPathTest' --tests 'com.oxygen.weather.timeline.presentation.scene.FirstCityThemeTest' :app:assembleDebug` — passed; 65 tasks executed, `BUILD SUCCESSFUL` in 2m 42s.
- `python scripts/dev.py run --serial 8AKY0M32X` — passed during implementation; debug APK installed on the Pixel 3 XL.
- `python scripts/dev.py workflow` — passed with the repository pointer `IDLE`.
- `git diff --check` — passed after the evidence and closeout draft were written.

## Limits

Installed Pixel evidence covers the Sun descending through the scene horizon
and a later state with the full Sun below it. The crossing cue is mostly
occluded by foreground artwork. No distinct installed Moon rise/set crossing
was captured; Moon projection and layer inclusion are covered by focused tests.
No broad accessibility, RTL, TalkBack, or system/environment matrix is claimed.

## Closeout

OX-LUN.8 is recorded DONE. The roadmap records the outcome and board approval.
No conventional cycle was created; `.codex/current.md` remains `IDLE`. The
approved artifacts and evidence are ready for the authorized scoped commit and
push. Unrelated pre-existing worktree changes are not part of this closeout.
