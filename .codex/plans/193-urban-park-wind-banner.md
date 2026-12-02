# Experimental cycle record — 193-urban-park-wind-banner

State: PLANNED
Plan maturity: DRAFT
Cycle ID: `193-urban-park-wind-banner`
Roadmap item: OX-124
Current pointer: `.codex/current.md` remains on the separate cycle 192 / OX-123.

## Owner-directed sequence

The product owner authorized an experimental reverse workflow: discuss and mock up the change, implement it, test and iterate, create behavior and UI boards afterward, record evidence, then commit and push. Implementation and installed checks therefore precede this board package. The board package is available for review; it is not recorded as owner-approved in this draft. The existing cycle 192 pointer and OX-123 status were left unchanged.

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
- Approval: pending product-owner review of the rendered package.

The full unit test command completed 274 tests with 6 failures and 2 skipped. The failures were in `SimulatedCatalogSourceTest`, `DebugOx05AstronomySidecarTest`, `OpenMeteoCatalogMapperTest`, and `ScenePackResourceValidatorTest`; focused wind-banner and compass tests passed. The APK built and installed successfully. Installed hourly captures show `E (29)` / `1 mph` at 7:00 AM and `SE (54)` / `5 mph` at 11:53 AM. The selected screen includes hourly ticks and the lower precipitation and humidity facts.

## Current status and next action

This experimental implementation record is not activated in `.codex/current.md`; cycle 192 remains unchanged. OX-124 remains `PLANNED` pending board review and a later plan decision. Do not claim the formal cycle exit or `DONE` outcome from this draft alone.
