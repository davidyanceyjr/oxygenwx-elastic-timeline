# Cycle plan — 229-ox-atm5-depth-aware-precipitation

State: CLOSED
Plan maturity: FINAL
Cycle ID: `229-ox-atm5-depth-aware-precipitation`
Roadmap items: OX-ATM.5
Objective: Implement the owner-approved OX-ATM.5 Park depth-aware rain and snow composition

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
  "cycle_id": "229-ox-atm5-depth-aware-precipitation",
  "plan_maturity": "FINAL",
  "active_slice": null,
  "slices": [
    {
      "id": "OX-ATM.5",
      "depends_on": [
        "OX-ATM.4"
      ],
      "status": "BLOCKED",
      "exit": "Only the shared supported RAIN and SNOW decisions activate their corresponding Park fields; dry, unknown, unsupported, mixed, and STORM outcomes gain no inferred rain/snow field. Each type has one bounded FAR and one NEAR field using the approved 400 rain / 240 snow marks per field, deterministic selected-instant pose and reduced-motion behavior, a shared visible cloud-base source or approved type-specific cloudless fallback band, and unique pass coordinates at FAR 50 and NEAR 250 against the accepted tie-free scene order. The full-scene precipitation wash is removed, each field has one Park draw owner, non-Park routes and shared weather inference remain unchanged, and installed evidence documents supported rain/snow plus dry/unknown where observable.",
      "outcome": "Implementation and owner-approved focused test passed; Gate 2 boards were approved with the evidence limits recorded. The slice exit remains blocked because the final-source rain capture and installed snow and dry/unknown evidence are incomplete, so no completed visual acceptance is claimed.",
      "evidence": [
        ".codex/test-artifacts/229-ox-atm5-depth-aware-precipitation/README.md",
        "app/src/test/java/com/oxygen/weather/timeline/presentation/scene/UrbanParkPrecipitationPolicyTest.kt"
      ],
      "ui_artwork_required": true
    }
  ],
  "approvals": {
    "plan": {
      "status": "approved",
      "approved_by": "owner",
      "approved_on": "2026-12-23",
      "sha256": "b3b9a5b2a2208e6bbcbf489fef58d403c800a91fee7954f8b3fb949369a47938",
      "rejections": []
    },
    "boards": {
      "ui_artwork_required": true,
      "behavior": {
        "path": ".codex/test-artifacts/229-ox-atm5-depth-aware-precipitation/behavior-board.md",
        "approved": true,
        "status": "approved",
        "approved_by": "owner",
        "approved_on": "2026-12-23",
        "artifacts": [
          {
            "path": ".codex/test-artifacts/229-ox-atm5-depth-aware-precipitation/behavior-board.md",
            "sha256": "309455116284a0e0dc894213717939d94714567fdc4d8aabfdf5b1a5e56ec977"
          },
          {
            "path": ".codex/test-artifacts/229-ox-atm5-depth-aware-precipitation/behavior-board.svg",
            "sha256": "b519e8ccab8dfb4a8b34824045f32d50806cfaddca505ada5c481319c6a7a579"
          },
          {
            "path": ".codex/test-artifacts/229-ox-atm5-depth-aware-precipitation/behavior-board.png",
            "sha256": "df55889422a9014bb9c6312bf5336a8c7eafc443ebab9a1778ca52ebc1e221d3"
          }
        ],
        "rejections": []
      },
      "ui_artwork": {
        "path": ".codex/test-artifacts/229-ox-atm5-depth-aware-precipitation/ui-artwork-board.md",
        "approved": true,
        "status": "approved",
        "approved_by": "owner",
        "approved_on": "2026-12-23",
        "artifacts": [
          {
            "path": ".codex/test-artifacts/229-ox-atm5-depth-aware-precipitation/ui-artwork-board.md",
            "sha256": "10c495332c8a11da724ac2e4a0123fb9cfbaf1d80c50ff8bba5e9a36739542b1"
          },
          {
            "path": ".codex/test-artifacts/229-ox-atm5-depth-aware-precipitation/ui-artwork-board.svg",
            "sha256": "2058aabd1fb49851843635ef2b49c4755e59d383b71f5cda23abfe39cef21a04"
          },
          {
            "path": ".codex/test-artifacts/229-ox-atm5-depth-aware-precipitation/ui-artwork-board.png",
            "sha256": "5ebaa5ff19523faeea459993e73361aa02923f38ee1f159ec734c2154b329d63"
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
    "closed_on": "2026-12-23",
    "summary": "OX-ATM.5 implementation and focused policy verification are recorded, and Gate 2 behavior/UI boards are owner-approved. The slice remains blocked on final installed visual evidence; publication preparation preserves this limitation.",
    "verification": [
      "PASS: approved focused JVM test UrbanParkPrecipitationPolicyTest (3 tests); no broader automated tests run.",
      "PASS: debug build and Pixel 3 XL install completed after the focused-test seam was added.",
      "PASS: git diff --check.",
      "PASS: python -B scripts/dev.py workflow."
    ],
    "evidence_directory": ".codex/test-artifacts/229-ox-atm5-depth-aware-precipitation/"
  }
}
```
<!-- cycle-manifest:end -->

## Workflow checkpoint

Update this record at every stage boundary. Keep its next-stage read set exact.

<!-- cycle-checkpoint:start -->
```json
{
  "cycle_id": "229-ox-atm5-depth-aware-precipitation",
  "slice_ids": [
    "OX-ATM.5"
  ],
  "stage": "PUBLISH",
  "prior_cycle_state": "ACTIVE",
  "accepted_boards": [
    ".codex/test-artifacts/229-ox-atm5-depth-aware-precipitation/behavior-board.md",
    ".codex/test-artifacts/229-ox-atm5-depth-aware-precipitation/behavior-board.svg",
    ".codex/test-artifacts/229-ox-atm5-depth-aware-precipitation/behavior-board.png",
    ".codex/test-artifacts/229-ox-atm5-depth-aware-precipitation/ui-artwork-board.md",
    ".codex/test-artifacts/229-ox-atm5-depth-aware-precipitation/ui-artwork-board.svg",
    ".codex/test-artifacts/229-ox-atm5-depth-aware-precipitation/ui-artwork-board.png"
  ],
  "completed_gates": [
    "gate1_plan_reviewed",
    "gate1_plan_approved",
    "gate2_behavior_approved",
    "gate2_ui_artwork_approved"
  ],
  "decisions": [
    "Owner approved the Gate 2 behavior and UI-artwork boards on 2026-12-23 with installed visual evidence limits documented.",
    "Gate 3 preparation proceeds with OX-ATM.5 blocked because final rain, snow, and dry/unknown installed visual acceptance is incomplete."
  ],
  "open_questions": [],
  "completed_outputs": [
    "Final precipitation policy source, including the focused-test seam, rebuilt and installed on Pixel 3 XL. Prior rain capture is explicitly marked pre-final; snow and dry/unknown remain unverified.",
    "PASS: Owner-approved focused precipitation policy test added and executed (3 tests).",
    ".codex/test-artifacts/229-ox-atm5-depth-aware-precipitation/behavior-board.md",
    ".codex/test-artifacts/229-ox-atm5-depth-aware-precipitation/behavior-board.svg",
    ".codex/test-artifacts/229-ox-atm5-depth-aware-precipitation/behavior-board.png",
    ".codex/test-artifacts/229-ox-atm5-depth-aware-precipitation/ui-artwork-board.md",
    ".codex/test-artifacts/229-ox-atm5-depth-aware-precipitation/ui-artwork-board.svg",
    ".codex/test-artifacts/229-ox-atm5-depth-aware-precipitation/ui-artwork-board.png",
    ".codex/test-artifacts/229-ox-atm5-depth-aware-precipitation/README.md",
    "Recorded Gate 2 behavior approval.",
    "Recorded Gate 2 ui_artwork approval.",
    "Gate 2 approved boards and qualified installed evidence note are recorded for publication review.",
    "Closed slice OX-ATM.5 as BLOCKED.",
    "Cycle closeout summary and verification archived."
  ],
  "evidence": [
    ".codex/test-artifacts/229-ox-atm5-depth-aware-precipitation/README.md",
    "app/src/test/java/com/oxygen/weather/timeline/presentation/scene/UrbanParkPrecipitationPolicyTest.kt",
    ".codex/history/229-ox-atm5-depth-aware-precipitation.md"
  ],
  "next_stage_read_set": [
    ".codex/current.md",
    ".codex/plans/229-ox-atm5-depth-aware-precipitation.md",
    "docs/ROADMAP.md"
  ],
  "next_action": "Record the verified closeout and publication outcome."
}
```
<!-- cycle-checkpoint:end -->

## Objective, scope, invariants, verification, and evidence

### Approved source plan

The bounded implementation plan is [.codex/plans/OX-ATM.5-depth-aware-rain-snow.md](.codex/plans/OX-ATM.5-depth-aware-rain-snow.md), approved by the owner on 2026-12-23. Its detailed approved scope, decisions, acceptance criteria, exclusions, and verification approach govern this cycle. This record binds that plan to cycle `229-ox-atm5-depth-aware-precipitation`.

### Implementation boundary

- Change the Park precipitation composition and only the minimal depth/pass/renderer support required by the approved source plan.
- Keep one shared semantic precipitation decision, exact selected instant authority, and all non-Park invocations unchanged.
- Use unique ascending pass coordinates: Background 0; established sky/celestial/cloud passes 10–42; FAR precipitation 50; Middleground 100; Foreground 200; contact shadows and emitter passes 210–222; NEAR precipitation 250; data UI 300+. Preserve the established order within ranges, with no ties.
- Draw 400 rain marks or 240 snowflakes per field, with one FAR and one NEAR field per supported type. FAR scale is 0.68× and opacity 0.50× near. Rain and snow retain their approved art, deterministic timing, motion, reduced-motion, source-band, quiet-zone, and selected-time behavior in the source plan.
- Remove the full-scene vertical dark wash only from the Park precipitation route. Do not change shared inference, unsupported or storm semantics, other worlds, lighting/shadow behavior, forecasts, or timeline behavior.

### Exclusions

No lightning, hail, freezing-rain simulation, puddles, wet-surface reflection, accumulation, collision/physics systems, new weather modes, provider changes, other-world changes, whole-scene depth buffer, generalized particle engine, or changes to OX-LS attenuation/shadows. Automated tests are not authorized. Do not run them.

### Verification and evidence

- Source-inspect semantic inputs and unchanged NONE/STORM/unsupported/mixed handling, fixed count/treatment independent of precipitation amount/rate, unique pass ordering and ownership, wash removal, cloud-base/fallback source, quiet zones, deterministic/reduced-motion mechanics, bounded work, and unchanged non-Park consumers.
- Build and install the app on the established review device after activation. Capture supported rain and snow and dry/unknown or an owner-approved labeled fallback with selected instant and actual semantic inputs. Annotate FAR/NEAR roles outside product UI. If installed data cannot supply a condition, qualify the limitation and retain source evidence for its unchanged route.
- PASS — `./gradlew :app:testDebugUnitTest --tests com.oxygen.weather.timeline.presentation.scene.UrbanParkPrecipitationPolicyTest` (3 focused tests). Do not run a whole-app test campaign. No performance benchmark is required; draw allocation behavior remains source-inspected.
- Gate 2 documentation must use actual installed evidence in the required editable/rendered boards. Mockups and inferred imagery are not installed evidence.
- Evidence target: `.codex/test-artifacts/229-ox-atm5-depth-aware-precipitation/README.md` and raw installed captures/metadata. Gate 2 and publication remain pending owner decisions after implementation and documentation.

### Gate 1 decision

The owner explicitly approved the detailed source plan and instructed implementation to begin on 2026-12-23. Gate 1 approval applies to this fingerprinted cycle plan and the linked detailed plan. This approval does not approve Gate 2 documentation or Gate 3 publication.

## Post-publication reconciliation (2026-12-23)

This note was added after the cycle checkpoint to reconcile the final repository status. Cycle 229 was published as `f1d438949c61e56658dcc992e0e2ba5985026e40` on `origin/main`. OX-ATM.5's installed-evidence blocker was resolved in cycle 230, published as `0c522297fa0419ee6d80239bb47ae72d85c56dd5`. The checkpoint and approval snapshot above remain the historical record of cycle 229's state when it closed.
