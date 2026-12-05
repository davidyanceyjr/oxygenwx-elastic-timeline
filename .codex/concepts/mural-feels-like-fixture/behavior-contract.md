# Urban Park mural Feels Like experiment · behavior board

## Implemented contract for review

The mural reader continues to use the selected-time typed forecast presentation. It keeps the existing current temperature, weather symbol, and forecast description, and adds a `Feels Like` fixture. The fixture's displayed value is the selected-time `apparentTemperature` presentation value. The code does not calculate or reinterpret a new weather value.

The fixed `Feels Like` label and its numeric value are independently positioned paths so the value can be larger and sit beside the label. They share the mural reader's wall projection, clip, and painted surface treatment. The current temperature, icon, label/value pair, and description remain separate reader elements in that surface.

The forecast description uses the normal `sans-serif` typeface and has a larger maximum fit size than before. It retains the previous width and position. Existing unavailable behavior remains in place: the visible temperature and apparent-temperature paths use an em dash when absent; the description uses `Condition unavailable`; the icon uses the existing unavailable symbol fallback. The accessible description now includes a Feels Like reading, with `unavailable` when that value is missing.

## Preserved behavior

- The selected instant remains authoritative for the weather projection.
- Existing current-temperature, symbol, and description inputs and meanings are unchanged.
- The Feels Like value is the supplied apparent-temperature presentation value; no meteorological formula or plausibility filter is added.
- No data, timeline, location, or unrelated-scene behavior is changed by this reader presentation.

## Evidence limits

The closing Pixel capture documents one installed visual state. The before and closing screenshots show different selected instants, so their changing readings are not evidence of a scrub transition. This experiment did not perform a focused scrub check or automated tests. Build/install and `git diff --check` passed during the implementation iterations.

## Approval status

Approved by the product owner on 2026-12-05 after implementation, under the authorized experimental sequence. This package supplements the completed OX-120 mural-reader work; it does not reopen or change that roadmap slice, and its approval does not assert that boards preceded implementation. See `approval-record.md` for artifact fingerprints.
