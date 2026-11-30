# OX-116 behavior board — Urban Park duplicate readout shadows

**Status:** Approved by the product owner on 2026-11-29. Complete package approval and current file fingerprints are recorded in the OX-116 plan manifest.

## Objective

Remove the displaced location and current-temperature shadow copies from the Urban Park screen while keeping the existing scene-painted tower inscription and wall reader.

## Established behavior and source

- Urban Park paints the selected location onto the tower in `AtmosphericScene.kt`.
- Its wall reader paints the selected-time temperature and condition in `UrbanParkWallReader.kt`.
- `CatalogTimeLabScreen.kt` keeps transparent Compose `Text` elements for location and current temperature. Both still receive `readoutShadow`, which can paint a shadow even when the glyph color is transparent.
- The pre-change installed capture is `.codex/test-artifacts/185-ox116-urban-park-readout-shadow-cleanup/pre-urban-park-installed.png`.

## Proposed contract

1. In Urban Park, the transparent location and current-temperature Compose `Text` elements have no visual shadow.
2. The tower inscription and wall reader remain the visible copies. Do not move or resize them, alter their material styling, change forecast inputs, or change the scene planes.
3. Keep the selected location in the accessibility tree and the Park canvas's selected-time weather description. Keep the existing central apparent-temperature value and the other forecast facts visible.
4. Leave readout shadow styling in other worlds unchanged.
5. A focused timeline scrub still updates the selected-time wall reader.

The proposed implementation shape is conditional `TextStyle()` for these two elements in Urban Park and the existing `TextStyle(shadow = readoutShadow)` elsewhere. This is a board proposal, not an implementation instruction beyond the contract above.

## Capture interpretation

The left side of the companion artwork board uses an actual installed pre-change Pixel 3 XL screenshot. The right side is a proposed post-state mock. It is not a post-change device capture and does not establish installed acceptance. The later implementation plan must require a matched installed post-capture.

## Dependencies and boundaries

- OX-111E — the selected location is already painted on the Urban Park tower.
- OX-112 — the selected-time temperature and condition are already painted on the wall.
- OX-115 — the latest three-plane Urban Park composition is the current visual baseline.
- No changes to geometry, scene art, weather interpretation, accessibility infrastructure, other themes, or timeline behavior.

## Acceptance focus

Compare matched pre/post captures at the same location and selected instant. Confirm the duplicate echoes are gone, the intended tower and wall values remain, the apparent-temperature readout and other facts remain visible, and one focused scrub updates the wall reader. The proposed mock is not a substitute for that installed evidence.
