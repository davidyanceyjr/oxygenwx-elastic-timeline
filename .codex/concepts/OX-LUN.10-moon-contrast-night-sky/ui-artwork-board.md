# OX-LUN.10 — Installed Moon and night-fill comparison

**Gate 2 documentation package:** ready for owner review; not yet approved.  
**Installed product:** Pixel 3 XL (`8AKY0M32X`), Android 12, Urban Park, Killen, AL.

## Matched night captures

The left pair shows the full-resolution installed app reduced to fit this board. The before capture is selected at `7:12:29 PM CST`; the after capture is at `7:11:48 PM CST`, 41 seconds apart and 12 seconds before 7:12:00. Both show Wednesday Dec 16, 40°, Clear night, in the same daily timeline layout. The app rounds its mural label down, so the after screenshot visibly reads 7:11 PM. The full-resolution PNGs and matching UI hierarchy XML are preserved under `.codex/test-artifacts/215-oxlun9-moon-contrast-night-sky/`.

The zoomed crops use identical source coordinates from each full screenshot. At those sample points, the shadow-side RGB is `(49,54,62)` before and `(51,56,66)` after; the reflected side is `(79,85,91)` before and `(95,99,108)` after. Nearby sky is brighter relative to far sky after the change. These are uncalibrated screenshot RGB samples, included as supporting evidence rather than a photometric measurement.

## Phase artwork

The phase strip is the deterministic Urban Park render sheet made by `scripts/lunar_artwork.py`. It shows all eight canonical orientations over dark and light backgrounds. The installed diagnostic harness separately captured all eight canonical states plus intermediate cycle fractions `0.311` and `0.547`; their labels, illumination, elevation, and day/night context are recorded in the behavior board and XML files.

The diagnostic harness invokes the production Moon renderer and Park composition, but its synthetic scene reading has no solar events. Its scene backgrounds therefore remain day-like even where its state label says night. The strip below is an offline renderer reference, not an installed screenshot. The full installed phase captures remain unaltered in the cycle evidence directory.

## Daylight and limits

An installed main-app daylight capture at `10:51:02 AM CST` shows the same Park scene with the daytime Sun and no night fill. This frame does not contain a visible Moon, so the no-daylight-fill decision is also documented from the explicit NIGHT gates in source. Below-horizon suppression and cloud occlusion are documented from the finite-positive-elevation guard and the cloud layers following the Moon/fill layer; no dedicated installed capture for those two states was produced.

## Files

- Editable visual board: [ui-artwork-board.svg](ui-artwork-board.svg)
- Rendered visual board: [ui-artwork-board.png](ui-artwork-board.png)
- Evidence crops in `assets/` are derived from full screenshots; originals remain separate in the cycle evidence directory.
- Owner approval: pending. No publication has been prepared.
