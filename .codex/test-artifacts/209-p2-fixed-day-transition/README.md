# P.2.35 implementation and review evidence

**Cycle record:** `209-p2-fixed-day-transition`
**Date:** 2026-12-13
**Review state:** both boards approved by the owner on 2026-12-13.

## Implemented behavior

- Daily double-tap enters hourly focused on current local wall time on the touched date. On today's active-catalog date it uses the exact current `Instant`; on another date it maps that local wall time into the date. Fixture/debug entry maps device-local wall time to the touched fixture date and keeps fractional-hour selection.
- Partial coverage clamps inside the touched date and communicates the adjustment. A wholly uncovered date selects the first covered date supporting that wall time, or the earliest selectable instant when none supports it.
- Entry and exit animate from the currently visible frame over 260 ms. Animation does not write time. Reduced motion settles directly. Timeline taps and drags are consumed while the transition is in flight; accessible scale actions and external selection remain available.
- Hourly mode survives active-catalog generation replacement and follows the coordinator's preserved or clamped selection. Sticky Now stays inactive through hourly entry and exit, then resumes with daily ownership.
- Fixture/debug hourly selection labels include the retained fractional minute; weather facts continue to use existing source-hour support.

## Authorized focused verification

The owner authorized implementation and testing. The focused unit-test command completed successfully; on this final repeat Gradle reported the selected test task `UP-TO-DATE`.

```text
./gradlew :app:testDebugUnitTest \
  --tests 'com.oxygen.weather.timeline.presentation.FixedLocalDayAxisTest' \
  --tests 'com.oxygen.weather.timeline.presentation.TimelineModeTransitionTest' \
  --tests 'com.oxygen.weather.timeline.presentation.ElasticTimeAxisTest' \
  --tests 'com.oxygen.weather.timeline.presentation.CanonicalForecastProjectionTest'
```

Output: [`focused-unit-tests.log`](focused-unit-tests.log), `BUILD SUCCESSFUL`.

Installed build/run command:

```text
python3 scripts/dev.py run --serial 8AKY0M32X
```

Output: [`device-run.log`](device-run.log), `BUILD SUCCESSFUL`, streamed install `Success`, activity started.

Device: Pixel 3 XL (`8AKY0M32X`), 1440×2960, `America/Chicago`. The global animator scale was restored and read as `1.0` after the reduced-motion capture.

## Installed evidence

- Active catalog current-time entry and return: `active-current-target-before.png`, `catalog-current-time-entry.png`, `catalog-current-time-transition-final.png`, `catalog-current-time-exit-final.png`; [`catalog-current-entry.xml`](catalog-current-entry.xml) exposes selected `8:18:06 AM CST` and the supported `8:00 AM CST` source fact.
- Fixture/debug current-time entry and return: `fixture-current-target-before.png`, `fixture-current-time-transition.png`, `fixture-current-time-hourly-final.png`, `fixture-current-time-exit.png`; [`fixture-current-entry-final.xml`](fixture-current-entry-final.xml) exposes `8:43 AM` while the fixture selection retains its fractional hour.
- Transition retarget from the visible frame: `fixture-entry-before-retarget.png`, `fixture-retarget-mid-exit.png`, `fixture-retarget-settled-daily.png`.
- Timeline pointer gating during entry/exit: `catalog-gated-entry.png`, `catalog-gated-taps.png`, `catalog-exit-drag-gated.png`, `catalog-exit-tap-gated.png`, `fixture-after-gated-entry.png`, `fixture-gated-taps.png`, `fixture-hourly-exit.png`.
- Hourly persistence across catalog replacement: `catalog-hourly-before-replacement.png`, `catalog-after-location-replacement.png`, and [`active-hierarchy.xml`](active-hierarchy.xml). The preserved 7:00 AM selection in this replacement scenario is the existing selection being retained; it is not the daily double-tap entry target.
- Direct settling with reduced motion: `fixture-reduced-motion.png` (captured with animator scale disabled; device setting restored afterward).

The UI board uses cropped copies of representative captures under `.codex/concepts/P.2.35-hourly-mode-transition-ui-assets/`; original full-screen captures remain here.

## Specification and board package

- [`specification.diff`](specification.diff) records the P.2.35 additions and current general-rule wording in both controlling specifications.
- Behavior board: `.codex/concepts/P.2.35-hourly-mode-transition-behavior-board.dot` with SVG and PNG renders.
- UI artwork board: `.codex/concepts/P.2.35-hourly-mode-transition-ui-artwork-board.svg` with PNG render and linked screenshot crops.
- The owner approved this package on 2026-12-13, including the current-time rule: use the exact current instant when the touched catalog date is today; map current local wall time to another touched date.

## Limits

This evidence is slice-local. It does not claim RTL, TalkBack, broad accessibility, or full system acceptance; those remain in the dedicated P.2.36 TEST proposal.
