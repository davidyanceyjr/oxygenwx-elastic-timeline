# OX-SKY.2 installed UI comparison

**Evidence:** Pixel 3 XL (`8AKY0M32X`), Android 12, DEBUG app, Park at Killen, AL, Dec. 15, 2026. The screenshots are original connected-device captures at 1440×2960. Each has a matching selection/profile UI hierarchy XML and screenshot metadata JSON. Pair rows use the same recorded instant and weather facts; profile labels in XML distinguish default and alternate.

![Matched installed Park sky states](ui-artwork-board.png)

| State | Reference instant | Selected recorded instant | Default | Alternate |
| --- | --- | --- | --- | --- |
| Daylight | 11:58:19 AM CST | 12:04:00 PM CST (+5m41s) | [capture](captures/daylight-default.png) · [UI XML](captures/daylight-default.xml) | [capture](captures/daylight-alternate.png) · [UI XML](captures/daylight-alternate.xml) |
| Dusk / blue hour | 5:38:09 PM CST | 5:33:08 PM CST (−4m59s) | [capture](captures/dusk-bluehour-default.png) · [UI XML](captures/dusk-bluehour-default.xml) | [capture](captures/dusk-bluehour-alternate.png) · [UI XML](captures/dusk-bluehour-alternate.xml) |
| Night | 10:44:19 PM CST | 10:47:19 PM CST (+3m00s) | [capture](captures/night-default.png) · [UI XML](captures/night-default.xml) | [capture](captures/night-alternate.png) · [UI XML](captures/night-alternate.xml) |

## Review notes

All three pairs show sky variation while retaining their paired selected instant, profile-specific label, weather condition, temperature, precipitation, apparent temperature, and wind values. Full-frame normalized mean absolute differences between default and alternate are 0.016781 (daylight), 0.00588252 (dusk), and 0.0203142 (night). These values describe image differences; they are not a perceptual score.

The default captures were compared with the accepted OX-SKY.1 screenshots. Small capture differences remain, especially for pairs with a few minutes of offset and dynamic scene content. The comparison supports preservation of the default appearance but does not claim pixel identity at an identical instant because the instants differ within the owner-approved tolerance.

The timeline browser exposes recorded forecast instants at its existing row/tap resolution. The selected instant is therefore not rounded to the exact OX-SKY.1 target. At dusk, an in-window 5:40:37 PM attempt was not used because it crossed the visual mode boundary; the 5:33:08 PM evidence is within tolerance and stays in the intended dusk/blue-hour period. The app hierarchy confirms the selected time and weather facts; semantic mode is not directly exposed by that hierarchy, so the mode characterization is based on the selected time, source projection boundary, and rendered state.

The board montage is a resized derivative. Original PNG, JSON, and XML files remain separately available under `captures/`. Screenshot metadata's `state_verification` field says not independently verified; independent state evidence is the matching XML, not the screenshot request description.
