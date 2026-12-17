# OX-LS.1 implementation evidence

Cycle: `217-oxls1-shared-lighting-state`  
Slice: OX-LS.1 — Resolve shared environmental lighting state  
Gate: Gate 2 documentation candidate; owner approval pending

## Implemented behavior

`EnvironmentalLightingState` is a theme-independent, immutable projection of the selected `SceneReading` and shared cloud decision. `SceneWeatherDecision.resolve()` attaches it to the shared weather decision. It carries the selected instant, selected-time mode, normalized ambient intensity, explicit Sun/Moon availability and direction, lunar illuminated fraction, supported cloud attenuation, and cloud evidence.

Normalized intensity uses `[0, 1]`: zero is a supported zero contribution and a missing value is `null`. Cloud attenuation is one minus supplied cloud-cover fraction. The state preserves the cloud `SceneEvidence`; unsupported or invalid cover does not resolve to clear sky. Sun and Moon directions use calculated azimuth/elevation and do not use on-screen cue positions. Sun direction requires complete solar events and elevation above the horizon. Moon direction requires calculated lunar state and elevation above the horizon; its illuminated fraction remains independently available below the horizon.

The existing ambient-darkness projection moved from the Park UI file to `SelectedTimeLighting.kt` and is now shared with the state resolver. Its mode equations, clamping, and draw call sites remain the same. The six-mode projector and existing renderer retain their prior intent and layering. This is a source-level equivalence review; no installed before/after capture was authorized or produced.

## Source-derived decision review

These are manual outcomes read from the implementation. They are not automated test results or runtime captures.

| Case | Source-derived result |
|---|---|
| Before sunrise, Sun elevation below -12° | `NIGHT`; ambient frame retained; Sun direct direction is unavailable if at/below 0° |
| Before sunrise, elevation at or above -12° | `DAWN_BLUE_HOUR`; existing continuous tint interpolation is retained |
| Sunrise through first 15% of daylight | `SUNRISE_MORNING`; dawn-to-daylight tint blend is retained |
| Daylight progress from 15% to below 70% | `DAYLIGHT`; existing solar-elevation tint changes are retained |
| Daylight progress from 70% through sunset | `SUNSET_EVENING`; existing daylight-to-sunset blend is retained |
| After sunset, elevation at or above -12° | `DUSK_BLUE_HOUR`; existing twilight blend is retained |
| Missing/incomplete solar events or missing solar position | Selected-time frame is `null`; no ambient intensity is fabricated; Sun availability is `INCOMPLETE_SOLAR_EVENTS` or `MISSING_INPUT` |
| Complete solar events and Sun elevation at/below 0° | Sun availability is `BELOW_HORIZON`, with no direction |
| Missing lunar state / Moon at or below horizon | Moon is `MISSING_INPUT` / `BELOW_HORIZON`; lunar fraction is null / independently retained |
| Supplied cloud cover 0% / 100% | Attenuation is supported `1.0` / `0.0`, with evidence `SUPPLIED` |
| Expected-missing, probability-only, supplied-empty, or invalid cloud cover | Attenuation remains null and the available evidence tag is preserved; this does not become clear sky |
| Re-evaluate equal reading and cloud decision | Resolver reads immutable values and produces a data-equal state; no clock, cache, or mutable state is consulted |

The six mode boundaries above are those in `SelectedTimeLightingProjection.project()`. Dawn and dusk mode selection uses calculated solar elevation and selected instant; sunrise/day/sunset intervals use the existing elapsed daylight progress. The projection remains responsible for the actual interpolated tint values.

## Legacy Park lighting contribution inventory

The inventory records ownership for the existing operations found in `ui/AtmosphericScene.kt`. Later ownership means the named slice must review the operation; it does not claim that a replacement has already been implemented.

| Existing contribution | Current role | Later owner or retained operation |
|---|---|---|
| `drawSelectedTimeLighting` sky/horizon gradient | Selected-time sky tint beneath celestial and scene planes | Retain as an atmosphere-wide operation through OX-LS.7 unless that integration explicitly replaces it |
| `drawUrbanParkPlaneLighting` depth gradients on background, middleground, foreground | Selected-time tint and depth-scaled darkness over physical planes | OX-LS.2 owns replacement with isolated plate illumination; keep old contribution until replacement is accepted |
| Low warm skyline glow in `drawUrbanParkPlaneLighting` | Broad, faint city-colored contribution at the lower skyline | OX-LS.5 owns review as an artificial-emitter contribution; OX-LS.7 records retain/remove disposition |
| `drawUrbanParkNightFalloff` | Scene-wide night darkness gradient | OX-LS.7 owns final integration and retirement/retention decision after ambient and surface migrations |
| `drawUrbanParkStarAmbient` | Trace of broad night-sky fill at star positions | Retained sky/celestial atmosphere operation through OX-LS.7 unless explicitly replaced there |
| `drawUrbanParkMoonlightAmbient` and `urbanParkMoonlightStrength` | Local Moon-following sky glow, gated by night, Moon visibility, elevation, and illuminated fraction | Retain the completed OX-LUN.10 local sky treatment; OX-LS.4 must preserve it while adding any surface response |
| Weather sky palette and precipitation shading | Existing weather/atmosphere depiction | Retained existing weather operation; outside this workstream's lighting replacements |

## Verification record

- PASS — `./gradlew :app:assembleDebug` (`BUILD SUCCESSFUL`; 57 actionable tasks, 7 executed, 50 up-to-date).
- PASS — `git diff --check`.
- PASS — `python scripts/dev.py workflow` (cycle 217 active at `EXECUTE`; Gate 1 approval fingerprint matches the plan).
- NOT RUN — automated tests; excluded by the approved plan.
- NOT RUN — device install, screenshot capture, and visual matrix; excluded because the approved scope is nonvisual.

## Limits

The build proves compilation only. The mode, missing-input, horizon, cloud-evidence, and repeatability cases above are source-derived review, not runtime assertions. No installed visual comparison was made; unchanged rendering is supported by the source-level preservation of the old transfer equations and their draw use, not by a device capture.
