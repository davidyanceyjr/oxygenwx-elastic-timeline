# Experimental location label fit — behavior contract

**Status:** Implemented behavior presented for review. This artifact is not a roadmap approval or installed acceptance record.

## Changed behavior

- The location inscription paints inside a narrower horizontal region on the sign (`x=.774` to `x=.927`) to leave more space at both sides.
- Location text starts at 26 source pixels and may shrink to 18. The renderer wraps text at word boundaries and permits up to three lines in the existing vertical region.
- “Anchorage, AK” is shown on two centered lines in the reviewed Pixel capture. Longer labels may use additional lines, up to the renderer limit.
- If a label still cannot fit within three lines at 18 source pixels, the current renderer paints no glyph path; the complete label remains available in the accessibility description. This is the renderer's existing lower-size limit.

## Preserved behavior

- The complete normalized label remains the displayed value and stays in the accessibility description; no abbreviation or truncation is introduced.
- The clock region, sign face, selector action, selected location, weather values, and timeline behavior are unchanged.
- The location inscription remains selected-location driven.

## Implementation and evidence

- Geometry and bounds assertion: `app/src/main/java/com/oxygen/weather/timeline/presentation/scene/UrbanParkLocationSurface.kt` and `app/src/test/java/com/oxygen/weather/timeline/presentation/scene/UrbanParkLocationSignTest.kt`.
- Typography and layout call: `app/src/main/java/com/oxygen/weather/timeline/ui/AtmosphericScene.kt`.
- Reviewed Pixel capture: `.codex/test-artifacts/experimental-location-fit/anchorage-revised.png`.
- Focused verification: `./gradlew :app:testDebugUnitTest --tests 'com.oxygen.weather.timeline.presentation.scene.UrbanParkLocationSignTest'`; `python scripts/dev.py build`.
