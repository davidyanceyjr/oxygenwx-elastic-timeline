# Experimental record — catalog main-view precipitation and humidity removal

Date: 2026-12-04
Workflow pointer: remained `IDLE`; this owner-authorized reverse-order experiment did not create or activate a formal roadmap cycle.

## Owner-authorized sequence

The owner requested proposal and pre-implementation screen evidence first,
then implementation and tests, followed by explicit implementation-stage
approval, behavior and UI board preparation and approval, evidence
documentation, commit and push. This record follows that sequence and does
not claim that the boards preceded implementation. The owner separately
clarified that the values' current UI positions are temporary and approved
removal without deciding their future placement.

## Objective and outcome

Remove the precipitation and humidity groups (icons, labels, values, and
main-view merged accessibility descriptions) from the catalog main scene.
Preserve their fixture values and typed projection fields for later work.
**Outcome: complete.** `CatalogTimeLabScreen` omits both groups in all worlds;
the remaining wind presentation is kept on non-Urban-Park surfaces and on the
Urban Park banner. No fixture or projection source was changed.

## Implementation and verification

- `app/src/main/java/com/oxygen/weather/timeline/ui/CatalogTimeLabScreen.kt` — removed the precip/humidity UI groups and the now-unused humidity icon; the wind row is emitted only outside Urban Park.
- `app/src/androidTest/java/com/oxygen/weather/timeline/ui/CatalogForecastBrowserErrorAccessibilityTest.kt` — supplies both values and asserts their labels and tagged values are absent from the main-view semantics tree while preserving its existing browser-error accessibility check.
- `./gradlew :app:connectedDebugAndroidTest -Pandroid.testInstrumentationRunnerArguments.class=com.oxygen.weather.timeline.ui.CatalogForecastBrowserErrorAccessibilityTest` — passed; 1 test.
- `python scripts/dev.py run --serial 8AKY0M32X` — passed; debug app built, installed, and launched on Pixel 3 XL.
- `python scripts/dev.py screenshot --serial 8AKY0M32X --output /tmp/oxygenwx-after-board-approval.png` — passed; the installed Urban Park main view was captured after board approval and visually inspected.
- `git diff --check` — passed at closeout.

Evidence README: `.codex/test-artifacts/196-catalog-main-metrics-removal/README.md`.
The installed capture `pixel-after.png` is stored there locally with SHA-256
`89460e62bb242a2f81cb045a8b0db52f483f00428f020544555e99258ce21f35`.

## Approved board package

After implementation-stage approval, the owner reviewed and approved the
rendered behavior and UI artwork package. The UI board uses the pre-change
Pixel capture and a target-layout schematic; it does not portray the schematic
as a post-change device capture. A later post-change Pixel capture is
documented in the evidence README without changing the approved files.

SHA-256 fingerprints of the approved package:

- `.codex/concepts/catalog-main-view-metrics-removal/behavior.dot` — `f48a76267720e9af193a7190bc02b19c7baef24bfc459c838006448fb23376d3`
- `.codex/concepts/catalog-main-view-metrics-removal/behavior.svg` — `30b53c804203d5613e2459a207011f7fbbd42a0b9149d094b8a24cc7f1da78a0`
- `.codex/concepts/catalog-main-view-metrics-removal/behavior.png` — `41f147615c6b43d15d247445d31516fd909b007c05404d1c28029c44751c1cd4`
- `.codex/concepts/catalog-main-view-metrics-removal/behavior-contract.md` — `23dc9d4ee22a7f41517d87a15dff488c3827d1bfb443c156bf204d239944235c`
- `.codex/concepts/catalog-main-view-metrics-removal/ui-artwork.svg` — `669a02e1a1f632bc9bf66de5f5d2cee410fff2b5d3a16c6a8f5e98183eb1c745`
- `.codex/concepts/catalog-main-view-metrics-removal/ui-artwork.png` — `604129b13cbcff5a8bdfd8989f27e7e585ae213c2e095fffbb408bfbe06a1fe4`
- `.codex/concepts/catalog-main-view-metrics-removal/ui-artwork.md` — `3b9c558881938033d39eb680ba12bb111286067a9d48f437605988acc182e261`
- `.codex/concepts/catalog-main-view-metrics-removal/pre-implementation-pixel-3-xl.png` — `dc1bad693225a2a8d1a8b5454bd0ed79c59b32737d5781620b68c60fd96b0ebd`

## Limits and follow-up

No broad accessibility/system matrix or gesture interaction check was run.
This change does not choose final resting places for either fact. Historical
OX-124 visibility language records its earlier approved state; the owner-
approved experiment supersedes that expectation for the current catalog main
view without changing fixture/data authority.
