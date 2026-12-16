# Cycle plan — 213-mr4-location-search-park-background

State: CLOSED
Plan maturity: FINAL
Cycle ID: `213-mr4-location-search-park-background`
Roadmap items: MR.4
Objective: Use Urban Park skyline and landscape artwork behind the existing location-search interface

## Cycle roster and approval records

The three_gate profile binds Gate 1 to this plan, records boards after implementation at Gate 2, and binds publication at Gate 3. It does not require board inputs to draft or approve a plan.

<!-- cycle-manifest:start -->
```json
{
  "schema_version": 2,
  "workflow_profile": "three_gate",
  "cycle_id": "213-mr4-location-search-park-background",
  "plan_maturity": "FINAL",
  "active_slice": null,
  "slices": [
    {
      "id": "MR.4",
      "depends_on": [
        "MR.3"
      ],
      "status": "DONE",
      "exit": "On the installed app, the location selector shows the Urban Park skyline and landscape behind its existing interface. The title, selected place, query field, status/results, and actions remain readable and in their current layout. A focused installed search interaction still reaches results/status without disturbing existing selector behavior.",
      "outcome": "The installed selector now uses the existing Urban Park skyline and landscape artwork behind its unchanged interface. The focused Chicago search displayed 10 results; backing out returned to Urban Park with Florence still selected and no result saved.",
      "evidence": [
        ".codex/test-artifacts/213-mr4-location-search-park-background/README.md",
        ".codex/test-artifacts/213-mr4-location-search-park-background/after-selector-keyboard.png",
        ".codex/test-artifacts/213-mr4-location-search-park-background/after-search-submitted.png",
        ".codex/test-artifacts/213-mr4-location-search-park-background/after-main-return.png",
        "app/src/main/java/com/oxygen/weather/timeline/ui/LocationSelectorPanel.kt"
      ],
      "ui_artwork_required": true
    }
  ],
  "approvals": {
    "plan": {
      "status": "approved",
      "approved_by": "owner",
      "approved_on": "2026-12-15",
      "sha256": "5fef764eabcbd6e53057caebaa70c282a732be8c3479ec0f37e25a27fbe37628",
      "rejections": []
    },
    "boards": {
      "ui_artwork_required": true,
      "behavior": {
        "path": ".codex/concepts/MR.4-location-search-park-background-behavior-board.dot",
        "approved": true,
        "status": "approved",
        "approved_by": "owner",
        "approved_on": "2026-12-15",
        "artifacts": [
          {
            "path": ".codex/concepts/MR.4-location-search-park-background-behavior-board.dot",
            "sha256": "27befa62cdd414572ad24660b9290c8ce836fccebc12b51097ce998344ced572"
          },
          {
            "path": ".codex/concepts/MR.4-location-search-park-background-behavior-board.svg",
            "sha256": "754f683b701dae4a62d374c7b61b4733945d924898f658e3e6f02294949791bb"
          },
          {
            "path": ".codex/concepts/MR.4-location-search-park-background-behavior-board.png",
            "sha256": "0a543ce99c20996308e5a27179541ea30907e77c7830fb1c0b6b73f6ca2660b3"
          },
          {
            "path": ".codex/concepts/MR.4-location-search-park-background-behavior-contract.md",
            "sha256": "30e7a4dbd7cedad32fe49d185030b34cdc4440626ddda309cfdec8e3d95ce0ef"
          }
        ],
        "rejections": []
      },
      "ui_artwork": {
        "path": ".codex/concepts/MR.4-location-search-park-background-ui-artwork-board.svg",
        "approved": true,
        "status": "approved",
        "approved_by": "owner",
        "approved_on": "2026-12-15",
        "artifacts": [
          {
            "path": ".codex/concepts/MR.4-location-search-park-background-ui-artwork-board.svg",
            "sha256": "1f1e1c5203df8b045374bf03069f58c3e3edac84fdbee7fb0d21d5f7193522c7"
          },
          {
            "path": ".codex/concepts/MR.4-location-search-park-background-ui-artwork-board.png",
            "sha256": "9ee36ef591a0e65627024a67deec7fcb07c5e09862f16afbe2b498c899f9edf7"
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
    "closed_on": "2026-12-15",
    "summary": "Prepared MR.4 closeout after a passing installed debug build and focused search interaction. Both behavior and UI documentation packages have Gate 2 owner approval. Gate 3 publication remains pending.",
    "verification": [
      "PASS — python3 scripts/dev.py run --serial 8AKY0M32X (debug build, install, launch; BUILD SUCCESSFUL).",
      "PASS — connected Pixel 3 XL showed the Urban Park skyline and landscape behind the location selector with existing layout and controls readable.",
      "PASS — typed Chicago and submitted; 10 results and actions were shown; backing out returned to the main view without saving a result.",
      "PASS — git diff --check.",
      "NOT RUN — automated tests, per approved scope."
    ],
    "evidence_directory": ".codex/test-artifacts/213-mr4-location-search-park-background/"
  }
}
```
<!-- cycle-manifest:end -->

## Workflow checkpoint

Update this record at every stage boundary. Keep its next-stage read set exact.

<!-- cycle-checkpoint:start -->
```json
{
  "cycle_id": "213-mr4-location-search-park-background",
  "slice_ids": [
    "MR.4"
  ],
  "stage": "PUBLISH",
  "prior_cycle_state": "ACTIVE",
  "accepted_boards": [
    ".codex/concepts/MR.4-location-search-park-background-behavior-board.dot",
    ".codex/concepts/MR.4-location-search-park-background-behavior-board.svg",
    ".codex/concepts/MR.4-location-search-park-background-behavior-board.png",
    ".codex/concepts/MR.4-location-search-park-background-behavior-contract.md",
    ".codex/concepts/MR.4-location-search-park-background-ui-artwork-board.svg",
    ".codex/concepts/MR.4-location-search-park-background-ui-artwork-board.png"
  ],
  "completed_gates": [
    "gate1_plan_approved",
    "gate2_documentation_prepared",
    "gate2_behavior_approved",
    "gate2_ui_artwork_approved",
    "gate2_documentation_approved"
  ],
  "decisions": [
    "Owner approved the bounded MR.4 plan and proposed verification in chat on 2026-12-15.",
    "Owner approved both boards in chat on 2026-12-15."
  ],
  "open_questions": [],
  "completed_outputs": [
    "Finalized MR.4 scope, acceptance, and verification for Gate 1 review.",
    "Recorded Gate 1 plan approval.",
    "Confirmed three_gate planning does not require pre-implementation boards.",
    "Draft plan matches owner-approved MR.4 scope; automated tests and publication remain unauthorized.",
    "Final Gate 1 plan presented and approved by owner in chat on 2026-12-15.",
    "Activated MR.4 after Gate 1.",
    "Debug build/install and focused Pixel review passed; actual behavior and rendered UI documentation package prepared with fingerprints.",
    "Recorded Gate 2 behavior approval.",
    "Recorded Gate 2 ui_artwork approval.",
    "Owner approved both Gate 2 documentation packages in chat on 2026-12-15; exact artifact fingerprints are recorded in the cycle plan.",
    "Installed implementation and focused interaction evidence are indexed in the cycle README.",
    "Closed slice MR.4 as DONE.",
    "Cycle closeout summary and verification archived."
  ],
  "evidence": [
    ".codex/test-artifacts/213-mr4-location-search-park-background/before-main.png",
    ".codex/test-artifacts/213-mr4-location-search-park-background/before-selector.png",
    ".codex/test-artifacts/213-mr4-location-search-park-background/README.md",
    ".codex/concepts/MR.4-location-search-park-background-behavior-board.png",
    ".codex/concepts/MR.4-location-search-park-background-ui-artwork-board.png",
    ".codex/test-artifacts/213-mr4-location-search-park-background/after-selector-keyboard.png",
    ".codex/test-artifacts/213-mr4-location-search-park-background/after-search-submitted.png",
    ".codex/test-artifacts/213-mr4-location-search-park-background/after-main-return.png",
    "app/src/main/java/com/oxygen/weather/timeline/ui/LocationSelectorPanel.kt",
    ".codex/history/213-mr4-location-search-park-background.md"
  ],
  "next_stage_read_set": [
    ".codex/current.md",
    ".codex/plans/213-mr4-location-search-park-background.md",
    "docs/ROADMAP.md"
  ],
  "next_action": "Record the verified closeout and publication outcome."
}
```
<!-- cycle-checkpoint:end -->

## Objective, scope, invariants, verification, and evidence

### Approved objective and scope

Use the existing `urban_park_background.png`, whose artwork already combines the Urban Park skyline and landscape, as the full-screen location selector backdrop in `LocationSelectorPanel.kt`. Preserve the current screen structure, status bar/nav bar handling, layout spacers, selected-place and focused-result text, single rail, search field, status/error controls, keyboard behavior, and all existing actions. Retain the existing legibility overlay and decorative cloud shape; tune only the gradient opacity/color if installed review shows the artwork is obscured or text contrast is insufficient. Do not add the Park middleground/foreground sign or other scene objects, new artwork, or functionality.

The owner approved this exact bounded scope and proposed verification in chat on 2026-12-15. MR.3 is DONE and is MR.4's only dependency. MR.4 is the sole NEXT slice for this cycle.

### Invariants and exclusions

- The background is decorative and does not intercept interaction or accessibility semantics.
- Existing selector content, hit targets, focus, keyboard, result/status states, and saved-place interactions remain unchanged.
- No main-view scene changes, data/provider changes, search behavior changes, settings changes, or broad system/accessibility matrix are included.
- Automated tests are not authorized. Gate 3 publication is not authorized.

### Verification and evidence

Authorized verification: capture installed before/after selector and main-view states on the connected Pixel 3 XL; build and install the debug app; inspect the selector's title, selected place, query field, results/status, actions, contrast, and layout; perform one focused search interaction and confirm result/status presentation; capture after states. Record exact commands and observed pass/fail/not-run results. No automated tests.

Evidence target: `.codex/test-artifacts/213-mr4-location-search-park-background/`, indexed by its README and the cycle history. Installed captures must come from the actual connected device.

### Gate status and requested outcomes

Gate 1 plan approval: approved by the owner in chat on 2026-12-15. Record this approval against the exact plan fingerprint before activation. Gate 2 remains pending until the implementation, verification, and actual-behavior documentation package are complete and presented to the owner. Gate 3 publication approval is not part of this authorization.
