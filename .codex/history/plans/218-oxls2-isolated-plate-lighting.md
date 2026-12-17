# Cycle plan — 218-oxls2-isolated-plate-lighting

State: CLOSED
Plan maturity: FINAL
Cycle ID: `218-oxls2-isolated-plate-lighting`
Roadmap items: OX-LS.2
Objective: Apply selected-time grading to registered Urban Park PNG plates in isolation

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
  "cycle_id": "218-oxls2-isolated-plate-lighting",
  "plan_maturity": "FINAL",
  "active_slice": null,
  "slices": [
    {
      "id": "OX-LS.2",
      "depends_on": [
        "OX-LS.1",
        "OX-114",
        "OX-115"
      ],
      "status": "DONE",
      "exit": "The same shared viewport transform registers all three planes before and after treatment. Transparent pixels do not tint or obscure previously drawn celestial/atmospheric content. An identity grade preserves original artwork; a nonidentity grade changes only eligible pixels. Installed Park clear midday and night frames plus one twilight frame show controlled grading without rectangular tint seams, halos, duplicate grading or layout drift. Existing painted readouts remain legible. Other worlds retain their prior path. Record actual asset dimensions, alpha convention and any required bounded intermediate buffer.",
      "outcome": "Implemented isolated selected-time grading for all three Urban Park plates, preserving shared registration, source alpha, retained lighting order, and non-Park paths; approved Gate 2 behavior and UI artwork packages; authorized workflow, contract, build, focused Pixel 3 XL instrumentation, installed capture review, and scrub evidence passed. Gate 3 publication remains pending.",
      "evidence": [
        ".codex/test-artifacts/218-oxls2-isolated-plate-lighting/README.md",
        ".codex/concepts/OX-LS.2-isolated-plate-lighting/behavior-board.png",
        ".codex/concepts/OX-LS.2-isolated-plate-lighting/ui-artwork-board.png",
        ".codex/test-artifacts/218-oxls2-isolated-plate-lighting/live-clear-midday-after.png",
        ".codex/test-artifacts/218-oxls2-isolated-plate-lighting/live-clear-twilight-after-matched.png",
        ".codex/test-artifacts/218-oxls2-isolated-plate-lighting/live-clear-night-after.png",
        "app/build/outputs/androidTest-results/connected/debug/TEST-Pixel 3 XL - 12.xml"
      ],
      "ui_artwork_required": true
    }
  ],
  "approvals": {
    "plan": {
      "status": "approved",
      "approved_by": "owner",
      "approved_on": "2026-12-17",
      "sha256": "e7c8bcfc24bd9332cc3912d7bdb36d94b29f9ffed3c3e42a7bacddaef369b411",
      "rejections": []
    },
    "boards": {
      "ui_artwork_required": true,
      "behavior": {
        "path": ".codex/concepts/OX-LS.2-isolated-plate-lighting/behavior-board.md",
        "approved": true,
        "status": "approved",
        "approved_by": "owner",
        "approved_on": "2026-12-17",
        "artifacts": [
          {
            "path": ".codex/concepts/OX-LS.2-isolated-plate-lighting/behavior-board.md",
            "sha256": "98198573e631ffa7dddcb9a5c31bf347145a96be5e3f48b3e7e80b7f5ba42b71"
          },
          {
            "path": ".codex/concepts/OX-LS.2-isolated-plate-lighting/behavior-board.svg",
            "sha256": "083e912fa7bf9c1c1ce3ea9f2c618ded5ff470a631f9032f10b64f73f60e6c06"
          },
          {
            "path": ".codex/concepts/OX-LS.2-isolated-plate-lighting/behavior-board.png",
            "sha256": "a90fbf6ce6eaa25d5bfa660d7930ce0a271020041fbf1f6f6e50fd5a3a440fb7"
          },
          {
            "path": ".codex/test-artifacts/218-oxls2-isolated-plate-lighting/README.md",
            "sha256": "fab1dcd67513c544375100e0ca131e9bff45f40c9c7025119468f933e1c20d64"
          }
        ],
        "rejections": []
      },
      "ui_artwork": {
        "path": ".codex/concepts/OX-LS.2-isolated-plate-lighting/ui-artwork-board.md",
        "approved": true,
        "status": "approved",
        "approved_by": "owner",
        "approved_on": "2026-12-17",
        "artifacts": [
          {
            "path": ".codex/concepts/OX-LS.2-isolated-plate-lighting/ui-artwork-board.md",
            "sha256": "284b9e5006ccf5c68fd043377de38f6f9f1a7c0a9f21e395fc6b6fc5a3a97c96"
          },
          {
            "path": ".codex/concepts/OX-LS.2-isolated-plate-lighting/ui-artwork-board.svg",
            "sha256": "4a4ef28fd8df96bdcff03dd685ec48d9d040fdd412287001d5f3a0b9eee5749b"
          },
          {
            "path": ".codex/concepts/OX-LS.2-isolated-plate-lighting/ui-artwork-board.png",
            "sha256": "b953196cd582d18afccd7d6810fde41bb212c13cb94b8997c0a3026a1a37b8da"
          },
          {
            "path": ".codex/concepts/OX-LS.2-isolated-plate-lighting/assets/midday-before.png",
            "sha256": "b9b57b6f481ede3ce285d6c4e9a2a54b038c4651266e233277941a33ee39407a"
          },
          {
            "path": ".codex/concepts/OX-LS.2-isolated-plate-lighting/assets/midday-after.png",
            "sha256": "42b0621e6e851c61bb1124a9ad366b7e920ed4545bcaa0d53d0c41245e9437cf"
          },
          {
            "path": ".codex/concepts/OX-LS.2-isolated-plate-lighting/assets/twilight-before.png",
            "sha256": "36d87445ec6ca61bbaf675f4e83143cff8e568914386b6a73a090333c15fd23c"
          },
          {
            "path": ".codex/concepts/OX-LS.2-isolated-plate-lighting/assets/twilight-after.png",
            "sha256": "6eabdb7dadfc4c9c48370c152f63fb2ee11ebc7f5e006eb24fc27b63faa01b0b"
          },
          {
            "path": ".codex/concepts/OX-LS.2-isolated-plate-lighting/assets/night-before.png",
            "sha256": "d51a5f0dff99f18b527e6d529ea7859bc2ef423b2630b34d17ae6c4c84848f9d"
          },
          {
            "path": ".codex/concepts/OX-LS.2-isolated-plate-lighting/assets/night-after.png",
            "sha256": "6b185ad962f981ccb74800bc899b5a53b76cd191f3cdbf430cb536938d70791c"
          },
          {
            "path": ".codex/test-artifacts/218-oxls2-isolated-plate-lighting/README.md",
            "sha256": "fab1dcd67513c544375100e0ca131e9bff45f40c9c7025119468f933e1c20d64"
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
    "closed_on": "2026-12-17",
    "summary": "Implemented and verified OX-LS.2 isolated Urban Park plate grading. Gate 1 plan and both Gate 2 documentation packages are approved and fingerprinted. The repository has prepared the cycle archive for Gate 3; commit and push remain pending owner approval of the exact candidate.",
    "verification": [
      "PASS — PYTHONDONTWRITEBYTECODE=1 python scripts/dev.py workflow.",
      "PASS — PYTHONDONTWRITEBYTECODE=1 python scripts/dev.py contract.",
      "PASS — PYTHONDONTWRITEBYTECODE=1 python scripts/dev.py build (57 Gradle tasks, 11 executed).",
      "PASS — ./gradlew :app:connectedDebugAndroidTest -Pandroid.testInstrumentationRunnerArguments.class=com.oxygen.weather.timeline.scenecore.ScenePlateLightingTest (Pixel 3 XL, Android 12: 2 passed, 0 failed).",
      "PASS — git diff --check.",
      "PASS — Authorized installed Pixel 3 XL review: clear midday, near-sunset twilight, clear night, and daylight-to-twilight scrub; details and capture limitations are in the cycle evidence README.",
      "NOT RUN — broader instrumentation suite, device matrix, and unrelated verification outside the approved scope."
    ],
    "evidence_directory": ".codex/test-artifacts/218-oxls2-isolated-plate-lighting/"
  }
}
```
<!-- cycle-manifest:end -->

## Workflow checkpoint

Update this record at every stage boundary. Keep its next-stage read set exact.

<!-- cycle-checkpoint:start -->
```json
{
  "cycle_id": "218-oxls2-isolated-plate-lighting",
  "slice_ids": [
    "OX-LS.2"
  ],
  "stage": "PUBLISH",
  "prior_cycle_state": "ACTIVE",
  "accepted_boards": [
    ".codex/concepts/OX-LS.2-isolated-plate-lighting/behavior-board.md",
    ".codex/concepts/OX-LS.2-isolated-plate-lighting/behavior-board.svg",
    ".codex/concepts/OX-LS.2-isolated-plate-lighting/behavior-board.png",
    ".codex/test-artifacts/218-oxls2-isolated-plate-lighting/README.md",
    ".codex/concepts/OX-LS.2-isolated-plate-lighting/ui-artwork-board.md",
    ".codex/concepts/OX-LS.2-isolated-plate-lighting/ui-artwork-board.svg",
    ".codex/concepts/OX-LS.2-isolated-plate-lighting/ui-artwork-board.png",
    ".codex/concepts/OX-LS.2-isolated-plate-lighting/assets/midday-before.png",
    ".codex/concepts/OX-LS.2-isolated-plate-lighting/assets/midday-after.png",
    ".codex/concepts/OX-LS.2-isolated-plate-lighting/assets/twilight-before.png",
    ".codex/concepts/OX-LS.2-isolated-plate-lighting/assets/twilight-after.png",
    ".codex/concepts/OX-LS.2-isolated-plate-lighting/assets/night-before.png",
    ".codex/concepts/OX-LS.2-isolated-plate-lighting/assets/night-after.png"
  ],
  "completed_gates": [
    "gate1_plan_approved",
    "gate2_behavior_approved",
    "gate2_ui_artwork_approved"
  ],
  "decisions": [
    "Owner selected OX-LS.2 as the sole NEXT slice on 2026-12-17.",
    "Three_gate profile records behavior and applicable UI artwork boards after implementation.",
    "Measured alpha coverage: the registered background plate is fully opaque; the middleground and foreground matte contain transparent and partial-alpha pixels.",
    "Owner approved the complete Gate 2 documentation package on 2026-12-17."
  ],
  "open_questions": [],
  "completed_outputs": [
    "Recorded owner selection, confirmed OX-LS.1/OX-114/OX-115 prerequisites, and prepared the bounded OX-LS.2 plan.",
    "Confirmed Gate 1 does not require concept boards; boards are prepared from actual execution at Gate 2.",
    "Completed the bounded implementation and verification plan, including acceptance, exclusions, evidence, risks and context target.",
    "Recorded Gate 1 plan approval.",
    "Activated OX-LS.2 after Gate 1.",
    "Implemented the Gate 1-approved isolated Park plate grade operation, Park integration, and focused instrumentation.",
    "Completed authorized workflow, contract, build, focused device instrumentation, and installed midday, twilight, night, and scrub evidence.",
    "Prepared editable and rendered behavior and UI artwork boards with supporting asset and viewport measurements.",
    "Recorded Gate 2 behavior approval.",
    "Recorded Gate 2 ui_artwork approval.",
    "Recorded owner Gate 2 approval and SHA-256 fingerprints for the complete behavior and UI artwork documentation packages.",
    "Closed slice OX-LS.2 as DONE.",
    "Cycle closeout summary and verification archived."
  ],
  "evidence": [
    ".codex/test-artifacts/218-oxls2-isolated-plate-lighting/README.md",
    "app/build/outputs/androidTest-results/connected/debug/TEST-Pixel 3 XL - 12.xml",
    ".codex/concepts/OX-LS.2-isolated-plate-lighting/behavior-board.png",
    ".codex/concepts/OX-LS.2-isolated-plate-lighting/ui-artwork-board.png",
    ".codex/test-artifacts/218-oxls2-isolated-plate-lighting/live-clear-midday-before.png",
    ".codex/test-artifacts/218-oxls2-isolated-plate-lighting/live-clear-midday-after.png",
    ".codex/test-artifacts/218-oxls2-isolated-plate-lighting/live-clear-twilight-before-matched.png",
    ".codex/test-artifacts/218-oxls2-isolated-plate-lighting/live-clear-twilight-after-matched.png",
    ".codex/test-artifacts/218-oxls2-isolated-plate-lighting/live-clear-night-before.png",
    ".codex/test-artifacts/218-oxls2-isolated-plate-lighting/live-clear-night-after.png",
    ".codex/history/218-oxls2-isolated-plate-lighting.md"
  ],
  "next_stage_read_set": [
    ".codex/current.md",
    ".codex/plans/218-oxls2-isolated-plate-lighting.md",
    "docs/ROADMAP.md"
  ],
  "next_action": "Record the verified closeout and publication outcome."
}
```
<!-- cycle-checkpoint:end -->

## Objective, scope, invariants, verification, and evidence

### Scope and implementation boundary

- Add one minimal reusable plate-grading draw operation to `scene-core` with theme-independent inputs: source `ImageBitmap`, the existing `ScenePlaneTransform`, and grade/mask parameters.
- Preserve the current `ScenePlaneStack` model, all three PNG identities, and the same shared center-crop transform. Grade the background, middleground, and foreground independently.
- Use a bounded offscreen layer for each plane and apply the grade with `BlendMode.SrcAtop`. The source alpha is the receiving mask: output alpha remains the source alpha, transparent source pixels receive no grade, partially transparent pixels retain their coverage, and zero-strength grading is an identity operation. Use destination bounds clipped to the active viewport; do not retain three full-size intermediates at once.
- In `AtmosphericScene.kt`, replace only the depth-specific rectangular plane gradients with the isolated grade. Keep the existing sky/horizon gradient, warm city glow, scene-wide night falloff, stars, Moonlight, weather, and precipitation effects as currently drawn. Keep the Park change at the existing plane branches; other worlds retain their current path.
- Use the existing selected-time frame and depth coefficients as the inputs to the new grade. Do not create a second time/ambient model or change the six-mode projection.

Implementation targets:

- `scene-core/src/main/java/com/oxygen/weather/scenecore/ScenePlaneStack.kt` (or one narrowly named adjacent scene-core source file if needed for the reusable draw operation).
- `app/src/main/java/com/oxygen/weather/timeline/ui/AtmosphericScene.kt` (three Park plane draw call sites and separation of the retained warm city glow from the removed plane overlays).
- `app/src/androidTest/java/com/oxygen/weather/timeline/scenecore/ScenePlateLightingTest.kt` (small synthetic alpha/identity proof, limited to the approved cases).

Read-only anchors: `scene-core/.../SceneDescription.kt`, `SelectedTimeLighting.kt`, OX-LS.1 behavior documentation and contribution inventory, and the three existing Urban Park PNG resources. Do not add directional lighting, cast shadows, fixture emitters, new production art, a graphics API minimum, a full-scene CPU rasterizer, or broad cleanup.

### Dependencies, interfaces, and invariants

- OX-LS.1, OX-114, and OX-115 are prerequisites. The repository records all three DONE/published on the current baseline.
- Keep all theme-specific asset selection and Park policy in the app. `scene-core` receives only the bitmap, transform, and explicit grade/mask values; it must not depend on Park resource IDs, weather types, or `FirstCityComposition`.
- Preserve the shared destination offset and size for all three plates. Bound temporary drawing to the plane destination intersected with the viewport and release each intermediate after that plane draw.
- Preserve source alpha through the blend, avoid grading the already-composited sky/celestial content, and avoid applying the migrated ambient contribution twice.
- The handoff retains the background sky/horizon gradient and night falloff. The warm city glow remains pending OX-LS.5 review. OX-LS.7 retains final integration/retirement ownership.

### Acceptance

- The plane registration and crop match the existing `ScenePlaneStack` transform before and after treatment.
- Identity grading preserves the original image. Nonidentity grading changes eligible source pixels only. Transparent pixels remain transparent and reveal the already drawn scene; partially transparent edge pixels retain their original alpha coverage.
- All three Park planes use the shared isolated operation. No corresponding rectangular depth gradient remains. The retained sky, city glow, night falloff, and non-Park paths remain at their prior draw sites and order.
- Installed clear midday and night captures and one twilight capture show controlled grading without rectangular seams, halos, duplicate grading, or layout drift; the painted location/readout surfaces stay legible.
- Record actual asset dimensions and alpha convention, destination/intermediate dimensions and a conservative RGBA allocation estimate, plus device/build/capture conditions and limitations.

### Authorized verification after Gate 1

- `python scripts/dev.py workflow`
- `python scripts/dev.py contract`
- `python scripts/dev.py build`
- Focused alpha/identity instrumentation only: `./gradlew :app:connectedDebugAndroidTest -Pandroid.testInstrumentationRunnerArguments.class=com.oxygen.weather.timeline.scenecore.ScenePlateLightingTest`. This authorization is limited to `ScenePlateLightingTest`; do not run the broader instrumentation suite.
- Install and launch the debug build on the reference Pixel 3 XL with `python scripts/dev.py run --serial 8AKY0M32X` when connected. Capture matching clear Park midday, night, and twilight states with `python scripts/dev.py screenshot --serial 8AKY0M32X --output <cycle-evidence-path> --state <state-description>`. Perform and record one short daylight-to-twilight manual scrub. If the reference device or a required state is unavailable, mark that evidence NOT RUN and leave the installed exit unresolved; do not substitute a mockup or another device.
- `git diff --check`, final scoped diff review, and inspection of evidence metadata.

No other automated tests, broad device matrix, accessibility matrix, or performance claims are authorized by this plan.

### Evidence and Gate 2 documentation

- `.codex/test-artifacts/218-oxls2-isolated-plate-lighting/README.md`: commands/results, source alpha and blend convention, focused verification, asset dimensions, intermediate allocation estimate, installed capture metadata, scrub result, and limitations.
- Preserve original installed captures under `.codex/test-artifacts/218-oxls2-isolated-plate-lighting/` for matched midday, night, twilight, and scrub states.
- After implementation, produce an actual behavior board package under `.codex/concepts/OX-LS.2-isolated-plate-lighting/` documenting input state, source-alpha masking, transform reuse, retained legacy contributions, and measured/observed evidence. Produce a UI artwork board from the original installed captures because visible behavior changes. Both packages require owner approval at Gate 2.
- Archive the final cycle record at `.codex/history/218-oxls2-isolated-plate-lighting.md` and plan at `.codex/history/plans/218-oxls2-isolated-plate-lighting.md`. Gate 3 publication remains a separate owner approval.

### Risks and context target

- Compose's offscreen layer may allocate more memory than the minimum RGBA estimate due to backend alignment or buffering. Record viewport and clipped destination sizes; state clearly that `width × height × 4` is a lower-bound pixel estimate if exact backend allocation cannot be measured.
- `SrcAtop` must operate within an isolated plane layer. Applying it directly to the scene canvas would grade previously drawn celestial or atmospheric content and fail acceptance.
- The existing background art contains transparent regions; retain the existing sky overlay order but ensure the grade is restricted to the source plane's alpha.
- Context target is 55% as stated by the roadmap. Keep reads limited to the named plane core, Park branches, OX-LS.1 ambient contract and three assets. If the scoped compositor requires a new backend or exceeds the approved memory/implementation boundary, stop and return to Gate 1.

### Gate 1 decision

The owner approved this exact scope, recommended `BlendMode.SrcAtop` alpha convention, focused instrumentation authorization, and installed verification on 2026-12-17. The approval is recorded against the final plan fingerprint in the cycle manifest. No open owner questions remain.
