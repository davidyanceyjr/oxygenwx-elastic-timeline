# OX-131 behavior contract

## Inputs and outputs

- The selected-time scene plan uses the canonical location coordinates and absolute selected `Instant` already present in the active catalog path.
- It selects the daily sunrise/sunset pair by `selectedInstant.atZone(catalog.timeZone).toLocalDate()`. The IANA timezone selects the event record and supports local display; it does not shift the instant used for solar calculation.
- A pure NREL SPA implementation returns typed geometric azimuth/elevation. Azimuth is normalized to `[0°, 360°)` clockwise from true north. Elevation is geometric, before atmospheric refraction.
- The shared scene reading carries the typed solar position and the supplied daily event pair. Evaluation never changes or interpolates the selected instant.

## Event and phase rules

| Condition | Phase and cue behavior |
|---|---|
| Both events supplied and `sunrise < sunset`; `sunrise ≤ selectedInstant ≤ sunset` | DAY; exact event instants anchor the Sun cue at the left/right horizontal endpoints. |
| Before sunrise; elevation is `≥ −6°` | DAWN; existing dawn appearance; no Sun cue outside the supplied interval. |
| After sunset; elevation is `≥ −6°` | DUSK; existing dusk appearance; no Sun cue outside the supplied interval. |
| Before sunrise or after sunset; elevation is `< −6°` | NIGHT; preserve existing night and lunar cue behavior. |
| Either event missing, or `sunrise ≥ sunset` | Light phase UNAVAILABLE; infer no event or Sun path; preserve existing unavailable behavior. |

At exactly −6°, the phase is DAWN before sunrise and DUSK after sunset; lower elevations are NIGHT. Exact supplied sunrise/sunset instants are DAY and exact path endpoints.

## Path mapping

For a valid pair, calculate azimuth at the exact supplied sunrise and sunset instants. Normalize those angles to `[0°, 360°)`, unwrap the clockwise daily sweep across 0° when necessary, and map sunrise to the scene's left endpoint and sunset to its right endpoint. Map selected-time azimuth along that sweep. Map geometric elevation linearly from the scene horizon toward the top of the sky and clamp to artwork bounds. The screen is an authored easterly-to-westerly scene projection; it does not claim to show a camera bearing or compass direction.

The Sun remains visible only in the supplied sunrise-to-sunset interval and remains subject to current scene visibility rules such as rain suppression. Dawn and dusk keep their existing sky treatment without showing a Sun outside that interval. Night and lunar behavior are unchanged. A solar calculation by itself cannot create a horizon event or visible cue when the event pair is incomplete.

## Reference and time-scale check

Use the NREL SPA Appendix A.5 worked example as a focused reference: 2003-10-17 12:30:30 local standard time at UTC−7 (2003-10-17T19:30:30Z), latitude 39.742476°, longitude −105.1786°, elevation 1830.14 m, ΔT = 67 s. Expected topocentric zenith is 50.11162° and azimuth is 194.34024° clockwise from north; geometric elevation is `90° − zenith`. Test documentation must state how `Instant` is mapped to UTC/UT1/TT and how ΔT is supplied for the reference and app dates. The NREL report gives its SPA method and angle convention in [NREL/TP-560-34302](https://docs.nrel.gov/docs/fy08osti/34302.pdf).

## Preserved boundaries

- No provider fields, schema changes, Blue Hour, atmospheric-color prediction, invented event times, or meteorological plausibility rules.
- No changes to forecast facts, timeline gestures, selected-time authority, existing cue styling/visibility, or unrelated moon behavior.
- No solar math in Compose and no provider DTOs in presentation.
- Installed appearance remains required evidence; these diagrams and the copied input reference do not count as acceptance captures.
