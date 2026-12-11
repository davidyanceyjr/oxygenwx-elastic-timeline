# OX-LUN.4 behavior contract

## Objective

Compare bounded phase-rendering candidates using the same deterministic, offline lunar states and the same approved OX-LUN.3 master. This is a debug experiment. It does not wire any candidate into production drawing.

## Shared state and sample selection

- Fixed observer: Chicago, latitude 41.8781°, longitude −87.6298°.
- Fixed start: `2026-12-10T00:00:00Z`; 600 samples across `29.530588853` days.
- Every candidate receives the same `LunarAstronomicalState` at a given sample. Position/phase values come from `AstronomyEngineLunarModel`; provider lunar facts are not used as renderer inputs.
- Phase target controls select the nearest calculated cycle fraction to 0, 0.25, 0.50, and 0.75. The displayed instant remains the sampled instant.

## Candidate contracts

| Candidate | Rendering rule | Surface geography |
| --- | --- | --- |
| PNG 64 | Offline deterministic ZIP with 64 transparent 512 × 512 phase frames. Select nearest cycle frame; rotate whole sprite to calculated bright-limb PA. | Rotates with sprite; this is the documented compromise. |
| PNG 128 | Same format and orientation rule with 128 phase frames. | Rotates with sprite; this is the documented compromise. |
| CPU light | API 26-compatible CPU bitmap shading from neutral master, phase angle, and calculated PA. Preserve source alpha; use a curved sphere terminator and bounded LRU cache. | Remains fixed while lighting changes. |

The PNG archive generator is `scripts/lunar_phase_experiment_assets.py`; outputs are `app/src/debug/assets/lunar-phase-sequence-{64,128}.zip`. Geometry and candidate selection live in `LunarPhaseExperimentMath.kt` and `LunarPhaseExperimentRenderer.kt`. The experiment UI and FrameMetrics runner live in `DebugLunarPhaseExperimentActivity.kt`.

## Installed review states

All candidates were captured at new, waxing quarter, full, and waning quarter on both dark and light backgrounds. The dark-background screenshots are displayed in the companion UI board; matching light-background screenshots and the full 24-capture set remain under `.codex/test-artifacts/OX-LUN.4-phase-rendering/`.

The review states span local daytime/nighttime and lunar elevations above/below the geometric horizon. The four sampled instants and actual calculated phase, illumination, elevation, and PA are recorded in the evidence README.

## Performance and memory gate

Each candidate receives an unmeasured two-second lunation warm-up, then three ten-second timed scrubs. The timed preview is display-only at 232 dp. For each candidate, all measured frames from the three scrubs are pooled before computing p95 and long-frame share.

- FrameMetrics `TOTAL_DURATION` p95 ≤ 16.7 ms.
- Frames over 33.3 ms < 1%.
- Peak retained decoded/cached bitmaps ≤ 8 MiB.

All three candidates pass those pooled thresholds on Pixel 3 XL / API 31. PNG 64 has a 17.33 ms p95 in one individual run; its pooled p95 is 16.67 ms. The run-level variation is retained in the evidence rather than hidden by the pooled metric.

## Acceptance boundary and open decision

The screenshots and measurements establish a comparison; they do not select a production renderer. The owner must decide whether PNG 64, PNG 128, or CPU lighting satisfies the visual contract, or record that no candidate is accepted. If a PNG candidate is selected, carry the whole-sprite geography rotation compromise and measured resolution/cache settings into the next production decision. Production rendering, lunar path, provider facts, and layer order remain unchanged in this experiment.
