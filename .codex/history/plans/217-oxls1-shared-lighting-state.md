# Cycle plan — 217-oxls1-shared-lighting-state

State: CLOSED
Plan maturity: FINAL
Cycle ID: `217-oxls1-shared-lighting-state`
Roadmap items: OX-LS.1
Objective: Resolve shared environmental lighting state from existing selected-time scene and weather inputs

## Cycle roster and approval records

The three_gate workflow binds Gate 1 to this plan. Gate 2 documentation follows
implementation. This slice is nonvisual; no UI artwork package is planned unless
implementation produces a visible change.

<!-- cycle-manifest:start -->
```json
{
  "schema_version": 2,
  "workflow_profile": "three_gate",
  "cycle_id": "217-oxls1-shared-lighting-state",
  "plan_maturity": "FINAL",
  "active_slice": null,
  "slices": [
    {
      "id": "OX-LS.1",
      "depends_on": [
        "OX-04",
        "OX-131",
        "OX-134",
        "OX-LUN.10"
      ],
      "status": "DONE",
      "exit": "For the same selected reading, the resolved state is deterministic, preserves the selected instant and weather evidence, and returns finite, bounded visual values. Representative dawn, daylight, dusk and night readings produce the existing mode intent; an absent solar event, absent lunar state and unsupported cloud cover do not become fabricated directional lights or clear sky. Existing Park and other world rendering paths remain visually unchanged. The inventory maps each existing Park lighting contribution to a single future owner or explicit retained operation.",
      "outcome": "Implemented the theme-independent selected-time environmental lighting state; the approved Gate 2 behavior board records the actual source contract and legacy contribution owners. No visual behavior change was introduced; publication remains pending.",
      "evidence": [
        ".codex/test-artifacts/217-oxls1-shared-lighting-state/README.md",
        ".codex/concepts/OX-LS.1-lighting-state/behavior.md",
        ".codex/concepts/OX-LS.1-lighting-state/behavior.dot",
        ".codex/concepts/OX-LS.1-lighting-state/behavior.svg",
        ".codex/concepts/OX-LS.1-lighting-state/behavior.png"
      ],
      "ui_artwork_required": false
    }
  ],
  "approvals": {
    "plan": {
      "status": "approved",
      "approved_by": "owner",
      "approved_on": "2026-12-17",
      "sha256": "dceaac7506ab533cc1dc043a496f035fcf69f2bdf0d7ec4eff967b991f3a6fbb",
      "rejections": []
    },
    "boards": {
      "ui_artwork_required": false,
      "behavior": {
        "path": ".codex/concepts/OX-LS.1-lighting-state/behavior.dot",
        "approved": true,
        "status": "approved",
        "approved_by": "owner",
        "approved_on": "2026-12-17",
        "artifacts": [
          {
            "path": ".codex/concepts/OX-LS.1-lighting-state/behavior.dot",
            "sha256": "fb60b745a9f7dba3a3c6bc25e070d23235d8c1ed812a9bf4d7c8c4b006662f54"
          },
          {
            "path": ".codex/concepts/OX-LS.1-lighting-state/behavior.svg",
            "sha256": "38a1073b19cbbe81b418c2c43293b77c361b1ebd6018f2f4113e76ce76855b2f"
          },
          {
            "path": ".codex/concepts/OX-LS.1-lighting-state/behavior.png",
            "sha256": "f1b732dc06b409f8ef237ba5e95745c56fa9887cff7f8adb0095c8996cc103fb"
          },
          {
            "path": ".codex/concepts/OX-LS.1-lighting-state/behavior.md",
            "sha256": "3ae3f5688c2dc82f214476a3a8b258db85e8b688e44ca5f57c3108039a1321fd"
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
    "closed_on": "2026-12-17",
    "summary": "Implemented and documented OX-LS.1 shared environmental lighting state. Gate 1 and Gate 2 behavior-board approvals are recorded. Gate 3 publication remains pending owner approval of the exact Git candidate.",
    "verification": [
      "PASS — ./gradlew :app:assembleDebug (BUILD SUCCESSFUL).",
      "PASS — git diff --check.",
      "PASS — python scripts/dev.py workflow; plan and approved board package fingerprints validated.",
      "NOT RUN — automated tests, device install, and screenshots, per approved nonvisual plan."
    ],
    "evidence_directory": ".codex/test-artifacts/217-oxls1-shared-lighting-state/"
  }
}
```
<!-- cycle-manifest:end -->

## Workflow checkpoint

<!-- cycle-checkpoint:start -->
```json
{
  "cycle_id": "217-oxls1-shared-lighting-state",
  "slice_ids": [
    "OX-LS.1"
  ],
  "stage": "PUBLISH",
  "prior_cycle_state": "ACTIVE",
  "accepted_boards": [
    ".codex/concepts/OX-LS.1-lighting-state/behavior.dot",
    ".codex/concepts/OX-LS.1-lighting-state/behavior.svg",
    ".codex/concepts/OX-LS.1-lighting-state/behavior.png",
    ".codex/concepts/OX-LS.1-lighting-state/behavior.md"
  ],
  "completed_gates": [
    "gate1_plan_approved",
    "gate2_behavior_approved"
  ],
  "decisions": [
    "Owner selected OX-LS.1 as the sole NEXT slice and requested implementation; exact plan approval remains pending."
  ],
  "open_questions": [],
  "completed_outputs": [
    "Verified OX-04, OX-131, OX-134, and OX-LUN.10 are DONE and OX-LS.1 is the sole NEXT slice.",
    "Inspected SceneReading, shared weather decision, six-mode lighting projection, solar/lunar state types, FirstCityTheme integration seam, and current Park lighting draw helpers.",
    "Drafted the exact bounded implementation plan and verification authorization for Gate 1 review.",
    "Verified planning authority, resolved prerequisites, and selected OX-LS.1 as the sole cycle slice.",
    "Confirmed the three_gate profile records behavior/UI boards after implementation at Gate 2; no board is a Gate 1 prerequisite.",
    "Completed the bounded plan with scope, exclusions, interfaces, acceptance, exact verification, evidence, risks, and context estimate.",
    "Recorded Gate 1 plan approval.",
    "Activated OX-LS.1 after Gate 1.",
    "Implemented and built the shared environmental lighting state; no automated tests or installed captures were run under the approved plan.",
    "Prepared source-derived behavior board and evidence README, including actual command outcomes, nonvisual limitations, and the legacy lighting contribution inventory.",
    "Recorded Gate 2 behavior approval.",
    "Owner approved the complete Gate 2 behavior board package on 2026-12-17; UI artwork is not applicable to this nonvisual scope.",
    "Closed slice OX-LS.1 as DONE.",
    "Cycle closeout summary and verification archived."
  ],
  "evidence": [
    ".codex/concepts/OX-LS.1-lighting-state/behavior.dot",
    ".codex/concepts/OX-LS.1-lighting-state/behavior.svg",
    ".codex/concepts/OX-LS.1-lighting-state/behavior.png",
    ".codex/concepts/OX-LS.1-lighting-state/behavior.md",
    ".codex/test-artifacts/217-oxls1-shared-lighting-state/README.md",
    "PASS: ./gradlew :app:assembleDebug",
    "PASS: git diff --check",
    "NOT RUN: automated tests and installed captures, per approved plan",
    ".codex/history/217-oxls1-shared-lighting-state.md"
  ],
  "next_stage_read_set": [
    ".codex/current.md",
    ".codex/plans/217-oxls1-shared-lighting-state.md",
    "docs/ROADMAP.md"
  ],
  "next_action": "Record the verified closeout and publication outcome."
}
```
<!-- cycle-checkpoint:end -->

## Bounded plan

### Scope

- Add a pure `EnvironmentalLightingState` model in `EnvironmentalLightingState.kt` with: selected instant; normalized ambient light intensity; typed Sun and Moon direction plus availability; lunar illuminated fraction; cloud attenuation; and source evidence needed to distinguish supported zero from missing input.
- Resolve the state from the existing `SceneReading` and shared `SceneWeatherDecision`. Expose it at the shared decision seam so its contract is independent of `FirstCityComposition` and any particular theme.
- Represent normalized visual intensity on `[0, 1]`, where `0` means a supported zero contribution and `1` means the convention's full contribution. Preserve missing input as `null` and keep its `SceneEvidence` where applicable. Cloud attenuation is `1 - supplied cloud-cover fraction`; unsupported cloud cover remains missing, and supplied 100% cover yields supported zero attenuation.
- Derive ambient intensity from the established `SelectedTimeLightingFrame` darkness projection (`1 - ambientDarkness`) so existing six-mode interpolation remains the source and the scale is consistent with the legacy Park treatment. Move that pure projection to the scene presentation seam and have the current UI helper consume the same result without changing its calculations.
- Derive light direction only from existing calculated azimuth/elevation fields, never from cue screen coordinates. Mark Sun direction unavailable without complete solar-day events or when below the horizon; mark Moon direction unavailable without a calculated lunar state or when below the horizon. Keep lunar illumination independent from Moon direction availability.
- Record the current Park lighting contribution inventory and assign each contribution to one later OX-LS owner or explicit retained operation in the cycle evidence README.

### Intended files and exclusions

Implementation targets:

- `app/src/main/java/com/oxygen/weather/timeline/presentation/scene/EnvironmentalLightingState.kt` (new shared state and pure resolver)
- `app/src/main/java/com/oxygen/weather/timeline/presentation/scene/SceneWeatherDecision.kt` (attach the shared resolved state)
- `app/src/main/java/com/oxygen/weather/timeline/presentation/scene/SelectedTimeLighting.kt` (shared ambient intensity projection)
- `app/src/main/java/com/oxygen/weather/timeline/ui/AtmosphericScene.kt` (reuse the shared projection without changing draw behavior)

Read-only anchors: `SemanticScenePlan.kt`, `SolarPosition.kt`, `LunarPosition.kt`, `FirstCityTheme.kt`, and the OX-LS.1 roadmap leaf. No provider fields, astronomy models, draw operations, PNG assets, caches, theme registry, theme-local emissive fixtures, or pixel changes. No changes to six lighting modes, their interpolation, selected-time semantics, other world renderers, or weather facts.

### Dependencies and constraints

OX-04, OX-131, OX-134, and OX-LUN.10 are recorded `DONE`; OX-LS.1 is the sole `NEXT` slice. The tracker initially rejected the roadmap dependency text because “(DONE on reviewed baseline)” was parsed as part of the OX-LUN.10 ID. The dependency field was normalized to list IDs only; the heading continues to record OX-LUN.10 as `DONE` and the dependency set is unchanged.

The resolver must remain deterministic and theme-independent. All numeric outputs must be finite and bounded. Distinguish unsupported state from supported zero. Existing theme rendering must continue to consume the same values and calculations, producing no visible difference.

### Acceptance

- Re-evaluating an identical reading and weather decision returns equal state with the same selected instant and evidence.
- The six existing mode intents and interpolation remain unchanged; dawn, daylight, dusk, and night preserve their existing classifications.
- Supported zero cloud cover and supported full cloud cover remain distinguishable from missing/unsupported cloud evidence; normalized values are finite and bounded.
- Missing/incomplete solar event data, a below-horizon Sun, absent lunar state, a below-horizon Moon, and unsupported cloud cover yield unavailable/missing inputs rather than fabricated lights or clear sky.
- Sun/Moon directions reproduce source azimuth/elevation, independent of cue coordinates; lunar fraction remains available when calculated even if the Moon is below the horizon.
- The Park contribution inventory accounts for plane gradients, night falloff, star ambient, selected-time sky/horizon tint, city glow, and local Moonlight, assigning each to a unique later owner or explicit retention.
- Existing rendering calculations are reused and unchanged; the change remains nonvisual.

### Authorized verification

After Gate 1 approval, run only:

- `./gradlew :app:assembleDebug` — verify the production app compiles.
- `git diff --check` — check the scoped patch for whitespace errors.
- Source-derived case review documented in the evidence README for six mode intents, horizon eligibility, supported zero versus missing input, and repeat evaluation.

Automated test creation/execution, device install, screenshot capture, and broad visual checks are not authorized by this plan. If implementation changes visible output or needs broader verification, stop and return to Gate 1. No visual matrix is required for the intended nonvisual change.

### Evidence and documentation

- `.codex/test-artifacts/217-oxls1-shared-lighting-state/README.md`: actual commands/results, source-derived case review, and the legacy Park lighting contribution inventory.
- `.codex/concepts/OX-LS.1-lighting-state/behavior.md` plus its Graphviz source and rendered artifacts as applicable: Gate 2 behavior contract derived from actual implementation and evidence. UI artwork is not applicable if no visible change is confirmed.
- `.codex/history/217-oxls1-shared-lighting-state.md` and archived plan `.codex/history/plans/217-oxls1-shared-lighting-state.md` at closeout.

### Risks and assumptions

- The shared weather decision currently retains only supplied cloud cover as a numeric value; the resolver must preserve its evidence distinction and not promote probability-only or expected-missing records into attenuation.
- Reusing the existing Park darkness projection avoids inventing a second ambient scale. The extraction must preserve operation order and numeric behavior; any difference is an implementation defect or a plan revision, not an accepted visual change.
- Plan context target is 40% as recorded in the adopted workstream. With the named four implementation files, scoped source review, no artwork review, and no installed visual matrix, estimated consumption is 35–40% of available context; no token telemetry is exposed, so this is a labeled estimate rather than a measurement.

### Gate 1 request

Approve this exact FINAL plan, including the four implementation targets and the authorized verification above, to activate OX-LS.1 for implementation. The plan approval must bind to the tracker-recorded SHA-256 content fingerprint.
