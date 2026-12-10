# 28-day Catalog Horizon — Evidence

**Implementation approval:** Received before implementation on 2026-12-10.
**Board approval:** Both complete board packages were approved by the product owner on 2026-12-10 after the implementation and focused verification. Exact approved file fingerprints are recorded in `.codex/history/205-wx31-catalog-horizon-28d.md`.
**Screen capture:** Not required for this slice.

## Focused verification

Command:

```text
./gradlew :app:testDebugUnitTest --tests 'com.oxygen.weather.timeline.data.catalog.CatalogWindowContractTest' --tests 'com.oxygen.weather.timeline.data.catalog.SimulatedCatalogSourceTest' --tests 'com.oxygen.weather.timeline.data.catalog.CatalogDatasetStorageTest' --tests 'com.oxygen.weather.timeline.data.catalog.CatalogActivationCoordinatorTest' --tests 'com.oxygen.weather.timeline.data.catalog.RecordedCatalogTest' --tests 'com.oxygen.weather.timeline.data.debug.DebugAuthoredCatalogTest' --tests 'com.oxygen.weather.timeline.data.openmeteo.OpenMeteoTransportTest' --tests 'com.oxygen.weather.timeline.data.openmeteo.OpenMeteoCatalogMapperTest' --tests 'com.oxygen.weather.timeline.data.catalog.CatalogDebugLifecycleTest'
```

Result: **BUILD SUCCESSFUL**; 94 tests completed, 1 skipped, 0 failed. XML reports for all nine selected test classes are stored in `reports/`.

The focused tests cover the local D−14…D+13 boundary, 14/14 date counts, DST-sized days, deterministic simulated output, Open-Meteo's 14/15 request and D+14 tail clipping, legacy-recording trimming, storage round trips, the new LIVE dataset identity, and debug catalog lifecycle activation.

`git diff --check` passed after the implementation review. No full suite, app build, installed run, or screen capture was performed.

## Boards

- Behavior: `.codex/concepts/catalog-28-day-horizon/behavior.dot`, `.svg`, `.png`, and `behavior-contract.md`.
- UI artwork: `.codex/concepts/catalog-28-day-horizon/ui-artwork.svg` and `.png`.

The product owner approved both board packages on 2026-12-10. Commit and push were explicitly authorized after board approval.
