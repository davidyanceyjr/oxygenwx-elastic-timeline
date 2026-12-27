# Cycle plan — 244-ox-run1-atomic-multiresource-install

State: CLOSED
Plan maturity: FINAL
Cycle ID: `244-ox-run1-atomic-multiresource-install`
Roadmap items: OX-RUN.1
Objective: Install complete validated v3 resource generations with atomic pointer publication and legacy v2 compatibility

## Cycle roster and approval records

Gate 1 plan prepared for owner review. No implementation or automated test has
been run in this cycle. Approval is pending.

<!-- cycle-manifest:start -->
```json
{
  "schema_version": 2,
  "workflow_profile": "three_gate",
  "cycle_id": "244-ox-run1-atomic-multiresource-install",
  "plan_maturity": "FINAL",
  "active_slice": null,
  "slices": [
    {
      "id": "OX-RUN.1",
      "depends_on": [
        "OX-PACK.5",
        "OX-57",
        "OX-58"
      ],
      "status": "DONE",
      "exit": "The accepted actual v3 fixture installs as one complete app-owned generation with exact manifest/resource/content identity and a compatible catalog entry. A fresh installer instance resolves the same complete set. A staged failure preserves the prior current pointer and registration; missing or corrupt committed v3 resources yield no partial generation or compatible v3 entry. The existing supported v2 install and legacy record remain readable. Installed storage and rollback are bounded and documented, with a precise RUN.2 handoff and no scene activation.",
      "outcome": "The approved OX-RUN.1 exit is met: complete validated v3 resource generations install and resolve with exact content identity, v2 compatibility remains, and failures preserve the prior generation. Gate 2 documentation is approved; Git publication remains pending Gate 3.",
      "evidence": [
        ".codex/test-artifacts/244-ox-run1-atomic-multiresource-install/README.md",
        ".codex/test-artifacts/244-ox-run1-atomic-multiresource-install/install-verification.md",
        "docs/SCENE_PACK_INSTALLATION.md",
        "docs/INSTALLED_THEME_CATALOG.md"
      ],
      "ui_artwork_required": false
    }
  ],
  "approvals": {
    "plan": {
      "status": "approved",
      "approved_by": "owner",
      "approved_on": "2026-12-27",
      "sha256": "183afdc003d3fedaa3a036ccfabe44a8131d4ad5569480f1c80adcf88d197ca5",
      "rejections": []
    },
    "boards": {
      "ui_artwork_required": false,
      "behavior": {
        "path": ".codex/concepts/OX-RUN.1-atomic-multi-resource-install/behavior-board.dot",
        "approved": true,
        "status": "approved",
        "approved_by": "owner",
        "approved_on": "2026-12-27",
        "artifacts": [
          {
            "path": ".codex/concepts/OX-RUN.1-atomic-multi-resource-install/behavior-board.dot",
            "sha256": "874475f9b4b7f5c485c47419a4ea88b9b65c9677f533dc345e566314229d3a7a"
          },
          {
            "path": ".codex/concepts/OX-RUN.1-atomic-multi-resource-install/behavior-board.svg",
            "sha256": "f294b689f96174d80abed5c757cec361982f17c2c20854f936c371493f45b568"
          },
          {
            "path": ".codex/concepts/OX-RUN.1-atomic-multi-resource-install/behavior-board.png",
            "sha256": "a1311bdea80f44cfe77f75b7da7a3a48d43d83537b2ec85267533446cffd4f31"
          },
          {
            "path": ".codex/test-artifacts/244-ox-run1-atomic-multiresource-install/README.md",
            "sha256": "f6af1c6f27e9bbf85b4e121c98285dbdc57462a0bebf5a8210820511a1f8ab39"
          },
          {
            "path": ".codex/test-artifacts/244-ox-run1-atomic-multiresource-install/install-verification.md",
            "sha256": "8a6cbdf6f133d1f6937e839f49643ec015834bfd0835e3b505d1745f074e3bcc"
          },
          {
            "path": ".codex/test-artifacts/244-ox-run1-atomic-multiresource-install/selected-installer-test-report.xml",
            "sha256": "31d734b9ecdb1e48c3e9e2f6eb360a6ec6a0880c58aea67bc6a62843392743cc"
          },
          {
            "path": ".codex/test-artifacts/244-ox-run1-atomic-multiresource-install/selected-validator-test-report.xml",
            "sha256": "6e31d9e7f5d08b1d54e4ee2a410a7d71994e7c4abdff6d78e3c4649221cf0d11"
          },
          {
            "path": "docs/INSTALLED_THEME_CATALOG.md",
            "sha256": "c19837e9de6d57c9e10bbca04c11124aceeeb85a6d2d6b634e93481dcf9e89c1"
          },
          {
            "path": "docs/SCENE_PACK_INSTALLATION.md",
            "sha256": "65a534c52c970eda45b91b16114a8db308434475614ecb763387230d6cffc1f3"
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
    "summary": "OX-RUN.1 implementation and Gate 2 documentation are complete; a Gate 3 publication candidate is being prepared. Publication remains pending owner approval.",
    "verification": [
      "The final authorized focused Gradle rerun exited 0 with BUILD SUCCESSFUL: 10 installer tests and 1 selected validator test, 0 skipped, 0 failures, 0 errors.",
      "git diff --check exited 0 after the final README clarification; the complete cycle diff check had also exited 0.",
      "python scripts/dev.py workflow exited 0 after the revised Gate 2 package approval; the finish-slice operation validated the workflow after recording OX-RUN.1 DONE."
    ],
    "evidence_directory": ".codex/test-artifacts/244-ox-run1-atomic-multiresource-install/"
  }
}
```
<!-- cycle-manifest:end -->

## Workflow checkpoint

The checkpoint is updated at each stage boundary. Gate 1 remains pending.

<!-- cycle-checkpoint:start -->
```json
{
  "cycle_id": "244-ox-run1-atomic-multiresource-install",
  "slice_ids": [
    "OX-RUN.1"
  ],
  "stage": "PUBLISH",
  "prior_cycle_state": "ACTIVE",
  "accepted_boards": [
    ".codex/concepts/OX-RUN.1-atomic-multi-resource-install/behavior-board.dot",
    ".codex/concepts/OX-RUN.1-atomic-multi-resource-install/behavior-board.svg",
    ".codex/concepts/OX-RUN.1-atomic-multi-resource-install/behavior-board.png",
    ".codex/test-artifacts/244-ox-run1-atomic-multiresource-install/README.md",
    ".codex/test-artifacts/244-ox-run1-atomic-multiresource-install/install-verification.md",
    ".codex/test-artifacts/244-ox-run1-atomic-multiresource-install/selected-installer-test-report.xml",
    ".codex/test-artifacts/244-ox-run1-atomic-multiresource-install/selected-validator-test-report.xml",
    "docs/INSTALLED_THEME_CATALOG.md",
    "docs/SCENE_PACK_INSTALLATION.md"
  ],
  "completed_gates": [
    "gate1_plan_prepared",
    "gate1_plan_approved",
    "gate2_behavior_approved"
  ],
  "decisions": [
    "Owner approved the OX-RUN.1 Gate 1 plan on 2026-12-27; implementation proceeded within the approved scope.",
    "Owner approved revised Gate 2 package fingerprint sha256:5cd0427c39f075f3bfe90abf205e3adad3fa245b7dc27038399b108458b94879 on 2026-12-27."
  ],
  "open_questions": [],
  "completed_outputs": [
    "Final approved focused Gradle rerun passed with 10 installer tests and 1 selected validator test; missing, corrupt, and symlinked v3 members were unavailable.",
    "Recorded Gate 2 behavior approval.",
    "Owner approved the revised Gate 2 behavior documentation package; the cycle manifest records fingerprints for all nine approved artifacts.",
    "Closed slice OX-RUN.1 as DONE.",
    "Cycle closeout summary and verification archived."
  ],
  "evidence": [
    ".codex/test-artifacts/244-ox-run1-atomic-multiresource-install/selected-installer-test-report.xml",
    ".codex/test-artifacts/244-ox-run1-atomic-multiresource-install/selected-validator-test-report.xml",
    ".codex/test-artifacts/244-ox-run1-atomic-multiresource-install/install-verification.md",
    ".codex/test-artifacts/244-ox-run1-atomic-multiresource-install/README.md",
    ".codex/plans/244-ox-run1-atomic-multiresource-install.md",
    "docs/SCENE_PACK_INSTALLATION.md",
    "docs/INSTALLED_THEME_CATALOG.md",
    ".codex/history/244-ox-run1-atomic-multiresource-install.md"
  ],
  "next_stage_read_set": [
    ".codex/current.md",
    ".codex/plans/244-ox-run1-atomic-multiresource-install.md",
    "docs/ROADMAP.md"
  ],
  "next_action": "Record the verified closeout and publication outcome."
}
```
<!-- cycle-checkpoint:end -->

## Gate 1 plan — revision 2

### Plan review

Reviewed against the roadmap exit, PACK.5 fixture inventory and boards,
OX-57/OX-58 storage contract, recent PACK commit history, and current
installer/validator interfaces. Revision 2 resolves the mixed-version budget,
commit-boundary verification, catalog-read consistency, and predecessor
traceability findings. The proposed limits remain approval candidates, not
implemented or measured outcomes.

### Authority and starting facts

The owner selected OX-RUN.1 for Gate 1 on 2026-12-27. This cycle contains only
OX-RUN.1. OX-PACK.5 is DONE and published as `e4a4709`; OX-57 and OX-58 are
DONE. The working tree at intake had no uncommitted application changes.
`docs/ROADMAP.md` defines OX-RUN.1's exit and excludes rendering, release
selection, and new import interfaces. PACK.5's exact fixture has four PNGs,
3,916,742 encoded resource bytes, and OX-54 identity
`sha256:afafd444b9393f118ee60ee9505fff8ef95ccc022dbb430b53fa521f4a68f50e`.
The current installer accepts v2 and rejects `AcceptedV3` before writes. The
existing v2 record codec is schema 1; its current pointer is the sole
committed-generation selector. OX-58 restores entries through that pointer.

### Predecessor behavior constraints

- PACK.4 (`49cf513`) established exact v3 archive membership, all-resource
  digest/IHDR validation, OX-54 identity over manifest and path-ordered exact
  resource bytes, no partial accepted set, and unchanged v2 acceptance. Its
  editable behavior board is
  `.codex/test-artifacts/242-ox-pack4-multiresource-validation/behavior-board.dot`;
  its accepted plan and results are in
  `.codex/plans/242-ox-pack4-multiresource-validation.md` and
  `.codex/test-artifacts/242-ox-pack4-multiresource-validation/`.
- PACK.5 (`e4a4709`) established the exact registered fixture and immutable
  `AcceptedV3` handoff, while leaving installation to RUN.1, decoding to RUN.2,
  and trusted composition to RUN.3. Its editable behavior board is
  `.codex/test-artifacts/243-ox-pack5-definition-acceptance/behavior-board.dot`;
  accepted fixture facts and limits are in
  `.codex/test-artifacts/243-ox-pack5-definition-acceptance/inventory-verification.md`
  and `.codex/history/243-ox-pack5-definition-acceptance.md`.

These references constrain RUN.1 to preserve PACK validation semantics and
store the accepted declaration/resource set without claiming decode or
activation. The RUN.1 Gate 2 board will document actual install and recovery
behavior after implementation.

### Intended change

1. Extend the existing developer/device-local `ScenePackInstaller.install`
   route to consume only complete `ScenePackResourceValidationResult.AcceptedV3`
   values. Keep validator rejection and v2 handling intact. Retain the exact
   validated `manifest.json` bytes in the immutable accepted v3 handoff, with
   defensive copying, so the installed record can preserve and later check
   OX-54 identity without reserializing the manifest. Read the accepted
   resource map once per install attempt and reject any mismatch with the four
   declared paths before writing.
2. Add a bounded version 2 private install record containing exact validated
   manifest bytes, OX-54 identity, app-managed display name/release version,
   compatible registration, and the four declared references. Decode its
   manifest through `ScenePackManifestDecoder`; require a typed v3 result and
   exact record/declaration agreement. Keep schema 1 record bytes and decoder
   readable without migration or rewriting existing generations. Preserve the
   current pointer format unless evidence shows it cannot select the new
   record; if a version change is needed, return to Gate 1 before doing it.
3. Reuse the private pack root, canonical path checks, staging directory,
   synchronized write/flush, atomic generation rename, pending pointer, and
   atomic pointer replacement. Materialize exactly the four declared resource
   paths and one record. Preflight actual distinct directory/file node count,
   encoded byte totals, record size, candidate and replacement totals.
   Dispatch old-generation size accounting by record version before staging,
   so replacement works in either v2→v3 or v3→v2 direction. After
   staging, verify each file length and SHA-256, the record round trip, exact
   resource membership and node count, and recompute OX-54 identity from the
   exact stored manifest bytes plus four stored resources. Publish the pointer
   only after all checks pass. Retain the first-resource interruption seam
   and add a deterministic failure immediately before current-pointer
   replacement. Both seams must leave the old pointer and registration current
   for either record version.
4. Extend current-generation and catalog reads by record version. A v3 read
   checks pointer confinement, bounded record and full typed declaration,
   exact four-file membership, per-file digest and OX-54 identity before it
   returns a complete immutable resource set or compatible registration.
   Catalog restoration can stream checks with bounded buffers; it need not
   retain all resource bytes for every enumerated pack. `queryCatalog`,
   `restoreCatalog`, and the typed v3 resolver must apply the same complete v3
   validity rule: pointer, record, exact membership, resource digests, and
   OX-54 identity all pass before a compatible registration or generation is
   returned. A failed v3 read returns unavailable; it never falls back to an
   orphaned generation. The v2 resolver's existing public return shape and legacy
   record path remain intact. Provide a distinct typed v3 resolver result with
   defensive resource copies as RUN.2's input. Keep the bundled catalog roles
   available through the existing composer.
5. Update the installation and catalog contract documentation. After
   implementation, produce the Gate 2 behavior board and record actual
   evidence and limits in cycle artifacts.

### Atomicity and compatibility invariants

- Staging and promoted but unpointed generations are invisible. The pointer
  replacement selects exactly one complete generation. Failure before it
  leaves the old pointer and catalog registration current, including injected
  failure immediately before pointer replacement; cleanup failure is reported.
  After it, the new generation remains current even if removal of the
  superseded generation fails.
- The source archive is validated once before install, and no mutable external
  file path is retained. All persisted files are confined to the app-owned
  pack root; symlinks, traversal, duplicate destinations, missing files and
  extra files cannot produce a compatible v3 result.
- V3 preserves manifest version/policy/capability/optional omission, four
  exact references, per-resource SHA-256 and OX-54 identity. App-managed
  display name and release version remain separate from those identities.
- Schema 1 v2 records and its supported install/resolve path remain readable;
  installing v3 does not rewrite an old generation in place. This does not
  change v2 archive admission, renderer budgets, or catalog selection state.

### Proposed finite installed-storage limits

Use separate v2 and v3 policies. Keep every published OX-57 v2 number as is.
For v3, approve these inclusive ceilings, derived from PACK.4 admission plus
the existing 32,768-byte record and two 16,384-byte pointer copies:

| V3 quantity | Proposed limit | Basis |
| --- | ---: | --- |
| Materialized nodes per generation | 64 | Existing cap; count unique ancestors, four files, record and root. |
| Encoded resources total | 8,388,608 bytes | PACK.4 aggregate admission ceiling; 2,097,152 per file remains upstream. |
| Install record | 32,768 bytes | Existing record ceiling; includes exact manifest bytes. |
| Expanded generation | 8,421,376 bytes | Resources plus record. |
| Candidate and pointer bookkeeping | 8,454,144 bytes | Generation plus two pointer copies. |
| V3-involved same-pack replacement | 16,875,520 bytes | Maximum old and candidate v3 generations plus two pointer copies; use actual old and candidate sizes. |
| Installer working data | 8,437,760 bytes | One resource-map copy plus record and 16,384-byte write buffer; count the validator-owned accepted copy separately. |

Use an explicit old-record/candidate-record version pair for replacement
accounting. V2→v2 retains OX-57's 3,244,032-byte ceiling. If either side is
v3, retain each side's own generation and candidate limits and enforce
`actualOldGenerationBytes + candidateGenerationBytes + 2 × MAX_POINTER_BYTES`
against 16,875,520 bytes. This covers v2→v3 and v3→v2 while preserving the
published v2→v2 policy; it does not grant a v2 candidate the v3 resource or
record limits.

The actual fixture needs 3,916,742 resource bytes plus its measured record,
within the proposed bounds. Preflight checks use overflow-safe arithmetic and
reject before staging. The working-data figure is installer-owned input and
buffer accounting, not a measured JVM/Android heap peak. Existing validator
copies, allocation overhead, and decoded bitmaps belong to their own
boundaries. If the actual serialized fixture record exceeds 32,768 bytes or
the record format cannot preserve the exact manifest and OX-54 identity,
return to Gate 1 for a budget/format decision.

### Acceptance evidence and authorized verification proposed for Gate 1

The owner is asked to authorize one focused automated command during
implementation, after tests for these cases are added:

```bash
OX91_PACK_BASELINE_ARTIFACT="$PWD/.codex/test-artifacts/163-ox91-pack-resource-validation/first-city-canopy-baseline-v2.zip" \
OX91_PACK_OLIVE_ARTIFACT="$PWD/.codex/test-artifacts/163-ox91-pack-resource-validation/first-city-canopy-olive-v2.zip" \
OX_PACK3_ARCHIVE="$PWD/.codex/test-artifacts/243-ox-pack5-definition-acceptance/registered-park-fixture-v3.zip" \
./gradlew :app:testDebugUnitTest --rerun-tasks --no-build-cache --tests 'com.oxygen.weather.timeline.data.scenepack.ScenePackInstallerTest' --tests 'com.oxygen.weather.timeline.data.scenepack.ScenePackResourceValidatorTest.acceptsTheRealV3FixtureAsAnImmutableCompleteResourceSet'
```

The installer class should establish actual PACK.5 fixture install, exact
four-file and record/pointer identity, fresh-instance catalog restoration and
v3 resolution; interruption after the first staged file and injected failure
immediately before pointer replacement each leave the prior v2/v3 generation
current. Missing/corrupt committed v3 members yield no partial resolver result
or compatible entry through both a fresh `restoreCatalog` and the existing
instance's `queryCatalog`; the existing v2 schema 1 route remains readable.
The validator class covers the changed immutable manifest-byte handoff and
existing complete-set acceptance. The three local
archive paths above were present at planning time; a missing archive later
is a verification blocker, not an excuse to skip a selected test. Inspect the
generation directory and record through the temporary app-private filesystem
used by these tests; capture actual command/result, fixture identity, file
inventory, measured record bytes, budget arithmetic and failure disposition.
Use `git diff --check` and `PYTHONDONTWRITEBYTECODE=1 python scripts/dev.py workflow`
for non-test checks. Do not run broader suites, release UI checks, or device
interaction tests under this approval.

### Exclusions, risks, and handoff

The scope exclusions are bitmap decoding, candidate memory admission, trusted
world composition, release activation and chooser UI, new import routes,
network, payments, forecast/timeline changes, and production fixture
acceptance. This storage-only slice has no visible behavior, so UI artwork is
not applicable.
RUN.2 receives a complete typed v3 generation only after all required
persisted files and identities pass; RUN.2 still owns decoded-resource
lifetimes and candidate overlap. A local storage failure or corrupted current
generation makes that pack unavailable through this boundary. A process or
power loss during pointer replacement is bounded by atomic rename semantics;
this cycle does not claim end-to-end power-loss testing.

Implementation reads are limited to the installer, validator, manifest
decoder, catalog, their focused tests, the installation contract, and the
predecessor evidence linked above. Before Gate 1 approval, estimate this
bounded work against the repository's 70% context ceiling and preserve 30%
for corrections. If the estimate does not fit, checkpoint the same scope and
obtain approval before splitting it. Gate 2 documentation and Gate 3
publication remain subject to their later owner approvals.
