# Long city names on the Urban Park location sign

**Review state:** Board package prepared from the implemented experiment; owner review pending. This board documents the result and does not itself authorize a commit or push.

## Behavior and implementation

- The city row first attempts one-line rendering through its established 26 px to 12 px text-size range. It prefers fewer lines, so a name stays on one line whenever it fits.
- If no one-line size fits, the data surface wraps at spaces. A single token wider than the region is split at character boundaries using Java `BreakIterator` with `Locale.ROOT`.
- The city has a two-line maximum. Every resulting line must fit the city region's width and height. The administrative area uses its own one-line row. Existing full-location accessibility description is unchanged.
- Code: [AtmosphericScene.kt](../../app/src/main/java/com/oxygen/weather/timeline/ui/AtmosphericScene.kt) configures the city style (`maxLines=2`, `preferFewerLines=true`) separately from the one-line administrative-area style. [ScenePaintedDataSurface.kt](../../scene-core/src/main/java/com/oxygen/weather/scenecore/ScenePaintedDataSurface.kt) measures, wraps and centers the glyph paths, including the overlong-token split.
- A name that still exceeds the configured two-line region yields no glyph path; the UI test covers the ten selected cities plus an unbroken long-token control. It does not claim every arbitrary Unicode string can fit.

## Ten installed city checks

All ten city labels were selected on the connected Pixel 3 XL and captured in the installed app. The focused instrumentation test checks that each label produces a glyph path contained in its city region. San Cristóbal de La Laguna exercises two city rows; the other nine fit on one row.

| City label shown | Pixel capture | Fit |
| --- | --- | --- |
| San Francisco | [capture](../test-artifacts/long-city-sign-investigation/san-francisco-pixel3xl.png) | One line |
| Puerto Rico | [capture](../test-artifacts/long-city-sign-investigation/puerto-rico-pixel3xl.png) | One line |
| San Cristóbal de La Laguna | [capture](../test-artifacts/long-city-sign-investigation/san-cristobal-pixel3xl.png) | Two city lines; area remains separate |
| Santa Cruz de Tenerife | [capture](../test-artifacts/long-city-sign-investigation/santa-cruz-tenerife-pixel3xl.png) | One line |
| Ho Chi Minh City | [capture](../test-artifacts/long-city-sign-investigation/ho-chi-minh-city-pixel3xl.png) | One line |
| Rio de Janeiro | [capture](../test-artifacts/long-city-sign-investigation/rio-de-janeiro-pixel3xl.png) | One line |
| Buenos Aires | [capture](../test-artifacts/long-city-sign-investigation/buenos-aires-pixel3xl.png) | One line |
| Thiruvananthapuram | [capture](../test-artifacts/long-city-sign-investigation/thiruvananthapuram-pixel3xl.png) | One line |
| St Petersburg | [capture](../test-artifacts/long-city-sign-investigation/st-petersburg-pixel3xl.png) | One line |
| San Sebastian | [capture](../test-artifacts/long-city-sign-investigation/san-sebastian-pixel3xl.png) | One line |

## Verification evidence

- `./gradlew :app:connectedDebugAndroidTest -Pandroid.testInstrumentationRunnerArguments.class=com.oxygen.weather.timeline.presentation.scene.UrbanParkLongCityNameFitTest` — Pixel 3 XL, Android 12: 1 test passed, 0 failures.
- `./gradlew :app:testDebugUnitTest --tests 'com.oxygen.weather.timeline.presentation.scene.UrbanParkLocationSignTest'` — passed.
- `python scripts/dev.py run` — installed and launched the debug app for the device captures.
- `git diff --check` — passed after implementation.
- Full-screen installed captures and command details: [.codex/test-artifacts/long-city-sign-investigation/README.md](../test-artifacts/long-city-sign-investigation/README.md).

## Package files

- Behavior board source and renders: `experimental-long-city-sign-behavior.dot`, `.svg`, `.png`.
- UI artwork source and render: `experimental-long-city-sign-ui-artwork.svg`, `.png`. The SVG embeds the zoomed Pixel sign captures so the artwork board remains self-contained.
