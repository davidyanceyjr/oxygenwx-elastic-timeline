# Experimental evidence: SUN layer occlusion

Date: 2026-12-14

## Change

Removed the rectangular clip from the `UrbanParkLayer.SUN` draw call in
`AtmosphericScene.kt`. Solar cue coordinates and the 42% scene horizon remain
unchanged. `MIDDLEGROUND` and `FOREGROUND` still draw afterward and can cover the
sun naturally. The Moon clip is unchanged.

## Device captures

- `before-pixel3xl.png`: connected Pixel 3 XL (`8AKY0M32X`) before the edit.
  The timeline was open at 7:02 AM and shows the straight cutoff at the sun.
- `after-pixel3xl.png`: same device after installing the build and waiting for
  the Florence timeline to load. This is an installed-state reference at 11:14
  AM; the selected time differs from the before capture, so the images are not
  a pixel-matched visual comparison.

Capture command: `python scripts/dev.py screenshot --serial 8AKY0M32X --output <path>`.

## Verification

- `python scripts/dev.py test` — failed 3 existing tests:
  - `DebugOx05AstronomySidecarTest.authored sidecar is fixture scoped and recomposes both approved selected states` (`DebugOx05AstronomySidecarTest.kt:96`).
  - `OpenMeteoCatalogSourceTest.captured response is published as partial catalog` (expected 1056, got 672 at `OpenMeteoCatalogSourceTest.kt:36`).
  - `ScenePackResourceValidatorTest.acceptsBaselineAndOliveBuilderArtifactsAndMatchesBuilderIdentity` — required `OX91_PACK_BASELINE_ARTIFACT` is not set.
- `./gradlew :app:testDebugUnitTest --tests 'com.oxygen.weather.timeline.presentation.scene.SolarPositionTest' --tests 'com.oxygen.weather.timeline.presentation.scene.FirstCityThemeSolarPathTest' --tests 'com.oxygen.weather.timeline.presentation.scene.SunVisualStageProjectionTest'` — passed.
- `python scripts/dev.py build` — passed.
- `python scripts/dev.py run --serial 8AKY0M32X` — build, streamed install, and launch succeeded.

Focused checks cover the solar projection contracts; this renderer edit has no
dedicated unit test. Broad test failures were not changed because their
assertions and required fixture inputs are outside this clipping change.

## Review boards

- Behavior: `../../concepts/EXP-sun-layer-occlusion/behavior.dot` (with SVG and PNG renders).
- UI artwork: `../../concepts/EXP-sun-layer-occlusion/ui-artwork.svg` (with PNG render).
