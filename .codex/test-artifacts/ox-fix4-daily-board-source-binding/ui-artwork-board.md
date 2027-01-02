# OX-FIX.4 UI artwork board

![Source-derived existing daily surfaces](ui-artwork-board.png)

Editable source and vector render: [`ui-artwork-board.svg`](ui-artwork-board.svg); raster render: [`ui-artwork-board.png`](ui-artwork-board.png).

This is a source-derived schematic of the existing daily timeline and daily forecast browser, based on `CatalogTimelinePresentation.kt` and `CatalogTimeLabScreen.kt`. It is not an installed screenshot. The timeline draws a `HI` value under each date; the daily forecast browser's details include both high and low. The OX-FIX.4 change supplies those existing surfaces from the daily binding result and does not add visible sun/moon rows.

The schematic example values come from the Los Angeles test case: provider highs of `7 °C` and `18 °C`, lows of `0 °C` and `4 °C`, shown as the existing imperial display values `45°`, `64°`, `32°F`, and `39°F`. The optional symbol position is explicitly marked as source-dependent. These values illustrate formatting only; they are synthetic test inputs, not installed observations or values from the archived Chicago response.

The December 30 installed baseline shows the Urban Park hourly scene and does not show the daily scale or daily forecast dialog. No matched installed daily-mode capture is available, so the board makes no installed UI acceptance claim. Historical board-format references: commit `0ec8af9` (2026-12-26), with source/render examples in `66d0ac2` and `6365d51` (2026-12-26).
