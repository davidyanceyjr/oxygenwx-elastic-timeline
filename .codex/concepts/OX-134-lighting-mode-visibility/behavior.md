# OX-134 behavior board

**Status:** Implementation evidence for Gate 2 owner review; approval is pending.

The adjacent DOT source and SVG/PNG render map the actual `SelectedTimeLightingProjection` data path and its six treatments. The projector consumes the existing selected instant, solar elevation, and complete supplied sunrise/sunset pair. It returns no frame when those inputs are unavailable. It does not alter OX-131 phase/event semantics or weather and timeline behavior.

The first and last 30° of solar elevation around the horizon define the visual blue-hour/night split at −12°. Within daylight, the projection blends from dawn treatment over the first 15% of daylight, interpolates the continuous daylight tint from solar elevation through the middle 55%, then blends into sunset treatment over the final 30%. The same selected lighting mode also drives the decorative star opacity in Urban Park.

**Source references:** `app/src/main/java/com/oxygen/weather/timeline/presentation/scene/SelectedTimeLighting.kt`, `FirstCityTheme.kt`, `FirstCityComposition.kt`, and `app/src/main/java/com/oxygen/weather/timeline/ui/AtmosphericScene.kt`.

**Evidence:** `.codex/test-artifacts/214-ox134-lighting-mode-visibility/README.md` records the installed verification, selected-state captures, XML selection confirmations, and limitations. Automated tests were not run because they were not authorized by the plan.
