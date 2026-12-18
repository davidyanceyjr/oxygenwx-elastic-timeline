# OX-LS.4 implementation and installed evidence

**Cycle:** `220-oxls4-directional-lunar-illumination` · **Slice:** OX-LS.4

**Device:** Pixel 3 XL (`8AKY0M32X`), Android 12, 1440 × 2960

**Build fingerprint:** `google/crosshatch/crosshatch:12/SP1A.210812.016.C1/8029091:user/release-keys`

**Location:** Phoenix, AZ (`33.44838, -112.07404`), `America/Phoenix` (MST, UTC−07:00)
**Evidence captured:** 2026-12-18 UTC

The product owner approved the revised Gate 1 evidence criteria and reactivated OX-LS.4 on 2026-12-18. This evidence package is revised for those criteria and is pending refreshed Gate 2 review. No Gate 3 publication approval is recorded here.

## Implementation summary

- Added Park-owned lunar response mapping in `UrbanParkDirectionalLunarResponse.kt`. It reads calculated lunar direction, illumination, selected lighting mode, and supported cloud attenuation from `EnvironmentalLightingState`; it also requires the selected reading's `LightPhase.NIGHT`.
- Reused the continuous lunar east-left/west-right projection basis. Source horizontal is `−sin(azimuth) × cos(elevation)` and vertical is `sin(elevation)`. The walkway-top receiver uses the positive vertical component; the scene-left-facing blue-wall receiver uses the positive opposite horizontal component.
- Eligibility requires an available Moon above the geometric horizon and illumination above the approved `0.5%` cutoff. Intensity is `illumination × nonnegative directional response × 0.08`, bounded by the approved `0.08` maximum. This is an authored illustration value, not irradiance.
- Integrated two lunar draw passes in the foreground branch using the existing walkway and blue-wall masks, bounds, transform, and source-alpha isolation. They follow plate grading and solar passes, before later painted surfaces. Shared cloud attenuation uses `0.35 + 0.65 × attenuation`; null cloud evidence omits only the extra multiplier.
- Local Moon sky fill remains in its earlier branch before the three cloud layers. The Moon cue, phase renderer, terminator, body opacity and size, glow behavior/cutoff, cloud order, artwork, and other worlds were not changed.

## Receiver metadata

The unchanged foreground matte is `app/src/main/res/drawable-nodpi/urban_park_foreground_matte.png` (887 × 1774 RGBA), SHA-256 `793d571aee363a2389172d11c3d4fc3c5e14f32bffec063424f958191941e183`.

| Receiver | Existing mask | Bounds (left, top, right, bottom; right/bottom exclusive) | Dimensions | SHA-256 |
| --- | --- | ---: | ---: | --- |
| Walkway / ground | `urban_park_walkway_solar_mask.png` | `(298, 1208, 698, 1773)` | 887 × 1774 RGBA | `1f80e96a26af799194dec87f206f507434d5a6f688a513c5811de0829f3f2bed` |
| Blue mural wall face | `urban_park_blue_wall_solar_mask.png` | `(6, 920, 382, 1291)` | 887 × 1774 RGBA | `1587a1a4b7f618e3b100a779cb52621a2ff30b18179bb8a41a963ab98b8beb09` |

These are existing OX-LS.3 masks and 2D illustration descriptors, not surveyed surface normals. No production art or mask changed in OX-LS.4.

## Installed states captured

Each PNG is an original connected-device capture. Matching JSON records the capture timestamp, device, dimensions, and requested state; matching XML is the device accessibility hierarchy. The hierarchy independently confirms the selected local date/time, location, and displayed condition. It does not expose calculated lunar values, selected lighting mode, or numeric cloud attenuation.

| State | Selected state confirmed by hierarchy | Lunar/source evidence | Supported forecast fact | Capture |
| --- | --- | --- | --- | --- |
| High/bright clear night | Dec 23, 2026, 10:42:22 PM MST; Clear night | Astronomy Engine calculation at selected instant: azimuth 96.354919°, elevation 63.588136°, illumination 0.998366; Sun elevation −64.855033° | Live catalog, 11:00 PM MST: clear, cloud cover 0% | `high-bright-clear-night.png` |
| Low/weak clear night | Dec 11, 2026, 7:07:02 PM MST; Clear night | azimuth 236.415541°, elevation 4.751614°, illumination 0.078386; Sun elevation −21.500402° | Stored catalog fact, 7:00 PM MST: clear, cloud cover 0%; UI labels this selected timeline "Archived model forecast" | `low-weak-clear-night.png` |
| High/bright cloudy night | Dec 23, 2026, 12:37:59 AM MST; Cloudy or overcast | azimuth 248.819207°, elevation 75.910054°, illumination 0.989702; Sun elevation −79.709194° | Live catalog, 1:00 AM MST: cloudy, cloud cover 82% | `high-bright-cloudy-night.png` |
| Daylight with Moon above horizon | Dec 17, 2026, 3:29:57 PM MST; Sunny | azimuth 109.881597°, elevation 34.290023°, illumination 0.576308; Sun elevation 18.062127° | Live catalog, 3:00 PM MST: clear, cloud cover 0% | `daylight-moon-above.png` |
| Near-new Moon in daylight | Dec 8, 2026, 3:43:19 PM MST; Sunny | azimuth 225.894829°, elevation 10.665685°, illumination 0.002359 (below 0.005 cutoff); Sun elevation 15.861619° | Stored catalog fact, 4:00 PM MST: clear, cloud cover 0%; UI labels this selected timeline "Archived model forecast" | `near-new-daylight.png` |
| Bright Moon below horizon | Dec 27, 2026, 9:14:05 PM MST; Clear night | azimuth 72.807616°, elevation −9.749920°, illumination 0.765158; Sun elevation −46.201952° | Live catalog, 9:00 PM MST: clear, cloud cover 0% | `bright-moon-below-horizon.png` |
| Earlier scrub state | Dec 23, 2026, 7:35:50 PM MST; Clear night | azimuth 73.967943°, elevation 26.440689°, illumination 0.998913; Sun elevation −26.329084° | Live catalog, 8:00 PM MST: clear, cloud cover 2% | `night-scrub-earlier.png` |
| Scrub return state | Dec 23, 2026, 8:54:22 PM MST; Clear night | azimuth 82.173865°, elevation 41.860178°, illumination 0.998693; Sun elevation −42.558990° | Live catalog, 9:00 PM MST: clear, cloud cover 0% | `night-scrub-return.png` |

The scrub began from a hierarchy-confirmed 9:02:14 PM MST selection (Moon azimuth 83.028008°, elevation 43.430674°, illumination 0.998670; Sun elevation −44.198473°), captured in `night-scrub-end-window.xml`; a matching screenshot was not retained. The captured 7:35 PM and 8:54 PM states show scrub checkpoints and return. Still captures do not establish frame-by-frame behavior.

## Source-derived receiver response from captured inputs

The following normalized values apply the implemented Park formula separately to each registered receiver. They are calculated from the hierarchy-confirmed selected instants and host-calculated lunar inputs above. They are not image luminance measurements. The cloud percentage is the closest supporting hourly catalog fact, not an exact selected-instant cloud measurement.

| Captured state | Walkway response before cloud factor | Blue-wall response before cloud factor | Cloud factor | Walkway response after cloud factor | Blue-wall response after cloud factor |
| --- | ---: | ---: | ---: | ---: | ---: |
| High/bright clear night | 0.071532 | 0.035309 | 1.000 (0% supported cloud) | 0.071532 | 0.035309 |
| Low/weak clear night | 0.000519 | 0.000000 (receiver faces away) | 1.000 (0% supported cloud) | 0.000519 | 0.000000 |
| High/bright cloudy night | 0.076794 | 0.000000 (receiver faces away) | 0.467 (82% nearby hourly cloud fact) | 0.035863 | 0.000000 |

The captured clear states therefore resolve a larger source-derived contribution for both receivers at high/bright than at low/weak. For a fixed source and receiver response, 82% cloud cover gives multiplier `0.35 + 0.65 × 0.18 = 0.467`, compared with `1.0` for supported clear conditions. The cloudy capture uses a different selected instant and lunar bearing, so its screenshot is not used as an isolated clear/cloudy visual comparison.

### Evidence provenance and limits

- The device's persisted Phoenix forecast catalog was read without modification. The catalog payload had `LIVE` provenance, `geonames:5308655`, matching coordinates/zone, and a Dec 3–30, 2026 window. The installed hierarchy labels the Dec 11 and Dec 8 selected timelines "Archived model forecast"; other captured selections show "Forecast timeline." Cloud percentages above come from the closest displayed supporting hourly fact, not from the exact selected instant. Do not collapse the catalog payload provenance and the UI's per-selection forecast label into one claim.
- Lunar azimuth, geometric elevation, illuminated fraction, and Sun elevation were calculated on the host for the hierarchy-confirmed selected instants using Astronomy Engine 2.1.19 and the installed app's `AstronomyEngineLunarModel` calculation at the Phoenix coordinates. These are source-derived inputs, not values displayed or independently reported by the device UI. They are not measurement of scene illumination.
- Visual inspection of the captured states confirms the Moon/scene composition, cloud layer, low Moon near the skyline, daylight states, and the Moon-below-horizon state. The night scenes remain coherent and visibly night-like, with no obvious broad wash or artifact at screenshot scale. The lunar surface contribution is too subtle to isolate in these full-scene captures; the source-derived table above establishes response ordering, not measured surface luminance.
- The live Phoenix forecast window places the near-new Moon above the horizon only in daylight for this captured case. The near-new screenshot does not independently demonstrate the night illumination cutoff; source review confirms the `<= 0.005` branch returns no surface response. A missing-direction or null-cloud state was not forced; source review confirms these inputs return no Moon direction or omit only the additional cloud multiplier, respectively.
- The cloudy high-Moon scene is not a same-instant clear/cloudy pair. Its supported 82% hourly fact demonstrates a cloudy installed state; the numeric attenuation rule is established by the shared source formula and the same-input multiplier calculation above, not by comparing screenshot pixels.
- Pixel-difference receiver clipping and a matched OX-LUN.10 pixel baseline were not run and are not required by the revised Gate 1 evidence criteria. Source inspection confirms both lunar passes use the existing registered masks, source bounds, transform, and foreground-alpha clip; the Moon and cloud ordering call sites are unchanged. No automated tests were added or run, as the approved plan does not authorize them.

## Source-derived behavior review

| Case | Source result | Installed evidence |
| --- | --- | --- |
| Both night indicators, available Moon above horizon, illumination `> 0.005` | Eligible; each receiver follows its directional component and illumination | High/bright clear: walkway 0.071532, wall 0.035309. Low/weak clear: walkway 0.000519, wall 0.000000. Values are source-derived, not measured from pixels. |
| Either selected mode or `LightPhase` is not night | No lunar surface term | Daylight/Moon-above state captured; `LightPhase` is confirmed from the selected reading in source review, not exposed in hierarchy |
| Moon below horizon | No lunar surface term | Bright-Moon/below-horizon state captured; geometric elevation is source-derived |
| Illumination `<= 0.005` | No lunar surface term | Near-new state captured in daylight only; the cutoff branch is source-reviewed, not independently isolated on device |
| Supported cloud attenuation | Shared curve applies `0.35 + 0.65 × attenuation` | 82% hourly cloud fact gives multiplier 0.467 for a fixed source input; cloudy device state captured |
| Cloud attenuation null | Extra multiplier omitted; missing evidence remains missing | NOT RUN on device; branch and evidence handling source-reviewed |
| Adjacent eligible selected times | Formula varies continuously except at authored positive-part receiver boundaries and explicit eligibility cutoff | Scrub checkpoints captured; formula continuity source-reviewed. Still captures do not establish frame-by-frame smoothness. |
| Receiver isolation and retained Moon/cloud behavior | Shared draw operation applies receiver mask, bounds, transform, and foreground-alpha clip; existing Moon/cloud call sites remain unchanged | Build/source integration passed; captures show no obvious leak or broad wash at screenshot scale. Pixel differences and a matched Moon baseline not run or required. |

No automated test was added or run; the approved plan does not authorize automated tests.

## Commands and verification

The following commands were run during the implementation/evidence cycle. Evidence-only captures did not rebuild or modify application code.

| Command or action | Result |
| --- | --- |
| `python scripts/dev.py contract` | Pass. Transport contract reported OK. |
| `python scripts/dev.py build` | Pass. Debug build: `BUILD SUCCESSFUL` (57 actionable tasks, 7 executed). |
| `python scripts/dev.py run --serial 8AKY0M32X` | Pass. Debug build installed and launched on Pixel 3 XL. |
| `python scripts/dev.py screenshot --serial 8AKY0M32X --output .codex/test-artifacts/220-oxls4-directional-lunar-illumination/<state>.png --metadata .codex/test-artifacts/220-oxls4-directional-lunar-illumination/<state>.json --state '<selected state>'` | Pass for each listed PNG; capture metadata notes state verification is not independent. |
| `adb -s 8AKY0M32X shell uiautomator dump /sdcard/oxls4-<state>-window.xml` and `adb -s 8AKY0M32X pull /sdcard/oxls4-<state>-window.xml .codex/test-artifacts/220-oxls4-directional-lunar-illumination/<state>-window.xml` | Pass for listed hierarchy captures. Hierarchy confirms selected time, location, and condition only. |
| Read-only extraction/query of installed catalog database | Pass. Confirmed live Phoenix catalog, 28-day window, hourly facts, and cloud support values summarized above. Database export remained in `/tmp/oxls4-catalog.db`. |
| `rsvg-convert -o .codex/concepts/OX-LS.4-directional-moonlight/behavior-board.png .codex/concepts/OX-LS.4-directional-moonlight/behavior-board.svg` | Pass. Behavior board rendered to 1600 × 1080 PNG. |
| Prior Gate 2 `rsvg-convert` for the UI board | Pass for the previously approved single-state board. This revision has a new rendered candidate. |
| Automated tests | NOT RUN, as the approved plan does not authorize them. |

## Current acceptance status

The revised Gate 1 evidence exit is supported: recorded actual-device inputs produce the required source-derived high/bright versus low/weak response ordering and supported-cloud multiplier; installed captures cover the specified visible states and show a coherent night scene without an obvious broad wash or artifact at screenshot scale. Cutoff, missing-input behavior, continuity, mask confinement, and retained Moon/cloud ordering are source-reviewed. The near-new cutoff is not independently isolated on device, null cloud and missing direction were not forced, and screenshots do not measure lunar surface luminance. These are recorded limits, not failed exit requirements. Gate 2 documentation is pending refreshed owner approval, and publication has not been approved.

## Documentation package

- [Behavior board](../../concepts/OX-LS.4-directional-moonlight/behavior-board.md), [editable SVG](../../concepts/OX-LS.4-directional-moonlight/behavior-board.svg), and [rendered PNG](../../concepts/OX-LS.4-directional-moonlight/behavior-board.png).
- [Revised UI artwork board](../../concepts/OX-LS.4-directional-moonlight/ui-artwork-board.md), [editable SVG](../../concepts/OX-LS.4-directional-moonlight/ui-artwork-board.svg), and [rendered PNG](../../concepts/OX-LS.4-directional-moonlight/ui-artwork-board.png).

The cycle plan manifest records Gate 1 approval of the revised evidence requirements. Refreshed Gate 2 artifact fingerprints and approval remain pending.
