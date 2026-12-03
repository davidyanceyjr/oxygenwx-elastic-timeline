# OX-125 behavior contract — Urban Park tower inscription style

## Proposed rendering behavior

1. Read the current selected location name. Trim leading/trailing whitespace and collapse repeated whitespace. If the result is blank, draw no inscription glyphs.
2. Measure the whole normalized name against the existing tower text band. Fit it as one centered line by decreasing text size from 108 px to 20 px. If it still exceeds the band at 20 px, apply horizontal compression only as far as 0.72×; omit the glyph path if it still cannot fit.
3. Shape the full name with the bundled Lora Italic font. Bend the glyph outlines around a shallow upward-curved baseline to follow the water tank's front curve.
4. Paint the outlines with muted umber `#5B493A`, 0.88 alpha, and zero stroke width. Use normal compositing so the warm ivory tank remains visible and the pigment keeps its brown hue.
5. Project the text through the existing Middleground tank-face geometry and clip it to that face. The selected city name remains the inscription's only text input.
6. Preserve the existing accessible 48 dp inscription action and selector handoff. Choosing another location updates the inscription from the newly selected value.

## Preserved boundaries

- OX-123 remains closed and unchanged; OX-125 changes only the tower inscription's typeface, baseline shape, fitting envelope, and pigment treatment.
- The selector itself, forecast values, selected-time authority, wall reader, timeline gestures, scene planes, and all other worlds remain unchanged.
- The font asset and its bundled SIL Open Font License 1.1 text remain present; `NOTICE` retains source and licensing attribution.
- This board is a proposal based on the owner-approved installed implementation. It does not assert new installed acceptance or authorize further app changes.

## Focused review states

- A short location name demonstrates the Lora Italic shape and umber contrast on the ivory tank.
- `Winston-Salem` demonstrates a longer centered line at an intermediate fitted size.
- `San Cristóbal de La Laguna` demonstrates the minimum-size and bounded horizontal-fit case.
- Tapping the inscription opens the existing selector. A focused time scrub still updates the selected-time wall reader.
