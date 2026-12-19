# OX-LS.5 — Artificial emitter behavior

**Gate 2 documentation candidate** · Cycle `221-oxls5-artificial-emitters` · Owner review pending

The owner-provided image, “Twin Lamps in a Quiet Brick Alley,” is the main visual reference: a compact warm source under each shade, a nearby brick wash with texture still visible, and a separate light response on wet paving that fades into the alley. I also reviewed [a night street lamp on brick](https://unsplash.com/photos/a-street-light-on-a-brick-building-at-night-gLtDiNRgzQI) and [a wall sconce on brick](https://unsplash.com/photos/black-and-yellow-wall-sconce-eomLWSJphQA). The reference images informed the placement and surface falloff; they do not provide measured lamp output or identify bulb technology.

## How light is composed

Park declares two instances on the unchanged 887 × 1774 foreground matte. `streetlamp-east` uses source anchor `(760, 435)` and a walkway receiver centered at `(535, 1325)`. `wall-sconce-west` uses anchor `(211, 870)` and a short wall receiver centered at `(230, 922)`. Both use the active scene plane's shared center-crop transform so their glass and surface contribution stay registered.

The bulb pass adds a small warm gradient and narrow filament, clipped to the fixture's glass mask and original foreground alpha. The air glow is a separate, very local radial pass. The pool pass uses a flattened elliptical gradient with height-dependent inverse-square and incidence falloff, then clips it through the emitter's dedicated receiver mask and the foreground alpha. This keeps the wall and walkway texture visible beneath the tint and prevents the pool from painting over the readable data surfaces.

The drawing order is foreground and its natural response → night falloff → air glow → bulb/glass → receiver pool → date, location, mural, and precipitation layers. Moving night falloff before the emitters fixed the release defect seen in the earlier 8:45 PM capture: the old order darkened all emitter output after drawing it.

`EnvironmentalLightingState.selectedTimeMode` is the only activation policy input. `NIGHT`, `DAWN_BLUE_HOUR`, and `DUSK_BLUE_HOUR` resolve each emitter's bulb, glow, and pool strengths independently. `DAYLIGHT`, `SUNRISE_MORNING`, `SUNSET_EVENING`, and a missing mode resolve them to zero. Weather and cloud values do not enter this resolver. In debug builds, disabling an instance ID zeros only that instance's three contributions; the production release passes no disabled IDs and provides no emitter controls.

## Installed evidence

The earlier installed release at Friday Dec 18, 8:45 PM showed no visible artificial contribution from either fixture. The current non-debuggable release capture at the same selected instant shows warm fixture cores and local wall/walkway contributions. The daylight sample at 11:06 AM shows no artificial contribution; a 5:58 PM sample records the selected evening appearance. These are observations from the installed Pixel 3 XL, not photometric measurements.

Original captures, JSON sidecars, commands, device details, asset hashes, and the supplied visual reference are in the [cycle evidence directory](../../test-artifacts/221-oxls5-artificial-emitters/README.md). The editable [behavior flow](behavior-board.svg) and rendered [behavior board](behavior-board.png) show the actual pass sequence. The [installed comparison board](ui-artwork-board.png) places the supplied image beside the failed baseline and current release.

Automated tests were not authorized and were not run. No luminous-output measurement, full optical simulation, or broad device-matrix claim is made. Gate 2 owner approval is pending.
