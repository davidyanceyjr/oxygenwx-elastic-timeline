# OX-RUN.3 — Installed comparison board

**Gate 2 UI artwork board candidate** · Original Pixel 3 XL captures · Owner approval pending.

![Installed Sun, FOG, landscape and rejection pairs](ui-artwork-board.png)

The board places matched reference/candidate device captures together. The
screenshots are direct captures from the final post-proof-entry Debug APK;
the board does not crop or repaint them. Each source image has its original
JSON/XML sidecars and linked log trace under
`.codex/test-artifacts/246-ox-run3-trusted-world-composition/captures/`.

## Pair results shown

- **Sun portrait:** Phoenix LIVE, selected 07:35 MST, Sunny 44°F, apparent
  37°F, wind 5 mph. Both role sets use the pinned row and portrait geometry.
- **FOG portrait:** Chicago REPLAY, selected 09:00 CDT, FOG code 45, 48°F,
  apparent temperature unavailable, wind 0 mph. Both views show Chicago as
  the saved place label.
- **Sun landscape:** the same pinned LIVE row and selected instant after
  Activity recreation. Both canvases measure `2789 × 1286`.
- **Typed rejection:** candidate B is rejected as `CLOSED_OWNER`; candidate A
  stays visible with the same facts and selected instant.

The screenshot size, measured Canvas, center-crop transform, catalog/world
identity, APK digest, and file digests are recorded in each capture sidecar.
See the [cycle evidence README](../../test-artifacts/246-ox-run3-trusted-world-composition/README.md)
and [mapping matrix](../../test-artifacts/246-ox-run3-trusted-world-composition/world-mapping-matrix.md)
for the exact inputs.

This display compares only the recorded debug proof states. It does not claim
pixel identity, general or release activation, arbitrary or third-party pack
support, different-art acceptance, or a broad device matrix.
