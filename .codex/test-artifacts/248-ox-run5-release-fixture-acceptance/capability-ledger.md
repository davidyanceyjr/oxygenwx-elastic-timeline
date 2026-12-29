# OX-RUN.5 capability and extension ledger

This ledger describes the accepted v3 `registered-multi-plane` contract and
the one installed Release fixture. It separates public pack declarations from
app-owned rendering and from evidence level. No public capability was added
by OX-RUN.5.

## Public v3 contract

Manifest version 3, renderer policy 2, engine compatibility 1 and
`worldDefinitionRef=registered-multi-plane` are an exact closed contract.
The required capability set is exactly `world.planes.image-png` plus
`world.receiver.mask-png`. The only optional capability is
`world.sky.fixed-tint`; it must appear exactly when the two-value `skyProfile`
is present. Unknown capabilities and additional declaration shapes reject.

| Capability | Public input and role | Omission/default | OX-RUN.5 evidence | Extension owner |
| --- | --- | --- | --- | --- |
| `world.planes.image-png` (required) | Exactly three unique same-grid PNGs bound once each to Background, Middleground and Foreground. Fixed compositing order is Background → Middleground → Foreground. The pack supplies artwork, not executable draw logic. | Required. A missing, extra, duplicated or invalid required binding rejects the complete definition; the contract has no partial-plane fallback. | PACK.5 definition/resource acceptance; RUN.2 decode/candidate accounting; RUN.3 trusted composition proof; this cycle's independent non-debuggable Release import, publication, draw and visible UI capture. | Future object registrations are OX-OBJ.1 and later leaves, each bounded to a separately reviewed declaration. |
| `world.receiver.mask-png` (required) | Exactly one fourth same-grid alpha mask, bound to a Foreground receiver with half-open source-pixel bounds. Mask and Foreground alpha clip app-owned response. It contains no callback, shader or weather rule. | Required. Missing, invalid or out-of-grid mask/receiver rejects the complete definition. | PACK.5 acceptance; RUN.2 decode; RUN.3 receiver registration; RUN.5 Release visible Sun/daylight response at the walkway role. | Surface treatments are OX-SURF.1 eligibility followed by one role at a time in OX-SURF.2–.5. |
| `world.sky.fixed-tint` (optional) | Exactly two integer ARGB values: `skyTintArgb=0x663D638E` and `horizonTintArgb=0x66C28368`. The palette is selected only for an available selected-time lighting frame. | If omitted, there is no pack palette overlay; app-owned weather-sky selection and existing base fallback remain. If present, `skyProfile` is mandatory. | PACK.5 definition acceptance and RUN.3 trusted mapping; app-owned source boundary reviewed. Current RUN.5 weather/lighting screen is not an isolated palette comparison. | New sky policy must use PACK's version and omission rules and have its own installed proof if it changes visible behavior. |

Version policy: changing v3 root/nested shape, field meaning or cardinality
requires a new `manifestVersion`. Adding, removing, renaming or changing a
public capability's meaning or omission behavior requires a new
`rendererPolicyVersion`. V2 remains unchanged. The accepted v3 schema is not
a generic resource or callback registry.

## Four declared resources and accepted limits

| Binding | Resource | Encoded bytes | Declared grid | RGBA8888 estimate |
| --- | --- | ---: | ---: | ---: |
| Background / `plane-background` | `assets/world/background.png` | 1,176,132 | 887 × 1774 | 6,294,152 B |
| Middleground / `plane-middleground` | `assets/world/middleground.png` | 1,000,733 | 887 × 1774 | 6,294,152 B |
| Foreground / `plane-foreground` | `assets/world/foreground.png` | 1,726,943 | 887 × 1774 | 6,294,152 B |
| Foreground receiver / `receiver-walkway` | `assets/world/walkway-mask.png` | 12,934 | 887 × 1774 | 6,294,152 B |
| **Totals** | **4 unique PNG resources** | **3,916,742 B** | **1,573,538 pixels each** | **25,176,608 B** |

The fixture ZIP is 3,919,130 bytes. The PACK.5 v3 definition limits are:

| Quantity | Enforced limit | Meaning |
| --- | ---: | --- |
| Manifest UTF-8 bytes | 16,384 B | Definition parser input cap. |
| Manifest nesting / JSON tokens | depth 4 / 256 tokens | Parser work cap. |
| References and resource files | exactly 4 / 4 | Cardinality, with each declared ref used exactly once. |
| ZIP central-directory bytes | 16,384 B | Archive metadata cap after v3 dispatch. |
| ZIP archive bytes | 8,429,568 B | Encoded archive cap. |
| Encoded bytes per resource | 2,097,152 B | Each PNG cap. |
| Encoded bytes total | 8,388,608 B | Sum of resource payload caps. |
| Canvas axis / total pixels | 2,048 / 2,097,152 px | Positive dimensions; checked product. |
| Optional sky values | exactly 2 integer ARGB fields | No extra palette keys or roles. |

These are PACK definition/archive limits, not decoded-memory accounting.
RUN.2's separate acquisition policy is:

| Quantity | RUN.2 accepted bound or evidence |
| --- | ---: |
| Decoded bytes per resource | width × height × 4, maximum 8,388,608 B |
| Decoded bytes per candidate | 33,554,432 B |
| Live candidate slots / in-flight decodes | 2 / 1 |
| Encoded input accounting | 2 copies of the new generation's encoded resources |
| Sequential decode scratch reserve | one largest decoded resource, at most 8,388,608 B |
| Metadata/buffer reserve | 1,048,576 B per acquisition |
| Admission ceiling | 100,663,296 B (96 MiB) |
| Maximum accounting case | 93,323,264 B (89 MiB) |
| Pixel 3 XL cold / retained-candidate measured accounting peaks | 40,352,820 B / 65,529,428 B |

The accounting model is old retained decoded allocations + new decoded
allocations (or pre-decode estimate) + twice the exact new encoded byte count
+ largest decoded resource as scratch reserve + 1,048,576 B. It is not process
RSS, total heap, allocator overhead or GPU residency. RUN.5 Release logs show
25,176,608 retained decoded bytes for one fixture candidate. A transient
same-fixture replacement snapshot showed two slots and 50,353,216 retained
decoded bytes, later returning to one slot and 25,176,608 bytes. Neither
snapshot is a new admission peak. See RUN.2 `report.json` and
`load-verification.md` for the actual measured accounting report.

## App-owned operations and defaults

The manifest supplies no weather, selected time, location, Sun/Moon model,
fog/cloud/rain/snow, light response, exact text, gesture routing or provider
callback. The application owns these operations and feeds them from existing
selected-time and scene contracts.

| Operation | Owner/default | Evidence level in this package |
| --- | --- | --- |
| Weather-sky selection, baseline fallback and any palette application | App-owned selected-time rendering. If the optional palette is absent, use the existing weather sky and base fallback. | Source-reviewed and inherited RUN.3 mapping; not isolated in the RUN.5 capture. |
| Day/night and solar input | `EnvironmentalLightingState` carries the selected instant and projected lighting; solar availability requires complete events and above-horizon position. | Source-reviewed; RUN.5 screenshot supplies a daytime selected-time observation. |
| Directional Park solar response | App-owned policy gates on selected-time mode, available Sun direction, positive elevation and receiver orientation. The pack contributes only Foreground image, mask and bounds. | RUN.3 trusted role proof plus RUN.5 Release qualitative visible comparison. |
| Sun cue, clouds, fog, precipitation, Moon, stars, emitters and other atmosphere | App-owned scene composition, supported-time and source rules. These are not new v3 declarations. | Mostly source-reviewed/inherited. RUN.5 is not a weather-state cross-product or future artwork certification. |
| Location, weather facts, selected-time disclosure, timeline axes and gestures | App-owned existing catalog and UI contract. Theme switching does not trigger a forecast-source load or catalog save. | Fresh Release selection, hourly entry/scrub/switch/exit, NOW capture and before/after ledger events. |
| Generation selection, candidate lifetime and safe restoration | App-owned import, storage, selection and owner lifecycle. Complete validated candidate publication; one-shot startup restore; existing bundled fallback. | RUN.1–4 lifecycle evidence plus RUN.5 independent Release fixture, switch, cleanup and final no-saved-world launch. |

## Future capability increments

These future slices are roadmap handoff requirements, not current public roles.
Every increment should name one bounded public role, exact versioned
capability ID, permitted inputs/assets/geometry and size limits, omission and
rejection behavior, trusted app consumer, legacy compatibility, and an
independently installed Release proof when the change is visible. Runtime
wiring alone must not be described as authorability. Unknown declarations
must keep the current reject behavior; optional absence must preserve the
recorded safe default.

| Future area | Required next contract work | App-owned boundary to preserve | Roadmap sequence |
| --- | --- | --- | --- |
| Environmental objects (OBJ) | Begin with OX-OBJ.1: one existing static scene-local object, stable identity, finite bounds/anchor, depth/order, neutral art and only justified optional motion/receiver eligibility. Declare exact asset and parameter limits and omission/rejection policy. Do not define a generic object engine or callbacks. | Motion, selected-time/wind binding, draw owner, gesture ownership and exact banner text remain app-owned. Separate banner geometry from its live information. | OX-OBJ.1 declaration; OX-OBJ.2 vegetation; OX-OBJ.3 water; OX-OBJ.4 banner integration. |
| Surface states (SURF) | OX-SURF.1 first establishes supported input, explicit eligibility, neutral unknown behavior and deterministic receiver precedence. Then add one wet, snow, frost or seasonal response at a time with one bounded optional role and asset/mask limits. | Do not infer active conditions from probability, carry old precipitation, or let pack data author weather tests/expressions. Existing receiver response and weather truth remain app-owned. | OX-SURF.1 policy; OX-SURF.2 wet; OX-SURF.3 snow; OX-SURF.4 frost; OX-SURF.5 integration. |
| Information surfaces (INFO) | OX-INFO.1 records canonical existing fields, support, units, source-valid timing and formatter ownership. OX-INFO.2 may then declare one optional bounded surface anchor and permitted binding reference, with contrast/occlusion limits and safe omission. | Exact weather binding, formatting, accessibility meaning, critical-fact fallback and gesture routing remain app-owned; no executable formatting or provider access in a pack. | OX-INFO.1 binding inventory; OX-INFO.2 optional anchor; OX-INFO.3 integrated readability. |

Do not activate these slices from this ledger. Their plan gates and
dependencies remain controlling. Any public schema or policy extension returns
to its own Gate 1 with alternatives, compatibility effects, validation
evidence and owner approval.

## Evidence index and limits

- PACK.5 definition and resource values: [definition acceptance](../243-ox-pack5-definition-acceptance/README.md), [`SCENE_PACK_DEFINITION_ACCEPTANCE.md`](../../../docs/SCENE_PACK_DEFINITION_ACCEPTANCE.md), and [`SCENE_PACK_MANIFEST_V3.md`](../../../docs/SCENE_PACK_MANIFEST_V3.md).
- RUN.2 accounting and measured peaks: [`load-verification.md`](../245-ox-run2-bounded-world-candidate/load-verification.md) and `report.json`.
- RUN.1 installed-generation boundary: [`README.md`](../244-ox-run1-atomic-multiresource-install/README.md) and [`install-verification.md`](../244-ox-run1-atomic-multiresource-install/install-verification.md).
- RUN.3 trusted map and Sun pair: [`README.md`](../246-ox-run3-trusted-world-composition/README.md) and [`world-mapping-matrix.md`](../246-ox-run3-trusted-world-composition/world-mapping-matrix.md).
- RUN.4 release route and prior unchanged lifecycle evidence: [`README.md`](../247-ox-run4-release-pack-activation/README.md).
- LS.7 lighting integration and ATM.7 atmosphere boundaries: [LS.7 evidence](../223-oxls7-production-lighting-integration/README.md) and [ATM.7 evidence](../233-ox-atm7-production-integration/README.md). LS.7 uses matched Debug pairs; ATM.7 uses selected SIMULATED Debug replay, not this Release fixture.
- RUN.5 fresh Release logs and images: this directory's `resumed-release-*`, `hourly-*`, `daily-*`, `now-*` and `resume-cleanup-*` artifacts, indexed in the cycle [README](README.md).
- Source anchors: `WorldPackCompositionAdapter.kt`, `WorldPackRuntimePolicy.kt`, `CatalogTimeLabScreen.kt`, `ReleaseWorldSelection.kt`, `EnvironmentalLightingState.kt` and `UrbanParkDirectionalSolarResponse.kt` under `app/src/main/java/com/oxygen/weather/timeline/`.

This ledger covers one fixture on one device. It does not certify arbitrary
archives, future roles, final original Atmosphere art, Play signing, all-device
behavior, accessibility parity or a process-wide memory ceiling.
