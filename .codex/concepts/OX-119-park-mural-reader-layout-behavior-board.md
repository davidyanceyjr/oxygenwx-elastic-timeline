# OX-119 Behavior Board — Urban Park mural reader layout

## Owner direction

Recompose the three existing mural values as one reader: Current Temp at the top edge, left-justified inside the blue brick square, with its glyphs in the upper-left quarter; the matching selected-time weather icon immediately to the left at a smaller scale; and the forecast description bottom-aligned across the mural width so longer supplied text has room to use both sides.

The owner confirmed that the weather icon keeps its current mechanics. The authoritative timeline selection continues to drive the temperature, icon, and description together. This board proposes no daily-summary icon binding or other data-source change.

## Data contract

- Continue using the existing typed, Meteo-backed presentation values supplied for the selected forecast instant.
- Every scrub updates the temperature, matching icon, and description from that same newly selected instant.
- Preserve supported values as supplied. Existing missing or unsupported input remains explicitly unavailable; do not infer, correct, or replace it with a numeric zero.
- The icon remains the current selected-time symbol. The mural does not independently select a daily summary.

## Mural composition

- Keep the existing Park-owned `MURAL_READER` content and its position after the Foreground plane.
- Put the temperature on the blue brick face's top edge, left-justified, with the digits occupying the upper-left quarter.
- Put the matching icon directly to the left of the digits and visibly smaller so the temperature remains the visual lead.
- Put the supplied description on the bottom edge across the usable blue brick width. Longer descriptions may use the full band and wrap while remaining bottom-aligned and legible.
- Project the complete reader through the existing four-corner wall surface, clip it to the masonry, and retain the worn pigment/brick-texture treatment. Do not add a card, backing, guide, drop shadow, or overlay keyline.

## States and review

1. **Supported values:** Display the selected-time temperature, matching icon, and description in the proposed positions.
2. **Long description:** Keep the complete supplied description in the full-width bottom band; inspect that it remains readable within the wall face.
3. **Unavailable value:** Preserve the existing explicit unavailable treatment without claiming a missing fact.
4. **Selected-time change:** A focused timeline scrub updates all three mural values together and does not alter the selected-time or gesture mechanics.

## Preserved boundaries

The central apparent-temperature value, Wind chill and other facts, selected-location inscription on the tower, accessible reading, timeline behavior, other themes, scene layer order, and weather semantics remain as established by OX-112 and the later Park artwork slices. This slice changes the mural layout only; it does not reopen OX-112 or introduce a new weather binding.

## Acceptance evidence target

After cycle and evidence paths are assigned during the separately authorized plan stage, capture the installed normal, long-description, and unavailable states plus one focused scrub. Inspect the top-left temperature anchor, smaller preceding icon, full-width bottom description, masonry clipping and texture, and preserved forecast facts. This board is a proposal and is not installed visual acceptance evidence.

## Source constraints

- OX-112 owns the existing selected-time mural values, explicit missingness, one projected Park reader, and preserved unrelated facts. Its earlier visual layout is superseded only for OX-119's content placement.
- OX-115 establishes the current three-plane Park artwork and shared viewport transform. Keep those images and transforms unchanged.
- The capture `.codex/concepts/urban-park-mural-current-device.png` shows the installed before state. It is context for review, not a post-state or acceptance capture.
