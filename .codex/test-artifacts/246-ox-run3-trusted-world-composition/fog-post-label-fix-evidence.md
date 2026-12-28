# Corrected FOG comparison evidence

This pair uses the same installed `25bb7fe4…` APK and the stored Chicago
REPLAY throughout both views. The paired screenshots have matching Park
landmarks, sky, fog veil, reading, wind treatment, and timeline selection.
The proof-choice header and device status clock differ. The original PNGs and
hierarchies are retained without crops.

## Catalog and reading

- Saved place: Chicago; location ID `geonames:4887398`; coordinates `41.85003, -87.65005`; time zone `America/Chicago`.
- Catalog namespace/origin: REPLAY, captured from SIMULATED.
- Dataset and recording ID: `sg11-visibility-wind-typed-v2`.
- As-of: `2026-10-28T12:00:00Z`.
- Stored payload: 571,873 bytes; SHA-256 `adab57aaf3d14e6616e70d94471089272400171f098e461868d3b61d2c765308`.
- Selected instant and supplied FOG sample: `2026-10-28T14:00:00Z` (09:00 CDT), event source code 45.
- Supplied point facts at the selected sample: 9.0 °C (48 °F rendered), apparent temperature unavailable, precipitation chance 25%, cloud cover 40%, wind 0 km/h with direction unavailable, visibility 0.3 km.
- Both `run3-resolved` records report `placeName=Chicago` and `placeDisplayLabel=Chicago, IL`. They keep the same location, REPLAY dataset, as-of, payload-derived facts, and selected instant.
- Both report the same fog treatment: `eventIds=[FOG]`, `ridgeBlend=0.299856`, visibility `0.3/SUPPLIED` from `2026-10-28T14:00:00Z`.

## Composition evidence

- Internal reference: app resource fixture `app-resources:urban-park-three-plane-fixture`.
- Installed candidate: `registered-park-fixture-v3`, version `run2-device-proof-v1`, content identity `sha256:afafd444b9393f118ee60ee9505fff8ef95ccc022dbb430b53fa521f4a68f50e`.
- Both report a 1440 × 2733 Canvas, source grid 887 × 1774, center-crop offset `(0, -73)`, destination size 1440 × 2880, receiver bounds `(298,1208,698,1773)`, and the same ordered roles: `BACKGROUND > WEATHER_SKY > FOG_HAZE > STARS > MOON > MIDDLEGROUND > FOREGROUND`.
- The candidate log records publication and a draw with one retained loader slot and 25,176,608 decoded bytes. This is the existing loader accounting value, not a process-memory measurement.

## Captures

- [Internal reference PNG](captures/fog-reference-portrait.png), [hierarchy](captures/fog-reference-portrait.xml), and [capture metadata](captures/fog-reference-portrait.json).
- [Installed candidate PNG](captures/fog-candidate-portrait.png), [hierarchy](captures/fog-candidate-portrait.xml), and [capture metadata](captures/fog-candidate-portrait.json).
- [Filtered device trace](fog-post-label-fix-device-logcat.log).
- [Prior catalog payload identity record](catalog-payload-identities.log) binds the stored payload hash and facts.

Canvas dimensions come from the installed `run3-canvas-bounds` observation;
the screenshot dimensions in the capture metadata include the system bars.
