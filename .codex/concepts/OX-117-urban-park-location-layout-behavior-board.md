# OX-117 behavior board — Urban Park location layout

**Status:** Approved by the product owner on 2026-11-30 with no additional constraints. This approval governs the behavior scope and acceptance contract; it does not authorize implementation or replace installed acceptance evidence.

## Objective

Relocate the existing Urban Park location-selection control to the lower-right immediately above the timeline, and center the selected-location inscription on the water-tower face. Keep both values tied to the existing selected-location state.

## Behavior contract

- The selected location continues to come from the existing location state. “Chicago” is the value in the supplied Pixel 3 XL reference capture, not a hard-coded display string.
- The moved picker remains the existing “Choose location” action. It opens the current selector through the existing callback.
- Selecting a location through that existing flow updates the same selected-location value shown on the tower.
- The button retains its existing 48 dp interactive target and accessibility semantics.
- Timeline scrubbing keeps control of forecast time. The moved picker does not overlap or take over the timeline; the wall reader continues to follow the selected instant.
- The selector flow, weather presentation, wall reader, other worlds, and all unrelated layout remain outside this slice.

## Source and dependency facts

- OX-116 is the direct dependency and is DONE. It removed duplicate text shadows, retained the existing location picker and accessible location value, and intentionally preserved the then-accepted label position. OX-117 is new follow-up scope; it does not reopen or revise OX-116's closed outcome.
- OX-116 depends on OX-115, which installed the current three Urban Park planes and accepted the label misregistration for separate work.
- `CatalogTimeLabScreen.kt` owns the current clickable picker box and callback-facing semantics. The current picker box is 48 dp and is labeled “Choose location.”
- `AtmosphericScene.kt` paints the selected location value through `UrbanParkLocationSurface.geometry` on the Middleground plane.
- The exact input reference is `.codex/concepts/OX-117-urban-park-location-layout-input-reference.png` (SHA-256 `eae144c267ca53777058d7ea6c672ca98d2b05fbf3dfa492064ea7ff8b8bc01a`). It is a current-screen reference, not implementation or acceptance evidence.

## Review and acceptance boundary

The UI board shows the requested target layout against the captured screen. Implementation acceptance will require an installed Urban Park capture, a focused tap that opens the existing selector, confirmation that the selected name is centered on the tower, and a focused timeline scrub showing continued response and wall-reader updates. The alternate-location check applies when an alternate is available through the existing selector. No automated test, broad accessibility, RTL, or system/environment matrix is authorized by the intake.

The board deliberately does not set a numeric gap between the picker target and timeline because the owner specified “just above” without a distance. The artwork shows clear separation and keeps the full existing 48 dp target above the timeline. Its dashed target outline is an annotation only; it is not a proposed visible border or button background.
