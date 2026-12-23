# Cycle plan — 230-ox-atm5-installed-evidence-closeout

State: CLOSED
Plan maturity: FINAL
Cycle ID: `230-ox-atm5-installed-evidence-closeout`
Roadmap items: OX-ATM.5
Objective: Resolve the OX-ATM.5 installed visual evidence blocker for the already published implementation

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
  "cycle_id": "230-ox-atm5-installed-evidence-closeout",
  "plan_maturity": "FINAL",
  "active_slice": null,
  "slices": [
    {
      "id": "OX-ATM.5",
      "depends_on": [
        "OX-ATM.4"
      ],
      "status": "DONE",
      "exit": "The already published OX-ATM.5 implementation is documented with final-build Pixel 3 XL installed evidence for supported rain and snow, plus verified dry and unknown no-field states from the existing labeled canonical replay paths. Each capture is bound to its selected instant, replay dataset, semantic state, device, and installed build. Evidence and the updated behavior/UI boards make FAR/NEAR placement and the no-field states reviewable. No production source or test changes are made.",
      "outcome": "Published OX-ATM.5 behavior is now documented and verified with final-source installed rain and snow replays plus SG4 dry-tie and missing-midpoint states; documentation is Gate 2 approved. Publication remains pending Gate 3.",
      "evidence": [
        ".codex/test-artifacts/230-ox-atm5-installed-evidence-closeout/README.md",
        ".codex/test-artifacts/230-ox-atm5-installed-evidence-closeout/behavior-board.png",
        ".codex/test-artifacts/230-ox-atm5-installed-evidence-closeout/ui-artwork-board.png",
        ".codex/test-artifacts/230-ox-atm5-installed-evidence-closeout/rain.png",
        ".codex/test-artifacts/230-ox-atm5-installed-evidence-closeout/snow.png",
        ".codex/test-artifacts/230-ox-atm5-installed-evidence-closeout/dry.png",
        ".codex/test-artifacts/230-ox-atm5-installed-evidence-closeout/unknown.png"
      ],
      "ui_artwork_required": true
    }
  ],
  "approvals": {
    "plan": {
      "status": "approved",
      "approved_by": "owner",
      "approved_on": "2026-12-23",
      "sha256": "c61148850a70871766399887c43acd8aa55b54e8cabbc27f6faff7b3922275b7",
      "rejections": []
    },
    "boards": {
      "ui_artwork_required": true,
      "behavior": {
        "path": ".codex/test-artifacts/230-ox-atm5-installed-evidence-closeout/README.md",
        "approved": true,
        "status": "approved",
        "approved_by": "owner",
        "approved_on": "2026-12-23",
        "artifacts": [
          {
            "path": ".codex/test-artifacts/230-ox-atm5-installed-evidence-closeout/README.md",
            "sha256": "ba1ca2c480ed50cf4b58f42a3084ed2c0a6d01e316a8e9988858d797309cbee8"
          },
          {
            "path": ".codex/test-artifacts/230-ox-atm5-installed-evidence-closeout/behavior-board.md",
            "sha256": "b4510fd824f2eba5178c7fabbb5ec833bb65a92c75d80a1c5a0650a1544e9af5"
          },
          {
            "path": ".codex/test-artifacts/230-ox-atm5-installed-evidence-closeout/behavior-board.svg",
            "sha256": "783388190b34ad8ec1a267e66a8efde2b8b1352f44098d2850f0f49d9d28e879"
          },
          {
            "path": ".codex/test-artifacts/230-ox-atm5-installed-evidence-closeout/behavior-board.png",
            "sha256": "627c46541d97438123dc5b6842a2dd6954f04cbadf27f647c832165365716bab"
          }
        ],
        "rejections": []
      },
      "ui_artwork": {
        "path": ".codex/test-artifacts/230-ox-atm5-installed-evidence-closeout/README.md",
        "approved": true,
        "status": "approved",
        "approved_by": "owner",
        "approved_on": "2026-12-23",
        "artifacts": [
          {
            "path": ".codex/test-artifacts/230-ox-atm5-installed-evidence-closeout/README.md",
            "sha256": "ba1ca2c480ed50cf4b58f42a3084ed2c0a6d01e316a8e9988858d797309cbee8"
          },
          {
            "path": ".codex/test-artifacts/230-ox-atm5-installed-evidence-closeout/ui-artwork-board.md",
            "sha256": "2920a95640214c04e1fd9b5ac5692bd10c599ed4c54cde4bdeef80ec91b1c84e"
          },
          {
            "path": ".codex/test-artifacts/230-ox-atm5-installed-evidence-closeout/ui-artwork-board.svg",
            "sha256": "7903669da2b620f24ff971f8f662b8fe3dc7e4d9562529acb57ed7836874e339"
          },
          {
            "path": ".codex/test-artifacts/230-ox-atm5-installed-evidence-closeout/ui-artwork-board.png",
            "sha256": "989f2e1220719e5725704118a6aeb5b3f8ce58e74fe85201b17aa4f2f9a2aebb"
          },
          {
            "path": ".codex/test-artifacts/230-ox-atm5-installed-evidence-closeout/rain.png",
            "sha256": "a758614b05598d4cd0fda034bf6396fb79e8b945f8ceb9ae36f7191026617b3b"
          },
          {
            "path": ".codex/test-artifacts/230-ox-atm5-installed-evidence-closeout/rain-ui.xml",
            "sha256": "ca12446a9c58d234eabd0fe3793a870ea8c04fe1ce455622b5e5dbc16f398223"
          },
          {
            "path": ".codex/test-artifacts/230-ox-atm5-installed-evidence-closeout/rain.json",
            "sha256": "e86c634ce77bc7c23d35cafdf2243e148b77c6fcd8cacbe024e3be81f7b0446e"
          },
          {
            "path": ".codex/test-artifacts/230-ox-atm5-installed-evidence-closeout/snow.png",
            "sha256": "ca320bf26a80f5bbfb51d13b8e039eb16015acaba610579ad30a86dc62c8b758"
          },
          {
            "path": ".codex/test-artifacts/230-ox-atm5-installed-evidence-closeout/snow-ui.xml",
            "sha256": "4de39a89dc6ad9f7209472661797bed56b370e58b7a8439f889f5ce056faf330"
          },
          {
            "path": ".codex/test-artifacts/230-ox-atm5-installed-evidence-closeout/snow.json",
            "sha256": "5d2ec81bfe2e4aeb01253b422ff0d9cee4dd62990a1dbb97e069464d2887a176"
          },
          {
            "path": ".codex/test-artifacts/230-ox-atm5-installed-evidence-closeout/dry.png",
            "sha256": "fd002498c16e895d37cda42bf653acb9164a74dd4a01e3fa825709a2014fe96f"
          },
          {
            "path": ".codex/test-artifacts/230-ox-atm5-installed-evidence-closeout/dry-ui.xml",
            "sha256": "d0bfb97afbd8a7e223aea20599a3814597b17a0bdb7536776d51ced9fe72aeba"
          },
          {
            "path": ".codex/test-artifacts/230-ox-atm5-installed-evidence-closeout/dry.json",
            "sha256": "ac684c0ca8cf6d9f0f9221b022c890fcdab31cde7799c0f1a2e449671129eda7"
          },
          {
            "path": ".codex/test-artifacts/230-ox-atm5-installed-evidence-closeout/unknown.png",
            "sha256": "5f7665f2b07edb7ae5ebe2e9173ed4184f32b0ae5423daf13e7384f33a7cbe31"
          },
          {
            "path": ".codex/test-artifacts/230-ox-atm5-installed-evidence-closeout/unknown-ui.xml",
            "sha256": "22a9b8fe86f129f4dcac00ae2834e39e92efc033b9a09622a11b5d1078438726"
          },
          {
            "path": ".codex/test-artifacts/230-ox-atm5-installed-evidence-closeout/unknown.json",
            "sha256": "7c5138ce40c5e7a42ab6126d847239444ed2b79d2d83c7fed6bf0ccecf5e73dc"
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
    "summary": "Cycle 230 resolved the OX-ATM.5 installed-evidence blocker for the already published implementation. Four final-source Pixel 3 XL REPLAY states were independently verified and documented: typed rain and snow, the SG4 19:30 tie with 0% precipitation and the observed Fog label, and the SG4 11:30 missing midpoint with selected hour unavailable. The owner approved the complete Gate 2 evidence note and both boards. No production source or tests changed. Gate 3 publication is pending owner approval of the exact candidate.",
    "verification": [
      "PASS — python -B scripts/dev.py build (published-source debug build).",
      "PASS — python -B scripts/dev.py run --serial 8AKY0M32X (Pixel 3 XL install and launch).",
      "PASS — rain, snow, dry tie, and unknown midpoint screenshots matched to accessibility hierarchy and replay fixture source.",
      "PASS — rsvg-convert rendered both boards; both were displayed using feh on :0.",
      "PASS — git diff --check and python -B scripts/dev.py workflow.",
      "NOT RUN — automated tests in cycle 230, per approved plan; cycle 229 focused test recorded PASS (3 tests)."
    ],
    "evidence_directory": ".codex/test-artifacts/230-ox-atm5-installed-evidence-closeout/"
  }
}
```
<!-- cycle-manifest:end -->

## Workflow checkpoint

Update this record at every stage boundary. Keep its next-stage read set exact.

<!-- cycle-checkpoint:start -->
```json
{
  "cycle_id": "230-ox-atm5-installed-evidence-closeout",
  "slice_ids": [
    "OX-ATM.5"
  ],
  "stage": "PUBLISH",
  "prior_cycle_state": "ACTIVE",
  "accepted_boards": [
    ".codex/test-artifacts/230-ox-atm5-installed-evidence-closeout/README.md",
    ".codex/test-artifacts/230-ox-atm5-installed-evidence-closeout/behavior-board.md",
    ".codex/test-artifacts/230-ox-atm5-installed-evidence-closeout/behavior-board.svg",
    ".codex/test-artifacts/230-ox-atm5-installed-evidence-closeout/behavior-board.png",
    ".codex/test-artifacts/230-ox-atm5-installed-evidence-closeout/ui-artwork-board.md",
    ".codex/test-artifacts/230-ox-atm5-installed-evidence-closeout/ui-artwork-board.svg",
    ".codex/test-artifacts/230-ox-atm5-installed-evidence-closeout/ui-artwork-board.png",
    ".codex/test-artifacts/230-ox-atm5-installed-evidence-closeout/rain.png",
    ".codex/test-artifacts/230-ox-atm5-installed-evidence-closeout/rain-ui.xml",
    ".codex/test-artifacts/230-ox-atm5-installed-evidence-closeout/rain.json",
    ".codex/test-artifacts/230-ox-atm5-installed-evidence-closeout/snow.png",
    ".codex/test-artifacts/230-ox-atm5-installed-evidence-closeout/snow-ui.xml",
    ".codex/test-artifacts/230-ox-atm5-installed-evidence-closeout/snow.json",
    ".codex/test-artifacts/230-ox-atm5-installed-evidence-closeout/dry.png",
    ".codex/test-artifacts/230-ox-atm5-installed-evidence-closeout/dry-ui.xml",
    ".codex/test-artifacts/230-ox-atm5-installed-evidence-closeout/dry.json",
    ".codex/test-artifacts/230-ox-atm5-installed-evidence-closeout/unknown.png",
    ".codex/test-artifacts/230-ox-atm5-installed-evidence-closeout/unknown-ui.xml",
    ".codex/test-artifacts/230-ox-atm5-installed-evidence-closeout/unknown.json"
  ],
  "completed_gates": [
    "gate1_plan_approved",
    "gate2_behavior_approved",
    "gate2_ui_artwork_approved"
  ],
  "decisions": [
    "Owner approved the complete cycle 230 evidence note, behavior board, and UI-artwork board on 2026-12-23."
  ],
  "open_questions": [],
  "completed_outputs": [
    "Evidence remediation objective, existing labeled replay conditions, exclusions, and evidence targets defined.",
    "Gate 1 plan is complete and ready for review.",
    "Plan reviewed against source plan acceptance and debug replay fixture facts.",
    "Recorded Gate 1 plan approval.",
    "Activated OX-ATM.5 after Gate 1.",
    ".codex/test-artifacts/230-ox-atm5-installed-evidence-closeout/README.md: installed evidence note with four state/source/device records",
    ".codex/test-artifacts/230-ox-atm5-installed-evidence-closeout/behavior-board.md, behavior-board.svg, behavior-board.png",
    ".codex/test-artifacts/230-ox-atm5-installed-evidence-closeout/ui-artwork-board.md, ui-artwork-board.svg, ui-artwork-board.png",
    "Four Pixel 3 XL installed screenshots with matching accessibility hierarchies and JSON metadata sidecars",
    "Recorded Gate 2 behavior approval.",
    "Recorded Gate 2 ui_artwork approval.",
    "Owner approved both Gate 2 documentation packages for OX-ATM.5 on 2026-12-23; artifact fingerprints recorded in cycle manifest.",
    "Closed slice OX-ATM.5 as DONE.",
    "Cycle closeout summary and verification archived."
  ],
  "evidence": [
    "PASS — python -B scripts/dev.py build (published-source debug build)",
    "PASS — python -B scripts/dev.py run --serial 8AKY0M32X (Pixel 3 XL install and launch)",
    "PASS — four requested installed replay states captured and independently checked against Android accessibility hierarchies and fixture source",
    "PASS — rsvg-convert rendered both editable SVG boards; displayed on :0 with feh",
    "PASS — git diff --check",
    "NOT RUN — automated tests in cycle 230 (per approved evidence-only plan); cycle 229 focused test was recorded PASS (3 tests)",
    ".codex/test-artifacts/230-ox-atm5-installed-evidence-closeout/README.md",
    ".codex/test-artifacts/230-ox-atm5-installed-evidence-closeout/behavior-board.png",
    ".codex/test-artifacts/230-ox-atm5-installed-evidence-closeout/ui-artwork-board.png",
    ".codex/test-artifacts/230-ox-atm5-installed-evidence-closeout/rain.png",
    ".codex/test-artifacts/230-ox-atm5-installed-evidence-closeout/snow.png",
    ".codex/test-artifacts/230-ox-atm5-installed-evidence-closeout/dry.png",
    ".codex/test-artifacts/230-ox-atm5-installed-evidence-closeout/unknown.png",
    ".codex/history/230-ox-atm5-installed-evidence-closeout.md"
  ],
  "next_stage_read_set": [
    ".codex/current.md",
    ".codex/plans/230-ox-atm5-installed-evidence-closeout.md",
    "docs/ROADMAP.md"
  ],
  "next_action": "Record the verified closeout and publication outcome."
}
```
<!-- cycle-checkpoint:end -->

## Objective, scope, invariants, verification, and evidence

### Objective

Resolve the one remaining OX-ATM.5 blocker: final-build installed visual evidence. The production implementation is already published in `f1d438949c61e56658dcc992e0e2ba5985026e40`; this cycle does not alter it.

### Scope

- Build and install the published debug app on Pixel 3 XL serial `8AKY0M32X`.
- Use the existing debug catalog activity and its existing labeled replay datasets, which activate the normal catalog and Park rendering path:
  - `sg11-rain-ice-typed-v2`, select the typed `RAIN` event at 2026-10-28 09:00 America/Chicago (`2026-10-28T14:00:00Z`).
  - `sg11-snow-mixed-typed-v2`, select the typed `SNOW` event at 2026-10-28 09:00 America/Chicago (`2026-10-28T14:00:00Z`).
  - `sg4-canonical-gaps-v8`, capture the 2026-10-15 19:30 America/Chicago clear/rain tie (earlier clear value wins) and the 2026-10-15 11:30 America/Chicago missing-midpoint case. Record exact selected instant and support/source facts for each.
- Save original installed screenshots, accessibility hierarchy captures, and sidecar metadata under `.codex/test-artifacts/230-ox-atm5-installed-evidence-closeout/`. Verify the visible selected instant and type/state against the replay ID, selected instant, accessibility output, and the existing fixture source before labeling any capture.
- Update the evidence README and editable/rendered behavior and UI-artwork boards using only captured installed results and source-derived facts. Preserve explicit labels that the states come from existing debug replay fixtures.
- Recheck the approved OX-ATM.5 focused-test result as prior verification only; do not alter test sources or run additional automated tests in this evidence-only cycle.

### Exclusions and invariants

- No production or debug application source changes, new fixtures, new tests, test-source edits, UI changes, semantic weather changes, or changes to the published commit.
- Do not use `MainActivity` illustrative preview extras as evidence. Captures must use the existing canonical replay activation path.
- Do not infer a type from probability, precipitation chance, or a guessed screen. If a requested state cannot be activated and independently verified through the existing replay path, record the failure and leave the slice blocked; do not expand this cycle to add fixtures or code.
- Keep the Gate 1 plan approval and prior published cycle/history immutable. This is a new cycle for the same stable roadmap slice.
- No commit or push during this cycle. Stop after Gate 2 documentation approval and at Gate 3 preparation.

### Acceptance and verification

1. Final debug app built from the published source commit is installed on the review Pixel 3 XL.
2. Rain and snow are separately activated from their existing typed replay datasets. The capture sidecars record dataset ID, exact selected instant, typed condition/event and source code/description when supplied, device serial/model, Android build fingerprint, and app build identity. Accessibility hierarchy output independently confirms the displayed state and selected time.
3. Clear/dry and unknown/no-data replay instants are separately captured where exposed by the existing canonical gap dataset. Metadata records the actual condition and support state; no precipitation field is visible in either state.
4. Raw captures and metadata are retained unchanged. Near/far annotations are outside the product image. The board identifies replay data as labeled debug evidence, not live provider output.
5. Updated evidence note and both boards accurately document results, source-derived fallback behavior, and any limits. No test command is run in this cycle; the prior focused three-test pass remains recorded in cycle 229.
6. Gate 2 packages are visually reviewed on display `:0`. Stop before Gate 3 approval; publication is not authorized by this plan.

### Gate 1 approval basis

This evidence-only plan follows the owner-approved OX-ATM.5 source plan and the owner's 2026-12-23 direction to resolve all blockers, keep to the specified changes, complete Gates 1 and 2, and stop at Gate 3 approval. It authorizes only installation/capture and evidence/board documentation described above.

## Post-publication reconciliation (2026-12-23)

This note was added after the cycle checkpoint to reconcile the final repository status. Gate 2 documentation was owner-approved. Gate 3 was approved and published as `0c522297fa0419ee6d80239bb47ae72d85c56dd5` on `origin/main`. The approval snapshot above records the candidate state at the earlier checkpoint; publication is verified in `.codex/approvals/230-ox-atm5-installed-evidence-closeout-publication.json`.
