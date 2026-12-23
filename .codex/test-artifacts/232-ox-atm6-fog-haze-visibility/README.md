# OX-ATM.6 implementation evidence

Cycle: `232-ox-atm6-fog-haze-visibility`  
Slice: `OX-ATM.6`  
Stage: implementation; visual acceptance remains open

## Source and mapping

- `SceneReading.weatherEvents` carries the exact event list from the source
  hour covering `selectedInstant`; it retains the event identities and marks
  the list `SUPPLIED`. No event is inferred from visibility.
- `SceneReading.visibilityKm` uses the independent `VISIBILITY_KM` point track
  and keeps its existing support and evidence.
- Park authorization accepts only `FOG`, `FREEZING_FOG`, and `HAZE_SMOKE`.
  The identities remain in the selected reading; `FREEZING_FOG` adds no frost
  treatment.
- With an authorized event and supported finite visibility `v` in 0–500 km,
  ridge blend is `0.30 - 0.24 * (v / 500)`. Thus 0 km maps to 0.30 and 500 km
  maps to 0.06. Missing or invalid visibility uses the positive event-only
  fallback 0.18. The curve is monotonic non-increasing and clamped to 0–0.30.
  Visibility alone, and unknown or clear events, map to no treatment.
- The render uses one .45–.56 viewport-height band in the Park background
  pass, before clouds, near planes, precipitation, and inscriptions. It adds
  no per-frame collection or source read.

## Verification performed

- `./gradlew :app:compileDebugKotlin` — PASS.
- `./gradlew :app:assembleRelease` — PASS; Gradle emitted
  `app-release-unsigned.apk`.
- `adb install -r app/build/outputs/apk/release/app-release.apk` — FAIL before
  device mutation because that filename does not exist; the built release
  artifact is unsigned and was not installable with the project configuration.
- `./gradlew :app:assembleDebug` — PASS.
- `adb install -r app/build/outputs/apk/debug/app-debug.apk` — PASS on the
  attached Pixel 3 XL. A debug capture was inspected but discarded because the
  visible route was the synthetic Chicago replay, not valid fog/haze evidence.
- Device catalog database inspection found stored LIVE Open-Meteo Chicago
  `forecast-28d` records. One stored record contains `FOG` at
  `2027-01-02T13:00:00Z` through `2027-01-02T18:00:00Z`, with visibility
  0.02–0.10 km. Its provenance is `open-meteo-forecast-api` and its recorded
  `asOf` is `2026-12-09T12:00:00Z`.
- The installed debug catalog picker rejected exact-time selection for this
  LIVE record: its exact-time route is limited to approved debug replay and
  SIMULATED window-boundary scenarios. A direct LIVE activation without force
  refresh was also rejected by the debug activation contract; adding force
  refresh with the exact selected instant was rejected by the same exact-time
  restriction before loading. The cached source record is not substituted for
  installed visual evidence.
- On 2026-12-23, the attached device acquired newer LIVE Chicago
  `forecast-28d` records (`asOf` 2026-12-23T20:49:32.735040Z; retrieved
  2026-12-23 20:49:34 UTC). The newest catalog spans valid times
  2026-12-09T06:00:00Z through 2027-01-06T06:00:00Z and contains no `FOG`,
  `FREEZING_FOG`, or `HAZE_SMOKE` events. The older cached Jan 2 fog hour is
  absent from this newer snapshot. The ordinary saved-location View flow
  returned to the existing synthetic Jan 5 scene, so it did not provide a
  source-backed installed comparison.
- Captured the installed screen at `/tmp/ox-atm6-current.png` during this
  check. Its accessibility state reports Tuesday, January 5 and does not
  identify a LIVE source; it is not accepted as either comparison capture.
- `git diff --check` — result recorded after source edits (see closeout
  response).
- Focused mapping tests and all other automated tests — NOT RUN; separate
  authorization is required by the approved plan.

## Owner-directed installed DEBUG comparison (2026-12-23)

The owner directed using the `#DEBUG` catalog workflow to build a catalog for
this test. The typed replay was extended with independently supported
visibility at the event hour and a same-visibility no-event control. The
screens remain visibly labeled DEMO DATA / REPLAY captured from SIMULATED.
This is installed DEBUG evidence, not LIVE-source evidence.

- Device: attached Pixel 3 XL (`8AKY0M32X`), installed debug build.
- Recording: Chicago `sg11-visibility-wind-typed-v2`, captured from SIMULATED,
  catalog asOf `2026-10-28T12:00:00Z`.
- Supported event state: selected `2026-10-28T14:00:00Z` (Oct 28, 9:00 AM
  CDT). The stored fact has event `FOG`, source code 45, provider
  `oxygen-debug-sg11`, `CLOUDY` condition, and `visibilityKm=0.3`. Its
  `VISIBILITY_KM` point support includes the selected instant. The mapping
  produces ridge blend `0.299856` from the approved curve.
- Neutral comparison: selected `2026-10-28T21:00:00Z` (Oct 28, 4:00 PM CDT)
  in the same recording. The stored fact has no weather events and the same
  `visibilityKm=0.3`, independently declared in `VISIBILITY_KM` point
  support. The scene remains neutral despite low visibility alone.
- Installed captures:
  `captures/debug-catalog-fog-2026-10-28-0900.png` and
  `captures/debug-catalog-neutral-2026-10-28-1600.png`.
- Visual observation: the FOG state shows the bounded haze band behind the
  skyline and leaves the sign, forecast card and selected-time readout legible.
  The no-event 4:00 PM control has no band. Opening the catalog and switching
  selected time showed no obvious interruption; no performance benchmark or
  resource profiler was run.
- `./gradlew installDebug` — PASS on the attached Pixel 3 XL. This built and
  installed the modified DEBUG catalog fixture and picker validation.
- `git diff --check` — PASS after source and evidence edits.
- Focused pure mapping tests — NOT RUN; automated tests remain outside the
  approved verification.

This comparison exercises the visibility response curve at one supported
value and directly demonstrates that the same low visibility does not activate
the veil without an authorized event. It does not establish LIVE-source
behavior or by itself demonstrate every boundary and monotonicity case.

## Gate 2 documentation package

- Behavior: `behavior-board.md`, editable `behavior-board.dot`, rendered
  `behavior-board.svg` and `behavior-board.png`.
- UI artwork and installed comparison: `ui-artwork-board.md`, editable
  `ui-artwork-board.svg` and rendered `ui-artwork-board.png`.
- The package documents actual source behavior and the two installed DEBUG
  screenshots, including their synthetic-data limitation. Owner approved the
  complete behavior and UI-artwork package on 2026-12-23; exact board hashes
  are recorded in the cycle plan.
