# OX-123: Urban Park location inscription contrast

**Date:** 2026-12-01

**Status:** Experimental rendering change documented; slice remains open pending the focused timeline responsiveness evidence in its roadmap exit.

## Purpose

The selected location name is painted over a bright, multicolored mural seam. The experiment adds a dark-blue underpaint behind the existing light parchment lettering to make the name easier to read while retaining the mural's brick texture. The approved behavior and UI artwork boards define the proposed rendering and preserved behavior.

## Changes in the code diff

- `urbanParkParchmentTextStyle` now accepts a stroke width and pigment alpha. Its defaults preserve the existing reader style (`4.5` stroke width and `.76` alpha).
- The location inscription uses the existing foreground texture and mural surface geometry. Its parchment layer uses `.84` alpha.
- A second surface uses the selected location name, the same typeface, glyph fitting, foreground texture, geometry, projection, and clipping. It is drawn first as a dark navy (`#17384F`) underpaint with stroke width `12.0` and alpha `.90`.
- The parchment inscription is drawn over the underpaint. Both layers are derived from the same `selectedLocationName`, so a location change updates the pair together.
- The diff does not change the location action, selector route, weather inputs, or timeline logic.

## Observed result

The installed Florence capture shows the light location name clearly over the orange and blue brick seam, with brick grain visible around and through the painted treatment. The Anchorage capture shows the longer alternate name in the same mural position with the same treatment. The adjacent selected-time weather reader and forecast facts remain visible in both captures.

The capture set also includes the selector-open state reached from the inscription and selector UI snapshots for Florence and Anchorage. Those snapshots show the existing Locations interface and its search field. UI hierarchy captures expose the current location action and selected-time forecast timeline description. The visual result matches the board's two-layer proposal.

## Evidence

Input and installed captures are in `.codex/test-artifacts/192-urban-park-location-contrast/`:

- `installed-brick-blend-review-ready.png` and `review-ready-ui.xml` — Florence selected, proposed contrast treatment, and visible forecast surface.
- `installed-blue-underpaint-brick-blend-anchorage.png` and `installed-blue-underpaint-anchorage-ui.xml` — Anchorage selected with the same treatment and the longer name.
- `selector-open-from-inscription.png` and `selector-open-ui.xml` — selector state associated with opening from the painted inscription.
- `restored-florence-ui.xml`, `florence-ready-ui.xml`, and related captures — selected-time and forecast UI snapshots around the location flow.

The approved UI board embeds the Florence review capture. The cycle 192 captures are pre-existing experiment evidence; this report did not create new device captures.

## Verification and limits

- `python scripts/dev.py workflow` — passed during report preparation; cycle 192 remains `PLANNED` / `DRAFT`.
- `git diff --cached --check` — reported two trailing-space Markdown hard-breaks in the approved UI board contract. The approved package was left unchanged so its recorded fingerprint remains valid.
- No build or automated tests were run for this reporting request.
- The capture set documents the appearance, the longer alternate location, and selector UI. It does not include a focused before/after timeline gesture record establishing timeline responsiveness for this specific change. For that reason, this report records the observed result without claiming that OX-123's full roadmap exit is met or marking the slice `DONE`.
- Broad accessibility, RTL, and cross-device acceptance were not assessed.
