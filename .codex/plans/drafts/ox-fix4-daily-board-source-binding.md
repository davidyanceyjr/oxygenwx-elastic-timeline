# OX-FIX.4 — Daily-board source binding

**Status:** Implementation and focused verification complete; see the [implementation record](../../test-artifacts/ox-fix4-daily-board-source-binding/README.md). The archived Chicago response remains byte-for-byte unchanged and is documented as partial.
**Roadmap slice:** [OX-FIX.4 — Daily-board source binding](../../../ROADMAP.md#ox-fix4--daily-board-source-binding).
**Dependencies:** OX-FIX.3 validated optional hourly fixture capability and runtime behavior.
**Required context:** [OX-FIX.2 source-binding matrix](../../concepts/OX-FIX.2-exact-selected-time-source-binding/source-binding-matrix.md), current roadmap, canonical daily catalog model, and current daily forecast projection.

## Intended outcome

Daily-board values and the already implemented solar/lunar scene inputs resolve from the active location-scoped canonical catalog for the applicable local date. Each result retains the daily field identity, source date, location timezone, local-date support where applicable, valid instant where the field is an event instant, canonical unit, supplied/missing state, and provider-supplied or derived origin when the current model provides it. Sunrise, sunset, moonrise, moonset, and moon phase keep their date-associated meanings. Daily values and events do not use the hourly fixture resolver.

The source matrix inventories raw measurement keys in the configured request lists and `RawResponseCapture`, whether or not a UI consumer exists. It separates canonical mapping, actual consumer, planned fixture-family owner, and implementation state. Every canonically mapped field gets a planned family owner even when its binding or UI is not implemented. Record raw fields with no canonical destination as `UNMAPPED`; plan their inclusion before assigning a destination or owner. The family's binding slice owns its source path; new fixture UI belongs to its placement slice. OX-FIX.4 implements the existing daily board's high/low binding and preserves the already implemented solar/lunar scene inputs. This slice adds no provider fields, fixture formatting, accessibility copy, artwork, or scene placement.

## Current source behavior to preserve and make explicit

- `OpenMeteoCatalogMapper` maps requested daily fields and declares `DailyExpectedSupport` by `LocalDate`.
- `ProviderDailySummary` contains provider-supplied daily temperatures, precipitation probability, condition/phenomenon, amounts, sunrise/sunset, and lunar values. Its `support` is the full real IANA local day. Sun and moon event instants and moon phase remain associated with the summary date; event instants and the phase are not hourly measurements.
- `CatalogWindow` scopes daily summaries and expected daily fields to dates in the selected location's window, validates complete local-date support for provider daily amounts, and exposes per-date daily coverage.
- `CanonicalForecastProjection` selects a day using the catalog location timezone. Daily high/low can be provider-supplied or derived from complete hourly temperature support. OX-FIX.4 preserves this path and its origin distinction. Daily precipitation amounts can also be provider-supplied or derived from hourly accumulation support, but their fixture binding belongs to the precipitation fixture slice.
- Existing solar/lunar scene consumers use date-associated summary events and phase. OX-FIX.4 must preserve these implemented behaviors through the daily binding contract and must not treat astronomical values as weather measurements.

## Scope and implementation approach

1. Trace current daily-board high/low and the implemented solar/lunar scene inputs through `CatalogWindow`, `CanonicalForecastProjection`, and `SemanticScenePlan`. Reconcile every current requested hourly/daily measurement key with canonical mapping and available captured response evidence. Preserve the historical Chicago response unchanged; document its six absent current request fields and use constructed mapper-test responses for their mapping evidence. Record raw unit and support, canonical destination or `UNMAPPED` status, missing/origin behavior, planned fixture-family owner where mapped, current consumer, and whether its binding/UI is implemented or planned. Assign every mapped key a family owner from the roadmap regardless of UI coverage. Keep unmapped keys ownerless until follow-up inclusion planning resolves their meaning and support.
2. Define an app-owned daily binding result/contract over the active location-scoped catalog, matching `CatalogWindow`, and selected `Instant`. For selected-time presentation, derive the date as `selectedInstant.atZone(catalog.location.timeZone).toLocalDate()` and resolve only that date. For the scene's date-keyed solar/lunar inputs, use the same field/date binding rules for each source date. Do not select a neighboring date or use a nearest hourly fact as a daily source.
3. Bind OX-FIX.4's daily high/low and date-associated sun/moon fields through the matching date's `dailySummary` and `dailyExpectedSupport`/`dailyCoverage`. Preserve the summary date and real local-day support where applicable. Preserve each event instant and moon-phase value as its own field; keep null/absent fields missing even when other values for the date are supplied.
4. Bind sunrise, sunset, moonrise, and moonset only from their associated date's daily summary. Preserve each absolute event `Instant` and its source `LocalDate` separately. Preserve moon phase as a date-associated fraction. Do not round events to hourly samples or claim a time/value when the summary has none.
5. Make daily high/low fallback behavior explicit in the OX-FIX.4 binding contract. Preserve provider-supplied versus hourly-derived origin and require the existing complete temperature-support conditions for derivation. Keep the date-level result support separate from the hourly support used to derive a value. Daily precipitation probability and amounts remain in the complete source matrix and are bound by their fixture-family slice.
6. Update `CanonicalForecastProjection` and affected solar/lunar scene consumers to consume the OX-FIX.4 binding results for the values they currently use. Keep display-unit conversion in the projection. Do not retain a parallel date selection for these fields. Preserve the existing daily condition and precipitation presentation until their fixture-family binding slices handle those fields; do not add their UI here.
7. Update the OX-FIX.2 source-binding matrix with the reconciled raw-field inventory, canonical mapping, planned family owner, and actual binding/UI status. Mark any unmapped key `UNMAPPED` and list it for follow-up inclusion planning. Record the implemented OX-FIX.4 path and post-slice behavior, then add a focused implementation/test-artifact record with source examples, selected dates, timezone, support, values/origins, missing states, and exact verification.
8. As part of implementation closeout, reconcile `ROADMAP.md`: mark OX-FIX.3 `COMPLETE`, move OX-FIX.4 to `NEXT`, keep dependent slices `PLANNED`, and update the roadmap summary line. Include this documentation change with the OX-FIX.4 implementation and evidence; do not make the roadmap change a separate approval gate.

## Interfaces and invariants

- The catalog location timezone is authoritative for mapping a selected instant to the daily board's `LocalDate` and for constructing local-day support. No device timezone is substituted.
- A daily summary date is not an hourly valid time. Preserve source date, local-day support for day-supported values, and absolute sun/moon event instants as distinct time meanings. Moon phase is date-associated, not an event instant.
- A value from the selected date may be provider-supplied, derived under existing complete hourly support rules, missing, or unsupported. Preserve the distinctions the model provides; do not represent missing as zero.
- Provider-supplied daily amounts cover `[local midnight, next local midnight)` in the location timezone, including DST-short and DST-long days. The matrix records this support for the later precipitation fixture binding; OX-FIX.4 does not move those amounts into the daily board.
- Existing canonical units remain: temperatures in °C, probability in percent, rain/total precipitation in mm, snowfall in cm, sun/moon event values as `Instant`, and moon phase as a fraction in `[0,1]`. Board display conversion does not change canonical source values.
- Catalog provenance remains catalog-level. Do not claim per-measurement provider identity or model issue time that the canonical model does not carry.
- Hourly OX-FIX.3 bindings and typed event-hour bindings retain their existing support rules. Daily binding does not alter hourly scene behavior, fixture capability schemas, or Park composition.
- The existing sun/moon scene behavior remains in scope. Binding these source values preserves current consumers and does not add new displayed daily-board fields.

## Acceptance and focused verification

- The refreshed source matrix reconciles all current requested hourly/daily keys with canonical mappings, ownership, consumers, support, and implementation status. It records the captured Chicago response as partial, names all six request fields absent from that capture, and identifies constructed mapper tests covering their mappings. Every mapped field has an owner; fields without canonical destinations are `UNMAPPED` and remain unassigned pending inclusion planning. OX-FIX.4's implementation evidence separately identifies its daily-board and existing sun/moon fields.
- For a selected instant, the board binding resolves the summary for the selected local date in the catalog timezone. Tests cover a non-UTC location timezone, an instant near local midnight, and the date boundary where selection moves to the next local summary.
- `CanonicalForecastProjection` and solar/lunar scene consumers use the daily binding result for OX-FIX.4 fields. Tests assert that high/low and date-associated sun/moon values, origins, and missing states match the binding; existing board display conversions match canonical temperature values.
- Missing summary/date/field cases stay missing independently by field; supplied zero remains a value where the canonical field accepts zero.
- Daily high/low cases distinguish provider-supplied values from hourly-derived fallback, and an incomplete hourly temperature support window does not produce a derived daily value.
- Sunrise, sunset, moonrise, and moonset tests retain their exact `Instant` and source date; moon phase retains its supplied date-associated value. Missing sun/moon fields remain missing without interpolation or hourly substitution.
- Existing daily-board output and selected-time behavior remain coherent; established solar/lunar event consumers retain their current date-based semantics.
- Run focused catalog-window, Open-Meteo mapper, canonical forecast projection, and affected presentation tests. Record exact commands and outcomes. No new artwork or installed visual acceptance is required by this slice.

## Evidence targets

- Update [OX-FIX.2 source-binding matrix](../../concepts/OX-FIX.2-exact-selected-time-source-binding/source-binding-matrix.md) with the daily source rule and implemented consumers.
- Add `.codex/test-artifacts/ox-fix4-daily-board-source-binding/README.md` with exact commands/results, representative source examples, timezone and support details, provider/derived origin behavior, missingness cases, and limitations. Record the archived response as partial without rewriting its bytes, including its manifest timestamp, size, checksum, six absent request fields, and mapper-test evidence.
- Update `ROADMAP.md` as specified above and link the OX-FIX.4 implementation record from the completed roadmap entry.

## Risks and unresolved questions

- Raw fields without a canonical destination remain inventory entries until follow-up planning establishes their meaning, canonical mapping, and fixture-family owner.
- The current forecast projection has provider-supplied and derived fallback paths for daily high/low and amounts. Preserve the high/low fallback in OX-FIX.4. Keep the existing amount projection behavior until the precipitation fixture slice implements its own binding; do not change its semantics as a side effect of this daily-board work.
- No per-measurement provenance is available. Any request for provider/model attribution beyond catalog-level provenance requires a separate model change and is outside this slice.

## Exclusions

No new daily values or provider request fields, generic fixture registry, formatting/accessibility contract, pack manifest capability, visual artwork, Park placement, installed fixture acceptance, or broad test matrix. Those remain with later fixture slices or separate scope.
