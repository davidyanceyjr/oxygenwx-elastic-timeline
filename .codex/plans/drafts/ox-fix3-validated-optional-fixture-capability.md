# OX-FIX.3 — Validated optional fixture capability and runtime behavior

**Status:** Implemented and focused verification passed. OX-FIX.3 capability/runtime integration follows OX-FIX.3-1 in the [current roadmap](../../../ROADMAP.md). See the [implementation and test record](../../test-artifacts/ox-fix3-validated-optional-fixture-capability/README.md).
**Dependencies:** Completed [OX-FIX.2 source-binding matrix](../../concepts/OX-FIX.2-exact-selected-time-source-binding/source-binding-matrix.md) and [OX-FIX.3-1 shared hourly fixture binding](ox-fix3-1-shared-hourly-fixture-binding.md).

## Intended outcome

Add a validated optional scene-pack capability and expose its selected-time results at an app-owned runtime boundary. The initial supported fields are precipitation probability as a point value and rain amount as an accumulation value. Packs select supported fields; the app resolves their values and owns their meaning and presentation.

## Scope and implementation approach

1. Add manifest v6 / renderer policy 5. Keep `optionalCapabilities` as the existing required root array. Add `world.data-fixtures.hourly` as an optional-capability ID and `dataFixtureFields` as an optional root array. When the capability is absent, `dataFixtureFields` must also be absent; `optionalCapabilities: []` means no optional capabilities. When the capability is present, require `dataFixtureFields` to contain one or both supported IDs: `weather.precipitation-probability` and `weather.rain-amount`. Reject an empty array, duplicates, unknown IDs, malformed values, or either declaration without its counterpart. Bound the array to two entries and retain the existing manifest byte and JSON-token limits.
2. For v6, allow the existing v3–v5 optional capability IDs (`world.sky.fixed-tint`, `world.fixture.emitter-anchor`, and `world.wind-debris.sprites-png`) alongside the new data-fixture capability, subject to each existing declaration and resource rule. Keep the v5 multi-plane base contract: four PNG resources without wind-debris sprites, seven with them. The data-fixture declaration adds no resources. Do not alter v2–v5 decoding or admission.
3. Extend manifest decoding and typed manifest data to carry the validated field subset. Preserve the exact validated declaration through installation, persisted-generation encoding and decoding, and runtime admission after generation reload. The installed record must retain enough validated manifest data to restore the same field subset; restoring a v6 generation must accept and revalidate its v6 manifest instead of dropping it as an unsupported version. Keep existing v2–v5 persisted-generation compatibility unchanged. The cross-consumer selection migration is owned by OX-FIX.3-1.
4. At the app-owned runtime boundary, expose the validated declaration and resolve only its declared field subset using the OX-FIX.3-1 field-specific resolver, selected location-scoped catalog, and selected `Instant`. With no data-fixture capability, expose no fixture-result view. Keep the resolver's existing full binding set available to its forecast and scene consumers; do not treat undeclared bindings as pack-requested fixture results. Keep Park composition and layout stable.

## Interfaces and invariants

- App-owned field identifiers determine canonical source fields and units; pack input can only select supported identifiers.
- Each exposed result carries the selected `Instant`, app-owned field identity and canonical unit, expected support when available, nullable source-valid time, and either a supplied numeric value or a distinct missing reason. Supplied zero is valid. Missing results have no source-valid time or numeric value; absent expected support has no support, while missing facts/fields retain expected support. Accumulation results retain exact interval bounds. No capability means no fixture-result view. Kotlin type and property names are implementation details.
- OX-FIX.3-1 owns hourly point and accumulation support selection. This capability filters its validated field subset through those shared rules; it does not define alternate support or source-selection behavior.
- Catalog provenance is catalog-level; no per-measurement provider identity is claimed. Event evidence is separate.
- Existing v2–v5 manifest schemas, pack identities, resource validation, and pack-admission contracts remain unchanged. V6 adds only the specified capability/field declaration to the existing v5 multi-plane contract and may combine it with the existing optional capabilities under their existing rules.
- Packs cannot define field identity, units, support policy, formatting, placement, or missing behavior.

The supported fields map to these supplied and missing states. A present canonical fact with a null field does not reveal whether upstream JSON omitted the value or supplied JSON null.

| Field and unit | Supplied | Missing reasons |
| --- | --- | --- |
| Precipitation probability, `CatalogField.PRECIPITATION_PROBABILITY_PERCENT`, percent | A numeric value at the selected expected point slot, including `0`; source-valid time is that fact's `validTime`. | No selected expected point support; no fact at the selected expected slot; or a fact at that slot with a null probability field. |
| Rain amount, `CatalogField.RAIN_AMOUNT_MILLIMETERS`, millimeters | A numeric value, including `0`, from the fact at the selected expected interval's end whose rain interval matches its exact `[start, end)` bounds; source-valid time is the interval end. | No expected interval containing the selected instant; no fact at the expected interval end; a fact there with a null rain field; or a rain value whose interval does not match the expected bounds. |

## Acceptance and verification

- Focused decoder and runtime-admission checks cover: required `optionalCapabilities` omitted or malformed; an empty optional-capability array; no fixture capability and no `dataFixtureFields`; either supported field by itself; both fields together; empty and duplicate field lists; unknown field IDs; malformed property types; capability without fields; fields without capability; and unsupported capability IDs. Confirm that supported existing capabilities remain accepted alongside this capability and retain their own declaration requirements.
- Verify v6 resource validation for the four-resource base shape and the seven-resource wind-debris shape, with and without the data-fixture capability. Confirm the data-fixture declaration does not change resource counts. Existing v2–v5 identity and admission checks remain separate compatibility sentinels.
- Resolver checks cover supplied and zero values, every missing reason in the table, probability selection at 07:00 and 07:59:59, the 08:00 boundary, a missing 07:00 fact with a supplied 08:00 fact, rain selection, and its exact interval boundary. OX-FIX.3-1 covers the all-field selection and cross-consumer cases.
- Record parity for both supported fields against their scene and forecast paths, using the support and source-valid-time contract above.
- Focused end-to-end checks confirm existing v2–v5 fixture manifests retain their identities and admission behavior, including resource validation and persisted-generation restoration. Verify the v6 declaration and selected field subset through decoding, installation, persisted-generation encoding and decoding, runtime admission after generation reload, and result exposure.
- Record exact commands, results, source examples, and limitations in the slice test-artifact record. Runtime-only behavior uses source-derived evidence; installed visual acceptance belongs to OX-FIX.7.

## Exclusions and deferred work

OX-FIX.4 owns daily-board binding. OX-FIX.5 owns reusable fixture definitions, formatting, accessibility meaning, and broader field coverage. OX-FIX.6 owns Park placement; OX-FIX.7 owns installed acceptance. This slice does not add weather artwork, new provider fields, or a general fixture registry.
