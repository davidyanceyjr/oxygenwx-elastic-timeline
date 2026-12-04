# OX-127 — Urban Park wind banner refresh

Date: 2026-12-04
Cycle: `197-urban-park-wind-banner-refresh`
Roadmap slice: `OX-127` (follow-up to completed `OX-124`)

## Result

The Urban Park flag now shows `Wind` in UnifrakturCook Bold, followed by a single left-aligned direction abbreviation, a space, and the formatted speed with its selected unit (for example `NE 7 mph`). The final approved treatment has no wind icon. Feels-like temperature is removed from the banner and its accessibility description; fixture data and values are retained unchanged.

The selected-time wind source and speed unit formatting remain the existing typed projection. Other banner facts and other-world layouts are outside the implementation diff.

## Code changes

- `UrbanParkWindBannerReading.kt` now prepares a combined direction/speed line and describes only wind, spoken direction, and speed. Each unsupported field remains independently unavailable.
- `CatalogTimeLabScreen.kt` no longer passes apparent temperature into the Urban Park banner reading. The forecast fixture itself was not edited.
- `AtmosphericScene.kt` draws a separate UnifrakturCook heading and one left-aligned direction/speed line in the existing flag geometry. The owner reviewed a temporary black wind-icon variant and selected the icon-free appearance; that intermediate capture is retained as review history.
- `UrbanParkWindBannerReadingTest.kt` covers the formatted combined line, independently unavailable values, and accessible output without feels-like temperature.
- `app/src/main/res/font/unifrakturcook_bold.ttf` and `app/src/main/assets/unifrakturcook_license.txt` bundle UnifrakturCook Bold with its SIL Open Font License 1.1 notice. The family and license are published in the [Google Fonts repository](https://github.com/google/fonts/tree/main/ofl/unifrakturcook).

## Device evidence

Connected device: Pixel 3 XL, serial `8AKY0M32X`, screen capture 1440 × 2960.

- `before.png` records the earlier banner with the wind glyph, direction/feels-like line, and separate speed line.
- `after.png` records the approved icon-free design: `Wind` and `E 1 mph`.
- `hourly-before-scrub-final.png` records `S 6 mph` at 7:00 AM.
- `hourly-after-scrub-final.png` records `N 7 mph` after scrubbing to 5:42 AM.
- `after-icon.png`, `hourly-icon.png`, and `hourly-scrub-icon.png` preserve the rejected black-icon iteration; the final state is shown in the icon-free captures above.

The editable behavior and UI boards explain the selected-time update, unavailable values, preserved fixture inputs, approved typography, and final visual hierarchy: [behavior board](../../.codex/concepts/OX-127-urban-park-wind-banner-refresh/behavior.svg) and [UI artwork board](../../.codex/concepts/OX-127-urban-park-wind-banner-refresh/ui-artwork.svg). The product owner approved both packages on 2026-12-04; exact package fingerprints are recorded on the OX-127 roadmap entry and in the cycle plan.

## Verification

- `./gradlew :app:testDebugUnitTest --tests com.oxygen.weather.timeline.ui.UrbanParkWindBannerReadingTest` — passed.
- `python scripts/dev.py run --serial 8AKY0M32X` — build succeeded, APK installed, and `MainActivity` launched on the connected Pixel 3 XL.
- Focused hourly interaction — passed: banner reading changed from `S 6 mph` at 7:00 AM to `N 7 mph` at 5:42 AM.
- `python scripts/dev.py workflow` — passed with cycle 197 at `PLANNED` / `BOARDS` before final plan review.
- `git diff --check` — passed after implementation changes.

Evidence directory: `.codex/test-artifacts/197-urban-park-wind-banner-refresh/`. The dedicated focused checks and installed captures establish only the OX-127 banner behavior and appearance. No RTL, TalkBack, broad system/environment matrix, or other-world installed acceptance is claimed.
