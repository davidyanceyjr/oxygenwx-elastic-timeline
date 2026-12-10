# Cycle 204 — OX-133 restored forecast startup

Date: 2026-12-09
Roadmap item: OX-133

## Outcome

OX-133 is complete. With a saved location and matching LIVE catalog, the app publishes a matching stale cache while the source refresh remains in flight, shows a useful selected-location summary while the full presenter is prepared on a worker dispatcher, then displays the full timeline. Hour projections prioritize the selected local date and adjacent dates and are memoized per date when requested. The selected instant and location-scoped catalog meaning remain authoritative.

This was an owner-authorized out-of-workflow sequence: implementation and installed evidence came first; the owner approved the behavior/UI board package afterward and then requested this roadmap and history record. This record does not claim a pre-implementation board gate or cycle activation.

## Evidence

- `.codex/test-artifacts/experimental-startup-readiness/startup-evidence.md`
- `.codex/test-artifacts/experimental-startup-readiness/pixel-at-3s.png`
- `.codex/test-artifacts/experimental-startup-readiness/pixel-at-4s.png`
- `.codex/test-artifacts/experimental-startup-readiness/pixel-full-timeline.png`

The recorded post-change run showed the loading state at approximately 3.9 seconds and a useful selected-location summary at approximately 4.9 seconds. The stale cache was published at 2.46 seconds while the LIVE refresh continued; the full timeline appeared afterward. The stated five-second target applies to the summary, not full timeline readiness.

## Verification recorded

- Focused unit tests passed for `CatalogActivationCoordinatorTest`, `CatalogDatasetStorageTest`, `RecordedCatalogTest`, `LiveCatalogRepositoryTest`, `CanonicalForecastProjectionTest`, and `SemanticScenePlanSolarPositionTest`.
- Android build/install/run completed on the connected Pixel 3 XL using the Android MCP `build_and_run` flow; it completed `assembleDebug`, installed, and launched the application.
- Installed captures show the interim saved-forecast summary and later full timeline.

## Limits

- The approximately 4.9-second result is one captured run; the 3-second checkpoint still showed loading.
- No broad accessibility or system/environment matrix is claimed.
- The cache-to-source focused test proves stale-cache publication before a slow source completes and replacement by a usable source result. No additional test was run while preparing this retrospective record.
