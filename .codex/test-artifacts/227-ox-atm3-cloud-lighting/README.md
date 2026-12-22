# OX-ATM.3 implementation and installed evidence

This directory retains the initial installed proof and the owner-approved final master integration proof for OX-ATM.3. The owner approved the initial day, twilight, and night evidence before the master integration began.

## Initial Compose proof

Park's three existing cloud layers now receive `SelectedTimeLightingFrame` plus the shared `EnvironmentalLightingState.ambientIntensity`. They no longer use `clouds.daylight` as their lighting input. The current Compose forms retain a fixed neutral material, then receive the selected sky/horizon gradient within their existing cloud coverage path. `BlendMode.SrcAtop` keeps that tint constrained by the cloud shape; the existing 40% sky-region clip still encloses the cloud effect. If the selected lighting frame or ambient intensity is missing, no overlay is drawn. The cloud draw route adds no clock classifier or lighting contract.

Source: [`AtmosphericScene.kt`](../../../app/src/main/java/com/oxygen/weather/timeline/ui/AtmosphericScene.kt#L558) (shared lighting input) and [the cloud draw implementation](../../../app/src/main/java/com/oxygen/weather/timeline/ui/AtmosphericScene.kt#L874).

The initial proof was captured before the final master integration. Its screenshots are [`initial-day.png`](initial-day.png), [`initial-twilight.png`](initial-twilight.png), and [`initial-night.png`](initial-night.png). The matching pre-change captures are `baseline-day.png`, `baseline-twilight.png`, and `baseline-night.png`.

## Final master integration

The final renderer uses the four approved OX-ATM.2 masters, mapped to the original 13 instances in variation order 0–3 with counts 2, 4, 5, and 2. The approved nominal registration `[32,32]–[992,288]` is aligned to each prior normalized `(x,y,w,h)` placement using the OX-ATM.2 full-raster mapping. Layer order, top-40% clip, 3-track wrap rendering, selected-instant travel offsets, and role calls remain in place.

Each master has a separate registered 1024 × 320 PNG in 8-bit grayscale: `urban_park_cloud_response_v0.png` through `urban_park_cloud_response_v3.png`. Each mask is uniformly 255 across its full raster, so every covered cloud pixel receives full authored response weight. This deliberately keeps the master alpha as the only cloud coverage/silhouette channel; the response masks do not repeat or soften cloud edges and claim no physical cloud property. In the renderer, the mask's grayscale channel is converted to the tint layer's alpha, the selected sky/horizon gradient is weighted by shared ambient intensity, then the result is composited against the master alpha. Missing selected-time lighting skips the tint layer and leaves the neutral master unchanged.

The master and its mask are loaded once per resource ID in `CatalogUrbanParkScene`, outside the draw pass. At RGBA_8888, the four masters use 5 MiB and the four masks 5 MiB, for the planned 10 MiB aggregate decoded budget. Bitmap/resource decoding does not occur in the draw function.

## Gate 2 boards

- [Behavior board](behavior-board.md) · editable [SVG](behavior-board.svg) · rendered [PNG](behavior-board.png).
- [UI/artwork board](ui-artwork-board.md) · editable [SVG](ui-artwork-board.svg) · rendered [PNG](ui-artwork-board.png).
- `rsvg-convert --format=png --output=.codex/test-artifacts/227-ox-atm3-cloud-lighting/behavior-board.png .codex/test-artifacts/227-ox-atm3-cloud-lighting/behavior-board.svg` — **PASS**.
- `rsvg-convert --format=png --output=.codex/test-artifacts/227-ox-atm3-cloud-lighting/ui-artwork-board.png .codex/test-artifacts/227-ox-atm3-cloud-lighting/ui-artwork-board.svg` — **PASS**.

## Installed captures

All images were captured from the installed app on Pixel 3 XL (`8AKY0M32X`), Android 12, 1440 × 2960. The OX-05 authored synthetic astronomy fixture was used to exercise selected-time lighting. Each `*-ui.xml` file records the screen's selected time and fact sample alongside the screenshot.

| State | Candidate selection / fact sample | Baseline selection / fact sample | Candidate | Baseline |
|---|---|---|---|---|
| Day | Oct 28, 9:38 AM / 10:00 AM CDT | Oct 28, 9:45 AM / 10:00 AM CDT | [initial-day.png](initial-day.png) · [UI](initial-day-ui.xml) | [baseline-day.png](baseline-day.png) · [UI](baseline-day-ui.xml) |
| Twilight | Oct 28, 4:50 PM / 5:00 PM CDT | Oct 28, 5:22 PM / 5:00 PM CDT | [initial-twilight.png](initial-twilight.png) · [UI](initial-twilight-ui.xml) | [baseline-twilight.png](baseline-twilight.png) · [UI](baseline-twilight-ui.xml) |
| Night | Oct 28, 7:26 PM / 7:00 PM CDT | Oct 28, 7:11 PM / 7:00 PM CDT | [initial-night.png](initial-night.png) · [UI](initial-night-ui.xml) | [baseline-night.png](baseline-night.png) · [UI](baseline-night-ui.xml) |

The initial candidate screenshots show the Compose cloud treatment with daytime neutral appearance, warm twilight response, and darkened night response. Their adjacent accessibility hierarchies record selected time and hourly sample. The initial baseline and candidate use corresponding hourly samples, but the selected minutes differ; the baseline hierarchy labels Phoenix, AZ while the initial candidate says “Selected location.” These initial pairs are therefore approximate references. Their original metadata flags the screen state as not independently verified.

The final captures show the approved masters and mask-weighted response on the same Pixel 3 XL. Each final capture and its baseline uses the same hourly fact sample and Phoenix label. Selected minutes are close, but not identical: day 9:57 AM vs 9:45 AM; twilight 5:17 PM vs 5:22 PM; night 7:13 PM vs 7:11 PM. The saved final UI hierarchies independently record the selected minute and fact sample. Clouds remain inside the sky band; the final night capture shows the moon below the cloud band, and the location/time UI remains readable.

| State | Final selection / fact sample | Baseline selection / fact sample | Final candidate | Baseline |
|---|---|---|---|---|
| Day | Oct 28, 9:57 AM / 10:00 AM CDT | Oct 28, 9:45 AM / 10:00 AM CDT | [final-day.png](final-day.png) · [UI](final-day-ui.xml) | [baseline-day.png](baseline-day.png) · [UI](baseline-day-ui.xml) |
| Twilight | Oct 28, 5:17 PM / 5:00 PM CDT | Oct 28, 5:22 PM / 5:00 PM CDT | [final-twilight.png](final-twilight.png) · [UI](final-twilight-ui.xml) | [baseline-twilight.png](baseline-twilight.png) · [UI](baseline-twilight-ui.xml) |
| Night | Oct 28, 7:13 PM / 7:00 PM CDT | Oct 28, 7:11 PM / 7:00 PM CDT | [final-night.png](final-night.png) · [UI](final-night-ui.xml) | [baseline-night.png](baseline-night.png) · [UI](baseline-night-ui.xml) |

## Commands and results

- `./gradlew :app:assembleDebug` — **PASS**; debug APK assembled (`BUILD SUCCESSFUL`).
- `adb -s 8AKY0M32X install -r app/build/outputs/apk/debug/app-debug.apk` — **PASS**; final candidate APK installed successfully.
- `python3 -B .codex/test-artifacts/226-ox-atm2-neutral-cloud-art/inspect_cloud_masters.py` — **PASS**; all four approved masters retain 1024 × 320 RGBA coverage, registration bounds, and the existing 5 MiB decoded budget.
- `identify -format '%f: %wx%h, %z-bit %[channels], grayscale min=%[fx:minima], max=%[fx:maxima], encoded=%b\n' app/src/main/res/drawable-nodpi/urban_park_cloud_response_v*.png` — **PASS**; all four masks are 1024 × 320, 8-bit grayscale, uniformly 255, 802 bytes each.
- `python3 -B .codex/test-artifacts/227-ox-atm3-cloud-lighting/capture_state.py final-day 'OX-05 authored synthetic astronomy fixture, selected morning daylight state'` — **PASS**; screenshot and UI hierarchy saved at 9:57 AM CDT / 10:00 AM fact sample.
- `python3 -B .codex/test-artifacts/227-ox-atm3-cloud-lighting/capture_state.py final-twilight 'OX-05 authored synthetic astronomy fixture, twilight, selected 5:17 PM CDT'` — **PASS**; screenshot and UI hierarchy saved.
- `python3 -B .codex/test-artifacts/227-ox-atm3-cloud-lighting/capture_state.py final-night 'OX-05 authored synthetic astronomy fixture, selected night state'` — **PASS**; screenshot and UI hierarchy saved.
- `git diff --check` — **PASS**.
- Automated tests — **NOT RUN**; the plan requires separate explicit owner authorization.

## Scope boundary and open review

The final implementation changes only Park cloud artwork and ambient response in the existing Compose renderer. No timeline control, time selection behavior, or authority changed. There is no second cloud draw path. The scene geometry and travel helper remain source-preserved; the final baseline captures use the same hourly samples, with small selected-minute differences noted above. Automated tests and additional broad device/accessibility matrices were not run. This complete implementation and documentation package is ready for Gate 2 owner review; publication remains a separate Gate 3 decision.
