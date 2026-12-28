# OX-RUN.3 verification results

Cycle: `246-ox-run3-trusted-world-composition`  
Final installed Debug APK SHA-256:
`94beebd32b8fbb008deda0444d8aaaf51d32fa1cb2f92a4edf800a5bb008c992`

| Command or evidence check | Result | Record |
| --- | --- | --- |
| `./gradlew :app:testDebugUnitTest --tests 'com.oxygen.weather.timeline.ui.WorldPackCompositionTest' --tests 'com.oxygen.weather.timeline.data.catalog.CatalogActivationCoordinatorTest' --tests 'com.oxygen.weather.timeline.data.catalog.CatalogDatasetStorageTest' --tests 'com.oxygen.weather.timeline.data.catalog.CatalogDebugLifecycleTest'` | PASS; previously authorized and run after the final proof-entry implementation. | `focused-test-post-proof-entry.log` |
| `./gradlew :app:assembleDebug` | PASS. | `debug-build-post-proof-entry.log` |
| `sha256sum -c .codex/test-artifacts/246-ox-run3-trusted-world-composition/debug-apk-post-proof-entry.sha256` | PASS; the digest matches the installed APK recorded in every final capture sidecar. | `debug-apk-post-proof-entry.sha256` |
| Installed Sun reference/candidate portrait and landscape | PASS for selected instant, world identity, measured Canvas and receiver geometry; the exact-time cache-only route retains the pinned row after Activity recreation. | `captures/sun-*-post-proof-entry-portrait.{png,json,xml}`, `captures/sun-*-final-apk-landscape.{png,json,xml}`, and linked proof-entry/final logcat traces. |
| Installed FOG reference/candidate portrait | PASS for Chicago saved label, REPLAY identity, selected instant and displayed facts. | `captures/fog-*-post-proof-entry-portrait.{png,json,xml}` and linked FOG logcat traces. |
| Installed typed rejection and later candidate disposal | PASS for `CLOSED_OWNER`, candidate A retained through rejection, detach before close, then zero loader slots and decoded bytes. | `captures/sun-rejection-post-proof-entry-{before,after}.{png,json,xml}` and linked rejection/lifecycle logs. |
| Final capture integrity | PASS: eight final JSON sidecars identify one installed APK digest, and all 25 linked PNG, hierarchy, and trace digests match their files. | The eight final `captures/*.json` files indexed in `README.md`. |
| Debug-only proof boundary and cache-only route | PASS by source review and installed traces: accepted proof values are routed through the debug exact-time cache-only LIVE path; source-load and storage-write counters remain zero. | `app/src/debug/java/com/oxygen/weather/timeline/data/debug/CatalogPickerDelegate.kt`, `sun-reference-proof-entry-logcat.log`, `sun-candidate-proof-entry-logcat.log`, `sun-reference-final-apk-landscape-logcat.log`, `sun-candidate-final-apk-landscape-logcat.log`. |
| Documentation workflow, board renders, and visual review | PASS: `python scripts/dev.py workflow` and `git diff --check`; behavior DOT rendered to SVG/PNG, UI SVG rendered to PNG from a temporary embedded-image copy, and both boards opened in `feh` and were visually reviewed. | `README.md`; `../../concepts/OX-RUN.3-trusted-world-composition/` |
| Local documentation references and whitespace | PASS: 49 local Markdown/SVG references checked across 11 package files; all targets exist. Separate scan of all 15 text documentation sources found no whitespace issues. | `README.md`; documentation and board sources named there. |

No new automated tests were run for the documentation-only Gate 2 edits.
