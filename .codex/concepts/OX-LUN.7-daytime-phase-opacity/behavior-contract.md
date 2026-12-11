# OX-LUN.7 behavior contract — phase-aware daytime Moon opacity

## Approved scope proposal

In Urban Park, reduce the daytime Moon body opacity from 35% to a phase-aware
range of 5–15%. Map calculated illuminated fraction `f` linearly with
`alpha = 0.05 + 0.10 × clamp(f, 0, 1)`. A thin crescent is near 5%; a fuller
phase approaches 15%. The existing lunar image remains responsible for the
phase shape. This alpha is visual art direction, not a claim about measured
daylight visibility.

## Preserved behavior

- Non-daytime Moon body alpha remains 100%.
- Existing non-daytime glow and New Moon glow cutoff remain unchanged.
- Lunar astronomy, selected-time authority, position, apparent size, cloud
  occlusion, and layer order remain unchanged.
- First City and every non-Urban-Park renderer remain unchanged.
- Missing or non-finite illumination falls to the faint end of the daytime
  range; valid fractions are clamped to `[0, 1]`.

## Review states

| Illuminated fraction | Day body alpha |
| ---: | ---: |
| 0% | 5% |
| 4.7% | 5.47% |
| 50% | 10% |
| 100% | 15% |

The installed before and after captures are from the connected Pixel 3 XL and
are indexed in `.codex/test-artifacts/OX-LUN.7-daytime-phase-opacity/README.md`.
