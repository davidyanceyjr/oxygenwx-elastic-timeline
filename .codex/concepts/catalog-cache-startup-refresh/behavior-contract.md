# Catalog cache startup, refresh, and startup-time behavior

**Status:** Proposed board for owner review; implementation already exists in the working diff. This artifact does not record approval or authorize additional implementation.

## Scope traced from the implementation

- On saved-location startup, look up the location- and dataset-matched LIVE catalog.
- When a usable cache exists and policy calls for refresh, publish it as the active stale catalog while the LIVE source request is in flight.
- Render a compact selected-time forecast summary while the full timeline presenter is prepared off the UI thread.
- When a usable source response arrives, activate it and continue to the full timeline. When refresh has no usable response, retain the cache and resolve loading with the refresh outcome.
- Prepare hourly timeline projections for the selected local day and adjacent days first; memoize day projections by `LocalDate` so other days can be produced on demand.

## Behavior and boundaries

1. **Cache identity:** only a cache matching the requested location and dataset may be shown for that request. The board does not propose cross-location fallback.
2. **Refresh policy:** a forced refresh, missing stored timestamp, missing cache `asOf`, local-date change at the selected location, cache older than the eager-refresh threshold, or a future stored timestamp requests source refresh. Otherwise valid cached data can be served with refresh skipped. Freshness is tracked separately from whether refresh is due.
3. **Stale-first publication:** when refresh is due and a cached recording is available, publish it with `delivery=CACHE`, `freshness=STALE`, and `loading=true`; then continue the source request. A usable cache is not blocked behind provider latency.
4. **Source success:** a usable LIVE result is validated, persisted when possible, then becomes active. Selection is chosen against the new interval using the prior selected instant or pending anchor where available; refresh must not silently retarget selection.
5. **Source failure:** if the source has no usable result, the cached recording remains the repository result and active forecast. Loading resolves and the refresh status remains observable. With no usable cache, there is no forecast to publish and existing unavailable/error handling applies.
6. **Presentation handoff:** while an active view generation has no ready presenter, show the startup summary using the active catalog's nearest fact to the selected instant, location, local time, temperature, conditions, optional apparent temperature, an update/opening status, and the location chooser. Build `CatalogTimelinePresenter` on `Dispatchers.Default`; then render the full timeline.
7. **Progressive timeline preparation:** initially prepare hourly projections for the selected date and its immediate neighbors. Compute each date's hourly projections on demand and retain them in a concurrent date-keyed cache.

## Preserved semantics

- Catalog weather remains location-scoped and dataset-scoped; provider I/O stays in the data path.
- The selected `Instant` remains authoritative. Cache display and presenter work do not advance it based on wall-clock or refresh completion.
- Supported source values remain presentation inputs; this board adds no plausibility filtering or new weather meaning.
- Existing timeline, location selection, and source-specific routes remain in place outside the startup/loading handoff.

## Review questions

- Does the startup summary show enough provenance while cached data is displayed? Current UI text says “Saved forecast · updating in background” and does not explicitly label freshness as stale.
- Should a failed startup refresh be called out on the interim summary, or is the refresh status in the full timeline sufficient? The current summary has no explicit error line.
- Is the selected day plus its adjacent days the intended initial hourly projection window?

## Acceptance ideas for a future bounded slice

- A usable stale cache appears before a deliberately slow source response completes; a successful response replaces it.
- A failed refresh keeps the cached forecast active, exposes the failure status, and resolves loading; no-cache behavior remains the established unavailable path.
- Selected instant and location stay stable through the cache-to-source handoff.
- The startup summary is visible while presenter construction is pending, then yields to the complete timeline.
- Hour projections are ready for selected and adjacent local dates; later dates are projected on demand.
- Startup summary and resulting timeline retain readable facts and working location/timeline interactions.
