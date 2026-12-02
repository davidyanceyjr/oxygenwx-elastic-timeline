# Cycle plan — 191-park-selected-date-sign

State: PLANNED
Plan maturity: DRAFT
Cycle ID: `191-park-selected-date-sign`
Roadmap items: OX-122
Objective: Show the selected local date on the Urban Park sign

## Cycle roster and board approvals

This draft records the bounded single-slice experiment. Per owner direction, implementation and focused verification precede board creation; the boards remain pending and the plan remains DRAFT until the owner reviews the complete post-implementation package.

<!-- cycle-manifest:start -->
```json
{
  "schema_version": 1,
  "cycle_id": "191-park-selected-date-sign",
  "plan_maturity": "DRAFT",
  "active_slice": null,
  "slices": [
    {
      "id": "OX-122",
      "depends_on": [
        "OX-115"
      ],
      "status": "PLANNED",
      "exit": "On the installed Urban Park surface, the sign shows the selected weekday on the wooden arch and the spelled-out uppercase month and day on the lighter crossboard below it. Enlarge the month/day line to use the board and center both lines on their respective wood faces. Both lines follow the sign's upward-to-the-right perspective by a few degrees. Daily and hourly timeline scrubbing keep the date tied to the exact selected instant; crossing local midnight updates it, including a month or year boundary. Focused tests verify local-date derivation, formatting, and text placement. The date remains available in the scene's accessible description. Existing timeline selection, weather facts, sign artwork, and other worlds remain intact.",
      "boards": {
        "behavior": {
          "path": null,
          "approved": false,
          "approved_by": null,
          "approved_on": null,
          "artifacts": []
        },
        "ui_artwork": {
          "required": true,
          "path": null,
          "approved": false,
          "approved_by": null,
          "approved_on": null,
          "artifacts": []
        }
      },
      "outcome": null,
      "evidence": []
    }
  ]
}
```
<!-- cycle-manifest:end -->

## Workflow checkpoint

Update this record at every stage boundary. Keep its next-stage read set exact.

<!-- cycle-checkpoint:start -->
```json
{
  "cycle_id": "191-park-selected-date-sign",
  "slice_ids": [
    "OX-122"
  ],
  "stage": "SLICE",
  "prior_cycle_state": "IDLE",
  "accepted_boards": [],
  "completed_gates": [
    "OX-122 scoped implementation and focused verification recorded under the owner-authorized reverse sequence",
    "Installed daily and hourly local-midnight date changes captured and reviewed",
    "Moved the month/day onto the lighter crossboard, rotated both date lines counterclockwise to follow the sign, and refreshed installed screenshots",
    "Spelled out the month, enlarged and centered month/day lettering on the crossboard, and recaptured daily/hourly installed states",
    "Applied and installed-reviewed a small rightward optical correction to center the weekday on the arch",
    "Moved the weekday 7 rendered pixels left from that position at the 1440 px reference viewport; verified the sign in paired pre/post captures while preserving the month/day placement"
  ],
  "decisions": [
    "Owner authorized implementation and focused verification before board creation; plan finalization and activation remain pending board review.",
    "Owner explicitly directed no board creation until requested; keep the cycle at PLANNED / SLICE and do not create board artifacts."
  ],
  "open_questions": [],
  "completed_outputs": [
    "Implemented selected-local-date text on the Urban Park sign and added focused full-month formatting, local-midnight, year-boundary, surface-placement, size, and angle tests.",
    "Preserved the pre-repositioning installed screenshot, placed weekday on the arch and month/day on the lighter crossboard, rotated both lines counterclockwise, and refreshed Pixel 3 XL same-date, daily-scrub, hourly-entry, and hourly-midnight screenshots plus matching UI hierarchies.",
    "Enlarged the month/day lettering and text region, changed the visible month to its full uppercase name, recaptured the pre-change sign plus Pixel 3 XL full-month same-date, daily-scrub, hourly-entry, and hourly-midnight states, and verified their UI hierarchies.",
    "Shifted the weekday text region slightly right after installed review showed its visible glyphs left of the arch midpoint; the fresh Pixel 3 XL same-date before/after captures show the weekday centered on the arch while the month/day remains centered below.",
    "Moved the weekday glyph 7 rendered pixels left from the centered position on the 1440 px reference viewport; the Pixel 3 XL pre/post captures show the Saturday label shifted left and DECEMBER 5 unchanged.",
    "Documented the reference, interaction results, commands, and workflow hold in .codex/test-artifacts/191-park-selected-date-sign/README.md."
  ],
  "evidence": [
    ".codex/test-artifacts/191-park-selected-date-sign/before.png",
    ".codex/test-artifacts/191-park-selected-date-sign/before-board-alignment.png",
    ".codex/test-artifacts/191-park-selected-date-sign/after-selected-date.png",
    ".codex/test-artifacts/191-park-selected-date-sign/after-selected-date.xml",
    ".codex/test-artifacts/191-park-selected-date-sign/after-daily-scrub.png",
    ".codex/test-artifacts/191-park-selected-date-sign/after-hourly-entry.png",
    ".codex/test-artifacts/191-park-selected-date-sign/after-hourly-entry.xml",
    ".codex/test-artifacts/191-park-selected-date-sign/after-hourly-midnight.png",
    ".codex/test-artifacts/191-park-selected-date-sign/after-hourly-midnight.xml",
    ".codex/test-artifacts/191-park-selected-date-sign/before-full-month.png",
    ".codex/test-artifacts/191-park-selected-date-sign/before-full-month.xml",
    ".codex/test-artifacts/191-park-selected-date-sign/after-full-month-selected-date.png",
    ".codex/test-artifacts/191-park-selected-date-sign/after-full-month-selected-date.xml",
    ".codex/test-artifacts/191-park-selected-date-sign/after-full-month-daily-scrub.png",
    ".codex/test-artifacts/191-park-selected-date-sign/after-full-month-daily-scrub.xml",
    ".codex/test-artifacts/191-park-selected-date-sign/after-full-month-hourly-entry.png",
    ".codex/test-artifacts/191-park-selected-date-sign/after-full-month-hourly-entry.xml",
    ".codex/test-artifacts/191-park-selected-date-sign/after-full-month-hourly-midnight.png",
    ".codex/test-artifacts/191-park-selected-date-sign/after-full-month-hourly-midnight.xml",
    ".codex/test-artifacts/191-park-selected-date-sign/before-weekday-centering.png",
    ".codex/test-artifacts/191-park-selected-date-sign/before-weekday-centering.xml",
    ".codex/test-artifacts/191-park-selected-date-sign/after-weekday-centering.png",
    ".codex/test-artifacts/191-park-selected-date-sign/after-weekday-centering.xml",
    ".codex/test-artifacts/191-park-selected-date-sign/after-weekday-centering-hourly-entry.png",
    ".codex/test-artifacts/191-park-selected-date-sign/after-weekday-centering-hourly-entry.xml",
    ".codex/test-artifacts/191-park-selected-date-sign/after-weekday-centering-midnight.png",
    ".codex/test-artifacts/191-park-selected-date-sign/after-weekday-centering-midnight.xml",
    ".codex/test-artifacts/191-park-selected-date-sign/before-weekday-minus-7px.png",
    ".codex/test-artifacts/191-park-selected-date-sign/after-weekday-minus-7px.png",
    ".codex/test-artifacts/191-park-selected-date-sign/after-weekday-minus-7px.xml",
    ".codex/test-artifacts/191-park-selected-date-sign/README.md"
  ],
  "next_stage_read_set": [
    ".codex/current.md",
    ".codex/plans/191-park-selected-date-sign.md",
    "docs/ROADMAP_SPECIFICATION.md",
    ".agents/skills/oxygen-build-slice-boards/SKILL.md",
    "design_draft/Moonlit Living Urban Park Forecast.png",
    ".codex/test-artifacts/191-park-selected-date-sign/README.md"
  ],
  "next_action": "Hold at SLICE until the owner explicitly requests board creation; then prepare the behavior and UI artwork board package for review before finalizing the plan."
}
```
<!-- cycle-checkpoint:end -->

## Objective, scope, invariants, verification, and evidence

## Scope

In Urban Park only, paint the selected local weekday (`EEE`) in uppercase on the wooden arch and the spelled-out uppercase month and day (`MMMM d`) on the lighter wooden crossboard between the orange header and blue sign face. Enlarge the month/day line to use the board and center both lines on their respective wood faces. Fit each line within the wood and angle both lines a few degrees counterclockwise to follow the sign's perspective. Derive both from `view.selectedInstant` in `view.zone`. Keep the two-line date order and accessible description. Preserve the selected-instant authority, timeline gestures, weather facts, existing sign artwork, and other worlds.

## Exclusions

No weather-data or provider changes, no changes to selection or timezone rules, no new scene assets, no edits to the other park theme or other worlds, and no year in the sign label. No app-wide RTL, TalkBack, or system/environment matrix.

## Verification and evidence

Authorized: add and run the focused local-date formatting test; run the debug build; install on the connected Pixel 3 XL; capture before/after installed screenshots; observe the label after daily scrubbing to another date and hourly scrubbing across local midnight; inspect the sign appearance and its accessible scene description. Store actual captures and a README at `.codex/test-artifacts/191-park-selected-date-sign/`.

## Implementation and verification checkpoint

Implementation and focused verification completed before board creation, as authorized. `UrbanParkDateSign` formats the selected instant in the selected view zone; separate one-line painted surfaces place the weekday on the arch and the enlarged, full-month date on the lighter crossboard below. Both use a counterclockwise perspective angle. The accessible scene description includes the full date. Installed review has refined wrapping, apparent-temperature clearance, centering, and placement; a subsequent request moved the weekday 7 rendered pixels left from its centered position at the 1440 px reference viewport. Paired Saturday captures confirm the weekday movement and unchanged month/day line. Refreshed captures show the date behavior in same-date, daily-scrub, hourly-entry, and hourly-after-midnight states. The focused tests cover full-month formatting, local-midnight change, December-to-January year boundary, the 7-pixel weekday adjustment, month/day board region, containment, and angle.

Exact results and captures are recorded in `.codex/test-artifacts/191-park-selected-date-sign/README.md`. The focused unit test passed, the debug build/install/launch succeeded, `python scripts/dev.py workflow` passed, and `git diff --check` passed. No full suite, lint, TalkBack session, or broad accessibility/system matrix was run.

## Experimental sequence

The owner initially directed implementation and verification before board preparation, then explicitly directed that no boards be created until requested. No behavior or UI artwork board has been created or approved. Keep the cycle at `PLANNED` / `SLICE` and the plan at DRAFT. Only after an explicit board-creation request may the objective-specific board package be prepared and shown for owner review; finalization, activation, slice closeout, and next-cycle work remain pending that request and review.
