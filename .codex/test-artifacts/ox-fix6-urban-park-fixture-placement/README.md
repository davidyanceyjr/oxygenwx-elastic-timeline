# OX-FIX.6 — Urban Park fixture placement

## Result

Added a Park-owned typed placement declaration to the active Catalog Park composition and `LivingUrbanParkComposition`. It identifies the current catalog-route mural, clock/date, placard, banner, Sun, and Moon relationships, with a separate entry set for the alternate Living Park route. The declarations point to existing definition, hourly/daily field, scene field, or context identities; they do not select values or add geometry. The World3 proof route may reuse `UrbanParkComposition`, but carries no Park placement declaration.

For current temperature, apparent temperature, and banner wind, the declaration records both current and definition/binding support. The current catalog presentation chooses its row through `supportedPointFactAt` representative cells. The `weather.temperature` definition delegates to the exact hourly slot resolver. A focused test confirms the distinction at 09:42: the existing Park view displays the 10:00 row while the definition resolves the 09:00 row. Existing renderers still receive their existing inputs.

The Sun rows link the sunrise definition and existing sunset field to the exact date-associated event pair used by the path and lighting projections. The Sun's selected-time calculated position is a separate relationship. The Moon visual row references the calculated lunar state; provider moonrise, moonset, and phase remain in the inventory as unplaced daily data.

## Placement board and baseline

- [Source-derived placement board](placement-board.md) includes the installed baseline and the source-to-surface inventory.
- Editable diagram: [placement-board.dot](placement-board.dot).
- Rendered diagram: [placement-board.svg](placement-board.svg), [placement-board.png](placement-board.png).
- Installed baseline: [urban-park-current-screen.png](../../../docs/evidence/urban-park-current-screen-2026-12-30/urban-park-current-screen.png), Pixel 3 XL, 1440 × 2960, captured 2026-12-30.

This change does not alter visible renderer inputs or geometry, so no after-install capture was made. The baseline capture remains the installed visual evidence; the new declaration and focused tests are source-derived evidence, not a new installed acceptance claim.

## Behavior and UI boards

- [Behavior board](behavior-board.md), with editable vector source [behavior-board.svg](behavior-board.svg) and rendered [PNG](behavior-board.png), documents route attachment, the separate current and binding support contracts, and derived Sun/Moon inputs.
- [UI artwork board](ui-artwork-board.md), with editable vector source [ui-artwork-board.svg](ui-artwork-board.svg) and rendered [PNG](ui-artwork-board.png), labels the existing installed baseline surfaces. It contains no after-state claim.

Both PNGs were rendered with `rsvg-convert -o <board>.png <board>.svg`. The UI vector embeds a scaled copy of the installed capture; the original capture is unchanged. Both boards were opened side by side on display `:0` using borderless 960 × 1040 `feh` windows.

## Verification

Two focused compile issues were corrected during implementation: the `LivingUrbanParkComposition` accessor was made internal to match the internal map type, and tests now narrow the nullable map on the shared composition type before inspecting it. The final command below passed.

```text
./gradlew :app:testDebugUnitTest --tests com.oxygen.weather.timeline.presentation.scene.UrbanParkFixturePlacementTest --tests com.oxygen.weather.timeline.presentation.CanonicalForecastProjectionTest --tests com.oxygen.weather.timeline.presentation.SceneDataFixtureDefinitionTest --tests com.oxygen.weather.timeline.presentation.scene.SemanticScenePlanSolarPositionTest --tests com.oxygen.weather.timeline.presentation.scene.SemanticScenePlanLunarModelTest --tests com.oxygen.weather.timeline.presentation.scene.UrbanParkLocationSignTest --tests com.oxygen.weather.timeline.ui.UrbanParkWindBannerReadingTest
```

Result: **PASS** — build and all seven selected test classes completed (35 tests, zero failures/errors). Coverage includes map attachment to the active Park compositions, no map attachment to the shared World3 proof composition, exact definition/source-field identities, current display-support distinction, retained Moon fields, existing surface text contracts, solar/lunar separation, and the typed definition resolver.

Board renders:

```text
dot -Tsvg -o .codex/test-artifacts/ox-fix6-urban-park-fixture-placement/placement-board.svg .codex/test-artifacts/ox-fix6-urban-park-fixture-placement/placement-board.dot
dot -Tpng -Gdpi=72 -o .codex/test-artifacts/ox-fix6-urban-park-fixture-placement/placement-board.png .codex/test-artifacts/ox-fix6-urban-park-fixture-placement/placement-board.dot
```

## Changed sources

- `app/src/main/java/com/oxygen/weather/timeline/presentation/scene/UrbanParkFixturePlacement.kt`
- `app/src/main/java/com/oxygen/weather/timeline/presentation/scene/UrbanParkComposition.kt`
- `app/src/main/java/com/oxygen/weather/timeline/presentation/scene/LivingUrbanParkComposition.kt`
- `app/src/main/java/com/oxygen/weather/timeline/ui/CatalogTimeLabScreen.kt`
- `app/src/debug/java/com/oxygen/weather/timeline/data/debug/DebugLunarProductionSceneActivity.kt`
- `app/src/test/java/com/oxygen/weather/timeline/presentation/scene/UrbanParkFixturePlacementTest.kt`
- `app/src/test/java/com/oxygen/weather/timeline/presentation/CanonicalForecastProjectionTest.kt`
- `ROADMAP.md`
- `.codex/concepts/OX-FIX.2-exact-selected-time-source-binding/source-binding-matrix.md`
- `.gitignore` (allowlist for this slice's evidence)

No changes were made to fixture definition source, binding resolvers, current Park rendering inputs, renderer preconditions, surface geometry, ordering, accessibility copy, or scene-pack capability.
