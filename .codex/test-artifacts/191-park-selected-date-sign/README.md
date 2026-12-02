# OX-122 — Selected date on the Urban Park sign

## Reference check

`design_draft/Moonlit Living Urban Park Forecast.png` shows the wooden sign with `TUE` on the first line and `JAN 28` on the second. The owner later requested the month spelled out, a larger month/day line, and both lines centered on their respective wood boards. The initial pre-implementation installed capture, `before.png`, shows the same sign header empty.

## Implementation

The Urban Park presentation derives a `LocalDate` from the authoritative selected instant and selected view zone. It paints uppercase `EEE` on the wooden arch and the spelled-out uppercase month and day (`MMMM d`) on the lighter crossboard between the orange header and blue sign face. The month/day lettering is enlarged and uses a wider centered region on the board. Both lines angle a few degrees counterclockwise along the sign perspective. The scene's accessible description retains the full weekday/month/day phrase; the visible label has no year.

Installed review exposed text wrapping, rightward drift, and the month/day crossing the wooden surface boundary. The final placement centers the weekday on the arch and month/day on the lighter crossboard. The refreshed captures show both lines contained within their respective wood surfaces and clear of the apparent-temperature readout. A later refinement increased the month/day text region, font sizing, and month length while preserving the weekday placement.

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

### Full-month and enlarged-board refinement

| Capture | Selected state | Review |
| --- | --- | --- |
| `before-full-month.png` | Friday, December 4, 6:10 PM CST | Immediate pre-change installed capture; sign reads `FRI` / `DEC 4`. Matching hierarchy: `before-full-month.xml`. |
| `after-full-month-selected-date.png` | Tuesday, December 1, 7:23 PM CST | Shows the centered `TUE` and enlarged `DECEMBER 1` on the sign; matching hierarchy: `after-full-month-selected-date.xml`. `after-selected-date.png` is the earlier abbreviated `TUE` / `DEC 1` comparison. |
| `after-full-month-daily-scrub.png` | Wednesday, December 2, 1:54 PM CST | Daily scrub updates the centered sign to `WED` / `DECEMBER 2`; matching hierarchy: `after-full-month-daily-scrub.xml`. |
| `after-full-month-hourly-entry.png` | Saturday, December 5, 7:00 AM CST | Entered hourly precision; the sign reads `SAT` / `DECEMBER 5`; matching hierarchy: `after-full-month-hourly-entry.xml`. |
| `after-full-month-hourly-midnight.png` | Sunday, December 6, 1:00 AM CST | Hourly scrubbing across local midnight changes the sign to `SUN` / `DECEMBER 6`; matching hierarchy: `after-full-month-hourly-midnight.xml`. |

The focused geometry test verifies the weekday's latest 7-pixel left adjustment from the prior optical center at the 1440-pixel reference width, month/day centering on the lighter board, that the enlarged month/day region uses over 90% of the board width and remains inset, and that both text regions slope counterclockwise.

### Weekday centering refinement

| Capture | Selected state | Review |
| --- | --- | --- |
| `before-weekday-centering.png` | Sunday, December 6, 1:00 AM CST | Before the optical centering correction; `SUN` sits slightly left of the arch's visible midpoint. Matching hierarchy: `before-weekday-centering.xml`. |
| `after-weekday-centering.png` | Tuesday, December 1, 7:34 PM CST | Shows `TUE` centered on the arch and `DECEMBER 1` centered on the lower board; matching hierarchy: `after-weekday-centering.xml`. |
| `after-weekday-centering-midnight.png` | Sunday, December 6, 1:05 AM CST | Same weekday/date as the pre-correction capture, after the alignment adjustment; `SUN` is visually centered on the arch and `DECEMBER 6` remains centered on the lower board. Matching hierarchy: `after-weekday-centering-midnight.xml`. |

The weekday text region received a 0.004 source-plane x offset to correct the observed visual displacement. The daily swipe and hourly cross-midnight interaction were repeated with the updated build; the Saturday hourly-entry and Sunday after-midnight states are saved as `after-weekday-centering-hourly-entry.png` and `after-weekday-centering-midnight.png` with matching UI hierarchies.

### 7-pixel weekday left adjustment

| Capture | Selected state | Review |
| --- | --- | --- |
| `before-weekday-minus-7px.png` | Saturday, December 5, 6:12 PM CST | Immediate pre-change capture; `SAT` is at the previous optical center and `DECEMBER 5` remains on the crossboard. |
| `after-weekday-minus-7px.png` | Saturday, December 5, 4:15 AM CST | Post-change capture; UI hierarchy `after-weekday-minus-7px.xml` confirms Saturday, December 5. The weekday moved 7 rendered pixels left on the 1440-pixel viewport; the full-month line is unchanged. |

The paired sign crops were visually compared at full resolution. The selected times differ, but the weekday/date match, and the month/day label stayed in place.

## Verification

- `./gradlew :app:testDebugUnitTest --tests com.oxygen.weather.timeline.presentation.scene.UrbanParkDateSignTest` — passed. The focused tests cover the spelled-out `TUE / JANUARY 28` format, full `SEPTEMBER 30` spelling, a local-midnight weekday/date change, a December-to-January year boundary, the weekday's 7-pixel left shift from its prior centered position, month/day centering on the separate board, expanded board region, and counterclockwise text angle.
- `python scripts/dev.py run --serial 8AKY0M32X` — debug build passed; streamed installation succeeded and MainActivity launched.
- `adb -s 8AKY0M32X shell uiautomator dump /sdcard/date-sign-ui.xml` and `adb -s 8AKY0M32X pull /sdcard/date-sign-ui.xml .codex/test-artifacts/191-park-selected-date-sign/after-selected-date.xml` — hierarchy confirms `Date on sign: Tuesday, December 1.` at `6:49 PM CST`.
- Equivalent `uiautomator dump`/`adb pull` captures at `/sdcard/date-sign-hourly.xml` and `/sdcard/date-sign-hourly-midnight.xml` confirm the hourly states shown in the table.
- The refinement captures use `adb -s 8AKY0M32X exec-out screencap -p` and matching `uiautomator dump`/`adb pull` commands. Daily scrubbing used `adb -s 8AKY0M32X shell input swipe 1150 2550 950 2550 500`; two taps at `1300 2550` entered hourly mode; four leftward swipes at `1300 2550` to `450 2550` crossed local midnight. The hierarchies confirm Wednesday December 2, Saturday December 5, and Sunday December 6 respectively.
- `python scripts/dev.py workflow` — passed with the OX-122 cycle still `PLANNED`, stage `SLICE`.
- After the weekday-centering adjustment, `./gradlew :app:testDebugUnitTest --tests com.oxygen.weather.timeline.presentation.scene.UrbanParkDateSignTest` passed again; `python scripts/dev.py run --serial 8AKY0M32X` rebuilt and installed the app successfully. The weekday centering and the unchanged lower date were visually inspected in the paired Sunday captures.
- For the 7-pixel refinement, the same focused test passed; `python scripts/dev.py run --serial 8AKY0M32X` rebuilt, installed, and launched the app. Four daily leftward swipes selected Saturday, December 5; `uiautomator dump` confirms the after state. Pre/post 1440×2960 screenshots were inspected side by side at the sign crop.
- `git diff --check` — passed.
- Installed UI hierarchy inspection confirmed the full accessible date phrase. No TalkBack session, broad accessibility matrix, lint run, or full test suite is claimed.

## Interaction record

The daily capture followed a leftward timeline swipe (`adb -s 8AKY0M32X shell input swipe 1150 2550 950 2550 500`), changing the selected date from Tuesday to Wednesday. A double tap at `1300,2550` entered hourly precision at Saturday, December 5, 7:00 AM. Four leftward swipes (`adb -s 8AKY0M32X shell input swipe 1300 2550 450 2550 450`) crossed local midnight and selected Sunday, December 6, 1:06 AM. The saved screenshots and hierarchies record these device states.

## Board review and workflow record

After the implementation evidence was complete, the owner explicitly requested boards built from the screen captures and code diff. The Graphviz behavior package and installed-screenshot UI artwork package were rendered, validated, displayed on X `:0`, and approved by the product owner on 2026-12-01. The cycle manifest records SHA-256 fingerprints for all seven approved files, and `docs/ROADMAP.md` records the same approval and evidence limits.

Under the authorized reverse sequence, the approved package then supported bounded plan review and retrospective activation solely to record the already completed outcome. No additional application behavior was introduced during those workflow stages. Cycle closeout records the final archived plan, verification results, and limitations.

Installed visual evidence remains scoped to the connected Pixel 3 XL portrait configuration. The daily and hourly transition captures predate the final 7-pixel weekday adjustment and demonstrate selected-date behavior; `after-weekday-minus-7px.png` is the final placement evidence. No TalkBack session, broad accessibility/device matrix, lint run, or full test suite is claimed.
