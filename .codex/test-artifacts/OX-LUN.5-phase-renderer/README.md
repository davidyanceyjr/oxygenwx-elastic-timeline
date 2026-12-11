# OX-LUN.5 — Production lunar phase renderer evidence

Date: 2026-12-11
Device: Pixel 3 XL (`8AKY0M32X`), Android 12 / API 31, 1440 × 2960, 560 dpi, 60 Hz.
Workflow: owner-authorized experimental reverse sequence; canonical cycle pointer remains `IDLE`.

## Owner board approval

The owner approved the OX-LUN.5 behavior and UI board package on 2026-12-11 after review. These are the exact board artifact fingerprints reviewed:

| Board artifact | SHA-256 |
| --- | --- |
| `.codex/concepts/OX-LUN.5-phase-renderer-behavior-board.dot` | `7974b98c9f391def638ebff314be347b9b88ccd712fb43be76f7ea552093fa16` |
| `.codex/concepts/OX-LUN.5-phase-renderer-behavior-board.svg` | `e167b79e50a35100942b47d0f29f220e3ea14951d8f8dc17464ffb44730dc127` |
| `.codex/concepts/OX-LUN.5-phase-renderer-behavior-board.png` | `caf263afc7c2bd984dc7ea1d59b64622a16827414d99373644870d2d4b167a4f` |
| `.codex/concepts/OX-LUN.5-phase-renderer-ui-board.svg` | `10d44280cb9bc50dbdd87f8334e123461d4b8826c4d63afa002dadd31ade2574` |
| `.codex/concepts/OX-LUN.5-phase-renderer-ui-board.png` | `0795ff33b92261f8c37c8fa2c9884ae47b0e920e0f42e3e776f28ac21bf8bc69` |

## Implementation under review

The shared First City and Urban Park cue now receives `SceneReading.calculatedLunarState` as a typed input. Provider daily lunar facts remain separate. The production renderer uses the OX-LUN.4-approved CPU-light method and the OX-LUN.3 neutral master. It renders a 256 × 256 output from the 512 × 512 master on a cancellable `Dispatchers.Default` worker, preserves source alpha and surface geography, and keys the cache only from the calculated lighting vector. Existing lunar cue position, scale, visibility, layer order, and the independent OX-LUN.6 glow scope remain unchanged.

The output copy is 256 px because the Pixel's installed cue is about 130 px across; this retains roughly 2× sampling at that display size while lowering per-state work. The earlier full-resolution output did not meet the integrated stress run timing, while the final renderer-only run below passed the approved OX-LUN.4 limits.

## Installed phase states

The captures are real Pixel screenshots saved at 437 × 900 (the Android capture tool's 900 px maximum dimension). Each target was selected in the debug-only preview, whose phase dataset uses the offline model for Chicago and chooses an above-horizon sample at or above 15° when available so the disk is visible in the scene. Times and values below are the rendered state read back from the installed UI.

| Target | Scene | Chicago local time | Cycle | Illuminated | Elevation | Bright-limb PA | Light |
| --- | --- | --- | ---: | ---: | ---: | ---: | --- |
| New Moon | First City | Jan 7 14:11 CST | 1.000 | 0% | 15.3° | 1.6° | Day |
| Waxing Crescent | First City | Dec 12 16:52 CST | 0.118 | 13% | 20.0° | 259.2° | Day |
| First Quarter | First City | Dec 16 21:16 CST | 0.247 | 48% | 25.3° | 246.7° | Night |
| Waxing Gibbous | First City | Dec 20 15:03 CST | 0.376 | 86% | 18.1° | 257.0° | Day |
| Full Moon | First City | Dec 23 19:49 CST | 0.501 | 100% | 38.5° | 16.0° | Night |
| Waning Gibbous | First City | Dec 27 00:36 CST | 0.625 | 85% | 48.2° | 108.9° | Night |
| Last Quarter | First City | Dec 30 08:55 CST | 0.744 | 52% | 22.6° | 113.6° | Day |
| Waning Crescent | First City | Jan 3 09:47 CST | 0.873 | 15% | 20.5° | 97.9° | Day |

An intermediate slider selection also rendered: Waning Gibbous, cycle 0.592, 92% illuminated, Dec 26 03:20 CST, altitude 62.9°, PA 103.6°, night. Urban Park was installed and exercised at Waxing Crescent and Full Moon; its capture labels and location/weather mural remain visible.

Captures: `new-moon-first-city.png`, `waxing-crescent-first-city.png`, `first-quarter-first-city.png`, `waxing-gibbous-first-city.png`, `full-first-city.png`, `waning-gibbous-first-city.png`, `last-quarter-first-city.png`, `waning-crescent-first-city.png`, `intermediate-waning-gibbous-first-city.png`, `waxing-crescent-urban-park.png`, and `full-urban-park.png`.

Pre-implementation reference used during review: `.codex/test-artifacts/OX-LUN.3-lunar-artwork/pre-implementation-pixel-reference.png`.

## Determinism

The installed sequence selected Full Moon → Waxing Gibbous → Full Moon. Both Full Moon reads returned `0.501 cycle · 100% · Dec 23 19:49 CST · altitude 38.5° · PA 16.0° · night`. `compare -metric AE -crop 437x634+0+112 phase-roundtrip-full-before.png phase-roundtrip-full-after.png null:` returned `0 (0)`: the captured scene pixels were identical across the repeated selection.

`LunarPhaseCpuRasterizerTest` checks full/new light floors, waxing/waning orientation, preserved alpha/geography, and cache identity independent of path position. `FirstCityThemeTest`, `FirstCityThemeSolarPathTest`, `LunarPathProjectionTest`, and `SemanticScenePlanLunarModelTest` cover typed handoff and unchanged calculated paths.

## Performance

The approved OX-LUN.4 renderer gate is pooled `FrameMetrics.TOTAL_DURATION` p95 ≤ 16.7 ms, frames over 33.3 ms < 1%, and retained bitmaps ≤ 8 MiB. The final comparable run used the production `rememberLunarPhaseImage` path in a 232 dp display-only preview: 2 s warm-up, then three continuous 10 s lunation scrubs on the Pixel.

| Measure | Final result | Gate |
| --- | ---: | ---: |
| Pooled frames | 831 | — |
| Pooled frame p95 | 15.505 ms | ≤ 16.7 ms |
| Frames over 33.3 ms | 0% | < 1% |
| Peak retained renderer bitmaps | 6,553,600 B (6.25 MiB) | ≤ 8 MiB |

An additional full-scene auto-scrub stress fixture was slower and is kept distinct from the approved renderer-only protocol: the live First City fixture measured 39.31 ms p95 with 62.13% over 33.3 ms; a fixed-lunar-lighting diagnostic measured 51.79 ms p95 with 82.67% over 33.3 ms. Those fixtures also continuously changed the complete debug scene, description, and controls, so they do not isolate the lunar renderer and are not presented as passing performance acceptance. App-wide scrubbing performance is not claimed by this slice.

## Verification

Passed on the final source state:

```text
./gradlew :app:testDebugUnitTest --tests 'com.oxygen.weather.timeline.ui.LunarPhaseCpuRasterizerTest' --tests 'com.oxygen.weather.timeline.presentation.scene.FirstCityThemeTest' --tests 'com.oxygen.weather.timeline.presentation.scene.FirstCityThemeSolarPathTest' --tests 'com.oxygen.weather.timeline.presentation.scene.LunarPathProjectionTest' --tests 'com.oxygen.weather.timeline.presentation.scene.SemanticScenePlanLunarModelTest' --tests 'com.oxygen.weather.timeline.data.debug.LunarPhaseExperimentMathTest' :app:assembleDebug
```

Result: `BUILD SUCCESSFUL`; the focused tests and debug APK assembly passed. The installed Urban Park preview initially exposed a missing `LocalAppClock` provider in the debug harness; the harness now supplies `AppClock.clock`, and the production scene toggles/rendered captures succeeded after that correction. The application-side renderer was not changed to address that harness-only failure.

`python scripts/dev.py workflow` reported `Workflow scaffold: OK`; `.codex/current.md` remains `IDLE`. No commit or push has been made.
