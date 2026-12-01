# OX-120 behavior board contract

**Status:** Approved by the product owner on 2026-12-01. This wording records the approved 2026-11-30 board direction and the owner's later sizing decisions.

## Scope and inherited rules

- OX-120 refines only the existing Urban Park mural reader established by OX-119, with OX-112's selected-time mural contract and OX-115's current three-plane artwork as constraints.
- Current Temp, selected-time weather icon, and forecast description continue to come from the existing typed reader for one authoritative selected instant.
- Supported/unavailable handling, the focused-scrub update path, and accessible reading retain their existing behavior. OX-120 adds no weather facts, inference, source change, or weather interpretation.
- Preserve the Foreground mural face, one four-corner projection, masonry clipping, weathered pigment treatment, `MURAL_READER` layer, precipitation marker, and all unrelated forecast facts and interactions.

## Approved visual contract

- Keep the entire temperature, icon, and description within the blue-painted wall area.
- Use a relative visual-prominence hierarchy of **60:30:10** for temperature, icon, and description. The owner confirmed these are prominence weights, not shares of wall area.
- The icon sits to the temperature's right in the approved reading order.
- Project the temperature digits, icon, and description onto the wall plane so their horizontal direction follows the masonry's running lines. The glyph shapes should read in perspective with the wall, rather than floating level over the bricks.
- Place the description beneath the temperature/icon pair; its baseline follows the same wall-course direction as the temperature and icon composition.
- At the Pixel 3 XL reference viewport, enlarge the temperature to about 3× its OX-119 displayed size. Size the icon to about 34% of the temperature display size, a 66% reduction measured against that display. These targets are separate from the 60:30:10 prominence weights.
- Preserve complete, readable short and longer supplied descriptions within the blue wall area, clear of the fixed precipitation marker and neighboring facts.

## Resolved owner decisions

- The owner selected the UI board's 3× temperature study. The 4× panel remains an unselected comparison.
- The owner defined the icon target relative to the temperature display, at about 34% of its size. The board's drawn icon remains illustrative; installed evidence must establish the target.
- By approving the displayed packages, the owner accepted the icon-right placement.

## Review states

- A supported selected-time value with a short description.
- A longer supplied description, complete and readable within the blue wall area.
- Existing unavailable treatment retained.
- One focused timeline scrub showing the temperature, icon, and description update together from the new selected instant.

The connected-device capture is a reference for the existing composition. It is not installed acceptance evidence for OX-120.
