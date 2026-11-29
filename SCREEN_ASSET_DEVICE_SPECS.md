# Screen Asset Device Specs

Measured 2026-11-29 with the Oxygen app foregrounded on the single Android device connected over ADB.

## Connected device

| Property | Measured value |
| --- | --- |
| Device | Google Pixel 3 XL (`crosshatch`) |
| Android | 12 (API 31) |
| Physical display | 1440 × 2960 px, portrait |
| Display density | 560 dpi (3.5 px per dp) |
| Full display size | About 411 × 846 dp |
| Android app bounds | x=0–1440, y=171–2904 px; 1440 × 2733 px |
| App bounds in dp | About 411 × 780 dp |
| Scene viewport aspect | 1440:2733, or 0.5269 (about 1:1.898) |

The app bounds come from `dumpsys window` while `MainActivity` was resumed. Use the actual scene canvas bounds if its layout changes or does not fill the app bounds. The physical panel ratio includes the display cutout and system areas, so it is not the right ratio for a scene asset that fills only the app content area.

## Urban Park asset sizing reference

The clean-slate reference is 1024 × 1536 px. The three installed Urban Park planes are each 1024 × 1535 px. Their aspect ratio is wider than this phone's measured scene viewport, so filling the viewport by height with a center crop trims about 21% of the source width in total (roughly 10.5% from each side).

For a full-width master at the measured viewport ratio, 1024 px of width corresponds to about 1943 px of height. That is approximately 408 px more height than the current planes. This is a sizing reference for extending the canvas; it is not a claim that every Android device uses this viewport.

If all three planes continue to share one transform, keep their canvas dimensions and registration aligned: extend the background with sky, and give the middle and foreground planes matching transparent top padding. If the background is to be scaled or positioned independently, the renderer must support its separate transform; the current scene-plane stack uses a shared transform.

## Measurement sources

- `adb shell wm size` → `Physical size: 1440x2960`
- `adb shell wm density` → `Physical density: 560`
- `adb shell getprop ro.product.model` → `Pixel 3 XL`
- `adb shell getprop ro.build.version.release` / `ro.build.version.sdk` → `12` / `31`
- `adb shell dumpsys window` → app bounds and display configuration

Only one device was connected during measurement; these values describe that device and app state, not a general Android device profile.
