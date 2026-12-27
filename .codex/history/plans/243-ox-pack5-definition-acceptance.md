# Cycle plan — 243-ox-pack5-definition-acceptance

State: CLOSED
Plan maturity: FINAL
Cycle ID: `243-ox-pack5-definition-acceptance`
Roadmap items: OX-PACK.5
Objective: Accept the exact registered fixture with geometry, versioned budgets and a bounded RUN handoff

## Cycle roster and approval records

<!-- cycle-manifest:start -->
```json
{
  "schema_version": 2,
  "workflow_profile": "three_gate",
  "cycle_id": "243-ox-pack5-definition-acceptance",
  "plan_maturity": "FINAL",
  "active_slice": null,
  "slices": [
    {
      "id": "OX-PACK.5",
      "depends_on": [
        "OX-PACK.4",
        "OX-WORLD.3"
      ],
      "status": "DONE",
      "exit": "One reproducible exact v3 archive is accepted as the complete registered four-resource set; actual geometry, identity, bytes and checked decoded/overlap estimates are documented against version-owned limits. Unchanged legacy acceptance and one no-partial-result rejection are traced to published evidence. Authoring notes and RUN interfaces distinguish validated definitions from unimplemented installation and activation.",
      "outcome": "The registered Park v3 definition and complete four-resource archive were reproducibly built, byte-compared with PACK.2, accepted by the focused validator, and documented with actual provenance, enforced definition budgets, runtime estimates, role dispositions, and RUN ownership. Gate 2 documentation is approved by the revised exact nine-file package fingerprints; Gate 3 publication remains pending at cycle level.",
      "evidence": [
        "docs/SCENE_PACK_DEFINITION_ACCEPTANCE.md",
        ".codex/test-artifacts/243-ox-pack5-definition-acceptance/inventory-verification.md",
        ".codex/test-artifacts/243-ox-pack5-definition-acceptance/README.md",
        ".codex/test-artifacts/243-ox-pack5-definition-acceptance/behavior-board.png",
        ".codex/plans/243-ox-pack5-definition-acceptance.md"
      ],
      "ui_artwork_required": false
    }
  ],
  "approvals": {
    "plan": {
      "status": "approved",
      "approved_by": "owner",
      "approved_on": "2026-12-27",
      "sha256": "77fb87e4b293735b16fb2e77f2651089236a77083737b0cba7ceda1499e44895",
      "rejections": []
    },
    "boards": {
      "ui_artwork_required": false,
      "behavior": {
        "path": "docs/SCENE_PACK_DEFINITION_ACCEPTANCE.md",
        "approved": true,
        "status": "approved",
        "approved_by": "owner",
        "approved_on": "2026-12-27",
        "artifacts": [
          {
            "path": "docs/SCENE_PACK_DEFINITION_ACCEPTANCE.md",
            "sha256": "ee6eb12e1a9e96dd71dffd5c11e68dde87b0555068aa199b3e96a44e86fd87ac"
          },
          {
            "path": "docs/SCENE_PACK_MANIFEST_V3.md",
            "sha256": "4d1d78e161a9fc594895955aeaba99ae203727e2831643d493d65e79f59e46c2"
          },
          {
            "path": "docs/SCENE_PACK_BUILDER.md",
            "sha256": "e77946821480a6cedfc63d5fb54363d6c3b2bfb0ff978c0d26acb93883df81f6"
          },
          {
            "path": "docs/SCENE_PACK_RESOURCE_VALIDATION.md",
            "sha256": "501c19dd70f0d4ac80fddc3d8ff7784807b68df3913314b995ed37daf66a3bc0"
          },
          {
            "path": ".codex/test-artifacts/243-ox-pack5-definition-acceptance/README.md",
            "sha256": "a21ee815f72b79ed35f6091b03c6b054e4b39d31ed822049962c2e630c2e5015"
          },
          {
            "path": ".codex/test-artifacts/243-ox-pack5-definition-acceptance/inventory-verification.md",
            "sha256": "74d4df77521c027b37599681d11b472371cf161a04c010d49af4d1e2cc16b104"
          },
          {
            "path": ".codex/test-artifacts/243-ox-pack5-definition-acceptance/behavior-board.dot",
            "sha256": "e6cc566ceed1dfac992f65e59c2644a8babe86f8422da0f54a15c654334e2818"
          },
          {
            "path": ".codex/test-artifacts/243-ox-pack5-definition-acceptance/behavior-board.svg",
            "sha256": "ff58ab7ba608b2ce1cd909989b7d5552571039298ea7e06ce8fd6b5d65c07b94"
          },
          {
            "path": ".codex/test-artifacts/243-ox-pack5-definition-acceptance/behavior-board.png",
            "sha256": "833c5e8b8de10ed35d93ea1743d74ca64025e9524426d15ac6176fc29ac77da7"
          }
        ],
        "rejections": []
      },
      "ui_artwork": {
        "path": null,
        "approved": false,
        "artifacts": [],
        "rejections": []
      }
    },
    "publication": {
      "status": "pending"
    }
  },
  "closeout": {
    "closed_on": "2026-12-27",
    "summary": "OX-PACK.5 accepted the reproducible registered Park v3 fixture, complete validated four-resource set, actual definition-budget ledger, and bounded RUN ownership handoff. The exact revised nine-file documentation package received owner Gate 2 approval. This is a prepared unpublished closeout; Gate 3 publication remains pending.",
    "verification": [
      "The authorized builder command exited 0; cmp against the PACK.2 archive exited 0. Archive size was 3,919,130 bytes with SHA-256 e2cf08717c82ee1b0522816b0b0adf21bae975a842273e5286c7cd5840576075.",
      "The exact approved ScenePackResourceValidatorTest.acceptsTheRealV3FixtureAsAnImmutableCompleteResourceSet Gradle selection passed once with BUILD SUCCESSFUL: 1 test, 0 skipped, 0 failures, 0 errors; no broader suite was run.",
      "The standard-library archive inventory check passed for 5 members, exact provenance and source-byte equality, 4 PNG IHDRs at 887x1774, 3,916,742 encoded resource bytes, and 25,176,608 estimated RGBA8888 bytes. PNG IDAT was not inflated and runtime memory was not measured.",
      "PACK.4 unchanged evidence retains v2 baseline/Olive acceptance and final-member READ_FAILURE with no partial accepted set; app validator, decoder, installer, builder, test, and fixture sources were unchanged.",
      "The behavior board SVG/PNG rendered successfully and the PNG was visually inspected. Current git diff --check passed; check_docs.py passed for 8 text artifacts and all local Markdown links. Workflow helper validation passed while recording the Gate 2 approval and slice outcome."
    ],
    "evidence_directory": ".codex/test-artifacts/243-ox-pack5-definition-acceptance/"
  }
}
```
<!-- cycle-manifest:end -->

## Workflow checkpoint

<!-- cycle-checkpoint:start -->
```json
{
  "cycle_id": "243-ox-pack5-definition-acceptance",
  "slice_ids": [
    "OX-PACK.5"
  ],
  "stage": "PUBLISH",
  "prior_cycle_state": "ACTIVE",
  "accepted_boards": [
    "docs/SCENE_PACK_DEFINITION_ACCEPTANCE.md",
    "docs/SCENE_PACK_MANIFEST_V3.md",
    "docs/SCENE_PACK_BUILDER.md",
    "docs/SCENE_PACK_RESOURCE_VALIDATION.md",
    ".codex/test-artifacts/243-ox-pack5-definition-acceptance/README.md",
    ".codex/test-artifacts/243-ox-pack5-definition-acceptance/inventory-verification.md",
    ".codex/test-artifacts/243-ox-pack5-definition-acceptance/behavior-board.dot",
    ".codex/test-artifacts/243-ox-pack5-definition-acceptance/behavior-board.svg",
    ".codex/test-artifacts/243-ox-pack5-definition-acceptance/behavior-board.png"
  ],
  "completed_gates": [
    "gate1_plan_prepared",
    "gate1_plan_approved",
    "gate2_behavior_approved"
  ],
  "decisions": [
    "On 2026-12-27 the owner approved the revised nine-file behavior/documentation package by its exact SHA-256 fingerprints.",
    "The owner approved the revised package by exact file fingerprints on 2026-12-27; prior package hashes are superseded."
  ],
  "open_questions": [],
  "completed_outputs": [
    "Prepared and reviewed bounded OX-PACK.5 definition acceptance plan; no application edits or automated tests.",
    "Revision 2 resolves the five audit findings in plan text only; workflow was paused at REVIEW until Gate 1 approval.",
    "Recorded Gate 1 plan approval.",
    "Activated OX-PACK.5 after Gate 1.",
    "Built one fresh deterministic registered Park v3 archive, compared it byte-for-byte with the PACK.2 artifact, and recorded actual member provenance and budgets.",
    "Ran the approved forced focused validator method once; Gradle passed with one test, zero skips, failures, or errors, and the fresh XML report was retained.",
    "Implemented the tracked definition acceptance report and updated manifest, builder, and validator ownership wording; no application or test source changed.",
    "Prepared the complete Gate 2 documentation candidate, including the role dispositions, actual budget ledger, local verification record, and behavior board renders.",
    "Rendered and visually inspected the editable-source behavior board; no UI artwork applies.",
    "Recorded Gate 2 behavior approval.",
    "Recorded owner Gate 2 approval for the exact fingerprinted nine-file behavior/documentation package.",
    "Recorded fresh owner Gate 2 approval for the revised exact nine-file behavior/documentation package.",
    "Closed slice OX-PACK.5 as DONE.",
    "Cycle closeout summary and verification archived."
  ],
  "evidence": [
    ".codex/plans/243-ox-pack5-definition-acceptance.md",
    ".codex/test-artifacts/243-ox-pack5-definition-acceptance/README.md",
    "docs/ROADMAP.md",
    "docs/SCENE_PACK_DEFINITION_ACCEPTANCE.md",
    ".codex/test-artifacts/243-ox-pack5-definition-acceptance/inventory-verification.md",
    ".codex/test-artifacts/243-ox-pack5-definition-acceptance/behavior-board.png",
    ".codex/history/243-ox-pack5-definition-acceptance.md"
  ],
  "next_stage_read_set": [
    ".codex/current.md",
    ".codex/plans/243-ox-pack5-definition-acceptance.md",
    "docs/ROADMAP.md"
  ],
  "next_action": "Record the verified closeout and publication outcome."
}
```
<!-- cycle-checkpoint:end -->

## Gate 1 plan — revision 2

Revised 2026-12-27 at owner direction to resolve all five audit findings.
This authorizes plan revision only; implementation and verification approval
remain pending. Cycle 243 stays paused at REVIEW.
OX-PACK.4 is published at `49cf513886820f3768251cea72f75387a03ef05c`, with its
closeout at `122793e`. OX-WORLD.3 is DONE. Cycle 243 contains only OX-PACK.5.

## Scope

Accept the existing registered Park fixture as the definition handoff to RUN,
using PACK.1–4 evidence and the trusted WORLD.3 registration. Changes are
limited to documentation and evidence. Produce one fresh deterministic archive from the
unchanged committed source, compare it with the published PACK.2 artifact,
and pass that fresh artifact through the existing decoder/validator acceptance
method. Keep historical evidence intact and identify superseded claims by
stage: PACK.3's early v3 rejection was replaced by PACK.4 acceptance, while
the installer still rejects v3 before writes.

The accepted source is `docs/scene-pack-examples/multi-plane-fixture-v3/`.
Expected archive: 3,919,130 bytes, SHA-256
`e2cf08717c82ee1b0522816b0b0adf21bae975a842273e5286c7cd5840576075`.
Expected OX-54 identity:
`sha256:afafd444b9393f118ee60ee9505fff8ef95ccc022dbb430b53fa521f4a68f50e`.
These are predecessor facts to confirm, not results of this cycle.

## Acceptance and deliverables

1. Record exact manifest and four member bytes, SHA-256 values, PNG IHDR
   dimensions/format, role/reference bindings, archive metadata and source
   provenance. Record each pack member's committed app-owned source path in
   the tracked acceptance document and compare each PNG byte-for-byte with
   that source. Compare the manifest with the standalone
   example. PACK.1's local `resource-provenance.md` is supporting material;
   committed fixture resources and the WORLD.3 declaration supply the
   recoverable source mapping.
   Required geometry is three full-grid 887 × 1774 planes plus one full-grid
   Foreground mask; top-left source origin and half-open receiver bounds
   `(298,1208,698,1773)`. Confirm against `CatalogWorld3FixtureDeclaration.kt`
   and `RegisteredWorldComposition.kt`, including mask/source alpha semantics.
2. Confirm `(manifestVersion, rendererPolicyVersion)=(3,2)`, engine marker 1,
   `registered-multi-plane`, the two required public capabilities and optional
   `world.sky.fixed-tint`, with palette `0x663D638E` / `0x66C28368`.
   Document omission behavior by reference to the existing decoder proof.
   Give every WORLD.3 role-matrix row an explicit disposition: public
   declaration, existing app-owned fixture behavior, omitted/no-op, or
   unsupported public declaration. Cover Background; sky underlay/fallback;
   fog; stars; Sun; Moon; cloud layers 1–3; Middleground; Foreground/walkway
   response; blue-wall response; fixed contacts; directional caster footprints;
   emitters; far/near precipitation; location inscription/mural reader; and
   the date role plus post-run wind heading, wind banner and star ambient.
   A row may separate its public fields from its app-owned operations.
   Record each operation's omission/eligibility rule and whether its evidence
   is installed, source-reviewed or unobserved. Preserve WORLD.3's installed
   evidence limits (matched Sun, FOG replay and invalid-mask fallback).
   Existing debug-fixture behavior does not promise external-pack defaults;
   RUN.3 owns the future trusted mapping. No public capabilities are added.
3. Create a budget ledger with actual archive, manifest and per-resource bytes,
   pixel counts, four-byte RGBA estimates, limit headroom, enforcing interface
   and owning version. Preserve v2 policy and all existing v3 thresholds.
   Distinguish shared initial ZIP scan limits (64 entries / 65,536 directory
   bytes) from post-decode v3 limits (16 / 16,384 / 8,429,568 archive bytes).
   Include manifest 16,384 bytes, depth 4, 256 tokens; four resources; each
   encoded resource 2,097,152 bytes, aggregate 8,388,608 bytes; dimensions
   1–2048 with at most 2,097,152 pixels. V2 retains 1,572,864 resource bytes
   per resource and aggregate. The legacy Olive candidate load estimate is
   `encoded resource bytes + width × height × 4 + 524,288 reserve bytes`,
   admitted at `≤ 8,388,608 bytes`. Cite `FirstCityCanopyCandidateLoader`
   in `app/src/main/java/com/oxygen/weather/timeline/ui/OlivePackCandidate.kt`
   (`estimate`, `admit`, `withinBudget`). Preserve these v2 values; this
   formula is not a decoded-only ceiling or a v3 admission policy.
4. Record estimates without claiming runtime admission: current fixture
   encoded total 3,916,742; per-image RGBA 6,294,152; four-image RGBA 25,176,608
   bytes. Maximum four-image RGBA is 33,554,432 bytes. The existing
   50,331,648-byte (48 MiB) candidate planning figure is provisional and is
   neither a measured peak nor a two-candidate budget. Two fixture decoded
   sets alone are 50,353,216 bytes; with two encoded sets, 58,186,700 bytes,
   before overhead. Show checked arithmetic and a symbolic old/current + new
   candidate + in-flight/copies/cache accounting model for RUN.2. Account for
   `AcceptedV3` defensive copies on construction and each `assetsByPath`
   access, archive residency if retained, mask storage, row/bitmap overhead,
   and decode buffers. Do not add mutually exclusive allocations as an
   asserted measured peak or select a new runtime cap. RUN.2 must resolve
   actual ownership, overlap and device admission.
5. Deliver a compact authoring and version/capability/status matrix, linking
   existing schema/builder guides. Name `ScenePackManifestDecoder.decode`,
   typed `ScenePackManifestV3`, `ScenePackResourceValidator.validate(File)`,
   `AcceptedV3.manifest`, `.assetsByPath`, `.contentIdentity`, and bounded
   `Rejected.reason` as the definition handoff. RUN.1 owns storage; RUN.2
   decoding/admission; RUN.3 trusted composition. Explicitly distinguish
   validated-but-not-activated, app-owned default, runtime-only and unsupported
   behavior. Preserve the installer refusal `OX91_MANIFEST_REJECTED`.
6. Store the necessary provenance and role dispositions in tracked
   `docs/SCENE_PACK_DEFINITION_ACCEPTANCE.md`, with committed source paths
   and predecessor commit references. Local PACK.1 provenance and WORLD.3
   matrix notes support inspection but are not required to recover the
   handoff. If absent, reconstruct their factual mapping from committed
   fixture assets, `CatalogWorld3FixtureDeclaration.kt`,
   `RegisteredWorldComposition.kt`, and the fixture role sequence/draw branches
   in `app/src/main/java/com/oxygen/weather/timeline/ui/AtmosphericScene.kt`.
   Cite committed boards for installed claims; do not recreate missing
   observations. An unresolved source/evidence discrepancy blocks acceptance.

### Documentation files

Expected implementation-stage changes are documentation/evidence only:

- New `docs/SCENE_PACK_DEFINITION_ACCEPTANCE.md`: authoring, accepted identity,
  geometry/budget/status ledger, recoverable provenance/role dispositions and
  named RUN interfaces.
- `docs/SCENE_PACK_MANIFEST_V3.md`: update design-only/provisional wording to
  distinguish now-enforced definition limits from still-provisional runtime
  estimates. Retain all schema, policy and numeric values.
- `docs/SCENE_PACK_BUILDER.md` and `docs/SCENE_PACK_RESOURCE_VALIDATION.md`:
  short cross-links and current ownership/evidence wording as needed.
- `.codex/test-artifacts/243-ox-pack5-definition-acceptance/`: README,
  inventory/verification record, actual archive and log outputs; behavior
  board with editable DOT and SVG/PNG renders. Narrow `.gitignore` exceptions
  for review documentation/board artifacts; retain generated ZIP/log locally
  with exact reproducible recipe and recorded hashes following PACK precedent.
- Existing cycle pointer/plan, roadmap and eventual history/archive records.

Board documentation follows actual verification and is presented for Gate 2.
Use the cycle evidence directory as the board home and update the roadmap's
placeholder reference. Installed before/after evidence and UI artwork do not
apply: no visible behavior changes. Reference WORLD.3 installed proof with
its exact limitations; never claim the archive itself has been rendered.

Any mismatch in actual fixture identity, registration or policy is a failure
requiring diagnosis. Only evidence/authoring corrections consistent with the
existing contract are included. A required production fix, changed fixture,
new capability or raised limit returns to Gate 1 before implementation.

## Proposed verification authorization

No automated tests have been run for this plan. Approval is requested for the
following execution, including forced reruns of the selected unit task and
its prerequisites. The method filter remains exact; no test or Gradle
configuration changes are included.

```bash
python scripts/build_scene_pack.py \
  --source docs/scene-pack-examples/multi-plane-fixture-v3 \
  --output .codex/test-artifacts/243-ox-pack5-definition-acceptance/registered-park-fixture-v3.zip

cmp .codex/test-artifacts/240-ox-pack2-deterministic-builder/registered-park-fixture-v3-a.zip \
  .codex/test-artifacts/243-ox-pack5-definition-acceptance/registered-park-fixture-v3.zip

OX_PACK3_ARCHIVE="$PWD/.codex/test-artifacts/243-ox-pack5-definition-acceptance/registered-park-fixture-v3.zip" \
./gradlew :app:testDebugUnitTest --rerun-tasks --no-build-cache --tests 'com.oxygen.weather.timeline.data.scenepack.ScenePackResourceValidatorTest.acceptsTheRealV3FixtureAsAnImmutableCompleteResourceSet'
```

Run the fresh build once; byte equality to PACK.2's two equal builds supplies
reproducibility evidence. The one focused test binds the freshly produced
artifact to actual decoder/validator output, four exact bytes/digests, stable
identity and defensive copies. The forced-execution flags address the
external archive path not being declared as a Gradle test input. Record run
start/end and task outcome; require a newly generated
`app/build/test-results/testDebugUnitTest/TEST-com.oxygen.weather.timeline.data.scenepack.ScenePackResourceValidatorTest.xml`
containing exactly the selected method: one test, zero skips, zero failures
and zero errors. Retain that report with the invocation log locally. A stale
report or UP-TO-DATE/FROM-CACHE test outcome does not pass. Repeat only to
resolve a concrete failure; record pass/fail/not-run outcomes.

Authorize bounded read-only Python standard-library ZIP/IHDR/hash/JSON and
integer-arithmetic inventory checks, source inspection, `git diff --check`,
and workflow validation. Record exact inventory commands in the evidence.
PNG container checks do not prove pixel decodability; IDAT inflation is
excluded. Missing required archive or verification evidence is a blocker.
Recoverable local reference notes follow item 6 above.

Reuse PACK.4 `validator-evidence.md` for baseline/olive v2 acceptance and
`rejectsAV3CandidateWithoutPublishingPartialResourcesWhenALaterReadFails`:
final member failure returns `READ_FAILURE` after earlier members passed,
with no accepted partial set. Reference existing limit/digest/membership cases
and PACK.3 structural/sky omission results. Confirm source and fixture inputs
are unchanged before reusing them. No full validator/decoder suite, broad
legacy matrix, separate Android build, installation, device run or profiling.
If a relevant input changed, record the gap and obtain revised verification
approval rather than silently treating old evidence as current.

## Audit disposition and remaining decision

The owner selected the recommended resolution for all five findings on
2026-12-27 and explicitly prohibited implementation. Revision 2 corrects the
legacy budget formula, requires every WORLD.3 role disposition, specifies
forced single-method execution and fresh report criteria, makes provenance
and role evidence recoverable from tracked records, and removes template
instructions and repeated process prose. Required machine-readable records
remain intact. No implementation or test execution was performed.

Audit references: WORLD.3 `0ec8af9` and its behavior/UI boards; PACK.1
`66d0ac2` and contract board, closeout `2736b0a`; PACK.2 `6365d51` and builder
board; PACK.3 `8af287e` and decoder board, closeout `219c73e`; PACK.4
`49cf513` and validator board, closeout `122793e`. PACK.3's old validator
refusal is superseded by PACK.4. Historical gate labels in board artwork are
interpreted using the later cycle approval/publication records.

Estimated context utilization remains 50–60% (an estimate, not telemetry),
based on compact handoffs, targeted source ranges, one fixture and one
focused verification log. Reserve at least 30% for corrections; checkpoint
and resume the same scope before exceeding 70%. Splitting or changing scope
requires owner approval.

Remaining decision: Gate 1 approval of revision 2 and the exact proposed
verification. Gates 2 and 3 remain pending; no later slice is authorized.
