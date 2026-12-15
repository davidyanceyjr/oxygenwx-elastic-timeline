# Experimental moon clip fix

## Scope

Remove the rectangular horizon clip around `UrbanParkLayer.MOON` in
`AtmosphericScene.kt`. Keep `SolarPathProjection.SCENE_HORIZON_Y` at `0.42f` as
the celestial path anchor. Both cue passes render before the cloud,
middleground, and foreground passes. The transparent middleground contains the
wall and city silhouette, which occlude cues as they cross those structures.
No artwork, path projection, or layer order changed for this task.

## Verification

- `./gradlew :app:testDebugUnitTest --tests 'com.oxygen.weather.timeline.presentation.scene.LunarPathProjectionTest'`
  — passed. This focused test covers lunar path projection relative to the
  horizon anchor.
- Earlier in this task, `./gradlew clean :app:assembleRelease` passed; the
  non-debug release APK was signed with the local Android development key,
  installed on Pixel 3 XL (`8AKY0M32X`), and launched.
- Installed capture `device-after-1048.png` shows the lunar cue rendered past
  the former straight cutoff. The selected scene is Monday, December 14 at
  10:48 AM CST (three minutes after the 10:45 AM reference).
- `git diff --check` passed before artifact creation.

## Captures and limits

Raw captures are retained under
`.codex/test-artifacts/experimental-moon-unclip/`:

- `device-before.png` — existing connected-device reference at Monday,
  December 14, 10:45 AM. The moon has a flat lower edge at the old clip.
- `device-after-1048.png` — installed release at 10:48 AM, showing the full
  moon cue. This is a nearby-state comparison, not a same-instant pixel test.
- `device-1136.png` — installed release at 11:36 AM; retained as an additional
  view of the cue and scene layers.

The test verifies projection, not Compose clipping or pixel occlusion. Device
captures provide the rendering evidence. This task did not assess other
celestial states, accessibility modes, RTL, or motion settings.

## Boards

- Behavior: `moon-unclip-behavior.dot` with SVG and PNG renders.
- UI artwork: `moon-unclip-artwork.svg` and PNG render; the panels use the
  connected-device reference and installed capture.
