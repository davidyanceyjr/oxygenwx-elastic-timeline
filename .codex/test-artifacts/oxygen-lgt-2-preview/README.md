# OX-LGT.2 experimental preview evidence

## Scope

This is an isolated debug-only Compose/Canvas preview for the proposed Urban
Park lighting experiment. It draws the existing Urban Park plates, applies a
curved-path receiver mask and a separate local-lamp receiver, and renders each
source independently with its own caster exclusion. It does not change the
production scene route or create AGSL code.

## Reference device and capture

- Connected device: Pixel 3 XL (`8AKY0M32X`)
- Android API: 31
- Display: 1440 × 2960 px, 560 dpi
- `pixel-baseline-reference.png`: installed Urban Park screen before preview
- `sun-low-lamp-on.png` / `sun-low-lamp-off.png`: same low Sun direction with
  the local source toggled; Sun illumination and its caster shadow remain
  visible when the lamp is off
- `sun-high-lamp-on.png` / `sun-high-lamp-off.png`: high Sun direction with
  the local source toggled
- `iteration-before-mask-fix.png` and `iteration-controls-smoke-check.png`:
  early implementation captures retained to document the mask refinement;
  they are superseded by the matched captures above

The preview controls are experimental art controls, not a forecast-time or
astronomical mapping. The slider angle is a deterministic scene direction.
The separate local toggle and clips demonstrate independent source visibility.
The actual Pixel is API 31, so API 33+ AGSL comparison is unverified here.

## Verification

- `./gradlew :app:testDebugUnitTest --tests 'com.oxygen.weather.timeline.presentation.scene.LightingPreviewProjectionTest'` — passed.
- `python scripts/dev.py build` — passed; installed the debug APK and opened
  `com.oxygen.weather.timeline.data.debug.DebugLightingPreviewActivity` on the
  Pixel.
- `python scripts/dev.py test` — 347 tests completed, 2 skipped, 3 failed.
  The failures are outside this preview:
  - `DebugOx05AstronomySidecarTest`, assertion at line 96 in
    `DebugOx05AstronomySidecarTest.kt`.
  - `OpenMeteoCatalogSourceTest`, expected 1056 but received 672 at line 36.
  - `ScenePackResourceValidatorTest`, requires unset environment variable
    `OX91_PACK_BASELINE_ARTIFACT`.
- `python scripts/dev.py contract` — blocked by the pre-existing debug
  manifest entry `.data.debug.DebugLunarPhaseExperimentActivity`, which is not
  on the contract script's debug activity allowlist. The lighting preview
  entry itself was added to that allowlist.
- `git diff --check` — passed at evidence capture.

The debug preview was installed and interacted with on the physical device.
No API 26 hardware was available, and these captures do not claim performance
or API 26 device acceptance. No benchmark was run. Full-scene production
lighting, forecast-driven source resolution, cloud attenuation, moonlight,
and AGSL remain outside this experiment.

## Boards

- Behavior: `.codex/concepts/OX-LGT.2-preview/behavior.dot`, `behavior.svg`,
  `behavior.png`.
- UI states: `.codex/concepts/OX-LGT.2-preview/ui-artwork.svg`,
  `ui-artwork.png`.
- The board package was generated after implementation as requested and
  displayed on the shared X display. Product-owner board approval remains
  pending review.

SHA-256 fingerprints for the generated package:

| File | SHA-256 |
| --- | --- |
| `behavior.dot` | `af3eb8b996034285c49cd9b9d0a48a3fe3cc56854a83239db9d8644f299ec204` |
| `behavior.svg` | `45bd088f93907cace8e3cf5fb782606600dade2c596fc10c7fe383c273188015` |
| `behavior.png` | `d0ebb16cf4b2d45a12b4e8e4d79be1302a5455b8e9292a5b11ecf3596eaa57f3` |
| `ui-artwork.svg` | `2090d7ad19c15457ecf8023804bbbb82b6972a5416afb279dc3a338a85bf358d` |
| `ui-artwork.png` | `17b8ed32d15e09dbeee321ab7b4d735c5892a1d53cdd65c8d464034f28e0880c` |
