# Cycle 208 — P.2.32 supported weather-event markers

**Status:** Completed experimentally on 2026-12-12. Owner authorized implementation and focused verification before behavior/UI artwork boards. Boards and specification text were then prepared to document the as-built behavior.

**Implementation/evidence commit:** `bc776e8` — pushed to `origin/main` on 2026-12-12. The final closeout record is committed separately after the implementation/evidence package.

## Outcome

Catalog hourly event markers now derive from exact selected-date `CONDITIONS` support points and the existing canonical event projection. The selected `WeatherEventId` is carried in the presentation value and compared exactly, so day/night event identities remain distinct. An expected point with missing, empty, unsupported, or unmapped conditions resets continuity. A gap greater than one elapsed hour between consecutive expected support points also resets it; exactly one hour remains continuous. The next supported sample starts a marker even if it repeats the earlier identity.

Fixture/debug markers now carry `ForecastSourceHour.time` and `PresentedCondition` through projection and draw at that source hour rather than the former hourly index/`:30` coordinate. The active catalog and fixture/debug renderers keep event markers on the stationary hourly axis. At the axis edge, the glyph moves inward just enough to stay visible while its tether stays at the actual sample coordinate.

Underlying facts, source support, canonical event priority, selector authority, daily behavior, P.2.30 date geometry, main-view composition, and Sticky Now daily-only behavior were not changed.

## Verification

- `./gradlew :app:testDebugUnitTest --tests 'com.oxygen.weather.timeline.presentation.FixedLocalDayAxisTest' --tests 'com.oxygen.weather.timeline.presentation.CanonicalForecastProjectionTest'` — **PASS**, `BUILD SUCCESSFUL` (43 actionable tasks; 7 executed, 36 up-to-date).
- `python scripts/dev.py run --serial 8AKY0M32X` — **PASS**, debug build completed, install succeeded, MainActivity launched.
- Pixel 3 XL installed screenshots show the active-catalog hourly timeline and the fixture/debug hourly timeline. The fixture screenshot also verifies the midnight glyph remains visible with its tether at the left boundary.
- `git diff --check` — **PASS**.
- Full test suite, lint, RTL, TalkBack, reduced motion, performance, and broad system acceptance were not run. No installed source gap or DST date was available in the captured states; gap and event-identity semantics are covered by the focused unit checks.

## Durable outputs

- Evidence and screenshots: `.codex/test-artifacts/208-p2-supported-event-markers/`.
- Archived plan: `.codex/history/plans/208-p2-supported-event-markers.md`.
- Behavior source and renders: `.codex/concepts/P.2.32-weather-event-compression-behavior-board.dot`, `.svg`, `.png`.
- Behavior contract: `.codex/concepts/P.2.32-weather-event-compression-behavior-contract.md`.
- UI artwork board: `.codex/concepts/P.2.32-weather-event-markers-ui-artwork-board.svg` and `.png`.
- Controlling acceptance updates: `docs/SPECIFICATION.md`, `docs/OXYGEN_EXPERIENCE_SPECIFICATION.md`; their cycle diff is retained as `specifications.diff`.

The package is post-implementation documentation. It does not claim that board files were approved before code changes. The canonical roadmap pointer was left unchanged because this experimental slice was deliberately completed out of its normal sequence.
