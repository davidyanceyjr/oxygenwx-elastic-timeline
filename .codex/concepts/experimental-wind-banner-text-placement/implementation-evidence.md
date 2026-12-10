# Experimental implementation evidence

## Result

The focused banner reading test passed. The installed Pixel 3 XL capture shows
the enlarged `Wind` heading and `W 13 mph` line shifted left together on the
flag. The reading and accessibility semantics remain covered by the existing
focused unit test.

## Commands

- `./gradlew :app:testDebugUnitTest --tests com.oxygen.weather.timeline.ui.UrbanParkWindBannerReadingTest` — passed after the final left adjustment.
- `python scripts/dev.py run --serial 8AKY0M32X` — debug build succeeded; APK installed and app launched on Pixel 3 XL.
- `python scripts/dev.py screenshot --serial 8AKY0M32X --output .codex/test-artifacts/experimental-wind-banner-centering/after.png` — captured the installed screen.
- `git diff --check` — passed.

## Captures and limits

- Pre-change reference: `.codex/test-artifacts/197-urban-park-wind-banner-refresh/after.png`.
- Post-change installed capture: `.codex/test-artifacts/experimental-wind-banner-centering/after.png`.
- Device: Pixel 3 XL (`8AKY0M32X`), 1440 × 2960.
- No hourly scrub, RTL, TalkBack, or other-world installed acceptance is claimed
  for this typography-only change.
