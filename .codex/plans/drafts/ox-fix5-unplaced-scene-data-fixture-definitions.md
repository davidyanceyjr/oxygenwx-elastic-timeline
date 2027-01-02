# OX-FIX.5 — Unplaced scene data fixture definitions

**Status:** Implementation and focused verification complete; see the [implementation record](../../test-artifacts/ox-fix5-unplaced-scene-data-fixture-definitions/README.md).
**Roadmap slice:** [OX-FIX.5 — Unplaced scene data fixture definitions](../../../ROADMAP.md#ox-fix5--unplaced-scene-data-fixture-definitions).
**Dependencies:** Completed OX-FIX.3 hourly fixture capability and OX-FIX.4 daily-board source binding.
**Planning references:** [OX-FIX.2 source-binding matrix](../../concepts/OX-FIX.2-exact-selected-time-source-binding/source-binding-matrix.md), [OX-FIX.3-1 plan](ox-fix3-1-shared-hourly-fixture-binding.md), [OX-FIX.3 plan](ox-fix3-validated-optional-fixture-capability.md), and [OX-FIX.4 plan](ox-fix4-daily-board-source-binding.md).

## Intended outcome

Add an app-owned, reusable definition and resolution contract for scene data fixtures. A definition gives a semantic fixture ID and the exact canonical source binding, unit, precision/formatting rule, time or interval meaning, available provenance and its limits, missing-value behavior, and accessible meaning. Resolving a definition against the active catalog and selected time preserves the exact source result and its support; it does not assign a scene coordinate or require artwork.

This slice establishes the definition layer over the hourly and daily binding contracts already implemented by OX-FIX.3-1 and OX-FIX.4. It must not create a second source selector. It should demonstrate the contract against representative existing bindings while leaving family-specific binding expansion to OX-FIX.8, OX-FIX.11, OX-FIX.14, and OX-FIX.17.

## Current behavior and constraints

- `HourlyFixtureFields` and `HourlyFixtureBindingResolver` provide app-owned typed field descriptors with canonical units, point or interval support, source-valid time, and distinct supplied, missing, or unsupported states. Point and accumulation selection are defined by OX-FIX.3-1.
- `DailyFixtureFields` and `DailyFixtureBindingResolver` preserve exact location-local date support, event instants, moon phase, origin where modeled, and independent missing/unsupported states. OX-FIX.4 owns high/low and the existing sun/moon bindings.
- Scene-pack v6's optional `dataFixtureFields` declaration selects a constrained subset of app-owned hourly capability fields. It is not a definition registry and cannot define source identity, units, formatting, placement, or missing behavior.
- The source matrix assigns planned fixture-family ownership separately from binding/UI implementation state. OX-FIX.5 must not move later-family responsibilities into the foundation slice.
- Catalog provenance is catalog-level. Typed weather-event evidence may include provider/code details, but it is separate from generic measurement provenance. Do not claim per-measurement provider identity or model issue time where the model has none.
- Existing Park surfaces and their composition remain unchanged. OX-FIX.6 owns scene/view selection and placement; OX-FIX.7 owns installed fixture acceptance.

## Scope and implementation approach

1. Trace the current hourly and daily binding result types, canonical field inventory, source matrix, and existing fixture-facing consumers. Define the smallest common fixture-definition/resolution abstraction that can refer to those contracts without duplicating their support selection or weakening their typed result states.
2. Give each definition a stable app-owned semantic ID and typed source reference. The definition should declare canonical unit, precision/formatting behavior, valid-time or interval/date meaning, available provenance and its limits, missing/unsupported presentation behavior, and concise accessible meaning. Keep values typed until formatting; preserve supplied zero as a value and never turn missing into zero or a clear condition.
3. Resolve definitions through the existing hourly or daily resolver matching their source type and selected catalog/window. Preserve each binding's exact support, selected instant or source date, source-valid time/event instant, origin or evidence when modeled, and missing/unsupported reason. A formatting or accessible description must not create a source value, source time, event, or provenance claim.
4. Add a small representative definition set sufficient to exercise the contract across support kinds and missingness. Include at least one hourly point and one hourly accumulation. For daily values, cover each distinct time shape already modeled by OX-FIX.4: a high or low with its source date and local-day support, a sun/moon event with its source date and exact event instant, and moon phase with its source date but no event instant or local-day interval. Preserve provider-supplied or derived origin and derivation support where the chosen high/low result exposes them. Reuse existing source fields; do not add provider mappings or claim all later fixture families are implemented.
5. Keep definitions independent of scene geometry and pack-authored display details. If a pack capability references a semantic ID or supported field, validate it against the app-owned definitions; packs may only select supported entries under the existing capability contract. Preserve v2–v6 pack compatibility and OX-FIX.3's validated optional capability behavior.
6. Record the definition contract and representative outcomes in the OX-FIX.5 implementation/evidence record. Update the roadmap status and source-binding matrix only as needed to accurately distinguish definition/resolution implementation from later family binding, placement, and UI state.

## Interfaces and invariants

- Semantic IDs, canonical source identity, units, support kind, formatting, missing behavior, and accessible meaning are app-owned. Data supplied by a scene pack cannot redefine them.
- A definition points to one exact canonical field and its existing hourly or daily binding contract. It does not choose a nearest fact, neighboring date, representative cell, unsupported fallback, or alternate interval.
- Resolved output preserves source value and canonical unit alongside selected instant and exact support. It retains the source-valid time for hourly facts, interval bounds for accumulations, source date/timezone for daily values, and exact event instant for sun/moon events where applicable.
- Supplied, missing, and unsupported remain distinct. Missing results have no numeric value or fabricated source-valid time; a supplied zero remains supplied. Preserve provider-supplied versus derived origin where the daily model exposes it.
- Precision/formatting is a presentation rule over a resolved canonical value. It must not change source binding, support, canonical value, or missing state. Accessible meaning describes the same value and temporal meaning that visual text presents.
- Provenance is limited to available catalog-level provenance and any separately modeled event evidence. Do not promote catalog provenance to per-measurement provenance.
- Definitions contain no coordinates, plane/depth, clipping, occlusion, artwork, or scene selection. Park composition and current fixture surfaces remain outside this slice.
- Existing hourly and daily resolver semantics, OX-FIX.3 pack capability validation, and v2–v6 compatibility remain intact.

## Acceptance and focused verification

- A definition can be declared with a stable semantic ID, exact source reference, canonical unit, formatting/precision rule, time/support meaning, provenance limits, missing behavior, and accessible meaning.
- Representative resolution proves the definition layer delegates to the existing source contracts: an hourly point and exact hourly accumulation interval retain their support; a daily high/low retains its source date and local-day support; a sun/moon event retains its source date and exact event instant; and moon phase retains its source date without an event instant or local-day interval. Daily high/low origin and derivation support are preserved where modeled. No selector is duplicated.
- For supplied results, verify the exact source value, unit, support, source-valid time or event/date semantics, and modeled origin/evidence survive resolution. Include a supplied zero where the chosen field permits it.
- For missing and unsupported results, verify the distinct reason and expected support/date are retained and no numeric value, source-valid time, or display fallback is fabricated.
- Formatting checks demonstrate configured precision and unit labeling while retaining the canonical resolved value. Accessible meaning communicates the same semantic value and time/support, including unavailable states.
- Pack-facing selection, if it consumes the new definition IDs, accepts only app-owned declared entries and cannot override units, formatting, source binding, missing behavior, or placement. Preserve existing v2–v6 manifest and runtime admission behavior.
- Focused tests cover the definition model, resolver delegation, serialization/validation only if the implementation actually crosses an existing pack boundary, and relevant hourly/daily contract parity. Record exact commands and results. No artwork board, installed capture, broad device matrix, or visual acceptance is required by this slice.

## Evidence targets

- `.codex/test-artifacts/ox-fix5-unplaced-scene-data-fixture-definitions/README.md` with exact source examples and verification commands/results.
- A compact source-derived contract table or test evidence showing semantic ID, canonical field, unit, support/time meaning, supplied/missing/unsupported outcome, and accessible/formatting result for representative fixture definitions. Daily examples distinguish local-day support, exact event instant plus source date, and date association without an event instant.
- Updated OX-FIX.2 matrix entries, if needed, that state OX-FIX.5 definition/resolution implementation separately from each family's later binding and UI work.
- Roadmap status updated at closeout; OX-FIX.6 remains the next dependent placement slice and OX-FIX.7 remains planned.

## Risks and unresolved questions

- The current hourly and daily binding results are intentionally different. A shared abstraction could hide whether a value is point-supported, interval-supported, date-associated, or an event instant. Keep support-specific typed detail visible in resolved results.
- The roadmap requires precision/formatting and accessible meaning but does not prescribe a localization framework, user-selected display units, or exact copy. Prefer existing app conventions where they exist; document any assumption and keep canonical units explicit. No product-level choice is currently required to establish the source-binding contract.
- The roadmap does not require all canonical fields to receive complete family definitions in OX-FIX.5. Keep representative foundation coverage distinct from later family binding work and do not mark later family slices implemented by association.
- If v6 pack declarations need to move from field IDs to semantic fixture IDs, verify compatibility and scope against the existing OX-FIX.3 contract before changing the wire schema. The default plan is to retain its current declaration contract unless source inspection demonstrates that OX-FIX.5 cannot be completed without a compatible additive change.

## Exclusions

- New provider fields, Open-Meteo mappings, weather classifications, or source-selection behavior.
- Full family binding coverage owned by OX-FIX.8, OX-FIX.11, OX-FIX.14, and OX-FIX.17.
- Scene/view fixture selection, layout, placement, artwork, or Park composition changes owned by OX-FIX.6 and later visual work.
- Installed UI acceptance, actual-app captures, and accessibility acceptance of placed surfaces owned by OX-FIX.7 and family acceptance slices.
- General-purpose third-party fixture registries or pack-authored source/formatting semantics.
