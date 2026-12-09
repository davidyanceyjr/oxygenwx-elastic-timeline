# Behavior contract — Urban Park current tower clock and date

**Review status:** Proposal for owner review after implementation, under the explicitly authorized reverse workflow. Approval is pending.

## Scope

In Urban Park, the black tower panel displays, from top to bottom:

1. Current local time (`h:mm a`), visually dominant.
2. Current local weekday in full title case.
3. Current local month name and day in uppercase.

The three values use the current instant from `LocalAppClock` and the selected location's time zone. The scene refreshes its current instant at minute boundaries. Timeline selection remains authoritative for the forecast timeline and mural reader; scrubbing does not change the tower clock or date. Changing the selected location/time zone causes the current instant to be formatted in that location's local zone.

## State and transition contract

- **Scene active:** initialize from `LocalAppClock.current.instant()`; format time and date in the selected location zone; paint one row per value on the tower panel.
- **Clock minute changes:** update the current instant; time changes each minute and weekday/month/date change when local midnight is crossed.
- **Timeline scrub:** update selected forecast instant and its reader; do not feed that instant into tower time/date.
- **Location changes:** use the new selected location zone and label while preserving the live current instant as the clock source.

## Accessibility

The tower's date description is “Current date on tower: {weekday}, {month} {day}.” The blue location sign separately describes the local clock time. The scene combines these descriptions with the selected-time mural and wind reading.

## Code trace

- `ui/AtmosphericScene.kt`: minute-aligned `LocalAppClock` state; derives `UrbanParkDateSign` from `currentInstant` plus `locationTimeZone`; paints tower time/date surfaces.
- `presentation/scene/UrbanParkLocationSign.kt`: formats the live local time and accessible clock description.
- `presentation/scene/UrbanParkDateSign.kt`: formats current local weekday, month/day, and date description.
- `presentation/scene/UrbanParkLocationSurface.kt`, `UrbanParkDateSign.kt`, and `UrbanParkTowerPanel.kt`: tower row geometry and clipping.
- `ui/CatalogTimeLabScreen.kt` and `presentation/scene/UrbanParkComposition.kt`: selected forecast instant remains with the wall reader and no longer supplies tower date.
- `ui/AtmosphericScene.kt`: shared `urbanParkSlateTextStyle` uses bold `sans-serif-condensed` and cream pigment for the clock, mural family, and blue location sign. Lamp-post banner lettering is outside this scope.

## Authority boundary and proposal

Earlier accepted OX-122 and OX-126 records describe the tower/sign date as selected-date content. This implementation changes the tower's weekday and month/date to current-date content, as explicitly requested by the owner. This board proposes that current-time/current-date semantics govern the tower panel while selected forecast date and weather remain selected-time content elsewhere. It does not revise those historical slice records or the roadmap.

## Acceptance relationship

The installed Pixel 3 XL evidence shows the black panel populated by all three rows, with the time largest and narrow margins, and shows a Friday forecast selection while the tower stays at `5:34 PM / Monday / DECEMBER 7`. Focused date formatting tests passed. The full geometry test is limited by Android `Matrix.setPolyToPoly` being unavailable in local JVM tests; rendered geometry was inspected on-device. These are implementation evidence, not approval of this board or broad system/accessibility acceptance.
