# MR.4 behavior record — Urban Park scenery in location search

**Status:** Prepared from the implemented source and connected-device evidence; awaiting Gate 2 owner approval.

**Roadmap slice:** MR.4 — Use the Urban Park scenery in location search.

## Implemented behavior

The location selector draws `urban_park_background.png` across its full-screen background using `ContentScale.Crop`. The image has no content description and sits beneath the selector's existing dark gradient, decorative cloud shape, and interactive content. The middleground and foreground Park layers are not used, so their sign and scene objects do not enter the selector.

The selector's existing title, selected-place summary, focused-place details, Save/Remove/View actions, search field, single location rail, loading/results/status/error states, attribution, keyboard handling, and dismiss/navigation paths are unchanged. The background does not participate in touch or accessibility actions.

## Observed installed interaction

On a connected Pixel 3 XL, the owner-approved debug build was installed. The selector opened with the Park skyline and lawn visible behind the existing layout. The query field was focused; opening the keyboard kept the field in view. Typing `Chicago` and submitting with Enter dismissed the keyboard and displayed `10 results for Chicago`, with result details and Save/View actions. Pressing Back returned to the Urban Park main view with Florence still selected; the Chicago result was not saved.

The before/after keyboard-open captures are the closest matched visual states. Forecast rail values differ because the active selected time advanced between captures; this does not affect the background or selector layout comparison. The README in cycle 213 records exact commands, captures, and limits.

## Boundaries

- No search/provider, saved-location, catalog, main-view, scene-renderer, or forecast behavior was changed.
- No automated tests, broad accessibility/system matrix, or failure/no-match interaction was run.
- The result above is a focused installed interaction check, not app-wide acceptance.
