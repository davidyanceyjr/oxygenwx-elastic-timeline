# OX-123 — Urban Park Water-Tower City Inscription

**Date:** 2026-12-03

**Cycle:** 192-urban-park-location-contrast

**Slice:** OX-123
**Record status:** The product owner approved the updated report and roadmap summary on 2026-12-03. The installed evidence meets the OX-123 exit; cycle closeout is recorded in `.codex/history/192-urban-park-location-contrast.md`. The plan was finalized after implementation under the owner-authorized reverse sequence; no pre-implementation plan review is claimed.

## Summary

The selected-location name now appears on the upper band of the Urban Park water tower. It uses regular serif lettering with black pigment, zero outline stroke, and MULTIPLY compositing so the text follows the tank surface. The layout tries one centered line first and wraps longer names into up to two centered lines when needed.

The selected-location value remains dynamic. The code diff does not change location selection, forecast data, wall-reader inputs, or timeline projection.

## Implementation details

- UrbanParkLocationSurface moves from the Foreground mural plane to the Middleground water-tower face. The face occupies normalized x=.300–.665 and y=.175–.310; the upper text band occupies x=.345–.620 and y=.185–.250.
- AtmosphericScene configures the inscription with Typeface serif regular, 108 px maximum, 28 px minimum, a two-line limit, 1.0 line spacing, and 0.82 horizontal text scale. Pigment is black at 0.78 alpha with PorterDuff MULTIPLY and zero stroke width. The inscription is drawn once on the tower.
- UrbanParkWallReader forwards the optional pigment blend mode and one-line-first preference to the shared painted-data style.
- ScenePaintedDataSurface adds optional pigment compositing and prefers one line through the allowed size range before wrapping at word boundaries. Each line is centered within the text region.
- AtmosphericScene removes the duplicate foreground repaint helper for the wind banner. The banner remains in the normal scene-plane sequence.

## City-name fit evidence

Pixel 3 XL screenshots at 1440 × 2960 show:

- Florence — one line, experimental-multiply-final-florence.png.
- San Francisco — one line, experimental-multiply-fit-san-francisco.png.
- Rio de Janeiro — one line, experimental-multiply-fit-rio-de-janeiro.png.
- Ho Chi Minh City — one line, experimental-multiply-fit-ho-chi-minh-city.png.
- Thiruvananthapuram — one line, experimental-multiply-fit-thiruvananthapuram.png.
- San Cristóbal de La Laguna — two centered lines, experimental-multiply-fit-san-cristobal-wrap.png.

The selector hierarchy capture is experimental-multiply-selector.xml. A new focused scrub pair captured after the tower inscription change is listed below.

## Verification record

- python scripts/dev.py workflow — passed.
- python scripts/dev.py run --serial 8AKY0M32X — passed; app installed and launched on the connected Pixel 3 XL.
- python scripts/dev.py test — 274 completed, 6 failed, 2 skipped. Failures were three SimulatedCatalogSourceTest cases, DebugOx05AstronomySidecarTest, OpenMeteoCatalogMapperTest, and ScenePackResourceValidatorTest. None of the six failure areas is in the four edited source files.
- git diff --check — passed for the current working diff.
- Pixel captures document the tested city-name layouts, selected Florence state, selector action, and post-style focused timeline scrub.
- Post-style focused scrub on the Pixel 3 XL changed the selected time from Thursday, December 3 at 8:28 AM CST (42°, partly cloudy) to Friday, December 4 at 2:26 AM CST (62°, cloudy/overcast). The wall reader updated, and Florence remained on the tower. The hierarchy reports “Choose location for Florence.”
- Tapping the inscription opened the existing Locations selector for Florence. Captures and hierarchy are indexed in .codex/test-artifacts/192-urban-park-location-contrast/README.md.
- RTL, TalkBack, broad accessibility, and cross-device acceptance were not assessed.

## Approved boards

The product owner approved the current board package on 2026-12-03:

- Behavior source and renders: .codex/concepts/OX-123-urban-park-water-tower-inscription/behavior.dot, behavior.svg, and behavior.png; companion contract: behavior-contract.md.
- UI artwork: .codex/concepts/OX-123-urban-park-water-tower-inscription/ui-artwork.svg and ui-artwork.png.

The cycle plan records the SHA-256 fingerprint of every package file. The earlier OX-123 mural-underpaint board package remains stored separately and does not describe this tower treatment.

## Roadmap linkage

This report belongs to Cycle 192-urban-park-location-contrast and roadmap Slice OX-123. The corresponding OX-123 roadmap entry summarizes the same implementation and evidence. The installed evidence covers the listed city, selector, and selected-time interaction states. The product owner approved this evidence revision on 2026-12-03. Cycle 192 and Slice OX-123 retain their identifiers in the archived plan and closeout record.
