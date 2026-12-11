# OX-LUN.5 behavior contract — Production lunar phase rendering

## Accepted inputs and ownership

- `SceneReading.calculatedLunarState` is the sole instantaneous lunar lighting input. It is calculated for the catalog coordinates and selected instant by the OX-LUN.1 model.
- `FirstCityTheme` carries the typed state into `FirstCityComposition.lunarVisualState`; Compose does not recalculate astronomy.
- Provider daily phase/day/rise/set facts remain provider facts and are not substituted for the selected instant's phase.
- The OX-LUN.2 lunar cue owns position, horizon visibility, and artistically scaled size. OX-LUN.5 changes the body image only.

## Rendering behavior

- Use the owner-accepted OX-LUN.4 CPU-light method, including its 5.5% minimum near-new illumination treatment.
- Use the approved transparent OX-LUN.3 neutral master. Downsample the 512 px master to a 256 px render copy for the Pixel scene size, then apply the calculated illumination and bright-limb direction. Preserve alpha and fixed near-side surface geography.
- Decode and rasterize off the UI thread. Check coroutine cancellation between row groups.
- Key the LRU by the actual calculated light-direction vector. Position, path progress, and timeline zoom are not cache inputs. Cache capacity is 5 MiB; the total retained master/cache/display peak must stay within 8 MiB.
- Both Catalog First City and Catalog Urban Park use the same phase image in the existing shared cue path. Keep the current glow, cue position/scale, visibility rules, and scene layer order. Missing calculated state yields no phase image and follows the existing visibility contract.
- OX-LUN.6 owns the separate lunar glow/atmospheric treatment. Other themes and unrelated timeline behavior are excluded.

## Review and acceptance evidence

- Review all eight named phases plus an intermediate state, including waxing and waning, daylight and nighttime, on the connected Pixel.
- The comparable renderer-only timing method is the approved OX-LUN.4 protocol: 2 s warm-up, three 10 s scrubs, pooled `FrameMetrics.TOTAL_DURATION`; p95 ≤ 16.7 ms, frames over 33.3 ms < 1%, and ≤ 8 MiB retained bitmaps.
- The final renderer-only measurement passed: 831 pooled frames, 15.505 ms p95, 0% over 33.3 ms, 6.25 MiB peak retained bitmaps.
- Additional full-scene auto-scrub stress measurements are recorded in `.codex/test-artifacts/OX-LUN.5-phase-renderer/README.md` as non-comparable diagnostics, not as passing renderer-gate evidence. They do not establish app-wide scrubbing performance.
- Installed phase screenshots, exact state readbacks, deterministic repeat capture comparison, the approved OX-LUN.4 baseline, and verification command/results are documented in that README.

## Proposed visual contract

The Moon remains a single centered transparent body at the established First City/Urban Park cue position and size. The terminator follows the selected instant, its limb orientation follows the observer-relative bright-limb angle, and surface landmarks do not rotate with the phase. New-Moon lighting remains faint per the accepted 5.5% floor. The UI artwork board shows the installed Pixel samples from both affected scenes; controls in the debug preview are test tooling, not proposed product controls.
