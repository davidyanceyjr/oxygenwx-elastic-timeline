# P.2.32 supported weather-event markers — evidence

Cycle 208 follows P.2.30 cycle 207 chronologically. This experimental slice was authorized to implement and verify before preparing its behavior and UI artwork boards. The canonical cycle pointer remains `IDLE`; the repository roadmap has no `NEXT` entry for this out-of-order slice.

## Accepted behavior decisions

- A missing, empty, unsupported, or unmapped expected condition point restarts event continuity.
- A gap greater than one elapsed hour between consecutive expected condition support points restarts continuity; exactly one elapsed hour does not.
- Catalog comparison uses exact `WeatherEventId` values. Day/night event IDs remain distinct.
- Fixture/debug comparison uses the existing `PresentedCondition` identity.
- Markers use the actual source sample timestamp. A marker identifies the first supplied sample of an event, not its verified physical onset.
- Existing two-lane marker staggering remains. At an axis edge, the glyph may inset while its tether stays on the exact source-time coordinate.

## Focused verification

Command:

```text
./gradlew :app:testDebugUnitTest --tests 'com.oxygen.weather.timeline.presentation.FixedLocalDayAxisTest' --tests 'com.oxygen.weather.timeline.presentation.CanonicalForecastProjectionTest'
```

Result: **PASS** — `BUILD SUCCESSFUL` (43 actionable tasks; 7 executed, 36 up-to-date). The focused classes cover exact expected support, missing and unsupported point resets, a gap greater than one hour, exact one-hour continuity, exact event identity including day/night distinctions, no condition support, and fixture source timestamps.

`git diff --check` passed. No full test suite, lint, RTL, TalkBack, reduced-motion, performance, or cross-cutting system matrix was run; those remain outside this slice.

## Installed Pixel 3 XL evidence

Device: Pixel 3 XL, serial `8AKY0M32X`, physical resolution 1440 × 2960, America/Chicago.

- `pre-implementation-active-catalog-hourly.png` — P.2.30 fixed-date hourly view before the P.2.32 marker projection change.
- `post-implementation-active-catalog-hourly.png` — installed active-catalog route after the change. A daily double-tap entered Saturday Dec 12 at 7:00 AM; the date heading and ticks remain fixed while markers align to source samples.
- `post-implementation-fixture-hourly.png` — installed `DebugForecastActivity` Short rain event profile, Saturday Oct 3 at 7:00 AM, with its `DEMO DATA` label. The midnight event glyph is fully visible while its tether remains at the midnight axis coordinate.

The available installed dates did not present an actual missing-point or greater-than-one-hour catalog gap, so those semantics are established by the focused projection tests rather than claimed from these screenshots. No DST date was forced into installed evidence.

Build/install command: `python scripts/dev.py run --serial 8AKY0M32X` — **PASS**, build completed and streamed install succeeded. Screenshots were taken with `python scripts/dev.py screenshot --serial 8AKY0M32X --output <path>` and copied here.

## Boards and specification

- Behavior source/render: `.codex/concepts/P.2.32-weather-event-compression-behavior-board.dot` and its `.svg` / `.png` renders.
- Behavior contract: `.codex/concepts/P.2.32-weather-event-compression-behavior-contract.md`.
- UI artwork source/render: `.codex/concepts/P.2.32-weather-event-markers-ui-artwork-board.svg` and `.png`.
- The behavior and UI artwork were displayed with `DISPLAY=:0 feh --auto-zoom` after implementation. They document the as-built result, not pre-implementation approval.
- `specifications.diff` records the P.2.32 acceptance update to `docs/SPECIFICATION.md` and `docs/OXYGEN_EXPERIENCE_SPECIFICATION.md`.
