# OX-LS.3 implementation and verification evidence

**Cycle:** `219-oxls3-directional-solar-illumination` · **Slice:** OX-LS.3  
**Gate:** The revised Gate 2 behavior and UI artwork documentation package, including the debug-simulator cloud comparison, was approved by the owner on 2026-12-17.
**Publication:** The implementation was published as `e4a69986baed2c4b3f57eb5be709da47fab44490` (`feat(scene): add directional solar response for Urban Park`). This evidence and documentation package was published as `4aa614e9495e1282d6cef0933b58501d7ccc6666` (`docs(scene): record OX-LS.3 cloud comparison evidence`) on `origin/main`.

## Implementation summary

- Added `scene-core/.../ScenePlaneDirectionalResponse.kt`. It draws one registered neutral mask into a bounded temporary layer, clips its alpha by the foreground source alpha with `DstIn`, and restores the tint with `SrcAtop`. The existing foreground grade remains drawn once at the existing Park plane branch.
- Added Park-owned direction mapping in `UrbanParkDirectionalSolarResponse.kt`. Sunrise-anchor azimuth maps to scene-left, sunset-anchor azimuth maps to scene-right, and geometric elevation supplies the vertical source component. The walkway descriptor faces upward; the visible blue wall descriptor faces scene-left.
- Integrated exactly two response passes after the foreground grade and before later painted/readout passes. No Sun cue, geometry, sky, clouds, astronomy, or other world draw branch was changed. Source inspection found no earlier direct surface-light contribution to remove; the OX-LS.2 ambient foreground grade remains.
- Added two 8-bit RGBA neutral masks in the foreground matte's 887 × 1774 source grid. RGB is white; selected mask coverage is binary 255 and outside coverage is 0. Medium-quality image sampling smooths the scaled mask boundary, then the shared operation applies foreground source alpha once with `DstIn`. The original foreground artwork is unchanged.

## Mask and source metadata

Source artwork `app/src/main/res/drawable-nodpi/urban_park_foreground_matte.png`:

- Dimensions: 887 × 1774, 8-bit RGBA.
- SHA-256: `793d571aee363a238bc4c28050469a63d6936d284e34d403937eb9b7f967b63e`.
- The displayed artwork hash was rechecked after mask authoring; the original artwork was not modified.

| Receiver | Mask resource | Nonzero source bounds (left, top, right, bottom; right/bottom exclusive) | Nonzero alpha pixels | SHA-256 |
| --- | --- | ---: | ---: | --- |
| Walkway / ground | `urban_park_walkway_solar_mask.png` | `(298, 1208, 698, 1773)` | 129,448 | `1f80e96a26af799194dec87f206f507434d5a6f688a513c5811de0829f3f2bed` |
| Blue mural wall face | `urban_park_blue_wall_solar_mask.png` | `(6, 920, 382, 1291)` | 74,451 | `1587a1a4b7f618e3b100a779cb52621a2ff30b18179bb8a41a963ab98b8beb09` |

The walkway mask uses a hand-authored source-grid path boundary and a neutral-material selection to leave adjacent plants, the curb-side water, rocks, lamp, and banner outside the receiving area. The wall mask selects the blue face by its source color range; it excludes the red/gold upper wall and green foliage. These are 2D art masks and response descriptors, not inferred normals or measured geometry. Mask coverage stays independent from the plate alpha; `DstIn` applies the original source alpha once. The operation uses the declared nonzero bounds only to reduce its temporary layer; both masks and the foreground still use the same full-plane `ScenePlaneTransform`.

## Direction and intensity contract

For selected azimuth `a`, sunrise anchor `as`, sunset anchor `ae`, and clockwise angular distance `d`:

`p = clamp(d(as, a) / d(as, ae), 0, 1)` and `sceneHorizontal = (2p - 1) × cos(elevation)`; `vertical = sin(elevation)`.

The walkway response is `max(0, vertical)`. The wall response is `max(0, -sceneHorizontal)`, so it receives from scene-left and fades toward scene-right. Mode tint/intensity in code is DAWN `.12` cool, SUNRISE `.20` warm, DAYLIGHT `.18` warm-neutral, SUNSET `.20` warm, and DUSK `.12` cool. `NIGHT`, missing direction, incomplete/below-horizon solar state, missing mode, or degenerate solar anchors produce no response. These constants are visual art response values.

When cloud attenuation is supported, its additional multiplier is `0.35 + 0.65 × cloudAttenuation`; `0` remains distinct from missing. When it is null, the extra multiplier is omitted and no clear-sky evidence is synthesized. The accepted cloud multiplier is not physical irradiance.

## Verification record

| Command / observation | Result |
| --- | --- |
| `python scripts/dev.py workflow` | Pass. The scaffold reported the cycle as `PLANNED`, `active_slice: null`, Gate 1 approved, publication pending. No lifecycle state was changed. |
| `python scripts/dev.py contract` | Pass. Transport contract check reported OK. |
| `python scripts/dev.py build` | Pass. Debug build completed; final run reported `BUILD SUCCESSFUL` (57 actionable tasks, 9 executed). |
| `python scripts/dev.py run --serial 8AKY0M32X` | Pass. Debug build installed and launched on Pixel 3 XL. |
| Installed screenshots and hierarchy captures | Pass for the available sunny morning, near-noon, later-afternoon, and night selections listed below. The device screenshot tool itself reports its state as not independently verified; corresponding hierarchy dumps confirm displayed date, location, local time, and condition. |
| `git diff --check` | Pass. |
| Automated tests / test creation | Not run / not performed. The plan does not authorize them. |

Device: Pixel 3 XL (`8AKY0M32X`), Android 12, fingerprint `google/crosshatch/crosshatch:12/SP1A.210812.016.C1/8029091:user/release-keys`, 1440 × 2960. The selected date is Thursday, Dec 17, 2026; the selected location is Phoenix, AZ.

| Capture | Displayed selection and condition | Original screenshot | Hierarchy |
| --- | --- | --- | --- |
| Morning | 9:33 AM MST · Sunny | [PNG](clear-morning.png) · [metadata](clear-morning.json) | [XML](clear-morning-window.xml) |
| Near noon | 11:58 AM MST · Sunny | [PNG](clear-midday.png) · [metadata](clear-midday.json) | [XML](clear-midday-window.xml) |
| Later afternoon | 3:26 PM MST · Sunny | [PNG](evening.png) · [metadata](evening.json) | [XML](evening-window.xml) |
| Night | 9:14 PM MST · Clear night | [PNG](night.png) · [metadata](night.json) | [XML](night-window.xml) |

### Matched near-noon clear/cloudy debug comparison

The installed `#debug` flow selected the SIMULATED source and loaded the deterministic synthetic catalog. The paired captures use the same Pixel 3 XL build, Urban Park scene, Phoenix location, and the same selected time: 11:29 AM mural time on Monday Dec 14 and Wednesday Dec 16. They are two dates apart near the winter solstice, so this holds local time and location constant while allowing a small date-dependent solar-position difference; exact solar angles are not exposed in the installed hierarchy.

| Sample | Installed selection | Synthetic input mapped from the active catalog | Captures |
| --- | --- | --- | --- |
| Clear | Monday, Dec 14 · 11:29 AM · Sunny · Phoenix | The displayed 25°F / Sunny sample uniquely matches the simulator row `CLEAR`, −4°C, 5% cloud cover. `EnvironmentalLightingState` converts that supplied cloud cover to attenuation 0.95. | [PNG](debug-clear-dec14-1129.png) · [metadata](debug-clear-dec14-1129.json) · [hierarchy](debug-clear-dec14-1129-window.xml) |
| Cloudy | Wednesday, Dec 16 · 11:29 AM · Cloudy or overcast · Phoenix | The displayed 41°F / Cloudy sample uniquely matches the simulator row `CLOUDY`, 5°C, 90% cloud cover. `EnvironmentalLightingState` converts that supplied cloud cover to attenuation 0.10. | [PNG](debug-cloudy-dec16-1129.png) · [metadata](debug-cloudy-dec16-1129.json) · [hierarchy](debug-cloudy-dec16-1129-window.xml) |

The source rows are in `app/src/main/java/com/oxygen/weather/timeline/data/catalog/SimulatedCatalogSource.kt`; non-null synthetic catalog values are marked `SUPPLIED` by `SemanticScenePlan.kt`, and `EnvironmentalLightingState.kt` only forwards cloud attenuation when that evidence is supplied. The renderer's documented visual multiplier is `0.35 + 0.65 × attenuation`: 0.9675 for the 5% clear sample and 0.415 for the 90% cloudy sample. This makes the cloudy direct-response multiplier about 57% lower than the clear multiplier, before solar direction/elevation and mode response. It is an authored visual curve, not a physical irradiance measurement.

The screenshots visibly confirm the clear and cloudy selected states in the same installed scene. The hierarchy confirms the selected date, same mural time, location, condition, and `SIMULATED` source. Numeric cloud cover and `SUPPLIED` evidence are established by matching the displayed sample to its unique simulator row and tracing the existing source-to-lighting contract; neither numeric value is printed in the UI. This closes the cloudy-weaker-than-clear comparison with matched near-noon local time and explicit synthetic input provenance. It is not a same-instant calibrated measurement.

Exact added capture commands:

```sh
python scripts/dev.py screenshot --serial 8AKY0M32X --output .codex/test-artifacts/219-oxls3-directional-solar-illumination/debug-clear-dec14-1129.png --metadata .codex/test-artifacts/219-oxls3-directional-solar-illumination/debug-clear-dec14-1129.json --state "Installed #debug SIMULATED source; Phoenix, AZ; Monday 2026-12-14 11:29 AM mural time; sunny; simulator cloud cover 5% (cloud attenuation 0.95, source evidence supplied); Urban Park."
adb -s 8AKY0M32X shell uiautomator dump /sdcard/oxls3-debug-clear-matched-window.xml
adb -s 8AKY0M32X pull /sdcard/oxls3-debug-clear-matched-window.xml .codex/test-artifacts/219-oxls3-directional-solar-illumination/debug-clear-dec14-1129-window.xml
python scripts/dev.py screenshot --serial 8AKY0M32X --output .codex/test-artifacts/219-oxls3-directional-solar-illumination/debug-cloudy-dec16-1129.png --metadata .codex/test-artifacts/219-oxls3-directional-solar-illumination/debug-cloudy-dec16-1129.json --state "Installed #debug SIMULATED source; Phoenix, AZ; Wednesday 2026-12-16 11:29 AM mural time; cloudy/overcast; simulator cloud cover 90% (cloud attenuation 0.10, source evidence supplied); Urban Park."
adb -s 8AKY0M32X shell uiautomator dump /sdcard/oxls3-debug-cloudy-matched-window.xml
adb -s 8AKY0M32X pull /sdcard/oxls3-debug-cloudy-matched-window.xml .codex/test-artifacts/219-oxls3-directional-solar-illumination/debug-cloudy-dec16-1129-window.xml
```

The selected times were reached by a short continuous timeline scrub from morning through late afternoon and into night; screenshots are discrete endpoint captures, not a video recording. The visible Sun cue is on scene-left in the morning capture and scene-right in the later-afternoon capture. At night, the Sun cue is absent and no direct response is resolved by the source contract.

Exact screenshot commands for the final installed build:

```sh
python scripts/dev.py screenshot --serial 8AKY0M32X --output .codex/test-artifacts/219-oxls3-directional-solar-illumination/clear-morning.png --metadata .codex/test-artifacts/219-oxls3-directional-solar-illumination/clear-morning.json --state "Phoenix, AZ; selected Thursday 2026-12-17 at 9:33 AM MST; Sunny. Exact solar elevation and supported cloud-cover evidence are not exposed by the installed hierarchy."
python scripts/dev.py screenshot --serial 8AKY0M32X --output .codex/test-artifacts/219-oxls3-directional-solar-illumination/clear-midday.png --metadata .codex/test-artifacts/219-oxls3-directional-solar-illumination/clear-midday.json --state "Phoenix, AZ; selected Thursday 2026-12-17 at 11:58 AM MST; Sunny. Exact solar elevation and supported cloud-cover evidence are not exposed by the installed hierarchy."
python scripts/dev.py screenshot --serial 8AKY0M32X --output .codex/test-artifacts/219-oxls3-directional-solar-illumination/evening.png --metadata .codex/test-artifacts/219-oxls3-directional-solar-illumination/evening.json --state "Phoenix, AZ; selected Thursday 2026-12-17 at 3:26 PM MST; Sunny. Exact solar elevation and supported cloud-cover evidence are not exposed by the installed hierarchy."
python scripts/dev.py screenshot --serial 8AKY0M32X --output .codex/test-artifacts/219-oxls3-directional-solar-illumination/night.png --metadata .codex/test-artifacts/219-oxls3-directional-solar-illumination/night.json --state "Phoenix, AZ; selected Thursday 2026-12-17 at 9:14 PM MST; Clear night condition. Exact solar eligibility and supported cloud-cover evidence are not exposed by the installed hierarchy."
```

## Limits and pending acceptance evidence

- The installed screen and `dev.py screenshot` metadata do not print numeric cloud cover, its `SUPPLIED` flag, exact `EnvironmentalLightingState` solar elevation, or selected lighting mode. The debug comparison traces cloud values and evidence through the active synthetic catalog and source contract; exact solar angle/mode remains unavailable in the installed hierarchy.
- The debug pair now supplies the cloudy comparison with supported synthetic inputs at the same near-noon local time, scene, location, and installed build. The selections differ by two calendar days, and exact selected solar mode/elevation values are not exposed in the installed hierarchy. Treat this as a matched-time daylight comparison, not a same-instant calibrated measurement.
- These installed screenshots confirm the applicable rendered scene is present and the selected input can be scrubbed. They are not a calibrated before/after comparison and do not independently establish the magnitude or continuity of the directional contribution. No source-unavailable state was forced in the installed app.
- No automated pixel-mask leak test or focused response test was created or run. The source/mask alignment was inspected on the shared 887 × 1774 matte grid; no measured performance benchmark was run.

## Sources

- `scene-core/src/main/java/com/oxygen/weather/scenecore/ScenePlaneDirectionalResponse.kt`
- `app/src/main/java/com/oxygen/weather/timeline/presentation/scene/UrbanParkDirectionalSolarResponse.kt`
- `app/src/main/java/com/oxygen/weather/timeline/ui/AtmosphericScene.kt`
- `app/src/main/res/drawable-nodpi/urban_park_foreground_matte.png` and the two `urban_park_*_solar_mask.png` resources
- [Behavior board](../../concepts/OX-LS.3-directional-sunlight/behavior-board.png) · [UI artwork board](../../concepts/OX-LS.3-directional-sunlight/ui-artwork-board.png)

Gate 2 documentation approval is recorded. The unverified cloud comparison and installed state limitations remain open. Gate 3 publication is not authorized.
