# POP readability adjustment — behavior board notes

## Scope

This is a visual follow-up to completed OX-129. The nullable population field and its selected-location propagation already exist. This change makes the existing optional `POP: <integer>` line more readable and centered on the Urban Park sign's upper foreground face.

## Approved implementation facts

- When the selected location has population, show its supplied integer above “Welcome To.”
- When it is absent, omit the line; do not invent a value.
- Center the text within its projected region, keep it within the foreground sign face, and let the scene's foreground-plane projection provide the sign perspective.
- The POP style uses 32 / 18 source-pixel maximum/minimum sizes and `.82` horizontal glyph scaling. Its text region is centered and remains inside the widened upper-face quadrilateral.
- Preserve “Welcome To,” city, and administrative-area text positions and content.
- No changes to geocoding, persistence, selected-location updates, forecast selection, weather facts, date/time, location-selection flow, or other themes.

## Code and verification reference

- `app/src/main/java/com/oxygen/weather/timeline/presentation/scene/UrbanParkLocationSurface.kt` — widened the upper POP face and centered text region.
- `app/src/main/java/com/oxygen/weather/timeline/ui/AtmosphericScene.kt` — increased POP text sizing and retained condensed bold text.
- `app/src/test/java/com/oxygen/weather/timeline/presentation/scene/UrbanParkLocationSignTest.kt` — checks centered region, face containment, width, and perspective slope.
- Focused `UrbanParkLocationSignTest`: 6 passed, 0 failed.
- Pixel 3 XL before and after screenshots are included in this package. The after image shows Chicago's returned population `2664452`; this is device data, not an app constant.

## Review boundary

This board covers the implementation's optional-value behavior and visual geometry only. It does not reopen or replace OX-129's approved data, storage, migration, or selection-flow scope. No broader system, RTL, TalkBack, or accessibility acceptance is claimed.
