# OX-FIX.6 behavior board

![Park placement behavior](behavior-board.png)

Editable vector source: [behavior-board.svg](behavior-board.svg). Rendered board: [behavior-board.png](behavior-board.png).

The board follows `UrbanParkFixturePlacements.catalog` and `.living`, the route composition attachments, current `CatalogTimelineView` inputs, and the typed OX-FIX.5 / hourly / daily references. It records the user's selected distinction: the current Park display support and the matching definition's exact binding support are separate facts. The 09:42 example is asserted in `CanonicalForecastProjectionTest.parkMuralDisplayCellAndTemperatureDefinitionKeepTheirSeparateSupports`.

The current weather and presentation paths are source-derived from `CatalogTimelinePresentation.kt`, `CatalogTimeLabScreen.kt`, `UrbanParkComposition.kt`, `LivingUrbanParkComposition.kt`, and `UrbanParkFixturePlacement.kt`. Sun/Moon entries are derived from the existing daily bindings and calculated scene values. The board reflects implementation source and focused tests; it is not a runtime trace or installed screen capture.
