# OX-128 proposal: Urban Park location on the blue board

**Review state:** Proposed after implementation. The product owner has approved implementation; this package still requires a separate board review before it can be recorded as approved.

## Intended behavior

- In Urban Park, paint the selected city on the first line and the first supplied administrative area on the second line of the blue board beneath the lamp-post. If no administrative area is available, show the city alone.
- The entire blue board face is the visible entry to the existing Locations view. A tap opens that view without submitting a search or changing the selected place.
- Back from Locations returns to the existing forecast state. An explicit saved-place or search-result choice continues through the existing selection flow; the next Urban Park view reflects the selected place.
- Keep the selected date and local clock on the tower. Keep the Settings gear separate. Keep selector internals and other worlds unchanged.
- Expose the board action as a button named `Choose location for <place>`. The scene description identifies the location on the blue sign and local time on the tower.

## Implementation mapping

- `UrbanParkLocationSign.kt` normalizes the compact scene label, provides city and administrative-area lines, and updates the scene accessibility description.
- `UrbanParkLocationSurface.kt` maps the board face and two inset text regions on the foreground plane. The clock continues to use its existing tower geometry.
- `AtmosphericScene.kt` paints the two lines and places the existing location callback over the projected bounds of the board face.
- `UrbanParkLocationSignTest.kt` checks the label split, scene wording, line ordering, and that both text regions remain inset on the button surface.

## Installed evidence

The Pixel 3 XL captures and accessibility hierarchy are in `.codex/test-artifacts/199-urban-park-blue-location-board/`. They show the before state, installed after state, Locations view, Back return, and the board-sized action bounds. Focused tests passed. The package does not claim broad accessibility or system acceptance.

## Review boundary

This package describes the change already implemented for review. Approval of these board files, roadmap ordering, and any next task remains pending.
