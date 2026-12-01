# Urban Park location label experiment

This experimental change moves the selected location name onto the orange and blue mural seam beneath the lamp. The name uses the wall reader's painted text treatment, larger lettering, a deep navy pigment, and a narrower glyph scale to keep the name centered and legible within the mural. It is a 48 dp button that opens Locations with the search field focused and the keyboard visible.

The save flow takes four user actions:

1. Tap the painted name. Locations opens with search focused.
2. Type a query.
3. Submit with the keyboard Search action or the Search button. The first result is focused automatically.
4. Tap Save.

## Review boards

- Behavior source and renders: `behavior.dot`, `behavior.svg`, `behavior.png`.
- UI artwork source and render: `ui-artwork.svg`, `ui-artwork.png`.
- Board package approved by the product owner on 2026-12-01. The fingerprints below identify the exact approved board files.

| Board file | SHA-256 |
| --- | --- |
| `behavior.dot` | `f0fa289ccbb7e19d59fe9cff08aa44a5472cc1bda628b230ec5a995c85f401d0` |
| `behavior.svg` | `f48f439558389dfee5886cca89b102d68beddbecde419068327aa80e62b7b464` |
| `behavior.png` | `374b66ae6e138000b72ab6a57aeea8cdcda54bbf7ce1fd124e18d0afbfa62ef8` |
| `ui-artwork.svg` | `e57bb79bb413b95e6eb6ddf206a7d34b42125d220be1009208c59cafa762a29f` |
| `ui-artwork.png` | `0250e7db60b653492f12d998ceb5edcef13256f9f04226450776f57fc0f511a1` |

## Implementation map

- `app/src/main/java/com/oxygen/weather/timeline/presentation/scene/UrbanParkLocationSurface.kt` defines the label's mural geometry.
- `UrbanParkWallReader.kt` shares its painted-text treatment with the forecast reader.
- `scene-core/src/main/java/com/oxygen/weather/scenecore/ScenePaintedDataSurface.kt` supports horizontal glyph fitting before measuring and clipping the label.
- `app/src/main/java/com/oxygen/weather/timeline/ui/AtmosphericScene.kt` draws the label and exposes its 48 dp button target. `CatalogTimeLabScreen.kt` routes its tap to the location search entry point and leaves the label's gesture available on this scene.
- `app/src/main/java/com/oxygen/weather/timeline/MainActivity.kt` opens Locations in focused-search mode; `LocationSelectorPanel.kt` requests field focus and shows the keyboard.
- `app/src/androidTest/java/com/oxygen/weather/timeline/ui/LocationSelectorPanelTest.kt` covers focused entry.

## Verification and evidence

Commands and results:

- `python scripts/dev.py workflow` — passed; workflow remains `IDLE` and no roadmap slice or cycle was created.
- `python scripts/dev.py contract` — passed.
- `python scripts/dev.py build` — passed.
- `./gradlew :app:connectedDebugAndroidTest -Pandroid.testInstrumentationRunnerArguments.class=com.oxygen.weather.timeline.ui.LocationSelectorPanelTest` — passed on device `8AKY0M32X`; 2 tests, 0 failures.
- `python scripts/dev.py run` — installed the app on a Pixel 3 XL running Android 12.
- `git diff --check` — passed.

Installed-state evidence is retained under `.codex/test-artifacts/190-ox121-urban-park-location-label/`:

- `urban-park-centered.png` shows the final centered label on the mural.
- `location-search-focused-final.png` shows the Locations field focused with the keyboard open after tapping the label.
- `location-selector-tests.xml` contains the instrumentation test result.

The label was tapped on the installed device at screen coordinate `(335, 1273)`. The resulting accessibility/UI tree exposed `Locations` and `Search places`, and the installed screenshot shows the focused field and keyboard. The artwork board embeds the final mural crop and focused-search screenshot for review.

Verification is scoped to the changed location flow on one installed device. It does not establish broad accessibility, RTL, or cross-device acceptance.
