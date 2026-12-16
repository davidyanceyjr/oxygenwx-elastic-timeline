# OX-LUN.10 — Moon contrast and local night fill

**Gate 2 documentation package:** ready for owner review; not yet approved.  
**Cycle:** `215-oxlun9-moon-contrast-night-sky` · **Device:** Pixel 3 XL (`8AKY0M32X`, Android 12)

## Behavior

- `CatalogAtmosphericScene` continues to use the neutral Moon master. `CatalogUrbanParkScene` opts into a Park-only master derived from the same neutral surface. The alpha silhouette and surface registration stay identical.
- The Park master applies the curve `v + 0.52 × v × (255 − v) / 255` to source tones. The CPU phase renderer uses the Park tones only for the directly lit component; the neutral master still supplies the dark surface. Phase direction, terminator geometry, Moon size, and phase calculations are unchanged.
- Urban Park Moonlight is zero unless selected-time lighting and weather both say NIGHT, the Moon cue is visible, a lunar state exists, elevation is finite and above 0°, and illumination is finite. Strength is `clamp(illumination) × sin(geometric elevation)`.
- The local radial fill is drawn with the Moon cue at the MOON layer (`0.90 × strength`, radius `min(42% width, 30% height)`). The cloud layers follow it, so clouds still cover both the disk and nearby fill. The normal full-scene nightfall pass still runs later. Moonlight no longer reduces darkness on the whole Park or its distant planes.
- The existing new-Moon glow cutoff remains in the Moon cue. First City does not opt into the Park master or Park fill.

## Source map

- [AtmosphericScene.kt](../../../app/src/main/java/com/oxygen/weather/timeline/ui/AtmosphericScene.kt) — Park-only selection, gates, fill radius/alpha, and layer order.
- [LunarPhaseBitmapRenderer.kt](../../../app/src/main/java/com/oxygen/weather/timeline/ui/LunarPhaseBitmapRenderer.kt) — neutral/Park bitmap loading, memory accounting, and renderer opt-in.
- [LunarPhaseCpuRasterizer.kt](../../../app/src/main/java/com/oxygen/weather/timeline/ui/LunarPhaseCpuRasterizer.kt) — neutral dark surface and Park direct-lit surface composition.
- [lunar_artwork.py](../../../scripts/lunar_artwork.py) and [SOURCE.md](../../../artwork/lunar/SOURCE.md) — deterministic tone derivation and artwork provenance.

## Evidence and observations

The installed night comparison uses the same Park scene and date. The before hierarchy reports `7:12:29 PM CST`; the after hierarchy reports `7:11:48 PM CST` (41 seconds apart, with the after 12 seconds before 7:12:00). Both report 40°, Clear night, and Wednesday Dec 16. The app rounds its mural label down, so the after screenshot visibly reads 7:11 PM. Originals and matching UI hierarchies are in `.codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/`.

At fixed screenshot pixels (RGB, not calibrated luminance):

| Sample | Before | After |
| --- | --- | --- |
| Moon shadow side `(1028,768)` | `(49,54,62)` | `(51,56,66)` |
| Moon reflected side `(1072,768)` | `(79,85,91)` | `(95,99,108)` |
| Sky near Moon `(1100,768)` | `(70,84,99)` | `(66,76,93)` |
| Far sky `(900,768)` | `(65,81,96)` | `(56,67,82)` |

The measured near-to-far sky difference increased from `(5,3,3)` to `(10,9,11)` RGB levels. The close-up crop and full installed comparison are shown on the [UI artwork board](ui-artwork-board.png); the crops are derived from, and do not replace, the full-resolution originals.

The installed production-renderer phase captures and their UI hierarchies record these samples:

| Phase | Cycle / illumination | Elevation | Selected context |
| --- | --- | --- | --- |
| New Moon | 1.000 / 0% | 15.3° | Day |
| Waxing Crescent | 0.119 / 13% | 12.2° | Night |
| First Quarter | 0.247 / 48% | 25.3° | Night |
| Waxing Gibbous | 0.387 / 88% | 64.1° | Night |
| Full Moon | 0.501 / 100% | 38.5° | Night |
| Waning Gibbous | 0.625 / 85% | 48.2° | Night |
| Last Quarter | 0.741 / 53% | 39.6° | Night |
| Waning Crescent | 0.869 / 16% | 16.4° | Night |
| Intermediate | 0.311 / 69% | 58.8° | Night |
| Intermediate | 0.547 / 98% | 68.8° | Night |

Those phase frames come from the installed debug harness, which calls the production Moon renderer and Park scene. Its synthetic `SceneReading` has no solar events, so its visible scene background stays day-like even when the header says night; use the frames for phase orientation, terminator, and surface detail only. The generated [Urban Park phase sheet](../../../artwork/lunar/phase-reference-sheet-urban-park.png) is an offline renderer reference, not a device capture. The low Waxing Crescent preview is partly lost against the Park skyline at its selected 12.2° elevation.

## Verification record

| Command / observation | Result |
| --- | --- |
| `python scripts/lunar_artwork.py` | Pass; generated both masters and both phase sheets with deterministic assertions. |
| `python scripts/lunar_artwork.py --check-only` | Pass; outputs matched the deterministic build and validation. |
| `python scripts/dev.py run --serial 8AKY0M32X --activity com.oxygen.weather.timeline.data.debug.DebugLunarProductionSceneActivity` | Pass; Gradle `BUILD SUCCESSFUL`, streamed install `Success`, diagnostic activity launched. This installed the final code and artwork. |
| `python scripts/dev.py screenshot` on the main activity | Pass; full-resolution before, after, and daylight frames captured at 1440 × 2960 with UI hierarchy XML. |
| Eight canonical phase captures and two intermediate phase captures | Pass; installed production renderer; each screenshot has a matching UI hierarchy. See `phase-*.png` and `phase-*.xml` under the cycle evidence directory. |
| Dedicated main-app below-horizon and cloud-occlusion captures | Not run; their guards and draw order are source-derived in `AtmosphericScene.kt`. |
| Automated tests | Not run; not authorized by the approved plan. |
| Commit, push, publication | Not run; Gate 3 is pending. |

The main-app daylight capture at 10:51 AM shows the daytime scene and Sun. The separate source gate sets Park Moonlight to zero outside selected-time NIGHT and weather NIGHT; the debug phase harness is not used as proof of that runtime gate. The daylight screenshot does not contain a visible Moon. New-Moon illumination is 0% in the installed phase capture, and the existing `URBAN_PARK_NEW_MOON_GLOW_CUTOFF` condition is unchanged.

## Board source and rendered file

- Editable diagram: [behavior-board.svg](behavior-board.svg)
- Rendered diagram: [behavior-board.png](behavior-board.png)
- Owner approval: pending. No publication has been prepared.
