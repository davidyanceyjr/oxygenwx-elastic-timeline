# OX-SKY.1 behavior board

**Status:** Owner-approved Gate 2 behavior board (2026-12-24).

`behavior.dot` maps the implemented path in `SelectedTimeLighting.kt`, `FirstCityComposition.kt`, `UrbanParkComposition.kt`, and `AtmosphericScene.kt`. `SelectedTimeLightingProjection` remains the sole selected-time mode authority. It consumes the selected instant, complete sunrise/sunset events, and selected solar elevation. Its six meanings remain Night, dawn/blue hour, sunrise/warm morning, daylight, sunset/warm evening, and dusk/blue hour. It returns no frame for missing or incomplete solar events, missing elevation, or nonpositive daylight duration.

`SelectedTimeLightingFrame` carries the semantic mode and a separate `SelectedTimeSkyPalette`. The palette contains packed ARGB sky and horizon tints; each channel is bounded by its 8-bit representation. Existing projection constants, alpha calculations, and interpolation produce the values. Compatibility accessors keep the existing plane-grade and cloud consumers on the same values.

## Park draw ownership

The actual back-to-front order is `BACKGROUND` plane and selected-time plane grade, selected-time palette draw in that same `BACKGROUND` pass, `SKY_UNDERLAY` weather/local-clock gradient and independent rain wash, OX-ATM.6 haze, stars, Sun, Moon and Moonlight, three cloud layers, far precipitation, middle-ground plane, foreground plane and its lighting/shadows, emitters, near precipitation, then date, location, and readout surfaces.

The weather sky underlay is later and opaque. It covers the selected-time palette draw, as it did before this slice. The corrected implementation keeps the palette in that original pass and passes `frame.skyPalette` to the existing draw function. The palette values remain available to the existing plane-grade and cloud consumers. No visible over-base tint or second full-screen grade is added. Weather meaning, haze, celestial visibility, cloud rendering, plane lighting, and timeline mechanics remain separately owned.

If selected-time lighting is unavailable, the existing selected-time palette draw is omitted and the weather sky remains. If the weather sky decision is also unavailable, Park keeps `drawCityWorld(firstCity.treatment)`. The selected-time projection and palette are consumed only by the Park route; First City and other world routes are unchanged.

## Installed comparison

The Pixel 3 XL `HEAD` baseline and corrected candidate were captured on the same device and date for all six OX-134 instants. Matching hierarchy XML records confirm each selected instant and the same mural weather facts in each pair. Full-frame normalized mean absolute error ranged from 0.000377 to 0.000385; the top sky-region comparison ranged from 0 to 0.0000044. The small measured differences are visible in the paired UI board at `.codex/concepts/OX-SKY.1-sky-palette-ui-board/ui-artwork.png`.

The initial candidate that moved the palette above `SKY_UNDERLAY` visibly changed the sky and was superseded after the exact-state comparison. That draw-order change is not part of the corrected candidate. The older OX-134 captures remain a historical reference; the pre-change `HEAD` captures in the cycle evidence are the before state for this implementation comparison.

**Evidence:** `.codex/test-artifacts/234-ox-sky1-sky-palette/README.md` records both six-state capture sets, matching XML, metadata, commands, source review, and limits. Automated tests were not run.
