# OX-SKY.2 behavior and ownership board

![Selected-time sky composition flow](behavior-board.png)

## Behavior

The existing timeline sets the selected recorded forecast instant. `CatalogTimeLabScreen` continues to build the selected-time `FirstCityComposition`. In DEBUG, a Park-only control selects either the default path or one fixed alternate sky pair. The alternate pair is passed separately into `CatalogUrbanParkScene`; it does not replace `FirstCityComposition.selectedTimeLighting`.

Within `SKY_UNDERLAY`, the weather sky is drawn first. The alternate `drawSelectedTimeLighting` call follows only when the optional palette and selected-time lighting frame are both present. Rain wash remains after that call. If `firstCity.sky` is missing, the existing `drawCityWorld(firstCity.treatment)` fallback runs. With the default profile or missing selected-time frame, no new overlay is drawn.

## Input and owner contract

| Input / output | Actual owner and use | Alternate profile effect |
| --- | --- | --- |
| Selected instant and six-mode projection | `SelectedTimeLightingProjection` → `FirstCityComposition.selectedTimeLighting` | None; the existing frame remains unchanged. |
| Weather sky and weather facts | `firstCity.sky`, weather decision, wall reader | None. The underlay first draws the same weather sky. |
| Sky and horizon appearance | `SelectedTimeSkyPalette` | Only the additional Park underlay draw receives `skyTint=0x663D638E`, `horizonTint=0x66C28368`. |
| Receiver plane grades | Existing selected-time frame → plane grade path | None; alternate argument is not passed to the plane composition. |
| Cloud tint and celestial positions | Existing frame and composition owners | None. |
| Ambient intensity | Existing weather decision environmental-lighting state | None. |
| Text and mural | Existing Park readable surfaces | None. Installed XML preserves the same selected instant and facts in each profile pair. |

`SelectedTimeSkyPalette.skyTint` and `horizonTint` are the two finite packed-ARGB appearance fields demonstrated here as possible later PACK.1 candidates. This DEBUG fixture adds no external schema, persistence, activation, or mandatory capability.

## Back-to-front ordering

The Park layer list remains sorted by `UrbanParkLayer.backToFrontPosition`. The alternate draw is inside `SKY_UNDERLAY`, after the weather sky base and before its rain wash. The established later `FOG_HAZE`, stars, Sun/Moon, cloud layers, planes, and readable surfaces retain their owners. The change adds no renderer or haze pass. See the source-linked ordering and fallback in `AtmosphericScene.kt` and `UrbanParkComposition.kt`.

## Installed sequence evidence

Matched profile pairs use the same recorded selected instant and the same UI facts. Reverse-selection XMLs record the 5:33 PM dusk and 10:47 PM night states after reverse scrubbing with alternate active. Toggle XMLs record default then alternate at dusk. The Living Urban Park XML and return capture record the world switch and Park return; Park returned at 5:33:08 PM with alternate active. The UI tree identifies profile text and timeline instant; the screenshot tool metadata alone is not treated as state verification.

The event instants are within the owner's accepted ±15-minute window, not exact OX-SKY.1 instants. Dusk uses 5:33:08 PM CST, 4m59s before the 5:38:09 PM reference, to stay on the same side of the Dusk Blue Hour/Night threshold. A 5:40:37 PM attempt was within the time window but appeared to cross the mode boundary; it is retained as exploratory evidence and is not the selected dusk pair.

## Sources

- DEBUG profile control and Park handoff: `app/src/main/java/com/oxygen/weather/timeline/ui/CatalogTimeLabScreen.kt`
- Underlay rendering and fallback: `app/src/main/java/com/oxygen/weather/timeline/ui/AtmosphericScene.kt`
- Selected-time projection and mode boundaries: `app/src/main/java/com/oxygen/weather/timeline/presentation/scene/SelectedTimeLighting.kt`
- Layer membership and ordering: `app/src/main/java/com/oxygen/weather/timeline/presentation/scene/UrbanParkComposition.kt`
- Installed captures and limits: [`README.md`](README.md) and [`ui-artwork-board.md`](ui-artwork-board.md)

Editable diagram source: [`behavior-board.dot`](behavior-board.dot); SVG and PNG are rendered from it.
