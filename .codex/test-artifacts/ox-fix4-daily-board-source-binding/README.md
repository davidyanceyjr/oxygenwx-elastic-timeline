# OX-FIX.4 — Daily-board source binding

## Result

Daily high/low and the existing solar/lunar consumers now share an app-owned daily binding contract over the selected location's `CatalogWindow`. The selected instant maps to a `LocalDate` in the catalog's IANA timezone. A date-keyed scene lookup uses that same resolver with its exact source date. No daily field falls through to a neighboring date or an hourly sample.

The binding keeps the source date and timezone on every field. High/low values retain their real local-day support and canonical Celsius unit. Sunrise, sunset, moonrise, and moonset retain their exact absolute `Instant` and date association. Moon phase remains a date-associated fraction, including zero. Provider-supplied and derived temperature origins remain distinguishable, and missing values remain independent from unsupported fields.

## Source examples and behavior

- In `America/Los_Angeles`, selected `2026-01-02T07:59:59Z` resolves the `2026-01-01` summary; `2026-01-02T08:00:00Z`, the local midnight boundary, resolves `2026-01-02`. The first date's sample has provider high `7.0 °C`, low `0.0 °C`, and local-day support `[2026-01-01T08:00Z, 2026-01-02T08:00Z)`.
- On that first date, sunrise `2026-01-01T15:00Z`, sunset `2026-01-02T01:00Z`, and moonrise `2026-01-02T09:15Z` preserve their exact instants. Moonrise's source date remains January 1 even though the event is on January 2 in UTC. Moon phase `0.0` is supplied and has no event instant.
- In `America/Chicago` on `2026-10-28`, a missing provider high derives to `8.0 °C` from a complete three-point hourly support set with values `2.0`, `8.0`, and `5.0 °C`; the provider low `1.0 °C` keeps `PROVIDER_SUPPLIED` origin. The derived high records hourly derivation support separately from the full local-day support. When one supported hourly fact is absent, the high stays missing.
- A supported date with an absent daily field stays missing for that field only. For example, supplied sunrise does not fill absent sunset; an absent moonrise is independently missing. A field with no declared daily or derivation support is `Unsupported`, distinct from `Missing`. An out-of-window date is missing with `SOURCE_DATE_OUTSIDE_WINDOW`.

`CanonicalForecastProjection` consumes these bindings for selected-date high/low and legacy selected-event sun values, then applies display conversion after canonical resolution. `SemanticScenePlan` uses the same date resolver for its date-keyed sun/moon inputs and exposes the selected daily bindings. Existing scene behavior and daily condition/precipitation projection are preserved.

## Archived Chicago response coverage

The archived response at `app/src/test/resources/openmeteo/provider-response-public-chicago.json` is preserved exactly. Its manifest records capture time `2026-10-28T14:57:55.714828Z`, location timezone `America/Chicago`, 88,774 response bytes, and SHA-256 `928ce5248489795a2939f2bd4cfa09fc6f687ba88dbd205cde8ff55dc22bb8ef` (also recorded in the manifest).

The manifest's request parameters predate six fields in today's configured request lists. The capture requested 15 of the current 16 hourly fields and 7 of the current 12 daily fields. It does not contain:

- Hourly: `apparent_temperature`
- Daily: `sunrise`, `sunset`, `moonrise`, `moonset`, `moon_phase`

These are absent from the archived request and payload, rather than null values returned for requested fields. The capture therefore does not establish provider values or null behavior for them. `OpenMeteoCatalogMapperTest` constructs responses to verify mappings: `apparentTemperatureMapsIndependentlyAndKeepsWindowBoundaryEmpty`, `solar events map as absolute instants, remain nullable, and round trip through version 5`, and `lunar events and daily phase map independently and legacy versions 2 to 4 do not backfill typed events`. The archive was not refreshed or edited.

The current request inventory contains 16 hourly and 12 daily fields; all have canonical destinations and planned fixture-family owners in the [OX-FIX.2 source-binding matrix](../../concepts/OX-FIX.2-exact-selected-time-source-binding/source-binding-matrix.md). There are no current request keys marked `UNMAPPED`. The archive's partial coverage does not change that mapping inventory.

## Verification

Focused unit tests:

```text
./gradlew :app:testDebugUnitTest --tests 'com.oxygen.weather.timeline.data.catalog.CatalogWindowContractTest' --tests 'com.oxygen.weather.timeline.data.openmeteo.OpenMeteoCatalogMapperTest' --tests 'com.oxygen.weather.timeline.presentation.DailyFixtureBindingTest' --tests 'com.oxygen.weather.timeline.presentation.CanonicalForecastProjectionTest' --tests 'com.oxygen.weather.timeline.presentation.scene.SemanticScenePlanSolarPositionTest' --tests 'com.oxygen.weather.timeline.presentation.scene.SemanticScenePlanLunarModelTest'
```

Result: **54 tests, 0 failures, 0 errors, 1 skipped**. The skipped case is the existing buffered live-capture test `buffered live capture can emit a clipped v2 candidate and coverage report`.

Coverage includes the non-UTC selected-date boundary, exact source dates and event instants, phase zero, provider and derived temperature origins, separate day and derivation support, incomplete hourly support, independent missing fields, unsupported fields, out-of-window dates, projection parity, and existing solar/lunar scene consumers. Mapper tests cover the six fields absent from the archive using constructed responses.

## Boards

- [Behavior board](behavior-board.md) and editable [Graphviz source](behavior-board.dot), with SVG/PNG renders, trace the exact field-resolution branches and evidence limits.
- [UI artwork board](ui-artwork-board.md) with editable [SVG source](ui-artwork-board.svg) and PNG render shows the existing daily rail and daily forecast details as a source-derived schematic. It is not an installed screenshot or UI acceptance evidence.
- Board structure and rendering conventions were referenced from history commits `0ec8af9`, `66d0ac2`, and `6365d51`, all dated 2026-12-26. They are not evidence for this slice.

Board renders completed successfully with:

```text
dot -Tsvg -o .codex/test-artifacts/ox-fix4-daily-board-source-binding/behavior-board.svg .codex/test-artifacts/ox-fix4-daily-board-source-binding/behavior-board.dot
dot -Tpng -Gdpi=72 -o .codex/test-artifacts/ox-fix4-daily-board-source-binding/behavior-board.png .codex/test-artifacts/ox-fix4-daily-board-source-binding/behavior-board.dot
rsvg-convert --output .codex/test-artifacts/ox-fix4-daily-board-source-binding/ui-artwork-board.png .codex/test-artifacts/ox-fix4-daily-board-source-binding/ui-artwork-board.svg
```

## Changed behavior and limits

- Daily high/low and existing sun/moon consumers use the common daily binding resolver.
- High/low display-unit conversion stays in the projection; source values stay in Celsius.
- Daily precipitation fields remain outside this binding and retain their existing projection behavior for OX-FIX.11.
- The archived response is historical and partial for today's request inventory. No fresh provider response or installed UI state was captured for this slice.
- No per-measurement provider provenance was added; provenance remains at catalog level.
