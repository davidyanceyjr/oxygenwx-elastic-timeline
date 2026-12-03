# OX-124 — Urban Park wind banner

## Outcome

The Urban Park flag now carries the wind facts for the currently selected forecast time. A small wind glyph sits above a larger compass direction and feels-like temperature, with formatted speed and the configured unit on a separate line. The flag artwork keeps the reading legible against its perspective and fabric texture. The floating row retains precipitation and humidity without duplicating wind or feels-like temperature; other worlds keep their existing wind row.

The banner uses the selected projected weather values, so hourly scrubbing updates the inscription with the selected point. Missing direction, feels-like temperature, or speed remains unavailable in the visible reading and scene semantics. The implementation is in `CatalogTimeLabScreen.kt`, `AtmosphericScene.kt`, `CompassDirection.kt`, and `UrbanParkWindBannerReading.kt`; focused formatting coverage is in `UrbanParkWindBannerReadingTest.kt`.

## Approval and board package

The product owner approved the OX-124 behavior and UI artwork board packages on 2026-12-03. The behavior board is `.codex/concepts/OX-124-urban-park-wind-banner-behavior-board.dot`, with SVG and PNG renders. The UI artwork board is `.codex/concepts/OX-124-urban-park-wind-banner-ui-board.svg`, with a PNG render. The cycle record keeps the full SHA-256 fingerprint of every approved board artifact separately on OX-124.

The product owner approved this documentation package on 2026-12-03. The cycle plan and its approval fingerprints are archived at `.codex/history/plans/193-urban-park-wind-banner.md`.

## Verification and evidence

- Focused tests: `./gradlew :app:testDebugUnitTest --tests com.oxygen.weather.timeline.ui.UrbanParkWindBannerReadingTest --tests com.oxygen.weather.timeline.presentation.ForecastWindDirectionTest` — passed after the final banner code changes.
- Device install and launch: `python scripts/dev.py run --serial 8AKY0M32X` — debug build succeeded, APK installed, and `MainActivity` started on Pixel 3 XL serial `8AKY0M32X` at 1440 × 2960.
- Installed visual and interaction evidence: at 7:00 AM the banner reads `E (29)` / `1 mph`; after hourly scrubbing to 11:53 AM it reads `SE (54)` / `5 mph`. The lower precipitation and humidity facts remain visible. The final screenshots and detail crops are listed in `.codex/test-artifacts/193-urban-park-wind-banner/README.md`.
- Full suite: `python scripts/dev.py test` — 274 tests completed, 6 failed, and 2 were skipped. Failures: `SimulatedCatalogSourceTest` (3), `DebugOx05AstronomySidecarTest` (1), `OpenMeteoCatalogMapperTest` (1), and `ScenePackResourceValidatorTest` (1). The focused wind-banner and compass tests passed.
- Workflow and documentation: `python scripts/dev.py workflow` and `git diff --check` passed for the finalized package.

## Limits

Installed appearance and selected-time scrubbing were checked on one Pixel 3 XL using the active mph configuration. Other-world behavior is preserved in the screen's world-specific layout path, but was not installed and inspected during this slice. TalkBack, RTL, alternate unit settings, and broad system/device acceptance were not run. Full-resolution captures remain local under `.codex/test-artifacts/193-urban-park-wind-banner/`.
