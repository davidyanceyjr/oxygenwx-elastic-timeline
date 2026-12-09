# Urban Park sign text color

## Objective

Use the clock tower's existing `#F0E5C9` text pigment for all copy on the
wooden location and weather sign below the lamp post.

## Rendered result

- `Welcome To`, optional population, location, and optional precipitation text
  use the same ivory pigment, `#F0E5C9`.
- The location line already used this pigment; its content and rendering remain
  unchanged.
- Population and precipitation remain absent when their source values are
  absent. Values and formatting are unchanged.
- Texture, typeface, text size, placement, perspective geometry, shadows, and
  sign artwork remain unchanged.

## Implementation mapping

In `app/src/main/java/com/oxygen/weather/timeline/ui/AtmosphericScene.kt`, the
population style supplies the shared pigment for population and precipitation;
its tint changed from `#393936` to `#F0E5C9`. The `Welcome To` style tint changed
from `#292B2D` to `#F0E5C9`. The location style already obtains `#F0E5C9` from
`urbanParkSlateTextStyle`.

## Verification evidence

- Focused `UrbanParkLocationSignTest` passed.
- Debug build installed and launched on Pixel 3 XL serial `8AKY0M32X`.
- The installed capture shows all four present lines in the ivory pigment.
- See `.codex/test-artifacts/2026-12-08-sign-text-color/README.md` and the
  before/after sign crops referenced by the UI artwork board.

## Boundaries

This is a rendering-only change for the Urban Park sign. It does not change
weather or location behavior, accessibility copy, any other sign or scene, or
system-wide visual acceptance. The existing location sign unit test verifies
its established content, optionality, and geometry; the installed screenshot
is the visual check for this pigment change.
