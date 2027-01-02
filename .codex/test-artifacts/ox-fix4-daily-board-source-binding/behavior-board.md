# OX-FIX.4 behavior board

![Daily source binding behavior](behavior-board.png)

Editable source: [`behavior-board.dot`](behavior-board.dot); rendered vector: [`behavior-board.svg`](behavior-board.svg).

The board follows the implemented path from the active catalog, matching `CatalogWindow`, and selected instant into `DailyFixtureBindingResolver`. High/low retain provider or hourly-derived origin and their distinct support. Sun/moon event instants retain exact instants and source dates; moon phase stays date-associated. Missing and unsupported outcomes remain explicit. The forecast projection and existing solar/lunar scene consumers use the same daily binding contract.

Source references: `DailyFixtureBinding.kt`, `CanonicalForecastProjection.kt`, `SemanticScenePlan.kt`, and focused tests `DailyFixtureBindingTest`, `CanonicalForecastProjectionTest`, `SemanticScenePlanSolarPositionTest`, and `SemanticScenePlanLunarModelTest`.

The evidence note describes the archived Chicago response as partial: its unchanged bytes omit six fields that were not in its captured request. Mapper tests cover those fields with constructed responses. The tests provide source-derived behavioral evidence; they do not make the archive complete.

Board-format references from repository history: commit `0ec8af9` (2026-12-26) added paired behavior/UI board sources with truthful installed-evidence limits; `66d0ac2` (2026-12-26) and `6365d51` (2026-12-26) show editable diagram sources rendered to SVG and PNG. Those commits are references for documentation structure and rendering, not OX-FIX.4 evidence.
