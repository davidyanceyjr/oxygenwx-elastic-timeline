# OX-123 behavior board contract — proposal for owner review

## Objective

Improve legibility of the dynamic selected-location name painted on the Urban Park mural by drawing a dark-blue textured underpaint beneath the existing light parchment text. Keep the current location value, label geometry, projection/clipping, 48 dp action, selector handoff, and all forecast behavior.

## Proposed rendering sequence from the current code diff

1. Read the selected location name once for both paint layers.
2. Draw the underpaint at the existing location inscription geometry using the same foreground texture, typeface, line fitting, projection, and clipping: navy `#17384F`, 12.0 stroke width width, alpha `0.90`.
3. Draw the existing parchment inscription over it: stroke width 4.5 px and alpha `0.84`.
4. Keep the original inscription action and selector route. A location change updates both paint layers from the same selected name. Timeline scrubbing remains an independent source for the wall reader.

## Invariants and boundaries

- The selected location remains the source of the inscription; do not hard-code a city or derive the text from weather data.
- Both paint layers share the established mural surface and its projection/clipping. The underpaint is behind the glyphs and uses the foreground texture so visible brick grain remains part of the result.
- Preserve the existing 48 dp location action and selector flow, selected-time reader, weather facts, timeline interactions, and all other worlds.
- No weather interpretation, data, location selection semantics, or new interaction is in scope.

## Review basis and limits

The proposal follows the current diff in `UrbanParkWallReader.kt` and `AtmosphericScene.kt`. Pixel 3 XL captures under `.codex/test-artifacts/192-urban-park-location-contrast/` show the installed experimental appearance across the Florence and Anchorage selected-location names and earlier contrast iterations. They are design inputs, not acceptance evidence for a future slice outcome. Installed acceptance must separately capture the required states and exercise the existing inscription action and a focused timeline scrub.

## Owner decision

Pending review. This board proposes the two-layer contrast treatment and the parameter values listed above; it does not approve them or authorize additional changes.
