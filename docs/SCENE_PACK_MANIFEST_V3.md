# Scene-pack manifest v3: registered multi-plane contract

This contract defines one closed data-only envelope for the registered
three-plane world and one Foreground receiver. PACK.3 decodes it and PACK.4
validates its complete archive and resource set. The original statement that
installation, bitmap decode, trusted composition, and activation were
unimplemented is a pre-RUN.3 status snapshot. RUN.1 now owns installed
generation storage and RUN.2 owns bitmap decode and candidate admission.

OX-RUN.3 adds a debug-only proof of trusted composition for the installed
OX-WORLD.3 fixture candidate and the internal reference. It does not establish
general pack activation or release behavior. See
[`SCENE_PACK_TRUSTED_COMPOSITION.md`](SCENE_PACK_TRUSTED_COMPOSITION.md) for
the installed evidence and exact limits.

## Version dispatch and compatibility

A consumer dispatches only the exact integer tuple
`(manifestVersion, rendererPolicyVersion)`: `(2,1)` selects the unchanged v2
and policy-1 contracts; `(3,2)` selects this document and policy 2. Every
other tuple rejects the whole candidate. `engineCompatibility` remains the
integer `1` identity-contract marker. It does not select a renderer or grant
activation. No v2 field, capability, cardinality, or resource limit is
reinterpreted by v3.

`worldDefinitionRef` is exactly `registered-multi-plane` in v3. It is a
closed public definition identifier, not a generic registry. The pre-RUN.3
status was that no runtime consumer could activate this identifier; a
consumer rejected it before visible activation and retained the existing safe
scene/fallback. OX-RUN.3 now proves the mapping only through its debug-only
installed-fixture and internal-reference routes. Other runtime paths continue
to reject before activation and retain the safe scene/fallback.

## Closed root object

The root is a JSON object with exactly the following members. Duplicate object
keys at any depth, missing keys, additional keys, `null`, and type coercion
are invalid. Booleans are not integers. Strings are UTF-8 JSON strings whose
contract values are restricted to ASCII where stated.

| Member | Type and rule |
| --- | --- |
| `packId` | String, 1–64 ASCII bytes. Pattern `[a-z0-9](?:[a-z0-9.-]*[a-z0-9])?`; opaque logical identity only. |
| `manifestVersion` | JSON integer exactly `3`. |
| `worldDefinitionRef` | String exactly `registered-multi-plane`. |
| `engineCompatibility` | JSON integer exactly `1`. |
| `rendererPolicyVersion` | JSON integer exactly `2`. |
| `requiredCapabilities` | Array of exactly two unique strings: `world.planes.image-png` and `world.receiver.mask-png`. Order has no meaning. |
| `optionalCapabilities` | Array of zero or one unique string: `world.sky.fixed-tint`. An unrecognized or policy-unlisted optional ID rejects. |
| `assetReferences` | Array of exactly four reference objects. IDs and paths are each unique. |
| `canvas` | One object with exactly `width` and `height`, each JSON integer 1–2048. The grid must also satisfy `width × height ≤ 2,097,152`. |
| `planes` | Array of exactly three plane objects, with one each of Background, Middleground, and Foreground. |
| `receiver` | One receiver object with the exact shape below. |
| `skyProfile` | Optional object. Present exactly when `world.sky.fixed-tint` is in `optionalCapabilities`; otherwise it must be absent. |

Every integer is an exact JSON integer, not a decimal or exponent spelling and
not a Boolean. Manifest UTF-8 encoding, parser work, and nesting are bounded
under the enforced definition limits below. Arrays are unordered except that plane
render roles are identified by their `role` values; consumers must not infer
role from array position. Plane compositing order is fixed by role:
Background, then Middleground, then Foreground.

## Nested field shapes

Each `assetReferences` item has exactly:

| Member | Rule |
| --- | --- |
| `refId` | 1–64 ASCII bytes; pattern `[a-z0-9](?:[a-z0-9._-]*[a-z0-9])?`; unique. |
| `path` | 1–194 ASCII bytes; canonical slash-separated, pack-root-relative path, 1–3 nonempty segments, each matching `[A-Za-z0-9._-]{1,64}`. The 194-byte maximum is `3 × 64 + 2` slash bytes. Reject absolute, drive-form, URI-form, backslash, empty, `.` or `..` segments and the reserved root path `manifest.json`. Unique across references. |
| `mediaType` | Exact string `image/png`. |
| `sha256` | Exactly 64 lowercase hexadecimal ASCII characters; SHA-256 of exact file bytes. |

Each `planes` item has exactly `role` and `assetRef`. `role` is one of
`Background`, `Middleground`, or `Foreground`, each exactly once;
`assetRef` names one existing reference. All three plane references are
distinct. Each plane asset is PNG, has the full `canvas` dimensions, and is
registered over the entire source rectangle. Source pixel origin is top-left.
Plane alpha remains part of the source image and clips its own drawing.

`receiver` has exactly `assetRef`, `planeRole`, and `bounds`. Its `assetRef`
names the fourth reference, distinct from every plane reference. `planeRole`
is exactly `Foreground`. `bounds` has exactly integer members `left`, `top`,
`right`, and `bottom`, with `0 ≤ left < right ≤ canvas.width` and
`0 ≤ top < bottom ≤ canvas.height`. Bounds are source-image pixels with
half-open edges `[left,right) × [top,bottom)`. The receiver PNG has the full
canvas dimensions. The mask and Foreground source alpha clip receiver
operations. There is no independent receiver anchor.

`skyProfile`, when present, has exactly two JSON integer members:
`skyTintArgb: 1715299214` (`0x663D638E`) and
`horizonTintArgb: 1724023656` (`0x66C28368`). These are the only v3 authored
sky values. The fixed palette is drawn only when the existing selected-time
lighting frame is available. If the optional sky capability is omitted, the
pack supplies no palette overlay; app-owned weather-sky selection and its
existing base fallback remain in effect. The manifest cannot select weather,
time, celestial facts, or other atmospheric defaults.

## Cross-reference and rejection rules

Every declared reference is used exactly once: three plane bindings and one
receiver binding. Every binding resolves to one declared reference; no
reference may fill conflicting roles. The four paths and `refId` values are
unique. A duplicate key, extra/missing field, unsupported version tuple,
unknown required or optional capability, invalid geometry, duplicate role,
wrong cardinality, unresolved reference, or PNG metadata disagreement rejects
the entire candidate. Missing required resources, wrong media, path escape,
symlink path, digest mismatch, invalid PNG bytes, or undeclared archive files
also reject the entire candidate at their owning boundary. Metadata checks
alone do not establish resource-byte integrity, renderer admission, trusted
origin, or entitlement.

The only optional behavior in policy 2 is omission of `world.sky.fixed-tint`
with `skyProfile` absent. It has the exact app-owned sky behavior above. No
generic optional omission, arbitrary palette, extra plane, or unknown optional
field is accepted.

## Fixture example and evidence boundary

[`multi-plane-fixture-v3.json`](scene-pack-examples/multi-plane-fixture-v3.json)
uses four app-owned OX-WORLD.3 source PNGs by documented pack-relative names.
The copies are not included here and this file does not claim to be a built
archive. Source paths, measured sizes, dimensions, and hashes are recorded in
[the fixture provenance table](../.codex/test-artifacts/239-ox-pack1-versioned-multiplane-contract/resource-provenance.md).
The fixture uses 887 × 1774 for all four images and receiver bounds
`(298,1208,698,1773)`. The separately built archive's actual inventory and
validator acceptance are recorded in
[`SCENE_PACK_DEFINITION_ACCEPTANCE.md`](SCENE_PACK_DEFINITION_ACCEPTANCE.md).

The valid fixture proves the typed registered operation with reused Park art.
Different-art acceptance and third-party pack validation are not proved.
Activation is demonstrated only through the OX-RUN.3 debug route for the
installed fixture candidate and the internal reference; this does not make
`registered-multi-plane` available for general or release activation. See
[`SCENE_PACK_TRUSTED_COMPOSITION.md`](SCENE_PACK_TRUSTED_COMPOSITION.md).

## Enforced v3 definition limits and runtime estimates

The manifest and archive definition limits below are enforced by PACK.3 and
PACK.4. They apply only to v3; v2 limits remain unchanged. Decoded RGBA values
are arithmetic estimates, not runtime admission limits or measured live
memory. The four accepted fixture PNGs total 3,916,742 encoded bytes; the
largest is 1,726,943 bytes. At 887 × 1774, each RGBA8888 plane/mask estimate is
6,294,152 bytes and all four total 25,176,608 bytes before bitmap/object
overhead.

| Quantity | Enforced v3 definition limit or estimate | Fixture basis and owner |
| --- | ---: | --- |
| UTF-8 manifest | 16,384-byte limit | Decoder input bound; PACK.3 enforces. |
| Nesting / parser tokens | Depth 4 / 256 tokens | Closed v3 shape; PACK.3 enforces. |
| IDs / paths | 64 / 194 ASCII bytes; at most 3 path segments | PACK.3 checks syntax; PACK.4 checks resolved archive paths. |
| Roles / asset references | 3 plane roles + 1 receiver / exactly 4 references | PACK.3 checks structure; PACK.4 checks membership. |
| ZIP entries / central-directory bytes | 16 / 16,384 bytes after v3 decode | Shared initial scan remains 64 entries / 65,536 bytes; PACK.4 enforces both stages. |
| Total stored ZIP bytes | 8,429,568 bytes after v3 decode | 8 MiB resource aggregate + 16 KiB manifest + 16 KiB central directory + 8 KiB local-header / EOCD reserve; PACK.4 enforces. |
| Encoded resource size | 2,097,152 bytes each | Fixture maximum 1,726,943; 370,209 bytes headroom; PACK.4 counts actual bytes. |
| Encoded resources aggregate | 8,388,608 bytes | Fixture 3,916,742; 4,471,866 bytes headroom; PACK.4 uses checked accumulation. |
| Canvas dimensions / pixels | 1–2048 per axis; at most 2,097,152 pixels | Fixture 887 × 1774 = 1,573,538 pixels; 523,614-pixel headroom; PACK.3 metadata and PACK.4 PNG IHDR. |
| Maximum four-resource RGBA8888 estimate | 33,554,432 bytes at the maximum canvas | Four resources × 2,097,152 pixels × 4; estimate only, not an admission cap; RUN.2 owns admission. |
| Candidate peak planning figure | 50,331,648 bytes (48 MiB) | Provisional arithmetic planning only; not a measured peak or enforced v3 budget. RUN.2 must establish actual ownership and overlap. |

The ZIP uses the current classic, single-disk, stored, unencrypted OX-30
profile: no ZIP64, data descriptors, extra fields, entry comments, or archive
comment. With at most 16 entries and at most 194 bytes per member name, the
local headers plus EOCD fit within the 8 KiB reserve. The central directory
has its own 16 KiB cap. The ZIP byte cap, resource-byte cap, decoded estimate,
and candidate peak are separate quantities.

The fixture decoded estimate is 25,176,608 bytes. The candidate planning
figure is arithmetic headroom, not a measured Android allocation. PACK.5
records accepted fixture inventory and checked estimates; RUN.1 owns installed
generation storage; RUN.2 owns bitmap decoding and old/new candidate overlap
admission. RUN.3 adds no byte budget. Its installed debug-only proof and
limits are recorded in
[`SCENE_PACK_TRUSTED_COMPOSITION.md`](SCENE_PACK_TRUSTED_COMPOSITION.md).

## Contract evolution

The v2 schema / policy-1 pair remains frozen with its existing one-capability,
one-asset shape, meanings, and limits; a v2 reader does not migrate or
reinterpret v3. Changing root or nested schema, cardinality, field meaning, or
field constraints requires a new `manifestVersion`. Adding, removing, renaming,
or changing the meaning or optional behavior of a public capability requires a
new `rendererPolicyVersion`. A future pair must publish an explicit
compatibility mapping; unsupported pairs reject. Add a public capability only
when its operation has a proven trusted consumer and named implementation and
evidence owner. Do not pre-register speculative water, frost, data, or other
roles, resource classes, or palette behavior.

## Ownership and non-executable boundary

PACK.3 owns closed manifest structure, version dispatch, IDs, cardinality,
geometry, capability/field agreement, and manifest budgets. PACK.4 owns archive
records, exact membership, path confinement, actual encoded resource limits,
PNG metadata, and exact-byte digests. PACK.5 owns fixture acceptance and the
checked inventory handoff. RUN.1 owns installed-generation storage. RUN.2
owns decoding, decoded-resource estimates, candidate admission, and old/new
overlap measurements. RUN.3 owns the trusted mapping and proves it only in the
debug-only installed-fixture and internal-reference routes; general and
release activation remain outside this evidence. Safe pre-activation rejection
continues on other runtime paths. RUN.3 adds no new byte budget. Each owner
must supply its own slice evidence. No source in this contract is executable;
scripts, bytecode, native libraries, shaders, URLs, callbacks, and pack-supplied
rules are outside the accepted data model.
