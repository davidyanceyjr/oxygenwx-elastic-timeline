# OX-LUN.6 behavior contract

## Owner-approved boundaries

- Apply only to the Urban Park Moon cue in the existing OX-LUN.5 path.
- Use the selected forecast instant. Preserve OX-LUN.5 phase, position, and provider-fact separation.
- Set the rendered lunar body diameter equal to the existing Sun disk diameter. Do not change the Sun. Treat this as a fixed visual ratio; do not add Earth–Moon or Earth–Sun distance calculations.
- During daylight, keep the Moon visible at 35% body opacity and suppress the separate glow.
- Existing Urban Park clouds occlude the Moon and glow because they draw later in the scene. Clouds do not tint or additionally dim either layer.
- Light and shadow effects are future layers and excluded from this slice.

## Approved non-daylight glow rule

- Outside daylight, show the separate glow according to visible phase illumination; suppress the glow at New Moon.
- Keep body and glow registered to the same center, selected-time position, and apparent-size scale. Draw both in the existing Moon pass below clouds and structural foreground.
- No new clock, weather interpretation, provider fields, or astronomy values are introduced.

## Observable review states

1. Daylight, visible Moon: body remains visible, selected lower-opacity appearance, no glow.
2. Clear non-daylight: phase-rendered body at the approved apparent diameter with its registered glow.
3. Cloud overlap: existing cloud forms cover both the Moon body and glow without changing their color or independent opacity.
4. Selected-time transition: day/night appearance follows the selected instant while lunar phase/path and Sun appearance stay unchanged.

The approved UI artwork selects 35% daytime body opacity. The owner approved the complete board package, including the New Moon zero-glow rule, on 2026-12-11.

## Size rationale

The owner-provided reference states that the Sun and Moon each appear about 30 arcminutes across from Earth, with a NASA example showing both at about 1,865 arcseconds. This supports a fixed 1:1 rendered-diameter target for this illustrative scene; it does not add distance-driven angular-size calculations. References: [NASA Hubble glossary](https://science.nasa.gov/mission/hubble/multimedia/hubble-glossary/) and [NASA Space Math: Electromagnetic Math, page 98](https://science.nasa.gov/wp-content/uploads/2023/09/Electromagnetic_Math.pdf#page=98).
