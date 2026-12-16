# Urban Park Scene-Wide Lighting Board Package

Status: implementation and documentation package approved by owner on 2026-12-16.

## Board files

- `behavior-contract.md` records the visible behavior and evidence boundaries.
- `verification.md` lists the actual commands, installed states, results, and evidence limits.
- `behavior.dot` is the editable source for the behavior flow; `behavior.svg` and `behavior.png` are its renders.
- `ui-artwork.svg` embeds connected-device captures and comparison labels; `ui-artwork.png` is its rendered board.
- `review-manifest.sha256` fingerprints the board files and implementation source for this review package.

## Implementation

Only lighting and darkness in the shown Urban Park scene changed. Selected-time dusk and night shading falls smoothly across the background, middle distance, and foreground, with the strongest dimming near the viewer. The night veil is capped so it cannot erase the scene layout; when the Moon is visible, its illuminated fraction and height further reduce the darkness. Very soft Moonlight and starlight fill follow their existing sky positions. No cast-shadow geometry or artificial city-window lights are added. The Moon asset itself is unchanged. Cloud cover is outside this slice; existing cloud rendering is unchanged.

The source behavior and evidence limits are documented in [behavior-contract.md](behavior-contract.md). The connected-device baseline and current day/night states appear in the UI board. Exact commands and capture times are in [verification.md](verification.md).

## Verification

- `./gradlew :app:assembleDebug` — PASS (`BUILD SUCCESSFUL in 6s`, final darkness-cap adjustment).
- `adb install -r app/build/outputs/apk/debug/app-debug.apk` — PASS on connected Pixel 3 XL (`8AKY0M32X`).
- Selected-time scrubbing and installed captures — PASS for Dec 16 at 3:30 PM and 7:12 PM. The clear-night capture shows the capped veil and Moon-responsive reduction.
- `git diff --check` — PASS.
- Automated tests — NOT RUN; no test execution was authorized.

Capture files are in `.codex/test-artifacts/scene-wide-night-lighting/`. The UI board embeds its images so it can be reviewed independently of that ignored evidence directory.

## Review gate

This package records implementation evidence only. The owner approved the complete documentation package on 2026-12-16. Publication is pending a separate owner decision bound to the reviewed Git change set, commit message, remote, and branch.
