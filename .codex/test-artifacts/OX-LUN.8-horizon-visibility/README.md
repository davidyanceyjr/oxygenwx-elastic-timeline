# OX-LUN.8 — horizon visibility evidence

Date: 2026-12-13

## Outcome under review

Urban Park Sun and Moon cues now continue along their selected-time projections
through negative geometric elevation. The Sun uses a dedicated cue that remains
available after sunset. The Sun and Moon are clipped at the scene horizon;
existing clouds, middleground, and foreground retain their occlusion order.

## Pixel captures

Device: connected Pixel 3 XL, serial `8AKY0M32X`.

| Capture | Selected state | What it records |
| --- | --- | --- |
| `pre-implementation-pixel.png` | 6:51 AM, Dec 13 | Before-change Urban Park reference, selected-time facts and timeline visible. |
| `installed-horizon-crossing.png` | 4:56 PM, Dec 13 | Installed selected-time scene during the Sun's descent. Only a small above-horizon portion is visible, and foreground scene art occludes most of it. |
| `installed-dusk.png` | 5:26 PM, Dec 13 | Installed scene after the Sun has descended below the visible horizon; timeline and forecast facts remain. |

The device was subsequently found at 5:15 PM in daily timeline mode; that
incidental resume-state capture is retained as `installed-resume-state.png` and
is not used as crossing acceptance evidence. Other intermediate captures in
this directory are retained for traceability, not asserted as additional
acceptance states.

The board `../../concepts/OX-LUN.8-horizon-visibility/ui-artwork.png` places
the before, crossing, and below-horizon captures side by side. The crossing
frame is visually subtle because the existing Urban Park foreground blocks
most of the cue. A distinct installed Moon rise/set crossing was not reached;
Moon projection below 0° elevation and below-horizon layer retention are
covered by focused tests instead.

## Verification

- `./gradlew :app:testDebugUnitTest --rerun-tasks --tests 'com.oxygen.weather.timeline.presentation.scene.LunarPathProjectionTest' --tests 'com.oxygen.weather.timeline.presentation.scene.FirstCityThemeSolarPathTest' --tests 'com.oxygen.weather.timeline.presentation.scene.FirstCityThemeTest' :app:assembleDebug` — passed; 65 tasks executed, `BUILD SUCCESSFUL` in 2m 42s.
- `python scripts/dev.py run --serial 8AKY0M32X` — passed during implementation; debug APK installed on the Pixel 3 XL.
- `python scripts/dev.py screenshot --serial 8AKY0M32X --output .codex/test-artifacts/OX-LUN.8-horizon-visibility/installed-resume-state.png` — passed; captured the device's daily timeline at 5:15 PM after the earlier hourly captures.
- `python scripts/dev.py workflow` — passed with the repository pointer `IDLE`.
- `git diff --check` — passed after the evidence and closeout draft were written.

## Scope limits

The focused checks cover solar continuation before sunrise and after sunset,
preserved supplied event anchors, rejection of missing/invalid solar events,
Moon projection at negative elevation, and Urban Park Sun/Moon layer retention.
Installed visual evidence demonstrates the Sun crossing and fully-below states
only. It does not claim an installed Moon crossing, broad accessibility
acceptance, RTL, TalkBack, or a system/environment matrix.
