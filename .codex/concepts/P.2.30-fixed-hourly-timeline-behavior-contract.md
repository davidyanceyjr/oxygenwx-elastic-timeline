# P.2.30 — Fixed hourly timeline contract

Prepared after implementation and installed review under the owner's explicit experimental workflow authorization. It records the implemented contract; it is not a claim that the package was approved before coding.

## Mode boundary

- Daily navigation, artwork, tap travel, and selection behavior stay as they were. Sticky Now belongs only to daily mode; its fill, docking, hit region, tap callback, and block-specific accessibility action are inactive from hourly entry through hourly exit, then resume in daily mode.
- Hourly mode shows one selected local calendar date over the usable width. Local midnight and next midnight define the full axis. The day occupies its real elapsed duration: 23, 24, or 25 hours. The right terminal midnight is a boundary and cannot be selected.
- The active-catalog selected `Instant` and the existing fixture fractional selected hour remain the only selection authorities. The displayed date and selector x-coordinate derive from that value. External selection routes may choose another date; the hourly axis follows.

## Entry and exit

- A daily timeline double-tap resolves the completing tap to a local date and normally enters at 7:00 AM.
- If 7:00 AM is outside coverage but the touched date contains a selectable interval, entry clamps to the nearest selectable instant within that date and announces the selected time. A date wholly outside the catalog retains P.2.22's earliest in-catalog 7:00 AM fallback. If no covered date has 7:00 AM, use the earliest selectable instant with an adjustment cue.
- An in-window date with missing forecast facts still opens. An accessible scale action without a touch coordinate keeps the current selection.
- Hourly single taps do nothing; stationary holds do not toggle mode. A rightward LTR drag selects later time; RTL mirrors direction. Scrubbing moves only the selector and remains inside the selected date. It does not move ticks, date labels, or markers, snap to events, or create minute-resolution weather.
- Hourly double-tap or main-area single tap returns to daily at the exact selected instant. Existing main-view return-to-now and non-block reset routes keep their own semantics.

## Event projection

- Reuse existing mapped weather symbols. Place a marker at the first supported condition and at each subsequent mapped condition change, at the source fact's actual valid time.
- A missing/unsupported symbol adds no marker and does not reset the previously supported symbol for change detection. Markers are a presentation projection; they do not replace hourly facts or imply additional forecast resolution.
- When changes are dense, stagger symbols over two compact lanes while retaining the exact x-coordinate for each source time.

## Implementation map

- `FixedLocalDayAxis.kt`: true local-day x projection and inverse, supported-interval clamping, DST-aware real hour ticks, fixture-day mapping, entry resolution, and event-change marker projection.
- `CatalogTimelinePresentation.kt`: obtains actual-time marker candidates from the existing per-hour presentation projection.
- `CatalogTimeLabScreen.kt`: renders and scrubs the fixed catalog date, gates Sticky Now to daily mode, and communicates entry clamping.
- `ElasticForecastTimeline.kt`: fixture/debug fixed-day rendering and scrubbing from its existing fractional hour.
- No provider, scene engine, main-view redesign, alert subsystem, or detailed weather display changes.
