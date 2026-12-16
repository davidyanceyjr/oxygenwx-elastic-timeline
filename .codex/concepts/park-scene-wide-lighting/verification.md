# Verification record

## Build and installed product

- `./gradlew :app:assembleDebug` — PASS. Final run after the darkness cap adjustment: `BUILD SUCCESSFUL in 6s`.
- `adb install -r app/build/outputs/apk/debug/app-debug.apk` — PASS on Pixel 3 XL, serial `8AKY0M32X`.
- `adb shell am force-stop com.oxygen.weather.timeline` followed by `adb shell monkey -p com.oxygen.weather.timeline 1` — PASS; the installed app reopened.
- Timeline scrubbing and installed scene capture — PASS. On the final build, the selected-time accessibility description reported `7:12:29 PM CST`, `40°`, and `Clear night`; the installed scene capture shows that Dec 16 state with the visible Moon and a translucent darkness veil. A final-build Dec 16 3:30 PM capture also confirms that daylight remains free of the night veil.
- `git diff --check` — PASS.
- Automated tests — NOT RUN; they were not authorized.

## Captures

Original captures live under `.codex/test-artifacts/scene-wide-night-lighting/`; this path is ignored by Git. `ui-artwork.svg` embeds the reviewed images into the documentation package.

- `before-dec16-9-13pm.png`: connected Pixel 3 XL, pre-change scene at the owner's referenced Dec 16, 9:13 PM state.
- `after-day-dec16.png`: final installed build, Dec 16, 3:30 PM.
- `after-dec16-1912.png`: final installed build, Dec 16, 7:12 PM, clear night with a visible partial Moon.
- `after-clear-night-dec16.png`: earlier installed capture at 11:59 PM, retained as historical evidence and not used on the current-state board.
- `after-clear-bright-moon-dec21.png`: earlier installed build, Dec 21, 8:27 PM. It is not evidence for the final Moonlight response and is not embedded in the current-state board.

## Limits

A full/high-illumination Moon state was not captured on the final build; phase and height scaling were source-reviewed but not visually verified across phases. The Moon disk's apparent brightness was not changed. Cloud-cover modulation is out of scope. No automated tests were run.
