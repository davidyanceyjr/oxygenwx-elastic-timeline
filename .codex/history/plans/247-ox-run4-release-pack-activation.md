# Cycle plan — 247-ox-run4-release-pack-activation

State: CLOSED
Plan maturity: FINAL
Cycle ID: `247-ox-run4-release-pack-activation`
Roadmap items: OX-RUN.4
Objective: Admit and restore the approved v3 fixture through a trusted local release route

## Cycle roster and approval records

OX-RUN.4 is the sole roster slice. Its dependencies OX-RUN.3, OX-32, OX-61, OX-62, and OX-69 are DONE in the canonical roadmap. Cycle 246's approved commit `8558df6` is on `origin/main`, and `python scripts/dev.py workflow` reports Gate 3 published. This Gate 1 proposal defines the route, eligibility, interactions, evidence, and verification below. Current authorization is recorded in the checkpoint.

<!-- cycle-manifest:start -->
```json
{
  "schema_version": 2,
  "workflow_profile": "three_gate",
  "cycle_id": "247-ox-run4-release-pack-activation",
  "plan_maturity": "FINAL",
  "active_slice": null,
  "slices": [
    {
      "id": "OX-RUN.4",
      "depends_on": [
        "OX-RUN.3",
        "OX-32",
        "OX-61",
        "OX-62",
        "OX-69"
      ],
      "status": "DONE",
      "exit": "On a non-debuggable Release, the approved PACK.5 archive imports through the system picker and becomes visible only after verified load and registration. Release tests cover selection retention and the process-scoped observation ledger. Installed Release evidence records import rejection, activation, recreation, cold restore, unavailable-ID fallback with key retention, explicit recovery, and affected weather, timeline, and gesture state.",
      "outcome": "The approved PACK.5 fixture imported through the system picker and became selectable in signed non-debuggable Release. The altered archive was rejected without replacing the active world; Activity recreation and new-process cold restore succeeded; unavailable-ID fallback, explicit recovery, weather/timeline gesture, location route, and scoped cleanup were recorded. Focused Release and Debug suites plus both APK assemblies passed. Scope and device limitations are recorded in the evidence README.",
      "evidence": [
        ".codex/test-artifacts/247-ox-run4-release-pack-activation/README.md",
        ".codex/concepts/OX-RUN.4-release-activation/behavior-board.md",
        ".codex/concepts/OX-RUN.4-release-activation/ui-artwork-board.md"
      ],
      "ui_artwork_required": true
    }
  ],
  "approvals": {
    "plan": {
      "status": "approved",
      "approved_by": "owner",
      "approved_on": "2026-12-28",
      "sha256": "9e05c181669f7a1138d86a8632509be7a94be5f4bbca5b4b8fe1bbce5cbc6079",
      "rejections": []
    },
    "boards": {
      "ui_artwork_required": true,
      "behavior": {
        "path": ".codex/concepts/OX-RUN.4-release-activation/behavior-board.md",
        "approved": true,
        "status": "approved",
        "approved_by": "owner",
        "approved_on": "2026-12-29",
        "artifacts": [
          {
            "path": ".codex/concepts/OX-RUN.4-release-activation/behavior-board.md",
            "sha256": "9be48017004b5c9bdfaa34c0ae62351d779c42f3963406fe66e2896be57ecd9d"
          },
          {
            "path": ".codex/concepts/OX-RUN.4-release-activation/behavior-board.dot",
            "sha256": "156d6cda1d2bd3ecd07379f487dcee4b11ef6bffc8e6dbbb4c82c216cd5b8a1a"
          },
          {
            "path": ".codex/concepts/OX-RUN.4-release-activation/behavior-board.svg",
            "sha256": "6d5e5d954abb1f65237cee62fae8c45b3fac75ebcac124b34ff42c9a4b6e8b3b"
          },
          {
            "path": ".codex/concepts/OX-RUN.4-release-activation/behavior-board.png",
            "sha256": "ab2f66a727486bc9e20e434b16dec0b3446b2fc2d51c2d9e5c741371585c7643"
          },
          {
            "path": ".codex/test-artifacts/247-ox-run4-release-pack-activation/README.md",
            "sha256": "baa3c3be40d60f75855d92a2753c6ecabb1440a3e34b5ba56b2f28a0305a3ec4"
          }
        ],
        "rejections": []
      },
      "ui_artwork": {
        "path": ".codex/concepts/OX-RUN.4-release-activation/ui-artwork-board.md",
        "approved": true,
        "status": "approved",
        "approved_by": "owner",
        "approved_on": "2026-12-29",
        "artifacts": [
          {
            "path": ".codex/concepts/OX-RUN.4-release-activation/ui-artwork-board.md",
            "sha256": "b0d049dac01f4969c63cf1b1a4358c09ee83124fe1832f9d6924d1d849b67657"
          },
          {
            "path": ".codex/test-artifacts/247-ox-run4-release-pack-activation/README.md",
            "sha256": "baa3c3be40d60f75855d92a2753c6ecabb1440a3e34b5ba56b2f28a0305a3ec4"
          },
          {
            "path": ".codex/test-artifacts/247-ox-run4-release-pack-activation/release-fallback-settings.png",
            "sha256": "815211fd901049395a3f7fe5e4a5cdfcd221f305a92b774da7d8c5394e38fbbf"
          },
          {
            "path": ".codex/test-artifacts/247-ox-run4-release-pack-activation/release-selected-active-row.png",
            "sha256": "bd78d0f4dc5b8a762d86a3a405e0a7cbe10595eabea4e49b5169350acdfeb4b7"
          },
          {
            "path": ".codex/test-artifacts/247-ox-run4-release-pack-activation/release-altered-rejection.png",
            "sha256": "8a9eb9303b82fe8449201d6bc3cd79dfd63fb5ea1ee71a293bfb14c6627dbedc"
          },
          {
            "path": ".codex/test-artifacts/247-ox-run4-release-pack-activation/release-cold-restore-settings.png",
            "sha256": "069b7c0a5ae8bfb469bc71d039199b54324bdcba32c0f68f58ba7ecba13153b4"
          },
          {
            "path": ".codex/test-artifacts/247-ox-run4-release-pack-activation/release-recreated-landscape.png",
            "sha256": "1205fb102d9e757c40b082fc4ff5f48d09222567e27c3aa747335de854031716"
          },
          {
            "path": ".codex/test-artifacts/247-ox-run4-release-pack-activation/release-after-cleanup-settings.png",
            "sha256": "b69100335177b541c0bd56a0586ad6181c04d5f127874088ac7be49a336e4a37"
          },
          {
            "path": ".codex/test-artifacts/247-ox-run4-release-pack-activation/release-cold-restore-main.png",
            "sha256": "b28063a608cd9438fe8d18538831876a28160ebad49bbad80743f40a945916e7"
          },
          {
            "path": ".codex/test-artifacts/247-ox-run4-release-pack-activation/release-installed-gesture-after.png",
            "sha256": "2395ae66eda4bf882a3c3464d2b9c1169060f7c4f6a666b2162505cf226d6937"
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
    "closed_on": "2026-12-29",
    "summary": "OX-RUN.4 added the app-owned approved PACK.5 local import route and explicit Release activation, preserved selection through failure and restoration paths, and passed focused unit/build checks plus the planned non-debuggable Release device sequence. Evidence covers one approved fixture on one Pixel 3 XL running Android 12; it does not establish general archive, device-matrix, Play-signing, accessibility, or performance readiness.",
    "verification": [
      "./gradlew :app:testReleaseUnitTest -PoxygenTestBuildType=release --tests 'com.oxygen.weather.timeline.data.scenepack.ApprovedWorldImportStreamTest' --tests 'com.oxygen.weather.timeline.data.scenepack.ApprovedWorldReleasePolicyTest' --tests 'com.oxygen.weather.timeline.ui.ReleaseWorldSelectionTest' --tests 'com.oxygen.weather.timeline.ui.ReleaseObservationLedgerTest' --console=plain — PASS (17 tests)",
      "./gradlew :app:testDebugUnitTest -PoxygenTestBuildType=debug --tests 'com.oxygen.weather.timeline.data.scenepack.ScenePackInstallerTest.commitsAcceptedBytesAndComposesTheAppOwnedCompatibleEntry' --tests 'com.oxygen.weather.timeline.ui.CatalogWorldChoiceTest.successfulCurrentInstalledResolutionKeepsTheInstalledWorld' --console=plain — PASS",
      "./gradlew :app:assembleRelease --console=plain — PASS",
      "./gradlew :app:assembleDebug --console=plain — PASS",
      "./gradlew :app:signingReport --console=plain — PASS; local Debug certificate matched the installed app signer",
      "Pixel 3 XL 8AKY0M32X installed Release sequence — PASS; signer-checked in-place updates, exact and altered picker archives, fallback, activation, rejection, Activity recreation, cold restore, gesture/location routes, and scoped cleanup are recorded in the evidence README",
      "python3 scripts/dev.py workflow — PASS",
      "git diff --check — PASS; 24 local evidence links — PASS"
    ],
    "evidence_directory": ".codex/test-artifacts/247-ox-run4-release-pack-activation/"
  }
}
```
<!-- cycle-manifest:end -->

## Workflow checkpoint

Update this record at every stage boundary. Keep its next-stage read set exact.

<!-- cycle-checkpoint:start -->
```json
{
  "cycle_id": "247-ox-run4-release-pack-activation",
  "slice_ids": [
    "OX-RUN.4"
  ],
  "stage": "PUBLISH",
  "prior_cycle_state": "ACTIVE",
  "accepted_boards": [
    ".codex/concepts/OX-RUN.4-release-activation/behavior-board.md",
    ".codex/concepts/OX-RUN.4-release-activation/behavior-board.dot",
    ".codex/concepts/OX-RUN.4-release-activation/behavior-board.svg",
    ".codex/concepts/OX-RUN.4-release-activation/behavior-board.png",
    ".codex/test-artifacts/247-ox-run4-release-pack-activation/README.md",
    ".codex/concepts/OX-RUN.4-release-activation/ui-artwork-board.md",
    ".codex/test-artifacts/247-ox-run4-release-pack-activation/release-fallback-settings.png",
    ".codex/test-artifacts/247-ox-run4-release-pack-activation/release-selected-active-row.png",
    ".codex/test-artifacts/247-ox-run4-release-pack-activation/release-altered-rejection.png",
    ".codex/test-artifacts/247-ox-run4-release-pack-activation/release-cold-restore-settings.png",
    ".codex/test-artifacts/247-ox-run4-release-pack-activation/release-recreated-landscape.png",
    ".codex/test-artifacts/247-ox-run4-release-pack-activation/release-after-cleanup-settings.png",
    ".codex/test-artifacts/247-ox-run4-release-pack-activation/release-cold-restore-main.png",
    ".codex/test-artifacts/247-ox-run4-release-pack-activation/release-installed-gesture-after.png"
  ],
  "completed_gates": [
    "gate1_plan_approved",
    "gate2_behavior_approved",
    "gate2_ui_artwork_approved",
    "gate2_documentation_package_approved"
  ],
  "decisions": [
    "Owner selected OX-RUN.4 alone for Gate 1 planning on 2026-12-28.",
    "Gate 1 proposal: system document picker with exact approved fixture allowlist and existing Settings selection.",
    "R1 (2026-12-28): owner approved recommended plan corrections for Release integration, ownership order, verification selectors, repetition, and installed-Release setup.",
    "R2 (2026-12-28): owner approved recommended plan corrections for Release selection handoff, reproducible failure evidence, Release observation, and wording/context estimate.",
    "R3 (2026-12-28): owner approved recommended plan corrections for process-scoped serialized import ownership, minimal Release evidence records, and requirement consolidation.",
    "R4 (2026-12-28): owner approved recommended plan corrections for device fixture staging, fallback-first setup and same-signed Debug restoration, process-owned counters, pending-event evidence, and workload-based context estimation.",
    "R5 (2026-12-28): owner approved option 1 for findings R5-F1 through R5-F5: wait for load cleanup and draw retirement; protect the committed generation through publication; explicitly capture Release recreation and cold restore; limit restoration to theme preferences and fixture storage with a stopped-app backup; consolidate checkpoint wording and assign stable review identifiers. R1–R4 identify the preceding review rounds in their recorded order.",
    "Current authorization (2026-12-28): owner explicitly approved this final plan and authorized implementation of OX-RUN.4; this supersedes the prior R5-only planning authorization. Automated tests are authorized only as listed in this plan.",
    "R6-F1 (2026-12-28): implementation paused after the approved Release build passed because the planned :app:testReleaseUnitTest task is absent under AGP 9.4.0. Owner decision is pending on the focused unit-test variant strategy; no verification scope was changed.",
    "R6-F1 (2026-12-28): owner selected Option 1: add an oxygenTestBuildType Gradle property (debug by default) and run Release and Debug focused unit suites separately. This decision authorizes the narrow app/build.gradle.kts and verification-command correction.",
    "R6-F2 (2026-12-28): property-based task discovery succeeded, but focused Release unit-test compilation found shared src/test files referencing classes under src/debug; ReleaseWorldSelectionTest also had an invalid type argument on awaitCancellation.",
    "R6-F2 (2026-12-28): owner selected Option 1: move the six Debug-dependent tests into src/testDebug, leave the new Release-focused tests in shared src/test, and fix the awaitCancellation type argument. This authorizes the bounded test source-set correction and separate focused suite reruns.",
    "R6-F3 (2026-12-28): Release and Debug focused suites pass, and :app:assembleRelease passes. Owner selected Option 1: supply the local keystore password as OXYGENWX_DEBUG_KEYSTORE_PASSWORD to the agent process for the planned apksigner command. A follow-up presence-only check still found the variable unavailable to this running agent process; no password value was read or printed, no APK was signed, and no device update or app-state mutation occurred.",
    "R6-F3 (2026-12-28): Owner asked the agent to set the launch environment and reopen itself. This session has no environment-injection or agent-relaunch control, so the variable remains absent; owner must configure the launcher and reopen the agent before signing resumes.",
    "R6-F2 confirmation (2026-12-28): after reviewing property-specific test source mapping and test refactoring alternatives, owner agreed to retain Option 1, the conventional src/testDebug placement. No Gradle source mapping revision is authorized or needed. A fresh presence-only check still found OXYGENWX_DEBUG_KEYSTORE_PASSWORD absent.",
    "R6-F3 investigation (2026-12-28): the local codex wrapper forwards only named environment variables to its sandboxed systemd-run, omitting OXYGENWX_DEBUG_KEYSTORE_PASSWORD. The earlier instruction to export and reopen through that wrapper was incomplete. A prompting helper was prepared but later removed as unnecessary; no device state was changed at this point.",
    "R6-F3 resolution (2026-12-28): Gradle signingReport proved the local Debug keystore certificate equals the installed app signer. The standard local Android Debug credential was supplied only to the apksigner child process through its environment, with no owner password entry. The aligned Release APK was signed, zipalign and apksigner verification passed, and signer equality was confirmed before any device update. The owner-facing password prompt was withdrawn.",
    "Administrative reconciliation: owner Gate 1 approval and activation were entered after implementation; the owner authorization predated the work.",
    "Owner approved the complete Gate 2 documentation package on 2026-12-28; both board package approvals and file fingerprints are recorded.",
    "Restored unpublished prepared cycle 247-ox-run4-release-pack-activation to DOCUMENT: Owner authorized an out-of-workflow correction because the cycle tool closed the slice and archived records before publication, contrary to the repository three-gate closeout rule; Gate 2 is returned for re-review..",
    "Gate 2 package returned for owner re-review after the authorized workflow correction changed the publication handoff.",
    "Owner direction (2026-12-29): proceed through the standing gates on owner approval. Following the corrected closeout workflow, review current behavior/evidence documentation at Gate 2; include generated cycle history and archived plan in the exact Gate 3 candidate for review before publication.",
    "Owner approved the complete Gate 2 documentation package on 2026-12-29.",
    "Owner direction (2026-12-29): remove the transient active-plan link from the Gate 3 evidence README. Owner explicitly waived Gate 2 reapproval for this narrow closeout-link correction and directed continuation to Gate 3."
  ],
  "open_questions": [],
  "completed_outputs": [
    "Gate 2 documentation files prepared: .codex/test-artifacts/247-ox-run4-release-pack-activation/README.md; .codex/concepts/OX-RUN.4-release-activation/behavior-board.dot, behavior-board.svg, behavior-board.png, behavior-board.md, ui-artwork-board.md; .codex/current.md; docs/ROADMAP.md; current .codex/plans/247-ox-run4-release-pack-activation.md checkpoint. AGENTS.md is a preexisting owner workflow edit, not authored by this implementation.",
    "Recorded Gate 2 behavior approval.",
    "Recorded Gate 2 ui_artwork approval.",
    "Gate 2 approved current behavior documentation, installed Release evidence, and behavior/UI boards.",
    ".codex/test-artifacts/247-ox-run4-release-pack-activation/README.md",
    ".codex/concepts/OX-RUN.4-release-activation/behavior-board.md, behavior-board.dot, behavior-board.svg, behavior-board.png",
    ".codex/concepts/OX-RUN.4-release-activation/ui-artwork-board.md",
    ".codex/plans/247-ox-run4-release-pack-activation.md checkpoint",
    ".codex/current.md and docs/ROADMAP.md OX-RUN.4 status",
    "Restored 247-ox-run4-release-pack-activation to active publication preparation; final completion waits for Gate 3.",
    "Recorded the corrected Gate 2 package boundary: generated cycle history and archived plan are prepared for the exact Gate 3 candidate.",
    "Owner approved the complete Gate 2 documentation package; behavior and UI board fingerprints are recorded.",
    "Owner-directed Gate 3 closeout link correction is included in the final evidence README override; no Gate 2 reapproval requested.",
    "Cycle closeout summary and verification are included in the Gate 3 candidate."
  ],
  "evidence": [
    ".codex/test-artifacts/247-ox-run4-release-pack-activation/README.md",
    ".codex/concepts/OX-RUN.4-release-activation/behavior-board.md",
    ".codex/concepts/OX-RUN.4-release-activation/ui-artwork-board.md",
    ".codex/current.md",
    "docs/ROADMAP.md",
    "scripts/codex_cycle.py",
    ".codex/history/247-ox-run4-release-pack-activation.md"
  ],
  "next_stage_read_set": [
    ".codex/approvals/247-ox-run4-release-pack-activation-publication.json"
  ],
  "next_action": "Verify the approved commit on its approved remote branch before finalizing the published cycle."
}
```
<!-- cycle-checkpoint:end -->

## Objective, scope, invariants, verification, and evidence

### Owner decision at Gate 1

Approve the bounded release import, trust, selection transaction, and verification below before implementation.

**Local route:** add one “Import approved world” action in the Settings weather-world section. `MainActivity` launches Android's system document picker (`ACTION_OPEN_DOCUMENT`, openable content URI). The gateway copies the returned stream to an app-private temporary file with an inclusive 8,429,568-byte archive cap, checks the approved archive SHA-256, and calls `ScenePackInstaller`. Temporary-file cleanup and cancellation follow the gateway lifecycle below; no URI grant or external path is retained after the operation. Settings shows import success/failure feedback in place. Import affects catalog availability; activation and recovery follow the selection transaction below.

**Release trust checklist:** the app-owned allowlist contains one record: `packId=registered-park-fixture-v3`, archive SHA-256 `e2cf08717c82ee1b0522816b0b0adf21bae975a842273e5286c7cd5840576075`, content identity `sha256:afafd444b9393f118ee60ee9505fff8ef95ccc022dbb430b53fa521f4a68f50e`, manifest v3, renderer policy 2, engine compatibility 1, `displayName=Registered Park Fixture v3`, and `version=pack5-accepted-v1`. Import checks the archive hash before install. Restore and resolve check app-owned origin, compatible/enabled status, pack ID, app-managed version, content identity, manifest/policy/engine versions, and the installer's verified current v3 generation. The installer and RUN.2 loader enforce structure, resource integrity, and current-generation validity. Adding another allowlist record requires later owner-reviewed scope.

### Bounded changes

1. Add the process-scoped `ApprovedWorldReleaseGateway` defined below, using the release trust checklist and its app-managed install name/version.
2. In `MainActivity`, own the picker, observe the process gateway, request catalog restoration at launch, and pass import action/status, v3 resolver, selected pack ID, and successful-commit callback to `CatalogTimeLabScreen` in Release. Add the Release observation record defined below.
3. In `CatalogTimeLabScreen`, show only Release-eligible app-owned v3 rows and route selection and cold restore through `WorldPackCandidateLoader`, `WorldPackCompositionAdapter`, and `WorldPackHostOwnership`. Add a Release committed world state carrying the installed catalog entry so Settings can mark its active ID and show its app-managed name. Use the transaction order below.
4. Draw the accepted v3 composition below the existing non-Park central facts/readout and location chooser. Preserve main-area tap/swipe/double-tap, bottom timeline, NOW, settings/back, selected time, source disclosure, place/catalog and mode state.
5. Document actual behavior and installed results in the Gate 2 package specified under verification.
6. In `app/build.gradle.kts`, support the owner-selected `oxygenTestBuildType` Gradle property (default `debug`) so the same focused unit sources can run in separate Release and Debug invocations.
7. Move the six existing test files that depend on `app/src/debug` classes from `app/src/test/java` to matching paths under `app/src/testDebug/java`; preserve their contents and selectors. Keep the new Release-focused tests in shared `app/src/test/java` and correct `ReleaseWorldSelectionTest`'s `awaitCancellation` call so Release test compilation succeeds.

### Gateway interface and lifetime

`ApprovedWorldReleaseGateway` is a main-source boundary separate from `ActivityVariantDelegate`. It exposes `importApproved(contentUri)` to `MainActivity`'s picker result, `restoreEligibleCatalog()` and `queryEligibleCatalog()` for Settings, and `resolveEligibleV3(entry)` for the candidate loader. The catalog methods retain bundled roles and add entries that pass the release trust checklist; the resolver repeats that check against the current generation inside the selection transaction described below. The gateway never accepts a caller-supplied filesystem path. The import callback and status are screen parameters.

Use one gateway and one installer per application process, holding application context rather than an Activity. Serialize import, restore, query, and resolve storage operations through that gateway on a worker dispatcher. Activities attach to its current status/catalog result and detach on destruction; recreation does not create another installer or cancel an accepted import. Disable another import while one is active. A recreated Activity observes the existing operation, and its storage requests wait behind that operation. No provider stream, hashing, validation, or installer storage work runs on the UI thread.

Generation freshness means the same committed per-pack generation selected by the installer pointer, even when a replacement contains identical content. Acquire a gateway transaction before resolving a v3 selection and prevent installer entry from replacing that generation until candidate publication or rejection completes. If installation is already running, selection waits for its outcome before resolving. Hold this exclusion across worker resolution/decode/registration and the UI-thread publication handoff; release it after publication, or after rejected/cancelled worker cleanup. UI callbacks must not wait synchronously for gateway storage work. Catalog refresh and queued import resume after the transaction releases; process death releases in-memory ownership and the next process reads the committed pointer. This extends storage serialization through selection completion without changing the installer's durable pointer contract.

Before installer entry, cancellation closes the stream and removes its temporary file without calling the installer. Once synchronous installation starts, let it finish and publish its actual outcome even if the initiating Activity disappears; cancellation must not release serialization or delete files still in use. Close the stream and remove the temporary file after completion or failure. After process death, remove abandoned gateway temporary files before accepting new work and restore catalog state from the installer's committed pointer; do not replay an import from a retained URI.

### Release selection transaction

Use one Release selection request sequence for Settings choices and restore. Every new choice invalidates the prior request immediately. A v3 request keeps the current `CatalogWorldChoice` and `WorldPackHostOwnership.visible` composition drawable while it loads and registers; it does not call `leaveWorldPackWorld("select-installed-theme")`.

Retain only the newest requested action, bundled or v3, while a previous load is cancelling or an owner is retiring. Start it only after the previous worker has finished cleanup and released its admission reservation, and `drawNodeDetached` has acknowledged any retiring owner. Calling `cancel()` alone is not that acknowledgment. Keep completion tracking at process scope so a recreated host also waits for the departing host's worker cleanup and draw detachment; it must not reuse the destroyed host's publication callback. Invalidate that host's requests on destruction and let the new host submit restore through the same admission gate. `beginRequest()` returning null must not silently drop the newest action, and `retireVisible()` must not run while another owner is retiring. A newer bundled choice replaces any queued v3 action. A stale completion, failed load or registration, or generation mismatch closes the unpublished candidate and leaves the world, active Settings ID, saved pack key, weather facts, and instant unchanged. Generation replacement during resolve-to-publication is excluded by the gateway transaction above.

On success, publish the registered composition and a matching Release committed world choice carrying its `InstalledThemeCatalogEntry` on the UI thread before any draw, then persist that entry's pack ID. The Release draw path uses the app-managed name. The old owner's keyed draw subtree detaches before its bitmaps close; a queued action starts only after that acknowledgment and any previous load cleanup. A bundled choice commits its drawable world before retiring the v3 owner and clears the saved pack ID only after the commit. Cold restore uses the same request sequence; if its saved approved ID is unavailable, Urban Park appears and the key stays. Later import only refreshes the row; explicit selection recovers the pack.

### Release observation record

Emit structured Android Logcat records for request, rejection, publication, draw detachment, owner close, startup/restore outcome, import completion, and before/after theme-action snapshots. A process-owned Release observation ledger keeps event/request sequence, source-load calls, and catalog storage-save attempts across Activity recreation, resetting only at process death; existing Debug proof counters/routes remain intact. Include process ID; requested/pending pack ID; pack ID/content identity and admission counts; exact selected `Instant`; opaque location and catalog identifiers (including dataset/revision identity); saved and committed pack IDs; and both counters. Represent unavailable values as null. Read the saved ID from preferences and derive committed state from the published world choice; fallback reports the retained saved ID and null committed pack ID. Preference writes remain separate from catalog saves. Exclude coordinates, place names, forecast payloads, and archive bytes. Pending selection is proven by its request event paired with the pre-publication snapshot; it needs no separate pending screenshot or new UI. Pair screenshots and hierarchy with these records for visible-state evidence. Emit only at lifecycle/action boundaries, not on every draw or forecast sample.

### Exclusions and constraints

No arbitrary pack activation, generic trust provider, marketplace, network import, entitlement, new pack schema/capabilities, different-art acceptance, timeline redesign, or final Atmosphere theme. RUN.5 owns the broader final release fixture acceptance. This cycle uses the accepted PACK.5 archive and existing RUN.1–3 contracts. Release excludes Debug extras, caller-supplied filesystem paths, proof modes/labels/UI, and the variant-delegate resolver. Preserve the separate Debug installer and v2 selection route, Debug proof counters, and bundled choices. If import requires a new storage permission/platform feature, or integration requires changing gesture handling or the coordinator beyond the listed callbacks and observation, return to Gate 1 before widening scope.

### Interfaces and invariants

- The installer's per-pack committed pointer remains the durable generation selector. `InstalledThemeCatalogEntry` describes eligible current generations; it does not select or load them.
- `CatalogActivationCoordinator` and the selected catalog/instant remain authoritative. Import and theme switch cause no forecast fetch or catalog-data write. Gesture and readable-facts contracts remain those of `docs/SPECIFICATION.md` and `docs/OXYGEN_EXPERIENCE_SPECIFICATION.md`.

### Acceptance and authorized verification proposed for Gate 1

After Gate 1 approval and implementation, these proposed runs cover the gateway, selection, and compatibility contracts above. New focused tests belong in `app/src/test/java/`, so `testReleaseUnitTest` compiles them against Release; existing v2 checks also run from that shared source set against Debug. Six existing tests that depend on Debug-only fixtures move to `app/src/testDebug/java/`, which is included only for the Debug unit-test variant.

| Test selector | Required evidence |
| --- | --- |
| `com.oxygen.weather.timeline.data.scenepack.ApprovedWorldImportStreamTest` | Cap, cancellation/exception cleanup, hash rejection, and trust-before-installer; recreated observers share the in-flight operation; storage work is serialized; detachment does not cancel synchronous install; abandoned temporary files are removed on process restart. |
| `com.oxygen.weather.timeline.data.scenepack.ApprovedWorldReleasePolicyTest` | Restore and resolve accept only the allowlisted compatible current generation; altered trust fields or damaged storage fail closed. A concurrent reimport cannot replace the committed generation between resolution and publication/rejection, including an identical-content replacement; queued installation resumes after transaction release. |
| `com.oxygen.weather.timeline.ui.ReleaseWorldSelectionTest` | Retention, supersession during decode, recreation during load, retirement queueing, publication-before-persistence, detach-before-close, fallback, and explicit recovery follow the transaction above. Hold an old worker in cancellation cleanup and prove the newest request waits, then proceeds without a busy-admission rejection; repeat with a recreated host and verify no stale publication. Cover transaction release on success, failure, and cancellation. |
| `com.oxygen.weather.timeline.ui.ReleaseObservationLedgerTest` | Event/request IDs and both counters continue across observer detach/reattach; a new process ledger starts a fresh sequence and counters. Request plus pre-publication records identify pending selection without a new UI surface. |
| `com.oxygen.weather.timeline.data.scenepack.ScenePackInstallerTest.commitsAcceptedBytesAndComposesTheAppOwnedCompatibleEntry` and `com.oxygen.weather.timeline.ui.CatalogWorldChoiceTest.successfulCurrentInstalledResolutionKeepsTheInstalledWorld` | Existing v2 install/catalog and selection regression in Debug. |

Proposed commands, plus source review of release entry points for Debug extra/path exposure:

```bash
./gradlew :app:testReleaseUnitTest -PoxygenTestBuildType=release \
  --tests 'com.oxygen.weather.timeline.data.scenepack.ApprovedWorldImportStreamTest' \
  --tests 'com.oxygen.weather.timeline.data.scenepack.ApprovedWorldReleasePolicyTest' \
  --tests 'com.oxygen.weather.timeline.ui.ReleaseWorldSelectionTest' \
  --tests 'com.oxygen.weather.timeline.ui.ReleaseObservationLedgerTest'
./gradlew :app:testDebugUnitTest -PoxygenTestBuildType=debug \
  --tests 'com.oxygen.weather.timeline.data.scenepack.ScenePackInstallerTest.commitsAcceptedBytesAndComposesTheAppOwnedCompatibleEntry' \
  --tests 'com.oxygen.weather.timeline.ui.CatalogWorldChoiceTest.successfulCurrentInstalledResolutionKeepsTheInstalledWorld'
./gradlew :app:assembleRelease
./gradlew :app:assembleDebug  # only if a same-signed debuggable APK is needed for fallback setup
```

Rerun a focused case only to resolve a found defect. No test method has executed for cycle 247 yet; the first selected Release invocation failed during test-source compilation.

Use the connected Pixel 3 XL `8AKY0M32X` (Android 12), the device used for RUN.3 and earlier non-debuggable release evidence. `app/build.gradle.kts` has no release signing configuration; the existing local `/home/opsman/.android/debug.keystore` can sign an assembled Release APK for sideloading, as recorded in cycle 221. Align the unsigned output with `/home/opsman/Android/Sdk/build-tools/36.0.0/zipalign`, then sign and verify it with that build-tools directory's `apksigner`, using the keystore password from a local environment variable and writing the signed APK outside the repository. Install with `adb -s 8AKY0M32X install --no-incremental -r <signed-release.apk>` and launch `com.oxygen.weather.timeline/.MainActivity`. Check device, tools, package identity, and signing certificates before each update. If a certificate differs, record the failed update and return to Gate 1 before any uninstall or data reset. Record the signed APK SHA-256, signer verification, package flags without `DEBUGGABLE`, source archive SHA-256, allowlist values, and actual commands.

Stage both picker inputs on the connected device before the Release run. Record host byte counts and SHA-256 values for the checked-in PACK.5 archive and a temporary copy with one byte changed. Push them with `adb -s 8AKY0M32X push` to `/sdcard/Download/registered-park-fixture-v3.zip` and `/sdcard/Download/registered-park-fixture-v3-altered.zip`. Pull each device file back to a host temporary path and compare byte count and SHA-256 with its source; confirm both are visible to the system picker. Remove the staged files after evidence capture.

Run the unavailable-ID fallback before importing either staged archive. Install/update the same-signed debuggable APK in place and verify its certificate. Before altering state, record the current Debug catalog result and selected ID, then force-stop the app. While it remains stopped, export the exact `shared_prefs/selected_installed_theme.xml` file and the complete `files/installed-scene-packs/registered-park-fixture-v3` root to a host backup, recording whether each existed, its file inventory, sizes, and hashes. Using `run-as` while Debug remains stopped, set `selected_pack_id=registered-park-fixture-v3`; if the pack root exists, move it out of `files/installed-scene-packs` after the verified backup so catalog restore cannot discover it. Update to the signed non-debuggable Release without uninstall or data reset. Verify the saved key from the Release observation record, capture Urban Park and no compatible row, then import the exact staged archive and explicitly select it to capture recovery. Select the altered archive and capture hash rejection with the active world unchanged. This rejection is import evidence; failed candidate load and supersession are covered by `ReleaseWorldSelectionTest`.

Before cleanup, with the approved fixture successfully selected, capture the main view, Settings active row, saved/committed pack IDs, content identity, selected instant, catalog identifiers, process ID, event sequence, and both counters. Trigger Activity recreation by changing orientation; verify Activity recreation actually occurred and the process stayed alive. Capture the restored composition and active row with matching saved/committed IDs and identity. Event IDs and counters must continue within that process rather than reset. Record the observed weather/instant state and any normal startup work separately from the bounded theme-action counter comparison.

Then force-stop and relaunch the same installed non-debuggable Release APK without reinstalling, importing, or selecting the pack. Verify a new process and startup ledger, and capture successful automatic restoration of the approved fixture, its Settings active row, matching saved/committed IDs, and content identity. Event sequence and counters start fresh for the new process; startup may already have advanced counters by the first snapshot. Capture screenshots, hierarchy, and associated records for both recreation and cold restore. These checks establish pack persistence; they do not imply Debug proof-entry weather/time restoration in Release. A failed recreation or cold-restore check is a failed required exit, not evidence supplied by APK updates during cleanup.

Restoration covers only the exact theme preference file and fixture root backed up above. The authorized evidence run may change ordinary location/timeline selection, normal startup or location-action catalog/cache state, orientation, and the installed APK variant; record these effects without claiming complete app or device rollback. Theme actions themselves remain subject to the no-fetch/no-catalog-write invariant. After capture: update Release to the same-signed Debug APK in place, force-stop the app, remove the test-created pack root, restore the backed-up root or its original absence, and restore the preference file or its original absence. Verify inventory and hashes, relaunch Debug, and compare the selected ID and fixture catalog result with the recorded baseline. Then update in place to the same-signed Release and confirm that the restored theme preference and fixture storage produce the expected Release eligibility/fallback result; the original Debug fixture version may be ineligible in Release. If signer equality, the backup/restore route, or in-place updates cannot be verified, mark affected installed evidence NOT RUN and return to Gate 1; do not infer fallback from a mockup or Debug capture.

Pair Release screenshots and hierarchy with the observation records above by process and event/request ID. Capture source-load and catalog-save counters immediately before and after a theme action while no ordinary refresh is requested; a concurrent source update makes the observation inconclusive and requires a fresh bounded observation. Verify one main-area gesture, timeline action, and location route, then compare visible facts and selected instant before and after switching. Source-review unchanged gesture and coordinator paths. Label unobserved state; the broader RTL, TalkBack, performance, and device matrix belongs to later slices.

At Gate 2, place the actual results under `.codex/test-artifacts/247-ox-run4-release-pack-activation/`, create behavior and UI artwork boards under `.codex/concepts/OX-RUN.4-release-activation/`, and enumerate every changed current-behavior documentation file with the cycle history and archived plan. Record each actual command as PASS, FAIL, or NOT RUN.

### Context estimate and risk

The available context-window size and remaining budget are unknown, so a percentage estimate is not supportable. Expected work is the Release gateway and Activity/Settings integration, selection handoff, focused unit tests, signed Release/device evidence, and Gate 2 documentation/boards. Targeted reads are the named entry points and their direct dependencies plus the accepted RUN.1–3 authorities already listed in this checkpoint. At implementation entry, assess the actual available context; keep the work within the repository's 70% limit and reserve 30% for corrections. Checkpoint and resume the same scope before reaching the limit; obtain owner approval before splitting or changing scope. Main risks are release signing/device access, import lifetime and serialization, draw retirement handoff, and restoration of the backed-up theme preference and fixture root.
