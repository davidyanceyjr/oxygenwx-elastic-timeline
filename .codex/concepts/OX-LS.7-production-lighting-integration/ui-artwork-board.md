# OX-LS.7 — Installed Urban Park lighting comparison

**Gate 2 approved** · Cycle `223-oxls7-production-lighting-integration` · Owner approval 2026-12-20 · Package SHA-256 `5253b8da5fdab5117df4162269d0dc98f54de2e2fe1a12663186895123834a12`

The board embeds small, full-frame previews downscaled from three previously collected exact-anchor baseline/candidate pairs from the Pixel 3 XL debug app. No screenshot was cropped, retouched, or captured for this board. The full-resolution PNGs, accessibility hierarchies, and metadata remain unchanged in the [cycle evidence directory](../../test-artifacts/223-oxls7-production-lighting-integration/README.md).

| State | Installed observation |
|---|---|
| Phoenix clear day, Dec 18 2026, 10:07:55 AM MST | Sunny, 0% precipitation. Baseline and candidate appear nearly identical; painted data remain readable. |
| Chicago cloudy day, Dec 17 2026, 10:19:01 AM CST | Cloudy/overcast, 31% precipitation. The overall scene remains near baseline; painted date/location data remain legible. |
| Phoenix bright Moon, Dec 17 2026, 7:02:13 PM MST | Clear night; Moon elevation +61.81°, illuminated fraction 0.58651. The candidate is substantially brighter overall after the two broad Park treatments were removed, remains visibly nocturnal, and retains visible Moon/cloud ordering, a visible lamp, and readable painted data. A natural caster silhouette is not clearly distinguishable at full-screen scale. |

All comparisons use the same device and debug variant. Baseline APK SHA-256 begins `f77d12caead9`; candidate APK SHA-256 begins `6f1bb6daa5f6`. The screenshots include status-bar and timeline content; no pixel-difference metric is used as an acceptance threshold.

Source files for the board:

- Clear day: baseline [PNG](../../test-artifacts/223-oxls7-production-lighting-integration/clear-day-baseline.png), [metadata](../../test-artifacts/223-oxls7-production-lighting-integration/clear-day-baseline-metadata.json), [UI hierarchy](../../test-artifacts/223-oxls7-production-lighting-integration/clear-day-baseline-ui.xml); candidate [PNG](../../test-artifacts/223-oxls7-production-lighting-integration/clear-day-candidate.png), [metadata](../../test-artifacts/223-oxls7-production-lighting-integration/clear-day-candidate-metadata.json), [UI hierarchy](../../test-artifacts/223-oxls7-production-lighting-integration/clear-day-candidate-ui.xml).
- Cloudy day: baseline [PNG](../../test-artifacts/223-oxls7-production-lighting-integration/cloudy-day-baseline.png), [metadata](../../test-artifacts/223-oxls7-production-lighting-integration/cloudy-day-baseline-metadata.json), [UI hierarchy](../../test-artifacts/223-oxls7-production-lighting-integration/cloudy-day-baseline-ui.xml); candidate [PNG](../../test-artifacts/223-oxls7-production-lighting-integration/cloudy-day-candidate.png), [metadata](../../test-artifacts/223-oxls7-production-lighting-integration/cloudy-day-candidate-metadata.json), [UI hierarchy](../../test-artifacts/223-oxls7-production-lighting-integration/cloudy-day-candidate-ui.xml).
- Bright Moon: baseline [PNG](../../test-artifacts/223-oxls7-production-lighting-integration/bright-moon-baseline.png), [metadata](../../test-artifacts/223-oxls7-production-lighting-integration/bright-moon-baseline-metadata.json), [UI hierarchy](../../test-artifacts/223-oxls7-production-lighting-integration/bright-moon-baseline-ui.xml); candidate [PNG](../../test-artifacts/223-oxls7-production-lighting-integration/bright-moon-candidate.png), [metadata](../../test-artifacts/223-oxls7-production-lighting-integration/bright-moon-candidate-metadata.json), [UI hierarchy](../../test-artifacts/223-oxls7-production-lighting-integration/bright-moon-candidate-ui.xml).

This board is qualitative documentation evidence. It does not establish performance, broad device behavior, or every lighting state. No device or performance testing is required by the owner-approved OX-LS.7 plan. The editable [SVG board](ui-artwork-board.svg) and [rendered PNG board](ui-artwork-board.png) were approved by the owner in the Gate 2 package identified above.
