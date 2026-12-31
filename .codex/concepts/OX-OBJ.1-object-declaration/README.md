# OX-OBJ.1 board package

These boards describe the implemented v4 fixture-anchor seam and the actual Release UI. They are derived from the source and device evidence; the UI panel embeds the original matched captures at reduced display size.

## Behavior board

- Editable source: [`behavior-board.dot`](behavior-board.dot)
- Rendered SVG: [`behavior-board.svg`](behavior-board.svg)
- Rendered PNG: [`behavior-board.png`](behavior-board.png)

The flow shows both exact fixture generations, v4 structural constraints, the Release archive hash boundary, persisted restore, trusted identity binding, and the existing app-owned `WALL_SCONCE` path. It does not imply arbitrary pack or emitter support.

## UI board

- Editable vector source: [`ui-artwork-board.svg`](ui-artwork-board.svg)
- Rendered PNG: [`ui-artwork-board.png`](ui-artwork-board.png)

The two panels use byte-identical copies of original Pixel 3 XL Release captures with the same selected instant, weather, and viewport. Both images show the same scene composition; the fixture title differs. The originals and hierarchy metadata remain in [`Release evidence`](../../test-artifacts/ox-obj1-object-declaration/README.md). Image-copy SHA-256 values are recorded below.

| Board image | SHA-256 |
| --- | --- |
| `assets/release-v3-selected.png` | `f883d10bd82690e91160d75041c617718460bebca54a659896f522096220a942` |
| `assets/release-v4-selected.png` | `41d6e2941b23afc0e35203a94ffa27a94ad57966f3b9ba4e4876c7bcfbc3e8af` |

## Source map

- [`ScenePackManifestDecoder.kt`](../../../app/src/main/java/com/oxygen/weather/timeline/data/scenepack/ScenePackManifestDecoder.kt) — v4 tuple/capability dispatch, anchor entry count, ID syntax, and canvas bounds.
- [`ApprovedWorldReleaseGateway.kt`](../../../app/src/main/java/com/oxygen/weather/timeline/data/scenepack/ApprovedWorldReleaseGateway.kt) — exact v3/v4 archive allowlist and rejection before install.
- [`ScenePackInstaller.kt`](../../../app/src/main/java/com/oxygen/weather/timeline/data/scenepack/ScenePackInstaller.kt) — persisted resource verification and generation restore.
- [`WorldPackCompositionAdapter.kt`](../../../app/src/main/java/com/oxygen/weather/timeline/ui/WorldPackCompositionAdapter.kt) — exact fixture identity and registered anchor binding.
- [`AtmosphericScene.kt`](../../../app/src/main/java/com/oxygen/weather/timeline/ui/AtmosphericScene.kt) and [`UrbanParkArtificialEmitter.kt`](../../../app/src/main/java/com/oxygen/weather/timeline/presentation/scene/UrbanParkArtificialEmitter.kt) — existing emitter, masks, eligibility, anchor override, and draw pass.

## Render commands

```sh
dot -Tsvg behavior-board.dot -o behavior-board.svg
dot -Tpng -Gdpi=144 behavior-board.dot -o behavior-board.png
rsvg-convert -o ui-artwork-board.png ui-artwork-board.svg
```

The behavior board is code-derived. UI claims use the connected-device Release captures and their sidecar metadata, not mockups.
