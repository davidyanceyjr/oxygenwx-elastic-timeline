# Urban Park layer replacement experiment

Date: 2026-12-09

Device: Pixel 3 XL (`8AKY0M32X`)

Scope: Replace only the three rendered Urban Park scene layers with the supplied PNG artwork. No Kotlin or behavior code changed.

## Resource mapping

| Supplied source | Runtime resource | SHA-256 |
| --- | --- | --- |
| `design_draft/UrbanPark-Foreground-Layer.png` | `app/src/main/res/drawable-nodpi/urban_park_foreground_matte.png` | `1342d3d27bd8b80413425c943587b33909b56b368ee943af606939f28e5ad331` |
| `design_draft/UrbanPark-MiddleGround-Layer-with-Tower.png` | `app/src/main/res/drawable-nodpi/urban_park_middleground.png` | `6f3da18e2be02838e24ceadb7ed037019e3dd3527b573fa59d894c14a4160960` |
| `design_draft/UrbanPark-Background-Layer.png` | `app/src/main/res/drawable-nodpi/urban_park_background.png` | `923457686aae75c2b3ce47ec5a4709a7764682326149d504c922e57954f86253` |

The app composes these in its existing background, middle ground, foreground order. The app loads the foreground from `urban_park_foreground_matte.png`; `urban_park_foreground.png` is not referenced by the runtime scene.

## Results

- `python scripts/dev.py workflow` — passed before edits (`Workflow scaffold: OK`).
- `python scripts/dev.py test` — failed: 302 tests completed, 7 failed, 2 skipped. Failures: `SimulatedCatalogSourceTest.springAndFallDstUseLocalDatesAndOneHourIntervals`, `SimulatedCatalogSourceTest.eventSequenceAndNullVersusZeroAreExplicit`, `SimulatedCatalogSourceTest.deterministicIdentityAndCompleteFortyFourLocalDates`, `DebugOx05AstronomySidecarTest.authored sidecar is fixture scoped and recomposes both approved selected states`, `OpenMeteoCatalogMapperTest.lunar events and daily phase map independently and legacy versions 2 to 4 do not backfill typed events`, `ScenePackResourceValidatorTest.acceptsBaselineAndOliveBuilderArtifactsAndMatchesBuilderIdentity`, and `UrbanParkDateSignTest.positionsAllClockRowsAgainstTheClippedTowerPanel`.
- `python scripts/dev.py build` — passed (`BUILD SUCCESSFUL`).
- `python scripts/dev.py run` — passed; streamed install succeeded and launched `com.oxygen.weather.timeline/.MainActivity` on the connected Pixel 3 XL.
- Installed capture: `.codex/test-artifacts/urbanpark-layer-experiment/pixel-after.png`; pre-install reference capture: `.codex/test-artifacts/urbanpark-layer-experiment/pixel-before.png`.

## Observed limit

The replacement artwork changes the positions and presence of sign surfaces, while existing date, wind, welcome/location, and mural overlays remain at their old coordinates. The installed capture shows these overlays displaced from the new artwork. Repositioning them requires code changes outside the requested asset-only scope, so this experiment leaves them unchanged and does not claim visual acceptance of those overlays.

The device capture and before image are local evidence files under the ignored `.codex/test-artifacts/urbanpark-layer-experiment/` directory; they are intentionally not included in Git. The UI artwork board embeds a copy of the installed capture.

## Boards

- Behavior/resource-flow board: `behavior.dot`, `behavior.svg`, `behavior.png`.
- UI artwork board: `ui-artwork.svg`, `ui-artwork.png`.
