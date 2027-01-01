# OX-FIX.3-1 — Shared hourly source binding for scene data fixtures

**Status:** Implemented; OX-FIX.3-1 is complete before capability/runtime integration.
**Dependency:** Completed [OX-FIX.2 source-binding matrix](../../concepts/OX-FIX.2-exact-selected-time-source-binding/source-binding-matrix.md).
**Parent:** [OX-FIX.3 — Validated optional fixture capability and runtime behavior](ox-fix3-validated-optional-fixture-capability.md).

## Intended outcome

Every current or later scene data fixture that reads an hourly catalog field uses the field's declared support to select its source. An hourly point field uses the expected slot beginning at or before the selected instant. An accumulated field uses the expected half-open interval containing the selected instant and the fact at that interval's end. No fixture receives a value selected by nearest-fact or representative-cell lookup, and a missing point slot is not filled from a neighboring slot.

The point rule applies to every hourly point-supported field in the OX-FIX.2 matrix, including conditions and phenomena as well as numeric fields. It supersedes the current special condition carry-forward behavior for fixture-bound point values. Daily values and typed weather events keep their own support rules.

## Scope and implementation approach

1. Define one app-owned, field-specific hourly binding contract over the location-scoped catalog, `CatalogWindow`, and selected `Instant`. Enumerate its point and interval fields from the OX-FIX.2 matrix; field identity and units remain app-owned. Fields with no expected support remain unsupported rather than acquiring an inferred value.
2. Resolve every point field from the expected point slot whose one-hour half-open interval contains the selected instant. Return the expected slot, source-valid time when supplied, and supplied or missing state. Preserve zero. Never fall back to a neighboring point, a closest fact, or a representative display cell. The existing condition carry-forward exception is removed from fixture-bound point selection.
3. Resolve every accumulation field from the exact expected interval containing the selected instant. Require a matching interval on the fact whose `validTime` equals the interval end. Preserve interval bounds and end-row source-valid time; do not substitute a neighboring interval.
4. Migrate scene point readings to the point rule. Representative cells may continue to support visual geometry, but they do not choose the fact used by a data fixture.
5. Replace the forecast's nearest whole-fact selection as the source for hourly fixture values with field-specific bindings. Point and interval fields can resolve from different facts, so forecast fixture output must retain support and source-valid time per field rather than imply that every value came from one `factSample.validTime`.
6. Make the shared contract mandatory for OX-FIX.3's precipitation-probability and rain bindings and for later hourly fixture bindings in OX-FIX.5 and its dependent field slices. Update the OX-FIX.2 matrix with the implemented post-slice behavior.

## Interfaces and invariants

- Point support is `[slotStart, slotStart + 1 hour)`. The new slot owns an exact boundary. A missing fact or field at that slot stays missing; no neighboring-slot substitution is allowed.
- Accumulation support is `[start, end)`. The selected interval is sourced from the fact at `end`, and the fact's field interval must equal the expected interval.
- Each field result retains its own expected support and source-valid time. A combined forecast presentation cannot claim one shared source time when its fields resolve from different hourly slots or accumulation end rows.
- Numeric zero is supplied. An absent expected support, absent fact, and present fact with a null field remain distinguishable states.
- Catalog provenance remains catalog-level. No per-measurement provider identity is added.
- Typed weather-event selection remains on its event-hour path. Daily summaries, daily amounts, and astronomical values remain on their local-date support and are owned by OX-FIX.4. Decorative interpolation may continue for appearance, but it is not a reported fixture value.
- Future fixture bindings must declare their support type and use this app-owned resolver. Pack declarations can select only supported app field IDs and cannot supply weather facts or selection policy.

## Acceptance and verification

- Coverage checks exercise every current hourly point and accumulation field listed in the OX-FIX.2 matrix. Numeric fields, conditions, and phenomena use point-slot support; rain, total precipitation, and snowfall use their exact interval support. Fields without mapper-provided support remain absent.
- Point tests select the 19:00 fact at 19:42, the 19:00 fact through 19:59:59, and the 20:00 fact at exactly 20:00. A missing 19:00 fact remains missing even when 20:00 is supplied. Tests cover supplied zero and null fields.
- A condition test covers the current carry-forward case: with the 20:00 condition fact absent and eligible 19:00 and 21:00 facts supplied, selection at 20:00 returns the 20:00 slot as missing rather than carrying the 19:00 condition.
- Accumulation tests select `[20:00,21:00)` at 20:00 from the 21:00 fact and cover missing end rows, null amounts, mismatched interval bounds, and supplied zero.
- Forecast and scene outputs agree for each field they both expose on selected support, source-valid time, value, and missing state. Forecast output retains per-field source support when point and accumulation values come from different facts.
- Existing typed event-hour and daily-date behavior remains unchanged. No fixture formatting, placement, artwork, or installed acceptance is added here.
- Run focused forecast-projection and scene point/interval tests; record exact commands, outcomes, source examples, and limitations in the slice test-artifact record.

## Exclusions and deferred work

This slice does not add a scene-pack capability or change manifest versions; OX-FIX.3 owns that integration. It does not change typed event-hour selection, OX-FIX.4 daily binding, weather artwork, fixture formatting/accessibility meaning, Park placement, or installed fixture acceptance.

## Resolved implementation detail

The nearest whole-fact sample remains for existing forecast presentation consumers. Forecast and scene fixture-facing consumers read the shared field-specific `HourlyFixtureBindings`; they do not infer a shared source time across fields.

## Implementation record

See the [OX-FIX.3-1 implementation and verification record](../../test-artifacts/ox-fix3-1-shared-hourly-fixture-binding/README.md).
