# OX-118 behavior board — Urban Park location-label entry

**Status:** Proposed for product-owner review. This is not approval, implementation, or installed acceptance evidence.

## Objective

Remove the lower-right location-picker icon in Urban Park and open the existing location selector when the user activates the dynamic location inscription painted on the water tower.

## Behavior contract

- The selected place remains the source for the inscription; “Chicago” in the connected-device capture is an example value, not fixed content.
- The tower inscription becomes the entry action. The lower-right pin control is removed.
- Propose a transparent hit target with a minimum 48 dp size, centered on the painted inscription, and an accessible button action that identifies the current place and the location-selection intent. The target outline in the UI board is an annotation, not visible chrome.
- Activating the inscription opens the existing selector through the existing callback. Opening does not commit a location, change the selected forecast instant, or submit a search query.
- System Back or the selector's existing dismissal path returns to the same Urban Park place and selected forecast instant.
- Saved-location and search-result choices remain explicit and keep their existing selection and activation handoff. When Urban Park is shown, its tower inscription reflects the newly selected place.
- Keep the selector, search provider, search interaction, weather presentation, wall reader, timeline ownership, and other worlds outside this slice.

## Source and dependency facts

- OX-117 is DONE and is the direct dependency. It moved the existing 48 dp “Choose location” action to the lower-right and positioned the dynamic inscription on the tower; it did not change selector behavior.
- The connected Pixel 3 XL capture at `.codex/concepts/OX-118-urban-park-location-label-entry-input-reference.png` is the current-state input for the artwork. It shows Urban Park with Chicago selected and the existing lower-right pin. It is not acceptance evidence.
- `CatalogTimeLabScreen.kt` currently owns the picker control, selected-location semantics, and `onChooseLocation` callback. `AtmosphericScene.kt` paints the Urban Park inscription into the scene canvas.

## Acceptance boundary

Review the installed Urban Park state with the pin removed and the inscription exposed as a 48 dp accessible action. Verify the action opens the existing selector, Back preserves place and selected instant, an available alternate place is reflected on the tower when Urban Park is shown, and a focused timeline scrub still updates the wall reader. No selector redesign or broad accessibility/system matrix is proposed.
