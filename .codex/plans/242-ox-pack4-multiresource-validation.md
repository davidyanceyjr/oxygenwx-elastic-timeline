# Cycle plan — 242-ox-pack4-multiresource-validation

State: CLOSED
Plan maturity: FINAL
Cycle ID: `242-ox-pack4-multiresource-validation`
Roadmap items: OX-PACK.4
Objective: Validate the complete v3 multi-resource archive against its typed declaration and finite admission limits while preserving the v2 validator contract

## Cycle roster and approval records

The three_gate profile applies. This logic-only slice does not require UI
artwork documentation.

<!-- cycle-manifest:start -->
```json
{
  "schema_version": 2,
  "workflow_profile": "three_gate",
  "cycle_id": "242-ox-pack4-multiresource-validation",
  "plan_maturity": "FINAL",
  "active_slice": null,
  "slices": [
    {
      "id": "OX-PACK.4",
      "depends_on": [
        "OX-PACK.2",
        "OX-PACK.3",
        "OX-91"
      ],
      "status": "DONE",
      "exit": "The approved v3 fixture archive returns a v3 result containing its typed manifest, all four exact declared resources, and the recorded OX-54 identity; callers cannot mutate its stored bytes. Representative archive, digest, PNG dimension/type, missing-resource, and finite-limit violations reject with bounded reasons and no partial set. The v2 sentinel retains its prior acceptance, identity, and 1.5 MiB limits. The existing installer explicitly rejects v3 before writes with its prior external reason. No bitmap decode, scene activation, timeline, or UI behavior changes.",
      "outcome": "Published complete v3 multi-resource archive validation with the existing v2 behavior preserved. The PACK.2 fixture is accepted as an immutable four-resource set with its recorded OX-54 identity; focused archive, digest, PNG/canvas, membership, finite-limit, and v2 compatibility evidence passed. The installer rejects v3 before writes. Commit 49cf513886820f3768251cea72f75387a03ef05c was pushed and verified on origin/main. OX-PACK.5 remains planned and unstarted.",
      "evidence": [
        ".codex/test-artifacts/242-ox-pack4-multiresource-validation/README.md",
        ".codex/test-artifacts/242-ox-pack4-multiresource-validation/validator-evidence.md",
        ".codex/test-artifacts/242-ox-pack4-multiresource-validation/behavior-board.dot",
        ".codex/test-artifacts/242-ox-pack4-multiresource-validation/behavior-board.svg",
        ".codex/test-artifacts/242-ox-pack4-multiresource-validation/behavior-board.png",
        "docs/SCENE_PACK_RESOURCE_VALIDATION.md"
      ],
      "ui_artwork_required": false
    }
  ],
  "approvals": {
    "plan": {
      "status": "approved",
      "approved_by": "owner",
      "approved_on": "2026-12-27",
      "rejections": []
    },
    "boards": {
      "ui_artwork_required": false,
      "behavior": {
        "path": ".codex/test-artifacts/242-ox-pack4-multiresource-validation/README.md",
        "approved": true,
        "status": "approved",
        "artifacts": [
          {
            "path": "docs/SCENE_PACK_RESOURCE_VALIDATION.md",
            "sha256": "d47734f5bf6cb59ccd4eaa175a271e0bb57aaf5dc9fd2f063838e575dbb72a33"
          },
          {
            "path": ".codex/test-artifacts/242-ox-pack4-multiresource-validation/README.md",
            "sha256": "45dfa096b248f38813b7da6f5d7b21b4f9e5ee4c83b27b61eff7b8a2427220e4"
          },
          {
            "path": ".codex/test-artifacts/242-ox-pack4-multiresource-validation/validator-evidence.md",
            "sha256": "e802211197e9a5d988f1ce27e3442e55a8523910191c8863a363a896d9ebbdb4"
          },
          {
            "path": ".codex/test-artifacts/242-ox-pack4-multiresource-validation/behavior-board.dot",
            "sha256": "be464d14dddd2d0e8b99c7ee85a3f4a792324b602de054e78fdb7123ea2e2f39"
          },
          {
            "path": ".codex/test-artifacts/242-ox-pack4-multiresource-validation/behavior-board.svg",
            "sha256": "94402be31950db248f39e13798799c041ed9805215bd3ed5496f6a96a82a8f07"
          },
          {
            "path": ".codex/test-artifacts/242-ox-pack4-multiresource-validation/behavior-board.png",
            "sha256": "9ca62eba05b0e2e73a2dbe98db468ae6c6adc86fd83d34b13b60e484ae29f819"
          }
        ],
        "rejections": [],
        "approved_by": "owner",
        "approved_on": "2026-12-27"
      },
      "ui_artwork": {
        "path": null,
        "approved": false,
        "artifacts": [],
        "rejections": []
      }
    },
    "publication": {
      "status": "published",
      "approved_by": "owner",
      "approved_on": "2026-12-27",
      "scope_sha256": "2b5a7b7ad464e15e2e131d607a362880a57f13f789e4395de035e442af15a394",
      "tree": "5dbe3e94c7f5de6e8c0cf07aa83bbc5ebfb33bf0",
      "base_commit": "219c73e7d296e905a02805d1ac212a97e686ac97",
      "remote": "origin",
      "remote_url": "https://github.com/davidyanceyjr/oxygenwx-elastic-timeline.git",
      "branch": "main",
      "message": "feat(scene-pack): validate v3 multi-resource archives",
      "commit": "49cf513886820f3768251cea72f75387a03ef05c",
      "remote_tip": "49cf513886820f3768251cea72f75387a03ef05c",
      "remote_ref_verified": true,
      "verified_on": "2026-12-27"
    }
  },
  "closeout": {
    "closed_on": "2026-12-27",
    "summary": "OX-PACK.4 implemented and published complete v3 multi-resource archive admission with the prior v2 result, identity and limits preserved. The actual PACK.2 archive validates as an immutable four-resource set with the recorded OX-54 identity. Representative membership, ZIP profile, digest, PNG/canvas and finite-limit violations return bounded rejections; the existing installer rejects AcceptedV3 before writes. Focused validation passed, the owner-approved documentation package was published, and commit 49cf513886820f3768251cea72f75387a03ef05c was verified on origin/main. OX-PACK.5 remains planned and unstarted.",
    "verification": [
      "PASS — exact owner-authorized focused ScenePackResourceValidatorTest command; BUILD SUCCESSFUL, 20 tests, 0 skipped, 0 failures and 0 errors.",
      "PASS — actual PACK.2 archive, four declared resource bytes and SHA-256 values, canvas, exact member set, and OX-54 identity matched the recorded values.",
      "PASS — source and focused tests cover v2 compatibility, v3 profile/membership, bounded actual reads, CRC, PNG container/IHDR, digest, and the ordered inventory/archive limits.",
      "PASS — installer AcceptedV3 branch rejects with OX91_MANIFEST_REJECTED before writes; OlivePackCandidate remains a v2 Accepted consumer.",
      "PASS — behavior board rendered to SVG/PNG and visually inspected; no installed UI evidence applies to this logic-only slice.",
      "PASS — owner-approved exact Gate 3 candidate committed as 49cf513886820f3768251cea72f75387a03ef05c with the approved message and pushed to origin/main; git ls-remote verified the same commit.",
      "NOTE — git diff --cached --check reported intentional Markdown hard-break spaces in README.md and validator-evidence.md, consistent with the existing PACK.2 evidence README convention.",
      "NOT RUN — broad test suite, standalone Android build, device run, IDAT inflation, live-memory profiling, and candidate-overlap measurement were outside the authorized scope."
    ],
    "limitations": [
      "AcceptedV3 is validator output only. The existing installer rejects it before writes; no v3 installation or scene activation was added.",
      "PNG checks establish container framing and IHDR agreement but do not inflate IDAT or prove pixel-stream decodability.",
      "The smaller v3 entry, central-directory and total-archive ceilings run after bounded manifest decoding; shared legacy metadata ceilings bound the initial scan.",
      "With exactly four references and a 2,097,152-byte per-resource cap, an aggregate-only overrun is unreachable; the exact 8,388,608-byte aggregate boundary passed and checked accumulation is source-reviewed.",
      "Decoded RGBA8888 figures are arithmetic estimates; no live process memory or old/new candidate overlap was measured."
    ],
    "evidence_directory": ".codex/test-artifacts/242-ox-pack4-multiresource-validation/"
  }
}
```
<!-- cycle-manifest:end -->

## Workflow checkpoint

<!-- cycle-checkpoint:start -->
```json
{
  "cycle_id": "242-ox-pack4-multiresource-validation",
  "slice_ids": [
    "OX-PACK.4"
  ],
  "stage": "CLOSEOUT",
  "prior_cycle_state": "ACTIVE",
  "accepted_boards": [
    "docs/SCENE_PACK_RESOURCE_VALIDATION.md",
    ".codex/test-artifacts/242-ox-pack4-multiresource-validation/README.md",
    ".codex/test-artifacts/242-ox-pack4-multiresource-validation/validator-evidence.md",
    ".codex/test-artifacts/242-ox-pack4-multiresource-validation/behavior-board.dot",
    ".codex/test-artifacts/242-ox-pack4-multiresource-validation/behavior-board.svg",
    ".codex/test-artifacts/242-ox-pack4-multiresource-validation/behavior-board.png"
  ],
  "completed_gates": [
    "gate1_plan_prepared",
    "gate1_plan_approved",
    "gate2_documentation_approved",
    "gate3_publication_approved",
    "gate3_publication_verified"
  ],
  "decisions": [
    "The owner selected OX-PACK.4 as the sole NEXT slice for Gate 1 planning on 2026-12-27; this does not authorize implementation.",
    "Preserve the existing v2 archive behavior and enforce the separately specified v3 stored ZIP profile after bounded manifest decoding; decoder, bitmap decode, and activation ownership remain unchanged.",
    "On 2026-12-27 the owner selected the recommended resolution for all seven earlier audit findings and explicitly instructed: do not begin implementation. This authorized that plan revision only; Gate 1 and automated verification approval remain pending.",
    "On 2026-12-27 the owner selected the recommended resolution for all four follow-up audit findings and instructed: do not begin implementation. The plan now includes an installer compatibility rejection, source-derived decoded-size handoff, PNG canvas mismatch disposition, and prose consolidation. Gate 1 and automated verification approval remain pending.",
    "On 2026-12-27 the owner approved the final OX-PACK.4 plan and its exact focused validator command; OX-PACK.4 moved to ACTIVE and implementation began.",
    "On 2026-12-27 the owner approved the complete OX-PACK.4 documentation package; the approved files and SHA-256 fingerprints are recorded in the behavior approval.",
    "After the owner approved the initial Gate 2 package on 2026-12-27, review found its README still said “prepared for owner review.” The owner approved correcting that status; the refreshed Gate 2 package now awaits approval.",
    "On 2026-12-27 the owner approved the refreshed six-file OX-PACK.4 documentation package, including the corrected README status; exact SHA-256 fingerprints are recorded in the behavior approval.",
    "After the owner approved the second refreshed Gate 2 package on 2026-12-27, the owner selected stable README wording that points current gate status to this cycle plan. This third package revision supersedes the transient-status wording and awaits Gate 2 approval.",
    "On 2026-12-27 the owner approved the refreshed six-file OX-PACK.4 documentation package with stable README wording; its exact SHA-256 fingerprints are recorded in the behavior approval.",
    "On 2026-12-27 the owner approved the exact Gate 3 candidate, commit message, origin remote and main branch; the resulting commit was pushed and verified at origin/main."
  ],
  "open_questions": [],
  "completed_outputs": [
    "Reviewed the OX-PACK.4 roadmap objective and dependencies, approved v3 manifest and resource-budget contracts, current validator and focused tests, and published PACK.2 fixture evidence.",
    "Prepared the bounded Gate 1 plan and proposed focused validation evidence.",
    "Revised the plan for mandatory fixture wiring, staged admission, strict v3 ZIP metadata, a separate immutable v3 result, reachable limit evidence, file/ancestor conflicts, and consolidated prose.",
    "Resolved four follow-up audit findings in this plan and aligned the OX-PACK.4 roadmap boundary with the installer compatibility branch.",
    "Implemented v3 complete-set admission, defensive accepted bytes, OX-54 identity, and the installer compatibility refusal while retaining the v2 path.",
    "Ran the exact approved focused validator test command once: 20 tests, 0 skipped, 0 failures, 0 errors.",
    "Updated the resource-validation guide and prepared actual fixture evidence plus editable and rendered behavior-board files for Gate 2 review.",
    "Recorded Gate 2 owner approval for the resource-validation guide, fixture evidence, and editable/rendered behavior board package with exact file fingerprints.",
    "Corrected the README status at owner direction and refreshed the Gate 2 artifact fingerprint; no implementation or other documentation content changed.",
    "Recorded Gate 2 approval of the corrected documentation package and returned to exact Gate 3 candidate preparation.",
    "Changed the README status line to a stable cycle-plan pointer and refreshed its SHA-256 fingerprint; implementation and other documentation content are unchanged.",
    "Recorded final Gate 2 approval and resumed exact Gate 3 candidate preparation.",
    "Published and verified feat(scene-pack): validate v3 multi-resource archives as 49cf513886820f3768251cea72f75387a03ef05c on origin/main; recorded actual outcome, evidence and limitations. OX-PACK.5 remains unstarted."
  ],
  "evidence": [
    "docs/ROADMAP.md OX-PACK.4 and OX-PACK.5 entries",
    "docs/SCENE_PACK_MANIFEST_V3.md",
    "docs/SCENE_PACK_RESOURCE_VALIDATION.md",
    "docs/SCENE_PACK_MANIFEST_DECODER.md",
    "app/src/main/java/com/oxygen/weather/timeline/data/scenepack/ScenePackInstaller.kt: install exhaustively handles existing accepted/rejected result types and exposes OX91_MANIFEST_REJECTED for the prior v3 validator rejection",
    ".codex/test-artifacts/240-ox-pack2-deterministic-builder/README.md",
    "OX-PACK.3 closeout in .codex/history/plans/241-ox-pack3-versioned-manifest-decoder.md",
    "Audit reviewed commits 219c73e, 8af287e, 6365d51, 2736b0a, 66d0ac2, 0ec8af9, 30d34ed, and 68b9c64, including PACK.1–3 and WORLD.1–3 board packages and later approval/publication records.",
    ".codex/test-artifacts/241-ox-pack3-versioned-manifest-decoder/behavior-board.md",
    ".codex/test-artifacts/240-ox-pack2-deterministic-builder/behavior-board.dot",
    ".codex/concepts/OX-PACK.1-versioned-contract/behavior-board.md",
    ".codex/test-artifacts/238-ox-world3-independent-world-composition/behavior-board.md",
    ".codex/test-artifacts/237-ox-world2-neutral-receiver-eligibility/behavior-board.md",
    ".codex/test-artifacts/236-ox-world1-registered-plane-geometry/behavior-board.md",
    "Read-only inspection confirmed the two OX-91 ZIP fixtures and builder identity records exist locally; their required environment variables were unset. The PACK.2 v3 archive also exists locally.",
    "Exact approved command: ./gradlew :app:testDebugUnitTest --tests 'com.oxygen.weather.timeline.data.scenepack.ScenePackResourceValidatorTest' with OX-91 baseline, olive, and OX-PACK.2 fixture environment variables; PASS.",
    ".codex/test-artifacts/242-ox-pack4-multiresource-validation/README.md",
    ".codex/test-artifacts/242-ox-pack4-multiresource-validation/validator-evidence.md",
    ".codex/test-artifacts/242-ox-pack4-multiresource-validation/behavior-board.dot",
    ".codex/test-artifacts/242-ox-pack4-multiresource-validation/behavior-board.svg",
    ".codex/test-artifacts/242-ox-pack4-multiresource-validation/behavior-board.png"
  ],
  "next_stage_read_set": [
    "AGENTS.md",
    ".codex/current.md",
    ".codex/plans/242-ox-pack4-multiresource-validation.md",
    "docs/ROADMAP.md",
    "docs/SCENE_PACK_RESOURCE_VALIDATION.md",
    "app/src/main/java/com/oxygen/weather/timeline/data/scenepack/ScenePackResourceValidator.kt",
    "app/src/main/java/com/oxygen/weather/timeline/data/scenepack/ScenePackInstaller.kt",
    "app/src/main/java/com/oxygen/weather/timeline/ui/OlivePackCandidate.kt",
    "app/src/test/java/com/oxygen/weather/timeline/data/scenepack/ScenePackResourceValidatorTest.kt",
    ".gitignore",
    "docs/SCENE_PACK_RESOURCE_VALIDATION.md",
    ".codex/test-artifacts/242-ox-pack4-multiresource-validation/README.md",
    ".codex/test-artifacts/242-ox-pack4-multiresource-validation/validator-evidence.md",
    ".codex/test-artifacts/242-ox-pack4-multiresource-validation/behavior-board.dot",
    ".codex/test-artifacts/242-ox-pack4-multiresource-validation/behavior-board.svg",
    ".codex/test-artifacts/242-ox-pack4-multiresource-validation/behavior-board.png"
  ],
  "next_action": "OX-PACK.4 is closed after its approved documentation and publication were verified. Do not activate OX-PACK.5 without separate owner slice selection and planning."
}
```
<!-- cycle-checkpoint:end -->

## Intended outcome and scope

Extend `ScenePackResourceValidator.validate(File)` to admit the actual PACK.2
v3 archive as a complete validated declaration/resource set. Manifest decoding
remains internal to this API; `ScenePackManifestDecodeResult.AcceptedV3` is the
handoff from the existing decoder, not an additional caller-supplied input.

### Admission stages and limits

1. Retain the existing version-neutral archive inspection under the legacy
   ceilings of 64 entries and 65,536 central-directory bytes. These checks
   still occur before central-record allocation and before opening `ZipFile`.
   The bounded EOCD search, central/local-header inspection, archive index,
   JDK entry enumeration, and at most 16,384 manifest bytes precede version
   selection. Do not impose a new global archive-length cap on v2.
2. Decode the exact root manifest bytes with the existing decoder. Preserve
   its current rejection mapping. A v2 result continues through the existing
   acceptance path, including its 1,572,864-byte per-resource and aggregate
   limits, result type, identity, and metadata acceptance behavior.
3. For an accepted v3 declaration, check entry count, central-directory byte
   count, and total archive length, in that order, before v3 metadata/profile
   and membership checks and before reading or allocating resource payloads.
   Inclusive v3 ceilings are 16 entries, 16,384 central-directory bytes, and
   8,429,568 total archive bytes. Retain these measured quantities in the
   archive index. A violation returns `LIMIT_EXCEEDED`. These are post-dispatch
   checks; the plan does not claim that the smaller v3 ceilings bound the
   initial metadata scan.
4. Enforce the v3 profile and membership below, then read resources with an
   inclusive 2,097,152-byte per-resource limit and 8,388,608-byte aggregate
   limit. Count actual bytes read and use checked arithmetic. Validate each
   member's ZIP CRC, PNG container, IHDR canvas agreement, and declared SHA-256
   before constructing the accepted result.

### V3 archive profile and membership

Use classic single-disk, stored, unencrypted ZIP with supported Unix member
metadata. Existing checks continue to reject ZIP64, data descriptors,
unsupported member types, malformed records, and duplicate names. On the v3
branch additionally require zero local and central extra-field lengths,
zero entry-comment lengths, and zero EOCD archive-comment length. Retain
these lengths during initial inspection without changing v2 acceptance.
Profile or membership violations return `ARCHIVE_REJECTED`.

Require one root `manifest.json` and exactly the four declared resource files.
Only canonical empty directories that are ancestors of those resources are
permitted. Reject missing or undeclared files, non-ancestor directories,
symlinks, traversal, and any declared file that occupies another resource's
ancestor path. Include implicit directories in that check: `assets/a.png`
conflicts with `assets/a.png/b.png` even without directory entries. Preserve
the existing rejection of `manifest.json/…` paths. This check belongs in the
validator; the decoder and public schema are unchanged.

### Resource checks and accepted value

For each declared `image/png`, retain bounded PNG framing, chunk-order, and
CRC validation. Require IHDR width and height to equal the decoded canvas for
all three planes and the receiver mask. The decoder already establishes the
four distinct references and bounded canvas geometry. Return
`UNSUPPORTED_RESOURCE` for a malformed PNG container or canvas disagreement,
before comparing exact bytes with the declared lowercase SHA-256; a digest
mismatch returns `DIGEST_MISMATCH`. Container validation does not inflate IDAT
or establish pixel-stream decodability.

Preserve the v2 `ScenePackResourceValidationResult.Accepted` API. Add a distinct
v3 accepted result carrying `ScenePackManifestV3`, all four resources, and the
content identity. Privately own defensive copies of resource bytes and expose
only defensive-copy access; neither a returned map nor its arrays may mutate
the stored validated value. Construct it only after all four resources pass.
Keep existing bounded rejection categories and expose no partial resources or
exception text. Existing v2 consumers must continue to accept only the v2
result. Add an exhaustive `AcceptedV3` branch to `ScenePackInstaller.install`
that returns `REJECTED` with its existing external reason
`OX91_MANIFEST_REJECTED` before any install write. Source-review that branch
and the `OlivePackCandidate` cast boundary; no v3 installation is admitted.

The v3 result's validated canvas dimensions and four resource bindings are
the decoded-size handoff inputs. Derive pixel and RGBA8888 estimates with
checked arithmetic for the evidence table, not as new result fields or a
runtime admission decision: the 887 × 1774 fixture yields 25,176,608 bytes
for four resources, and the 2,097,152-pixel canvas limit yields a maximum of
33,554,432 bytes for four resources. PACK.5 may reuse this inventory; RUN.2
owns measured candidate admission.

Generalize content-identity calculation to the exact manifest plus declared
resources using the existing OX-54 domain prefix, member count, UTF-8 path-byte
ordering, and length framing. `docs/SCENE_PACK_CONTENT_IDENTITY.md` already
defines arbitrary member maps; no new identity contract is needed. The PACK.2
fixture's expected identity is:

`sha256:afafd444b9393f118ee60ee9505fff8ef95ccc022dbb430b53fa521f4a68f50e`

### Exclusions and ownership

No changes to the manifest decoder, public schema, builder, trusted origin or
entitlement, extraction, installer storage/write path, persistence, bitmap
decode, renderer, activation, forecast/timeline, or UI. The installer change is
limited to the compatibility rejection above. `registered-multi-plane`
activation remains unavailable until RUN.3 proves its trusted mapping.

PACK.5 records fixture inventory; RUN.1 owns installed storage; RUN.2 owns
actual decoded-resource and old/new candidate admission. No broad fuzzing,
broad test suite, standalone Android build, or device run is proposed.

## Acceptance and proposed verification authorization

### Fixture and result evidence

Replace `rejectsV3ArchiveBeforeResourceReads`, whose expectation belongs to
PACK.3, with focused v3 acceptance/rejection coverage. The real PACK.2 archive
check must require `OX_PACK3_ARCHIVE` and fail clearly if it is unset or the
file is unavailable; do not silently return or skip that acceptance evidence.

Accept the exact fixture manifest and four resources. Compare every returned
resource with its archive member and declared digest, and compare OX-54 with
the recorded value above. Assert that mutating returned arrays or modifying a
returned map cannot alter subsequent reads of the accepted value or its
identity. Cover a failure after earlier resources have passed to establish
that rejection exposes no partial set. Source-inspect unchanged path, member-type,
ZIP CRC, PNG, and arithmetic checks, the installer's v3 rejection before writes
with its prior `OX91_MANIFEST_REJECTED` reason, and the v2-only Olive cast.

### Rejection and limit evidence

| Case | Expected disposition | Required evidence |
| --- | --- | --- |
| Missing or undeclared files; explicit or implicit file/ancestor conflicts | `ARCHIVE_REJECTED` | Focused cases, including `manifest.json/…`; accept safe ancestor directories. |
| Local/central extras, entry comments, or archive comments | `ARCHIVE_REJECTED` | Focused v3 metadata cases. |
| Declared SHA-256 mismatch | `DIGEST_MISMATCH` | Focused case with otherwise valid PNG and archive. |
| PNG container failure or IHDR/canvas disagreement | `UNSUPPORTED_RESOURCE` | Focused cases; manifest dimensions and digest must not mask the intended disagreement. |
| Initial 64-entry / 65,536-byte metadata ceilings | `LIMIT_EXCEEDED` one over | Retain existing v2 exact-limit acceptance and one-over probe assertions proving rejection before record scans and `ZipFile` opening. |
| V3 per-resource bytes | `LIMIT_EXCEEDED` one over | Accept a valid synthetic PNG at 2,097,152 bytes and reject one byte over. Match manifest dimensions/digests so unrelated checks do not mask the intended boundary. |
| V3 aggregate bytes | Accept at 8,388,608 bytes | Accept four valid 2,097,152-byte resources at exactly the cap. Source-review checked accumulation and the aggregate guard. Four references mean any aggregate overrun also violates a per-resource cap; do not claim an independently reachable aggregate-only rejection. |
| V3 16-entry / 16,384-byte directory ceilings | `LIMIT_EXCEEDED` one over each | Use individually over-cap fixtures within the initial legacy ceilings and with decodable manifests. Probes must show only the manifest was read and the limit won before v3 profile/membership checks. A valid member set has at most 13 entries; extra entries or directory padding are intentional invalidities, not accepted boundary fixtures. |
| V3 total archive bytes | `LIMIT_EXCEEDED` over cap | Use an over-cap archive with a valid bounded manifest and other inventory counts below their caps; prove the limit wins before resource reads. Document any additional fixture invalidity and source-review the inclusive comparison. Do not claim a fully valid archive can reach every metadata/transport ceiling. |

Keep the existing v2 baseline and olive artifact acceptance, exact builder
identities, and boundary cases in the selected test class. Reuse this coverage
without adding a broad legacy matrix. Record expected and observed bounded
reasons for new cases; distinguish probe evidence from source-derived evidence.

### Exact proposed command

After explicit Gate 1 approval, run the following from the repository root:

```bash
OX91_PACK_BASELINE_ARTIFACT="$PWD/.codex/test-artifacts/163-ox91-pack-resource-validation/first-city-canopy-baseline-v2.zip" \
OX91_PACK_OLIVE_ARTIFACT="$PWD/.codex/test-artifacts/163-ox91-pack-resource-validation/first-city-canopy-olive-v2.zip" \
OX_PACK3_ARCHIVE="$PWD/.codex/test-artifacts/240-ox-pack2-deterministic-builder/registered-park-fixture-v3-a.zip" \
./gradlew :app:testDebugUnitTest --tests 'com.oxygen.weather.timeline.data.scenepack.ScenePackResourceValidatorTest'
```

Read-only planning inspection confirmed these ZIP paths and the existing
`builder-baseline.txt` / `builder-olive.txt` records under the OX-91 evidence
directory exist locally. The test also uses the repository baseline/olive
source PNGs. Missing fixtures or identity records must be reported as a
verification blocker, not silently skipped or regenerated under this command.
Gradle compilation prerequisites for this unit-test task are included in the
proposed authorization; separate build tasks are excluded.

Run once; repeat only to resolve a concrete failure. Record the exact command,
actual outcome, fixture identities, and any not-run evidence. No automated
verification has been run during planning or this revision.

## Documentation, dependencies, and remaining risks

After authorized implementation and verification, update
`docs/SCENE_PACK_RESOURCE_VALIDATION.md` to distinguish v2 behavior from the
implemented v3 profile, admission stages, limits, immutable result, and later
handoffs. Prepare actual source-derived evidence under
`.codex/test-artifacts/242-ox-pack4-multiresource-validation/`: README,
`validator-evidence.md`, and a behavior board with editable DOT plus SVG/PNG
renders. Include exact fixture/member inventory, identity, selected outcomes,
v2 comparison, and evidence limitations. The byte/pixel/bounds table must show
the checked fixture and maximum decoded estimates above as source-derived
inputs, and note that no live memory or overlap was measured. Include the
installer compatibility disposition. No UI artwork or installed capture
applies.

Dependencies OX-PACK.2, OX-PACK.3, and OX-91 are DONE. The reviewed commit and
board references are recorded in the checkpoint. Historical board notes that
say approval is pending are superseded for lifecycle status by their later
approved publication/closeout records; their behavioral evidence remains
usable. WORLD.1–3 establish the common plane/mask geometry, while PACK.1–3
establish the contract, exact archive, and typed declaration.

The remaining implementation risk is changing legacy rejection ordering or
acceptance through shared metadata, PNG, or identity helpers. The focused v2
cases and source review cover that risk.

Context target remains 50–60%, reserving at least 30% for corrections. Expected
application edits are the validator/result implementation, installer
compatibility branch, and focused validator test class, followed by the
resource-validation guide and actual evidence package. Read the decoder and
Olive consumer for interface/compatibility review.
Checkpoint and resume the same scope if needed; any split or material scope
change requires owner approval.
