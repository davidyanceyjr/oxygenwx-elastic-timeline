# Experimental sun clip fix

## Scope

Remove only the rectangular horizon clip around `UrbanParkLayer.SUN` in
`AtmosphericScene.kt`. The solar path still uses
`SolarPathProjection.SCENE_HORIZON_Y` (`0.42f`) as its coordinate anchor. The
Moon clip, projection, artwork, layer ordering, and other scene behavior are
unchanged by this edit.

## Verification

- `./gradlew :app:testDebugUnitTest --tests 'com.oxygen.weather.timeline.presentation.scene.FirstCityThemeSolarPathTest'`
  — passed. Existing assertions cover sun cue positions below the 42% horizon
  anchor at sunrise/sunset and in the selected-time composition.
- `./gradlew clean :app:assembleRelease` — passed; clean non-debug release APK
  built. Gradle emitted existing Kotlin warnings and the known native library
  strip notice.
- Signed the generated unsigned release APK with the local Android development
  key, installed it on Pixel 3 XL (`8AKY0M32X`), and launched
  `com.oxygen.weather.timeline/.MainActivity` — installation and launch passed.
- Device capture `device-after.png` shows the sun visible below the former
  horizon cutoff. Device was 1440×2960 at 560 dpi with font scale 1.0.

## Captures and limits

The raw captures are retained locally under
`.codex/test-artifacts/experimental-sun-unclip/`:

- `device-before.png` — connected device before rebuild; the selected scene was
  cloudy at 10:51 AM and did not show the sun, so it is a device reference, not
  a paired pixel comparison.
- `device-after.png` — installed release scene at 6:28 PM; the sun is visible
  below the 42% line. The selected instant differs from the before capture.

The focused unit test verifies solar projection, not Compose clipping. The
installed frame provides the direct rendering check. No other scene states,
gestures, accessibility modes, RTL, or motion settings were checked.

## Boards

- Behavior: `sun-unclip-behavior.dot` with SVG and PNG renders.
- UI artwork: `sun-unclip-artwork.svg` (schematic comparison of the previous
  clip boundary and the resulting full-height sun pass with later natural
  occlusion).
