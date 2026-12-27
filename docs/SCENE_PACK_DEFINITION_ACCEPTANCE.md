# Scene-pack definition acceptance: registered Park fixture

Cycle `243-ox-pack5-definition-acceptance`, slice OX-PACK.5. This record
accepts the exact registered Park fixture as a v3 definition and resource set.
It documents decoder and validator acceptance; it does not claim installation,
bitmap decoding, trusted external-pack composition, or activation.

## Authoring and handoff

Start with the closed v3 example at
[`scene-pack-examples/multi-plane-fixture-v3.json`](scene-pack-examples/multi-plane-fixture-v3.json)
and its four declared PNGs in
[`scene-pack-examples/multi-plane-fixture-v3/`](scene-pack-examples/multi-plane-fixture-v3/).
The local builder checks the complete source tree, schema, references, PNG
metadata and digests, then writes a deterministic data-only ZIP. Its usage and
limitations are in [`SCENE_PACK_BUILDER.md`](SCENE_PACK_BUILDER.md).

The definition handoff has two existing boundaries:

1. `ScenePackManifestDecoder.decode(InputStream)` returns a typed
   `ScenePackManifestV3` inside `AcceptedV3`, or a bounded `Rejected.reason`.
2. `ScenePackResourceValidator.validate(File)` returns the complete validated
   `AcceptedV3` set with `.manifest`, `.assetsByPath`, and `.contentIdentity`,
   or a bounded rejection with no partial resource set. `AcceptedV3` copies
   resource arrays on construction. Each `.assetsByPath` access returns a new
   map and new byte arrays.

The builder proves a reproducible archive, and the validator proves definition
and encoded-resource acceptance. Source review confirms the existing installer
handles the v3 result by returning `REJECTED` with `OX91_MANIFEST_REJECTED`
before writing anything.
The debug WORLD.3 fixture proves a same-art trusted declaration and selected
operations; it does not prove a public external-pack mapping. RUN.1 owns
installed generation storage, RUN.2 owns bitmap decoding and candidate/overlap
admission, and RUN.3 owns the trusted composition mapping.

## Accepted archive and provenance

The fresh archive was built from the committed fixture source, compared
byte-for-byte with PACK.2's published builder artifact, and passed the focused
validator acceptance test.

| Archive fact | Accepted value |
| --- | --- |
| Bytes and SHA-256 | 3,919,130; `e2cf08717c82ee1b0522816b0b0adf21bae975a842273e5286c7cd5840576075` |
| OX-54 content identity | `sha256:afafd444b9393f118ee60ee9505fff8ef95ccc022dbb430b53fa521f4a68f50e` |
| Members | Root `manifest.json` plus exactly four declared PNG resources; 5 total entries |
| Uncompressed member total | 3,918,478 bytes |
| ZIP profile | Classic single-disk, stored, unencrypted; fixed 1980-01-01 timestamp; regular non-executable 0644 member mode; no extras or comments |
| Central directory | 355 bytes; no archive comment |
| Manifest | 1,736 bytes; SHA-256 `1a84944f092e590316d7652222a0022d0a6a8ff006b7e7658bd5981887648c42` |
| Definition identity | `(manifestVersion, rendererPolicyVersion) = (3,2)`, engine compatibility `1`, `worldDefinitionRef = registered-multi-plane` |
| Public capabilities | Required: `world.planes.image-png`, `world.receiver.mask-png`; optional: `world.sky.fixed-tint` |
| Fixed sky profile | `skyTintArgb=0x663D638E`, `horizonTintArgb=0x66C28368` |
| Canvas and receiver | 887 × 1774; Foreground receiver bounds `(298,1208,698,1773)`, top-left source pixels and half-open right/bottom edges |

All four PNGs are 8-bit RGBA, color type 6, non-interlaced, and have matching
887 × 1774 IHDR dimensions. Each has 1,573,538 pixels and a conservative
6,294,152-byte RGBA8888 estimate.

| Public binding | Archive resource | Committed app-owned source | Encoded bytes | SHA-256 | RGBA8888 estimate |
| --- | --- | --- | ---: | --- | ---: |
| `Background` / `plane-background` | `assets/world/background.png` | `app/src/main/res/drawable-nodpi/urban_park_background.png` | 1,176,132 | `518a1f7d051c5d034324ff41ef4c9d9bdc9793cad77dfa6d8e1d81efcfae2f85` | 6,294,152 |
| `Middleground` / `plane-middleground` | `assets/world/middleground.png` | `app/src/main/res/drawable-nodpi/urban_park_middleground.png` | 1,000,733 | `335b83c9f9a7e9fab5e0f6f72c2909b24bc8ce50d7d8e0f79ab672beb9bab0dd` | 6,294,152 |
| `Foreground` / `plane-foreground` | `assets/world/foreground.png` | `app/src/main/res/drawable-nodpi/urban_park_foreground_matte.png` | 1,726,943 | `793d571aee363a2389172d11c3d4fc3c5e14f32bffec063424f958191941e183` | 6,294,152 |
| Foreground receiver / `receiver-walkway` | `assets/world/walkway-mask.png` | `app/src/main/res/drawable-nodpi/urban_park_walkway_solar_mask.png` | 12,934 | `1f80e96a26af799194dec87f206f507434d5a6f688a513c5811de0829f3f2bed` | 6,294,152 |

The four PNG payloads total 3,916,742 encoded bytes and 25,176,608 estimated
RGBA8888 bytes. The archive manifest matches the standalone example, and each
PNG member matches both its fixture copy and the app-owned source byte for
byte. `CatalogWorld3FixtureDeclaration` confirms the three plane resource
bindings, the same-grid Foreground mask, exact palette, and receiver bounds.
`RegisteredWorldComposition` requires positive equal-grid planes, a positive
same-grid mask, and non-empty in-image bounds. Plane alpha and receiver-mask
alpha clip their respective draws; the receiver response is also clipped by
the Foreground source alpha. These facts describe the existing same-art debug
fixture and do not confer external-pack trust.

## Definition limits and runtime estimates

The first two ZIP metadata ceilings are shared legacy limits applied before
manifest dispatch. Smaller v3 archive ceilings run after the manifest decodes
as v3. This distinction preserves the existing v2 path.

| Quantity | Fixture actual | Enforced definition limit | Headroom | Enforcing interface / owner |
| --- | ---: | ---: | ---: | --- |
| UTF-8 manifest bytes | 1,736 | 16,384 | 14,648 | `ScenePackManifestDecoder.decode`; PACK.3 |
| Manifest nesting / JSON tokens | Accepted closed fixture | Depth 4 / 256 tokens | Exact token headroom not recorded | `ScenePackManifestDecoder.decode`; PACK.3 |
| Asset references / resource files | 4 / 4 | Exactly 4 of each | 0 cardinality headroom | `ScenePackManifestDecoder.decode` / `ScenePackResourceValidator.validate(File)`; PACK.3 / PACK.4 |
| Reference IDs / paths | Longest actual ID 18 ASCII bytes / path 29 ASCII bytes; 3 path segments | IDs ≤64 bytes; paths ≤194 bytes, 1–3 segments, each ≤64 bytes | 46 ID bytes / 165 path bytes to max | `ScenePackManifestDecoder.decode` / `ScenePackResourceValidator.validate(File)`; PACK.3 / PACK.4 |
| ZIP entries | 5 | 64 shared initial ceiling; 16 for decoded v3 | 59 shared / 11 v3 | `ScenePackResourceValidator.validate(File)`; PACK.4 |
| Central-directory bytes | 355 | 65,536 shared initial ceiling; 16,384 for decoded v3 | 65,181 shared / 16,029 v3 | `ScenePackResourceValidator.validate(File)`; PACK.4 |
| Complete stored ZIP bytes | 3,919,130 | 8,429,568 for decoded v3 | 4,510,438 | `ScenePackResourceValidator.validate(File)`; PACK.4 |
| Manifest member | 1,736 | 16,384 bytes | 14,648 | Decoder read bound; PACK.3 / PACK.4 |
| Each encoded PNG | 1,176,132 / 1,000,733 / 1,726,943 / 12,934 | 2,097,152 each | 921,020 / 1,096,419 / 370,209 / 2,084,218 | Actual resource reads; `ScenePackResourceValidator.validate(File)`; PACK.4 |
| Encoded PNG aggregate | 3,916,742 | 8,388,608 | 4,471,866 | Checked actual-byte accumulation; `ScenePackResourceValidator.validate(File)`; PACK.4 |
| Canvas axes | 887 × 1774 | 1–2048 each | 1,161 width / 274 height to maximum | `ScenePackManifestDecoder.decode`; PACK.3 |
| Canvas pixels | 1,573,538 | 2,097,152 | 523,614 | Checked width × height; PACK.3; IHDR agreement in PACK.4 |
| Four-resource RGBA8888 estimate | 25,176,608 bytes | 33,554,432 bytes at the maximum pixel count | 8,377,824 arithmetic bytes | Estimate only; RUN.2 owns decoded-resource admission |

Manifest depth and token ceilings are enforced, but this inventory does not
claim an exact Jackson token count or token headroom. PNG checks validate the
container and IHDR metadata; they do not inflate IDAT or prove pixel-stream
decodability.

V2 retains its exact prior resource limits: 1,572,864 bytes per resource and
1,572,864 bytes aggregate. The older Olive candidate path in
`FirstCityCanopyCandidateLoader.estimate`, `.admit`, and `.withinBudget`
uses `encoded resource bytes + width × height × 4 + 524,288 reserve bytes`,
admitted at `≤ 8,388,608 bytes`. That is the existing single v2 candidate
estimate; it is not a decoded-only ceiling or a v3 policy.

The fixture and maximum estimates are arithmetic, not measured Android memory:

```text
fixture decoded set = 887 × 1774 × 4 bytes × 4 resources = 25,176,608 bytes
maximum decoded set = 2,097,152 pixels × 4 bytes × 4 resources = 33,554,432 bytes
two fixture decoded sets = 2 × 25,176,608 = 50,353,216 bytes
two fixture encoded sets = 2 × 3,916,742 = 7,833,484 bytes
two decoded + two encoded sets = 58,186,700 bytes, before overhead
```

The existing 50,331,648-byte (48 MiB) candidate planning figure is provisional.
It is not a measured peak, an enforced v3 limit, or a two-candidate budget;
the two-decoded-plus-two-encoded fixture arithmetic above is 7,855,052 bytes
larger before overhead.

RUN.2 must assign actual lifetimes and ownership to this accounting model:

| Phase / allocation | Symbol | Current code fact |
| --- | --- | --- |
| Existing candidate and retained decoded resources | `C_old` | May overlap a new candidate; current ownership and cache lifetime are not measured here. |
| Resource arrays read by validation | `R_new` | Four encoded payload arrays; transient source of the constructor copies. |
| Private arrays held by `AcceptedV3` | `S_new` | Constructor makes defensive copies; these remain with the accepted result. |
| Arrays returned by each `.assetsByPath` access | `X_new,k` | Each access copies all stored arrays; callers may release or retain each returned set. |
| Decoded four-resource images | `B_new` | 25,176,608-byte RGBA8888 arithmetic estimate for this canvas, before bitmap overhead. |
| Decode, row, renderer and cache allocations | `I_new + H` | In-flight buffers, row alignment, GPU/Compose copies and cache overhead are unmeasured. |
| Archive residency | `A_new` | `validate(File)` reads from a file; count archive bytes only if a later owner retains an in-memory copy. |

`C_old + R_new + S_new + ΣX_new,k + B_new + I_new + H + A_new` is an
accounting checklist, not a measured simultaneous peak. RUN.2 must establish
which terms overlap, which copies are retained, and the device admission rule.
RUN.1 owns installed-generation storage. RUN.3 owns trusted mapping and
pre-activation rejection; neither is implied by this definition acceptance.

## WORLD.3 role dispositions

Only the three named plane bindings, the Foreground mask receiver, and the
optional fixed sky profile are public v3 declarations. All other WORLD.3
operations below remain app-owned fixture behavior; no new capability is
added. “Installed” refers only to the matched Sun fixture, Chicago FOG replay,
and invalid-mask First City fallback recorded in the WORLD.3 evidence. Other
states are labeled source-reviewed or unobserved below.

| WORLD.3 role | Public v3 declaration | Existing fixture operation and omission / eligibility rule | Evidence |
| --- | --- | --- | --- |
| Background | `planes`: `Background → plane-background` | Draw the registered plane with its existing selected-time grade. | Installed in matched Sun fixture. |
| Sky underlay / fallback | Optional `world.sky.fixed-tint` plus the exact `skyProfile` | Draw the existing weather sky and fixed palette when a selected-time lighting frame exists; absent capability means no pack overlay and preserves app-owned weather sky and base fallback. | Fixed palette installed in Sun fixture; fallback source-reviewed. PACK.3 proves capability/profile omission decoding in [decoder evidence](../.codex/test-artifacts/241-ox-pack3-versioned-manifest-decoder/README.md). |
| Fog haze | None | Add the Park distant veil only when `resolveUrbanParkFogHaze` returns a treatment. | Installed Chicago FOG replay. |
| Stars | None | Keep `drawCityStars`: selected-time NIGHT uses `.78` visibility alpha; dawn/dusk blue hour `.30`; sunrise/sunset `.08`; daylight `0`; if the selected-time mode is absent, existing City treatment supplies the fallback. | Source-reviewed; no installed night state in WORLD.3 evidence. |
| Sun | None | Add the City cue only when `sunCue.visible`; no separate cue is invented by the fixture. | Installed matched Sun capture. |
| Moon | None | Add only when `moonCue.visible`; missing lunar image omits the Moon body, and missing glow image omits only the optional glow. | Source-reviewed; unobserved in installed evidence. |
| Cloud layer 1 | None | Enter the role sequence only when existing Park composition selects layer 1; missing layer master or response mask omits its artwork without shifting later identities. | Source-reviewed; unobserved in installed evidence. |
| Cloud layer 2 | None | Enter the role sequence only when existing Park composition selects layer 2; missing layer master or response mask omits its artwork without shifting later identities. | Source-reviewed; unobserved in installed evidence. |
| Cloud layer 3 | None | Enter the role sequence only when existing Park composition selects layer 3; missing layer master or response mask omits its artwork without shifting later identities. | Source-reviewed; unobserved in installed evidence. |
| Middleground | `planes`: `Middleground → plane-middleground` | Draw the registered plane with its existing selected-time grade. | Installed in matched Sun fixture. |
| Foreground / walkway response | `planes`: `Foreground → plane-foreground`; `receiver`: `receiver-walkway`, Foreground, `(298,1208,698,1773)` | Directional eligibility and Park-local values stay app-owned. Eligible response forwards tint, intensity, cloud attenuation, caster footprints/projection and contrast values through the typed same-grid receiver. Mask and Foreground alpha clip the response. | Eligible Sun route installed; detailed input ownership source-reviewed. |
| Blue-wall response | None | Optional Park-local mask and bounds; eligible response remains inside the fixture adapter. | Source-reviewed; not separately established by installed evidence. |
| Fixed contacts | None | Forward the Park fixed-contact list through the registered walkway receiver; this pass does not depend on directional eligibility. | Source-reviewed; visibility not separately isolated in captures. |
| Directional caster footprints | None | Load each Park caster mask independently; a missing mask omits that footprint while eligible response and fixed contacts remain. | Source-reviewed; no per-mask omission injection. |
| Air-glow emitter | None | Resolve only for selected-time NIGHT, dawn blue hour or dusk blue hour; draw only when that emitter's receiver and glass masks both decode. | Source-reviewed; unobserved in installed night evidence. |
| Bulb emitter | None | Resolve only for selected-time NIGHT, dawn blue hour or dusk blue hour; draw only when that emitter's receiver and glass masks both decode. | Source-reviewed; unobserved in installed night evidence. |
| Pool emitter | None | Resolve only for selected-time NIGHT, dawn blue hour or dusk blue hour; draw only when that emitter's receiver and glass masks both decode. | Source-reviewed; unobserved in installed night evidence. |
| Far precipitation | None | Add with the existing precipitation layer; dispatches the existing rain or snow field. `NONE` and `STORM` draw no field. | Source-reviewed; unobserved in WORLD.3 captures; unchanged Park route evidence belongs to OX-ATM.7. |
| Near precipitation | None | Same source decision as far precipitation, with the existing near pass. `NONE` and `STORM` draw no field. | Source-reviewed; unobserved in WORLD.3 captures; unchanged Park route evidence belongs to OX-ATM.7. |
| Location inscription | None | Draw existing location and welcome surfaces; population and precipitation-chance surfaces draw only when their values exist. | Installed hierarchy confirms Phoenix/Chicago location actions and painted facts. |
| Mural reader | None | Draw the existing selected-time Park fact and weather mural surface; its date string is app-owned input. | Installed hierarchy confirms painted facts; no duplicate generic readout is introduced. |
| Date role | Unsupported as a public v3 role | `DATE_SIGN` is a no-op in the fixture sequence; date text remains part of the app-owned mural surface. | Source-reviewed. |
| Post-run wind heading | Unsupported as a public v3 role | Draw the app-owned `Wind` heading after the single `drawScene` call. | Post-run ownership source-reviewed; installed wind facts are not an isolated proof of this operation. |
| Post-run wind banner | Unsupported as a public v3 role | Draw the app-owned selected-time direction/speed banner after the single `drawScene` call; unavailable values retain the existing em-dash display. | Post-run ownership source-reviewed; installed wind facts are not an isolated proof of this operation. |
| Post-run star ambient | Unsupported as a public v3 role | Draw only when the selected-time lighting frame is `NIGHT`. | Source-reviewed; unobserved in installed night evidence. |

The WORLD.3 installed evidence is limited to the matched Sun fixture,
Chicago FOG replay, invalid-mask fallback to First City, and return to Park.
It does not establish night, Moon, cloud, emitter or precipitation states.
The source matrix and two-caller trace remain available in
[`238-ox-world3-independent-world-composition`](../.codex/test-artifacts/238-ox-world3-independent-world-composition/README.md).

## Version and support status

| Surface | V2 / policy 1 | V3 / policy 2 | Current status and owner |
| --- | --- | --- | --- |
| Manifest identity | Existing single-resource First City contract | Closed four-reference `registered-multi-plane` declaration | Decoder accepts both exact pairs; PACK.3 |
| Required capabilities | Existing `first-city.canopy.image-png` | `world.planes.image-png`, `world.receiver.mask-png` | Unknown or malformed capabilities reject; PACK.3 |
| Optional capability | None in the v2 schema | Optional `world.sky.fixed-tint`, iff the exact two-value profile is present | Omission decodes with `skyProfile == null`; app-owned sky selection/fallback remains; PACK.3 / RUN.3 |
| Encoded archive and resource set | Existing one-resource validation and limits | Exact five-member fixture, four actual resources, digest/IHDR and v3 archive limits | Validator accepts a complete `AcceptedV3`; PACK.4 / PACK.5 |
| Installer and installed storage | Existing v2 candidate behavior | V3 returns `OX91_MANIFEST_REJECTED` before writes | No v3 installation; RUN.1 owns generation storage |
| Bitmap decoding and candidate admission | Existing v2 Olive path only | No v3 bitmap decode or candidate admission | RUN.2 owns decoded resources, overlap and device admission |
| Trusted composition and activation | Existing app-owned scene paths | No external-pack trusted mapping | RUN.3 owns mapping and safe pre-activation behavior |
| Other fields, roles or capability IDs | Extra fields and unknown capability IDs reject; no generic role registry | Extra fields and unknown capability IDs reject; the public role shape is limited to 3 planes and 1 receiver | Unsupported; no additional public capability is introduced here |

Changing v3 root or nested schema, cardinality, field constraints or meaning
requires a new `manifestVersion`. Adding, removing, renaming or changing a
public capability's meaning or omission behavior requires a new
`rendererPolicyVersion`. V2 remains unchanged.

## Predecessor evidence and cycle artifacts

PACK.3 originally stopped after decoding a v3 manifest and the then-current
validator rejected it before resource reads. PACK.4 superseded that validator
boundary with complete v3 archive/resource acceptance. The installer still
rejects `AcceptedV3` before writes with `OX91_MANIFEST_REJECTED`; the transition
does not imply v3 installation or activation.

| Predecessor | Published commit | Evidence used |
| --- | --- | --- |
| OX-WORLD.3 | `0ec8af986aa8bb791511c84812cb0ea775f88d48` | Registered same-art fixture, installed Sun/FOG/fallback evidence and role/source trace |
| OX-PACK.1 | `66d0ac2e3140ffc759c5428781ff09d218e03632` | Closed v3 schema, capability policy and source provenance |
| OX-PACK.2 | `6365d5187258b1dad83cb716538d257604bc9e87` | Deterministic builder and byte-identical fixture archive |
| OX-PACK.3 | `8af287ea4733cb413e688b187834381c10e0a68c` | Typed decoder, exact optional-sky omission behavior and decoder limits |
| OX-PACK.4 | `49cf513886820f3768251cea72f75387a03ef05c` | Complete resource validation, immutable `AcceptedV3`, v2 compatibility and no-partial-read rejection |

The focused OX-PACK.5 method verifies the real archive's exact four-resource
set, each declared digest, stable OX-54 identity, and defensive copies. The
unchanged PACK.4 evidence also records accepted v2 baseline/Olive fixtures and
`READ_FAILURE` after a later resource read fails, with no accepted partial set.
The validator, decoder, installer, v2 candidate and test inputs were unchanged
when that predecessor evidence was reused.

Implementation-stage artifacts and exact executed commands are listed in the
cycle evidence README at
[`243-ox-pack5-definition-acceptance`](../.codex/test-artifacts/243-ox-pack5-definition-acceptance/README.md).
