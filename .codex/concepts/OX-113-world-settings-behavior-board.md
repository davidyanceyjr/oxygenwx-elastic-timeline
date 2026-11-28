# OX-113 Behavior Board

## Proposed contract

Settings becomes the only forecast-surface entry point for world selection. The separate World chip and its chooser are removed. The existing Weather world list keeps its Living Urban Park and Urban Park catalog rows and gains First City and Minimal Open Landscape. Existing installed catalog rows keep their active, availability, and compatibility information and their existing selection behavior.

Selecting First City or Minimal Open Landscape uses the existing `CatalogWorldChoice` path and clears installed-theme selection as the current World chooser does. Selecting bundled or installed catalog entries reuses the current Settings callbacks. The list updates its active marker in place; Back returns to the forecast with the selected scene and the current location, selected instant, and timeline context intact.

Debug builds add a clearly labeled **Development worlds** section in the same scrollable Settings list, after the four release-visible choices and before app-owned installed-theme rows. It contains the existing built-in `First City · Olive pack` and `First City · Baseline proof` choices only when `BuildConfig.DEBUG` is true. Both reuse their current `CatalogWorldChoice` selection behavior; Olive Pack retains its asynchronous bundled loader. Selecting either clears installed-theme selection and moves the same Active marker. The existing app-owned baseline proof-pack catalog row keeps its current catalog status and selection path.

## Scope boundary

- Included: move the four release-visible built-in choices into the existing Settings list; remove the separate World shortcut; preserve existing catalog rows and selection paths; show the active selection; move the two debug-only built-in worlds into a gated Settings section without changing their loaders or selection behavior.
- Excluded: new worlds, new scene rendering, new pack-loading or persistence behavior, changes to forecast/time/location selection, and other preferences.
- The flow and UI are proposals for owner review. This board is not implementation or installed acceptance evidence.

## Source basis

- `docs/ROADMAP.md`: completed OX-33 provides the Settings catalog; completed OX-69 selects catalog themes from Settings using the existing hot-swap path.
- `app/src/main/java/com/oxygen/weather/timeline/ui/CatalogTimeLabScreen.kt`: current World chip, built-in chooser, theme selection callbacks, and Settings entry point.
- `app/src/main/java/com/oxygen/weather/timeline/ui/CatalogSettingsScreen.kt`: current “Weather world” catalog list and active/status rows.
- `BuildConfig.DEBUG` continues to gate the debug-only section; installed proof-pack catalog rows remain governed by their existing catalog entry and selection callback.
