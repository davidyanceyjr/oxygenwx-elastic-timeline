# Cycle 200 / OX-129 — selected-location population on the Urban Park sign

## Outcome

The Open-Meteo location population is optional from parsing through Room and the selected-location presentation state. When present, the Urban Park sign renders `POP: <integer>` above “Welcome To” on the same projected foreground face as the other lettering. Missing values are omitted. The installed Pixel selection flow changed the sign from Florence `POP: 40026` to Chicago `POP: 2664452`, then back to Florence `POP: 40026`.

## Installed captures

All images are actual captures from the connected Pixel 3 XL (`8AKY0M32X`, Android 12, 1440 × 2960):

- `captures/before-pixel.png` — before implementation, Florence, without the population line.
- `captures/selected-chicago-pixel.png` — after selecting Chicago, Illinois; shows `POP: 2664452` above “Welcome To,” with Chicago and IL below.
- `captures/after-florence-pixel.png` — after restoring Florence, Alabama; shows `POP: 40026` above “Welcome To,” with Florence and AL below.

The Chicago value came from its geocoding result. It was not supplied as an app constant. The app was left with Florence selected. Board artwork uses a separate capture referenced in the approved board package.

## Verification

- `./gradlew :app:testDebugUnitTest --tests 'com.oxygen.weather.timeline.data.openmeteo.OpenMeteoPlaceSearcherTest' --tests 'com.oxygen.weather.timeline.presentation.scene.UrbanParkLocationSignTest' --tests 'com.oxygen.weather.timeline.presentation.CanonicalForecastProjectionTest' --tests 'com.oxygen.weather.timeline.ui.LocationSelectorControllerTest' --console=plain` — passed: 43 tests, 0 failures, 0 errors, 0 skipped. The focused XML reports are in `unit/`.
- `./gradlew :app:connectedDebugAndroidTest -Pandroid.testInstrumentationRunnerArguments.class=com.oxygen.weather.timeline.data.catalog.CatalogStorageDatabaseTest --console=plain` — passed on the Pixel 3 XL: 11 tests, 0 failures, 0 errors, 0 skipped. Coverage includes saved-location population round-trip/enrichment and v3-to-v4 migration with legacy population absent. The instrumentation XML and relevant per-test logs are in `instrumentation/`. The instrumentation runner reset app data; the Florence/Chicago selections were made afterward through the app.
- `python scripts/dev.py run --serial 8AKY0M32X` — debug build, install, and launch passed.
- Device interaction — tapped the blue sign to open Locations, searched Chicago, selected “Chicago, Illinois,” and saved it; the installed sign showed `POP: 2664452`. Searched Florence, selected “Florence, Alabama,” and saved it; the sign returned to `POP: 40026`.
- `python scripts/dev.py workflow` — `Workflow scaffold: OK`; the existing pointer remains `IDLE`.
- `git diff --check` — passed at final review.

Focused XML reports prove optional geocoding parsing, candidate-selection propagation, selected view state, sign text/accessibility/geometry, and Room persistence/migration. Population-absent sign presentation is covered by unit tests, and legacy absence is covered by migration instrumentation. A separate installed no-population location was not exercised.

## Approved boards

The product owner approved the complete behavior and UI artwork package on 2026-12-08 after reviewing both rendered boards on display `:0`. The package paths and SHA-256 fingerprints are recorded in `docs/ROADMAP.md` under OX-129.

## Scope and limits

Verification used one Pixel 3 XL and two selected U.S. locations. The selected-location flow itself was preserved. No broad app test, RTL, TalkBack, or system/environment matrix was run. No forecast-selection, weather-fact, date/time, or other-theme changes were included.
