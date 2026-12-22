# Active-window motion calculation record

**Installed catalog:** Phoenix `geonames:5308655`, `LIVE / forecast-28d`, source `open-meteo-forecast-api`, payload schema v6.

**Catalog as-of:** `2026-12-22T01:52:59.664260Z` UTC (2026-12-21 18:52:59 MST); **window:** `2026-12-07T07:00:00+00:00` to `2027-01-04T07:00:00+00:00` UTC (28 local dates, anchor `2026-12-21`).

**Expected support:** 672 hourly speed slots and 672 hourly direction slots. Non-null field values: 672 speed and 672 direction points. Paired within 3600 s: 672. Unpaired/missing expected points: speed 0, direction 0; calm pairs: 2; fallback intervals: 0.

**Finite work:** one scan of 672 support slots per wind field, followed by one chronological two-pointer pairing pass over 672 and 672 non-null points; 672 motion intervals stored (670 supported non-calm wind, 2 supported calm). The selected-time evaluator reads the prebuilt intervals.

**Active-window anchor:** `offset=(0,0,0)` at `2026-12-07T07:00:00+00:00`. Final unwrapped offsets at window end: `(-0.494061740949, -0.658748987932, -0.823436234916)` widths.

**Rate runs:** 663 consecutive identical-rate runs across 672 intervals. Every point-level interval and both unwrapped/wrapped endpoints are listed in [`active-window-motion.csv`](active-window-motion.csv).


All 672 hourly intervals and their point-by-point rates, accumulated unwrapped offsets, and wrapped endpoints are present in the CSV. The 663 distinct adjacent-rate runs include every rate change; the CSV is the complete record.

**Installed selected point:** `2026-12-22T07:00:00+00:00` UTC = Dec 22 12:00 AM MST, source speed `17.800000 km/h` from `2026-12-22T07:00:00+00:00`, wind-from `247.000°` from `2026-12-22T07:00:00+00:00`. Rates: `(0.014746487752, 0.01966198367, 0.024577479587)` widths/hour. The screenshot rounds this to SW 11 mph. The interval begins with unwrapped offsets `-0.251949889220, -0.335933185626, -0.419916482033` and ends one hour later at `-0.237203401467, -0.316271201956, -0.395339002445`.

**Wrap crossings:** 27 layer crossings. Each crossing is recorded exactly below; at each integer boundary, wrapped position is continuous modulo one width.

| Crossing UTC | Layer | Unwrapped boundary | Segment start → end | Wrapped start → end | Speed km/h | Wind-from ° |
|---|---:|---:|---:|---:|---:|---:|
| 2026-12-07T07:00:00+00:00 | L1 | 0 | 0.000000000000 → -0.003669785794 | 0.000000000000 → 0.996330214206 | 4.100000 | 96.000 |
| 2026-12-07T07:00:00+00:00 | L2 | 0 | 0.000000000000 → -0.004893047725 | 0.000000000000 → 0.995106952275 | 4.100000 | 96.000 |
| 2026-12-07T07:00:00+00:00 | L3 | 0 | 0.000000000000 → -0.006116309657 | 0.000000000000 → 0.993883690343 | 4.100000 | 96.000 |
| 2026-12-08T12:50:46.239312+00:00 | L1 | 0 | -0.001506143546 → 0.000273794342 | 0.998493856454 → 0.000273794342 | 6.400000 | 198.000 |
| 2026-12-08T12:50:46.239312+00:00 | L2 | 0 | -0.002008191395 → 0.000365059122 | 0.997991808605 → 0.000365059122 | 6.400000 | 198.000 |
| 2026-12-08T12:50:46.239312+00:00 | L3 | 0 | -0.002510239243 → 0.000456323903 | 0.997489760757 → 0.000456323903 | 6.400000 | 198.000 |
| 2026-12-11T09:25:40.390171+00:00 | L1 | 0 | 0.001972903258 → -0.002637910199 | 0.001972903258 → 0.997362089801 | 5.700000 | 116.000 |
| 2026-12-11T09:25:40.390171+00:00 | L2 | 0 | 0.002630537678 → -0.003517213599 | 0.002630537678 → 0.996482786401 | 5.700000 | 116.000 |
| 2026-12-11T09:25:40.390171+00:00 | L3 | 0 | 0.003288172097 → -0.004396516998 | 0.003288172097 → 0.995603483002 | 5.700000 | 116.000 |
| 2026-12-15T01:10:00.729411+00:00 | L1 | 0 | -0.000623392333 → 0.003112420089 | 0.999376607667 → 0.003112420089 | 5.500000 | 229.000 |
| 2026-12-15T01:10:00.729411+00:00 | L2 | 0 | -0.000831189777 → 0.004149893453 | 0.999168810223 → 0.004149893453 | 5.500000 | 229.000 |
| 2026-12-15T01:10:00.729411+00:00 | L3 | 0 | -0.001038987221 → 0.005187366816 | 0.998961012779 → 0.005187366816 | 5.500000 | 229.000 |
| 2026-12-15T07:38:06.874648+00:00 | L1 | 0 | 0.004399551976 → -0.002526226456 | 0.004399551976 → 0.997473773544 | 7.700000 | 92.000 |
| 2026-12-15T07:38:06.874648+00:00 | L2 | 0 | 0.005866069301 → -0.003368301941 | 0.005866069301 → 0.996631698059 | 7.700000 | 92.000 |
| 2026-12-15T07:38:06.874648+00:00 | L3 | 0 | 0.007332586626 → -0.004210377426 | 0.007332586626 → 0.995789622574 | 7.700000 | 92.000 |
| 2026-12-16T05:44:10.478909+00:00 | L1 | 0 | -0.001847157792 → 0.000661735234 | 0.998152842208 → 0.000661735234 | 2.900000 | 254.000 |
| 2026-12-16T05:44:10.478909+00:00 | L2 | 0 | -0.002462877056 → 0.000882313646 | 0.997537122944 → 0.000882313646 | 2.900000 | 254.000 |
| 2026-12-16T05:44:10.478909+00:00 | L3 | 0 | -0.003078596320 → 0.001102892057 | 0.996921403680 → 0.001102892057 | 2.900000 | 254.000 |
| 2026-12-16T07:12:52.512741+00:00 | L1 | 0 | 0.000576916539 → -0.002111582212 | 0.000576916539 → 0.997888417788 | 5.800000 | 149.000 |
| 2026-12-16T07:12:52.512741+00:00 | L2 | 0 | 0.000769222052 → -0.002815442949 | 0.000769222052 → 0.997184557051 | 5.800000 | 149.000 |
| 2026-12-16T07:12:52.512741+00:00 | L3 | 0 | 0.000961527565 → -0.003519303687 | 0.000961527565 → 0.996480696313 | 5.800000 | 149.000 |
| 2026-12-22T23:54:42.501965+00:00 | L1 | 0 | -0.018519107897 → 0.001791249610 | 0.981480892103 → 0.001791249610 | 24.900000 | 295.000 |
| 2026-12-22T23:54:42.501965+00:00 | L2 | 0 | -0.024692143863 → 0.002388332814 | 0.975307856137 → 0.002388332814 | 24.900000 | 295.000 |
| 2026-12-22T23:54:42.501965+00:00 | L3 | 0 | -0.030865179829 → 0.002985416017 | 0.969134820171 → 0.002985416017 | 24.900000 | 295.000 |
| 2026-12-26T17:33:14.166201+00:00 | L1 | 0 | 0.003783723204 → -0.003046902813 | 0.003783723204 → 0.996953097187 | 7.600000 | 87.000 |
| 2026-12-26T17:33:14.166201+00:00 | L2 | 0 | 0.005044964272 → -0.004062537085 | 0.005044964272 → 0.995937462915 | 7.600000 | 87.000 |
| 2026-12-26T17:33:14.166201+00:00 | L3 | 0 | 0.006306205340 → -0.005078171356 | 0.006306205340 → 0.994921828644 | 7.600000 | 87.000 |

## Gap/fallback transitions

This catalog has 0 fallback interval(s); no expected hourly wind pair is missing or stale in the captured window. Therefore there are no data-gap transition boundaries in this sample. The source-defined fallback path for partial, unsupported, stale-paired, or missing intervals remains documented in the behavior board and source contract.

## Evidence source and derivation

- Raw source is the installed debug app’s stored Phoenix live payload from `oxygen-time-lab-catalog.db`; extraction was read-only. The record contains no API credentials.
- The CSV enumerates every paired point interval and its rates, accumulated unwrapped positions, and wrapped endpoints.
- Pairing, speed mapping, role multipliers, cap, anchor, fallback rates, and modulo wrap follow `ParkCloudMotionTrack.create`, `windRates`, `integrate`, and `offsetsAt` in `SemanticScenePlan.kt`.
- The calculation is a source-derived evidence record, not an automated test.
