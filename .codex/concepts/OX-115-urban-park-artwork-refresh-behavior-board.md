# OX-115 Behavior Board

## Outcome

Replace exactly the three Urban Park scene-plane images with the latest supplied PNGs. Keep the existing drawable names, image bytes, plane order, shared viewport transform, overlay geometry, and scene behavior. The owner accepts the visible tower-label misregistration for separate label work; OX-115 does not realign that label.

## Exact mapping

| Supplied PNG | Existing runtime drawable |
| --- | --- |
| `design_draft/Background-Layer.png` | `urban_park_background.png` |
| `design_draft/MiddleGround-Layer.png` | `urban_park_middleground.png` |
| `design_draft/Foreground-Layer.png` | `urban_park_foreground.png` |

All supplied PNGs are 887×1774 RGBA. Preserve their bytes and transparency. `ScenePlaneStack.centerCropTransform` continues to calculate one shared destination from Background and draw all three planes into it. The board's viewport preview illustrates a centered crop; the active device viewport determines the installed crop.

## Existing composition and behavior

Back to front, retain: weather-sky underlay through transparent Background pixels; Background; stars, selected-time Sun/Moon, and current weather-event clouds; Middleground; the existing selected-location inscription pass; Foreground and its hanging banner; selected-time weather reader on the wall; existing precipitation pass. The replacement artwork places the tower away from that fixed inscription, so the resulting label misregistration is explicitly deferred by the owner to separate label work. OX-115 preserves the current label data and geometry without claiming tower-label registration. The authoritative selected instant, forecast facts, timeline, and all data/visual decisions keep their current paths.

## Scope boundary

Only the three runtime image contents change. Do not edit the supplied artwork or change resource identity, shared transform, renderer, overlay geometry, any other world, weather/celestial interpretation, or timeline behavior. The owner has accepted the observed tower-label misregistration for separate label work; it is excluded from this slice's exit.

## Exit evidence

Confirm each source/runtime pair is byte-identical. On the installed Urban Park scene, inspect the new crop, transparency, plane registration, wall reader, and banner in Sun-visible, supported Moon-visible, cloud/banner-overlap, and precipitation states. Observe a focused selected-time scrub and confirm the reader and timeline remain tied to the authoritative selected instant. Record the owner-deferred tower-label misregistration without changing its geometry or treating it as an OX-115 failure. The replacement board and its crop preview are design inputs; they do not satisfy installed acceptance.

## Constraints from completed work

- OX-114 established the three drawable names, shared transform, and installed overlay baseline.
- OX-110 established Urban Park's cloud and banner depth.
- OX-111E and OX-112 established the tower inscription and wall reader.

These completed outcomes constrain OX-115; their board approvals do not approve this new artwork package.
