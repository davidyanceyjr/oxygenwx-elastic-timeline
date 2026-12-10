# Experimental mural readout — behavior contract

**Review status:** Proposed board package for the already implemented and Pixel-installed behavior. Owner board approval is pending.

## Scope

- Paint the app's local clock and full month/day on two rows near the red/blue mural boundary. Time uses `h:mm a` in the selected location's time zone and is enlarged 50% from the prior mural version. The date uses an uppercase, spelled-out month and day and is enlarged 20%.
- Keep the time and date attached to the app clock and location time zone; they do not follow forecast timeline scrubbing. The clock refreshes at minute boundaries and the date follows the local calendar day.
- Keep current temperature, selected-time weather icon, and feels-like value/label inside the blue wall, lowered by one brick width. The “Feels Like” label is shifted right by approximately the width of “Feels,” then adjusted left 10 px to remain readable. The value is placed before the shifted label to avoid overlap.
- Remove the forecast description from the painted mural while retaining the condition in the accessible scene description and textual forecast browser.

## Flow and invariants

1. Read the minute clock instant and selected location's IANA time zone.
2. Format local time and local calendar date independently of the selected forecast instant.
3. Paint time on the top header row and uppercase full month/day on the next row. Preserve the installed Pixel positions and keep visible separation between rows.
4. Render temperature, icon, and feels-like value/label from the selected forecast reading; keep the group within the blue masonry. The icon continues to represent the same selected forecast instant as the temperature.
5. Omit the forecast description only from the wall paint. Continue exposing it through established accessible and textual forecast paths.

## Acceptance checks

- The wall shows a larger time row and a larger full-month date row, with no overlap at the reviewed Pixel viewport.
- The weather group remains below the header and inside the blue boundary; the shifted label and its value remain readable.
- Forecast description is not painted on the wall and remains available in accessibility semantics and the textual forecast browser.
- Local time/date follow the selected location zone and app clock. Forecast weather facts remain tied to the selected forecast instant.
- The scene keeps its projected masonry treatment; this slice does not add cards, controls, or new weather facts.

## Scope boundaries and review decision

- This change does not retarget weather facts to wall-clock time, alter forecast selection, change weather meaning, or modify other scene themes.
- The current layout places the feels-like value before the shifted “Feels Like” label to prevent collision. The owner should include that ordering in the board approval or request a revision.
- The existing roadmap pointer is `IDLE` and has no selected `NEXT` slice. This package is an owner-directed experimental review artifact; it does not select a roadmap item, create a cycle, or alter the roadmap.
