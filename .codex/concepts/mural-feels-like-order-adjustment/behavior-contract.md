# Feels Like mural order and placement · behavior board

## Implemented behavior for review

The Urban Park wall reader paints the fixed `Feels Like` label before its selected-time apparent-temperature value. The two paths remain on one line and share the existing wall projection, clip, and painted surface treatment.

The label keeps its existing relative placement, shifted left by one wall brick width: the reader's local wall width is 760 units, divided into five bricks, so the shift is 152 local units. The temperature path starts 18 local units after the transformed label's measured right bound. The value remains larger than the label.

## Preserved behavior and boundaries

- The displayed value remains the existing selected-time `apparentTemperature` presentation string. No new calculation, conversion, or plausibility filter is added.
- Timeline selection remains authoritative for this weather value.
- Accessible reading text, missing-value fallback, current temperature, weather symbol, description, and other scene content are unchanged.
- This adjustment changes only the label/value order and horizontal placement in the mural reader.

## Review evidence

- Before: `.codex/test-artifacts/feels-like-mural-experiment/pixel-before-order-adjustment.png` — connected Pixel 3 XL, captured before this adjustment; visible order is `39° Feels Like`.
- After: `.codex/test-artifacts/feels-like-mural-experiment/pixel-after-order-adjustment.png` — same device after installation; visible order is `Feels Like 41°`, shifted left by one brick width.
- The captures show different selected-time values and are evidence of their respective installed states, not a scrub transition.

## Approval status

The owner approved the implementation stage before board preparation on 2026-12-10. This board package documents that implementation and is pending separate owner review. It does not authorize commit or push.
