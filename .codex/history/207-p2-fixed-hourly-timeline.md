# Cycle 207 — P.2.30 fixed hourly timeline

Date: 2026-12-11 · Roadmap item: P.2.30

## Outcome

Implemented and installed the fixed local-date hourly timeline on active-catalog and fixture/debug surfaces. Daily mode retains its navigation and artwork. Hourly ticks, date header, and mapped weather-event markers stay stationary while the selector follows the existing selected-time authority. Sticky Now is active only in daily mode.

The owner authorized this experimental sequence with implementation and verification before board preparation. The behavior and UI artwork boards are post-implementation review records; no pre-implementation board approval or standard cycle activation is claimed. The archived plan records that deviation and the board fingerprints.

## Slice outcome

- **P.2.30 — DONE:** The fixed hourly axis uses real local-day duration, keeps the terminal midnight non-selectable, projects existing condition changes at source times, retains fixture fractional selection, resolves 7:00 AM entry and coverage fallbacks, and preserves exact selected time on return. Installed catalog and fixture/debug checks passed on Pixel 3 XL. Sticky Now and main-view interactions were checked within scope.

## Verification performed

- Focused fixed-axis and existing time-axis unit tests passed (`BUILD SUCCESSFUL in 10s`).
- `python scripts/dev.py run --serial 8AKY0M32X`: build, install, and launch passed (`BUILD SUCCESSFUL in 5s`; `Success`).
- Installed checks passed for daily-to-hourly entry, rightward later-time scrub, fixed axes and markers, hourly single tap, hourly double tap, main-area return, location sign action, fixture/debug fractional selection, Sticky Now restoration, and a 1.2-second stationary hold on each surface. Before/after hold screenshots were pixel-identical.
- `python scripts/dev.py workflow`: `Workflow scaffold: OK`; the standard pointer remains `IDLE`.
- `git diff --cached --check` and `git diff --check`: both passed after all P.2.30 artifacts were staged and immediately before commit.
- `python scripts/dev.py contract`: failed on the existing shared-worktree debug manifest allowlist assertion for `.data.debug.DebugLunarPhaseExperimentActivity`, outside P.2.30.
- Earlier full suite: 332 tests, 8 failures, 2 skipped, all outside P.2.30. The exact failure groups and limitations are listed in `.codex/test-artifacts/207-p2-fixed-hourly-timeline/README.md`.

## Evidence and limits

Evidence index and installed captures: `.codex/test-artifacts/207-p2-fixed-hourly-timeline/README.md`. Specification patch: `.codex/test-artifacts/207-p2-fixed-hourly-timeline/specification-diff.patch`. Archived plan and explicit sequence deviation: `.codex/history/plans/207-p2-fixed-hourly-timeline.md`.

No installed DST capture or RTL, TalkBack, font-scale, broad environment, or system acceptance is claimed. The full unit suite was not rerun after the final main-area tap route change; focused axis tests and installed build were repeated after source changes.
