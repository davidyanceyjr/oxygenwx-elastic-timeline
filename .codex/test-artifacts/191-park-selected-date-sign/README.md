# OX-122 — Selected date on the Urban Park sign

## Reference check

`design_draft/Moonlit Living Urban Park Forecast.png` shows the wooden sign header with `TUE` on the first line and `JAN 28` on the second. The pre-implementation installed capture, `before.png`, shows the same sign header empty.

## Implementation

The Urban Park presentation derives a `LocalDate` from the authoritative selected instant and selected view zone. It paints uppercase `EEE` on the wooden arch and `MMM d` on the lighter crossboard between the orange header and blue sign face. Both lines angle a few degrees counterclockwise along the sign perspective. The scene's accessible description retains the full weekday/month/day phrase; the visible label has no year.

Installed review exposed text wrapping, rightward drift, and the month/day crossing the wooden surface boundary. The final placement centers the weekday on the arch and month/day on the lighter crossboard. The refreshed captures show both lines contained within their respective wood surfaces and clear of the apparent-temperature readout.

## Installed evidence

Device: Pixel 3 XL (`8AKY0M32X`), portrait 1440×2960, 560 dpi.

| Capture | Selected state | Review |
| --- | --- | --- |
| `before.png` | Before implementation | Wooden arch has no date label. |
| `before-board-alignment.png` | Tuesday, December 1, 6:49 PM CST | Before this correction: both lines were in the arch, and the month/day overlapped the lighter crossboard. |
| `after-selected-date.png` | Tuesday, December 1, 6:49 PM CST | Shows centered `TUE` on the arch and `DEC 1` on the lighter board; the matching hierarchy is `after-selected-date.xml`. |
| `after-daily-scrub.png` | Wednesday, December 2, 2:06 PM CST | Daily scrub changes the sign text to `WED` / `DEC 2`, with the date on the lighter board. |
| `after-hourly-entry.png` | Saturday, December 5, 7:00 AM CST | Hourly precision is active; `after-hourly-entry.xml` confirms `SAT` / `DEC 5` and the selected time. |
| `after-hourly-midnight.png` | Sunday, December 6, 1:06 AM CST | Hourly scrubbing across local midnight changes the sign to `SUN` / `DEC 6`; the matching `after-hourly-midnight.xml` confirms the accessible date and selected time. |

The focused geometry test verifies the weekday centers on the arch, month/day centers on the lighter board, and both text regions slope counterclockwise while the month/day remains within its board. The screenshots show the result in the same-date, daily-scrub, hourly-entry, and after-midnight states.

## Verification

- `./gradlew :app:testDebugUnitTest --tests com.oxygen.weather.timeline.presentation.scene.UrbanParkDateSignTest` — passed. The focused tests cover the `TUE / JAN 28` reference format, a local-midnight weekday/date change, a December-to-January year boundary, text centering on the separate wood faces, month/day containment, and counterclockwise text angle.
- `python scripts/dev.py run --serial 8AKY0M32X` — debug build passed; streamed installation succeeded and MainActivity launched.
- `adb -s 8AKY0M32X shell uiautomator dump /sdcard/date-sign-ui.xml` and `adb -s 8AKY0M32X pull /sdcard/date-sign-ui.xml .codex/test-artifacts/191-park-selected-date-sign/after-selected-date.xml` — hierarchy confirms `Date on sign: Tuesday, December 1.` at `6:49 PM CST`.
- Equivalent `uiautomator dump`/`adb pull` captures at `/sdcard/date-sign-hourly.xml` and `/sdcard/date-sign-hourly-midnight.xml` confirm the hourly states shown in the table.
- `python scripts/dev.py workflow` — passed with the OX-122 cycle still `PLANNED`, stage `SLICE`.
- `git diff --check` — passed.
- Installed UI hierarchy inspection confirmed the full accessible date phrase. No TalkBack session, broad accessibility matrix, lint run, or full test suite is claimed.

## Interaction record

The daily capture followed a leftward timeline swipe (`adb -s 8AKY0M32X shell input swipe 1150 2550 950 2550 500`), changing the selected date from Tuesday to Wednesday. A double tap at `1300,2550` entered hourly precision at Saturday, December 5, 7:00 AM. Four leftward swipes (`adb -s 8AKY0M32X shell input swipe 1300 2550 450 2550 450`) crossed local midnight and selected Sunday, December 6, 1:06 AM. The saved screenshots and hierarchies record these device states.

## Workflow status and limits

The owner explicitly directed that no boards be created until requested. Accordingly, no behavior or UI board has been created or approved, and the cycle remains a DRAFT plan at the `SLICE` stage. Plan finalization, activation, slice closeout, and next-cycle work remain pending the owner's explicit board-creation instruction and subsequent review.
