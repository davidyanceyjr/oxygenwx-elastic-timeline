# OX-LS.4 — Installed Urban Park lunar states

**Revised Gate 2 evidence candidate:** Original Pixel 3 XL captures from the installed OX-LS.4 debug build.

**Device:** Pixel 3 XL (`8AKY0M32X`), Android 12 · **Location:** Phoenix, AZ · **Resolution:** 1440 × 2960.

The board compares captured high/bright clear night, low/weak clear night, cloudy night, and daylight with the Moon above the horizon. Additional captures cover near-new daylight, a bright Moon below the horizon, and earlier/return selected-time scrub states. Paired accessibility hierarchies confirm each recorded selected time, location, and displayed condition. Visual review finds the captured night scenes coherent and night-like, with no obvious broad wash or artifact at screenshot scale; the added surface response is too subtle to isolate from these full-scene images.

Lunar azimuth, elevation, illumination, and normalized receiver responses, plus supported cloud facts, are source-derived and recorded in the [cycle evidence README](../../test-artifacts/220-oxls4-directional-lunar-illumination/README.md); they are not displayed by the installed hierarchy. The response calculations establish the planned high/bright versus low/weak ordering and the supported cloud multiplier without claiming screenshot luminance. The near-new capture is in daylight and does not isolate the night cutoff; source review establishes that branch. Pixel-difference clipping and a matched OX-LUN.10 baseline are not required by the revised plan. Source review covers the shared mask/alpha operation and continuous response mapping; the selected scrub captures are checkpoints, not frame-by-frame proof.

The editable comparison is [ui-artwork-board.svg](ui-artwork-board.svg), with the rendered [ui-artwork-board.png](ui-artwork-board.png). Original full-resolution captures and hierarchy XML remain separate and unchanged in the cycle evidence directory. This package follows the revised Gate 1 evidence criteria approved on 2026-12-18 and is pending refreshed Gate 2 owner approval.
