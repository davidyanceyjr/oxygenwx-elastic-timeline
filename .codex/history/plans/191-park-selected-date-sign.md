# Cycle plan — 191-park-selected-date-sign

State: CLOSED
Plan maturity: FINAL
Cycle ID: `191-park-selected-date-sign`
Roadmap items: OX-122
Objective: Show the selected local date on the Urban Park sign

## Cycle roster and board approvals

This draft records the bounded single-slice experiment. Per owner direction, implementation and focused verification preceded board creation. The product owner approved the complete behavior and UI artwork packages as displayed on 2026-12-01. Their exact file fingerprints are recorded below; the plan remains DRAFT until its bounded retrospective review is complete.

<!-- cycle-manifest:start -->
```json
{
  "schema_version": 1,
  "cycle_id": "191-park-selected-date-sign",
  "plan_maturity": "FINAL",
  "active_slice": null,
  "slices": [
    {
      "id": "OX-122",
      "depends_on": [
        "OX-115"
      ],
      "status": "DONE",
      "exit": "On the installed Urban Park surface, the sign shows the selected weekday on the wooden arch and the spelled-out uppercase month and day on the lighter crossboard below it. Enlarge the month/day line to use the board and center both lines on their respective wood faces. Both lines follow the sign's upward-to-the-right perspective by a few degrees. Daily and hourly timeline scrubbing keep the date tied to the exact selected instant; crossing local midnight updates it, including a month or year boundary. Focused tests verify local-date derivation, formatting, and text placement. The date remains available in the scene's accessible description. Existing timeline selection, weather facts, sign artwork, and other worlds remain intact.",
      "boards": {
        "behavior": {
          "path": ".codex/concepts/OX-122-urban-park-selected-date-sign-behavior-board.dot",
          "approved": true,
          "approved_by": "Product owner",
          "approved_on": "2026-12-01",
          "artifacts": [
            {
              "path": ".codex/concepts/OX-122-urban-park-selected-date-sign-behavior-board.dot",
              "sha256": "6284f43b44ab54a2f450f22e633903ba461ca381ac73634148a3392c1b2379d8"
            },
            {
              "path": ".codex/concepts/OX-122-urban-park-selected-date-sign-behavior-board.svg",
              "sha256": "d43042ca027243c42b411e4f2cac90cdc33669fe51d68742b6eb4028a3a13fc2"
            },
            {
              "path": ".codex/concepts/OX-122-urban-park-selected-date-sign-behavior-board.png",
              "sha256": "2e6fca69306295dca6699e0f8bc97c6ed21763bf0ba4f3517b919942a0ac94ae"
            },
            {
              "path": ".codex/concepts/OX-122-urban-park-selected-date-sign-behavior-board.md",
              "sha256": "a1a98210ae0483e1d4e1002960b9a81d6628ef07df0549e1f3e9f2e3af1aa101"
            }
          ]
        },
        "ui_artwork": {
          "required": true,
          "path": ".codex/concepts/OX-122-urban-park-selected-date-sign-ui.svg",
          "approved": true,
          "approved_by": "Product owner",
          "approved_on": "2026-12-01",
          "artifacts": [
            {
              "path": ".codex/concepts/OX-122-urban-park-selected-date-sign-ui.svg",
              "sha256": "a46036b1c8bf49151963099d0acf36dd08b029e6baa44dc960016a797ac51d90"
            },
            {
              "path": ".codex/concepts/OX-122-urban-park-selected-date-sign-ui.png",
              "sha256": "3004cb991a0c42b46bb82a0e32f927dc5e10ae7acf5629415acad37e8c687812"
            },
            {
              "path": ".codex/concepts/OX-122-urban-park-selected-date-sign-ui.md",
              "sha256": "0bacd3e7adf09a67e199d58dfeeef7041c43096b8c2b17af403345bec07fed52"
            }
          ]
        }
      },
      "outcome": "Urban Park now paints the selected local weekday on the wooden arch and the full uppercase month/day on the lighter crossboard, follows the sign angle, applies the final 7-pixel weekday adjustment, updates across daily and hourly local-date changes, and exposes the full date in scene semantics while preserving timeline selection, weather facts, sign artwork, and other worlds.",
      "evidence": [
        ".codex/test-artifacts/191-park-selected-date-sign/README.md",
        ".codex/test-artifacts/191-park-selected-date-sign/after-weekday-minus-7px.png",
        ".codex/test-artifacts/191-park-selected-date-sign/after-full-month-daily-scrub.png",
        ".codex/test-artifacts/191-park-selected-date-sign/after-weekday-centering-midnight.png",
        ".codex/concepts/OX-122-urban-park-selected-date-sign-behavior-board.svg",
        ".codex/concepts/OX-122-urban-park-selected-date-sign-ui.svg"
      ]
    }
  ],
  "closeout": {
    "closed_on": "2026-12-01",
    "summary": "OX-122 completed the selected local date on the Urban Park sign. The implementation derives the weekday and full month/day from the authoritative selected instant in the selected location zone, paints both on their intended wooden surfaces with the final owner-directed geometry, updates through daily and hourly local-date changes, and preserves the timeline, weather facts, artwork, and other worlds. The product owner approved the complete retrospective behavior and UI artwork packages.",
    "verification": [
      "./gradlew :app:testDebugUnitTest --tests com.oxygen.weather.timeline.presentation.scene.UrbanParkDateSignTest — passed in the recorded focused runs, including the final 7-pixel refinement.",
      "python scripts/dev.py run --serial 8AKY0M32X — debug build, streamed install, and MainActivity launch passed in the recorded final run.",
      "Installed Pixel 3 XL screenshots and UI hierarchies record the final Saturday placement, daily Wednesday change, hourly Sunday local-midnight change, and accessible full date.",
      "Graphviz behavior SVG/PNG rendering, SVG XML validation, and UI board render inspection passed; both visual boards were displayed on X :0 before owner approval.",
      "sha256sum -c for all seven approved board package files — passed at closeout.",
      "python scripts/dev.py workflow — passed at CLOSEOUT.",
      "git diff --check — passed at CLOSEOUT.",
      "Not run: full test suite, lint, TalkBack, RTL, reduced-motion, or broad device/system matrix; installed visual evidence is Pixel 3 XL portrait only."
    ],
    "evidence_directory": ".codex/test-artifacts/191-park-selected-date-sign/"
  }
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
  "stage": "CLOSEOUT",
  "prior_cycle_state": "ACTIVE",
  "accepted_boards": [
    ".codex/concepts/OX-122-urban-park-selected-date-sign-behavior-board.dot",
    ".codex/concepts/OX-122-urban-park-selected-date-sign-behavior-board.svg",
    ".codex/concepts/OX-122-urban-park-selected-date-sign-behavior-board.png",
    ".codex/concepts/OX-122-urban-park-selected-date-sign-behavior-board.md",
    ".codex/concepts/OX-122-urban-park-selected-date-sign-ui.svg",
    ".codex/concepts/OX-122-urban-park-selected-date-sign-ui.png",
    ".codex/concepts/OX-122-urban-park-selected-date-sign-ui.md"
  ],
  "completed_gates": [
    "OX-122 scoped implementation and focused verification recorded under the owner-authorized reverse sequence",
    "Installed daily and hourly local-midnight date changes captured and reviewed",
    "Moved the month/day onto the lighter crossboard, rotated both date lines counterclockwise to follow the sign, and refreshed installed screenshots",
    "Spelled out the month, enlarged and centered month/day lettering on the crossboard, and recaptured daily/hourly installed states",
    "Applied and installed-reviewed a small rightward optical correction to center the weekday on the arch",
    "Moved the weekday 7 rendered pixels left from that position at the 1440 px reference viewport; verified the sign in paired pre/post captures while preserving the month/day placement",
    "Owner explicitly requested behavior and UI artwork board creation on 2026-12-01, superseding the previous hold.",
    "OX-122_behavior_board_approved",
    "OX-122_ui_artwork_board_approved",
    "Complete OX-122 behavior and UI artwork packages approved by the product owner on 2026-12-01.",
    "Every OX-122 board, dependency, scope, architecture, acceptance, verification, evidence, and limitation record is complete; plan maturity is FINAL.",
    "all_slice_boards_approved",
    "final_plan_reviewed",
    "OX-122 observable exit is satisfied and its exact outcome and evidence paths are recorded."
  ],
  "decisions": [
    "Owner authorized implementation and focused verification before board creation; plan finalization and activation remain pending board review.",
    "Owner initially directed no board creation until requested; the owner then explicitly requested board creation on 2026-12-01, superseding that hold and advancing the cycle to PLANNED / BOARDS.",
    "Use the final installed screenshots and the selected-date implementation/test diff as board evidence; do not treat the screenshots as acceptance for states they do not depict or record board approval before owner review.",
    "OX-122 behavior board approval refreshed on 2026-12-01.",
    "OX-122 ui_artwork board approval refreshed on 2026-12-01.",
    "Preserve the exact approved package files, including their submitted review-stage labels; the manifest and roadmap approval records resolve their status.",
    "Retrospective activation records the already completed authorized implementation; it introduces no additional application work or verification scope.",
    "Closeout includes no additional application implementation or test execution."
  ],
  "open_questions": [],
  "completed_outputs": [
    "Implemented selected-local-date text on the Urban Park sign and added focused full-month formatting, local-midnight, year-boundary, surface-placement, size, and angle tests.",
    "Preserved the pre-repositioning installed screenshot, placed weekday on the arch and month/day on the lighter crossboard, rotated both lines counterclockwise, and refreshed Pixel 3 XL same-date, daily-scrub, hourly-entry, and hourly-midnight screenshots plus matching UI hierarchies.",
    "Enlarged the month/day lettering and text region, changed the visible month to its full uppercase name, recaptured the pre-change sign plus Pixel 3 XL full-month same-date, daily-scrub, hourly-entry, and hourly-midnight states, and verified their UI hierarchies.",
    "Shifted the weekday text region slightly right after installed review showed its visible glyphs left of the arch midpoint; the fresh Pixel 3 XL same-date before/after captures show the weekday centered on the arch while the month/day remains centered below.",
    "Moved the weekday glyph 7 rendered pixels left from the centered position on the 1440 px reference viewport; the Pixel 3 XL pre/post captures show the Saturday label shifted left and DECEMBER 5 unchanged.",
    "Documented the reference, interaction results, commands, and workflow hold in .codex/test-artifacts/191-park-selected-date-sign/README.md.",
    "Recorded completed implementation and installed evidence before the owner-authorized reverse-sequence BOARDS stage.",
    "Prepared the OX-122 Graphviz behavior package and installed-screenshot UI artwork package from the final implementation diff and evidence; approval and fingerprints were subsequently recorded after owner review.",
    "Recorded behavior board approval for OX-122.",
    "Recorded ui_artwork board approval for OX-122.",
    "Recorded the product owner approval and SHA-256 fingerprints for the complete OX-122 behavior and UI artwork packages.",
    "Completed the full bounded plan review against the approved boards, specification invariants, implementation interfaces, verification record, evidence, and observable exit.",
    "Activated OX-122 for execution.",
    "Closed slice OX-122 as DONE.",
    "Recorded OX-122 DONE from the completed implementation, focused verification, installed evidence, and approved board packages.",
    "Cycle closeout summary and verification archived."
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
    ".codex/test-artifacts/191-park-selected-date-sign/README.md",
    ".codex/concepts/OX-122-urban-park-selected-date-sign-behavior-board.dot",
    ".codex/concepts/OX-122-urban-park-selected-date-sign-behavior-board.svg",
    ".codex/concepts/OX-122-urban-park-selected-date-sign-behavior-board.png",
    ".codex/concepts/OX-122-urban-park-selected-date-sign-behavior-board.md",
    ".codex/concepts/OX-122-urban-park-selected-date-sign-ui.svg",
    ".codex/concepts/OX-122-urban-park-selected-date-sign-ui.png",
    ".codex/concepts/OX-122-urban-park-selected-date-sign-ui.md",
    ".codex/plans/191-park-selected-date-sign.md",
    "docs/ROADMAP.md",
    ".codex/history/191-park-selected-date-sign.md"
  ],
  "next_stage_read_set": [
    ".codex/current.md",
    ".codex/plans/191-park-selected-date-sign.md",
    ".agents/skills/oxygen-execute-plan/SKILL.md",
    "docs/ROADMAP.md",
    ".codex/test-artifacts/191-park-selected-date-sign/README.md"
  ],
  "next_action": "Inspect the complete final diff, verify workflow and approved package fingerprints, run git diff --check, then archive cycle 191 with its exact results and limits."
}
```
<!-- cycle-checkpoint:end -->

## Objective, scope, invariants, verification, and evidence

## Scope

In Urban Park only, paint the selected local weekday (`EEE`) in uppercase on the wooden arch and the spelled-out uppercase month and day (`MMMM d`) on the lighter wooden crossboard between the orange header and blue sign face. Enlarge the month/day line to use the board and center both lines on their respective wood faces. Fit each line within the wood and angle both lines a few degrees counterclockwise to follow the sign's perspective. Derive both from `view.selectedInstant` in `view.zone`. Keep the two-line date order and accessible description. Preserve the selected-instant authority, timeline gestures, weather facts, existing sign artwork, and other worlds.

## Exclusions

No weather-data or provider changes, no changes to selection or timezone rules, no new scene assets, no edits to the other park theme or other worlds, and no year in the sign label. No app-wide RTL, TalkBack, or system/environment matrix.

## Dependency, architecture, and consumers

OX-115 is `DONE` and supplies the installed three-plane Urban Park artwork and existing sign surfaces. OX-122 leaves those assets and their shared viewport transform intact. The presentation path accepts the typed `ForecastView.selectedInstant` and `ForecastView.zone`, projects one local date in the pure `UrbanParkDateSign` helper, and passes its two text surfaces through `UrbanParkComposition`. `AtmosphericScene` is the sole changed UI consumer: it paints the weekday and month/day in the `DATE_SIGN` layer after the foreground plane and exposes the same date in scene semantics. The composition asserts that the date-sign selected instant remains the authoritative composition instant. No provider DTO, canonical weather value, selection state, gesture handler, or non-Urban-Park branch consumes the new label.

The typed `Instant` and `ZoneId` inputs always resolve a local date, so this slice adds no separate missing-data state or forecast failure path. Locale-stable formatting covers short and long months, and the reference geometry scales with the existing scene transform. Compatibility is limited to preserving the established sign art, layer order, timeline behavior, weather text, and other themes; the recorded installed captures substantiate that bounded result.

## Approved board relationship

The approved behavior package governs the authoritative selected-instant and location-zone projection, weekday and full-month formatting, local-date boundary behavior, accessible date, final two-surface geometry, 7-pixel weekday adjustment, and preserved scope. The approved UI artwork package governs the final installed sign appearance and indexes the daily-scrub and local-midnight states. Its transition captures predate the final 7-pixel adjustment and demonstrate date changes only; the latest Saturday detail is the accepted final-position reference. The package files retain their review-stage labels exactly as displayed and approved; the manifest approval records and fingerprints resolve their submitted review status without altering the approved files.

## Verification and evidence

Authorized: add and run the focused local-date formatting test; run the debug build; install on the connected Pixel 3 XL; capture before/after installed screenshots; observe the label after daily scrubbing to another date and hourly scrubbing across local midnight; inspect the sign appearance and its accessible scene description. Store actual captures and a README at `.codex/test-artifacts/191-park-selected-date-sign/`.

## Ordered reverse-sequence execution record

1. Added the pure date projection, composition layer, painted weekday and month/day surfaces, and scene semantics.
2. Used installed Pixel 3 XL captures to refine centering, crossboard placement, counterclockwise angle, full-month sizing, and the final 7-pixel weekday adjustment.
3. Ran the owner-authorized focused test and debug build, installed and launched the app, and captured same-date, daily-scrub, hourly-entry, and local-midnight evidence.
4. Built the behavior and UI artwork packages from the implementation diff and actual captures, displayed both on X `:0`, and recorded product-owner approval and complete fingerprints.

The execution commits are `7d95125`, `0d7e9ce`, `15a4cbc`, `d519eee`, `1f43012`, and `2bbcde8`. The remaining workflow steps record the already completed result and do not authorize additional application changes.

## Implementation and verification checkpoint

Implementation and focused verification completed before board creation, as authorized. `UrbanParkDateSign` formats the selected instant in the selected view zone; separate one-line painted surfaces place the weekday on the arch and the enlarged, full-month date on the lighter crossboard below. Both use a counterclockwise perspective angle. The accessible scene description includes the full date. Installed review has refined wrapping, apparent-temperature clearance, centering, and placement; a subsequent request moved the weekday 7 rendered pixels left from its centered position at the 1440 px reference viewport. Paired Saturday captures confirm the weekday movement and unchanged month/day line. Refreshed captures show the date behavior in same-date, daily-scrub, hourly-entry, and hourly-after-midnight states. The focused tests cover full-month formatting, local-midnight change, December-to-January year boundary, the 7-pixel weekday adjustment, month/day board region, containment, and angle.

Exact results and captures are recorded in `.codex/test-artifacts/191-park-selected-date-sign/README.md`. The focused unit test passed, the debug build/install/launch succeeded, `python scripts/dev.py workflow` passed, and `git diff --check` passed. No full suite, lint, TalkBack session, or broad accessibility/system matrix was run.

## Exit assessment, documentation, and limits

The installed final capture shows `SAT / DECEMBER 5` on the two intended wooden surfaces at the final owner-directed position. The daily-scrub capture shows `WED / DECEMBER 2`; the hourly local-midnight capture shows `SUN / DECEMBER 6`. The focused test records full-month formatting, local-midnight and year-boundary changes, surface containment, angle, size, and the 7-pixel adjustment. The UI hierarchy records the accessible full date. These results satisfy the OX-122 observable exit while preserving the exclusions above.

Installed visual review is scoped to the connected Pixel 3 XL portrait configuration. The transition captures predate the last weekday adjustment and support date-change behavior only; the final Saturday capture supports placement. Broad device, RTL, TalkBack, reduced-motion, lint, and full-suite checks remain outside this design slice. The roadmap entry, evidence README, approved board records, and cycle closeout provide the durable documentation.

## Experimental sequence

The owner initially directed implementation and verification before board preparation, then held board creation until an explicit request. The owner subsequently requested both packages and approved the exact displayed files on 2026-12-01. The reverse sequence now proceeds through bounded plan review, retrospective activation and outcome recording, evidence closeout, commit, and push. No additional implementation is introduced by those bookkeeping stages.
