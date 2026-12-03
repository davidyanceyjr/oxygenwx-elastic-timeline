# Cycle 193-urban-park-wind-banner

Date: 2026-12-03
Roadmap item: OX-124

## Outcome

Completed the selected-time Urban Park wind banner. The installed flag displays direction, feels-like temperature, and formatted speed; hourly scrubbing changes those values with the selected point. Precipitation and humidity remain in the lower row. The other-world wind row remains in its world-specific screen path. This cycle followed the product owner's authorized reverse sequence: implementation and device verification preceded the approved behavior and UI artwork boards, followed by the approved documentation package.

## Slice outcome

- **OX-124 — DONE:** The defined installed-state and interaction exit is evidenced by the Pixel captures and hourly scrub record. Focused wind-banner and compass tests passed. The full-suite failures and untested conditions are captured below and in the linked report. Evidence: `.codex/test-artifacts/193-urban-park-wind-banner/README.md`, `docs/reports/ox124-urban-park-wind-banner.md`.

## Verification actually performed

- `./gradlew :app:testDebugUnitTest --tests com.oxygen.weather.timeline.ui.UrbanParkWindBannerReadingTest --tests com.oxygen.weather.timeline.presentation.ForecastWindDirectionTest` — passed after the final banner code changes.
- `python scripts/dev.py test` — 274 tests completed, 6 failed, 2 skipped. Failures: `SimulatedCatalogSourceTest` (3), `DebugOx05AstronomySidecarTest` (1), `OpenMeteoCatalogMapperTest` (1), and `ScenePackResourceValidatorTest` (1).
- `python scripts/dev.py run --serial 8AKY0M32X` — debug build succeeded, APK installed, and `MainActivity` started on Pixel 3 XL serial `8AKY0M32X`.
- Installed captures show `E (29)` / `1 mph` at 7:00 AM and `SE (54)` / `5 mph` at 11:53 AM after hourly scrubbing; precipitation and humidity remain visible.
- Product owner approved the behavior and UI artwork board packages on 2026-12-03. Per-artifact SHA-256 fingerprints are in the archived plan manifest.
- Product owner approved the documentation package on 2026-12-03.
- `python scripts/dev.py workflow` — passed with the repository pointer returned to IDLE.
- `git diff --check` — passed on the finalized changes.

## Evidence and limits

The full installed screenshots and detail crops are under `.codex/test-artifacts/193-urban-park-wind-banner/`; the evidence index is `.codex/test-artifacts/193-urban-park-wind-banner/README.md`. Only one Pixel 3 XL in the active mph configuration was inspected. Other-world layout is preserved by the world-specific screen path but was not installed and inspected during this slice. TalkBack, RTL, alternate units, and broad device/system acceptance were not run. Full test-suite failures are reported above; focused wind and compass tests passed. Archived plan: `.codex/history/plans/193-urban-park-wind-banner.md`.
