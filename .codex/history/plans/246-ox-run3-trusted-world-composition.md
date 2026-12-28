# Cycle plan — 246-ox-run3-trusted-world-composition

State: CLOSED
Plan maturity: FINAL
Cycle ID: `246-ox-run3-trusted-world-composition`
Roadmap items: OX-RUN.3
Objective: Compare one installed v3 candidate with an internal reference through trusted registered world operations

## Cycle roster and approval records

This cycle is at Gate 1 review. Revisions 5–9 were approved and implemented;
Revision 9 added the narrow debug-only entry path for choosing the RUN.3
reference or candidate after Activity recreation. Revision 10 records the
owner's selected narrow reconciliation of the two governing contracts after
their pre-RUN.3 status wording was found to describe current behavior. It adds
only those two files to the Gate 2 documentation package and states the exact
debug-only proof boundary and limits. Revision 10 awaits Gate 1 approval before
those contract edits or the remaining Gate 2 documentation work.

<!-- cycle-manifest:start -->
```json
{
  "schema_version": 2,
  "workflow_profile": "three_gate",
  "cycle_id": "246-ox-run3-trusted-world-composition",
  "plan_maturity": "FINAL",
  "active_slice": null,
  "slices": [
    {
      "id": "OX-RUN.3",
      "depends_on": [
        "OX-RUN.2",
        "OX-WORLD.3"
      ],
      "status": "DONE",
      "exit": "The installed v3 fixture and internal reference meet the capture and role criteria below. Rejection retains the prior scene; replacement and exit detach draw references before closing their bitmap owner. Existing routes and app-owned selection, readout, timeline and input remain intact. Documentation distinguishes observed behavior from source-reviewed and unobserved roles.",
      "outcome": "Implemented bounded debug-only trusted-world composition for the installed OX-WORLD.3 fixture candidate and internal reference, including exact-row cache-only LIVE proof, identity and label continuity, typed rejection, and installed Sun/FOG evidence. Publication remains pending Gate 3.",
      "evidence": [
        ".codex/test-artifacts/246-ox-run3-trusted-world-composition/README.md",
        ".codex/test-artifacts/246-ox-run3-trusted-world-composition/verification-results.md",
        "docs/SCENE_PACK_TRUSTED_COMPOSITION.md"
      ],
      "ui_artwork_required": true
    }
  ],
  "approvals": {
    "plan": {
      "status": "approved",
      "approved_by": "owner",
      "approved_on": "2026-12-28",
      "sha256": "513e97dec3487408537049c0abfc8e4786d7efb4eab07bbacb00ed9f4c7e25ae",
      "rejections": []
    },
    "boards": {
      "ui_artwork_required": true,
      "behavior": {
        "path": ".codex/concepts/OX-RUN.3-trusted-world-composition/behavior-board.md",
        "approved": true,
        "status": "approved",
        "approved_by": "owner",
        "approved_on": "2026-12-28",
        "artifacts": [
          {
            "path": ".codex/concepts/OX-RUN.3-trusted-world-composition/behavior-board.md",
            "sha256": "2623d69cb546e640bc69da14a29957f73c382eb34000f3b91f3340ce2f151f7b"
          },
          {
            "path": "docs/ROADMAP.md",
            "sha256": "21abdbdd78d80b12934b20af7d6451f64a53c215b11e45a2a57715cb70f421af"
          },
          {
            "path": "docs/SCENE_PACK_MANIFEST_V3.md",
            "sha256": "b7ec4288b7b1df29b03e086ed4ef1617f4419ff140bfbc2c2b9c8b9d8ee54802"
          },
          {
            "path": "docs/SCENE_PACK_RENDERER_COMPATIBILITY.md",
            "sha256": "354506191e2fd5848b4646dd349df4f33336ffedc80de1b329a15b95dcff784f"
          },
          {
            "path": "docs/SCENE_PACK_TRUSTED_COMPOSITION.md",
            "sha256": "c711727051d53d03e01c190cd2f22bb88a7b374dd54118efa9b086c999afa28a"
          },
          {
            "path": ".codex/concepts/OX-RUN.3-trusted-world-composition/behavior-board.dot",
            "sha256": "00b73958cd79098d999671adc0c5356237ece7d2128257588a92925e65242b47"
          },
          {
            "path": ".codex/concepts/OX-RUN.3-trusted-world-composition/behavior-board.svg",
            "sha256": "691d4c461577f506ba0d2181b400d47d37a3e1f3f4c9ccecceab840c4fa23bd5"
          },
          {
            "path": ".codex/concepts/OX-RUN.3-trusted-world-composition/behavior-board.png",
            "sha256": "723ed6d0c508504dbc9882d90dac8845145eddd79e594315b78f8614d0f1a0ee"
          },
          {
            "path": ".codex/concepts/OX-RUN.3-trusted-world-composition/ui-artwork-board.md",
            "sha256": "0c8fc5bc319a015432adc85d186609b52661f170b28ce789fafb93c41bb70d24"
          },
          {
            "path": ".codex/concepts/OX-RUN.3-trusted-world-composition/ui-artwork-board.svg",
            "sha256": "3e89fd8b5b7d29ca7bfaf90769752cf483930d2af2317b79dda85a9ee51352b8"
          },
          {
            "path": ".codex/concepts/OX-RUN.3-trusted-world-composition/ui-artwork-board.png",
            "sha256": "addda6ecfc6753751632dbbdfaf5d9e120335c317542f2057b39cb15f8b35ff2"
          },
          {
            "path": ".codex/test-artifacts/246-ox-run3-trusted-world-composition/README.md",
            "sha256": "1dfb70d55b43350da1a97b1f622d35dad2840ba2a916ff230f65947bb04ce907"
          },
          {
            "path": ".codex/test-artifacts/246-ox-run3-trusted-world-composition/fog-post-label-fix-evidence.md",
            "sha256": "6334952915bcae9bb62c83f04098b19a81e00bcf143405791ae58d69fc805ef6"
          },
          {
            "path": ".codex/test-artifacts/246-ox-run3-trusted-world-composition/fog-post-label-fix-install-verification.md",
            "sha256": "40ea13774e9aefb2a6a4ed470a4c0ce411fbea3d2495bd3a881eba1216704d9e"
          },
          {
            "path": ".codex/test-artifacts/246-ox-run3-trusted-world-composition/world-mapping-matrix.md",
            "sha256": "d6588ec06f5b96dab7e19a122143a62496eaa82853dbdb2182fe9f841654ced9"
          },
          {
            "path": ".codex/test-artifacts/246-ox-run3-trusted-world-composition/world-ownership-trace.md",
            "sha256": "56ab78baa8c1c3e019c1648fc17c1e7fdadc6f2a0bb43fd9ed55e2ee028ca0f4"
          },
          {
            "path": ".codex/test-artifacts/246-ox-run3-trusted-world-composition/verification-results.md",
            "sha256": "ca239231c9daac604efd9ef84ecca124a1b39e7f9700faef52fe399a33376354"
          }
        ],
        "rejections": []
      },
      "ui_artwork": {
        "path": ".codex/concepts/OX-RUN.3-trusted-world-composition/ui-artwork-board.md",
        "approved": true,
        "status": "approved",
        "approved_by": "owner",
        "approved_on": "2026-12-28",
        "artifacts": [
          {
            "path": ".codex/concepts/OX-RUN.3-trusted-world-composition/ui-artwork-board.md",
            "sha256": "0c8fc5bc319a015432adc85d186609b52661f170b28ce789fafb93c41bb70d24"
          },
          {
            "path": "docs/ROADMAP.md",
            "sha256": "21abdbdd78d80b12934b20af7d6451f64a53c215b11e45a2a57715cb70f421af"
          },
          {
            "path": "docs/SCENE_PACK_MANIFEST_V3.md",
            "sha256": "b7ec4288b7b1df29b03e086ed4ef1617f4419ff140bfbc2c2b9c8b9d8ee54802"
          },
          {
            "path": "docs/SCENE_PACK_RENDERER_COMPATIBILITY.md",
            "sha256": "354506191e2fd5848b4646dd349df4f33336ffedc80de1b329a15b95dcff784f"
          },
          {
            "path": "docs/SCENE_PACK_TRUSTED_COMPOSITION.md",
            "sha256": "c711727051d53d03e01c190cd2f22bb88a7b374dd54118efa9b086c999afa28a"
          },
          {
            "path": ".codex/concepts/OX-RUN.3-trusted-world-composition/behavior-board.md",
            "sha256": "2623d69cb546e640bc69da14a29957f73c382eb34000f3b91f3340ce2f151f7b"
          },
          {
            "path": ".codex/concepts/OX-RUN.3-trusted-world-composition/behavior-board.dot",
            "sha256": "00b73958cd79098d999671adc0c5356237ece7d2128257588a92925e65242b47"
          },
          {
            "path": ".codex/concepts/OX-RUN.3-trusted-world-composition/behavior-board.svg",
            "sha256": "691d4c461577f506ba0d2181b400d47d37a3e1f3f4c9ccecceab840c4fa23bd5"
          },
          {
            "path": ".codex/concepts/OX-RUN.3-trusted-world-composition/behavior-board.png",
            "sha256": "723ed6d0c508504dbc9882d90dac8845145eddd79e594315b78f8614d0f1a0ee"
          },
          {
            "path": ".codex/concepts/OX-RUN.3-trusted-world-composition/ui-artwork-board.svg",
            "sha256": "3e89fd8b5b7d29ca7bfaf90769752cf483930d2af2317b79dda85a9ee51352b8"
          },
          {
            "path": ".codex/concepts/OX-RUN.3-trusted-world-composition/ui-artwork-board.png",
            "sha256": "addda6ecfc6753751632dbbdfaf5d9e120335c317542f2057b39cb15f8b35ff2"
          },
          {
            "path": ".codex/test-artifacts/246-ox-run3-trusted-world-composition/README.md",
            "sha256": "1dfb70d55b43350da1a97b1f622d35dad2840ba2a916ff230f65947bb04ce907"
          },
          {
            "path": ".codex/test-artifacts/246-ox-run3-trusted-world-composition/fog-post-label-fix-evidence.md",
            "sha256": "6334952915bcae9bb62c83f04098b19a81e00bcf143405791ae58d69fc805ef6"
          },
          {
            "path": ".codex/test-artifacts/246-ox-run3-trusted-world-composition/fog-post-label-fix-install-verification.md",
            "sha256": "40ea13774e9aefb2a6a4ed470a4c0ce411fbea3d2495bd3a881eba1216704d9e"
          },
          {
            "path": ".codex/test-artifacts/246-ox-run3-trusted-world-composition/world-mapping-matrix.md",
            "sha256": "d6588ec06f5b96dab7e19a122143a62496eaa82853dbdb2182fe9f841654ced9"
          },
          {
            "path": ".codex/test-artifacts/246-ox-run3-trusted-world-composition/world-ownership-trace.md",
            "sha256": "56ab78baa8c1c3e019c1648fc17c1e7fdadc6f2a0bb43fd9ed55e2ee028ca0f4"
          },
          {
            "path": ".codex/test-artifacts/246-ox-run3-trusted-world-composition/verification-results.md",
            "sha256": "ca239231c9daac604efd9ef84ecca124a1b39e7f9700faef52fe399a33376354"
          }
        ],
        "rejections": []
      }
    },
    "publication": {
      "status": "pending"
    }
  },
  "closeout": {
    "closed_on": "2026-12-28",
    "summary": "Prepared OX-RUN.3 closeout: the installed debug-only internal-reference and OX-WORLD.3 fixture candidate meet trusted-world composition, exact cache-only LIVE identity, Chicago FOG label, typed rejection, and bounded owner-disposal proof. Gate 3 publication remains pending.",
    "verification": [
      "PASS: focused Debug unit suite and Debug APK build, recorded in focused-test-post-proof-entry.log and debug-build-post-proof-entry.log.",
      "PASS: final installed Debug APK SHA-256 94beebd32b8fbb008deda0444d8aaaf51d32fa1cb2f92a4edf800a5bb008c992 verified against debug-apk-post-proof-entry.sha256.",
      "PASS: eight final installed capture sidecars and 25 linked image, hierarchy, and trace digests verified for Sun, FOG, landscape recreation, and typed rejection.",
      "PASS: behavior and UI board renders visually reviewed; documentation links, whitespace, workflow validation, and git diff --check passed.",
      "NOT RUN: broad Gradle suite, release install, provider/network tests, performance sweep, and process/GPU memory profile, outside the approved slice."
    ],
    "evidence_directory": ".codex/test-artifacts/246-ox-run3-trusted-world-composition/"
  }
}
```
<!-- cycle-manifest:end -->

## Workflow checkpoint

<!-- cycle-checkpoint:start -->
```json
{
  "cycle_id": "246-ox-run3-trusted-world-composition",
  "slice_ids": [
    "OX-RUN.3"
  ],
  "stage": "PUBLISH",
  "prior_cycle_state": "ACTIVE",
  "accepted_boards": [
    ".codex/concepts/OX-RUN.3-trusted-world-composition/behavior-board.md",
    "docs/ROADMAP.md",
    "docs/SCENE_PACK_MANIFEST_V3.md",
    "docs/SCENE_PACK_RENDERER_COMPATIBILITY.md",
    "docs/SCENE_PACK_TRUSTED_COMPOSITION.md",
    ".codex/concepts/OX-RUN.3-trusted-world-composition/behavior-board.dot",
    ".codex/concepts/OX-RUN.3-trusted-world-composition/behavior-board.svg",
    ".codex/concepts/OX-RUN.3-trusted-world-composition/behavior-board.png",
    ".codex/concepts/OX-RUN.3-trusted-world-composition/ui-artwork-board.md",
    ".codex/concepts/OX-RUN.3-trusted-world-composition/ui-artwork-board.svg",
    ".codex/concepts/OX-RUN.3-trusted-world-composition/ui-artwork-board.png",
    ".codex/test-artifacts/246-ox-run3-trusted-world-composition/README.md",
    ".codex/test-artifacts/246-ox-run3-trusted-world-composition/fog-post-label-fix-evidence.md",
    ".codex/test-artifacts/246-ox-run3-trusted-world-composition/fog-post-label-fix-install-verification.md",
    ".codex/test-artifacts/246-ox-run3-trusted-world-composition/world-mapping-matrix.md",
    ".codex/test-artifacts/246-ox-run3-trusted-world-composition/world-ownership-trace.md",
    ".codex/test-artifacts/246-ox-run3-trusted-world-composition/verification-results.md"
  ],
  "completed_gates": [
    "gate1_plan_approved",
    "gate2_behavior_approved",
    "gate2_ui_artwork_approved",
    "Gate 2 documentation package approved by owner on 2026-12-28.",
    "Gate 2 status addendum approved by owner on 2026-12-28."
  ],
  "decisions": [
    "Owner selected 2026-12-18T14:35:00Z, a verified post-sunrise instant in the same 07:00–08:00 MST fact hour, for the Sun proof.",
    "Owner selected the narrow Chicago saved-place name and display-label handoff for debug activation; the replay record and source facts remain unchanged.",
    "Owner selected the cache-only LIVE exact-time route, pinned asOf and payload SHA-256, and debug-only storage-write counter for the proof.",
    "Owner selected a separate post-proof-entry APK digest and recapture of all inherited installed pairs.",
    "Owner approved Revision 10's narrow reconciliation of the two stale scene-pack contract status descriptions.",
    "The owner flagged a revision loop during a later status-record correction. The exact approved Revision 10 plan content and fingerprint were restored; the current status is recorded in this checkpoint.",
    "Owner approved the narrow Gate 2 addendum: ROADMAP ACTIVE to DONE, its two pending-approval labels to approved, and the evidence README pending label to approved; the rest of the 17-file package is unchanged."
  ],
  "open_questions": [],
  "completed_outputs": [
    "Implemented the approved trusted registered-world mapping and debug-only proof routes for the internal reference and installed OX-WORLD.3 fixture candidate.",
    "Implemented the saved Chicago label handoff, cache-only LIVE exact-row cold-start route, debug proof-entry selection, and source-load/storage-write counters within the approved slice.",
    "Recorded focused-test-post-proof-entry.log, debug-build-post-proof-entry.log, and debug-apk-post-proof-entry.sha256 while preserving earlier digest files.",
    "Recaptured Sun portrait, Sun landscape after Activity recreation, Chicago FOG portrait, and candidate rejection before/after pairs with JSON/XML sidecars and trace links on the final APK.",
    "Restored the exact approved Revision 10 plan fingerprint after the status-only revision loop; returned OX-RUN.3 to DOCUMENT.",
    "Prepared the complete Gate 2 documentation inventory in the cycle evidence README: four docs files, seven board artifacts, and six evidence Markdown files.",
    "Recorded Gate 2 behavior approval.",
    "Recorded Gate 2 ui_artwork approval.",
    "Complete 17-file documentation package approved at Gate 2; package SHA-256 56ebd5ae652a25935b0ef80e9573a65774e9b02b0118e8aa2abd5ce8c450a5a9.",
    "Closed slice OX-RUN.3 as DONE.",
    "Applied owner-approved four-line lifecycle/status addendum and refreshed the complete 17-file Gate 2 approval.",
    "Cycle closeout summary and verification archived."
  ],
  "documentation_files": [
    "docs/ROADMAP.md",
    "docs/SCENE_PACK_MANIFEST_V3.md",
    "docs/SCENE_PACK_RENDERER_COMPATIBILITY.md",
    "docs/SCENE_PACK_TRUSTED_COMPOSITION.md",
    ".codex/concepts/OX-RUN.3-trusted-world-composition/behavior-board.md",
    ".codex/concepts/OX-RUN.3-trusted-world-composition/behavior-board.dot",
    ".codex/concepts/OX-RUN.3-trusted-world-composition/behavior-board.svg",
    ".codex/concepts/OX-RUN.3-trusted-world-composition/behavior-board.png",
    ".codex/concepts/OX-RUN.3-trusted-world-composition/ui-artwork-board.md",
    ".codex/concepts/OX-RUN.3-trusted-world-composition/ui-artwork-board.svg",
    ".codex/concepts/OX-RUN.3-trusted-world-composition/ui-artwork-board.png",
    ".codex/test-artifacts/246-ox-run3-trusted-world-composition/README.md",
    ".codex/test-artifacts/246-ox-run3-trusted-world-composition/fog-post-label-fix-evidence.md",
    ".codex/test-artifacts/246-ox-run3-trusted-world-composition/fog-post-label-fix-install-verification.md",
    ".codex/test-artifacts/246-ox-run3-trusted-world-composition/world-mapping-matrix.md",
    ".codex/test-artifacts/246-ox-run3-trusted-world-composition/world-ownership-trace.md",
    ".codex/test-artifacts/246-ox-run3-trusted-world-composition/verification-results.md"
  ],
  "evidence": [
    "Failed finish-slice was rolled back to valid ACTIVE/PUBLISH; owner-approved 17-file Gate 2 package fingerprints remain intact.",
    ".codex/test-artifacts/246-ox-run3-trusted-world-composition/README.md",
    ".codex/test-artifacts/246-ox-run3-trusted-world-composition/verification-results.md",
    "docs/SCENE_PACK_TRUSTED_COMPOSITION.md",
    ".codex/history/246-ox-run3-trusted-world-composition.md"
  ],
  "next_stage_read_set": [
    ".codex/current.md",
    ".codex/plans/246-ox-run3-trusted-world-composition.md",
    "docs/ROADMAP.md",
    ".codex/test-artifacts/246-ox-run3-trusted-world-composition/README.md"
  ],
  "next_action": "Prepare the verified closeout and exact Gate 3 Git candidate.",
  "approved_plan_revision": 10,
  "approved_plan_sha256": "513e97dec3487408537049c0abfc8e4786d7efb4eab07bbacb00ed9f4c7e25ae"
}
```
<!-- cycle-checkpoint:end -->

## Gate 1 plan — revision 10

Revision 5 records the owner's 2026-12-27 choice to use a verified post-sunrise
instant at `2026-12-18T14:35:00Z` (07:35 MST). This remains within the chosen
07:00–08:00 MST selected hour. The retained catalog resolves the Sunny typed
event from `14:00Z` while the nearest condition and visibility points resolve
from `15:00Z`; both source times must remain explicit in capture evidence.
Installed preflight reports solar elevation `0.663517°` and the existing
walkway response at this instant. The exact `14:30Z` midpoint still has no
solar direction and retains `14:00Z` point samples. The installed readout and
selected timeline are preserved in
`.codex/test-artifacts/246-ox-run3-trusted-world-composition/sun-preflight-readout.xml`;
the resolved source times and response are preserved in
`sun-preflight-boundary.log`.

Revision 6 records the owner's 2026-12-28 choice to add a narrow debug
activation label handoff. On the installed OX-RUN.3 internal-reference route,
the saved Chicago location and REPLAY facts are active while the host label
still says Phoenix. `processCatalogActivationRequest` already looks up the
saved location and builds its request from that saved record, but currently
passes only its `CatalogLocation` through debug activation. The coordinator
updates the selected location without receiving the saved candidate's `name`
and `sceneDisplayLabel`; the existing screen and scene paths already consume
those coordinator fields. The captured mismatch is
`.codex/test-artifacts/246-ox-run3-trusted-world-composition/captures/fog-run3-reference-label-mismatch-preflight.json`.

For normal debug activation and its alternate-startup branch, pass the saved
candidate's place name and scene display label through
`activateCatalogForRequest` into the coordinator activation call. Update both
fields with the selected location in the same coordinator state update. Keep
optional defaults for existing coordinator call sites, and use the saved
candidate values for this saved-location request. Do not add public request
fields or change the saved record. Focused coordinator tests check name and
display-label updates on both normal debug and alternate-startup activation,
plus default behavior for other request call sites. Source review checks that
the debug request forwards the `SavedLocation` candidate fields. The installed
FOG pair and sidecars must show the saved Chicago name and display label while
preserving the same REPLAY payload identity, origin, dataset, selected instant,
typed event, and sampled facts. `CatalogTimeLabScreen` and `AtmosphericScene`
need no label changes because they already read the coordinator's name and
display label.

Revision 7 records the owner's 2026-12-28 choice to use a debug-only
cache-only LIVE activation path for the required Sun landscape pair. The
existing debug activation contract requires `forceRefresh=true` for LIVE, and
`LiveCatalogRepository.load` can refresh a stale stored record. The existing
saved-preview path is restricted to SIMULATED and REPLAY. In addition,
`MainActivity` does not handle orientation changes in place. Landscape rotation
recreates it; the current exact-time selection intent requires an already active
debug session and carries no saved location or cache-only marker. Its cold-start
failure can fall back to ordinary LIVE startup. Therefore the new route must
cover both initial cache-only activation and exact-time cold-start restoration.

Add an explicit debug-only `debug_catalog_cache_only_live` intent mode. Accept it only for
LIVE requests with a saved location and dataset identity, no replay ID, and
`forceRefresh=false`; keep the normal LIVE route's refresh behavior unchanged.
Read the canonical recording directly from the app-private LIVE storage
namespace, validate the stored recording's location, dataset ID and LIVE
provenance against the request, and publish it with cache delivery. This path
must not call `LiveCatalogRepository`, `CatalogSourceRegistry`, or storage
write/refresh operations. Missing, invalid or mismatched records fail closed.
Preserve any already active selection on failure; on a cold start, report the
failure and finish the alternate-startup participant without calling
`fallbackStartup` or `restoreStartup`.

The debug exact-time intent must carry the saved location ID, LIVE dataset ID,
selected instant and cache-only marker when it was launched from the
cache-only LIVE selection. Resolve the saved location again and forward its
place name and scene display label with the cache-only activation. On Activity
recreation, use the alternate-startup coordinator path to re-read the same LIVE
record, validate the existing solar selection against that recording, and
restore the selected instant. Complete startup on either success or failure
without a source request. Keep ordinary exact-time selection and normal LIVE
activation semantics unchanged. Re-enter the existing debug session and
composition controls for the landscape reference/candidate capture.

Focused coordinator tests seed a stale LIVE record and prove byte-equivalent
payload identity, CACHE delivery, unchanged storage writes and zero provider
source calls. Missing and invalid cache cases must preserve an existing
selection where present and must not fall back to a provider on cold start.
Debug lifecycle tests cover the initial cache-only activation, the exact-time
cold-start recreation path, saved place labels, and rejection of invalid
flag/origin/refresh combinations. Installed landscape evidence records the
same payload digest before and after Activity recreation and zero source-load
count changes. The final post-cache-only APK is installed before re-capturing
the plan-required Sun portrait/landscape, FOG portrait and rejection pairs;
older digest and capture artifacts remain historical records.

Revision 8 records the owner's 2026-12-28 choice to pin both cache identity
fields. Add debug-only intent extras `debug_catalog_cache_as_of` and
`debug_catalog_cache_payload_sha256`. Every cache-only LIVE request requires a
parseable `asOf` and a lowercase 64-character SHA-256; missing or malformed
identity is rejected before loading. The initial Sun activation uses the
retained row's pinned values: `2026-12-28T04:39:46.316656Z` and
`88fbe8388d3d76ae7911d08fdf4ed8e3fc44a077c15cf486feeb17edfad82c1e`. The
debug exact-time action launched from the cache-only LIVE selection carries
that verified selection's `asOf` and stored-row payload SHA-256 through Activity
recreation, along with the saved location ID, LIVE dataset, selected instant
and cache-only marker. Preserve the raw-row digest from the exact storage read
in the active cache-only selection so the route does not have to infer it by
re-encoding a decoded recording.

Add an exact-row storage read for cache-only LIVE activation. It selects the
row matching location, LIVE namespace, dataset and the exact `asOf` seconds and
nanoseconds, verifies the row's textual `asOf`, hashes the stored payload bytes
and requires the requested digest, then applies existing full row and
recording validation. Return the verified stored-payload digest through the
cache-only staged/active selection metadata for the exact-time route. A missing
row, malformed timestamp, invalid recording,
metadata mismatch or digest mismatch fails closed; it must never fall through
to another/newer candidate. Existing row keys already include all lookup
identity components, so use the current DAO candidates and key fields without
a schema migration. The path remains a direct app-private storage read with no
`LiveCatalogRepository`, `CatalogSourceRegistry`, provider calls, refreshes or
storage writes.

Focused coordinator/storage tests seed both the planned older Sun row and a
newer valid LIVE row, then prove the pinned request returns the older
byte-identical stored payload with CACHE delivery and zero source calls or
writes. Missing asOf/digest, malformed asOf/digest, missing exact row, wrong
digest and invalid exact payload cases fail closed; an active selection remains
unchanged and cold startup does not fall back. Debug lifecycle tests cover
identity extras on initial activation and exact-time recreation, saved place
labels, preservation of the selected instant, and rejection of invalid
flag/origin/refresh/identity combinations. Installed landscape evidence records
requested and loaded asOf/digest plus source-load and storage-write counters
before and after Activity recreation; the exact pair must match. Install the
final post-identity APK before re-capturing the plan-required Sun
portrait/landscape, FOG portrait and rejection pairs. Older digest and capture
artifacts remain historical records.

### Authority and evidence

`AGENTS.md`, `docs/ROADMAP_SPECIFICATION.md`, `.codex/README.md` and
`docs/UI_DEVELOPMENT_WORKFLOW.md` govern this cycle. OX-RUN.3 is owner-selected
NEXT; OX-WORLD.3 and OX-RUN.2 are DONE. RUN.2's publication commit is
`f41912eac91de226df53353a6fb26aa712edc423` (the locally recorded `origin/main`
at review).

The review used PACK.2–PACK.5 and RUN.1–RUN.2 commits and behavior boards
(cycles 240–245). Their handoffs establish archive construction, typed
validation, atomic installation and candidate ownership, respectively; they
supply no installed RUN.3 composition evidence. Historical PACK boards show
installer rejection that RUN.1 subsequently replaced. Current contracts are
`docs/SCENE_PACK_MANIFEST_V3.md`, `docs/SCENE_PACK_RENDERER_COMPATIBILITY.md`
and `docs/SCENE_PACK_RUNTIME_CANDIDATES.md`.

The PACK.5 archive has SHA-256
`e2cf08717c82ee1b0522816b0b0adf21bae975a842273e5286c7cd5840576075` and content
identity `sha256:afafd444b9393f118ee60ee9505fff8ef95ccc022dbb430b53fa521f4a68f50e`.
Its four PNGs match the bundled fixture images byte for byte. RUN.2 loaded
all four 887 × 1774 bitmaps on Pixel 3 XL `8AKY0M32X`. WORLD.3's installed
Sun/FOG captures and role matrix are under
`.codex/test-artifacts/238-ox-world3-independent-world-composition/`.

### Implementation boundary

1. Add a policy-2 adapter beside `WorldPackCandidate`. Accept an open candidate
   admitted under the loader's v3/policy-2 contract; expose only the read-only
   registration facts needed to check its identity. Explicitly map role IDs
   to `ScenePlane`, borrow pixels through `asImageBitmap`, check plane and
   mask grids against the canvas, and register through `RegisteredWorldPlanes`
   and `RegisteredSceneReceiver`. Identity, owner or registration failures
   return a typed rejection before publication. Do not reparse the archive.
2. Build a separate internal reference from the four fixture images. Share
   its role sequence with the external candidate: Background and app-owned
   selected-time grade/lighting, weather sky and optional fixed palette,
   eligible fog/celestial roles, Middleground, Foreground, then eligible
   walkway response. Use the existing center-crop transform,
   `drawRegisteredPlanePass`, `drawRegisteredDirectionalReceiverPass` and
   `SceneDescription`/`drawScene`. Manifest array order never selects draw
   order. The receiver uses the existing walkway-facing solar/lunar decision,
   clipped by its bounds, mask and Foreground alpha. Keep the enriched
   WORLD.3 proof on its existing route.
3. Add debug internal-reference and installed-candidate choices at the
   `CatalogTimeLabScreen` world seam. Load the fixed app-private PACK.5 archive
   through the RUN.1 installer/resolver and RUN.2 loader. The ownership
   sequence below governs publication and disposal. Both choices use the
   host's selected reading, viewport, readout and timeline.
4. For saved-location debug catalog activation, forward the saved candidate's
   place name and scene display label through `CatalogPickerDelegate` to
   `CatalogActivationCoordinator`, including the alternate-startup request
   branch. Publish both fields alongside the requested location in coordinator
   selection state. Preserve defaults for other coordinator call sites; this
   changes display metadata only and does not modify catalog or saved-location
   data.
5. Add an internal coordinator cache-only LIVE mode and a debug-only intent
   contract with required exact `asOf` and stored-payload SHA-256 extras. Load
   only the exact matching LIVE row, verify the digest over its stored payload
   bytes, return that verified digest with the active selection, and run full
   row validation without provider or write access; never substitute a newer
   candidate. Preserve normal LIVE refresh behavior. Carry the cache-only
   marker, exact identity and saved location through the
   exact-time selection intent so an Android Activity recreation can reload
   the same record and selection. Missing, malformed or mismatched identity or
   payload must end alternate startup with an error and must not enter normal
   saved-location/provider fallback.

Weather facts, source selection, celestial/atmosphere eligibility and lighting
remain app-owned. The pack contributes only the four PNGs, receiver geometry
and optional palette. No pack-supplied callback, code or selector enters a
`SceneEntry`. Both comparison views omit extra Park cloud art, blue-wall
mask, caster/contact shadow art, emitters and painted signage operations;
these omissions do not remove the host's app-owned readout. Other eligible
app operations reuse existing decisions; missing facts are never invented.

### Sky semantics

The internal reference uses `CatalogWorld3FixtureDeclaration.acceptedSkyPalette`:
`skyTint=0x663D638E`, `horizonTint=0x66C28368`. These equal the archive's decimal
ARGB values `1715299214` and `1724023656`; the reference obtains them from its
trusted declaration, independently of the candidate.

Follow WORLD.3's existing draw behavior in both comparison views:

- Draw Background with the app's plane grade and selected-time palette pass.
- At the weather-sky role, draw the existing weather sky. When sky data and a
  selected-time lighting frame are available, overlay the fixed palette using
  the existing `drawSelectedTimeLighting` gradient and its declared alpha.
  The candidate supplies this overlay only for `skyDisposition=PRESENT`.
- For ABSENT, omit that fixed-palette pass. Keep the app's background lighting,
  weather sky and base fallback. If sky data is missing, use `drawCityWorld`;
  a missing lighting frame also suppresses the fixed-palette pass.

The fixed palette does not replace lighting facts, plane grades or receiver
eligibility. The installed fixture has PRESENT, so its Sun sky should match
the reference. ABSENT and missing-frame behavior receive focused unit/source
checks; this plan does not claim installed evidence for those variants.

### Candidate ownership and publication

A debug host owner retains the visible candidate and at most one pending or
retiring candidate, within RUN.2's two-slot limit. Serialize selection and
lifecycle changes on the UI owner; worker loading transfers ownership back
to it. Give requests identities so an abandoned result cannot publish.

| Event | Required ownership action | Evidence |
| --- | --- | --- |
| Load/prepare B while A is visible | Keep A open and visible. Pending B owns its resources until adapter success and request-currentness checks. | Candidate/request IDs, A's selected reading and open state, load/adapter result. |
| Reject, cancel or supersede B | B never enters visible state. Close any acquired B owner once; keep A's scene and reading. | No B publication event; cleanup/slot counts; before/after A captures. |
| Commit B | Publish the scene and its owner together. Keep A alive while its old draw node is being removed. | Ordered `prepared(B)`, `published(B)`, `detached(A)`, `closed(A)` events. |
| Switch to reference/another world or leave host | Cancel/invalidate pending work. Remove the candidate scene's draw node and stored entries/bitmap views, then close its owner. | Draw disposal acknowledgment before close; no later draw event for that owner. |

`detached` means the applied UI change has removed the old Canvas/draw node
and released the host's stored `SceneDescription`, registered planes/receiver
and borrowed image views. Changing a selection variable alone is insufficient.
Tie the acknowledgment to draw-node disposal and reference removal, not an
arbitrary delay or a log placed beside `close()`. Retiring owners remain open
until that acknowledgment; release them before admitting another load.

Focused tests exercise request supersession, rejection, replacement and exit
with controlled ownership/disposal events. Installed diagnostics record
candidate identity, draw/disposal/close order and admission snapshots. Observe
frames after replacement and route exit/reentry; require no draw using a
closed/recycled owner and zero proof-owned slots after exit. This establishes
application reference lifetime, not a GPU completion fence or memory ceiling.
If safe detachment cannot be established, return to Gate 1.

For the rejection capture, first display valid candidate A. Load B from the
same installed fixture, close B before adapter registration using a debug-only
injection, and attempt publication. Require typed closed-owner rejection,
A still open/visible, unchanged reading and no B draw. Never close visible A
to manufacture the rejection. Then demonstrate a successful replacement and
exit using the same lifecycle evidence.

### Capture inputs and acceptance

Use Pixel 3 XL `8AKY0M32X`, one installed APK, native portrait screenshots of
1440 × 2960 pixels, no display-size override, and the hourly timeline. Capture
reference/candidate pairs with the chooser dismissed and the same display
insets, density, font scale and measured scene Canvas bounds. Full screenshot
size is not a substitute for the recorded Canvas rectangle.

| Pair | Selected reading and source | Required result |
| --- | --- | --- |
| Sun | Phoenix, America/Phoenix; `2026-12-18T14:35:00Z` (07:35:00 MST); archived model forecast used by WORLD.3; Sunny typed event at `14:00Z`; nearest condition and visibility points at `15:00Z` (08:00 MST). Record each displayed point-field value from its actual `15:00Z` source during capture preflight; do not carry forward values from the former 14:00Z point sample. Bind every event and point sample to the retained catalog. | All three planes at matching center-crop coordinates; matching fixed sky overlay; visible Sun cue; non-null existing walkway solar response with matching tint, intensity and cloud attenuation; same host facts/timeline and explicit event/point sample times. |
| FOG | Chicago, America/Chicago; `2026-10-28T14:00:00Z` (09:00 CDT); stored REPLAY captured from SIMULATED; FOG, source code 45, 48°F, apparent temperature unavailable, wind direction unavailable and speed 0 mph, precipitation chance 25%; sampled facts at 09:00 CDT. | Matching planes and weather sky; supplied FOG event reaches `resolveUrbanParkFogHaze` and produces the same veil in both views; same source badges, facts and selected time. Host metadata matches the saved candidate's place name and scene display label; the saved place and REPLAY payload identity remain unchanged. |

Before taking either screenshot in a pair, record saved place ID/coordinates/time zone, catalog
origin/dataset/recording ID, as-of and payload identity, selected instant,
typed event sample instant, each point-field sample instant, source events/codes
and evidence tags, visibility, cloud cover, lighting frame,
solar/lunar anchors, resolved role order and receiver response. Use the same
retained catalog and composition inputs throughout the pair; no refresh or
source switch between views. Match the recorded place and catalog IDs, payload
identity, selected instant, typed event sample and point-field sample instants,
and source facts in the reference and
candidate sidecars. Any mismatch invalidates the pair. Capture this state
beside each PNG and hierarchy, including APK hash and measured Canvas bounds.

The retained Sun LIVE record is Phoenix `geonames:5308655`, dataset
`forecast-28d`, as-of `2026-12-28T04:39:46.316656Z`, stored at
`2026-12-28T04:39:48.867685Z`, payload SHA-256
`88fbe8388d3d76ae7911d08fdf4ed8e3fc44a077c15cf486feeb17edfad82c1e`. Require
this exact record for both Sun pairs and after cold-start restoration. Record
the cache-only request and storage/source counters in the test artifacts;
source-load count and storage writes must remain unchanged through selection,
Activity recreation and landscape capture.

WORLD.3's retained metadata/hierarchies establish the table's visible readings
but omit full catalog identity and Canvas bounds. Recover and record those
from the installed source before capture; do not claim historical IDs that
were never recorded. If the required archived Sun source or FOG replay cannot
be recovered, stop evidence collection and return the missing input to the
owner rather than substituting a source or declaring a pass. An unexpected
missing solar response or supplied FOG event also fails the named proof state.
For haze, absent visibility alone is allowed: the existing supplied-event
rule uses its 0.18 blend fallback; record that input and result.

Compare the same source landmarks in all three planes, the open sky, and the
transformed receiver rectangle `(298,1208,698,1773)`. Require the same transforms,
role order, overlay inputs and receiver clipping; no plane/mask may be replaced
with a bundled image in the installed path. Record pack ID, installed version,
content identity, four reference IDs, Foreground binding and sky disposition.

Allowed image differences are the proof-choice label, system clock/status
indicators, and temporal variation of an existing animated app effect when
its role, inputs and affected region are identified. Image equality is not
required. Any unexplained difference in plane placement, sky tint, occlusion,
receiver clipping or host facts fails review; do not classify it merely as
“bounded.” Unobserved Moon, stars and other optional roles remain labeled as
such, even when their source paths are reviewed.

For the existing responsive-host check, repeat the Sun reference/candidate
pair once in landscape on this device (2960 × 1440 screenshot), recording the
new Canvas bounds and center-crop transform. Require matching geometry within
that pair, aligned receiver clipping, unchanged selected reading, and usable
host controls. Restore portrait afterward. Rotation recreates `MainActivity`;
the debug proof-entry route below must activate the pinned LIVE row and select
each landscape proof world after recreation. Capture the reference/candidate
Sun portrait pair, this landscape pair, the FOG portrait pair, and rejection
before/after states from the final post-cache-only APK. Preserve the prior APK
digests and captures as historical evidence; add a separate
`.codex/test-artifacts/246-ox-run3-trusted-world-composition/debug-apk-post-cache-only.sha256`
record for the final installed build.

Revision 9 records the owner's 2026-12-28 choice to add a narrow debug-only
proof-entry mode to the existing exact-time, cache-only LIVE route. Add one
debug-only string extra, `debug_catalog_run3_world_proof`, accepting only
`internal_reference` or `installed_candidate`. Require it with
`ACTION_SELECT_CATALOG_INSTANT`, origin LIVE, the LIVE dataset, a saved
location ID, no replay ID, a selected instant, `forceRefresh=false`, the
existing cache-only LIVE marker, and the exact `asOf` plus stored-payload
digest. Reject unknown values and any proof-mode combination that misses or
changes one of those fields. Keep normal debug activation and exact-time
behavior unchanged when the extra is absent.

After cache-only activation and exact selected-instant validation succeed,
start `MainActivity` directly on the requested proof composition without
opening `DebugCatalogActivity` or requiring a Settings interaction. Keep the
requested mode pending in the debug route; publish it to a debug-only screen
state in `MainActivity` only after activation succeeds and the selected
instant is applied. Discard it on activation failure. A recreated Activity
starts without a published proof mode and reapplies it only after the same
route succeeds again. The screen applies the published mode once. The
reference uses the existing internal-reference registration. The candidate uses the existing
`worldPackCandidateEntry`, `WorldPackCandidateLoader` and
`WorldPackCompositionAdapter` flow after the installer restores the already
installed fixture. Candidate load or registration failure remains fail closed
and invalidates the requested candidate proof; it must not activate another
candidate, trigger a provider request, or produce a candidate success capture.
Do not persist the proof choice or change the saved LIVE row. The route reuses
the pinned exact-row cache read and selected instant, and keeps provider
source-load and storage-write counts at zero. Invalid routes complete
cold-start handling without provider fallback.

Focused debug lifecycle tests cover both accepted proof values and rejection
of unknown values or combinations that omit the exact-time cache-only LIVE
contract. Installed composition evidence verifies the reference selects the
existing registered reference directly and the candidate uses the installed
entry and existing owner lifecycle; source review verifies ordinary screen
entry remains unchanged without the extra. Installed landscape evidence
launches each proof value through the
exact-time cache-only route in portrait, then rotates to landscape to recreate
`MainActivity`. Require the retained intent to reload the pinned row and
reapply the requested proof world after recreation. For each world, record the
requested and loaded `asOf` and payload digest, exact selected instant, world
selection/candidate identity, `sourceLoadCalls` and `storageWriteAttempts`;
require the pinned Sun values and zero counter changes.
Capture both landscape states with the chooser dismissed, matching the same
Canvas/receiver criteria and recording the fresh bounds. Existing portrait,
FOG, rejection, storage identity and no-fallback acceptance remains in force.
No Settings scroll repair or production route change is part of this revision.

Revision 10 records the owner's 2026-12-28 selection to reconcile only
`docs/SCENE_PACK_MANIFEST_V3.md` and
`docs/SCENE_PACK_RENDERER_COMPATIBILITY.md` with completed OX-RUN.3 behavior.
In both files, label older statements that trusted composition or activation
was unimplemented or unavailable until RUN.3 as the pre-RUN.3 status. State
that the current proof is debug-only and applies to the installed OX-WORLD.3
fixture candidate and the internal reference through the exact RUN.3 routes
and inputs captured for this cycle. Link to the Gate 2 trusted-composition
record for installed evidence and implementation detail.

State the limits alongside that current status: this proof does not establish
general activation of arbitrary or third-party packs, production or release
activation, a general import or persistence flow, trusted origin, entitlement,
different-art acceptance, or a new resource or memory budget. Preserve the
v3 schema and policy-2 meanings, existing rejection rules, v2 contract, and
all unrelated contract content. Retain historical claims only when clearly
dated or labeled as the pre-RUN.3 state; remove no valid limitation merely
because a narrower debug proof now exists.

Gate 2 acceptance for these files is source-backed and narrow: both contracts
identify their old status as pre-RUN.3; both describe the current installed
debug proof consistently with the implementation and cycle evidence; both
state the limits above without implying release or general-pack support; and
neither changes schema, capability semantics, renderer policy, or v2 behavior.
Review both changed files together with the complete Gate 2 package and list
each documentation file changed in the cycle checkpoint.

### Documentation and verification proposal

Gate 2 targets are `docs/SCENE_PACK_TRUSTED_COMPOSITION.md`,
`docs/SCENE_PACK_MANIFEST_V3.md`,
`docs/SCENE_PACK_RENDERER_COMPATIBILITY.md`, behavior and UI artwork boards
under `.codex/concepts/OX-RUN.3-trusted-world-composition/`, and
`.codex/test-artifacts/246-ox-run3-trusted-world-composition/` containing the
capture pairs, role/mapping matrix, ownership trace, command results and README.
Boards use actual installed captures and editable source plus SVG/PNG renders.
List every changed documentation file for the complete package review. Update
roadmap outcomes and cycle records from implementation evidence only. The two
contract edits are limited to status reconciliation and the debug-only proof
boundary and limits above.

The following checks are proposed for Gate 1 authorization, including reruns
after relevant fixes:

```bash
./gradlew :app:testDebugUnitTest --tests 'com.oxygen.weather.timeline.ui.WorldPackCompositionTest' --tests 'com.oxygen.weather.timeline.data.catalog.CatalogActivationCoordinatorTest' --tests 'com.oxygen.weather.timeline.data.catalog.CatalogDatasetStorageTest' --tests 'com.oxygen.weather.timeline.data.catalog.CatalogDebugLifecycleTest'
./gradlew :app:assembleDebug
python scripts/dev.py workflow
git diff --check
adb devices -l
adb -s 8AKY0M32X install -r app/build/outputs/apk/debug/app-debug.apk
adb -s 8AKY0M32X shell am start -n com.oxygen.weather.timeline/.MainActivity -a com.oxygen.weather.timeline.DEBUG_ACTIVATE_CATALOG --ei debug_catalog_version 1 --es debug_catalog_location_id geonames:5308655 --es debug_catalog_origin LIVE --es debug_catalog_dataset_id forecast-28d --ez debug_catalog_force_refresh false --ez debug_catalog_cache_only_live true --es debug_catalog_cache_as_of 2026-12-28T04:39:46.316656Z --es debug_catalog_cache_payload_sha256 88fbe8388d3d76ae7911d08fdf4ed8e3fc44a077c15cf486feeb17edfad82c1e
adb -s 8AKY0M32X shell am start -n com.oxygen.weather.timeline/.MainActivity -a com.oxygen.weather.timeline.DEBUG_SELECT_CATALOG_INSTANT --ei debug_catalog_version 1 --es debug_catalog_location_id geonames:5308655 --es debug_catalog_origin LIVE --es debug_catalog_dataset_id forecast-28d --es debug_catalog_selected_instant 2026-12-18T14:35:00Z --ez debug_catalog_cache_only_live true --es debug_catalog_cache_as_of 2026-12-28T04:39:46.316656Z --es debug_catalog_cache_payload_sha256 88fbe8388d3d76ae7911d08fdf4ed8e3fc44a077c15cf486feeb17edfad82c1e
adb -s 8AKY0M32X shell am start -n com.oxygen.weather.timeline/.MainActivity -a com.oxygen.weather.timeline.DEBUG_SELECT_CATALOG_INSTANT --ei debug_catalog_version 1 --es debug_catalog_location_id geonames:5308655 --es debug_catalog_origin LIVE --es debug_catalog_dataset_id forecast-28d --es debug_catalog_selected_instant 2026-12-18T14:35:00Z --ez debug_catalog_cache_only_live true --es debug_catalog_cache_as_of 2026-12-28T04:39:46.316656Z --es debug_catalog_cache_payload_sha256 88fbe8388d3d76ae7911d08fdf4ed8e3fc44a077c15cf486feeb17edfad82c1e --es debug_catalog_run3_world_proof internal_reference
adb -s 8AKY0M32X shell am start -n com.oxygen.weather.timeline/.MainActivity -a com.oxygen.weather.timeline.DEBUG_SELECT_CATALOG_INSTANT --ei debug_catalog_version 1 --es debug_catalog_location_id geonames:5308655 --es debug_catalog_origin LIVE --es debug_catalog_dataset_id forecast-28d --es debug_catalog_selected_instant 2026-12-18T14:35:00Z --ez debug_catalog_cache_only_live true --es debug_catalog_cache_as_of 2026-12-28T04:39:46.316656Z --es debug_catalog_cache_payload_sha256 88fbe8388d3d76ae7911d08fdf4ed8e3fc44a077c15cf486feeb17edfad82c1e --es debug_catalog_run3_world_proof installed_candidate
python scripts/dev.py screenshot --serial 8AKY0M32X --state '<pair, view, orientation and selected reading from the capture table>' --output .codex/test-artifacts/246-ox-run3-trusted-world-composition/<capture>.png --metadata .codex/test-artifacts/246-ox-run3-trusted-world-composition/<capture>.json
```

The screenshot command is a template for `sun-reference-portrait`,
`sun-candidate-portrait`, `fog-reference-portrait`, `fog-candidate-portrait`,
`sun-reference-landscape`, `sun-candidate-landscape`, and the rejection
before/after captures. `--state` describes the requested state; the command
does not navigate or independently verify it. Save the actual expanded
commands and verify state from the paired metadata/hierarchy.

The focused suite covers role-order independence, palette PRESENT/ABSENT and
missing-frame rules, registration/closed-owner rejection, the ownership
sequence above, and debug activation state carrying saved place name and
display label. It also covers exact LIVE row lookup, payload digest checking,
the newer-row trap, cache-only LIVE storage access, zero provider calls/writes,
fail-closed identity errors, and exact-time cold-start restoration after
Activity recreation. Source review traces saved-location metadata forwarding,
identity extras through both debug routes, the cache-only request, debug RUN.3
proof-mode forwarding, no-fallback failure handling, Park,
v2, enriched WORLD.3, host readout,
timeline and input routes. Reuse cycle 245's fixed archive transfer/install
procedure after verifying its SHA-256. Bounded `adb shell am`, `run-as`, UI
navigation/hierarchy, display/orientation inspection and restoration, and
logcat commands may reach and document the specified states.

Documentation checks for this revision are source/diff inspection,
`git diff --check` and `python scripts/dev.py workflow`. After implementation,
DOT/SVG/PNG rendering and `DISPLAY=:0 feh` review belong to the Gate 2 package.

### Exclusions and execution limits

Excluded: RUN.4 production import/selection/persistence, RUN.5 release
acceptance, new public app-facing fields/capabilities or renderer policy, new
artwork or resource classes, generic renderer graphs, weather-source rules,
timeline or gesture changes, and memory-budget changes. The debug-only
cache-only marker does not change release behavior, saved-location persistence,
provider rules for normal LIVE activation, source facts, catalog provenance,
dataset/replay identity or payload. The route reads the retained LIVE record
without network or storage writes. Verification excludes broad Gradle suites,
release installation, performance sweeps and provider/network tests. A material
scope change returns to Gate 1. RUN.2's acquisition ledger does not establish
process or GPU memory use.

Execution reads this plan, the named contracts and WORLD.3 evidence,
`WorldPackCandidate.kt`, `WorldPackRuntimePolicy.kt`,
`RegisteredWorldComposition.kt`, `CatalogWorld3FixtureDeclaration.kt`, targeted
`AtmosphericScene.kt`/`CatalogTimeLabScreen.kt` sections, and the debug installer
hook. Read `ActivityVariantDelegate.kt`, the `MainActivity` creation/new-intent
and source-counter sections,
the `.MainActivity` manifest entry in `app/src/main/AndroidManifest.xml`, the coordinator alternate-startup/cache
load sections, the refresh policy predicate, the debug activation and exact-time
intent/route functions in `CatalogPickerDelegate.kt` and `DebugCatalogActivity.kt`,
and `CatalogActivationCoordinatorTest.kt`/`CatalogDatasetStorageTest.kt`/
`CatalogDebugLifecycleTest.kt`. The
revised workload estimate is 31k–45k tokens, including exact-row storage and
identity-route tests, cache-only recreation coverage and the existing label
handoff. The available context
window size is not exposed here, so a percentage of that window cannot be
established; use targeted source sections and preserve the 30% correction
reserve when execution begins. Recheck the estimate against the actual context
available when execution starts; splitting scope requires owner approval.
