# Cycle 205 — WX.31: 28-day catalog horizon

**Outcome:** DONE
**Slice:** WX.31
**Cycle:** 205-wx31-catalog-horizon-28d
**Closed:** 2026-12-10
**Owner sequence:** The owner authorized the experimental reversed sequence and implementation before board preparation. The focused tests passed; the owner then approved the implementation and explicitly approved both complete board packages. This closeout, roadmap entry, commit, and push follow those approvals.

## Result

The canonical catalog now contains 28 location-local dates: 14 historical dates (D−14 through D−1) and 14 forecast dates (D through D+13). Open-Meteo requests 14 past dates and 15 forecast dates, retaining D+14 only as the existing accumulation-boundary tail. The deterministic simulated source exposes the terminal 28-date portion of its sequence. Decoding older wider recordings trims out-of-window facts, support, daily summaries, and product segments. LIVE startup and saved-location requests use dataset identity `forecast-28d`.

The controlling specification and experience specification, recorded-catalog v2 contract, and scene-engine catalog description now describe the 28-date contract. The immutable older WX history and fixture identities remain historical records.

## Approved boards

The product owner approved both board packages on 2026-12-10. The exact reviewed artifacts and SHA-256 fingerprints are:

Behavior package (`.codex/concepts/catalog-28-day-horizon/`):

- `behavior.dot` — `ca2ec81c2ee264e5f639a1c05c4c3c4cc96fc0aad02b4dd680177a85f2a37f57`
- `behavior.svg` — `605e5b1ae83fe03ffa7e7f47c4c2c3caea35533a15b03707cfd6b03ed269bb95`
- `behavior.png` — `5eb8272ee46af2a25432e486d0779ecd93fd0a88a8ca4fa984971ff9f8699df6`
- `behavior-contract.md` — `5a5cfe04cf5aaec8bd106474d09eee9f0fc45e3b016e303ce9e571a14365c76c`

UI artwork package:

- `ui-artwork.svg` — `0f8623f8da4b08b407e4e1b48473e7834012f0ca541189569297137ea8a11054`
- `ui-artwork.png` — `affee5b35cd9734e8c9d794986946746bc32f652c22c0701b358f24fe5c15a2e`

Both rendered boards were displayed on the shared display for review. The artwork board expresses the changed date-window extent; no other app visual behavior is claimed as installed acceptance.

## Verification and evidence

Focused command:

```text
./gradlew :app:testDebugUnitTest --tests 'com.oxygen.weather.timeline.data.catalog.CatalogWindowContractTest' --tests 'com.oxygen.weather.timeline.data.catalog.SimulatedCatalogSourceTest' --tests 'com.oxygen.weather.timeline.data.catalog.CatalogDatasetStorageTest' --tests 'com.oxygen.weather.timeline.data.catalog.CatalogActivationCoordinatorTest' --tests 'com.oxygen.weather.timeline.data.catalog.RecordedCatalogTest' --tests 'com.oxygen.weather.timeline.data.debug.DebugAuthoredCatalogTest' --tests 'com.oxygen.weather.timeline.data.openmeteo.OpenMeteoTransportTest' --tests 'com.oxygen.weather.timeline.data.openmeteo.OpenMeteoCatalogMapperTest' --tests 'com.oxygen.weather.timeline.data.catalog.CatalogDebugLifecycleTest'
```

Result: **BUILD SUCCESSFUL; 94 tests completed, 1 skipped, 0 failures, 0 errors.** Per-class XML reports are in `.codex/test-artifacts/205-wx31-catalog-horizon-28d/reports/`; command and scope are in its `README.md`.

`git diff --check` passed after the final scoped review. No screen capture was required or taken. No full suite, app build, device installation, or installed visual/device acceptance is claimed.

## Scope and limitations

The work changes the data horizon and its direct contracts. It preserves location-local date anchoring, DST-sized days, coverage and missingness semantics, canonical units, accumulation support through the D+14 boundary, selected-time authority, and unrelated scene/timeline behavior. Verification is limited to the nine focused test classes and whitespace/diff review. The already-dirty OX-132 work and other unrelated workspace changes were excluded from this slice's commit.

**Commit:** Recorded in Git after closeout preparation.
