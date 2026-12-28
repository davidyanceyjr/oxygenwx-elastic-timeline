# OX-RUN.3 world mapping matrix

This matrix records the app-owned reference and exact installed fixture
candidate accepted by the cycle's debug proof.

| Operation | Internal reference input | Installed candidate input | Installed result |
| --- | --- | --- | --- |
| Manifest contract | App-owned OX-WORLD.3 fixture declaration | `manifestVersion: 3`; `rendererPolicyVersion: 2`; `engineCompatibility: 1`; `registered-multi-plane` | Existing v3/policy-2 closed definition and rejection rules remain unchanged. |
| Identity admission | `catalog-world3-internal-reference`; `bundled-debug-fixture`; `app-resources:urban-park-three-plane-fixture` | `registered-park-fixture-v3`; `run2-device-proof-v1`; `sha256:afafd444b9393f118ee60ee9505fff8ef95ccc022dbb430b53fa521f4a68f50e` | Both registered through existing trusted world operations. Candidate identity is checked before pixel registration. |
| Background | `drawable:urban_park_background` | `plane-background` | Full source grid `887 × 1774`. |
| Middleground | `drawable:urban_park_middleground` | `plane-middleground` | Full source grid `887 × 1774`. |
| Foreground | `drawable:urban_park_foreground_matte` | `plane-foreground` | Full source grid `887 × 1774`. |
| Walkway receiver | `drawable:urban_park_walkway_solar_mask` | `receiver-walkway` | Registered against Foreground; half-open bounds `(298,1208,698,1773)`; mask grid `887 × 1774`. |
| Fixed palette | Sky `1715299214` (`0x663D638E`); horizon `1724023656` (`0x66C28368`) | Same declared values | Present when existing selected-time lighting data is available. |

## Capture pairs

| Pair | Reference artifact | Candidate artifact | Source selection |
| --- | --- | --- | --- |
| Sun portrait | `captures/sun-reference-post-proof-entry-portrait.json` | `captures/sun-candidate-post-proof-entry-portrait.json` | LIVE `forecast-28d`; Phoenix; selected `2026-12-18T14:35:00Z`; pinned `asOf` `2026-12-28T04:39:46.316656Z`; payload SHA-256 `88fbe8388d3d76ae7911d08fdf4ed8e3fc44a077c15cf486feeb17edfad82c1e`. |
| Sun landscape | `captures/sun-reference-final-apk-landscape.json` | `captures/sun-candidate-final-apk-landscape.json` | Same pinned LIVE row and selected instant, after Activity recreation. |
| FOG portrait | `captures/fog-reference-post-proof-entry-portrait.json` | `captures/fog-candidate-post-proof-entry-portrait.json` | REPLAY `sg11-visibility-wind-typed-v2`; Chicago; selected `2026-10-28T14:00:00Z`; payload SHA-256 `adab57aaf3d14e6616e70d94471089272400171f098e461868d3b61d2c765308`. |
| Candidate rejection | `captures/sun-rejection-post-proof-entry-before.json` and `...-after.json` | Candidate B is the rejected request; candidate A remains the displayed candidate | Typed `CLOSED_OWNER`; B unpublished; A retained with selected Sun instant. |

## Measured geometry

| Orientation | Native screenshot | Canvas from `OX19WorldProbe` | Center-crop transform | Pair result |
| --- | ---: | ---: | --- | --- |
| Portrait | `1440 × 2960` | `1440 × 2733` | Offset `(0,-73)`, size `1440 × 2880` | Reference and candidate agree. |
| Landscape | `2960 × 1440` | `2789 × 1286` | Offset `(0,-2146)`, size `2789 × 5578` | Reference and candidate agree after recreation. |

Each JSON sidecar identifies the direct PNG, matching hierarchy, trace file,
APK digest, device state, selected reading, world identity, geometry, and
file digests. The full captures are retained unchanged under `captures/`.

## Sources

- `app/src/main/java/com/oxygen/weather/timeline/ui/WorldPackCompositionAdapter.kt`
- `app/src/main/java/com/oxygen/weather/timeline/ui/WorldPackCompositionPolicy.kt`
- `app/src/main/java/com/oxygen/weather/timeline/ui/WorldPackHostOwnership.kt`
- `app/src/main/java/com/oxygen/weather/timeline/ui/CatalogTimeLabScreen.kt`
- `captures/sun-reference-post-proof-entry-portrait.json` and its paired sidecar
- `captures/sun-candidate-post-proof-entry-portrait.json` and its paired sidecar
- `captures/sun-reference-final-apk-landscape.json` and its paired sidecar
- `captures/sun-candidate-final-apk-landscape.json` and its paired sidecar
- `captures/fog-reference-post-proof-entry-portrait.json` and its paired sidecar
- `captures/fog-candidate-post-proof-entry-portrait.json` and its paired sidecar
