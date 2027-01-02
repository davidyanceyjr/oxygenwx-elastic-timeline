# Oxygen Visuals and Scene Data Fixtures Roadmap

**Status:** Current roadmap for the listed work. `OX-FIX.2`, `OX-FIX.3-1`, `OX-FIX.3`, OX-FIX.4, OX-FIX.5, and OX-FIX.6 are `COMPLETE`; OX-FIX.7 is `NEXT`; all later slices remain `PLANNED`.
**Initial source baseline:** `main` at `30e92a4f670044f188b411523e06eec7ffa95b1c` (2026-12-31 UTC).
**Scope:** Finish source-backed weather visuals and scene data fixtures, starting with the Urban Park scene.

This root file replaces the deleted `docs/ROADMAP.md` as the current list of planned slices. The old path is a pointer here for existing references. Completed earlier work and its verification limits remain in `.codex/history/` and the relevant concept boards; this roadmap does not reopen it or claim new visual acceptance. Preserve those records and reconcile any ID collision before starting a slice.

## Product and source boundaries

The weather scene and data fixtures use the same selected catalog and `Instant`. OX-FIX.3-1 establishes one support-based binding contract for all hourly fixture fields; OX-FIX.3 exposes the optional capability through that resolver. For fixture-backed weather readings, the `weather.*` definition and resolver are the app-owned source-selection contract; the catalog remains the underlying source of facts. Typed events and daily values retain their separate event-hour and local-date support.

A selected instant inside an hourly point's support slot resolves the same source fact for the whole slot. For example, selections at 09:13 and 09:52 both resolve a 09:00 fact supported over `[09:00, 10:00)`. Scene elements may still respond to the selected instant throughout that support interval, including time-driven motion and visual interpolation based on the supported fact. That visual response does not change the fixture value or invent a new source event time. Event activation and any bounded duration follow the event's declared support; a timestamp alone does not imply an hour-long event.

The OX-FIX.2 source matrix inventories raw provider measurement fields independently of fixture UI coverage. Assign every canonically mapped field a planned fixture-family owner, separately from its binding/UI implementation state. The family binding slice owns the source path; new fixture UI belongs to its placement slice. Raw fields without a canonical destination are marked `UNMAPPED` and need follow-up inclusion planning before they can be assigned or implemented.

Keep these terms distinct:

- A **weather element** is scene artwork or an atmospheric effect such as a cloud, rain field, snow field, fog veil, or wind debris.
- A **scene data fixture** is a value-bearing representation of weather data. Its definition binds to a source fact; a scene or view chooses and places it.
- A **test/replay fixture** or **scene-pack fixture** is input or an installed archive used for development and acceptance. It is not a scene data fixture.

Scene data fixture definitions carry a semantic ID, exact source binding, unit, precision/formatting rule, valid-time or interval meaning, available provenance and its limits, missing-value behavior, and accessible meaning. Definitions have no scene coordinate and need no new artwork. Scene/view composition owns selection, placement, scale, depth, clipping, and occlusion.

Preserve source distinctions:

- Probability is not amount or certainty. Rain and total precipitation are interval amounts in millimeters; snowfall is an interval amount in centimeters; snow depth is a separate point measurement.
- Wind speed, gust, and wind-from direction are separate source values. The existing 16 km/h debris threshold is an app policy, not a provider event.
- Missing is not zero. Record source-valid time separately from the selected timeline instant when they differ.
- Artwork may use supplied facts to choose a visual state, but it must not imply unsupported measurement detail.
- The Urban Park sun and moon are the working composition and motion references. Preserve their behavior while replacing or adding other visuals. Moon state is derived astronomical state, not an Open-Meteo weather measurement.

## Current source and scene baseline

| Scene input | Current source mapping | Roadmap boundary |
|---|---|---|
| Sky and cloud cover | Open-Meteo WMO `0–3` plus hourly `cloud_cover`; canonical cover is percent | Sky category and cloud-cover percentage remain distinct inputs. Missing cloud cover does not assert a clear sky. |
| Rain and freezing precipitation | WMO `51/53/55`, `56/57`, `61/63/65`, `66/67`, `80/81/82`; rain and total precipitation in mm; precipitation probability in percent | Keep code category, probability, and interval amount distinct. |
| Snow | WMO `71/73/75/77`, `85/86`; snowfall in cm; snow depth as a separate canonical field | Do not infer accumulation from falling-snow artwork or vice versa. |
| Fog and visibility | WMO `45/48`; visibility is converted to canonical km | The current WMO mapper does not supply a haze/smoke code. Do not infer haze from low visibility alone. |
| Thunderstorm and hail | WMO `95/97` thunderstorm; `96/99` thunderstorm with hail | Generic thunderstorm must not imply hail. The code does not provide a lightning flash time. |
| Wind and debris | Wind speed, gust, and direction | Directional debris uses supplied selected-time wind facts and existing app-owned motion policy. |
| Value fixtures | Temperature/apparent temperature, humidity, cloud cover, probability, precipitation amounts, wind, pressure, visibility, snow depth, daily high/low, sunrise/sunset, moonrise/moonset/moon phase | Preserve units, sample time, interval semantics, location timezone, and missingness. Sun and moon values are date-associated astronomical inputs, not weather measurements. |

The canonical facts are in [`CanonicalWeatherFacts.kt`](app/src/main/java/com/oxygen/weather/timeline/data/catalog/CanonicalWeatherFacts.kt), provider mapping is in [`OpenMeteoCatalogMapper.kt`](app/src/main/java/com/oxygen/weather/timeline/data/openmeteo/OpenMeteoCatalogMapper.kt), and shared scene decisions are in [`SceneWeatherDecision.kt`](app/src/main/java/com/oxygen/weather/timeline/presentation/scene/SceneWeatherDecision.kt). Existing Park surfaces include the wall reader, precipitation-chance placard, and wind banner. The [Dec 30 installed screen record](docs/evidence/urban-park-current-screen-2026-12-30/README.md) is the visual baseline.

`WeatherEventId` includes a broader taxonomy than the present Open-Meteo WMO mapping. Ice pellets, graupel, tornado/cyclone, waterspout, dust/sand/ash, and other unmapped events stay out of this wave until a source mapping is added and verified. Do not present an enum entry as provider coverage by itself.

## Slice status and ordering

Keep exactly one current slice as `NEXT`; leave later slices `PLANNED` until their dependencies and evidence are addressed under the continuous workflow in [`AGENTS.md`](AGENTS.md). Complete the source/fixture foundation first. Cloud artwork precedes rain and snow because their fields must connect to a defined cloud-base region. Wind debris can follow the source map independently. Data-fixture family slices need the fixture foundation, not new weather artwork.

Cycle 251's history records OX-FIX.1's documentation outcome as complete. Its archived draft retains its earlier status as historical context; do not rerun OX-FIX.1.

The IDs below identify bounded outcomes. Use the current workflow in [`AGENTS.md`](AGENTS.md), with focused evidence and a closeout record for each outcome. The older [roadmap specification](docs/ROADMAP_SPECIFICATION.md) describes retired cycle-tracker practices and remains historical context.

## Scene-data fixture foundation

### OX-FIX.2 — Exact selected-time source binding

- **Status:** COMPLETE
- **Dependencies:** None
- **Outcome:** Document current Open-Meteo measurement fields and their canonical mapping, plus the distinct scene point, accumulation, event, wind-pair, and forecast projection selection paths. Record units, support, source-valid time, provenance, missingness, unmapped events, and unsupported provider detail. A raw field with no canonical destination is recorded as `UNMAPPED`; its inclusion requires follow-up planning. Keep planned fixture ownership distinct from implemented bindings and UI. The matrix records the subsequent OX-FIX.3-1 shared resolver behavior for OX-FIX.3.
- **Exit and evidence:** A reviewed source matrix agrees with the mapper and current consumers. Include clear/overcast, rain/freezing precipitation, snow, fog, storm/hail, wind, missing measurements, and an exact accumulation boundary. Identify canonical fields absent from `SceneReading` and distinguish selected instant from source-valid time and interval bounds.

### OX-FIX.3 — Validated optional fixture capability and runtime behavior

- **Status:** COMPLETE; follows OX-FIX.3-1.
- **Dependencies:** OX-FIX.2, OX-FIX.3-1
- **Required planning input:** The completed [OX-FIX.2 source-binding matrix](.codex/concepts/OX-FIX.2-exact-selected-time-source-binding/source-binding-matrix.md).
- **Plan:** [OX-FIX.3 draft plan](.codex/plans/drafts/ox-fix3-validated-optional-fixture-capability.md).
- **Outcome:** Add the validated optional data-fixture capability and expose its app-owned runtime binding contract. The capability uses OX-FIX.3-1's shared support-based resolver; it does not define a separate selector. Make interval bounds available to later fixture formatting. Keep semantic identity app-owned; a scene pack cannot invent source facts, formatting, placement, or missing behavior.
- **Exit and evidence:** Focused contract evidence covers accepted, omitted, malformed, and unsupported capability states; precipitation probability and rain amount resolved through the shared contract; parity with their scene and forecast paths; exact interval-boundary behavior; and preserved v2–v5 pack behavior and identities.

### OX-FIX.3-1 — Shared hourly fixture source binding

- **Status:** COMPLETE; first part of OX-FIX.3.
- **Dependencies:** OX-FIX.2
- **Required planning input:** The completed [OX-FIX.2 source-binding matrix](.codex/concepts/OX-FIX.2-exact-selected-time-source-binding/source-binding-matrix.md).
- **Plan:** [OX-FIX.3-1 draft plan](.codex/plans/drafts/ox-fix3-1-shared-hourly-fixture-binding.md).
- **Outcome:** Establish one app-owned source-selection contract for every current and later hourly fixture field. Expected point fields use the expected slot containing the selected instant, including conditions and phenomena; no nearest fact, representative-cell lookup, or condition carry-forward supplies a fixture value. Expected accumulation fields use the exact containing half-open interval and its matching end-row fact. Daily and typed event fields keep their date- and event-hour support rules.
- **Exit and evidence:** Forecast and scene fixture inputs agree for all shared hourly fields on selected support, source-valid time, value, and missing state. Forecast output retains field-specific support when values resolve from different facts. Tests cover the former nearest-fact and representative-cell disagreements, missing point slots, accumulation boundaries, and removal of condition carry-forward for fixture-bound points. The [implementation record](.codex/test-artifacts/ox-fix3-1-shared-hourly-fixture-binding/README.md) records exact verification; OX-FIX.2 records the implemented post-slice behavior.

### OX-FIX.4 — Daily-board source binding

- **Status:** COMPLETE
- **Dependencies:** OX-FIX.3
- **Outcome:** Bind daily-board high/low values and the already implemented date-associated sun/moon inputs to the canonical selected-time catalog. Preserve the source date, location timezone, daily support, event instants, moon phase, units, and missingness. Reconcile the raw daily inventory and record mapping, planned fixture owner, and implementation state, including `UNMAPPED` raw fields that need inclusion planning.
- **Exit and evidence:** Focused binding evidence shows daily high/low and existing sunrise, sunset, moonrise, moonset, and moon-phase consumers resolve from the location-scoped catalog with their date/event semantics preserved. Every mapped daily field has an owner: OX-FIX.4 owns high/low and sun/moon, OX-FIX.8 owns daily condition/phenomenon, and OX-FIX.11 owns daily precipitation probability and amounts. The matrix records current binding/UI state separately; no new illustration is required. See the [daily source-binding implementation record](.codex/test-artifacts/ox-fix4-daily-board-source-binding/README.md).

### OX-FIX.5 — Unplaced scene data fixture definitions

- **Status:** COMPLETE
- **Dependencies:** OX-FIX.3, OX-FIX.4
- **Outcome:** Define reusable data fixtures with semantic ID, exact source binding, unit, precision/formatting, valid-time or interval meaning, available provenance and its limits, missing-value behavior, and accessible meaning. Definitions have no scene coordinate and do not require custom artwork.
- **Exit and evidence:** [OX-FIX.5 implementation record](.codex/test-artifacts/ox-fix5-unplaced-scene-data-fixture-definitions/README.md) records representative hourly point/interval and daily high/event/phase outcomes. Definitions delegate to existing typed resolvers and retain supplied, missing, and unsupported states. Full family binding and placement/UI remain with their later slices.

### OX-FIX.6 — Urban Park fixture placement

- **Status:** COMPLETE
- **Dependencies:** OX-FIX.5
- **Outcome:** Add Park-owned typed placement relationships for the existing catalog and Living Park routes. Keep the current renderer inputs, support behavior, geometry, depth, clipping, occlusion, and reserved regions unchanged; distinguish definition references from current display inputs.
- **Exit and evidence:** [OX-FIX.6 implementation record](.codex/test-artifacts/ox-fix6-urban-park-fixture-placement/README.md) records the current mural/placard/banner and Sun/Moon relationships, including retained unplaced provider moon fields, and reviews the placement map against the installed 2026-12-30 baseline.

### OX-FIX.7 — Installed fixture acceptance

- **Status:** NEXT
- **Dependencies:** OX-FIX.6
- **Outcome:** Accept support-correct source binding and the first installed Park fixture surfaces. Where a surface has a fixture definition, its definition/resolver is the source of truth for the displayed fact. Align the current Park temperature display with `weather.temperature`, resolving the 09:42 representative-cell mismatch recorded by OX-FIX.6. Keep fixture-value time separate from selected scene time: hourly values remain stable within their support slot while implemented Sun, Moon, and weather scene elements can respond to the selected instant. Wind is one example of this general rule, not its only application.
- **Exit and evidence:** At two selections within one hourly support slot (for example, 09:13 and 09:52), actual installed captures and accessible output show the same fixture value and 09:00 source-valid time, while the scene reflects each selected instant through applicable existing visual behavior. Also verify source values, units, location timezone, available catalog/event provenance, and missing-value behavior against the selected catalog. No per-measurement provenance is claimed without a later model change.

## Weather visuals

Each visual family has four slices: source-state contract, artwork review, renderer replacement/integration, and installed acceptance. Existing renderer/mechanics work is reusable, but does not count as acceptance of the current placeholder artwork.

### Clouds — four slices

#### OX-VIS.1 — Cloud source-state contract

- **Status:** PLANNED; **Dependencies:** OX-FIX.2
- **Outcome:** Define how supplied cloud-cover percent and sky category choose visual states, including clear, partial, extensive, overcast, and missing input. Define the cloud-base region used by rain and snow.
- **Exit and evidence:** Source-to-state table identifies all supported inputs, missing-data behavior, and cases where the renderer may interpolate appearance without inventing a reported value.

#### OX-VIS.2 — Urban Park cloud artwork

- **Status:** PLANNED; **Dependencies:** OX-VIS.1
- **Outcome:** Create and review replacement cloud artwork for the three Park cloud layers. Establish readable shape, scale, color, and overlap across daylight, twilight, and night.
- **Exit and evidence:** Artwork board shows the approved layer set at actual scene scale with the current sun/moon ordering preserved.

#### OX-VIS.3 — Replace provisional cloud rendering

- **Status:** PLANNED; **Dependencies:** OX-VIS.2
- **Outcome:** Replace the mechanics-first cloud appearance with the reviewed art, keeping selected-time behavior, depth ordering, lighting inputs, and reduced-motion behavior.
- **Exit and evidence:** Focused tests/checks and an installed Park capture show that the new layers use the same mapped cloud state and remain behind/around celestial elements according to the approved order.

#### OX-VIS.4 — Cloud state acceptance

- **Status:** PLANNED; **Dependencies:** OX-VIS.3
- **Outcome:** Review clear, partly cloudy, overcast, night, and precipitation states at the installed viewport.
- **Exit and evidence:** Matched before/after captures, source values, selected instant, device/viewport, and readability notes are recorded under the slice cycle. No mock render substitutes for the installed capture.

### Rain and freezing precipitation — four slices

#### OX-VIS.5 — Rain visual state contract

- **Status:** PLANNED; **Dependencies:** OX-VIS.1
- **Outcome:** Map drizzle/rain/showers/freezing drizzle/freezing rain categories and supported amounts to visual treatments. Define how each field connects to the cloud base and the explicit cloudless fallback.
- **Exit and evidence:** The state table covers the mapped codes `51/53/55`, `56/57`, `61/63/65`, `66/67`, and `80/81/82`; probability, category, and interval amount remain separate.

#### OX-VIS.6 — Rain artwork review

- **Status:** PLANNED; **Dependencies:** OX-VIS.5
- **Outcome:** Create and review drop/streak/spray treatments for drizzle, rain, heavy rain, showers, and freezing precipitation at Park scale.
- **Exit and evidence:** Artwork board shows near and far treatments over the three-plane Park scene without obscuring data fixtures or the timeline.

#### OX-VIS.7 — Replace provisional rain rendering

- **Status:** PLANNED; **Dependencies:** OX-VIS.6
- **Outcome:** Replace current placeholder marks while retaining the shared scene decision, source semantics, deterministic selected-time behavior, depth and reduced-motion bounds.
- **Exit and evidence:** Focused checks confirm the intended rain state and source region in both fields; recorded captures cover the cloud-base and cloudless fallback paths.

#### OX-VIS.8 — Rain installed acceptance

- **Status:** PLANNED; **Dependencies:** OX-VIS.7
- **Outcome:** Accept drizzle, rain, heavy rain, shower, freezing, dry, and missing-data presentation.
- **Exit and evidence:** Matched installed captures include source code/values, exact selected instant, viewport, and artwork review notes. A visual transition is not documented as an observed onset/clearing time.

### Snow — four slices

#### OX-VIS.9 — Snow visual state contract

- **Status:** PLANNED; **Dependencies:** OX-VIS.1, OX-VIS.5
- **Outcome:** Define source-backed falling-snow states for snow, heavy snow, snow grains, and snow showers. Keep snowfall accumulation and snow depth separate; allow mixed precipitation only when source facts support it.
- **Exit and evidence:** State table covers mapped codes `71/73/75/77` and `85/86`, snowfall interval semantics, snow depth, and missing input.

#### OX-VIS.10 — Snow artwork review

- **Status:** PLANNED; **Dependencies:** OX-VIS.9
- **Outcome:** Create and review distinguishable flake/grain/shower treatments at Park scale and against the reviewed cloud artwork.
- **Exit and evidence:** Artwork board demonstrates near/far read, particle scale, plane occlusion, and readability alongside the snow-depth and timeline UI.

#### OX-VIS.11 — Replace provisional snow rendering

- **Status:** PLANNED; **Dependencies:** OX-VIS.10
- **Outcome:** Integrate reviewed snow art with the shared selected-time decision and bounded depth fields. Preserve explicit fallback and reduced-motion behavior.
- **Exit and evidence:** Focused checks show source state selects the intended snow treatment without treating accumulated snowfall as particle density by default.

#### OX-VIS.12 — Snow installed acceptance

- **Status:** PLANNED; **Dependencies:** OX-VIS.11
- **Outcome:** Accept light/heavy snow, grains, snow showers, supported mixed precipitation, and no-source cases.
- **Exit and evidence:** Installed captures record source values and selection. Falling snow and snow depth are visibly and textually independent.

### Wind and debris — four slices

#### OX-VIS.13 — Wind visual source contract

- **Status:** PLANNED; **Dependencies:** OX-FIX.2
- **Outcome:** Specify which supplied speed/direction/gust values drive wind visuals, how unsupported/calm values behave, and retain the current 16 km/h debris threshold as app-owned policy unless separately changed.
- **Exit and evidence:** Contract covers wind-from direction, speed/gust separation, pairing/valid-time rules, and no-motion behavior for unsupported or calm input.

#### OX-VIS.14 — Wind-debris artwork review

- **Status:** PLANNED; **Dependencies:** OX-VIS.13
- **Outcome:** Review replacement/refined leaf and dust-wisp sprites against the Park scene. Preserve distinct depth identities and transparent edges.
- **Exit and evidence:** Artwork board verifies at-size leaf readability and that the dust wisp stays light rather than reading as a solid bar. Record dimensions/alpha/encoded sizes for registered assets.

#### OX-VIS.15 — Integrate accepted wind-debris art

- **Status:** PLANNED; **Dependencies:** OX-VIS.14
- **Outcome:** Replace or refine current sprite art while preserving deterministic selected-time displacement and scene-owned depth placement. Update the registered Park pack fixture/content identity when asset bytes change.
- **Exit and evidence:** Pack validation and focused renderer checks pass without changing prior pack compatibility contracts or app-owned motion bounds.

#### OX-VIS.16 — Wind installed acceptance

- **Status:** PLANNED; **Dependencies:** OX-VIS.15
- **Outcome:** Accept calm, just-below/at/above threshold, stronger wind, cardinal directions, and unavailable direction/speed.
- **Exit and evidence:** Matched installed captures record the supplied wind pair, selected instant, viewport, reduced-motion state, and rendered depth placement.

### Fog and visibility — four slices

#### OX-VIS.17 — Fog/visibility state contract

- **Status:** PLANNED; **Dependencies:** OX-FIX.2
- **Outcome:** Define source-supported fog/freezing-fog visual state and the role of visibility. Keep haze/smoke disabled unless an explicit source event maps to it.
- **Exit and evidence:** Contract covers WMO `45/48`, visibility in canonical km, event identity, missing visibility, and the no-haze-inference rule.

#### OX-VIS.18 — Fog artwork review

- **Status:** PLANNED; **Dependencies:** OX-VIS.17
- **Outcome:** Review a bounded skyline/scene veil that preserves scene geometry and fixture readability.
- **Exit and evidence:** Artwork board shows visibility changes as a capped artistic treatment, not a claim of physical extinction or a new numeric value.

#### OX-VIS.19 — Integrate accepted fog treatment

- **Status:** PLANNED; **Dependencies:** OX-VIS.18
- **Outcome:** Integrate the approved treatment with source event identity and selected-time visibility.
- **Exit and evidence:** Focused checks cover fog, freezing fog, no fog event, and missing visibility without converting missing values into clear conditions.

#### OX-VIS.20 — Fog installed acceptance

- **Status:** PLANNED; **Dependencies:** OX-VIS.19
- **Outcome:** Accept the installed fog treatment at representative visibility states.
- **Exit and evidence:** Actual app captures record event code, visibility value/evidence, selected instant, and scene viewport.

### Thunderstorm and hail — four slices

#### OX-VIS.21 — Storm/hail source contract

- **Status:** PLANNED; **Dependencies:** OX-VIS.8, OX-VIS.12
- **Outcome:** Define storm and hail treatments from WMO `95/97` and `96/99`. Do not render hail for generic storm codes or assign lightning timing absent a source fact.
- **Exit and evidence:** State table distinguishes thunderstorm, thunderstorm with hail, and unsupported/missing cases.

#### OX-VIS.22 — Storm/hail artwork review

- **Status:** PLANNED; **Dependencies:** OX-VIS.21
- **Outcome:** Review storm-sky/cloud and hail-mark treatments as separate visual decisions.
- **Exit and evidence:** Artwork board shows distinct storm and hail states, including a generic storm without hail.

#### OX-VIS.23 — Integrate storm/hail rendering

- **Status:** PLANNED; **Dependencies:** OX-VIS.22
- **Outcome:** Add source-backed storm/hail composition while preserving rain/snow decisions, scene depth, selected-time determinism, and reduced-motion behavior.
- **Exit and evidence:** Focused checks verify only hail codes select hail marks and generic storm remains storm-only.

#### OX-VIS.24 — Storm/hail installed acceptance

- **Status:** PLANNED; **Dependencies:** OX-VIS.23
- **Outcome:** Accept generic storm and hail-coded states in the installed Park scene.
- **Exit and evidence:** Matched captures record provider code, selected instant, viewport, and accessible scene summary. No timed lightning claim is made.

## Scene data fixture families

Each fixture family has three slices: source-bound definition, scene/view placement, and installed acceptance. Definitions and text presentation do not wait for custom artwork.

### Current condition and temperature

#### OX-FIX.8 — Condition and temperature bindings

- **Status:** PLANNED; **Dependencies:** OX-FIX.7
- **Outcome:** Bind hourly condition/event facts, daily `weather_code` condition/phenomenon facts, `temperature_2m`, and `apparent_temperature` to distinct fixture IDs with their exact hourly or local-date support. Daily high/low remain in OX-FIX.4.
- **Exit and evidence:** Binding record distinguishes hourly point support from daily date support and includes provider code/description, source-valid time or source date, canonical units, and unavailable cases.

#### OX-FIX.9 — Place condition and temperature fixtures

- **Status:** PLANNED; **Dependencies:** OX-FIX.8
- **Outcome:** Migrate or adapt the Urban Park wall reader to consume the OX-FIX.8 condition and temperature fixture definitions while retaining its scene-owned surface placement and OX-FIX.7's accepted support rule for `weather.temperature`. Do not add a competing representative-cell selection path.
- **Exit and evidence:** Scene capture and accessibility output identify condition, current temperature, feels-like value, units, and unavailable values accurately. Hourly values and their source-valid times remain stable throughout each declared support slot.

#### OX-FIX.10 — Condition and temperature acceptance

- **Status:** PLANNED; **Dependencies:** OX-FIX.9
- **Outcome:** Verify selected-time changes, unit formatting, missing values, and live/recorded source provenance.
- **Exit and evidence:** Recorded source input matches the actual installed reading and accessible description.

### Precipitation probability and amounts

#### OX-FIX.11 — Precipitation fixture bindings

- **Status:** PLANNED; **Dependencies:** OX-FIX.7
- **Outcome:** Bind hourly precipitation probability, rain/total precipitation, snowfall, and snow depth, plus daily maximum precipitation probability and daily rain/total precipitation/snowfall amounts, as separate data fixtures with their correct point, interval, or local-date support.
- **Exit and evidence:** Binding table distinguishes hourly probability points, daily maximum probability, mm hourly intervals and daily totals, cm snowfall intervals/totals, and cm snow depth.

#### OX-FIX.12 — Place precipitation fixtures

- **Status:** PLANNED; **Dependencies:** OX-FIX.11
- **Outcome:** Adapt the existing Park chance display and reserve readable placement for selected hourly or daily amount/depth values in a scene or detail view.
- **Exit and evidence:** Scene/view declaration identifies each chosen fixture and does not imply that probability is amount or that falling snow is measured depth.

#### OX-FIX.13 — Precipitation fixture acceptance

- **Status:** PLANNED; **Dependencies:** OX-FIX.12
- **Outcome:** Verify hourly and daily probability, positive/zero/missing amounts, hourly intervals, local-day totals, and snow depth independently.
- **Exit and evidence:** Recorded source facts, visible strings, units, selected instant or source date, support, and accessibility output agree.

### Wind values

#### OX-FIX.14 — Wind fixture bindings

- **Status:** PLANNED; **Dependencies:** OX-FIX.7
- **Outcome:** Bind speed, gust, and direction as separate fixtures with provider/canonical units, exact hourly point support, and source-valid time. Keep these facts separate from the selected-time motion of wind scene elements.
- **Exit and evidence:** Exact field mapping and unavailable behavior are recorded for each value. Every selection inside the same hourly support slot resolves the same supplied wind facts.

#### OX-FIX.15 — Place wind fixtures

- **Status:** PLANNED; **Dependencies:** OX-FIX.14
- **Outcome:** Adapt the Park wind banner to consume fixture definitions while keeping the wind visual element separate from numeric readout. Wind visuals may respond to selected time across the supported hour using the stable supplied wind facts.
- **Exit and evidence:** Placement and accessibility review demonstrates that direction, speed, and gust remain distinguishable and that visual motion does not imply a changed measurement or an unsupported provider event time.

#### OX-FIX.16 — Wind fixture acceptance

- **Status:** PLANNED; **Dependencies:** OX-FIX.15
- **Outcome:** Verify compass conversion, unit display, calm values, missing direction, and gust availability.
- **Exit and evidence:** Actual UI values match the source record, with the source wind direction correctly labeled as wind-from. A matched within-slot check (for example, 09:13 and 09:52) shows stable wind fixture values/source time while applicable wind scene elements respond to selected time.

### Secondary atmospheric measurements

#### OX-FIX.17 — Secondary measurement bindings

- **Status:** PLANNED; **Dependencies:** OX-FIX.7
- **Outcome:** Bind humidity, pressure, visibility, and cloud-cover percentage to explicit fixture definitions and units.
- **Exit and evidence:** Source map distinguishes mean-sea-level/surface pressure, percent, km visibility, and percent cloud cover.

#### OX-FIX.18 — Place secondary measurement fixtures

- **Status:** PLANNED; **Dependencies:** OX-FIX.17
- **Outcome:** Choose scene or detail-view placement for selected measurements; do not crowd the current immersive scene by default.
- **Exit and evidence:** Each selected fixture has a declared surface/region, reading time, accessible label, and missing-value treatment.

#### OX-FIX.19 — Secondary measurement acceptance

- **Status:** PLANNED; **Dependencies:** OX-FIX.18
- **Outcome:** Verify source values, units, formatting, and missingness for each selected measurement.
- **Exit and evidence:** Installed or explicitly applicable view evidence matches the selected catalog record and keeps the timeline readable.

## Cross-slice completion evidence

For visible changes, capture the actual installed application before and after at a matched device, viewport, location, and selected time. Record the source catalog/fixture identity, provider values, canonical units, evidence/missingness, selected instant, device, and viewport with each capture. Use artwork boards to review art; do not use a mockup as proof of installed behavior.

Run checks focused on the affected slice. Use source-derived tests for mapping/logic changes and installed screenshots for visible outcomes. Add broader accessibility or device matrices only in a slice that explicitly owns those concerns. Record exact commands, results, limitations, and evidence in `.codex/test-artifacts/<cycle-id>/` and update the relevant slice outcome at closeout.

## Out of scope for this roadmap wave

- New weather providers, climate datasets, official alerts, or inferred event classifications.
- Unmapped `WeatherEventId` values presented as Open-Meteo facts.
- New forecast algorithms or minute-level event timing inferred from artwork transitions.
- Replacing the Urban Park base planes or changing prior scene-pack compatibility contracts as a side effect of artwork replacement.
- Broad scene or navigation redesign unrelated to weather-element visuals or source-bound fixture placement.
