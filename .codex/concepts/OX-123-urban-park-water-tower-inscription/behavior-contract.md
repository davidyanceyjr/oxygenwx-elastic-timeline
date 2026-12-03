# Urban Park Water-Tower Inscription

## Behavior

The inscription uses the app's selected location name. Whitespace is trimmed and repeated spaces collapse during normalization.

The painter tries a centered single line first. It starts at 108 px and decreases by 1 px to 28 px until the scaled glyph width and line height fit the text region. If no single-line size fits, the name wraps at spaces and the painter tries up to two centered lines over the same size range. Lines use a 1.0 line-spacing multiplier and 0.82 horizontal text scale. A value outside the two-line, 28 px fit envelope has no glyph path.

The lettering uses regular serif, black pigment at 0.78 alpha, MULTIPLY compositing, and zero stroke width. The glyph path is projected onto and clipped by the water-tank face on the Middleground plane. The text region sits in the upper band of the tank face.

## Code map

- app/src/main/java/com/oxygen/weather/timeline/presentation/scene/UrbanParkLocationSurface.kt places the surface on MIDDLEGROUND. The face spans normalized plane coordinates x=.300–.665 and y=.175–.310; the text band spans x=.345–.620 and y=.185–.250.
- app/src/main/java/com/oxygen/weather/timeline/ui/AtmosphericScene.kt supplies the regular serif, 108/28 px range, two-line limit, 0.82 scale, black tint, 0.78 alpha, zero stroke, and PorterDuff.Mode.MULTIPLY. It draws the inscription once on the tower.
- app/src/main/java/com/oxygen/weather/timeline/presentation/scene/UrbanParkWallReader.kt forwards the blend mode and fewer-lines preference through the Urban Park style.
- scene-core/src/main/java/com/oxygen/weather/scenecore/ScenePaintedDataSurface.kt adds optional pigment compositing and prioritizes one-line sizing, then word-wraps at spaces.
- AtmosphericScene.kt removes drawUrbanParkBannerForeground; the banner's separate foreground repaint is absent.

## Pixel 3 XL captures

The capture set in .codex/test-artifacts/192-urban-park-location-contrast/ shows Florence, San Francisco, Rio de Janeiro, Ho Chi Minh City, Thiruvananthapuram, and San Cristóbal de La Laguna. The first five are legible on one line; San Cristóbal de La Laguna wraps to two centered lines. These images show fitted visual examples on the connected Pixel 3 XL.
