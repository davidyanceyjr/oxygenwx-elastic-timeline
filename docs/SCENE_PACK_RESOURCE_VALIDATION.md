# Scene-pack resource validation

The OX-91 validator checks a scene-pack ZIP before a later renderer handoff.
It is read-only: it does not extract members, write files, activate a scene,
or change forecast or selected-time state. OX-PACK.4 adds admission for the
complete manifest-v3 resource set while retaining the existing v2 path.

## Admission stages and archive limits

Archive checks that are version-neutral still run before manifest dispatch.
The bounded EOCD search and central-directory inspection enforce the legacy
ceilings of 64 entries and 65,536 central-directory bytes before allocating
central records or opening `ZipFile`. The validator then cross-checks indexed
records against JDK ZIP enumeration and reads at most 16,384 manifest bytes.
The v3 limits below are applied after the bounded manifest has decoded as v3;
they do not bound the initial metadata scan to the smaller v3 values.

| Check | Manifest v2 | Manifest v3 |
| --- | ---: | ---: |
| Entries | 64 inclusive, before record scan | 16 inclusive, after decode |
| Central-directory record bytes | 65,536 inclusive, before record scan | 16,384 inclusive, after decode |
| Total archive bytes | No added archive-length cap | 8,429,568 inclusive, after decode |
| Each resource, actual bytes read | 1,572,864 inclusive | 2,097,152 inclusive |
| Resource aggregate, actual bytes read | 1,572,864 inclusive | 8,388,608 inclusive |

For v3, entry count, central-directory bytes, and total archive bytes are
checked in that order before v3 ZIP metadata, resource membership, or resource
payload reads. The shared legacy metadata ceilings still apply first to both
versions.

## V2 compatibility

The v2 / renderer-policy-1 decoder result keeps its existing validator result,
one declared asset, identity framing, acceptance behavior, and 1.5 MiB
per-resource and aggregate caps. No v3 total archive-size limit is added to
v2. Existing baseline and olive fixture artifacts remain accepted with their
builder-recorded identities.

## V3 ZIP profile and membership

V3 uses the existing classic, single-disk, stored, unencrypted ZIP profile
with supported Unix member metadata. ZIP64, data descriptors, unsupported
member types, malformed records, duplicate names, and encrypted or compressed
members remain rejected. V3 additionally requires zero local and central
extra-field lengths, zero central entry-comment lengths, and a zero-length
EOCD archive comment.

The archive must contain one root `manifest.json` and exactly the four
declared resource files. Only canonical empty directories that are ancestors
of those files are permitted. Missing or undeclared files, traversal,
symlinks, non-ancestor directories, and file/ancestor conflicts reject the
whole archive. The conflict check includes implicit directories: a declared
`assets/a.png` conflicts with `assets/a.png/b.png`, even when the archive has
no explicit directory entry. A resource below `manifest.json/` is rejected
because the root manifest file occupies its ancestor path.

## Resource checks and accepted values

The validator reads resource streams under inclusive per-resource caps,
counts actual returned bytes, and uses checked arithmetic for the aggregate.
It checks each ZIP CRC, PNG signature and container framing, chunk order and
CRCs, IHDR validity, and the declared lowercase SHA-256. For v3, each PNG IHDR
canvas must equal the decoded manifest canvas. A malformed PNG container or
canvas disagreement returns `UNSUPPORTED_RESOURCE`; a declared digest mismatch
returns `DIGEST_MISMATCH`. The validator does not inflate IDAT or establish
pixel-stream decodability.

The v2 `ScenePackResourceValidationResult.Accepted` shape is preserved. A
successful v3 validation returns a separate `AcceptedV3` value containing the
typed `ScenePackManifestV3`, all four resource byte arrays keyed by canonical
path, and the OX-54 content identity. The v3 value privately stores copies;
each access returns a fresh map and fresh byte-array copies. A rejected
candidate exposes only a bounded rejection reason and no partial resource
set.

OX-54 covers the exact root manifest plus every declared resource. It sorts
paths by their UTF-8 byte sequences and applies the existing domain prefix,
member-count, and path/payload-length framing. ZIP headers and other archive
metadata remain outside the content identity. The PACK.2 fixture identity is
`sha256:afafd444b9393f118ee60ee9505fff8ef95ccc022dbb430b53fa521f4a68f50e`.

## Later handoffs

The v3 manifest canvas dimensions and four resource bindings are the decoded
size handoff inputs. The following RGBA8888 values are arithmetic estimates,
not measured Android allocations:

| Input | Calculation | Four-resource estimate |
| --- | --- | ---: |
| PACK.2 fixture canvas, 887 × 1,774 | 887 × 1,774 × 4 bytes × 4 resources | 25,176,608 bytes |
| Maximum v3 canvas, 2,097,152 pixels | 2,097,152 × 4 bytes × 4 resources | 33,554,432 bytes |

The installer handles `AcceptedV3` by returning `REJECTED` with its existing
external reason `OX91_MANIFEST_REJECTED`, before any install write. The
existing Olive candidate remains an explicit v2 `Accepted` consumer. PACK.5
owns fixture inventory, RUN.1 owns installed-generation storage, and RUN.2
owns decoded-resource and old/new candidate admission and measured overlap.
This validator does not decode bitmaps, admit v3 installation, or activate a
scene.

## Evidence boundary

Focused validator evidence for the OX-PACK.4 fixture, v2 compatibility,
rejection reasons, and finite limits is recorded in
[`242-ox-pack4-multiresource-validation`](../.codex/test-artifacts/242-ox-pack4-multiresource-validation/README.md).
The unit checks validate PNG container framing but do not inflate IDAT, measure
live memory, measure candidate overlap, or prove a v3 renderer or installer
path.

The accepted Park fixture's actual archive identity, four-resource provenance,
enforced definition-limit ledger, and separate RUN memory handoff are recorded
in [`SCENE_PACK_DEFINITION_ACCEPTANCE.md`](SCENE_PACK_DEFINITION_ACCEPTANCE.md).
