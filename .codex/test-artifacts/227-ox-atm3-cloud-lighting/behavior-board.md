# OX-ATM.3 behavior board — selected-time cloud response

**Cycle:** `227-ox-atm3-cloud-lighting` · **Evidence:** actual final source, registered assets, installed captures

![Selected-time cloud response and coverage ownership](behavior-board.png)

## Current instance map

The variation values and normalized calls are preserved from the previously approved asset map. Each role still renders its three repeated track positions at `-W`, `0`, and `+W`; all cloud drawing remains within the existing top-40% clip.

| Role track | Master variation calls in source order | Count |
|---|---|---:|
| Layer 1 | v0, v1, v2 | 3 |
| Layer 2 | v3, v1 | 2 |
| Layer 3 | v2, v0, v1, v3, v2, v2, v1, v2 | 8 |
| **Total** | v0 × 2 · v1 × 4 · v2 × 5 · v3 × 2 | **13** |

## Rendering contract

- `CatalogUrbanParkScene` loads each approved master and its same-index response mask once by resource ID, outside the draw callback.
- Existing source `(x,y,width,height)` calls align each full raster using nominal image rectangle `[32,32]–[992,288]`.
- The master bitmap is the only coverage source. Its alpha keeps transparent exterior and antialiased edges.
- The 8-bit grayscale mask is converted from grayscale to tint-layer alpha. Its current authored value is 255 over the full raster, so the selected ambient response is uniformly weighted; it never repeats the master edge.
- The selected `skyTint` to `horizonTint` gradient is weighted by shared `ambientIntensity`, then composited `SrcAtop` against the master in an isolated layer. The completed cloud composites over the scene.
- Missing selected-time frame or intensity omits the tint layer; the neutral master remains visible. No `clouds.daylight` fallback or new clock classifier exists.
- The three stable role tracks retain their layer order, selected-instant offset formula, and wrap behavior. Timeline controls and selection authority are unchanged.

## Resource budget and verification

Four 1024 × 320 masters at RGBA_8888 use 5 MiB decoded. Four matching grayscale masks, decoded by Compose as RGBA_8888, use 5 MiB. The aggregate is 10 MiB. No bitmap decode occurs in the draw function. The actual asset dimensions, channel checks, installed phase states, and limitations are recorded in the [evidence README](README.md).

Source: `AtmosphericScene.kt`, `CatalogUrbanParkScene`, `drawUrbanParkCloudLayer`, and `drawUrbanParkCloud`. Asset contract: [OX-ATM.2 evidence](../226-ox-atm2-neutral-cloud-art/README.md).
