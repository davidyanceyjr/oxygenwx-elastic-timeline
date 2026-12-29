# Oxygen Time Lab — scoped roadmap

Roadmap format and status rules: [`ROADMAP_SPECIFICATION.md`](ROADMAP_SPECIFICATION.md).
Product and semantic boundaries: [`SPECIFICATION.md`](SPECIFICATION.md).

## Cross-cutting hard rule

Every visual enhancement must preserve timeline responsiveness, gesture predictability, and readability, as defined in `docs/SPECIFICATION.md`. Each visual cycle that changes or reviews visual behavior must include an acceptance check for all three.

## Owner-directed data and verification policy — 2026-11-01

The app visualizes supplied supported values and categories; design slices do not independently judge meteorological plausibility. A selected supported `CLEAR`, `PARTLY_CLOUDY`, or `CLOUDY` condition is represented as dry. Slice acceptance checks the value-to-presentation mapping and only the behavior inside that slice's scope.

Design and implementation slices do not run RTL, TalkBack, or broad system/environment test matrices. Reserve those cross-cutting checks for roadmap slices explicitly designated `TEST`. This changes verification scope for future work and does not rewrite historical cycle evidence.

## Completed work

The entries below preserve completed outcomes with their acceptance records, verification limits, cycle histories, and evidence links.

## Build tooling

### BT.1 — Enable Gradle configuration cache — DONE

**Objective/scope:** Enable Gradle configuration caching through one root property for this repository's wrapper-driven builds. Preserve the existing build task selection, plugin versions, and application behavior.
**Depends on:** None.
**Exit:** Root `gradle.properties` enables configuration caching; `:app:assembleDebug` and `:app:lintDebug` both complete with the setting, store configuration entries and reuse them on repeat invocation; configuration-cache problems remain build failures.
**Slice board(s) — Behavior:** Product-owner approved `.codex/concepts/BT.1-configuration-cache-behavior-board.png` on 2026-10-31, with no additional constraints stated (editable `.svg` and detailed `.md` at the same stem). No UI artwork board applies.
**Evidence:** Cycle 077 command logs and result record: `.codex/test-artifacts/077-bt1-configuration-cache/`; closed outcome: `.codex/history/077-bt1-configuration-cache.md`; archived plan: `.codex/history/plans/077-bt1-configuration-cache.md`.

## G — Roadmap governance

### G.1 — Adopt and apply the roadmap specification — DONE

**Objective/scope:** Define the lightweight roadmap format and migrate every existing Oxygen Time Lab leaf slice to it.
**Depends on:** None.
**Exit:** `docs/ROADMAP_SPECIFICATION.md` defines status, required slice fields, evidence, and failure/replanning rules; every roadmap leaf slice conforms; `AGENTS.md` identifies the roadmap specification as authority; `git diff --check` passes.
**Evidence:** `.codex/history/008-roadmap-specification.md`; `.codex/history/plans/008-roadmap-specification.md`; `.codex/test-artifacts/008-roadmap-specification/README.md`.

### G.2 — Adopt applicable oxygenWX skills and agent rules — DONE

**Objective/scope:** Bring the reusable oxygenWX planning, review, execution, context-audit, history-compaction, and model-rating skills into this repository's `.agents/skills/`, adapted to Oxygen Time Lab authorities and constraints.
**Depends on:** G.1.
**Exit:** The selected skill set is installed with valid skill metadata and no production-only assumptions; `AGENTS.md` describes this project's actual workflow and nonnegotiable boundaries; skill validation and `git diff --check` pass; adoption evidence and limitations are recorded.
**Evidence:** `.codex/history/009-agent-skills-ruleset.md`; `.codex/history/plans/009-agent-skills-ruleset.md`; `.codex/test-artifacts/009-agent-skills-ruleset/README.md`.

### G.3 — Adopt the Oxygen experience specification — DONE

**Objective/scope:** Verify and adopt `docs/OXYGEN_EXPERIENCE_SPECIFICATION.md` as the experience-level companion to `docs/SPECIFICATION.md`; reconcile current-tree discrepancies and stale README claims.
**Depends on:** G.1 and G.2.
**Exit:** The authority relationship is explicit, the proposal's status reflects adoption without claiming unverified acceptance, current behavior discrepancies and owner decisions are recorded, stale README behavior claims are corrected, and documentation/workflow checks plus `git diff --check` pass.
**Evidence:** `.codex/history/022-experience-spec-adoption.md`; `.codex/history/plans/022-experience-spec-adoption.md`; `.codex/test-artifacts/022-experience-spec-adoption/README.md`.

### G.4 — Ingest the Living Atmosphere Engine proposal — DONE

**Objective/scope:** Reconcile OXY-ATM-001 against controlling prototype and experience authorities and the current source tree; adopt it as a subordinate architecture proposal for roadmap planning; add bounded ATM/ENV follow-ups.
**Depends on:** G.3.
**Exit:** Authority precedence and adoption limits are explicit; every cited source path is compared with the proposal's baseline; conflicts and missing evidence are recorded; proposed ATM/ENV slices use this roadmap's leaf format; documentation checks pass without application changes.
**Evidence:** `.codex/history/023-atmosphere-spec-intake.md`; `.codex/history/plans/023-atmosphere-spec-intake.md`; `.codex/test-artifacts/023-atmosphere-spec-intake/README.md`.

### G.5 — Resolve specification audit findings — DONE

**Objective/scope:** Resolve the ten prioritized findings in `findings.md` as one documentation-only clarification of `docs/SPECIFICATION.md` and `docs/OXYGEN_EXPERIENCE_SPECIFICATION.md`.
**Depends on:** G.3.
**Exit:** All ten findings have explicit dispositions; both specifications agree on selected-time navigation, data gaps, reset, calendar swipes, conditional alert scope, and acceptance evidence.
**Slice board(s) — Behavior:** Owner-approved 2026-10-30 at `.codex/concepts/G.5-specification-clarity-behavior-board.md`, with no additional constraints. The board governs the selected-time, availability, reset, and alert contract in plan 074. This documentation-only slice has no UI implementation or visual change.
**Evidence:** `.codex/test-artifacts/074-g5-specification-clarity/README.md`; `.codex/history/074-g5-specification-clarity.md`; `.codex/history/plans/074-g5-specification-clarity.md`.

### G.6 — Compact closed workflow history — DONE

**Objective/scope:** Reduce routine context in 47 completed G, P.1, P.2, ATM, DFM, and WA roadmap entries and relocate four verified stale plan records. Leave BT.1 and WA.3 intact under the owner-approved revised scope. Preserve all active work, durable authority, and exact recovery paths. Documentation and workflow records only.
**Depends on:** None.
**Exit:** Every reduced entry retains its ID, title, DONE status, order, dependency, concise outcome and exit, board approval reference, and exact history/evidence links; applicable lasting rules are confirmed in authority before reduction; four stale plans remain content-preserved and discoverable under `.codex/history/plans/drafts/`; references resolve; workflow and final diff checks pass.
**Slice board(s) — Behavior:** Owner-approved flowchart `.codex/concepts/G.6-history-compaction-behavior-board.svg` on 2026-11-04 (editable `.dot`, review `.png`, and detailed `.md` at the same stem); no additional constraints stated. No UI artwork board applies.
**Evidence:** `.codex/test-artifacts/100-g6-history-compaction/README.md`; `.codex/history/100-g6-history-compaction.md`; `.codex/history/plans/100-g6-history-compaction.md`.

### G.7 — Make grouped-cycle and shared-board workflow explicit — DONE

**Objective/scope:** Clarify the project planning guidance and tracker usage for executing related roadmap slices together in one dependency-ordered cycle, with a shared objective-specific board package when it makes every included slice independently reviewable. Preserve each slice's own dependency record, exit, status, authorization, and evidence; do not combine unrelated outcomes or weaken per-slice acceptance. No application behavior changes.
**Depends on:** G.1 and G.2.
**Exit:** `AGENTS.md`, `docs/ROADMAP_SPECIFICATION.md`, the planning skill, and cycle CLI help consistently explain grouped rosters and shared-board use; every grouped roster entry retains its own slice-level acceptance and a verifiable approval/fingerprint record for the package that covers it; the tracker continues to accept repeated slice arguments, validate dependency order, and display the complete roster; existing single-slice records remain readable; workflow and diff checks pass.
**Evidence:** Cycle 170 targets `.codex/test-artifacts/170-g7-grouped-cycle-shared-board/README.md`; closeout `.codex/history/170-g7-grouped-cycle-shared-board.md`; archived plan `.codex/history/plans/170-g7-grouped-cycle-shared-board.md`.
**Slice board(s) — Behavior:** Product-owner approved 2026-11-22 with no additional constraints: `.codex/concepts/G.7-grouped-cycle-shared-board-behavior-board.dot` and its `.svg`/`.png` renders plus `.md` contract. It governs related-outcome grouping, independent slice reviewability, shared-package approval, and per-slice approval/fingerprint records. The companion retains its review-stage banner and question as submitted; the cycle decision resolves them, and the fingerprinted files remain unchanged. No UI artwork applies because this slice changes project workflow documentation and CLI guidance, not app UI.

**Owner direction (2026-11-22):** Keep cycle 169 limited to OX-25. Make grouped-cycle and shared-board handling explicit as a separate workflow follow-up; do not fold the workflow change into OX-25.

**Owner sequencing decision (2026-11-22):** At the owner's direction through `$oxygen-plan-next-slice G.7`, G.7 is the sole global `NEXT` for cycle 170 planning. The behavior board's approval is recorded separately above; this selection does not activate implementation.

## WX — OxygenWX unified 44-day weather catalog and production data path

The completed WX entries below record the successor catalog, location, startup, and timeline outcomes with their cycle evidence.

**Owner-approved slice consolidation (2026-10-26):** WX.4 was incorporated into WX.3; WX.7 and WX.8 into WX.6; WX.14 into WX.13; and WX.21 into WX.20. The absorbed IDs are retired and will not be reused.

### WX.1 — Adopt successor-product authority and integration boundaries — DONE

**Objective/scope:** Documentation-only owner decision that this repository is the successor OxygenWX app; amend `docs/SPECIFICATION.md`, `docs/OXYGEN_EXPERIENCE_SPECIFICATION.md`, `AGENTS.md`, `README.md`, and relevant roadmap language to authorize future live data, location, cache, 44-day chronology, and hot-swap without authorizing implementation yet. Record the future `scripts/dev.py` contract change for WX.12; do not change that script in this documentation-only slice. Reconcile stale prototype exclusions and deprecated `P.3`/`P.4` integration assumptions; leave completed slice/history claims intact. Decide precedence relative to `ATM.8` and preserve exactly one `NEXT`.
**Depends on:** None.
**Exit:** A signed-off authority/decision record names the successor app, 44-day date convention, simulation/live parity, separate official alerts, existing interaction invariants, roadmap precedence, and non-goals; conflicting statements are enumerated and reconciled; docs workflow/format validation and diff check are recorded; no app sources or active cycle were silently changed.
**Concept artwork:** Waived by the owner on 2026-10-26 because WX.1 is a documentation-only change. No artwork is required for this cycle; the waiver does not change the general concept-art gate for other unfinished slices.
**Evidence:** Cycle 043 (`043-wx1-successor-authority`): [decision and verification artifacts](../.codex/test-artifacts/043-wx1-successor-authority/README.md); [closeout](../.codex/history/043-wx1-successor-authority.md); [archived plan](../.codex/history/plans/043-wx1-successor-authority.md).

### WX.2 — Inventory and regression-baseline the existing catalog and timeline — DONE

**Objective/scope:** Read-only audit of actual debug catalog, three transitions, profiles, eight-day normal sample, `ForecastSource`, `ForecastProjection`, `ElasticTimeAxis`, `TimeLabScreen`, atmosphere mapping, and present tests/device evidence. Document the independently generated `DebugForecastProfiles.profileFacts()` versus `DebugForecastCatalog.scenarios` relationship; current synthetic warning and snow/unknown visual mappings; `LocalDateTime`, 24-hour day, reference reset, and test-scaffold assumptions. No behavior changes.
**Depends on:** WX.1.
**Exit:** A source-path/line-grounded inventory, migration compatibility table, recorded snapshots or reproducibility plan, currently verified/unverified baseline, and specific owners for every legacy invariant exist; discrepancies and preexisting failures are dispositioned rather than silently fixed.
**Concept artwork:** Product-owner approved annotated current-versus-target dataflow board at `.codex/concepts/WX.2-baseline-inventory.png` (approval and constraints recorded in cycle 044 evidence).
**Evidence:** Cycle 044 (`044-wx2-baseline-inventory`): `.codex/test-artifacts/044-wx2-baseline-inventory/README.md`, `inventory.md`, `baseline.md`, and post-closeout owner disposition `owner-disposition.md`; closeout `.codex/history/044-wx2-baseline-inventory.md`; archived plan `.codex/history/plans/044-wx2-baseline-inventory.md`; approved board `.codex/concepts/WX.2-baseline-inventory.png`.

### WX.3 — Define canonical catalog identity and weather facts — DONE

**Objective/scope:** Define the provider-neutral catalog envelope and canonical nullable weather facts together. Include stable local location identity, coordinates/timezone, `asOf: Instant`, absolute valid times, dataset identity, source/product provenance, canonical units, ranges, and a composable condition/phenomena vocabulary. Cover existing clear, partly cloudy, cloudy, rain, snow, storm; distinguish precipitation and thunder probabilities, rain, total precipitation, snowfall, snow depth, wind/gust/direction, temperature, pressure, humidity, cloud, visibility, and optional severe-weather inputs only where supported. Keep official alerts and legacy synthetic warning outside canonical facts. Keep existing fixture and presentation paths unchanged; no storage, transport, or renderer changes.
**Depends on:** WX.2.
**Exit:** Pure construction and data-contract checks cover identity, timezone, reference instant, consistent source metadata, valid/ranged finite measurements, missing versus zero, distinct snowfall/depth, separate thunder and rain semantics, severe conditions without alerts, unsupported phenomena left absent, provider-neutral identity, identical live/simulated/replay envelopes, and no giant Cartesian-product condition enum. No provider DTO or synthetic-only field leaks into the canonical envelope.
**Concept artwork:** Product-owner approved on 2026-10-27 as shown: catalog identity, weather-fact, and provenance contract board at `.codex/concepts/WX.3-canonical-catalog-contract.png` with editable `.svg`.
**Evidence:** Cycle 045 (`045-wx3-canonical-catalog-contract`): `.codex/test-artifacts/045-wx3-canonical-catalog-contract/README.md`; closeout `.codex/history/045-wx3-canonical-catalog-contract.md`; archived plan `.codex/history/plans/045-wx3-canonical-catalog-contract.md`; approved concept `.codex/concepts/WX.3-canonical-catalog-contract.png` and editable `.svg`. The full unit suite retains the documented unrelated time-label assertion failure; focused WX.3 tests pass.

### WX.5 — Define 44-day date windows, coverage, and daily aggregate rules — DONE

**Objective/scope:** Introduce pure calendar window/coverage helpers, `CatalogDay`/daily aggregate rules, duplicate/out-of-order normalization policy, and explicit COMPLETE/PARTIAL/MISSING coverage at day/field level. Separate provider-supplied daily values from derived aggregates; do not infer complete totals from incomplete hours. No provider calls or renderer changes.
**Depends on:** WX.3.
**Exit:** Controlled-clock/location tests cover `D-30..D-1` and `D..D+13`, 44 date identities, midnight rollover, spring/fall DST, 23/25-hour local days, sparse hours, endpoint validation, duplicate-time policy, missing days and valid daily provenance; no tests require 24 hours per calendar day.
**Concept artwork:** Owner-approved on 2026-10-27 as shown in `.codex/concepts/WX.5-window-completeness.png` and editable `.svg`; constraints are recorded in plan 047. This is design input, not implementation or acceptance evidence.
**Evidence:** Cycle 047 (`047-wx5-44-day-window-coverage`): `.codex/test-artifacts/047-wx5-44-day-window-coverage/README.md`; closeout `.codex/history/047-wx5-44-day-window-coverage.md`; archived plan `.codex/history/plans/047-wx5-44-day-window-coverage.md`; approved concept `.codex/concepts/WX.5-window-completeness.png` and editable `.svg`.

### WX.6 — Migrate existing forecast fixtures through canonical adapters — DONE

**Objective/scope:** Add pure canonical adapters for the existing immutable `DebugForecastCatalog`, its three transition sequences, all three generated debug profiles, and normal `SampleForecast`. Preserve the 12 scenario IDs and values, sequence step IDs/order/times, profile IDs/formulas and 7/11/14 loaded-day behavior, two-day buffers, reference times, and the eight-day normal fixture. Define scenario `validTime` versus sequence `sequenceTime`. Preserve existing forecast text, daily extrema, selected-time rules, atmospheric mappings, gesture ownership, app startup, and debug picker. Do not relocate debug fixtures into release sources, rewrite authored expectations, or make the app load a new source.
**Depends on:** WX.3 and WX.5.
**Exit:** Golden/snapshot comparisons show scenario facts and nulls, 27%/90% storm probabilities, transition identities/order, generated profile outputs/reference reset, synthetic warning preview, and normal sample presentation match the recorded baseline. Existing debug entry points remain usable, scenario tables remain absent from release, and the adapter does not introduce source DTOs into presentation. Document or guard intentional boundaries between catalog scenarios and independently generated `profileFacts`; build and contract checks pass.
**Concept artwork:** Owner-approved on 2026-10-27 as shown in `.codex/concepts/WX.6-fixture-adapters.png` with editable `.svg`; it is design input, not implementation or acceptance evidence.
**Evidence:** Cycle 049 (`049-wx6-fixture-adapters`): `.codex/test-artifacts/049-wx6-fixture-adapters/README.md`; closeout `.codex/history/049-wx6-fixture-adapters.md`; archived plan `.codex/history/plans/049-wx6-fixture-adapters.md`.

### WX.9 — Introduce one source and load-result contract — DONE

**Objective/scope:** Define `WeatherCatalogSource.load(request): CatalogLoadResult` (or equivalent) for real, synthetic, and recorded providers, with request location/as-of/dataset ID, injectable clock, cancellation, typed success/partial/no-data/invalid/transport failure, and metadata. Implement source registration/injection without an active-source UI or data persistence. A cached LIVE dataset keeps LIVE origin with separate cache state.
**Depends on:** WX.5 and WX.6.
**Exit:** Stubbed independent live/simulated/replay providers return the same canonical type and identical consumer-facing result semantics; failed/no-data results cannot overwrite a valid active dataset; no transport DTO crosses the source boundary.
**Concept artwork:** Owner-approved 2026-10-27 as shown in `.codex/concepts/WX.9-source-interface.png` with editable `.svg`; approval is recorded in `.codex/test-artifacts/050-wx9-source-contract/board-approval.md`. This is design input, not implementation or acceptance evidence.
**Evidence:** Cycle 050 (`050-wx9-source-contract`): `.codex/test-artifacts/050-wx9-source-contract/README.md`; closeout `.codex/history/050-wx9-source-contract.md`; archived plan `.codex/history/plans/050-wx9-source-contract.md`.

### WX.10 — Generate one deterministic 44-day DEMO timeline — DONE

**Owner direction (2026-10-27):** Use one linear synthetic DEMO sequence for troubleshooting, as resolved in the `/side` conversation. Do not add scenario selection or multiple alternate timelines. The approved board defines the 44-day arrangement and the event families. The owner subsequently approved the fixed sample/support fixture and a narrowly bounded `WeatherPhenomenon.HAZE` addition for this slice; haze must be explicit rather than inferred from visibility.
**Objective/scope:** Add one deterministic `SimulatedCatalogSource` dataset for a supplied `CatalogLocation` and `asOf`. Anchor the 44 local dates to `D = asOf.atZone(location.zoneId).toLocalDate()`: D−30…D−1 are historical dates and D…D+13 are forecast dates. Keep two explicit clear buffer days at each edge (D−30, D−29, D+12, D+13) and arrange the 40-day event core across D−28…D+11 as one fixed linear progression. Include the approved rain, snow, sleet, thunderstorm, heavy-rain/flash-flood-condition, clear/partly-cloudy, haze, fog, and high-wind examples; these are synthetic weather facts, never official alerts. Preserve explicit missingness and unsupported fields. Keep the legacy 7/11/14-day debug profile generators and outputs unchanged. Data-only: no UI, network, active-source wiring, or scenario picker.
**Depends on:** WX.6 and WX.9.
**Exit:** The same location/as-of request produces an identical canonical 44-date catalog with the same single event order and explicit clear buffers; no scenario or alternate-sequence input exists. Tests cover local-date anchoring, the 30/14 historical/forecast split, 40-day event core, both clear edges, DST/date policies, missing versus zero, synthetic provenance, weather-fact plausibility, and no alert semantics. Existing 7/11/14 debug profiles remain unchanged.
**Concept artwork:** Owner-approved 2026-10-27 as shown in `.codex/concepts/WX.10-simulator.png` with editable `.svg`; this is data-shape design input, not UI or implementation acceptance evidence.
**Evidence:** Cycle 051 (`051-wx10-simulated-catalog`): `.codex/test-artifacts/051-wx10-simulated-catalog/README.md` and focused test XML; `.codex/history/051-wx10-simulated-catalog.md`; archived plan `.codex/history/plans/051-wx10-simulated-catalog.md`; exact sequence `.codex/concepts/WX.10-approved-fixed-sequence-fixture.md`.

### WX.10R — Expand the deterministic SIMULATED catalog to every real local hour — DONE (cycle 070)

**Owner direction (2026-10-29):** Extend the existing one-sequence, 44-date synthetic catalog to one canonical fact at every real local hour on each date. A date may contain 23, 24, or 25 hourly instants according to its timezone. Keep deterministic within-day event windows and preserve the existing weather-event families, source truth, and missing-versus-zero semantics. This is specific to the SIMULATED development product; the shared 44-date horizon still permits sparse provider/replay coverage.
**Objective/scope:** Update the deterministic SIMULATED source and any source-derived debug replay fixture that must remain equivalent, so every local date D−30…D+13 contains a condition fact at each valid top-of-hour instant. Define stable within-day event windows from the approved daily anchors; preserve existing event order and 9 AM/9 PM sample values, assign facts to local dates using their point time and accumulated support using its true interval, and keep unsupported fields absent. Version any cached/product identity needed to prevent the old 88-row dataset from being mistaken for hourly coverage. No provider mapping, official alerts, browser/layout redesign, or visual polish.
**Depends on:** WX.10 and WX.11.
**Exit:** Deterministic identical requests yield exactly the 44 local dates and every real top-of-hour instant in each date; Chicago fall-back includes both repeated local hours and spring-forward omits the nonexistent hour. Existing 9 AM/9 PM anchors and every approved weather condition/phenomenon remain present; event windows transition according to the approved concept; precipitation/snow accumulation intervals, daily support, provenance, nullable fields, explicit zeroes, and source identity remain valid. Focused data verification records counts/date coverage and compares all event families. The upgraded catalog is available through the installed debug SIMULATED route, and any derived fixed REPLAY acceptance fixture remains consistent.
**Concept artifact:** Owner approved 2026-10-29 at `.codex/concepts/WX.10R-simulated-hourly-windows.md`. The board defines hourly instant generation, 9 AM/9 PM event-window assignment, DST behavior, and field/support semantics. Approval and constraints are recorded in cycle 070's plan.
**Evidence:** At planning, assign a chronological cycle ID and use its `.codex/test-artifacts/<cycle-id>/`, `.codex/history/<cycle-id>.md`, and `.codex/history/plans/<cycle-id>.md` paths. This owner-directed data slice precedes the remaining installed WX.25 acceptance.

**Completed evidence:** Cycle 070 (`070-wx10r-simulated-hourly-windows`): installed and read-only data audit `.codex/test-artifacts/070-wx10r-simulated-hourly-windows/`; closeout `.codex/history/070-wx10r-simulated-hourly-windows.md`; archived plan `.codex/history/plans/070-wx10r-simulated-hourly-windows.md`.

### WX.11 — Implement versioned recorded-catalog replay — DONE

**Objective/scope:** Define a stable serialized canonical catalog recording with schema version, location, source/product timestamps, nullable fields, and deterministic replay loader. Record an approved deterministic synthetic fixture without network calls. Provider-derived fixture selection and verification were completed in WX.13, where provider product meaning was established. No live transport, UI, or editing raw scenario tables.
**Depends on:** WX.9 and WX.10.
**Exit:** An approved synthetic catalog recording round-trips without losing units, timezone, source/product identity, severe-weather fields, declared support, or missingness; malformed/old schemas fail or migrate explicitly; replay produces the same canonical type as simulation. Provider-derived round-trip evidence remains a WX.13 follow-up and is not claimed by WX.11.
**Concept artwork:** Owner-approved 2026-10-27 as shown in `.codex/concepts/WX.11-record-replay.png`, with editable `.svg`; its section 04 contract and fixture choices remain for the bounded plan to resolve before finalization.
**Evidence:** Cycle 052 (`052-wx11-recorded-catalog-replay`): fixture and verification evidence `.codex/test-artifacts/052-wx11-recorded-catalog-replay/`; closeout `.codex/history/052-wx11-recorded-catalog-replay.md`; archived plan `.codex/history/plans/052-wx11-recorded-catalog-replay.md`; wire format `docs/RECORDED_CATALOG_V1.md`.

### WX.12 — Add the Open-Meteo transport and revise prototype isolation guard — DONE

**Objective/scope:** Add minimal network transport with injectable HTTP client, timeouts/cancellation, request configuration, and mocked transport fixtures. Update manifest permissions as required and change `scripts/dev.py contract` from prohibiting any network/location capability to enforcing approved provider/release boundaries; do not remove unrelated package/gesture/isolation assertions. Verify current Open-Meteo variables, rate/attribution/license requirements, and product meaning. No provider-to-catalog mapping or app wiring.
**Depends on:** WX.1 and WX.9.
**Exit:** Recorded request/failure tests cover HTTP errors, cancellation, timeout and transport parsing boundaries; contract script no longer blocks approved Internet permission but rejects unintended location/background/debug exposure; provider policy/attribution assumptions and documented endpoint capabilities have auditable references.
**Concept artwork:** Owner-approved transport/security boundary board at `.codex/concepts/WX.12-transport-guards.png` (2026-10-28; no additional constraints).
**Evidence:** Cycle 053 (`053-wx12-open-meteo-transport`): provider review, mocked test XML, manifest inspection, and verification record in `.codex/test-artifacts/053-wx12-open-meteo-transport/`; closeout `.codex/history/053-wx12-open-meteo-transport.md`; archived plan `.codex/history/plans/053-wx12-open-meteo-transport.md`.

### WX.13 — Build the Open-Meteo catalog source — DONE

**Objective/scope:** Implement `OpenMeteoCatalogSource` using the common source contract. Add provider DTO decoding, pure mapping, and catalog assembly for the agreed hourly/daily variables, canonical units, weather codes, nullable/unknown fields, timestamp validity, source/model provenance, and optional severe inputs. Request `past_days=30`, `forecast_days=14`, metric units, coordinates, `timeformat=unixtime`, and agreed hourly/daily fields. Convert returned instants through the location's IANA timezone and assemble target date identities with explicit partial coverage. Do not use a fixed request-time UTC offset to label dates across DST. Treat past Forecast API samples as **archived model/forecast data**, not station observations. Never infer independent thunder/hail/tornado values from WMO codes or generic precipitation. Support missing hours, short horizons, and failures without filling facts. No location UI or active-app wiring.
**Depends on:** WX.3, WX.5, WX.9, and WX.12.
**Exit:** Recorded complete, sparse, malformed, duplicate/out-of-order, unknown-code, and null-variable fixtures validate transport parsing, mapping, and assembly. An owner-approved sanitized provider-derived canonical recording round-trips through the WX.11 codec without losing units, timezone, source/product identity, severe fields, declared support, or missingness; its provenance, timestamp meaning, and gaps are documented. Metrics match canonical units; unsupported severe probabilities remain null; daily provider-supplied versus derived summaries and per-segment product metadata are accurate. Request fixtures verify `D-30..D+13` membership, timezone/DST conversion using Unix instants and IANA rules, attribution, product distinctions, partial/no-data/failure outcomes, and no unsupported hazard claims. A bounded optional live smoke, when approved, records actual fields and coverage instead of assuming complete 44-date coverage.
**Concept artwork:** Owner approved 2026-10-28 as shown in the revised provider fields, normalization, request, and 44-day assembly board at `.codex/concepts/WX.13-openmeteo-catalog-source.png` (editable SVG); no additional constraints stated.
**Evidence:** Cycle 054: `.codex/test-artifacts/054-wx13-open-meteo-catalog-source/` (provider capture, approved canonical v2 recording/hash, fixture manifest, scoped XML tests, and verification README); closeout `.codex/history/054-wx13-open-meteo-catalog-source.md`; archived plan `.codex/history/plans/054-wx13-open-meteo-catalog-source.md`.

### WX.13R — Extend the forecast request for a complete 44-date recording — DONE

**Objective/scope:** Extend the Open-Meteo request by one forecast day as a tail buffer, while retaining the canonical target window D−30 through D+13. Update the request contract and focused fixtures, capture a new public-reference response, and prepare a new canonical v2 candidate with coverage checked against the existing IANA-zone support grid. Preserve the owner-approved v2 artifact and hash from cycle 054 unchanged; the replacement candidate requires its own owner review. No UI or active-app wiring.
**Depends on:** WX.13.
**Exit:** The request includes one forecast day beyond the D+13 canonical boundary; focused request/mapper checks prove extra D+14 rows are excluded from the 44-date catalog; the new candidate has complete returned hourly point and accumulation support through the target boundary (or its precise remaining gaps are recorded without claiming a complete tail); v2 encoding/decoding/replay round-trips deterministically; provenance, raw response, query manifest, hashes, and coverage inventory are retained; owner approval is recorded for the exact new hash before closure. The cycle 054 v2 artifact remains byte-identical.
**Concept artwork:** Owner approved `.codex/concepts/WX.13R-buffered-capture.png` as shown on 2026-10-28; editable source is `.codex/concepts/WX.13R-buffered-capture.svg`. No additional constraints were supplied.
**Evidence:** Cycle 055 (`055-wx13r-buffered-capture`): `.codex/test-artifacts/055-wx13r-buffered-capture/` (approved candidate, raw response, manifest, complete coverage report, scoped test reports); closeout `.codex/history/055-wx13r-buffered-capture.md`; archived plan `.codex/history/plans/055-wx13r-buffered-capture.md`.

### WX.15 — Persist versioned per-location datasets and catalog history — DONE

**Objective/scope:** Implement durable, versioned storage for canonical datasets in AndroidX Room/SQLite, using one validated `RecordedCatalogCodec` JSON recording payload per dataset row. Index stable local location ID, storage namespace (`LIVE`/`SIMULATED`/`REPLAY`), dataset ID, and `asOf` for history lookup; keep the weather facts in the canonical versioned payload rather than duplicating them into SQL columns. Preserve current source metadata, separate storage namespaces from captured product provenance, and define retention and explicit database/payload migration behavior. No UI, provider refresh, or geocoding.
**Depends on:** WX.11 and WX.13.
**Exit:** Room persistence round-trips 44-day live/simulated/replay datasets, missing facts, per-record provenance, and DST timestamps; a failed transactional row replacement leaves the prior complete dataset readable; database and payload schema version failure/migration are explicit; removing one location/dataset leaves all others untouched; no simulation overwrites live storage. Retention is explicit and does not silently evict datasets; WX.16 adds a two-snapshot LIVE cap for caller-driven refresh, while recurring/background scheduling remains out of scope.
**Concept artwork:** Owner-approved storage schema board at `.codex/concepts/WX.15-storage.png` (editable `.svg`), 2026-10-28; no additional constraints.
**Evidence:** Cycle 056 (`056-wx15-room-catalog-storage`): `.codex/test-artifacts/056-wx15-room-catalog-storage/` (build, contract, focused host and Pixel instrumentation logs/XML); closeout `.codex/history/056-wx15-room-catalog-storage.md`; archived plan `.codex/history/plans/056-wx15-room-catalog-storage.md`; exported schema `app/schemas/com.oxygen.weather.timeline.data.catalog.CatalogStorageDatabase/1.json`.

### WX.16 — Implement cache freshness, refresh, and partial recovery — DONE

**Objective/scope:** Add whole-catalog repository refresh/state policy for live data, preserving last useful cached data on network failure, distinguishing fresh/cached/stale/failed/partial outcomes and rolling the `asOf` local-date window explicitly. The current source and stored recording are indivisible; segment-selective history/forecast schedules require a future bounded source and storage contract. Do not present a failed refresh as new live weather. No UI yet.
**Depends on:** WX.13 and WX.15.
**Exit:** Controlled-clock repository checks prove fresh whole-catalog fetch, cache-only startup, stale display, forced refresh, failed refresh with/without cache, corrupt cache, cache-write failure with still-usable live data, midnight rollover, and partial provider windows, preserving truthful provenance and location identity. One successful whole-catalog retrieval records one retrieval time; separate product clocks and schedules are outside this slice.
**Concept artwork:** Owner approved 2026-10-28 at `.codex/concepts/WX.16-cache-refresh.png` (editable `.svg`). The board keeps freshness, coverage, and cache-write status distinct; preserves a valid prior-window cache as stale across local midnight without changing its `asOf`; keeps valid live data usable when cache persistence fails; and requires bounded retention before recurring refresh. Define whole-catalog freshness and refresh thresholds in the bounded plan.
**Evidence:** Cycle 057 (`057-wx16-cache-refresh-recovery`): `.codex/test-artifacts/057-wx16-cache-refresh-recovery/` (controlled-clock host XML, Pixel 3 XL Room migration/retention XML and per-test logs, baseline, and verification README); closeout `.codex/history/057-wx16-cache-refresh-recovery.md`; archived plan `.codex/history/plans/057-wx16-cache-refresh-recovery.md`.

### WX.17 — Add manual geocoding/location search provider contract — DONE

**Objective/scope:** Define provider-neutral place-search results and implement an initial Open-Meteo geocoding adapter with a pure conversion seam for an accepting layer's stable local ID, returned coordinates, correct IANA timezone, ambiguity/error/no-result behavior, and documented attribution. No Android device-location permission or saved-location UI.
**Depends on:** WX.3 and WX.12.
**Exit:** Recorded search fixtures cover duplicate place names, differing timezones, coordinate precision, country context, rejected rows, empty/error results, cancellation, and provider metadata; chosen outputs create a `CatalogLocation` with caller-supplied local IDs independent of provider IDs.
**Concept artwork:** Owner approved the geocoding-to-location identity board as shown on 2026-10-28 at `.codex/concepts/WX.17-location-search-source.png` (editable `.svg`). It defines the provider-neutral search, ambiguity, local identity, and failure boundaries; no additional constraints were stated. This is design input, not implementation evidence.
**Evidence:** Cycle 058 (`058-wx17-location-search-source`): `.codex/test-artifacts/058-wx17-location-search-source/` (provider documentation recheck, workflow, contract, build, and focused unit-test logs); closeout `.codex/history/058-wx17-location-search-source.md`; archived plan `.codex/history/plans/058-wx17-location-search-source.md`.

### WX.18 — Persist selected and saved locations as application state — DONE

**Objective/scope:** Add stable local saved-location records, add/remove/select persistence, selected-location restoration, and explicit location-to-catalog association independent of data origin. Implement domain/controller/storage contracts only; no search/switching UI, no foreground GPS permission.
**Depends on:** WX.15 and WX.17.
**Exit:** State/storage checks prove saved locations survive relaunch, distinct coordinate/timezone locations remain distinct, removing one location handles its catalog retention policy explicitly, and restored selection cannot accidentally point to a different provider place with the same display name.
**Concept artwork:** Owner approved 2026-10-28 at `.codex/concepts/WX.18-saved-locations.png` (editable `.svg`). Grounded in WX.15 Room identity/migration boundaries, WX.13R's fixed catalog identity/window, and WX.17's caller-supplied local-ID handoff. The bounded plan must resolve selected-location removal/fallback, catalog-retention, duplicate-ID, and invalid-restore policies. This is design input, not implementation or acceptance evidence.
**Evidence:** Cycle 059 (`059-wx18-saved-locations`): evidence `.codex/test-artifacts/059-wx18-saved-locations/README.md`; closeout `.codex/history/059-wx18-saved-locations.md`; archived plan `.codex/history/plans/059-wx18-saved-locations.md`.

### WX.19 — Build accessible manual search and saved-location selector — DONE

**Objective/scope:** Add a compact owner-reviewed location search/add/remove/select interface that coexists with, but does not replace, the immersive timeline. Handle progress, ambiguous matches, no results, request failure, current selection, and saved locations. This slice does not change the weather renderer or implement data-source hot-swap UI.
**Depends on:** WX.17 and WX.18.
**Exit:** Focused flow checks show searching, saving, selecting, deleting, and restoring locations without location permission; control labels and state semantics identify the selector's own actions and current selection; the selected location identity is unambiguous. System-wide accessibility and environment coverage was outside this slice.
**Concept artwork:** Owner approved the “selector open” look as shown on 2026-10-28 at `.codex/concepts/WX.19-location-selector.png` (editable `.svg`), grounded in the installed before capture `.codex/concepts/WX.19-location-selector-before-installed.png`. The main-screen access route was completed in WX.26. The proposed composite is not an installed after capture.
**Evidence:** Cycle 060 (`060-wx19-location-selector`): installed captures and interaction/accessibility hierarchy evidence `.codex/test-artifacts/060-wx19-location-selector/`; evidence index `.codex/test-artifacts/060-wx19-location-selector/README.md`; closeout `.codex/history/060-wx19-location-selector.md`; archived plan `.codex/history/plans/060-wx19-location-selector.md`. TalkBack audio/traversal, RTL, landscape, and performance profiling were not run in this cycle.

### WX.20 — Load and atomically activate location-scoped catalogs — DONE

**Objective/scope:** Wire selected-location identity to source loading and implement location-scoped `ActiveCatalogSelection` with atomic validated dataset activation. Add load state, cancellation/sequence tokens, per-location and per-origin cache namespaces, and location-aware refresh requests. Reject late results from previous locations or older same-location requests. Switching between live, simulated, and replay data replaces the whole catalog, preserves selected `Instant` when available or clamps to the nearest valid sample, and retains the previous valid state on failure. Keep storage/retrieval and renderer independent; no debug selector UI.
**Depends on:** WX.10, WX.11, WX.15, WX.16, and WX.18.
**Exit:** Controlled asynchronous checks cover A→B→A, repeated same-location refresh, failures, cache restore, and app recreation; only the newest matching location/request can publish active weather. LIVE↔SIMULATED↔REPLAY switches contain no mixed fields, metadata, or locations; failed replacement is safe; live cache survives simulation; selected-instant retention/clamping and view-generation markers are deterministic; non-selected datasets remain unchanged; switching requires no app restart.
**Concept artwork:** Owner-approved location request, race handling, and atomic source-activation board on 2026-10-28 at `.codex/concepts/WX.20-catalog-activation.png` (editable `.svg`); owner-resolved replay storage contract is recorded in plan 061.
**Evidence:** Cycle 061 (`061-wx20-catalog-activation`): `.codex/test-artifacts/061-wx20-catalog-activation/`; closeout `.codex/history/061-wx20-catalog-activation.md`; plan `.codex/history/plans/061-wx20-catalog-activation.md`.

### WX.22 — Expose debug-only dataset selection and replay controls — DONE (cycle 062)

**Objective/scope:** Add an isolated debug activity/picker to choose active location dataset and existing/new scenarios, replay IDs, and live mode; build on the existing working debug profile picker without adding permanent controls to the immersive timeline. Keep request decoding and activation wiring in a debug-only variant delegate with no release provider. Mark simulated provenance, show explicit load failures, and verify debug-only gating. For installed LIVE acceptance, move bounded response-body consumption and JSON parsing in `OpenMeteoTransport` to `Dispatchers.IO` after the observed `NetworkOnMainThreadException`; preserve endpoint/request parameters and provider semantics. No official-alert controls.
**Depends on:** WX.20.
**Exit:** Installed debug build selects all three origins and existing profiles, changes application data without process restart, shows source labels, recovers on rejected data, and passes release manifest/DEX/source-set isolation checks; timeline controls and legacy profile entry remain usable.
**Concept artwork:** Owner approved the debug selector storyboard on 2026-10-28 at `.codex/concepts/WX.22-source-picker.png` (editable `.svg`). Approval covers the isolated debug activity, location and SIMULATED/REPLAY/LIVE selection, source-specific profile/recording choices, truthful provenance and failure states, whole-dataset replacement, and return to the existing timeline without process restart. Constraints: no permanent timeline controls, official-alert controls, production-startup/location-selector changes, or debug entry point in release builds.
**Evidence:** Cycle 062 (`062-wx22-debug-source-picker`): `.codex/test-artifacts/062-wx22-debug-source-picker/`; closeout `.codex/history/062-wx22-debug-source-picker.md`; plan `.codex/history/plans/062-wx22-debug-source-picker.md`.

### WX.23 — Implement time-indexed canonical presentation without 24-hour assumptions — DONE (cycle 063)

**Objective/scope:** Extend the presentation boundary to project sparse canonical `Instant`-keyed hours and local `CatalogDay`s, with nullable facts, source/product labels, daily extrema, exact nearest-hour meteorological samples, and interpolated *decorative scene only*. Retain the old `ForecastSource` adapter for the working fixtures until their migration completes; do not feed 44-day/DST data into the old full-24-hour validator. No touch or layout change.
**Depends on:** WX.5, WX.6, WX.13, and WX.20.
**Exit:** Pure projection tests cover 23/25-hour and missing-hour dates, unknown measurements, historical versus forecast semantics, exact sample selection, distinct snow visual identity, provenance, stable unit conversion, and unchanged existing fixture presentations; no precipitation unknown is silently displayed as measured zero.
**Concept artwork:** Owner approved 2026-10-29 at `.codex/concepts/WX.23-time-projection.png` (editable source: `.codex/concepts/WX.23-time-projection.svg`). Constraints are recorded in plan 063: preserve selected and sample instants separately; select nearest samples within the local date with earlier-instant tie-breaking and no cross-date fallback; keep missing facts unavailable; derive missing daily temperature extrema only with complete coverage; keep same-day scene interpolation decorative and separate from facts; retain the legacy fixture path and make no UI/timeline changes.
**Evidence:** Cycle 063 (`063-wx23-time-indexed-presentation`): `.codex/test-artifacts/063-wx23-time-indexed-presentation/README.md`; closeout `.codex/history/063-wx23-time-indexed-presentation.md`; archived plan `.codex/history/plans/063-wx23-time-indexed-presentation.md`.

### WX.24 — Migrate the pure ElasticTimeAxis to absolute instants — DONE (cycle 065)

**Objective/scope:** Refactor the pure time-axis/time-selection logic from local-day `selectedHour` assumptions to absolute time with local-calendar day navigation, duration-correct hour spacing, selected-instant persistence, and variable day lengths. Define repeated/nonexistent local-hour selection, daily overview anchors, source-swap preservation/clamping, and real-now versus debug-reference reset. Maintain the existing gesture owners; no visual redesign.
**Depends on:** WX.23.
**Exit:** Pure tests prove monotonic/clamped coordinate mapping, no selected-time jump on zoom, spring/fall DST, day shifts preserving local hour where possible, sparse interval navigation, tap/hold/drag/release semantics, and correct reset/clamp behavior. Previously verified fixture interactions continue to pass through compatibility routes.
**Concept artwork:** Owner approved 2026-10-29 at `.codex/concepts/WX.24-absolute-axis.png` (editable source: `.codex/concepts/WX.24-absolute-axis.svg`). Constraints are recorded in plan 064: keep selection as an exact `Instant`; map axis positions by elapsed duration; preserve local wall time on calendar-day shifts; distinguish repeated hours by offset and retain the prior offset when possible, otherwise choose earlier; resolve missing wall times to the first valid time; use local noon as the daily overview anchor; preserve in-range selection on source swap or clamp to the nearest endpoint (tie earlier); reset LIVE to explicit real-now and DEBUG to the scenario reference, clamped to range; preserve gesture ownership and make no visual/UI integration changes.
**Result:** The cycle 064 verification mismatch was resolved by aligning the stale legacy test expectation to the existing projection output; no production behavior changed.
**Evidence:** Cycle 065 (`065-wx24-legacy-label-test-alignment`): `.codex/test-artifacts/065-wx24-legacy-label-test-alignment/README.md`; closeout `.codex/history/065-wx24-legacy-label-test-alignment.md`; archived plan `.codex/history/plans/065-wx24-legacy-label-test-alignment.md`.

### WX.25 — Bind the immersive timeline and forecast browser to 44 days — DONE

**Objective/scope:** Connect `TimeLabScreen`, its visual tape, accessible forecast browser, and atmospheric projection to the active canonical catalog/time axis for 30 historical plus 14 forecast dates. Retain the current full-screen scene and gestures; display historical/forecast meaning, provenance, freshness, current missing data and selected time without source-based presentation branches. This slice integrates supported visual facts; it does **not** duplicate existing `ATM.8`–`ATM.10` scene-polish outcomes or implement official alerts.
**Depends on:** WX.22, WX.23, and WX.24.
**Exit:** Focused installed Pixel 3 XL checks scrub across history/today/forecast boundaries and dataset switches; exact timestamps/facts/source labels agree with the selected catalog; the forecast browser exposes usable day/hour rows to accessibility services; day/night/snow/storm mapping does not fabricate unsupported facts; responsiveness, gesture arbitration, and readability receive evidence-backed dispositions for the changed timeline behavior. System-wide font-scale, orientation, RTL, TalkBack, and reduced-motion testing was outside this slice.
**Concept artwork:** Owner approved 2026-10-29 at `.codex/concepts/WX.25-timeline-44-days.png` (editable source `.codex/concepts/WX.25-timeline-44-days.svg`), based on the unaltered connected Pixel 3 XL capture `.codex/concepts/WX.25-pixel-3-xl-current-screen.png`. Approval covers retaining the installed scene/information hierarchy while binding the 44-date catalog, exact selected Instant and source-sample facts, truthful history/forecast provenance, and the accessible browser to the same selection. Startup/location flow, official alerts, and ATM.8–ATM.10 scene polish remain out of scope. This board is design input, not installed acceptance evidence.
**Evidence:** Cycle 071 (`071-wx25-hourly-timeline-acceptance`): `.codex/test-artifacts/071-wx25-hourly-timeline-acceptance/README.md`; closeout `.codex/history/071-wx25-hourly-timeline-acceptance.md`; archived plan `.codex/history/plans/071-wx25-hourly-timeline-acceptance.md`.

### WX.26 — Compose production startup and selected-location experience — DONE

**Objective/scope:** Replace the normal-app unconditional `SampleForecast` startup with a location-aware controller: restore selected saved location and valid cache, initiate optional manual location selection when none exists, allow explicit foreground refresh, and show loading/live/cached/stale/failed provenance. Keep `SampleForecast` accessible only as a clearly labeled development fallback, not attributed to searched locations. No background location tracking or real-alert system. Keep verification focused on these startup and source-state behaviors; system-wide accessibility and environment coverage was outside this slice.
**Depends on:** WX.19, WX.20, and WX.25.
**Exit:** Focused flow checks cover first launch, saved-location relaunch, offline launch, location switch, source refresh, and failed live fetch with/without cache. Each state shows truthful labels/data; no synthetic data masquerades as real local weather and the immersive timeline remains usable.
**Slice board:** Owner-approved 2026-10-30 combined startup/cache/location behavior and UI artwork storyboard: `.codex/concepts/WX.26-startup-experience.svg` (rendered review image: `.codex/concepts/WX.26-startup-experience.png`). The approved board includes the compact timeline-header location control that opens the existing selector. It covers first launch, saved-location restore, fresh/cached/stale/failed states, foreground refresh, and location switching. Constraints: no device-location permission or background tracking; `SampleForecast` remains a clearly labeled development fallback; show only a matching location cache and never relabel another location's weather; do not show forecast values when loading fails without a cache. This board guides WX.26 scope and acceptance; it is not installed acceptance evidence. Approval, constraints, and the board's relationship to scope and exit are recorded in plan 072.
**Evidence:** Cycle 072 (`072-wx26-production-startup`): `.codex/test-artifacts/072-wx26-production-startup/README.md`; closeout `.codex/history/072-wx26-production-startup.md`; archived plan `.codex/history/plans/072-wx26-production-startup.md`.
**Closeout evidence:** `.codex/test-artifacts/072-wx26-production-startup/README.md` records first launch, saved/offline restore, cached and uncached location switches, refresh success/failure, and retry recovery on Pixel 3 XL. Automated tests and selector-dismissal/stale-callback runtime checks were not performed; see cycle history for exact limits. These omissions do not alter the focused roadmap exit flows.

### WX.29.1 — Build the location scene and saved-location rail — DONE

**Objective/scope:** Replace the boxed main-screen selector with the approved full-screen city scene, search field, lower saved-location rail, readable current/saved distinction, and saved snapshot loading/empty/populated/unavailable/retry states. Preserve the existing selection handoff until WX.29.3 completes it; do not change search provider, catalog policy, or device-location access.
**Depends on:** WX.19 and WX.26.
**Exit:** Installed Pixel 3 XL portrait captures show the approved scene, search field, lower rail, place context, current accent, and saved loading/empty/populated/unavailable states. Saved retry remains usable; touching a saved place activates it in the existing handoff while the picker remains open and its label turns green, with no visible Select action. Timeline responsiveness, gesture ownership, and readability are checked in the affected view. Actual evidence is recorded.
**Slice board(s):** Owner-approved 2026-11-07 WX.29 behavior board `.codex/concepts/WX.29-location-search-behavior-board.svg` and artwork `design_draft/location_search_ui_board.png` plus `.codex/concepts/WX.29-location-search-ui-states-v2.svg`, applied to the scene and saved-location states. Cycle 118 records fingerprints and this slice's exact board relationship.
**Evidence:** `.codex/test-artifacts/118-wx29-location-search-refactor/README.md`; closeout `.codex/history/118-wx29-location-search-refactor.md`; archived plan `.codex/history/plans/118-wx29-location-search-refactor.md`.

### WX.29.2 — Build explicit search and results rail — DONE

**Objective/scope:** Bind query editing and explicit magnifier/keyboard submission to the upper horizontal results row; show idle/loading/matches/no-match/failure/retry and provider attribution while saved places remain in the lower rail. Preserve place identity and context; no provider or search contract changes.
**Depends on:** WX.29.1.
**Exit:** Installed Pixel 3 XL portrait captures and scoped interaction results show query submission, loading, matches, no-match, failure, retry, upper result identity/context and attribution, and the persistent lower saved rail. Result selection remains explicit and uses the existing handoff, with final handoff verification in WX.29.3. Timeline responsiveness, gesture ownership, and readability are checked in changed states.
**Slice board(s):** Same owner-approved 2026-11-07 WX.29 behavior and UI package, applied to search flow, upper result row, status placement, and attribution; cycle 118 records fingerprints and exact relationship.
**Evidence:** `.codex/test-artifacts/118-wx29-location-search-refactor/README.md`; closeout `.codex/history/118-wx29-location-search-refactor.md`; archived plan `.codex/history/plans/118-wx29-location-search-refactor.md`.

### WX.29.3 — Complete confirmation, handoff, and dismissal — DONE

**Objective/scope:** Show full-screen same-scene removal confirmation with Cancel/Remove, preserve explicit result and saved-place selection through the existing location-scoped catalog handoff, and make system Back dismiss without committing or changing selected forecast time. No provider, startup policy, or other-screen redesign.
**Depends on:** WX.29.2.
**Exit:** Installed Pixel 3 XL portrait captures and scoped interaction results cover confirmation/cancel/remove, result and saved selection, matching catalog activation without cross-location weather, and Back after opening or searching retaining location and selected instant. Search remains manual without device-location permission. Complete the original WX.29 installed visual and interaction exit, record exact screenshots and results, and check timeline responsiveness, gesture ownership, and readability.
**Slice board(s):** Same owner-approved 2026-11-07 WX.29 behavior and UI package, applied to removal, selection, catalog handoff, and dismissal; cycle 118 records fingerprints and exact relationship.
**Evidence:** `.codex/test-artifacts/118-wx29-location-search-refactor/README.md`; closeout `.codex/history/118-wx29-location-search-refactor.md`; archived plan `.codex/history/plans/118-wx29-location-search-refactor.md`.

### WX.30.1 — Transient result View catalog handoff — DONE

**Objective/scope:** Provide a source-only LIVE recording path and explicit transient coordinator request for result View. Validate canonical location, provenance, and the whole recording before publishing the current request. Do not write saved-location, selected-location, or dataset state, including for an already-saved result or transient refresh. Preserve durable result selection and saved View paths, switch-away discard, and restart restore of the last persisted choice. Expose the transient controller/activity action for WX.30.2 to connect to a visible View control; no selector artwork changes.
**Depends on:** WX.29.3 and WX.26.
**Exit:** Focused controller and coordinator checks show the canonical result View handoff, valid temporary activation and refresh without writes; failed, mismatched, or superseded loads publish no new selection or catalog and write nothing; durable paths retain their persistence semantics; switching and restart restore the persisted choice. Record exact focused verification results and limitations.
**Slice board(s):** Product-owner-approved 2026-11-08 revision 5 behavior package at `.codex/concepts/WX.30-location-timeline-board-v5.svg`, with PNG and Markdown. Its result View, Save, and persistence contract governs this boundary; cycle 119 records the original approval and fingerprints.
**Evidence:** `.codex/test-artifacts/119-wx30-location-timeline/README.md`; `.codex/history/119-wx30-location-timeline.md`; archived plan `.codex/history/plans/119-wx30-location-timeline.md`.

### WX.30.2 — One location rail with selected-instant temperatures — DONE

**Objective/scope:** Replace the independent selector rails with one main-view-style controller showing saved locations by default and submitted results until the query clears. Show canonical place context, focus and actions, and saved temperatures from each matching catalog at the authoritative selected forecast instant or an explicit unavailable placeholder. Connect result View to WX.30.1's transient path. Preserve search, identity, attribution, saved confirmation, Back, gesture ownership, and forecast-time semantics.
**Depends on:** WX.30.1.
**Exit:** Installed Pixel 3 XL portrait main, saved-focused, and result-focused captures and scoped interactions show one rail matching the main controller, correct mode transitions and focus without activation, available/unavailable exact-instant saved temperatures, Save/temporary View and saved Remove/View behavior, no temporary View writes, query states, identity, attribution, Back dismissal, responsiveness, gesture ownership, and readable labels.
**Slice board(s):** Product-owner-approved 2026-11-08 revision 5 combined behavior and UI artwork package at `.codex/concepts/WX.30-location-timeline-board-v5.svg`, with PNG and Markdown. Its controller artwork and one-set behavior govern this slice. The package and approvals are inherited from the original WX.30 review; the future cycle plan must record their fingerprints and its own final review before activation.
**Evidence:** Cycle 120 (`120-wx30-one-location-rail`): `.codex/test-artifacts/120-wx30-one-location-rail/README.md`; closeout `.codex/history/120-wx30-one-location-rail.md`; archived plan `.codex/history/plans/120-wx30-one-location-rail.md`.

### WX.31 — Reduce the catalog to 28 local dates — DONE

**Objective/scope:** Reduce the canonical location-scoped catalog horizon to D−14 through D+13: 14 historical dates and 14 forecast dates. Apply the horizon to Open-Meteo request/mapping, deterministic SIMULATED output, recording decode, current LIVE dataset identity, debug catalog fixtures, and durable product documentation. Keep D+14 only as the provider tail needed for the final accumulation interval. Preserve timezone anchoring, DST-sized days, support/missingness semantics, canonical units, provenance, and selected-time behavior.
**Depends on:** WX.15, WX.16, WX.20, WX.25, and WX.26.
**Exit:** Focused tests establish 28 dates and a 14/14 historical/forecast split, request and mapper boundaries, D+14 accumulation-tail handling, DST support, deterministic simulated output, legacy-recording clipping, storage/activation compatibility, and the `forecast-28d` LIVE identity. Both required boards are approved and exact verification/evidence are recorded in cycle history.
**Evidence:** `.codex/test-artifacts/205-wx31-catalog-horizon-28d/README.md` and per-class reports; closeout `.codex/history/205-wx31-catalog-horizon-28d.md`; retrospective plan `.codex/history/plans/205-wx31-catalog-horizon-28d.md`.
**Slice board(s):** Product owner approved both complete board packages on 2026-12-10 after implementation and focused verification. Behavior: `.codex/concepts/catalog-28-day-horizon/behavior.dot`, `.svg`, `.png`, and `behavior-contract.md`. UI artwork: `.codex/concepts/catalog-28-day-horizon/ui-artwork.svg` and `.png`. Exact fingerprints are recorded in the closeout report. No screen capture was required.
**Verification:** Nine focused test classes passed: 94 tests completed, 1 skipped, 0 failed. `git diff --check` passed. No full suite, app build, or installed/device acceptance is claimed.

**Owner sequencing decision and outcome (Cycle 205 / WX.31; 2026-12-10):** Under the owner's explicit experimental workflow authorization, implementation and focused tests preceded board preparation. The owner approved the implementation, then approved both board packages and directed roadmap entry, closeout, commit, and push. The canonical horizon is now 14 historical plus 14 forecast dates.

## P.1 — Standalone elastic time tape

### P.1.1 — Implement the isolated timeline prototype — DONE

**Objective/scope:** Establish the standalone Android Compose scaffold, deterministic canonical-unit forecast fixture, typed presentation, pure time projection, atmospheric scene, and core time-tape interactions without changing oxygenWX.
**Depends on:** None.
**Exit:** The isolated app and core timeline implementation exist, architecture/isolation checks are recorded, and remaining installed acceptance is tracked separately.
**Evidence:** `.codex/history/001-elastic-timeline-prototype.md`.

### P.1.2 — Install and record the device baseline — DONE

**Objective/scope:** Build, install, launch, and capture the existing standalone app on the Pixel 3 XL; record representative timeline states without changing application source.
**Depends on:** P.1.1.
**Exit:** Installed foreground app is confirmed and actual device screenshots plus reproduction/device details are recorded.
**Evidence:** `.codex/history/002-p1-pixel-install.md`; `.codex/history/007-visual-baseline.md`; `.codex/test-artifacts/002-p1-pixel-install/`; `.codex/test-artifacts/007-visual-baseline/`.

### P.1.3 — Run Android unit tests and lint — DONE

**Objective/scope:** Run the app's debug unit-test and lint tasks on an Android host; diagnose only failures in those tasks.
**Depends on:** P.1.1.
**Exit:** `:app:testDebugUnitTest` and `:app:lintDebug` both pass, or a reproducible blocker with command output and affected scope is recorded; do not mark DONE on an unexplained failure.
**Evidence:** `.codex/history/010-android-host-checks.md`; `.codex/test-artifacts/010-android-host-checks/`.

## P.2 — Owner review, visual polish, and installed acceptance

### P.2.1 — Uniform hourly scale and selected-time label — DONE

**Objective/scope:** Replace localized focus-day expansion with a uniform hourly scale and magnify the selected day/hour label while keeping it centered at the playhead.
**Depends on:** P.1.1.
**Exit:** Daily/hourly labels and ticks show the uniform scale and selected-time cue in installed captures; selected time remains authoritative through scale animation.
**Evidence:** `.codex/history/003-time-label-magnification.md`; `.codex/test-artifacts/003-time-label-magnification/`.

### P.2.2 — Subtle timeline playhead — DONE

**Objective/scope:** Keep the selected position clear with a small axis marker while making the selected day/hour label the primary cue.
**Depends on:** P.2.1.
**Exit:** Installed capture shows the axis marker at the selected position without a full-height playhead obscuring the scene or labels.
**Evidence:** `.codex/history/004-subtle-playhead.md`; `.codex/test-artifacts/004-subtle-playhead/pixel-3xl.png`.

### P.2.3 — Main-display day navigation and realignment — DONE

**Objective/scope:** Shift selected time by 24 hours on a main-display horizontal swipe while preserving hour-of-day, and realign by double-tap within fixture bounds.
**Depends on:** P.2.1.
**Exit:** On-device left/right swipes and double-tap produce the specified selected-time changes, with actual outcome recorded.
**Evidence:** `.codex/history/005-main-display-navigation.md`; `.codex/test-artifacts/005-main-display-navigation/`.

### P.2.4 — Remove visible hints and expose the scale action — DONE

**Objective/scope:** Remove prototype instructional/mode-control rows and the NOW button; retain direct gestures, double-tap realignment, and the timeline's screen-reader scale action.
**Depends on:** P.2.3.
**Exit:** Installed UI has no removed visible controls, and source/semantics expose the daily/hourly custom accessibility action.
**Evidence:** `.codex/history/006-remove-timeline-hints.md`; `.codex/test-artifacts/006-remove-timeline-hints/pixel-3xl.png`.

### P.2.5 — Verify timeline gesture arbitration and time stability — DONE

**Objective/scope:** On the Pixel 3 XL, review immediate drag versus stationary hold, hourly scrubbing, release/collapse, and selected-time stability; assess responsiveness, gesture predictability, and readability.
**Depends on:** P.1.2, P.2.1, P.2.4, and P.2.5a.
**Exit:** Each gesture is exercised and its observed result recorded with screenshots; selected timestamp continuity and all three cross-cutting visual-quality checks receive an evidence-backed pass/fail disposition.
**Evidence:** `.codex/history/010-gesture-acceptance.md`; `.codex/test-artifacts/010-gesture-acceptance/`; `.codex/test-artifacts/011-blocker-investigation/README.md`; `.codex/test-artifacts/012-gesture-acceptance-recheck/README.md`; `.codex/history/012-gesture-acceptance-recheck.md`.

### P.2.5a — Align forecast time label with selected hourly tick — DONE

**Objective/scope:** Make the forecast summary's displayed hour use the same nearest-hour convention as the hourly tape's selected tick, while preserving fractional selection and interpolated forecast values during a drag.
**Depends on:** P.2.1.
**Exit:** On the installed Pixel 3 XL, fractional-hour positions no longer show different hours in the forecast summary and selected tape label; after release/collapse and stationary re-entry, the same rounded selected hour remains visible.
**Evidence:** `.codex/history/011-hour-label-alignment.md`; `.codex/test-artifacts/011-hour-label-alignment/`.

### P.2.6 — Review readability at large text and constrained layouts — DONE

**Objective/scope:** Review representative large system font, landscape/small-screen layout, and bright/dark sky contrast on the installed app.
**Depends on:** P.1.2.
**Exit:** Actual screenshots for each condition are reviewed; essential forecast values and timeline labels are readable and unclipped, with findings and any confirmed defect ownership recorded.
**Evidence:** `.codex/history/013-responsive-readability.md`; `.codex/history/014-responsive-readability-recovery.md`; `.codex/history/014-landscape-high-low.md`; `.codex/history/015-responsive-readability-review.md`; `.codex/test-artifacts/015-responsive-readability-review/`.

### P.2.12 — Restore Android build host and complete P.2.6 evidence — DONE

**Objective/scope:** Provision official Android SDK command-line tools and required SDK packages on the current host, build/install the current prototype on the Pixel 3 XL, and complete the missing exact-time and continuous-contact gesture evidence for P.2.6.
**Depends on:** None.
**Exit:** A fresh build succeeds with supported tooling; required installed captures show the exact bright/night fixture times; immediate drag and continuous hold-then-drag outcomes, selected-time continuity, and all P.2.6 condition dispositions are recorded.
**Evidence:** `.codex/history/014-responsive-readability-recovery.md`; `.codex/test-artifacts/014-responsive-readability-recovery/`.

### P.2.11 — Preserve high/low values in landscape at large font — DONE

**Objective/scope:** Keep the forecast high/low values visible as text in the compact landscape layout at 1.3 system font scale; they are absent from the installed capture.
**Depends on:** None.
**Exit:** Actual installed Pixel 3 XL captures show both high/low values as readable text alongside the date, heading, other essential forecast values, DEMO DATA label, and timeline labels at compact landscape and 1.3 font scale.
**Evidence:** `.codex/history/013-responsive-readability.md`; `.codex/test-artifacts/014-landscape-high-low/README.md`; `.codex/history/014-landscape-high-low.md`.

### P.2.7 — Accept the TalkBack scale action — DONE

**Objective/scope:** Manually traverse the timeline with TalkBack and invoke its daily/hourly custom action; verify understandable semantics and selected-time continuity.
**Depends on:** P.2.4.
**Exit:** TalkBack reaches the timeline, announces useful control/state semantics, invokes the daily/hourly scale action in both directions, and records the spoken label, visible scale, and selected-time continuity after each action.
**Evidence:** `.codex/test-artifacts/016-talkback-timeline/README.md`; `.codex/history/016-talkback-timeline.md`; `.codex/test-artifacts/017-talkback-timeline-recheck/README.md`; `.codex/history/017-talkback-timeline-recheck.md`; `.codex/test-artifacts/019-talkback-scale-action/README.md`; `.codex/history/019-talkback-scale-action.md`.

### P.2.13 — Add a screen-reader forecast browser — DONE

**Objective/scope:** Provide a TalkBack-actionable, linear forecast browser with daily/hourly rows sourced from the same forecast projection and selected-time state as the visual timeline.
**Depends on:** P.2.4.
**Exit:** The timeline exposes a standard accessibility click plus a named custom action to open the browser; daily and hourly rows expose their date/time and forecast values, identify the selected row, and selecting a row updates the existing timeline and summary timestamp.
**Evidence:** `.codex/test-artifacts/018-talkback-forecast-browser/README.md`; `.codex/history/018-talkback-forecast-browser.md`.

### P.2.8 — Verify reduced-motion behavior — DONE

**Objective/scope:** Review the installed app with the platform reduced-motion/animation setting enabled and record the bounded behavior needed for this prototype.
**Depends on:** P.1.2.
**Exit:** The relevant system setting and app response are recorded; selected time and scale remain understandable without disorienting motion, and any required change has its own bounded slice and evidence.
**Evidence:** `.codex/test-artifacts/020-reduced-motion/README.md`; `.codex/history/020-reduced-motion.md`.

### P.2.9 — Verify RTL and close installed acceptance — DONE

**Objective/scope:** Review timeline chronology, gesture directions, and labels under a system RTL locale.
**Depends on:** P.2.5, P.2.6, P.2.7, P.2.8, and P.2.11.
**Exit:** Installed RTL screenshots and direct-touch observations establish that chronology, gesture directions, fixture bounds, and visible labels remain understandable.
**Evidence:** `021-p2-acceptance-closure`; `.codex/test-artifacts/021-p2-acceptance-closure/README.md`; `.codex/history/021-p2-acceptance-closure.md`.

### P.2.14 — Group precipitation and wind metrics with visual signals — DONE

**Objective/scope:** Replace the visible `PRECIP CHANCE` and `WIND` headings with the approved rain-signal and compass indicators, keeping the precipitation value on the left and wind speed on the right as visible text grouped with their indicators.
**Depends on:** None.
**Exit:** The installed Pixel 3 XL reference-state capture matches the approved metric arrangement: no visible metric headings; rain signal above its probability value; compass above wind speed; both values remain readable text.
**Concept artwork:** Owner approved 2026-10-26 at `docs/mockups/approved-precipitation-wind-metrics.png`; installed source baseline at `docs/mockups/app_screen_original.png`.
**Evidence:** `042-p2-wind-metrics`; `.codex/test-artifacts/042-p2-wind-metrics/README.md`; `.codex/history/042-p2-wind-metrics.md`; `.codex/history/plans/042-p2-wind-metrics.md`.

### P.2.15 — Keep hourly precision active until an explicit tap — DONE

**Objective/scope:** Preserve hourly precision after the activating hold-and-drag is released.
**Depends on:** P.2.1, P.2.3, and P.2.5.
**Exit:** Installed Pixel 3 XL interaction evidence confirms hold-and-drag enters hourly mode, release ends dragging while hourly mode remains visible, main-area tap returns to daily mode with the same selected time, and timeline tap returns to daily mode at the tapped time.
**Concept artwork:** Owner waived the UI artwork requirement for this slice only on 2026-10-27. `.codex/concepts/P.2.15-hourly-mode-retention.svg` is retained as an unapproved interaction storyboard, not a gate or acceptance artifact.
**Evidence:** `046-p2-hourly-mode-retention`; `.codex/test-artifacts/046-p2-hourly-mode-retention/README.md`; `.codex/history/046-p2-hourly-mode-retention.md`; `.codex/history/plans/046-p2-hourly-mode-retention.md`.

### P.2.16 — Make hourly scrubbing continuous and directionally consistent — DONE

**Objective/scope:** Correct the reported lag and uneven forward/backward response while scrubbing the uniform hourly timeline.
**Depends on:** P.2.15.
**Exit:** On the installed Pixel 3 XL, repeated forward and backward scrubs show continuous selected-time movement with comparable response to equal finger travel, no visible lag during and after precision entry, and no time jump from scale animation.
**Concept artwork:** Owner waived the concept artwork requirement for P.2.16 only on 2026-10-27. `.codex/concepts/P.2.16-hourly-scrub-responsiveness.svg` remains an unapproved planning aid, not a gate or acceptance artifact. The waiver does not apply to other slices.
**Evidence:** `048-p2-hourly-scrub-responsiveness`; `.codex/test-artifacts/048-p2-hourly-scrub-responsiveness/README.md`; `.codex/history/048-p2-hourly-scrub-responsiveness.md`; `.codex/history/plans/048-p2-hourly-scrub-responsiveness.md`.

### P.2.17 — Toggle timeline scale with a double-tap — DONE

**Objective/scope:** Replace the daily timeline's stationary hold-to-enter-hourly gesture with a double-tap on the timeline tape that toggles daily/hourly scale in either direction. Treat the gesture as a scale-only transition that preserves the exact selected instant and its center-playhead position. Remove daily and hourly timeline single-tap selection; preserve immediate daily dragging, hourly scrubbing, main-area single-tap collapse, main-display double-tap fixture realignment, and the screen-reader scale action. Apply the same gesture contract to the active-catalog and fixture/debug timeline surfaces. Add no visible mode row or hint.
**Depends on:** P.2.1, P.2.5, P.2.15, and P.2.16.
**Exit:** On installed active-catalog and fixture/debug timeline flows, a timeline double-tap enters hourly and returns to daily while preserving the exact selected instant; a single timeline tap neither selects a time nor changes scale; immediate daily drag remains daily navigation and hourly drag scrubs; holding or hold-then-drag does not enter hourly; main-area single-tap collapse and main-display double-tap realignment still work. The timeline remains responsive and readable, selected time remains centered, and gesture ownership is predictable in the affected states. Record actual screenshots and scoped interaction outcomes.
**Evidence:** Cycle 110 installed evidence `.codex/test-artifacts/110-p2-double-tap-scale-toggle/README.md`; closeout `.codex/history/110-p2-double-tap-scale-toggle.md`; archived plan `.codex/history/plans/110-p2-double-tap-scale-toggle.md`.
**Slice board(s):** The product owner approved the revised combined behavior/UI artwork board `.codex/concepts/P.2.17-double-tap-scale-toggle.svg` (PNG preview alongside it; behavior contract `.codex/concepts/P.2.17-double-tap-scale-toggle.md`) as shown on 2026-11-05. Approval covers no-op timeline single taps, preserved daily/hourly dragging, scale-only selected-time stability, separation from main-display realignment, affected daily/hourly states, existing tape styling, and absence of added controls. Installed acceptance remains required during execution.

### P.2.18 — Show weather event icons on daily and hourly timelines — DONE

**Objective/scope:** Add the existing weather-event symbol below each weekday label and above its divider in the daily timeline, using that date's daily representative event. In the hourly timeline, show the existing event symbol for each visible hourly sample, aligned to its hourly tick in the icon band above the divider. Preserve daily/hourly labels, selected-time authority, gestures, and forecast facts; reuse existing event-to-symbol mappings and artwork.
**Depends on:** P.2.17, SG.11f, and SG.12.
**Exit:** On the installed active-catalog timeline, daily icons match the supported mapped event for each date's daily representative time and appear below the corresponding weekday labels. Hourly icons match each supported mapped hourly event and follow their ticks during hourly scrubbing. Missing or unsupported events show no icon and do not imply clear weather or borrow an adjacent event. Daily drag, hourly scrub, scale toggle, selected-time cue, date/hour labels, forecast facts, and timeline responsiveness/readability remain intact. Capture actual daily and hourly states and record focused interaction outcomes.
**Evidence:** Cycle 111 installed captures `.codex/test-artifacts/111-p2-timeline-weather-event-icons/`; history `.codex/history/111-p2-timeline-weather-event-icons.md`; archived plan `.codex/history/plans/111-p2-timeline-weather-event-icons.md`.
**Slice board(s):** The owner approved the combined behavior/UI artwork board `.codex/concepts/P.2.18-timeline-weather-event-icons.svg` and enlarged daily-alignment detail `.codex/concepts/P.2.18-timeline-weather-event-icons-daily-alignment.svg` on 2026-11-05 after both PNG previews were shown in `feh` on `DISPLAY=:0`. The behavior/art direction contract is `.codex/concepts/P.2.18-timeline-weather-event-icons.md`; exact approved preview hashes and constraints are in the archived cycle 111 plan. Installed before and hourly reference captures are `.codex/concepts/P.2.18-timeline-weather-event-icons-before.png` and `P.2.18-timeline-weather-event-icons-hourly-reference.png`.

### P.2.20 — Refine daily and hourly timeline icons — DONE

**Objective/scope:** Enlarge existing daily representative event icons to fill the band between each weekday label and divider. Remove event icons from the hourly timeline to reduce clutter. Preserve daily/hourly labels, ticks, divider, playhead, forecast facts, event mappings, selected-time authority, and gestures.
**Depends on:** P.2.18.
**Exit:** Installed active-catalog daily evidence shows each supported daily representative symbol enlarged beneath its matching weekday label and above the divider without overlap. Installed hourly evidence shows no weather symbols while hour labels, ticks, divider, playhead, and forecast facts remain readable. Focused checks confirm daily drag, hourly scrub, and scale toggle retain their behavior and selected-time meaning; missing daily events remain icon-free.
**Evidence:** Cycle 113 installed captures `.codex/test-artifacts/113-p2-daily-hourly-icon-refinement/README.md`; closeout `.codex/history/113-p2-daily-hourly-icon-refinement.md`; archived plan `.codex/history/plans/113-p2-daily-hourly-icon-refinement.md`. The daily-drag/noon limitation and checks not run are recorded in the evidence and history.
**Slice board(s):** The owner approved the combined behavior/UI artwork board `.codex/concepts/P.2.20-daily-hourly-icon-refinement.svg` with PNG preview and contract alongside it on 2026-11-06 after fullscreen display in `feh` on `DISPLAY=:0`. Approval covers enlarging daily symbols to fill the weekday-label-to-divider band and removing hourly symbols while preserving daily event identity, labels, ticks, playhead, divider, forecast facts, and interactions. The approved preview hash and constraints are recorded in cycle 113's plan. The before/input is `.codex/concepts/P.2.20-daily-hourly-icon-refinement-before.png`; installed acceptance remains required.

### P.2.21 — Show daily high values below the timeline divider — DONE

**Objective/scope:** On the active-catalog daily timeline, show each date's existing projected daily high beneath that date's weather-event icon and below the timeline divider, using a bold numeric readout visually comparable in scale to the icon with a smaller `HI` marker. Keep each value aligned with and moving alongside its date. Preserve the hourly timeline, date/hour labels, event icons, ticks, divider, selected-time cues, gestures, central forecast facts, and source/value semantics.
**Depends on:** P.2.20.
**Exit:** Installed active-catalog daily captures show each visible date's own daily high below the divider and its event icon, aligned to that date, with a bold numeric readout approximately matching the icon's visual prominence. Focused browsing confirms the values move with their dates and remain legible without colliding with the selected-time playhead/badge or system navigation. An unavailable high remains visibly unavailable; no zero, neighboring value, or hourly-derived high is substituted. Hourly mode remains without daily-high labels. Date/hour labels, event symbols, ticks, divider, selected-time cues, forecast facts, daily drag, hourly scrub, scale toggle, and timeline responsiveness remain intact. Record actual screenshots and the focused interaction results.
**Evidence:** Cycle 114 installed evidence `.codex/test-artifacts/114-p2-daily-high-timeline/README.md`; closeout `.codex/history/114-p2-daily-high-timeline.md`; archived plan `.codex/history/plans/114-p2-daily-high-timeline.md`.
**Slice board(s):** Product-owner approved 2026-11-06: combined behavior/UI board `.codex/concepts/P.2.21-daily-high.svg` and preview `.codex/concepts/P.2.21-daily-high.png`, with contract `.codex/concepts/P.2.21-daily-high.md`. Approval covers use of each date's existing projected high, bold icon-scale value with a smaller `HI` marker below the divider, date alignment while browsing, `HI —` for unavailable values, no highs in hourly mode, and preservation of the timeline and central forecast facts. Approval and reviewed revisions are recorded in archived plan `.codex/history/plans/114-p2-daily-high-timeline.md`. The preview illustrates the approved design; it is not installed acceptance evidence. Pre-implementation Pixel capture: `.codex/concepts/P.2.21-daily-high-before.png`.

### P.2.22 — Target the touched date when toggling to hourly — DONE

**Objective/scope:** On the daily timeline, a double-tap resolves the completing tap position to its local date, selects 7:00 AM local time on that date, and enters hourly scale with that instant centered. If the target falls outside catalog dates, carousel to the first in-catalog date's 7:00 AM entry. A double-tap in hourly scale returns to daily while preserving the exact selected instant. Apply the behavior consistently to the active-catalog and fixture/debug timelines; preserve single-tap no-op, daily drag, hourly scrub, main-area gestures, accessibility scale action, and current timeline artwork.
**Depends on:** P.2.17 and P.2.21.
**Exit:** Installed active-catalog and fixture/debug checks show a daily double-tap on Wednesday from a Monday selection enters hourly with Wednesday at 7:00 AM local time selected and centered; an hourly double-tap after selecting a different hour returns to daily at that exact instant. A daily double-tap beyond the final catalog date wraps to the first in-catalog date at 7:00 AM. Location-local date resolution, the P.2.22 carousel rule, selected-time cue, gesture ownership, responsiveness, and readable labels remain correct. Actual affected-state screenshots and focused interaction outcomes are recorded.
**Evidence:** Cycle 116 installed evidence `.codex/test-artifacts/116-p2-location-aware-double-tap/README.md`; closeout `.codex/history/116-p2-location-aware-double-tap.md`; archived plan `.codex/history/plans/116-p2-location-aware-double-tap.md`. Active-catalog screenshots are product UI evidence; debug-profile screenshots establish fixture behavior only.
**Slice board(s):** Product owner approved the original behavior and UI artwork revisions on 2026-11-06. In response to the boundary finding, the owner directed that an out-of-catalog P.2.22 entry target carousel to the first in-catalog 7:00 AM; the revised behavior board `.codex/concepts/P.2.22-location-aware-double-tap-behavior.svg` (SHA-256 `1cd3d0fef509599a8271ef9da72c5a527981409ea16f3f4ac57f0e782275d2fe`) and preview `.png` (SHA-256 `9de2345dc1c2b26948905e31494a2cf8ba02b3af4eeea19f880263ebb77df316`) encode that owner-approved exception. The unchanged UI artwork board `.codex/concepts/P.2.22-location-aware-double-tap-ui-artwork.svg` (SHA-256 `71e6b178bf87d33ef5411f5cb5395b199f5ef10a2a4b9b7c150892212fcc8fb5`) remains applicable because the wrap uses the existing timeline and selected-time cues without adding visible controls or a notice. Constraints and owner direction are recorded in archived plan `.codex/history/plans/116-p2-location-aware-double-tap.md`. Installed acceptance and scoped limitations are recorded in the evidence README and cycle closeout.

### P.2.23 — Place date labels at midnight and hourly icons at half-hour — DONE

**Objective/scope:** On the active-catalog and fixture/debug timeline tapes, align weekday labels with each local date's midnight boundary in daily and hourly scales. In hourly scale, position each supported hourly sample's symbol at its visual half-hour midpoint, with a subtle matching tick. Keep catalog event mapping unchanged. For fixture/debug only, map `PresentedCondition` values `CLEAR`, `PARTLY_CLOUDY`, `CLOUDY`, `RAIN`, `SNOW`, and `STORM` respectively to existing `WeatherSymbolId` values `SUNNY`, `PARTLY_SUNNY_CLOUDY`, `CLOUDY_OVERCAST`, `RAIN`, `SNOW`, and `THUNDERSTORM`; this mapping supplies icon artwork only and does not add forecast facts. Keep daily symbols and high values at the existing noon overview coordinate; preserve source times, selection, gestures, and forecast facts.
**Depends on:** P.2.20 and P.2.21.
**Exit:** Installed daily and hourly captures show weekday labels on their local-midnight ticks on both timeline surfaces; daily symbols/highs remain at noon; supported catalog event symbols sit on the `:30` tick for their own hour and all six mapped fixture categories use their corresponding symbol at that midpoint. Missing/unsupported catalog events and unmapped future fixture categories remain icon-free. Focused interaction observations confirm selected-time continuity, daily drag, hourly scrub, scale toggle, readability, and gesture ownership. The daily reference and hourly reference states, including a boundary and a supported/missing catalog event pair, are recorded with actual screenshots and limitations.
**Evidence:** `.codex/test-artifacts/123-p2-midnight-labels-half-hour-icons/README.md`; `.codex/history/123-p2-midnight-labels-half-hour-icons.md`; archived plan `.codex/history/plans/123-p2-midnight-labels-half-hour-icons.md`.
**Slice board(s):** The revised behavior contract `.codex/concepts/timeline-midnight-labels-half-hour-event-icons-behavior-board.md` and SVG/PNG review board, including the six-row fixture/debug condition-to-symbol mapping, was approved on 2026-11-09. The UI artwork board `.codex/concepts/timeline-midnight-labels-half-hour-event-icons-ui-artwork-board.md` and SVG/PNG preview remains approved as written on 2026-11-09, using `.codex/concepts/timeline-midnight-labels-half-hour-event-icons-before.png` as its installed reference. The mapping revision does not change the approved visual treatment. Installed evidence remains required.
**Owner sequencing decision:** On 2026-11-09, the owner requested planning this newly approved timeline slice as the sole NEXT item ahead of unrelated MR.3; MR.3 remains PLANNED.

### P.2.24 — Give upcoming hourly events more room — DONE

**Objective/scope:** Increase the uniform hourly timeline spacing from 16 dp/hour to 48 dp/hour and enlarge hourly weather symbols from 12 dp to 24 dp on the active-catalog and fixture/debug timeline surfaces. With the selected instant centered, keep the next three hourly event positions within a 360 dp viewport and make supported symbols legible with clear separation. Preserve `:30` symbol positions, event mapping, missing-value behavior, daily artwork, selected-time authority, and existing gestures; reposition hourly date labels within the existing timeline band as needed to fit the larger symbols.
**Depends on:** P.2.23.
**Exit:** Installed active-catalog and fixture/debug hourly views show the next three hourly sample positions on-screen around representative selected times, with supported 24 dp symbols legible, distinct, and aligned to their existing `:30` positions; missing or unsupported samples remain icon-free. Hourly date labels fit above the symbols within the existing timeline band and remain anchored to local midnight. A 360 dp viewport-width scrub advances about 7.5 hours at 48 dp/hour, so traversing 24 hours takes about 3.2 such swipes, while selected time follows the centered playhead without a scale-animation jump. Daily artwork, date-boundary alignment, forecast facts, and gesture ownership remain intact. Capture both hourly views and record focused interaction outcomes and limitations.
**Evidence:** `.codex/test-artifacts/124-p2-hourly-forecast-glance/README.md`; `.codex/history/124-p2-hourly-forecast-glance.md`; archived plan `.codex/history/plans/124-p2-hourly-forecast-glance.md`.
**Slice board(s):** Product owner approved the behavior and UI artwork board packages on 2026-11-09: `.codex/concepts/P.2.24-hourly-forecast-glance-behavior-board.md` and `.codex/concepts/P.2.24-hourly-forecast-glance-ui-artwork-board.md`, with SVG and PNG previews alongside. Their approvals and all six package fingerprints are recorded in `.codex/plans/124-p2-hourly-forecast-glance.md`. The installed reference screenshot `screenshots/hourly_timeline.png` is separate current-state context; the simplified artwork board isolates the proposed timeline.

### P.2.25 — Keep the selected weekday visible in the hourly timeline — DONE

**Objective/scope:** On the active-catalog and fixture/debug timelines, keep an uppercase three-letter weekday label for the selected local date visible above the hourly timeline, centered over the fixed playhead. Resolve the date using the timeline's existing location/fixture date context; update the label when scrubbing crosses local midnight. Keep visible midnight labels for other dates anchored to their midnight ticks, suppress a duplicate midnight label for the selected date, and suppress only another date's weekday text while its centered text bounds overlap the focused label, retaining the midnight tick and restoring the text as soon as the bounds clear. Preserve daily weekday labels and artwork, the 48 dp/hour scale, 24 dp symbols at `:30`, existing event/missing-value behavior, selected-time authority, and gesture ownership.
**Depends on:** P.2.24.
**Exit:** Installed active-catalog and fixture/debug hourly views show the selected date's uppercase weekday label above the timeline at representative selections whose midnight tick is outside the viewport. The focused label uses the selected emphasis shown in daily mode, remains centered over the playhead while scrubbing within a date, and changes when the selected local date crosses midnight without changing the selected instant. At visible midnight boundaries, the selected date has one focused label and its duplicate midnight text is suppressed while its tick remains. An adjacent weekday label stays at its midnight tick except while its text bounds overlap the focused label; then only the text is hidden, the tick remains, and the text returns as soon as the bounds separate. Capture an overlap state and a readable state after the bounds clear on both timeline surfaces. Daily weekday labels, timeline symbols and ticks, hourly forecast facts, 48 dp/hour spacing, selected-time continuity, gesture ownership, responsiveness, and readability remain intact. Record actual screenshots and focused interaction outcomes on both timeline surfaces.
**Evidence:** `.codex/test-artifacts/126-p2-hourly-weekday-label/README.md`; `.codex/history/126-p2-hourly-weekday-label.md`.
**Slice board(s):** Product owner approved the behavior board package, including the text-bounds collision rule, on 2026-11-10: `.codex/concepts/P.2.25-hourly-weekday-label-behavior-board.md` with SVG and PNG. The UI artwork board package was also approved with the 11:59 PM overlap state on 2026-11-10: `.codex/concepts/P.2.25-hourly-weekday-label-ui-artwork-board.md` with SVG and PNG. No additional constraints were stated. The boards govern selected-date label visibility and emphasis, the local-midnight transition, duplicate and overlapping-text suppression, midnight-tick retention, label restoration, and unchanged daily/hourly timeline behavior. Package fingerprints are recorded in `.codex/plans/126-p2-hourly-weekday-label.md`. Connected Pixel 3 XL captures `.codex/concepts/P.2.25-daily-dow-reference.png` and `.codex/concepts/P.2.25-hourly-dow-before.png` are embedded artwork-board context and are not acceptance evidence.
**Owner sequencing decision:** On 2026-11-10, the owner requested this as the next roadmap slice after P.2.24; the prior roadmap work, including MR.3, is DONE. The owner selected and approved adjacent-label text suppression during bounds overlap on 2026-11-10. Cycle 126 closed on 2026-11-10 with P.2.25 DONE.

### P.2.26 — Label longest ticks in hourly mode — DONE

**Objective/scope:** On the active-catalog and fixture/debug timeline tapes, show compact local-hour labels immediately below every existing longest hourly tick while hourly precision is active. Those marks occur every three local hours; label `3`, `6`, and `9` in the current eight-hour viewport, and distinguish noon and midnight as `12 PM` and `12 AM`. Leave intervening whole-hour/half-hour ticks unlabelled. Keep each label attached to its tick while scrubbing. Preserve the selected weekday above the weather-symbol row and the existing focused-time displays: minute-precise selected local time on active-catalog and the nearest whole-hour source-sample cue on fixture/debug. The fixture's underlying fractional selected hour remains authoritative. Preserve the existing tick cadence and 48 dp/hour scale, and each hourly symbol's established `:30` position for its source-hour sample.
**Depends on:** P.2.25.
**Exit:** Installed active-catalog and fixture/debug hourly views show an unclipped label centered immediately below every visible longest tick, including `3`, `6`, and `9` in the current device viewport; intervening ticks remain unlabelled. The noon and midnight long ticks read `12 PM` and `12 AM` respectively. Labels stay aligned with their ticks during focused scrubbing, and the selected state remains authoritative. The active-catalog readout shows the selected local time to the minute; fixture/debug retains its nearest whole-hour source-sample cue during sub-hour scrubbing without changing the underlying fractional selection. The selected weekday remains above the symbol row and updates at local midnight; weather symbols remain on their existing `:30` midpoints with unchanged mapping. Daily mode, event mapping, missing-value behavior, tick cadence, 48 dp/hour spacing, 24 dp symbols, timeline gestures, responsiveness, and forecast facts remain intact. Record actual hourly captures and focused interaction outcomes on both timeline surfaces, plus a daily reference confirming no visible change.
**Evidence:** `.codex/test-artifacts/127-p2-hour-tick-labels/README.md`; `.codex/history/127-p2-hour-tick-labels.md`; archived plan `.codex/history/plans/127-p2-hour-tick-labels.md`.
**Slice board(s):** Product owner approved both revised packages on 2026-11-11: behavior board `.codex/concepts/P.2.26-hour-tick-labels-behavior-board.md` with SVG/PNG, and UI artwork board `.codex/concepts/P.2.26-hour-tick-labels-ui-artwork-board.md` with SVG/PNG. On 2026-11-11, the product owner approved the behavior-board clarification that the catalog readout remains minute precise and fixture/debug retains its nearest whole-hour source-sample cue while the underlying selection remains authoritative. The UI artwork uses the raw Pixel capture `.codex/concepts/P.2.26-hour-tick-labels-device.png` as context; it is not installed acceptance evidence. The boards govern labels below every existing three-hour longest tick, blank intervening ticks, explicit `12 AM`/`12 PM`, and the existing per-surface focused-time displays; package fingerprints are recorded in `.codex/plans/127-p2-hour-tick-labels.md`.
**Owner sequencing decision:** On 2026-11-11, the owner requested hour labels after P.2.25, then revised the design to put labels below the longest ticks and approved labeling all longest ticks. This yields `3`, `6`, and `9` in the current eight-hour view and distinguishes the repeated `12` as `12 AM`/`12 PM`.

### P.2.27 — Tune hourly tick-label size — DONE

**Objective/scope:** Increase the existing hourly long-tick labels for legibility on the active-catalog and fixture/debug timelines, with owner-selected final sizes of 20 dp and 16 dp after reviewing the initial 22 dp / 18 dp appearance. Preserve label text, cadence, placement below the longest ticks, hourly selection, focused-time cues, and daily-mode appearance. On the fixture/debug surface, shift the weekday, symbol row, and axis (including labels) upward about 5 dp within the existing 84 dp timeline band; keep the focused-time cue at the bottom of the band and preserve overall screen height. Preserve horizontal tick and symbol positions, tick cadence, symbol sizes, and :30 alignment. Do not change forecast facts, gestures, scale, or symbol mapping.
**Depends on:** P.2.26.
**Exit:** On the installed active-catalog and fixture/debug hourly timelines, labels `3`, `6`, and `9` render at 20 dp and 16 dp respectively and are plainly readable in the Pixel 3 XL viewport; `12 AM` and `12 PM` remain fully visible at their corresponding long ticks. Labels remain attached to their ticks while scrubbing and do not clip against the timeline band or collide with the weekday, weather-symbol row, or focused-time readout. The fixture/debug weekday, symbols, axis, and labels sit about 5 dp higher within the unchanged 84 dp band; its focused-time cue remains bottom-anchored and overall screen height is unchanged. Daily mode has no hourly labels. Existing time selection, 48 dp/hour spacing, 24 dp symbols, tick cadence, forecast values, gesture behavior, and fixture/debug nearest-hour cue remain unchanged. Record actual installed hourly captures from both surfaces and a daily reference.
**Evidence:** `.codex/test-artifacts/128-p2-hour-tick-label-size/README.md`; `.codex/history/128-p2-hour-tick-label-size.md`.
**Slice board(s):** Product owner approved the behavior board `.codex/concepts/P.2.27-hour-label-size-behavior-board.md` with SVG/PNG and the revised UI artwork board `.codex/concepts/P.2.27-hour-label-size-ui-artwork-board.md` with SVG/PNG on 2026-11-11. The revised package records the owner-selected 20 dp / 16 dp final sizes, unchanged cadence/placement on active-catalog, and same-band 5 dp fixture/debug layout adjustment. Package fingerprints are recorded in `.codex/plans/128-p2-hour-tick-label-size.md`; prior installed screenshots are context only, not acceptance evidence.
**Owner direction:** On 2026-11-11, the product owner first requested doubling each timeline surface's current label size and selected the fixture/debug same-band 5 dp upward group adjustment. After reviewing the installed larger labels, the owner selected the final sizes of 20 dp for active-catalog and 16 dp for fixture/debug.

### P.2.28 — Set active-catalog hourly labels to 18 dp — DONE

**Objective/scope:** Reduce only the active-catalog hourly long-tick label size from 20 dp to the owner-directed 18 dp. Keep fixture/debug labels at 16 dp and preserve their existing layout. Preserve active-catalog label text, cadence, placement, selected-time readout, focused cues, hourly and daily behavior, tick geometry, forecast facts, and gestures.
**Depends on:** P.2.27.
**Exit:** The installed active-catalog hourly timeline shows `3`, `6`, and `9` at 18 dp, centered below their existing longest ticks and readable in the Pixel 3 XL viewport. `12 AM` and `12 PM` remain fully visible at their ticks. Focused scrubbing confirms that the labels remain attached to their ticks while the minute-precise readout follows the selected time. Daily mode has no hourly labels. Fixture/debug remains at 16 dp with its existing same-band layout. Capture actual installed active-catalog hourly, noon, midnight, and daily states, plus a fixture/debug confirmation; record selected times, direct observations, and limitations.
**Evidence:** `.codex/test-artifacts/129-p2-catalog-hour-label-size/README.md`; `.codex/history/129-p2-catalog-hour-label-size.md`.
**Slice board(s):** Product owner directed 18 dp active-catalog labels and retained 16 dp fixture/debug labels on 2026-11-11. Cycle 129 records the objective-specific behavior board `.codex/concepts/P.2.28-catalog-hour-label-size-behavior-board.md` and UI artwork board `.codex/concepts/P.2.28-catalog-hour-label-size-ui-artwork-board.md`, including their approval and package fingerprints. The prior installed 20 dp capture is context only; new installed evidence is required for the exit.

### P.2.29 — Highlight and select the active-catalog Now day — DONE

**Objective/scope:** On the active-catalog daily timeline, show a translucent blue block for the location-local day containing actual current time, bounded by that day's real local midnights and kept in its natural timeline position until it reaches a viewport edge, where it pins while other days move through it. Tapping the block selects the exact current instant; tapping elsewhere selects the exact local instant under the pointer. Preserve manual scrubbing, stationary holds as no-ops, existing double-tap scale behavior, RTL mapping, and hourly presentation. Provide an accessible “Return to now” action. Keep fixture/debug and hourly behavior out of scope.
**Depends on:** P.2.17, P.2.22, and TL-01f.
**Exit:** Installed active-catalog daily checks show the Now block at its natural position, pinning at both viewport edges, following its day while crossing the viewport, unpinning on reverse scrub, and respecting location-local day lengths including 23- and 25-hour days. A single tap on Now selects the exact actual current instant; a single tap elsewhere selects the exact local instant represented by its x-coordinate. Stationary hold does not select, hold-and-drag from inside and outside the block scrubs, dragging from Now does not activate its tap action, and double-tap retains the established daily/hourly selection rules. RTL mapping is preserved by projection. The blue fill remains behind and transparent enough to keep timeline text, symbols, and temperatures legible. Hourly view and fixture/debug remain unchanged. Record installed captures and scoped interaction outcomes.
**Evidence:** `.codex/test-artifacts/timeline-now-control/README.md` and captures (kept at the owner-requested path); cycle index `.codex/test-artifacts/198-p2-sticky-now-timeline/README.md`; `.codex/history/198-p2-sticky-now-timeline.md`; archived plan `.codex/history/plans/198-p2-sticky-now-timeline.md`.
**Slice board(s):** Product owner approved on 2026-12-05: behavior board `.codex/concepts/P.2.29-sticky-now-behavior-board.dot` with SVG/PNG renders, plus UI artwork board `.codex/concepts/P.2.29-sticky-now-ui-artwork-board.svg` with PNG render. The behavior package governs actual-now time-zone resolution, local-day bounds, sticky edge motion, RTL mapping, gesture arbitration, and exact tap selection. The UI package governs the translucent blue behind-content fill in natural and pinned states. Complete package fingerprints are recorded for P.2.29 in `.codex/plans/198-p2-sticky-now-timeline.md`.
**Owner sequencing decision (2026-12-05):** The owner directed implementation and, after implementation review, authorized preparation of the behavior and UI artwork boards for this bounded active-catalog daily-timeline outcome. P.2.17, P.2.22, and TL-01f are DONE. This is the sole `NEXT` item for cycle 198 board preparation; board approval, plan finalization, and any later execution remain separate gates.

### P.2.30 — Establish a fixed local-date hourly timeline — DONE

**Objective/scope:** Replace the moving hourly tape on active-catalog and fixture/debug surfaces with a stationary full-width axis for the selected local calendar date. Map the real local day from midnight to its exclusive next-midnight boundary, including 23- and 25-hour DST dates. Keep the selected catalog `Instant` or existing fixture fractional hour authoritative. Move only the selector during hourly scrubbing. Show the first supported mapped weather symbol and later mapped changes at their source instants. Keep daily navigation and artwork intact; make the active-catalog Sticky Now block daily-only throughout hourly entry and exit. Do not redesign the main view or add minute weather facts, provider/scene changes, alerts, or a weather-detail display.
**Depends on:** P.2.17, P.2.18, P.2.22, P.2.28, P.2.29, and TL-01f.
**Exit:** On both installed timeline surfaces, daily double-tap enters hourly at 7 AM on the touched date; partial-date coverage clamps within that date with an adjustment cue, and a wholly out-of-window target uses the earliest in-catalog 7 AM (or earliest selectable instant if none exists). An in-window date with missing facts remains selectable. Hourly single taps and stationary holds are no-ops; LTR right drag selects later time while ticks, date heading, and markers stay fixed. Hourly double-tap and main-area single tap return to daily at the exact selection. Catalog and fixture event markers use existing symbol mappings and source times only. Sticky Now has no hourly fill, docking, hit region, tap callback, or block-specific accessibility action and resumes on daily return. Focused tests cover true DST day spans, terminal-midnight exclusion, support clamping, fixture fractions, and event-change projection.
**Evidence:** `.codex/test-artifacts/207-p2-fixed-hourly-timeline/README.md` and installed Pixel captures; `.codex/history/207-p2-fixed-hourly-timeline.md`; archived plan `.codex/history/plans/207-p2-fixed-hourly-timeline.md`.
**In-scope installed states:** Pre-implementation daily reference; active-catalog 7 AM entry, dense event day, hourly no-op, hourly return and main-area return; fixture/debug hourly entry, fractional scrub, and main-area return. DST behavior is established by focused unit tests; no DST date was forced into the installed capture.
**Slice board(s):** `.codex/concepts/P.2.30-fixed-hourly-timeline-behavior-board.dot` with SVG/PNG renders and behavior contract `.codex/concepts/P.2.30-fixed-hourly-timeline-behavior-contract.md`; UI artwork `.codex/concepts/P.2.30-fixed-hourly-timeline-ui-artwork-board.svg` with PNG render. The owner authorized implementation and verification before board preparation; these post-implementation boards document the as-built behavior and installed appearance. They are not represented as pre-implementation approvals.
**Experimental sequence and outcome (Cycle 207 / P.2.30; 2026-12-11):** Daily behavior remains on the moving daily tape. Hourly mode now presents a fixed selected-date axis, exact-source-time weather-event changes, and an independently moving selector. Catalog and fixture/debug installed interactions passed the recorded scope. Focused time-axis tests and build/install passed. The broader unit suite had 8 unrelated failures and 2 skips; the exact output and affected existing work are recorded in the cycle evidence.

## TL — Timeline selection behavior

**Owner sequencing decision (2026-11-14):** The owner selected a bounded change to daily scrub-release selection as the next timeline outcome. TL-01f was the sole `NEXT`; the Scene Engine roadmap remains `PLANNED`. At planning time, the existing noon-release rule remained authoritative until TL-01f was implemented and the controlling specifications were updated; cycle 137 records that completed change.

### TL-01f — Preserve the precise selected time on daily scrub release — DONE

**Objective/scope:** On the active-catalog and fixture/debug timeline surfaces, daily drag release preserves the exact selected forecast instant reached by scrubbing (for example, 2:37 PM local) instead of resetting selection to 12:00 PM on the target date. Update `docs/SPECIFICATION.md` and `docs/OXYGEN_EXPERIENCE_SPECIFICATION.md` to state the approved release behavior. Keep daily representative artwork such as event symbols and highs at its existing noon coordinate; preserve exact selected-time authority, daily-to-hourly entry, hourly scrubbing, scale transitions, in-window gaps, and communicated clamping only for targets outside the catalog interval. No unrelated gesture or artwork redesign.
**Depends on:** P.2.17, P.2.22, and WX.25.
**Exit:** On installed active-catalog and fixture/debug surfaces, releasing a daily scrub at an in-window instant such as 2:37 PM leaves that exact instant selected and does not move it to noon. The visible focused-time cue and selected-time forecast context remain tied to the retained instant; the daily summary and its noon-positioned representative artwork remain semantically clear. A true out-of-catalog target still clamps to the nearest catalog boundary, communicated through the existing selected-time cue and context. Daily double-tap entry, hourly scrubbing, scale-only transitions, gesture ownership, responsiveness, and readability retain their existing behavior. Record actual affected-state screenshots and focused interaction observations.
**Evidence:** `.codex/test-artifacts/137-tl01f-daily-scrub-release/README.md`; `.codex/history/137-tl01f-daily-scrub-release.md`.
**Slice board(s):** Product-owner-approved behavior board package on 2026-11-14: `.codex/concepts/TL-01f-daily-scrub-release-behavior-board.md`, `.codex/concepts/TL-01f-daily-scrub-release-behavior-board.svg`, and `.codex/concepts/TL-01f-daily-scrub-release-behavior-board.png`. Approval covers exact selected-instant retention after daily release, the noon representative-artwork coordinate, and existing true catalog-boundary handling on active-catalog and fixture/debug surfaces. No additional constraints. UI artwork board is inapplicable per owner direction: behavior only, with no UI or artwork change. Cycle 137 records approval and package fingerprints.

## ATM — Living atmosphere engine

### ATM.0 — Capture installed pre-engine atmosphere baseline — DONE

**Objective/scope:** Establish the installed app baseline before renderer changes by consolidating the existing Pixel 3 XL visual, gesture, reduced-motion, RTL, and accessibility reviews.
**Depends on:** G.4.
**Exit:** Existing installed evidence covers daily/hourly navigation, main-view swipe and double-tap Now, bright/night and large-font landscape readability, reduced motion, RTL, TalkBack, responsiveness, gesture predictability, and forecast readability; documented limitations remain explicit.
**Evidence:** `.codex/history/005-main-display-navigation.md`; `.codex/history/012-gesture-acceptance-recheck.md`; `.codex/history/007-visual-baseline.md`; `.codex/test-artifacts/`; `.codex/history/014-landscape-high-low.md`; `.codex/history/015-responsive-readability-review.md`; `.codex/history/018-talkback-forecast-browser.md`; `.codex/history/019-talkback-scale-action.md`; `.codex/history/020-reduced-motion.md`; `.codex/test-artifacts/020-reduced-motion/`; `.codex/history/021-p2-acceptance-closure.md`; `.codex/test-artifacts/021-p2-acceptance-closure/`.

### ATM.1 — Pure typed scene projection and static fallback — DONE

**Objective/scope:** Add a pure typed mapper from existing `SkyFrame`, selected time and explicit effect/environment inputs to immutable scene state, with a coherent static fallback and an adapter seam.
**Depends on:** ATM.0.
**Exit:** Scene state derives only from typed inputs; absent values remain absent; rain probability cannot become rain intensity; `selectedHour`, forecast facts, accessibility text, and gesture ownership remain unchanged; the current renderer still provides the accepted baseline.
**Evidence:** `024-atm1-scene-projection`; `.codex/test-artifacts/024-atm1-scene-projection/README.md`; `.codex/history/024-atm1-scene-projection.md`; `.codex/history/plans/024-atm1-scene-projection.md`.

### ATM.2 — Sky, light and illustrative celestial layer — DONE

**Objective/scope:** Add time-aware sky palettes, diffuse light, and illustrative sun/moon artwork with a static/reduced-motion path.
**Depends on:** ATM.1.
**Exit:** Clear/cloudy/day/dusk/night transitions are continuous across fixture samples.
**Evidence:** `025-atm2-sky-light-celestial`; `.codex/test-artifacts/025-atm2-sky-light-celestial/README.md`; `.codex/history/025-atm2-sky-light-celestial.md`; `.codex/history/plans/025-atm2-sky-light-celestial.md`; `.codex/history/plans/025-atm2-sky-light-celestial-concept.png`.

### ATM.3a — Consolidate ATM.3 evidence and dependency-order corrective work — DONE

**Objective/scope:** Reuse completed ATM.3 installed evidence, capture the missing 7:30 PM fractional sample and one corrected 8 PM sample after discovering a cycle-030 artifact mismatch, then map source and acceptance dependencies.
**Depends on:** None. This bounded audit can proceed while ATM.3 is blocked.
**Exit:** Prior evidence is cited by exact path; the two targeted Pixel 3 XL captures disposition the missing fractional and 8 PM states with limitations; device settings are restored; and a source/acceptance dependency map recommends the first corrective slice.
**Evidence:** `031-atm3-blocker-confirmation`; `.codex/test-artifacts/031-atm3-blocker-confirmation/README.md`; `.codex/history/031-atm3-blocker-confirmation.md`; `.codex/history/plans/031-atm3-blocker-confirmation.md`.

### ATM.3 — Deterministic multi-depth cloud renderer — DONE

**Objective/scope:** Complete the deterministic far/mid cloud renderer driven by supported cloud-cover inputs and selected-time phase.
**Depends on:** ATM.2.
**Exit:** Cloud visuals respond smoothly and deterministically to supported cloud-cover and selected-time inputs without reseeding or popping at sample boundaries; phase changes are perceptible but restrained; the static path is legible.
**Evidence:** `026-atm3-cloud-renderer`; `031-atm3-blocker-confirmation`; `.codex/history/`; `.codex/test-artifacts/026-atm3-cloud-renderer/`; `.codex/test-artifacts/031-atm3-blocker-confirmation/`; `032-atm3-corrective-acceptance`; `.codex/test-artifacts/032-atm3-corrective-acceptance/README.md`; `.codex/history/032-atm3-corrective-acceptance.md`; `.codex/history/plans/032-atm3-corrective-acceptance.md`.

### ATM.3b — Deterministic hourly precipitation demo data — DONE

**Objective/scope:** Expand the deterministic DEMO DATA fixture and typed hourly forecast projection with precipitation inputs for visual design: stepped hourly chance values, explicit rain and snow identities, and explicit hourly precipitation totals where supplied.
**Depends on:** ATM.3.
**Exit:** Normal hourly fixture navigation exposes dry and multiple precipitation-chance levels, rain hours with differing explicit totals, a missing-total case, and an explicitly typed snow case.
**Evidence:** `034-atm3b-precipitation-demo-data`; `.codex/test-artifacts/034-atm3b-precipitation-demo-data/`; `.codex/history/034-atm3b-precipitation-demo-data.md`; `.codex/history/plans/034-atm3b-precipitation-demo-data.md`.

### ATM.4 — Bounded rain and snow depiction — DONE

**Objective/scope:** Add clearly visible precipitation artwork driven by typed hourly condition, chance, and optional amount.
**Depends on:** ATM.3 and ATM.3b.
**Exit:** Rain falls visibly across the atmospheric view; stepped chance states produce distinct, understandable moisture coverage; explicit hourly totals distinguish illustrative rain heaviness without implying measured intensity beyond the DEMO DATA fixture.
**Evidence:** `035-atm4-bounded-precipitation`; `.codex/test-artifacts/035-atm4-bounded-precipitation/README.md`; `.codex/history/035-atm4-bounded-precipitation.md`; `.codex/history/plans/035-atm4-bounded-precipitation.md`; `.codex/history/033-atm4-bounded-precipitation.md`; `.codex/test-artifacts/033-atm4-bounded-precipitation/README.md`.

### ATM.5 — Fog and wind effect primitives — DONE

**Objective/scope:** Add reusable haze/turbulence primitives only as clearly labeled preview effects until supported typed visibility and wind-direction inputs exist.
**Depends on:** ATM.3.
**Exit:** Missing inputs produce no claimed weather effect; preview states are clearly identified as illustrative; effects do not obscure forecast text or timeline and have static fallbacks.
**Concept artwork:** Owner approved 2026-10-25 at `.codex/concepts/ATM.5-fog-wind-preview.png`. The approved direction has a richer background and midground, no data box around forecast facts, clouds within scene bounds, and an increasingly perceptible haze effect as the distant ridge softens and loses contrast. Scrubbing should transition deterministically and smoothly with selected time; do not use wall-clock intensity changes or imply wind direction. Rain/snow intensity panels are reference material only and do not expand ATM.5 scope.
**Evidence:** `036-atm5-fog-wind-primitives`; `.codex/test-artifacts/036-atm5-fog-wind-primitives/`; `.codex/history/036-atm5-fog-wind-primitives.md`; `.codex/history/plans/036-atm5-fog-wind-primitives.md`; `037-atm5-selected-time-profile`; `.codex/test-artifacts/037-atm5-selected-time-profile/README.md`; `.codex/history/037-atm5-selected-time-profile.md`; `.codex/history/plans/037-atm5-selected-time-profile.md`.

### ATM.6 — Restrained storm and night refinements — DONE

**Objective/scope:** Add muted storm and night artwork using supported condition/time cues, adapted to the existing abstract landscape geometry.
**Depends on:** ATM.5.
**Exit:** Storm/night cues produce the intended restrained scene states, remain understandable in static/reduced-motion presentation, and introduce no strobing or text occlusion.
**Concept artwork:** Owner approved 2026-10-25 at `.codex/concepts/ATM.6-storm-night.png`. The approved board shows clear night, cloudy night, and storm night with restrained blue-gray cloud scenes and protected forecast-text/timeline areas; no celestial objects, lightning, alerts, rain/snow effects, or astronomical-accuracy claims. On 2026-10-25 the owner resolved the depicted mountain/forest terrain mismatch by retaining the installed abstract landscape and adapting storm/night styling to it.
**Evidence:** `038-atm6-storm-night-refinements`; `.codex/test-artifacts/038-atm6-storm-night-refinements/README.md`; `.codex/history/038-atm6-storm-night-refinements.md`; `.codex/history/plans/038-atm6-storm-night-refinements.md`.

## DFM — Debug forecast matrix

This workstream establishes an explicit, debug-only set of typed forecast scenarios before adding more weather-scene behavior. It does not change the normal `SampleForecast`, claim provider data, or represent official alerts. Generic precipitation probability remains distinct from thunderstorm probability. Matrix coverage is representative and transition-oriented, not the full Cartesian product of every field.

### DFM.1 — Define and approve the debug forecast matrix — DONE

**Objective/scope:** Document the matrix scenario inventory and typed field contract.
**Depends on:** ATM.6.
**Exit:** An owner-reviewed matrix specification lists every scenario and variant, defines all typed fields and missingness, distinguishes illustrative warning state from official alerts, and states the expected time/condition transitions.
**Design artifact:** `.codex/concepts/DFM.1-debug-forecast-matrix.md` — an annotated coverage table and transition map; owner approval is required before DFM.2.
**Evidence:** `.codex/concepts/DFM.1-debug-forecast-matrix.md`; `039-dfm1-debug-forecast-matrix`; `.codex/test-artifacts/039-dfm1-debug-forecast-matrix/README.md`; `.codex/history/039-dfm1-debug-forecast-matrix.md`; `.codex/history/plans/039-dfm1-debug-forecast-matrix.md`.

### DFM.2 — Implement the approved debug forecast catalog — DONE

**Objective/scope:** Implement the approved matrix as deterministic, immutable typed debug forecast scenarios.
**Depends on:** DFM.1.
**Exit:** Focused data/projection checks demonstrate every approved matrix row is addressable and stable, every field retains its specified type/missingness, and normal fixture output is unchanged.
**Concept artifact:** The owner-approved DFM.1 matrix is the implementation contract; no additional scene artwork is in scope.
**Evidence:** `040-dfm2-debug-forecast-catalog`; `.codex/test-artifacts/040-dfm2-debug-forecast-catalog/README.md`; `forecast-catalog-inventory.md`; `.codex/history/040-dfm2-debug-forecast-catalog.md`; `.codex/history/plans/040-dfm2-debug-forecast-catalog.md`.

### DFM.3 — Build debug forecast scenario sets for timeline review — DONE

**Objective/scope:** Add a debug-only way to load complete synthetic forecast profiles from the debug catalog for visual review of timeline scrubbing and atmospheric transitions.
**Depends on:** DFM.2.
**Exit:** Each forecast profile is selectable in a debuggable build and can be scrubbed across its exact loaded bounds on the installed reference device.
**Concept artwork:** Owner approved 2026-10-26 at `.codex/concepts/DFM.3-debug-forecast-matrix-browser.png`. The Pixel 3 XL-based storyboard shows the same full-screen atmosphere and bottom tape across a clear → partly-cloudy → storm scrub sequence, plus separate rain and extended cold/cloud/wind/snow fixtures. No forecast cards or on-screen debug control are proposed.
**Evidence:** `.codex/test-artifacts/041-dfm3-debug-forecast-matrix-browser/README.md`; `.codex/test-artifacts/041-dfm3-debug-forecast-matrix-browser/release-isolation.txt`; `.codex/history/041-dfm3-debug-forecast-matrix-browser.md`; `.codex/history/plans/041-dfm3-debug-forecast-matrix-browser.md`.

### DFM.4 — Concealed on-device debug workbench (split workstream)

**Objective/scope:** Add a full-screen, debug-build-only workbench entered by submitting `#DEBUG` in the existing location search. Debug mode is off by default; release builds do not dispatch developer commands or expose developer controls. While the debug session is active, `#PICKER` opens the existing forecast picker. Provide on-screen diagnostics and a local catalog for composing, saving, and previewing synthetic weather-event timelines on device, using only the typed forecast fields and scenario semantics already supported by DFM.1–DFM.3. Developer-only overlays and raw diagnostics stay out of the default forecast screen; the forecast's essential source/freshness, stale, offline, and error information remains accessible and truthful. Commands remain absent from user-facing manuals. No live network, location selection, provider/cache mutation, official alerts, new weather semantics, or background simulation is in scope.
**Depends on:** DFM.3 and SG.2.
**Exit:** In a release build, `#DEBUG` and `#PICKER` have no developer effect and the main screen exposes no developer diagnostics or scenario controls. In a debuggable build, a default-off session opens the workbench through location search, dispatches `#PICKER` only after debug activation, and returns cleanly to the forecast when the session ends. The workbench can reveal on-screen diagnostics without presenting them as forecast facts, compose and save a local event timeline from supported typed inputs, restore it, and explicitly preview it through the existing selected-time presentation path with synthetic provenance. Missing values remain distinct from zero, probability remains distinct from amount, and unsupported weather remains absent. Installed reference-viewport screens, directly affected command/picker/workbench/preview interactions, and control semantics are reviewed; reduced-motion behavior is checked only where changed UI motion applies. Evidence includes release and debug screenshots and records the manual check that the commands are undocumented in user-facing manuals.
**Slice board(s) — Behavior and UI artwork, OWNER APPROVED:** Product owner approved `.codex/concepts/DFM.4-debug-workbench.png` (editable `.svg`) on 2026-10-31 as the command/session baseline. The revised board set was owner-approved on 2026-11-01: behavior/lifecycle `.codex/concepts/DFM.4-debug-session-flow-board.md`; normal/debug-overlay UI `.codex/concepts/DFM.4-normal-debug-overlay-board.png` (editable `.svg`); catalog-picker UI `.codex/concepts/DFM.4-catalog-picker-board.png` (editable `.svg`). Approval constraints: normal mode contains the date, selected time, temperature, current event, high/low, precipitation chance, and wind meter; the sun is illustrative scene art, not an additional weather fact. The location search remains the app input and debug entry. `#DEBUG` activates a debug-only session; overlay remains independently off by default; saved presets configure only displayed diagnostics; `#PICKER` dispatches only in an active debug session. SIMULATED catalogs are editable; REPLAY catalogs are immutable saved snapshots; preview is explicit and clearly synthetic. Missing values, probability, amount, and unsupported conditions retain current semantics. Provider/cache/location state is never mutated. Essential source/freshness/stale/offline/error information remains truthful and reachable outside the normal main readout. Commands are not described in user-facing manuals. No clean-screen change removes the atmosphere, weather art, timeline, or navigation.
**Evidence:** DFM.4.6 cycle 090 integration and release acceptance: `.codex/test-artifacts/090-dfm46-workbench-integration-release-acceptance/README.md`; closeout `.codex/history/090-dfm46-workbench-integration-release-acceptance.md`; archived plan `.codex/history/plans/090-dfm46-workbench-integration-release-acceptance.md`.

**Split transition — 2026-11-01:** The owner directed DFM.4 to be divided into narrow sequential slices. Cycles DFM.4.1–DFM.4.6 record the completed outcomes and evidence below.

### DFM.4.1 — Coordinator lifecycle and checkpoint — DONE

**Objective/scope:** Implement and independently verify the coordinator-owned startup readiness, debug request completion, opaque in-memory checkpoint and no-I/O restore, plus the existing debug cold-launch handshake.
**Depends on:** DFM.3 and SG.2.
**Exit:** Coordinator readiness, activation completion, atomic no-I/O checkpoint restoration and alternate-launch lifecycle satisfy the original contract, including focused race/cancellation proof; ordinary activation remains compatible.
**Slice board(s):** Parent DFM.4 session board is approved for the product-level outcome. Objective-specific `.codex/concepts/DFM.4.1-coordinator-lifecycle-board.md` was owner-approved as written on 2026-11-01; its lifecycle, cancellation, restoration and scope constraints govern this slice. No UI artwork applies to this nonvisual slice.
**Evidence:** `.codex/history/085-dfm41-coordinator-lifecycle.md`; `.codex/history/plans/085-dfm41-coordinator-lifecycle.md`; `.codex/test-artifacts/085-dfm41-coordinator-lifecycle/README.md`.

### DFM.4.2 — Debug command session and ordinary-action boundary — DONE

**Objective/scope:** Implement debug-only command dispatch, the default-off session and menu, and safe exit before ordinary location selection or refresh/retry.
**Depends on:** DFM.4.1.
**Exit:** Debug-only command/session gate and restore-before-ordinary-action ordering work with focused tests and installed interaction evidence; release has no command handler.
**Slice board(s):** The owner-approved DFM.4 session flow and normal/debug artwork above cover this slice's command, menu, exit, and restore-before-ordinary-action states; the approved workbench baseline supplies command/session context. Cycle 086 records their constraints and scope; overlay and new library states remain later work.
**Evidence:** `.codex/history/086-dfm42-debug-command-session.md`; `.codex/history/plans/086-dfm42-debug-command-session.md`; `.codex/test-artifacts/086-dfm42-debug-command-session/`.

### DFM.4.3 — Clean forecast view and diagnostic overlays — DONE

**Objective/scope:** Apply the approved clean default forecast composition and add optional debug-only diagnostics and local display presets.
**Depends on:** DFM.4.2.
**Exit:** Approved clean main view and independently default-off overlay/presets preserve forecast facts, truthful details and timeline behavior, established by scoped tests and installed captures.
**Slice board(s) — Behavior and UI artwork, OWNER APPROVED:** The product owner approved behavior `.codex/concepts/DFM.4.3-clean-view-behavior-board.md` with visual flow `.svg`, and UI artwork `.codex/concepts/DFM.4.3-clean-view-overlay-artwork-board.png` with editable `.svg` and companion notes `.md`, on 2026-11-01 as shown; no additional constraints were stated. These objective-specific boards use the owner-approved DFM.4 session-flow, normal/debug-overlay, and catalog-picker boards above as references. Approval covers retaining the approved summary and location/refresh/tape actions; independent default-off overlay visibility; presets that change only local display groups; labeled diagnostics that do not obscure forecast facts; source/freshness/error detail reachable through the existing forecast browser; and unchanged installed scene art. These boards define DFM.4.3 scope and acceptance, but do not replace implementation verification or installed evidence. The board gate was satisfied for cycle 087, now closed.
**Pre-slice evidence:** `.codex/test-artifacts/087-dfm43-clean-view-diagnostic-overlays/pre-slice-main.png`; `README.md`.
**Evidence:** `.codex/test-artifacts/087-dfm43-clean-view-diagnostic-overlays/README.md`; `.codex/history/087-dfm43-clean-view-diagnostic-overlays.md`; `.codex/history/plans/087-dfm43-clean-view-diagnostic-overlays.md`.

### DFM.4.4 — Local synthetic catalog storage and replay snapshots — DONE

**Objective/scope:** Build the debug-local catalog authoring and persistence foundation independently of editor UI.
**Depends on:** DFM.4.1.
**Exit:** Debug-local editable simulations and immutable replay snapshots round-trip with full canonical horizon, truthful typed support and safe validated preview boundary; focused lifecycle and failure tests pass.
**Slice board(s) — Behavior, OWNER APPROVED:** `.codex/concepts/DFM.4.4-local-catalog-storage-board.md` and visual flow `.codex/concepts/DFM.4.4-local-catalog-storage-board.svg` (PNG preview alongside), approved as written on 2026-11-02. UI artwork is not applicable because this is a nonvisual storage/activation foundation independent of editor UI; DFM.4.5 owns the library/editor presentation and installed UI acceptance. Approval covers canonical SIMULATED materialization, editable SIMULATED round-trip, immutable REPLAY snapshots, explicit-preview revalidation, fail-closed behavior, and LIVE/provider/cache/location isolation. Parent DFM.4 boards remain reference inputs.
**Evidence:** `.codex/history/088-dfm44-local-catalog-storage.md`; `.codex/test-artifacts/088-dfm44-local-catalog-storage/README.md`; `.codex/history/plans/088-dfm44-local-catalog-storage.md`.

### DFM.4.5 — Catalog library and period-first editor — DONE

**Objective/scope:** Extend the debug-local authoring metadata/materializer to support event-specific local-time ranges, then implement the debug-only catalog library, period-first event editor, and explicit synthetic preview.
**Depends on:** DFM.4.2 and DFM.4.4.
**Exit:** Saved SIMULATED catalogs support multiple non-overlapping half-open event ranges within a fixed authored envelope and materialize them faithfully over the full canonical horizon.
**Slice board(s) — behavior and UI artwork:** The product owner approved `.codex/concepts/DFM.4.5-catalog-library-behavior-board.md` with flow `.svg` and PNG preview, UI artwork `.codex/concepts/DFM.4.5-catalog-library-editor-artwork-board.svg` with PNG preview, and authored-range behavior contract `.codex/concepts/DFM.4.5-authored-event-ranges-contract.md` with visual board `.svg` and PNG preview, as shown on 2026-11-02 with no additional constraints. The authored-range board covers half-open event ranges, uncovered baseline periods, overlap rejection, DST, sidecar compatibility, and unchanged schema; the other boards govern `#PICKER` gating, library/editor/SIMULATED/REPLAY transitions, save/cancel without activation, explicit saved-record preview/revalidation, fail-closed preservation, synthetic provenance, and restoration/isolation boundaries. Installed evidence remains required.
**Evidence:** `.codex/history/089-dfm45-catalog-library-editor.md`; `.codex/test-artifacts/089-dfm45-catalog-library-editor/README.md`; `.codex/history/plans/089-dfm45-catalog-library-editor.md`.

### DFM.4.6 — Workbench integration and release acceptance — DONE

**Objective/scope:** Verify the combined original DFM.4 outcome on the installed reference device and release variant.
**Depends on:** DFM.4.2, DFM.4.3 and DFM.4.5.
**Exit:** Final integrated debug and release checks, screenshots, exact restore/no-mutation proof, manual documentation check and original DFM.4 acceptance obligations are recorded and pass.
**Slice board(s) — OWNER APPROVED 2026-11-02:** Objective-specific behavior board `.codex/concepts/DFM.4.6-integrated-workbench-behavior-board.md` and UI artwork board `.codex/concepts/DFM.4.6-integrated-workbench-ui-artwork-board.svg` (PNG preview alongside). Approval covers the integrated debug journey, exact no-I/O restoration, ordinary-action ordering, release command boundary, and final installed states. Constraint: DFM.4.6 is integration acceptance only. Cycle 090 records the boards' relationship to scope and acceptance.
**Evidence:** `.codex/history/090-dfm46-workbench-integration-release-acceptance.md`; `.codex/test-artifacts/090-dfm46-workbench-integration-release-acceptance/README.md`; `.codex/history/plans/090-dfm46-workbench-integration-release-acceptance.md`.

## WA — Weather Assets

The WA workstream implements the full 48-symbol weather-event artwork catalog from the owner-approved concept board, in six slices matching its six rows. Symbols use stable semantic IDs and caller-provided size; shared drawings are allowed when they preserve the row's event distinctions. Each slice may add the event representation and mappings needed for its row without claiming unsupported provider facts or official alerts.

### WA.1 — Implement sky symbols — DONE

**Objective/scope:** Implement the first concept-board row: Sunny, Clear night, Mostly sunny, Mostly clear night, Partly sunny/cloudy, Partly cloudy night, Mostly cloudy, and Cloudy/overcast.
**Depends on:** None.
**Exit:** All eight sky entries resolve to scalable, documented artwork through the reusable size-aware API.
**Slice board(s):** Shared behavior/mapping board `.codex/concepts/WA.1-weather-symbol-library-behavior-board.md` and UI artwork board `Oxygen_forecast_weather_symbol_board.png`, both approved by the product owner on 2026-11-03. The behavior board governs the full 48-ID mapping contract; this slice implements only the Sky row.
**Evidence:** `.codex/history/plans/094-weather-symbol-library.md`; `.codex/test-artifacts/094-weather-symbol-library/`; `.codex/history/094-weather-symbol-library.md`.

### WA.2 — Implement rain and ice symbols — DONE

**Objective/scope:** Implement the second concept-board row: Drizzle, Rain, Heavy rain, Rain showers, Freezing drizzle, Freezing rain, Ice pellets/sleet, and Hail.
**Depends on:** WA.1.
**Exit:** All eight entries resolve to scalable, documented artwork through the shared API; rain/freezing distinctions and pellet/hail shapes remain identifiable at intended sizes, with labels retaining precise meaning; scoped installed evidence covers this row and directly affected use.
**Slice board(s):** Shared behavior/mapping board `.codex/concepts/WA.1-weather-symbol-library-behavior-board.md` and artwork board `Oxygen_forecast_weather_symbol_board.png`, both approved 2026-11-03. The behavior board governs the full 48-ID mapping contract; this slice implements only the Rain + Ice row.
**Evidence:** `.codex/history/095-wa2-rain-ice-symbols.md`; `.codex/test-artifacts/095-wa2-rain-ice-symbols/README.md`; `.codex/history/plans/095-wa2-rain-ice-symbols.md`.

### WA.3 — Implement snow and mixed-precipitation symbols — DONE

**Objective/scope:** Implement the third concept-board row: Flurries/snow grains, Snow, Heavy snow, Snow showers, Rain and snow/sleet, Wintry mix, Graupel, and Ice crystals. Preserve supplied component names where available; do not equate graupel, ice pellets, and ice crystals.
**Depends on:** WA.2.
**Exit:** All eight entries resolve to scalable, documented artwork through the shared API; frozen/mixed distinctions remain identifiable at intended sizes, with labels retaining precise meaning; scoped installed evidence covers this row and directly affected use.
**Slice board(s):** Shared behavior/mapping board `.codex/concepts/WA.1-weather-symbol-library-behavior-board.md` and artwork board `Oxygen_forecast_weather_symbol_board.png`, both approved 2026-11-03. The behavior board governs the full 48-ID mapping contract; this slice implements only the Snow + Mixed Precipitation row.
**Evidence:** Cycle 096 complete: `.codex/history/096-wa3-snow-mixed-symbols.md`; installed captures and scoped results `.codex/test-artifacts/096-wa3-snow-mixed-symbols/README.md`; archived plan `.codex/history/plans/096-wa3-snow-mixed-symbols.md`. Automated tests were not authorized or run; the existing exact-16-ID test assertion needs revision before the next authorized focused run.

### WA.4 — Implement visibility and wind symbols — DONE

**Objective/scope:** Implement the fourth concept-board row: Mist, Fog, Freezing fog, Haze/smoke, Dust/sand/ash, Windy/gusty, Blowing snow, and Blizzard.
**Depends on:** WA.3.
**Exit:** All eight entries resolve to scalable, documented artwork through the shared API; cause and event distinctions remain identifiable at intended sizes, with labels retaining precise meaning; scoped installed evidence covers this row and directly affected use.
**Slice board(s):** Shared behavior/mapping board `.codex/concepts/WA.1-weather-symbol-library-behavior-board.md` and artwork board `Oxygen_forecast_weather_symbol_board.png`, both approved 2026-11-03. The behavior board governs the full 48-ID mapping contract; this slice implements only the Visibility + Wind row.
**Evidence:** `.codex/history/plans/097-wa4-visibility-wind-symbols.md`; `.codex/test-artifacts/097-wa4-visibility-wind-symbols/`; `.codex/history/097-wa4-visibility-wind-symbols.md`.

### WA.5 — Implement storm and fallback symbols — DONE

**Objective/scope:** Implement the fifth concept-board row: Thunderstorm, Thunderstorm with rain, Thunderstorm with hail, Thunderstorm with snow, Squall, Tropical cyclone, Tornado/funnel, and Condition unavailable.
**Depends on:** WA.4.
**Exit:** All eight entries resolve to scalable, documented artwork through the shared API.
**Slice board(s):** Shared behavior/mapping board `.codex/concepts/WA.1-weather-symbol-library-behavior-board.md` and artwork board `Oxygen_forecast_weather_symbol_board.png`, both approved 2026-11-03. The behavior board governs the full 48-ID mapping contract; this slice implements only the Storms + Fallback row.
**Evidence:** `.codex/history/plans/098-wa5-storm-fallback-symbols.md`; `.codex/test-artifacts/098-wa5-storm-fallback-symbols/README.md`; `.codex/history/098-wa5-storm-fallback-symbols.md`.

### WA.6 — Implement additional-event symbols — DONE

**Objective/scope:** Implement the sixth concept-board row: Dry thunderstorm, Tropical storm, Waterspout, Frost, Extreme heat, Extreme cold, Dust/sandstorm, and Volcanic ash.
**Depends on:** WA.5.
**Exit:** All eight entries resolve to scalable, documented artwork through the shared API; event distinctions remain identifiable at intended sizes, with labels retaining precise meaning; scoped installed evidence covers this row and directly affected use.
**Slice board(s):** Shared behavior/mapping board `.codex/concepts/WA.1-weather-symbol-library-behavior-board.md` and artwork board `Oxygen_forecast_weather_symbol_board.png`, both approved 2026-11-03. The behavior board governs the full 48-ID mapping contract; this slice implements only the Additional Events row.
**Evidence:** `.codex/history/099-wa6-additional-event-symbols.md`; `.codex/test-artifacts/099-wa6-additional-event-symbols/README.md`; `.codex/history/plans/099-wa6-additional-event-symbols.md`.

## SG — Scene Generation

The SG workstream follows the owner-directed pivot recorded above and is grounded in `docs/OXYGEN_SCENE_GENERATION_SPECIFICATION.md`. It consumes typed forecast events and emits semantic asset/layer/timeline tracks; themes supply backgrounds, placement, paths, ordering, and visual variants. It does not assume a landscape, sky, horizon, or planetary setting. For SG, a slice board package means a flow/logic board plus a UI artwork board for visual slices; one combined board is acceptable when both parts are clear. Existing-product RTL and TalkBack acceptance is the inherited baseline. Review font scale in SG UI work when applicable.

### SG.0 — Review and mature the Scene Generation proposal — DONE

**Objective/scope:** Execute `.codex/history/prompts/scene-generation-roadmap-kickoff.md` as a documentation-only review of OXY-SG-001 and the proposed scene-generation sequence. Refine scene-track/theme contracts, transition and data-truth rules, boundaries, slice exits, dependencies, slice-board briefs, and open decisions. Do not change application code or claim concept approval.
**Depends on:** G.5.
**Exit:** The specification and roadmap are internally consistent and grounded in current source; the reviewed scene-generation entries are bounded, ordered, and have valid dependencies and observable exits; material decisions are recorded; slice-board briefs identify the affected visual states and invariants; the spec remains a draft unless the owner explicitly adopts it. Evidence includes the review findings and final documentation diff.
**Slice board(s) — Flow/logic:** Product-owner approved the complete proposal-review behavior board at `.codex/concepts/SG.0-proposal-review-behavior-board.md` on 2026-10-30 after reviewing its visual sheet at `.codex/concepts/SG.0-proposal-review-behavior-board.png`. It covers the behavior/type/ownership review direction and leaves exact transitions, unavailable artwork, and missing-theme-asset fallback to later bounded slices. The kickoff prompt is an execution brief, not the required board.
**Evidence:** Cycle 075 review findings and documentation diff: `.codex/test-artifacts/075-sg0-proposal-review/`; closed outcome: `.codex/history/075-sg0-proposal-review.md`; archived plan: `.codex/history/plans/075-sg0-proposal-review.md`. The SG specification remains a draft.

### SG.1 — Generate deterministic semantic scene tracks — DONE

**Objective/scope:** Define and implement the pure scene-plan contract from canonical typed forecast events, location timezone, and selected-time window. Tracks identify an asset or asset family, semantic `layer_name`, absolute timeline, and bounded transition policy; they contain no theme-specific coordinates or layout. Include day/night transition tracks as explicit light-phase variants without astronomical claims.
**Depends on:** SG.0, DFM.1, DFM.2, and DFM.3.
**Exit:** Repeated generation from the same catalog revision, timezone, window, and generator version yields the same ordered theme-independent tracks; point and interval support retain their granularity; dry, precipitation, missing, and probability-only inputs remain distinct; a documented bounded representative-display, expected-gap, and disclosure rule handles adjacent point samples without reporting an exact event minute; day/night tracks do not alter weather support; a focused six-hour scenario can be inspected as a scene plan without rendering.
**Slice board(s) — Flow/logic:** Product-owner approved `.codex/concepts/SG.1-scene-track-contract.png` on 2026-10-31, with no additional constraints stated; editable source is `.codex/concepts/SG.1-scene-track-contract.svg`. The board governs adjacent supported samples, an expected missing sample, point versus interval support, source valid times, the nearest expected-time display-cell rule, and independent light tracks. It is a behavior contract, not UI artwork or installed evidence. Candidate forecast IDs in `docs/WEATHER_ASSETS_SPEC.md` inform semantic mapping only where canonical typed inputs support them; approval does not extend to artwork or full inventory coverage.
**Evidence:** Cycle 076 trace and command record: `.codex/test-artifacts/076-sg1-semantic-scene-tracks/`; closed outcome: `.codex/history/076-sg1-semantic-scene-tracks.md`; archived plan: `.codex/history/plans/076-sg1-semantic-scene-tracks.md`. No UI or installed acceptance was claimed.

### SG.2 — Refactor the first-city atmosphere composition — DONE

**Objective/scope:** Rework the first-city composition and its existing sky, time-cue, cloud, and rain primitives to achieve the owner's atmosphere-first target after the cycle 078 installed result was rejected. Keep the city present and detailed, reduce sky dominance, add broad selected-time sunlight that moves and diffuses through the atmosphere, scale the sun/moon cues through their cycles, remove the instructional-looking visible path, and compose clouds and rain into coherent weather fields: layered irregular soft-edged cloud masses and fine short rain curtains, not randomly scattered icons. Include the owner-approved timeline layout adjustment: about 120 dp in two bands, date context above the scrub rail/playhead with selected time attached to the playhead, and move the readout/lower facts upward about 20 dp. Preserve selected-instant authority, existing daily/hourly scale semantics and gestures, and forecast fields. Stylized forms are sufficient; photorealism is not required. Do not add forecast inputs, providers, location logic, or another theme.
**Depends on:** SG.1.
**Visual conditions:** The approved refactor board defines Pixel 3 XL portrait and 360×640 dp compact targets. Installed review covers morning, noon, dusk, night, cloudy, rain, and unavailable-weather states; default and 1.3 app font scale; and records RTL/reduced-motion applicability and affected-state checks. Confirm city prominence, sky share, time-cue scale, cloud/rain character, text/tape readability, timeline responsiveness, and gesture ownership.
**Exit:** Cycle 079 installed the approved city composition, selected-time atmospheric light and cue, the two-band timeline, and stylized cloud treatment at portrait/compact sizes with selected-time and gesture behavior retained. On 2026-10-31 the owner accepted the cloud treatment as “pretty good” and directed that the remaining weather-state coverage be handled in coming slices. This closes SG.2 with current cloud treatment accepted; cycle 079 did not capture valid rain or unavailable-weather states, and does not claim those states passed. SG.3 covers light/clear/cloudy/unavailable states; SG.4 covers precipitation states; later SG slices cover remaining approved event families.
**Slice board(s):** Existing cycle-078 boards were approved for the prior visual target and are insufficient for this refactor. Product-owner approved the combined behavior/UI artwork board `.codex/concepts/SG.2-atmosphere-recomposition-v1.png` (editable `.svg`) on 2026-10-31; generated direction study `.codex/concepts/SG.2-atmosphere-recomposition-study-v1.png` is explanatory reference, not a production asset. Approval constraints: prominent near/middle-ground city, about 35–40% sky, softened dusk, sun/moon cues scaling over their illustrative sky cycles, no visible path, broad moving sunlight that supported clouds can diffuse, organic layered cloud fields, and coherent rain curtains rather than scattered icons. The owner also approved `.codex/concepts/SG.2-timeline-footprint-proposal-v2.png` (editable `.svg`) on 2026-10-31 after reviewing it on the persistent X window and approved the revised board again on 2026-10-31. It uses the actual installed Pixel screen and specifies an about-120-dp two-band layout: date context row with the focused weekday 20 dp, bold, uppercase and other weekdays 12 dp, regular, uppercase; then scrub rail/playhead with selected-time label, plus about 20 dp upward movement of the forecast readout and lower facts. Preserve all existing time selection, gesture, and forecast semantics. Stylized forms are sufficient; photorealism is not required. These boards govern the cycle's scope and visual acceptance; selected-time/forecast semantics and unsupported-weather absence remain unchanged. The owner separately approved the moving/diffused lighting direction on 2026-10-31.
**Evidence:** Cycle 079: `.codex/test-artifacts/079-sg2-atmosphere-recomposition/README.md`; owner-accepted closeout: `.codex/history/079-sg2-atmosphere-recomposition.md`; archived plan and owner closeout addendum: `.codex/history/plans/079-sg2-atmosphere-recomposition.md`. Rain and unavailable-weather outcomes are recorded with SG.4 evidence.

### SG.3 — Render clear, cloudy, and light-phase scenes — DONE

**Objective/scope:** Render the first theme's clear, partly cloudy, and cloudy tracks, including continuous day/dawn/dusk/night asset transitions while the forecast timeline is scrubbed. Add provider-backed daily sunrise and sunset to the Open-Meteo request, canonical daily summary, recorded catalog, and shared selected-time scene reading so sun cues cross the horizon at the location/date-specific event in every weather scene. Supported cloud fields move visibly but with restraint as selected forecast time advances; placement is deterministic from selected time, smooth between samples, and does not imply wind direction or use wall-clock drift. Use existing approved debug scenarios; do not add other forecast facts or redesign timeline gestures.
**Depends on:** SG.1 and SG.2.
**Visual conditions:** Installed Pixel 3 XL portrait states cover fresh-provider sunrise/day/sunset/night and selected-time travel. By owner direction, cycle 080 limited verification to slice-local checks and did not run RTL, TalkBack, compact/large-font, reduced-motion setting sweeps, or broader system-wide testing; those checks are not claimed as passes.
**Exit:** Focused installed states show approved sky-condition distinctions, date-specific solar event crossings, light transitions, and perceptible cloud travel across selected instants. Sunrise and sunset remain attached to their provider local dates, are preserved by replay, and reach every weather scene through the shared scene reading; missing events add no solar claim. Cloud placement is deterministic for a selected instant and smooth between samples, while missing cloud data adds no cloud claim. Transitions do not steal input or delay scrubbing; selected time, forecast facts, and readable UI remain authoritative; static presentation preserves the same scene meaning.
**Slice board(s):** Product-owner approved the combined flow/logic and UI artwork board `.codex/concepts/SG.3-sunrise-sunset-provider-mapping-v2.png` (editable `.svg`) on 2026-10-31. The owner directed SG.3 to remain event-only: provider sunrise/sunset set the only horizon crossings; the between-event path is illustrative and makes no solar azimuth/elevation claim. The board shows four selected instants around Chicago sunrise and sunset, the Open-Meteo daily Unix-seconds to canonical `Instant` to selected-date scene-reading path, shared timing across clear/cloud/rain/storm scenes, replay preservation, DST/local-date handling, unavailable-event behavior, and cloud/city depth. Product-owner also approved `.codex/concepts/SG.3-clear-cloud-light-transitions-v2.png` (editable `.svg`) on 2026-10-31. It governs 06:00/12:00/18:00 selected-time cloud poses, one incoming coherent bank for rain, opposing converging banks for storms, missing-cloud behavior, reduced motion, and skyline/foreground depth. Cloud direction is illustrative, not measured wind or speed. Boards guide scope; installed screenshots remain required acceptance evidence.
**Evidence:** Cycle 080: `.codex/test-artifacts/080-sg3-sunrise-sunset-scenes/README.md`; closed outcome: `.codex/history/080-sg3-sunrise-sunset-scenes.md`; archived plan: `.codex/history/plans/080-sg3-sunrise-sunset-scenes.md`. Broader RTL, TalkBack, compact/large-font, and system-wide checks remain unclaimed under the owner's explicit testing constraint.

### SG.4 — Add precipitation event tracks and overlays — DONE

**Objective/scope:** Map supported rain and snow evidence, probability, explicit amounts, and missing values to coherent first-theme scenes with day/night variants. Apply the bounded `sg4-interior-carry-v1` display contract in `docs/OXYGEN_SCENE_GENERATION_SPECIFICATION.md`: an absent expected interior hour bracketed by supported condition records on the same local date may show the preceding condition and scene with its original source time disclosed; its hourly source fact remains unavailable. Leading/trailing gaps and empty or unsupported supplied conditions make no hourly condition claim. A selected rain state must read visually as rain across the whole scene, with cloud-led sky and obscured or strongly subdued direct sun, while preserving supplied cloud-cover facts, provider solar-event timing, source support, and separate chance/amount meanings. Demonstrate a near-term scrub through supported dry, rain, carried-gap, and clearing displays without implying that point samples establish exact event intervals. The general scene-schema repair belongs to SG.9.
**Depends on:** SG.1, SG.2, and SG.3.
**Visual conditions:** Focused installed Pixel 3 XL portrait states cover dry, rain, snow, eligible carried-gap, leading/trailing unavailable, probability-only, explicit-amount, day, and night cases. Check only the changed scenes, selected-time behavior, readability, responsiveness, and gesture ownership. RTL, TalkBack, and broad system/environment matrices are outside this design slice and belong to dedicated `TEST` slices.
**Exit:** A focused six-hour installed scenario shows the selected supported categorical value mapped to its scene, and precipitation changes within source-supported point display cells or explicit interval bounds. A supplied `CLEAR`, `PARTLY_CLOUDY`, or `CLOUDY` category maps to dry. An eligible absent expected interior hour displays the preceding supplied condition and scene with its original source time and selected-hour unavailability disclosed; the next supplied cell takes over under the SG.1 midpoint rule. Leading/trailing gaps and empty or unsupported supplied conditions make no hourly condition claim. The installed day-rain scene shows a cloud-led sky, no bright exposed sun, and clearly visible scene-wide rain behind clouds and readable forecast text; selected rain, chance, cloud cover when supplied, amount/rate when supplied, and selected/fact times are recorded with the capture. Night snow, probability-only, and explicit-amount states remain distinguishable; no chosen visual transition minute is reported as a source event time. Solar-event timing, selected-time behavior, responsiveness, gesture ownership, and readable forecast values remain intact.
**Slice board(s):** Product-owner approved the historical behavior board `.codex/concepts/SG.4-precipitation-event-tracks.png` and historical UI artwork `.codex/concepts/SG.4-precipitation-visual-states-v1.png` on 2026-11-01. They are superseded for missing-hour display and rain-sky appearance. On 2026-11-01, after reviewing the visuals on `DISPLAY=:0`, the product owner approved the revised package without stated exceptions: behavior board `.codex/concepts/SG.4-precipitation-event-tracks-v5.png`, UI artwork board `.codex/concepts/SG.4-precipitation-visual-states-v8.png` (both with editable `.svg` sources), and objective-specific boundary and affected-state annotations `.codex/concepts/SG.4-revised-boards-review-notes.md`. The note covers eligibility, midpoint takeover, local-date and interval boundaries, leading/trailing gaps, and artwork conditions shown only by example in the PNGs. This package governs the SG.4 mapping, artwork, and exit above; installed evidence remains required. The approved intensity matrix `.codex/concepts/SG.4-precipitation-intensity-matrix-v3.png` defines visual variants without authorizing source-intensity selection. The approved device-anchored reference `.codex/concepts/SG.4-device-screen-reference.png` remains an unchanged installed-screen reference, not SG.4 acceptance evidence. Select only supported input families from the proposed weather-assets inventory.
**Evidence:** Cycle history: `.codex/history/081-sg4-precipitation-event-tracks.md`; installed evidence and limitations: `.codex/test-artifacts/081-sg4-precipitation-event-tracks/README.md`; archived cycle plan: `.codex/history/plans/081-sg4-precipitation-event-tracks.md`.

### SG.4a — Constrain clouds to the upper screen region — DONE

**Objective/scope:** Keep every visible cloud pixel within the top 33% of the atmospheric scene viewport in all existing renderer routes and supported cloud states. Measure the region from the top edge of the scene canvas; include antialiased edges, shadows, blur, movement, and transitions. Preserve cloud-cover mapping, supported weather facts, precipitation meaning, city composition, and selected-time behavior. This is a bounded placement change, not the broader typed-scene refactor.
**Depends on:** SG.4.
**Visual conditions:** Focus installed Pixel 3 XL portrait cloudy, rain, snow, and storm states across day/night where available; inspect the cloud boundary and directly affected readability. Check reduced-motion still placement if available. Do not add RTL, TalkBack, or broad system/environment matrices.
**Exit:** In every affected installed state and captured transition/pose, no visible cloud content crosses below `0.33 × atmospheric canvas height`; supported cloud presence/absence and cloud-cover facts remain unchanged. Rain/snow and forecast text retain their existing meaning and layering, and selected time, responsiveness, gesture ownership, and readable forecast facts remain intact.
**Slice board(s):** Product-owner approved 2026-11-01: behavior board `.codex/concepts/SG.9-cloud-height-contract.md` and UI artwork board `.codex/concepts/SG.9-cloud-height-artwork.png` (editable source `.svg`). Approval constraints: atmospheric scene canvas is the measurement area; the cap includes silhouettes, edge pixels, shadow/blur, and intermediate motion poses across all supported states; precipitation may extend below the cloud region; cloud support and forecast facts do not change. Boards govern only SG.4a and do not approve the separate SG.9 refactor boards.
**Evidence:** Cycle history `.codex/history/082-sg4a-cloud-height-cap.md`; installed captures and observation log `.codex/test-artifacts/082-sg4a-cloud-height-cap/README.md`; archived plan `.codex/history/plans/082-sg4a-cloud-height-cap.md`.

### SG.9 — Repair typed scene state and composition boundary — DONE

**Objective/scope:** After SG.4a closes, refactor the scene path so the selected canonical catalog and `Instant` produce one typed, support-aware scene reading and one coherent composition for the first theme. Replace string-valued weather decisions and parallel nearest-sample decorative weather selection on the catalog route. Centralize shared effects on sky light, direct cue visibility, clouds, precipitation, and layer order so later event-family slices do not add isolated renderer rules. Preserve SG.4-approved rain/snow appearance and existing `CLEAR`, storm, day/night, forecast-text, timeline behavior, and the SG.4a upper-third cloud-placement rule; add no provider fields, catalog/replay schema changes, new weather families, or new theme artwork. Keep non-catalog compatibility routes functioning within their existing inputs.
**Depends on:** SG.4 and SG.4a.
**Visual conditions:** Compare installed Pixel 3 XL portrait selected-time `CLEAR`, rain, snow, storm, probability-only, and unknown states before and after the refactor, with day/night where applicable; review only changed scene and directly affected scrub/readability/gesture behavior. Broader RTL, TalkBack, and environment matrices remain dedicated `TEST` work.
**Exit:** A single selected-time typed scene reading carries condition, cloud cover, precipitation type and separate chance/amount/rate support, solar/light inputs, and point/interval bounds without using a renderer-owned nearest-sample weather choice or string parsing as the semantic source. One composition boundary resolves shared sky/cue/cloud/precipitation interactions and documented layer order; the renderer draws the result without re-deciding forecast meaning. Focused mapping and installed comparisons show SG.4 rain/snow, `CLEAR`, storm, day/night, probability-only, and unknown states retain their approved meaning and readability; selected time and source bounds stay stable during scrubbing. The final diff and scoped evidence identify any remaining legacy route separately rather than claiming universal migration.
**Slice board(s):** Product-owner approved both boards on 2026-11-01: behavior/schema flow at `.codex/concepts/SG.9-typed-scene-composition-flow.png` (editable `.svg`) and contract at `.codex/concepts/SG.9-typed-scene-composition-contract.md`; UI artwork comparison at `.codex/concepts/SG.9-scene-composition-states.png` (editable `.svg`). Approval constraints: preserve current selected-time scrubbing behavior and source bounds; no new interpolation/transition requirement, provider fields, catalog/replay schema changes, weather families, or theme artwork. The boards describe the selected-time reading → composition → renderer boundary and the focused state comparisons in this slice. The SG.4 v2 artwork remains a visual reference, not the SG.9 board.
**Evidence:** Cycle history `.codex/history/083-sg9-typed-scene-composition.md`; installed before/after captures, focused mapping observations, commands, and limitations `.codex/test-artifacts/083-sg9-typed-scene-composition/README.md`; archived plan `.codex/history/plans/083-sg9-typed-scene-composition.md`. Existing-fixture gaps and unrun states are recorded in the evidence and history.

### SG.5 — Center city in the selected-weather readout — DONE

**Objective/scope:** Reorganize the first-theme screen hierarchy around one central selected-weather reading that communicates the loaded city label, temperature, and atmosphere (for example, “Chicago · 33° · Windy”). The city remains a noninteractive label. Place the existing location/search-menu action as a magnifier beside the precipitation indicator, separate from the central gesture area; place a gear beside the wind indicator as a settings affordance only. This slice did not implement settings behavior or menu contents. Remove the top City, Place, and Refresh controls to leave the upper scene clear. Keep selected date/time and high/low as supporting facts, with the weekday slightly emphasized to aid timeline scrubbing. Evenly space and visually match the precipitation, magnifier, gear, and wind icons at 33% transparency. Add only a very subtle text shadow or equivalent treatment. Do not introduce a temperature-unit suffix or define US, imperial, or metric unit systems. This slice does not add weather categories or scene light/shadow effects.
**Depends on:** SG.1, SG.2, SG.3, and SG.9.
**Visual conditions:** Use the current installed screen capture as the before/reference cap and the owner-approved UI artwork board `.codex/concepts/SG.5-location-readout-ui-artwork-board.svg` for the intended hierarchy. Review the affected portrait screen on the Pixel 3 XL and a compact viewport; assess large-font, RTL, and reduced-motion applicability in the bounded plan. Directly review magnifier discoverability/activation, settings entry according to the resolved scope, selected-time accuracy, weekday readability, four-icon spacing/opacity, scene readability, timeline responsiveness, and gesture ownership. Do not add broad system/environment matrices.
**Exit:** The central group quickly communicates loaded city label, selected temperature, and atmosphere; the separate magnifier opens the existing location/search flow and opening/dismissing it alone does not change selected time. Selected weekday, date/time, and high/low remain legible supporting facts. The four lower indicators/icons are evenly spaced, visually matched, and 33% transparent. Top City, Place, and Refresh controls are removed while unrelated source/freshness and dataset facts remain unless separately directed. The gear behavior meets the owner-resolved scope. Subtle text separation preserves the scene; forecast values, selected-time behavior, timeline responsiveness, gesture ownership, and readable facts remain intact in scoped installed evidence.
**Slice board(s):** Product owner approved the revised behavior board `.codex/concepts/SG.5-location-readout-behavior-board.md` as written on 2026-11-02. It governs the noninteractive loaded-city label, lower-row magnifier and existing location-menu behavior, gear affordance-only scope, selected-time/data/gesture invariants, weekday emphasis, and exact removal boundary. Product owner also approved the UI artwork board `.codex/concepts/SG.5-location-readout-ui-artwork-board.svg` on 2026-11-02, prepared from reference cap `.codex/concepts/SG.4-device-current.png`; it governs the visual hierarchy, weekday emphasis, subtle separation, and evenly spaced matched lower indicators/icons at 33% transparency. Neither board authorizes settings behavior, weather semantics/assets, unit policy, search changes, or atmospheric lighting effects.
**Evidence:** Cycle 091 closeout `.codex/history/091-sg5-center-city-weather-readout.md`; installed baseline/after captures, command results, and scoped observations `.codex/test-artifacts/091-sg5-center-city-weather-readout/README.md`; archived plan `.codex/history/plans/091-sg5-center-city-weather-readout.md`.

### SG.10 — Remove prefix from main timestamp label — DONE

**Objective/scope:** Remove only the literal `Selected` prefix from the main forecast readout's date/time line, for example `MON Nov 2 · Selected 6:25:31 PM CST` → `MON Nov 2 · 6:25:31 PM CST`. Preserve the same weekday, date, selected clock time, timezone, forecast values, layout, and interactions. Keep `Selected location` fallback and forecast-browser `Selected …` copy unchanged, as chosen by the owner on 2026-11-02.
**Depends on:** SG.5.
**Exit:** Installed main-screen captures show the prefix-free label at the current reading and after a different timeline selection. The displayed date/time/timezone continue to match the same selected instant; no other labels or interactions change. Scoped evidence records actual device screenshots and exact results.
**Slice board(s):** Product owner approved both boards as written on 2026-11-02: behavior board `.codex/concepts/SG.10-main-timestamp-label-behavior-board.md` and UI artwork board `.codex/concepts/SG.10-main-timestamp-label-ui-artwork-board.svg`. Approval constraints: remove the prefix only from the main date/time line; preserve the selected instant, date/time/timezone, forecast values, fallback location copy, browser copy, layout, and interactions.
**Evidence:** Cycle 092 closeout `.codex/history/092-sg10-remove-selected-time-prefix.md`; installed screenshots, hierarchy captures, command results, observations, and limits `.codex/test-artifacts/092-sg10-remove-selected-time-prefix/README.md`; archived plan `.codex/history/plans/092-sg10-remove-selected-time-prefix.md`.

### SG.11a — Map sky events — DONE

**Objective/scope:** Establish the shared typed event, primary-selection, source-provenance, selected-time projection, raw live-capture, recording v5/replay, and debug review path. Map and install-review only the Sky row: SUNNY, CLEAR_NIGHT, MOSTLY_SUNNY, MOSTLY_CLEAR_NIGHT, PARTLY_SUNNY_CLOUDY, PARTLY_CLOUDY_NIGHT, MOSTLY_CLOUDY, CLOUDY_OVERCAST. Preserve older recordings, broad scene conditions, and the approved local-date Sun rule for legacy broad clear/partly-cloudy input.
**Depends on:** WA.1–WA.6, SG.3, and SG.9.
**Exit:** A captured Open-Meteo response yields a 44-local-date catalog and matching selected-time Sky symbol/name; the same bounded bytes and request identity survive recording and replay. Sky IDs can be supplied, recorded, projected, and inspected on device. Version 1–4 recordings remain readable without typed-field backfill; version 5 survives storage reload. Explicit primary, complete event retention, deterministic precedence, unavailable fallback, selected-time/source-time ownership, and day/night boundaries work for scoped Sky and cross-row representative facts. Exact-code ledger is expanded before mapper changes, with unsupported intermediate codes explicit. Eight installed Sky states and directly affected interactions have scoped evidence.
**Slice board(s):** The owner-approved SG.11 behavior board `.codex/concepts/SG.11-weather-event-mapping-behavior-board.svg`, supporting contract `.codex/concepts/SG.11-weather-event-mapping-behavior-board.md`, and UI artwork board `.codex/concepts/SG.11-weather-event-mapping-ui-artwork-board.svg` govern this row and the shared rules it uses. Approval was recorded on 2026-11-04; the owner approved the six-row execution split on 2026-11-04. The retained boards cover all rows; each slice accepts only its named row and directly affected shared behavior.
**Owner acceptance clarification, 2026-11-04:** One valid installed screenshot showing a slice-specific icon is the visual acceptance criterion for this slice. Cycle 102's `sky-sunny.png` and paired hierarchy dump satisfy it; the seven other Sky captures are supplementary coverage.
**Evidence:** Cycle 102 closeout `.codex/history/102-sg11-weather-event-mapping.md`; archived plan `.codex/history/plans/102-sg11-weather-event-mapping.md`; installed captures, live response, commands, and limitations `.codex/test-artifacts/102-sg11-weather-event-mapping/README.md`.

### SG.11b — Map rain and ice events — DONE

**Objective/scope:** Extend the established SG.11a typed mapping and bounded debug route for the Rain and ice row: DRIZZLE, RAIN, HEAVY_RAIN, RAIN_SHOWERS, FREEZING_DRIZZLE, FREEZING_RAIN, ICE_PELLETS, HAIL. Add only documented provider-code assignments that support this row; preserve prior rows, recorded compatibility, and the shared selection contract.
**Depends on:** SG.11a.
**Exit:** The eight Rain and ice IDs survive canonical input, version-5 recording/replay, selected-time projection, and matching symbol/accessibility wording. All eight installed Pixel 3 XL states and direct timeline selection were checked. Focused runtime checks cover all 13 documented Open-Meteo codes, unsupported intermediate values, version-5 replay, and legacy versions 1–4 without typed-field backfill.
**Slice board(s):** The owner-approved SG.11 behavior board `.codex/concepts/SG.11-weather-event-mapping-behavior-board.svg`, supporting contract `.codex/concepts/SG.11-weather-event-mapping-behavior-board.md`, and UI artwork board `.codex/concepts/SG.11-weather-event-mapping-ui-artwork-board.svg` govern this row and the shared rules it uses. Approval was recorded on 2026-11-04; the owner approved the six-row execution split on 2026-11-04. The retained boards cover all rows; each slice accepts only its named row and directly affected shared behavior.
**Evidence:** Cycle 103 closeout `.codex/history/103-sg11b-rain-ice-events.md`; archived plan `.codex/history/plans/103-sg11b-rain-ice-events.md`; installed captures, hierarchy dumps, focused mapper and legacy replay checks, commands, observations, and limits `.codex/test-artifacts/103-sg11b-rain-ice-events/README.md`.

### SG.11c — Map snow and mixed precipitation events — DONE

**Objective/scope:** Extend the established SG.11a typed mapping and bounded debug route for the Snow and mixed precipitation row: FLURRIES_SNOW_GRAINS, SNOW, HEAVY_SNOW, SNOW_SHOWERS, RAIN_AND_SNOW, WINTRY_MIX, GRAUPEL, ICE_CRYSTALS. Add only documented provider-code assignments that support this row; preserve prior rows, recorded compatibility, and the shared selection contract.
**Depends on:** SG.11b.
**Exit:** Each supplyable row ID survives canonical input, version-5 recording/replay, projection, and matching symbol/accessibility wording. Every row state is inspected in an installed capture with exact fact, symbol ID, name, command, and limitation; directly affected selection is checked. Existing rows and legacy replay remain valid.
**Slice board(s):** The owner-approved SG.11 behavior board `.codex/concepts/SG.11-weather-event-mapping-behavior-board.svg`, supporting contract `.codex/concepts/SG.11-weather-event-mapping-behavior-board.md`, and UI artwork board `.codex/concepts/SG.11-weather-event-mapping-ui-artwork-board.svg` govern this row and the shared rules it uses. Approval was recorded on 2026-11-04; the owner approved the six-row execution split on 2026-11-04. The retained boards cover all rows; each slice accepts only its named row and directly affected shared behavior.
**Evidence:** Cycle 104 closeout `.codex/history/104-sg11c-snow-mixed-events.md`; installed captures, hierarchy dumps, scoped tests, commands, and limitation `.codex/test-artifacts/104-sg11c-snow-mixed-events/README.md`; archived plan `.codex/history/plans/104-sg11c-snow-mixed-events.md`.

### SG.11d — Map visibility and wind events — DONE

**Objective/scope:** Extend the established SG.11a typed mapping and bounded debug route for the Visibility and wind row: MIST, FOG, FREEZING_FOG, HAZE_SMOKE, DUST_SAND_ASH, WINDY_GUSTY, BLOWING_SNOW, BLIZZARD. Add only documented provider-code assignments that support this row; preserve prior rows, recorded compatibility, and the shared selection contract.
**Depends on:** SG.11c.
**Exit:** Each supplyable row ID survives canonical input, version-5 recording/replay, projection, and matching symbol/accessibility wording. Every row state is inspected in an installed capture with exact fact, symbol ID, name, command, and limitation; directly affected selection is checked. Existing rows and legacy replay remain valid.
**Slice board(s):** The owner-approved SG.11 behavior board `.codex/concepts/SG.11-weather-event-mapping-behavior-board.svg`, supporting contract `.codex/concepts/SG.11-weather-event-mapping-behavior-board.md`, and UI artwork board `.codex/concepts/SG.11-weather-event-mapping-ui-artwork-board.svg` govern this row and the shared rules it uses. Approval was recorded on 2026-11-04; the owner approved the six-row execution split on 2026-11-04. The retained boards cover all rows; each slice accepts only its named row and directly affected shared behavior.
**Evidence:** Cycle 105 closeout `.codex/history/105-sg11d-visibility-wind-events.md`; installed captures, hierarchy dumps, focused mapper/replay checks, commands, observations, and limits `.codex/test-artifacts/105-sg11d-visibility-wind-events/README.md`; archived plan `.codex/history/plans/105-sg11d-visibility-wind-events.md`.

### SG.11e — Map storm and fallback events — DONE

**Objective/scope:** Extend the established SG.11a typed mapping and bounded debug route for the Storm and fallback row: THUNDERSTORM, THUNDERSTORM_WITH_RAIN, THUNDERSTORM_WITH_HAIL, THUNDERSTORM_WITH_SNOW, SQUALL, TROPICAL_CYCLONE, TORNADO_FUNNEL; CONDITION_UNAVAILABLE is presentation-only. Add only documented provider-code assignments that support this row; preserve prior rows, recorded compatibility, and the shared selection contract.
**Depends on:** SG.11d.
**Exit:** Each supplyable row ID survives canonical input, version-5 recording/replay, projection, and matching symbol/accessibility wording. Every row state is inspected in an installed capture with exact fact, symbol ID, name, command, and limitation; directly affected selection is checked. Existing rows and legacy replay remain valid. The unavailable state is also inspected in an installed capture and cannot be stored as a supplied event.
**Slice board(s):** The owner-approved SG.11 behavior board `.codex/concepts/SG.11-weather-event-mapping-behavior-board.svg`, supporting contract `.codex/concepts/SG.11-weather-event-mapping-behavior-board.md`, and UI artwork board `.codex/concepts/SG.11-weather-event-mapping-ui-artwork-board.svg` govern this row and the shared rules it uses. Approval was recorded on 2026-11-04; the owner approved the six-row execution split on 2026-11-04. The retained boards cover all rows; each slice accepts only its named row and directly affected shared behavior.
**Evidence:** Cycle 106 closeout `.codex/history/106-sg11e-storm-fallback-events.md`; installed captures, hierarchy dumps, focused mapper/replay checks, commands, observations, owner disposition, and limits `.codex/test-artifacts/106-sg11e-storm-fallback-events/README.md`; archived plan `.codex/history/plans/106-sg11e-storm-fallback-events.md`.

### SG.11f — Map additional weather events — DONE

**Objective/scope:** Extend the established SG.11a typed mapping and bounded debug route for the Additional events row: DRY_THUNDERSTORM, TROPICAL_STORM, WATERSPOUT, FROST, EXTREME_HEAT, EXTREME_COLD, DUST_SANDSTORM, VOLCANIC_ASH. Add only documented provider-code assignments that support this row; preserve prior rows, recorded compatibility, and the shared selection contract.
**Depends on:** SG.11e.
**Exit:** Each supplyable row ID survives canonical input, version-5 recording/replay, projection, and matching symbol/accessibility wording. Every row state is inspected in an installed capture with exact fact, symbol ID, name, command, and limitation; directly affected selection is checked. Existing rows and legacy replay remain valid. Reconcile the complete 47-ID mapping, precedence order, and exact-code ledger at series exit.
**Slice board(s):** The owner-approved SG.11 behavior board `.codex/concepts/SG.11-weather-event-mapping-behavior-board.svg`, supporting contract `.codex/concepts/SG.11-weather-event-mapping-behavior-board.md`, and UI artwork board `.codex/concepts/SG.11-weather-event-mapping-ui-artwork-board.svg` govern this row and the shared rules it uses. Approval was recorded on 2026-11-04; the owner approved the six-row execution split on 2026-11-04. The retained boards cover all rows; each slice accepts only its named row and directly affected shared behavior.
**Evidence:** Cycle 107 closeout `.codex/history/107-sg11f-additional-weather-events.md`; eight installed captures, paired hierarchies, timeline scrub evidence, full 47-ID ledger and precedence reconciliation, commands, observations, and limits `.codex/test-artifacts/107-sg11f-additional-weather-events/README.md`; archived plan `.codex/history/plans/107-sg11f-additional-weather-events.md`.

### SG.12 — Refactor the central selected-forecast readout — DONE

**Objective/scope:** Recompose the central readout as one legible hierarchy for loaded location with a small adjacent location-picker trigger, temperature tightly paired with the matching reusable WA weather symbol from SG.11a–f's typed selected-fact projection, supported Sun/Moon rise and set times, and daily high/low. Remove the lower magnifier and gear icons; the loaded-location label remains noninteractive, and its adjacent trigger opens the existing picker. Omit the central condition word and duplicate weekday/time line; the timeline retains the selected day/time, while accessible semantics and the forecast browser retain condition text. Show an honest unavailable state when no supported selected-time event can be claimed, and disclose original source time for eligible carried conditions. Refine lower precipitation-chance and wind-speed indicators around prominent numeric values and compact cues. Cover the catalog route and directly affected compact layout while preserving the scene, timeline, source/provenance labels, and screen-reader forecast meaning. Add no event mapping, new symbol artwork, provider endpoint, unit policy, or other navigation behavior.
**Depends on:** SG.5, SG.10, SG.11f, and WA.1–WA.6.
**Visual conditions:** The owner-approved `.codex/concepts/SG.12-center-readout-ui-artwork-board.svg`, titled “Central Selected Forecast Readout,” is the visual acceptance target for successful SG.12 completion. It defines the full hierarchy at Pixel 3 XL portrait and a compact viewport, including representative clear/cloudy, precipitation, carried-condition, and unavailable states. Installed review compares these states with that board and inspects selected-time updates, symbol/accessible-name agreement, Sun/Moon times, high/low and lower-indicator readability, atmospheric-scene legibility, timeline responsiveness, and central gesture ownership. Broader RTL, TalkBack, and system matrices remain dedicated TEST work.
**Exit:** Installed captures meet the visual acceptance target in `.codex/concepts/SG.12-center-readout-ui-artwork-board.svg` for the approved regular and compact readout hierarchy, close temperature/symbol pairing, supported Sun/Moon event times, high/low, and legible numeric precipitation/wind indicators with a blank middle slot between them. The selected symbol and accessible condition name agree with the same supported selected-time event supplied by SG.11a–f; unavailable or source-time-disclosed carry-forward conditions do not imply a newly supplied fact. The timeline visibly carries selected day/time; location, temperature, high/low, event times, provenance, and accessible condition meaning remain accurate. Directly affected swipe/tap and timeline checks preserve selected-time authority, responsiveness, and gesture ownership. The bounded owner decision to omit the visible center condition word is reconciled with the experience specification. Scoped evidence records exact installed states, interactions, commands, limitations, and final diff.
**Slice board(s):** The product owner approved the UI artwork board `.codex/concepts/SG.12-center-readout-ui-artwork-board.svg` (PNG alongside), titled “Central Selected Forecast Readout,” on 2026-11-04 under the earlier SG.11 label; the composition is unchanged and the artifact label/path now identify SG.12. The owner confirmed on 2026-11-05 that this board is the visual acceptance target for successful completion of SG.12. After the 48-ID event mapping moved to SG.11a–f, the owner approved the replacement behavior board `.codex/concepts/SG.12-center-readout-behavior-board.svg` (PNG preview and supporting `.md` contract alongside) on 2026-11-05. It uses `.codex/concepts/SG.12-pixel-main-screen-reference.png` as an explicitly labeled installed current-state reference. The behavior board governs center-readout states and selected-condition/source disclosure; the approved artwork board governs visual acceptance, regular/compact composition, and the blank lower-indicator slot.
**Owner sequencing decision:** On 2026-11-04, the owner separated the 48-ID typed mapping from the center readout. Completed SG.11a–f mapping outcomes precede this center-readout completion. Cycle 101 remains the original center-readout record; cycle 108 records its completed board-acceptance correction.
**Evidence:** Cycle 101 installed evidence `.codex/test-artifacts/101-sg11-center-readout/README.md`; closeout `.codex/history/101-sg11-center-readout.md`; archived plan `.codex/history/plans/101-sg11-center-readout.md`. Cycle 108 correction installed evidence `.codex/test-artifacts/108-sg12-board-acceptance-correction/README.md`; closeout `.codex/history/108-sg12-board-acceptance-correction.md`; archived plan `.codex/history/plans/108-sg12-board-acceptance-correction.md`.

### SG.13 — Align the central readout with the skyline landmark — DONE

**Objective/scope:** Position the complete SG.12 central readout as one block until the Chicago text baseline aligns with the top edge of the third tallest background building in the board's Proposed Placement panel. Add selected weather-event text between temperature and sunrise at the location label's font weight; this owner-approved SG.13 change supersedes SG.12's omission of the visible condition word. Preserve other internal hierarchy, spacing, facts, semantics, picker, scene and timeline. Move the precipitation/wind cue-value row and blank center slot up by exactly 23 dp as a separate group; check the compact affected layout.
**Depends on:** SG.12.
**Exit:** Installed regular Pixel 3 XL capture shows Chicago's baseline aligned with the board's third-tallest-building cap, selected event text between temperature and sunrise with the specified weight, and the whole lower indicator row raised by 23 dp while the timeline stays fixed; compact capture remains legible without collisions. Focused selected-time, event-text, picker and directly affected gesture checks retain existing behavior and source honesty. Actual screenshots and scoped verification limits are recorded.
**Slice board(s):** The product owner approved the combined behavior and UI artwork board `.codex/concepts/SG.13-skyline-anchored-center-readout.svg` (PNG preview), current clean installed reference `.codex/concepts/SG.13-current-main-screen-reference.png`, and board contract `.codex/concepts/SG.13-skyline-anchored-center-readout.md` on 2026-11-05 as shown. Approval covers the board's third-tallest-building anchor, new selected weather-event text row, separate exact 23 dp lower-indicator lift, fixed scene/timeline, and regular/compact affected states. It governs scope and visual acceptance; installed verification remains required.
**Evidence:** Cycle 109 installed evidence `.codex/test-artifacts/109-sg13-skyline-anchored-readout/README.md`; closeout `.codex/history/109-sg13-skyline-anchored-readout.md`; archived plan `.codex/history/plans/109-sg13-skyline-anchored-readout.md`.

### SG-missing-eleventh-hour-data — Resolve the late-day hourly readout gap — DONE

**Objective/scope:** Resolve the demonstrated 11:30 PM–midnight presentation gap for a selected local date with a supported final hourly point. Extend that date's final representative display cell to its local midnight boundary, without carrying a source fact into the next local date; retain exact selected-time and source-valid-time labels. Keep temperature and wind text independent of condition-track availability, and precipitation chance tied to its own supported point. The owner-approved behavior and UI artwork boards govern the SG.1 contract update and installed acceptance. Preserve genuinely absent, empty, unsupported, isolated, or sparse point values as unavailable under their existing rules.
**Depends on:** SG.9 and SG.13.
**Exit:** The owner-approved boundary contract and controlling scene specification agree. For a supplied final hourly point, installed scrubbing at 11:29, 11:30, 11:36, 11:59, and the next local midnight keeps the selected timestamp fixed and shows the applicable local-date source time and supplied temperature, precipitation chance, wind, and condition/scene meaning without a false missing-data claim. The next date takes over at midnight. Missing final-hour and independently missing field cases remain unavailable without invented zero or cross-date carry; check these states when qualifying source rows exist, or record them NOT RUN when the accepted LIVE catalog has no such rows. The product owner approved NOT RUN closeout for the unavailable states in cycle 115. Daily high/low, forecast facts, timeline gestures, responsiveness, and readable labels remain intact. Record focused installed screenshots, scoped interaction observations, exact commands, and limitations; run automated tests only with separate owner authorization.
**Evidence:** `.codex/test-artifacts/115-sg-missing-eleventh-hour-data/README.md`, `.codex/history/115-sg-missing-eleventh-hour-data.md`, and archived plan `.codex/history/plans/115-sg-missing-eleventh-hour-data.md`.
**Slice board(s):** Product owner approved the objective-specific behavior contract `.codex/concepts/SG-missing-eleventh-hour-data-behavior-board.md` with its SVG/PNG review board, and UI artwork board `.codex/concepts/SG-missing-eleventh-hour-data-ui-artwork-board.svg` with PNG preview, as written on 2026-11-06. Approval covers same-date final-point display through exclusive local midnight with source-time disclosure, exact selected-time preservation, independent field missingness, no trailing or cross-date carry, and the supplied, independently missing, and next-date midnight visual states. After installed review, the owner requested return to the previous center-readout layout; the revised UI board `.codex/concepts/SG-center-readout-restoration-ui-artwork-board.svg` (PNG and decision note alongside) is approved for the visible center hierarchy and supersedes the earlier attribution-line layout only. Cycle 115 records the approved constraints. The boards guide scope and acceptance; installed evidence remains required.

### SG.8 — Add lunar rise/set events and accurate phase scenes — DONE

**Objective/scope:** Add location- and local-date-specific Open-Meteo `moonrise`, `moonset`, and `moon_phase` data to the shared catalog/scene path, then show the moon's rise/set behavior and correct lunar stage as the selected forecast time changes. Preserve event instants, local-date/timezone semantics, replay compatibility, missing-value honesty, and the selected-time authority. Use the provider's phase fraction to distinguish new moon, waxing crescent, first quarter, waxing gibbous, full moon, waning gibbous, last quarter, and waning crescent. Enlarge the Moon cue near supported horizon crossings using the Sun cue's existing scale emphasis, with smaller appearance high on the illustrative path; treat size as visual art direction, not an actual angular-size or altitude claim. Do not claim an exact phase-transition time, lunar azimuth/elevation, or visible orientation from daily phase/rise/set values alone. Keep clouds/weather composition and readable forecast facts intact.
**Depends on:** SG.1, SG.2, SG.3, and SG.9.
**Visual conditions:** The approved UI artwork board defines lunar phase appearance, waxing/waning distinction, rise/set horizon crossings, selected-time changes, independently unavailable event/phase states, and cloud/weather overlap. Installed review covers Pixel 3 XL portrait and compact viewport, default/1.3 font scale where applicable, and reduced-motion meaning; verify timeline responsiveness, gesture ownership, and readable phase/event text. RTL, TalkBack, and broad system matrices remain with dedicated TEST work.
**Exit:** Focused installed states use provider-backed daily moonrise/moonset instants and phase values for the selected local date; replay preserves them; approved phase cues and labels progress through all eight stages with waxing/waning direction correct; the Moon cue is visibly larger near its supported horizon crossings and smaller high on its illustrative path, matching the Sun cue's scale emphasis without implying measured lunar size or altitude; null event or phase values create no invented claim; the moon cue does not imply unsupported position precision or orientation; scene changes remain deterministic from selected time and preserve forecast facts, responsiveness, and readable phase/event semantics.
**Slice board(s):** Product owner approved both boards as written on 2026-11-02: behavior board `.codex/concepts/SG.8-lunar-events-and-phases-behavior-board.svg` with detailed contract `.codex/concepts/SG.8-lunar-events-and-phases-behavior-board.md` and PNG preview, plus UI artwork board `.codex/concepts/SG.8-lunar-events-and-phases-ui-artwork-board.svg` with PNG preview. Approval covers the API-to-catalog/replay/shared-scene path, daily phase semantics, local-date/DST handling, the eight equal-width phase bins, chronological cross-date rise/set pairing with unresolved spans left without a Moon-position claim, independent missing-value behavior, neutral phase-cycle marker and named stage labels without hemisphere-specific visible orientation, cloud overlap, and Sun-like cue scaling that is largest near supported horizon crossings and smaller high on the illustrative path. Scale is visual art direction and does not claim actual angular diameter or measured altitude. This separate outcome was requested on 2026-10-31; cycle 093 completed execution after the owner resolved the provider-row midnight boundary and approved responsive compact-layout refinement on 2026-11-03.
**Evidence:** Cycle 093 plan `.codex/plans/093-sg8-lunar-events-and-phases.md`, evidence directory `.codex/test-artifacts/093-sg8-lunar-events-and-phases/`, and closeout `.codex/history/093-sg8-lunar-events-and-phases.md`.

## WF — Workflow context efficiency

### WF.1 — Scope context to each workflow stage — DONE

**Objective/scope:** Update project instructions, canonical planning/review/execution skills, and cycle tooling so stages load task-specific context, related slices can run in dependency order within one cycle, and a cycle can pause/resume from a durable stage checkpoint without losing approved work or repeating completed gates. Consolidate duplicate skill entry points without weakening board, cycle-state, authority, acceptance, verification-authorization, or evidence requirements. Workflow documentation/tooling only; no app changes and no compaction of completed roadmap/history detail.
**Depends on:** None.
**Exit:** Operational, planning, plan-review, ambiguity-resolution, and implementation stages each have an explicit minimal read set and a targeted escalation rule. A cycle can pause at any stage boundary and resume from a durable checkpoint with the same cycle/slice IDs, accepted gates, outputs, approvals, and evidence; pause does not fail or downgrade the roadmap slice, reset progress, or require repeated work. Slice-specific work no longer requires routine full-roadmap, unrelated-specification, closed-plan, or all-skill loading; completed material remains recoverable and is read on demand for a named dependency, conflict, or audit. One canonical skill entry point is unambiguous per stage, and obsolete conflicting instructions are retired or clearly superseded. Plans carry compact stage handoffs with objective, decisions, invariants, acceptance, authorized checks, exact read set, evidence paths, and next action. Existing authority and scope, board approval gates, test authorization, verification, and evidence obligations remain intact. Record before/after input-token counts with a compatible tokenizer where available; otherwise record byte/line proxies without claiming exact token savings. Workflow, resume/status, reference, and `git diff --check` validation pass.
**Evidence:** Cycle 117 targets `.codex/test-artifacts/117-wf1-task-scoped-context/README.md`, `.codex/history/117-wf1-task-scoped-context.md`, and `.codex/history/plans/117-wf1-task-scoped-context.md`.
**Slice board(s):** Product owner approved the behavior board `.codex/concepts/WF.1-task-scoped-context-behavior-board.svg` on 2026-11-07 as shown, with no additional constraints (editable `.dot`, PNG preview, and detailed `.md` alongside). It governs the lifecycle, skill mapping, multi-slice cycle target, and pause/resume checkpoints. No UI artwork board applies.

**Owner sequencing decision (2026-11-15):** The owner requested a workflow policy for creating and presenting behavior and UI boards. WF.2 is the sole `NEXT` item; unfinished Scene Engine work remains `PLANNED`.

### WF.2 — Standardize behavior and UI board visuals — DONE

**Objective/scope:** Define the project workflow for visual board artifacts. Behavior boards use Graphviz DOT source and are rendered to SVG and PNG. UI artwork boards use SVG or PNG based on the artwork; keep both when they have distinct source and review roles. Use `feh` on X display `:0` to present non-terminal visual artifacts to the user. Update the project instructions, roadmap board-package authority, planning skill, and UI development workflow. Workflow documentation only; no app UI or product behavior changes.
**Depends on:** None.
**Exit:** The board policy consistently specifies Graphviz DOT plus SVG/PNG outputs for behavior boards, SVG or PNG artwork for UI boards, and presentation of non-terminal visual artifacts through `feh` at X display `:0`. The planning workflow names the exact source and rendered files and shows the review artifact before requesting owner approval. All targeted workflow documents agree, `python scripts/dev.py workflow` passes, and `git diff --check` passes. No app tests or visual acceptance are in scope.
**Evidence:** `.codex/test-artifacts/139-wf2-board-visual-policy/README.md`, `.codex/history/139-wf2-board-visual-policy.md`, and `.codex/history/plans/139-wf2-board-visual-policy.md`.
**Slice board(s):** Product owner approved the behavior board `.codex/concepts/WF.2-board-visual-policy-behavior-board.svg` on 2026-11-15, with editable Graphviz source `.codex/concepts/WF.2-board-visual-policy-behavior-board.dot` and PNG render `.codex/concepts/WF.2-board-visual-policy-behavior-board.png`. It governs DOT-to-SVG/PNG behavior boards, SVG or PNG UI artwork with both kept when they serve distinct roles, and presentation of non-terminal visuals through `feh` on X display `:0` before approval. No UI artwork board applies because this slice changes workflow documentation, not product UI or visual output.

## MR — Main weather readout

### MR.1 — Refactor the main weather readout — DONE

**Objective/scope:** Replace the current main-screen readout with the Florence golden-night hero composition and one transparent bottom row containing precipitation chance, wind speed, and humidity. Keep every value tied to the focused timeline timestamp; preserve source honesty and existing timeline/scene interactions. Remove the current side indicators and the listed secondary values from the main readout. This slice does not add detail views or mini-graphs; those remain a separate follow-up if needed.
**Depends on:** None.
**Exit:** The installed main screen matches the approved hero and three-indicator composition with no opaque cards; the three supporting values and hero facts update for the focused timeline timestamp, including unavailable-value presentation; side indicators and secondary readout values are absent; the interactive skyline and timeline remain responsive and readable. Record installed screenshots and the directly affected interaction observations.
**Evidence:** `.codex/test-artifacts/121-mr1-main-readout-refactor/README.md`; `.codex/history/121-mr1-main-readout-refactor.md`.
**Slice board(s):** Product owner approved the behavior board `design_draft/main_readout_behavior_board.svg` (PNG preview and behavior contract `.md` alongside) and UI artwork board `design_draft/Florence Golden Night Weather Dashboard.png` on 2026-11-08. The boards govern selected-time value behavior, independent unavailable values, hero hierarchy, the exact three metrics, transparency over the skyline, and the affected installed state. No detail-view or mini-graph work is included.

### MR.2 — Remove halo, raise and align the main readout — DONE

**Objective/scope:** Refactor only the center weather readout to match the product-owner-approved authoritative UI target. Remove its gold halo; arrange the weather visual, Florence location label and adjacent pin, condition, current/feels-like temperatures, and Precip, Wind, and Humidity indicators in the approved hierarchy. Preserve selected-time values and source/missing-value semantics, current center-readout typography and icon sizes, transparency, and the pin's existing action and touch-target dimensions and behavior. When a bearing is supplied, point the wind arrow toward travel using wind-from bearing + 180 degrees; when unavailable, retain the neutral glyph. Every element and behavior outside the center readout is out of scope.
**Depends on:** MR.1.
**Exit:** Installed regular and compact center readouts match the approved hierarchy: no gold halo; moon/stars above Florence with the location pin beside the label; condition below the location; that stack directly above current temperature with approximately 7 dp between adjacent elements; the approved city-name/roofline relationship; side-by-side current and feels-like temperatures with aligned baselines; and Precip, Wind, and Humidity below the pair with approximately 7 dp icon-to-label gaps and aligned values. Supplied bearings show an arrow toward wind travel (+180 degrees from wind-from); missing bearings retain the neutral glyph. Existing responsive center-readout type/icon sizes and selected-time values remain. Capture installed regular and compact readouts plus supplied/unavailable-bearing states when reachable from existing inputs; record profile, selected time, bearing, viewport, and center-readout readability. If a required bearing state is unreachable, record it as not run and leave the slice incomplete. No non-center-readout elements or behavior are assessed.
**Evidence:** `.codex/test-artifacts/122-mr2-main-readout-raise-compact/README.md`; `.codex/history/122-mr2-main-readout-raise-compact.md`.
**Slice board(s):** Product owner approved UI artwork `design_draft/MR.2-main-readout-target-ui-render-v4.png` and `.md`, and behavior board `design_draft/MR.2-main-readout-behavior-board-v5.md`, on 2026-11-09. The approved render is authoritative for center-readout appearance, indicator content, and arrangement; other screen elements are fixed context only. The behavior board governs selected-time/value semantics, pin placement with its existing action and target dimensions, supplied/missing wind-bearing behavior, and the center-readout-only acceptance boundary. No additional artwork states are requested for this cycle. The installed capture remains a reference, not acceptance evidence.

### MR.3 — Return to the main view after saved-location View loads — DONE

**Objective/scope:** When View is chosen for a saved location, keep the location selector visible while its LIVE catalog loads, then return to the main weather view with that location's newly activated catalog after successful loading. Preserve the selector and existing failure feedback if loading fails. During location search, keep the search field and entered query visible while the on-screen keyboard is open so the user can see what they are typing. When the user submits the query with the keyboard's Enter/search action, dismiss the keyboard automatically so the result screen is visible without a separate keyboard-dismiss gesture. Preserve WX.30.2's single visible rail through loading, matches, no-match, and failure states; do not add a parallel saved-place rail. The temporary result View path already returns to the main view after success and remains unchanged.
**Depends on:** MR.2.
**Exit:** Installed and focused interaction evidence shows saved-location View leaves the selector available during loading, then dismisses it only after successful catalog activation and displays the newly active location's weather on the main view. A failed load does not trigger success dismissal; existing error feedback remains available. With the on-screen keyboard open during location search, the search field and current query remain visible and unobscured while typing. Submitting with the keyboard's Enter/search action automatically dismisses the keyboard and leaves the result/status state visible in WX.30.2's single-rail composition without a separate dismiss gesture. Search loading, matches, no-match, and failure states do not add a second saved-place rail; existing status and retry remain available. Temporary result View, selection persistence, selected-time behavior, and timeline interaction remain unchanged.
**Evidence:** Cycle 125 targets `.codex/test-artifacts/125-mr3-location-search-handoff/README.md` and `.codex/history/125-mr3-location-search-handoff.md`; archived plan `.codex/history/plans/125-mr3-location-search-handoff.md`.
**Sequencing update:** On 2026-11-09, the owner placed P.2.23 ahead of MR.3. After P.2.23, P.2.24, and MR.2 were complete, MR.3 became eligible next; that sequencing state preceded MR.3's completion.
**Slice board(s):** Product owner approved the behavior board on 2026-11-10: `.codex/concepts/MR.3-saved-location-search-behavior-board.md` and its SVG/PNG. It governs saved-location loading/handoff and the keyboard-open search flow, including keeping the field/query visible while typing and dismissing the keyboard after Enter/search submission so results are visible. Product owner also approved the UI artwork board on 2026-11-10: `.codex/concepts/MR.3-saved-location-search-ui-artwork-board.md` and its SVG/PNG. It shows the keyboard-open and keyboard-dismissed search states and the saved-location LIVE loading, success, and failure states. On 2026-11-10, the product owner clarified that MR.3 preserves WX.30.2's single visible rail during search loading, no-match, and failure; the WX.29 v2 saved-rail reference does not add a second saved-place rail. Together, the boards and clarification govern MR.3 scope and acceptance intent. Cycle 125 records the approved package fingerprints; the connected-device captures are reference material, not acceptance evidence.

### MR.4 — Use the Urban Park scenery in location search — DONE

**Objective/scope:** Replace the location selector's city-architecture backdrop with the existing Urban Park background artwork containing the skyline and landscape. Preserve selector layout, legibility, search behavior, saved-location behavior, keyboard behavior, and navigation. Reuse the background layer; do not add the Park sign or foreground objects behind the interface.
**Depends on:** MR.3.
**Exit:** On the installed app, the location selector shows the Urban Park skyline and landscape behind its existing interface. The title, selected place, query field, status/results, and actions remain readable and in their current layout. A focused installed search interaction still reaches results/status without disturbing existing selector behavior.
**Evidence:** `.codex/test-artifacts/213-mr4-location-search-park-background/README.md`; closeout `.codex/history/213-mr4-location-search-park-background.md`; plan `.codex/history/plans/213-mr4-location-search-park-background.md`.
**Slice board(s):** The owner approved both Gate 2 documentation packages on 2026-12-15. Cycle 213 records SHA-256 fingerprints for the behavior package (DOT/SVG/PNG and behavior contract) and UI artwork package (SVG/PNG). The boards document actual selector behavior and connected-device appearance; no pre-implementation board was required.
**Owner sequencing and Gate 1 decision (2026-12-15):** The owner selected MR.4 as the sole `NEXT` and approved its bounded plan, including a debug build/install and focused installed screenshots and manual interaction review. Automated tests and publication are not authorized by that approval.

## SE — Scene Engine proposal reconciliation

### SE.0 — Reconcile the Scene Engine draft with adopted authority — DONE

**Objective/scope:** Reword `docs/Oxygen_Scene_Engine_Refactor_Spec.md` against the controlling prototype specification, adopted experience contract, and completed SG/ATM/MR decisions. Record the owner's direction that the unnamed default scene's current selected-time, data-support, source-time, and interaction mechanics are the first refactor's behavior baseline; `FirstCityTheme` is an internal identifier, not a product name. Keep MR.2 readout redesign outside the first engine slice without making its exact layout permanent. Documentation only; no app implementation, new data inputs, UI redesign, or engine activation.
**Depends on:** SG.1, SG.2, SG.3, SG.4, SG.4a, SG.8, SG.9, SG.13, MR.2.
**Exit:** The draft clearly distinguishes binding authority, completed behavior, architectural proposals, and future data-gated features. It preserves immediate readable text and accessible forecast meaning, support-aware missing/carry/source-time rules, discrete facts versus aesthetic interpolation, supported solar/lunar event claims, the approved current default-scene behavior baseline, and the nonpermanent status of the MR.2 layout. An authority-linked wording diff and `git diff --check` are recorded; no test, build, or installed visual acceptance is claimed.
**Evidence:** `.codex/test-artifacts/130-se0-scene-spec-reconciliation/README.md`, `.codex/history/130-se0-scene-spec-reconciliation.md`, and archived plan `.codex/history/plans/130-se0-scene-spec-reconciliation.md`.
**Slice board(s):** Product owner approved the behavior/content board `.codex/concepts/SE.0-scene-spec-reconciliation-behavior-board.md` with its SVG and PNG review sheet on 2026-11-12. Approval covers the six-passage reconciliation map and the two owner decisions recorded there. No UI artwork board applies because this slice changes documentation only.

### SE.1 — Clarify candidate first-slice outcomes — DONE

**Objective/scope:** In `docs/Oxygen_Scene_Engine_Refactor_Spec.md`, make the Moon an optional candidate first inspect interaction and describe §36's numbered priorities as candidate outcomes for separate bounded slices, with first-slice scope chosen later. This is wording only; preserve the SE.0 authority reconciliation and do not select or implement an engine slice.
**Depends on:** SE.0.
**Exit:** §22 uses the owner-directed candidate wording, §36 does not imply its 13 priorities belong to one first implementation slice, and the draft leaves first-slice selection open. The two-passage diff, workflow result, and `git diff --check` are recorded. No tests or builds are run.
**Evidence:** `.codex/test-artifacts/131-se1-first-slice-wording/README.md`, `.codex/history/131-se1-first-slice-wording.md`, and archived plan `.codex/history/plans/131-se1-first-slice-wording.md`.
**Slice board(s):** The product owner's explicit two-passage instruction on 2026-11-12 approves the matching documentation behavior board `.codex/concepts/SE.1-first-slice-wording-behavior-board.md`, fingerprinted in cycle 131. No UI artwork applies.

### SE.3 — Align proposed Scene Engine roadmap with candidate spec — DONE

**Objective/scope:** Align `docs/Oxygen_Scene_Engine_Refactor_Roadmap.md` with the SE.1 candidate wording and approved SG.4a cloud boundary. Make OX-10 conditional, map §36's scene-graph/keyframe/event-expansion candidates without silently committing to them, and add the cloud boundary to OX-07's exit. Documentation only; do not adopt OX slices or implement the engine.
**Depends on:** SE.0, SE.1, SG.4a.
**Exit:** The proposed roadmap leaves first inspect selection open, explicitly accounts for the named §36 candidates, and requires OX-07 to preserve SG.4a's cloud boundary; its source basis includes SE.1. A scoped diff and `git diff --check` are recorded. No tests, builds, or device acceptance are claimed.
**Evidence:** `.codex/test-artifacts/133-se3-scene-roadmap-alignment/README.md`, `.codex/history/133-se3-scene-roadmap-alignment.md`, and archived plan `.codex/history/plans/133-se3-scene-roadmap-alignment.md`.
**Slice board(s):** Owner-directed documentation behavior board `.codex/concepts/SE.3-scene-roadmap-alignment-behavior-board.md`; the owner agreed to the three specific reconciliation recommendations on 2026-11-12. No UI artwork applies.

## OX — Scene Engine implementation intake

**Owner sequencing decision (2026-11-14):** Record the known OX leaves now, before their boards exist. Keep OX-12A, OX-21, and OX-22; place OX-18 early after OX-04 and OX-06. At that review, no global `NEXT` was designated and all OX leaves were `PLANNED`. The owner subsequently selected OX-01 as the sole global `NEXT`; the remaining OX leaves stay `PLANNED`. Boards and exact cycle evidence paths are pending. This entry does not open a cycle, approve a board, or authorize implementation. The two Scene Engine drafts in `docs/` remain supporting proposals; the bounded leaf entries below provide the canonical ordering.

**Owner sequencing update (2026-11-14):** After OX-01f closed, the owner continued with OX-02 by requesting its behavior board. OX-02 is the sole global `NEXT` for cycle 138 board preparation; OX-02A and the other OX leaves remain `PLANNED`. This selection does not approve the board or activate implementation.

**Owner sequencing update (2026-11-15):** After OX-02 and WF.2 closed, the owner selected OX-02A as the sole global `NEXT`. Cycle 140 prepared its behavior and UI artwork boards; the product owner approved both packages on 2026-11-15. Final plan review advanced the cycle to `REVIEW`; at that point it remained unactivated, and board approval alone did not authorize fallback removal or implementation. The owner later requested execution and selected evidence-only closeout after the supported-rain comparison.

**Owner sequencing update (2026-11-15):** After OX-02A and OX-02A-TESTS closed, the owner selected OX-03 as the sole global `NEXT` for scene decision contract planning. Its objective-specific behavior and UI artwork boards are pending; this selection does not approve boards or authorize implementation.

**Owner board approval (2026-11-15):** At the owner's direction, the Markdown guide labels and all behavior/UI source-render headers now point readers to the cycle plan and roadmap for current approval status and package fingerprints. The product owner reapproved both complete packages on 2026-11-15. Cycle 142 records their refreshed SHA-256 fingerprints. These label updates do not alter the boards' behavior contract, visual targets, constraints, scope, or acceptance. Approval clears the board gate but does not authorize implementation or activate the plan.

**Owner sequencing update (2026-11-16):** After OX-03 closed, the owner requested approval-board preparation for OX-04. OX-04 is the sole global `NEXT` for cycle 143 planning and board review. This selection does not approve either board, finalize a plan, or authorize implementation.

**Owner board approval (2026-11-16):** The product owner approved cycle 143's OX-04 behavior and UI artwork board packages. Their complete paths and SHA-256 fingerprints are recorded in `.codex/plans/143-ox04-scene-truth.md`. The behavior board governs selected evidence, support, source time, and probability semantics; the artwork board shows the existing First City supplied, carried, and unknown states. The schematic artwork is not installed acceptance evidence. Approval clears the board gate but does not activate the plan or authorize implementation.

**Owner sequencing update (2026-11-16):** After OX-04 closed, the owner selected OX-05 as the sole global `NEXT` for cycle 144 board preparation. Both objective-specific boards are pending; selection does not approve either board, finalize a plan, or authorize implementation.

**Owner sequencing update (2026-11-16):** At the owner's direction to prepare the OX-06 board package, OX-06 is the sole global `NEXT` for cycle 145 board preparation. This selection does not approve either board, finalize a plan, or authorize implementation.

**Owner board approval (2026-11-16):** The product owner approved cycle 145's complete OX-06 behavior and UI artwork packages. Their paths and SHA-256 fingerprints are recorded in `.codex/plans/145-ox06-semantic-identity.md`. The behavior board approves a finite First City identity/role map distinct from current render passes and depth, including one cloud-cover identity across Background and Middle-Ground cloud passes. The artwork board keeps day, night, and moderate-rain appearance unchanged and uses board-only callouts. Final plan review is complete: cycle 145 is `PLANNED` at `REVIEW`, with the plan marked `FINAL`; it remains unactivated, and implementation is not authorized.

**Owner execution update (2026-11-16):** The owner explicitly requested execution of cycle 145 after final review. OX-06 was activated and completed within its approved metadata-only scope; no installed visual acceptance is claimed. The focused evidence and cycle closeout are recorded at the paths below.

**Owner sequencing update (2026-11-16):** After OX-06 closed, the owner selected OX-18 as the sole global `NEXT` for cycle 146 board preparation. OX-18's direct dependencies, OX-04 and OX-06, are DONE. This selection does not approve either board, finalize the plan, or authorize implementation.

### OX-01 — Baseline the current world — DONE

**Objective/scope:** Lock down what currently works before restructuring it: scene state, First City frame composition, scrubbing, astronomy cues, and accessibility. Reuse completed baseline records and isolate only the unmet Scene Engine questions. Scope is limited to this outcome; the boards may propose a split or a changed boundary before approval.
**Depends on:** SG.9, SG.13, SG.8, MR.2, WX.25.
**Exit:** Representative snapshot/transition reference set and a written keep/change inventory; existing scoped evidence or explicitly authorized checks and documented gaps. Provide the scoped proof or explicit recorded disposition; visual claims require installed evidence when applicable.
**Evidence:** Cycle 134: `.codex/test-artifacts/134-ox01-current-world-baseline/README.md`, `reference-set.md`, and `keep-change-inventory.md`; closeout `.codex/history/134-ox01-current-world-baseline.md`. Cycle 135 adds a dated debug-fixture correction and installed scrub finding; cycle 134's archived history remains unchanged. Spoken-accessibility and other scoped gaps remain explicit.
**Slice board(s):** Product-owner-approved 2026-11-14 behavior board `.codex/concepts/OX-01-baseline-the-current-world-behavior-board.svg` (PNG review image, editable DOT, and Markdown companion); no additional constraints stated. It governs baseline observations, evidence classification, and the keep/change inventory. UI artwork is inapplicable to this documentation-only scope; a visible-change proposal would require an approved UI artwork board before activation. Approval and fingerprints are recorded in cycle 134's plan.

### OX-01R — Correct the debug-fixture baseline — DONE

**Objective/scope:** Correct OX-01's fixture-coverage and disagreement inventory using the existing SG.11 debug replay and a focused current-build installed check of the unavailable state and scrub. Preserve cycle 134 history; add dated follow-up evidence and update only its evidence index, reference set, inventory, and this roadmap result. No app behavior or artwork changes.
**Depends on:** OX-01, SG.11e, MR.2.
**Exit:** Exact current debug catalog/selected instants, installed screenshots and interaction observations, fixture reachability, and a corrected evidence classification are recorded with limitations. The older SG.11 mismatch is cited and its current status is verified or explicitly unresolved.
**Evidence:** Cycle 135 installed captures and exact observations `.codex/test-artifacts/135-ox01r-debug-baseline-correction/README.md`; closeout `.codex/history/135-ox01r-debug-baseline-correction.md`. The matched-location capture confirms the current event-overlay/center-readout disagreement; no app fix is claimed.
**Slice board(s):** Reuses OX-01's product-owner-approved behavior board `.codex/concepts/OX-01-baseline-the-current-world-behavior-board.svg` and its approved package for the same scene/selection/evidence questions. No UI artwork board is required because this is evidence correction only. The owner selected the focused current-route capture on 2026-11-14.

### OX-01f — Resolve the debug condition gap — DONE

**Objective/scope:** Resolve the installed OX-01R finding in the SG.11 storm/fallback debug replay: the supplied-empty 3:00 PM condition yields an unavailable event overlay while the center can display the 4:00 PM condition during the same selected hour. Establish an owner-approved condition and support rule for the 3:00–4:00 PM interval, then make the fixture, selected-event overlay, center readout, symbol, scene, and condition semantics agree without changing the exact selected instant or independently supported temperature and other facts. Keep OX-02's renderer-reachability trace separate.
**Depends on:** OX-01R, SG.11e.
**Exit:** The approved behavior and UI artwork boards define the supported condition, source time, and appearance at 3:00 PM, during the interval, and at 4:00 PM. The installed debug replay shows consistent condition claims, symbol, scene, and semantics throughout the interval, with exact selected time and independent fact support preserved. Record the scoped verification and any remaining unavailable diagnostic route.
**Evidence:** Cycle 136 installed state and interaction record `.codex/test-artifacts/136-ox01f-debug-condition-gap/README.md`, with paired PNG/XML captures; closeout `.codex/history/136-ox01f-debug-condition-gap.md` and archived plan `.codex/history/plans/136-ox01f-debug-condition-gap.md`.
**Slice board(s):** Product-owner-approved 2026-11-14 behavior board `.codex/concepts/OX-01f-condition-gap-behavior-board.md` and UI artwork board `.codex/concepts/OX-01f-condition-gap-ui-artwork-board.svg`; refreshed approval fingerprints are in cycle 136's plan. The owner selected the existing event label and a matching typed 4 PM event after the initial review.

### OX-02 — Trace the selected-instant pipeline — DONE

**Objective/scope:** Trace catalog facts to the visible frame. Classify the composition overload as primary catalog renderer, reading/state overloads as catalog fallbacks, and fixture/Time Lab renderers as previews. Establish each fallback's actual reachability from caller and state evidence; retain fallbacks until a separate consolidation slice has parity evidence.
**Depends on:** OX-01.
**Exit:** Source-backed selected-instant flow and a per-fallback record of caller, triggering state, source location, and verified or unverified reachability. Preview routes are classified separately. No fallback removal or consolidation.
**Evidence:** Cycle 138 source-trace evidence is recorded in `.codex/test-artifacts/138-ox02-selected-instant-pipeline/README.md` with the result-derived route-board package (`selected-instant-pipeline-result-board.dot`, `.svg`, and `.png`). Cycle closeout: `.codex/history/138-ox02-selected-instant-pipeline.md`; archived plan: `.codex/history/plans/138-ox02-selected-instant-pipeline.md`.
**Slice board(s):** Product-owner-approved 2026-11-14 behavior board `.codex/concepts/OX-02-selected-instant-pipeline-behavior-board.svg` with PNG preview, editable Graphviz source, and Markdown companion; package fingerprints are recorded in cycle 138's plan. It governs the selected-instant handoff, primary composition route, reading fallback, separate state-only overload, preview separation, reachability confidence, and no fallback removal. UI artwork is not applicable to this read-only trace scope; a scope change affecting visible output would require a UI artwork board before plan finalization. No additional constraints were stated.

**Read-only source reachability record (initial trace 2026-11-14; source anchors rechecked 2026-11-15):**

| Route | Caller and triggering state | Source location | Reachability |
|---|---|---|---|
| Composition (primary catalog) | `MainActivity` supplies `CatalogTimelineScenePresentation`; `CatalogTimeLabScreen` selects composition when it is retained. | `MainActivity.kt:240–248`; `CatalogTimeLabScreen.kt:104–120, 181–185`; `CatalogTimelinePresentation.kt:236–246`; `AtmosphericScene.kt:71–155` | Verified by static caller/state trace. |
| Reading fallback | The same catalog screen selects `SceneReading` when composition is filtered out. The filter excludes a weather-bearing composition if `timeline.scene == null`; the debug-only `sg2_null_weather` intent extra can force that null. | `CatalogTimeLabScreen.kt:104–120, 186–192`; `MainActivity.kt:156, 240–247, 382`; `CatalogTimelinePresentation.kt:151–156, 236–245` | Verified static debug path; runtime exercise unverified. |
| State-only fallback | The catalog screen selects `view.scene` only if both composition and reading are null. Its view-only overload passes both as null, but no production caller of that overload was found in `app/src/main/java` during this trace. | `CatalogTimeLabScreen.kt:93–103, 193–200`; `CatalogTimelinePresentation.kt:115–148, 454` | Public overload exists; production reachability unverified. |
| Fixture / Time Lab previews | Debug fixture branches and `TimeLabScreen` call `AtmosphericScene(input)`; they do not enter the catalog fallback branches. | `MainActivity.kt:219–230, 385–413, 415–433`; `TimeLabScreen.kt:134–142`; `AtmosphericScene.kt:42–52` | Verified static preview callers. |

**Ordered follow-up:** OX-02A records the separate consolidation scope. OX-02 itself removes no fallback.

### OX-02A — Consolidate catalog renderer fallbacks — DONE

**Objective/scope:** Resolve the reading and state-only catalog renderer fallbacks identified by OX-02. Use OX-02's caller and triggering-state record to decide which routes remain necessary, then consolidate only routes whose replacement preserves their observed behavior. Keep the composition renderer as the primary catalog route and keep fixture/Time Lab previews outside this slice. Do not remove an unverified route merely because no production caller was found.
**Depends on:** OX-02.
**Exit:** For each reading and state-only route, record its actual caller, triggering state, and keep/consolidate disposition. Before any removal, show parity at the same selected instant for supported, missing, and carried facts, source-valid time and disclosure, and the affected scene states; include scoped installed captures and direct interaction checks for visible changes. Record any unexercised route as unverified and retain it or give an evidence-backed reason for its disposition. Preserve the primary catalog renderer and separate preview entry points. Scoped verification results and limitations are explicit; no app-wide system acceptance is claimed.
**Cycle 140 outcome (2026-11-15):** The owner selected evidence-only closeout after matched installed captures showed rain streaks on the composition route but not the reading fallback at the same supported-rain instant. Keep both fallback routes; the scene-present state-only route remains unverified. No renderer changes or parity claim. Missing/carried comparisons and reading-route interaction were not performed.
**Evidence:** Cycle 140 targets `.codex/test-artifacts/140-ox02a-catalog-renderer-fallbacks/README.md` and `.codex/history/140-ox02a-catalog-renderer-fallbacks.md`.
**Slice board(s):** Product-owner-approved behavior package `.codex/concepts/OX-02A-catalog-fallbacks-behavior-board.dot`, `.svg`, `.png`, and `.md`, and UI artwork package `.codex/concepts/OX-02A-catalog-fallbacks-ui-artwork-board.svg`, `.png`, and `.md` (approved 2026-11-15; cycle 140 records file fingerprints). The packages map caller/state to route disposition and show supported, missing, carried, view-only no-scene, and unverified state-only visual states. Approval does not activate the cycle or authorize renderer removal.

### OX-02A-TESTS — Run focused catalog fallback acceptance checks — DONE

**Objective/scope:** Test duplicate of OX-02A using the connected device and `#DEBUG` build. Complete the OX-02A supported, missing, and eligible carried reading-fallback comparisons, including selected-time facts, source-time disclosure, scene output, and reading-route timeline interaction. Reuse existing debug replay catalogs; a test-only catalog may be added under the debug source set if an existing fixture cannot represent an acceptance state. Do not change production renderer behavior or claim app-wide acceptance.
**Depends on:** OX-02A.
**Exit:** On the connected Pixel 3 XL debug build, capture composition and reading routes at matched instants for supported rain, an unavailable condition with any supplied independent facts, and an eligible carried condition with its original source-valid time and disclosure. Record the exact catalog, selected instant, supplied facts, route trigger, visible scene/condition, selected-time readout, and capture paths. Perform a direct reading-route timeline selection check and record whether the selected instant remains correct. Recheck state-only route callers; retain that route and mark scene-present runtime appearance unverified if no actual debug caller exists. Record every mismatch and limitation; do not consolidate renderers or change production code in this test slice.
**Evidence:** `.codex/test-artifacts/141-ox02a-tests/README.md`; `.codex/history/141-ox02a-tests.md`; archived plan `.codex/history/plans/141-ox02a-tests.md`.
**Slice board(s):** Reuse the product-owner-approved OX-02A behavior and UI artwork packages from cycle 140 unchanged: `.codex/concepts/OX-02A-catalog-fallbacks-behavior-board.dot`, `.svg`, `.png`, and `.md`; `.codex/concepts/OX-02A-catalog-fallbacks-ui-artwork-board.svg`, `.png`, and `.md`. Their recorded 2026-11-15 approvals and fingerprints govern the duplicate route/state acceptance. No new visible output is proposed.

### OX-03 — Establish a single scene decision contract — DONE

**Objective/scope:** Make the existing semantic reading → First City composition boundary explicit enough for rendering to consume decisions rather than reinterpret weather. Align rain with the visible cloud base when the composition already has visible clouds; for eligible carried rain without a visible cloud decision, preserve the existing no-cloud scene and rain-field origin without inferring clouds. Scope is limited to this outcome.
**Depends on:** OX-02.
**Exit:** Tested source-of-truth decision boundary; both active catalog routes use the same composition decisions for covered conditions; visible-cloud rain begins at its cloud base; and eligible carried rain without a visible cloud decision preserves the existing no-cloud scene and rain-field origin. Do not infer cloud cover. Preserve exact selected time, independent facts, and source-time disclosure. Provide scoped proof or explicit recorded disposition; visual claims require installed evidence when applicable.
**Evidence:** Cycle 142 targets `.codex/test-artifacts/142-ox03-scene-decision-contract/README.md` and `.codex/history/142-ox03-scene-decision-contract.md`; archived plan target `.codex/history/plans/142-ox03-scene-decision-contract.md`.
**Slice board(s):** After installed evidence exposed carried rain with no visible cloud decision, the product owner selected the conditional rain-origin rule on 2026-11-15. The revised behavior package `.codex/concepts/OX-03-single-scene-decision-contract-behavior-board.dot`, `.svg`, `.png`, and `.md`, and UI artwork package `.codex/concepts/OX-03-first-city-composition-contract-ui-artwork-board.svg`, `.png`, and `.md`, were re-reviewed and reapproved on 2026-11-15; cycle 142 records each current package fingerprint. Cloud-origin placement applies when visible cloud decisions already exist. Eligible carried rain without visible clouds preserves the existing no-cloud scene and rain-field origin, without inferred clouds. Both routes use the same First City composition decisions and preserve exact selected time, independent facts, and source-time disclosure. Sun/Moon cue styling stays at baseline and outside review; retaining the fixed lunar crescent does not approve it as phase artwork. These decisions are an upstream seam for the proposed Scene Engine direction and Living Urban Park concept; approval does not adopt the draft spec, approve park artwork/readouts, or determine product role. Board approval does not activate the plan or authorize implementation.

### OX-04 — Protect scene truth and unknown states — DONE

**Objective/scope:** Prevent absent, stale, unsupported, or probability-only data from being rendered as confidently observed weather. This concerns faithful evidence propagation, not independent meteorological plausibility validation. Scope is limited to this outcome; the boards may propose a split or a changed boundary before approval.
**Depends on:** OX-03.
**Exit:** Evidence matrix with fixture-backed evidence (with tests only if authorized) and at least one visible unknown-state check. Provide the scoped proof or explicit recorded disposition; visual claims require installed evidence when applicable.
**Evidence:** Cycle 143 targets `.codex/test-artifacts/143-ox04-scene-truth/README.md` and `.codex/history/143-ox04-scene-truth.md`; archived plan target `.codex/history/plans/143-ox04-scene-truth.md`.
**Slice board(s):** Product-owner-approved 2026-11-16 behavior package `.codex/concepts/OX-04-scene-truth-behavior-board.dot`, `.svg`, `.png`, and `.md`; UI artwork package `.codex/concepts/OX-04-first-city-unknown-state-ui-artwork-board.svg`, `.png`, and `.md` is required for the visible unknown-state acceptance. Cycle 143's plan records approval and fingerprints. These boards govern the evidence contract and schematic First City states; the artwork is not installed evidence. Approval does not activate the plan or authorize implementation.

### OX-05 — Make depth ordering enforceable — DONE

**Objective/scope:** Prove the spec's absolute Background → Middle-Ground → Foreground rule in the existing city, retaining ordered sublayers within each group and preserving special effects semantics. The scene is a 2D view into the world selected by the current theme. Use a deterministic debug-only synthetic astronomy fixture to present the approved celestial and moderate-rain overlaps on the installed primary catalog composition. Its authored astronomy sidecar and presentation adapter are restricted to the exact debug dataset and stay outside canonical/provider recording semantics. Scope is limited to this outcome.
**Owner depth direction (2026-11-16, cycle 144 board review):** Outer space and stars form the far Background; the Sun precedes the Moon within Background, and the Moon may appear in front of the Sun. Nearer atmosphere and cloud/world layers may occlude the celestial field. The view follows Background → Middle-Ground → Foreground, with ordered sublayers within each group. This direction is recorded in the product-owner-approved boards; cycle 144 records the package fingerprints.
**Owner rain-art direction (2026-11-16, cycle 144 board review):** For moderate rain, a cloud-filled sky and the single rain field spanning the scene are appropriate. The OX-05 comparison varies only whether near buildings occlude that field.
**Owner cloud-art direction (2026-11-16, cycle 144 board review):** Moderate-rain cloud cover is composed of overlapping small-to-medium clouds. Cloud layers may occupy both Background and Middle-Ground; the cloud cover spans the scene above the rain field.
**Owner precipitation-depth selection (2026-11-16, cycle 144):** The owner selected option B: the single scene-wide precipitation field occupies Foreground and crosses in front of near buildings. Do not split it into near and distant particles.
**Depends on:** OX-03.
**Exit:** Focused ordering and fixture-projection assertions pass. On the installed primary catalog composition, capture the approved celestial-overlap state and moderate-rain state from the deterministic debug fixture, with its synthetic provenance label visible; no cross-depth inversion. The moderate-rain state shows overlapping small-to-medium cloud clusters across Background and Middle-Ground and a single scene-wide precipitation field in Foreground that draws in front of near buildings. Provide scoped proof or an explicit recorded disposition. Visual claims require installed evidence.
**Evidence:** Cycle 144 targets `.codex/test-artifacts/144-ox05-depth-ordering/README.md`, `.codex/history/144-ox05-depth-ordering.md`, and archived plan `.codex/history/plans/144-ox05-depth-ordering.md`.
**Slice board(s):** Product-owner-approved 2026-11-16 revised behavior package `.codex/concepts/OX-05-debug-astronomy-sidecar-behavior-board.dot`, `.svg`, `.png`, and `.md`; revised UI artwork package `.codex/concepts/OX-05-debug-astronomy-sidecar-ui-board.svg`, `.png`, and `.md`. The approved revision specifies the fixed debug-only fixture, authored-synthetic astronomy sidecar provenance, primary-route adapter and label, the exact celestial and moderate-rain review states, and the owner-directed world-layer order. Cycle 144 records the complete package fingerprints. The owner-selected option B remains: the single field is in Foreground and crosses in front of near buildings. The board package guides scope and acceptance; installed screenshots are still required for visual acceptance.

### OX-06 — Give scene elements semantic identity — DONE

**Objective/scope:** Identify meaningful objects independently of the draw function that happens to render them. Scope is limited to this outcome; the boards may propose a split or a changed boundary before approval.
**Depends on:** OX-05.
**Exit:** First City elements have testable identities/roles without imposing a universal element registry. Provide the scoped proof or explicit recorded disposition; visual claims require installed evidence when applicable.
**Evidence:** Cycle 145 `.codex/test-artifacts/145-ox06-semantic-identity/README.md` and `.codex/history/145-ox06-semantic-identity.md`; archived plan `.codex/history/plans/145-ox06-semantic-identity.md`.
**Slice board(s):** Product-owner-approved 2026-11-16 behavior package `.codex/concepts/OX-06-scene-element-identity-behavior-board.dot`, `.svg`, `.png`, and `.md`; UI artwork package `.codex/concepts/OX-06-first-city-semantic-identity-ui-artwork-board.svg`, `.png`, and `.md`. Cycle 145 records complete package fingerprints. The approved behavior board proposes First City-local identities/roles distinct from current draw passes and depth, including one cloud-cover identity across Background and Middle-Ground cloud passes. The artwork shows review-only callouts on unchanged day, night, and moderate-rain states. The boards guide scope and acceptance; approval does not finalize or activate the plan or authorize implementation.

### OX-18 — Render a second minimal world from the same weather truth — DONE

**Objective/scope:** Prove that a non-city scene can consume the shared scene model without copying First City's weather interpretation; use the smallest viable second composition, not an entire polished scene pack. Scope is limited to this outcome; the boards may propose a split or a changed boundary before approval.
**Depends on:** OX-06, OX-04.
**Exit:** Side-by-side minimal city and non-city compositions driven by the same catalog selection and semantic decisions, with no duplicated meteorological interpretation. Cloud/precipitation primitive extraction is not required for this early proof.
**Evidence:** `.codex/test-artifacts/146-ox18-minimal-second-world/README.md` and `.codex/history/146-ox18-minimal-second-world.md`; archived plan `.codex/history/plans/146-ox18-minimal-second-world.md`.
**Slice board(s):** Product-owner-approved 2026-11-16 behavior package `.codex/concepts/OX-18-render-a-second-minimal-world-from-the-same-weather-truth-behavior-board.dot`, `.svg`, `.png`, and `.md`; UI artwork package `.codex/concepts/OX-18-render-a-second-minimal-world-from-the-same-weather-truth-ui-board.svg`, `.png`, and `.md`. Cycle 146 records the complete package fingerprints and constraints. The behavior board governs one shared semantic weather-decision seam, exact selected-time and evidence meaning, and distinct world-specific compositions without copied meteorological interpretation. The artwork board shows the approved First City rain baseline beside a minimal open-landscape candidate; its panes are review-only and do not establish an in-app split-screen, scene picker, or product role for the second world. Approval clears the board gate but does not finalize or activate the plan or authorize implementation.

**Scene Engine pending-slice reconciliation (v4; merged 2026-11-18):** Preserve the completed OX-01 through OX-06 and OX-18 records, including OX-02A and OX-02A-TESTS, from `fix/scene-engine`. Replace only the unstarted OX tail beginning at the former `OX-07` heading with the v4 roadmap from `main`. Original pending OX IDs remain stable. Newly introduced OX-87–OX-98 are bounded follow-ups. OX-14 and OX-83 are intentionally `DEFERRED` with explicit re-entry conditions; the other v4 tail leaves were initially `PLANNED`. Their declared dependencies remain gates. The merge itself claimed no `NEXT`, `ACTIVE`, board approval, open cycle, release decision, or authority override.

**Reconciliation basis:** `OxygenWX_v3_LLM_Slop_PreAdoption_Audit.md` findings F1–F8 and all 80 per-slice dispositions. Reuse the completed OX-04/05/06/18 contract outcomes as recorded in their cycle evidence, prove a minimal real pack on existing First City/Open Landscape before Park polish, maintain independent Park art and commercial workstreams, preserve first-use weather correctness, and distinguish local platform, free Park and paid-channel readiness.

**Merged prefix:** OX-02, OX-02A, OX-02A-TESTS, OX-03 through OX-06, and OX-18 are `DONE` with their original closeout records intact.

**Owner sequencing decision (2026-11-18):** After the completed prefix and v4 tail were merged, the owner selected OX-23 as the sole global `NEXT`. Its direct dependencies OX-04, OX-05, OX-06, and OX-18 are `DONE`. Selection alone did not approve a board, open a cycle, or authorize implementation; later board approval and cycle intake are recorded below and in cycle 147.

**Established non-negotiables:** Weather place/catalog revision/exact selected instant, canonical projection and timeline/gesture ownership remain external to theme selection. The bundled free weather experience remains usable without entitlements. Data-only packages require manifest/capability/asset and resource validation before scene activation; canonical payload identity is distinct from archive transport identity or trusted origin. First valid hot swap preserves place/catalog/instant, no restart, no theme-triggered fetch, and atomic scene commit. Exact mural facts never invent missing data. Cloud output remains within the top 40% of the atmospheric scene viewport. These are scope constraints, not assertions that the app already implements each feature.

**Independent paths:** Minimal declaration and first executable substitution → real versioned build/validate/render/import/hot-swap proof; Living Urban Park composition, mural, camera and individually authored art states; optional Moon/Time Lab and evidence-triggered optimization; separate paid entitlement/channel path. Dedicated TEST slices assess core/local platform, free Park and paid launch independently. Fold viewport obligation remains pending actual device/emulator evidence or an explicit future owner authority decision; missing evidence is never a pass.

**Slice gates:** Record these slices before their boards exist as permitted by `docs/ROADMAP_SPECIFICATION.md`. Every future cycle still requires objective-specific behavior board and UI artwork board where visible output changes, approved by the product owner before final plan activation. Reuse prior accepted boards as evidence, not as automatic approval for new work. No unapproved tests, implementation or speculative optimization is authorized.

### OX-23 — Inventory the authorable scene-element matrix — DONE

**Objective/scope:** Inventory meaningful existing First City and Minimal Open Landscape scene objects with source paths and current identity, role, depth, draw-pass and weather-input ownership. Mark candidate authoring fields as required-now or consumer-deferred. This is evidence intake, not a new universal registry.
**Depends on:** OX-04, OX-05, OX-06, OX-18.
**Exit:** A source-linked matrix identifies the actual objects needed for first asset substitution, the completed OX-05/OX-06/OX-18 contracts being reused, and explicit deferred fields. No code or visual change.
**Evidence:** Source-linked matrix `.codex/test-artifacts/147-ox23-scene-element-matrix/scene-element-matrix.md`, verification record `.codex/test-artifacts/147-ox23-scene-element-matrix/README.md`, and closeout `.codex/history/147-ox23-scene-element-matrix.md`; archived plan `.codex/history/plans/147-ox23-scene-element-matrix.md`.
**Slice board(s):** Product-owner approved 2026-11-18 objective-specific behavior/contract board `.codex/concepts/OX-23-scene-element-matrix-behavior-board.md`, with DOT source and SVG/PNG renders at the same stem; no additional constraints stated. Cycle 147 records package fingerprints. UI artwork does not apply to this no-visual-change slice.

**Owner sequencing decision (2026-11-18):** The owner requested `oxygen-plan-next-slice OX-34` after OX-23 closed. OX-34 is the sole global `NEXT`; OX-23, OX-05, and OX-06 are `DONE`. Board preparation and cycle intake do not approve the board or authorize implementation.

### OX-34 — Type scene identities, roles and ordered depth — DONE

**Objective/scope:** Introduce the smallest immutable scene-local declaration for identity, semantic role, depth and order needed by one replaceable object. Adapt rather than replace OX-06 identities; avoid global element registries.
**Depends on:** OX-23, OX-05, OX-06.
**Exit:** A concrete existing-world object and a multi-pass object are represented by the declaration without changing baseline pass ordering; no universal graph executor is introduced.
**Evidence:** Cycle 148 targets `.codex/test-artifacts/148-ox34-scene-declaration/README.md`, `.codex/history/148-ox34-scene-declaration.md`, and archived plan `.codex/history/plans/148-ox34-scene-declaration.md`. Do not claim unperformed checks.
**Slice board(s):** Product-owner-approved 2026-11-18 behavior package `.codex/concepts/OX-34-scene-declaration-behavior-board.dot`, `.svg`, and `.png`; cycle 148 records fingerprints. The board scopes an immutable First City-local declaration using existing OX-06 identities and OX-05 pass depth/order, with `CANOPY` and two-pass `CLOUD_COVER` as examples. UI artwork does not apply because this slice preserves visible output. Approval clears the board gate but does not activate implementation.

### OX-35 — Define logical element geometry and anchors — DONE

**Objective/scope:** Add bounded logical position/anchor/bounds or transform semantics only where required to position a replaceable object. Defer arbitrary 3D transforms and viewport camera logic.
**Depends on:** OX-34.
**Exit:** One scene element can be positioned and its transformed bounds determined consistently from its authored declaration; baseline scene remains visually unchanged.
**Evidence:** Cycle 149 targets `.codex/test-artifacts/149-ox35-element-geometry/README.md`, `.codex/history/149-ox35-element-geometry.md`, and archived plan `.codex/history/plans/149-ox35-element-geometry.md`. Do not claim unperformed checks.
**Slice board(s):** Product-owner-approved 2026-11-18 behavior package `.codex/concepts/OX-35-element-geometry-behavior-board.dot`, `.svg`, and `.png`; cycle 149 records package fingerprints. UI artwork does not apply because visible output must remain unchanged.

### OX-36 — Define weather-input slots and unknown-state fallback — DONE

**Objective/scope:** Define the minimum typed element-input boundary for the existing shared SceneWeatherDecision, preserving supplied, carried and unavailable meaning; forbid provider interpretation in pack assets or scene elements.
**Depends on:** OX-34, OX-04, OX-18.
**Exit:** One supported and one unavailable existing scene input are resolved without inventing evidence, with the exact interpretation owner named.
**Evidence:** Cycle 150 targets `.codex/test-artifacts/150-ox36-weather-input-slots/README.md`, `.codex/history/150-ox36-weather-input-slots.md`, and archived plan `.codex/history/plans/150-ox36-weather-input-slots.md`. Do not claim unperformed checks.
**Slice board(s):** Product-owner-approved 2026-11-18 behavior package `.codex/concepts/OX-36-weather-input-slots-behavior-board.dot`, `.svg`, and `.png`; cycle 150 records all package fingerprints. UI artwork does not apply because the approved scope preserves visible output. Board approval does not activate implementation.

### OX-38 — Adapt one existing world to the minimum declaration — DONE

**Objective/scope:** Introduce a thin definition-to-renderer adapter for one existing First City object/path while preserving all unrelated First City drawing code and weather decisions. Do not migrate both worlds or optional data/hit metadata.
**Depends on:** OX-34, OX-35, OX-36.
**Exit:** A selected-instant First City rendering path reads one declared object while installed baseline visuals, draw order and weather truth stay unchanged; untouched objects remain on their existing path.
**Evidence:** Cycle 151 targets `.codex/test-artifacts/151-ox38-first-city-adapter/README.md` and `.codex/history/151-ox38-first-city-adapter.md`. Do not claim unperformed checks.
**Slice board(s):** Product-owner-approved 2026-11-18 behavior package `.codex/concepts/OX-38-first-city-canopy-adapter-behavior-board.dot`, `.svg`, and `.png`; cycle 151 records package fingerprints. UI artwork does not apply because visible output is unchanged. Approval does not activate implementation.

**Owner sequencing decision (2026-11-18):** The owner selected OX-24 for `oxygen-plan-next-slice` after OX-38 closed. OX-24 is the sole global `NEXT`; focused slice-specific tests are authorized. The owner clarified that the two scoped installed before/after captures required by the exit are visual evidence, with no device test cases or broader system/device matrix. Board preparation and cycle intake do not authorize implementation.

### OX-24 — Swap one scene asset through definition data — DONE

**Objective/scope:** Substitute one renderer-compatible asset from scene definition data in the first world, without edits to the weather interpreter or copied world renderer.
**Depends on:** OX-38.
**Exit:** Installed before/after captures show a changed asset using the same scene-local element identity, depth and position; restoring the original is an authored choice, not a renderer edit.
**Evidence:** Cycle 152 records the focused test, the two matched fixed-instant installed captures, restoration check, and limits in `.codex/test-artifacts/152-ox24-scene-asset-swap/README.md`; closeout is `.codex/history/152-ox24-scene-asset-swap.md`.
**Slice board(s):** Product-owner-approved 2026-11-18 behavior package `.codex/concepts/OX-24-scene-asset-swap-behavior-board.dot`, `.svg`, `.png`, and UI artwork package `.codex/concepts/OX-24-scene-asset-swap-ui-board.svg`, `.png`. Cycle 152 records fingerprints. The boards constrain the substitution to the First City CANOPY path, preserving weather truth, identity, pass depth, geometry, and unrelated layers. Approval does not activate implementation.

**Owner sequencing decision (2026-11-18):** The owner selected OX-92 for `oxygen-plan-next-slice` after OX-24 closed. OX-92 is the sole global `NEXT`; focused slice-specific tests are authorized. System and device tests are out of scope. Board preparation and cycle intake do not authorize implementation.

### OX-92 — Reuse the thin scene adapter in the minimal second world — DONE

**Objective/scope:** Apply the same minimum authored identity/geometry/input contract to one existing Minimal Open Landscape object. Do not require the Park, a generalized executor or artwork parity beyond the chosen object.
**Depends on:** OX-38, OX-18.
**Exit:** First City and Minimal Open Landscape each consume the same declaration shape for at least one comparable capability, with shared selected-instant weather decisions and unmodified critical forecast access.
**Evidence:** `.codex/test-artifacts/153-ox92-second-world-adapter/README.md`; closeout `.codex/history/153-ox92-second-world-adapter.md`; archived plan `.codex/history/plans/153-ox92-second-world-adapter.md`.
**Slice board(s):** Product-owner-approved 2026-11-18 objective-specific behavior package `.codex/concepts/OX-92-second-world-adapter-behavior-board.dot`, `.svg`, and `.png`; cycle 153 records its fingerprints. The board proposes one existing Open Landscape tree group as the adapter target while preserving baseline appearance and shared weather decisions. UI artwork does not apply because visible output remains unchanged. Approval does not activate implementation.

**Owner sequencing decision (2026-11-18):** The owner selected OX-41 for `oxygen-plan-next-slice` after OX-92 closed. OX-41 is the sole global `NEXT`; OX-23 and OX-35 are `DONE`. Focused slice-specific tests are authorized; system and device tests are out of scope. Selection does not approve boards or authorize implementation.

### OX-41 — Decide the park role and composition landmarks — DONE

**Objective/scope:** Record an explicit owner decision whether the Living Urban Park is the bundled free default or a bundled selectable world, and approve a coarse composition map for the entrance, curved path, mural wall, vegetation, skyline and streetcar shelter. Reuse provided reference artwork; do not presume an already-approved UI board.
**Depends on:** OX-23, OX-35.
**Exit:** The owner-approved role and labeled composition board identify required/optional landmarks, default/free access and the reference-state scope. No visual acceptance or implementation is claimed.
**Evidence:** Cycle 154 targets `.codex/test-artifacts/154-ox41-park-role-composition/` and `.codex/history/154-ox41-park-role-composition.md`; do not claim unperformed checks.
**Slice board(s):** Product-owner-approved 2026-11-18 behavior/contract package `.codex/concepts/OX-41-park-role-composition-behavior-board.dot`, `.svg`, and `.png`; cycle 154 records package fingerprints. UI artwork does not apply because this decision slice changes no app output. Approval does not activate implementation.
**Owner role decision (2026-11-18):** The Living Urban Park is the bundled free default (board option A). First City and Open Landscape remain available as other bundled worlds. This records product intent; it does not change the current app default or implement switching.

**Owner sequencing decision (2026-11-18):** The owner selected OX-19 for `oxygen-plan-next-slice` after OX-41 closed. OX-19 is the sole global `NEXT`; OX-92 and OX-18 are `DONE`. Focused slice-specific tests are authorized; system and device tests are out of scope. Selection does not approve boards or authorize implementation.

### OX-19 — Separate scene choice from weather location and selected time — DONE

**Objective/scope:** Make world selection independent of place, active catalog revision and exact selected instant, using the two already bundled existing worlds. No Park, local pack storage, payment or Settings needed.
**Depends on:** OX-92, OX-18.
**Exit:** In-session switch between bundled First City and Open Landscape keeps place, catalog revision, precise instant and forecast behavior unchanged, with no switch-triggered fetch or process/Activity restart.
**Evidence:** Cycle 155 targets `.codex/test-artifacts/155-ox19-scene-choice-independence/` and `.codex/history/155-ox19-scene-choice-independence.md`; do not claim unperformed checks.
**Slice board(s):** Product-owner-approved 2026-11-18 behavior package `.codex/concepts/OX-19-scene-choice-behavior-board.dot`, `.svg`, `.png`, and UI artwork `.codex/concepts/OX-19-scene-choice-ui-board.svg`; cycle 155 records fingerprints. The approved proposal adds a World control above the selected-place readout and a two-world chooser on the active catalog screen. Board approval does not activate implementation.

### OX-20 — Define non-executable pack identity and manifest version — DONE

**Objective/scope:** Define only the non-executable package identity, manifest version, world-definition reference and supported engine compatibility needed to describe existing First City/Open Landscape examples. No public editor or downloadable code.
**Depends on:** OX-19, OX-92.
**Exit:** One bounded versioned manifest schema has explicit valid/invalid examples and can name an existing authored world without meteorological interpretation or a Park dependency.
**Evidence:** Cycle 156 contract review and verification are recorded in `.codex/test-artifacts/156-ox20-pack-identity-manifest/`; closeout is `.codex/history/156-ox20-pack-identity-manifest.md`.
**Slice board(s):** Product-owner-approved 2026-11-19 behavior/contract package `.codex/concepts/OX-20-pack-identity-manifest-behavior-board.dot`, `.svg`, and `.png`; cycle 156 records fingerprints. UI artwork does not apply because this contract slice changes no visible app output. Approval does not activate implementation.

**Owner sequencing decision (2026-11-19):** The owner selected OX-20 for `oxygen-plan-next-slice` after OX-19 closed. OX-19 and OX-92 are `DONE`. Board preparation and cycle intake do not approve the board or authorize implementation.

### OX-51 — Define assets and integrity references for scene packs — DONE

**Objective/scope:** Define relative, pack-root-confined asset references and supported asset/font types required by one real variant. Establish missing/mismatched digest outcomes and define which layer owns resource-size and path limits; do not pick arbitrary thresholds before runtime evidence.
**Depends on:** OX-20, OX-24.
**Exit:** A real example resolves every asset inside its pack root; escaped/absolute paths, unsupported asset types and missing/digest-mismatched resources have explicit reject dispositions.
**Evidence:** Cycle 157 targets `.codex/test-artifacts/157-ox51-pack-assets-integrity/README.md` and `.codex/history/157-ox51-pack-assets-integrity.md`; no evidence is claimed yet.
**Slice board(s):** Product-owner-approved behavior/contract package on 2026-11-19: `.codex/concepts/OX-51-pack-assets-integrity-behavior-board.dot`, `.svg`, `.png`, and `.md`; cycle 157 records fingerprints. The board governs the asset-reference fields, closed OX-20 manifest v1 boundary, canonical pack-root-confined paths and symlink rejection, exact-byte SHA-256, the OX-24 PNG example, and OX-52/OX-91 limit ownership. UI artwork does not apply because this contract/documentation slice does not change visible output. Approval does not authorize implementation.

**Owner sequencing decision (2026-11-19):** After OX-20 and OX-24 closed, the owner selected OX-51 as the sole global `NEXT` for cycle 157 planning. Focused slice-specific tests are authorized. This selection starts board preparation; it does not approve the board or authorize implementation.

### OX-52 — Define renderer capability compatibility and safe rejection — DONE

**Objective/scope:** Define the bounded data-only trust boundary and versioned renderer capability policy. Required unknown capabilities reject; approved optional capabilities have an explicit omit/default policy. Reject executable payloads and record where decode, resource, extraction and memory budgets will be enforced. Content integrity is distinct from trusted origin and entitlement.
**Depends on:** OX-20, OX-51, OX-36.
**Exit:** A version/capability/trust matrix names allowed resource classes, rejection of unsafe or unsupported constructs and ownership of finite import/load budgets; free bundled scene is not entitlement-gated.
**Evidence:** `.codex/test-artifacts/158-ox52-renderer-capability-trust/README.md`; cycle closeout history `.codex/history/158-ox52-renderer-capability-trust.md`.
**Slice board(s):** Product-owner-approved 2026-11-19 behavior/contract package `.codex/concepts/OX-52-renderer-capability-trust-behavior-board.dot`, `.svg`, `.png`, and `.md`; cycle 158 records package fingerprints. The board constrains the OX-20 v1 closed boundary, separately versioned renderer policy, explicit optional fallbacks and fail-closed unknowns, declarative-only payloads with the evidence-backed PNG resource, integrity/origin/entitlement separation, and finite budget ownership across OX-26/OX-91/OX-57/OX-55. It leaves future manifest field spelling to OX-53 and does not expose internal Kotlin names as pack IDs. UI artwork does not apply because the slice changes no visible output. Approval does not authorize implementation.

**Owner sequencing decision (2026-11-19):** After OX-51 closed, the owner selected OX-52 as the sole global `NEXT` for cycle 158 planning. Focused slice-specific tests are authorized; system and device tests are out of scope. Board preparation does not approve the board or authorize implementation.

### OX-53 — Finalize two evidence-based example pack manifests — DONE

**Objective/scope:** Provide two minimal complete, evidence-based manifest examples using the existing First City and Open Landscape or an asset variant; no Park assets, mural or inspector actions required.
**Depends on:** OX-52, OX-92, OX-24.
**Exit:** Both examples identify manifest, version, definitions, compatible render capabilities and relative assets sufficient for a first real pack-builder proof; unresolved optional features remain deferred.
**Evidence:** `.codex/test-artifacts/159-ox53-example-pack-manifests/README.md` records the focused verification and limits. Cycle history is `.codex/history/159-ox53-example-pack-manifests.md`; archived plan is `.codex/history/plans/159-ox53-example-pack-manifests.md`.
**Slice board(s):** Product-owner-approved behavior/contract package on 2026-11-19: `.codex/concepts/OX-53-example-pack-manifests-behavior-board.dot`, `.svg`, `.png`, and `.md`. It governs two First City asset variants (baseline and olive), preservation of the four-field OX-20 identity envelope under a new manifest version, the renderer-policy and asset-reference fields, and required capability ID `first-city.canopy.image-png` tied to the evidenced path. No additional constraints were stated. UI artwork does not apply because this contract/example slice does not change visible output.

**Owner sequencing decision (2026-11-19):** After OX-52 closed, the owner requested `oxygen-plan-next-slice` for OX-53. OX-53 is the sole global `NEXT` for cycle 159 planning. Focused slice-specific tests are authorized; system and device tests are out of scope. Selection does not approve the board, finalize a plan, or authorize implementation.

### OX-30 — Build one versioned declarative scene-pack artifact — DONE

**Objective/scope:** Implement a developer-facing local build operation converting one source manifest and its approved assets into one self-contained, non-executable pack. No app installation, downloader or storefront.
**Depends on:** OX-53.
**Exit:** One documented invocation produces a versioned pack artifact with the expected manifest and asset payload; validation failures have a readable build result.
**Evidence:** Cycle 160 closeout `.codex/history/160-ox30-scene-pack-builder.md`; actual artifact `.codex/test-artifacts/160-ox30-scene-pack-builder/first-city-canopy-baseline-v2.zip`; execution results `.codex/test-artifacts/160-ox30-scene-pack-builder/README.md`.
**Slice board(s):** Product-owner-approved behavior/contract package on 2026-11-19: `.codex/concepts/OX-30-scene-pack-builder-behavior-board.dot`, `.svg`, `.png`, and `.md`; cycle 160 records package fingerprints. The board governs one local declarative artifact from the OX-53 First City baseline source, source validation and readable build results, with runtime import/activation and pack-content identity left to later slices. UI artwork does not apply because this developer-facing build operation changes no visible app output. Approval does not authorize implementation.

**Owner sequencing decision (2026-11-19):** The owner selected OX-30 for `oxygen-plan-next-slice` after OX-53 closed. OX-53 is the direct DONE dependency; OX-52, OX-92, and OX-24 are DONE inputs through OX-53. Focused slice-specific tests are authorized; system and device tests are out of scope. Selection and cycle intake do not approve the board or authorize implementation.

### OX-54 — Prove reproducible pack builds and a distinct variant — DONE

**Objective/scope:** Prove repeatable builds from identical source inputs and define exactly one canonical content-identity rule (payload digest versus archive/transport digest explicitly distinguished). The builder, future validator and installer must use that same rule; variant style proof may be deferred if unrelated to identity.
**Depends on:** OX-30.
**Exit:** Two builds from identical documented baseline inputs have the same canonical content identity, while the supported OX-53 olive variant has a different identity. The content-digest rule, reproducible inputs/versions, and archive-metadata treatment are documented; future reader/installer contracts consume that same identity definition.
**Evidence:** Cycle 161 targets `.codex/test-artifacts/161-ox54-reproducible-pack-builds/` and `.codex/history/161-ox54-reproducible-pack-builds.md`; archived plan target `.codex/history/plans/161-ox54-reproducible-pack-builds.md`. Do not claim unperformed checks.
**Slice board(s):** Product-owner-approved 2026-11-19 behavior/contract package `.codex/concepts/OX-54-reproducible-pack-builds-behavior-board.dot`, `.svg`, `.png`, and `.md`. It governs a domain-versioned SHA-256 over sorted canonical member paths and exact declared payload bytes, excluding ZIP metadata; repeated baseline builds must match and the OX-53 olive variant must differ. It keeps `packId`, per-asset digest, payload identity, and archive-byte digest separate, and hands the same rule to future validator/installer contracts. No additional constraints were stated. UI artwork does not apply because this build-contract slice changes no visible app output.

**Owner sequencing decision (2026-11-19):** After OX-30 closed, the owner requested `oxygen-plan-next-slice` for OX-54. OX-54 is the sole global `NEXT` for cycle 161 planning. Focused slice-specific tests are authorized; system and device tests are out of scope. Selection and cycle intake did not approve the board; the owner subsequently approved the recorded behavior package. Plan finalization remains subject to review and does not authorize implementation.

**Owner sequencing decision (2026-11-19):** The owner selected OX-26 as the sole global `NEXT` after OX-54 closed. OX-30, OX-52, and OX-54 are DONE. Focused slice-specific tests are authorized; system and device tests are out of scope. Selection starts cycle 162 planning; it does not approve the board or authorize implementation.

### OX-26 — Decode one generated pack manifest into a typed result — DONE

**Objective/scope:** Parse and validate manifest structure, identity, version, required renderer capability IDs, and canonical relative asset-path syntax from a real locally built data-only artifact. Map noncanonical path syntax to `INVALID_MANIFEST`. OX-91 owns filesystem-dependent path resolution, pack-root confinement, symlink checks, and resource inspection. Do not activate or import a pack.
**Depends on:** OX-30, OX-52, OX-54.
**Exit:** The real generated manifest yields a typed decoded/accepted result; malformed or version-incompatible manifests yield a bounded rejection without executing pack code.
**Evidence:** Cycle 162 targets `.codex/test-artifacts/162-ox26-decode-pack-manifest/README.md` and `.codex/history/162-ox26-decode-pack-manifest.md`. Do not claim unperformed checks.
**Slice board(s):** Product owner approved the objective-specific behavior/contract package on 2026-11-19: `.codex/concepts/OX-26-pack-manifest-decoder-behavior-board.dot`, `.svg`, `.png`, and `.md`; cycle 162 records current fingerprints. The board governs bounded manifest-v2 decoding from the real OX-30 artifact, typed acceptance or bounded rejection, finite input/structure work, and handoff of resource inspection and path enforcement to OX-91. UI artwork is not applicable because decoding changes no visible output. Approval does not authorize implementation.

**Owner scope decision (2026-11-19):** OX-26 validates canonical relative path syntax from the OX-51 asset-reference contract and maps violations to `INVALID_MANIFEST`; OX-91 retains path resolution, root confinement, symlink checks, and resource inspection. The approved board package is unchanged; the plan treats lexical syntax as manifest field-value validation and keeps filesystem checks outside OX-26.

**Owner sequencing decision (2026-11-20):** After OX-26 closed, the owner selected OX-91 as the sole global `NEXT` for cycle 163 planning. OX-26, OX-51, OX-52, and OX-54 are DONE. Focused slice-specific tests are authorized; system and device tests are out of scope. Selection starts board preparation and does not approve the board or authorize implementation.

### OX-91 — Validate referenced pack resources before scene activation — DONE

**Objective/scope:** Inspect a generated pack against the approved resource/trust policy: confined relative paths, allowed asset types, content identity/digest, finite resource budgets and required capability availability. Keep package validation separate from installer and entitlement.
**Depends on:** OX-26, OX-51, OX-52, OX-54.
**Exit:** A valid generated pack yields one validated artifact/asset set; deliberate path escape, unsupported resource, oversized input or mismatched content are rejected before any scene activation, with no partial asset state.
**Evidence:** Cycle 163 execution evidence is preserved in `.codex/test-artifacts/163-ox91-pack-resource-validation/README.md`, including the generated baseline and olive packs, builder outputs, focused validator test output, and bounded ZIP/identity inspection; closeout `.codex/history/163-ox91-pack-resource-validation.md`; archived plan `.codex/history/plans/163-ox91-pack-resource-validation.md`.
**Slice board(s):** Product-owner approved the four-file behavior package on 2026-11-20: `.codex/concepts/OX-91-pack-resource-validation-behavior-board.dot`, `.svg`, `.png`, and `.md`; cycle 163 records its fingerprints. The companion Markdown records the approval and the contextual status wording retained in the rendered board. The package governs exact declared-member validation, pack-root confinement and symlink rejection, registered-media validation, the 1.5 MiB per-resource and aggregate byte caps, exact-byte OX-51 digest checks, and recomputed/returned OX-54 identity before publishing one complete validated asset set. UI artwork is not applicable because the slice changes no visible output. Approval does not activate the slice.

### OX-55 — Instantiate a validated pack in the existing renderer — DONE

**Objective/scope:** Instantiate one actually built and validated data-only pack with the existing in-app renderer capabilities and shared selected-time weather. No Park, entitlement, Settings or new meteorological interpreter.
**Depends on:** OX-91, OX-19, OX-92.
**Exit:** An installed device capture of a real loaded package shows an alternate authored world/variant under the same selected time, place and catalog as the bundled scene; unsupported renderer requirements do not silently execute.
**Evidence:** Cycle 164 installed comparison, focused checks, measurement, and limits are in `.codex/test-artifacts/164-ox55-pack-renderer/README.md`; closeout is `.codex/history/164-ox55-pack-renderer.md`.
**Slice board(s):** Product owner approved the behavior package `.codex/concepts/OX-55-pack-renderer-behavior-board-v2.dot`, `.svg`, `.png`, and `.md` on 2026-11-20 after review. It records validation-build-only visibility and the deterministic measured 8 MiB candidate gate; cycle 164 records its current package fingerprints and refreshed approval record. The former v1 behavior package is preserved for audit and superseded in the current roster. The UI artwork `.codex/concepts/OX-55-pack-renderer-ui-board.svg` and `.md` calls out the lower-foliage shift from green to muted olive and omits yellow dotted rectangles. The owner selected and approved a focused revision to both packages on 2026-11-20: a debug-only bundled BASELINE proof choice supplies the comparison while normal First City keeps its existing OLIVE drawable. Cycle 164 records the revised package fingerprints and installed evidence.

**Owner sequencing decision (2026-11-20):** The owner selected OX-55 for cycle 164 planning after OX-91 closed. OX-91, OX-19, and OX-92 are DONE. Focused slice-specific tests are authorized; other test scopes require separate approval. Selection starts board preparation and does not approve boards or authorize implementation.

### OX-31 — Define the app-managed installed-pack catalog — DONE

**Objective/scope:** Define the application-managed installed-theme catalog abstraction for built-in free themes and compatible local packs, including stable ID/version, display name and validity status. No global filesystem scan, purchase provider or Settings UI.
**Depends on:** OX-55, OX-20.
**Exit:** Catalog queries represent the never-removable bundled free world and known compatible/incompatible app-owned entries distinctly, independent of weather interpretation.
**Evidence:** Execution and manual contract review are recorded in `.codex/test-artifacts/165r-ox31-installed-pack-catalog/README.md`; cycle closeout is `.codex/history/165r-ox31-installed-pack-catalog.md`; archived plan is `.codex/history/plans/165r-ox31-installed-pack-catalog.md`.
**Slice board(s):** Product owner approved the objective-specific behavior/contract package on 2026-11-20: `.codex/concepts/OX-31-installed-pack-catalog-behavior-board.dot`, `.svg`, `.png`, and `.md`. Cycle 165r records SHA-256 fingerprints for each file. The board covers bundled and app-owned catalog entries, compatibility validity, scope boundaries, and the version question resolved by the owner decision below. The owner confirmed approval applies to this exact package; the companion Markdown's pending-status line is stale, and the approved files remain unchanged. The companion also describes the OX-41 default-role decision as future, while the current OX-41 record is DONE; OX-31 follows the recorded decision and makes no new default choice. UI artwork is not applicable because the approved scope has no visible output change.
**Owner catalog contract decisions (2026-11-20):** A catalog-entry version identifies the installed theme content/release revision stored in app-managed metadata; it is distinct from manifest schema, engine compatibility, renderer policy, and exact-byte identity. The app-managed value is opaque and has no ordering claim. The bundled-free version is explicit app-managed metadata supplied to the catalog composer; OX-31 defines no concrete Park revision while its content remains future work. OX-41 already records the Living Urban Park as the bundled free default; OX-31 represents that existing role without changing current scene selection or making a new default choice.
**Sequence note (2026-11-20):** OX-31 completed the first prerequisite in the ordered OX-31 → OX-57 → OX-32 path that enables OX-56’s preserved installed-package recovery trigger. OX-57 is the next slice for board and plan preparation; its board remains pending and this status does not activate implementation.

**Owner cycle decision (2026-11-20):** Plan OX-31 under the requested 165r cycle identifier after cycle 165 closed with OX-56 BLOCKED. OX-31 was the sole NEXT slice at planning; the next standard numeric cycle remains 166.

### OX-57 — Install one validated local pack atomically — DONE

**Objective/scope:** Import one validated data-only package through a developer/device-local path into app-owned storage using staged write and atomic catalog activation. Enforce pack-root path confinement, allowed resource types and bounded extraction/memory rules before commit; failed replacement retains the prior valid scene.
**Depends on:** OX-31, OX-91.
**Exit:** On device, a valid generated artifact becomes selectable in the installed catalog. A deliberately invalid/oversized/escaped package or interrupted import leaves no partial install or displaced previously valid package; weather data is unchanged.
**Evidence:** Cycle 166 targets `.codex/test-artifacts/166-ox57-atomic-pack-install/README.md` and `.codex/history/166-ox57-atomic-pack-install.md`; archived plan target `.codex/history/plans/166-ox57-atomic-pack-install.md`. These are planning targets, not completed evidence.
**Slice board(s):** Product owner approved the objective-specific behavior/contract package on 2026-11-20: `.codex/concepts/OX-57-atomic-pack-install-behavior-board.dot`, `.svg`, `.png`, and `.md`; cycle 166 records SHA-256 fingerprints for each file. The package covers the developer-only local `File` handoff with no visible picker, explicit app-managed display name and opaque content/release version distinct from `packId` and OX-54 identity, bounded private staging and atomic registration, and the OX-91/OX-55 compatibility and decode boundary. UI artwork does not apply. The owner-approved numeric install limits are recorded in the FINAL cycle 166 plan; plan finalization does not activate the slice or authorize implementation.

**Owner sequencing decision (2026-11-20):** After cycle 165r closed OX-31 as DONE, the owner selected OX-57 as the sole global `NEXT` for cycle 166 board and plan preparation. OX-31 and OX-91 are DONE. The owner approved the exact behavior board package on 2026-11-20; at that point, the bounded plan remained in DRAFT pending budget review. Selection and board approval do not activate the slice or authorize implementation.

**Owner budget decision (2026-11-21):** The owner approved OX-57's evidence-backed inclusive limits recorded in `.codex/plans/166-ox57-atomic-pack-install.md`: 64 materialized filesystem nodes per generation; 1,605,632 expanded-generation bytes; 1,638,400 candidate-plus-commit bytes; 3,244,032 same-pack replacement-peak bytes; and 1,622,016 package-specific working bytes. Cycle 166 is finalized at REVIEW and remains PLANNED; activation and implementation are not authorized by this decision.

### OX-32 — Hot-swap one installed theme during a running session — DONE

**Objective/scope:** Atomically switch an active bundled/free scene to a validated locally installed pack and back in the same Activity/process, without touching active weather location, catalog revision, exact selected instant, currently displayed facts or timeline gesture ownership; no switch-triggered forecast fetch. Prove this on the first implemented hot swap, not a later remediation slice.
**Depends on:** OX-57, OX-19, OX-55.
**Exit:** Installed free → alternate → free evidence proves visible scene change without Activity/process restart, weather-place/catalog/selected-instant mutation, new switch-triggered fetch or timeline/gesture regression; activation never leaves half of two scenes visible.
**Evidence:** Cycle 167 targets `.codex/test-artifacts/167-ox32-installed-theme-hot-swap/README.md` and `.codex/history/167-ox32-installed-theme-hot-swap.md`; do not claim unperformed checks.
**Slice board(s):** Product-owner approved both packages on 2026-11-21: behavior `.codex/concepts/OX-32-installed-theme-hot-swap-behavior-board.dot`, `.svg`, `.png`, and `.md`; UI artwork `.codex/concepts/OX-32-installed-theme-hot-swap-ui-board.svg`, `.png`, and `.md`. Cycle 167 records each file fingerprint. The behavior board governs a same-process free → installed-compatible-pack → free transition, OX-55 candidate preparation and atomic activation, weather/timeline invariants, and explicit exclusions. The artwork uses the existing validation-build World chooser and shows bundled, chooser, installed, and returned-free states. Approval does not finalize or activate the plan.

**Owner sequencing decision (2026-11-21):** After OX-57 closed DONE, the owner explicitly selected OX-32 as the sole global `NEXT` for cycle 167 planning. OX-57, OX-19, and OX-55 are DONE. Selection does not approve the required boards, finalize the plan, activate the slice, or authorize implementation.

### OX-56 — Recover safely from failed pack resolution — DONE

**Objective/scope:** Fail safely at scene resolution for a missing or invalid already referenced package, choosing the current bundled First City baseline without mutating forecast state. Import-time rejections are owned by OX-91/OX-57.
**Depends on:** OX-55, OX-91, OX-32.
**Exit:** A scoped device-local resolution failure leaves the bundled First City baseline, exact selected weather and timeline operational with no partial scene commit or process failure.
**Evidence:** Cycle 168 targets `.codex/test-artifacts/168-ox56-pack-resolution-recovery/README.md` and `.codex/history/168-ox56-pack-resolution-recovery.md`; the prior BLOCKED attempt is preserved in `.codex/test-artifacts/165-ox56-pack-resolution-recovery/` and `.codex/history/165-ox56-pack-resolution-recovery.md`.
**Slice board(s):** Product-owner-approved behavior package on 2026-11-20: `.codex/concepts/OX-56-pack-resolution-recovery-behavior-board.dot`, `.svg`, `.png`, and `.md`; approved UI artwork package: `.codex/concepts/OX-56-pack-resolution-recovery-ui-board.svg`, `.png`, and `.md`. Cycle 165 records SHA-256 fingerprints for every package file. The behavior board limits recovery to previously referenced packages missing or invalid at resolution, preserves the OX-91/OX-55 boundaries and forecast state, and selects the complete bundled First City baseline. The artwork uses the existing World control to show `World: First City`; the owner approved that as sufficient feedback, with no cause text, banner, dialog, or blocking state. Chicago and Friday 2:37 PM are reference-capture values, not fixed forecast inputs. The owner-selected First City fallback does not revise OX-41's future Living Urban Park free-default role.

**Execution outcome (2026-11-21):** The owner invoked `$oxygen-execute-plan` for cycle 168. Both missing-resource and invalid-content branches completed through the same in-session installed entry; the complete First City fallback preserved the active weather snapshot and the timeline remained operable. Cycle 168 records the focused verification, device evidence, and limits in `.codex/test-artifacts/168-ox56-pack-resolution-recovery/README.md`.

**Owner sequencing decision (2026-11-20):** The owner selected OX-56 as the sole global `NEXT` after OX-55 closed. OX-55 and OX-91 are DONE. Selection started board preparation and an initial bounded draft; selection alone did not approve boards or authorize implementation.

**Owner scope decision (2026-11-20):** For OX-56's current device-local resolution path, use the bundled First City baseline as the fallback target. This slice-local target does not revise OX-41's future Living Urban Park free-default decision.

**Owner board approval (2026-11-20):** The product owner approved both OX-56 board packages as shown. The existing `World: First City` label is sufficient recovery feedback; no added cause explanation, banner, dialog, or blocking state is in scope. Cycle 165 records the approved package fingerprints. Approval does not finalize the plan or authorize implementation.

**Owner sequencing decision (2026-11-20; superseded):** Preserve the approved already-referenced-package trigger. OX-56 follows OX-32, the first in-session installed-package resolution path. The owner later directed OX-56 to close as BLOCKED while OX-32 is unfinished; see the current blocker record above. The earlier `NEXT` selection is superseded.

**Owner blocker decision (2026-11-20):** Close cycle 165 with OX-56 BLOCKED because OX-32 is still PLANNED and the current device-local flow has no already-referenced installed-package resolution path. Keep the approved OX-56 trigger and boards unchanged. Re-enter after OX-32 is DONE, then add OX-32 as an explicit dependency before review or implementation.

**Owner re-entry decision (2026-11-21):** After OX-32 closed DONE in cycle 167, the owner selected OX-56 as the sole global NEXT for cycle 168 planning. Add OX-32 as a direct dependency as required by the cycle 165 re-entry condition. Reuse the unchanged cycle 165 approved board packages and preserve their trigger, First City fallback, and UI constraints. Planning does not activate or authorize implementation.

### OX-25 — Author the park entrance and curved-path scaffold — DONE

**Objective/scope:** Create the Living Urban Park world composition with a coarse distant backdrop, curved path and foreground entrance as retained scene components using the proven minimal element contract. Later Park slices add landmarks and may refine these components' geometry and visual treatment. Do not wait for cross-world style parity, complete weather renderers, pack import or final artwork.
**Depends on:** OX-24, OX-41.
**Exit:** The installed portrait Park world uses its authored backdrop, curved path and entrance components in the app's Park composition, with recognizable placement and correct depth ordering; forecast/timeline operation is unchanged and the First City route remains usable.
**Evidence:** Cycle 169 targets `.codex/test-artifacts/169-ox25-park-entrance-path/README.md` and `.codex/history/169-ox25-park-entrance-path.md`; do not claim unperformed checks.
**Slice board(s):** Product-owner approved the behavior board package on 2026-11-22: `.codex/concepts/OX-25-park-entrance-path-behavior-board.dot` with its SVG and PNG renders. Product-owner approved the UI artwork package on 2026-11-22: `.codex/concepts/OX-25-park-entrance-path-ui-board.svg` and PNG review render. Cycle 169 records the exact package fingerprints. The boards use OX-41's daylight portrait landmark scope. The three components remain the Park scene foundation while their coarse artwork can evolve; the other Park landmarks remain outside OX-25.

**Owner sequencing and board-approval decision (2026-11-22):** After OX-56 closed DONE, the owner selected OX-25 as the sole global `NEXT` for cycle 169 planning and approved both exact board packages listed above. OX-24 and OX-41 are DONE. Focused slice-specific tests are authorized; broad system/device matrices remain outside this slice. Board approval permits completion of the bounded plan and its review; it does not itself activate the slice or authorize implementation.

### OX-37 — Declare optional exact-data surfaces — DONE

**Objective/scope:** Declare an optional data-surface anchor and canonical exact-binding reference only when preparing the Park mural. Decorative worlds need not carry it; no forecast conversion is allowed inside drawing.
**Depends on:** OX-35, OX-04.
**Exit:** One declared wall surface can opt into one exact-value binding without imposing data surfaces on First City/Open Landscape or implementing mural rendering.
**Evidence:** Cycle 171 targets `.codex/test-artifacts/171-park-mural-foundation/README.md` for the source contract and focused Park composition test; do not claim unperformed checks. Cycle closeout target: `.codex/history/171-park-mural-foundation.md`.
**Slice board(s):** Product owner approved the shared cycle 171 behavior package on 2026-11-22: `.codex/concepts/OX-171-park-mural-foundation-behavior-board.dot`, its SVG/PNG renders, and `.md` contract. Cycle 171 records the same complete package and approval separately on OX-37, OX-42, and OX-85. OX-37 itself changes no UI output.

**Owner grouping and board-approval decision (2026-11-22):** Use cycle 171 for grouped OX work; no separate G.8 slice is being added. The dependency-ordered cycle 171 roster is OX-37 → OX-42 → OX-85 under the bounded objective of establishing the Park mural's declared data surface, reserved wall region, and initial portrait safe areas. The slices keep separate exits. The product owner approved one shared behavior-board package, and cycle 171 records its complete file fingerprints separately on every covered slice. Per the owner's direction, the accompanying UI artwork uses temporary scene objects and does not require separate UI-board approval. Board approval does not itself activate or authorize implementation.

**Scene, data, and weather grouping map (planning guidance; cycle IDs are assigned as groups are planned):**

- **Cycle 171 — Park mural foundation:** OX-37 → OX-42 → OX-85. OX-35, OX-04, OX-25, and OX-41 are DONE; OX-42 depends on OX-37; OX-85 depends on OX-42.
- **Cycle 172 — Park Landmarks:** OX-43 → OX-44 share the bounded placement of the vegetation/bench and shelter set; each retains its own placement and occlusion exit.
- **Exact selected-time mural reading:** OX-12 → OX-12A. The data contract and visible mural reading share one behavior board; OX-12A still has its own visual exit and depends on OX-12, OX-42, and OX-37.
- **Cycle 174 — Reusable weather rendering across worlds:** roster order OX-07 → OX-45 → OX-08 → OX-46 → OX-47; dependency edges OX-07 → {OX-45, OX-08}, OX-08 → OX-46, and {OX-45, OX-46} → OX-47. The shared board must make cloud extraction, second-world cloud use, rain/snow extraction, and the cross-world depth/unknown-state proof independently reviewable.
- **Separate outcomes:** OX-09 remains a repeat-selection reproducibility slice; OX-96 remains a renderer/package measurement slice and should precede further Park polish; OX-29 remains its own TEST slice.

**Owner sequencing decision (2026-11-23):** At the owner's request, group OX-09, OX-96, OX-29, OX-58, OX-61, OX-62, OX-33, OX-69, OX-78, OX-98, OX-73, OX-39, OX-40, OX-79, OX-93, OX-59, and OX-60 in cycle 175 under the bounded objective of establishing local scene-pack platform and cross-world readiness. Preserve each slice's independent outcome and acceptance. OX-09 is the sole `NEXT` and first roster entry; the remaining slices stay `PLANNED` in the requested dependency-valid order. At intake, this selection started board preparation only; it did not itself approve boards, finalize or activate the plan, or authorize implementation.

These groupings do not merge slice acceptance. Cycle 171 is complete. The owner selected OX-43 as the sole `NEXT` and OX-44 as the second `PLANNED` slice for cycle 172. The product owner approved the shared behavior and UI artwork board package on 2026-11-22; cycle 172 records the complete package fingerprints separately for both slices. Board approval does not authorize implementation.

**Owner sequencing decision (2026-11-22):** The owner selected OX-12 as the sole `NEXT` and OX-12A as the second `PLANNED` slice for cycle 173, following the dependency-ordered grouping above. This records the slice order; the required board approvals are recorded on each slice below, and implementation remains unactivated.

**Owner-directed ambiguity resolution (2026-11-22):** The owner selected temperature in the current Imperial display unit (`°F`) and confirmed the supported/unavailable resolution. Temperature is supplied at its supported source-valid time or unavailable; do not carry or interpolate temperature. Keep eligible carried conditions as their separate existing evidence, with original source time. The OX-12 and OX-12A exits below are narrowed to supported/unavailable temperature plus source-valid-time preservation.

**Owner sequencing decision (2026-11-22):** The owner selected the reusable weather-rendering group for cycle `174-weather-rendering-across-worlds`, with OX-07 as the sole `NEXT` slice and OX-45, OX-08, OX-46, and OX-47 as `PLANNED` follow-ups in that roster order. OX-45 and OX-08 both follow OX-07, with no dependency between them; OX-46 follows OX-08, and OX-47 follows both OX-45 and OX-46. This records cycle intake and slice order; it does not activate the cycle or authorize implementation.

**Owner board approval (2026-11-22):** The product owner approved the complete shared behavior and UI artwork packages for cycle 174. Their complete paths and SHA-256 fingerprints are recorded separately on OX-07, OX-45, OX-08, OX-46, and OX-47 in `.codex/plans/174-weather-rendering-across-worlds.md`. The behavior and conceptual artwork boards make each slice's states and exit independently reviewable; the artwork is not installed acceptance evidence. Approval clears the board gate but does not finalize or activate the plan or authorize implementation.

### OX-42 — Place the park mural wall and data-surface anchor — DONE

**Objective/scope:** Add a left-wall mural surface with declared data-surface identity, plane, anchor and reserved text area; do not bind or paint a forecast measurement yet.
**Depends on:** OX-25, OX-37.
**Exit:** Installed portrait evidence identifies the mural plane and a non-occluded reserved data region; no exact-reading or typography claim is made.
**Evidence:** Cycle 171 targets `.codex/test-artifacts/171-park-mural-foundation/README.md` and `ox-42-park-wall-installed.png` for the scoped installed portrait exit; do not claim unperformed checks. Cycle closeout target: `.codex/history/171-park-mural-foundation.md`.
**Slice board(s):** Covered by the product-owner-approved cycle 171 shared behavior package `.codex/concepts/OX-171-park-mural-foundation-behavior-board.dot` with SVG/PNG renders and Markdown contract. Cycle 171 records this package fingerprint on OX-42. Temporary-object UI artwork is at `.codex/concepts/OX-171-park-mural-foundation-ui-artwork-board.svg` with PNG render; no separate UI-board approval is required per the owner's 2026-11-22 direction.

### OX-43 — Place park vegetation and bench elements — DONE

**Objective/scope:** Place a small declared set of trees and benches into their approved depth groups, with logical bounds and occlusion. Use placeholders if finished artwork is not ready.
**Depends on:** OX-25, OX-35.
**Exit:** Installed park evidence shows tree/bench placement and natural depth ordering without covering the essential readout or timeline.
**Evidence:** Cycle 172 targets `.codex/test-artifacts/172-park-landmarks/README.md` and `ox-43-vegetation-benches-portrait.png`; do not claim unperformed checks. Cycle closeout target: `.codex/history/172-park-landmarks.md`.
**Slice board(s):** Product owner approved the shared cycle 172 behavior package `.codex/concepts/OX-172-park-landmarks-behavior-board.dot` with SVG/PNG renders and Markdown contract, plus UI artwork `.codex/concepts/OX-172-park-landmarks-ui-artwork-board.svg` with PNG review render, on 2026-11-22. Cycle 172 records the same complete package fingerprints separately for OX-43 and OX-44.

### OX-44 — Place the park streetcar shelter element — DONE

**Objective/scope:** Place a coarse historic streetcar shelter at its approved anchor with declared identity and layer order. Use existing path/entrance geometry, not a dependency on finished trees or mural artwork.
**Depends on:** OX-25, OX-41.
**Exit:** Installed scene demonstrates stable shelter placement and correct basic occlusion against the path, entrance and background without blocking central forecast access.
**Evidence:** Cycle 172 targets `.codex/test-artifacts/172-park-landmarks/README.md` and `ox-44-streetcar-shelter-portrait.png`; do not claim unperformed checks. Cycle closeout target: `.codex/history/172-park-landmarks.md`.
**Slice board(s):** Product owner approved the shared cycle 172 behavior package `.codex/concepts/OX-172-park-landmarks-behavior-board.dot` with SVG/PNG renders and Markdown contract, plus UI artwork `.codex/concepts/OX-172-park-landmarks-ui-artwork-board.svg` with PNG review render, on 2026-11-22. Cycle 172 records the same complete package fingerprints separately for OX-43 and OX-44.

### OX-85 — Establish the initial portrait camera and safe areas — DONE

**Objective/scope:** Establish the initial portrait camera and essential timeline/central-readout safe areas against the coarse park entrance, path and mural plane; optional shelter/trees can be fitted later without redesigning this contract.
**Depends on:** OX-25, OX-42, OX-41.
**Exit:** Installed Pixel 3 XL portrait evidence records logical crop, viewport/insets and non-obstructed central weather/timeline access, with a recognizable park and reserved mural plane.
**Evidence:** Cycle 171 targets `.codex/test-artifacts/171-park-mural-foundation/README.md` and `ox-85-pixel-3-xl-portrait.png` for the measured Pixel 3 XL portrait exit; do not claim unperformed checks. Cycle closeout target: `.codex/history/171-park-mural-foundation.md`.
**Slice board(s):** Covered by the product-owner-approved cycle 171 shared behavior package `.codex/concepts/OX-171-park-mural-foundation-behavior-board.dot` with SVG/PNG renders and Markdown contract. Cycle 171 records this package fingerprint on OX-85. Temporary-object UI artwork is at `.codex/concepts/OX-171-park-mural-foundation-ui-artwork-board.svg` with PNG render; no separate UI-board approval is required per the owner's 2026-11-22 direction.

### OX-12 — Expose one exact selected-time forecast binding — DONE

**Objective/scope:** Create a typed exact selected-time temperature reading from the existing canonical projection, preserving the selected instant, original source-valid time, field support and display unit (`°F`); temperature is supported or unavailable and is never carried or interpolated. No mural structure is required. Eligible carried conditions remain separate field evidence.
**Depends on:** OX-04, OX-03.
**Exit:** For selected temperature, a supported source sample and an unavailable projection produce one consistent value/evidence contract usable by the central readout and future surface, preserving the source-valid time and `°F` display unit where supported. Missing temperature stays unavailable; no value is carried or interpolated. Existing eligible carried-condition evidence remains separate and retains its original source time.
**Evidence:** Cycle 173 targets `.codex/test-artifacts/173-selected-time-mural-reading/README.md`; cycle closeout target `.codex/history/173-selected-time-mural-reading.md`. Do not claim unperformed checks.
**Slice board(s):** Product owner approved the shared cycle 173 behavior package on 2026-11-22: `.codex/concepts/OX-173-selected-time-mural-reading-behavior-board.dot` with SVG/PNG renders and Markdown contract. The package governs field-scoped canonical temperature selection, `°F` projection, source-valid-time preservation, and supported/unavailable behavior without temperature carry or interpolation. Cycle 173 records these complete package fingerprints separately on OX-12 and OX-12A. OX-12 changes no visible output and has no UI artwork requirement.

### OX-12A — Paint the selected reading on the park mural — DONE

**Objective/scope:** Render the canonical exact selected-time temperature on the authored Park mural, preserving its `°F` unit, original sample time and explicit unavailable state. Keep the central readout primary and accessible; never independently infer units or data, and never carry or interpolate temperature. Eligible carried-condition evidence remains separate from the mural temperature binding.
**Depends on:** OX-12, OX-42, OX-37.
**Exit:** Installed portrait supported and unavailable temperature cases show a wall-integrated reading whose values, `°F` unit, source-valid time and unavailable meaning match the canonical central binding; no invented or carried temperature appears. Existing eligible condition carry remains field-specific and its original source time stays disclosed in the central experience.
**Evidence:** Cycle 173 targets `.codex/test-artifacts/173-selected-time-mural-reading/README.md`; cycle closeout target `.codex/history/173-selected-time-mural-reading.md`. Do not claim unperformed checks.
**Slice board(s):** Product owner approved the shared cycle 173 behavior package on 2026-11-22: `.codex/concepts/OX-173-selected-time-mural-reading-behavior-board.dot` with SVG/PNG renders and Markdown contract, plus UI artwork `.codex/concepts/OX-173-selected-time-mural-reading-ui-artwork-board.svg` with PNG review render. The behavior board governs the same OX-12 binding and independently reviews OX-12A's Park-surface consumption and exits. The artwork board governs supported and unavailable temperature appearance within the existing mural reservation, with the central readout primary. Cycle 173 records complete behavior and artwork package fingerprints on OX-12A.

### OX-07 — Extract the First City cloud rendering capability — DONE

**Objective/scope:** Place current First City cloud drawing behind a typed reusable renderer entry that consumes resolved cloud decisions plus world-authored style. Preserve existing visual output and avoid rewriting the overall Canvas.
**Depends on:** OX-36, OX-38.
**Exit:** Installed First City day/rain comparison shows no unapproved visual change; the capability can be called from a declared cloud element.
**Evidence:** Cycle 174 targets `.codex/test-artifacts/174-weather-rendering-across-worlds/README.md` and `.codex/history/174-weather-rendering-across-worlds.md`; do not claim unperformed checks.
**Slice board(s):** The product owner approved the shared cycle 174 behavior package `.codex/concepts/OX-174-reusable-weather-rendering-behavior-board.dot` with SVG/PNG renders and Markdown contract, plus UI artwork `.codex/concepts/OX-174-reusable-weather-rendering-ui-artwork-board.svg` with PNG review render, on 2026-11-22. Cycle 174 records the complete package fingerprints separately for OX-07. The boards independently show this slice's behavior and appearance gates; the conceptual UI artwork is not installed evidence.

### OX-45 — Use clouds in a second world and verify the upper bound — DONE

**Objective/scope:** Invoke the reusable cloud renderer from Minimal Open Landscape, which already exists, rather than waiting for Park art. Verify the mandatory upper-third cloud constraint including blur, shadow and movement for affected states.
**Depends on:** OX-07, OX-92, OX-04.
**Exit:** Installed two-world samples share weather decisions; all visible cloud output in checked states remains in the top 33% of the atmospheric scene viewport; unknown cloud coverage is not fabricated.
**Evidence:** Cycle 174 targets `.codex/test-artifacts/174-weather-rendering-across-worlds/README.md` and `.codex/history/174-weather-rendering-across-worlds.md`; do not claim unperformed checks.
**Slice board(s):** The product owner approved the shared cycle 174 behavior package `.codex/concepts/OX-174-reusable-weather-rendering-behavior-board.dot` with SVG/PNG renders and Markdown contract, plus UI artwork `.codex/concepts/OX-174-reusable-weather-rendering-ui-artwork-board.svg` with PNG review render, on 2026-11-22. Cycle 174 records the complete package fingerprints separately for OX-45. The boards independently show this slice's behavior and appearance gates; the conceptual UI artwork is not installed evidence.

### OX-08 — Extract the reusable rain rendering capability — DONE

**Objective/scope:** Extract existing rain drawing behind a declared precipitation-element renderer. Keep OX-03 cloud-origin placement when visible clouds exist and the documented no-cloud fallback when applicable; no new rainfall-rate inference.
**Depends on:** OX-07, OX-36, OX-04.
**Exit:** Focused installed First City supported-rain and dry comparisons preserve baseline behavior and selected-time reading; rain is callable from the scene declaration.
**Evidence:** Cycle 174 targets `.codex/test-artifacts/174-weather-rendering-across-worlds/README.md` and `.codex/history/174-weather-rendering-across-worlds.md`; do not claim unperformed checks.
**Slice board(s):** The product owner approved the shared cycle 174 behavior package `.codex/concepts/OX-174-reusable-weather-rendering-behavior-board.dot` with SVG/PNG renders and Markdown contract, plus UI artwork `.codex/concepts/OX-174-reusable-weather-rendering-ui-artwork-board.svg` with PNG review render, on 2026-11-22. Cycle 174 records the complete package fingerprints separately for OX-08. The boards independently show this slice's behavior and appearance gates; the conceptual UI artwork is not installed evidence.

### OX-46 — Extract the reusable snow rendering capability — DONE

**Objective/scope:** Move snow drawing behind its own compatible precipitation capability, reusing only evidenced rain interfaces. Do not introduce a generalized particle runtime.
**Depends on:** OX-08, OX-36.
**Exit:** Installed snow and no-snow comparisons show correct OX-18-driven state and unchanged essential data access in the existing world.
**Evidence:** Cycle 174 targets `.codex/test-artifacts/174-weather-rendering-across-worlds/README.md` and `.codex/history/174-weather-rendering-across-worlds.md`; do not claim unperformed checks.
**Slice board(s):** The product owner approved the shared cycle 174 behavior package `.codex/concepts/OX-174-reusable-weather-rendering-behavior-board.dot` with SVG/PNG renders and Markdown contract, plus UI artwork `.codex/concepts/OX-174-reusable-weather-rendering-ui-artwork-board.svg` with PNG review render, on 2026-11-22. Cycle 174 records the complete package fingerprints separately for OX-46. The boards independently show this slice's behavior and appearance gates; the conceptual UI artwork is not installed evidence.

### OX-47 — Prove cross-world precipitation depth and unknown states — DONE

**Objective/scope:** Wire reusable rain and snow capabilities into the existing minimal second world with declared precipitation depths and scene-specific placement. Park occlusion polish belongs to Park art states, not this reusable proof.
**Depends on:** OX-45, OX-46, OX-92, OX-04.
**Exit:** Installed two-world supplied rain/snow, dry and unavailable cases preserve depth, source truth, responsiveness and essential exact forecast access; no Park composition dependency.
**Evidence:** Cycle 174 targets `.codex/test-artifacts/174-weather-rendering-across-worlds/README.md` and `.codex/history/174-weather-rendering-across-worlds.md`; do not claim unperformed checks.
**Slice board(s):** The product owner approved the shared cycle 174 behavior package `.codex/concepts/OX-174-reusable-weather-rendering-behavior-board.dot` with SVG/PNG renders and Markdown contract, plus UI artwork `.codex/concepts/OX-174-reusable-weather-rendering-ui-artwork-board.svg` with PNG review render, on 2026-11-22. Cycle 174 records the complete package fingerprints separately for OX-47. The boards independently show this slice's behavior and appearance gates; the conceptual UI artwork is not installed evidence.

### OX-09 — Make repeat selections produce repeatable scenes — DONE

**Objective/scope:** Inspect reproducibility for the existing procedural elements on repeat selection and across scene/world changes. Apply stable seeds only where actual re-randomization is demonstrated; do not construct speculative cache machinery.
**Depends on:** OX-38, OX-92.
**Exit:** Evidence records the sampled repeat-selection result and either a proven no-change disposition or a scoped stable-seed correction with visually equivalent motion/selection meaning.
**Evidence:** Planned target `.codex/test-artifacts/175-pack-platform-readiness/OX-09-repeatability.md` and `.codex/history/175-pack-platform-readiness.md`; these are targets, not completed evidence. Do not claim unperformed checks.
**Slice board(s):** Cycle 175's owner-approved shared behavior package `.codex/concepts/OX-175-pack-platform-readiness-behavior-board.dot` with SVG/PNG renders and companion contract, plus OX-09-only supplement `.codex/concepts/OX-175-OX-09-repeatability-behavior-board.dot` with SVG/PNG renders and companion contract. The product owner approved the supplement on 2026-11-23; the complete package fingerprints are recorded on OX-09 in the cycle 175 roster manifest. The shared UI artwork package `.codex/concepts/OX-175-pack-platform-readiness-ui-artwork-board.svg` with PNG render and companion contract is supplemented for OX-09 by `.codex/concepts/OX-175-OX-09-repeatability-ui-artwork-board.svg` with PNG render and companion contract. The owner approved this revised LIVE-state package on 2026-11-23 after display and review. Together the packages cover same-world repeats across First City and Open Landscape, the world switch, and return to First City while preserving the selected instant; LIVE states do not require or add a `DEMO DATA` badge or provenance UI. Their artwork is conceptual, not installed acceptance evidence.
### OX-96 — Measure the first loaded pack and renderer baseline — DONE

**Objective/scope:** Record focused selected-instant evaluation, first valid packaged-world rendering and one in-session theme-switch cost before Park polish. Do not implement caching or global performance refactoring in this measurement slice.
**Depends on:** OX-55, OX-32.
**Exit:** Reference-device measurements distinguish initial package/scene resolution, first frame and in-session switch from ordinary selected-time rendering; any bottleneck is recorded as observed, not assumed.
**Evidence:** Planned target `.codex/test-artifacts/175-pack-platform-readiness/OX-96-baseline.md` and `.codex/history/175-pack-platform-readiness.md`; these are targets, not completed evidence. Do not claim unperformed checks.
**Slice board(s):** Cycle 175's owner-approved shared behavior package .codex/concepts/OX-175-pack-platform-readiness-behavior-board.dot, .codex/concepts/OX-175-pack-platform-readiness-behavior-board.svg, .codex/concepts/OX-175-pack-platform-readiness-behavior-board.png, and .codex/concepts/OX-175-pack-platform-readiness-behavior-board.md; its companion contract makes OX-96's behavior and exit independently reviewable. Product-owner approval is recorded for this slice in cycle 175's roster manifest. UI artwork is not applicable under the current slice scope, which does not change visible output.
### OX-29 — TEST: free-world and local pack build/import proof — DONE

**Objective/scope:** Independently test the free bundled scene, local pack builder/validator, valid and invalid developer-local imports, and first weather-preserving hot swap without any commerce provider or Park art prerequisite.
**Depends on:** OX-57, OX-55, OX-56, OX-32.
**Exit:** Installed matrix records free/no-purchase availability, reproducible local artifact import/validation, invalid rejection, alternate-world rendering and no-restart weather-truth-preserving switch; pass/fail/not-run cases are explicit.
**Evidence:** Planned target `.codex/test-artifacts/175-pack-platform-readiness/OX-29-local-pack-proof.md` and `.codex/history/175-pack-platform-readiness.md`; these are targets, not completed evidence. Do not claim unperformed checks.
**Slice board(s):** Cycle 175's owner-approved shared behavior package .codex/concepts/OX-175-pack-platform-readiness-behavior-board.dot, .codex/concepts/OX-175-pack-platform-readiness-behavior-board.svg, .codex/concepts/OX-175-pack-platform-readiness-behavior-board.png, and .codex/concepts/OX-175-pack-platform-readiness-behavior-board.md; its companion contract makes OX-29's behavior and exit independently reviewable. Product-owner approval is recorded for this slice in cycle 175's roster manifest. UI artwork is not applicable under the current slice scope, which does not change visible output.
### OX-58 — Restore installed catalog entries after relaunch — DONE

**Objective/scope:** Prove durable on-device app-owned catalog restoration rather than only in-memory visibility; keep this separate from remembered active-theme selection.
**Depends on:** OX-57.
**Exit:** After a cold relaunch, the same installed pack identity/version is discovered and the always-available bundled free entry remains; no transient memory-only catalog suffices.
**Evidence:** Planned target `.codex/test-artifacts/175-pack-platform-readiness/OX-58-catalog-restoration.md` and `.codex/history/175-pack-platform-readiness.md`; these are targets, not completed evidence. Do not claim unperformed checks.
**Slice board(s):** Cycle 175's owner-approved shared behavior package .codex/concepts/OX-175-pack-platform-readiness-behavior-board.dot, .codex/concepts/OX-175-pack-platform-readiness-behavior-board.svg, .codex/concepts/OX-175-pack-platform-readiness-behavior-board.png, and .codex/concepts/OX-175-pack-platform-readiness-behavior-board.md; its companion contract makes OX-58's behavior and exit independently reviewable. Product-owner approval is recorded for this slice in cycle 175's roster manifest. UI artwork is not applicable under the current slice scope, which does not change visible output.
### OX-61 — Persist and restore the chosen installed theme — DONE

**Objective/scope:** Store the stable app-owned pack ID after a compatible installed theme commits, independently of place and forecast state; restore a matching available compatible entry on launch. Explicit selection of a non-installed world clears the installed-theme key. A different failed candidate leaves the current world and key unchanged; a failed reload of the active installed entry keeps the existing First City fallback and saved key. Same-session switching retains OX-32 invariants. Do not persist location, catalog revision, selected instant, forecast facts, or timeline scale across process death, and do not implement Settings UI.
**Depends on:** OX-32, OX-58.
**Exit:** A previously selected compatible app-owned theme is restored after a cold launch and forecast access remains available through normal startup. Same-session switching preserves OX-32's place, catalog, selected-instant, forecast-fact, and timeline invariants; OX-61 does not claim those weather/time values survive process death and does not require a purchase provider.
**Evidence:** Planned target `.codex/test-artifacts/175-pack-platform-readiness/OX-61-selection-restoration.md` and `.codex/history/175-pack-platform-readiness.md`; these are targets, not completed evidence. Do not claim unperformed checks.
**Slice board(s):** The owner-approved cycle 175 shared behavior and UI artwork packages remain the common baseline. OX-61's selected-theme-only cold-launch boundary is clarified by `.codex/concepts/OX-175-OX-61-theme-persistence-behavior-board.dot` (with SVG/PNG renders and Markdown contract) and `.codex/concepts/OX-175-OX-61-theme-persistence-ui-board.svg` (with PNG review render and Markdown contract). The owner selected this acceptance boundary on 2026-11-23; the complete shared-plus-supplement fingerprints and approval are recorded on OX-61 in the cycle manifest.
### OX-62 — Restore the free world when the chosen theme is unavailable — DONE

**Objective/scope:** Recover from missing/disabled/incompatible active theme at relaunch using a controlled unavailable-entry fixture; do not require future update/removal UX OX-83. Keep the bundled free scene always available.
**Depends on:** OX-61, OX-56.
**Exit:** Cold launch with a previously selected theme unavailable shows safe free-world fallback, truthful catalog status and unchanged forecast access, with no commerce dependency.
**Evidence:** Planned target `.codex/test-artifacts/175-pack-platform-readiness/OX-62-unavailable-selection.md` and `.codex/history/175-pack-platform-readiness.md`; these are targets, not completed evidence. Do not claim unperformed checks.
**Slice board(s):** Cycle 175's owner-approved shared behavior package .codex/concepts/OX-175-pack-platform-readiness-behavior-board.dot, .codex/concepts/OX-175-pack-platform-readiness-behavior-board.svg, .codex/concepts/OX-175-pack-platform-readiness-behavior-board.png, and .codex/concepts/OX-175-pack-platform-readiness-behavior-board.md; its companion contract makes OX-62's behavior and exit independently reviewable. Product-owner approval is recorded for this slice in cycle 175's roster manifest. UI artwork package .codex/concepts/OX-175-pack-platform-readiness-ui-artwork-board.svg with PNG review render .codex/concepts/OX-175-pack-platform-readiness-ui-artwork-board.png and companion .codex/concepts/OX-175-pack-platform-readiness-ui-artwork-board.md covers OX-62's affected states; Product-owner approval is recorded for this slice in cycle 175's roster manifest.
### OX-33 — List installed compatible themes in application Settings — DONE

**Objective/scope:** Add a visible gear beside World that opens a read-only Jetpack Compose Settings theme list backed by the app-managed catalog, showing the bundled-free role, installed alternate names, active state, and distinct compatible/incompatible/disabled status. Do not implement selection mechanics, downloads, checkout, or shared-storage scans.
**Depends on:** OX-31, OX-58.
**Exit:** Installed Settings capture lists catalog-backed theme entries with correct compatible/active labels and accessible text; it does not scan shared device storage.
**Evidence:** Planned target `.codex/test-artifacts/175-pack-platform-readiness/OX-33-settings-catalog.md` and `.codex/history/175-pack-platform-readiness.md`; these are targets, not completed evidence. Do not claim unperformed checks.
**Slice board(s):** Cycle 175's owner-approved shared behavior package .codex/concepts/OX-175-pack-platform-readiness-behavior-board.dot, .codex/concepts/OX-175-pack-platform-readiness-behavior-board.svg, .codex/concepts/OX-175-pack-platform-readiness-behavior-board.png, and .codex/concepts/OX-175-pack-platform-readiness-behavior-board.md; its companion contract makes OX-33's behavior and exit independently reviewable. Product-owner approval is recorded for this slice in cycle 175's roster manifest. UI artwork package .codex/concepts/OX-175-pack-platform-readiness-ui-artwork-board.svg with PNG review render .codex/concepts/OX-175-pack-platform-readiness-ui-artwork-board.png and companion .codex/concepts/OX-175-pack-platform-readiness-ui-artwork-board.md covers OX-33's affected states; Product-owner approval is recorded for this slice in cycle 175's roster manifest.
**Owner resolution (2026-11-23):** The owner approved the OX-33 supplements `.codex/concepts/OX-175-OX-33-settings-entry-behavior-board.dot` and `.svg`/`.png`/`.md`, plus `.codex/concepts/OX-175-OX-33-settings-entry-ui-artwork-board.svg` and `.png`/`.md`. The gear beside World opens Settings; the list is read-only. The bundled-free Living Urban Park role has no content-version value until a real Park revision exists; app-owned pack versions remain required. Cycle 175 records refreshed fingerprints for OX-33 only.
### OX-69 — Select themes from Settings using the existing hot-swap path — DONE

**Objective/scope:** Wire the Settings choice to OX-32 switching and OX-61 persistence; indicate active state, disable invalid choices, and preserve returning to the normal forecast. Do not duplicate scene-loading logic.
**Depends on:** OX-33, OX-32, OX-61, OX-62.
**Exit:** On device, selecting free and installed themes from Settings switches the displayed world without restart, persists across relaunch and makes fallback/disabled status clear with accessible actions.
**Evidence:** `.codex/test-artifacts/175-pack-platform-readiness/OX-69-settings-switch.md` and `OX-69-interaction.txt`, with installed screenshots, UI hierarchies, process/activity records, preferences, and world-probe logs. Cycle closeout is recorded in `.codex/history/175-pack-platform-readiness.md`.
**Slice board(s):** Cycle 175's owner-approved shared behavior package .codex/concepts/OX-175-pack-platform-readiness-behavior-board.dot, .codex/concepts/OX-175-pack-platform-readiness-behavior-board.svg, .codex/concepts/OX-175-pack-platform-readiness-behavior-board.png, and .codex/concepts/OX-175-pack-platform-readiness-behavior-board.md; its companion contract makes OX-69's behavior and exit independently reviewable. Product-owner approval is recorded for this slice in cycle 175's roster manifest. UI artwork package .codex/concepts/OX-175-pack-platform-readiness-ui-artwork-board.svg with PNG review render .codex/concepts/OX-175-pack-platform-readiness-ui-artwork-board.png and companion .codex/concepts/OX-175-pack-platform-readiness-ui-artwork-board.md covers OX-69's affected states; Product-owner approval is recorded for this slice in cycle 175's roster manifest.
### OX-78 — TEST: verify hot-swap, persistence and recovery — DONE

**Objective/scope:** Exercise repeat in-session theme switches, cold restoration, missing selected packs and recovery across approved device/launch conditions.
**Depends on:** OX-29, OX-61, OX-62, OX-69.
**Exit:** Installed evidence records selection continuity, no restart and fallback behavior with explicit pass/fail/not-run outcomes.
**Evidence:** `.codex/test-artifacts/175-pack-platform-readiness/OX-78-switch-recovery.md`, `OX-78-scenarios.csv`, `OX-78-recovery.png`, and `OX-78-process-launch.txt`, with linked installed screenshots, hierarchies, logs, process/activity records, and preference snapshots. Cycle closeout is recorded in `.codex/history/175-pack-platform-readiness.md`.
**Slice board(s):** Cycle 175's owner-approved shared behavior package .codex/concepts/OX-175-pack-platform-readiness-behavior-board.dot, .codex/concepts/OX-175-pack-platform-readiness-behavior-board.svg, .codex/concepts/OX-175-pack-platform-readiness-behavior-board.png, and .codex/concepts/OX-175-pack-platform-readiness-behavior-board.md; its companion contract makes OX-78's behavior and exit independently reviewable. Product-owner approval is recorded for this slice in cycle 175's roster manifest. UI artwork is not applicable under the current slice scope, which does not change visible output.
### OX-98 — TEST: core installed-theme choice accessibility — DONE

**Objective/scope:** Verify accessible theme-list labels/status, focus order, selection activation and preserved exact weather access in the bundled and one installed world. No Park/Moon completion or payment provider required.
**Depends on:** OX-69, OX-61, OX-62.
**Exit:** Installed accessibility evidence covers the app-managed Settings theme list, active selection, disabled status, switch and recovery with actual pass/fail/not-run outcomes.
**Owner scope decision (2026-11-23):** Spoken labels/actions are out of scope for OX-98 and remain not verified. Accessibility hierarchy and focus evidence do not substantiate audible output; OX-93 must preserve this limitation without claiming speech acceptance.
**Evidence:** `.codex/test-artifacts/175-pack-platform-readiness/OX-98-accessibility.md` and `.codex/test-artifacts/175-pack-platform-readiness/OX-98-focus-log.txt` record the installed Pixel accessibility pass and spoken-output limitation; cycle closeout will be recorded in `.codex/history/175-pack-platform-readiness.md`.
**Slice board(s):** Cycle 175's owner-approved shared behavior package .codex/concepts/OX-175-pack-platform-readiness-behavior-board.dot, .codex/concepts/OX-175-pack-platform-readiness-behavior-board.svg, .codex/concepts/OX-175-pack-platform-readiness-behavior-board.png, and .codex/concepts/OX-175-pack-platform-readiness-behavior-board.md; its companion contract makes OX-98's behavior and exit independently reviewable. Product-owner approval is recorded for this slice in cycle 175's roster manifest. UI artwork is not applicable under the current slice scope, which does not change visible output.
### OX-73 — Measure theme-switch and restore costs — DONE

**Objective/scope:** Measure repeated valid-pack switch and cold restore independently of final Park art. Report memory, latency and actual observed resource issues; do not automatically redesign catalog compilation.
**Depends on:** OX-32, OX-61, OX-96.
**Exit:** Measured same-session switches and cold restore produce observed costs with a retain/follow-up decision; any new optimization requires its own bounded approved slice.
**Evidence:** `.codex/test-artifacts/175-pack-platform-readiness/OX-73-switch-costs.md`, `OX-73-timings.csv`, `OX-73-memory.csv`, `OX-73-cold-restore.csv`, `OX-73-device.txt`, the linked OX-96 baseline, and the retained switch/cold-restore traces; cycle closeout will be recorded in `.codex/history/175-pack-platform-readiness.md`.
**Slice board(s):** Cycle 175's owner-approved shared behavior package .codex/concepts/OX-175-pack-platform-readiness-behavior-board.dot, .codex/concepts/OX-175-pack-platform-readiness-behavior-board.svg, .codex/concepts/OX-175-pack-platform-readiness-behavior-board.png, and .codex/concepts/OX-175-pack-platform-readiness-behavior-board.md; its companion contract makes OX-73's behavior and exit independently reviewable. Product-owner approval is recorded for this slice in cycle 175's roster manifest. UI artwork is not applicable under the current slice scope, which does not change visible output.
### OX-39 — Swap one visual treatment through definition data — DONE

**Objective/scope:** Allow one existing rendering capability to consume a definition-declared alternate visual treatment. For First City CANOPY, the owner-selected pair is the existing baseline `sg2_city_canopy` and olive `sg2_city_canopy_olive` assets; preserve CANOPY identity, role, pass, geometry, weather input, and forecast facts.
**Depends on:** OX-24, OX-36.
**Exit:** Two styles render from the same selected weather input with unchanged weather facts, element identity and depth; installed captures distinguish the treatment.
**Evidence:** `.codex/test-artifacts/175-pack-platform-readiness/OX-39-visual-treatment.md`, `OX-39-baseline.png`, `OX-39-alternate-treatment.png`, and matching hierarchy captures. The cycle closeout will be recorded in `.codex/history/175-pack-platform-readiness.md`.
**Slice board(s):** Cycle 175's owner-approved shared behavior package .codex/concepts/OX-175-pack-platform-readiness-behavior-board.dot, .codex/concepts/OX-175-pack-platform-readiness-behavior-board.svg, .codex/concepts/OX-175-pack-platform-readiness-behavior-board.png, and .codex/concepts/OX-175-pack-platform-readiness-behavior-board.md; its companion contract makes OX-39's behavior and exit independently reviewable. OX-39's owner-approved treatment supplement is .codex/concepts/OX-175-OX-39-canopy-treatment-behavior-board.dot, .svg, .png, and .md, fingerprinted for OX-39 only. The UI artwork package .codex/concepts/OX-175-pack-platform-readiness-ui-artwork-board.svg with PNG review render .codex/concepts/OX-175-pack-platform-readiness-ui-artwork-board.png and companion .codex/concepts/OX-175-pack-platform-readiness-ui-artwork-board.md covers OX-39's affected states; Product-owner approval is recorded for this slice in cycle 175's roster manifest.
### OX-40 — Prove substitution parity across the existing worlds — DONE

**Objective/scope:** Compare a supported equivalent role across two already existing worlds and record actual substitution parity and capability gaps. Do not require those worlds to have identical content or add Park artwork.
**Depends on:** OX-39, OX-92.
**Exit:** Installed comparisons of the affected scene element(s) preserve shared weather meaning, forecast access and unknown-state handling in both existing worlds; unsupported capabilities are documented rather than silently assumed.
**Evidence:** `.codex/test-artifacts/175-pack-platform-readiness/OX-40-cross-world-comparison.md`, with installed supported-rain and carried-rain/missing-cover captures and matching hierarchies for First City and Open Landscape, plus device/build and activation records. Cycle closeout will be recorded in `.codex/history/175-pack-platform-readiness.md`.
**Slice board(s):** Cycle 175's owner-approved shared behavior package .codex/concepts/OX-175-pack-platform-readiness-behavior-board.dot, .codex/concepts/OX-175-pack-platform-readiness-behavior-board.svg, .codex/concepts/OX-175-pack-platform-readiness-behavior-board.png, and .codex/concepts/OX-175-pack-platform-readiness-behavior-board.md; its companion contract makes OX-40's behavior and exit independently reviewable. Product-owner approval is recorded for this slice in cycle 175's roster manifest. UI artwork package .codex/concepts/OX-175-pack-platform-readiness-ui-artwork-board.svg with PNG review render .codex/concepts/OX-175-pack-platform-readiness-ui-artwork-board.png and companion .codex/concepts/OX-175-pack-platform-readiness-ui-artwork-board.md covers OX-40's affected states; Product-owner approval is recorded for this slice in cycle 175's roster manifest.
### OX-79 — TEST: verify weather truth and source support across packs — DONE

**Objective/scope:** Verify supported, carried and unavailable weather semantics and exact selected-time forecast fact parity across bundled and installed worlds. Use established existing-world routes; do not wait for Moon detail, Park mural art or paid launch.
**Depends on:** OX-78, OX-36, OX-40, OX-12.
**Exit:** A scoped installed cross-pack matrix identifies exact selected instant, source validity, units, supported/missing interpretation and unchanged weather/catalog during switching with pass/fail/not-run per scenario.
**Evidence:** `.codex/test-artifacts/175-pack-platform-readiness/OX-79-weather-truth.md`, the six-cell `.csv` matrix, structured snapshots, screenshots, matching hierarchies, world-probe logs, device record, and hierarchy comparison. Cycle closeout will be recorded in `.codex/history/175-pack-platform-readiness.md`.
**Slice board(s):** Cycle 175's owner-approved shared behavior package .codex/concepts/OX-175-pack-platform-readiness-behavior-board.dot, .codex/concepts/OX-175-pack-platform-readiness-behavior-board.svg, .codex/concepts/OX-175-pack-platform-readiness-behavior-board.png, and .codex/concepts/OX-175-pack-platform-readiness-behavior-board.md; its companion contract makes OX-79's behavior and exit independently reviewable. Product-owner approval is recorded for this slice in cycle 175's roster manifest. UI artwork is not applicable under the current slice scope, which does not change visible output.
### OX-93 — TEST: record first-generation local platform readiness — DONE

**Objective/scope:** Reconcile independent build/import, weather-safe live switching, persisted theme selection, installed catalog, Settings and core accessibility/performance evidence. Decide the local theming-platform milestone separately from Park artwork and paid distribution; owner approval is not assumed.
**Depends on:** OX-29, OX-78, OX-79, OX-98, OX-73.
**Exit:** Owner-facing readiness matrix distinguishes proven core platform capabilities, failed/not-run items and outstanding blockers; an owner decision is explicitly recorded or remains pending without claiming release approval.
**Evidence:** `.codex/test-artifacts/175-pack-platform-readiness/OX-93-readiness.md` and `.codex/test-artifacts/175-pack-platform-readiness/OX-93-dependency-index.md`; the owner milestone decision remains pending. Cycle closeout will be recorded in `.codex/history/175-pack-platform-readiness.md`.
**Slice board(s):** Cycle 175's owner-approved shared behavior package .codex/concepts/OX-175-pack-platform-readiness-behavior-board.dot, .codex/concepts/OX-175-pack-platform-readiness-behavior-board.svg, .codex/concepts/OX-175-pack-platform-readiness-behavior-board.png, and .codex/concepts/OX-175-pack-platform-readiness-behavior-board.md; its companion contract makes OX-93's behavior and exit independently reviewable. Product-owner approval is recorded for this slice in cycle 175's roster manifest. UI artwork is not applicable under the current slice scope, which does not change visible output.
### OX-59 — Prove theme-switch and timeline-scrub interleaving — DONE

**Objective/scope:** Exercise one bounded overlap between active timeline scrubbing and theme switching to establish coherent selected-instant ownership in the currently installed world. This is a distinct interaction proof, not postponed correction of OX-32 basic invariants.
**Depends on:** OX-32.
**Exit:** An installed focused scrub/switch sequence produces one coherent final selected instant and one active scene with no stale selection or gesture theft; the same contract already holds on ordinary OX-32 swaps.
**Outcome:** PASS for one owner-selected installed overlap: hold the timeline scrub while a second touch selects the installed OX29 baseline, then release the scrub pointer. The installed scene committed and retained the exact scrub instant after release. This is one Pixel 3 XL interaction only.
**Evidence:** `.codex/test-artifacts/175-pack-platform-readiness/OX-59-scrub-switch.md`, `OX-59-event-order.txt`, before/scrub-held/installed-while-held/after screenshots and hierarchies, and `OX-59-world-probe.log` under that evidence directory; closeout `.codex/history/175-pack-platform-readiness.md`.
**Slice board(s):** Cycle 175's owner-approved shared behavior package .codex/concepts/OX-175-pack-platform-readiness-behavior-board.dot, .codex/concepts/OX-175-pack-platform-readiness-behavior-board.svg, .codex/concepts/OX-175-pack-platform-readiness-behavior-board.png, and .codex/concepts/OX-175-pack-platform-readiness-behavior-board.md; its companion contract makes OX-59's behavior and exit independently reviewable. Product-owner approval is recorded for this slice in cycle 175's roster manifest. UI artwork package .codex/concepts/OX-175-pack-platform-readiness-ui-artwork-board.svg with PNG review render .codex/concepts/OX-175-pack-platform-readiness-ui-artwork-board.png and companion .codex/concepts/OX-175-pack-platform-readiness-ui-artwork-board.md covers OX-59's affected states; Product-owner approval is recorded for this slice in cycle 175's roster manifest.
### OX-60 — Manage theme-specific visual resources across swaps — DONE

**Objective/scope:** Bound lifecycle ownership for activated assets, transformed hit regions and scene-specific animation state when one theme is replaced. Do not introduce an unrelated caching/graphics framework.
**Depends on:** OX-32.
**Exit:** Repeated free ↔ alternate switching leaves no stale visual layers or old-theme interactive targets; affected resource ownership is inspectable on device.
**Outcome:** PASS on the owner-selected five Living Urban Park ↔ installed OX29-baseline-test round trips (10 transitions) on one Pixel 3 XL. Ten screenshot/hierarchy pairs show only the active scene and retain the exact OX-05 forecast and shared controls. The inspected scene path has no scene-owned hit target, recorded as not applicable under the owner's decision. Resource ownership is documented. Heap/cache release is not measured; the planned MP4 is a screenshot montage, and the original 117.72-second partial recording is preserved.
**Evidence:** `.codex/test-artifacts/175-pack-platform-readiness/OX-60-resource-lifecycle.md`, `OX-60-resource-ownership.txt`, `OX-60-target-audit.txt`, `OX-60-event-order.txt`, `OX-60-transition-contact-sheet.png`, ten transition screenshots/hierarchies, `OX-60-free-alternate-free.mp4` (still-image montage), `OX-60-screenrecord-partial-117s.mp4`, and `OX-60-final-state.png`; closeout `.codex/history/175-pack-platform-readiness.md`.
**Slice board(s):** Cycle 175's owner-approved shared behavior package .codex/concepts/OX-175-pack-platform-readiness-behavior-board.dot, .codex/concepts/OX-175-pack-platform-readiness-behavior-board.svg, .codex/concepts/OX-175-pack-platform-readiness-behavior-board.png, and .codex/concepts/OX-175-pack-platform-readiness-behavior-board.md; its companion contract makes OX-60's behavior and exit independently reviewable. Product-owner approval is recorded for this slice in cycle 175's roster manifest. UI artwork package .codex/concepts/OX-175-pack-platform-readiness-ui-artwork-board.svg with PNG review render .codex/concepts/OX-175-pack-platform-readiness-ui-artwork-board.png and companion .codex/concepts/OX-175-pack-platform-readiness-ui-artwork-board.md covers OX-60's affected states; Product-owner approval is recorded for this slice in cycle 175's roster manifest.
### OX-99 — Add a selectable Urban Park theme from the baseline proof — DONE

**Objective/scope:** Create a selectable built-in theme named `Urban Park` by copying the existing `First City · Baseline proof` presentation into the app's theme list and replacing its scene artwork with the supplied `references/background.png`, `references/middleground.png`, and `references/foreground.png`. Draw the three image planes in that back-to-front order with one shared viewport transform and preserved alpha. Keep the Sun and supported Moon cues as separately rendered layers over the background image and below the middleground; keep the selected-time timeline and forecast readout as app-owned UI. Preserve the original First City baseline proof, its selected-time/weather semantics, and the existing Living Urban Park default. The supplied Park imagery is fixed sunlit artwork; this slice does not author weather- or night-responsive variants, a reusable plane renderer, a new scene-pack format, or new forecast interpretation. The owner confirmed Urban Park is an additional selectable theme beside Living Urban Park, which remains the bundled free default.
**Depends on:** OX-31, OX-33, OX-41, OX-55, OX-69, OX-85.
**Exit:** The Settings theme list contains a distinct `Urban Park` entry with accurate active/available state, and selecting it renders the three supplied images as separate background → middleground → foreground planes. The Sun and supported Moon remain independent selected-time cue layers over the background; the timeline and forecast readout remain visible and app-owned. Installed day and Moon-visible captures show the same aligned image viewport without lost transparency or unplanned crop; direct theme-switch and timeline-scrub observations retain the exact selected instant, forecast facts, and gesture response. The original First City baseline proof and Living Urban Park default remain available and unchanged.
**Evidence:** Cycle 176 targets `.codex/test-artifacts/176-ox99-urban-park-theme-proof/` for theme-list, daytime and Moon-visible installed captures plus scoped interaction notes; closeout `.codex/history/176-ox99-urban-park-theme-proof.md`; archived plan `.codex/history/plans/176-ox99-urban-park-theme-proof.md`. Targets are not completed evidence.
**In-scope installed states:** Settings theme list with Urban Park available/active; Urban Park with the selected-time Sun cue; a supported Moon-visible time; switching back to an existing theme; direct timeline scrubbing.
**Visual objective:** A stable portrait park scene using the three supplied 1024×1536 layers in the requested order, with separate celestial cue layers and the existing live forecast/timeline UI kept readable.
**Verification:** Installed screenshots and focused observations for the listed states and directly affected theme/timeline interactions. No RTL, TalkBack, or broad system matrix; new or focused automated tests remain unauthorized unless separately requested.
**Slice board(s):** Product-owner-approved 2026-11-24 behavior package `.codex/concepts/OX-99-urban-park-theme-behavior-board.dot`, `.svg`, `.png`, and `.md`, plus UI artwork package `.codex/concepts/OX-99-urban-park-theme-ui-artwork-board.svg`, `.png`, and `.md`. Cycle 176's OX-99 roster manifest records the same approval and complete per-file SHA-256 fingerprints for both packages. The behavior contract governs the additive theme identity, selected-time continuity, layer order, and exclusions; the UI board governs the Settings row and Sun-visible/Moon-visible states. The unadopted earlier OX-99 proposals and superseded boards are not inputs to this scope.

**Owner direction (2026-11-24):** The owner confirmed `Urban Park` is an additional selectable theme alongside `Living Urban Park`, which remains the bundled free default; the owner approved both OX-99 board packages on 2026-11-24. The slice is the sole `NEXT` in cycle 176. Approval enables bounded plan finalization; it does not activate or authorize implementation.

### OX-108 — Map cloudy weather events to three Urban Park cloud layers — DONE

**Objective/scope:** Replace the inherited generic Urban Park atmospheric cloud passes with three distinct theme cloud layers mapped from the canonical selected cloudy weather event: PARTLY_SUNNY_CLOUDY and PARTLY_CLOUDY_NIGHT use Layer 1; MOSTLY_CLOUDY uses Layers 1 and 2; CLOUDY_OVERCAST uses Layers 1, 2, and 3. Draw the active cloud stack directly above the Background image plane and below the later scene content. Preserve event selection and source-time/carry semantics; do not infer a layer from cloud-cover percentage. Change Urban Park only.
**Depends on:** OX-05, OX-99.
**Exit:** Installed Urban Park evidence demonstrates the correct active layer set for all four canonical cloudy event IDs, with three distinct cloud forms immediately above the Background plane, below Middleground and Foreground, and fully inside the top 33% of the scene canvas. Clear and non-cloudy selected events emit no OX-108 themed cloud layers. Existing precipitation behavior and depth, sky/Sun/Moon treatment, supplied image assets and transforms, app-owned forecast UI, and timeline behavior remain intact in the reviewed states.
**Evidence:** `.codex/test-artifacts/177-ox108-urban-park-cloud-depth/README.md`, installed Pixel 3 XL captures `01-partly-sunny-cloudy.png` through `07-timeline-scrub.png`, closeout `.codex/history/177-ox108-urban-park-cloud-depth.md`, and archived plan `.codex/history/plans/177-ox108-urban-park-cloud-depth.md`.
**In-scope installed states:** Urban Park with PARTLY_SUNNY_CLOUDY, PARTLY_CLOUDY_NIGHT, MOSTLY_CLOUDY, and CLOUDY_OVERCAST selected; a clear/non-cloudy state; an existing supported precipitation state; direct timeline scrub in the reviewed states.
**Visual objective:** Replace the repeated generic bands with three distinct, theme-specific cloud forms: separated broken cumulus, a broad broken cloud deck, and a continuous soft overcast veil. Event identity controls the cumulative layer set; all active cloud art sits directly above Background and behind Middleground/Foreground. Keep the forecast symbol, text, controls, other worlds, and timeline as shown in the device reference.
**Verification:** Build and inspect installed captures for all four cloudy event mappings, clear/non-cloudy output, and an existing precipitation state; verify the cloud stack's exact depth and upper-33% bound, and inspect a direct timeline scrub for responsiveness, gesture ownership, and readable forecast/timeline labels. No RTL, TalkBack, or broad system matrix; new or focused automated tests remain unauthorized unless separately requested.
**Slice board(s):** Product-owner-approved 2026-11-24 behavior package `.codex/concepts/OX-108-urban-park-cloud-depth-behavior-board.dot` with `.svg`, `.png`, and `.md`; UI artwork package `.codex/concepts/OX-108-urban-park-cloud-depth-ui-artwork-board.svg` with `.png` and `.md`. Both use `.codex/concepts/OX-108-urban-park-cloud-depth-device-capture.png` and its upper-scene crop `.codex/concepts/OX-108-urban-park-cloud-depth-device-detail-crop.png`. The UI artwork SVG also uses resized source previews of the three existing Park image planes in `.codex/concepts/OX-108-urban-park-cloud-depth-park-background-preview.png`, `.codex/concepts/OX-108-urban-park-cloud-depth-park-middleground-preview.png`, and `.codex/concepts/OX-108-urban-park-cloud-depth-park-foreground-preview.png`. Cycle 177 records the owner approval and complete per-file SHA-256 fingerprints in OX-108's roster manifest. The approved behavior board governs canonical event mapping, empty output for other/absent IDs, scene depth/order, upper-third bound, and preserved behavior; the artwork board governs the three distinct cloud forms and their Park-plane composition. The concept composite is not installed acceptance evidence.

**Owner direction (2026-11-24):** The owner first selected the Urban Park cloud-depth correction as the sole NEXT outcome, then revised its scope: remove the inherited scene cloud artwork; map the cloudy weather events onto three distinct Urban Park cloud layers directly above the Background plane. This replaces the earlier depth-only board proposal. The owner approved the complete revised behavior and UI artwork package on 2026-11-24. Approval clears the board gate and allows bounded plan finalization; it does not activate the plan or authorize implementation.

### OX-109 — Add independently tracking Urban Park cloud layers — DONE

**Objective/scope:** In Urban Park, composite the scene back-to-front as the blue-sky/star-filled backdrop → base Background image → selected-time Sun path → supported Moon path → three separately painted OX-108 event-mapped cloud layers → base Middleground image → additional Middleground layer(s) → Foreground layer(s) closest to the viewer. Each cloud type has its own sky track with motion rates distinct from the Sun and Moon paths; this scope defines relative motion, not numeric rates. Every cloud layer is transparent outside its active cloud forms. Preserve OX-108's canonical event-to-layer mapping, the OX-99 base-plane transforms, celestial cue selection/source-time/carry semantics, existing precipitation pass, and app-owned forecast and timeline behavior. No other theme changes.
**Depends on:** OX-99, OX-108.
**Exit:** Installed Urban Park captures across multiple selected instants show the backdrop and base Background, Sun and Moon on their existing selected-time paths, and three separately drawn cloud layers tracking at rates distinct from the celestial paths. Clouds composite above Background/Sun/Moon and below the base and added Middleground layers; Foreground artwork remains closest. Non-cloud pixels in every active cloud layer are transparent. OX-108's event-to-layer mapping, selected instant, forecast facts, timeline response, and existing precipitation behavior remain intact.
**Evidence:** Cycle 178 targets `.codex/test-artifacts/178-ox109-cloud-celestial-order/` for installed captures and scoped interaction observations; closeout `.codex/history/178-ox109-cloud-celestial-order.md`; archived plan `.codex/history/plans/178-ox109-cloud-celestial-order.md`. Targets are not completed evidence.
**In-scope installed states:** Urban Park with a Sun-visible cloudy event and a Moon-visible cloudy event at multiple selected instants; direct timeline scrubs through both states.
**Visual objective:** Show each cloud type as a separately drawn, transparent moving layer between celestial cues and Middleground; keep Background legible through cloud gaps; show base and added Middleground above clouds and Foreground closest to the viewer.
**Verification:** Inspect installed captures from multiple selected instants for both celestial/cloud states, cloud-only alpha, relative cloud/celestial travel, event-to-layer mapping, and the full scene order. Observe direct timeline scrubs for selected-time continuity, gesture response, and readable forecast/timeline labels. No RTL, TalkBack, or broad system matrix; new or focused automated tests remain unauthorized unless separately requested.
**Slice board(s):** The product owner approved the behavior package `.codex/concepts/OX-109-cloud-celestial-order-behavior-board.dot`, `.svg`, `.png`, and `.md`, and UI artwork package `.codex/concepts/OX-109-cloud-celestial-order-ui-artwork-board.svg`, `.png`, and `.md` on 2026-11-24. Cycle 178 records the approvals and complete per-file SHA-256 fingerprints separately for OX-109, including the referenced current-screen capture and existing OX-108 Park plane previews. The behavior board defines the full layer hierarchy, independent cloud tracks, transparent overlays, preserved event mapping, and boundaries; the UI artwork shows the Sun-visible and Moon-visible composites and relative movement. These boards guide planning and are not implementation or installed acceptance evidence.

**Owner direction (2026-11-24):** The owner directed that the cloud layer be transparent outside its cloud forms and set the Park composite order to Background → Sun → Moon → Clouds. The owner clarified that Clouds comprise three separately painted layers which track across the sky at rates distinct from the Sun and Moon; the base Middleground and added Middleground layers sit above Clouds, with Foreground closest to the viewer. The owner approved the complete OX-109 behavior and UI artwork board packages. OX-109 remains the sole `NEXT` follow-up; board approval clears the board prerequisite for drafting but does not finalize or activate the plan or authorize implementation.

### OX-110 — Replace Urban Park cloud placeholders with storybook Compose layers — DONE

**Objective/scope:** Replace all three Urban Park cloud placeholder forms with Kotlin/Compose-drawn artwork inspired by `design_draft/SunLitStorybookClouds.png`. Declare the three cloud layer identities and their composite position in the Park scene data: weather-sky underlay visible only through transparent Park Background pixels → Park Background → stars → Sun/Moon cues → clouds → base Middleground/tree → Foreground/banner. Center-crop the Background, Middleground, and Foreground planes with one shared viewport-covering transform so their alignment and the banner mask stay registered. The banner pixels currently reside in the Background preview; declare or separate the banner as Foreground while preserving its source artwork and mask. Preserve the scene generator's forecast-decision and selected-time mechanics, OX-108's canonical event mapping, and OX-109's independent selected-time cloud tracking. Use one layer for `PARTLY_SUNNY_CLOUDY` and `PARTLY_CLOUDY_NIGHT`, two for `MOSTLY_CLOUDY`, and all three for `CLOUDY_OVERCAST`; other or absent events produce no Park cloud layer.
**Depends on:** OX-99, OX-108, OX-109.
**Exit:** Installed Urban Park evidence shows the Background, Middleground, and Foreground planes filling the atmospheric viewport with one shared center crop; the weather-sky underlay appears only through transparent Background pixels. Evidence shows the mapped one-, two-, and three-layer storybook cloud forms, including a Moon-visible and Sun-visible overlap where supported. Back to front, the order is weather-sky underlay (beneath transparent Background pixels) → Park Background → stars → Sun → Moon → Clouds → base/added Middleground, including the tree → Foreground, including the hanging banner. Clouds cover overlapping celestial pixels; the Middleground tree and Foreground banner remain above clouds. All cloud output stays wholly inside the atmospheric viewport's top 40%, and no painted backing appears outside the cloud forms. Selected-time motion and forecast/source-time meaning remain unchanged; no scene-generator mechanics or other theme behavior changes.
**Evidence:** Installed captures and scoped interaction observations are recorded in `.codex/test-artifacts/179-ox110-storybook-cloud-layers/README.md` and its listed screenshots. Cycle closeout: `.codex/history/179-ox110-storybook-cloud-layers.md`; archived plan: `.codex/history/plans/179-ox110-storybook-cloud-layers.md`. The evidence README records verification commands and limits.
**In-scope installed states:** `PARTLY_SUNNY_CLOUDY`, `PARTLY_CLOUDY_NIGHT`, `MOSTLY_CLOUDY`, and `CLOUDY_OVERCAST`; a non-cloudy control; visible Sun/Moon overlap where supported; and a direct timeline scrub through the affected cloud states.
**Visual objective:** Replace the small generic placeholder cloud with clearly visible, warm, softly shaded, layered cloud forms drawn in Compose from the supplied style reference. One sparse layer represents partly cloudy, two layers represent cloudy, and three overlapping forms represent overcast. Keep the cloud group between the Background/celestial group and Middleground so the base tree reads in front; keep the hanging banner in front of clouds and complete cloud output inside the top 40% of the atmospheric viewport.
**Verification:** Inspect installed captures for the four event mappings, the shared center crop, sky visible only through Background alpha, overcast overlap with visible celestial cues, exact composite order, the base Middleground tree and Foreground banner remaining above clouds, transparent cloud gaps, top-40% viewport bounds, and the non-cloudy control. Observe a direct timeline scrub for selected-time continuity, motion, gesture response, and readable forecast/timeline labels. Automated tests are not authorized by this planning request. No RTL, TalkBack, or broad system matrix.
**Slice board(s):** Product owner approved the behavior board package `.codex/concepts/OX-110-storybook-cloud-layers-behavior-board.dot`, `.svg`, `.png`, and `.md`, and UI artwork package `.codex/concepts/OX-110-storybook-cloud-layers-ui-artwork-board.svg`, `.png`, and `.md` on 2026-11-25. Cycle 179 records approval and complete per-file SHA-256 fingerprints for each package, including the app-screen captures, supplied style reference, generated board-only cloud render, and Park plane previews used by the UI artwork. The behavior contract governs the three-layer mapping, explicit composite position, Park sky-underlay/plane-crop contract, top-40% cloud boundary, and preserved mechanics. The UI artwork board governs the four event/celestial states, shared center crop, sky underlay visible only through Park Background alpha, screenshot-based composition references, cloud appearance, and tree/banner-over-cloud depth. After the product owner's 2026-11-25 sky/crop direction, both board packages were revised, reapproved, and fingerprinted in cycle 179. The earlier status-label reconciliation changed only approval wording and its renders. `design_draft/SunLitStorybookClouds.png` is a style reference, not a runtime artwork asset.

**Owner sequencing decision (2026-11-25):** After OX-109 closed, the owner selected OX-110 as the sole global `NEXT` to repair Urban Park's cloud composition by replacing its three placeholder forms with Compose-drawn storybook artwork and declaring their scene-composite position. Keep scene-generator mechanics, selected-time behavior, OX-108 event mapping, and OX-109 tracking unchanged. The complete boards were subsequently approved on 2026-11-25 as recorded above. Approval does not activate the plan or authorize implementation.

**Owner follow-up (2026-11-25):** Expand the cloud-output boundary from the top 33% to the top 40% of the atmospheric scene viewport, measured from its top edge. Revise the UI board to show the proposed cloud forms clearly at review size. This updates the controlling placement constraint and does not change the OX-110 generator-mechanics exclusion.

**Owner follow-up (2026-11-25):** The base Middleground tree stays above every background element, including the clouds. Preserve the order Background/stars → Sun → Moon → Clouds → base Middleground/tree → Foreground/banner. Revise the UI board to show the Middleground masking the cloud edge where their silhouettes meet and the banner visibly in front of clouds.

**Owner follow-up (2026-11-25):** The Park photo contains the sky; do not draw a separate sky band above the top of the viewport. Scale and center-crop the Background, Middleground, and Foreground planes together to fill the viewport. Keep the weather-sky underlay only beneath transparent pixels in the Park Background, so its alpha defines where that underlay shows. Revise both OX-110 board packages and record renewed approvals and fingerprints before resuming implementation.

### OX-111A — Create shared ordered scene core and migrate First City — DONE

**Objective/scope:** Add the Android Compose :scene-core module with theme-neutral ordered scene entries, a shared drawing runner, and public KDoc for ordering/callback ownership. Adapt First City default, baseline-proof, olive, and installed-content variants. Keep plane-stack composition and painted surfaces for dependent Park slices.
**Depends on:** OX-19.
**Exit:** Installed evidence shows First City default, baseline proof, olive, and installed-content variants routed through the theme-neutral :scene-core ordered renderer with their appearance, central location label, forecast mapping, and selected-time behavior preserved. Public core KDoc defines ordered-entry ownership; :scene-core has no app, forecast, or theme dependency, and :app depends on :scene-core one way.
**Evidence:** .codex/test-artifacts/180-ox111-urban-park-location-inscription/OX-111A/ and .codex/history/180-ox111-urban-park-location-inscription.md.
**In-scope installed states:** First City default, baseline proof, olive, and installed content at matched selected instants and art choices.
**Visual objective:** Preserve First City appearance, visible facts, and selected-time mapping through the shared renderer.
**Verification:** Run authorized build and contract commands; inspect :app and :scene-core dependency graphs; capture matched installed variants and observe a direct scrub. Do not add or run automated tests unless separately authorized. No RTL, TalkBack, or broad system matrix.
**Slice board(s):** The product owner approved the same complete revised behavior package .codex/concepts/OX-111-shared-scene-core-behavior-board.dot, .svg, .png, and .md, and UI artwork package .codex/concepts/OX-111-shared-scene-core-ui-artwork-board.svg, .png, and .md for all five slices on 2026-11-25. Cycle 180 repeats approval and full SHA-256 fingerprints separately on each covered manifest entry. The packages govern the neutral core boundary, preserved current-theme treatment, Park plane/order contract, and Chicago/San Francisco tower surface. Images are board references, not runtime assets or installed acceptance evidence.

### OX-111B — Migrate Living Urban Park to shared scene core — DONE

**Objective/scope:** Adapt only Living Urban Park's app-owned scene composition to the shared ordered-entry contract. Preserve theme-specific drawing, visible treatment, location label, forecast decisions, and selected-time mapping.
**Depends on:** OX-111A, OX-19.
**Exit:** Installed matched evidence shows Living Urban Park routed through :scene-core with its visible appearance, central location label, forecast mapping, remaining readout, and selected-time behavior preserved. A direct timeline scrub continues to drive the selected scene.
**Evidence:** .codex/test-artifacts/180-ox111-urban-park-location-inscription/OX-111B/ and .codex/history/180-ox111-urban-park-location-inscription.md.
**In-scope installed states:** A representative Living Urban Park scene at a matched selected instant.
**Visual objective:** Keep the current Living Urban Park screen and central location treatment intact through the common renderer.
**Verification:** Run authorized build and contract commands; compare matched installed captures, readout, central label, and selected-time mapping; observe a direct scrub. Do not add or run automated tests unless separately authorized. No RTL, TalkBack, or broad system matrix.
**Slice board(s):** The product owner approved the same complete revised behavior package .codex/concepts/OX-111-shared-scene-core-behavior-board.dot, .svg, .png, and .md, and UI artwork package .codex/concepts/OX-111-shared-scene-core-ui-artwork-board.svg, .png, and .md for all five slices on 2026-11-25. Cycle 180 repeats approval and full SHA-256 fingerprints separately on each covered manifest entry. The packages govern the neutral core boundary, preserved current-theme treatment, Park plane/order contract, and Chicago/San Francisco tower surface. Images are board references, not runtime assets or installed acceptance evidence.

### OX-111C — Migrate Open Landscape to shared scene core — DONE

**Objective/scope:** Adapt only Open Landscape's app-owned scene composition to the shared ordered-entry contract. Preserve theme-specific drawing, visible treatment, location label, forecast decisions, and selected-time mapping.
**Depends on:** OX-111B, OX-19.
**Exit:** Installed matched evidence shows Open Landscape routed through :scene-core with its visible appearance, central location label, forecast mapping, remaining readout, and selected-time behavior preserved. A direct timeline scrub continues to drive the selected scene.
**Evidence:** .codex/test-artifacts/180-ox111-urban-park-location-inscription/OX-111C/ and .codex/history/180-ox111-urban-park-location-inscription.md.
**In-scope installed states:** A representative Open Landscape scene at a matched selected instant.
**Visual objective:** Keep the current Open Landscape screen and central location treatment intact through the common renderer.
**Verification:** Run authorized build and contract commands; compare matched installed captures, readout, central label, and selected-time mapping; observe a direct scrub. Do not add or run automated tests unless separately authorized. No RTL, TalkBack, or broad system matrix.
**Slice board(s):** The product owner approved the same complete revised behavior package .codex/concepts/OX-111-shared-scene-core-behavior-board.dot, .svg, .png, and .md, and UI artwork package .codex/concepts/OX-111-shared-scene-core-ui-artwork-board.svg, .png, and .md for all five slices on 2026-11-25. Cycle 180 repeats approval and full SHA-256 fingerprints separately on each covered manifest entry. The packages govern the neutral core boundary, preserved current-theme treatment, Park plane/order contract, and Chicago/San Francisco tower surface. Images are board references, not runtime assets or installed acceptance evidence.

### OX-111D — Migrate Urban Park composition to shared scene core — DONE

**Objective/scope:** Add the optional shared plane compositor and adapt Urban Park's scene ordering. Preserve OX-99 shared center crop and Background alpha underlay plus OX-110 celestial/cloud/Middleground/tree/Foreground/banner order, weather mapping, and selected-time behavior. Preserve one cloud layer for PARTLY_SUNNY_CLOUDY and PARTLY_CLOUDY_NIGHT, two for MOSTLY_CLOUDY, three for CLOUDY_OVERCAST, and none for other/absent events. Keep the location label central until OX-111E.
**Depends on:** OX-111C, OX-19, OX-99, OX-110.
**Exit:** Installed matched Urban Park evidence for PARTLY_SUNNY_CLOUDY, PARTLY_CLOUDY_NIGHT, MOSTLY_CLOUDY, CLOUDY_OVERCAST, and a non-cloudy control shows shared scene ordering and plane composition preserve OX-99 alignment/alpha and OX-110 sky-underlay, celestial, cloud, Middleground/tree, and Foreground/banner behavior with selected-time mapping intact. Cloud mapping remains one layer for each partly cloudy event, two for MOSTLY_CLOUDY, three for CLOUDY_OVERCAST, and none for other/absent events. The central location label remains in place until OX-111E.
**Evidence:** .codex/test-artifacts/180-ox111-urban-park-location-inscription/OX-111D/ and .codex/history/180-ox111-urban-park-location-inscription.md.
**In-scope installed states:** PARTLY_SUNNY_CLOUDY, PARTLY_CLOUDY_NIGHT, MOSTLY_CLOUDY, CLOUDY_OVERCAST, a non-cloudy control, celestial/cloud overlap where supported, registered planes, transparent Background underlay, tree/banner depth, and direct scrub.
**Visual objective:** Preserve approved Urban Park composition and depth while routing its scene passes through the core.
**Verification:** Run authorized build and contract commands; inspect installed states for the exact one/one/two/three/no-layer mapping, plane transform, alpha, scene order, cloud identity, foreground depth, and selected-time continuity. Do not add or run automated tests unless separately authorized. No RTL, TalkBack, or broad system matrix.
**Slice board(s):** The product owner approved the same complete revised behavior package .codex/concepts/OX-111-shared-scene-core-behavior-board.dot, .svg, .png, and .md, and UI artwork package .codex/concepts/OX-111-shared-scene-core-ui-artwork-board.svg, .png, and .md for all five slices on 2026-11-25. Cycle 180 repeats approval and full SHA-256 fingerprints separately on each covered manifest entry. The packages govern the neutral core boundary, preserved current-theme treatment, Park plane/order contract, and Chicago/San Francisco tower surface. Images are board references, not runtime assets or installed acceptance evidence.

### OX-111E — Paint selected location onto the Urban Park tower — DONE

**Objective/scope:** Add the generic painted-data-surface renderer and use it for Urban Park's presentation-sourced selected location name. Move only the Park visible location label from the center to the tower. Preserve the picker, accessible location value, other readout values, data viewer, timeline, and other themes' central labels.
**Depends on:** OX-111D, OX-19.
**Exit:** Installed evidence shows Chicago and San Francisco dynamically painted inside the Urban Park tower face by the same renderer, including word wrapping, face clipping, perspective/material integration, and depth after Middleground but before Foreground. A location change updates the same painter; blank input draws no inscription. At completion, :scene-core exposes theme-neutral ordered-scene, plane, element, and painted-surface contracts without app presentation/theme dependencies, so future code-backed themes can supply their own assets, geometry, materials, and painters without Park-specific core code. Only Urban Park moves its visible location label; the accessible selected name and picker, other themes' central labels, remaining readout, data viewer, and selected-time/timeline behavior remain intact.
**Evidence:** .codex/test-artifacts/180-ox111-urban-park-location-inscription/OX-111E/ and .codex/history/180-ox111-urban-park-location-inscription.md.
**In-scope installed states:** Urban Park with Chicago, San Francisco, and a location change between them; installed accessibility hierarchy; retained readout and selected-time/timeline behavior.
**Visual objective:** Paint perspective-fitted dynamic location lettering that follows tower geometry/material while keeping the rest of the timeline screen intact.
**Verification:** Run authorized build and contract commands, inspect installed captures and accessibility hierarchy, perform the existing location change and a direct scrub, and inspect the final one-way module dependency. Do not add or run automated tests unless separately authorized. No RTL, TalkBack, or broad system matrix.
**Slice board(s):** The product owner approved the same complete revised behavior package .codex/concepts/OX-111-shared-scene-core-behavior-board.dot, .svg, .png, and .md, and UI artwork package .codex/concepts/OX-111-shared-scene-core-ui-artwork-board.svg, .png, and .md for all five slices on 2026-11-25. Cycle 180 repeats approval and full SHA-256 fingerprints separately on each covered manifest entry. The packages govern the neutral core boundary, preserved current-theme treatment, Park plane/order contract, and Chicago/San Francisco tower surface. Images are board references, not runtime assets or installed acceptance evidence.

### OX-112 — Paint the selected-time reader onto the Urban Park left wall — DONE

**Objective/scope:** Move Urban Park's selected-time weather forecast icon, forecast description, and Current Temp from the central readout onto the left brick wall. Pass those three values from the existing typed, Meteo-backed presentation to a Park-facing mural renderer. Follow the visual reference: pair the weather icon with the large Current Temp hero and place expressive forecast-description lettering beneath. Map the glyph and icon paths through one four-corner projective transform, crop them to the wall face, expand the pigment around the paths, and apply weathered wall texture so the marks belong to the scene. Draw the reader in its own Urban Park `MURAL_READER` layer after the Foreground plane. Reuse generic painted-text and surface primitives from scene-core, with Park-owned reader geometry, layout, icon mapping, and pigment style; share the same projection, face clipping, and material treatment with vector symbols. Fit the four-corner bounds to the receding brick courses; avoid a card, visible guide, drop shadow, or overlay-style keyline. Every timeline scrub updates the icon, description, and temperature from the newly selected instant. Preserve exact selected-time/source semantics and accessible reading. Keep the existing Wind chill value, the selected location on the tower, precipitation, wind, humidity, the timeline, and other themes unchanged; do not alter tower-location placement code or derive new weather facts.
**Depends on:** OX-111E, OX-12.
**Exit:** Installed Urban Park evidence across scrubbed wet, clear, and cloudy selected-time states shows the matching weather icon paired with a large Current Temp and expressive forecast-description lettering beneath, in a perspective-mapped wall mural. The mural renderer receives the three typed selected-time values, maps the complete group to the Foreground wall's four-corner surface, clips it to the masonry face, expands worn pigment around its paths, and shows brick texture through the paint. The separate mural layer updates on each selected instant, and those three values no longer duplicate in the central visual readout. Existing Wind chill and other facts, accessible reading, tower location inscription, timeline, and gesture behavior remain intact.
**Evidence:** `.codex/test-artifacts/181-ox112-park-wall-reading/` and `.codex/history/181-ox112-park-wall-reading.md`.
**In-scope installed states:** Urban Park at selected drizzle/rain, clear/sunny, and cloudy events; supported and unavailable reader values as already supplied by the presentation.
**Visual objective:** Follow the visual reference's mural format for the Drizzle example: oversized, weathered Current Temp `49°`; a large illustrated rain icon slightly overlapping its right edge; and bold, expressive `DRIZZLE` lettering beneath. Fit the reader below the wall lamp, left of the foliage, and above the bench. Project the full group onto a four-corner region that follows the wall's perspective and receding brick courses; clip it to the masonry, expand the worn pigment around glyph paths, and let brick texture show through. The artwork has no guides, card, drop shadow, or overlay keyline. Give it a distinct Urban Park layer after Foreground. Reuse scene-core's generic painted-text surface mechanics and apply the same projection, face clip, and material treatment to the icon paths. Keep Wind chill and other existing facts in place and leave the tower location placement code untouched.
**Verification:** Capture and inspect the affected installed states and a direct selected-time scrub. Check the accessible reading, tower inscription, and unchanged unrelated forecast facts in the same states. Run only workflow, build, contract, and installed checks authorized for this slice; do not add or run automated tests unless separately authorized. No broad RTL, TalkBack, or device matrix.
**Slice board(s):** Product owner approved the complete behavior and UI artwork package on 2026-11-26. Behavior board: `.codex/concepts/OX-112-park-wall-reading-behavior-board.dot` with SVG/PNG renders and Markdown contract. UI artwork board: `.codex/concepts/OX-112-park-wall-reading-ui-artwork-board.svg` with PNG render and Markdown contract; package fingerprints also include the projected mural source/surface and scene reference assets. Approval and SHA-256 fingerprints are recorded on the OX-112 roster entry in `.codex/plans/181-ox112-park-wall-reading.md`.

**Owner sequencing and scope decision (2026-11-26):** The owner requests a Park-facing function that accepts selected-time Meteo-backed presentation values and renders the mural as scene artwork through projection, crop, pigment expansion, and wall-texture treatment. The current mural contents are the weather forecast icon, forecast description, and Current Temp; Wind chill remains in its existing presentation position. The prior flatly tilted mock is superseded by a four-corner perspective-mapped composition that follows the visual reference: oversized weathered temperature, a large rain icon slightly overlapping its right edge, then expressive forecast lettering beneath. The tower location code and placement remain untouched. The mural is a separate Park layer after Foreground and reuses scene-core's generic text and surface mechanics. The owner approved both boards and their complete package on 2026-11-26.

### OX-113 — Put world selection inside Settings — DONE

**Objective/scope:** Make Settings the single entry point for choosing a release-visible weather world. Add the existing First City and Minimal Open Landscape choices to the current Settings world list, keep Living Urban Park and Urban Park as their existing catalog-backed choices, and remove the separate World control and chooser from the forecast surface. Reuse existing world selection, theme loading, active-state, and installed-theme status behavior. Move First City · Olive pack and First City · Baseline proof into a Development worlds section in Settings only when `BuildConfig.DEBUG` is true, preserving their current selection paths and the Olive Pack loader. Keep the app-owned baseline proof-pack catalog row and its statuses on the existing path. Do not add worlds, change scene rendering, alter forecast/time/location state, or add other settings.
**Depends on:** OX-33, OX-69.
**Exit:** The forecast surface opens Settings from its gear and has no separate World control. Settings presents each release-visible choice once—Living Urban Park, Urban Park, First City, and Minimal Open Landscape—with a clear active state; selection changes to the matching scene through existing behavior, and returning to the forecast retains the selected world and current forecast context. Debug builds show Olive Pack and Baseline Proof in the gated Development worlds section and retain their existing selection paths. Existing installed-theme availability and compatibility statuses remain intact. Installed evidence captures the forecast entry point and Settings list and separately completes a Settings → select → Back → verify forecast loop for First City and Minimal Open Landscape, checking each active marker, matching scene, and the same selected location, weather catalog, selected instant, and timeline scale recorded before entering Settings. For each debug-only built-in world, evidence checks its active marker and matching scene through its existing path. It also captures the debug-only rows; source inspection confirms their `BuildConfig.DEBUG` gate.
**Outcome:** Implemented the Settings-only selector and preserved all existing catalog/theme paths. Both release-visible loops and both debug-world selection/scene loops passed on the Pixel 3 XL; the forecast context and app-owned compatible catalog row remained unchanged. See `.codex/history/182-ox113-world-settings-integration.md` and the cycle evidence directory.
**Evidence:** `.codex/test-artifacts/182-ox113-world-settings-integration/` and `.codex/history/182-ox113-world-settings-integration.md`.
**Slice board(s):** Product owner approved the original board packages on 2026-11-28 and approved the revised complete packages after resolving the debug-only world destination. Behavior board: `.codex/concepts/OX-113-world-settings-behavior-board.dot` with SVG/PNG renders and `.md` contract. UI artwork board: `.codex/concepts/OX-113-world-settings-ui-artwork-board.svg` with PNG review render and `.md` contract. Current package fingerprints are recorded on OX-113 in `.codex/plans/182-ox113-world-settings-integration.md`. The behavior board governs the single Settings entry point, exact release-visible choices, debug-only Development worlds section and gate, existing selection paths, active feedback, and preserved forecast context. The artwork board governs the retained Settings gear, removal of the World chip, four release-visible choice rows, debug-only section, active treatment, and installed-theme list continuity.

**Owner sequencing, board-approval, and execution decision (2026-11-28):** At the owner's request, OX-113 is the sole global `NEXT` slice for integrating world choice into Settings. The owner approved the original behavior and UI artwork package, then approved moving the current debug-only built-in worlds into a `BuildConfig.DEBUG`-gated Development worlds section in Settings and approved the revised displayed board package. The owner later requested execution of the current plan, authorizing bounded implementation and the plan's workflow, contract, build, and installed checks; automated tests remain unauthorized.

### OX-114 — Replace the Urban Park three-plane artwork — DONE

**Objective/scope:** Replace only Urban Park's Background, Middleground, and Foreground runtime images with the supplied alpha PNGs `design_draft/Background-Layer-Alpha.png`, `design_draft/Middle-Ground-Layer-Alpha.png`, and `design_draft/Foreground-Layer-Alpha.png`, preserving the existing resource names, alpha, back-to-front order, and shared viewport transform. Keep the Park sky/weather, stars, selected-time Sun/Moon cues, cloud and precipitation passes, Middleground tower location inscription, Foreground wall weather reader, foreground banner, timeline, and forecast behavior. Review registration and crop because the supplied planes are 1024×1535 while the current runtime planes are 1024×1536. Adjust only the location or mural overlay geometry if installed evidence shows the new artwork requires it. Review the existing banner redraw because it samples Background through a fixed mask after Foreground; preserve the supplied Foreground banner and its depth, changing only that legacy redraw if the new assets make it incompatible. No other world or weather interpretation changes.
**Depends on:** OX-99, OX-110, OX-111E, OX-112.
**Exit:** The three supplied alpha PNGs are installed under the existing Urban Park drawable names and render Background → Middleground → Foreground with the established shared viewport transform. Installed Sun-visible and supported Moon-visible states show retained transparency and intended plane alignment/crop. The selected location remains registered to the Middleground tower; the selected-time weather reader remains registered to the Foreground wall and updates during a focused selected-time interaction. The supplied foreground banner remains visible above the cloud layers; the legacy Background redraw does not cover it with unrelated pixels. Existing weather, celestial, precipitation, forecast, and timeline behavior remains intact. Any location/mural registration correction or banner-redraw adjustment is limited to evidence-backed compatibility with the new art.
**Evidence:** `.codex/test-artifacts/183-ox114-urban-park-three-plane-artwork/` and `.codex/history/183-ox114-urban-park-three-plane-artwork.md`.
**In-scope installed states:** Urban Park with a selected-time Sun cue; a supported Moon-visible time; the new tower inscription and wall reader; a focused selected-time scrub that updates the reader.
**Visual objective:** Show the supplied three-plane Urban Park composition with its existing overlays registered to the new tower and wall while retaining transparent gaps and the current shared crop.
**Verification:** Inspect the individual alpha planes and their common-transform composite on the installed scene; compare the plane edge/landmark registration, viewport crop, tower inscription, wall reader, and Foreground banner. Capture the Sun-visible and supported Moon-visible states and observe a focused scrub that updates the selected-time mural values while retaining the current selected-time and timeline behavior. No automated tests, RTL, TalkBack, or broad system matrix are authorized by this slice.
**Slice board(s):** Product owner approved both complete packages on 2026-11-29. Behavior board: `.codex/concepts/OX-114-urban-park-three-plane-artwork-behavior-board.dot` with SVG/PNG renders and Markdown contract. UI artwork board: `.codex/concepts/OX-114-urban-park-three-plane-artwork-ui-board.svg` with PNG render and Markdown contract. Package constraints and per-file fingerprints are recorded on OX-114 in `.codex/plans/183-ox114-urban-park-three-plane-artwork.md`; the behavior board governs layer order, shared transform, preserved overlays, and evidence-backed banner compatibility, while the artwork board governs the three supplied planes, their composite, and overlay registration targets.

**Owner sequencing decision (2026-11-29):** The owner selected OX-114 as the sole `NEXT` slice for replacing the three Urban Park plane images with the supplied alpha PNGs and reviewing existing tower and wall overlays against the new composition. Board approval and cycle intake do not authorize implementation.

### OX-115 — Replace Urban Park planes with the latest supplied artwork — DONE

**Objective/scope:** Replace only the Urban Park Background, Middleground, and Foreground runtime PNG contents with `design_draft/Background-Layer.png`, `design_draft/MiddleGround-Layer.png`, and `design_draft/Foreground-Layer.png`, respectively. Keep the existing drawable resource names, source artwork, Background → Middleground → Foreground order, and shared viewport transform. Preserve the existing scene overlays, weather/celestial interpretation, location inscription, wall reader, banner, forecast, and timeline behavior. Do not change overlay geometry, renderer logic, or any other theme in this slice.
**Depends on:** OX-114.
**Exit:** Each runtime Urban Park drawable is byte-identical to its corresponding supplied PNG. Installed Urban Park evidence shows the new planes in the established order and shared crop with transparency intact; supported Sun/Moon cues, weather/cloud/precipitation layers, wall reader, and Foreground banner remain legible and registered. A focused selected-time scrub retains the current forecast and timeline behavior. The owner accepts the observed tower-label misregistration for separate label work; label alignment is documented and excluded from OX-115.
**Evidence:** `.codex/test-artifacts/184-ox115-urban-park-artwork-refresh/README.md`; cycle closeout `.codex/history/184-ox115-urban-park-artwork-refresh.md`; archived plan `.codex/history/plans/184-ox115-urban-park-artwork-refresh.md`.
**In-scope installed states:** Sun-visible and supported Moon-visible Urban Park states; a cloud/banner overlap; precipitation; the wall reader and focused selected-time scrub. Record the known tower-label misregistration as an owner-accepted exclusion.
**Visual objective:** Show the latest supplied three-plane Urban Park artwork using the existing scene composition and app-owned forecast layers.
**Verification:** Confirm byte identity for all three source/runtime pairs; run workflow, contract, and debug install/build entry points authorized for the slice; capture and inspect the in-scope installed states and focused scrub for crop, alpha, plane registration, wall-reader/banner behavior, and preserved timeline behavior. Document the owner-accepted tower-label alignment exclusion. Do not add or run automated tests unless separately authorized. No RTL, TalkBack, or broad system matrix.
**Slice board(s):** Product owner approved both complete packages on 2026-11-29. Behavior board: `.codex/concepts/OX-115-urban-park-artwork-refresh-behavior-board.dot` with SVG/PNG renders and Markdown contract. UI artwork board: `.codex/concepts/OX-115-urban-park-artwork-refresh-ui-board.svg` with PNG render and Markdown contract. The behavior board governs the exact source-to-resource mapping, preserved back-to-front composition, shared viewport transform, and unchanged interactions; the artwork board governs the supplied planes, their ordered composite, and installed composition review targets. Both constrain scope to replacing only the three supplied PNG contents. The owner accepts tower-label misregistration for separate label work, which is excluded from OX-115. The plan manifest records approval details and fingerprints for every package file, including source PNGs. Board approval satisfies the board gate but does not finalize or activate the plan.

**Owner sequencing decision (2026-11-29):** The owner supplied the three latest Urban Park plane PNGs and directed that each replace its corresponding prior artwork. OX-115 was the sole global `NEXT` slice for this bounded replacement. The owner approved both complete board packages, and the plan passed full review before activation. Execution installed the three byte-identical replacements. The new tower appears below the fixed location inscription; the owner directed that labels be handled separately and called OX-115 successful. Both revised packages were displayed and reapproved to record label alignment as a separate owner task excluded from OX-115. The image-focused installed checks passed and OX-115 was marked DONE without label geometry changes.

### OX-116 — Remove Urban Park duplicate readout shadows — DONE

**Objective/scope:** In Urban Park, suppress the Compose text shadows on the transparent selected-location and current-temperature readout texts whose visible values are already painted into the tower and wall. Keep the scene-painted location inscription and wall reader, their selected-time data, the accessible selected location and temperature reading, central apparent-temperature value, picker, other readouts, timeline, and every other world's visible readout styling. Do not change scene geometry, artwork, data, or layout.
**Depends on:** OX-111E, OX-112, OX-115.
**Exit:** Matched installed Urban Park pre/post captures show the selected-location inscription and current temperature once each at their existing scene-painted positions, with both displaced shadow copies absent. The Chicago inscription retains the OX-115 owner-accepted placement; its alignment is recorded and remains outside OX-116. The central apparent-temperature value, scene-painted values, picker, other facts, and timeline remain in place; a focused selected-time scrub continues to update the wall reader. The selected location and temperature remain available through their existing accessibility semantics. Other worlds retain their existing readout shadows.
**Evidence:** `.codex/test-artifacts/185-ox116-urban-park-readout-shadow-cleanup/` and `.codex/history/185-ox116-urban-park-readout-shadow-cleanup.md`.
**In-scope installed states:** The current Urban Park selected-time view for the matched pre/post captures; one focused timeline scrub showing the wall reader remains selected-time driven.
**Visual objective:** Keep the composed Urban Park scene and the single location/wall values at their existing scene-painted positions, including the OX-115 owner-accepted label placement; remove only the shadow echoes from the transparent central location and current-temperature text overlays.
**Verification:** Capture the installed view before and after the bounded change at a matched location and selected instant; inspect that the tower inscription and wall reader each appear once, the apparent-temperature value and remaining facts stay visible, and no ghost shadows remain. Observe one focused timeline scrub for mural update. Confirm another world retains its existing readout shadow treatment. Do not add or run automated tests unless separately authorized; no broad RTL, TalkBack, or device matrix.
**Slice board(s):** Product owner approved both complete packages on 2026-11-29. Behavior board `.codex/concepts/OX-116-urban-park-readout-shadow-cleanup-behavior-board.dot` with SVG/PNG renders and Markdown contract; UI artwork board `.codex/concepts/OX-116-urban-park-readout-shadow-cleanup-ui-board.svg` with PNG render and Markdown contract. The package references the installed pre-capture `.codex/test-artifacts/185-ox116-urban-park-readout-shadow-cleanup/pre-urban-park-installed.png` and its UI-board preview `.codex/concepts/OX-116-urban-park-readout-shadow-cleanup-pre-capture-preview.jpg`. The UI board's post-state is a mock, not installed evidence. Complete package fingerprints are recorded on the OX-116 cycle manifest.

**Owner sequencing decision (2026-11-29):** The owner requested behavior and UI board preparation for this Park-only duplicate-shadow cleanup, using pre-capture evidence and a proposed post-state visual. OX-116 is the sole global `NEXT` for board preparation. Selection does not approve the boards, finalize the plan, activate the cycle, or authorize implementation; the proposed post-state artwork is not installed acceptance evidence.

**Owner board approval (2026-11-29):** The product owner approved both complete OX-116 board packages after review. Approval satisfies the board gate only; plan finalization and activation remain separate steps, and the proposed post-state is still not installed acceptance evidence.

**Owner closeout resolution (2026-11-29; timeout fallback):** No response arrived within the owner-specified 60-second window after the placement conflict was presented. Under the owner’s instruction, apply the recommended resolution: honor OX-115’s accepted label placement, keep geometry unchanged, and close OX-116 on the duplicate-shadow cleanup. “Once on the tower” means preserving the existing scene-painted location inscription once at its OX-115 owner-accepted position; it does not require alignment work. The approved board files and fingerprints are unchanged.

### OX-117 — Relocate Urban Park location control and inscription — DONE

**Objective/scope:** In Urban Park, move the existing location-selection control from its current position over the water tower to the lower-right of the view immediately above the timeline control. Move the dynamic selected-location inscription onto the water-tower face, centered horizontally and vertically. Preserve the existing selector action and flow, its “Choose location” semantics and 48 dp interactive target, the selected location value and accessibility semantics, and all weather, wall-reader, other-world, and timeline behavior. Do not change the selector itself or unrelated scene artwork.
**Depends on:** OX-116.
**Exit:** Installed Urban Park evidence shows the selected location name centered on the tower face and the location control at the lower-right immediately above the timeline, without obscuring the timeline or other forecast facts. The visible name remains driven by the selected location and appears once. Activating the relocated control opens the existing selector; selecting an available alternate location updates the tower inscription. A focused timeline scrub remains responsive and continues to update the selected-time wall reader. No other world or selector behavior changes.
**Outcome:** PASS on one Pixel 3 XL. Chicago and the existing Florence alternate each appeared once, centered on the tower; the 48 dp picker target opened the existing selector from its new lower-right position. The timeline scrub changed selected time and scene reading. Location selection returned to the default Living Urban Park, so Urban Park was reselected to inspect Florence; that route was left unchanged. See cycle 186 history and installed evidence.
**Evidence:** `.codex/test-artifacts/186-ox117-urban-park-location-layout/README.md`; closeout `.codex/history/186-ox117-urban-park-location-layout.md`; archived plan `.codex/history/plans/186-ox117-urban-park-location-layout.md`.
**In-scope installed states:** Urban Park with Chicago selected; the existing selector opened from the relocated control; an alternate selected location if available through the existing selector; a focused timeline scrub.
**Visual objective:** Place the selected-location inscription at the center of the tower face and the existing picker icon just above the timeline at the lower-right, using the captured Pixel 3 XL view as the before reference.
**Verification:** Capture and inspect the installed Urban Park view, verify the moved control opens the existing selector, confirm the selected location is shown on the tower, and observe a focused timeline scrub for continued response and wall-reader update. Automated tests are not authorized by this slice intake. No broad RTL, TalkBack, or system/environment matrix.
**Slice board(s):** Product owner approved the complete behavior and UI artwork packages on 2026-11-30 with no further constraints. Behavior package: `.codex/concepts/OX-117-urban-park-location-layout-behavior-board.dot` with SVG/PNG renders and Markdown contract. UI artwork package: `.codex/concepts/OX-117-urban-park-location-layout-ui-board.svg` with PNG render and Markdown contract. Complete package fingerprints are recorded on the OX-117 cycle manifest in `.codex/plans/186-ox117-urban-park-location-layout.md`. Pixel 3 XL input reference: `.codex/concepts/OX-117-urban-park-location-layout-input-reference.png`; it is a before-state reference, not installed acceptance evidence.

**Owner direction (2026-11-30):** The owner requested one follow-up slice for relocating the Urban Park location picker and selected-location inscription, and authorized board creation using the latest Pixel 3 XL screen capture as input evidence. This does not reopen OX-116 or change its closed outcome. Board approval and cycle intake do not authorize implementation.

### OX-118 — Open location selection from the Urban Park inscription — DONE

**Objective/scope:** In Urban Park only, remove the lower-right location-picker icon and make the dynamic selected-location inscription on the water tower open the existing location selector. Preserve the existing selector and selection handoff, current location and selected forecast time until a location is committed, wall reader, forecast facts, timeline behavior, and all other worlds. Do not submit a search or change selector behavior when opening.
**Depends on:** OX-117.
**Exit:** Installed Urban Park evidence shows the location-picker icon removed and the selected-location inscription still visible exactly once and driven by current selection. The inscription has an accessible button action with a transparent 48 dp minimum touch target and opens the existing selector. Back returns to the same Urban Park location and selected forecast instant. Choosing a saved or searched location follows the existing explicit selection flow and the updated location appears on the tower when Urban Park is shown. A focused timeline scrub continues to update the selected-time wall reader; unrelated forecast facts and other worlds remain unchanged.
**Outcome:** PASS on one Pixel 3 XL. The Urban Park pin is absent; Chicago and the selected Florence saved place each appeared once on the tower. The transparent button exposed the current place with a 52.6 × 48 dp target and opened the existing selector. Back restored Chicago at 11:37:07 AM CST. The existing Florence `View` handoff and return-to-Park world control worked. A focused scrub changed the selected time from 11:37:07 AM CST to 8:55:02 AM CST and the wall-reader temperature from 47° to 52°. The selector and other-world picker behavior remained unchanged.
**Evidence:** `.codex/test-artifacts/187-ox118-urban-park-location-label-entry/README.md`; `.codex/history/187-ox118-urban-park-location-label-entry.md`; archived plan `.codex/history/plans/187-ox118-urban-park-location-label-entry.md`.
**In-scope installed states:** Urban Park with the current Chicago inscription; selector opened from the inscription; an alternate location selected through the existing flow and displayed when Urban Park is shown; a focused timeline scrub.
**Visual objective:** Remove the lower-right location icon and make the painted selected-location inscription on the tower the visible entry point to location selection, without disturbing the timeline, wall reader, forecast facts, or artwork.
**Verification:** Capture the installed Urban Park state and inspect the removed icon, dynamic inscription, and 48 dp accessible action target. Tap the inscription to open the existing selector; verify Back preserves the location and selected instant; verify an available alternate updates the tower inscription; observe a focused timeline scrub and wall-reader update. No automated tests or broad system/accessibility matrix are authorized by this intake.
**Slice board(s):** Product owner approved both complete packages on 2026-11-30 with no further constraints. The behavior package (`.codex/concepts/OX-118-urban-park-location-label-entry-behavior-board.dot` with SVG/PNG renders and Markdown contract) governs the dynamic tower inscription as the Urban Park entry to the existing selector, removal of the lower-right pin, explicit selection handoff, and preservation of location/time until commitment. The UI artwork package (`.codex/concepts/OX-118-urban-park-location-label-entry-ui-board.svg` with PNG render and Markdown contract) governs the target appearance: the pin is absent, the inscription remains dynamic and visible once, and its proposed transparent 48 dp action target adds no visible chrome. The artwork after-state is an annotated mock, not installed acceptance evidence. The connected Pixel 3 XL input reference is `.codex/concepts/OX-118-urban-park-location-label-entry-input-reference.png`; it shows the current installed state and is not acceptance evidence. The cycle 187 plan manifest records approval and SHA-256 fingerprints for every file in both complete packages.

**Owner sequencing and approval decision (2026-11-30):** The owner selected this single Urban Park location-entry follow-up as the next slice and requested both boards using a capture of the connected device running the current app. OX-117 is DONE and is the direct dependency. The owner subsequently approved both complete board packages. Board approval does not authorize substantive initial-plan drafting, cycle activation, or implementation; plan drafting awaits the owner's separate explicit instruction.

**Owner execution authorization (2026-11-30):** The owner later requested `oxygen-execute-plan`, separately authorizing the scoped implementation, build/install, and installed checks recorded in the cycle 187 plan. Automated tests and broad RTL, TalkBack, or system/environment matrices remained unauthorized.

### OX-119 — Recompose the selected-time reader on the Urban Park mural — DONE

**Objective/scope:** Recompose only Urban Park's existing mural weather reader. Keep its existing typed, selected-time Current Temp, weather icon, and forecast description inputs and preserve their current scrub mechanics. Align the temperature at the top edge of the blue brick square, left-justified, with the temperature glyphs in the square's upper-left quarter. Place the matching selected-time icon immediately to the left at a smaller scale. Put the forecast description in the lowest unobstructed wall band above the existing precipitation marker, across the available width so longer supplied descriptions can use both sides of the wall. Preserve the existing Foreground mural face, one four-corner projection, masonry clipping, weathered pigment treatment, `MURAL_READER` layer, and all unrelated forecast data and interactions. Do not add or derive weather facts, change the source of the icon, or reopen OX-112.
**Depends on:** OX-112, OX-115.
**Exit:** Installed Urban Park captures show the selected-time temperature on the top edge of the blue brick square, left-justified within its upper-left quarter, with the matching icon to its left at a smaller scale and the description in the lowest unobstructed wall band above the existing precipitation marker, spanning the available width. A longer supplied description remains complete and readable in that band without overlapping the marker or unchanged facts. A focused timeline scrub updates all three mural values from the same authoritative selected instant. Existing unavailable handling, accessible reading, central apparent temperature, Wind chill and other facts, tower inscription, timeline behavior, and other themes remain intact. The reader remains projected and clipped to the masonry with brick texture visible through its weathered paint; no card, guide, shadow, or overlay keyline is introduced.
**Evidence:** `.codex/test-artifacts/188-ox119-park-mural-reader-layout/README.md` records installed Pixel 3 XL supported, long-description, unavailable, and before/after scrub captures, scoped accessibility and fact observations, verification commands, and limitations. The closed cycle record is `.codex/history/188-ox119-park-mural-reader-layout.md`.
**In-scope installed states:** Urban Park with a supported selected-time weather condition; a longer supplied forecast description; an unavailable mural value; and a focused timeline scrub that changes the selected-time weather values.
**Visual objective:** Move the value hierarchy into the blue brick face: the temperature leads at its upper-left, a smaller matching icon sits immediately before it, and the forecast description spans the lowest clear wall band above the precipitation marker. The blue brick texture, wall perspective, lamp, foliage, and bench remain the scene context; the marker and fact placement remain unchanged.
**Verification:** Inspect installed captures for the requested anchors, relative icon scale, complete description in the lowest clear wall band above the precipitation marker, separation from the marker and other facts, wall-face clipping and texture, and no overlap with neighboring scene elements. Observe a focused selected-time scrub and check the accessible reading and unchanged forecast facts. Do not add or run automated tests unless separately authorized; no broad RTL, TalkBack, or system/device matrix.
**Slice board(s):** Product owner approved both complete packages on 2026-11-30. The behavior package governs the existing selected-instant source, supported/unavailable handling, synchronized scrub, proposed mural composition, preserved content, and slice exit. Its accepted constraint is to keep the current selected-time icon mechanics and make no data-source or weather-meaning change. The UI artwork package governs the proposed top-left temperature and smaller preceding icon placement, short and long descriptions in the lowest clear wall band above the existing precipitation marker, and the affected wall appearance. The connected-device capture is included as UI-board reference input only; it is not installed acceptance evidence. The complete approved packages and current fingerprints are recorded on this roadmap slice and in the cycle-plan manifest.

Behavior package file fingerprints (SHA-256):

- `.codex/concepts/OX-119-park-mural-reader-layout-behavior-board.dot` — `6c824e19eb49ec3caf58e5917295149967e196df83e7d5957f7734a756ff6f18`
- `.codex/concepts/OX-119-park-mural-reader-layout-behavior-board.svg` — `1e10a40c261cc64861d4457e442c2b6ce00cf05430208c7b196dd2b336c407e6`
- `.codex/concepts/OX-119-park-mural-reader-layout-behavior-board.png` — `545f3b81d162e9c55c173fc721f71a214b7147ce59c6cd630b1bf611ed8fd5b3`
- `.codex/concepts/OX-119-park-mural-reader-layout-behavior-board.md` — `3c11d2698d16da7a520878aea3a079d102063f8c1951b9c1f855beddf35ff626`

UI artwork package file fingerprints (SHA-256):

- `.codex/concepts/OX-119-park-mural-reader-layout-ui-board.svg` — `e0c1580aa34c94acf4a3a6f3ae89a60472c0459b33f60075b4aa7af74902cba9`
- `.codex/concepts/OX-119-park-mural-reader-layout-ui-board.png` — `e622afbd2c41ab2325c2d9893f1797b81b7e5bdc80c3291c436a3b462b42d6ec`
- `.codex/concepts/OX-119-park-mural-reader-layout-ui-board.md` — `f956b7f654ebf06c9d44b693d978c44565004739078f983987d6f75939923c63`
- `.codex/concepts/urban-park-mural-current-device.png` — `8172c79e1d3333849bdf611b961dc55e87e20b6875157b42e9f69e203e7bd4f0`

**Owner sequencing decision (2026-11-30):** At the owner's request, OX-119 is the single next Park mural-layout slice following OX-118. The owner confirmed that the icon keeps the current selected-time mechanics and initially requested board preparation; that intake did not authorize a cycle plan or implementation.

**Owner execution authorization (2026-11-30):** The owner later requested execution of cycle 188, authorizing the scoped implementation, workflow and contract checks, debug build/install, and installed Urban Park checks on the Pixel 3 XL. Automated tests and broad RTL, TalkBack, or system/device matrices remain outside this design slice.

### OX-120 — Refine the Urban Park mural reader hierarchy — DONE

**Objective/scope:** Refine only the Urban Park selected-time mural reader. Keep its existing Current Temp, selected-time weather icon, and forecast-description inputs and scrub mechanics. Keep all three values within the blue mural-wall area. Set their relative visual prominence to 60:30:10, respectively, with the icon to the temperature's right and the description beneath the pair. Enlarge the temperature to 3× its current displayed size; size the icon about 34% of the temperature display (66% smaller, measured against the temperature display). These size targets are distinct from the 60:30:10 visual-prominence weights, which are not area shares. Project the digits, icon, and description in perspective with the wall so their horizontal direction follows the blue masonry's running lines. Preserve the existing Foreground mural face, one four-corner projection, masonry clipping, weathered pigment treatment, `MURAL_READER` layer, the fixed precipitation marker, and all unrelated forecast data and interactions. Do not add or derive weather facts or change source, selected-time, or weather-meaning behavior.
**Depends on:** OX-119.
**Exit:** Installed Urban Park captures show the temperature, icon, and description contained within the blue masonry, with the confirmed 60:30:10 relative visual prominence. Against the current OX-119 temperature display at the same Pixel 3 XL reference viewport, the enlarged temperature is about 3× its current displayed size; the icon is about 34% of the temperature display size (66% smaller, measured against the temperature display). The icon follows the temperature; all three reader elements appear projected in the wall's perspective and follow the horizontal masonry courses, with the description below the pair. A longer supplied description remains complete and readable without obscuring the fixed precipitation marker or neighboring facts. A focused timeline scrub updates all three values from the same authoritative selected instant. Existing unavailable handling, accessible reading, central apparent temperature, Wind chill and other facts, precipitation marker, tower inscription, timeline behavior, and other themes remain intact. The reader stays projected and clipped to the masonry with brick texture visible through its weathered paint; no card, guide, shadow, or overlay keyline is introduced.
**Evidence:** `.codex/test-artifacts/189-ox120-park-mural-reader-hierarchy/README.md`; cycle closeout `.codex/history/189-ox120-park-mural-reader-hierarchy.md`.
**In-scope installed states:** Urban Park with a supported selected-time condition, a longer supplied forecast description, and a focused timeline scrub that changes the selected-time weather values; preserve existing unavailable handling.
**Visual objective:** Keep the entire reader in the blue masonry. Make the temperature the dominant anchor at 3× its current displayed size, the following weather icon secondary at about 34% of the temperature display size, and the description tertiary beneath them. Treat 60:30:10 as relative visual prominence, not an area allocation. Project the digits, icon, and description with the wall so their horizontal direction follows the running brick lines.
**Verification:** Inspect installed captures for blue-area containment, relative prominence, wall-perspective projection along the masonry courses, placement, long-description readability, masonry texture/clipping, and separation from the wall edge, fixed precipitation marker, and unchanged facts. Observe a focused selected-time scrub and check the accessible reading and unchanged forecast facts. Do not add or run automated tests unless separately authorized; no broad RTL, TalkBack, or system/device matrix.
**Slice board(s):** Product owner approved both complete packages on 2026-11-30 and directed the refreshed approved wording on 2026-12-01. Behavior package: `.codex/concepts/OX-120-park-mural-reader-hierarchy-behavior-board.dot` with SVG/PNG renders and Markdown contract. UI artwork package: `.codex/concepts/OX-120-park-mural-reader-hierarchy-ui-board.svg` with PNG render and Markdown contract. The behavior package governs the selected-time source and unchanged data semantics, blue-wall containment, 60:30:10 visual prominence, the resolved 3× temperature and 34%-of-temperature icon targets, wall-perspective alignment along masonry courses, and preserved scene treatment. The UI package governs the approved 3× study and identifies the 4× panel as an unselected comparison; its drawn icon remains illustrative of the 34% target. Connected-device reference `.codex/concepts/OX-120-urban-park-mural-reader-hierarchy-input-reference.png` is fingerprinted with the UI package as reference input; it is not installed acceptance evidence. Cycle 189's plan manifest and this roadmap entry record the current approval and SHA-256 fingerprints for every package file.

Behavior package file fingerprints (SHA-256):

- `.codex/concepts/OX-120-park-mural-reader-hierarchy-behavior-board.dot` — `2474fd850deac918f9397d3cfe3f00db76820585934a3049f23f749a0c1dce29`
- `.codex/concepts/OX-120-park-mural-reader-hierarchy-behavior-board.svg` — `4fa9c68e936f4fa9a451ef0c1ca2e4fd86ed61a07be3f3b0cd088fee2f4631af`
- `.codex/concepts/OX-120-park-mural-reader-hierarchy-behavior-board.png` — `169d4269ad7bb72a565325372fc480fc006bb2607b703c3633450ce620587000`
- `.codex/concepts/OX-120-park-mural-reader-hierarchy-behavior-board.md` — `27ec324dcfb41b3e7a7b1c8e937e9c4dc1a019c3a63b8a22ba2590ceb82624ca`

UI artwork package file fingerprints (SHA-256):

- `.codex/concepts/OX-120-park-mural-reader-hierarchy-ui-board.svg` — `632db16672b69a756e42e35006d141e3946540472d23c078e8a1feded0ca2577`
- `.codex/concepts/OX-120-park-mural-reader-hierarchy-ui-board.png` — `49c46daab58f801bd3150632b6e222b111e8d9a027c782f2aaf62899af0ddf74`
- `.codex/concepts/OX-120-park-mural-reader-hierarchy-ui-board.md` — `e60979a11fbb62b996a9d424f067dd891c6564b2eadee6b11acef499674cfebe`
- `.codex/concepts/OX-120-urban-park-mural-reader-hierarchy-input-reference.png` — `aa7673bc03037078768f4a732371aad154944e670c12825da7893e57c519894b`

**Owner sequencing, scope, approval, and sizing decision (2026-11-30):** The owner requested board creation for one Urban Park mural-reader hierarchy follow-up after OX-119. The owner specified that temperature, selected-time forecast icon, and description remain within the blue wall area and have 60:30:10 relative visual prominence; “prominence” does not mean area allocation. The owner further specified that the digits, icon, and text follow the horizontal running lines and that the text appears in perspective with the wall, then approved both complete board packages as displayed, accepting the illustrated icon placement to the temperature's right. In subsequent planning clarification, the owner specified the temperature at 3× its current displayed size and the icon at about 34% of the temperature display size (66% smaller, measured against the temperature display). These size targets remain separate from the prominence weights. The owner later requested full plan review; cycle 189 records its finalization while remaining PLANNED. Implementation requires a separate execution request.

**Owner board wording update (2026-12-01):** The owner directed the two approved board packages to state their resolved approval, placement, and sizing decisions. Their updated source and renders were displayed on X `:0`; the current package fingerprints above replace the prior package hashes. This editorial update leaves the OX-120 scope, acceptance, and PLANNED cycle state unchanged.

**Outcome summary:** The installed Urban Park reader now presents the selected-time temperature as the dominant mural element, the matching icon beside it, and the description below. All three use textured parchment pigment (`#F0E7CB`) projected onto the blue masonry, and the Park foreground uses a matte mural asset. The existing OX-120 evidence records supported, long-description, unavailable, and focused-scrub states; the owner-approved finish comparison shows the same installed `33°` / `FOG` state before and after the paint and wall-finish update. See `docs/reports/ox120-urban-park-mural-reader.md` for the implementation purpose, source changes, results, verification, and limits.

**Post-completion paint-finish board approval (2026-12-01):** After reviewing the complete retrospective behavior and UI packages, the product owner approved these exact artifacts. The behavior board records the unchanged selected-time inputs and fallbacks, shared parchment pigment and foreground texture, `pigmentAlpha = 0.76`, source-over blending, shared projection/clipping, and matte wall result. The UI board compares full before/current Pixel 3 XL captures and matching reader detail crops. This supplementary review records the completed finish; it does not reopen cycle 189 or change OX-120's DONE status or acceptance.

Approved retrospective behavior package file fingerprints (SHA-256):

- `.codex/concepts/urban-park-wall-reader-paint-finish-behavior.dot` — `a03e5e05f7ad1c8342727a805d424d8fdd1b0411e92de3ebd0a6d0a0b5f62796`
- `.codex/concepts/urban-park-wall-reader-paint-finish-behavior.svg` — `eccbd39d6ef057f9472c2ea0e09390b718dfe4cca18828c492614351b6ca4b8e`
- `.codex/concepts/urban-park-wall-reader-paint-finish-behavior.png` — `92b735b8db0f89880366ec78c4631f874173dddb9ab3ab454d2630e57240b775`
- `.codex/concepts/urban-park-wall-reader-paint-finish-behavior.md` — `f91130e6c09eb9f6269689303328b42f3fc5cafec28346bae4db35c1f12fd3c1`

Approved retrospective UI artwork package file fingerprints (SHA-256):

- `.codex/concepts/urban-park-wall-reader-paint-finish-ui.svg` — `3fc88c97e9929e8100e450d27af0f016d1bc54275c3c758be7c61432749efc5d`
- `.codex/concepts/urban-park-wall-reader-paint-finish-ui.png` — `638dfc4d69dc2c83da924b3cd5051b5a3df01ec67cd8b30b8d1a7e3fd73445ed`
- `.codex/concepts/urban-park-wall-reader-paint-finish-ui.md` — `fe8f33fc208fd5a5aaecdc7436eba7d8eaf399c6cf1ef17b5a132d7dfa68f112`
- `.codex/concepts/urban-park-wall-reader-finish-before.png` — `e8101f01ceffa77cb684378c40e6819ff15a7d137ab84ae99194048661495744`
- `.codex/concepts/urban-park-wall-reader-finish-before-detail.png` — `b723b6a2ed840d766cb924268245dcecf74d53d17ed5c19319f56ee796b9adde`
- `.codex/concepts/urban-park-wall-reader-finish-after.png` — `f740d261a315b639f084d51dcbe3d8beaadab74eb8c4197811908bd570757109`
- `.codex/concepts/urban-park-wall-reader-finish-after-detail.png` — `7c29719fdbd82ea545bbfa89ca4d491414875b58030a0280863b522e4ba47bbf`

**Owner-approved post-completion description/icon and blending experiment (2026-12-01):** The owner requested a follow-on one-off experiment for forecast-description legibility and brick-texture blending, approved the complete behavior and UI packages after display on X `:0`, and asked that the result be reported here. The experiment uses a centered sans-serif medium description, 3° counter-clockwise alignment around the lower-line start, native per-path weather-icon colors, and textured pigment at 0.82 icon-layer alpha. MULTIPLY darkened the artwork, OVERLAY dulled the icon, and SCREEN washed it out; default source-over was retained for readable color with visible brick grain. The installed result screenshot and the board's before/result comparison show different forecast moments. See `docs/reports/ox120-urban-park-mural-reader.md` for the change details, evidence, results, verification, and limits. This is an approved supplement to the existing OX-120 record; it does not create another slice, reopen cycle 189, alter OX-120's DONE status or acceptance, or assert additional selected-time interaction checks.

Approved supplementary behavior package fingerprints (SHA-256):

- `.codex/concepts/mural-painted-forecast-reader/behavior.dot` — `0d803f0f475077bf86892ac88cfc4cdcd0994fceb06c8ef194dc5412499368e7`
- `.codex/concepts/mural-painted-forecast-reader/behavior.svg` — `43fe818a0be65739dc4675d7c3a8e01d95125c4eb29caa8d422eb0a49b99b45c`
- `.codex/concepts/mural-painted-forecast-reader/behavior.png` — `641d14074ded0daf839a69618b5a51fb288e91a4fc3877b0731278700558d821`

Approved supplementary UI artwork package fingerprints (SHA-256):

- `.codex/concepts/mural-painted-forecast-reader/ui-artwork.svg` — `1f3c2ba0be705ac2145b590a87de48d2de618a10df569ba5375a6d1d47ee524b`
- `.codex/concepts/mural-painted-forecast-reader/ui-artwork.png` — `9870796f1b4396be04dc48220bb70b3807aba9ccc160a0942064593d53852bfc`

### OX-121 — Make Urban Park the default and return after theme selection — DONE

**Objective/scope:** Make the existing `Urban Park` the app's bundled free default on launch, while keeping `Living Urban Park` available as a bundled selectable theme. When a theme selection commits from Settings, close Settings and return to the forecast screen. Preserve the selected location, catalog, exact forecast instant, facts, and existing selection semantics. A failed asynchronous installed-theme selection remains in Settings. Do not change artwork, weather interpretation, forecast data, or persistence of a user-selected bundled alternative.
**Depends on:** OX-41, OX-33, OX-69, OX-99.
**Exit:** A cold launch shows Urban Park and Settings marks it as bundled free and active, with Living Urban Park available. Selecting either bundled park theme closes Settings and shows that theme on the forecast screen. The selection does not change the selected location, catalog, exact selected instant, or forecast facts and does not trigger a catalog request. Existing installed-theme selection returns after a successful commit and keeps Settings open on an unsuccessful load.
**Evidence:** `.codex/test-artifacts/190-urban-park-default-and-settings-return/README.md`; cycle closeout `.codex/history/190-urban-park-default-and-settings-return.md`; archived plan `.codex/history/plans/190-urban-park-default-and-settings-return.md`.
**In-scope installed states:** Cold launch on Urban Park; Settings with Urban Park active and Living Urban Park available; choosing Living Urban Park and returning to the forecast; choosing Urban Park and returning; a cold launch after a bundled selection.
**Visual objective:** Keep the current forecast screen appearance and show Urban Park as the launch world. In Settings, display Urban Park as the active bundled-free entry and Living Urban Park as an available bundled entry; after either selection, show the chosen world on the forecast screen with Settings closed.
**Verification:** Focused catalog/world unit tests; debug build/install; installed cold-launch capture; installed Settings capture; direct selection of both bundled park themes and captures confirming each returns to the forecast. No broad RTL, TalkBack, or system/environment matrix.
**Slice board(s):** Product owner approved both complete board packages on 2026-12-01. The behavior package `.codex/concepts/OX-121-urban-park-default-behavior-board.dot` governs the cold-launch default, theme-role mapping, commit/return semantics, and preserved forecast state. The UI artwork package `.codex/concepts/OX-121-urban-park-default-ui-artwork-board.svg` shows the cold-launch screen, Settings roles, and the forecast after each bundled selection. The packages constrain this slice to theme/catalog roles and Settings visibility; scene artwork, weather semantics, forecast data, and bundled-choice persistence remain unchanged.

Approved behavior board package file fingerprints (SHA-256):

- `.codex/concepts/OX-121-urban-park-default-behavior-board.dot` — `3a0e0b9ed9587e497a53479c92036b11d3d3b9f134dd045bbbeb186be566cb82`
- `.codex/concepts/OX-121-urban-park-default-behavior-board.svg` — `64192d890d28848a3d8266318264135bcdd93516f523f2273f26b63df2d644d9`
- `.codex/concepts/OX-121-urban-park-default-behavior-board.png` — `cad9ed6868cc29568295be215de302e3c8bbd09943b5ba8b048041b676de3798`
- `.codex/concepts/OX-121-urban-park-default-behavior-board.md` — `3c9a230cfb00575f6fee8ed5c1edbaaa7e4f76a4979d3295b000841624539b4d`

Approved UI artwork board package file fingerprints (SHA-256):

- `.codex/concepts/OX-121-urban-park-default-ui-artwork-board.svg` — `9ce3c018ee528fce5f6998509f8ca54d8a59f7afa5f62b4de2b68638f21f36a6`
- `.codex/concepts/OX-121-urban-park-default-ui-artwork-board.png` — `917cb430240c5793a729373f5f107f509c536c52da7cd742b836cc4b2e1d2fde`
- `.codex/concepts/OX-121-urban-park-default-ui-artwork-board.md` — `ffd508cef25d77b86fc63fee6d1625d322ba808e98f9ccd94018387cdf85c3a6`

The UI board contract's stale pending-approval line was corrected to match the recorded owner approval; its approved SVG and PNG renders are unchanged.

**Verification result:** Focused `CatalogWorldChoiceTest` and `ScenePackInstallerTest` passed. The full suite completed with 266 tests, 6 failures, and 2 skipped. The six failures are in `SimulatedCatalogSourceTest` (three assertions), `DebugOx05AstronomySidecarTest`, `OpenMeteoCatalogMapperTest`, and `ScenePackResourceValidatorTest`; none is in a changed path. Installed Pixel 3 XL captures show the default and both selection-return states. The app-owned installed-theme branch was not exercised on-device; the code closes Settings only after a successful commit. See the evidence README for exact failure messages and capture names.

**Owner direction (2026-12-01):** The owner superseded OX-41's previous default-role choice: Urban Park takes the bundled free/default role, and Living Urban Park remains selectable. The owner authorized an experimental reverse sequence for this slice: implement and test first, then prepare and review behavior/UI boards, record evidence, close, commit, and push. The approval and fingerprints above identify the complete reviewed packages.

### OX-122 — Show the selected local date on the Urban Park sign — DONE

**Objective/scope:** In Urban Park only, show the selected forecast date on the existing wooden sign: the uppercase three-letter weekday (for example, `TUE`) on the arched header, and the spelled-out uppercase month and day number (for example, `JANUARY 28`) on the lighter crossboard below it. Enlarge the month/day line and center both it and the weekday on their respective boards. Derive the displayed date from the authoritative selected instant in the selected location's IANA timezone and update it as timeline scrubbing reaches another local date. Keep the existing sign artwork, timeline selection and gestures, weather facts, and all other worlds unchanged. Do not show a year or alter forecast data.
**Depends on:** OX-115.
**Exit:** On the installed Urban Park surface, the selected weekday appears on the wooden arch and the spelled-out month/day appears enlarged on the lighter crossboard below it. Both lines follow the sign's counterclockwise perspective angle and remain centered on and contained within their wood surfaces. Daily and hourly timeline scrubbing keep the date tied to the exact selected instant; crossing local midnight updates it, including a month or year boundary. Focused tests verify local-date derivation, formatting, and text placement. The date remains available in the scene's accessible description. Existing timeline selection, weather facts, sign artwork, and other worlds remain intact.
**Evidence:** `.codex/test-artifacts/191-park-selected-date-sign/README.md`; cycle closeout `.codex/history/191-park-selected-date-sign.md`.
**In-scope installed states:** Urban Park on the currently selected date; a selected date reached through daily scrubbing; and a selected date reached through hourly scrubbing across local midnight.
**Visual objective:** Put a legible weekday on the wooden arch and a larger, spelled-out month/day on the lighter crossboard below. Center each label on its board and angle it a few degrees counterclockwise to follow the sign. Keep the blue sign face, surrounding forecast facts, and scene composition unchanged.
**Verification:** Run the focused selected-date formatting test; build and install the debug app; capture the actual Pixel 3 XL screen before and after implementation; observe the spelled-out sign label while daily scrubbing to a different local date and hourly scrubbing across local midnight; inspect date readability and accessible scene description. No broad RTL, TalkBack, or system/environment matrix.
**Slice board(s):** Product owner approved both complete packages as displayed on 2026-12-01. Behavior package: `.codex/concepts/OX-122-urban-park-selected-date-sign-behavior-board.dot` with SVG/PNG renders and Markdown contract. UI artwork package: `.codex/concepts/OX-122-urban-park-selected-date-sign-ui.svg` with PNG render and Markdown contract. The behavior package governs selected-instant/local-zone projection, formatting, date boundaries, accessibility, final sign geometry, and preserved scope. The UI package embeds the connected Pixel 3 XL before-capture, latest final-position capture, and selected-date transition captures. The transition captures predate the final 7-pixel weekday adjustment and demonstrate date behavior only; the latest Saturday detail governs final placement. Package review-stage labels remain exactly as submitted and approved; the approval record and fingerprints below resolve their status without changing those files.

Approved behavior package file fingerprints (SHA-256):

- `.codex/concepts/OX-122-urban-park-selected-date-sign-behavior-board.dot` — `6284f43b44ab54a2f450f22e633903ba461ca381ac73634148a3392c1b2379d8`
- `.codex/concepts/OX-122-urban-park-selected-date-sign-behavior-board.svg` — `d43042ca027243c42b411e4f2cac90cdc33669fe51d68742b6eb4028a3a13fc2`
- `.codex/concepts/OX-122-urban-park-selected-date-sign-behavior-board.png` — `2e6fca69306295dca6699e0f8bc97c6ed21763bf0ba4f3517b919942a0ac94ae`
- `.codex/concepts/OX-122-urban-park-selected-date-sign-behavior-board.md` — `a1a98210ae0483e1d4e1002960b9a81d6628ef07df0549e1f3e9f2e3af1aa101`

Approved UI artwork package file fingerprints (SHA-256):

- `.codex/concepts/OX-122-urban-park-selected-date-sign-ui.svg` — `a46036b1c8bf49151963099d0acf36dd08b029e6baa44dc960016a797ac51d90`
- `.codex/concepts/OX-122-urban-park-selected-date-sign-ui.png` — `3004cb991a0c42b46bb82a0e32f927dc5e10ae7acf5629415acad37e8c687812`
- `.codex/concepts/OX-122-urban-park-selected-date-sign-ui.md` — `0bacd3e7adf09a67e199d58dfeeef7041c43096b8c2b17af403345bec07fed52`

**Owner execution direction (2026-12-01):** The owner requests the implementation and focused verification before board creation, followed by evidence documentation, commit, and push. This is the explicitly authorized experimental sequence for OX-122; it does not broaden the behavior or visual scope above.

**Owner steering (2026-12-01):** Do not create behavior or UI boards until the owner explicitly asks for board creation. Keep cycle 191 at `PLANNED` / `SLICE` and the plan at DRAFT; board preparation, plan finalization, activation, closeout, and next-cycle work are deferred.

**Owner board-creation direction (2026-12-01):** The owner explicitly requested behavior and UI board creation using the screen captures and code diff, superseding the prior creation hold. This advances cycle 191 to `PLANNED` / `BOARDS`; approval remains pending review of the rendered artifacts.

**Owner board approval (2026-12-01):** After both rendered packages were displayed on X `:0` and linked for review, the product owner approved the exact behavior and UI artwork files. Approval satisfies the board gate for the authorized reverse sequence; the installed captures retain the evidence limits stated above.

### OX-123 — Paint the Urban Park location name on the water tower — DONE

**Objective/scope:** Place the dynamic selected-location name on the upper band of the Urban Park water-tower face. Use regular serif lettering in black with zero outline stroke and MULTIPLY compositing. Prefer one centered line, then wrap longer city names at spaces into at most two centered lines. Preserve the selected-location source, location selector action, forecast facts, wall reader, selected-time behavior, timeline behavior, and all other worlds.
**Depends on:** OX-117, OX-118, OX-115.
**Exit:** Installed Urban Park captures on the Pixel 3 XL show Florence, San Francisco, Rio de Janeiro, Ho Chi Minh City, and Thiruvananthapuram as readable one-line tower inscriptions and San Cristóbal de La Laguna as two centered lines. The label uses the tank-face projection and clipping, with black MULTIPLY pigment and no outline. The selected location continues to drive the name; the inscription action opens the selector and a focused timeline scrub continues to update the wall reader. Evidence records the device/profile, selected city and time, and captured states.
**Evidence:** `.codex/test-artifacts/192-urban-park-location-contrast/README.md`; report `docs/reports/ox123-urban-park-location-contrast.md`; cycle closeout `.codex/history/192-urban-park-location-contrast.md`; archived plan `.codex/history/plans/192-urban-park-location-contrast.md`.
**In-scope installed states:** Urban Park with Florence; one-line names San Francisco, Rio de Janeiro, Ho Chi Minh City, and Thiruvananthapuram; two-line San Cristóbal de La Laguna; selector screen; focused timeline scrub.
**Visual objective:** Paint the selected city name into the upper portion of the water-tower face with readable regular serif lettering that darkens the tank through MULTIPLY blending while keeping the inscription within the face.
**Verification:** Inspect the installed city-name captures for position, readability, fitting, and surface integration. Confirm the selected-location source and selector action, then observe a focused timeline scrub and wall-reader update. python scripts/dev.py run --serial 8AKY0M32X passed. python scripts/dev.py test completed 274 cases, with 6 failures and 2 skipped; details are in the report. No broad system or accessibility matrix is claimed.
**Slice board(s):** The product owner approved the behavior and UI artwork boards on 2026-12-03. Behavior package: .codex/concepts/OX-123-urban-park-water-tower-inscription/behavior.dot with SVG/PNG renders and behavior-contract.md. UI artwork package: .codex/concepts/OX-123-urban-park-water-tower-inscription/ui-artwork.svg with PNG render. These boards govern the selected-name flow, one-line-first fit and two-line wrap, regular serif, black MULTIPLY pigment, water-tower face placement, projection and clipping, and the tested Pixel 3 XL city-name appearances. Cycle 192 and Slice OX-123 remain the identifiers for this work.

Approved behavior board package fingerprints (SHA-256):

- .codex/concepts/OX-123-urban-park-water-tower-inscription/behavior.dot — 06d1dfe61a4873d1239ae1f7f7af30e4c00ef020cb81de074c7df2b838f310e8
- .codex/concepts/OX-123-urban-park-water-tower-inscription/behavior.svg — 8d1a21ad9d0277f37bce52df4859878fc4c7e8c2049be99c10a3b1b4f9fe5cfe
- .codex/concepts/OX-123-urban-park-water-tower-inscription/behavior.png — d9788af04b7e05759bdc9c4d6cbb9340222c89ea7da929926f95443d8ca3488c
- .codex/concepts/OX-123-urban-park-water-tower-inscription/behavior-contract.md — 065f62acf2abfdb5b5a26032831e8e45f07dc1f5689f063d249151324bd1b167

Approved UI artwork board package fingerprints (SHA-256):

- .codex/concepts/OX-123-urban-park-water-tower-inscription/ui-artwork.svg — 0ad1711226d6c7d9aae875a6fd97f52a3529927ebc0ba079cdd4ea1e39600cf3
- .codex/concepts/OX-123-urban-park-water-tower-inscription/ui-artwork.png — 0d6d379689be63151b873ce891d220cb0e4e402ad9d88847b1037d21e5159098

**Implementation and closeout (Cycle 192-urban-park-location-contrast / Slice OX-123; 2026-12-03):** The selected-location inscription moved from the brick mural to the upper water-tower face on the Middleground plane. The app now uses regular serif lettering, black pigment at 0.78 alpha, zero stroke width, and MULTIPLY blending. The shared painted-data surface supports optional pigment compositing and one-line-first fitting; tested names fit one line or wrap to two lines. Pixel captures show Florence, San Francisco, Rio de Janeiro, Ho Chi Minh City, Thiruvananthapuram, and San Cristóbal de La Laguna. Post-style Pixel 3 XL interactions confirm the wall reader changes from 42° PARTLY CLOUDY to 62° CLOUDY OR OVERCAST across a focused timeline scrub, Florence remains on the tower, and tapping the inscription opens Locations. The product owner approved the updated report and roadmap summary on 2026-12-03. The archived plan preserves the owner-authorized reverse sequence and records that plan finalization followed implementation, without claiming a pre-implementation plan review. Report: docs/reports/ox123-urban-park-location-contrast.md.

### OX-124 — Put selected-time wind facts on the Urban Park banner — DONE

**Objective/scope:** Move the Urban Park wind readout from the lower floating fact row to the blue flag beside the water tower. Place a small wind glyph above a larger direction and feels-like temperature line (for example, `NW (-34)`), with the already formatted speed and selected unit on its own line beneath. Do not print a `WIND` heading. Preserve the selected-time source, precipitation and humidity facts, and all non-Urban-Park layouts.
**Depends on:** None.
**Exit:** On an installed Urban Park screen, the banner shows the selected time's direction, feels-like temperature, and formatted speed; an hourly scrub changes the banner reading with the selected point; the lower wind column is absent while precipitation and humidity remain; other worlds retain their existing wind row; unsupported direction, feels-like temperature, or speed remains unavailable. Evidence records the installed state and interaction.
**Evidence:** Cycle history `.codex/history/193-urban-park-wind-banner.md`; archived plan `.codex/history/plans/193-urban-park-wind-banner.md`; device evidence `.codex/test-artifacts/193-urban-park-wind-banner/README.md`; report `docs/reports/ox124-urban-park-wind-banner.md`.
**Slice board(s):** The product owner approved the behavior package on 2026-12-03: `.codex/concepts/OX-124-urban-park-wind-banner-behavior-board.dot` with SVG and PNG renders. The product owner approved the UI artwork package on 2026-12-03: `.codex/concepts/OX-124-urban-park-wind-banner-ui-board.svg` with PNG render. The cycle plan records the SHA-256 fingerprint of each package artifact against OX-124. Both packages were created after implementation and device verification under the authorized reverse sequence.

**Outcome:** The installed Urban Park banner updates from `E (29)` / `1 mph` at 7:00 AM to `SE (54)` / `5 mph` at 11:53 AM after hourly scrubbing. Precipitation and humidity remain in the lower row. The debug app launched on the connected Pixel 3 XL; focused wind and compass tests passed. The full test command completed 274 tests with 6 failures and 2 skips; the exact failures and untested limits are recorded in the report and evidence index. The documentation package was approved by the product owner on 2026-12-03.

### OX-125 — Refine the Urban Park tower inscription style — DONE

**Objective/scope:** Refine only the selected-location inscription already placed on the Urban Park water tower. Use the bundled Lora Italic font, gently bend the glyphs to follow the tank's curve, and use muted umber pigment (`#5B493A`) with normal compositing on the warm ivory tank. Fit each normalized city name as one centered line by reducing size from 108 px to 20 px, then apply only the existing bounded horizontal compression if needed. Preserve the tower face geometry and projection, selected-location source and selector action, accessibility semantics, forecast facts, wall reader, selected-time behavior, timeline behavior, and all other worlds. Keep both font assets and their SIL Open Font License notices intact.
**Depends on:** OX-123.
**Exit:** Installed Urban Park evidence on the connected Pixel shows a short name and long names including Winston-Salem and San Cristóbal de La Laguna clearly contained in the tower inscription band. The Lora lettering follows the tower's shallow curve, remains readable on the ivory face, and uses the approved umber pigment. The inscription still reflects the selected location and opens the existing selector; a focused timeline scrub leaves the selected-time wall reader working. Evidence records the device, selected names, and checked interactions.
**Evidence:** `.codex/test-artifacts/194-urban-park-inscription-style/README.md`; cycle history `.codex/history/194-urban-park-inscription-style.md`.
**In-scope installed states:** Urban Park with a short selected city name, Winston-Salem, and San Cristóbal de La Laguna; location selector opened from the inscription; focused selected-time scrub.
**Visual objective:** Make the painted location label feel like a restrained, legible umber inscription that follows the tank's surface curve and harmonizes with its warm ivory paint.
**Verification:** Build and install on the connected Pixel 3 XL; inspect the short and long city-name inscriptions on the live device; verify the label opens the existing selector and remains tied to the selected location; confirm a focused timeline scrub continues to update the wall reader. Preserve actual installed screenshot evidence for the checked states. No broad RTL, TalkBack, or system/environment matrix.
**Slice board(s):** The product owner approved both complete packages on 2026-12-03. Behavior: `.codex/concepts/OX-125-urban-park-inscription-style/behavior.dot` with SVG/PNG renders and `behavior-contract.md`. UI artwork: `.codex/concepts/OX-125-urban-park-inscription-style/ui-artwork.svg` with PNG render. The cycle manifest records every package artifact fingerprint.
**Outcome:** The installed Pixel 3 XL shows Florence, Winston-Salem, and San Cristóbal de La Laguna in the approved curved Lora Italic umber treatment. The two long names fit on one line. Tapping the inscription opens Locations, and a focused timeline scrub changes the selected time and wall-reader values. Evidence: `.codex/test-artifacts/194-urban-park-inscription-style/README.md` and its five installed screenshots; cycle history: `.codex/history/194-urban-park-inscription-style.md`.

### OX-126 — Show the full weekday on the Urban Park date sign — DONE

**Objective/scope:** In Urban Park only, replace the abbreviated uppercase weekday on the selected-date arch with the full title-case weekday name (for example, `Thursday`) above the existing uppercase month/day line (for example, `DECEMBER 3`). Center the weekday over the month/day wording and align both text regions to the sign's counterclockwise perspective. Preserve the authoritative selected instant and location time zone, month/day formatting, accessible date description, selected-date behavior, sign artwork, timeline interactions, weather facts, and all other worlds.
**Depends on:** OX-122.
**Exit:** Focused tests show the full weekday name for selected local dates, retain month/day and accessible date text, and confirm final text-region centering, 9 px left / 11 px down placement, and 2-degree counterclockwise slope. An installed Pixel capture shows the full weekday clearly above the month/day line on the arch/crossboard. No post-refinement device scrub claim is required; date selection semantics remain covered by focused formatting and boundary tests.
**Evidence:** `.codex/test-artifacts/195-ox126-weekday-refinement/README.md`; report `docs/reports/ox126-urban-park-weekday-refinement.md`; cycle closeout `.codex/history/195-ox126-weekday-refinement.md`.
**In-scope installed states:** Urban Park sign before refinement with the abbreviated weekday; final installed sign with full weekday above the month/day line.
**Visual objective:** Give the arch a readable full weekday label, centered over the spelled-out month/day crossboard and matching its perspective while retaining the existing sign and scene composition.
**Verification:** `./gradlew :app:testDebugUnitTest --tests com.oxygen.weather.timeline.presentation.scene.UrbanParkDateSignTest` passed. `python scripts/dev.py run --serial 8AKY0M32X` built, installed, and launched the debug app on Pixel 3 XL. The final capture shows Thursday / DECEMBER 3; the before capture shows SAT / DECEMBER 5. These captures use different selected dates. `git diff --check` passed. No broad system/accessibility matrix or post-refinement scrub interaction is claimed.
**Slice board(s):** The product owner approved both rendered packages on 2026-12-03 after the UI artwork was made self-contained and displayed. Behavior: `.codex/concepts/OX-126-urban-park-weekday-refinement/behavior.dot` with SVG/PNG renders and contract. UI artwork: `.codex/concepts/OX-126-urban-park-weekday-refinement/ui-artwork.svg` with PNG render and contract. These packages govern the selected-date weekday/month-day relationship, final sign geometry, accessible date preservation, and approved visual comparison.

Approved behavior board package fingerprints (SHA-256):

- `.codex/concepts/OX-126-urban-park-weekday-refinement/behavior.dot` — `3c608ad824ffd29bb991f75a5f8040b9116fa9c41d7549b6aa43b01e53ebab39`
- `.codex/concepts/OX-126-urban-park-weekday-refinement/behavior.svg` — `c8ea6506268152eb887d1eb66765a5cba22ee0275cd68966bec8944c3ad4c889`
- `.codex/concepts/OX-126-urban-park-weekday-refinement/behavior.png` — `8a57f667b60e6a54d92844eeb3370b48360a4156cb8723166e10fcf504e2b162`
- `.codex/concepts/OX-126-urban-park-weekday-refinement/behavior-contract.md` — `c2a98a33527dc94babe290806f0786dd2ac15bf5d3ea5cb7af04de1e0d4aefdb`

Approved UI artwork board package fingerprints (SHA-256):

- `.codex/concepts/OX-126-urban-park-weekday-refinement/ui-artwork.svg` — `5f4ceda9139d84448ba444ac00c073faf201e695dc44589d6299e4d6758a875a`
- `.codex/concepts/OX-126-urban-park-weekday-refinement/ui-artwork.png` — `431802a18a9a28923237dd5dd52f9954f644b3e89beed7f281bcf9d3c8df6dfc`
- `.codex/concepts/OX-126-urban-park-weekday-refinement/ui-artwork.md` — `54785929046653e7ca2e8db9e62699696e6a25cda04f9e67745667a0f097d0c8`
- `.codex/concepts/OX-126-urban-park-weekday-refinement/sign-before-detail.png` — `6aea5955b09df96f895b7e3278a2776f750eeb2afce557b5364ef2af7c94aeae`
- `.codex/concepts/OX-126-urban-park-weekday-refinement/sign-after-detail.png` — `c61570b8cfdad3d7b33440bb86c02b9610eb3b3a7412ecc95161613ba7edacb6`

### OX-127 — Refine the Urban Park wind banner reading — DONE

**Objective/scope:** In Urban Park only, replace the wind glyph and feels-like temperature banner content with a `Wind` heading in UnifrakturCook Bold and one left-aligned line containing the selected wind direction abbreviation, a space, and formatted speed (for example, `NE 7 mph`). Do not show the wind glyph or feels-like temperature in the banner or its accessibility description. Keep the existing selected-time source, unit formatting, unavailable-value behavior, lower precipitation and humidity facts, and other-world layouts. Leave canonical fixture code and values unchanged.
**Depends on:** OX-124.
**Exit:** The focused banner test verifies direction and formatted speed share one line, unsupported fields remain unavailable, and the accessibility description contains wind direction and speed without feels-like temperature. The installed Pixel banner shows the UnifrakturCook heading with the icon-free, left-aligned direction/speed line; a focused hourly scrub changes the reading with the selected point. The original fixture code and values remain unchanged.
**Evidence:** `.codex/test-artifacts/197-urban-park-wind-banner-refresh/README.md`; cycle history `.codex/history/197-urban-park-wind-banner-refresh.md`; archived plan `.codex/history/plans/197-urban-park-wind-banner-refresh.md`.
**In-scope installed states:** Urban Park daily reading and hourly reading before and after a focused scrub.
**Visual objective:** Give the banner a typographic `Wind` heading above one readable, left-aligned direction and speed line while retaining the blue flag and existing scene.
**Verification:** Run the focused banner test; build and install on the connected Pixel 3 XL; inspect the icon-free banner and observe direction/speed update during an hourly scrub; keep actual screenshots. No broad RTL, TalkBack, or system/environment matrix.
**Slice board(s):** Product owner approved the behavior package and UI artwork package on 2026-12-04. Behavior: `.codex/concepts/OX-127-urban-park-wind-banner-refresh/behavior.dot` with SVG/PNG renders and `behavior-contract.md`. UI artwork: `.codex/concepts/OX-127-urban-park-wind-banner-refresh/ui-artwork.svg` with PNG render, `ui-artwork.md`, and the before/after banner detail crops. These packages record the selected-time projection and unavailable-value behavior, the icon-free UnifrakturCook heading, the single direction/speed line, and removal of feels-like from visual and accessible output. Both packages were created after implementation and device verification under the owner-authorized reverse sequence.

Approved behavior board package fingerprints (SHA-256):

- `.codex/concepts/OX-127-urban-park-wind-banner-refresh/behavior.dot` — `f5ef1cdf08bec2f7577733408d44959ef49b14aeef18d7f169aa14af838aa279`
- `.codex/concepts/OX-127-urban-park-wind-banner-refresh/behavior.svg` — `e89ebb091326d9c4689e09f77cc0b0fdba421f24d74cc7c05180cc191a40ae4a`
- `.codex/concepts/OX-127-urban-park-wind-banner-refresh/behavior.png` — `f94ac06b15357aa474efd666140b237d62812ff70850c0c1d0eafac1eb06793b`
- `.codex/concepts/OX-127-urban-park-wind-banner-refresh/behavior-contract.md` — `cdb3d9dec27661bbb18e36fca8faeae215c7b6a2b56aae7713be171c660b1213`

Approved UI artwork package fingerprints (SHA-256):

- `.codex/concepts/OX-127-urban-park-wind-banner-refresh/ui-artwork.svg` — `17f70f95f8c4b6cf68899b3dd52a7708ebfde816e69f3e9114ff41fde0406fe1`
- `.codex/concepts/OX-127-urban-park-wind-banner-refresh/ui-artwork.png` — `bdf87681e1a7fc597021a5df1b015733900dc041480a99550a7f2e955a8def9c`
- `.codex/concepts/OX-127-urban-park-wind-banner-refresh/ui-artwork.md` — `2da23c9535c2d7ca40bae7d0ec8b1749fe00459b3bb3490e33267bff2e9f9d56`
- `.codex/concepts/OX-127-urban-park-wind-banner-refresh/banner-before-detail.png` — `000f7ebe1033096e62b46ed83cf92667af45c3ab88a7d93b47ac39a53fb6ebec`
- `.codex/concepts/OX-127-urban-park-wind-banner-refresh/banner-after-detail.png` — `c1ec30c1dfbe0e3a46757fde127be25d64ef1336e44a65d1889af8bbdf59df8c`

**Outcome (Cycle 197 / OX-127; 2026-12-04):** The installed icon-free Urban Park flag shows `Wind` in UnifrakturCook Bold above the selected direction abbreviation and formatted speed on one left-aligned line. A focused hourly scrub changed the banner from `S 6 mph` at 7:00 AM to `N 7 mph` at 5:42 AM. The focused banner test passed; the debug build installed and launched on Pixel 3 XL. Feels-like is omitted from visual and accessible banner output; fixture code and values are unchanged. Evidence: `.codex/test-artifacts/197-urban-park-wind-banner-refresh/README.md`; report: `docs/reports/ox127-urban-park-wind-banner-refresh.md`; cycle closeout: `.codex/history/197-urban-park-wind-banner-refresh.md`.

### OX-128 — Move Urban Park location entry to the blue sign — DONE

**Objective/scope:** In Urban Park only, show the selected city and its first available administrative area on separate lines on the blue chalkboard sign beneath the lamp-post. Make the full blue board face the location-selection trigger for the existing Locations view. Keep the selected date and local clock on the tower. Preserve the current location-selection and return flow, selected forecast point, forecast facts, and other-world layouts.
**Depends on:** OX-118 and OX-125.
**Exit:** Focused tests verify the city and administrative area render on separate lines, retain their accessible location description, and fit within the board target. The installed Pixel 3 XL screen shows both lines on the blue sign while date and local time remain on the tower. Tapping an unlettered part of the board opens Locations, and returning restores the selected forecast. Record actual installed captures and focused interaction outcomes.
**Evidence:** `.codex/test-artifacts/199-urban-park-blue-location-board/README.md` and captures; `.codex/history/199-urban-park-blue-location-board.md`; archived plan `.codex/history/plans/199-urban-park-blue-location-board.md`.
**In-scope installed states:** Urban Park sign and tower before selector entry, Locations opened from an unlettered part of the blue board, and return to the selected forecast.
**Visual objective:** Put the location label and entry action together on the blue sign beneath the lamp-post, with city and administrative area on distinct lines and time/date retained on the tower.
**Verification:** `./gradlew :app:testDebugUnitTest --tests com.oxygen.weather.timeline.presentation.scene.UrbanParkLocationSignTest`; `python scripts/dev.py run --serial 8AKY0M32X`; inspect installed captures and test the blue-board selector action and return. No broad RTL, TalkBack, or system/environment matrix.
**Slice board(s):** Product owner approved the complete behavior and UI artwork packages on 2026-12-07. Behavior: `.codex/concepts/OX-128-urban-park-location-blue-board/behavior.dot` with SVG/PNG renders and `behavior-contract.md`. UI artwork: `.codex/concepts/OX-128-urban-park-location-blue-board/ui-artwork.svg` with PNG render, including before, installed, and selector states. The behavior package governs the two-line location label, full-board trigger, existing selector/return flow, and tower date/time. The artwork package records the installed blue sign placement and selector state. Both packages followed implementation and device verification under the owner-authorized reverse sequence.

Approved behavior board package fingerprints (SHA-256):

- `.codex/concepts/OX-128-urban-park-location-blue-board/behavior.dot` — `1470a3627c01d1cab463983a84d4386c1fcbc424a1402e306216f8f7c7a82e83`
- `.codex/concepts/OX-128-urban-park-location-blue-board/behavior.svg` — `c101634f38360f55e97b3d8369c54e3e70a7c56266a9ada151f878461a8c8dae`
- `.codex/concepts/OX-128-urban-park-location-blue-board/behavior.png` — `6391eb1950011093af75a16e52a5dfe5d423a825deba6dedd2402f2b6d6e0fb5`
- `.codex/concepts/OX-128-urban-park-location-blue-board/behavior-contract.md` — `003a0d18bd600bdff4f6ab8ee847424a43c0f82d850986efc0f4f8d0c214a8bd`
- `.codex/concepts/OX-128-urban-park-location-blue-board/before-reference.png` — `6d7f84ebaaec59518987abc04248c521cce4d9cc1abf3836d4c3d1437cca697e`

Approved UI artwork board package fingerprints (SHA-256):

- `.codex/concepts/OX-128-urban-park-location-blue-board/ui-artwork.svg` — `b487573d966317f41d9144f2fde8bd57b8aeadcd7a06a79208fa72bfcd30ad57`
- `.codex/concepts/OX-128-urban-park-location-blue-board/ui-artwork.png` — `a0d54536d23324a5f217d7bb2c327e888a9f43600915ed2db824706ea0c8fa97`
- `.codex/concepts/OX-128-urban-park-location-blue-board/after-installed.png` — `fa37ecb9bfb020061ac1ec7a5d98a226d5e226b85778917ba3f0f16b3e8253a8`
- `.codex/concepts/OX-128-urban-park-location-blue-board/selector-open.png` — `35ff767ea0187762528a7034e800cbd7229c0a15159d5c6b467c94510bfdda7b`
- `.codex/concepts/OX-128-urban-park-location-blue-board/before-reference.png` — `6d7f84ebaaec59518987abc04248c521cce4d9cc1abf3836d4c3d1437cca697e`

**Owner sequencing decision and outcome (Cycle 199 / OX-128; 2026-12-07):** The owner authorized implementation before boards, approved the implementation, and then approved both complete board packages. The selected city and administrative area now appear on separate lines on the blue board, whose full face opens Locations; the local date and time remain on the tower. The focused test passed, and installed Pixel interactions confirmed selector entry from an unlettered board area and return to the same selected forecast. The existing roadmap NEXT item remains unchanged.

### OX-129 — Show selected-location population on the Urban Park sign — DONE

**Objective/scope:** Carry the optional integer population supplied by Open-Meteo geocoding through place search, saved-location Room storage, and selected-location state. In Urban Park only, show `POP: <integer>` above “Welcome To” on the sign's projected foreground face. Omit the line when population is absent. Keep the existing city and administrative-area lines below it. Preserve location-selection flow, forecast selection, weather facts, date/time display, and other themes.
**Depends on:** WX.17, WX.18, WX.19, and OX-128.
**Exit:** Focused fixtures verify optional geocoding parsing, saved-location round-trip and v3-to-v4 migration, population propagation through candidate selection, and sign rendering/omission. On the installed Pixel 3 XL, selecting Florence, Alabama displays `POP: 40026`; changing selection to Chicago displays the returned `POP: 2664452`; restoring Florence updates the sign back to `POP: 40026`. The label follows the sign's foreground perspective plane.
**Evidence:** `.codex/test-artifacts/200-ox129-population-sign/README.md` and captures/reports; cycle closeout `.codex/history/200-ox129-population-sign.md`; archived plan `.codex/history/plans/200-ox129-population-sign.md`.
**In-scope installed states:** Before-change Urban Park; selected Florence, Alabama; selected Chicago, Illinois; Florence restored. Population-absent behavior is covered by focused tests and the legacy Room migration, not a separate installed no-population location.
**Visual objective:** Place a compact population line above “Welcome To” and align it to the sign's existing projected surface; retain the rest of the sign and scene.
**Verification:** Focused `OpenMeteoPlaceSearcherTest`, `UrbanParkLocationSignTest`, `CanonicalForecastProjectionTest`, and `LocationSelectorControllerTest`; focused `CatalogStorageDatabaseTest` Android instrumentation; debug install on Pixel 3 XL; actual selection of Chicago and restoration of Florence; `git diff --check`. No broad app/system/accessibility matrix.
**Slice board(s):** The owner approved the complete behavior and UI artwork boards on 2026-12-08 after implementation and focused verification. Behavior board: `.codex/concepts/EXP-2026-12-population-sign-behavior.dot` with SVG/PNG renders and `.codex/concepts/EXP-2026-12-population-sign-board.md`. UI artwork board: `.codex/concepts/EXP-2026-12-population-sign-ui-artwork.svg` with PNG render and the embedded installed Pixel capture `.codex/concepts/EXP-2026-12-population-sign-installed-pixel.png`. The boards govern optional population handling, Room compatibility, selected-location updates, the sign's perspective geometry, and preservation constraints.

Approved behavior board package fingerprints (SHA-256):

- `.codex/concepts/EXP-2026-12-population-sign-behavior.dot` — `e86253e4b5839dfc3e5f33e0799fcd723bacc3df679ce62deac7f8c25c8667b7`
- `.codex/concepts/EXP-2026-12-population-sign-behavior.svg` — `9578009dc0776e0a51e90ca01bee02f9795b1168151903c76c133a41fae7f710`
- `.codex/concepts/EXP-2026-12-population-sign-behavior.png` — `f3da4a054ef9ccb10cb2bc457968c5f4f9bb5ac9e624514ac6a24777926e6bc5`
- `.codex/concepts/EXP-2026-12-population-sign-board.md` — `fe4512a04f1fa35e74fe07b5b943cfb3d4cc6205768407b64472be29cfc2907c`

Approved UI artwork board package fingerprints (SHA-256):

- `.codex/concepts/EXP-2026-12-population-sign-ui-artwork.svg` — `168d8597ded7e2b370e5e7d722e9de1d092cebaeeab6e5148aff6df319cad2ad`
- `.codex/concepts/EXP-2026-12-population-sign-ui-artwork.png` — `769e6a1c15ee37a9c1e852a5fb8892a63881d58f457c7497504950b0e3cb9aaa`
- `.codex/concepts/EXP-2026-12-population-sign-installed-pixel.png` — `1afe7a9f0a3a900775b86bf0f52f1ef126156ddd30cc17805ccc824f488cfa93`

**Owner sequencing decision and outcome (Cycle 200 / OX-129; 2026-12-08):** The owner authorized implementation and focused verification before board preparation, approved the implementation, then approved both complete board packages. The optional population now follows the selected location through Room and appears on the Urban Park sign when supplied. Device selection changed the displayed value from Florence `40026` to Chicago `2664452` and back to Florence `40026`. The existing `.codex/current.md` pointer remains `IDLE`; no prior NEXT item or open cycle was changed.

### OX-130 — Improve population text readability on the Urban Park sign — DONE

**Objective/scope:** Improve the size and centering of the existing optional `POP: <integer>` line on the Urban Park sign's upper projected foreground face. Keep it above “Welcome To,” inside the face, and omit it when the selected location has no population. Preserve the population data path, “Welcome To,” city/state text, location selection, forecast selection, weather facts, date/time, and other themes.
**Depends on:** OX-129.
**Exit:** The focused sign geometry checks pass; the installed Pixel 3 XL capture shows the complete, larger, centered Chicago `POP: 2664452` on the sign's projected face above “Welcome To”; missing population remains omitted by existing presentation behavior; unrelated selected-location and forecast behavior remains unchanged.
**Evidence:** `.codex/test-artifacts/201-ox130-pop-readability/README.md` and captures/reports; cycle closeout `.codex/history/201-ox130-pop-readability.md`; retrospective plan `.codex/history/plans/201-ox130-pop-readability.md`.
**Visual objective:** Make the population value legible at the installed Pixel viewport and center it within the upper wooden sign face while retaining its foreground perspective treatment.
**Verification:** `./gradlew :app:testDebugUnitTest --tests 'com.oxygen.weather.timeline.presentation.scene.UrbanParkLocationSignTest' --console=plain` (6 passed); `python scripts/dev.py run --serial 8AKY0M32X`; force-stop/relaunch and installed Pixel capture; `git diff --check`. No broad app/system/accessibility matrix.
**Slice board(s):** The owner approved both complete packages on 2026-12-08 after implementation. Behavior board: `.codex/concepts/EXP-2026-12-pop-readability/behavior.dot` with SVG/PNG renders and `behavior-contract.md`. UI artwork board: `.codex/concepts/EXP-2026-12-pop-readability/ui-artwork.svg` with PNG render and actual before/after Pixel captures.

Approved behavior board package fingerprints (SHA-256):

- `.codex/concepts/EXP-2026-12-pop-readability/behavior.dot` — `b184c5cf512b3a2fdaf46cd5098707e148a6b7dab2ac1803d0632c7a0791e829`
- `.codex/concepts/EXP-2026-12-pop-readability/behavior.svg` — `dfb3b57c7dd7df9498ab146337652d3a9bc3a3153c698cfb566461a301e1e271`
- `.codex/concepts/EXP-2026-12-pop-readability/behavior.png` — `89a7c09704b36ddf0276c70b5b30e9477a3fc6cb59aadbe17b1b5a27ea5a6cf4`
- `.codex/concepts/EXP-2026-12-pop-readability/behavior-contract.md` — `5ed49f230b0da987114e9b5d6ee576353e80dcea90703fb045aaa01893703602`

Approved UI artwork board package fingerprints (SHA-256):

- `.codex/concepts/EXP-2026-12-pop-readability/ui-artwork.svg` — `b609ebcb22dacf6c6f930faf9106ffc1bd7138cb8e4d0b0e026bee04730269cd`
- `.codex/concepts/EXP-2026-12-pop-readability/ui-artwork.png` — `b72e3f8743035502cd4128ae1ccc795021adc90c6c76d10f1c387123abcfa0fc`
- `.codex/concepts/EXP-2026-12-pop-readability/before-pixel.png` — `cddcbb82b797745453930f1a8a36cb40f42195f97574e4f9b56b4e54db45efab`
- `.codex/concepts/EXP-2026-12-pop-readability/after-pixel.png` — `6bb68c4b9bc8ecee3f7d66f5b8ccb4f291ffaadc7c9101b36c06f684918bfefa`

**Owner sequencing decision and outcome (Cycle 201 / OX-130; 2026-12-08):** The owner approved implementation before board preparation and approved both boards before evidence closeout. The line is larger and centered within the sign face; OX-129 data and selection behavior remain unchanged. The workflow pointer remains `IDLE`, and no existing NEXT status was changed.

### OX-131 — Use location-aware solar position and civil twilight — DONE

**Objective/scope:** Use the active catalog location's canonical coordinates and the absolute selected `Instant` to produce typed geometric solar azimuth/elevation in the shared scene reading. Select supplied daily sunrise/sunset events by the selected instant's local date in the catalog IANA timezone, retain them as the only horizon-crossing anchors, and replace fixed 45-minute dawn/dusk windows with geometric-elevation civil-twilight rules at −6°. Map the Sun cue across the scene's left-to-right easterly-to-westerly path using the daily azimuth sweep anchored at the supplied events and map geometric elevation linearly from the scene horizon toward the sky top. This is a scene projection, not a compass-accurate camera claim. Add no provider fields; keep solar calculations out of Compose and provider DTOs out of presentation.
**Depends on:** WX.20 and SG.9.
**Exit:** Focused reference checks match the documented NREL SPA azimuth and un-refracted geometric elevation with explicit UTC/UT1/TT and ΔT conventions; a separate check reproduces the published apparent elevation using the example atmosphere. Focused scene checks prove the selected reading preserves canonical coordinates and selected `Instant`, chooses event anchors by local date across a DST boundary, uses supplied sunrise/sunset instants as exact path endpoints, classifies exact supplied event instants as DAY, assigns DAWN/DUSK at exactly −6° and NIGHT below, and retains unavailable/no-inferred-event behavior for missing or invalid event pairs. Installed Pixel 3 XL evidence shows the approved selected-location Sun mapping at dawn, midday, dusk, and night and retains selected-time and readable forecast facts. No installed route can present a catalog missing solar events; that appearance is not installed-verified, while focused tests verify unavailable/no-Sun behavior. The product-owner-approved behavior and UI artwork packages and the recorded evidence are reviewable for this outcome.
**Evidence:** `.codex/test-artifacts/202-ox131-solar-position/README.md` and actual Pixel captures; closeout `.codex/history/202-ox131-solar-position.md`; archived plan `.codex/history/plans/202-ox131-solar-position.md`; retrospective report `docs/reports/ox131-solar-position-experimental-closeout.md`. The pre-implementation composition reference remains `.codex/test-artifacts/202-ox131-solar-panorama/OX-131/preimplementation-pixel-reference.png`.
**In-scope installed states:** Urban Park selected-location scene at dawn, midday, dusk, and night; a reachable missing-event state if available. Capture actual installed states and directly affected timeline selections; tests cover exact event anchors and unavailable behavior.
**Visual objective:** Keep the current immersive park composition and cue styling. Position the Sun along the approved easterly-to-westerly daily azimuth sweep, pin its horizontal endpoints to supplied sunrise/sunset, and map geometric elevation from the scene horizon toward the sky top. Do not add labels, controls, or compass-bearing claims.
**Verification:** Focused solar-position reference, phase-boundary, local-date/DST, missing-event, and event-anchor unit tests; `python scripts/dev.py build`; install/run and capture the affected Pixel 3 XL states with `python scripts/dev.py run --serial 8AKY0M32X` and `python scripts/dev.py screenshot --serial 8AKY0M32X --output .codex/test-artifacts/202-ox131-solar-position/<state>.png`; `git diff --check`. No broad RTL, TalkBack, or system/environment matrix.
**Slice board(s):** Product owner approved both packages on 2026-12-09. Behavior: `.codex/concepts/OX-131-solar-position/behavior.dot`, `.svg`, `.png`, and `behavior-contract.md`. UI artwork: `.codex/concepts/OX-131-solar-position/ui-artwork.svg`, `.png`, and its embedded `.codex/concepts/OX-131-solar-position/reference-input.png`. Approval records and SHA-256 fingerprints for every file are stored in the OX-131 manifest in cycle 202's plan.

**Owner sequencing decision (2026-12-09):** The owner selected the recommended canonical workflow for OX-131. Cycle 202 used this sole `NEXT` slice. Both board packages were approved; final plan review and cycle activation passed before implementation.

### OX-132 — Add selected-time sun-stage artwork — DONE

**Objective/scope:** Extend Urban Park's selected-time Sun-stage treatment using six sky tints for blue hour, dawn, sunrise, midday, evening, and sunset. Stage selection uses the selected instant and existing OX-131 solar reading. Keep the Sun on its existing OX-131 path and in the owner-directed layer order: first above BACKGROUND and below MIDDLEGROUND/FOREGROUND. The disk may be fully occluded by buildings; sky tint alone carries the visible stage distinction. Treat scene color as illustrative, not an atmospheric observation or forecast. Preserve OX-131 location, selected-instant, event, position, and solar-phase semantics; add no solar/provider inputs or event times. Limit changes to Urban Park's nearby sky treatment: keep lunar/weather artwork, other themes, forecast facts, labels, controls, and timeline behavior unchanged.
**Depends on:** OX-131.
**Exit:** Product-owner-approved revised behavior and UI artwork boards define six selected-time sky-tint treatments, layer order, transition rules, and preserved OX-131 semantics. Focused checks show that sky tint follows the selected instant without wall-clock drift; the six sky treatments remain distinguishable while scrubbing; and missing or invalid events preserve OX-131 unavailable behavior. Disk visibility is not required: the Sun remains at OX-131 path coordinates and behind MIDDLEGROUND/FOREGROUND, and buildings may fully occlude it. Installed Pixel 3 XL captures show blue hour, dawn, sunrise, midday, evening, and sunset sky tints in Urban Park, with readable forecast facts and no change to selected-time or timeline interactions. Static presentation retains the same selected-time scene meaning.
**Evidence:** Cycle-specific installed captures and scoped verification under `.codex/test-artifacts/<cycle-id>/`; closeout `.codex/history/<cycle-id>.md` and archived plan `.codex/history/plans/<cycle-id>.md` (allocate the cycle ID when planning begins). `design_draft/sun-stage-exploration.png` is exploratory visual input, not an approved board or installed acceptance evidence.
**In-scope installed states:** Urban Park at selected instants for blue hour, dawn, sunrise, midday, evening, and sunset, plus direct timeline scrubs across Sun-stage tint transitions.
**Visual objective:** Show selected-time stage identity through sky tint while preserving the Sun path's behind-building depth and readable forecast facts. The disk may be fully occluded; it is not a required visible cue.
**Verification:** Focused checks for stage selection, tint transition, and preserved solar-path behavior; debug build; installed Pixel 3 XL captures and directly affected timeline-scrub checks; `git diff --check`. No broad RTL, TalkBack, or system/environment matrix.
**Slice board(s):** The revised behavior and UI artwork packages were displayed for review and explicitly approved by the product owner after Option 3 was selected on 2026-12-09. Behavior package: `.codex/concepts/OX-132-sun-stage-visuals/behavior.dot`, `.svg`, `.png`, and `behavior-contract.md`. UI artwork package: `.codex/concepts/OX-132-sun-stage-visuals/ui-artwork.svg` and `.png`. The updated boards specify sky tint alone as visible stage acceptance and preserve Sun depth/path.

**Owner sequencing decision (2026-12-09):** The owner selected Option 3: accept a hidden disk, use sky tint alone for stage identity, and retain the approved Sun path and owner-directed layer order. Revised boards and plan relationship were explicitly approved and recorded by the product owner; execution may resume.

### OX-133 — Show a restored forecast sooner — DONE

**Objective/scope:** Reduce time to the first useful forecast after cold launch when a saved location has a matching LIVE catalog. Publish a usable cached forecast while its due source refresh continues, show the selected location's local time and nearby supported weather facts while the full timeline presenter is prepared off the UI thread, and prioritize hourly projections for the selected local date and adjacent dates. Memoize other hourly projections by local date when needed. Preserve location/dataset identity, source and cache semantics, selected-instant behavior, and the established full timeline. This is a startup responsiveness refinement to WX.16/WX.20/WX.26; it does not change the refresh policy defaults or add background scheduling.
**Depends on:** WX.16, WX.20, WX.25, and WX.26.
**Exit:** On the connected Pixel 3 XL with a saved location and matching catalog, the first usable saved-weather summary appears within five seconds of launch while a stale-cache refresh may still be running; the full timeline appears after asynchronous presenter preparation. The selected location and displayed facts match the restored catalog. A controlled slow-source check shows the matching stale cache active before source completion and a usable source result replacing it without silently retargeting the selected instant. Focused catalog/projection tests and a debug install/build pass. The five-second target is for the first useful summary, not completion of the full timeline.
**Evidence:** `.codex/test-artifacts/experimental-startup-readiness/startup-evidence.md`, `pixel-at-4s.png`, and `pixel-full-timeline.png`; closeout `.codex/history/204-ox133-restored-forecast-startup.md`; retrospective plan `.codex/history/plans/204-ox133-restored-forecast-startup.md`. The evidence records the earlier pre-change cold-run observations, post-change capture timing, stale-cache publication timing, full-timeline handoff, and exact verification limits.
**In-scope installed states:** Cold launch with a saved matching LIVE catalog at the interim saved-weather summary; the later full timeline; stale matching cache visible before refresh completion.
**Visual objective:** Keep the existing dark startup treatment and expose useful selected-location forecast facts while the immersive timeline is prepared. Retain the existing location chooser and let the full selected-time timeline replace the interim summary when ready.
**Verification:** The Pixel 3 XL evidence records an approximately 4.9-second launch-to-summary capture, cache publication at 2.46 seconds during an in-flight refresh, and the later full timeline. Focused unit tests passed for catalog activation, storage, recording codec, live repository, canonical projection, and scene solar presentation. `assembleDebug`, device install, and launch passed. The 3-second checkpoint still showed loading; no broader accessibility or environment matrix is claimed.
**Slice board(s):** The product owner approved the behavior and UI artwork packages on 2026-12-09. Behavior: `.codex/concepts/catalog-cache-startup-refresh/behavior.dot`, `.svg`, `.png`, and `behavior-contract.md`. UI artwork: `.codex/concepts/catalog-cache-startup-refresh/ui-artwork.svg` and `.png`. The boards distinguish matching cached startup, background refresh success/failure, interim summary, async timeline presentation, and selected/adjacent-day projection priority. SHA-256 fingerprints for every board artifact are recorded in the retrospective plan.

**Owner-authorized sequence and outcome (Cycle 204 / OX-133; 2026-12-09):** The implementation and device evidence preceded board preparation under the owner's explicit out-of-workflow authorization. The product owner then approved the rendered board package and directed this roadmap record and publication. The saved forecast now appears before the full timeline is ready; the approved board package describes the existing implementation and does not add stale/error badges or alter general cache/refresh policy.

### OX-134 — Make six selected-time lighting modes clearly visible — DONE

**Objective/scope:** Refine the main Urban Park scene so six selected-time lighting modes are readily distinguishable: Night; Dawn/blue hour; Sunrise/warm morning; Daylight; Sunset/warm evening; and Dusk/blue hour fading toward night. Reuse the existing OX-131 selected-instant solar reading and OX-132 sky treatment where suitable. Within Daylight, let morning, noon, and afternoon appearance shift gradually with solar position rather than adding more discrete modes. Treat color and lighting as illustrative scene art, not a forecast or atmospheric observation.
**Depends on:** OX-131 and OX-132.
**Exit:** On the installed Urban Park scene, captures at representative selected instants show all six modes as clearly distinguishable while preserving smooth transitions during timeline scrubbing. Daylight varies continuously through morning, noon, and afternoon. Lighting follows the selected instant without wall-clock drift; OX-131 location, event, phase, and missing-event behavior remain unchanged; weather meaning, readable forecast facts, and timeline interaction are preserved. Approved behavior and UI artwork documentation describe the actual implementation and installed results.
**Evidence:** `.codex/test-artifacts/214-ox134-lighting-mode-visibility/README.md` and actual installed captures; `.codex/history/214-ox134-lighting-mode-visibility.md`; archived plan `.codex/history/plans/214-ox134-lighting-mode-visibility.md`.
**In-scope installed states:** Urban Park at representative instants for Night, Dawn/blue hour, Sunrise/warm morning, Daylight, Sunset/warm evening, and Dusk/blue hour, including morning/noon/afternoon comparisons and direct scrubbing across mode transitions.
**Visual objective:** Make the time-of-day lighting visible at a glance through the scene sky and supported lighting cues while retaining the existing composition, scene depth, celestial paths, and forecast readability.
**Verification:** Review focused presentation/rendering behavior; build and install the debug app; capture the six representative states and scrub transitions on the connected Pixel 3 XL if available; record `git diff --check`. Automated tests are not authorized by this plan. No broad RTL, TalkBack, or system/environment matrix.
**Slice board(s):** Behavior and UI artwork documentation are required at Gate 2, after implementation. Proposed targets: `.codex/concepts/OX-134-lighting-mode-visibility/behavior.dot` and `.codex/concepts/OX-134-lighting-mode-visibility/ui-artwork.svg` (with rendered review artifacts as applicable).

**Owner sequencing decision (2026-12-15):** The owner approved the six-mode direction and selected OX-134 as the sole global `NEXT` slice for planning. This selection does not authorize implementation; Gate 1 applies to the exact reviewed cycle plan.

## Lunar rendering workstream

The following experimental slices were completed before canonical intake. Their IDs and outcomes are now retained as stable roadmap records so the remaining lunar work has a resolved dependency chain. The experimental sequence, approvals, and evidence limitations are documented in the cited records; canonical intake does not retroactively claim conventional cycle execution.

### OX-LUN.1 — Location-aware lunar astronomical model — DONE

**Objective/scope:** Calculate deterministic selected-instant topocentric lunar position, phase, illumination, waxing/waning, and bright-limb orientation from the catalog location while retaining provider lunar facts separately.
**Depends on:** SG.8, SG.9, OX-131.
**Exit:** Reference comparisons met the recorded tolerances; repeated and reversed-order evaluation was deterministic; typed calculated state was carried separately from provider facts.
**Evidence:** `.codex/test-artifacts/204-ox-lun1-lunar-model/README.md`; `.codex/history/OX-LUN.1-experimental-lunar-model.md`.
**Slice board(s):** Approved behavior package and fingerprints are recorded in the experimental closeout. No UI board applied because no visible output changed.

### OX-LUN.2 — Correct lunar path mechanics — DONE

**Objective/scope:** Project the calculated selected-instant lunar azimuth and elevation into the scene while preserving the artistic horizon scale cue and provider-event separation.
**Depends on:** OX-LUN.1.
**Exit:** Focused projection checks and installed captures recorded deterministic placement, horizon visibility, daytime visibility, cloud/foreground occlusion, and timeline scrubbing in both directions. Unreachable rise/set and upper-transit installed states remain documented limitations.
**Evidence:** `.codex/test-artifacts/OX-LUN.2-lunar-path/README.md`; `.codex/history/OX-LUN.2-experimental-lunar-path.md`.
**Slice board(s):** Approved behavior and UI artwork packages and fingerprints are recorded in the experimental closeout.

### OX-LUN.3 — Transparent lunar master artwork — DONE

**Objective/scope:** Create and validate the neutral transparent Moon master, separate glow, and registered phase reference sheet from one documented source.
**Depends on:** SG.8.
**Exit:** Production assets and phase references passed recorded dimension, alpha, registration, and light/dark edge review; no runtime renderer was selected by this slice.
**Evidence:** `.codex/test-artifacts/OX-LUN.3-lunar-artwork/README.md`; `.codex/history/OX-LUN.3-experimental-lunar-artwork.md`; source provenance in `artwork/lunar/SOURCE.md`.
**Slice board(s):** Approved behavior and UI artwork packages and fingerprints are recorded in the experimental closeout.

### OX-LUN.4 — Experimental phase rendering — DONE

**Objective/scope:** Compare 64-frame PNG, 128-frame PNG, and API-compatible CPU lighting on the installed Pixel using the approved Moon master.
**Depends on:** OX-LUN.1, OX-LUN.2, OX-LUN.3.
**Exit:** The owner reviewed the installed comparison, accepted CPU lighting for the unified-body and stable-geography visual contract, and the selected candidate met the recorded renderer-only frame and bitmap limits. This outcome authorizes a production plan, not production implementation by itself.
**Evidence:** `.codex/test-artifacts/OX-LUN.4-phase-rendering/README.md` and the comparison captures and benchmark logs it indexes; `.codex/history/OX-LUN.4-experimental-phase-rendering.md`.
**Slice board(s):** Approved behavior and UI artwork packages are retained under `.codex/concepts/OX-LUN.4-phase-rendering-*`.

### OX-LUN.5 — Production lunar phase rendering — DONE

**Objective/scope:** Integrate the accepted CPU-light renderer and neutral master in the shared First City/Urban Park cue path, preserving selected-time astronomy, cue path, visibility, and layer order.
**Depends on:** OX-LUN.2, OX-LUN.3, OX-LUN.4.
**Exit:** The renderer is committed in `47af3ee`; recorded Pixel states cover eight phases and an intermediate phase in First City plus Moon states in Urban Park. The renderer-only performance gate passed. Full-scene stress limits were not met or claimed; this slice records no app-wide performance acceptance.
**Evidence:** `.codex/test-artifacts/OX-LUN.5-phase-renderer/README.md` and its installed captures; `.codex/history/OX-LUN.5-experimental-phase-renderer.md`; implementation commit `47af3ee`.
**Slice board(s):** Approved behavior and UI artwork packages are retained under `.codex/concepts/OX-LUN.5-phase-renderer-*`.

### OX-LUN.6 — Urban Park lunar glow and apparent size — DONE

**Objective/scope:** In Urban Park only, integrate the separate transparent lunar glow and set the Moon's rendered body diameter to match the unchanged Sun's rendered disk diameter. During daylight, retain the visible Moon at substantially reduced opacity and suppress its glow. Let the existing Urban Park clouds occlude both Moon and glow. Keep changes in the existing celestial scene pass; do not change lunar position, phase, astronomy, provider facts, forecast behavior, or the Sun. Do not add cloud-driven tint/attenuation, atmospheric color grading, light or shadow effects, or changes to other scenes. Treat the equal Moon/Sun size as a fixed visual ratio for this slice; do not calculate distance-driven apparent-size variation.
**Depends on:** OX-LUN.5, OX-109, OX-131.
**Exit:** Product-owner-approved behavior and UI artwork boards define the day/night appearance, equal apparent diameter, and cloud occlusion. Installed Urban Park captures show a daytime Moon that remains visible at 35% body opacity with no glow; a clear illuminated non-daylight Moon with its separate glow; a New Moon without glow; and a cloudy Moon/glow occluded by the existing cloud layers. The Sun's appearance is unchanged, the Moon and Sun have equal rendered diameters under the approved visual comparison, and selected-time scrubbing preserves lunar phase/path and forecast readability.
**Evidence:** `.codex/test-artifacts/206-oxlun6-urban-park-lunar-glow/README.md`, installed Pixel 3 XL captures, and `.codex/history/206-oxlun6-urban-park-lunar-glow.md`.
**In-scope installed states:** Urban Park daytime with a visible Moon; clear illuminated non-daylight Moon; New Moon without glow; cloudy Moon/cloud overlap; direct timeline selections across daylight and non-daylight states.
**Visual objective:** Keep the existing Urban Park composition and celestial depth. Make the Moon match the Sun's apparent diameter, show the visible Moon at 35% body opacity by day with its glow off, and let clouds occlude both.
**Verification:** Inspect the approved states on the installed Pixel 3 XL, compare Moon and Sun disk diameters, and observe direct selected-time changes across day/night and cloud overlap. Run the workflow, contract, and build checks recorded in the finalized plan; automated tests are not authorized unless separately requested. No broad RTL, TalkBack, or system/environment matrix.
**Slice board(s):** Product owner approved the complete behavior package `.codex/concepts/OX-LUN.6-urban-park-lunar-glow/behavior.dot`, `.svg`, `.png`, and `behavior-contract.md`, plus UI artwork package `.codex/concepts/OX-LUN.6-urban-park-lunar-glow/ui-artwork.svg` and `.png`, on 2026-12-11. Cycle 206 records the approval and full SHA-256 fingerprints for every file.

**Owner scope decisions (2026-12-11):** Restrict OX-LUN.6 to Urban Park. Keep the Moon visible at 35% body opacity during daylight and suppress its glow. Outside daylight, the glow follows illuminated phase and is absent at New Moon. Existing clouds occlude the Moon and glow; cloud-driven attenuation/tint is excluded. Light and shadow effects are deferred to future layers. The Sun is unchanged; the Moon uses a fixed 1:1 rendered-diameter target relative to the Sun. NASA describes both apparent diameters as about 30 arcminutes and provides an example where both measure about 1,865 arcseconds; this supports the visual target but does not add distance-dependent size calculations.

### OX-LUN.7 — Phase-aware daytime Moon opacity — DONE

**Objective/scope:** In Urban Park only, scale daytime Moon body opacity with the selected lunar state's illuminated fraction from 5% at New Moon to 15% at Full Moon. Keep the existing phase renderer responsible for the illuminated shape. Preserve non-daytime opacity and glow behavior, the New Moon glow cutoff, selected-time astronomy, location, position, apparent size, cloud occlusion, layer order, and all other scenes.
**Depends on:** OX-LUN.6.
**Exit:** Focused checks confirm the 5–15% mapping, clamping, and faint fallback for missing/non-finite phase. Installed Pixel evidence shows the thin daytime crescent at low opacity in a clear Urban Park scene; no changes to selected time or forecast facts. Midpoint and full-phase alpha values are checked by unit test and shown in the approved board; no full-phase daytime installed state is claimed.
**Evidence:** `.codex/test-artifacts/OX-LUN.7-daytime-phase-opacity/README.md`; `.codex/history/OX-LUN.7-experimental-daytime-phase-opacity.md`.
**Slice board(s):** Product owner approved the behavior package `.codex/concepts/OX-LUN.7-daytime-phase-opacity/behavior.dot`, `.svg`, `.png`, and `behavior-contract.md`, and UI artwork package `ui-artwork.svg` and `.png` with `moon-reference-crop.png`, on 2026-12-11. Full SHA-256 fingerprints for every file are recorded in the experimental closeout.

**Owner sequencing decision and outcome (2026-12-11):** The owner approved implementation of phase-aware daytime opacity in the 5–15% range, then approved the complete rendered behavior and UI artwork package after implementation and installed evidence. The conventional board-before-implementation sequence was intentionally bypassed under the explicit experimental workflow authorization.

### OX-LUN.8 — Keep Sun and Moon cues through horizon crossings — DONE

**Objective/scope:** In Urban Park, keep the selected-time Sun and Moon cues on their calculated paths as their centers pass below the scene horizon. Draw them in the existing background-depth scene pass and clip only the portion below the horizon, preserving cloud, middleground, and foreground occlusion. Continue the solar projection adjacent to supplied sunrise/sunset anchors; keep missing or invalid solar event pairs unavailable. Do not change astronomy, phase, glow, apparent size, provider facts, forecast facts, or other scenes.
**Depends on:** OX-LUN.2, OX-LUN.6, OX-131.
**Exit:** Focused checks show solar continuation before sunrise and after sunset, supplied event anchors, and invalid-event rejection; lunar projection below 0° and Sun/Moon Urban Park layer retention are verified. Installed Pixel evidence shows the Sun during its horizon descent and fully below it while selected-time controls and forecast facts remain. Existing cloud and foreground occlusion stays in force. The distinct installed Moon rise/set crossing was not captured; its negative-elevation projection and layer inclusion are covered by focused tests.
**Evidence:** `.codex/test-artifacts/OX-LUN.8-horizon-visibility/README.md`; closeout `.codex/history/OX-LUN.8-experimental-horizon-visibility.md`.
**In-scope installed states:** Urban Park near the Sun's horizon descent and after the Sun is fully below the horizon; selected-time and forecast text remain visible.
**Visual objective:** Keep celestial sprites in their background-depth position until the rendered body is fully below the scene horizon; retain existing scene occlusion.
**Verification:** Focused solar/lunar projection and composition tests, debug assembly, Pixel 3 XL Sun descent and below-horizon captures, and `git diff --check`. No installed Moon crossing or broad accessibility, RTL, TalkBack, or system/environment matrix is claimed.
**Slice board(s):** Product owner approved the complete behavior and UI artwork package on 2026-12-13 after implementation and installed evidence. Behavior: `.codex/concepts/OX-LUN.8-horizon-visibility/behavior.dot`, `.svg`, `.png`, and `behavior-contract.md`. UI artwork: `.codex/concepts/OX-LUN.8-horizon-visibility/ui-artwork.svg` and `.png`. Exact SHA-256 fingerprints are recorded in `.codex/history/OX-LUN.8-experimental-horizon-visibility.md`.

**Owner sequencing decision and outcome (2026-12-13):** The owner authorized the reverse experimental sequence, approved implementation before board preparation, and then approved the complete rendered board package after implementation and installed evidence. Standard board-before-implementation ordering was intentionally not enforced.

### OX-LUN.10 — Improve Urban Park Moon contrast and local night-sky fill — DONE

**Objective/scope:** Create an Urban Park-only Moon master variant derived deterministically from the existing lunar source. Lift the lit surface tones while preserving the dark-side level, texture, orientation, and visible terminator; keep First City on its current master. Continue using the production phase renderer for all eight canonical phases and continuous intermediate phases. Tune only Urban Park selected-time night Moonlight so nearby sky fill is clearer at higher lunar illumination and responds to phase and elevation. Prevent added Moonlight during daytime and when the Moon is below the horizon; preserve cloud occlusion and the existing new-Moon glow cutoff. Do not change Moon geometry/size, phase calculations, weather facts, timeline behavior, solar lighting, or scene layout; do not create a broad sky wash.
**Depends on:** OX-LUN.3, OX-LUN.5, OX-LUN.6, OX-LUN.7, OX-LUN.8, and OX-134.
**Exit:** Deterministic lunar artwork generation produces a Park-only master while leaving the neutral shared master unchanged. Installed Urban Park captures across the eight canonical phases and representative intermediate phases show correct waxing/waning geometry, brighter reflected-side tones, the same dark-side level and surface detail, a visible terminator, and a stronger local Moonlight effect at higher illumination/elevation. Daylight and below-horizon states receive no added Moonlight; clouds still occlude the Moon and nearby fill, and new-Moon glow cutoff remains unchanged. First City remains on the current Moon master. Record exact artwork/build/install/capture commands and results; automated tests are not authorized.
**Evidence:** Cycle 215 (`215-oxlun9-moon-contrast-night-sky`): `.codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/`; Gate 2 behavior/UI artwork documentation after implementation; closeout `.codex/history/215-oxlun9-moon-contrast-night-sky.md` and archived plan `.codex/history/plans/215-oxlun9-moon-contrast-night-sky.md`.
**Verification:** Run `python scripts/lunar_artwork.py` and record its result. Build and install on Pixel `8AKY0M32X`; capture the before/after Urban Park state at Wed Dec 16, 7:12 PM, all eight canonical phases where nighttime/elevation conditions are available, representative intermediate phases, daylight, below-horizon, cloud occlusion, and new-Moon cutoff. Automated tests are excluded. Document actual commands, captures, and any states that could not be reached.
**Gate 2 documentation:** Prepare behavior and UI artwork documentation from the actual implementation and installed evidence after execution; owner approval is required before publication.

**Owner sequencing decision (2026-12-16):** The owner requested implementation of the root-level MOON ASSET PLAN and confirmed that the plan is approved. A pre-existing ignored evidence record, `.codex/test-artifacts/OX-LUN.9-moon-horizon/README.md`, uses OX-LUN.9 for a separate horizon-capture outcome, so this distinct outcome receives OX-LUN.10. The prior captures are preserved and excluded. OX-LUN.10 is the sole global `NEXT` for cycle 215 planning; scope and authorized verification remain bound to `MOON_ASSET_ILLUMINATION_FUTURE_SLICE_PLAN.md`.

## OX-LS — Environmental lighting and shadows

The owner adopted this seven-slice workstream for an Urban Park production migration with theme-independent shared operations. OX-LS.1 through OX-LS.7 are DONE and published.

### OX-LS.1 — Resolve shared environmental lighting state — DONE

**Objective/scope:** Establish a pure selected-time lighting state from the existing authoritative `SceneReading` and shared weather decision. Represent ambient light, Sun direction/availability, Moon direction/availability, lunar illuminated fraction, and cloud attenuation input as distinct typed values. Preserve the existing six selected-time lighting modes, their documented interpolation, and established unavailable-state behavior. Use one explicit visual light-intensity convention and distinguish a supported zero from missing evidence. Retain compatibility for current theme renderers; do not change their pixels in this slice.

**Depends on:** OX-04, OX-131, OX-134, OX-LUN.10.

**Implementation boundary:** Introduce only the pure presentation model and the minimal adapter needed to resolve it from existing inputs. Do not add provider fields, astronomy models, drawing code, PNG assets, cache infrastructure or a new theme registry. The shared state must not depend on `FirstCityComposition` or a particular theme. Theme-local emissive fixtures remain out of scope. Derive light direction from the existing calculated angles rather than the on-screen cue position. Record the legacy Park lighting contribution inventory and identify which later slice owns each replacement.

**Repo anchors:** `SemanticScenePlan.kt` (`SceneReading`); `SceneWeatherDecision.kt`; `SelectedTimeLighting.kt`; `SolarPosition.kt`; `LunarPosition.kt`; `FirstCityTheme.kt` (only the lighting adapter seam).

**Exit:** For the same selected reading, the resolved state is deterministic, preserves the selected instant and weather evidence, and returns finite, bounded visual values. Representative dawn, daylight, dusk and night readings produce the existing mode intent; an absent solar event, absent lunar state and unsupported cloud cover do not become fabricated directional lights or clear sky. Existing Park and other world rendering paths remain visually unchanged. The inventory maps each existing Park lighting contribution to a single future owner or explicit retained operation.

**Verification:** Proposed focused source-derived decision cases for all six modes, horizon eligibility, supported zero versus missing inputs, and repeat evaluation of the same state. Use existing fixtures/records. Automated test creation or execution requires explicit Gate 1 authorization. No installed visual matrix is required for an explicitly nonvisual change; any observed visible change must be resolved or approved before closeout.

**Evidence:** Future targets `.codex/test-artifacts/<cycle-id>/README.md`, lighting-state contract/inventory and source-derived case results; `.codex/history/<cycle-id>.md` and archived plan `.codex/history/plans/<cycle-id>.md`. Resolve exact paths at cycle planning.

**Slice board(s):** Behavior board pending, proposed `.codex/concepts/OX-LS.1-lighting-state/`; depict input evidence, eligibility, state outputs and preserved rendering. UI artwork board not applicable if no visual change is confirmed. Generate actual Gate 2 documentation after execution.

**Context target:** 40%. Read only the typed reading, weather and astronomy fields, lighting projection and current adapter. Hand off the accepted state contract, unavailable-state decisions and legacy contribution inventory to OX-LS.2.

### OX-LS.2 — Isolate illumination to neutral PNG scene plates — DONE

**Objective/scope:** Establish the common photo-manipulation draw operation for registered environmental PNG plates. Apply the ambient/grade contribution to each intended Park base, middle-ground and foreground image in isolation, preserving the source alpha and the existing `ScenePlaneStack` transform. Replace the corresponding unmasked `drawUrbanParkPlaneLighting()` rectangular overlays with the isolated path. Keep intentional sky gradients and non-migrated scene-wide effects unchanged except as required to avoid double-applying the migrated contribution.

**Depends on:** OX-LS.1, OX-114, OX-115.

**Implementation boundary:** Add only the minimal reusable plate grading/mask operation to `scene-core`, with theme-independent inputs (bitmap, transform, grade/mask parameters). Retain the existing three-plane model and current asset identities. Decide the color/alpha convention, masking/blend equations and compatible Compose implementation in the bounded plan. Use a small synthetic transparency reference and existing Park PNGs to establish alpha correctness. No directional light, new cast shadows, fixture emitters, mass asset replacement, new graphics API minimum or full-scene CPU rasterizer.

**Repo anchors:** `scene-core/.../ScenePlaneStack.kt`, `SceneDescription.kt`; `AtmosphericScene.kt` (Park image-plane branches and `drawUrbanParkPlaneLighting`); existing `urban_park_background.png`, `urban_park_middleground.png`, `urban_park_foreground_matte.png` resources.

**Exit:** The same shared viewport transform registers all three planes before and after treatment. Transparent pixels do not tint or obscure previously drawn celestial/atmospheric content. An identity grade preserves original artwork; a nonidentity grade changes only eligible pixels. Installed Park clear midday and night frames plus one twilight frame show controlled grading without rectangular tint seams, halos, duplicate grading or layout drift. Existing painted readouts remain legible. Other worlds retain their prior path. Record actual asset dimensions, alpha convention and any required bounded intermediate buffer.

**Verification:** Proposed synthetic alpha/identity checks and installed before/after captures of matching forecast states; manually scrub a short daylight-to-twilight segment. Focused automated checks only if authorized. Compare capture geometry and record device/build details, actual intermediate allocation estimate and limitations.

**Evidence:** Future targets `.codex/test-artifacts/<cycle-id>/` containing original installed captures, metadata, alpha/registration reference and `README.md`; `.codex/history/<cycle-id>.md` and archived plan.

**Slice board(s):** Behavior and UI artwork boards pending, proposed `.codex/concepts/OX-LS.2-isolated-plate-lighting/`; document source alpha, receiving-surface isolation, before/after and representative modes at Gate 2.

**Context target:** 55%. Read the existing plane core, Park draw branches and only the ambient input contract from OX-LS.1. Hand off the reusable operation, blend/mask convention and retained legacy effects.

### OX-LS.3 — Apply directional solar illumination to Park surfaces — DONE

**Objective/scope:** Use the existing solar azimuth, geometric elevation, selected-time lighting mode and supported cloud input to illuminate authored Park surfaces directionally. Establish the theme-owned scene-facing projection and a bounded neutral PNG surface-response mask set. Warmth, intensity and direction should follow the selected solar state. This slice supplies direct-light response only; it does not yet cast moving object shadows.

**Depends on:** OX-LS.2.

**Implementation boundary:** Implement one shared directional illumination operation, consuming source direction and an authored surface response. Prove it on two bounded Park receiving surfaces: the walkway/ground and one wall or structure face. Author only the required registered masks or equivalent minimal directional response data for those surfaces; use existing artwork rather than repainting the world. Select a simple directional mask/normal representation and a documented artistic camera convention at Gate 1. Do not infer 3D geometry from an arbitrary PNG. Cloud attenuation is a documented visual mapping for supplied cover, not measured irradiance; preserve missing-input policy. Existing Sun disk, path, size, sky underlay, cloud rendering and astronomy remain unchanged. No cast shadows, lunar ground illumination or lamp effects.

**Repo anchors:** OX-LS.1 state contract; OX-LS.2 isolated plate operation; `SolarPosition.kt`/`SolarPathProjection`; `FirstCityTheme.kt` (existing cue contracts); `AtmosphericScene.kt` (Park physical plane branches); the selected mask assets and their geometry metadata.

**Exit:** Matching installed clear morning, midday and evening frames demonstrate directional changes on the two selected surfaces without changing the world geometry or moving the Sun cue. A cloudy daylight frame reduces the directional component relative to a comparable clear state. At night, or with unavailable/ineligible solar direction, direct solar surface illumination is absent under the accepted contract. No illumination leaks outside the receiving masks and no migrated legacy contribution is applied twice. Scrubbing produces stable, continuous visual changes for continuously changing inputs.

**Verification:** Cycle 219 recorded passing workflow, contract and debug-build checks; successful install/launch on Pixel 3 XL; installed morning, near-noon, afternoon and night captures; a matched-time clear/cloudy simulator comparison; and `git diff --check`. Automated tests, pixel-mask leak testing and performance benchmarking were not run. See the cycle README for commands, results and evidence limits.

**Evidence:** Cycle 219: `.codex/test-artifacts/219-oxls3-directional-solar-illumination/README.md`, installed captures and approved boards; closeout `.codex/history/219-oxls3-directional-solar-illumination.md` and archived plan `.codex/history/plans/219-oxls3-directional-solar-illumination.md`.

**Slice board(s):** Approved Gate 2 behavior and UI artwork packages: `.codex/concepts/OX-LS.3-directional-sunlight/behavior-board.md` and `.codex/concepts/OX-LS.3-directional-sunlight/ui-artwork-board.md`, with rendered SVG/PNG files in the same directory.

**Context target:** 55%. Read only the accepted lighting state/plate operation, solar projection, two target surface declarations and Park integration ranges. Hand off the direction convention, reusable operation, mask geometry and solar contribution ownership.

### OX-LS.4 — Apply directional moonlight to Park surfaces — DONE

**Objective/scope:** Reuse the directional illumination operation and receiving masks proven in OX-LS.3 to add restrained reflected moonlight to Park physical surfaces. The contribution shall follow the calculated lunar direction, illuminated fraction, geometric elevation and supported cloud attenuation, while preserving the completed OX-LUN.10 local night-sky treatment and the existing lunar phase renderer.

**Depends on:** OX-LS.3, OX-LUN.10.

**Implementation boundary:** Add the lunar direct-light input/grade mapping and minimal Park surface connection. Reuse the same surfaces and masks; do not author another environment or independent lunar geometry. Keep the existing Moon sprite, masters, phase geometry, dark-side treatment, cache, apparent size, local sky fill and cloud ordering unchanged. Separate local sky glow from ground/structure illumination so the same contribution is not counted twice. Apply physical-surface moonlight only during the accepted night-eligible state, with continuous intensity variation and a documented low/new-Moon behavior. No cast shadows, lamp effects, sky overhaul or new astronomy.

**Repo anchors:** OX-LS.1/3 contracts; `LunarPosition.kt`; `UrbanParkLunarOpacity.kt`; `AtmosphericScene.kt` (`drawUrbanParkMoonlightAmbient`, `urbanParkMoonlightStrength`, Moon and physical-plane draws). Read the lunar phase renderer only if a regression requires it; it is not an intended change target.

**Exit:** Installed comparable clear-night states show stronger surface moonlight for a high, bright Moon than for a low or weakly illuminated Moon. New/near-new, below-horizon and daytime states receive no unsupported added surface contribution; cloudy night attenuates it according to the accepted mapping. Preserve the existing OX-LUN.10 Moon contrast, terminator, local glow and cloud occlusion. Night remains visibly night; the Moon does not simulate daylight or produce a broad additive sky wash.

**Verification:** Proposed focused lunar strength/direction boundary cases and installed bright-Moon, weak-Moon, cloudy and daylight/below-horizon evidence. Reuse the existing lunar debug fixture where it carries valid lighting facts; do not treat a synthetic phase-only background as proof of night lighting. No repeat of the full eight-phase matrix unless an approved regression investigation requires it. Tests only if explicitly authorized.

**Evidence:** Future targets `.codex/test-artifacts/<cycle-id>/` containing matched captures, lunar/solar/cloud state metadata, comparisons to relevant OX-LUN.10 evidence and `README.md`; `.codex/history/<cycle-id>.md` and archived plan.

**Slice board(s):** Behavior and UI artwork boards pending, proposed `.codex/concepts/OX-LS.4-directional-moonlight/`; show eligibility, relative intensity, retained local sky effect and physical-surface result.

**Context target:** 45%. Read the two previous contracts, current lunar state fields and Park lunar/physical rendering excerpts. Hand off the accepted natural-light sources and intensity boundaries for artificial light and shadow integration.

### OX-LS.5 — Compose independently controlled artificial light emitters — DONE

**Objective/scope:** Add theme-declared artificial illumination to the Park's existing lamppost and one representative wall-mounted fixture type, if present in the active artwork. Model the unlit fixture, emissive bulb/glass region, local glow and receiving-surface light pool as separate visual inputs. Permit multiple instances of the same fixture type through declared anchors without introducing per-fixture renderer code. Use a documented selected-time on/off or continuous fade policy derived from the existing lighting modes, not from invented weather measurements.

**Depends on:** OX-LS.4.

**Implementation boundary:** Implement a reusable point/local emitter draw operation and the minimal Park declarations and supplemental PNG masks needed for those fixture types. Preserve transparent glass outside the emitting region and the existing fixture silhouettes. If a fixture is baked into a base PNG, use aligned overlay/receiver masks instead of extracting and rebuilding all artwork; if the actual source has no wall fixture or requires major re-authoring, resolve that at Gate 1 rather than expanding scope. Make one lamp glow and one local receiving pool independently controllable. Preserve natural illumination and sky treatments. Do not implement fixture-generated cast shadows yet; do not add user-facing controls, generalized lighting schedules, reflections, or a new asset pack format.

**Repo anchors:** OX-LS.2/3/4 operations and state; current Park foreground/middle-ground PNGs and geometry; `UrbanParkComposition.kt`; Park physical-plane draw branches in `AtmosphericScene.kt`. Use existing artwork specifications and owner-approved asset sources where applicable.

**Exit:** Installed matching daytime, twilight and night Park captures demonstrate unlit fixtures in daylight and localized, plausible warm illumination when eligible. The emitting region and pool align to the fixture across the shared viewport transform. Switching an emitter's resolved state in a fixture/debug proof changes only its contribution, not the Sun, Moon, other lights or weather facts. The light does not leak through occluding artwork or alter unrelated readable data surfaces. No whole-scene brightness wash is introduced.

**Verification:** Proposed focused emitter eligibility, anchor/alpha and isolation checks; installed before/after states and short transition scrub. Record source/derived artwork hashes and dimensions. Any new debug fixture is minimal, isolated from release behavior and part of the approved plan. Automated tests require explicit authorization.

**Evidence:** Future targets `.codex/test-artifacts/<cycle-id>/` with unlit/lit comparison, mask and anchor reference, installed captures, metadata and `README.md`; `.codex/history/<cycle-id>.md` and archived plan.

**Slice board(s):** Behavior and UI artwork boards pending, proposed `.codex/concepts/OX-LS.5-artificial-emitters/`; show fixture states, local glow, receiving surfaces and depth order.

**Context target:** 55%. Read only the plate/emitter contracts, target fixture artwork and Park integration paths. Hand off source IDs, anchors, receiver references and per-emitter contribution rules.

### OX-LS.6 — Compose source-aware environmental shadows — DONE

**Objective/scope:** Add one common logical shadow system for directional natural sources using neutral authored occluder masks and bounded receiving-surface geometry. Produce a minimal production proof of moving solar shadows, restrained eligible lunar shadows and static contact shadowing on the Park walkway without baking environmental shadows into the base art. Integrate natural shadow response with the light contributions delivered in OX-LS.3–4. Local artificial-emitter pool occlusion is deferred from this slice; OX-LS.5 emitter behavior remains unchanged.

**Depends on:** OX-LS.5.

**Implementation boundary:** Limit the first proof to one planar receiving surface (Park walkway/ground) and the two selected simple existing casters (lamppost and mural wall edge). Reuse declared anchors and masks where possible. Resolve solar and eligible lunar shadow direction/length/softness from the corresponding source and authored geometry; constrain near-horizon length and receiver bounds. Use one small shared projection/mask operation for natural sources. Contact occlusion remains a distinct, modest, persistent term. A shadow must attenuate only its associated natural direct-source contribution; it must not extinguish unrelated natural light, artificial emitters or all ambient treatment. Do not change OX-LS.5 emitter pools or add local point-emitter shadowing. Local artificial pool occlusion is deferred and unassigned pending a future owner-reviewed scope with a caster that intersects its receiver. Do not model arbitrary multi-bounce shadows or a full scene ray tracer. Do not implement arbitrary receiving geometry, terrain simulation, reflections, seasonal occlusion or every Park object in this slice. Record unmodeled casters rather than claiming complete physical shadow coverage.

**Repo anchors:** OX-LS.3 directional source/receiver contract, OX-LS.4 lunar strength, OX-LS.5 emitter anchors; shared plate operations; `ScenePlaneStack.kt`; Park plane order and selected caster artwork. No changes to the lunar phase rasterizer or celestial positions.

**Exit:** Installed clear morning, midday and evening frames show caster shadows attached to their anchors, moving away from the resolved solar direction, with bounded length and plausible softness. Cloud attenuation weakens direct-shadow contrast without creating new weather facts. An eligible bright-Moon night may show restrained natural shadows; a low/absent/unsupported Moon does not produce a strong shadow. OX-LS.5 lamp pools and all other light contributions remain unchanged. Contact shadows remain stable. No shadow spills outside the receiving surface or overlays sky, celestial objects or unrelated readouts. Repeated evaluation of the same state yields the same projected geometry. Explicitly identify the two-caster coverage limit and the deferred, unassigned local-emitter occlusion in the closeout.

**Verification:** Proposed natural-source direction/receiver geometry and near-horizon finite-bound checks, solar/lunar source-isolation comparison, and focused installed before/after captures covering morning, midday, evening, overcast daylight and representative eligible/ineligible Moon states. Confirm OX-LS.5 emitter output is unchanged. Reuse current fixtures where suitable. Do not add or run automated tests without explicit owner authorization. If the bounded natural-shadow proof exceeds the context ceiling, stop for owner reconciliation; do not silently add another implementation slice.

**Evidence:** `.codex/test-artifacts/222-oxls6-source-aware-shadows/README.md`, the receiver geometry and source-state metadata, installed capture set, and `.codex/history/222-oxls6-source-aware-shadows.md` with the archived plan.

**Slice board(s):** Behavior and UI-artwork boards approved in `.codex/test-artifacts/222-oxls6-source-aware-shadows/`; the package documents natural-source shadows, receiver clipping, contact shadows, and unchanged artificial-emitter contributions.

**Context target:** 60%. Read only accepted light contracts, the target ground/caster geometry and common composition operations. If needed, use same-scope checkpoints for geometry versus integration. Hand off the shadow convention, known limitations and active legacy-contribution inventory.

### OX-LS.7 — Integrate production lighting and retire superseded Park treatments — DONE

**Objective/scope:** Establish one authoritative Urban Park lighting/shadow composition path across the existing selected-time scene and remove only obsolete Park lighting operations replaced by accepted OX-LS.1–6 functionality. Preserve explicitly retained sky/celestial effects, weather rendering, readable painted surfaces, and non-Park paths. Review source ordering and the shared API boundary, build the debug candidate, and run the three individually filtered slice-focused unit-test classes authorized by the approved cycle plan. Previously collected clear-day, cloudy-day, and bright-Moon pairs are qualitative documentation evidence only. New device interaction, installation/capture, timeline scrubs, world/location switches, and performance measurements are excluded.

**Depends on:** OX-LS.6.


**Implementation boundary:** OX-LS.1–6 must remain accepted and published at activation. Use the contribution inventory from OX-LS.1 and its incremental handoffs to identify remaining duplicate Park gradients, falloff, or legacy branches. Retire only operations whose accepted replacement is active and verified; preserve intentional atmosphere-wide effects and OX-LUN.10 local sky illumination. Confirm the final ordering of background, sky, celestial objects, cloud occlusion, physical planes, source-aware shadows/light, precipitation, and painted surfaces. Do not globally delete a helper still used by another world. Prove common draw operations with a theme-neutral existing path or source/dependency inspection, not a second full production theme migration. No broad code cleanup, feature expansion, new renderer backend, packaging changes, new device matrix, or unrelated performance optimization. Any missing foundational capability that would expand this slice returns to owner review instead of being implemented here.

**Repo anchors:** Prior approved OX-LS contracts and evidence; `UrbanParkComposition.kt`; `AtmosphericScene.kt` (Park draw order and legacy light/falloff call sites); `scene-core` common rendering API; `CatalogTimeLabScreen.kt` only at the active-world call site; relevant existing test/evidence records.

**Exit:** The active-catalog Urban Park production source uses one authoritative accepted lighting/shadow composition path. The contribution inventory has no unresolved duplicate Park treatments; retained sky/ambient effects have documented roles. Source review confirms precipitation precedes readable painted data surfaces and First City and other retained seams remain unchanged. The candidate debug build succeeds and `UrbanParkLocationSignTest`, `FirstCityThemeTest`, and `FirstCityThemeSolarPathTest` pass individually. Existing clear-day, cloudy-day, and bright-Moon pairs remain qualitative documentation evidence only. Device interaction, new installations/captures, scrubs, world/location switches, and performance measurements are excluded; no all-device or all-state behavior claim is made.

**Verification:** Run the authorized debug build, source and dependency review, and only the three existing slice-focused unit-test classes listed above, separately. Record exact commands and pass/fail/not-run outcomes. Do not run device or performance tests; broader TalkBack, RTL, device/API compatibility, or release matrices are separate future TEST work, not implicit additions to this slice.

**Evidence:** `.codex/test-artifacts/<cycle-id>/` contains the contribution inventory, common API boundary proof, exact build and focused unit-test commands/results, and existing matched captures with metadata. Behavior and UI-artwork boards describe actual source behavior and qualitative visible results. Archive the final plan and cycle outcome under `.codex/history/` at closeout; provide a compact workstream outcome summary referencing the seven published slice records without duplicating their documentation.

**Slice board(s):** Behavior and UI artwork boards are approved in the Gate 2 package bound to SHA-256 `5253b8da5fdab5117df4162269d0dc98f54de2e2fe1a12663186895123834a12`, at `.codex/concepts/OX-LS.7-production-lighting-integration/`; they document actual render flow, migration disposition, and qualitative installed comparisons without performance claims.

**Context target:** 60%. Start from compact accepted handoffs and a targeted call-site audit. Avoid reopening full historical plans or expanding into a second theme. If integration reveals work beyond the seven-slice contract, report it for owner reconciliation.

**Owner sequencing decision (2026-12-17):** The owner approved adding the seven OX-LS slices and selected OX-LS.1 as the sole NEXT slice. Its listed prerequisites are DONE; later slices remain PLANNED in dependency order. Planning follows the repository's three-gate workflow; this roadmap selection does not authorize implementation.

**Owner sequencing decision (2026-12-17):** The owner selected OX-LS.2 as the sole NEXT slice. OX-LS.1 is published on `main`, and OX-114/OX-115 are DONE. The owner approved the bounded OX-LS.2 Gate 1 plan; implementation is authorized only within that approved scope and verification.

**Owner sequencing decision (2026-12-17):** The owner confirmed OX-LS.2 is DONE and published on `main`, confirmed no cycle is active, and selected OX-LS.3 as the sole NEXT slice for Gate 1 planning. The assignment authorizes creating its bounded plan cycle; implementation remains gated on explicit Gate 1 plan approval.

**Owner completion and sequencing decision (2026-12-17):** The owner confirmed all three OX-LS.3 approval stages, confirmed it was committed and pushed, and authorized recording OX-LS.3 as DONE. Its implementation and evidence are published on `origin/main`. OX-LS.4 is the sole NEXT slice; no cycle is activated by this selection.

**Owner approval and sequencing decision (2026-12-18):** The owner approved the bounded OX-LS.5 plan and authorized implementation. OX-LS.4 is DONE and published on `origin/main` at `0a66262`. OX-LS.5 is the sole NEXT slice in cycle `221-oxls5-artificial-emitters`; automated tests are not authorized.

**Owner sequencing decision (2026-12-18):** OX-LS.5 is published on `origin/main` at `0884ccf`. The owner selected OX-LS.6 as the sole NEXT slice for Gate 1 planning and selected the streetlamp and mural wall edge at the walkway as its two casters. The assignment authorizes preparing the bounded cycle plan; implementation remains gated on explicit Gate 1 approval.

**Owner scope decision (2026-12-18):** Keep the selected streetlamp and mural wall edge as OX-LS.6's two casters. Defer local artificial-emitter pool occlusion from OX-LS.6; leave it unassigned until a future owner-reviewed scope identifies a caster/receiver pair with supported overlap. OX-LS.5 emitter behavior remains unchanged.

**Owner sequencing decision (2026-12-20):** The owner selected OX-LS.7 as the sole NEXT slice for Gate 1 planning after OX-LS.6 was published on `origin/main` at `71b4989`. This authorizes preparing the bounded plan only; implementation remains gated on explicit Gate 1 approval.

**Owner approval and publication record (2026-12-20):** The owner approved the revised OX-LS.7 Gate 1 plan at SHA-256 `0a57cd7e9ee46c8fcaf4ad933bc08bafe87d22938a02b911ee0b4bf124c392b2`, explicitly excluding device and performance tests. The owner approved the complete Gate 2 documentation package at SHA-256 `5253b8da5fdab5117df4162269d0dc98f54de2e2fe1a12663186895123834a12`. The owner approved Gate 3 candidate `ce173ed362f769ac727ebc4c57aaa5a5ac4a2a55eebdb3d6c953f5a1e4448252`; commit `e7db9b7a79a71f860d11c592068b5f5547bccc4e` with message `feat(scene): integrate Park production lighting composition` is verified on `origin/main`. OX-LS.7 is DONE and published.

## OX-INT — Integration roadmap adoption

### OX-INT.1 — Adopt the integration roadmap for bounded execution — DONE

**Objective/scope:** Reconcile and adopt the supplied Oxygen migration and integration roadmap as ordered, independently bounded roadmap slices. Verify slice dependencies and repository authority references, keep the first implementation leaf OX-ATM.1 PLANNED until this adoption slice closes, and retain OX-LS.7 as the resolved predecessor. Documentation and workflow records only.
**Depends on:** OX-LS.7.
**Exit:** The adopted roadmap sections and leaves match the supplied source documents, cite existing canonical repository authorities, preserve verified prerequisite outcomes, and leave OX-ATM.1 PLANNED. Gate 2 documentation records the actual reconciliation and workflow validation. No application behavior is claimed or changed.
**Evidence:** Cycle 224 (`224-integration-roadmap-adoption`): `.codex/test-artifacts/224-integration-roadmap-adoption/README.md`; closeout `.codex/history/224-integration-roadmap-adoption.md` and archived plan `.codex/history/plans/224-integration-roadmap-adoption.md`.
**Slice board(s):** The behavior/content-map package at `docs/ROADMAP.md` and `.codex/test-artifacts/224-integration-roadmap-adoption/README.md` was approved at Gate 2 on 2026-12-20 and published with OX-INT.1. UI artwork is not applicable because this slice changes no visible product behavior.

## OX — Proposed rendering and installable theme workstreams

**Owner adoption approval (2026-12-20):** The owner approved documentation-only adoption of these eight workstreams. All 34 leaves were `PLANNED`; no `NEXT` leaf or cycle was selected at adoption.

**Owner sequencing decision (2026-12-21):** OX-ATM.1 is the sole global `NEXT` for cycle 225 planning. This selects the slice for bounded plan review and does not approve or activate implementation.

**Owner sequencing decision (2026-12-21):** After OX-ATM.1 closed, OX-ATM.2 is the sole global `NEXT` for cycle 226. This selects the approved cloud-artwork slice for planning and execution under the three-gate workflow.

**Owner asset decision (2026-12-21):** For OX-ATM.2, approve four reusable shape masters, one per existing `drawStorybookCloud` variation value 0–3, as the narrow exception to the initial three-master cap. Preserve all 13 current instance placements and use alpha for coverage only; no response masks are required for the asset-only slice.

**Serial workstream order:** OX-ATM → OX-SKY → OX-WORLD → OX-PACK → OX-RUN → OX-OBJ → OX-SURF → OX-INFO. This is the recommended delivery order; each leaf’s direct dependencies remain the eligibility gates. Existing accepted OX and OX-LS history remains authoritative.

### OX-ATM — Living Atmosphere

**Workstream outcome:** Typed shared atmosphere input; neutral cloud masters and masks; cloud illumination and motion; depth rain and snow; haze; bounded Urban Park cutover.

### OX-ATM.1 — Shared Atmospheric State and Supported Weather Inputs — DONE

**Outcome and publication:** OX-ATM.1 is complete. The owner-approved documentation candidate is published on `origin/main` as `0790b242c42a8ee78e60bc9c402e52ec5f9ff304` (`docs(scene): record shared Park atmospheric contract`), verified on 2026-12-21. No production code or visible behavior changed.

**Objective/scope:** Establish the single atmospheric input contract. Separate what the weather source and selected time establish from artistic rendering choices.

**Depends on:** OX-LS.7.

**In scope**

1. Trace the current selected-time reading from semantic scene planning into Urban Park composition. Inventory the existing supported cloud symbols/coverage (if any), wind speed and direction, rain/snow type or rate, explicit fog/haze categories, and visibility. Record units, valid time, availability, missing values, and current owner.
2. Adopt or extend a small, immutable atmosphere projection within the existing semantic/composition boundary. Reuse the existing selected-time and lighting projections rather than reselecting data in the renderer.
3. Establish an explicit supported/unknown policy for each relevant input. Preserve current categorical weather-to-role behavior; include continuous supported values only when actually provided and meaningful. Keep cloud role selection separate from future artwork illumination.
4. Feed the new contract into the existing Park atmospheric roles without visual changes. If a thin adapter suffices, do not introduce a new model hierarchy.
5. Record the shared contract for subsequent slices, including deterministic input identity, source-valid-time semantics and approved fallback behavior.

**Implementation boundary:**

- Allowed: the existing semantic weather projection, narrow Park composition adapter, documentation and evidence. A small pure mapping helper may be justified.
- Excluded: PNG artwork, color changes, cloud travel changes, new precipitation or fog effects, weather provider/API changes, OX-LS changes, cross-world migration.
- Do not invent normalized values that purport to be observed physical data. Artistic control values require explicit names/ownership and must remain separate from source measurements.

- Use actual `SemanticScenePlan.kt` / `SceneReading` and `CatalogTimelinePresentation.kt` support semantics (including supportedPointFactAt). Canonical forecast already supplies wind speed km/h, bearing degrees, visibility km, snow depth cm, and explicit WMO fog/freezing fog mapping. Preserve supported zero and representative-cell/source-valid-time evidence. Extend the typed scene projection only for actual consumers; document snow depth for SURF. No new provider field/queries or formatted-label parsing. Keep existing one/two/three role decision; supplied cloud fraction is independent and must not imply clouds from carried rain.

**Repo anchors:** `SemanticScenePlan`, `SceneReading`, `SceneWeatherDecision`, `SelectedTimeLightingProjection`, `UrbanParkComposition`; inspect the narrow source-reading mapping and existing consumers.

**Exit:**

- [x] One documented, traceable atmospheric projection supplies Park's existing weather roles.
- [x] Supported zero and unknown remain distinguishable; selected-time/source validity preserved.
- [x] Park role counts, clear/unknown behavior, and visible baseline remain unchanged.
- [x] No additional provider reads, parallel weather classification, or lighting-state ownership introduced.
- [x] Subsequent leaves can consume the contract without reading provider implementation.

**Verification:** Trace the typed input mapping and one representative supported and missing/zero decision by source; prove no new provider read or timeline write. Reuse accepted visual parity evidence if rendering is untouched. Apply `AGENTS.md` and `docs/ROADMAP_SPECIFICATION.md`; no automated tests without owner authorization.

**Timeline preservation:** Preserve the existing timeline and exact selected-time authority. Reuse valid evidence/source boundary for unchanged mechanics; any affected interaction is covered by the single approved verification sequence above, not a separate retest. `docs/SPECIFICATION.md` and `docs/OXYGEN_EXPERIENCE_SPECIFICATION.md` govern this requirement.

**Evidence:** Cycle 225 source mapping and support/time evidence in `.codex/test-artifacts/225-ox-atm1-shared-atmospheric-state/README.md`, behavior and UI artwork boards in the same evidence directory, closeout `.codex/history/225-ox-atm1-shared-atmospheric-state.md`, and archived plan `.codex/history/plans/225-ox-atm1-shared-atmospheric-state.md`.

**Slice board(s):** Gate 2 approved on 2026-12-21: `.codex/test-artifacts/225-ox-atm1-shared-atmospheric-state/behavior-board.md` and `.codex/test-artifacts/225-ox-atm1-shared-atmospheric-state/ui-artwork-board.md`. The behavior board documents the selected-time read → atmospheric projection → existing Park roles, including unknown; the UI board records the retained baseline comparison with no intended visual change.

**Context target:** 40–55%. Stop if solving unavailable data requires provider expansion; return that requirement to the owner.

---

### OX-ATM.2 — Neutral Cloud PNG Masters — DONE

**Publication:** Gate 3 was approved on 2026-12-21; the exact candidate was published and verified on `origin/main` at `62e02c9bd798ba42b2b680f86013d3837e60ab2f` (`feat(scene): add neutral Park cloud masters`). Closeout: `.codex/history/226-ox-atm2-neutral-cloud-art.md`.

**Objective/scope:** Deliver reusable, approved neutral cloud artwork for the existing Park cloud roles, without introducing a rendered weather behavior change.

**Depends on:** OX-ATM.1.

**In scope**

1. Inventory the current Park cloud track shapes and layer roles. Create four reusable masters, one per existing source variation value 0–3, and map all 13 instances to those masters while preserving their current normalized placement and size. The owner approved this narrow exception to the initial three-master cap to preserve the four source silhouettes.
2. Design/create neutral transparent PNG masters aligned with Oxygen's current Park art direction. Use neutral pale-gray material with restrained non-directional texture; avoid baked day/night hues, cast shadows, or fixed Sun/Moon-side highlights.
3. Use PNG alpha for cloud shape coverage only. Do not create companion response masks in OX-ATM.2; OX-ATM.3 may define a separate registered response contract if an actual consumer requires one. Do not misrepresent alpha or RGB values as measured optical thickness or reconstructed physical surface normals.
4. Use one 1024 × 320 RGBA_8888 `drawable-nodpi` scale, with encoded caps of 350 KiB per master and 1.4 MiB total, decoded caps of 1.25 MiB per master and 5 MiB total. Document active bounds, nominal registration rectangle, anchor/baseline, safe margins, source/asset provenance and repeatable preparation/export steps. Validate compositing over contrasting backgrounds for edge halos and unwanted RGB/alpha leakage.
5. Demonstrate the asset layout and registration in review materials. Add assets according to existing project resource conventions; keep the legacy Park production draw path unchanged until .3.

**Implementation boundary:**

- Allowed: approved Park cloud resources, their manifest/metadata where the existing resource system needs it, asset preparation documentation, bounded reproducibility checks.
- Excluded: new runtime cloud shading, motion, distribution, new scene packs, whole-scene artwork edits, asset-loading architecture change. Do not create a frame atlas or a day/night copy of every sprite.
- Asset sizes must follow the project resource/memory budget approved at Gate 1; avoid multiplying scale variants without evidence.

- Asset-only: record exact cloud master identities, coverage alpha, finite resource sizes, and provenance. No response masks are required in OX-ATM.2; OX-ATM.3 may define a separate registered response contract if an actual consumer requires one. Do not require installed captures for artwork not yet rendered; mark static asset proof distinctly.

**Repo anchors:** current Park scene-pack assets/catalog and resource ownership; targeted existing cloud shape definitions in `drawStorybookCloud` and `drawUrbanParkCloudTrack`; OX-LS accepted asset/mask conventions.

**Exit:**

- [x] Four owner-approved neutral shape masters, one for each existing source variation 0–3, cover all 13 current Park instances. Alpha expresses shape coverage only; no response masks were added.
- [x] The 1024 × 320 RGBA_8888 `drawable-nodpi` resources meet approved encoded and decoded budgets. Bounds, nominal registration, anchor/baseline, transparent RGB, source provenance, and repeatable preparation are recorded.
- [x] Actual assets were reviewed on light and dark fields and in a static placement comparison over the actual Park background plate. Existing role placement, ±W track repeats, and the top-40% clip are documented.
- [x] No renderer or runtime source changed. Existing cloud roles and placement remain unchanged, and the masters contain no baked day/night hues, directional highlights, or cast shadows.

**Verification:** PASS — `inspect_cloud_masters.py` checked dimensions, RGBA channels, alpha bounds, transparent RGB, and resource budgets. PASS — repeated preparation reproduced the captured PNG hashes. PASS — `render_review.py` rendered actual assets over contrasting fields and a static Park placement view. PASS — Gate 2 behavior and UI/artwork boards were approved on 2026-12-21. PASS — `python3 -B scripts/dev.py workflow` and `git diff --check`. Automated tests, build, install, and device capture were not run; excluded by the approved asset-only plan.

**Timeline preservation:** Preserve the existing timeline and exact selected-time authority. Reuse valid evidence/source boundary for unchanged mechanics; any affected interaction is covered by the single approved verification sequence above, not a separate retest. `docs/SPECIFICATION.md` and `docs/OXYGEN_EXPERIENCE_SPECIFICATION.md` govern this requirement.

**Evidence:** `.codex/test-artifacts/226-ox-atm2-neutral-cloud-art/README.md`, reproducible SVG sources and preparation/inspection scripts, actual-asset review, and Gate 2 boards. Prepared closeout: `.codex/history/226-ox-atm2-neutral-cloud-art.md`; archived plan: `.codex/history/plans/226-ox-atm2-neutral-cloud-art.md`.

**Slice board(s):** Gate 2 approved on 2026-12-21: `.codex/test-artifacts/226-ox-atm2-neutral-cloud-art/behavior-board.md` and `ui-artwork-board.md`. The behavior board records all current variation-to-instance mappings and the coverage-alpha contract; the UI/artwork board shows the actual masters and source-mapped Park placement as static proof.

**Context target:** 35–50%. Keep artwork iterations bounded; stop for direct owner approval if the visual direction or artwork scope changes.

---

### OX-ATM.3 — Integrate Cloud Illumination with the Shared Lighting System — DONE

**Owner sequencing decision (2026-12-21):** After OX-ATM.2 was published on `origin/main` at `62e02c9`, the owner selected OX-ATM.3 as the sole `NEXT` slice for Gate 1 planning. Begin by getting the shared cloud-lighting path working with the current artwork, then revisit the artwork and lighting together once that path is visible. The final Gate 1 plan must bound the iteration and preserve the accepted shared-lighting, alpha, depth, track, and timeline contracts; implementation remains gated on explicit Gate 1 approval.

**Objective/scope:** Replace the Park cloud color/shape treatment with the approved neutral assets rendered through the accepted shared lighting state, while retaining existing track placement and coverage behavior.

**Depends on:** OX-ATM.2.

**In scope**

1. Locate the accepted OX-LS natural light, sky fill, and local illumination inputs applicable to clouds. Determine which inputs affect cloud artwork and which remain surface/local owners. Reuse these projections; do not introduce another solar/lunar/time classifier.
2. Implement one bounded, alpha-isolated cloud compositing path using the .2 resources and registered masks. Use the existing rendering facilities and reuse cached resources. Where the accepted lighting system requires an adapter, restrict it to converting the existing cloud-relevant values.
3. Preserve stable layer identities, old offsets/travel rates, categorical role counts, wrap behavior, and cloud depth ordering in this slice.
4. Enforce the Park top-40% clipping rule on the complete cloud effect, including illuminated/blurred edges. Render clouds above the celestial elements they occlude and below the scene roles that must occlude them.
5. Activate the new cloud illumination path for Park in the existing approved integration manner; retain a bounded legacy comparison route only if needed for later acceptance. Ensure only one cloud implementation draws per role.

**Implementation boundary:**

- Allowed: Park cloud rendering and small cloud-specific integration with accepted shared lighting and resource ownership.
- Excluded: wind changes, precipitation/fog, global lighting/shadow tuning, moon geometry, sky replacement, global tint, other-world migration, new shader technology/API minimum without separate approval.
- Visible cloud alpha/occlusion is not a second attenuation of already-accepted ground or sky lighting. Do not modify OX-LS surface response to compensate for cloud artwork.

- Reuse accepted light output without duplicating cloud-induced world attenuation. Preserve shared celestial layers and old Park role activation. Make shared artwork/response ownership explicit for later world proofs.

**Repo anchors:** `AtmosphericScene.kt` target ranges for `drawUrbanParkCloudLayer`, `drawUrbanParkCloudTrack`, `drawStorybookCloud`; `CatalogUrbanParkScene`, `ScenePlaneStack`, existing shared-lighting owners located during intake.

**Exit:**

- [ ] The approved artwork and masks drive Park cloud illumination through the single accepted lighting contract.
- [ ] Representative day/twilight/night selections produce coherent cloud response without an independent time classifier, baked illumination, or tint leaks.
- [ ] Alpha preserves sky/celestial occlusion, layer order, clipping, UI readability, and existing role counts.
- [ ] Unchanged geometry/tracks at identical inputs; no double rendering, no duplicate attenuation.
- [ ] Bounded resource reuse is demonstrated; an early comparison shows no owner-rejected responsiveness or resource regression.

**Verification:** One installed cloud-light transition with matched baseline/reference, showing alpha/sky-band and celestial occlusion; inspect the accepted light owner and no duplicate attenuation. Cite unchanged role and timeline evidence. Apply `AGENTS.md` and `docs/ROADMAP_SPECIFICATION.md`; no automated tests without owner authorization.

**Timeline preservation:** Preserve the existing timeline and exact selected-time authority. Reuse valid evidence/source boundary for unchanged mechanics; any affected interaction is covered by the single approved verification sequence above, not a separate retest. `docs/SPECIFICATION.md` and `docs/OXYGEN_EXPERIENCE_SPECIFICATION.md` govern this requirement.

**Evidence:** Future `.codex/test-artifacts/<cycle-id>/`: Matched device cloud-light/day/twilight evidence, alpha/sky-band and source-valid identity. README/raw artifacts, `.codex/history/<cycle-id>.md` and archived plan.

**Slice board(s):** pending `.codex/concepts/OX-ATM.3-cloud-lighting/`; behavior — accepted lighting projection → cloud response → alpha-isolated clouds; UI/artwork — matched captures showing illumination transition, sky-band boundary and occlusion.

**Context target:** 50–65%. If the accepted OX-LS contract cannot illuminate cloud resources without reopening the lighting architecture, stop rather than building a competing contract.

---

### OX-ATM.4 — Wind-Driven Cloud Movement and Distribution — DONE

**Owner sequencing decision (2026-12-21):** After OX-ATM.3 closed and published on `origin/main`, the owner selected OX-ATM.4 as the sole global `NEXT` for cycle 228 Gate 1 planning. The owner approved the exact plan and authorized implementation. The implementation and Gate 2 documentation were approved and published as `f61cc7116ae94853d3e2a09edd1ff064f4910484` on `origin/main`.

**Objective/scope:** Replace fixed travel behavior with a deterministic, source-aware artistic wind projection while preserving stable cloud roles and the work already accepted in .3.

**Depends on:** OX-ATM.3.

**In scope**

1. Review existing `UrbanParkCloudLayer` travel rates and selected-time track offset calculation. Establish at Gate 1 how the supported wind direction convention maps to cloud travel in the scene; meteorological direction typically describes the direction wind comes *from*, while motion is *toward*. Verify the actual project's convention and units before conversion.
2. Define a bounded motion contract for known, calm, and unknown wind. Use supported speed/direction as artistic driver only; do not claim surface-level wind represents observed wind at cloud altitude. Preserve an explicitly approved existing fallback for unknown data. Retain stable role-specific speed/spacing variation if appropriate.
3. Derive track offsets from a stable temporal anchor or integration over a bounded set of source-supported intervals. Do not multiply an instantaneous changing speed by an absolute epoch; avoid discontinuities at weather-reading transitions, wrap boundaries, or repeated timeline selection.
4. Preserve deterministic distribution of the existing one/two/three cloud roles and sky-band constraint. Any proposed coverage-to-role or spacing change beyond current mapping must be explicitly source-supported and gate-approved; no synthetic cloud density.
5. Keep computation independent of draw-loop timing; respect existing optional animation and reduced-motion behavior, preserving deterministic selected-time placement.

**Implementation boundary:**

- Allowed: cloud-track offsets, supported wind projection, deterministic spatial distribution of existing roles, minimal composition wiring.
- Excluded: dynamic fluid simulation, upper-air wind modeling, provider changes, extra cloud layers, cloud artwork/lighting redesign, precipitation wind changes, any new weather inference.
- Do not scan unbounded forecast history or introduce an expensive per-frame track integrator. Track wrap and changes in wind regime must be intentional and reviewable.

- Any changed cloud cover/role policy for supported cloudy precipitation requires explicit owner approval and supported cloud evidence; keep existing no-cloud carried-rain behavior and dry-category truth. Wind convention and any continuous cover mapping are separate decisions.

**Repo anchors:** `UrbanParkComposition.kt` layer identities and current fixed travel rates; targeted `cloudTrackOffset`, `drawUrbanParkCloudTrack` implementation; .1 wind contract and .3 artwork/lighting route.

**Exit:**

- [ ] Known supported wind drives bounded, correctly oriented role movement; calm and unknown follow documented distinct policies.
- [ ] Scrubbing forward/back to the same selected time reproduces cloud positions, including re-entering Park.
- [ ] No unjustified teleportation or visible wrap gap under supported transitions; no wall-clock-dependent semantic changes.
- [ ] Prior illumination, role-count mapping, layer identities, sky-band clipping, and UI responsiveness retained.
- [ ] Deterministic motion uses bounded computation and no extra source reads.

**Verification:** One installed selected-time wind movement/return sequence; inspect known/calm/unknown mapping and track wrap bounds by source, only add an observed case when needed for the exit. Apply `AGENTS.md` and `docs/ROADMAP_SPECIFICATION.md`; no automated tests without owner authorization.

**Timeline preservation:** Preserve the existing timeline and exact selected-time authority. Reuse valid evidence/source boundary for unchanged mechanics; any affected interaction is covered by the single approved verification sequence above, not a separate retest. `docs/SPECIFICATION.md` and `docs/OXYGEN_EXPERIENCE_SPECIFICATION.md` govern this requirement.

**Evidence:** Future `.codex/test-artifacts/<cycle-id>/`: Supported wind direction/units, fixed anchor and reverse seek/scene re-entry evidence. README/raw artifacts, `.codex/history/<cycle-id>.md` and archived plan.

**Slice board(s):** pending `.codex/concepts/OX-ATM.4-wind-tracks/`; behavior — source-supported wind → scene-coordinate projection → anchored deterministic tracks; UI/artwork — ordered Park captures at selected times, including a reverse-scrub comparison.

**Context target:** 45–60%. If interval continuity needs an unavailable data history, adopt only an owner-approved bounded fallback or pause the leaf.

---

### OX-ATM.5 — Depth-Aware Rain and Snow Composition — DONE

**Objective/scope:** Replace flat/independent precipitation presentation in Park with bounded, depth-aware versions of the existing rain and snow fields, driven by the shared atmosphere contract.

**Owner sequencing decision (2026-12-22):** The owner confirmed OX-ATM.4 is DONE and published, selected OX-ATM.5 as the sole NEXT slice, and confirmed its Gate 1 plan is not approved.

**Owner-directed re-entry and closeout (2026-12-23):** The owner directed resolution of the installed-evidence blocker through cycle 230, using final-build installed rain, snow, dry-tie, and unknown-midpoint evidence from existing labeled debug replay datasets. The owner approved the refreshed evidence note and Gate 2 boards; Gate 3 was approved and published as `0c522297fa0419ee6d80239bb47ae72d85c56dd5` on `origin/main`. No application source or test changes were made in cycle 230.

**Depends on:** OX-ATM.4.

**In scope**

1. Trace current rain and snow decisions, field parameters and plane placement. Confirm supported type and intensity/rate semantics. Preserve current dry/unknown/unsupported handling; probability of precipitation must not activate a field by itself.
2. Reuse the existing field primitives and introduce only the minimal depth distinction needed for Park: at most one near and one far field per supported type. Define ownership of the far and near draw positions against the accepted composition stack, including occlusion by applicable scene planes and avoidance of critical UI.
3. Differentiate depth with bounded scale/density/opacity and appropriate motion behavior using existing deterministic mechanisms. Any adjustment from supported wind or light must reuse existing accepted projections and remain an artistic mapping; do not fabricate a rate or create new light sources.
4. Use stable field identities/seed inputs and avoid fresh per-frame collections or particle objects. Preserve existing supported decorative animation where appropriate while keeping selected-time type/intensity deterministic.
5. Replace the corresponding flat legacy Park draw route where the new path covers the same behavior. Keep any still-needed unsupported or mixed-condition fallback explicitly documented; no duplicated render of the same field.

**Implementation boundary:**

- Allowed: existing Park rain/snow primitives and depth/composition wiring; small shared helper only if necessary.
- Excluded: lightning, hail or freezing-rain simulation, puddles, wet-surface reflection, snow accumulation, physics or collision systems, arbitrary new precipitation modes, changes to other worlds or lighting/shadows.
- No whole-scene depth buffer or generalized particle engine. Keep density/particle budgets and pass count gate-approved and bounded; if an effect cannot be covered safely, do not expand the leaf.

- Audit current AtmosphericScene.kt PRECIPITATION branch: rain/snow fields and vertical dark wash; STORM has no field today. Preserve unsupported-storm fallback, no inferred rain. Isolate, retire, or retain the wash under one explicitly approved owner; no duplicate OX-LS or .6 attenuation.

**Repo anchors:** targeted `drawCityRainField`, `drawCitySnowField` and their existing Park placement; `ScenePlaneStack`, `drawScene`; .1 atmospheric input contract and existing precip decisions.

**Exit:**

- [ ] Supported rain and snow activate only the corresponding intended existing semantic weather modes, with explicitly bounded near/far depth.
- [ ] Depth/occlusion is perceptible and consistent with the accepted scene plane stack; foreground/UI remains readable.
- [ ] Clear/dry/unknown does not introduce invented precipitation; existing unsupported fallback remains explicitly intact.
- [ ] No duplication, unbounded allocations, particle explosion, or unrelated shader/light/scene changes.
- [ ] Rain/snow behavior is independently observable or its unobserved case is accurately qualified for owner acceptance.

**Verification:** One compact installed rain/snow depth proof using supported available conditions or owner-approved labeled fixture; inspect dry/unknown/STORM fallback and wash ownership by source. Check bounded field count, not a performance benchmark. Apply `AGENTS.md` and `docs/ROADMAP_SPECIFICATION.md`; no automated tests without owner authorization.

**Timeline preservation:** Preserve the existing timeline and exact selected-time authority. Reuse valid evidence/source boundary for unchanged mechanics; any affected interaction is covered by the single approved verification sequence above, not a separate retest. `docs/SPECIFICATION.md` and `docs/OXYGEN_EXPERIENCE_SPECIFICATION.md` govern this requirement.

**Evidence:** Future `.codex/test-artifacts/<cycle-id>/`: Actual rain/snow near/far placement, dry fallback, wash owner and incremental draw/resource evidence. README/raw artifacts, `.codex/history/<cycle-id>.md` and archived plan.

**Slice board(s):** pending `.codex/concepts/OX-ATM.5-precipitation-depth/`; behavior — source weather type → existing field → depth/occlusion placement; UI/artwork — matched rain/snow/dry capture panels with near/far annotations outside production UI.

**Context target:** 50–65%. Do not expand to a third field/type or new accumulation behavior.

---

### OX-ATM.5a — Visible Cloud Prerequisite for Rain and Snow — DONE

**Objective/scope:** Ensure every supported rain or snow scene visibly renders cloud artwork, including when supplied cloud-cover data is missing or zero. Apply the rule to every scene consuming the shared scene-weather decision.

**Owner-approved Gate 1 direction (2026-12-23):** Active semantic RAIN and SNOW always have visible clouds in every world/scene. This is a visual convention only; preserve supplied cloud-cover values, evidence, weather conditions, precipitation facts, and selection authority unchanged.

**Depends on:** OX-ATM.5.

**In scope**

1. Resolve shared cloud visibility as visible when supplied cloud cover is positive or the supported precipitation decision is RAIN or SNOW.
2. Ensure existing First City, Open Landscape, Urban Park, and Living Urban Park cloud render paths draw bounded, deterministic, scene-authored rain/snow cloud artwork when cover input is missing or zero. Preserve current appearance when usable cover is supplied.
3. Keep precipitation connected to visible cloud artwork wherever the current renderer provides cloud-base placement; preserve OX-ATM.5's Urban Park depth fields and pass order.
4. Preserve independent cloud-cover evidence and values in all data slots and UI. Do not fabricate a cloud-cover percentage or change precipitation inference.

**Exclusions:** No changes to storm, unsupported, mixed, dry, or probability-only semantic behavior; provider/schema changes; other weather meaning; timeline selection; Park depth mechanics; new cloud assets; broad scene redesign.

**Exit:** Rain and snow with absent/zero cloud cover visibly show cloud formations in every supported world/scene; supplied positive cloud cover keeps its existing scene-specific rendering; dry/unknown/storm behavior and reported cloud facts are unchanged. The focused shared-decision policy test passes, and installed review records actual rain/snow states and any unavailable cases.

**Verification:** Run only `./gradlew :app:testDebugUnitTest --tests com.oxygen.weather.timeline.presentation.scene.SharedSceneWeatherDecisionTest`. Build and install the release candidate on the connected Pixel 3 XL, using the previously approved local signing approach. Capture rain and snow in each available world/scene, including the Chicago Park rain observations at 6:37 and 7:55 a.m. on December 23; inspect a dry/unknown control and record unobservable cases accurately. Do not run broader automated tests.

**Evidence:** `.codex/test-artifacts/<cycle-id>/` with raw installed captures/metadata and a concise README; `.codex/history/<cycle-id>.md` after approved documentation and publication.

**Context target:** 45–60%. Keep changes to shared visibility and the existing scene-specific cloud render paths.

---

### OX-ATM.6 — Fog, Haze and Atmospheric Visibility — DONE

**Owner sequencing decision (2026-12-23):** After OX-ATM.5a and its Gate 3 publication were verified on `origin/main`, the owner selected OX-ATM.6 as the sole NEXT slice. Cycle 232 received Gate 1 approval, implemented the bounded scope, received Gate 2 documentation approval, and was published on `origin/main`; see the closeout record below.

**Owner input-policy decisions (2026-12-23):** Explicit `HAZE_SMOKE` events authorize the same bounded scenic veil as `FOG`/`FREEZING_FOG`; `visibilityKm` is only a bounded artistic strength modifier when an explicit event is present and does not activate the effect by itself. Preserve the combined event identity without inferring smoke.

**Cycle 232 closeout (2026-12-23):** Implemented and published as `5e3f1a53c8d771d1c5b137fcebcc887ba1056c50` on `origin/main`; the remote ref was verified. Gate 2 behavior and UI-artwork documentation were owner-approved. Installed labeled SIMULATED DEBUG replay evidence shows the supported FOG treatment at 0.3 km and a no-event control with the same visibility. Automated mapping tests and performance/resource profiling were not run; see the archived cycle plan and evidence README for exact limits.

**Objective/scope:** Deliver source-aware, depth-bounded atmospheric obscuration that belongs to the scene and preserves the accepted lighting, weather semantics and readable UI.

**Depends on:** OX-ATM.5.

**In scope**

1. Inventory explicit fog/haze categories and supported visibility values in the .1 contract. Gate 1 must identify which present inputs genuinely authorize each effect and which merely describe visibility. Reduced visibility alone must not be reclassified as fog without an accepted rule.
2. Extend/reuse the existing fog/atmosphere primitive with a bounded visibility response. Use at most two approved depth treatments (distant/background and nearer scene veil, if justified). Prefer the minimal effect consistent with the Park artwork.
3. Define a documented, artistic visibility-to-strength mapping where supported. Preserve zero/unknown, avoid divide-by-zero/out-of-range behavior, and retain the accepted fallback if input is unavailable. Do not label artistic opacity as physical fog density or derived extinction.
4. Integrate with the existing plane ordering and accepted lighting inputs where appropriate. Keep attenuation confined to the fog/haze contribution and its intended scene depth; protect celestial/foreground visibility according to accepted ownership. Never add a compensating full-screen tint or double-attenuate OX-LS surfaces.
5. Preserve readout, interaction, and existing cloud/precipitation behavior under supported simultaneous conditions. Keep effect disabled where not authorized.

**Implementation boundary:**

- Allowed: existing fog/haze primitive, a small source-aware visibility mapping, depth placement and reusable resources within Park.
- Excluded: volumetric ray marching, true optical/atmospheric transport, new weather classifiers/provider requests, air-quality or smoke inference, new weather conditions, full-screen UI filters, surface lighting retuning, new scene packs.
- If fog/haze/visibility inputs are not available, finish only the supported approved behavior and its explicit fallback. If that fails the owner-approved objective, stop instead of synthesizing data or silently declaring the full feature complete.

- Use explicitly supported fog/freezing fog and visibility from .1 with approved bounded artistic response. Do not interpret freezing fog as surface frost or visibility as a physical fog density. Coordinate existing precipitation wash and accepted light/haze ownership.

**Repo anchors:** prior ATM.5 fog/wind primitives; targeted existing Park atmosphere/plane composition in `AtmosphericScene.kt`; .1 projection, accepted OX-LS contracts and .5 fields.

**Exit:**

- [x] Supported fog/haze treatment activates only under the documented explicit-event policy; low visibility alone leaves the installed no-event control neutral.
- [x] Unknown and clear inputs map to neutral behavior; no fog or optical density is inferred. The installed comparison covers the no-event case.
- [x] The single bounded Park background-plane veil preserves the visible scene hierarchy and mandatory text/readout in the installed comparison.
- [x] Source review confirms the veil does not alter cloud, precipitation, emitter, or OX-LS surface-lighting opacity; no duplicate attenuation was added.
- [x] The implementation adds one bounded draw and no per-frame collection or source read; selected-time switching showed no obvious interruption. Automated profiling was not run.

**Verification:** One installed supported visibility/fog versus neutral comparison where available; inspect missing input and single attenuation owner. Reuse precipitation and lighting proofs. Apply `AGENTS.md` and `docs/ROADMAP_SPECIFICATION.md`; no automated tests without owner authorization.

**Timeline preservation:** Preserve the existing timeline and exact selected-time authority. Reuse valid evidence/source boundary for unchanged mechanics; any affected interaction is covered by the single approved verification sequence above, not a separate retest. `docs/SPECIFICATION.md` and `docs/OXYGEN_EXPERIENCE_SPECIFICATION.md` govern this requirement.

**Evidence:** Cycle 232 evidence and owner-approved boards are under `.codex/test-artifacts/232-ox-atm6-fog-haze-visibility/`; closeout and archived plan are under `.codex/history/`. The installed comparison uses labeled SIMULATED DEBUG replay evidence, not LIVE provider data. Automated tests and performance/resource profiling were not run.

**Slice board(s):** Cycle 232 behavior and UI-artwork boards are owner-approved and recorded in `.codex/test-artifacts/232-ox-atm6-fog-haze-visibility/`.

**Context target:** 45–60%. No expansion to volumetric effects or additional atmospheric categories.

---

### OX-ATM.7 — Production Integration and Legacy Retirement — DONE

**Owner sequencing decision (2026-12-23):** The owner approved the bounded OX-ATM.7 plan and authorized its focused implementation after OX-ATM.6 publication. OX-ATM.7 is the sole NEXT slice for cycle intake.

**Publication and next-slice decision (2026-12-23):** Cycle 233 Gate 3 was approved for the exact candidate and message `test(scene): cover Park atmosphere integration contract`; commit `eba080297e6e840d817c38d375c1b0d8c79214f0` was pushed to `origin/main`. Refreshed `origin/main` is `1eb336943540f5fc93472434acaa11a965cc9f6d`, a descendant containing that commit. OX-ATM.7 is published. At the owner's direction, OX-SKY.1 is the sole global `NEXT` for cycle 234 Gate 1 planning; this does not approve the plan or authorize implementation.

**Objective/scope:** Establish one accepted Urban Park production atmosphere path, demonstrate focused visual/semantic cutover acceptance, and retire only the conclusively superseded Park implementation.

**Depends on:** OX-ATM.4, OX-ATM.5, OX-ATM.6, OX-LS.7.

**In scope**

1. Audit .1–.6 accepted contracts and actual evidence. Trace Park's production path from selected time to draws; identify duplicate role ownership, unnecessary adapters/caches and obsolete Park-only helpers introduced or superseded by the migration.
2. At Gate 1 identify the changed cutover seam, one relevant installed comparison, and references to valid predecessor evidence. OX-LS.7 is qualitative; do not invent a measured baseline.
3. Validate the final installed Park route in one representative supported state/selection sequence; cite .1–.6 proofs for unchanged weather roles and source-check retained non-Park callers.
4. Retain bounded pass/asset/cache and responsiveness contracts; note actual limitations. Broad performance measurements require a separately authorized TEST slice if justified.
5. Cut over to a single production Park atmosphere route if the gate-approved comparison passes. Retire only obsolete Park-specific drawing branches, obsolete resources and temporary comparison plumbing for which ownership/call-site analysis proves no remaining consumer. Preserve shared primitives used elsewhere.
6. Run the approved post-removal focused smoke check; prove the final candidate, not merely a pre-cleanup build, satisfies the agreed acceptance criteria. Reconcile roadmap, contracts, limitations and evidence; publish through the usual gates.

**Implementation boundary:**

- Allowed: final integration/wiring, narrowly scoped cleanup of proven superseded Park-only code/assets, instrumentation/comparison using existing approved tooling, documentation.
- Excluded: substantial optimization redesign, renderer architecture rewrite, general shader migration, mass asset repackaging, cross-world atmospheric conversion, broad automated/regression suite without authorization, unrelated performance backlog.
- If essential semantics or finite resource bounds cannot be demonstrated, retain the safe accepted path/comparison evidence and stop for owner reconciliation. Do not delete the only proven rollback route or claim retirement prematurely; successful completion requires the agreed final acceptance and cleanup.

- Handoff a compact runtime contract for WORLD/SKY: cloud role and master IDs, mask/depth and art-vs-source semantics, motion/particle/veil ownership, approved fallbacks, caps and current call sites. No pack schema, external asset migration or broad performance redesign. Cite predecessor evidence, repeat only mandatory final cutover checks.

**Repo anchors:** .1–.6 changed paths and contracts, Park catalog/composition/renderer entry points, scoped reference search of legacy helpers/shared consumers, accepted predecessor evidence and workflow artifacts.

**Exit:**

- [ ] One production Park atmospheric path; no duplicated effects or parallel state ownership.
- [ ] Legacy-only Park implementation removed or explicitly justified as an actively supported fallback (not silently left as dead code); no other-world/shared consumer broken.
- [ ] Semantic input, placement, deterministic selection, visual/readability and interaction acceptance evidenced across the agreed matrix.
- [ ] The final candidate has bounded resources and no unresolved cutover defect; prior evidence is reused for unchanged inputs.
- [ ] Before/after evidence, limitations, accepted retained behavior, and the final published revision recorded; all seven leaves resolved according to normal workflow.
- [ ] No unapproved eighth leaf, unrelated migration or implied claim that all worlds have been converted.

**Verification:** One final installed post-cutover representative Park scene/short selection sequence; inspect the retired call sites and retained shared consumers. Reference valid .1–.6 evidence for all unchanged effects; no new weather matrix or benchmark. Apply `AGENTS.md` and `docs/ROADMAP_SPECIFICATION.md`; no automated tests without owner authorization.

**Timeline preservation:** Preserve the existing timeline and exact selected-time authority. Reuse valid evidence/source boundary for unchanged mechanics; any affected interaction is covered by the single approved verification sequence above, not a separate retest. `docs/SPECIFICATION.md` and `docs/OXYGEN_EXPERIENCE_SPECIFICATION.md` govern this requirement.

**Evidence:** Future `.codex/test-artifacts/<cycle-id>/`: Post-cutover representative installed selected-time observation and retained non-Park source boundary, retired/retained call sites and reusable runtime handoff. README/raw artifacts, `.codex/history/<cycle-id>.md` and archived plan.

**Slice board(s):** pending `.codex/concepts/OX-ATM.7-atmosphere-production/`; behavior — final data flow, ordered render roles and retired/retained ownership; UI/artwork — representative matched installed captures referencing existing evidence.

**Context target:** 55–65%. Do not consume the 30% reserve to complete integration. Major rework or a dependency not anticipated here requires scope reconciliation.

---

### OX-SKY — Atmospheric Sky

**Workstream outcome:** Reuse the accepted selected-time lighting profile and sky/celestial ownership.

### OX-SKY.1 — Declare reusable sky palette and projection ownership — DONE

**Objective/scope:** Make the accepted sky treatment consumable from the existing selected-time lighting/semantic projection, with a narrow theme-neutral interface and a defined sky-palette authoring seam. Preserve Park appearance for identical inputs. Review ATM.2, OX-131/132/134, OX-LS.1/7; inventory relevant source ranges in scene planning and Park sky draw. Record the present Night, dawn/blue hour, sunrise/warm morning, daylight, sunset/warm evening, and dusk/blue hour transitions, blend ownership, and unavailable fallback.

**Implementation boundary:**

- Identify the current background sky renderer, gradient/stage input and artistic parameters. Reuse accepted values; no new clock/solar classifier, palette per weather symbol, or duplicated day/night state.
- Separate selected-time semantic/light input from bounded palette/gradient appearance parameters. Expose only parameters needed by Park and a minimal alternate proof, using existing declaration/capability mechanism where feasible.
- Keep the background underlay alpha/sky geometry and six lighting mode intent; do not recolor foreground plates or light emitters.
- Keep visibility/haze mapping in OX-ATM.6; name where it applies so no second attenuation is created. No provider, Sun/Moon/star artwork, lighting/shadow, cloud or UI change.

- Keep the palette a trusted runtime appearance profile; record existing precipitation wash and local Moon/city glow ownership. This is not an external pack change. Use the existing approved lighting contributions rather than calculating a second grade.

**Repo anchors:** SceneWeatherDecision; SelectedTimeLightingProjection; EnvironmentalLightingState.kt; AtmosphericScene.kt: SKY_UNDERLAY, BACKGROUND, drawSkyPalette, drawSelectedTimeLighting. Locate exact owning files/ranges at Gate 1.

**Depends on:** OX-ATM.7, OX-134.

**Exit:** One sky appearance route receives the accepted time/light state with bounded finite palette values and explicit unknown fallback. Matched Park day/twilight/night plus a source-derived missing input check preserve six-mode meaning, smooth selection, celestial visibility and existing clouds/readability. Existing non-Park route unchanged unless approved minimal parameter reuse is necessary. No competing source classifier or full-screen color wash.

**Timeline preservation:** Preserve the existing timeline and exact selected-time authority. Reuse valid evidence/source boundary for unchanged mechanics; any affected interaction is covered by the single approved verification sequence above, not a separate retest. `docs/SPECIFICATION.md` and `docs/OXYGEN_EXPERIENCE_SPECIFICATION.md` govern this requirement.

**Verification:** One installed palette transition at matched selected times, if appearance changed; inspect bounded palette and missing fallback. Reuse retained celestial/visibility evidence. Apply `AGENTS.md` and `docs/ROADMAP_SPECIFICATION.md`; no automated tests without owner authorization.

**Evidence:** Future `.codex/test-artifacts/<cycle-id>/` with README and raw artifacts; `.codex/history/<cycle-id>.md` and archived plan. The cycle plan specifies exact paths under shared contract; before/after source-valid installed captures at representative modes, input/parameter mapping and ownership table, approved scoped build/interaction checks. Unobserved states separately labeled.

**Slice board(s):** approved behavior `.codex/concepts/OX-SKY.1-sky-palette-behavior-board/` (DOT/SVG/PNG); approved UI artwork `.codex/concepts/OX-SKY.1-sky-palette-ui-board/` (matched actual captures).

**Context target:** 40–55%. If no adaptation is required, present evidence for owner disposition rather than inventing refactor.

### OX-SKY.2 — Prove coherent sky, celestial and visibility composition — DONE

**Owner sequencing decision (2026-12-24):** After OX-SKY.1 closed and published, the owner selected OX-SKY.2 as the sole global `NEXT` for cycle 235 Gate 1 planning. This selection does not approve the plan or authorize implementation.

**Objective/scope:** Validate the .1 sky capability with one existing-world/approved minimal fixture variation and prove the intended ownership boundary across OX-ATM.6 visibility, OX-LUN celestial treatments, and OX-LS light state. Make only bounded sky-composition fixes required by the proof.

**Implementation boundary:**

- Select one distinct authored palette profile within .1's finite contract; keep the existing scene selection independent of location/time/catalog. No production theme art yet.
- Verify background sky, stars, Sun/Moon and accepted glow remain under their existing owners. Missing solar/lunar evidence retains accepted fallback; never move celestial objects or fabricate visibility to obtain a screenshot.
- Confirm that haze affects only its approved depths, clouds preserve their role/occlusion and Park top 40% restriction, and sky changes do not grade data or world receiver surfaces.
- Verify that changing palette/profile produces no stale cached colors after scrub or world switch; use accepted cache strategy, not another renderer.

- Use a trusted in-app alternate palette fixture, not a new external pack. Record the exact finite appearance fields that PACK.1 can expose or retain as app-owned defaults; no new public schema here.

**Repo anchors:** AtmosphericScene.kt: drawSkyPalette, drawUrbanParkCityGlow, drawCityStars; prior Moon and SKY.1 profile owners. Locate exact owning files/ranges at Gate 1.

**Depends on:** OX-SKY.1, OX-LUN.10.

**Exit:** Representative installed day/twilight/night Park captures plus a bounded profile/world comparison demonstrate accepted sky appearance, seamless transitions, preserved celestial/cloud order and no duplicate haze. A missing-input case is explicitly evidenced or dispositioned. Existing forecast, interaction and resource behavior remain within Gate 1 accepted scope; no new mandatory pack capability without compatibility rejection/fallback. Record the trusted runtime profile and exact public authoring candidates for PACK.1; actual external validation/activation is owned by PACK/RUN.

**Timeline preservation:** Preserve the existing timeline and exact selected-time authority. Reuse valid evidence/source boundary for unchanged mechanics; any affected interaction is covered by the single approved verification sequence above, not a separate retest. `docs/SPECIFICATION.md` and `docs/OXYGEN_EXPERIENCE_SPECIFICATION.md` govern this requirement.

**Verification:** One matched alternate-profile versus Park comparison with a single selected-time change or switch sufficient to show shared profile ownership; cite unchanged sky/celestial/haze contracts. Apply `AGENTS.md` and `docs/ROADMAP_SPECIFICATION.md`; no automated tests without owner authorization.

**Evidence:** Future `.codex/test-artifacts/<cycle-id>/` with README and raw artifacts; `.codex/history/<cycle-id>.md` and archived plan. Actual matched device captures and source/owner mapping, reverse scrub and switch/return outcomes, bounded resource inventory; history and plan by actual cycle.

**Slice board(s):** pending behavior `.codex/concepts/OX-SKY.2-sky-composition-behavior-board/`; UI artwork `.codex/concepts/OX-SKY.2-sky-composition-ui-board/`.

**Context target:** 45–60%.

**Deferred:** sky-scattering simulation, star catalog/astronomy redesign, optical depth inference, aurora/storm art, palette editor, and new theme artwork. No separate celestial implementation roadmap absent an evidence-backed gap.

### OX-WORLD — Physical World

**Workstream outcome:** Registered plane geometry, eligible receiver resources, and one alternate in-app trusted fixture.

### OX-WORLD.1 — Stabilize registered world plane geometry — DONE

**Owner sequencing decision (2026-12-24):** The owner selected OX-WORLD.1 as the sole global `NEXT` slice for cycle 236 Gate 1 planning. This selects the bounded plan work and does not approve implementation.

**Objective/scope:** Establish explicit reusable registered plane/anchor geometry with one accepted viewport transform, preserving existing Park arrangement and source alpha. The result is an inspectable runtime contract, not a new set of art or a universal graph.

**Depends on:** OX-LS.7, OX-111D.

**Implementation boundary:**
- Inventory actual Background, Middleground, Foreground source dimensions, canvas, alpha bounds, horizon, masks and representative location/mural/fixture anchors. Confirm source-pixel versus normalized geometry and correspondence to the existing transform.
- Reuse `ScenePlaneStack.centerCropTransform` and `ScenePlaneTransform`; do not introduce a second scaling/cropping system. Preserve the three required planes. Optional *roles* may be omitted only by an explicit local contract; optional physical planes would require separately approved behavior. Reject invalid or misregistered required geometry rather than silently stretch it.
- Expose only the minimal typed runtime descriptor/helper that the Park and one future alternate world can consume. Keep :scene-core independent of app, forecast and named worlds. Record exact registration convention for mask and information owners.
- No pack manifest/installer change, art substitution, parallax/camera, broad renderer refactor, weather changes, relocation of accepted data surfaces, or timeline implementation change.

**Repo anchors:** OX-34/35, OX-99, OX-111A–D, OX-114/115, OX-LS.2; `scene-core/.../ScenePlaneStack.kt`, `SceneDescription.kt`, `ScenePaintedDataSurface.kt`; `CatalogUrbanParkScene` resource and transform seam in `app/.../ui/AtmosphericScene.kt`.

**Exit:** A source-linked registration contract states actual required planes, dimensions, coordinate and crop conventions, valid/invalid bounds and optional-role behavior. Reused geometry reproduces the accepted Park anchor alignment, alpha and scene order under approved viewport examples. Existing lights/mural, sky band and horizon stay registered, no timeline relayout, input interception or regression. A malformed required geometry example is rejected or dispositioned by the exact existing boundary; no unsupported optional plane claim.

**Verification:** Inspect actual registration/geometry and one matched installed comparison proving preserved Park anchor alignment, alpha, crop, and scene order under the shared transform; reuse valid timeline evidence unless its interaction seam was changed. Apply `AGENTS.md` and `docs/ROADMAP_SPECIFICATION.md`; no automated tests without owner authorization.

**Evidence:** Cycle 236 [README](../.codex/test-artifacts/236-ox-world1-registered-plane-geometry/README.md), [source registration table](../.codex/test-artifacts/236-ox-world1-registered-plane-geometry/source-registration-table.md), matched installed Phoenix Sunny and bright-Moon captures with metadata and UI hierarchies, [prepared closeout](../.codex/history/236-ox-world1-registered-plane-geometry.md), and [archived plan](../.codex/history/plans/236-ox-world1-registered-plane-geometry.md). The installed comparison and source review passed; automated tests were not authorized or run.

**Slice board(s):** Gate 2 approved [behavior board](../.codex/test-artifacts/236-ox-world1-registered-plane-geometry/behavior-board.md) and [UI artwork board](../.codex/test-artifacts/236-ox-world1-registered-plane-geometry/ui-artwork-board.md), using actual matched baseline and candidate captures.

**Publication:** Gate 3 owner approval is recorded in commit `68b9c64b44209cc1c449947487b9393b5d0c94f2` (`feat(scene): enforce registered Park plane geometry`) with cycle, owner, date, remote, and branch trailers. A fresh `git ls-remote origin refs/heads/main` returned that exact commit on 2026-12-24. OX-WORLD.1 is published. The committed closeout and archived plan retain their earlier prepublication checkpoint as historical records.

**Context target:** 45–60%. Target geometry and relevant current assets only. Handoff exact role/transform contracts and registration checks.

### OX-WORLD.2 — Declare neutral plate eligibility and registered receiver resources — DONE

**Owner sequencing decision (2026-12-24):** The owner selected OX-WORLD.2 as the sole `NEXT` slice for cycle 237 Gate 1 planning. Cycle 236 publication is verified above. This selection does not grant Gate 1 approval or implementation authorization.

**Objective/scope:** Make the accepted OX-LS grade, directional responses, local emitters and limited shadow receiver/caster operations reusable by a scene-local declaration. Prove one registered existing Park receiver and a noneligible role, without expanding lighting coverage or external pack validation.

**Depends on:** OX-WORLD.1, OX-LS.7.

**Implementation boundary:**
- Inspect actual accepted OX-LS.2/.3/.4/.5/.6 ownership and limits. Identify one walkway/ground or wall receiver, associated aligned mask/alpha and eligible source contribution. Retain the approved caster/receiver limits and local fixture geometry (e.g. current Park streetlamp and wall sconce declarations).
- Declare minimal internal runtime resources/role, stable anchor, dimensions, receiver eligibility and explicit exclusions. Keep image decode/asset reference concerns out of pure lighting decision; reuse `drawScenePlaneWithGrade`, `drawScenePlaneDirectionalResponse`, `drawScenePlaneLocalEmitter` and accepted shadow helper. No new solar/lunar policy or duplicated full-viewport gradation.
- Required missing/invalid resource is a safe local candidate failure; optional nonreceiver/no mask behavior is explicit. Protect transparent pixels, noneligible surfaces, data glyphs and other scene depths. Resource paths can stay trusted app-owned for this proof; do not claim external manifest ingestion.
- Record finite source/decoded geometry cost and handed-off budget inputs; no arbitrary new universal maximum. Exclude external manifest/validator/install changes (OX-PACK/RUN), broader lighting, water/weather surfaces or reauthoring all Park artwork.

**Repo anchors:** `EnvironmentalLightingState.kt`, `UrbanParkArtificialEmitter.kt`, `UrbanParkSolarReceiver`/accepted lunar/shadow response owners; `scene-core/.../ScenePlaneDirectionalResponse.kt`, `ScenePlaneStack.kt`; Park physical plane branches and masks in `AtmosphericScene.kt`.

**Exit:** One registered receiver consumes accepted source-aware light/shadow through the internal declaration only on eligible pixels. Nonreceiver, transparent areas and protected information remain unchanged; invalid/missing required resource rejects before drawing a partial world. Prior Park approved source response and geometry remain visually coherent, no duplicate grading/shadow, precise selected-time readout and timeline UI/interaction intact. Document internal runtime descriptor and unimplemented pack boundary explicitly.

**Verification:** Matched installed baseline/candidate pairs for one Sun-eligible walkway state and one state without an eligible natural directional response. Check mask alignment and alpha in the eligible pair; check the unchanged plane grade and fixed contact shadows in the no-response pair. Source-check Background exclusion and invalid required-resource rejection; record actual dimensions and decoded estimates. Apply `AGENTS.md` and `docs/ROADMAP_SPECIFICATION.md`; no automated tests without owner authorization.

**Evidence:** Future `.codex/test-artifacts/<cycle-id>/`: receiver/source/mask/anchor table, actual before/after and noneligible/negative disposition, actual resource limits and evidence limitations, README; `.codex/history/<cycle-id>.md` and archived plan.

**Slice board(s):** Behavior and UI artwork pending, `.codex/concepts/OX-WORLD.2-receiver-eligibility/`.

**Context target:** 50–60%. Read accepted receivers and one target draw branch. Handoff exact typed resource/receiver inputs, registration and source eligibility.

### OX-WORLD.3 — Prove theme-independent physical world composition — DONE

**Owner sequencing decision (2026-12-25):** The owner selected OX-WORLD.3 as the next slice and requested Gate 1 planning. OX-WORLD.2, OX-SKY.2, and OX-ATM.7 are DONE. This selection authorizes plan preparation; implementation requires explicit approval of the bounded Gate 1 plan.

**Objective/scope:** Use one small trusted in-app alternate world/fixture of authorized existing art to prove that the registered plane, receiver and sky/atmospheric roles can use the existing shared drawing operations without Park-specific resource IDs or a separate weather renderer. This is the runtime proof consumed by later pack definition/activation, not the original Atmosphere theme.

**Depends on:** OX-WORLD.2, OX-SKY.2, OX-ATM.7.

**Implementation boundary:**
- Reuse `:scene-core` runner and existing shared scene entry machinery. Define the minimal trusted world construction seam: required neutral registered planes, one eligible receiver, approved bounded sky profile and app-owned celestial/cloud/precipitation/haze defaults as applicable to the fixture. Share the accepted typed selected-time/light response; do not reimplement Park cloud, fog, rain, snow or light decisions.
- Isolate remaining Park-specific resource IDs and artwork anchors from the reusable operation where necessary for this concrete alternate consumer. Keep Park and existing worlds' exact routes and public facts intact. Do not convert all old worlds or create an arbitrary renderer graph. A single small fixture is sufficient, with explicit capability/retained omissions; if a fundamental runtime dependency prevents reuse, stop for owner-reconciled scope before adding another renderer.
- Resolve role order and fallback locally before draw using trusted app-owned declarations. Reuse existing scene selection or an authorized comparison route that does not change user controls. No external file schema, pack version change, install/release resolver or full new artwork. OX-PACK and OX-RUN own those milestones.
- Inventory per-role source/art dimensions, known required versus optional behavior, expected budget, actual interface and candidate ownership. Record which default sky/celestial/atmosphere capabilities apply to any composed world without authored pack fields; which minimal asset/parameter fields must be declared publicly later.

**Repo anchors:** OX-111A–D shared scene-core, OX-19 world independence, `SceneDescription.kt`, `ScenePlaneStack.kt`, `FirstCityComposition.kt`, `UrbanParkComposition.kt`, `AtmosphericScene.kt` targeted active-world paths; `CatalogTimeLabScreen.kt` only approved consumer seam; accepted OX-ATM/SKY/WORLD handoffs.

**Exit:** An actual installed, explicitly trusted in-app alternate fixture shows registered world art and one eligible lighting receiver using shared accepted state/operations, and a distinct accepted sky profile; representative same-time scene comparisons show inherited relevant celestial and atmosphere role behavior without duplicate renderer or Park resource dependence in shared code. Source trace names exact which supported common roles are demonstrated, unobserved or retained. Missing/unsupported required fixture input fails without half drawing. Park and existing mode/selected time, location/catalog, facts, responsiveness, gestures and readout remain unchanged. Actual resource inventory/checked estimates and precise public-declaration needs delivered to OX-PACK. Do not claim independently installed content or release pack readiness.

**Verification:** One installed trusted alternate fixture compared with Park at matched time; trace capability registration and no theme-specific shared dependency. Reuse predecessor weather/lighting checks. Apply `AGENTS.md` and `docs/ROADMAP_SPECIFICATION.md`; no automated tests without owner authorization.

**Evidence:** Future `.codex/test-artifacts/<cycle-id>/`: internal declaration sample and ownership table, actual capture set and source metadata, required/optional role disposition, capability/public-fields handoff for OX-PACK.1, resource ledger and limitations, README; `.codex/history/<cycle-id>.md` and archived plan.

**Slice board(s):** Behavior and UI artwork pending, `.codex/concepts/OX-WORLD.3-trusted-world-composition/`; contrast runtime fixture proof with future pack path.

**Context target:** 55–65%. Read only relevant accepted interfaces and minimal fixture path. If shared atmosphere integration forces substantial renderer surgery, ask for a narrower new roadmap; do not stretch the scope.

### OX-PACK — Scene Pack Definition

**Workstream outcome:** Versioned additive contract, deterministic archive, strict decoding and admission, and an actual validated fixture.

### OX-PACK.1 — Define the versioned multi-plane manifest and public capability policy — DONE

**Owner sequencing decision (2026-12-26):** After OX-WORLD.3 closed and the listed dependencies were confirmed DONE, the owner selected OX-PACK.1 as the sole next slice for planning and implementation through the three-gate workflow. This selection authorizes Gate 1 planning; implementation requires explicit approval of the bounded plan. Automated tests are not authorized by this selection.

**Outcome:** Published the design-time manifest v3, renderer policy 2, fixture example, legacy compatibility/resource documentation, and approved behavior board. The existing v2/policy-1 contract is unchanged; no runtime v3 implementation or timeline behavior was added. `registered-multi-plane` remains unavailable until RUN.3 proves the trusted mapping.

**Evidence:** `.codex/history/239-ox-pack1-versioned-multiplane-contract.md`; archived plan `.codex/history/plans/239-ox-pack1-versioned-multiplane-contract.md`; `.codex/concepts/OX-PACK.1-versioned-contract/behavior-board.md`, `.svg`, and `.png`; published contract `docs/SCENE_PACK_MANIFEST_V3.md` and example `docs/scene-pack-examples/multi-plane-fixture-v3.json`.

**Objective/scope:** Adopt a closed, versioned, data-only definition and finite resource contract for the minimal OX-WORLD.3 multi-plane fixture. Decide exact new schema and policy identifiers, supported capability/parameter meanings and legacy compatibility without changing runtime behavior.

**Depends on:** OX-WORLD.3, OX-20, OX-52, OX-53.

**Implementation boundary:**
- Compare `docs/SCENE_PACK_MANIFEST_V2.md`, `SCENE_PACK_RENDERER_COMPATIBILITY.md`, `SCENE_PACK_ASSET_REFERENCES.md`, `SCENE_PACK_RESOURCE_VALIDATION.md` and actual builder/decoder. Keep v2/policy v1 existing shape, one-capability/one-asset limits and identities unchanged; no reinterpretation as the new format.
- Define a new closed schema with version and world identity, known public capability IDs/versions, required vs explicitly policy-approved optional roles, typed bounded parameters, asset IDs/relative paths/media type/digest and registration metadata where proved necessary. Required three planes and one registered eligible receiver/mask set are minimum real inputs; approved sky-profile parameters and trusted app-default atmosphere are not executable behavior. Name coordinate/alpha conventions from WORLD.1/.2, required geometry/dimensions, defaults and omissions.
- Define exact version dispatch/rejection, closed fields, no duplicates, ambiguous role or conflicting reference, safe handling of unknown/unrecognized required and optional declarations, and validation ownership (decoder vs archive validator vs candidate admission). Missing required resource or malformed declared asset rejects; optional absence is permitted only when explicit and safe in known policy. No wildcard optional arbitrary unknown fields.
- Set finite preliminary encoded/decoded/role/archive count and bounds contract based on actual fixture dimensions and historical budgets; label proposed limits and methodology. Separate archive, decoded pixel estimate and runtime peak budgets to be validated in PACK.5/RUN.2/5; no arbitrary increase of legacy caps.
- Document extension policy: new public capability only for current proven trusted consumer; versioned schema/policy evolution and backward compatibility disposition; no pre-registering future water/frost/data types on speculation. No executable scripts/shaders/URLs/fetch, theme-defined weather/time selection, broad asset ecosystem, installer, decoder or renderer implementation.

**Repo anchors:** `docs/SCENE_PACK_MANIFEST_V2.md`, `SCENE_PACK_RENDERER_COMPATIBILITY.md`, `SCENE_PACK_RESOURCE_VALIDATION.md`, existing v2 examples, `ScenePackManifestDecoder.kt`, `scripts/build_scene_pack.py`, OX-WORLD.3 handoff.

**Exit:** Owner-approved public contract with exact schema/policy versions, field shapes/ranges and cross-reference rules, compact representative multi-plane manifest example using actual fixture resources (example not activated), valid/invalid/optional disposition table, legacy v2 compatibility policy and explicit fixture-derived provisional bounds. Each declaration maps to a proven runtime consumer or a named mandatory blocker; no unowned capability or claim of implemented parser. Source/diff proof confirms no timeline or production rendering changes.

**Verification:** Review the actual manifest example and finite version/capability/role/range policy against WORLD contract; source/document inspection only, no runtime or repeated tests. Apply `AGENTS.md` and `docs/ROADMAP_SPECIFICATION.md`; no automated tests without owner authorization.

**Evidence:** Future `.codex/test-artifacts/<cycle-id>/`: approved contract, schema/registry matrix, sample manifest and resource provenance/size table, legacy compatibility and budget rationale, README; `.codex/history/<cycle-id>.md` and archived plan.

**Slice board(s):** Behavior pending, `.codex/concepts/OX-PACK.1-versioned-contract/`; data ownership/version/rejection flow. UI artwork not applicable unless visible scope is separately approved.

**Context target:** 45–60%. Read relevant contracts and WORLD handoff, not entire app. Hand off exact versioned contract and bounded fixture to PACK.2/.3.

### OX-PACK.2 — Build deterministic non-executable multi-asset archives — DONE

**Owner sequencing decision (2026-12-26):** After OX-PACK.1 closed and OX-30 and OX-54 were confirmed DONE, the owner selected OX-PACK.2 as the next slice for planning and implementation through the three-gate workflow. This selection authorizes Gate 1 planning; implementation requires explicit approval of the bounded plan. Automated tests were not authorized by this selection.

**Objective/scope:** Extend the existing developer-facing builder to produce the approved new version's deterministic archive from one declared source manifest and its authorized registered assets; preserve the legacy v2 build contract. No runtime decode, validation/installation or app rendering changes.

**Depends on:** OX-PACK.1, OX-30, OX-54.

**Implementation boundary:**
- Adapt the existing `scripts/build_scene_pack.py` version dispatch, input contract and documented invocation; reuse the accepted classic ZIP/container format unless the new approved contract explicitly changes it. Legacy v2 examples and behavior unchanged.
- Read only root-confined declared paths; verify actual media type/dimensions/digest using the approved build-time checks; stable ordering and reproducible metadata/content identity. Reject path escapes, symlinks/unsupported file types, duplicate IDs/paths, mismatched/missing required asset, undeclared payload and finite-budget violation. No implicit remote downloads or resource discovery.
- Produce one actual minimal multi-plane fixture archive plus manifest/asset inventory and deterministic rebuild evidence. Ensure output is not treated as validated/installed; runtime validator remains independent (untrusted pack may bypass builder). No application code or new user-facing import mechanism.
- Separate version-specific validation rules; do not change policy v1. Build CLI uses only supported declared file format, no theme executable payload. Do not build final Atmosphere artwork.

**Repo anchors:** `scripts/build_scene_pack.py`, `docs/SCENE_PACK_BUILDER.md`, v2 examples and PACK.1 contract.

**Exit:** Approved reproducible invocation builds the new version fixture from real declared resources; two identical authorized builds have identical expected bytes/digests or an explicitly contract-approved reproducibility criterion, and manifest contents/order match contract. Legacy supported v2 invocation retains its established result; approved invalid input produces clear bounded rejection, no partial success archive. No change to timeline/application code. New pack remains a build artifact, not claimed decoder-valid yet.

**Verification:** One bounded reproducibility proof (two builds are necessary only to establish archive determinism), inspect member/hash inventory and existing compatibility evidence; one risk-selected invalid input if required to prove the changed builder contract. Apply `AGENTS.md` and `docs/ROADMAP_SPECIFICATION.md`; no automated tests without owner authorization.

**Outcome:** The local builder produces reproducible, data-only v3 ZIP archives from the approved four-PNG fixture while preserving the v2 baseline path and identity. Oversized top-level v2 signatures route immediately through the existing v2 validator. The archive remains a build artifact and is not runtime-validated, installed, trusted, or activated.

**Evidence:** `.codex/test-artifacts/240-ox-pack2-deterministic-builder/README.md`; prepared closeout `.codex/history/240-ox-pack2-deterministic-builder.md`; archived plan `.codex/history/plans/240-ox-pack2-deterministic-builder.md`; builder guide `docs/SCENE_PACK_BUILDER.md`. Gate 3 publication is pending; the prepared closeout does not establish publication. Preserve the approved fixture source path for subsequent leaves.

**Slice board(s) — Behavior:** Owner approved the package on 2026-12-26: `.codex/test-artifacts/240-ox-pack2-deterministic-builder/README.md`, `behavior-board.dot`, and `behavior-board.svg`. It governs exact version dispatch, v2 compatibility, bounded v3 source admission, rejection, and deterministic archive output. No additional constraints were stated. UI artwork does not apply because no visible app behavior changed.

**Context target:** 40–55%. Read builder's targeted parsing/ZIP functions and contract only. Hand off actual artifact identity and exact command.

### OX-PACK.3 — Decode versioned manifest declarations strictly — DONE

**Owner sequencing decision (2026-12-26):** The owner selected OX-PACK.3 as the next slice and requested Gate 1 planning. OX-PACK.1 and OX-26 are DONE. This selection authorizes plan preparation; implementation and automated tests require explicit approval in the bounded Gate 1 plan.

**Objective/scope:** Add strict typed decoding for the approved version while retaining v2 semantics and bounded failures. Produce validated manifest structure, not resource validation or an active scene.

**Depends on:** OX-PACK.1, OX-26.

**Implementation boundary:**
- Reuse `ScenePackManifestDecoder` and its accepted strict parser/failure result model; explicit version dispatch before interpretation. Preserve v2 exact accepted fields/values and rejection behavior; do not reinterpret unknown versions or silently map them to another registry.
- Decode new closed schema into an immutable, version-aware bounded declaration. Validate exact fields/types, ranges, finite values, known required IDs, declared optional policy, role/asset reference identity and unique/conflict rules. Keep decoder independent of ZIP IO/bitmap decode; geometry/ref constraints knowable from metadata only here, actual bytes checked in PACK.4.
- Reject malformed JSON, duplicate keys, unsafe/noncanonical references, excess counts/lengths, invalid version/capability/parameter combinations and out-of-bounds declared geometry according to contract. No partially accepted manifest or exception leakage. Optional unsupported role handling only as explicitly registered; preserve exact reason.
- No renderer compilation, source/provider access, installer or timeline changes. Use PACK.2 output if published by execution order; decode versioned fixture separately from actual archive/asset admission.

**Repo anchors:** `app/.../data/scenepack/ScenePackManifestDecoder.kt`, `docs/SCENE_PACK_MANIFEST_DECODER.md`, PACK.1 schema and public capability policy, existing decoder results.

**Exit:** New manifest fixture decodes to exact typed declarations with documented bounded reasons on representative invalid cases. v2 sentinel accepts same valid declaration and rejects unsupported version/shape according to existing contract; no unknown capability accepted by permissive fallback. No resource decode, installation, arbitrary code or timeline modification. Handoff exact accepted declaration representation and compatibility cases.

**Verification:** One valid new-version decode and one representative changed rejection path; inspect all required checks and unchanged legacy routing by source. Reuse existing v2 proof if inputs unchanged. Apply `AGENTS.md` and `docs/ROADMAP_SPECIFICATION.md`; no automated tests without owner authorization.

**Evidence:** Future `.codex/test-artifacts/<cycle-id>/`: typed acceptance/rejection examples with version/capability, bounded reason and actual command/fixture result, README; `.codex/history/<cycle-id>.md` and archived plan.

**Slice board(s):** Behavior pending, `.codex/concepts/OX-PACK.3-versioned-decoder/`; decoder acceptance state machine and legacy version boundary. No UI artwork.

**Context target:** 45–60%. Target decoder paths and approved schema, not runtime scene code.

### OX-PACK.4 — Validate multi-resource archive identity and finite admission — DONE

**Owner sequencing decision (2026-12-27):** After OX-PACK.3 closed and its publication was verified, the owner selected OX-PACK.4 as the sole NEXT slice for Gate 1 planning. After review, the owner explicitly approved the final Gate 1 plan and its exact focused verification command and directed implementation to begin. OX-PACK.4 completed and its approved publication was verified on `origin/main` as `49cf513886820f3768251cea72f75387a03ef05c`; OX-PACK.5 remains planned and unstarted.

**Objective/scope:** Extend existing archive/resource validation to admit all declared resources for a new version atomically or reject the candidate. Keep v2 acceptance/limits, content trust and validator/installer boundary intact.

**Depends on:** OX-PACK.2, OX-PACK.3, OX-91.

**Implementation boundary:**
- Reuse `ScenePackResourceValidator` archive/member checks and versioned typed manifest result; require exact root manifest and declared canonical resource member set, enforce confinement, unique members, supported file/container modes, no undeclared payload, no path traversal/symlink/encrypted or unsupported archive variants per approved profile.
- Apply version-specific per-member, aggregate, manifest, entry, path and size bounds before expensive allocation; enforce actual bytes read and checked safe arithmetic. Validate PNG container/media, nonzero bounded dimensions, supported format, actual digest plus manifest registration metadata agreement. Add bounded pixel/decoded-estimate admission inputs from contract; no actual renderer bitmap decode in validator.
- Validate required role/mask/asset relationships as known from decoded metadata and actual PNG headers; declared malformed/missing asset is rejection, explicitly optional absent role is omitted only when applicable registered policy says so. No partially usable resources. Immutable validated complete resource set with version/identity and bounded rejection reason; retain old v2 content identity semantics.
- Keep installer/runtime candidate load separate. Add only the installer compatibility branch required for the new validator result type: reject v3 before writes with its prior external reason. Do not widen legacy v2 caps or loosen validation to make a fixture pass. No timeline, forecast, UI selection or new pack import code.

**Repo anchors:** `app/.../data/scenepack/ScenePackResourceValidator.kt`, PACK.3 accepted typed declaration, PACK.2 fixture/build evidence, `docs/SCENE_PACK_RESOURCE_VALIDATION.md`, legacy OX-91 limits.

**Exit:** Actual approved multi-resource fixture is accepted as one complete validated declaration/resource set with stable identity; representative invalid member/digest/dimension/budget/missing-required cases reject whole candidate with bounded reason; legacy v2 sentinel retains previous acceptance/limits. Declared assets align with required role geometry at admission boundary; no partial install/activate, bitmap decode or application timeline changes. Record exact enforced thresholds and version ownership.

**Verification:** One valid archive and representative newly changed trust-boundary rejection(s) selected at Gate 1; source-check remaining digest/path/dimension/aggregate bounds. No broad fuzzing or repeated legacy matrix. Apply `AGENTS.md` and `docs/ROADMAP_SPECIFICATION.md`; no automated tests without owner authorization.

**Evidence:** Future `.codex/test-artifacts/<cycle-id>/`: valid archive identity/resource set, negative-case dispositions, byte/pixel/bounds table, legacy sentinel, README; `.codex/history/<cycle-id>.md` and archived plan.

**Slice board(s):** Gate 2 approved behavior evidence is recorded in `.codex/test-artifacts/242-ox-pack4-multiresource-validation/` with editable DOT and rendered SVG/PNG. No UI artwork applies.

**Context target:** 55–65%. Read targeted central-directory/member/PNG validation and typed decoder handoff. Do not extend installer storage or candidate load here.

### OX-PACK.5 — Accept actual registered fixture and definition budgets — DONE

**Owner sequencing decision (2026-12-27):** After OX-PACK.4 and OX-WORLD.3 were confirmed DONE, the owner approved the final OX-PACK.5 Gate 1 plan and its exact fixture-build, archive-comparison, focused-validator-test, and bounded inventory verification. At that Gate 1 decision, Cycle 243 was ACTIVE; Gate 2 documentation approval and Gate 3 publication were pending.

**Gate 2 owner decision (2026-12-27):** The owner approved the complete nine-file behavior/documentation package after implementation and verification. Its exact fingerprints are recorded in `.codex/plans/243-ox-pack5-definition-acceptance.md`. Cycle 243 is at PUBLISH; Gate 3 publication approval remains pending.

**Objective/scope:** Close definition work with one reproducible actual multi-plane archive that passes the independently built/decoded/validated contract, has matching geometry/resources, and carries a bounded admission/budget handoff for OX-RUN. No installation, release UI, rendering or final theme artwork.

**Depends on:** OX-PACK.4, OX-WORLD.3.

**Implementation boundary:**
- Bring together existing PACK.1–4 actual evidence by reference; run only targeted approved end-to-end build→decode→validate fixture comparison. Confirm required three plane geometry, registered receiver/mask, version/public role, sky profile and app-owned default list against the trusted WORLD.3 proof; no speculative additional role.
- Record actual stored archive/declared resource bytes, dimensions/pixel count, computed decode estimates and registration. Compare to approved limits. Account for old/current candidate overlap in RUN admission estimates; these are not measured process memory or frame timing. No profiling requirement in PACK. Example reference Park matte 887×1774 is ~6 MiB decoded ARGB_8888; old 8 MiB single-candidate cap cannot be copied to three full planes. Measure actual fixture resources, no arbitrary cap raising.
- Verify legacy v2 sample remains accepted under old policies, plus one relevant failure boundary no partial result. If resource target fails, revise approved fixture or return to owner; do not bypass digest/budget checks. Limit fixes to definition defects already in approved scope.
- Deliver compact external manifest authoring notes, version/capability/status matrix and validated resource-set interface for RUN.1; mark runtime-only, default-app-owned, validated-but-not-activated and unsupported roles distinctly. No installation or running app claim; established timeline unchanged.

**Repo anchors:** PACK.1–4 published handoffs, WORLD.1–3 notation/fixture; existing builder, decoder, validator; prior legacy `OlivePackCandidate.kt` cap as comparison, not new budget.

**Exit:** One exact reproducible new-version archive, complete validated resource set and actual bounded geometry/byte inventory are accepted under the defined public policy; legacy proof remains valid; specific rejection behavior evidenced. Public authoring and actual archive/estimated decoded limits distinguish contract from runtime requirements. No unowned field, unsupported declaration or partial acceptance; accepted handoff names precise files/interfaces and thresholds for runtime loading and actual release acceptance. No theme installation/activation is claimed.

**Verification:** Verify exact fixture hash and actual resource/geometry ledger; reference unchanged PACK.2–4 build/decode/validation and rejection results. Rerun only a changed input needed to establish this exact accepted archive. Apply `AGENTS.md` and `docs/ROADMAP_SPECIFICATION.md`; no automated tests without owner authorization.

**Evidence:** Future `.codex/test-artifacts/<cycle-id>/`: reproducible fixture/archive identity and inventory, versioned capability/registration/budget ledger, exact executed results, legacy/reject comparison and limitations, README; `.codex/history/<cycle-id>.md` and archived plan.

**Slice board(s):** The behavior documentation package was approved by the owner at Gate 2 on 2026-12-27: `.codex/test-artifacts/243-ox-pack5-definition-acceptance/behavior-board.dot`, `.svg`, and `.png`, with the complete package and fingerprints recorded in `.codex/plans/243-ox-pack5-definition-acceptance.md`. UI artwork is not applicable: no visible behavior changes, and existing WORLD.3 installed evidence is referenced with its limits.

**Context target:** 45–60%. Read compact handoffs and one fixture, no broad verification. If definition cannot be accepted within scope, pause rather than report pack readiness.

### OX-RUN — Scene Pack Runtime

**Workstream outcome:** Atomic generation, bounded candidate ownership, trusted construction, production local activation and recovery, and an independent release fixture.

### OX-RUN.1 — Install validated multi-resource generations atomically — DONE

**Owner sequencing decision (2026-12-27):** The owner selected OX-RUN.1 as the sole next slice for Gate 1 planning. This selection does not approve implementation or automated tests.

**Owner Gate 1 approval (2026-12-27):** The owner approved cycle `244-ox-run1-atomic-multiresource-install`; OX-RUN.1 is active, and its implementation and authorized focused verification are complete. The cycle is at DOCUMENT with Gate 2 approval pending.

**Objective/scope:** Extend existing app-managed local installer/persistence to stage and commit a complete validated multi-resource generation without exposing a half-installed pack. Keep old v2 generation compatibility and failure recovery for its supported route. No renderer load, release selection UI or new import interface in this slice.

**Depends on:** OX-PACK.5, OX-57, OX-58.

**Implementation boundary:**
- Trace `ScenePackInstaller`, `ScenePackCurrentGeneration`, persisted record/current generation pointer and `InstalledThemeCatalog`. Use immutable validated declaration/resource-set interface from PACK.4/.5. Reuse staging, atomic promotion, registration and content identity, app-owned root/path confinement; only bounded multi-resource record and resolver extension needed.
- Stage the whole required set and validated manifest identity/version; verify persisted per-resource references/digests before returning a current generation. Carry explicit supported optional omission; never register an incomplete candidate. Avoid mutable external references after installation.
- Preserve v2 existing record/read path and accepted compatibility semantics; if versioned record is required define explicit discriminator and recovery without rewriting old data in place. Keep existing valid generation when failure occurs; cleanup staged incomplete data under existing policy. Corrupt/missing generation resolves bounded rejection/unavailability and safe prior catalog behavior.
- Approve finite staged disk/path/resource budgets from PACK, no unbounded unpack, directory traversal or partial pointer. Use authorized local proof/staging route, not final release import. No payment/store/network/download, renderer decoding, theme chooser, timeline or weather changes.

**Repo anchors:** `app/.../data/scenepack/ScenePackInstaller.kt`, `InstalledThemeCatalog.kt`, existing `ScenePackInstallRecordCodec`, `ScenePackCurrentGeneration`, `docs/SCENE_PACK_INSTALLATION.md`, `docs/INSTALLED_THEME_CATALOG.md`, PACK.4/.5 accepted result.

**Exit:** Approved actual multi-resource fixture installs into one complete validated current generation with correct immutable manifest/resource identity and explicit compatibility catalog entry. Read/relaunch of record resolves that same valid set through existing trusted boundary; representative failed/missing/corrupt candidate does not replace prior good generation or expose partial assets. Existing v2 supported local path and legacy record remain compatible. No renderer activation or timeline/UI changes. Document bounded disk/staging/rollback and exact runtime load input.

**Verification:** One actual generation installation and representative staged failure/rollback; inspect pointer/record and unchanged legacy route. No release UI checks or broad recovery matrix. Apply `AGENTS.md` and `docs/ROADMAP_SPECIFICATION.md`; no automated tests without owner authorization.

**Evidence:** Future `.codex/test-artifacts/<cycle-id>/`: fixture identity, generation/record/resource inventory, staged failure/recovery outcome, legacy record disposition, finite storage cost and README; `.codex/history/<cycle-id>.md` and archived plan.

**Slice board(s):** Behavior pending, `.codex/concepts/OX-RUN.1-atomic-multi-resource-install/`; stage→verify→commit pointer/rollback. No UI artwork unless visible behavior separately in scope.

**Context target:** 50–65%. Read targeted installer and record/pointer paths; do not modify chooser or resource decode. If recovery format migration is too large, owner replan.

### OX-RUN.2 — Load bounded world candidates and manage resource ownership — DONE

**Owner sequencing decision (2026-12-27):** The owner selected OX-RUN.2 as the next slice and requested Gate 1 preparation. Cycle 244 publication was verified at `1a3d6742cf8241ebb77f84c87c91aaa8104bf133` on `origin/main`. This authorizes planning only; implementation and proposed automated verification await explicit Gate 1 approval.

**Cycle 245 implementation outcome (2026-12-27; Gate 2 approved):** The owner approved the bounded candidate plan at Gate 1, including the 96 MiB accounting ceiling and focused unit/build/device route. The v3 candidate loader, immutable resolver size metadata, explicit bitmap owner, and debug-only real-install proof are implemented. The focused candidate suite reports 9 passed tests; the debug build and Pixel 3 XL proof passed. The actual fixture accounted peaks were 40,352,820 B cold and 65,529,428 B with the prior candidate retained. The owner approved the complete 16-artifact runtime contract, behavior board, and evidence package at Gate 2. OX-RUN.2 is DONE; Gate 3 publication remains pending.

**Objective/scope:** Load one validated installed multi-resource generation into an all-required-ready immutable runtime candidate, with checked resource budget and safe old/new resource ownership. Preserve actual existing v2 canopy path. Do not activate world or change release UI.

**Depends on:** OX-RUN.1, OX-55, OX-60.

**Implementation boundary:**
- Reuse `FirstCityCanopyCandidateLoader`'s bounded admission, background decode and complete-candidate concept, but do not force multi-plane world into the single-image candidate type. Introduce minimal version-aware candidate/resource owner for the established WORLD descriptor using RUN.1 complete verified set.
- Before allocation check registration, per-resource decoded pixel/format estimate and safe aggregate arithmetic; account for compressed input, decoded bitmap(s), masks, in-flight buffers, cache and simultaneous old/new residency at switch. Actual thresholds selected in Gate 1 using PACK.5 actual fixture inventory, checked estimates and applicable existing evidence; preserve legacy 8 MiB/one-image policy, independent new-version limits. Never decode per frame or block main thread.
- Decode only required/recognized optional resource classes on approved background path, validate actual dimensions/alpha format and immutable identity. Required invalid/missing resource yields no candidate; explicit fallback/optional omission only approved registry. Release partially acquired resources on failure/cancellation; define ownership lifetime when old/new candidates coexist. Reuse existing cache/eviction mechanisms where suitable; no generalized asset manager.
- Prove bounded representative load/failure and release in a minimal authorized device/proof route without swapping visible production world. Keep app-owned weather/timeline/UI untouched; no render dispatch, installation storage rewrite or final performance acceptance.

**Repo anchors:** `app/.../ui/OlivePackCandidate.kt` (legacy candidate, caps and loader), `ScenePackCurrentGeneration`, `ScenePlaneStack.kt`, approved geometry/asset descriptor, PACK.5 and RUN.1 interfaces, OX-55/OX-60 lifecycle evidence.

**Exit:** Valid installed generation yields one complete immutable candidate with actual registered decoded resources, exact version/content identity and explicit optional disposition. Invalid/overbudget/decode/cancel case returns safe failure and releases temporary resources; no incomplete candidate replaces the current world. Actual bounded load and checked resource accounting fits the selected limits; legacy canopy candidate/behavior preserved. Candidate acquisition separated from scene rendering; no timeline/selection/UI changes. Document ownership/release interface and actual limits.

**Verification:** One bounded actual load and one risk-selected invalid/overbudget or cancellation proof; inspect resource ownership/release and checked allocation ledger. Only a specific essential authorized admission measurement, not process-wide profiling. Apply `AGENTS.md` and `docs/ROADMAP_SPECIFICATION.md`; no automated tests without owner authorization.

**Evidence:** Future `.codex/test-artifacts/<cycle-id>/`: exact verified generation and candidate assets/dimensions/identity, admission calculations, actual load and resource accounting, failure/release disposition, README; `.codex/history/<cycle-id>.md` and archived plan.

**Slice board(s):** Behavior pending, `.codex/concepts/OX-RUN.2-bounded-candidate-load/`; decode, old/new ownership, rejection and cleanup. UI artwork not applicable for acquisition-only proof.

**Context target:** 55–65%. Read only generation/candidate and approved resource lifetimes; if target limits require a major resource architecture rework, stop for owner replan.

### OX-RUN.3 — Compose a validated candidate through trusted world capabilities — DONE

**Implementation and installed proof (2026-12-28):** Gate 1 Revision 10 is approved. The authorized focused Debug unit suite and Debug APK build passed. On Pixel 3 XL `8AKY0M32X`, the installed post-proof-entry APK (SHA-256 `94beebd32b8fbb008deda0444d8aaaf51d32fa1cb2f92a4edf800a5bb008c992`) showed the internal reference and installed fixture candidate with matching plane/receiver mappings and measured Canvas geometry. The pinned cache-only LIVE Sun route retained the exact row and selected instant after Activity recreation with zero provider source loads and storage writes. The Chicago FOG replay pair retained its saved label and replay facts. Candidate B's typed `CLOSED_OWNER` rejection retained candidate A; the later trace records detach before close and zero loader slots/decoded bytes. Gate 2 documentation was approved by the owner on 2026-12-28; the proof is debug-only and does not claim general or release pack activation.

**Objective/scope:** Convert complete validated new world candidate into one minimal trusted scene composition through the accepted WORLD/SKY/ATM/LS rendering operations. The same physical fixture should render from external pack declarations as from its approved internal reference, without a pack-authored callback, duplicate renderer or Park resources in shared code. Use a bounded proof route, not yet unrestricted release selection.

**Depends on:** OX-RUN.2, OX-WORLD.3.

**Implementation boundary:**
- Translate the exact approved public IDs/parameters/resource references to the existing trusted internal runtime declarations/geometry and ordered draw entry operations. Required unsupported capability fails before visible activation; optional omission/fallback only exact registry. Do not execute data as Kotlin/JS/shader, expose arbitrary callbacks, inject weather selectors or use pack-authored provider endpoints. Preserve legacy v2 canopy composition through its proven route.
- Reuse WORLD.3 three required neutral planes, one registered receiver, profile and applicable app-owned shared weather/celestial/illumination/precipitation capabilities. Use the same selected reading, source availability and bounded local clipping; no literal painter-order assumption or general graph builder. Any capability beyond the concrete fixture needs owner authorization rather than scope expansion.
- Use a narrowly approved actual on-device comparison route: internal fixture vs installed candidate at same selected time/view, independent scene choice, correct resource registration and one representative weather/light response. Keep candidate lifetime/validity checks; if invalid show existing safe fallback rather than partial scene. No release import/chooser/persist changes until RUN.4.
- Maintain app-owned readout and current timeline controls/selected state. Do not modify gesture logic. Handoff exact accepted capability dispatch mapping and default-app-owned vs pack-declared support to RUN.4 and later workstreams.

**Repo anchors:** WORLD.3 accepted runtime builder, `SceneDescription.kt`, `ScenePlaneStack.kt`, `drawScene`, `AtmosphericScene.kt` relevant consumer, `CatalogTimeLabScreen.kt` at authorized consumer seam, PACK.3 registry and RUN.2 candidate contract.

**Exit:** Actual installed external-payload candidate renders the agreed minimal fixture via trusted declared-role mapping, matching corresponding internal fixture placement and relevant light/sky/atmosphere behavior at same valid selection. Required invalid input safely rejects; no duplicate callback/render, reused existing operations and no pack code. Preserve current Park and v2 sentinel, exact selected instant/place/catalog, readout, timeline layout/input and responsiveness. Record exact runtime capabilities demonstrated versus not demonstrated. This is consumer proof; not yet a release-installed/selectable product claim.

**Verification:** One installed same-time candidate comparison showing trusted registered composition and affected transition if needed; reference PACK/RUN validated identity and prior negative proof. Apply `AGENTS.md` and `docs/ROADMAP_SPECIFICATION.md`; no automated tests without owner authorization.

**Evidence:** Future `.codex/test-artifacts/<cycle-id>/`: version→trusted-role mapping, internal vs external actual captures/source metadata, failure path/retained consumers, resource observations, README; `.codex/history/<cycle-id>.md` and archived plan.

**Slice board(s):** Behavior and UI artwork boards under `.codex/concepts/OX-RUN.3-trusted-world-composition/` were approved by the owner on 2026-12-28.

**Context target:** 55–65%. Do not turn this into a generic renderer. Reconcile material missing runtime capability with owner before execution.

### OX-RUN.4 — Enable production local pack activation, persistence and fallback — DONE

**Objective/scope:** Admit an independently installed approved new-version pack into the existing release theme lifecycle: trusted local import/resolve, compatible selection, atomic activation, persistence and safe fallback. Remove only the obstacle to this specific approved route while preserving debug-only behavior and current available bundled choices. No store/remote service/new UX.

**Depends on:** OX-RUN.3, OX-32, OX-61, OX-62, OX-69.

**Implementation boundary:**
- At Gate 1 establish the owner's approved local pack acquisition/install mechanism and exact release boundary. Reuse app-managed installer/catalog generation contract and existing theme Settings selection/restore. If the existing route lacks a small safe release entry point (e.g. trusted local file import), specify it narrowly; if a new UI/permission/storage platform feature is required beyond the budget, pause for owner decision. No network, entitlement, marketplace, arbitrary path access or debug extras in release.
- Replace the exact-id/debug restriction only with a versioned compatible trusted production path for approved packs, not a blanket removal of debug checks. `MainActivity` release resolution/persistence and `CatalogTimeLabScreen` compatible catalog item/activation route use RUN.1–3 complete verified candidate; debug variant hooks and legacy v2 supported proof remain appropriate to their original boundaries. No half-visible scene during pending load.
- Activate candidate atomically after complete load/validation; keep previously accepted world on rejected/cancelled change. Persist only successfully activated choice and restore through verified current generation; missing/corrupt/unsupported choice resolves existing safe fallback, no broken screen or invalid resource use. Use actual approved identity and existing lifecycle semantics.
- Inspect existing world-specific main-area/readout gestures and location route in `CatalogTimeLabScreen.kt`. Agree which existing interaction behavior applies to new theme; preserve legacy worlds, current bottom timeline UI, mode transitions, exact selection/location/catalog and existing NOW, accessibility/readable fallback. Only the narrow approved world and readout routing seam may change; no timeline control or gesture implementation redesign.
- Do not add new pack features beyond validated fixture. Preserve release vs debug separation and no theme-triggered forecast fetch. Full scoped release integration comparison is RUN.5; this leaf must still prove production path works.

**Repo anchors:** `app/.../MainActivity.kt` debug-gated resolution/persistence (audited lines 370–377), `ActivityVariantDelegate.kt`, `CatalogTimeLabScreen.kt` existing world choice/debug filter/main-area/Settings call sites, `CatalogSettingsScreen.kt`, `InstalledThemeCatalog.kt`, applicable existing selection persistence/loader owners, RUN.1–3.

**Exit:** A non-debuggable release can accept the approved physical fixture via the authorized local path, list/select and atomically activate it as a compatible installed theme; persist and restore accepted identity, handle a representative invalid/unavailable candidate safely without visible half-scene. Existing bundled/default and debug paths remain supported within their original policy; no debug backdoor. Exact selected instant, place/catalog, mode, control UI/readout and existing gesture ownership are unchanged during switch. Record the actual import route and limitations; not yet claim complete release readiness of all future capabilities.

**Verification:** One actual non-debuggable release selection/restore/fallback sequence proving the changed production route, retaining exact selected instant; inspect source-fetch and unchanged interaction ownership. Reuse candidate build and install. Apply `AGENTS.md` and `docs/ROADMAP_SPECIFICATION.md`; no automated tests without owner authorization.

**Evidence:** Future `.codex/test-artifacts/<cycle-id>/`: actual release artifact/config and package facts, import/compatible selection/candidate lifecycle, prior/restore/fallback captures and metadata, source/gesture boundary, executed outcomes, README; `.codex/history/<cycle-id>.md` and archived plan.

**Slice board(s):** Behavior and UI artwork pending, `.codex/concepts/OX-RUN.4-release-activation/`; compatible selection state, atomic activation, persistence/fallback and existing UI.

**Context target:** 55–65%. Narrow release consumer and existing lifecycle only; if safe release local import or persistence cannot be handled without independent scope, ask owner for another bounded roadmap rather than exceed 70%.

### OX-RUN.5 — Accept the independently installed runtime fixture on release — DONE

**Objective/scope:** Close pack runtime work with actual non-debuggable installed device proof of the actual minimum multi-plane world and its compatibility/recovery lifecycle. Verify the final candidate path, not just the trusted bundled comparison. Produce capability and budget handoff for later object/surface/info increments; no final original Atmosphere artwork.

**Depends on:** OX-RUN.4, OX-PACK.5, OX-LS.7, OX-ATM.7.

**Implementation boundary:**
- Reference actual PACK/RUN accepted fixture hashes, schema/policy, declared and app-owned default capabilities, install/current generation and trusted candidate. At Gate 1 choose a bounded release activation proof using RUN.2 resource limits and valid earlier evidence; no routine benchmark.
- Demonstrate independent release installation of the actual archive and one selected-world observation. Reuse RUN.4 actual selection/restore/fallback evidence if the relevant release inputs are unchanged; repeat only changed lifecycle seams.
- Confirm exact same location/catalog/selection, existing current daily/hourly controls/mode behavior, touched-date current-local-time double tap, precision, NOW where applicable, readable facts and existing gesture arbitration. Compare representative source-valid light/atmosphere state(s) demonstrated by current capability; no unbounded weather cross-product.
- Retain checked resource admission and lifecycle bounds; distinguish estimates from measurements. Stale state, missing required acceptance, exceeded admission limits or unsafe fallback block closure. Broad measurements only in an authorized TEST slice.
- Restrict implementation changes to bounded integration defects in approved scope; new renderer, platform validation overhaul or major optimization returns to owner. Record future capability extension rule and matrix; distinguish PACK-validated vs installed/runtime/production proof, and mandatory future Atmosphere roles not yet implemented by OBJ/SURF/INFO.

**Repo anchors:** accepted RUN.1–4 and PACK.5 handoffs, current release theme consumer/candidate/resource owners, prior OX-73/96/LS.7/ATM.7 scoped evidence and actual authorized device tooling; current P.2.35 timeline rules.

**Exit:** Actual non-debuggable target-device release independently installs/selects the approved multi-plane pack, shows accepted trusted capability composition, restores and switches/falls back safely; no duplicate renderer, half-installed or stale candidate, lost/changed timeline mode/selection/gesture, unreadable data or extra source fetch. Checked admission limits hold for the final candidate; legacy compatibility is preserved and prior valid evidence referenced. Publish compact capability matrix, exact public version/authoring constraints, resource limits, release evidence and incremental addition requirements; no full-theme or all-device certification.

**Verification:** One independently installed final release fixture and selected-time observation; cite unchanged RUN.1–4 generation, recovery, switch and legacy evidence. Repeat only a material changed lifecycle seam; record exact release identity and capability ledger. Apply `AGENTS.md` and `docs/ROADMAP_SPECIFICATION.md`; no automated tests without owner authorization.

**Evidence:** Future `.codex/test-artifacts/<cycle-id>/`: complete fixture identity and non-debuggable installed release evidence, selected/source-valid states, switches/restore/fallback outcomes, actual admission/resource ledger and evidence limits, current capability ledger, README; `.codex/history/<cycle-id>.md` and archived plan.

**Slice board(s):** Owner approved the behavior and UI artwork packages on 2026-12-29: `.codex/concepts/OX-RUN.5-release-fixture-acceptance/behavior-board.md` and `ui-artwork-board.md`. Complete package paths and SHA-256 fingerprints are recorded in the archived plan `.codex/history/plans/248-ox-run5-release-fixture-acceptance.md`.

**Context target:** 55–65%. Use accepted compact evidence and one focused sequence; if required compatibility correction is substantial, pause rather than overrun.

### OX-OBJ — Environmental Objects

**Workstream outcome:** One optional public object capability at a time: declaration, vegetation, water, and banner.

### OX-OBJ.1 — Declare registered optional environmental objects — PLANNED

**Objective/scope:** Extend the accepted role/geometry/asset declaration only as needed for one existing Park object. Separate identity, anchor, depth/order, neutral art, optional motion/receiver eligibility and optional information anchor from the callback that draws it.

**Implementation boundary:**

- Review OX-06/23/34/35/36, OX-43, OX-WORLD.1–3, accepted OX-LS light/shadow receiver/caster limits and existing Park composition. Start from an existing tree/bench/banner or equivalent actual owner, not a new object engine.
- Reuse shared viewport geometry, validated resource references and scene-local entries. Define finite object bounds/anchor and stable IDs; optional unsupported objects omit safely only according to compatibility policy; required unsupported declarations reject.
- Keep neutral art, eligible masks, draw owner, semantic inputs and motion policy separate. Existing declarative data is non-executable; no arbitrary expressions, global object registry or per-object weather provider.
- Record current static fallback, layering, cache lifetime, any existing information anchor. Do not recompose art, animate objects, expand shadow caster coverage or change UI.

- Choose one existing static scene-local object, e.g. canopy; expose only its actual bounded role in the approved public registry. Reuse validated resource/geometry descriptors and RUN installation route. No collection of speculative roles.
- For this single role, use PACK.1's accepted capability/version policy, strict decode/validation and RUN's trusted consumer path. Record exact capability ID/version, declared resource/parameter limits, build/validation results and actual independently installed release proof; preserve legacy compatibility. Do not declare runtime-only wiring as public authorability. If the necessary extension cannot fit this leaf, return to the owner for a separate narrow roadmap.

**Repo anchors:** LivingUrbanParkComposition; UrbanParkComposition.kt; ScenePlaneStack.kt; RUN.3 trusted descriptor mapping; PACK.1/.3 capability policy and registry. Locate exact owning files/ranges at Gate 1.

**Depends on:** OX-RUN.5, OX-43.

**Exit:** One current object is represented/rendered through a reusable validated declaration with stable identity and transform; no visible change at the same inputs. Omitted optional and invalid required resources have explicit safe outcomes. Existing pack and scene selection behavior preserved, anchor/occlusion remain registered. Subsequent leaves consume the same pattern without a parallel hierarchy.

**Timeline preservation:** Preserve the existing timeline and exact selected-time authority. Reuse valid evidence/source boundary for unchanged mechanics; any affected interaction is covered by the single approved verification sequence above, not a separate retest. `docs/SPECIFICATION.md` and `docs/OXYGEN_EXPERIENCE_SPECIFICATION.md` govern this requirement.

**Verification:** One actual independently installed release role with registration and unchanged Park comparison as needed; source-check optional absence and required rejection, reference prior validator/lifecycle proof. Apply `AGENTS.md` and `docs/ROADMAP_SPECIFICATION.md`; no automated tests without owner authorization.

**Evidence:** Future `.codex/test-artifacts/<cycle-id>/` with README and raw artifacts; `.codex/history/<cycle-id>.md` and archived plan. exact declaration and ownership mapping; installed baseline comparison and approved source/negative-case evidence; plan, raw artifacts and closeout per shared contract.

**Slice board(s):** pending `.codex/concepts/OX-OBJ.1-object-declaration-behavior-board/` plus `OX-OBJ.1-object-declaration-ui-board`.

**Context target:** 40–55%.

### OX-OBJ.2 — Introduce bounded wind-responsive vegetation — PLANNED

**Objective/scope:** Author one representative vegetation element (e.g., existing tree canopy or shrubs) with a static neutral master and registered pivot/region for subtle wind response. Preserve existing Park art style and depth.

**Implementation boundary:**

- Confirm actual eligible object/resource; reuse isolated neutral PNG component(s), not a whole moving background plate. Preserve rooted trunk/ground contact and keep motion in the approved flexible region.
- Consume .1 object role and OX-ATM.4 supported wind convention/projection. Keep calibrated artistic amplitude and direction bounded; distinguish calm, unknown and supported wind. Surface-wind data is not a measured canopy motion profile.
- Keep time-derived state deterministic or isolate optional ambient animation from weather/selection. Provide static/reduced-motion fallback according to current app support. No independent timer that changes selected time, unbounded per-frame mesh/object allocations or new wind reads.
- Use existing OX-LS grade and accepted eligible masks. Preserve stable caster/receiver assumptions; where motion makes a shadow inconsistent, constrain the proof or return to owner. Do not expand cast-shadow scope.

- Limit to one vegetation resource, fixed root/pivot and bounded flexible region. If the accepted role lacks motion parameters, add only reviewed finite capability parameters via the approved version/admission path.
- For this single role, use PACK.1's accepted capability/version policy, strict decode/validation and RUN's trusted consumer path. Record exact capability ID/version, declared resource/parameter limits, build/validation results and actual independently installed release proof; preserve legacy compatibility. Do not declare runtime-only wiring as public authorability. If the necessary extension cannot fit this leaf, return to the owner for a separate narrow roadmap.

**Repo anchors:** SceneReading; UrbanParkComposition.kt; accepted OBJ.1 role; ATM.4 motion convention and OX-LS receiver operations. Locate exact owning files/ranges at Gate 1.

**Depends on:** OX-OBJ.1, OX-ATM.4.

**Exit:** One rooted neutral vegetation object moves within approved bounds under supported wind and holds approved fallback in calm/unknown/static states; repeated selected-time evaluation preserves semantic response and location. Layer/receiver registration, cloud clipping, protected facts and interaction remain intact. Installed supported examples and an approved motion observation route show intended behavior; finite declared resource and motion bounds.

**Timeline preservation:** Preserve the existing timeline and exact selected-time authority. Reuse valid evidence/source boundary for unchanged mechanics; any affected interaction is covered by the single approved verification sequence above, not a separate retest. `docs/SPECIFICATION.md` and `docs/OXYGEN_EXPERIENCE_SPECIFICATION.md` govern this requirement.

**Verification:** One installed wind-responsive vegetation observation showing fixed root and bounded response; inspect calm/unknown/static and prior pack route by source. No separate motion matrix or benchmark. Apply `AGENTS.md` and `docs/ROADMAP_SPECIFICATION.md`; no automated tests without owner authorization.

**Evidence:** Future `.codex/test-artifacts/<cycle-id>/` with README and raw artifacts; `.codex/history/<cycle-id>.md` and archived plan. Actual asset/mask/pivot inventory, selected-time wind source/convention, installed calm/wind and static comparison, movement capture and scoped resource/interaction results; unobservable cases disclosed.

**Slice board(s):** pending `.codex/concepts/OX-OBJ.2-vegetation-wind-behavior-board/` plus `OX-OBJ.2-vegetation-wind-ui-board`.

**Context target:** 45–60%.

### OX-OBJ.3 — Add one optional bounded water element — PLANNED

**Objective/scope:** Prove a neutral, registered water object or water plane region that responds visually to accepted lighting and optional supported wind. No water body is assumed present in current Park artwork; use an approved small fixture or existing suitable element.

**Implementation boundary:**

- Define one transparent neutral water asset/region and mask, bounded bank/edge, depth, anchor, and eligibility to accepted ambient/directional light. Use an existing lighting response where suitable. Avoid a second sky image or new reflection engine.
- If approved, add one restrained ripple or highlight treatment confined to the water mask. Wind influences an artistic pattern only if supported; maintain calm/unknown and static behavior. No claim of wave height, stream speed, tide, water temperature or water level.
- Keep water itself separate from wet-surface treatment. No rainfall accumulation, fluid simulation, real-time scene reflection, puddle generation, displacement of nearby scenery or novel shadow engine.
- Ensure no water in a theme without the authored element; validate optional resource/capability with the existing pack path.

- One optional water role and one small fixture: public declaration, neutral resource and mask, optional bounded visual response. No assumptions about existing Park water; no physical reflection.
- For this single role, use PACK.1's accepted capability/version policy, strict decode/validation and RUN's trusted consumer path. Record exact capability ID/version, declared resource/parameter limits, build/validation results and actual independently installed release proof; preserve legacy compatibility. Do not declare runtime-only wiring as public authorability. If the necessary extension cannot fit this leaf, return to the owner for a separate narrow roadmap.

**Repo anchors:** ScenePlaneStack.kt; SceneDescription.kt; accepted OBJ.1 descriptor, world transform, PACK registry and RUN trusted composition. Locate exact owning files/ranges at Gate 1.

**Depends on:** OX-OBJ.1.

**Exit:** A single declared eligible water region draws registered neutral art and bounded approved response at correct scene depth; no water leaks beyond mask/bank or alters UI or adjacent plates; missing optional water produces no visible artifact. Valid installed fixture/world or accepted device proof shows contrasting light states and static/animated behavior as applicable. A deactivated or unsupported element is safe and no new fetch occurs.

**Timeline preservation:** Preserve the existing timeline and exact selected-time authority. Reuse valid evidence/source boundary for unchanged mechanics; any affected interaction is covered by the single approved verification sequence above, not a separate retest. `docs/SPECIFICATION.md` and `docs/OXYGEN_EXPERIENCE_SPECIFICATION.md` govern this requirement.

**Verification:** One actual release water fixture showing mask-confined response; inspect absent role and static/motion policy. Reuse unrelated lifecycle and lighting proof. Apply `AGENTS.md` and `docs/ROADMAP_SPECIFICATION.md`; no automated tests without owner authorization.

**Evidence:** Future `.codex/test-artifacts/<cycle-id>/` with README and raw artifacts; `.codex/history/<cycle-id>.md` and archived plan. Actual art/registration and optionality contract, installed matched day/night and optional-absent state, source-valid wind example if used, focused interaction evidence if applicable.

**Slice board(s):** pending `.codex/concepts/OX-OBJ.3-water-object-behavior-board/` plus `OX-OBJ.3-water-object-ui-board`.

**Context target:** 45–60%. Seek owner disposition if the only feasible proof requires designing a full new world.

### OX-OBJ.4 — Separate banner motion from live information and integrate optional objects — PLANNED

**Objective/scope:** Make one existing Park banner or flag an authored, registered optional object with a bounded motion/static variant, keeping the exact selected-time wind readout intact. Consolidate the .1–.3 object capability seam without generalizing all existing objects.

**Implementation boundary:**

- Review OX-124/127 and actual banner/light/foreground composition; use one neutral banner with fixed attachment and restrained movement. Consume supported wind direction and speed through OX-ATM.4 or accepted static fallback.
- Treat decorative fabric and text-bearing region as distinct roles with shared anchor. The existing wind glyph/text/units and independent missing field behavior remain authoritative; ensure display geometry is stationary/readable or uses a bounded approved transform.
- Keep lighting/shadows eligible only within accepted masks. Reuse object declaration across vegetation/water/banner proof; verify optional absence, static mode and resource release on switch. Retire only superseded banner-specific draw helpers if proven no remaining caller.
- Do not change banner factual content, font hierarchy, mural layout, interaction mechanics, new animation engine or all-world art. If text cannot remain readable with animation, retain static text-bearing fabric and animate only approved decorative region.

- One public decorative banner role, separate exact text from fabric geometry; reuse current wind binding and application gesture/readout ownership. Record earlier OBJ.2/.3 proofs by reference; this is not a full object matrix.
- For this single role, use PACK.1's accepted capability/version policy, strict decode/validation and RUN's trusted consumer path. Record exact capability ID/version, declared resource/parameter limits, build/validation results and actual independently installed release proof; preserve legacy compatibility. Do not declare runtime-only wiring as public authorability. If the necessary extension cannot fit this leaf, return to the owner for a separate narrow roadmap.

**Repo anchors:** UrbanParkWindBannerReading; createUrbanParkWindBannerSurface; CatalogTimeLabScreen.kt; OBJ.1 descriptor and approved existing banner draw sites. Locate exact owning files/ranges at Gate 1.

**Depends on:** OX-OBJ.1, OX-124, OX-127, OX-ATM.4.

**Exit:** Installed representative Park banner preserves wind facts and readability while accepted decorative response remains bounded and rooted. Supported unknown/calm/absent cases follow recorded policy. Existing objects and other-world/pack compatibility remain intact by prior evidence or changed-seam proof; no competing optional-object route or stale assets. Bounded resource/role ownership and concrete pack-authorable versus runtime-only list recorded.

**Timeline preservation:** Preserve the existing timeline and exact selected-time authority. Reuse valid evidence/source boundary for unchanged mechanics; any affected interaction is covered by the single approved verification sequence above, not a separate retest. `docs/SPECIFICATION.md` and `docs/OXYGEN_EXPERIENCE_SPECIFICATION.md` govern this requirement.

**Verification:** One installed banner showing readable exact wind fact and bounded decorative response; source-check missing fields and static fallback. Cite vegetation, water, switch and optional-role evidence rather than repeating it. Apply `AGENTS.md` and `docs/ROADMAP_SPECIFICATION.md`; no automated tests without owner authorization.

**Evidence:** Future `.codex/test-artifacts/<cycle-id>/` with README and raw artifacts; `.codex/history/<cycle-id>.md` and archived plan. before/after banner/readout with source-valid weather and reverse scrub; relevant animation/static/switch observations; actual role/call-site inventory, resource bounds and limitations.

**Slice board(s):** pending `.codex/concepts/OX-OBJ.4-banner-object-behavior-board/` plus `OX-OBJ.4-banner-object-ui-board`.

**Context target:** 50–65%.

**Deferred:** generalized animation/tween engine, collision/physics, realistic water reflections, vegetation ecology, accumulation or expanded lighting/caster support, multi-object population systems, new information layout.

### OX-SURF — Surface States

**Workstream outcome:** Pure eligibility and precedence, then one registered wet, snow, frost, or seasonal treatment.

### OX-SURF.1 — Resolve surface treatment eligibility and precedence — PLANNED

**Objective/scope:** Establish a minimal pure contract for optional artistic surface treatments derived from the shared selected-time scene reading and approved authoring policy. No visual change and no new provider fields.

**Implementation boundary:**

- Inventory actual supported precipitation type/rate, temperature, supplied forecast snow depth and any other supported surface-condition fields, selected local date/location and source-valid semantics from OX-ATM.1. Record supported, carried/unavailable, zero and existing dry classifications. Do not use precipitation probability as active rain/snow or temperature alone as observed frost.
- Separate explicit source-supported surface condition (if it exists) from illustrative policy. Gate 1 proposes a small, owner-approved decision table for active rain wet look, active snow illustrative dusting, possible frost art only with a justified explicit policy/input, and seasonal palette opt-in. Missing/unapproved policies are neutral, not a fabricated observation.
- Establish a deterministic bounded precedence for each receiver so wet, snow, frost and season are not indiscriminately layered. Preserve weather truth and source-time disclosure; no accumulated past precipitation or forecasts beyond selected reading.
- Reuse registered eligible resources and OX-LS response; no treatment implementation, new simulation, UI settings, probability thresholds or provider acquisition. If no supported/approved trigger exists for a treatment, record exact gap and obtain owner decision before its dependent leaf.

- Canonical forecast snow depth exists (cm); distinguish from falling snowfall amount and preserve support/valid-time semantics. Freezing fog and freezing temperature alone are not surface frost. Define eligibility/precedence only, no public role expansion or rendering.

**Repo anchors:** SemanticScenePlan.kt: SceneReading; CatalogTimelinePresentation.kt: supportedPointFactAt; accepted ATM.1 typed inputs; WORLD.2 receiver registration. Locate exact owning files/ranges at Gate 1.

**Depends on:** OX-ATM.1, OX-ATM.5, OX-WORLD.2, OX-RUN.5.

**Exit:** Source-linked decision/eligibility table and minimal shared projection differentiate neutral, explicitly supported and owner-approved illustrative states, including missing and unsupported. Deterministic conflict/precedence, no duplicate provider reads or mutation of exact weather/UI facts. Gate-approved mapping proof covers representative supported and unknown examples; Park output unchanged.

**Timeline preservation:** Preserve the existing timeline and exact selected-time authority. Reuse valid evidence/source boundary for unchanged mechanics; any affected interaction is covered by the single approved verification sequence above, not a separate retest. `docs/SPECIFICATION.md` and `docs/OXYGEN_EXPERIENCE_SPECIFICATION.md` govern this requirement.

**Verification:** Inspect the small source-linked eligibility/precedence decision table and immutable selected-time boundary. No installed screenshot or automated matrix for logic-only work unless approved change requires it. Apply `AGENTS.md` and `docs/ROADMAP_SPECIFICATION.md`; no automated tests without owner authorization.

**Evidence:** Future `.codex/test-artifacts/<cycle-id>/` with README and raw artifacts; `.codex/history/<cycle-id>.md` and archived plan. Field availability/unit/source-time inventory, decision table with input provenance and actual representative mapping results, source/installed parity as applicable, recorded decisions for unavailable policies. Cycle-specific artifacts per shared contract.

**Slice board(s):** pending `.codex/concepts/OX-SURF.1-surface-eligibility-behavior-board/`; UI board only if Gate 1 identifies visible behavior in scope (none intended).

**Context target:** 40–55%.

### OX-SURF.2 — Render one registered wet-surface treatment — PLANNED

**Objective/scope:** Add subtle illustrative wet appearance to one eligible existing ground/path receiver. No persistent wetness or simulated puddles; only the .1 approved selected-time input rule activates it.

**Implementation boundary:**

- Choose a neutral existing PNG receiver and aligned optional wet-response mask; preserve base texture and transparent edges. Document asset provenance, role, bounds, pivot and integrity.
- Use restrained darkening/material response and eligible highlight via accepted OX-LS state. Keep treatment within receiver, avoid multiplying directional response or placing reflected objects/celestial imagery on surface.
- Preserve dry/unknown/off as neutral. No wetness inference from probability, no temporal carryover after rain, no wetness assignment to other materials, no new light model.
- Maintain depth relative to .5 precipitation fields and scene objects; protect mural/banner/forecast text and original ground anchors.

- One wet receiver role and one public optional treatment; no persistent wetness. Only approved supported/illustrative active rain rule controls it, never probability.
- For this single role, use PACK.1's accepted capability/version policy, strict decode/validation and RUN's trusted consumer path. Record exact capability ID/version, declared resource/parameter limits, build/validation results and actual independently installed release proof; preserve legacy compatibility. Do not declare runtime-only wiring as public authorability. If the necessary extension cannot fit this leaf, return to the owner for a separate narrow roadmap.

**Repo anchors:** WORLD.2 eligible receiver registry and alpha masks; OX-LS accepted response; AtmosphericScene.kt actual registered draw hook; PACK/RUN capability seam. Locate exact owning files/ranges at Gate 1.

**Depends on:** OX-SURF.1.

**Exit:** One declared eligible path/ground visibly changes under the approved supported/illustrative wet rule and returns to baseline on dry/unknown/disabled condition; no leaked tint, duplicated light response or new weather fact. Installed matching states and interaction evidence show correct depth/registration, preserved exact data and finite resource/draw bounds. Missing optional asset omits safely under declared compatibility policy.

**Timeline preservation:** Preserve the existing timeline and exact selected-time authority. Reuse valid evidence/source boundary for unchanged mechanics; any affected interaction is covered by the single approved verification sequence above, not a separate retest. `docs/SPECIFICATION.md` and `docs/OXYGEN_EXPERIENCE_SPECIFICATION.md` govern this requirement.

**Verification:** One installed wet-to-neutral receiver comparison, with reverse selection only if needed to prove no state carryover; inspect mask, unknown/absence and precedence contract. Apply `AGENTS.md` and `docs/ROADMAP_SPECIFICATION.md`; no automated tests without owner authorization.

**Evidence:** Future `.codex/test-artifacts/<cycle-id>/` with README and raw artifacts; `.codex/history/<cycle-id>.md` and archived plan. Actual master/mask registration, installed wet/dry state and selected/source-valid precipitation, approved unknown/fallback proof, finite resource inventory. No claim of observed wet ground.

**Slice board(s):** pending `.codex/concepts/OX-SURF.2-wet-surface-behavior-board/` plus `OX-SURF.2-wet-surface-ui-board`.

**Context target:** 45–60%.

### OX-SURF.3 — Render one registered snow-surface treatment — PLANNED

**Objective/scope:** Add a bounded neutral snow dusting/cover artwork response to one approved receiver using .1 eligibility. Keep falling snow OX-ATM.5 separate; no snow-depth estimation, accumulation, compaction or melting model.

**Implementation boundary:**

- Author one neutral transparent snow overlay/mask registered to a selected existing ground/receiver. Preserve edges, geometry and established surface landmarks; use approved receiver eligibility and finite resource budgets.
- Use the .1 supported surface input or explicit illustrative active-snow policy; clearly preserve distinction between art and observed snowpack. No permanent cover from previous forecast hours or temperature inferred snowfall.
- Reuse accepted OX-LS illumination/occlusion treatment; retain base art and shadow contract. Compose with wetness only under .1 precedence, not as independent overlapping full-plane tints.
- Keep moving particles exclusively in OX-ATM.5, preserve dry/unknown fallback and information anchors. No other seasonal art or new receiver categories.

- One public optional aligned snow treatment; consume supported forecast snow depth only under approved policy, or clearly illustrative active-snow rule. Never equate snowfall accumulation with snow on ground or imply measured cover.
- For this single role, use PACK.1's accepted capability/version policy, strict decode/validation and RUN's trusted consumer path. Record exact capability ID/version, declared resource/parameter limits, build/validation results and actual independently installed release proof; preserve legacy compatibility. Do not declare runtime-only wiring as public authorability. If the necessary extension cannot fit this leaf, return to the owner for a separate narrow roadmap.

**Repo anchors:** SceneReading snow depth projection; SURF.1 policy; WORLD.2 receiver mask and OX-LS grade; PACK/RUN validated role mapping. Locate exact owning files/ranges at Gate 1.

**Depends on:** OX-SURF.1.

**Exit:** Under the approved trigger, one eligible receiver shows an aligned snow treatment with coherent lighting; when inactive/unknown it returns to specified neutral state. Falling snow and ground response are independent draw responsibilities, with no fictional accumulation or depth. Installed matched supported vs neutral state demonstrates receiver-only changes, readability and finite resource bounds. If a supported input cannot be demonstrated, obtain owner disposition rather than claim installed acceptance.

**Timeline preservation:** Preserve the existing timeline and exact selected-time authority. Reuse valid evidence/source boundary for unchanged mechanics; any affected interaction is covered by the single approved verification sequence above, not a separate retest. `docs/SPECIFICATION.md` and `docs/OXYGEN_EXPERIENCE_SPECIFICATION.md` govern this requirement.

**Verification:** One installed snow-treatment to neutral example; trace supplied/illustrative input and distinction from falling snow. Inspect conflict/absence rules and reuse earlier wetness proof. Apply `AGENTS.md` and `docs/ROADMAP_SPECIFICATION.md`; no automated tests without owner authorization.

**Evidence:** Future `.codex/test-artifacts/<cycle-id>/` with README and raw artifacts; `.codex/history/<cycle-id>.md` and archived plan. Actual PNG/mask/provenance, installed snow/neutral comparison and input evidence, precedence/alpha and responsiveness outcome; explicitly distinguish unavailable live case vs approved fixture.

**Slice board(s):** pending `.codex/concepts/OX-SURF.3-snow-surface-behavior-board/` plus `OX-SURF.3-snow-surface-ui-board`.

**Context target:** 45–60%.

### OX-SURF.4 — Render one registered frost treatment with honest fallback — PLANNED

**Objective/scope:** Add restrained frost texture on one eligible approved material/receiver (e.g., vegetation edge or a non-data-bearing exposed surface) only if .1 establishes supported/owner-approved eligibility. Frost is distinct from snow, fog and wetness.

**Implementation boundary:**

- Confirm exact approved trigger and available inputs. A freezing forecast temperature alone does not establish moisture, ice or frost. If no justified input/policy exists, stop for owner scope disposition; neutral fallback alone is not a completed frost implementation.
- Author one aligned, neutral transparent frost response asset/mask, with bounded edge coverage and accepted lighting. Protect exact data surfaces and material/foreground depth.
- Apply .1 precedence when wetness or snow is also eligible; no screen-wide whitening, fictitious measured icing, persistent overnight ice, road safety/condition claims or frost point calculations.
- Retain approved static/no-effect fallback, resource reuse and optionality. Verify separate snow and frost appearance without inventing a test forecast case.

- One publicly declared optional frost mask. Require owner-approved supported/illustrative decision before implementation; no implicit inference from freezing fog, temperature or snow. If absent, explicitly resolve blocker rather than claiming frost delivered.
- For this single role, use PACK.1's accepted capability/version policy, strict decode/validation and RUN's trusted consumer path. Record exact capability ID/version, declared resource/parameter limits, build/validation results and actual independently installed release proof; preserve legacy compatibility. Do not declare runtime-only wiring as public authorability. If the necessary extension cannot fit this leaf, return to the owner for a separate narrow roadmap.

**Repo anchors:** SURF.1 approved frost decision; WORLD.2 receiver and supported lighting/mask response; PACK/RUN public role mapping. Locate exact owning files/ranges at Gate 1.

**Depends on:** OX-SURF.1.

**Exit:** An explicit supported or owner-approved illustrative frost decision drives one registered eligible surface without describing observed frost; neutral/no-input returns to accepted fallback; snow/wet/conflict precedence holds. Installed matched evidence where possible and source/fixture cases accurately labeled. Existing alpha/lighting/data/readability preserved and finite resource limits respected.

**Timeline preservation:** Preserve the existing timeline and exact selected-time authority. Reuse valid evidence/source boundary for unchanged mechanics; any affected interaction is covered by the single approved verification sequence above, not a separate retest. `docs/SPECIFICATION.md` and `docs/OXYGEN_EXPERIENCE_SPECIFICATION.md` govern this requirement.

**Verification:** One installed approved frost-to-neutral example; inspect source/illustrative policy and precedence. If no approved trigger exists, pause rather than fabricate evidence. Apply `AGENTS.md` and `docs/ROADMAP_SPECIFICATION.md`; no automated tests without owner authorization.

**Evidence:** Future `.codex/test-artifacts/<cycle-id>/` with README and raw artifacts; `.codex/history/<cycle-id>.md` and archived plan. Actual asset/mask, eligibility/owner decision and source inputs, matched installed or authorized labeled fixture, fallback/precedence checks and limitations.

**Slice board(s):** pending `.codex/concepts/OX-SURF.4-frost-surface-behavior-board/` plus `OX-SURF.4-frost-surface-ui-board`.

**Context target:** 45–60%.

### OX-SURF.5 — Author seasonal surface variation and integrate supported treatments — PLANNED

**Objective/scope:** Give one eligible authored surface/material a small seasonal art variation set with explicit policy and demonstrate coherent final ordering of the accepted .1–.4 treatments. No UI controls or complete theme design.

**Implementation boundary:**

- Select one eligible registered material/vegetation asset and minimal authored alternate (one base plus one contrasting seasonal treatment sufficient for proof). Keep variants neutral so OX-LS controls actual selected-time grade/shadow.
- Confirm owner-approved season policy: declared artistic variant, or an explicit bounded selected-local-date/location convention if desired and supported. Do not claim actual plant state or infer leaf-out, snow cover or frost from calendar season; hemisphere/location limitations documented. No new calendar UI or season selector.
- Resolve base/season treatment versus wet/snow/frost overlay precedence per .1. Use the same anchors, masks, finite asset bounds/resource lifecycle; no unrelated plane changes.
- Check current valid pack capabilities and safe omission for optional surface treatments; prove one existing approved fixture or variant and reference unchanged Park/non-Park evidence. Remove only proven superseded treatment-specific plumbing; no broad asset migration.
- Reference accepted treatment and switch evidence; inspect changed seasonal resource bounds. No new performance comparison.

- One base plus one public optional seasonal variant and approved selected-local-date/location convention or declared artistic variant. Keep final integration bounded; cite earlier actual treatment proofs rather than repeat a full matrix.
- For this single role, use PACK.1's accepted capability/version policy, strict decode/validation and RUN's trusted consumer path. Record exact capability ID/version, declared resource/parameter limits, build/validation results and actual independently installed release proof; preserve legacy compatibility. Do not declare runtime-only wiring as public authorability. If the necessary extension cannot fit this leaf, return to the owner for a separate narrow roadmap.

**Repo anchors:** SURF.1 precedence; WORLD.2 transform; OBJ.2 vegetation role where relevant; PACK/RUN role policy and candidate lifecycle. Locate exact owning files/ranges at Gate 1.

**Depends on:** OX-SURF.2, OX-SURF.3, OX-SURF.4, OX-OBJ.4.

**Exit:** One owner-approved seasonal art variation remains registered and independent of weather truth, with deterministic policy and neutral fallback. Supported wet/snow/frost treatments respect precedence and receiver/light ownership; no duplicate passes, stale variant or obscured data. Representative installed state changes, switch/return, prove the changed variant; accepted source-support limits and actual pack-authorable coverage recorded. No claim of observed environmental surface conditions.

**Timeline preservation:** Preserve the existing timeline and exact selected-time authority. Reuse valid evidence/source boundary for unchanged mechanics; any affected interaction is covered by the single approved verification sequence above, not a separate retest. `docs/SPECIFICATION.md` and `docs/OXYGEN_EXPERIENCE_SPECIFICATION.md` govern this requirement.

**Verification:** One installed base/seasonal variation comparison; inspect date/location policy and precedence. Cite previously accepted wet/snow/frost and switching evidence; no full treatment matrix. Apply `AGENTS.md` and `docs/ROADMAP_SPECIFICATION.md`; no automated tests without owner authorization.

**Evidence:** Future `.codex/test-artifacts/<cycle-id>/` with README and raw artifacts; `.codex/history/<cycle-id>.md` and archived plan. Registered seasonal asset table/provenance, actual supported/illustrative policy, representative installed comparison and source-valid weather, finite resource ledger and limitations, retained limitations, published closeout per shared contract.

**Slice board(s):** pending `.codex/concepts/OX-SURF.5-seasonal-surface-behavior-board/` plus `OX-SURF.5-seasonal-surface-ui-board`.

**Context target:** 50–65%.

**Deferred:** persistent moisture/snow/ice models, optical transport/reflection, icing or road-safety inference, weather provider field expansion, all seasonal artwork variants, real phenology, new settings UI, whole-world surface migration. Each unsupported trigger needs owner reconciliation, not fabricated values or an automatic new slice.

### OX-INFO — Information Surfaces

**Workstream outcome:** Exact fact binding inventory, optional anchor, and assembled representative release proof.

### OX-INFO.1 — Consolidate authoritative exact-fact binding inventory — PLANNED

**Objective/scope:** Establish a source-linked, theme-neutral inventory and minimal shared binding interface for the already-present exact selected-time facts that an optional information surface can show. Preserve their existing central/painted presentation and source policies.

**Implementation boundary:**

- Trace OX-12/12A/37 and current OX-119/120/122–130 readout contracts. Inventory only actual fields (e.g., supported temperature, selected condition, wind direction/speed, feels-like, humidity/precipitation as already presented, date/time/location when appropriate). Distinguish forecast fields from location metadata such as population and from selected instant semantics. Do not add a new field because it would look attractive.
- Reuse canonical scene/forecast binding, existing supported units/formatting, time zone and exact selected instant. Preserve distinct carried-condition source-time disclosure; temperature must not be interpolated or carried. Missing fields remain unavailable independently.
- Record consuming surface/central text, approved formatter and eligibility. Extend interfaces only to remove real duplicate binding/reformatting for representative existing fact; drawing/pack cannot select/weather-format raw provider values.
- No new fact computation, calendar sync, weather details cards, app navigation, timeline gesture change, font/layout change or broad UI reconstruction.

- Use existing facts and formatter ownership. Compare independent source support for temperature/condition/wind and metadata; preserve precise selected Instant and carried-condition source-valid disclosure, never a new formatter stack.

**Repo anchors:** CatalogTimelinePresentation.kt: SelectedTemperatureBinding, CatalogTimelineView, supportedPointFactAt, sourceTimeDisclosure, conditionSourceDisclosure; existing readout consumers. Locate exact owning files/ranges at Gate 1.

**Depends on:** OX-12, OX-37.

**Exit:** One documented authoritative mapping for existing eligible facts with precise selected/source-valid time, supported/unavailable semantics, approved formatting and representative exact binding reuse. Existing Park and central/non-Park fact presentation unchanged. Source-supported and unavailable examples have independently traceable outputs; no extra fetch, duplicated weather read or inferred interpolation.

**Timeline preservation:** Preserve the existing timeline and exact selected-time authority. Reuse valid evidence/source boundary for unchanged mechanics; any affected interaction is covered by the single approved verification sequence above, not a separate retest. `docs/SPECIFICATION.md` and `docs/OXYGEN_EXPERIENCE_SPECIFICATION.md` govern this requirement.

**Verification:** Trace one representative existing fact, independent missing field and source-valid disclosure by source; reuse current installed presentation if unchanged. No parallel binding suite. Apply `AGENTS.md` and `docs/ROADMAP_SPECIFICATION.md`; no automated tests without owner authorization.

**Evidence:** Future `.codex/test-artifacts/<cycle-id>/` with README and raw artifacts; `.codex/history/<cycle-id>.md` and archived plan. field-to-canonical-source-to-formatter-to-consumer table, approved representative mapping checks, actual installed parity for same selected instant, explicit unsupported gaps; use shared evidence/history.

**Slice board(s):** pending `.codex/concepts/OX-INFO.1-exact-binding-behavior-board/` plus `OX-INFO.1-exact-binding-ui-board` if visible parity reviewed.

**Context target:** 40–55%.

### OX-INFO.2 — Declare optional registered information-surface anchors — PLANNED

**Objective/scope:** Reuse the accepted OX-37 surface declaration and OX-WORLD registration for one existing Park surface and one small alternative anchor proof. Provide the smallest validated optional binding/geometry contract, keeping the owner's existing visual placement and UI mechanics.

**Implementation boundary:**

- Inventory existing mural/wall, banner/date/location anchors and their actual owners. Select a representative supported fact/anchor (e.g., exact selected temperature or existing banner binding). Use canonical coordinate/bounds/crop and explicit occlusion/visibility constraints; avoid world-specific pixel assumptions in shared core.
- Establish optional surface ID, permitted binding reference(s), bounded rectangle/shape, alignment and protected contrast/readability region only as needed. Use existing pack validation/capability mechanism; cannot embed executable formatting/weather logic or override accessible meaning.
- Reuse current approved overlay/text renderer. Missing optional anchor, invalid required resource or unsupported binding follows recorded existing fallback/reject policy; critical facts remain available as existing central accessible text or equivalent accepted fallback. Do not make facts disappear with art.
- Preserve current Park data and banner animation readability; no new permanent data row, card layout, on-theme editing controls, new gesture or information hierarchy. A simple alternate-anchor fixture proves capability; actual new theme design awaits owner.

- Reuse existing painted quadrilateral/path geometry and app-owned source formatting, accessibility and world-specific main-area gesture routing. One public optional information anchor, one alternate authored release fixture; no extra duplicate visible or accessible fact.
- For this single role, use PACK.1's accepted capability/version policy, strict decode/validation and RUN's trusted consumer path. Record exact capability ID/version, declared resource/parameter limits, build/validation results and actual independently installed release proof; preserve legacy compatibility. Do not declare runtime-only wiring as public authorability. If the necessary extension cannot fit this leaf, return to the owner for a separate narrow roadmap.

**Repo anchors:** ScenePaintedDataSurface; ScenePaintedPathSurface; UrbanParkWallReader.kt; UrbanParkLocationSurface.kt; CatalogTimeLabScreen.kt; approved PACK/RUN descriptor. Locate exact owning files/ranges at Gate 1.

**Depends on:** OX-INFO.1, OX-RUN.5, OX-WORLD.1.

**Exit:** One optional declared surface on existing composition consumes canonical exact binding and registered geometry; one bounded alternate anchor demonstrates reuse. Missing/unsupported/invalid declarations safely retain critical fact access or reject a required invalid pack; selected time, units, source timing and meaning unchanged. Installed comparisons show alignment and readability at approved viewport, no unnecessary redraw or surface-specific provider code.

**Timeline preservation:** Preserve the existing timeline and exact selected-time authority. Reuse valid evidence/source boundary for unchanged mechanics; any affected interaction is covered by the single approved verification sequence above, not a separate retest. `docs/SPECIFICATION.md` and `docs/OXYGEN_EXPERIENCE_SPECIFICATION.md` govern this requirement.

**Verification:** One actual installed alternate anchor showing exact binding, readable placement and protected bounds; inspect absence/fallback and invalid required declaration. Cite prior pack validation/lifecycle proof. Apply `AGENTS.md` and `docs/ROADMAP_SPECIFICATION.md`; no automated tests without owner authorization.

**Evidence:** Future `.codex/test-artifacts/<cycle-id>/` with README and raw artifacts; `.codex/history/<cycle-id>.md` and archived plan. Source-linked declaration and geometry/contrast bounds, installed same-time normal/alternate/fallback states where applicable, approved validation evidence and interaction check. Keep raw captures separate from annotated boards.

**Slice board(s):** pending `.codex/concepts/OX-INFO.2-information-anchor-behavior-board/` plus `OX-INFO.2-information-anchor-ui-board`.

**Context target:** 45–60%.

### OX-INFO.3 — Verify readable exact information across the completed scene system — PLANNED

**Objective/scope:** Bounded integrated acceptance of the new information-surface contract under accepted sky, light, atmosphere, objects and surface states, with readiness notes for the forthcoming original theme. This is integration at the affected seams, not a whole-app testing campaign or new theme implementation.

**Implementation boundary:**

- Plan one assembled representative release scene with exact selected-time facts and applicable visible treatments; cite earlier role evidence for alternate conditions. Do not repeat the weather/world matrix.
- Verify exact data remains readable, anchored and current throughout accepted scene composition. Atmospheric layering, grade/shadow, water, vegetation, banner and surface treatments cannot obscure mandatory information. Preserve existing accessible text and interaction ownership; no broad RTL/TalkBack matrix without separately authorized TEST leaf.
- Verify omission of optional registered surface and safe fallback; no stale selected reading, extra source fetch, duplicate visible facts or lost source disclosure. Fix only bounded integration/anchor ownership defects; unrelated UI changes return to owner.
- Record public authoring subset (actual supported binding IDs, anchor/geometry constraints, opt-in/fallback, validated pack capabilities), any runtime-only requirement that blocks actual theme authorability, and relevant existing evidence. No new system-wide performance or interaction matrix.
- Provide a concise systems readiness handoff for a separate original theme design and pack implementation. If a capability essential to the later theme is not actually pack-authorable, flag the exact blocker for owner prioritization. Do not silently add a new compiler/installer or a fourth leaf.

- Use one bounded assembled representative release fixture, not a complete new theme or Cartesian test matrix. Record actual public role/version/asset limits and installed proof for each required future capability, including app-owned defaults; any missing authoring or release consumer is an explicit blocker needing owner decision.

**Repo anchors:** CatalogTimeLabScreen.kt and accepted timeline/readout owners; actual validated generation and installed capability evidence from PACK/RUN, SKY, OBJ and SURF. Locate exact owning files/ranges at Gate 1.

**Depends on:** OX-INFO.2, OX-OBJ.4, OX-SURF.5, OX-SKY.2, OX-ATM.7, OX-RUN.5.

**Exit:** Accepted installed representative information-surface behavior shows exact selected-time facts/source disclosure, registered/readable results, preserved interaction and fallback across affected scene conditions. Finite declared resource limits remain intact; all unobserved states and pack capability boundaries are explicitly recorded. No pending duplicate owner or authorability blocker is hidden. Publish accepted integration and bounded handoff for later theme review; do not claim the theme has been designed or installed here.

**Timeline preservation:** Preserve the existing timeline and exact selected-time authority. Reuse valid evidence/source boundary for unchanged mechanics; any affected interaction is covered by the single approved verification sequence above, not a separate retest. `docs/SPECIFICATION.md` and `docs/OXYGEN_EXPERIENCE_SPECIFICATION.md` govern this requirement.

**Verification:** One assembled representative release scene showing readable exact facts and an affected selected-time interaction; link prior capability, optional fallback and timeline/pack evidence. No comprehensive weather, theme, daily/hourly gesture or performance matrix. Apply `AGENTS.md` and `docs/ROADMAP_SPECIFICATION.md`; no automated tests without owner authorization.

**Evidence:** Future `.codex/test-artifacts/<cycle-id>/` with README and raw artifacts; `.codex/history/<cycle-id>.md` and archived plan. Actual representative capture and selected-time/source metadata, fallback/switch evidence references, supported capability matrix and evidence references; approved boards and published cycle records.

**Slice board(s):** pending `.codex/concepts/OX-INFO.3-information-integration-behavior-board/` plus `OX-INFO.3-information-integration-ui-board`.

**Context target:** 50–65%.

**Deferred to owner-directed product/UI roadmaps:** mechanical gestures, hourly/daily redesign, cards and lists, calendar events, new data visualizations or information hierarchy, screen layout/typography, cross-cutting accessibility/localization TEST work, and the actual original theme design. The theme can later reserve attractive data locations without locking future UI mechanics into its artwork.
