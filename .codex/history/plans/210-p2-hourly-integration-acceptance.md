# Cycle 210 — P.2.36 fixed hourly integration acceptance

**Record:** Experimental execution plan and terminal outcome

**Date:** 2026-12-13

**Cycle ID:** `210-p2-hourly-integration-acceptance`

**Slice:** P.2.36, cross-cutting TEST

**Disposition:** INCOMPLETE; acceptance remains open for corrective follow-up.

**Owner scope direction (2026-12-13):** TalkBack traversal and accessibility-action invocation are excluded from P.2.36 acceptance. Do not treat their absence as an open obligation for this hourly-timeline roadmap. The original approved boards and test attempt are retained as historical artifacts; this direction supersedes their TalkBack test clauses for P.2.36 only. It does not change accessibility behavior or broader product accessibility requirements.

## Objective and authorized order

Verify the integrated fixed-day hourly timeline on both active-catalog and fixture/debug routes against the P.2.30 and P.2.32 contracts and P.2.35 transition/selection ownership. The owner explicitly authorized the experimental workflow sequence and tests, selected current-local-time entry focus, hourly-mode continuity across catalog context replacement, retargeting from the visible frame, and gating timeline taps/drags during transition. The owner approved both P.2.36 boards on 2026-12-13.

The execution followed the owner's reversed sequence: acceptance and implementation setup were performed before the package was saved. This is an experimental record, not a standard cycle activation. `.codex/current.md` remains `IDLE` and `python3 scripts/dev.py workflow` remains the canonical pointer check.

## Scope and limits

The test matrix covered active and fixture hourly layouts, selection continuity, timeline gestures, date changes from the main view, LTR/RTL, reduced motion, narrow/landscape viewports, larger fonts, and readable day/night examples. The fixture Activity lacked its required application clock; the debug-only entry now supplies `LocalAppClock` and focused tests plus installed fixture interaction passed.

The debug catalog picker then crashed while automatically constructing the SG.4 replay, before source-origin replacement could be exercised. `sg4GapRecording` uses anchor−24 and anchor−23, outside `CatalogWindow`'s anchor−14 through anchor+13 date envelope. The defect is retained as a bounded correction rather than silently broadening this acceptance record. No installed DST date was forced, and the full suite/contract check did not pass. TalkBack was attempted, but its traversal/action checks are excluded from P.2.36 by the owner direction above. The remaining acceptance gaps prevent P.2.36 from reaching DONE.

## Verification authorization and results

- The focused command and `BUILD SUCCESSFUL` result are recorded in `.codex/test-artifacts/210-p2-hourly-integration-acceptance/focused-acceptance-tests.log`.
- `python3 scripts/dev.py run --serial 8AKY0M32X` built, installed, and started the debug app. Output is in `device-run-after-fix.log`.
- `python3 scripts/dev.py test` reported 339 tests completed, 8 failed, and 2 skipped. Exact names are in the evidence README and `unit-tests.log`.
- `python3 scripts/dev.py contract` exited 1 on the debug manifest's `DebugLunarPhaseExperimentActivity` entry; output is in `contract-rerun.log`.
- Installed interaction captures and direct observations are indexed in `.codex/test-artifacts/210-p2-hourly-integration-acceptance/README.md`.
- Temporary device settings were restored and recorded in that README.

## Approved board package fingerprints

The owner approved both the behavior and UI artwork boards on 2026-12-13. The complete package is:

| File | SHA-256 |
| --- | --- |
| `.codex/concepts/P.2.36-hourly-integration-acceptance-behavior-board.dot` | `489916081ae724bdb44cb7fb97278b6cf0da94ab08f841f69e957d5011feaabd` |
| `.codex/concepts/P.2.36-hourly-integration-acceptance-behavior-board.svg` | `fa7eb21564faaa4a19acf3b14bbf90852839b1cee7ee0cc8dd5723d56ff756fa` |
| `.codex/concepts/P.2.36-hourly-integration-acceptance-behavior-board.png` | `f2223c45f4e6fef22486db1196e697133a7b1a405e08a02b100c9792956e6cd4` |
| `.codex/concepts/P.2.36-hourly-integration-acceptance-behavior-contract.md` | `7625dc0af3112a3d879ae208bf48854635396b5efb02bdbeaee4cac51edae53c` |
| `.codex/concepts/P.2.36-hourly-integration-acceptance-ui-artwork-board.svg` | `93858abf437214e40dab097cf17d18d6d2a2f0daa820e31897b3c66b30ba10d4` |
| `.codex/concepts/P.2.36-hourly-integration-acceptance-ui-artwork-board.png` | `3436f006f8aee7f09a82d9dec26b7efb4d08810e9beb2742caeacbbe5b731f88` |
| `.codex/concepts/P.2.36-hourly-integration-acceptance-ui-assets/active-daily-return.png` | `e4c7a537223ea80883822a4ee1a59b281e2aeb459eb4b3698c2850cec7fe58c6` |
| `.codex/concepts/P.2.36-hourly-integration-acceptance-ui-assets/active-hourly-ltr.png` | `4ae29fce42d0bac438bc54e7d557750555fc3d1cc6da6c6e0a910a034d924581` |
| `.codex/concepts/P.2.36-hourly-integration-acceptance-ui-assets/fixture-storm-ltr.png` | `1daf51dda3d3be133e871b88acfd5b75d336ab00b446ffb6d07e68b361aa6a06` |
| `.codex/concepts/P.2.36-hourly-integration-acceptance-ui-assets/fixture-storm-rtl.png` | `fb662aa7f55ce8f57c60a7a991245c47cfc25726996bf10d97eee1cda212eeff` |
| `.codex/concepts/P.2.36-hourly-integration-acceptance-ui-assets/landscape-rtl.png` | `3ffb18c72ee7c2a42bf4b142b2c467d5378c40d27d8eb9b3648b97a6451e92d8` |
| `.codex/concepts/P.2.36-hourly-integration-acceptance-ui-assets/large-font-rtl.png` | `6b01273919b9bc76647b6c7d0ebf03411f6d41f58ad5289998d2c8334bcc1c74` |
| `.codex/concepts/P.2.36-hourly-integration-acceptance-ui-assets/narrow-rtl.png` | `7e01357f7de299bd262ea137223aa0d5ef73d05f164c834634e43d950ea536ab` |

Both rendered boards were displayed using `DISPLAY=:0 feh --auto-zoom`.

## Follow-up proposal

The SG.4 replay date/support construction was corrected in Cycle 211. Resume the blocked LIVE/SIMULATED/REPLAY replacement checks and obtain an installed DST-date capture. TalkBack/browser/scale accessibility-action invocation is outside P.2.36 scope under the owner direction above. Disposition the unrelated full-suite and manifest-contract failures without claiming them as hourly passes. This follow-up proposal is not a new slice or authorization to change provider/catalog behavior.

## Terminal record

P.2.36 has a terminal experimental result of **INCOMPLETE**, not DONE. Actual passing evidence, exact failures, and unmet obligations are preserved in `.codex/test-artifacts/210-p2-hourly-integration-acceptance/README.md`. The canonical roadmap and current pointer were not changed.

## Owner scope update

The owner later removed TalkBack traversal and accessibility-action invocation from this roadmap's acceptance scope. Cycle 210's failed/unverified TalkBack attempt remains historical evidence only; it is not a P.2.36 exit criterion. After Cycle 211, the remaining installed acceptance is the LIVE/SIMULATED/REPLAY replacement matrix and a DST-transition date capture. P.2.36 remains INCOMPLETE until those scoped checks are completed or dispositioned.
