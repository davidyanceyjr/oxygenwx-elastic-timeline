# OX-122 — Selected date on the Urban Park sign

## Reference check

`design_draft/Moonlit Living Urban Park Forecast.png` shows the wooden sign header with `TUE` on the first line and `JAN 28` on the second. The pre-implementation installed capture, `before.png`, shows the same sign header empty.

## Implementation

The Urban Park presentation now derives a `LocalDate` from the authoritative selected instant and the selected view zone. It paints uppercase `EEE` and `MMM d` labels as separate one-line surfaces in the wooden arch, and adds a full weekday/month/day phrase to the scene's accessible description. The label has no year. Other worlds, forecast facts, and timeline selection rules are outside the change.

The first installed review exposed a text-wrap issue; a later wide apparent-temperature state showed the readout overlapping the month/day text. The implementation was adjusted to keep the two lines separate and position them farther right in the arch. The final captures below show the corrected layout.

## Installed evidence

Device: Pixel 3 XL (`8AKY0M32X`), portrait 1440×2960, 560 dpi.

| Capture | Selected state | Review |
| --- | --- | --- |
| `before.png` | Before implementation | Wooden arch has no date label. |
| `after-selected-date.png` | Tuesday, December 1 | Shows `TUE` above `DEC 1` in the sign header. |
| `after-daily-scrub.png` | Wednesday, December 2, 2:03 PM CST | Daily scrub changes the sign to `WED` / `DEC 2`. |
| `after-hourly-entry.png` | Wednesday, December 2, 7:00 AM | Hourly precision is active; the sign remains on the selected local date. |
| `after-hourly-midnight.png` | Thursday, December 3, 1:03 AM CST | Hourly scrub across local midnight changes the sign to `THU` / `DEC 3`. |

`after-hourly-midnight.xml` is the matching installed UI hierarchy. It includes the scene description `Date on sign: Thursday, December 3.` and the timeline selection `1:03 AM CST`.

## Verification

- `./gradlew :app:testDebugUnitTest --tests com.oxygen.weather.timeline.presentation.scene.UrbanParkDateSignTest` — passed. The focused tests cover the `TUE / JAN 28` reference format, a local-midnight weekday/date change, and a December-to-January year boundary.
- `python scripts/dev.py run --serial 8AKY0M32X` — debug build passed; streamed installation succeeded and MainActivity launched.
- `python scripts/dev.py workflow` — passed with the OX-122 cycle still `PLANNED`, stage `SLICE`.
- `git diff --check` — passed.
- Installed UI hierarchy inspection confirmed the full accessible date phrase. No TalkBack session, broad accessibility matrix, lint run, or full test suite is claimed.

## Interaction record

The final daily capture followed a leftward swipe on the timeline (`adb -s 8AKY0M32X shell input swipe 1150 2550 950 2550 500`). The hourly view was entered by a double tap at the timeline playhead, then four leftward swipes (`adb -s 8AKY0M32X shell input swipe 1300 2550 450 2550 450`) advanced from Wednesday morning through Wednesday afternoon to Thursday 1:03 AM. The matching screenshots and UI hierarchy are stored above.

## Workflow status and limits

The owner explicitly directed that no boards be created until requested. Accordingly, no behavior or UI board has been created or approved, and the cycle remains a DRAFT plan at the `SLICE` stage. Plan finalization, activation, slice closeout, and next-cycle work remain pending the owner's explicit board-creation instruction and subsequent review.
