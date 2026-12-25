# OX-WORLD.1 UI artwork board

![Rendered matched installed Park captures](ui-artwork-board.png)

The [editable SVG board](ui-artwork-board.svg) arranges four original, unretouched Pixel 3 XL screenshots. Full-resolution originals and their matching [screenshot metadata and UI hierarchies](captures/) remain separate. The screenshots are from the installed published `90b0fe8` baseline and the built OX-WORLD.1 candidate, both in the default Park sky profile.

| Source-valid state | Baseline | Candidate | Matching evidence |
| --- | --- | --- | --- |
| Phoenix Sunny, Dec 18 2026, 10:07:55 AM MST | [PNG](captures/sun-baseline.png) | [PNG](captures/sun-candidate.png) | [Baseline XML](captures/sun-baseline.xml) · [Candidate XML](captures/sun-candidate.xml) · [metadata](captures/sun-baseline.json) / [metadata](captures/sun-candidate.json) |
| Phoenix Clear night, Dec 17 2026, 7:02:13 PM MST; eligible bright Moon | [PNG](captures/moon-baseline.png) | [PNG](captures/moon-candidate.png) | [Baseline XML](captures/moon-baseline.xml) · [Candidate XML](captures/moon-candidate.xml) · [metadata](captures/moon-baseline.json) / [metadata](captures/moon-candidate.json) |

Every hierarchy confirms the selected instant, Phoenix location, condition, mural values, and scene Canvas content node bounds `[0,171][1440,2386]`. [`CatalogUrbanParkScene`](../../../app/src/main/java/com/oxygen/weather/timeline/ui/AtmosphericScene.kt) tags that Canvas `catalogWindBanner`; the tag is not exported as a hierarchy resource ID, so the unique content-description node supplies the measured bounds. The Canvas viewport is 1440×2215 within each 1440×2960 full-device screenshot.

The pairs visibly retain the same skyline and horizon crop, source alpha edge placement, Sun/Moon cues, kiosk, wall reader, banner, foreground walkway, and pass order. The known OX-115 tower-label placement remains in its accepted position. No scene artwork, anchor, or drawing-owner source changed in this slice. Canvas-only normalized MAE from `magick compare -metric MAE` is `2.97228e-7` for Sunny and `2.93509e-6` for Moon; this is a close installed match, not a claim that every pixel is identical. The status bar clock differs between full screenshots and is outside the measured Canvas.

Colored circles on the board are annotations over the previews, projected from the source geometry centers listed in the [registration table](source-registration-table.md): kiosk `(.686,.598)`, wall face `(.220,.527)`, and banner `(.844,.371)`. They are not edits to the original capture PNGs or measurements inferred from pixels.
