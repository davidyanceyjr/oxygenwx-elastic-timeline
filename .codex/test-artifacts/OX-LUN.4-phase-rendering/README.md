# OX-LUN.4 — Experimental phase rendering evidence

Date: 2026-12-10

## Workflow and scope

The owner authorized the experimental reverse workflow: implement, verify on the connected Pixel, prepare boards, obtain approval for the exact board package, then commit and push. The canonical cycle pointer remains `IDLE`; this experiment does not create a conventional cycle or change `docs/ROADMAP.md`.

**OX-LUN.4 remains an experiment. No rendering candidate is selected or approved for production.** The evidence compares 64-frame PNG, 128-frame PNG, and API 26-compatible CPU bitmap lighting. Production Moon drawing and path behavior are unchanged. The experiment is isolated in `app/src/debug`, with its unit tests in `app/src/testDebug`.

The connected device reference from before implementation is [the OX-LUN.3 pre-implementation Pixel capture](../OX-LUN.3-lunar-artwork/pre-implementation-pixel-reference.png), SHA-256 `8596117baf96f42fc346b2a4de64897fb184d1ac98b4e4b3fad4b5901f59f63c`. It documents the existing scene and is not post-change experiment evidence.

## Experiment inputs and candidates

- The same 512 × 512 transparent OX-LUN.3 Moon master feeds all three candidates.
- The same 600 deterministic `LunarAstronomicalState` samples feed all candidates. Samples use the offline model at Chicago coordinates `(41.8781, -87.6298)`, from `2026-12-10T00:00:00Z` across `29.530588853` days. No device clock, network, provider DTO, or timeline zoom affects the values.
- PNG candidates choose the nearest phase frame by calculated cycle fraction, then rotate the whole sprite to align its canonical limb to the calculated bright-limb position angle. The surface geography rotates with the sprite.
- CPU lighting calculates direct illumination from phase angle and bright-limb position angle on the neutral master. It preserves the master alpha and surface geography. A 4,097-value light table and cached sphere normals bound per-state CPU work.
- Review captures show the Moon at 282 dp on dark and light backgrounds. The timed, display-only scrub preview uses 232 dp; it keeps candidate rendering and orientation active while removing the interactive controls from the measured frame.
- Each candidate receives an unmeasured two-second lunation warm-up, followed by three measured ten-second scrubs. The display runs at 60 Hz. FrameMetrics includes `TOTAL_DURATION`; the reported p95 and long-frame share pool all frames from the three runs for that candidate.

The phase targets selected by the activity were:

| Target | Sample | Chicago local time | Cycle / illumination | Elevation / horizon | Bright-limb PA |
| --- | ---: | --- | --- | --- | ---: |
| New | 586 | Jan 7, 14:11 CST | 0.9997 / 0% | +15.3°, above | 1.6° |
| Waxing quarter | 147 | Dec 16, 23:38 CST | 0.2499 / 49% | +0.8°, above | 246.6° |
| Full | 286 | Dec 23, 19:49 CST | 0.5006 / 100% | +38.5°, above | 16.0° |
| Waning quarter | 422 | Dec 30, 12:28 CST | 0.7493 / 51% | −14.6°, below | 113.4° |

These states cover daytime and nighttime selections, and elevations above and below the geometric horizon. The phase names are nearest-sample targets; each row records the actual calculated cycle value.

## Pixel device

- Pixel 3 XL, serial `8AKY0M32X`, Android 12 / API 31.
- Display: 1440 × 2960, 560 dpi, 60 Hz, portrait.
- App minimum API: 26. The CPU candidate uses ordinary bitmap operations; no API 33 RuntimeShader is used.

## Verification

- `python scripts/lunar_phase_experiment_assets.py` — generated the deterministic 64- and 128-frame archives.
- `python scripts/lunar_phase_experiment_assets.py --check-only` — passed; rebuilt archives matched the saved assets byte-for-byte.
- `./gradlew :app:testDebugUnitTest --tests 'com.oxygen.weather.timeline.data.debug.LunarPhaseExperimentMathTest'` — passed; 6 tests, 0 failures, 0 errors, 0 skipped. Tests cover nearest-frame rounding/wrap, sprite rotation direction, new/full and waxing/waning lighting, illuminated fraction conventions, phase target wrap distance, and lookup-table accuracy.
- `./gradlew :app:installDebug` — passed; installed the debug experiment on the connected Pixel.
- Installed interaction captured the four phase targets for all candidates on both backgrounds; the 24 screenshots are stored as `pixel-{png64,png128,cpu}-{new,waxing-quarter,full,waning-quarter}-{dark,light}.png` in this directory.
- No `AndroidRuntime` crash was recorded during the final installed capture and measurement pass.
- The focused screenshot and FrameMetrics review is experiment evidence, not production renderer or broad accessibility/system acceptance.

## Frame and memory results

Approved limits: pooled `FrameMetrics.TOTAL_DURATION` p95 ≤16.7 ms, frames over 33.3 ms <1%, and no more than 8 MiB of decoded/cached bitmaps. The exact device log is [final-benchmark-log.txt](final-benchmark-log.txt).

| Candidate | Individual run p95 (ms) | Pooled frames | Pooled p95 (ms) | Pooled >33.3 ms | Render p95 (ms) | Peak retained bitmaps | Result |
| --- | --- | ---: | ---: | ---: | ---: | ---: | --- |
| PNG 64 | 17.33, 16.46, 16.21 | 1,793 | 16.67 | 0.11% | 0.64 | 5 MiB | Pass pooled thresholds |
| PNG 128 | 16.24, 15.99, 16.26 | 1,794 | 16.17 | 0% | 0.71 | 5 MiB | Pass pooled thresholds |
| CPU light | 13.57, 13.51, 13.52 | 1,793 | 13.52 | 0.11% | 10.50 | 6 MiB | Pass pooled thresholds |

The render p95 is state-request-to-bitmap-ready time; it is reported for comparison and has no separate approved limit. PNG 64 has a run-level p95 of 17.33 ms even though its pooled p95 is within the approved 16.7 ms limit. The 16.67 ms pooled result is close to that limit and should be considered alongside the single-run variation.

## Visual review and open decision

The installed captures show one centered transparent lunar disc, curved illumination transitions, the calculated limb orientation, and light/dark compositing for all four phase targets. PNG candidates preserve the phase image but rotate surface landmarks as the calculated limb changes. CPU lighting leaves those landmarks fixed. Near-new and near-full states make orientation differences less visually prominent; quarter phases make them easier to compare. The UI board presents the same dark-background states side by side and a light-background edge check.

The owner approved the OX-LUN.4 behavior and UI board package on 2026-12-10, then accepted CPU light as the rendering technique for the visual contract. The selected candidate retains fixed surface geography, measured 13.52 ms pooled frame p95, 0.11% of frames above 33.3 ms, and 6 MiB peak retained decoded/cached bitmaps on the tested Pixel 3 XL. Its 10.50 ms state-to-bitmap-ready p95 remains relevant to integration.

This closes the OX-LUN.4 comparison decision. It does not itself wire the renderer into production; production integration belongs to OX-LUN.5. The selected CPU treatment, including its tested 5.5% minimum near-new illumination, is the implementation reference unless a later owner-approved board changes that appearance. OX-LUN.4 leaves scene position/path, provider facts, and layer order unchanged.

## Limits

- Performance was measured on one Pixel 3 XL / API 31 device. Other API 26+ devices were not measured.
- Only the four recorded phase targets and one fixed Chicago lunation were installed for visual comparison; this is not an independent astronomy validation. OX-LUN.1 owns astronomy-reference accuracy.
- The timed display-only preview is 232 dp; the captured comparison screen renders at 282 dp.
- Accessibility, RTL, TalkBack, broad system behavior, and production-scene acceptance are outside this experimental slice.
