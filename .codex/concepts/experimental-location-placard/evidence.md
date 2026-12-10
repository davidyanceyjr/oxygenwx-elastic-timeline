# Experimental location placard move

## Change under review

The location group is projected onto the white kiosk placard on the middleground plane. It reads `Welcome`, the selected location label, and the available population and precipitation values in four ordered bands. All lines use the same dark cityscape sample, `#4A5F7A`. The placard is also the existing location-choice touch target.

## Evidence

- Pre-implementation Pixel 3 XL reference: `.codex/test-artifacts/experimental-placard-reference.png`.
- Installed implementation capture: `.codex/test-artifacts/experimental-placard-after.png`.
- Placard tap capture: `.codex/test-artifacts/experimental-placard-tap.png`; tapping the placard opened Locations with Florence selected.
- Supporting crops for the artwork board: `before-crop.png` and `after-crop.png`.
- Pigment source: `app/src/main/res/drawable-nodpi/urban_park_background.png`, dark tower-shadow color sampled as `#4A5F7A` from the cityscape region.

## Verification

- `./gradlew :app:testDebugUnitTest --tests com.oxygen.weather.timeline.presentation.scene.UrbanParkLocationSignTest` — passed.
- `python scripts/dev.py run --serial 8AKY0M32X` — debug build and install succeeded.
- Installed visual inspection — all four fixture lines fit inside the placard; all use the shared darker pigment.
- Installed interaction check — tapping the placard opens the existing Locations screen.

The before and after captures contain different precipitation values (`0%` and `1%`) because the forecast refreshed between captures. That value change is outside this UI change and is called out on the artwork board.

## Board package

- Behavior: `behavior-board.dot`, `behavior-board.svg`, `behavior-board.png`.
- UI artwork: `ui-artwork-board.svg`, `ui-artwork-board.png`.
- Owner approval: approved in conversation on 2026-12-10; approval covers the behavior and UI artwork boards listed above.
