# Experimental cycle record — 193-urban-park-wind-banner

State: CLOSED
Plan maturity: FINAL
Cycle ID: `193-urban-park-wind-banner`
Roadmap items: OX-124
Current pointer: `.codex/current.md` is IDLE after Cycle 193 / OX-124 closed. The product owner authorized the reverse sequence; implementation and installed verification preceded board creation and documentation.

## Cycle roster and board approvals

<!-- cycle-manifest:start -->
```json
{
  "schema_version": 1,
  "cycle_id": "193-urban-park-wind-banner",
  "plan_maturity": "FINAL",
  "active_slice": null,
  "slices": [
    {
      "id": "OX-124",
      "depends_on": [],
      "status": "DONE",
      "exit": "On an installed Urban Park screen, the banner shows the selected time's direction, feels-like temperature, and formatted speed; an hourly scrub changes the banner reading with the selected point; the lower wind column is absent while precipitation and humidity remain; other worlds retain their existing wind row; unsupported direction, feels-like temperature, or speed remains unavailable. Evidence records the installed state and interaction.",
      "boards": {
        "behavior": {
          "path": ".codex/concepts/OX-124-urban-park-wind-banner-behavior-board.dot",
          "approved": true,
          "approved_by": "Product owner",
          "approved_on": "2026-12-03",
          "artifacts": [
            {
              "path": ".codex/concepts/OX-124-urban-park-wind-banner-behavior-board.dot",
              "sha256": "fa7b3c74aa239176a0b113f51fad3aecd42882ef44d5c331e70bb3bd5f2af18d"
            },
            {
              "path": ".codex/concepts/OX-124-urban-park-wind-banner-behavior-board.svg",
              "sha256": "7f7087da6d1a9240deb84867739610cd57865b70e13c881906e1ee030d1a9e82"
            },
            {
              "path": ".codex/concepts/OX-124-urban-park-wind-banner-behavior-board.png",
              "sha256": "0902a447992e6f78042b9fd09d27af90834cc15f967860bf271dfa60aca917c2"
            },
            {
              "path": ".codex/concepts/OX-124-urban-park-wind-banner-behavior-board.md",
              "sha256": "30b97e2b3e4d08c172fd21e04086ccf02adc053a4ad8d8052c4a6733ae58105d"
            }
          ]
        },
        "ui_artwork": {
          "required": true,
          "path": ".codex/concepts/OX-124-urban-park-wind-banner-ui-board.svg",
          "approved": true,
          "approved_by": "Product owner",
          "approved_on": "2026-12-03",
          "artifacts": [
            {
              "path": ".codex/concepts/OX-124-urban-park-wind-banner-ui-board.svg",
              "sha256": "7b31ff02d61dc81d3eac4443af2e4be212ad27fa393da35c144671b405432c7f"
            },
            {
              "path": ".codex/concepts/OX-124-urban-park-wind-banner-ui-board.png",
              "sha256": "d7351991f1b105422901828ba6597591c8714ef4d0cd6f709c905cf4bf53073a"
            },
            {
              "path": ".codex/concepts/OX-124-urban-park-wind-banner-ui-board.md",
              "sha256": "11cd0ba8d20067710c312717eea7cbe4b3ade14ab36151aac3fcd42537f46bc7"
            }
          ]
        }
      },
      "outcome": "The installed Urban Park banner shows selected-time wind direction, feels-like temperature, and formatted speed and updates during hourly scrubbing; precipitation and humidity remain visible. Focused tests passed and Pixel 3 XL screenshots record the installed states. Other-world layout is preserved in the world-specific screen path but was not installed and inspected. TalkBack, RTL, alternate units, and broad system/device acceptance were not run.",
      "evidence": [
        ".codex/test-artifacts/193-urban-park-wind-banner/README.md",
        "docs/reports/ox124-urban-park-wind-banner.md"
      ]
    }
  ]
}
```
<!-- cycle-manifest:end -->

## Workflow checkpoint

<!-- cycle-checkpoint:start -->
```json
{
  "cycle_id": "193-urban-park-wind-banner",
  "slice_ids": [
    "OX-124"
  ],
  "stage": "CLOSEOUT",
  "prior_cycle_state": "PLANNED",
  "accepted_boards": [
    ".codex/concepts/OX-124-urban-park-wind-banner-behavior-board.dot",
    ".codex/concepts/OX-124-urban-park-wind-banner-behavior-board.svg",
    ".codex/concepts/OX-124-urban-park-wind-banner-behavior-board.png",
    ".codex/concepts/OX-124-urban-park-wind-banner-behavior-board.md",
    ".codex/concepts/OX-124-urban-park-wind-banner-ui-board.svg",
    ".codex/concepts/OX-124-urban-park-wind-banner-ui-board.png",
    ".codex/concepts/OX-124-urban-park-wind-banner-ui-board.md"
  ],
  "completed_gates": [
    "OX-124_behavior_board_approved",
    "OX-124_ui_artwork_board_approved",
    "OX-124_documentation_approved"
  ],
  "decisions": [
    "The owner authorized the reverse sequence: discuss and mock up, implement and verify, then create boards and documentation.",
    "The owner selected OX-124 as the NEXT slice after OX-123 closed; OX-124 has no dependencies.",
    "OX-124 behavior board approval refreshed on 2026-12-03.",
    "OX-124 ui_artwork board approval refreshed on 2026-12-03.",
    "Product owner approved the OX-124 report and roadmap documentation package on 2026-12-03."
  ],
  "open_questions": [],
  "completed_outputs": [
    "Implemented the selected-time wind reading on the Urban Park flag before board creation under the owner-authorized sequence.",
    "Completed focused wind and compass tests, full test command, Pixel 3 XL install, hourly scrub captures, and evidence indexing before board approval.",
    "Prepared the behavior and UI artwork board packages and removed status wording from their companion notes.",
    "Recorded behavior board approval for OX-124.",
    "Recorded ui_artwork board approval for OX-124.",
    "Product owner approved the OX-124 behavior and UI artwork packages on 2026-12-03; approval fingerprints are recorded per package.",
    "Entered the documentation stage for the owner-authorized reverse sequence.",
    "Product owner approved the OX-124 report and roadmap documentation package on 2026-12-03.",
    "Finalized the OX-124 report, evidence index, roadmap outcome, and retrospective cycle record."
  ],
  "evidence": [
    ".codex/test-artifacts/193-urban-park-wind-banner/README.md",
    "docs/reports/ox124-urban-park-wind-banner.md",
    "docs/ROADMAP.md"
  ],
  "next_stage_read_set": [
    ".codex/current.md",
    "docs/ROADMAP.md"
  ],
  "next_action": "No NEXT roadmap slice remains. Discuss and define the next slice with the product owner before starting another cycle."
}
```
<!-- cycle-checkpoint:end -->

## Cycle closeout record

```json
{
  "closed_on": "2026-12-03",
  "summary": "Completed OX-124 under the product-owner-authorized reverse sequence. The installed selected-time wind banner and hourly scrub evidence meet the slice exit; board and documentation approvals are recorded above.",
  "verification": [
    "./gradlew :app:testDebugUnitTest --tests com.oxygen.weather.timeline.ui.UrbanParkWindBannerReadingTest --tests com.oxygen.weather.timeline.presentation.ForecastWindDirectionTest — passed after the final banner code changes",
    "python scripts/dev.py test — 274 completed, 6 failed, 2 skipped; failures: SimulatedCatalogSourceTest (3), DebugOx05AstronomySidecarTest (1), OpenMeteoCatalogMapperTest (1), ScenePackResourceValidatorTest (1)",
    "python scripts/dev.py run --serial 8AKY0M32X — debug build succeeded, APK installed, MainActivity started",
    "Pixel 3 XL installed captures and hourly scrub record — E (29) / 1 mph at 7:00 AM; SE (54) / 5 mph at 11:53 AM",
    "python scripts/dev.py workflow — passed with pointer IDLE",
    "git diff --check — passed"
  ],
  "evidence_directory": ".codex/test-artifacts/193-urban-park-wind-banner/"
}
```

## Owner-directed sequence

The product owner authorized an experimental reverse workflow: discuss and mock up the change, implement it, test and iterate, create behavior and UI boards afterward, document the evidence, then commit and push. Implementation and installed checks precede the approved board package. The product owner approved the behavior and UI artwork boards on 2026-12-03 and approved the documentation package on 2026-12-03. Approval fingerprints are recorded separately on the OX-124 manifest entry above.

## Objective and scope

Move the selected-time wind reading from the lower floating facts row onto the existing Urban Park blue flag beside the water tower. Put a small wind glyph near the top, followed by a larger direction plus feels-like temperature in parentheses (for example `NW (-34)`), then put the already formatted speed and selected unit on its own line below. Omit a `WIND` heading. Keep precipitation and humidity in the lower row, preserve the existing wind row for other worlds, expose direction, feels-like temperature, and speed through scene semantics, and retain explicit unavailable states for missing values.

Implementation paths:

- `app/src/main/java/com/oxygen/weather/timeline/presentation/CompassDirection.kt` — eight-point compass abbreviations.
- `app/src/main/java/com/oxygen/weather/timeline/ui/UrbanParkWindBannerReading.kt` — direction/feels-like and speed lines plus accessible description.
- `app/src/main/java/com/oxygen/weather/timeline/ui/CatalogTimeLabScreen.kt` — pass the current projected facts to Urban Park and remove only its lower wind column and duplicate feels-like overlay.
- `app/src/main/java/com/oxygen/weather/timeline/ui/AtmosphericScene.kt` — draw the wind glyph and larger two-line reading in the flag's artwork coordinates.
- `app/src/test/java/com/oxygen/weather/timeline/ui/UrbanParkWindBannerReadingTest.kt` — supported and unavailable label behavior.

## Acceptance and evidence

- Build and install on Pixel 3 XL, 1440 × 2960.
- Enter hourly scale, scrub to a different selected time, and observe direction, feels-like temperature, and speed update with that selection.
- Confirm the lower row retains precipitation and humidity while omitting wind and duplicate feels-like temperature.
- Record the original device screen and final hourly captures under `.codex/test-artifacts/193-urban-park-wind-banner/`.
- Do not claim TalkBack, RTL, broad system, or other-world installed acceptance; those were not run in this experiment.

## Reverse-order outputs and verification

Implementation, focused tests, build/install, and installed hourly scrub evidence were completed before the boards, at the owner's direction. Exact commands and outcomes are indexed in `.codex/test-artifacts/193-urban-park-wind-banner/README.md` and `docs/reports/ox124-urban-park-wind-banner.md`.

Board package:

- Behavior: `.codex/concepts/OX-124-urban-park-wind-banner-behavior-board.dot`, `.svg`, and `.png`.
- UI artwork: `.codex/concepts/OX-124-urban-park-wind-banner-ui-board.svg` and `.png`.
- Approval: the product owner approved both packages on 2026-12-03; full SHA-256 fingerprints are recorded per package above.

The full unit test command completed 274 tests with 6 failures and 2 skipped. The failures were in `SimulatedCatalogSourceTest`, `DebugOx05AstronomySidecarTest`, `OpenMeteoCatalogMapperTest`, and `ScenePackResourceValidatorTest`; focused wind-banner and compass tests passed. The APK built and installed successfully. Installed hourly captures show `E (29)` / `1 mph` at 7:00 AM and `SE (54)` / `5 mph` at 11:53 AM. The selected screen includes hourly ticks and the lower precipitation and humidity facts.

## Closeout and next action

The product owner approved the documentation package on 2026-12-03. OX-124's defined exit is met by the installed selected-time states, hourly scrub evidence, retained precipitation and humidity facts, focused tests, and code path preserving the other-world wind row. The six full-suite failures, skipped tests, and untested device/system conditions are recorded in the report and evidence index. Cycle 193 is archived as complete. The roadmap has no remaining `NEXT` slice, so the next action is to discuss and define a new slice with the product owner before creating another cycle.
