# Cycle plan — 231-oxatm5a-cloud-prerequisite

State: CLOSED
Plan maturity: FINAL
Cycle ID: `231-oxatm5a-cloud-prerequisite`
Roadmap items: OX-ATM.5a
Objective: Make visible cloud artwork a shared visual prerequisite for supported rain and snow across every scene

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
  "cycle_id": "231-oxatm5a-cloud-prerequisite",
  "plan_maturity": "FINAL",
  "active_slice": null,
  "slices": [
    {
      "id": "OX-ATM.5a",
      "depends_on": [
        "OX-ATM.5"
      ],
      "status": "DONE",
      "exit": "Rain and snow with absent/zero cloud cover visibly show cloud formations in every supported world/scene; supplied positive cloud cover keeps its existing scene-specific rendering; dry/unknown/storm behavior and reported cloud facts are unchanged. The focused shared-decision policy test passes, and installed review records actual rain/snow states and any unavailable cases.",
      "outcome": "Implemented cross-scene visible cloud artwork for supported active rain and snow when cloud cover is absent or zero; preserved supplied cloud-cover facts and non-target semantics. Focused policy test passed; release was installed and reviewed with rain states in every available scene and a dry cloudy control. No snow event was available during the reviewed installed interval.",
      "evidence": [
        ".codex/test-artifacts/231-oxatm5a-cloud-prerequisite/README.md",
        ".codex/test-artifacts/231-oxatm5a-cloud-prerequisite/behavior-board.md",
        ".codex/test-artifacts/231-oxatm5a-cloud-prerequisite/ui-artwork-board.md"
      ],
      "ui_artwork_required": true
    }
  ],
  "approvals": {
    "plan": {
      "status": "approved",
      "approved_by": "Owner",
      "approved_on": "2026-12-23",
      "sha256": "4228200203bc78f8a83427cbaad02ed6e8fce3362fe28c48cf6a2e311ec186c1",
      "rejections": []
    },
    "boards": {
      "ui_artwork_required": true,
      "behavior": {
        "path": ".codex/test-artifacts/231-oxatm5a-cloud-prerequisite/behavior-board.md",
        "approved": true,
        "status": "approved",
        "approved_by": "Owner",
        "approved_on": "2026-12-23",
        "artifacts": [
          {
            "path": ".codex/test-artifacts/231-oxatm5a-cloud-prerequisite/behavior-board.md",
            "sha256": "7063a8d941e24f691a17ac2246b8923cfa9188de364abdbe7cd9eefd1373d0cb"
          }
        ],
        "rejections": []
      },
      "ui_artwork": {
        "path": ".codex/test-artifacts/231-oxatm5a-cloud-prerequisite/ui-artwork-board.md",
        "approved": true,
        "status": "approved",
        "approved_by": "Owner",
        "approved_on": "2026-12-23",
        "artifacts": [
          {
            "path": ".codex/test-artifacts/231-oxatm5a-cloud-prerequisite/ui-artwork-board.md",
            "sha256": "cc3365fecb08b327aadb14f9473adaa0865b388bd3eeb2f8652dab7f577764b4"
          }
        ],
        "rejections": []
      }
    },
    "publication": {
      "status": "published",
      "commit": "e307b0685780b2e83852f9c2ff23fdf0282df43b",
      "remote": "origin",
      "branch": "main",
      "push_result": "Pushed e307b0685780b2e83852f9c2ff23fdf0282df43b to origin/main; git ls-remote confirmed origin/main points to the same commit."
    }
  },
  "closeout": {
    "closed_on": "2026-12-23",
    "summary": "Added shared rain/snow cloud visibility and bounded scene-authored fallbacks across supported scenes. Installed rain review confirmed visible clouds in Urban Park, First City, Living Urban Park, and Minimal Open Landscape; the dry cloudy control remained available. No snow event occurred in the reviewed release interval, so installed snow appearance remains unobserved.",
    "verification": [
      "./gradlew :app:testDebugUnitTest --tests com.oxygen.weather.timeline.presentation.scene.SharedSceneWeatherDecisionTest: PASS; python3 scripts/dev.py build --variant release: PASS; locally signed release installed and launched on Pixel 3 XL serial 8AKY0M32X; final installed capture package recorded."
    ],
    "evidence_directory": ".codex/test-artifacts/231-oxatm5a-cloud-prerequisite/"
  }
}
```
<!-- cycle-manifest:end -->

## Workflow checkpoint

Update this record at every stage boundary. Keep its next-stage read set exact.

<!-- cycle-checkpoint:start -->
```json
{
  "cycle_id": "231-oxatm5a-cloud-prerequisite",
  "slice_ids": [
    "OX-ATM.5a"
  ],
  "stage": "CLOSED",
  "prior_cycle_state": "ACTIVE",
  "accepted_boards": [
    ".codex/test-artifacts/231-oxatm5a-cloud-prerequisite/behavior-board.md",
    ".codex/test-artifacts/231-oxatm5a-cloud-prerequisite/ui-artwork-board.md"
  ],
  "completed_gates": [
    "gate1_plan_approved",
    "gate2_documentation_package_prepared",
    "gate2_behavior_approved",
    "gate2_ui_artwork_approved",
    "gate2_documentation_approved",
    "gate3_publication_approved",
    "gate3_publication_verified"
  ],
  "decisions": [
    "Owner approved complete Gate 2 documentation package on 2026-12-23."
  ],
  "open_questions": [],
  "completed_outputs": [
    "Recorded approved cross-scene visual objective, exclusions and verification target.",
    "OX-ATM.5 is DONE; its approved scene decision, cloud artwork consumers and selected-time invariants were inspected. No unresolved dependency or scope conflict.",
    "Final bounded plan records shared rain/snow cloud visibility across all scenes, visual-only missing/zero-cover fallback, unchanged data and non-target behavior, one focused test, and installed cross-world review.",
    "Recorded Gate 1 plan approval.",
    "Activated OX-ATM.5a after Gate 1.",
    "Implemented shared active rain/snow cloud visibility and scene-specific render fallbacks; authorized focused test passed; final release installed and six final captures recorded; behavior and UI-artwork boards rendered.",
    "Recorded Gate 2 behavior approval.",
    "Recorded Gate 2 ui_artwork approval.",
    "Recorded Gate 2 approvals for behavior and UI-artwork boards.",
    "Closed slice OX-ATM.5a as DONE.",
    "Cycle closeout summary and verification archived.",
    "Gate 3 approval and publication recorded for e307b0685780b2e83852f9c2ff23fdf0282df43b on origin/main."
  ],
  "evidence": [
    "./gradlew :app:testDebugUnitTest --tests com.oxygen.weather.timeline.presentation.scene.SharedSceneWeatherDecisionTest: PASS",
    "python3 scripts/dev.py build --variant release: PASS; locally signed, installed, MainActivity launched; package is non-debuggable.",
    "Final release rain captures: Urban Park at 6:39 and 7:53 AM; First City, Living Urban Park, and Minimal Open Landscape at 7:53 AM; dry cloudy control at 12:28 PM. No snow event observed in reviewed installed interval.",
    ".codex/test-artifacts/231-oxatm5a-cloud-prerequisite/behavior-board.md",
    ".codex/test-artifacts/231-oxatm5a-cloud-prerequisite/ui-artwork-board.md",
    ".codex/test-artifacts/231-oxatm5a-cloud-prerequisite/README.md",
    ".codex/history/231-oxatm5a-cloud-prerequisite.md"
  ],
  "next_stage_read_set": [],
  "next_action": "Cycle 231 is closed; the next eligible slice may be planned in a separate cycle."
}
```
<!-- cycle-checkpoint:end -->

## Objective

Make visible cloud artwork a shared visual prerequisite for supported rain and snow across every scene.

## Scope and approved decisions

- **Owner-approved Gate 1 plan (2026-12-23):** In every world/scene, supported active semantic `RAIN` and `SNOW` states render visible clouds even when supplied cloud-cover input is missing or zero. Keep the fallback bounded and deterministic, using existing scene-authored cloud art.
- Keep the visible rain/snow artwork connected to visible clouds wherever that scene already supports cloud-base placement. Keep OX-ATM.5's Urban Park FAR/NEAR depth fields, order, count and mechanics unchanged.
- Treat the fallback as a visual convention only. Preserve the actual supplied cloud-cover value/evidence, weather condition, precipitation facts, and exact selected-time authority. Do not create a cloud-cover percentage or change precipitation inference.
- When supported cloud cover is positive, preserve its existing scene-specific rendering.

## Exclusions

- No changes to storm, unsupported, mixed, dry, or probability-only semantic behavior.
- No provider or catalog schema changes, other weather meaning, timeline selection, Park depth mechanics, new cloud assets, or broad scene redesign.
- No automated checks beyond the single focused test listed below.

## Acceptance criteria

1. `SceneWeatherDecision` reports visible cloud artwork for active `RAIN` and `SNOW`, including missing and zero cloud-cover input, without modifying the supplied cover value or source evidence.
2. Existing First City, Open Landscape, Urban Park, and Living Urban Park render paths draw bounded, deterministic rain/snow cloud artwork for missing/zero cover. Positive supplied cover retains current scene-specific rendering.
3. Rain/snow remain visibly associated with clouds; existing cloud-base precipitation placement is activated where supported. Urban Park depth passes and all non-target weather states remain unchanged.
4. The focused shared-decision policy test passes. Installed review records rain and snow in each available scene, including the Chicago Park observations at 6:37 and 7:55 a.m. on December 23, with missing/zero cover states, plus a dry/unknown control. Any state unavailable from supported data is named and qualified.

## Authorized verification

- Run only `./gradlew :app:testDebugUnitTest --tests com.oxygen.weather.timeline.presentation.scene.SharedSceneWeatherDecisionTest`.
- Build the release candidate and install it on Pixel 3 XL serial `8AKY0M32X`. The release APK may be signed locally with the existing Android debug keystore as in the previously approved device-install procedure; do not add a release signing configuration or use production signing credentials.
- Capture actual installed rain/snow states for every available world/scene, including the Park 6:37 and 7:55 a.m. states, and a dry/unknown control. Record selected instants and actual weather inputs. Do not substitute mockups for installed evidence.
- Do not run the broad test suite or unrelated lint/contract checks.

## Evidence targets

- `.codex/test-artifacts/231-oxatm5a-cloud-prerequisite/README.md` and original installed captures plus metadata.
- Source-derived notes for shared cloud visibility, unchanged cloud-cover evidence, scene-specific missing/zero render fallback, and unchanged storm/dry/unsupported behavior.
- Gate 2 behavior and UI-artwork documentation based on actual source and installed evidence. Do not publish or commit without Gate 3 approval.
