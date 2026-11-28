# OX-113 UI Artwork Board

## Intended appearance

Keep the current forecast scene and its timeline unchanged. The gear remains the single world-selection entry point; remove the adjacent World chip. In Settings, preserve the pale surface, header/back control, “Weather world” section, rounded catalog rows, active indicator, and installed-theme status treatments already used by `CatalogSettingsScreen`.

Show the release-visible choices once: Living Urban Park, Urban Park, First City, and Minimal Open Landscape. Living Urban Park and Urban Park retain their existing catalog metadata and row treatment. First City and Minimal Open Landscape join that list. The list remains scrollable so installed catalog rows and their status labels continue below. The selected row carries the active indicator; after a selection, that marker moves while the Settings screen remains open.

In debug builds, the same scrollable list adds a **Development worlds** section after the four release-visible rows and before app-owned installed-theme status rows. Show `First City · Olive pack` and `First City · Baseline proof` only when `BuildConfig.DEBUG` is true, using the existing rounded selectable-row treatment and the same single Active marker. The inset in the SVG board depicts this debug-only continuation; it is not an additional forecast entry point.

## States covered

- Forecast with the existing Settings gear and no separate World control.
- Settings list with the currently selected built-in world marked Active and all four release-visible choices visible.
- Selection feedback represented by moving the Active marker to the chosen row; the forecast scene updates when returning with Back.
- Debug Settings continuation with the Olive Pack and Baseline Proof rows gated to debug builds.
- Existing installed-theme rows remain below the built-in choices with their current status treatment.

The illustration is a schematic proposal, not a screenshot or installed acceptance evidence. It does not prescribe changes to the forecast artwork, timeline, catalog statuses, or scene rendering.
