# OX-OBJ.2 board package

These boards describe the implemented v5 contract, deterministic selected-time
wind path, exact three-instance depth mapping, and the actual installed Release
scene on Pixel 3 XL. The user resolved the interim count ambiguity in favor of
three total instances.

For a single-window review, [`boards-review.png`](boards-review.png) combines
the behavior diagram and installed Release UI board. The two canonical board
renders and their editable sources remain separate below.

## Behavior board

- Editable source: [`behavior-board.dot`](behavior-board.dot)
- Rendered SVG: [`behavior-board.svg`](behavior-board.svg)
- Rendered PNG: [`behavior-board.png`](behavior-board.png)

The flow is derived from the v5 manifest/validator, registered composition,
selected-time wind track, renderer, draw roles, and final Release observation.
It shows the single leaf behind Middleground, cluster between planes, and dust
wisp in front of Foreground. Pack-provided plane and receiver resources stay
unchanged; cloud artwork and motion are outside the slice.

## UI board

- Editable vector source: [`ui-artwork-board.svg`](ui-artwork-board.svg)
- Rendered PNG: [`ui-artwork-board.png`](ui-artwork-board.png)
- Original matched captures: cycle artifact files
  [`installed-three-sprite-hourly-b.png`](../../test-artifacts/250-ox-obj2-bounded-wind-debris/installed-three-sprite-hourly-b.png)
  and [`installed-three-sprite-hourly-a.png`](../../test-artifacts/250-ox-obj2-bounded-wind-debris/installed-three-sprite-hourly-a.png)
- Scene-only crops: [`assets/installed-scene-1414.png`](assets/installed-scene-1414.png)
  and [`assets/installed-scene-1426.png`](assets/installed-scene-1426.png)

The board places the matched captures side by side. Both are from the same
Release process and active `[20:00Z,21:00Z)` pair, with speed 8.4 km/h from
86°, the same v5 content identity, and the same viewport. Each crop is the
exact Park scene bounds `[0,171][1440,2386]` from the full original screenshot;
the original PNGs, matching UI hierarchy XML, metadata sidecars, and scoped
trace remain separate in the test-artifact directory.

| Crop | Source screenshot | Crop SHA-256 |
| --- | --- | --- |
| `installed-scene-1414.png` | `installed-three-sprite-hourly-b.png` | `3025e8b3e7bcd3370df6f7cda28948d0b919acdef4b97699c7cf5930718cc461` |
| `installed-scene-1426.png` | `installed-three-sprite-hourly-a.png` | `cc2f3a87085a92b7da418efa67d4a803dd023e14880a3aaeb0cc0e1dc7400428` |

The two UI hierarchy files verify local selected times `2:14:20 PM CST` and
`2:26:25 PM CST`; the scoped trace records the corresponding instants with the
same pair bounds and displacement values. The trace rows omit location and
catalog identifiers by design; both captures retain the visible Chicago and
wind readouts.

## Source map

- [`ScenePackManifestDecoder.kt`](../../../app/src/main/java/com/oxygen/weather/timeline/data/scenepack/ScenePackManifestDecoder.kt) — v5 declaration, optional capability, exact 4/7 resource shapes, sprite bindings.
- [`ScenePackResourceValidator.kt`](../../../app/src/main/java/com/oxygen/weather/timeline/data/scenepack/ScenePackResourceValidator.kt) and [`ScenePackInstaller.kt`](../../../app/src/main/java/com/oxygen/weather/timeline/data/scenepack/ScenePackInstaller.kt) — RGBA resource validation, seven-reference persisted record, prior record compatibility.
- [`ApprovedWorldReleaseGateway.kt`](../../../app/src/main/java/com/oxygen/weather/timeline/data/scenepack/ApprovedWorldReleaseGateway.kt) — exact Release archive identity.
- [`SemanticScenePlan.kt`](../../../app/src/main/java/com/oxygen/weather/timeline/presentation/scene/SemanticScenePlan.kt) — supported selected-time wind pairing and integrated downwind displacement.
- [`WorldPackRuntimePolicy.kt`](../../../app/src/main/java/com/oxygen/weather/timeline/ui/WorldPackRuntimePolicy.kt), [`WorldPackCandidate.kt`](../../../app/src/main/java/com/oxygen/weather/timeline/ui/WorldPackCandidate.kt), and [`WorldPackCompositionAdapter.kt`](../../../app/src/main/java/com/oxygen/weather/timeline/ui/WorldPackCompositionAdapter.kt) — runtime admission, decode, and registered asset binding.
- [`WorldPackCompositionPolicy.kt`](../../../app/src/main/java/com/oxygen/weather/timeline/ui/WorldPackCompositionPolicy.kt), [`WindDebrisRenderer.kt`](../../../app/src/main/java/com/oxygen/weather/timeline/ui/WindDebrisRenderer.kt), and [`AtmosphericScene.kt`](../../../app/src/main/java/com/oxygen/weather/timeline/ui/AtmosphericScene.kt) — fixed three-band order, one instance per band, sizing, clipping, and the scoped Release trace.
- [Cycle evidence README](../../test-artifacts/250-ox-obj2-bounded-wind-debris/README.md) — fixture identity, resource measurements, exact verification commands, installed device details, trace rows, and limitations.

## Render commands

```sh
dot -Tsvg behavior-board.dot -o behavior-board.svg
dot -Tpng -Gdpi=144 behavior-board.dot -o behavior-board.png
rsvg-convert -o ui-artwork-board.png ui-artwork-board.svg
```
