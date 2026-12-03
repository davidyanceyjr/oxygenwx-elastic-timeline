# Cycle plan — 194-urban-park-inscription-style

State: CLOSED
Plan maturity: FINAL
Cycle ID: `194-urban-park-inscription-style`
Roadmap items: OX-125
Objective: Refine the selected-location inscription on the Urban Park water tower using decorative legible typography and warm umber ink

## Cycle roster and board approvals

Edit the structured roster below. Record each slice's dependency order, concrete exit,
approved behavior board, and UI artwork applicability/approval before finalizing.
The activation command rejects incomplete or unapproved records.

<!-- cycle-manifest:start -->
```json
{
  "schema_version": 1,
  "cycle_id": "194-urban-park-inscription-style",
  "plan_maturity": "FINAL",
  "active_slice": null,
  "slices": [
    {
      "id": "OX-125",
      "depends_on": [
        "OX-123"
      ],
      "status": "DONE",
      "exit": "Installed Pixel 3 XL evidence shows Florence, Winston-Salem, and San Cristóbal de La Laguna legibly contained on the tower band in the approved umber Lora treatment. Tapping the inscription opens the location selector. A focused timeline scrub changes the selected instant and updates the wall reader. Evidence records the device and checked states.",
      "boards": {
        "behavior": {
          "path": ".codex/concepts/OX-125-urban-park-inscription-style/behavior.dot",
          "approved": true,
          "approved_by": "Product owner",
          "approved_on": "2026-12-03",
          "artifacts": [
            {
              "path": ".codex/concepts/OX-125-urban-park-inscription-style/behavior.dot",
              "sha256": "10f19b7517e73c76ae6b3eefb0d799a31b5152abb90eb6cf1d7ce698a175fa0f"
            },
            {
              "path": ".codex/concepts/OX-125-urban-park-inscription-style/behavior.svg",
              "sha256": "f546273c4fe47f236fa0db5be918c29b9da35bc2d46aa4ee1d9e6b4f74fa027d"
            },
            {
              "path": ".codex/concepts/OX-125-urban-park-inscription-style/behavior.png",
              "sha256": "cfe0ec5986e0ebb6a636557179a9fb763544b11a723b750262e8f6f0ef14d8a7"
            },
            {
              "path": ".codex/concepts/OX-125-urban-park-inscription-style/behavior-contract.md",
              "sha256": "4aec905ae318922ba3b2652b2f53a1d04c0d693a6477273b41e926411437ad88"
            }
          ]
        },
        "ui_artwork": {
          "required": true,
          "path": ".codex/concepts/OX-125-urban-park-inscription-style/ui-artwork.svg",
          "approved": true,
          "approved_by": "Product owner",
          "approved_on": "2026-12-03",
          "artifacts": [
            {
              "path": ".codex/concepts/OX-125-urban-park-inscription-style/ui-artwork.svg",
              "sha256": "9d0b432bd12a4fe436339ccff0aa061aa3bbfbad5ce6636fe28760b441a9f401"
            },
            {
              "path": ".codex/concepts/OX-125-urban-park-inscription-style/ui-artwork.png",
              "sha256": "92b4ca935dfccaf8b4424b21bb8aa0b157189fb83d0d289af9abe8cd74706c52"
            }
          ]
        }
      },
      "outcome": "Installed Pixel 3 XL evidence confirms the Lora Italic inscription in muted umber on the curved ivory tower for Florence, Winston-Salem, and San Cristóbal de La Laguna. The long names fit on one line. Tapping the inscription opens Locations, and a focused timeline swipe updates selected time and wall-reader values.",
      "evidence": [
        ".codex/test-artifacts/194-urban-park-inscription-style/README.md",
        ".codex/test-artifacts/194-urban-park-inscription-style/device-current.png",
        ".codex/test-artifacts/194-urban-park-inscription-style/winston-salem.png",
        ".codex/test-artifacts/194-urban-park-inscription-style/san-cristobal-de-la-laguna.png",
        ".codex/test-artifacts/194-urban-park-inscription-style/selector-after-inscription-tap.png",
        ".codex/test-artifacts/194-urban-park-inscription-style/selected-time-scrub.png"
      ]
    }
  ],
  "closeout": {
    "closed_on": "2026-12-03",
    "summary": "Cycle 194 completed OX-125 after the owner-authorized reverse sequence. The bundled Lora Italic inscription now follows the tower curve and uses warm umber on ivory. Installed Pixel 3 XL screenshots verify Florence, Winston-Salem, San Cristóbal de La Laguna, the selector handoff, and a selected-time scrub that updates the wall reader. Owner approval and fingerprints for both board packages are archived.",
    "verification": [
      "python scripts/dev.py workflow — passed after roadmap outcome update and before close.",
      "python scripts/dev.py run --serial 8AKY0M32X — passed earlier in the implementation pass; built, installed, and launched the app on the connected Pixel 3 XL.",
      "python scripts/dev.py screenshot --serial 8AKY0M32X --output .codex/test-artifacts/194-urban-park-inscription-style/<state>.png — captured and inspected Florence, Winston-Salem, San Cristóbal de La Laguna, selector-after-tap, and selected-time-scrub installed states.",
      "Device UI tree check — Choose location for San Cristóbal de La Laguna appeared on the inscription; after tap, Locations opened with San Cristóbal de La Laguna selected.",
      "Focused timeline swipe on Pixel — selected time changed from Thu Dec 3 around 9:02 PM GMT / 60° Cloudy or overcast to Sat Dec 5 around 3:58 PM GMT / 65° Mostly sunny; wall reader and timeline descriptions updated.",
      "git diff --check — passed before closeout.",
      "Not assessed: RTL, TalkBack, motion settings, other devices, or broad system acceptance."
    ],
    "evidence_directory": ".codex/test-artifacts/194-urban-park-inscription-style/"
  }
}
```
<!-- cycle-manifest:end -->

## Workflow checkpoint

Update this record at every stage boundary. Keep its next-stage read set exact.

<!-- cycle-checkpoint:start -->
```json
{
  "cycle_id": "194-urban-park-inscription-style",
  "slice_ids": [
    "OX-125"
  ],
  "stage": "CLOSEOUT",
  "prior_cycle_state": "ACTIVE",
  "accepted_boards": [
    ".codex/concepts/OX-125-urban-park-inscription-style/behavior.dot",
    ".codex/concepts/OX-125-urban-park-inscription-style/behavior.svg",
    ".codex/concepts/OX-125-urban-park-inscription-style/behavior.png",
    ".codex/concepts/OX-125-urban-park-inscription-style/behavior-contract.md",
    ".codex/concepts/OX-125-urban-park-inscription-style/ui-artwork.svg",
    ".codex/concepts/OX-125-urban-park-inscription-style/ui-artwork.png"
  ],
  "completed_gates": [
    "The owner explicitly approved the implementation stage and requested boards.",
    "OX-125 behavior and UI artwork board packages displayed on X :0 and approved by the product owner on 2026-12-03.",
    "Installed acceptance observed for the scoped OX-125 city-name, selector, and timeline-scrub states on the connected Pixel 3 XL.",
    "OX-125 plan finalized from the approved behavior and UI artwork boards after the authorized reverse implementation sequence.",
    "all_slice_boards_approved",
    "final_plan_reviewed"
  ],
  "decisions": [
    "OX-123 is closed with approved boards for black MULTIPLY serif lettering; OX-125 is a separate refinement for Lora Italic, curved glyphs, long-name fit, and warm umber pigment.",
    "OX-123 remains closed; OX-125 scopes only the inscription's font, color, curve, and long-name fitting.",
    "The behavior package uses Graphviz source and SVG/PNG renders with a behavior contract.",
    "The UI package is an SVG artwork board with a PNG render; Lora text outlines are embedded from the bundled font for faithful review without device captures.",
    "OX-125 behavior board approval refreshed on 2026-12-03.",
    "OX-125 ui_artwork board approval refreshed on 2026-12-03."
  ],
  "open_questions": [],
  "completed_outputs": [
    "OX-125 roadmap entry, dependency, scope, and observable exit recorded; cycle draft shell created.",
    "OX-125 slice intake recorded with OX-123 dependency, scoped exit, implementation authorization, and pending board targets.",
    "Created and rendered the OX-125 behavior and UI artwork boards; product owner approved both complete packages on 2026-12-03.",
    "Recorded owner approval and SHA-256 fingerprints for every behavior and UI artwork package artifact in the OX-125 cycle manifest.",
    "Captured and inspected five installed Pixel 3 XL states for three selected city names, inscription-to-selector action, and selected-time wall-reader update; documented them in the cycle evidence README.",
    "Substantive OX-125 plan drafted from its approved behavior and UI boards, with installed acceptance states and actual Pixel evidence recorded.",
    "Full plan review passed: bounded scope, OX-123 dependency, approved boards and fingerprints, observable exit, authorized build/install and installed-state checks, actual evidence, and explicit limits are recorded.",
    "Activated OX-125 for execution.",
    "Closed slice OX-125 as DONE.",
    "OX-125 exit met on the installed Pixel 3 XL; roadmap status and outcome recorded.",
    "Cycle closeout summary and verification archived."
  ],
  "evidence": [
    "docs/ROADMAP.md",
    ".codex/plans/194-urban-park-inscription-style.md",
    ".codex/concepts/OX-125-urban-park-inscription-style/behavior.dot",
    ".codex/concepts/OX-125-urban-park-inscription-style/behavior.svg",
    ".codex/concepts/OX-125-urban-park-inscription-style/behavior.png",
    ".codex/concepts/OX-125-urban-park-inscription-style/behavior-contract.md",
    ".codex/concepts/OX-125-urban-park-inscription-style/ui-artwork.svg",
    ".codex/concepts/OX-125-urban-park-inscription-style/ui-artwork.png",
    ".codex/test-artifacts/194-urban-park-inscription-style/README.md",
    ".codex/test-artifacts/194-urban-park-inscription-style/device-current.png",
    ".codex/test-artifacts/194-urban-park-inscription-style/winston-salem.png",
    ".codex/test-artifacts/194-urban-park-inscription-style/san-cristobal-de-la-laguna.png",
    ".codex/test-artifacts/194-urban-park-inscription-style/selector-after-inscription-tap.png",
    ".codex/test-artifacts/194-urban-park-inscription-style/selected-time-scrub.png",
    ".codex/history/194-urban-park-inscription-style.md"
  ],
  "next_stage_read_set": [
    ".codex/plans/194-urban-park-inscription-style.md",
    "docs/ROADMAP.md",
    ".codex/test-artifacts/194-urban-park-inscription-style/README.md"
  ],
  "next_action": "Close cycle 194 with the OX-125 outcome, exact verification commands, installed evidence paths, and acceptance limits."
}
```
<!-- cycle-checkpoint:end -->

## Objective, scope, invariants, verification, and evidence

### Objective and scope

Refine the selected-location inscription on the Urban Park water tower with the bundled Lora Italic typeface, a shallow upward bend that follows the tank curve, and muted umber pigment (`#5B493A`) using normal compositing. Fit normalized city names as one centered line by reducing text size from 108 px to 20 px, then allow horizontal compression down to the existing `.72f` bound. Keep the existing Middleground tank geometry, selected-name source, accessible action, and scene layering. The product owner authorized the reverse sequence: implementation and device build/install preceded board creation and approval. This plan records the bounded work and installed acceptance after those steps; it does not claim a pre-implementation plan review.

### Invariants and exclusions

- Preserve the OX-123 tower location, projection, clipping, selected-location behavior, and selector flow.
- Preserve forecast facts, wall-reader data, selected-time authority, timeline gestures, and all other worlds.
- Keep third-party font licensing notices and bundled OFL license text.
- Do not reopen OX-123 or rewrite its approved board package.
- No broad RTL, TalkBack, or system/environment matrix.

### Acceptance and verification

- Installed Urban Park on the connected Pixel 3 XL; checked Florence, Winston-Salem, and San Cristóbal de La Laguna on the tower band.
- Confirmed the label's selected-location accessibility action opens Locations.
- Performed a focused horizontal swipe in the timeline and confirmed the selected instant and wall-reader facts changed.
- `python scripts/dev.py run --serial 8AKY0M32X` — passed earlier in the implementation pass; installed and launched the app.
- `python scripts/dev.py screenshot --serial 8AKY0M32X --output <path>` — captured the five installed states retained under the cycle evidence directory.
- No additional tests are required for this design slice. The owner authorized the earlier implementation test/build/install workflow; this evidence pass checks only the scoped installed states.

### Evidence and limits

Evidence is recorded in `.codex/test-artifacts/194-urban-park-inscription-style/README.md` and the five screenshots listed in the slice manifest. Pixel 3 XL portrait states were inspected at 1440 × 2733. The timeline swipe changed the selected display from Thursday, December 3 at about 9:02 PM GMT (60°, Cloudy or overcast) to Saturday, December 5 at about 3:58 PM GMT (65°, Mostly sunny). The selector tree exposed the selected San Cristóbal de La Laguna entry after tapping the inscription.

RTL, TalkBack, motion settings, other devices, and broad system acceptance were not assessed. Device screenshots remain locally under `.codex/test-artifacts/194-urban-park-inscription-style/`; repository policy gitignores `.codex/test-artifacts/*`.

### Board relationship

The behavior board defines the selected-location-to-inscription rendering contract and preserves the existing selector and scene behavior. The UI artwork board shows short and long city-name states with Lora Italic umber lettering on the curved ivory tank. The product owner approved both packages on 2026-12-03; their complete artifact fingerprints are recorded in the cycle manifest. Installed evidence matches the board for the three checked city names.

### Slice board paths

- Behavior: `.codex/concepts/OX-125-urban-park-inscription-style/behavior.dot`, with SVG/PNG renders and `behavior-contract.md`.
- UI artwork: `.codex/concepts/OX-125-urban-park-inscription-style/ui-artwork.svg`, with PNG render.
