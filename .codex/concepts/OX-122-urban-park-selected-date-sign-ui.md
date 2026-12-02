# OX-122 UI Artwork Board — Selected local date on the Urban Park sign

**Status:** Draft for owner review. This package has not been approved.

The editable SVG board arranges installed screen captures with annotations so the intended sign appearance and date-changing states can be reviewed in context. The two full-screen images show the sign before the label and the latest installed Saturday, December 5 output. The main sign detail shows the final weekday position after the owner-directed 7-pixel left adjustment. The smaller daily and hourly-midnight captures show `WED / DECEMBER 2` and `SUN / DECEMBER 6` respectively.

The transition captures were taken before the last 7-pixel weekday adjustment. They are included to show the selected-date strings changing across a daily scrub and local midnight, not as the latest weekday-position target. The main detail and latest installed full-screen capture show the final position; the crossboard month/day remains unchanged.

## Intended appearance and affected states

- Upper sign arch: a large, legible, uppercase three-letter weekday following the wood's perspective. The latest requested optical position is 7 rendered pixels left of its prior center at the 1440-pixel reference viewport.
- Lighter wood crossboard: a larger, spelled-out uppercase month and day, centered on the board and angled with the wood. No year appears on the sign.
- Daily scrubbing to a new selected local date updates both lines. Hourly scrubbing within a date keeps the same text; crossing local midnight updates the weekday and month/day together.
- Keep the blue sign face, surrounding Park facts, scene composition, and existing timeline appearance in place.

## Source images and implementation diff

Embedded reference images are the unmodified installed captures `before.png`, `after-weekday-minus-7px.png`, `after-full-month-daily-scrub.png`, and `after-weekday-centering-midnight.png` in `.codex/test-artifacts/191-park-selected-date-sign/`. The implementation diff basis is documented in `OX-122-urban-park-selected-date-sign-behavior-board.md` and spans commits `7d95125`, `15a4cbc`, `d519eee`, `0d7e9ce`, `1f43012`, and `2bbcde8`.

This board is a visual proposal and evidence index. Its installed screenshots record particular selected instants; they do not replace focused tests or expand acceptance to additional devices, accessibility matrices, or unrelated scene states. Owner approval remains pending for the complete OX-122 board package.
