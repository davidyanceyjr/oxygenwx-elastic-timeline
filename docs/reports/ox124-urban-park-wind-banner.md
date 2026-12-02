# OX-124 — Urban Park wind banner

## Purpose

Move the selected-time wind facts from the floating row onto the blue flag beside the water tower, using the supplied Urban Park mockup as visual reference.

## Change

The Urban Park scene receives selected catalog wind speed, bearing, and apparent temperature. The flag shows a small wind glyph near the top, a larger compass direction with feels-like temperature in parentheses, and the selected speed with its configured unit on a separate line below. The `WIND` heading is removed. The updated icon and labels follow the flag's perspective and textured fabric. The lower facts retain precipitation and humidity and no longer duplicate wind or feels-like temperature; other worlds keep their existing wind row. Missing direction, feels-like temperature, and speed remain visibly and accessibly unavailable.

Implementation is in `CatalogTimeLabScreen.kt`, `AtmosphericScene.kt`, `CompassDirection.kt`, and `UrbanParkWindBannerReading.kt`. Focused formatting tests are in `UrbanParkWindBannerReadingTest.kt`.

## Verification and evidence

Focused wind-banner and compass tests passed after the final code change. The debug APK built, installed, and ran on Pixel 3 XL serial `8AKY0M32X` at 1440 × 2960. Installed hourly captures show the banner changing from `E (29)` / `1 mph` at 7:00 AM to `SE (54)` / `5 mph` at 11:53 AM. The lower precipitation and humidity facts remain visible. Full screenshots, detail crops, commands, and limitations are indexed in `.codex/test-artifacts/193-urban-park-wind-banner/README.md`.

`python scripts/dev.py workflow` passed with the formal cycle 192 / OX-123 pointer still `PLANNED` / `DRAFT`. `git diff --check` passed.

`python scripts/dev.py test` completed 274 tests with 6 failures and 2 skipped. The failures were in `SimulatedCatalogSourceTest` (3), `DebugOx05AstronomySidecarTest` (1), `OpenMeteoCatalogMapperTest` (1), and `ScenePackResourceValidatorTest` (1); no failure was reported in the focused wind-banner tests.

Behavior and UI boards were created after implementation and device verification at the owner's direction. The rendered package is available for review; board approval remains pending. This report does not mark OX-124 `DONE` or activate a cycle. The open pointer remains cycle 192 / OX-123.

## Limits

Only the Pixel 3 XL in the active mph configuration was inspected. TalkBack, RTL, alternate unit settings, other worlds, and broad system acceptance were not run. Full-resolution device captures remain under `.codex/test-artifacts/193-urban-park-wind-banner/`; the UI board uses embedded review crops.
