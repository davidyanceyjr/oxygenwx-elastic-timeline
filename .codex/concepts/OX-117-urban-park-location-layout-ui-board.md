# OX-117 UI artwork board — Urban Park location layout

**Status:** Approved by the product owner on 2026-11-30 with no additional constraints. The target is an approved board mock, not an installed after-state or implementation evidence.

## Input and target

- The left panel uses the latest Pixel 3 XL capture as the unchanged before-state input: `.codex/concepts/OX-117-urban-park-location-layout-input-reference.png`.
- The right panel shows the approved target: the selected-location inscription centered on the tower face and the existing location-picker glyph at the lower-right immediately above the timeline.
- “Chicago” represents the selected-location value shown by the capture. The implementation must continue to display the selected location dynamically.
- The relocated glyph keeps its existing visual treatment. The dashed ring marks the existing 48 dp interactive target for review; it is not proposed visible chrome or a new background.
- The target panel keeps the source capture unchanged and marks the old text and picker placements with red crosses. The numbered target markers show the requested new positions; they are annotations, not visible app chrome.

## Scope shown

The board covers only the Urban Park location value and the existing action that opens location selection. It keeps the rest of the captured screen as fixed context, including forecast facts, scene art, wall reader, and timeline. The displayed target leaves the timeline visible and the picker target above it.

The request specified the lower-right position immediately above the timeline and centered text on the tower, but no numeric spacing. The approved mock communicates those relationships without introducing a fixed dp gap; the owner approved this spacing relationship without setting a numeric gap.

## Acceptance note

The source capture is reference evidence for current appearance only. It is not a substitute for the slice’s installed acceptance screenshots and focused interactions after implementation.
