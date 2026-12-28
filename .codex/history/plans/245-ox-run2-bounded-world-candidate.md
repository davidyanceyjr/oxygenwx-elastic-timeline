# Cycle plan — 245-ox-run2-bounded-world-candidate

State: CLOSED
Plan maturity: FINAL
Cycle ID: `245-ox-run2-bounded-world-candidate`
Roadmap items: OX-RUN.2
Objective: Load one complete installed v3 world candidate with checked admission and explicit resource ownership; preserve v2 and defer activation.

## Cycle roster and approval records

Edit the structured roster below. For the legacy profile, retain the existing
board-first record requirements. The three_gate profile binds Gate 1 to this
plan, records boards after implementation at Gate 2, and binds publication at
Gate 3. It does not require board inputs to draft or approve a plan.

<!-- cycle-manifest:start -->
```json
{
  "schema_version": 2,
  "workflow_profile": "three_gate",
  "cycle_id": "245-ox-run2-bounded-world-candidate",
  "plan_maturity": "FINAL",
  "active_slice": null,
  "slices": [
    {
      "id": "OX-RUN.2",
      "depends_on": [
        "OX-RUN.1",
        "OX-55",
        "OX-60"
      ],
      "status": "DONE",
      "exit": "One complete installed v3 candidate has exact identity, registered decoded resources, checked admission and explicit optional disposition. Failure/cancellation releases partial resources; old ownership remains valid. Actual device load and release fit approved accounting limits. Legacy v2 remains unchanged; no world activation or UI changes.",
      "outcome": "The Gate 1 approved OX-RUN.2 exit is met: complete v3 candidates pass checked 96 MiB admission, explicit resource ownership releases safely on replacement, cancellation and close, and the existing v2 path remains unchanged with no production world activation. The owner approved the corrected Gate 2 behavior package; Gate 3 publication remains pending.",
      "evidence": [
        ".codex/test-artifacts/245-ox-run2-bounded-world-candidate/README.md",
        ".codex/test-artifacts/245-ox-run2-bounded-world-candidate/load-verification.md",
        ".codex/test-artifacts/245-ox-run2-bounded-world-candidate/report.json",
        ".codex/test-artifacts/245-ox-run2-bounded-world-candidate/selected-test-report.xml",
        "docs/SCENE_PACK_RUNTIME_CANDIDATES.md"
      ],
      "ui_artwork_required": false
    }
  ],
  "approvals": {
    "plan": {
      "status": "approved",
      "approved_by": "owner",
      "approved_on": "2026-12-27",
      "sha256": "bed807946488200c2cd86f76b5b8f290b25facc22ce890fb03005821cf4f002a",
      "rejections": []
    },
    "boards": {
      "ui_artwork_required": false,
      "behavior": {
        "path": "docs/SCENE_PACK_RUNTIME_CANDIDATES.md",
        "approved": true,
        "status": "approved",
        "approved_by": "owner",
        "approved_on": "2026-12-27",
        "artifacts": [
          {
            "path": "docs/SCENE_PACK_RUNTIME_CANDIDATES.md",
            "sha256": "515da901a262c756aa1a084409eb82a7a49f6eb0c5ccf22ab5c0a5f1c3cd1cf3"
          },
          {
            "path": ".codex/concepts/OX-RUN.2-bounded-candidate-load/behavior-board.dot",
            "sha256": "a9549bae610fe5550babcb339694d4dbb49f5fe4cb456889e2fcfa6ac9a8a16c"
          },
          {
            "path": ".codex/concepts/OX-RUN.2-bounded-candidate-load/behavior-board.svg",
            "sha256": "747686954feeb39b1d927f961ec364499a3a9ce8a1707df005c2320a71947720"
          },
          {
            "path": ".codex/concepts/OX-RUN.2-bounded-candidate-load/behavior-board.png",
            "sha256": "73387cd02aaac552a4771773878faf1e1460001327725cf93fe4579c181b93d8"
          },
          {
            "path": ".codex/test-artifacts/245-ox-run2-bounded-world-candidate/README.md",
            "sha256": "a14a890ebad9c806430496fa7bdb56904eddbc894ef969722688ea416585e032"
          },
          {
            "path": ".codex/test-artifacts/245-ox-run2-bounded-world-candidate/load-verification.md",
            "sha256": "39e68984322284ff990c4b6a88a75ae436d998cae095754d3574d3083d08cb36"
          },
          {
            "path": ".codex/test-artifacts/245-ox-run2-bounded-world-candidate/report.json",
            "sha256": "ce0cdd006fa6b349d66100d26a2e26cb2a7a241e4eb8a7bcd6ebfa670eadc172"
          },
          {
            "path": ".codex/test-artifacts/245-ox-run2-bounded-world-candidate/selected-test-report.xml",
            "sha256": "1dbd892c0fe71914153d569cda81e814d3755bf39580b5150e0eb83d2a9da687"
          },
          {
            "path": ".codex/test-artifacts/245-ox-run2-bounded-world-candidate/focused-test.log",
            "sha256": "8c6f1f7ce18c0b64665a86ea8266ef656373b2636faecfd5b3e8b99eae379b1f"
          },
          {
            "path": ".codex/test-artifacts/245-ox-run2-bounded-world-candidate/debug-build.log",
            "sha256": "7496077092d082ed29d6b55f746ee5ec3175b999f273ba46af4db70304904e5d"
          },
          {
            "path": ".codex/test-artifacts/245-ox-run2-bounded-world-candidate/device-install.log",
            "sha256": "781a31c82430c97897af612ece5e0ca2205e301cb5ff121ce2660541ea5182c7"
          },
          {
            "path": ".codex/test-artifacts/245-ox-run2-bounded-world-candidate/device-proof-root.log",
            "sha256": "e3b0c44298fc1c149afbf4c8996fb92427ae41e4649b934ca495991b7852b855"
          },
          {
            "path": ".codex/test-artifacts/245-ox-run2-bounded-world-candidate/device-fixture-transfer.log",
            "sha256": "e3b0c44298fc1c149afbf4c8996fb92427ae41e4649b934ca495991b7852b855"
          },
          {
            "path": ".codex/test-artifacts/245-ox-run2-bounded-world-candidate/device-proof-start.log",
            "sha256": "c49f1ce38a11f1b3cfb7b267ba5afb7d6b43056b36082fb7da71a72b62659e76"
          },
          {
            "path": ".codex/test-artifacts/245-ox-run2-bounded-world-candidate/fixture-sha256.log",
            "sha256": "3ad1ae1182f1c70229e582ef2e852ec5bd5d4cde2e0b8d7f16608c64eb9466ec"
          },
          {
            "path": ".codex/test-artifacts/245-ox-run2-bounded-world-candidate/adb-devices.log",
            "sha256": "0401243157f2cd9953bd0898f136955c98cc6a429e444a2f2598f9dbad5f91a5"
          }
        ],
        "rejections": [
          {
            "feedback": "Correct the three current-state statements to show Gate 2 approval was recorded on 2026-12-27. Keep logs that accurately record earlier workflow state unchanged. Resubmit the complete behavior documentation package for Gate 2 approval before preparing Gate 3 again.",
            "rejected_by": "owner",
            "rejected_on": "2026-12-27"
          },
          {
            "feedback": "Owner selected the stable cycle ID reference and renewed Gate 2: remove the active .codex/plans path from the evidence README and identify the plan by cycle ID so the reference remains valid after closeout. Resubmit the complete behavior package.",
            "rejected_by": "owner",
            "rejected_on": "2026-12-27"
          }
        ]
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
    "summary": "OX-RUN.2 implementation and evidence meet the approved bounded candidate-load exit. The corrected 16-artifact Gate 2 behavior package was approved by the owner on 2026-12-27. This is prepared closeout only; Gate 3 publication is pending.",
    "verification": [
      "Authorized focused JUnit command ./gradlew :app:testDebugUnitTest --tests com.oxygen.weather.timeline.ui.WorldPackCandidateTest passed; selected report records 9 tests, 0 skipped, 0 failures, and 0 errors.",
      "Authorized ./gradlew :app:assembleDebug passed.",
      "Pixel 3 XL 8AKY0M32X debug proof passed the exact fixture hash, complete A/B loads, release of B with A surviving, cancellation cleanup, repeated A close, and zero final reservations; measured cold and replacement peaks were 40,352,820 B and 65,529,428 B.",
      "python scripts/dev.py workflow passed at PUBLISH; git diff --check passed.",
      "git branch --show-current was main and git ls-remote origin refs/heads/main matched HEAD 1a3d6742cf8241ebb77f84c87c91aaa8104bf133."
    ],
    "evidence_directory": ".codex/test-artifacts/245-ox-run2-bounded-world-candidate/"
  }
}
```
<!-- cycle-manifest:end -->

## Workflow checkpoint

Update this record at every stage boundary. Keep its next-stage read set exact.

<!-- cycle-checkpoint:start -->
```json
{
  "cycle_id": "245-ox-run2-bounded-world-candidate",
  "slice_ids": [
    "OX-RUN.2"
  ],
  "stage": "PUBLISH",
  "prior_cycle_state": "ACTIVE",
  "accepted_boards": [
    "docs/SCENE_PACK_RUNTIME_CANDIDATES.md",
    ".codex/concepts/OX-RUN.2-bounded-candidate-load/behavior-board.dot",
    ".codex/concepts/OX-RUN.2-bounded-candidate-load/behavior-board.svg",
    ".codex/concepts/OX-RUN.2-bounded-candidate-load/behavior-board.png",
    ".codex/test-artifacts/245-ox-run2-bounded-world-candidate/README.md",
    ".codex/test-artifacts/245-ox-run2-bounded-world-candidate/load-verification.md",
    ".codex/test-artifacts/245-ox-run2-bounded-world-candidate/report.json",
    ".codex/test-artifacts/245-ox-run2-bounded-world-candidate/selected-test-report.xml",
    ".codex/test-artifacts/245-ox-run2-bounded-world-candidate/focused-test.log",
    ".codex/test-artifacts/245-ox-run2-bounded-world-candidate/debug-build.log",
    ".codex/test-artifacts/245-ox-run2-bounded-world-candidate/device-install.log",
    ".codex/test-artifacts/245-ox-run2-bounded-world-candidate/device-proof-root.log",
    ".codex/test-artifacts/245-ox-run2-bounded-world-candidate/device-fixture-transfer.log",
    ".codex/test-artifacts/245-ox-run2-bounded-world-candidate/device-proof-start.log",
    ".codex/test-artifacts/245-ox-run2-bounded-world-candidate/fixture-sha256.log",
    ".codex/test-artifacts/245-ox-run2-bounded-world-candidate/adb-devices.log"
  ],
  "completed_gates": [
    "gate1_plan_approved",
    "gate2_behavior_approved"
  ],
  "decisions": [
    "Owner assigned OX-RUN.2 for Gate 1 planning only; no implementation or automated verification approved.",
    "Owner directed revision 2 to use the recommended audit resolutions for PNG/alpha admission, ownership access, deterministic cancellation proof and repeated prose; this was not Gate 1 implementation approval.",
    "Owner explicitly approved Gate 1 revision 2 on 2026-12-27, including the 96 MiB accounting policy and the focused unit, build, and authorized device verification.",
    "Implementation paused before source edits because the resolver exposed encoded sizes only through the copying resourcesByPath getter.",
    "Owner selected option 1 on 2026-12-27: add immutable encoded resource-size metadata to the RUN.1 resolver result so exact accounting precedes its existing defensive resource copy.",
    "Restored unpublished prepared cycle 245-ox-run2-bounded-world-candidate to DOCUMENT for owner-directed revision.",
    "Gate 2 behavior rejected by owner on 2026-12-27: Correct the three current-state statements to show Gate 2 approval was recorded on 2026-12-27. Keep logs that accurately record earlier workflow state unchanged. Resubmit the complete behavior documentation package for Gate 2 approval before preparing Gate 3 again.",
    "Owner approved the revised complete Gate 2 behavior package on 2026-12-27; historical verification logs remain unchanged.",
    "Gate 2 behavior rejected by owner on 2026-12-27: Owner selected the stable cycle ID reference and renewed Gate 2: remove the active .codex/plans path from the evidence README and identify the plan by cycle ID so the reference remains valid after closeout. Resubmit the complete behavior package."
  ],
  "open_questions": [],
  "completed_outputs": [
    "Resolved slice authorities, published dependencies and actual fixture inventory; three_gate boards are post-implementation documentation.",
    "Completed revision 1 with resource ownership, numeric admission policy, acceptance and proposed verification.",
    "Revised the plan after owner-directed audit resolutions; revision 2 is ready for explicit Gate 1 review.",
    "Recorded Gate 1 plan approval.",
    "Activated OX-RUN.2 after Gate 1.",
    "Implemented the Gate 1 approved OX-RUN.2 loader, checked admission policy, resource owner, resolver size metadata seam, focused tests, and debug-only device proof; v2 and production activation boundaries are preserved.",
    "Authorized focused test suite passed with 9 reported tests; debug build passed; actual Pixel 3 XL report passed the fixture hash, complete A/B loads, B release with A survival, cancellation cleanup, repeated A close, and zero final reservations.",
    "Prepared and visually inspected the Gate 2 runtime contract, editable behavior board with SVG/PNG renders, and evidence README, verification record, JSON report, JUnit XML, and command logs.",
    "Recorded Gate 2 behavior approval.",
    "Owner approved the complete OX-RUN.2 Gate 2 behavior documentation package on 2026-12-27; the exact artifacts and SHA-256 fingerprints are recorded in the cycle plan.",
    "Closed slice OX-RUN.2 as DONE.",
    "Cycle closeout summary and verification archived.",
    "Recorded Gate 2 behavior rejection and owner feedback.",
    "Renewed complete Gate 2 behavior package recorded with fresh fingerprints after status-neutral documentation revision.",
    "Renewed Gate 2 approval recorded for the complete 16-artifact behavior package with fresh fingerprints."
  ],
  "evidence": [
    "Fresh origin/main lookup matched published cycle 244 commit 1a3d6742cf8241ebb77f84c87c91aaa8104bf133; Pixel 3 XL 8AKY0M32X authorized; planning workflow checks passed.",
    "Source inspection: app/src/main/java/com/oxygen/weather/timeline/data/scenepack/ScenePackInstaller.kt; ScenePackCurrentGenerationV3 has a defensive resourcesByPath getter and no byte-count accessor.",
    "./gradlew :app:testDebugUnitTest --tests com.oxygen.weather.timeline.ui.WorldPackCandidateTest: successful; selected JUnit XML records 9 tests, 0 skipped, 0 failures, 0 errors.",
    "./gradlew :app:assembleDebug: successful.",
    "Pixel 3 XL 8AKY0M32X debug proof: report.json passed and exact fixture SHA-256 matched; cold and replacement accounted peaks were 40,352,820 B and 65,529,428 B.",
    "git diff --check: passed; python scripts/dev.py workflow: passed before transition.",
    "Recorded Gate 2 behavior approval for the runtime contract, DOT/SVG/PNG board, evidence README, load verification, JSON report, JUnit XML, and all relevant command logs.",
    ".codex/test-artifacts/245-ox-run2-bounded-world-candidate/README.md",
    ".codex/test-artifacts/245-ox-run2-bounded-world-candidate/load-verification.md",
    ".codex/test-artifacts/245-ox-run2-bounded-world-candidate/report.json",
    ".codex/test-artifacts/245-ox-run2-bounded-world-candidate/selected-test-report.xml",
    "docs/SCENE_PACK_RUNTIME_CANDIDATES.md",
    ".codex/history/245-ox-run2-bounded-world-candidate.md",
    "All 16 package files present; only the evidence README fingerprint changed from the prior review."
  ],
  "next_stage_read_set": [
    ".codex/current.md",
    ".codex/plans/245-ox-run2-bounded-world-candidate.md",
    ".codex/history/245-ox-run2-bounded-world-candidate.md",
    "AGENTS.md",
    "docs/ROADMAP_SPECIFICATION.md",
    "docs/ROADMAP.md",
    "docs/SCENE_PACK_RUNTIME_CANDIDATES.md",
    "app/src/debug/AndroidManifest.xml",
    "app/src/debug/java/com/oxygen/weather/timeline/data/debug/DebugWorldCandidateProofActivity.kt",
    "app/src/main/java/com/oxygen/weather/timeline/data/scenepack/ScenePackInstaller.kt",
    "app/src/main/java/com/oxygen/weather/timeline/ui/WorldPackCandidate.kt",
    "app/src/main/java/com/oxygen/weather/timeline/ui/WorldPackRuntimePolicy.kt",
    "app/src/test/java/com/oxygen/weather/timeline/ui/WorldPackCandidateTest.kt",
    ".codex/concepts/OX-RUN.2-bounded-candidate-load/behavior-board.dot",
    ".codex/concepts/OX-RUN.2-bounded-candidate-load/behavior-board.svg",
    ".codex/concepts/OX-RUN.2-bounded-candidate-load/behavior-board.png",
    ".codex/test-artifacts/245-ox-run2-bounded-world-candidate/README.md",
    ".codex/test-artifacts/245-ox-run2-bounded-world-candidate/load-verification.md",
    ".codex/test-artifacts/245-ox-run2-bounded-world-candidate/report.json",
    ".codex/test-artifacts/245-ox-run2-bounded-world-candidate/selected-test-report.xml",
    ".codex/test-artifacts/245-ox-run2-bounded-world-candidate/focused-test.log",
    ".codex/test-artifacts/245-ox-run2-bounded-world-candidate/debug-build.log",
    ".codex/test-artifacts/245-ox-run2-bounded-world-candidate/device-install.log",
    ".codex/test-artifacts/245-ox-run2-bounded-world-candidate/device-proof-root.log",
    ".codex/test-artifacts/245-ox-run2-bounded-world-candidate/device-fixture-transfer.log",
    ".codex/test-artifacts/245-ox-run2-bounded-world-candidate/device-proof-start.log",
    ".codex/test-artifacts/245-ox-run2-bounded-world-candidate/fixture-sha256.log",
    ".codex/test-artifacts/245-ox-run2-bounded-world-candidate/adb-devices.log"
  ],
  "next_action": "Prepare and inspect the complete Gate 3 candidate, exact commit message, origin remote and main branch; request explicit owner approval before publication."
}
```
<!-- cycle-checkpoint:end -->

## Gate 1 plan — revision 2

Revised 2026-12-27 after owner-directed audit resolutions. FINAL means ready
for owner review; implementation and verification still require Gate 1 approval.

### Authority and dependency evidence

- `AGENTS.md`, `docs/ROADMAP_SPECIFICATION.md`, `.codex/README.md` and
  `docs/UI_DEVELOPMENT_WORKFLOW.md` govern this three-gate cycle.
- `docs/ROADMAP.md`, OX-RUN.2 is the assigned scope. OX-RUN.1, OX-55 and
  OX-60 are DONE. Cycle 244's portable Gate 3 trailers and fresh
  `git ls-remote origin refs/heads/main` agree on
  `1a3d6742cf8241ebb77f84c87c91aaa8104bf133`. The local publication cache
  reports published. Earlier prepared-closeout prose is historical.
- `docs/SPECIFICATION.md` and `docs/OXYGEN_EXPERIENCE_SPECIFICATION.md`
  preserve selected-time/weather/gesture authority and forbid heavyweight
  work on the UI thread. This slice changes no presentation behavior.
- `docs/SCENE_PACK_INSTALLATION.md` and
  `app/src/main/java/com/oxygen/weather/timeline/data/scenepack/ScenePackInstaller.kt`
  establish `resolveCurrentGenerationV3(entry)` and its complete verified,
  privately owned encoded set. Each `resourcesByPath` access copies the full set.
- `docs/SCENE_PACK_DEFINITION_ACCEPTANCE.md` and cycle 243's
  `inventory-verification.md` establish the exact fixture and arithmetic below.
  PACK.5's then-current installer rejection is superseded by RUN.1, not a new blocker.
- `app/src/main/java/com/oxygen/weather/timeline/ui/OlivePackCandidate.kt`
  owns the preserved v2 loader and its 8,388,608-byte single-candidate policy.
- `.codex/test-artifacts/175-pack-platform-readiness/OX-60-resource-ownership.txt`
  records composition/reference lifetime, not measured cache or heap release.
  There is no reusable explicit multi-resource owner there.
- `scene-core/src/main/java/com/oxygen/weather/scenecore/ScenePlaneStack.kt`
  and `app/src/main/java/com/oxygen/weather/timeline/presentation/scene/RegisteredWorldComposition.kt`
  require matching plane grids and receiver registration. Use these constraints;
  constructing draw entries or dispatching a world belongs to RUN.3.

### Intended result and implementation boundary

Add `app/src/main/java/com/oxygen/weather/timeline/ui/WorldPackCandidate.kt`
for a minimal v3 admission ledger, loader and resource owner. A small adjacent
pure Kotlin file is allowed if needed to keep arithmetic/lifecycle tests independent
of Android Bitmap.

1. Accept an enabled compatible app-owned catalog entry and resolve it once on
   `Dispatchers.IO` through the RUN.1 resolver. Compare pack ID, display name,
   opaque content version, compatibility and availability. Require manifest v3,
   policy 2, engine 1 and the closed `registered-multi-plane` contract. Preserve
   exact content identity and take immutable snapshots of lists/maps used by the
   candidate. Do not retain mutable caller declarations or encoded arrays in a
   completed candidate. No raw external path becomes loader input.
2. Before bitmap allocation, check the exact four resource references, three
   unique plane roles, same declared grid, Foreground receiver and half-open
   in-grid bounds, supported capabilities and optional-sky/profile agreement.
   Read PNG bounds without pixel decode, verify grid/format against declarations,
   and calculate all products and sums with checked nonnegative Long arithmetic.
   Obtain `resourcesByPath` exactly once. The resolver's private arrays and this
   copy both count. Upstream resolver reads retain their RUN.1 finite byte bounds.
3. Decode the three planes and receiver mask sequentially on the worker, with
   software ARGB_8888, no scaling, no reuse pool and immutable bitmap output
   (`inMutable = false`, `inPremultiplied = true`).
   The upstream validator accepts multiple PNG color types; RUN.2 admits them
   by decoded properties, without a new encoded-color-type restriction. Require
   matching dimensions and config, `isMutable == false`, and premultiplied alpha
   when `hasAlpha` is true. An opaque plane (`hasAlpha == false`) is valid. The
   receiver must report `hasAlpha == true` so it can clip receiver operations;
   no individual pixel is required to be translucent. Check `allocationByteCount`
   before accepting each result. Reject format/allocation discrepancies and
   recycle every acquired bitmap. No pixel-copy alpha conversion or generated mask.
4. Return one complete candidate only after all four resources succeed. Carry
   role/reference registration, exact identity/version, resource byte ledger,
   and optional sky present/absent disposition. Sky has no bitmap allocation;
   omission preserves the declared app-owned fallback for RUN.3. No unknown
   optional resource class is silently loaded or synthesized.
5. Give each candidate a single explicit owner/close handle. Expose only
   read-only image access through guarded getters while open, backed by immutable
   Bitmaps; getters reject calls after close. Previously borrowed image references
   cannot be revoked, so their contract becomes invalid at close. Close is
   idempotent and recycles owned software bitmaps exactly once. Future consumers
   must detach every draw reference before closing; this slice never hands images
   to a production renderer.
6. One process-wide shared v3 admission owner serializes acquisitions and
   reserves before decode. It permits at most two live candidates (old and
   replacement). A third load
   rejects before resolving/allocating; no unbounded request queue or retained
   candidate cache. A replacement failure never closes the old candidate.
   Releasing either owner releases its reservation. Same identity still counts
   separately if loaded twice; no hidden deduplication or borrowed cache lifetime.
7. Cancellation is checked between synchronous decodes and immediately after
   each decode. A bitmap returned during cancellation is still cleaned up.
   Guard the worker-to-caller dispatcher handoff against a lost result: if
   cancellation prevents delivery, close the fully acquired owner. Propagate
   cancellation after cleanup. Recoverable load/decode failures return a bounded
   failure reason and no candidate; cleanup also runs on exceptional exit. Keep
   the handoff cleanup path testable with fake resources.

### Proposed numeric admission policy

These are RUN.2 resource-accounting limits, not measured process-memory limits.
Existing v2 byte cap and loader remain unchanged. V3 uses the existing PACK
limits: four PNGs, each at most 2,097,152 encoded bytes, 8,388,608 aggregate,
axes at most 2048 and at most 2,097,152 pixels per grid. Runtime adds:

| Term | Policy |
| --- | --- |
| Decoded resource | `width × height × 4`, at most 8,388,608 bytes; actual allocation must fit |
| Completed candidate | Four decoded resources, at most 33,554,432 bytes |
| Concurrent owners | At most two completed/in-flight candidate slots; one decode in flight |
| Encoded input | Two copies of the new generation's encoded bytes; no retained archive bytes |
| Decode reserve | One largest decoded resource, at most 8,388,608 bytes, for sequential decode scratch |
| Metadata/buffer reserve | 1,048,576 bytes per acquisition for bounded records, digest/read buffers and bookkeeping |
| Total admission | Old retained decoded bytes + new decoded estimate + two encoded sets + decode reserve + metadata reserve ≤ 100,663,296 bytes (96 MiB) |
| Candidate cache / GPU | Zero new cache and zero GPU uploads in this acquisition-only route |

A cold load sets old bytes to zero. A held replacement counts both candidates
until one is closed; a further acquisition cannot bypass the two-slot limit.
Before resolving, reserve worst-case bounded transient input/decode costs with
the old owner's actual retained allocation; refine using the complete resolved
set before copying/decoding. Account for resolver read buffering inside the
reserve and reject any implementation requiring additional unaccounted copies.

The actual fixture has four 887 × 1774 RGBA PNGs: 6,294,152 decoded bytes each,
25,176,608 total, and 3,916,742 encoded bytes. Its old/new ledger is
`50,353,216 + 7,833,484 + 6,294,152 + 1,048,576 = 65,529,428 bytes`.
At all accepted maxima, the ledger is 93,323,264 bytes (89 MiB); 96 MiB is the
next 16 MiB boundary above that checked maximum, not a copied legacy threshold.
The fixture archive is 3,919,130 bytes, SHA-256
`e2cf08717c82ee1b0522816b0b0adf21bae975a842273e5286c7cd5840576075`, identity
`sha256:afafd444b9393f118ee60ee9505fff8ef95ccc022dbb430b53fa521f4a68f50e`.

The scratch reserve is an explicit policy assumption. Android decoder internals,
allocator overhead, delayed heap reclamation and the already visible app world
are not fully measured by this ledger. Log actual bitmap allocations and the
accounted peak on device. A failed decode, excessive actual allocation or need
for a broader memory architecture returns to Gate 1; do not silently raise caps.
No claim about RSS, heap peak, frame time or future GPU residency follows.

### Proof route and acceptance evidence

Add a debug-only `DebugWorldCandidateProofActivity` and its debug manifest
entry exported for the listed `adb shell am start` command, with a fixed
app-private proof root and fixed fixture location. It runs without a scene/content
view and finishes on completion; it does not select a
world or touch production installation/catalog/preferences. Reuse the existing
installer against that isolated root, install the exact archive, resolve its
verified entry, and call the real loader. An internal decode-progress hook,
defaulting to no-op in production, runs after each acquired bitmap is registered
for cleanup. A debug-only adapter cancels the proof job after the second bitmap;
the worker's immediate cancellation check then releases both. The hook exposes
no external path or Intent control. Keep diagnostics and cancellation controls
out of release entry points. Fixture bytes are copied into
app-private storage with `run-as`, not accepted from an arbitrary Intent path.

One bounded device sequence on Pixel 3 XL `8AKY0M32X`:

- Load A from the real installed fixture, then B while retaining A. Record
  identity, four roles, optional sky disposition, dimensions/config/alpha,
  allocation counts, worker thread, reservations and peak ledger. All four
  actual Bitmap decodes must succeed for each complete candidate.
- Close B and verify its four bitmaps recycled, A remains valid and reservations
  shrink. Trigger deterministic cancellation after the second resource of one
  new attempt; require no returned candidate, both temporary bitmaps recycled,
  temporary reservation released and A still valid. This is cooperative
  cancellation, not process death or a native decoder interruption claim.
- Close A twice; require exactly-once recycling and zero remaining owner
  allocations/reservations. Write a compact structured proof report and finish.

Focused pure tests use fake decode/release resources, not mocked Android pixel
claims: exact fixture/max arithmetic and overflow rejection; registration and
optional-profile rejection; decoded-property decisions for opaque planes and
alpha-capable receivers; per-resource/aggregate and actual-allocation rejection
before completion; third-owner rejection; partial failure cleanup; old-owner
survival; idempotent close; cancellation including handoff cleanup.
No broad decoder, installer, UI, accessibility or performance matrix.

Acceptance requires all of: complete exact device candidate; limits respected;
observed cancellation cleanup with preserved old owner; closed owners release
all tracked bitmaps/reservations; immutable role/identity contract; no changes
to the v2 path, timeline, production selection or render dispatch. Source review
establishes those unchanged boundaries. Installed scene screenshots are not
applicable because no visible product behavior is changed or accepted here.

### Proposed verification authorization

Approval of this revision authorizes only the following focused work, including
reruns after relevant fixes and logging actual results. None has run at planning.

```bash
./gradlew :app:testDebugUnitTest --tests 'com.oxygen.weather.timeline.ui.WorldPackCandidateTest'
./gradlew :app:assembleDebug
adb devices -l
adb -s 8AKY0M32X install -r app/build/outputs/apk/debug/app-debug.apk
adb -s 8AKY0M32X shell run-as com.oxygen.weather.timeline mkdir -p files/ox-run2-proof
adb -s 8AKY0M32X shell am start -W -n com.oxygen.weather.timeline/.data.debug.DebugWorldCandidateProofActivity
```

Before launch, verify the existing cycle 243 archive SHA-256 against the exact
value above, then transfer it using `adb exec-in run-as ... sh -c 'cat >
files/ox-run2-proof/fixture.zip'` with host stdin from that archive. Extract the
fixed `files/ox-run2-proof/report.json` using `adb exec-out run-as ... cat` into
this cycle's evidence directory. Bounded logcat for this proof's tag is allowed
for diagnosis. If the predecessor archive is unavailable, the existing
`scripts/build_scene_pack.py --source docs/scene-pack-examples/multi-plane-fixture-v3
--output <cycle-evidence>/registered-park-fixture-v3.zip` may reproduce it; require
the same exact hash before use. No other device/storage scope is authorized.

Also authorize source/diff inspection, `git diff --check`,
`python scripts/dev.py workflow`, and Graphviz DOT→SVG/PNG plus `DISPLAY=:0 feh`
for post-implementation behavior documentation. No broad automated tests or
release activation. Build is compilation evidence; only the actual report
establishes device decode/release results.

### Documentation, exclusions and risks

At Gate 2 produce `docs/SCENE_PACK_RUNTIME_CANDIDATES.md`, the behavior board
`.codex/concepts/OX-RUN.2-bounded-candidate-load/behavior-board.{dot,svg,png}`,
and `.codex/test-artifacts/245-ox-run2-bounded-world-candidate/README.md`,
`load-verification.md`, actual `report.json`, relevant command logs/test report.
Document the API, ownership states, admission table, commands/results and
limitations. Render and inspect the actual behavior board. No UI artwork is
required. Update only this slice's roadmap outcome and normal cycle records;
Gate 2 and Gate 3 remain separate owner decisions.

Excluded: RUN.3 trusted draw composition, RUN.4 production import/selection,
RUN.5 release acceptance, schema/capability changes, storage record rewrite,
new artwork, timeline/weather/UI work, v2 ownership retrofits, cache eviction
framework, native decoder replacement, process-wide profiling and broad testing.

### Plan review and context estimate

Planning and review remained with the primary agent; no owner gate was approved.
Revision 1 addressed the legacy cap, resolver copies, release evidence and
dispatcher handoff. The owner then directed revision 2's decoded PNG policy,
borrowed-reference contract, process-wide admission scope and deterministic
debug cancellation seam. The pending owner decision covers this revision, its
96 MiB accounting policy and reserves, and the focused verification/device route.

Estimated execution context: 55–65% of the available window (target ≤65%, hard
ceiling 70%), reserving ≥30% for correction. Read this plan, the loader/generation
seams, compact fixture inventory and new proof/tests; avoid rereading historical
boards or broad renderer files. At 65%, checkpoint the same cycle and continue
in fresh context. Material scope changes or inability to meet limits return to
Gate 1; do not split or start RUN.3 automatically.

Planning evidence: initial worktree clean; workflow scaffold passed; predecessor
publication verified against remote; device listed authorized. No application
source modified, automated tests run, build installed or runtime proof claimed.

Revision 1 planning checks: `python scripts/dev.py workflow` passed with cycle 245
PAUSED / REVIEW, resume PLANNED; `git diff --check` passed. The tracker-generated
tracked Python bytecode was restored to its initially clean version.
