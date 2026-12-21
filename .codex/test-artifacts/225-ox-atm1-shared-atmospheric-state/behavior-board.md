# OX-ATM.1 — Shared selected-time atmospheric contract

**Gate 2 behavior board candidate** · Documentation-only result · Owner approval pending.

One canonical selected-time `SceneReading` retains each supported value, evidence kind, source valid time, and point cell or interval bounds. `SceneWeatherDecision` applies the existing Park weather meaning once. Park composition consumes that decision and does not access the provider or catalog.

Supported cloud zero remains a supplied zero (`0.0` fraction, hidden). Expected-missing cloud remains null with no source time (hidden). A supplied non-zero value remains supplied and visible above the existing threshold. Conditions, cloud, rain, and snowfall keep independent support and source times. Positive supplied rain/snow intervals may participate in the shared precipitation decision; probability and precipitation rate do not classify current Park precipitation.

The existing nine Park roles, clear/unknown/rain/snow/storm decisions, First City boundary, and lighting ownership are unchanged. Wind, visibility, snow depth, explicit fog/freezing-fog/haze, phenomena, and precipitation rate remain source facts for later consumers with no new Park effect.

See [cycle evidence](README.md) for concrete mappings, exact existing fixture states, units/support, source references, verification, and limits.
