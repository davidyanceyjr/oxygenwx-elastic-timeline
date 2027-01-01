# OX-FIX.2 review notes

**Closeout:** OX-FIX.2 is complete. OX-FIX.3 is now next and links this matrix as its required planning input.

## Source comparisons

- Compared transport hourly/daily request names and units with mapper `pointFields`, `accumulationFields`, `hourlyUnit`, `dailyUnit`, expected support construction, row mapping, WMO mapping, and event constructors.
- Compared canonical fact shape and interval validation with `CatalogWindow` expected support, coverage normalization, typed-event selection, and scene/forecast consumers.
- Confirmed `SceneReading` exposes conditions, phenomena, typed events, cloud cover, visibility, wind speed/direction, precipitation probability/rate, rain/total precipitation, snowfall, and solar/lunar support. It does not expose temperature, apparent temperature, humidity, gust, snow depth, or pressure as typed reading fields.
- Confirmed point and accumulation selection differ, event selection is separate, forecast nearest-fact selection is separate, and the two wind-pair paths use distinct support.
- Confirmed `CanonicalWeatherFacts` has no per-measurement provider identity or timestamp beyond fact `validTime`; event facts and catalog provenance have distinct scopes.

## Verification

Documentation/source audit only; no runtime source was changed. Focused existing tests were run:

- `./gradlew testDebugUnitTest --tests 'com.oxygen.weather.timeline.data.openmeteo.OpenMeteoCatalogMapperTest' --tests 'com.oxygen.weather.timeline.presentation.scene.SemanticScenePlanWindPairTest' --tests 'com.oxygen.weather.timeline.presentation.CanonicalForecastProjectionTest'` — **PASS**, `BUILD SUCCESSFUL` (27s; 45 actionable tasks, 3 executed, 42 up-to-date).
- `git diff --check` — **PASS**.
- Relative source-link target check for the matrix — **PASS** (`source links: OK`).

## Unresolved policy questions

None found for this documentation slice. The distinct resolver/parity policy for fields exposed by OX-FIX.3 remains intentionally assigned to that runtime slice as specified by the approved plan.
