# P.2.32 — Supported weather-event marker contract

This is a post-implementation behavior record for the experimental P.2.32 update. It captures the owner-directed decisions and the behavior implemented in cycle 208; it is not presented as a pre-implementation board approval.

## Event input and identity

- Active-catalog markers are projected from the selected local date's declared `CatalogField.CONDITIONS` expected points. Points are processed by exact `Instant` order. The presenter requires an exact fact at that expected instant whose condition value is supported, then uses `CanonicalForecastProjection` and its existing `WeatherEventPriority` selection/fallback.
- Catalog event identity is the selected `WeatherEventId`. Day/night variants remain separate identities, including `SUNNY` / `CLEAR_NIGHT`, `MOSTLY_SUNNY` / `MOSTLY_CLEAR_NIGHT`, and `PARTLY_SUNNY_CLOUDY` / `PARTLY_CLOUDY_NIGHT`. The symbol is the existing symbol for that selected source event.
- Fixture/debug markers use each complete source hour's `PresentedCondition` identity and existing condition-to-symbol mapping. Their timestamps remain the source `LocalDateTime` values.
- Marker time is the first supplied sample time for the event sequence/change. It does not claim physical onset and never substitutes an invented `:30` midpoint.

## Continuity and gaps

- Emit the first supported mapped event in each sequence and every later change in exact event identity. Repeating the same identity produces no additional marker.
- An expected point with no exact supported condition, an empty or unsupported condition, or no mapped event emits no marker and clears the prior identity. The next supported point emits a marker even when its identity matches the event before the break.
- Start a new sequence before a point when the elapsed `Instant` gap from the immediately preceding expected condition point is greater than one hour. Exactly one elapsed hour remains continuous. Using elapsed time makes the rule stable across DST transitions.
- The event list is a presentation projection only. It does not alter catalog facts, fixture samples, selected-time authority, condition carry rules in the main view, provider inputs, or accessible forecast rows.

## Hourly display and retained behavior

- The selected `Instant` or existing fixture fractional hour continues to determine the selected date and selector position. Scrubbing moves only the selector; markers, ticks, and the date heading stay fixed.
- Catalog and fixture/debug views display the same projected event sequence. Existing two-lane marker staggering is retained. Near a horizontal edge, the glyph shifts inward only as far as needed to stay visible; its tether remains anchored to the exact event time.
- Daily navigation, tap travel, hourly entry/exit, local-day/DST bounds, selected-time behavior, and daily-only Sticky Now behavior remain governed by P.2.30 and earlier accepted contracts.
- No 24-hour detail panel, provider or scene change, new symbol artwork, or new weather fact is in scope.

## Scoped acceptance

- A constant supported day produces one marker at its first sample.
- A repeated condition produces no duplicate marker; a changed event identity produces a marker at its source sample instant.
- A missing/unsupported expected point or a gap greater than one elapsed hour restarts the sequence. A resumed same identity produces a new marker. A gap of exactly one hour does not restart continuity.
- Distinct day/night event IDs remain distinct markers. An unavailable date with no condition point support produces no markers.
- The installed active-catalog and fixture/debug hourly views retain source-time alignment and keep an edge-time glyph visible without moving its tether.
