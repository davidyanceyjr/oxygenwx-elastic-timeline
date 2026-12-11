# OX-LUN.7 — phase-aware daytime Moon opacity

## Reference and installed evidence

- `pre-implementation-pixel-reference.png` — connected Pixel 3 XL capture before the change, Dec 11, 2026, selected at 2:46 PM CST, Killen, AL. Clear/sunny Urban Park scene; the daytime Moon used the prior fixed 35% body opacity.
- `installed-daytime-phase-opacity.png` — installed build after the change, same device and location, selected at 2:58 PM CST on Dec 11. Clear/sunny Urban Park scene; the thin-phase Moon is faint at 5.47% body alpha. The selected-time accessibility description reported 2:58:34 PM CST; the mural clock is current device time.

## Implementation and verification

- Daytime alpha is `0.05 + 0.10 × illuminatedFraction`, clamped to the 5–15% range.
- The existing selected-time phase artwork determines the illuminated shape. Non-daytime opacity, glow behavior, glow cutoff, position, apparent size, and scene ordering remain unchanged.
- `./gradlew :app:testDebugUnitTest --rerun-tasks --tests 'com.oxygen.weather.timeline.presentation.scene.UrbanParkLunarOpacityTest'` — passed, 3 tests, 0 failures.
- `python scripts/dev.py run --serial 8AKY0M32X` — passed; built and installed on Pixel 3 XL (serial `8AKY0M32X`).
- `python scripts/dev.py screenshot --serial 8AKY0M32X --output .codex/test-artifacts/OX-LUN.7-daytime-phase-opacity/installed-daytime-phase-opacity.png` — passed.
- `python scripts/dev.py workflow` — passed with the experimental cycle pointer `IDLE`.

## Limits

The installed comparison covers the thin daytime crescent; midpoint and full-phase alpha values are covered by unit tests and illustrated in the proposed UI artwork board. No broad accessibility, RTL, TalkBack, or system matrix is claimed. The first capture attempt after installation landed on the loading screen and was discarded; the retained installed capture is from the restored main forecast.

## Approved board package

The product owner approved the behavior and UI artwork boards in-session on
2026-12-11. Full SHA-256 fingerprints are recorded in
`.codex/history/OX-LUN.7-experimental-daytime-phase-opacity.md`.
