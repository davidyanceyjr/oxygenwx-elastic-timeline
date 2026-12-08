# Optional population on the Urban Park location sign

Experimental board package for the owner-approved population-sign task. It is intentionally not attached to a roadmap cycle; the workflow pointer remains `IDLE`.

## Behavior proposal and implementation contract

- Carry only a provider-supplied integer population. Missing values remain absent; no value is inferred.
- Persist the field as nullable Room data. Existing saved locations survive migration with population absent. A fresh geocoding match can enrich an existing saved record when it supplies population.
- The currently selected location supplies the sign value. Selecting another location replaces it with that location’s value, including absence.
- With a value, show `POP: <integer>` above “Welcome To”; without a value, omit that line. Keep the existing city and administrative-area lines below.
- Render the label on the Urban Park sign’s foreground perspective surface using its four-corner geometry. Do not alter selection flow, forecast selection, weather facts, date/time, or other themes.
- Florence, Alabama `40026` is the reference example, not an app constant.

## Visual board

`EXP-2026-12-population-sign-ui-artwork.svg` shows the actual installed Pixel capture, a magnified sign view, and present/absent layout states. The adjacent `...-installed-pixel.png` is the screenshot embedded by the board.

## Files

- Behavior source: `EXP-2026-12-population-sign-behavior.dot`
- Behavior renders: matching `.svg` and `.png`
- UI artwork source and render: `EXP-2026-12-population-sign-ui-artwork.svg` and `.png`
- Embedded installed capture: `EXP-2026-12-population-sign-installed-pixel.png`

All are proposals for review. No approval, cycle update, evidence closeout, commit, or push is recorded here.
