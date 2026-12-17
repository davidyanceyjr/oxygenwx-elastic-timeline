# OX-LS.2 implementation and verification evidence

**Cycle:** `218-oxls2-isolated-plate-lighting` · **Slice:** OX-LS.2<br>
**Gate:** The behavior and UI artwork documentation packages were approved by the owner on 2026-12-17.<br>
**Baseline:** `4a64fcfcb9f28d48a97ab4ee93d93f07f952c161`<br>
**Implementation:** published as `55737e6187cc0d52a5cf800c1a6b6539f4a2ea79` (`feat(scene): grade Urban Park plates in isolation`) on `origin/main`.<br>
**Evidence package:** This README and its linked captures remain unpublished pending Gate 3 approval.

## Change summary

- Added [`ScenePlaneGrade.kt`](../../../scene-core/src/main/java/com/oxygen/weather/scenecore/ScenePlaneGrade.kt), which draws a plane into a clipped Compose layer, applies a `Brush` with `BlendMode.SrcAtop`, and restores the layer.
- Changed [`AtmosphericScene.kt`](../../../app/src/main/java/com/oxygen/weather/timeline/ui/AtmosphericScene.kt) so each Urban Park plane uses the same shared `ScenePlaneTransform` and its existing selected-time depth grade. The sky/horizon gradient, low warm city glow, night falloff, celestial, weather and precipitation draw paths remain separate.
- Added [`ScenePlateLightingTest.kt`](../../../app/src/androidTest/java/com/oxygen/weather/timeline/scenecore/ScenePlateLightingTest.kt) for transparent, partial-alpha, opaque, and identity cases.
- Selected OX-LS.2 as the sole `NEXT` slice before activation; the roadmap and cycle pointer now record it as active.

## Verification record

| Command or observation | Result |
| --- | --- |
| `PYTHONDONTWRITEBYTECODE=1 python scripts/dev.py workflow` | Pass. |
| `PYTHONDONTWRITEBYTECODE=1 python scripts/dev.py contract` | Pass. |
| `PYTHONDONTWRITEBYTECODE=1 python scripts/dev.py build` | Pass; Gradle reported 57 actionable tasks, 11 executed. |
| `./gradlew :app:connectedDebugAndroidTest -Pandroid.testInstrumentationRunnerArguments.class=com.oxygen.weather.timeline.scenecore.ScenePlateLightingTest` | Pass on Pixel 3 XL (`8AKY0M32X`): 2 tests, 0 failures, 0 errors, 0 skipped. Both cases in `app/build/outputs/androidTest-results/connected/debug/TEST-Pixel 3 XL - 12.xml` passed. |
| `PYTHONDONTWRITEBYTECODE=1 python scripts/dev.py run --serial 8AKY0M32X` from the baseline worktree | Pass; baseline debug build completed and installed. The worktree was checked out at `4a64fcf`. |
| `PYTHONDONTWRITEBYTECODE=1 python scripts/dev.py run --serial 8AKY0M32X` from the main worktree | Pass; OX-LS.2 debug build completed and installed. Final run reused the configuration cache and reported all 57 tasks up to date. |
| `PYTHONDONTWRITEBYTECODE=1 python scripts/dev.py screenshot --serial 8AKY0M32X ...` | Pass; original screenshots and JSON metadata were captured from the connected device at 1440 × 2960. Separate UI hierarchy dumps confirm location, selected date/time and weather for each review state. |
| Manual timeline scrub from the Phoenix Sunday midday selection toward twilight | Pass; the selected time moved from 12:25 PM MST to 5:19 PM MST. State descriptions are preserved in `phoenix-noon-window.xml` and `phoenix-twilight-window.xml`; the twilight capture metadata records the manual drag. |
| `git diff --check` | Pass for the implementation and tracked changes. |

Automated verification was limited to the authorized focused instrumentation class. No broader test suite or performance benchmark was run. The implementation commit is published; this evidence package remains uncommitted and unpublished pending Gate 3 approval.

## Installed before/after comparison

The baseline APK was built and installed from detached worktree commit `4a64fcf`; the OX-LS.2 APK was built and installed from the main working tree at the same HEAD with the approved changes. Both used the same Pixel 3 XL (`8AKY0M32X`), Android 12 build, screen size 1440 × 2960, and Phoenix live forecast for Sunday, Dec 20, 2026. The device build fingerprint was `google/crosshatch/crosshatch:12/SP1A.210812.016.C1/8029091:user/release-keys`.

| State | Baseline original | OX-LS.2 original | Selected-time hierarchy / condition |
| --- | --- | --- | --- |
| Midday | [PNG](live-clear-midday-before.png) · [metadata](live-clear-midday-before.json) | [PNG](live-clear-midday-after.png) · [metadata](live-clear-midday-after.json) | Before: 12:32:07 PM MST, Sunny. After: 12:25:50 PM MST, Sunny. Dumps: `live-clear-midday-before-window.xml`, `phoenix-noon-window.xml`. |
| Near-sunset twilight | [PNG](live-clear-twilight-before-matched.png) · [metadata](live-clear-twilight-before-matched.json) | [PNG](live-clear-twilight-after-matched.png) · [metadata](live-clear-twilight-after-matched.json) | Before: 5:38:21 PM MST, Clear night with Sun at horizon. After: 5:44:22 PM MST, same. Dumps: `live-clear-twilight-before-matched-window.xml`, `live-clear-twilight-after-matched-window.xml`. |
| Night | [PNG](live-clear-night-before.png) · [metadata](live-clear-night-before.json) | [PNG](live-clear-night-after.png) · [metadata](live-clear-night-after.json) | Before: 8:43:19 PM MST, Clear night. After: 8:57:56 PM MST, Clear night. Dumps: `live-clear-night-before-window.xml`, `phoenix-night-window.xml`. |

The selected times differ by 6m 17s at midday, 6m 01s at twilight, and 14m 37s at night. The twilight pair was captured on the same side of the sunset transition, with the Sun visible at the horizon in both. Other twilight navigation captures at 5:13 PM and 5:19 PM are also retained; the manual-scrub proof uses the 5:19 PM OX-LS.2 capture. All paired screenshots remain unmodified; the board only scales them for display.

The [UI artwork board](../../concepts/OX-LS.2-isolated-plate-lighting/ui-artwork-board.png) displays the three selected pairs. Visual review found the Park plates registered, the painted mural readouts legible, and no obvious rectangular tint seams or halos. This is a qualitative review; no calibrated color measurement was made.

## Asset alpha and temporary-layer estimate

The `ScenePlaneStack` used by the installed Park scene loads these three 8-bit RGBA PNGs from `drawable-nodpi`; each is 887 × 1774 pixels (1,573,538 total pixels). Alpha counts were measured from the source files with ImageMagick's alpha-channel histogram.

| Registered plane resource | Alpha = 0 | Partial alpha | Alpha = 255 |
| --- | ---: | ---: | ---: |
| `urban_park_background.png` | 0 | 0 | 1,573,538 |
| `urban_park_middleground.png` | 800,086 | 691,665 | 81,787 |
| `urban_park_foreground_matte.png` | 823,090 | 749,972 | 476 |

The background plate is fully opaque; the middleground and foreground matte contain cutout and antialiased alpha. This is the measured convention used in the behavior board.

The scene node in the device hierarchy reports bounds `[0,171][1440,2386]`; these correspond to 1440 × 2215 pixels and are used as the viewport estimate. `ScenePlaneStack.centerCropTransform` produces a shared destination of 1440 × 2880 at offset `(0, -332)` for the registered asset dimensions. The clipped destination is therefore the full reported scene bounds. At four bytes per pixel, one clipped RGBA layer is 12,758,400 bytes (12.17 MiB). Each plane restores its layer before the next plane is drawn, so this estimate is per sequential layer, not three layers held together. Actual backend alignment, buffering and compositor overhead were not measured; 12.17 MiB is the pixel-storage estimate only.

## Focused instrumentation result

`ScenePlateLightingTest` ran on serial `8AKY0M32X` / Pixel 3 XL, Android 12. The recorded runner XML reports two passing tests:

- `gradeRespectsSourceAlphaAndDoesNotTintTransparentPixels`
- `transparentGradePreservesTheOriginalPlanePixels`

The first covers transparent, half-alpha and opaque source pixels under a nonidentity brush. The second compares a transparent grade with the original plane draw.

## Evidence limits and review artifacts

- Screenshot metadata records capture time, device and OS fingerprint. The screenshot tool's `state_verification` field is explicitly generic; the matching UI hierarchy XML dumps supply independent selected-state verification.
- The app's live data and current-device time continue to vary. The comparison table records the actual displayed selected times and conditions rather than implying minute-identical captures.
- Backend allocation and performance were not benchmarked.
- The earlier `route-check`, `*-check`, `baseline-start`, and navigation XML files are setup diagnostics, not acceptance screenshots.
- Editable behavior and UI board sources plus rendered boards are in [the OX-LS.2 concept directory](../../concepts/OX-LS.2-isolated-plate-lighting/).
- Gate 2 documentation package approval is recorded in the archived cycle plan. Gate 3 publication of this evidence package remains pending.
