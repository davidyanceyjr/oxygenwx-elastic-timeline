# Cycle plan — 189-ox120-park-mural-reader-hierarchy

State: CLOSED
Plan maturity: FINAL
Cycle ID: `189-ox120-park-mural-reader-hierarchy`
Roadmap items: OX-120
Objective: Refine the Urban Park mural reader hierarchy within the blue wall

## Cycle roster and board approvals

The structured roster records OX-120's dependency, observable exit, and approval
for both required board packages. The cycle remains PLANNED until activation.

<!-- cycle-manifest:start -->
```json
{
  "schema_version": 1,
  "cycle_id": "189-ox120-park-mural-reader-hierarchy",
  "plan_maturity": "FINAL",
  "active_slice": null,
  "slices": [
    {
      "id": "OX-120",
      "depends_on": [
        "OX-119"
      ],
      "status": "DONE",
      "exit": "Installed Urban Park captures show the temperature, icon, and description contained within the blue masonry, with the confirmed 60:30:10 relative visual prominence. Against the current OX-119 temperature display at the same Pixel 3 XL reference viewport, the enlarged temperature is about 3× its current displayed size; the icon is about 34% of the temperature display size (66% smaller, measured against the temperature display). The icon follows the temperature; all three reader elements appear projected in the wall's perspective and follow the horizontal masonry courses, with the description below the pair. A longer supplied description remains complete and readable without obscuring the fixed precipitation marker or neighboring facts. A focused timeline scrub updates all three values from the same authoritative selected instant. Existing unavailable handling, accessible reading, central apparent temperature, Wind chill and other facts, precipitation marker, tower inscription, timeline behavior, and other themes remain intact. The reader stays projected and clipped to the masonry with brick texture visible through its weathered paint; no card, guide, shadow, or overlay keyline is introduced.",
      "boards": {
        "behavior": {
          "path": ".codex/concepts/OX-120-park-mural-reader-hierarchy-behavior-board.dot",
          "approved": true,
          "approved_by": "Product owner",
          "approved_on": "2026-12-01",
          "artifacts": [
            {
              "path": ".codex/concepts/OX-120-park-mural-reader-hierarchy-behavior-board.dot",
              "sha256": "2474fd850deac918f9397d3cfe3f00db76820585934a3049f23f749a0c1dce29"
            },
            {
              "path": ".codex/concepts/OX-120-park-mural-reader-hierarchy-behavior-board.svg",
              "sha256": "4fa9c68e936f4fa9a451ef0c1ca2e4fd86ed61a07be3f3b0cd088fee2f4631af"
            },
            {
              "path": ".codex/concepts/OX-120-park-mural-reader-hierarchy-behavior-board.png",
              "sha256": "169d4269ad7bb72a565325372fc480fc006bb2607b703c3633450ce620587000"
            },
            {
              "path": ".codex/concepts/OX-120-park-mural-reader-hierarchy-behavior-board.md",
              "sha256": "27ec324dcfb41b3e7a7b1c8e937e9c4dc1a019c3a63b8a22ba2590ceb82624ca"
            }
          ]
        },
        "ui_artwork": {
          "required": true,
          "path": ".codex/concepts/OX-120-park-mural-reader-hierarchy-ui-board.svg",
          "approved": true,
          "approved_by": "Product owner",
          "approved_on": "2026-12-01",
          "artifacts": [
            {
              "path": ".codex/concepts/OX-120-park-mural-reader-hierarchy-ui-board.svg",
              "sha256": "632db16672b69a756e42e35006d141e3946540472d23c078e8a1feded0ca2577"
            },
            {
              "path": ".codex/concepts/OX-120-park-mural-reader-hierarchy-ui-board.png",
              "sha256": "49c46daab58f801bd3150632b6e222b111e8d9a027c782f2aaf62899af0ddf74"
            },
            {
              "path": ".codex/concepts/OX-120-park-mural-reader-hierarchy-ui-board.md",
              "sha256": "e60979a11fbb62b996a9d424f067dd891c6564b2eadee6b11acef499674cfebe"
            },
            {
              "path": ".codex/concepts/OX-120-urban-park-mural-reader-hierarchy-input-reference.png",
              "sha256": "aa7673bc03037078768f4a732371aad154944e670c12825da7893e57c519894b"
            }
          ]
        }
      },
      "outcome": "Installed Urban Park reader has approximately 3x temperature, approximately 34%-height icon to its right, complete description below, masonry projection and marker clearance; focused scrub and unavailable replay verified.",
      "evidence": [
        ".codex/test-artifacts/189-ox120-park-mural-reader-hierarchy/README.md"
      ]
    }
  ],
  "closeout": {
    "closed_on": "2026-12-01",
    "summary": "OX-120 complete: Urban Park mural reader hierarchy refined within approved wall projection, with installed short, long, unavailable, and timeline-scrub evidence.",
    "verification": [
      "python scripts/dev.py workflow, contract, build, run, screenshot; adb Pixel 3 XL installed capture and accessibility hierarchy; git diff --check passed. No automated tests or cross-cutting matrices run."
    ],
    "evidence_directory": ".codex/test-artifacts/189-ox120-park-mural-reader-hierarchy/"
  }
}
```
<!-- cycle-manifest:end -->

## Workflow checkpoint

Update this record at every stage boundary. Keep its next-stage read set exact.

<!-- cycle-checkpoint:start -->
```json
{
  "cycle_id": "189-ox120-park-mural-reader-hierarchy",
  "slice_ids": [
    "OX-120"
  ],
  "stage": "CLOSEOUT",
  "prior_cycle_state": "ACTIVE",
  "accepted_boards": [
    ".codex/concepts/OX-120-park-mural-reader-hierarchy-behavior-board.dot",
    ".codex/concepts/OX-120-park-mural-reader-hierarchy-behavior-board.svg",
    ".codex/concepts/OX-120-park-mural-reader-hierarchy-behavior-board.png",
    ".codex/concepts/OX-120-park-mural-reader-hierarchy-behavior-board.md",
    ".codex/concepts/OX-120-park-mural-reader-hierarchy-ui-board.svg",
    ".codex/concepts/OX-120-park-mural-reader-hierarchy-ui-board.png",
    ".codex/concepts/OX-120-park-mural-reader-hierarchy-ui-board.md",
    ".codex/concepts/OX-120-urban-park-mural-reader-hierarchy-input-reference.png"
  ],
  "completed_gates": [
    "OX-120_behavior_board_approved",
    "OX-120_ui_artwork_board_approved",
    "Complete OX-120 behavior and UI artwork board packages are owner-approved and fingerprinted.",
    "OX-120_full_plan_review_passed",
    "OX-120_board_wording_refresh_approved_and_fingerprinted",
    "all_slice_boards_approved",
    "final_plan_reviewed"
  ],
  "decisions": [
    "The owner confirmed 60:30:10 means relative visual prominence, not area allocation; all three values stay in the blue wall area, with the description below the pair.",
    "The owner specified that the temperature digits, icon, and text follow the horizontal masonry running lines, with the text projected in perspective with the wall.",
    "By approving the complete packages as displayed, the owner accepted the illustrated placement of the icon to the temperature’s right.",
    "The product owner approved the complete behavior board package on 2026-11-30.",
    "The product owner approved the complete UI artwork package on 2026-11-30; the connected-device reference used in the artwork is fingerprinted with that package.",
    "The owner clarified the temperature target as 3× its current displayed size; the icon target is about 34% of the temperature display size (66% smaller measured against that display). These size targets are separate from the 60:30:10 visual-prominence weights.",
    "Preserve OX-119's fixed precipitation marker position and keep the revised reader clear of it and neighboring facts.",
    "On 2026-12-01, the owner directed the approved wording and previously resolved sizing and icon placement into both board packages; the accepted OX-120 design and scope did not change."
  ],
  "open_questions": [],
  "completed_outputs": [
    ".codex/plans/189-ox120-park-mural-reader-hierarchy.md completed with bounded OX-120 DRAFT plan, scope, invariants, acceptance, verification plan, and evidence targets.",
    "Updated docs/ROADMAP.md with the resolved 3× temperature and 34%-of-temperature icon sizing targets.",
    "Recorded approved board package constraints and owner decisions in the DRAFT checkpoint.",
    "Advanced the approved OX-120 cycle from BOARDS to DRAFT.",
    "Completed full OX-120 plan review against approved board packages, direct dependency, scoped authorities, current interfaces, and authorized verification.",
    "Clarified the inherited fixed-precipitation-marker clearance in the OX-120 roadmap exit, plan acceptance, and installed checks.",
    "Finalized the cycle manifest and plan at REVIEW while keeping the cycle PLANNED and unactivated.",
    "Updated the behavior DOT/Markdown and SVG/PNG renders and the UI SVG/Markdown/PNG to state the approved 3× target, 34%-of-temperature icon target, and unselected 4× comparison.",
    "Displayed both updated board SVGs on X display :0 with feh and refreshed every changed package fingerprint in the plan and roadmap.",
    "Activated OX-120 for execution.",
    "Closed slice OX-120 as DONE.",
    "OX-120 installed captures and evidence record complete.",
    "Cycle closeout summary and verification archived."
  ],
  "evidence": [
    ".codex/concepts/OX-120-urban-park-mural-reader-hierarchy-input-reference.png (board reference only; not installed acceptance evidence)",
    ".codex/test-artifacts/189-ox120-park-mural-reader-hierarchy/README.md",
    ".codex/history/189-ox120-park-mural-reader-hierarchy.md"
  ],
  "next_stage_read_set": [
    ".codex/test-artifacts/189-ox120-park-mural-reader-hierarchy/README.md",
    "app/src/main/java/com/oxygen/weather/timeline/presentation/scene/UrbanParkWallReader.kt",
    "docs/ROADMAP.md"
  ],
  "next_action": "Review final diff and verification; close cycle 189."
}
```
<!-- cycle-checkpoint:end -->

## Objective, scope, invariants, verification, and evidence

## Objective and intended outcome

Refine only the Urban Park `MURAL_READER` containing Current Temp, the selected-time weather icon, and forecast-description text. Keep all three inside the blue mural wall, arranged with the temperature first, icon to its right, and description beneath the pair. Set the temperature to about 3× its current displayed size. Set the icon to about 34% of the temperature display size (66% smaller, measured against the temperature display). Preserve the owner's separate 60:30:10 visual-prominence hierarchy for temperature, icon, and description; those weights do not describe wall-area shares or the sizing ratio.

Project the digits, icon, and description in the wall's existing perspective so their horizontal direction follows the blue masonry's running lines. Preserve the existing wall reader's selected-time inputs, scrub behavior, and scene treatment.

## Dependency and approved boards

- **Direct dependency:** OX-119, which established the current Park mural-reader layout and selected-time mechanics.
- **Inherited constraints:** OX-112's selected-time mural contract and OX-115's current three-plane Park artwork. They inform the preserved projection, clipping, material treatment, and scene boundaries; OX-119 remains this slice's declared direct dependency.
- **Approved behavior board:** `.codex/concepts/OX-120-park-mural-reader-hierarchy-behavior-board.dot`, with its SVG/PNG renders and Markdown contract. The product owner approved the direction on 2026-11-30 and directed the refreshed approved wording on 2026-12-01; the manifest fingerprints the current package.
- **Approved UI artwork board:** `.codex/concepts/OX-120-park-mural-reader-hierarchy-ui-board.svg`, with its PNG and Markdown contract. The same owner approval and 2026-12-01 wording refresh apply to the current fingerprinted package.
- **Reference input:** `.codex/concepts/OX-120-urban-park-mural-reader-hierarchy-input-reference.png` is the connected Pixel 3 XL capture used by the boards. It is the current-layout size reference, not OX-120 installed acceptance evidence.

The boards now record the accepted icon-right placement, the 3× temperature target, and the icon target at about 34% of the temperature display size. The 4× panel remains an unselected comparison. No owner questions remain open for this cycle.

The 2026-12-01 board edits record already resolved decisions without changing the approved scope or acceptance. The UI board's affine shear and drawn icon remain illustrative; installed evidence must establish the clarified size target through the existing wall projection.

## Scope and proposed approach

Change only the reader composition and relative scale of its three existing elements in the Urban Park `MURAL_READER` layer:

1. Enlarge the temperature relative to the current OX-119 displayed temperature, using the same Pixel 3 XL reference viewport as the comparison baseline.
2. Place the existing selected-time icon to the temperature's right and size it to about 34% of the temperature display scale.
3. Place the existing forecast description below the temperature/icon pair, keeping supplied description text complete and clear of the fixed precipitation marker.
4. Keep the entire group in the blue masonry and use the existing four-corner wall projection and masonry clip so all three elements follow the running brick courses and appear in wall perspective. The approved board's affine shear is an artwork illustration, not an instruction to add a second transform.
5. Preserve the current weathered-pigment treatment so the masonry texture remains visible through the reader.

The 60:30:10 values are reviewed as relative visual prominence (temperature dominant, icon secondary, description tertiary). Do not reinterpret them as area percentages, icon scale, or a replacement for the explicit 3× / 34% size targets.

## Implementation interface and compatibility

- `CatalogTimeLabScreen` already constructs `UrbanParkWallReader` from the selected view's instant, icon ID, description, and temperature. `UrbanParkComposition` requires that reader instant to match the scene instant. Keep both contracts and their callers unchanged.
- `CatalogUrbanParkScene` creates the Park-owned painted path surface from that reader, draws it in the existing `MURAL_READER` pass, and exposes the reader's accessible description. Limit the layout and sizing change to the Park-owned path composition in `UrbanParkWallReader.kt`; preserve the shared projection, clip, material renderer, layer order, and semantics.
- The reader already supplies `Condition unavailable`, a temperature dash, and the unavailable symbol when their respective inputs are absent. Preserve these existing fallbacks. No data, API, storage, or migration work is required for this visual slice.

## Invariants and exclusions

- Continue to use the existing typed Current Temp, selected-time icon, and forecast description for one authoritative selected instant. A focused timeline scrub continues to update all three together.
- Preserve supported and unavailable value behavior, accessible reading, and the existing forecast meaning. Do not add or derive weather facts or change the source, selected-time authority, or weather interpretation.
- Preserve the existing Foreground mural face, its single four-corner projection, masonry clipping, weathered pigment, and `MURAL_READER` layer.
- Keep central apparent temperature, Wind chill and other facts, the fixed precipitation marker, tower inscription, timeline behavior, and all other themes unchanged. No reader element may obscure the marker or neighboring facts.
- Do not add a card, guide, shadow, overlay keyline, extra reader layer, or additional transform. Do not move any of the three values into the orange area or widen this slice to other scenes or app-wide accessibility/system acceptance.

## Acceptance and observable exit

Close OX-120 only when installed Urban Park evidence shows all of the following:

- Current Temp, selected-time icon, and supplied description stay inside the blue masonry, with temperature first, icon to its right, and description beneath the pair.
- At the Pixel 3 XL reference viewport, compare the revised temperature's visible glyph scale/bounds with the current OX-119 temperature in the connected-device reference capture at the same viewport. The enlarged display is about 3× the current display. The icon is about 34% of the temperature display size, which represents the requested 66% reduction measured against the temperature display.
- The 60:30:10 hierarchy reads as temperature most prominent, icon next, and description last; it is not assessed as area allocation.
- All three elements follow the wall perspective and horizontal masonry courses, remain clipped to the wall, retain visible brick texture through weathered paint, and remain separated from the wall edge and unchanged facts.
- A longer supplied description remains complete and readable without covering the fixed precipitation marker or neighboring facts. Existing unavailable handling and accessible reading remain intact.
- A focused timeline scrub updates the temperature, icon, and description from the same authoritative selected instant.
- The precipitation marker keeps its current position and remains unobscured. Central apparent temperature, Wind chill and other facts, tower inscription, timeline behavior, other themes, and the no-card/no-guide/no-shadow/no-keyline treatment remain unchanged.

## Planned verification and authorization

This review finalizes the plan only. Execution, building, installing, connected-device interaction, and tests require separate authorization. Once execution is authorized, perform only the slice-scoped checks below and preserve actual captures/observations under `.codex/test-artifacts/189-ox120-park-mural-reader-hierarchy/`:

1. On the Pixel 3 XL reference viewport, capture the supported short-description state and compare the current and revised visible temperature glyph scale/bounds. Inspect the 3× temperature and approximately 34%-of-temperature icon targets, 60:30:10 prominence, blue-area containment, ordering, perspective, course alignment, texture, clipping, and separation from the fixed precipitation marker and adjacent facts.
2. Capture a longer supplied description (the board's `PARTLY SUNNY AND CLOUDY` example) and confirm it remains complete, readable, within the blue wall, and clear of the fixed precipitation marker.
3. Capture the existing unavailable treatment and confirm it remains unchanged.
4. Observe a focused timeline scrub across selected instants with known supplied values for temperature, icon, and description. Record the before/after selected instants and supplied values, then confirm the three reader values follow the new instant together; a supplied value that happens to remain equal is recorded as such. Check the existing accessible reading and the named unchanged facts in the same scoped states.
5. Record pass/fail/not-run results and inspect installed screenshots; a board render or preview alone is not acceptance evidence.

Use the workflow, contract, build, run/install, and screenshot commands only as applicable after execution is authorized. Do not add or run automated tests unless separately authorized. Do not run broad RTL, TalkBack, or system/device matrices in this design slice.

## Evidence, risk, and compatibility

- **Evidence target:** `.codex/test-artifacts/189-ox120-park-mural-reader-hierarchy/README.md`, with the actual installed captures and scoped observations recorded there. The cycle closeout target is `.codex/history/189-ox120-park-mural-reader-hierarchy.md`.
- The approved artwork and connected-device reference show intended direction and current layout, but do not establish installed fit or acceptance at the clarified 3× / 34% sizes. Installed captures must establish that the long copy remains complete and the composition fits the blue wall.
- No data, presentation contract, API, source-selection, accessibility semantics, or cross-theme compatibility changes are intended. The only planned documentation record is the OX-120 roadmap clarification already captured for this cycle.

## Current authorization and stage

The plan is **FINAL** at checkpoint **REVIEW**, and the cycle remains **PLANNED**. This review does not activate the cycle or authorize implementation. The next workflow step is activation and execution when separately requested by the owner.
