# OX-134 installed evidence

Device: Pixel 3 XL (`8AKY0M32X`), Android 12, portrait 1440×2960, Urban Park, Killen, AL. Selected instants use the local CST clock on Tuesday, December 15, 2026. Each state was captured after the final build/install. The matching UI hierarchy XML records the mural's selected local time and date.

## Verification results

- `python scripts/dev.py run --serial 8AKY0M32X` — **PASS**; Gradle build succeeded, APK installed, and app launched after final source changes.
- `git diff --check` — **PASS**.
- Focused source review — **PASS** for selected-instant/event inputs, six visual modes, blend boundaries, and renderer wiring.
- Direct timeline scrubbing — **PASS**; repeated short horizontal swipes changed the selected mural time and the current mode followed that selection. No wall-clock-driven lighting was introduced.
- Automated tests — **NOT RUN**; the approved plan did not authorize them.

## Final installed states

| Lighting example | Selected time | Screenshot | Selection XML |
|---|---:|---|---|
| Dawn / blue hour | 5:59 AM | `after-dawn-final.png` | `after-dawn-final.xml` |
| Sunrise / warm morning | 7:28 AM | `after-sunrise-final.png` | `after-sunrise-final.xml` |
| Daylight, morning | 8:38 AM | `after-daylight-morning-final.png` | `after-daylight-morning-final.xml` |
| Daylight, midday | 11:58 AM | `after-daylight-midday-final.png` | `after-daylight-midday-final.xml` |
| Daylight, afternoon | 2:53 PM | `after-daylight-afternoon-final.png` | `after-daylight-afternoon-final.xml` |
| Sunset / warm evening | 4:42 PM | `after-sunset-final.png` | `after-sunset-final.xml` |
| Dusk / blue hour | 5:38 PM | `after-dusk-final.png` | `after-dusk-final.xml` |
| Night | 10:44 PM | `after-night-final.png` | `after-night-final.xml` |

The day examples show a gradual daylight tint adjustment as solar elevation changes; they do not add extra named modes. The sunset and dusk screenshots include weather clouds, which partly cover the sky and horizon colors. Dim decorative star marks remain visible during blue hour; daytime suppresses them. Forecast values and the timeline remain legible in the reviewed captures.

`before-current.png` is the installed pre-change night capture (9:54 PM) and shows the earlier bright sky. It is included as context; the final state captures above are the primary evidence. Some exploratory captures without `-final` were taken before the last star-opacity adjustment and are not the final-state reference.

## Capture method and limits

Screenshots were captured with `python scripts/dev.py screenshot --serial 8AKY0M32X --output <path> --state <description> --metadata <path>`. The selection was changed by repeated short timeline swipes (`adb shell input swipe … 2500 … 2500 700`), and the UI hierarchy was captured with `adb shell uiautomator dump /sdcard/window.xml` followed by `adb pull` to the matching XML. The screenshot utility metadata labels the requested state as not independently verified; the accompanying accessibility XML independently confirms the displayed date and selected local time.

This is a focused installed review on one device and one location/day. It does not establish other locations/devices, all weather combinations, missing-event rendering on device, accessibility, RTL, performance, or system-wide behavior. No automated tests were run.
