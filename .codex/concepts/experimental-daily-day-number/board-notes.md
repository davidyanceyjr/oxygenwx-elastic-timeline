# Experimental daily day-number board package

**Status:** Both boards approved by the product owner on 2026-12-11. The approved package describes the implemented behavior and appearance.

## Behavior proposal

- Show the local calendar day number (`13`, `14`, …, `31`) on the daily timeline. Do not add a month name.
- On the active-catalog timeline, place the number below that day's forecast icon. Center it vertically on the horizontal rail so the rail crosses the glyph.
- Keep every date number at the same size and weight. When its local date is focused, change only its color to the warm gold used by the focused forecast value. Existing weekday and temperature emphasis remains animated.
- Remove the fixed center dot and short vertical playhead tick. The existing focused-label animation conveys focus.
- Keep the blue NOW-day tint distinct: it tracks actual local now and does not move with the selected focus.
- During the hourly transition, daily day-number labels fade out. Selection, gestures, forecast facts, and hourly readouts remain unchanged.
- Fixture/debug has no daily weather-icon row; its day numbers sit centered on that renderer's daily rail.

## Code mapping

- Active catalog: `app/src/main/java/com/oxygen/weather/timeline/ui/CatalogTimeLabScreen.kt`
- Fixture/debug: `app/src/main/java/com/oxygen/weather/timeline/ui/ElasticForecastTimeline.kt`

## Review evidence

- Before implementation: `.codex/test-artifacts/pre-implementation-daily-date.png`
- Focused day 11, initial implementation: `.codex/test-artifacts/experimental-daily-date-focused.png`
- Focused day 12, initial implementation: `.codex/test-artifacts/experimental-daily-date-next-day.png`
- Final color-only focus: `.codex/test-artifacts/experimental-daily-date-color-only.png`
- Final color-only focus after selecting the next day: `.codex/test-artifacts/experimental-daily-date-color-only-next-day.png`

The focused timeline tests and debug build/install passed. The full unit suite reported eight failures in unrelated astronomy, Open-Meteo, scene-pack environment setup, and scene-weather fixture checks. The screenshots are installed device evidence for the shown active-catalog state, not a broad device/system acceptance claim.

## Approval record

The product owner approved both boards on 2026-12-11 after reviewing the rendered behavior and artwork boards. No additional constraints were added. SHA-256 fingerprints of the approved board files:

| File | SHA-256 |
|---|---|
| `behavior.dot` | `b41920c9d0c637a17ba2b23d96df9879d6348343e8d3abf216400dfddfcce03f` |
| `behavior.svg` | `dd40a65a84aa37552fd0f7a23b73109bfe94debe5c3abf034c4adb7a6c858bc8` |
| `behavior.png` | `c8936049f765a8d7d2170ca4cbb3b611234003ad709fa1964f03938565bb124e` |
| `ui-artwork.svg` | `641a8286d1606a1fd047a1e7edff640bddcc7aaf0264bf945300730576588553` |
| `ui-artwork.png` | `43419f5c45c2b9cfc5f10a161d677cc272b4db4acca623a5d269461bb414feec` |

## Verification record

- `python scripts/dev.py workflow` — passed before implementation; the repository pointer remains `IDLE` under the owner-directed experimental sequence.
- `python scripts/dev.py test` — 323 tests completed, 8 failed, 2 skipped. Failures: `DebugOx05AstronomySidecarTest.authored sidecar is fixture scoped and recomposes both approved selected states` (assertion); `OpenMeteoCatalogSourceTest.captured response is published as partial catalog` (expected 1056, got 672); `ScenePackResourceValidatorTest.acceptsBaselineAndOliveBuilderArtifactsAndMatchesBuilderIdentity` (`OX91_PACK_BASELINE_ARTIFACT` unset); and five `SharedSceneWeatherDecisionTest` cases rejected because their test catalog names support outside the 28-day window. These failures are outside the two changed timeline renderers.
- `./gradlew :app:testDebugUnitTest --tests com.oxygen.weather.timeline.presentation.InstantTimeAxisTest --tests com.oxygen.weather.timeline.presentation.ElasticTimeAxisTest --tests com.oxygen.weather.timeline.ui.TimelineTapMotionTest` — passed after the final presentation change.
- `python scripts/dev.py run --serial 8AKY0M32X` — debug build and device installation passed.
- Installed interaction check: tapping the adjacent daily item moved focus from day 11 to day 12; the focused date changed color only. The fixed center dot/tick was absent in the final capture.
- `git diff --check` — passed.

Actual captures remain in `.codex/test-artifacts/`: `pre-implementation-daily-date.png`, `experimental-daily-date-color-only.png`, and `experimental-daily-date-color-only-next-day.png`. The workspace's existing ignore rule keeps test artifacts local; this tracked note records their paths and observations.

**Limitations:** installed evidence covers the active-catalog daily timeline on the connected Pixel 3 XL. Fixture/debug was changed for presentation parity but was not separately installed and captured. No RTL, TalkBack, broad accessibility, or system matrix was run.
