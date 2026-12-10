# OX-LUN.1 behavior contract

**Review state:** Approved by the product owner in-session on 2026-12-10, after displaying the complete behavior board package.

## Implemented behavior

For a catalog observer and selected `Instant`, `AstronomyEngineLunarModel` independently calculates an offline `LunarAstronomicalState` and attaches it to `SceneReading.calculatedLunarState`.

- The Moon position is topocentric, geometric, and un-refracted. Azimuth is clockwise from true north; elevation is in degrees above the horizon.
- Observer height is assumed to be 0 m. UTC calendar fields are passed to Astronomy Engine `Time`; its UT1/UTC and TT handling is used.
- `phaseCycleFraction` is the geocentric apparent ecliptic cycle: 0 at new Moon, 0.25 at first quarter, 0.5 at full Moon, 0.75 at third quarter, then wrap to 0. A cycle angle below 180 degrees is waxing; 180 degrees and above is waning.
- `phaseAngleDegrees` is the topocentric Sun–Moon–observer angle: 0 degrees at full Moon and 180 degrees at new Moon. `illuminatedFraction` is derived from that angle as `(1 + cos(phaseAngle)) / 2`.
- `brightLimbPositionAngleDegrees` is measured in the apparent topocentric equatorial frame from celestial north toward east, normalized to `[0, 360)`. It is null when apparent Sun and Moon directions are within 1 degree of conjunction or opposition, where the bearing is unstable.
- The result depends only on catalog coordinates and selected `Instant`; there is no accumulated selection state, zoom input, or scrub-direction input.

Provider `LunarDayFacts` and `LunarEvent` values remain separately available and unchanged. OX-LUN.1 does not change drawing, path projection, event visibility, timeline behavior, or any atmospheric rendering.

## Dependency boundaries

- **SG.8** remains the source of supplied daily phase and lunar rise/set facts. This calculation does not replace them or change their provider support.
- **SG.9** remains the selected-time typed `SceneReading` boundary. The new value is attached there and contains no provider DTO.
- **OX-131** is the solar-position precedent for catalog coordinates, absolute instants, geometric position conventions, and the `presentation/scene` astronomy adapter boundary. No solar calculation or path is changed.

## Reference and acceptance tolerances

The focused references use JPL Horizons DE441 topocentric observer output for Chicago, IL (`41.8781° N, 87.6298° W, 0 m`), with airless apparent azimuth/elevation, illuminated percentage, and Sun–target–observer phase angle. The bright-limb position angle is independently derived from the Horizons apparent topocentric RA/Dec of the Sun and Moon using the standard tangent-plane position-angle equation.

Accepted comparison tolerances used by the focused tests:

- Azimuth and geometric elevation: `0.1°`.
- Topocentric phase angle: `0.25°`.
- Illuminated fraction: `0.005`.
- Geocentric cycle fraction, reconstructed from reference phase angle and waxing/waning side: `0.01`.
- Bright-limb position angle: `1°`, excluding the undefined one-degree conjunction/opposition band.

These test cases cover waxing and waning phases, day and night selections, and both positive and negative geometric elevation.

## UI artwork disposition

No UI artwork board applies because the calculated lunar result is not connected to rendering in this slice. The Pixel 3 XL capture at `.codex/test-artifacts/204-ox-lun1-lunar-model/pre-implementation-pixel-reference.png` records the unchanged Urban Park scene before implementation; the Moon is not drawn in that daytime selection.

## Dependency decision

Use Astronomy Engine Kotlin/JVM `2.1.19` for apparent topocentric equatorial coordinates, horizontal conversion, and geocentric phase cycle. Topocentric phase angle and illuminated fraction are calculated from the library's topocentric Moon/Sun distances and directions so they match observer-based references. The library is an implementation dependency only; provider facts and renderer code do not depend on it.
