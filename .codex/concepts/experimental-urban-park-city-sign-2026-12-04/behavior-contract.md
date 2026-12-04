# Experimental behavior contract: Urban Park city sign

**Review state:** Post-implementation proposal; owner board approval pending. This experimental package has no roadmap slice ID or cycle record.

## Intended behavior

- The Urban Park sign keeps its selected-date fixtures at the top: full weekday, then month and day. The blue slate directly below shows the city and its first administrative area; the current local clock sits below the location value.
- The sign does not print a country, `LOCATION`, or `LOCAL TIME` heading. US state and territory names and Canadian province names use postal abbreviations. Typed provider areas such as `Province of Florence` and `Parish of St. Andrew` compact to `Florence, Prov.` and `St. Andrew, Par.`.
- Location text and the sign clock are independent of forecast scrubbing. A scrub changes the selected forecast instant, its date, and selected-time weather facts. It does not change the displayed location or move the current clock to the selected forecast time.
- The clock uses `LocalAppClock` and the selected location's zone, formats as `h:mm AM/PM`, and refreshes by the minute. Changing the selected place can change both the city/region and its time zone. A transient **View** preview can show another place without saving it.
- The location text region spans the blue slate's modeled width and follows its upper edge. Its lower edge ends 3 reference pixels above the time region at a 2960 px reference height. The time region remains horizontal at its prior geometry.
- Accessibility content includes the location and local time values even though the sign has no visible fixture headings.

## Code map

| Behavior | Implementation source |
|---|---|
| City plus compact administrative area, with no country | `app/src/main/java/com/oxygen/weather/timeline/data/catalog/PlaceSearch.kt` (`sceneDisplayLabel`) |
| Transient View passes the candidate label into the scene | `app/src/main/java/com/oxygen/weather/timeline/ui/LocationSelectorController.kt`; `app/src/main/java/com/oxygen/weather/timeline/data/catalog/CatalogActivationCoordinator.kt` |
| Location label and current local time formatting | `app/src/main/java/com/oxygen/weather/timeline/presentation/scene/UrbanParkLocationSign.kt` |
| Minute clock, separated from selected forecast instant | `app/src/main/java/com/oxygen/weather/timeline/ui/AtmosphericScene.kt` (`CatalogUrbanParkScene`) |
| Slate text projection and 3 px gap; unchanged horizontal time region | `app/src/main/java/com/oxygen/weather/timeline/presentation/scene/UrbanParkLocationSurface.kt` |
| Selected-date display remains on the upper boards | `app/src/main/java/com/oxygen/weather/timeline/ui/AtmosphericScene.kt` and the existing Urban Park date-sign projection |

## Evidence available

- Connected Pixel 3 XL (`8AKY0M32X`), 1440 × 2960. Final geometry capture: `.codex/test-artifacts/experimental-city-sign-2026-12-04/pixel3xl-location-box-after.png`.
- Installed scrub comparison: `.codex/test-artifacts/experimental-city-sign-2026-12-04/pixel3xl-city-sign-after-scrub.png`. It shows `Florence, Tuscany` and `8:35 PM` on the sign while the selected forecast time is `4:42 PM`; the preview used **View** and was not saved.
- Evidence index and device/interaction notes: `.codex/test-artifacts/experimental-city-sign-2026-12-04/README.md`.
- Focused tests passed for `UrbanParkLocationSignTest`, `LocationSelectorControllerTest`, and `PlaceSearchSceneDisplayLabelTest`; the geometry-focused `UrbanParkLocationSignTest` passed again after the perspective adjustment. The debug app built, installed, and launched on the Pixel, and the focused scrub interaction was observed.

This package describes the approved implementation for review. It does not create a formal roadmap plan, assert roadmap acceptance, or claim broad accessibility/system coverage.
