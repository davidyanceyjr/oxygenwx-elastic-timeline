# OX-LGT.3 — Deterministic lighting state contract

## Outcome

Added pure selected-time lighting state types and an adapter over the existing
`SceneReading` and `SceneVisualState`. Added a Compose `DrawScope` backend seam
that accepts the resolved state. Nothing calls the seam yet, so the production
scene drawing and visible behavior remain unchanged.

## State contract

- `selectedInstant` is copied from `SceneReading`; the adapter reads no device
  clock, timezone, zoom, or animation state.
- Solar and lunar values already belong to the active catalog location and
  selected instant; the adapter neither stores a second location nor runs an
  astronomy model.
- Sun and Moon use separate `Natural` identities. Their azimuth is clockwise
  from true north in degrees, normalized to `[0, 360)`, and elevation is
  geometric degrees in `[-90, 90]`. These values remain in the astronomical
  frame; no screen-space or theme direction is inferred here. Selection is an
  absolute `Instant`; the adapter does not apply a timezone offset.
- Sun direction is available only when the existing solar position exists.
  `solarPhase` and `solarEvents` are copied independently. A calculated
  direction does not complete a missing event pair or change `UNAVAILABLE`.
- Moon direction and phase inputs pass through the existing
  `LunarAstronomicalState`; null stays unavailable. Phase-cycle fraction is
  unitless (`0` new, `.5` full, wrapping at `1`); phase angle is degrees (`0`
  full, `180` new); illumination is a fraction in `[0, 1]`; trend remains
  waxing or waning. None is recalculated or converted into a brightness curve.
- Cloud cover is an existing `SceneVisualState.cloudFraction` in `[0, 1]`.
  Missing or invalid values map to `Unavailable`, distinct from clear (`0`).
  No attenuation is calculated. The legacy local-hour `daylight` field is not
  consumed. Explicit atmosphere preview identity is retained.
- Theme-local source IDs are namespaced by `themeId` and `lightId`, separate
  from natural sources. The adapter rejects duplicate theme IDs and snapshots
  the declarations. Geometry, color, and activation remain future theme input.
- The Canvas backend boundary consumes only `SceneLightingState`. Theme code
  owns the call point, clipping, transform, ordering, and receiver geometry.
  There is no renderer implementation or production call site in this slice.

The example missing-event state includes a calculated Sun direction but a
null/incomplete solar event pair and `LightPhase.UNAVAILABLE`. This preserves
the independent typed inputs without creating an event or a Sun cue.

## Verification

- `./gradlew :app:testDebugUnitTest --tests 'com.oxygen.weather.timeline.presentation.lighting.SceneLightingStateAdapterTest'` — passed; 8 tests, 0 failures, 0 errors, 0 skipped.
- The focused tests cover repeated selections around an intervening selection, missing solar events, unavailable Sun/Moon astronomy, lunar phase pass-through, known and missing cloud cover, explicit preview identity, source ID separation, duplicate IDs, immutable declaration snapshots, and azimuth normalization at 360 degrees.
- No visual or interaction acceptance is claimed because OX-LGT.3 adds no render call site or visible output.
- Existing Pixel reference: `.codex/test-artifacts/oxygen-lgt-2-preview/pixel-baseline-reference.png` (Pixel 3 XL, API 31). It documents the unchanged Urban Park scene before the debug lighting preview.
- No device capture was needed for this nonvisual state contract. The test compiles the new backend seam and production source.

## Board

- Behavior board source/render: `.codex/concepts/OX-LGT.3-lighting-state-contract/behavior.dot`, `.svg`, `.png`.
- No UI artwork board applies because visible output is unchanged.
- The behavior board was rendered and displayed after implementation. The product owner approved the current behavior board package on 2026-12-14. Approval applies to the package fingerprints below and the contract scope shown; it does not claim installed visual acceptance or production lighting integration.

SHA-256 fingerprints:

| File | SHA-256 |
| --- | --- |
| `behavior.dot` | `9eab064e1c18d6591d15ea12bd4a3c65abe0a5a134dcc21ed83313381e7edd5c` |
| `behavior.svg` | `d00a5d28e66c24853cda31fa8e6edaae477b9e9d8d6f12db32163b0f345c6e9c` |
| `behavior.png` | `55b46dbafa348e5aad9106c74d488b9850016fab0b187be5581b72309894683c` |

## Workflow and limits

This is an experimental slice selected directly by the owner. The standard
board-before-implementation order was intentionally not enforced. No
conventional cycle was created and `.codex/current.md` remains `IDLE`. The
downloaded lighting proposal has not been admitted into `docs/ROADMAP.md`.

The slice does not choose a backend, add AGSL, define scene-space direction
mapping, define receiver geometry, compute illumination, attenuate light for
weather, integrate production drawing, or change theme artwork. Those remain
separate decisions and slices. Board owner review is still pending.
