# Scene-pack installation

OX-57 installs locally supplied OX-30 v2 or v3 artifacts after OX-91 accepts
the complete manifest and resource set. Installation writes app-owned private
storage and a compatible catalog registration. It does not activate a scene,
choose an installed theme, change forecast facts, or change selected time.

## Input and ownership

The developer-only entry point accepts a device-local artifact path plus an
app-managed display name and opaque content or release version. It adds no
production picker or storefront. The archive is validated once before install
writes, and no external file path is retained.

For v2, OX-91 supplies the typed manifest, its one exact referenced asset, and
the OX-54 content identity. For v3, OX-91 supplies the typed declaration, the
exact validated `manifest.json` bytes, the complete four-resource map, and the
same identity. The installer takes one defensive resource-map copy and rejects
any key set that differs from the manifest's declared paths. It does not
reserialize the manifest to reconstruct identity.

The manifest supplies `packId`; the app supplies display name and version. The
app-managed version is not the manifest version, renderer-policy version,
content identity, or asset digest. Catalog composition remains read-only.
OX-55 owns renderer loading and scene activation, and OX-32 owns in-session
theme switching.

## Staging and commit

Install data lives below the app-private `files/installed-scene-packs/`
directory, partitioned by `packId`. A candidate is written beneath that pack's
private `staging` directory. A generation contains exactly its declared
resource paths and one bounded internal record; it does not materialize the
archive's `manifest.json` or unused ZIP directory entries.

Schema 1 install records remain the v2 format and retain their existing field
order and decoder. Schema 2 records store the exact validated v3 manifest
bytes, OX-54 identity, app-managed display name and version, compatible
disposition, and the four declared resource references. Reading a schema 2
record decodes its exact manifest bytes through `ScenePackManifestDecoder`
and requires a typed v3 declaration whose references agree exactly with the
record. The current-generation pointer format remains schema 1 and selects the
record by its existing file name.

Before writing, OX-57 checks the distinct generation node count, resource
totals, record size, candidate size, replacement peak, and installer-owned
working-data estimate with overflow-safe arithmetic. Resource paths are
resolved canonically under the staging root. OX-57 synchronizes staged files,
then checks file lengths, every declared digest, record round trip, exact file
and directory membership, and the node count. For v3 it also recomputes OX-54
identity from the stored manifest bytes and streamed stored resources.

After verification, OX-57 atomically renames the staged directory to a unique
generation directory. It then writes and synchronizes a bounded pending
current-generation pointer and atomically replaces the pack's
`current-generation` pointer. That pointer is the sole selector for a
committed generation and registration. If the filesystem cannot perform the
required atomic rename, installation fails instead of using a non-atomic
fallback.

The old generation stays selected until pointer replacement. The existing
interruption seam fires after the first staged resource write. A second
deterministic seam fires after the new generation is promoted and its pending
pointer is synchronized, immediately before replacement of the current
pointer. Either pre-publication failure cleans candidate files when possible
and leaves the previous pointer and registration current. Cleanup failure is
reported. After publication, the new generation remains current even when
removal of the superseded generation fails.

## Catalog and resolver reads

OX-58 enumerates only direct pack-ID directories under the app-private pack
root and follows each committed pointer to one record. It does not discover
registrations in staging or unpointed generation directories, and it never
searches shared storage.

Schema 1 v2 records remain readable through the existing legacy record path
and the existing `ScenePackCurrentGeneration` result shape. V3 catalog queries,
catalog restoration, and `resolveCurrentGenerationV3` use the same complete
generation check: confined pointer and record, bounded typed v3 declaration,
exact four-resource membership, per-file SHA-256, aggregate limits, and OX-54
identity. A missing, extra, symlinked, corrupt, or mismatched committed member
makes the v3 pack unavailable through this boundary. No read falls back to an
orphaned generation. The typed resolver returns the complete declaration,
exact manifest bytes, identity, registration, and defensive resource copies
for RUN.2. It does not decode bitmaps or activate the scene.

The bundled catalog roles remain available through the existing composer.
Restoring a compatible app-owned registration does not restore selected-theme
state; OX-61 owns that behavior by storing the stable app-owned `packId`
separately and resolving it through the current catalog registration. OX-61
does not persist weather or timeline state. OX-57 does not claim end-to-end
recovery from process death or power loss during pointer replacement.

## Installed-storage budgets

All limits are inclusive. V2 preserves the published OX-57 limits unchanged.
V3 uses separate limits derived from OX-PACK.4 admission; its maximum 2 MiB
per-file resource limit remains upstream at OX-91.

| V2 budget | Limit | Accounting |
| --- | ---: | --- |
| Materialized filesystem nodes | 64 per generation | Generation root, unique resource ancestors, resource file, and record file. |
| Accepted resource bytes | 1,572,864 | OX-91 v2 aggregate ceiling. |
| Install-record bytes | 32,768 | Maximum schema 1 record. |
| Expanded generation bytes | 1,605,632 | Resource bytes plus record bytes. |
| Current-generation pointer bytes | 16,384 per pointer | Bounds each current or pending pointer copy. |
| Candidate plus commit bookkeeping | 1,638,400 | Candidate generation plus two pointer copies. |
| Same-pack v2-to-v2 replacement peak | 3,244,032 | Old and candidate v2 generations plus two pointer copies. |
| Installer-owned working data | 1,622,016 | Accepted resource-map copy plus record and one 16,384-byte write buffer. |

| V3 budget | Limit | Accounting |
| --- | ---: | --- |
| Materialized filesystem nodes | 64 per generation | Generation root, distinct resource ancestors, four files, and record file. |
| Accepted resource bytes | 8,388,608 | Aggregate of the four validated resources. |
| Install-record bytes | 32,768 | Schema 2 record, including exact manifest bytes and explicit references. |
| Expanded generation bytes | 8,421,376 | Resource bytes plus record bytes. |
| Current-generation pointer bytes | 16,384 per pointer | Existing pointer cap. |
| Candidate plus commit bookkeeping | 8,454,144 | Candidate generation plus two pointer copies. |
| V3-involved replacement peak | 16,875,520 | Actual old and candidate generations plus two pointer copies if either record is schema 2. |
| Installer-owned working data | 8,437,760 | Accepted resource-map copy plus record and one 16,384-byte write buffer. |

If both old and candidate records are schema 1, the 3,244,032-byte OX-57
replacement ceiling applies. For v2-to-v3 or v3-to-v2 replacement, each
candidate keeps its own version-specific resource, record, generation,
candidate, and working-data limits; the mixed replacement sum is actual old
generation bytes plus candidate generation bytes plus two pointer copies.
These working-data figures are installer-owned input and buffer accounting,
not measured JVM or Android heap peaks. Validator copies, allocation overhead,
and decoded bitmaps belong to their own boundaries.

## Failure outcomes

| Outcome | Result |
| --- | --- |
| OX-91 rejection or non-canonical install input | Reject before publishing a generation; no candidate registration becomes visible. |
| V2 or v3 storage limit exceeded | Reject before commit; the existing same-pack generation remains current. |
| Staging write, verification, or atomic-move failure | Report a write failure; keep the previous current pointer. Remove candidate files when in-process cleanup succeeds. |
| Deterministic interruption after the first staged resource write | Report `INTERRUPTED`; clean the uncommitted stage when possible and keep the prior generation and registration current. This does not simulate process death. |
| Deterministic failure immediately before current-pointer replacement | Report `INTERRUPTED`; the pending pointer and promoted candidate are uncommitted and the old pointer remains current. |
| Successful commit followed by superseded-generation cleanup failure | Keep the new generation committed and report that old-generation cleanup failed. |

The OX-RUN.1 fixture inventory, measured installed record and resource sizes,
focused JUnit results, and their limits are recorded in
[cycle 244 evidence](../.codex/test-artifacts/244-ox-run1-atomic-multiresource-install/README.md).
