# Behavior contract: Urban Park scene-wide lighting

## Scope

The selected-time lighting applies only to the shown `CatalogUrbanParkScene` in `AtmosphericScene.kt`. It uses the scene's existing selected-time lighting frame, Moon cue, and lunar illumination value. It does not change weather facts, solar or lunar calculations, forecast data, scene selection, Moon artwork, cloud rendering, or layer order.

## Visible behavior

- Selected-time sky and horizon treatment continues through the background, middle distance, and foreground planes.
- At dusk and night, a smooth, full-scene darkness gradient makes the distant city read as a silhouette and dims the field, mural, path, sign, lamp, and banner. Darkness increases gradually toward the foreground. Its maximum remains translucent so the scene layout and objects stay visible, without object-shaped shadows or hard edges.
- No synthetic city or window lights are drawn.
- On a night when the Moon cue is visible, its illuminated fraction and height reduce the darkness veil; a higher, more illuminated Moon retreats the veil further. Broad diffuse Moonlight follows the same phase and position, without a cast shadow. A visible Moon therefore does not use the moonless maximum darkness.
- Existing star positions add a very faint, diffuse night fill. Their locations influence where that fill originates; it does not produce point-like hard shadows.
- Cloud cover is outside this slice. Existing cloud art is unchanged and is not an input to the new lighting effects.
- Daylight remains free of the night veil and added celestial ambient fill. Existing weather, Moon, and sky artwork remains present.

## Source map

- `app/src/main/java/com/oxygen/weather/timeline/ui/AtmosphericScene.kt`: scene draw order, per-plane selected-time tint, soft night falloff, Moonlight and starlight ambient gradients.
- `app/src/main/java/com/oxygen/weather/timeline/presentation/scene/SelectedTimeLighting.kt`: selected-time solar projection and sky/horizon tint frames.

## Evidence boundaries

The connected Pixel 3 XL captures show the pre-change Dec 16 9:13 PM scene and the final installed build at Dec 16 3:30 PM and 7:12 PM. The clear-night capture shows a visible Moon, a soft capped veil, a city silhouette, and the scene layout through the foreground. A full/high-illumination Moon state was not captured, so phase and height scaling beyond this visible partial-Moon state remain source-reviewed rather than visually verified across phases. The Moon disk's own apparent brightness remains unchanged; the separate root draft `MOON_ASSET_ILLUMINATION_FUTURE_SLICE_PLAN.md` records that future issue. Cloud-cover modulation was excluded from this slice. No automated tests were run.
