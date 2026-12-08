# Cycle 201 / OX-130 — POP readability adjustment

## Outcome

The selected location's optional `POP: <integer>` line is larger and centered within the Urban Park sign's upper foreground face. The glyphs remain within the sign face and receive the scene's perspective projection. Missing population still omits the line. “Welcome To,” city, and state remain in place.

## Installed evidence

Captures are from the connected Pixel 3 XL (`8AKY0M32X`, Android 12, 1440 × 2960):

- `captures/before-pixel.png` — Chicago selected before the readability adjustment.
- `captures/after-pixel.png` — Chicago selected after the final build was installed and relaunched; shows the larger centered `POP: 2664452` line.

The after capture followed `adb shell am force-stop com.oxygen.weather.timeline`, app relaunch, and forecast load. The package install timestamp was 2026-12-08 11:22:20 local time.

## Verification

- `./gradlew :app:testDebugUnitTest --tests 'com.oxygen.weather.timeline.presentation.scene.UrbanParkLocationSignTest' --console=plain` — passed, 6 tests, 0 failures, 0 errors, 0 skipped. The focused XML report is retained in `unit/`.
- `python scripts/dev.py run --serial 8AKY0M32X` — debug build, install, and launch passed.
- `python scripts/dev.py screenshot --serial 8AKY0M32X --output /tmp/ox-pop-widened-face.png` — final installed capture, copied to `captures/after-pixel.png`.
- `git diff --check` — passed.

The first installed styling iteration clipped the text because its region exceeded the panel face. The final geometry keeps the centered region inside an expanded face; the final capture shows the complete population string. One installed location was checked. No new installed missing-population state, RTL, TalkBack, or broad system matrix was exercised.

## Approved boards

The owner approved both complete board packages on 2026-12-08 before this closeout:

- Behavior: `.codex/concepts/EXP-2026-12-pop-readability/behavior.dot`, `behavior.svg`, `behavior.png`, and `behavior-contract.md`.
- UI artwork: `.codex/concepts/EXP-2026-12-pop-readability/ui-artwork.svg` and `ui-artwork.png`, with actual before/after Pixel captures embedded from the package PNGs.

Fingerprints are recorded in `docs/ROADMAP.md` under OX-130.
