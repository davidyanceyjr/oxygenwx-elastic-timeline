# OX-LUN.8 behavior contract — horizon visibility

## Scope

Urban Park Sun and Moon rendering only. Keep each selected-time cue on its
existing calculated path through the horizon crossing. Continue drawing the
background-depth cue while any part of its rendered body remains above the
scene horizon, clip the portion below the horizon, and let the existing cloud,
middleground, and foreground passes occlude it. Keep the selected instant as
the time authority.

## Behavior

- Solar position uses the selected instant's calculated geometric elevation.
  Supplied sunrise and sunset azimuth anchors continue to define the daylight
  sweep endpoints. The projection continues past those instants rather than
  returning no position at the event boundary.
- Lunar position uses the calculated azimuth and geometric elevation even when
  elevation is negative. A missing lunar position remains unavailable.
- Urban Park uses a dedicated Sun cue independent of the legacy day/night cue
  visibility decision. This keeps the Sun available after sunset and during
  weather states while the established scene passes control visual occlusion.
- The Sun and Moon passes are clipped at the existing scene horizon. The top
  portion remains visible during descent; the sprite is fully absent only when
  its complete rendered body is below that horizon.
- Missing or invalid solar event pairs still produce no solar path. No provider
  event, astronomy, phase, glow, size, location, or forecast facts are added or
  inferred by this change.

## Acceptance

- Focused projection checks show Sun positions continue before sunrise and
  after sunset, with y below the scene horizon for negative elevation.
- Focused lunar checks show negative-elevation Moon positions remain available
  and project below the horizon.
- Composition checks show the Urban Park Sun layer remains present at night
  and the Moon layer remains present below 0° when its calculated state exists.
- Installed Pixel captures show a partial Sun at a horizon crossing and no Sun
  once the full body is below the horizon. Selected-time and forecast text
  remain visible during the scrub.
- Existing foreground and cloud passes continue to occlude the celestial cues.

## Changed paths

- `SolarPathProjection` preserves supplied daytime event anchors and extends
  the selected solar path through the adjacent horizon crossings.
- `LunarPathProjection` no longer discards a Moon as soon as its center reaches
  negative geometric elevation.
- `FirstCityComposition` supplies a dedicated Urban Park Sun cue. The Urban
  Park scene keeps the existing background-depth order and clips both cues at
  the scene horizon.

## Limits

Installed acceptance covers the selected Urban Park Sun crossing and the
existing selected-time timeline interaction. The Moon's below-horizon
projection and layer inclusion are covered by focused unit tests; a distinct
installed Moon rise/set capture was not reached.
