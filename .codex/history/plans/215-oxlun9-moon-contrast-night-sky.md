# Cycle plan — 215-oxlun9-moon-contrast-night-sky

State: CLOSED
Plan maturity: FINAL
Cycle ID: `215-oxlun9-moon-contrast-night-sky`
Roadmap items: OX-LUN.10
Objective: Improve Urban Park Moon contrast and local night-sky fill within the approved MOON ASSET PLAN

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
  "cycle_id": "215-oxlun9-moon-contrast-night-sky",
  "plan_maturity": "FINAL",
  "active_slice": null,
  "slices": [
    {
      "id": "OX-LUN.10",
      "depends_on": [
        "OX-LUN.3",
        "OX-LUN.5",
        "OX-LUN.6",
        "OX-LUN.7",
        "OX-LUN.8",
        "OX-134"
      ],
      "status": "DONE",
      "exit": "Deterministic lunar artwork generation produces a Park-only master while leaving the neutral shared master unchanged. Installed Urban Park captures across the eight canonical phases and representative intermediate phases show correct waxing/waning geometry, brighter reflected-side tones, the same dark-side level and surface detail, a visible terminator, and a stronger local Moonlight effect at higher illumination/elevation. Daylight and below-horizon states receive no added Moonlight; clouds still occlude the Moon and nearby fill, and new-Moon glow cutoff remains unchanged. First City remains on the current Moon master. Record exact artwork/build/install/capture commands and results; automated tests are not authorized.",
      "outcome": "Implemented and verified OX-LUN.10 within the approved scope; owner approved both Gate 2 board packages. Artwork generation/check, final build/install, and workflow validation passed. Installed below-horizon and cloud-specific frames were not captured; those behaviors are source-derived. The near-7:12 before/after captures are 41 seconds apart. Automated tests were not authorized or run. Gate 3 publication remains pending.",
      "evidence": [
        ".codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/README.md",
        ".codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/before-current.png",
        ".codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/after-7-12pm.png",
        ".codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/daylight-10-51am.png",
        ".codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/phase-new.png",
        ".codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/phase-waxing-crescent.png",
        ".codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/phase-first-quarter.png",
        ".codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/phase-waxing-gibbous.png",
        ".codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/phase-full.png",
        ".codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/phase-waning-gibbous.png",
        ".codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/phase-last-quarter.png",
        ".codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/phase-waning-crescent.png",
        ".codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/phase-intermediate-0311.png",
        ".codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/phase-intermediate-0547.png",
        ".codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/before-current.xml",
        ".codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/after-7-12pm.xml",
        ".codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/daylight-10-51am.xml",
        ".codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/phase-new.xml",
        ".codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/phase-waxing-crescent.xml",
        ".codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/phase-first-quarter.xml",
        ".codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/phase-waxing-gibbous.xml",
        ".codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/phase-full.xml",
        ".codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/phase-waning-gibbous.xml",
        ".codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/phase-last-quarter.xml",
        ".codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/phase-waning-crescent.xml",
        ".codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/phase-intermediate-0311.xml",
        ".codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/phase-intermediate-0547.xml",
        ".codex/concepts/OX-LUN.10-moon-contrast-night-sky/behavior-board.md",
        ".codex/concepts/OX-LUN.10-moon-contrast-night-sky/behavior-board.svg",
        ".codex/concepts/OX-LUN.10-moon-contrast-night-sky/behavior-board.png",
        ".codex/concepts/OX-LUN.10-moon-contrast-night-sky/ui-artwork-board.md",
        ".codex/concepts/OX-LUN.10-moon-contrast-night-sky/ui-artwork-board.svg",
        ".codex/concepts/OX-LUN.10-moon-contrast-night-sky/ui-artwork-board.png",
        ".codex/concepts/OX-LUN.10-moon-contrast-night-sky/assets/after-night.png",
        ".codex/concepts/OX-LUN.10-moon-contrast-night-sky/assets/before-night.png",
        ".codex/concepts/OX-LUN.10-moon-contrast-night-sky/assets/daylight-10-51am.png",
        ".codex/concepts/OX-LUN.10-moon-contrast-night-sky/assets/moon-after-crop.png",
        ".codex/concepts/OX-LUN.10-moon-contrast-night-sky/assets/moon-before-crop.png",
        ".codex/concepts/OX-LUN.10-moon-contrast-night-sky/assets/phase-reference-park.png"
      ],
      "ui_artwork_required": true
    }
  ],
  "approvals": {
    "plan": {
      "status": "approved",
      "approved_by": "owner",
      "approved_on": "2026-12-16",
      "sha256": "cd5eaabd7805c8d9673048b57d1d06352424c016b300b2d240ce6d9f6a27024f",
      "rejections": []
    },
    "boards": {
      "ui_artwork_required": true,
      "behavior": {
        "path": ".codex/concepts/OX-LUN.10-moon-contrast-night-sky/behavior-board.md",
        "approved": true,
        "status": "approved",
        "approved_by": "owner",
        "approved_on": "2026-12-16",
        "artifacts": [
          {
            "path": ".codex/concepts/OX-LUN.10-moon-contrast-night-sky/behavior-board.md",
            "sha256": "d71a79c29f4b63bae7c0a678c4e7cdb66355293967cc43c059633c9cbadfdb5d"
          },
          {
            "path": ".codex/concepts/OX-LUN.10-moon-contrast-night-sky/behavior-board.svg",
            "sha256": "758320cf274cd52c6e1796db89f94cb8dfb43ec4b41fea91050ee43721b29169"
          },
          {
            "path": ".codex/concepts/OX-LUN.10-moon-contrast-night-sky/behavior-board.png",
            "sha256": "9f0e7f8e740840a59184204680e415615889b8e2d545a2209ee98fec2167894e"
          }
        ],
        "rejections": []
      },
      "ui_artwork": {
        "path": ".codex/concepts/OX-LUN.10-moon-contrast-night-sky/ui-artwork-board.md",
        "approved": true,
        "status": "approved",
        "approved_by": "owner",
        "approved_on": "2026-12-16",
        "artifacts": [
          {
            "path": ".codex/concepts/OX-LUN.10-moon-contrast-night-sky/ui-artwork-board.md",
            "sha256": "39861f4a78205ad6f5b727dd7e7726efc2450e500f37763724a7651a572cb7ba"
          },
          {
            "path": ".codex/concepts/OX-LUN.10-moon-contrast-night-sky/ui-artwork-board.svg",
            "sha256": "21f54617076dc2f709fff436b5e51847487a7fa347c1a00694cb3e0f76114889"
          },
          {
            "path": ".codex/concepts/OX-LUN.10-moon-contrast-night-sky/ui-artwork-board.png",
            "sha256": "e3da0df2acd4053f6ae635bd15875b028ddb2abb31fd8684b04df4321d3d651f"
          },
          {
            "path": ".codex/concepts/OX-LUN.10-moon-contrast-night-sky/assets/after-night.png",
            "sha256": "7d5758bc4a3ca98c065aa087ecb96fa63ae86eade5d944beafa5decc3184dedf"
          },
          {
            "path": ".codex/concepts/OX-LUN.10-moon-contrast-night-sky/assets/before-night.png",
            "sha256": "fdb2fb7da46a84dbd90725c4ba0ee7ceab79a4a8c32e69838e4d8a594f3f2bd0"
          },
          {
            "path": ".codex/concepts/OX-LUN.10-moon-contrast-night-sky/assets/daylight-10-51am.png",
            "sha256": "fd3836fbefd9a1156e02f8c4d74a6204654a583696cdc0509165e0b60e593258"
          },
          {
            "path": ".codex/concepts/OX-LUN.10-moon-contrast-night-sky/assets/moon-after-crop.png",
            "sha256": "0a2a575c09e95034638798ac40d82c2ba2f5a925921db50c6001de9e3e988c6a"
          },
          {
            "path": ".codex/concepts/OX-LUN.10-moon-contrast-night-sky/assets/moon-before-crop.png",
            "sha256": "98f24f016d385f31c5e54f2a427aba3226a52530160d6c90566f7a83ed02d7e2"
          },
          {
            "path": ".codex/concepts/OX-LUN.10-moon-contrast-night-sky/assets/phase-reference-park.png",
            "sha256": "777d8d7155e80dad35671e4eff6bf540621651c80f0bba0f554f42df5a42ae11"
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
    "closed_on": "2026-12-16",
    "summary": "Implemented the approved Urban Park Moon contrast and local night-fill scope as OX-LUN.10. Deterministic artwork generation and check passed; the final app built and installed on the connected Pixel 3 XL; installed before/after, daylight, canonical-phase, and intermediate-phase evidence was captured. Owner approved the complete Gate 2 behavior and UI artwork packages. This is a prepared closeout only; Gate 3 publication approval and publication remain pending.",
    "verification": [
      "PASS — python scripts/lunar_artwork.py",
      "PASS — python scripts/lunar_artwork.py --check-only",
      "PASS — python scripts/dev.py run --serial 8AKY0M32X --activity com.oxygen.weather.timeline.data.debug.DebugLunarProductionSceneActivity (Gradle BUILD SUCCESSFUL; streamed install Success; activity launched)",
      "PASS — python scripts/dev.py workflow at DOCUMENT and again at PUBLISH",
      "CAPTURED — adb exec-out screencap -p primitives produced 1440x2960 installed main-scene and phase screenshots with matching UI hierarchy XML; requested states and times are in JSON metadata",
      "PASS — rsvg-convert rendered the final behavior board; the UI artwork board and all linked crops/reference assets were rendered and visually reviewed",
      "NOT RUN — automated tests were not authorized",
      "NOT CAPTURED — dedicated installed below-horizon and cloud-occlusion frames; corresponding guards and layer order are source-derived",
      "NOT RUN — commit and push; Gate 3 owner approval is pending"
    ],
    "evidence_directory": ".codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/"
  }
}
```
<!-- cycle-manifest:end -->

## Workflow checkpoint

Update this record at every stage boundary. Keep its next-stage read set exact.

<!-- cycle-checkpoint:start -->
```json
{
  "cycle_id": "215-oxlun9-moon-contrast-night-sky",
  "slice_ids": [
    "OX-LUN.10"
  ],
  "stage": "PUBLISH",
  "prior_cycle_state": "ACTIVE",
  "accepted_boards": [
    ".codex/concepts/OX-LUN.10-moon-contrast-night-sky/behavior-board.md",
    ".codex/concepts/OX-LUN.10-moon-contrast-night-sky/behavior-board.svg",
    ".codex/concepts/OX-LUN.10-moon-contrast-night-sky/behavior-board.png",
    ".codex/concepts/OX-LUN.10-moon-contrast-night-sky/ui-artwork-board.md",
    ".codex/concepts/OX-LUN.10-moon-contrast-night-sky/ui-artwork-board.svg",
    ".codex/concepts/OX-LUN.10-moon-contrast-night-sky/ui-artwork-board.png",
    ".codex/concepts/OX-LUN.10-moon-contrast-night-sky/assets/after-night.png",
    ".codex/concepts/OX-LUN.10-moon-contrast-night-sky/assets/before-night.png",
    ".codex/concepts/OX-LUN.10-moon-contrast-night-sky/assets/daylight-10-51am.png",
    ".codex/concepts/OX-LUN.10-moon-contrast-night-sky/assets/moon-after-crop.png",
    ".codex/concepts/OX-LUN.10-moon-contrast-night-sky/assets/moon-before-crop.png",
    ".codex/concepts/OX-LUN.10-moon-contrast-night-sky/assets/phase-reference-park.png"
  ],
  "completed_gates": [
    "Gate 1 plan ready for owner approval.",
    "gate1_plan_approved",
    "gate2_behavior_approved",
    "gate2_ui_artwork_approved"
  ],
  "decisions": [
    "Owner confirmed the root-level MOON ASSET PLAN is approved on 2026-12-16; implementation requested for this session.",
    "Assigned stable slice OX-LUN.10 and chronological cycle 215 after confirming cycle 214 publication is recorded as published on origin/main.",
    "Three-gate profile applies under AGENTS.md; behavior and UI artwork documentation are deferred to Gate 2.",
    "Resolved stable-slice identifier collision before implementation: a pre-existing ignored evidence record .codex/test-artifacts/OX-LUN.9-moon-horizon/README.md uses OX-LUN.9 for a separate horizon-capture outcome. Preserve it and assign this distinct asset/contrast outcome OX-LUN.10; scope and verification are unchanged.",
    "Implementation and authorized verification stayed within the approved MOON ASSET PLAN; no automated tests, commit, push, or publication were performed.",
    "The behavior and UI artwork documentation package is complete and ready for owner Gate 2 review; no Gate 2 approval has been recorded.",
    "Gate 2 approval covers the recorded behavior board and UI artwork board packages, including their editable sources, rendered files, and linked artwork assets."
  ],
  "open_questions": [],
  "completed_outputs": [
    "Reviewed approved scope and resolved its current project authority and cycle identifiers.",
    "Assigned OX-LUN.10 and cycle 215; confirmed dependencies and current approved source plan.",
    "Three-gate planning skips board inputs; objective-specific behavior and UI documentation remain required after implementation.",
    "Final plan checked against the owner-approved root plan; scope, exclusions, acceptance evidence, device, verification authorization, and publication limits are explicit.",
    "Recorded Gate 1 plan approval.",
    "Activated OX-LUN.10 after Gate 1.",
    "Implemented and authorized verification recorded for OX-LUN.10; automated tests not run.",
    "Prepared complete editable and rendered behavior and UI artwork boards for Gate 2 owner review.",
    "Recorded Gate 2 behavior approval.",
    "Recorded Gate 2 ui_artwork approval.",
    "Owner approved the complete Gate 2 behavior and UI artwork documentation packages on 2026-12-16.",
    "Closed slice OX-LUN.10 as DONE.",
    "Cycle closeout summary and verification archived."
  ],
  "evidence": [
    ".codex/concepts/OX-LUN.10-moon-contrast-night-sky/behavior-board.md",
    ".codex/concepts/OX-LUN.10-moon-contrast-night-sky/behavior-board.svg",
    ".codex/concepts/OX-LUN.10-moon-contrast-night-sky/behavior-board.png",
    ".codex/concepts/OX-LUN.10-moon-contrast-night-sky/ui-artwork-board.md",
    ".codex/concepts/OX-LUN.10-moon-contrast-night-sky/ui-artwork-board.svg",
    ".codex/concepts/OX-LUN.10-moon-contrast-night-sky/ui-artwork-board.png",
    ".codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/before-current.png",
    ".codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/after-7-12pm.png",
    ".codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/daylight-10-51am.png",
    ".codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/phase-new.png",
    ".codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/phase-waxing-crescent.png",
    ".codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/phase-first-quarter.png",
    ".codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/phase-waxing-gibbous.png",
    ".codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/phase-full.png",
    ".codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/phase-waning-gibbous.png",
    ".codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/phase-last-quarter.png",
    ".codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/phase-waning-crescent.png",
    ".codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/phase-intermediate-0311.png",
    ".codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/phase-intermediate-0547.png",
    ".codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/README.md",
    ".codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/before-current.xml",
    ".codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/after-7-12pm.xml",
    ".codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/daylight-10-51am.xml",
    ".codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/phase-new.xml",
    ".codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/phase-waxing-crescent.xml",
    ".codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/phase-first-quarter.xml",
    ".codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/phase-waxing-gibbous.xml",
    ".codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/phase-full.xml",
    ".codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/phase-waning-gibbous.xml",
    ".codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/phase-last-quarter.xml",
    ".codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/phase-waning-crescent.xml",
    ".codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/phase-intermediate-0311.xml",
    ".codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/phase-intermediate-0547.xml",
    ".codex/concepts/OX-LUN.10-moon-contrast-night-sky/assets/after-night.png",
    ".codex/concepts/OX-LUN.10-moon-contrast-night-sky/assets/before-night.png",
    ".codex/concepts/OX-LUN.10-moon-contrast-night-sky/assets/daylight-10-51am.png",
    ".codex/concepts/OX-LUN.10-moon-contrast-night-sky/assets/moon-after-crop.png",
    ".codex/concepts/OX-LUN.10-moon-contrast-night-sky/assets/moon-before-crop.png",
    ".codex/concepts/OX-LUN.10-moon-contrast-night-sky/assets/phase-reference-park.png",
    ".codex/history/215-oxlun9-moon-contrast-night-sky.md"
  ],
  "next_stage_read_set": [
    ".codex/current.md",
    ".codex/plans/215-oxlun9-moon-contrast-night-sky.md",
    "docs/ROADMAP.md"
  ],
  "next_action": "Record the verified closeout and publication outcome."
}
```
<!-- cycle-checkpoint:end -->

## Objective, scope, invariants, verification, and evidence

### Approved source and objective

The owner-approved scope is recorded in `MOON_ASSET_ILLUMINATION_FUTURE_SLICE_PLAN.md`. The owner confirmed in chat on 2026-12-16 that this plan is approved and requested implementation in this session. This cycle gives the approved outcome its stable roadmap ID, OX-LUN.10, and its chronological execution ID, `215-oxlun9-moon-contrast-night-sky`. The separate ignored OX-LUN.9 Moon-horizon captures are preserved and do not belong to this slice.

Improve the Moon's lit-side contrast across all phases and make its contribution to the Urban Park night sky more perceptible, while retaining the existing dark-side appearance, surface detail, correct phase geometry, and scene behavior.

### Bounded scope

1. Create an Urban Park-only Moon master variant, derived deterministically from the existing source. Lift the lit surface tones while preserving the dark-side level, texture, orientation, and visible terminator. Keep First City on its current Moon master.
2. Keep using the existing phase renderer for all eight canonical phases and continuous intermediate phases. Confirm that the corrected lit-side treatment reads properly through the full phase range.
3. Tune the Urban Park selected-time night Moonlight so the sky fill is clearer at higher lunar illumination and responds appropriately to phase and elevation. Keep it local to the Moon and nearby sky; do not create a broad sky wash.
4. Prevent the added Moonlight from brightening daytime scenes or scenes where the Moon is below the horizon. Preserve cloud occlusion and the existing new-Moon glow cutoff.

### Invariants and exclusions

- Do not change First City rendering, Moon geometry or size, phase calculations, weather facts, timeline behavior, solar lighting, or scene layout.
- Do not introduce a broad night-sky brightness change or a flat white Moon disk; do not raise the dark-side level.
- Do not add or run automated tests. The plan does not authorize them.
- Do not commit, push, or publish. Publication requires its separate owner gate bound to the exact candidate and destination.

### Acceptance and authorized verification

- Capture a before/after comparison of the same Urban Park state at Wed Dec 16, 7:12 PM on Pixel `8AKY0M32X`.
- Capture the installed Urban Park scene across all eight canonical phases using suitable nighttime/elevation states where available. Confirm waxing/waning orientation and terminator, increased reflected-side brightness, preserved shadow and surface texture, and a stronger local sky effect.
- Inspect representative intermediate phases for a continuous transition.
- Confirm daylight and below-horizon states receive no added Moonlight, cloud occlusion remains effective, and the existing new-Moon glow cutoff remains intact.
- Run the deterministic lunar artwork generation/check workflow, then build and install the app on the connected Pixel and capture full-resolution installed evidence.
- Record the exact command and actual pass, fail, or not-run result for each authorized verification step. Do not run automated tests.

### Evidence and later gate

Store cycle evidence under `.codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/`. Gate 2 documentation will describe actual behavior and installed results using behavior and UI artwork packages derived from that evidence. Owner approval of the complete documentation package is required before publication preparation. The current Gate 1 approval does not authorize commit or push.

### Technical starting points

- `scripts/lunar_artwork.py` and `artwork/lunar/SOURCE.md` — deterministic artwork derivation.
- `app/src/main/java/com/oxygen/weather/timeline/ui/LunarPhaseBitmapRenderer.kt` — loads the neutral Moon master and renders phases.
- `app/src/main/java/com/oxygen/weather/timeline/ui/AtmosphericScene.kt` — shared Moon paths, Urban Park Moonlight, selected-time Moon draw call, and cloud/scene layer order.
- `app/src/main/res/drawable-nodpi/moon_surface_neutral.png` — current neutral master.
- `artwork/lunar/phase-reference-sheet.png` — existing eight-phase reference.
