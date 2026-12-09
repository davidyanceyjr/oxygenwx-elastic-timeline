# Cycle 200 — OX-129 selected-location population on the Urban Park sign

## Retrospective scope and sequence

The owner explicitly authorized the experimental reverse sequence. Implementation and focused verification preceded board preparation. The owner approved the implementation before boards were created; then approved the full behavior and UI artwork package before evidence closeout. This retrospective record does not claim plan review or board approval before implementation. `.codex/current.md` was IDLE and remains IDLE; the existing roadmap status roster and prior cycle records were left unchanged.

## Objective

Carry optional Open-Meteo location population through search candidates, saved-location Room records, and selected-location state. Show `POP: <integer>` above “Welcome To” on the Urban Park sign’s foreground perspective plane when available; omit it when absent. Retain city and administrative-area lines below. Preserve location selection, forecast selection, weather facts, date/time, and other themes.

Dependencies: WX.17, WX.18, WX.19, and OX-128.

## Acceptance and verification

- Geocoding fixture maps Florence, Alabama population 40026 and retains absence for a row without population.
- Candidate selection carries its nullable population; sign presentation updates from `40026` to another selected value and omits the line for null.
- Room v3-to-v4 migration preserves an existing saved location with population absent; repository persistence can enrich and round-trip a supplied population.
- The connected Pixel 3 XL shows Florence `POP: 40026`; saving Chicago changes the sign to provider result `POP: 2664452`; restoring Florence returns `POP: 40026`.
- Exact commands, test XML, captures, and evidence limits are in `.codex/test-artifacts/200-ox129-population-sign/README.md`.

Commands and results:

- Focused unit tests: `./gradlew :app:testDebugUnitTest --tests 'com.oxygen.weather.timeline.data.openmeteo.OpenMeteoPlaceSearcherTest' --tests 'com.oxygen.weather.timeline.presentation.scene.UrbanParkLocationSignTest' --tests 'com.oxygen.weather.timeline.presentation.CanonicalForecastProjectionTest' --tests 'com.oxygen.weather.timeline.ui.LocationSelectorControllerTest' --console=plain` — passed, 43 tests.
- Focused device instrumentation: `./gradlew :app:connectedDebugAndroidTest -Pandroid.testInstrumentationRunnerArguments.class=com.oxygen.weather.timeline.data.catalog.CatalogStorageDatabaseTest --console=plain` — passed, 11 tests on Pixel 3 XL / Android 12.
- `python scripts/dev.py run --serial 8AKY0M32X` — build, install, and launch passed.
- `python scripts/dev.py workflow` — scaffold valid; state IDLE, unchanged.
- `git diff --check` — passed.

No broad app/system/accessibility matrix was run. A separate installed no-population location was not available in the exercised device states; null presentation and legacy null migration were checked by focused tests.

## Approved boards

The owner approved both complete packages on 2026-12-08 after implementation and verification. The behavior package governs optional parse and storage, nullable legacy compatibility, selected-location propagation, present/absent sign states, and unchanged behavior boundaries. The artwork package governs the projected sign placement and includes a live installed Pixel capture.

Behavior board package:

- `.codex/concepts/EXP-2026-12-population-sign-behavior.dot` — `e86253e4b5839dfc3e5f33e0799fcd723bacc3df679ce62deac7f8c25c8667b7`
- `.codex/concepts/EXP-2026-12-population-sign-behavior.svg` — `9578009dc0776e0a51e90ca01bee02f9795b1168151903c76c133a41fae7f710`
- `.codex/concepts/EXP-2026-12-population-sign-behavior.png` — `f3da4a054ef9ccb10cb2bc457968c5f4f9bb5ac9e624514ac6a24777926e6bc5`
- `.codex/concepts/EXP-2026-12-population-sign-board.md` — `fe4512a04f1fa35e74fe07b5b943cfb3d4cc6205768407b64472be29cfc2907c`

UI artwork board package:

- `.codex/concepts/EXP-2026-12-population-sign-ui-artwork.svg` — `168d8597ded7e2b370e5e7d722e9de1d092cebaeeab6e5148aff6df319cad2ad`
- `.codex/concepts/EXP-2026-12-population-sign-ui-artwork.png` — `769e6a1c15ee37a9c1e852a5fb8892a63881d58f457c7497504950b0e3cb9aaa`
- `.codex/concepts/EXP-2026-12-population-sign-installed-pixel.png` — `1afe7a9f0a3a900775b86bf0f52f1ef126156ddd30cc17805ccc824f488cfa93`

## Closeout

Cycle 200 / OX-129 is complete. Roadmap OX-129 records DONE with the accepted package fingerprints and evidence target. The cycle pointer remains IDLE, preserving the existing workflow state.
