# OX-ATM.4 behavior board — deterministic Park wind tracks

**Cycle:** `228-ox-atm4-wind-cloud-tracks` · **Evidence:** implemented source plus installed observations

The selected catalog window is converted into a finite motion track before scene rendering. Speed and wind-from direction retain independent support and source-valid times. A chronological two-pointer pass pairs supported points only when their source times are within 3600 seconds; the pair begins at the later source time. Supported speed and direction produce the signed horizontal rate with a 50 km/h input cap, .06 scene-widths/hour base cap, role multipliers .75/1/1.25, and a final ±.06 cap. Valid calm produces zero. Partial, unsupported, stale-paired, and missing intervals use the previous role rates .085/−.035/.12.

Integration begins at the active window start with all three offsets zero. Each fixed-rate segment carries forward its prior unwrapped offset; gaps use fallback. The renderer wraps the selected offset modulo one track width. Selection evaluates the prebuilt track and passes normalized offsets into the existing cloud layer draw calls.

![Editable source-derived motion flow](behavior-board.png)

**Preserved source boundary:** the three role identities, artwork instances, normalized placement, top-40% clip, layer ordering, and lighting remain in the Park renderer. See `SemanticScenePlan.kt`, `UrbanParkComposition.kt`, and `AtmosphericScene.kt`.

**Installed evidence:** the supported SW 11 mph scene has an exact selected-time Park re-entry comparison after leaving and returning to Urban Park. Its full app-content pixels match after excluding the status-bar clock. The active-window record covers all 672 point intervals and all 27 layer wrap crossings; see [active-window calculation](active-window-motion.md) and the [evidence README](README.md).
