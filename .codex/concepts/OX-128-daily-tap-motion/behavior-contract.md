# OX-128 daily timeline tap motion — behavior contract

## Approved implementation direction

- A recognized single tap on a daily timeline selects its exact touched instant.
- Move linearly through selected time. A displacement of 84 elapsed hours (the playhead to the 3.5-day viewport edge) takes 7,000 ms. Shorter moves scale by distance; the implementation uses a 180 ms minimum. A full 7-day viewport displacement takes 14 seconds.
- Tapping the active-catalog NOW day block selects `clock.instant()` directly, without travel animation.
- The active timeline and weather scene are projections of the same selected instant on every animation frame.
- Any timeline tap while the motion is active cancels at the current interpolated instant and ignores the tap location. The next tap maps its target from that paused instant and starts a new trip.
- Manual drag remains immediate. A pointer that begins while moving pauses the animation; if it becomes a drag, drag deltas apply from that pause point.
- Preserve the existing double-tap recognition window and its daily 7:00 AM hourly-entry behavior. Hourly single taps remain no-ops; hourly double-tap returns to daily and preserves the exact instant.
- The existing single/double-tap disambiguation window remains before a single tap begins motion.
- The NOW block direct selection uses the same tap recognition window; it skips only the travel animation.

## Boundary and data invariants

- Clamp only to the supported catalog interval. Do not fabricate time or weather outside it.
- Do not animate a separate scene clock. Every scene update follows the authoritative selected instant.
- Daily representative summary placement does not retarget the selected instant.
- RTL coordinate mapping continues to use the existing logical-axis conversion.

## Source and evidence

- Implementation: CatalogForecastTimeline and ElasticForecastTimeline.
- Shared timing and interpolation math: TimelineTapMotion.
- Focused tests: TimelineTapMotionTest.
- Pixel 3 XL interaction captures and command record: .codex/test-artifacts/timeline-tap-motion-experiment/README.md.
- Owner-approved product behavior is recorded in docs/SPECIFICATION.md and docs/OXYGEN_EXPERIENCE_SPECIFICATION.md.

This package was prepared after implementation and device verification in the owner-authorized reverse sequence. The product owner approved the behavior and UI artwork boards on 2026-12-05; exact package fingerprints are recorded in `owner-approval.md`.
