# Tower location and date placement

Experimental implementation board for moving the existing Urban Park information fixtures from the wooden kiosk to the tower's black panel.

## Behavior and code

- `UrbanParkLocationSign` supplies the selected location label and current local clock.
- `UrbanParkDateSign` supplies the weekday and month/date for the selected forecast instant.
- `UrbanParkLocationSurface` and `UrbanParkDateSignSurface` define four vertically ordered rows on one tower-panel face.
- `CatalogUrbanParkScene` paints the values above the Foreground plane. The location action target is projected from the relocated location row geometry.
- The underlying three image planes, weather presentation, selection mechanics, and timeline are unchanged.

See `EXP-2026-12-tower-location-behavior.dot` and `EXP-2026-12-tower-location-ui-artwork.svg`.

## Visual acceptance evidence

The final board uses the installed Pixel 3 XL capture. It shows location → current local time → weekday → month/date on the tower and the wooden kiosk panel without those four overlays.
