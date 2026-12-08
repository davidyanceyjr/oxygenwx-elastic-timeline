# Urban Park welcome inscription — behavior proposal

**Review state:** Proposed after implementation. The owner approved implementation; this board package still requires a separate review.

## Intended behavior

- In the Urban Park scene, display the static text `Welcome To` across the wooden crosspiece above the blue location board.
- Use the same UnifrakturCook Bold face as the `Wind` banner. Paint the text charcoal black like the nearby trash can, slightly enlarged to span most of the crosspiece, with the crosspiece's perspective.
- Keep the selected city and administrative area on their existing lines on the blue board. Keep the existing location-selection action on the blue board.
- The greeting is visual-only: it does not change location, forecast, selected time, or navigation. Other scene layouts and the Settings action remain unchanged.

## Implementation mapping

- `UrbanParkLocationSurface.kt` describes the projected crosspiece face and inset text region.
- `AtmosphericScene.kt` paints the inscription after the foreground sign plane so the lettering appears on top of the wooden crosspiece. Its style uses UnifrakturCook Bold and the sampled charcoal pigment.
- `UrbanParkLocationSignTest.kt` checks the label, foreground plane, projected region, crosspiece width, and its relation to the blue board.

## Evidence and limits

- `before-reference.png` is the installed Pixel sign before the greeting.
- `after-installed.png` is the installed Pixel 3 XL sign after the final size, color, and width adjustments.
- Focused unit tests passed and the debug build was installed and launched on the connected Pixel 3 XL. These captures establish appearance only; no new interaction or accessibility acceptance is claimed.

## Review boundary

This package proposes the bounded visual addition shown in the installed capture. It does not approve implementation changes beyond this scope, broaden accessibility acceptance, activate a cycle, or authorize commit and push. Those remain subject to the owner's separate gates.
