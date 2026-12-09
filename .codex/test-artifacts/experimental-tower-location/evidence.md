# Experimental tower information placement evidence

## Scope delivered

Moved the Urban Park location, current local time, selected-date weekday, and selected month/date overlays from the wooden kiosk to the black tower panel. The four values appear in that order. Updated the location accessibility description and its tappable region to follow the tower label. The three underlying scene image planes do not contain those data labels, so they remain unchanged; no forecast values, timeline, weather rendering, or other theme were modified.

## Device evidence

- Device: connected Pixel 3 XL (`8AKY0M32X`), app package `com.oxygen.weather.timeline`.
- Baseline capture: `baseline-pixel.png`.
- Installed view: `tower-location-pixel-final.png`.
- Location target interaction: `location-target-tap.png` shows the existing Locations selector after tapping the tower label. The UI hierarchy exposed `Choose location for Florence, AL` at device bounds `[710,685][950,853]`; tapping its center opened the selector.
- Install and launch: `python scripts/dev.py run --serial 8AKY0M32X` — build successful, streamed install successful, app launched.
- Capture: `python scripts/dev.py screenshot --serial 8AKY0M32X --output .codex/test-artifacts/experimental-tower-location/tower-location-pixel-final.png`.

Visual review confirms the row order and readable light text on the tower. The wooden kiosk's data panel is blank. Device states beyond this Urban Park view and its location selector were not checked.

## Verification

- `./gradlew :app:testDebugUnitTest --tests 'com.oxygen.weather.timeline.presentation.scene.UrbanParkDateSignTest' --tests 'com.oxygen.weather.timeline.presentation.scene.UrbanParkLocationSignTest'` — PASS.
- Final `python scripts/dev.py test` — 285 tests completed, 6 failed, 2 skipped. Failures: `SimulatedCatalogSourceTest` (3), `DebugOx05AstronomySidecarTest` (1), `OpenMeteoCatalogMapperTest` (1), and `ScenePackResourceValidatorTest` (1). No Urban Park placement/date test failed.
- `git diff --cached --check` — PASS before final commit.

## Review limits

Only the installed Pixel 3 XL Urban Park screen, its location-target action, and focused placement/date tests were checked. No broad accessibility, RTL, font-scale, landscape, or motion matrix was run.
