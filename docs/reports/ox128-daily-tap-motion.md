# Daily timeline tap motion — experimental implementation

Date: 2026-12-05

Device: Google Pixel 3 XL (8AKY0M32X, 1440×2960 at 560 dpi)

## Behavior

A single daily-timeline tap animates the authoritative selected instant toward the exact touched time. Motion is linear in elapsed time: 84 hours from the centered playhead to a 3.5-day edge takes 7 seconds. Duration scales with the distance and has a 180 ms minimum. A tap anywhere on the timeline during the motion stops at the current instant and ignores that tap's location. The next tap starts a new trip from that pause point. Manual dragging remains immediate.

The active-catalog NOW day block is an exception: a recognized tap selects the current instant directly without travel animation. If a tap begins during a trip, it still pauses and ignores its location; a following NOW-block tap jumps directly to now.

The existing tap-recognition window remains so a daily double-tap still enters hourly mode at the touched date's 7:00 AM target. Hourly single taps remain no-ops; hourly double-tap still returns to daily while preserving the exact instant. The selection and weather scene both derive from the same interpolated instant during movement.

## Implementation

- CatalogForecastTimeline and ElasticForecastTimeline animate the selected instant/hour on animation frames, cancel on a new pointer down, and begin a new trip from the paused value.
- TimelineTapMotion contains shared duration and interpolation helpers.
- TimelineTapMotionTest checks 7-second/84-hour calibration, proportional timing, the short-trip floor, and interpolation endpoints.
- docs/SPECIFICATION.md and docs/OXYGEN_EXPERIENCE_SPECIFICATION.md record the owner-approved behavior change.

## Verification and evidence

- ./gradlew :app:testDebugUnitTest --tests com.oxygen.weather.timeline.ui.TimelineTapMotionTest — passed, 2 tests.
- python scripts/dev.py run --serial 8AKY0M32X — debug build succeeded, installed, and launched on the connected Pixel 3 XL.
- The Pixel captures show the selected date/time and scene changing during motion, a pause tap holding the same selected state across the immediate and one-second-later captures, and a later tap advancing toward a new destination. Capture filenames and exact device notes are in .codex/test-artifacts/timeline-tap-motion-experiment/README.md.
- The owner confirmed the NOW-block direct jump on the connected device after the behavior was clarified. A separate before/after capture of that tap was not retained.
- A rapid pause-tap sequence produced identical screenshots before and one second after the pause; the pair is retained as `11-paused-before-now.png` and `12-paused-one-second.png` in the experiment artifact directory.

No broad RTL, TalkBack, accessibility, system, performance, or full-suite test was run. The single-tap animation retains the existing double-tap disambiguation window before travel begins. The product owner approved both the behavior and UI artwork board packages on 2026-12-05; their exact file fingerprints are recorded in `.codex/concepts/OX-128-daily-tap-motion/owner-approval.md`.
