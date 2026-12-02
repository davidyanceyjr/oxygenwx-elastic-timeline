# OX-124 behavior board contract

This board traces the catalog's selected-time wind facts to the Urban Park flag. The timeline selection remains authoritative. The catalog presentation supplies `view.wind` as a formatted speed label, `windDirectionDegrees` as the bearing, and `apparentTemperature` as the feels-like value. `UrbanParkWindBannerReading` maps the bearing to an eight-point compass abbreviation and keeps unsupported values unavailable.

The flag shows a small wind glyph near its top, then the compass direction with feels-like temperature in parentheses (for example, `NW (-34)`), then the speed and configured unit on its own line (for example, `7 mph`). It has no `WIND` heading. Both text lines are larger than the first installed iteration and remain registered to the cloth's perspective. The lower Urban Park fact row keeps precipitation and humidity, drops wind, and does not duplicate feels-like temperature. Other worlds retain their existing wind row.

The scene description exposes direction, feels-like value, and speed, and names unavailable values. The drawing consumes the selected view on recomposition, so an hourly scrub updates all three values. It does not independently convert units or synthesize missing weather values.

Code paths shown on the board: `CatalogTimeLabScreen.kt`, `UrbanParkWindBannerReading.kt`, `AtmosphericScene.kt`, and `CompassDirection.kt`.

Owner review status: pending. The board was authored after implementation under the owner-authorized reverse sequence; it is not an approval record.
