# OX-122 Behavior Board — Selected local date on the Urban Park sign

**Status:** Draft for owner review. This package has not been approved.

## Objective and dependency

Show the selected forecast date on the existing Urban Park sign. OX-122 is the sole `NEXT` slice and depends on OX-115, which is `DONE`. OX-115 replaced the Park planes while preserving app-owned overlays and explicitly excluded changing overlay geometry; OX-122 adds this separate, bounded date label on the Foreground sign.

## Behavior contract

1. The displayed date is derived from the authoritative `selectedInstant` and the selected location's IANA `ZoneId`: `selectedInstant.atZone(zone).toLocalDate()`.
2. The visible line on the arch is `EEE` in `Locale.US`, uppercased (for example, `SAT`). The visible line on the lighter crossboard is `MMMM d`, uppercased (for example, `DECEMBER 5`). The visible sign omits the year.
3. Timeline scrubbing retains the existing exact-instant selection. Recompute from each selected instant; the displayed date changes only when that instant projects to a different local date in the selected zone.
4. The accessible description preserves the full date using the full weekday and month/day (for example, `Date on sign: Saturday, December 5.`).
5. Paint the weekday on the arch and the larger month/day on the lighter crossboard below. Keep both labels on their existing angled wooden surfaces. The latest owner-directed optical adjustment places the weekday 7 rendered pixels left of its prior centered position on the 1440-pixel reference viewport; the month/day geometry stays centered on its board.
6. Keep weather values, timeline gestures and selection authority, sign artwork, other worlds, and other Urban Park theme behavior unchanged. Do not derive or modify weather data.

## Boundary examples and evidence

- `2025-01-29T05:59:00Z` and `2025-01-29T06:01:00Z` in `America/Chicago` produce Tuesday, January 28 and Wednesday, January 29.
- `2026-01-01T05:59:00Z` and `2026-01-01T06:01:00Z` in `America/Chicago` produce Wednesday, December 31 and Thursday, January 1. The year changes in the local date calculation but remains absent from the sign.
- Installed daily-scrub and hourly-cross-midnight date changes are recorded in `.codex/test-artifacts/191-park-selected-date-sign/README.md` with screen captures and UI hierarchy evidence. The latest `after-weekday-minus-7px.png` and matching hierarchy show the final `SAT / DECEMBER 5` state; `before-weekday-minus-7px.png` is its pre-adjustment comparison.

## Implementation diff basis

The package is grounded in the OX-122 implementation and refinement commits:

- `7d95125` adds `UrbanParkDateSign`, connects its selected instant/zone to Urban Park composition, and paints the two sign labels.
- `15a4cbc` aligns the two text regions with their respective slanted wood surfaces.
- `d519eee` spells out the month and enlarges the crossboard line.
- `0d7e9ce` and `1f43012` refine visual centering after installed screenshot review.
- `2bbcde8` moves the weekday 7 pixels left on the 1440-pixel reference viewport and asserts that delta in the focused geometry test.

Relevant implementation paths: `UrbanParkDateSign.kt`, `UrbanParkComposition.kt`, `AtmosphericScene.kt`, and `UrbanParkDateSignTest.kt`.

## Review boundary

This board proposes the selected-local-date flow and its Park sign presentation only. It does not change date/time selection, timezone rules, weather facts, scene artwork, renderer behavior outside the date surfaces, other worlds, or accessibility-wide acceptance. No additional decision is left open in this draft; owner approval is still pending for the complete behavior and UI artwork package.
