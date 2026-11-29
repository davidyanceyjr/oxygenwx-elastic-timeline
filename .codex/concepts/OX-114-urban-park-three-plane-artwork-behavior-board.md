# OX-114 Behavior Board

This board defines one Urban Park artwork outcome.

## Scope

Replace the three Urban Park image inputs under their existing runtime drawable names with the supplied alpha PNGs:

- `Background-Layer-Alpha.png` → `urban_park_background`
- `Middle-Ground-Layer-Alpha.png` → `urban_park_middleground`
- `Foreground-Layer-Alpha.png` → `urban_park_foreground`

All three supplied files are 1024×1535 RGBA, so they share one source size and aspect ratio. Current runtime planes are 1024×1536. `CatalogUrbanParkScene` loads them together; `ScenePlaneStack.centerCropTransform` calculates one viewport destination from Background, and every plane draws into that same destination while retaining its source alpha. The replacement source is one pixel shorter than the current runtime art, so installed acceptance must confirm the viewport crop and registered overlays.

## Existing order and preserved behavior

Back to front, keep the existing Park composition:

1. Weather-sky underlay, visible through transparent Background pixels.
2. Background plane.
3. Stars, selected-time Sun, supported Moon, and active selected-event cloud layers.
4. Middleground plane.
5. Selected-location inscription painted onto the Middleground tower.
6. Foreground plane, including the supplied hanging banner.
7. Selected-time weather reader painted on the Foreground wall.
8. Existing selected-time precipitation pass.

Only the three Park plane images are replacement inputs. Weather decisions, source-time and carry meaning, celestial cues, cloud and precipitation behavior, location selection, mural values, forecast semantics, timeline behavior, and other worlds remain owned by their existing paths. The dynamic location value remains registered to the tower; the dynamic weather icon, description, and Current Temp remain registered to the wall and update from the authoritative selected instant.

## Foreground banner rule

The current `drawUrbanParkBannerForeground` helper redraws a fixed source-space polygon from the Background image after the Foreground plane. OX-110 introduced it because the previous banner pixels lived in Background and needed to sit above the cloud pass. The supplied artwork carries the banner in Foreground. The new Background is mostly transparent inside the old mask, with sparse opaque pixels near its lower edge. Any opaque Background pixels inside the mask are still drawn above Foreground, so the installed composition must confirm whether they visibly interfere with the banner.

Preserve the supplied Foreground banner above clouds. Adapt or bypass only the legacy Background redraw if installed review shows that its sparse opaque pixels visibly interfere. Keep the broader Urban Park layer order and cloud behavior unchanged.

## Acceptance boundary

Installed review must show retained alpha, no unintended seams or crop, aligned plane landmarks under the shared transform, the location inscription on the Middleground tower, the selected-time reader on the Foreground wall, and the supplied banner still visible above clouds. Review a Sun-visible state, a supported Moon-visible state, and one focused selected-time scrub that updates the mural. A build or board render does not replace these installed captures. Automated tests, RTL, TalkBack, and broad system/environment matrices are outside this slice.

## Source constraints

- OX-99 established the Urban Park image planes, shared viewport transform, static artwork, and separate selected-time celestial cues.
- OX-110 established the current weather-sky/Background/celestial/cloud/Middleground/Foreground/banner composition and shared center crop.
- OX-111E established the Middleground tower location surface.
- OX-112 established the selected-time Foreground wall reader.
- `AtmosphericScene.kt`, `ScenePlaneStack.kt`, `UrbanParkLocationSurface.kt`, `UrbanParkWallReader.kt`, and `UrbanParkComposition.kt` show the current implementation boundary.

## Scope boundary

This board covers only the three Urban Park plane resources, their shared composition, existing dynamic passes, and the stated banner redraw rule.
