# Experimental Urban Park Wind Banner — Behavior Contract

## Status and scope

This board describes the implemented experimental follow-up to OX-127. It is
for review and does not approve or authorize further implementation. The
change affects only the visible wind heading and direction/speed line on the
Urban Park lamp-post flag.

## Established behavior retained

- The wind reading comes from the existing selected forecast instant and
  existing display-unit formatting.
- Direction and speed remain on one line below `Wind`.
- Unsupported fields remain unavailable and render with the existing em-dash
  output. No field is inferred from another field.
- The accessible description continues to expose `Wind`, spoken direction,
  and formatted speed, including unavailable fields.
- The banner remains painted on its existing flag face with its current
  perspective, pigment, colors, and scene layers.
- Forecast facts, timeline behavior, and other worlds are outside this change.

## Experimental visual change

- Increase the text-size ranges for both `Wind` and the direction/speed line.
- Center each glyph path inside the flag's local text width, then move both
  paths left by 12 local units as a group to account for the visible flag
  placement.
- Keep the direction/speed reading to one line and let the existing fit logic
  reduce its text size to fit longer supported readings.
- Change no data projection, accessibility text, weather meaning, or gesture.

## Code change represented

In `AtmosphericScene.kt`, the two painted-surface builders for the Urban Park
wind heading and value line use larger text-size ranges. The value path is
centered from its measured glyph bounds; both paths then receive the same
12-unit left offset. The reading projection and `UrbanParkWindBannerReading`
remain unchanged.

## Evidence reference

The installed post-change Pixel 3 XL capture is
`.codex/test-artifacts/experimental-wind-banner-centering/after.png`. The
pre-change reference is
`.codex/test-artifacts/197-urban-park-wind-banner-refresh/after.png`. Focused
test and install results are recorded in the experimental evidence folder.
