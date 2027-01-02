# OX-FIX.5 — Unplaced scene data fixture definitions

## Contract

`SceneDataFixtureDefinition<T>` is app-owned and pairs a stable semantic ID with one typed hourly or daily source descriptor, canonical unit, precision, temporal meaning, provenance limits, missing/unsupported copy, and accessible value meaning. `SceneDataFixtureDefinitionResolver` delegates to `HourlyFixtureBindingResolver` or `DailyFixtureBindingResolver`; it does not select a fact itself. The result keeps the original typed binding, so point support, accumulation bounds, local-day support, source date, event instant, origin, derivation support, and resolver reason remain available without a lossy common support model.

Catalog provenance is carried separately and described only at catalog level. Daily origin and derivation support are retained on the daily binding. No measurement provider identity is inferred. Formatting works over the canonical value and leaves it available unchanged in the source binding. Missing and unsupported results have separate app-owned text and no presentation value.

The representative registry is intentionally small. It does not claim complete fixture-family coverage or change the v6 scene-pack declaration schema. Scene placement, geometry, and artwork are not part of these definitions.

## Representative contract outcomes

| Semantic ID | Canonical field | Unit / support meaning | Supplied outcome | Missing / unsupported outcome | Presentation |
|---|---|---|---|---|---|
| `weather.temperature` | Hourly `TEMPERATURE_C` | °C; selected point slot `[slot,slot+1h)` | Test retains the zero value and source-valid time at the slot start. | Missing has no value and says “Temperature unavailable”; unsupported remains a distinct resolver state. | `0 °C`; accessible text names the value and source hour. |
| `weather.rain-amount` | Hourly `RAIN_AMOUNT_MILLIMETERS` | mm; exact half-open accumulation interval, source-valid time at interval end | Test retains zero and the exact interval. | Inherits distinct hourly missing/unsupported state. | `0.0 mm`. |
| `weather.daily-high` | Daily `TEMPERATURE_MAX_C` | °C; source date with location-local day interval | Test retains source date, local-day bounds, provider-supplied origin, and null event instant. | Inherits distinct daily missing/unsupported state. | Integer-degree rule and value-specific accessible meaning. |
| `sun.sunrise` | Daily `SUNRISE` | `Instant`; source date plus exact event instant, no local-day interval | Test retains the source date and exact event instant. | Inherits distinct daily missing/unsupported state. | Exact instant text and value-specific accessible meaning. |
| `moon.phase` | Daily `MOON_PHASE` | fraction; source date only, no event instant or local-day interval | Test retains date association and null event instant. | Inherits distinct daily missing/unsupported state. | Two-digit precision rule and date-associated accessible meaning. |
| `weather.thunderstorm-probability` test definition | Hourly `THUNDERSTORM_PROBABILITY_PERCENT` | %; point field with no declared support | Not supplied. | Test confirms unsupported remains distinct and uses “Thunderstorm probability unsupported”. | No value or fabricated fallback. |

The integration fixture uses a synthetic catalog with a Chicago location timezone, a supplied zero temperature at the expected point row, a zero rain accumulation over `[19:00,20:00)` local, a provider-supplied daily high, a sunrise instant, and a zero moon-phase fraction. It also removes the temperature field value while retaining expected support to verify the missing state.

## Verification

Command:

```text
./gradlew :app:testDebugUnitTest --tests com.oxygen.weather.timeline.presentation.SceneDataFixtureDefinitionTest
```

Result: **PASS** — 1 focused test completed. The test exercises typed resolver delegation, exact hourly point and interval support, daily high/event/phase time shapes, catalog provenance separation, supplied zero, missing text with no presentation value, and unsupported text.

No installed UI capture or visual acceptance was required for this unplaced foundation slice. Existing full-family definitions and pack-facing selection remain with their later owners; OX-FIX.6 owns scene placement.

## Boards

- [Behavior board](behavior-board.md) with editable [Graphviz source](behavior-board.dot) and SVG/PNG renders shows source delegation, typed outcome preservation, and presentation states.
- [UI artwork board](ui-artwork-board.md) with editable [SVG source](ui-artwork-board.svg) and PNG render shows the text and accessible meaning the definitions expose. It is a source-derived schematic, not installed UI or a placed surface.
- Historical board references: `0ec8af9` for paired behavior/UI board structure, and `66d0ac2` plus `6365d51` for editable vector source and rendered board conventions. These commits are not OX-FIX.5 evidence.

Render commands:

```text
dot -Tsvg -o .codex/test-artifacts/ox-fix5-unplaced-scene-data-fixture-definitions/behavior-board.svg .codex/test-artifacts/ox-fix5-unplaced-scene-data-fixture-definitions/behavior-board.dot
dot -Tpng -Gdpi=72 -o .codex/test-artifacts/ox-fix5-unplaced-scene-data-fixture-definitions/behavior-board.png .codex/test-artifacts/ox-fix5-unplaced-scene-data-fixture-definitions/behavior-board.dot
rsvg-convert --output .codex/test-artifacts/ox-fix5-unplaced-scene-data-fixture-definitions/ui-artwork-board.png .codex/test-artifacts/ox-fix5-unplaced-scene-data-fixture-definitions/ui-artwork-board.svg
```

Result: **PASS** — both SVG sources rendered successfully to their PNG boards. The board files were visually inspected after rendering.
