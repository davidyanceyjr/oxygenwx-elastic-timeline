# Cycle 247 · OX-RUN.4 implementation evidence

**Prepared for Gate 2 review.** This package records the approved single-fixture Release import and activation route on Pixel 3 XL `8AKY0M32X`, Android 12. It is an installed-device observation, not a general release-readiness claim.

## Artifact and device identity

| Item | Observed value |
| --- | --- |
| Approved source archive | `.codex/test-artifacts/243-ox-pack5-definition-acceptance/registered-park-fixture-v3.zip`; 3,919,130 bytes; SHA-256 `e2cf08717c82ee1b0522816b0b0adf21bae975a842273e5286c7cd5840576075` |
| One-byte-altered archive | 3,919,130 bytes; SHA-256 `6cd38e75db3ba6e9a0895be8ee487b7d5f89401174cd5e7be2a6c1fe6c3ba539` |
| Release build output | `app/build/outputs/apk/release/app-release-unsigned.apk`; 20,007,776 bytes |
| Aligned/signed local Release | `/home/opsman/.codex/oxygenwx-cycle247-release-signed.apk`; SHA-256 `34b489063d10b31bb5ad0137afb2bed5ea2acb122db5d30f395ddc242c2396c7` |
| Package | `com.oxygen.weather.timeline`, version `0.1.0-prototype`; final installed flags omit `DEBUGGABLE` |
| APK signer SHA-256 | `bacfd98b5332deaee1f3b424cd7a386268c92045aa847b516beef2b6899112ab` for the original installed Debug, current Debug build, signed Release, and final pulled installed Release |
| Final installed APK | Pulled final `base.apk` has the same SHA-256 as the signed Release above |
| Approved content identity | `sha256:afafd444b9393f118ee60ee9505fff8ef95ccc022dbb430b53fa521f4a68f50e` |

Gradle `:app:signingReport` identified the existing local Debug keystore and showed its certificate matched the installed app. The standard local Debug signing setup supplied the credential only to the `apksigner` child process. No owner-entered password or agent relaunch was needed; the temporary prompting helper was removed. This is a locally signed sideload build, not a Play release key.

## Authorized build and unit verification

| Actual command or invocation | Result |
| --- | --- |
| `./gradlew :app:testReleaseUnitTest -PoxygenTestBuildType=release --tests 'com.oxygen.weather.timeline.data.scenepack.ApprovedWorldImportStreamTest' --tests 'com.oxygen.weather.timeline.data.scenepack.ApprovedWorldReleasePolicyTest' --tests 'com.oxygen.weather.timeline.ui.ReleaseWorldSelectionTest' --tests 'com.oxygen.weather.timeline.ui.ReleaseObservationLedgerTest' --console=plain` | **PASS**, 17 tests. |
| `./gradlew :app:testDebugUnitTest -PoxygenTestBuildType=debug --tests 'com.oxygen.weather.timeline.data.scenepack.ScenePackInstallerTest.commitsAcceptedBytesAndComposesTheAppOwnedCompatibleEntry' --tests 'com.oxygen.weather.timeline.ui.CatalogWorldChoiceTest.successfulCurrentInstalledResolutionKeepsTheInstalledWorld' --console=plain` | **PASS**. |
| `./gradlew :app:assembleRelease --console=plain` | **PASS**. |
| `./gradlew :app:assembleDebug --console=plain` | **PASS**, used for same-signed fallback setup and exact theme-storage restoration. |
| `./gradlew :app:signingReport --console=plain` | **PASS**, local Debug certificate equals installed-app certificate. |
| Build-tools 36.0.0 `zipalign -f -p 4`, `zipalign -c -p 4`, `apksigner sign` with `--ks-pass env:OXYGENWX_DEBUG_KEYSTORE_PASSWORD`, and `apksigner verify --print-certs` | **PASS**. Credential value is intentionally omitted. |

Earlier attempts that informed the owner-approved test layout are recorded in the cycle checkpoint: `testReleaseUnitTest` was initially absent until `oxygenTestBuildType` was added; then Release test compilation found six shared tests dependent on Debug-only source. The owner selected `src/testDebug` placement. These were corrected and the focused suites above passed. The plan and its checkpoint are preserved at `.codex/history/plans/247-ox-run4-release-pack-activation.md` in the Gate 3 closeout.

## Installed observations

| Sequence and evidence | Actual result |
| --- | --- |
| `adb -s 8AKY0M32X devices -l`, package `dumpsys`, `pm path`, pulled APK and `apksigner verify --print-certs` | **PASS**. Connected Pixel 3 XL; original installed Debug signer matched both newly built variants before each in-place update. All `adb install --no-incremental -r` operations returned `Success`; no uninstall or data reset was used. |
| `adb push` both ZIPs to `/sdcard/Download/`, `adb pull` both back, `sha256sum`, picker `Downloads` hierarchy | **PASS**. Both device copies matched source size and hash and were visible in the system picker (`picker-downloads.xml`). |
| Before state: Debug Settings capture, `am force-stop`, `run-as` inventory | **PASS**. The exact `shared_prefs/selected_installed_theme.xml` and `files/installed-scene-packs/registered-park-fixture-v3` root were both absent. The Debug catalog had no Registered Park row; [screenshot](debug-settings-before.png) and [hierarchy](debug-settings-before.xml). The only test-created theme state was the unavailable-ID preference and later imported fixture root. |
| In-place Debug → signed non-debuggable Release, `am start`, [fallback log](release-fallback-logcat.txt), [Settings](release-fallback-settings.png) | **PASS**. PID `10114`, event 1, `startup-restore:unavailable-id-fallback`; saved ID retained as `registered-park-fixture-v3`, committed ID null, Urban Park active and no compatible row. Normal startup had one source-load call; this is separate from theme-action counters. |
| System picker exact archive → [import log](release-import-logcat.txt) → explicit Settings row selection → [selection log](release-selection-logcat.txt) and [active row](release-selected-active-row.png) | **PASS**. Import accepted with exact content identity. Event 5 requested the row; event 10 published it; event 11 completed the theme action. Before and after selection, selected instant remained `2026-12-29T01:09:53.343867Z`, location ID `geonames:4887398`, source-load calls `1`, and catalog-save attempts `1`. Import itself caused the catalog-save attempt. |
| System picker altered archive → [rejection screen](release-altered-rejection.png) and [log](release-altered-rejection-logcat.txt) | **PASS**. UI reported archive SHA-256 mismatch. Event 14 rejected the import while the approved pack stayed committed and visible. |
| Orientation `user_rotation` 0 → 1 → 0, [recreated landscape](release-recreated-landscape.png), [ledger](release-recreation-logcat.txt) | **PASS**. Device `SurfaceOrientation` became 1; PID stayed `10114`; event sequence continued past 17 and a restore of the same content identity published. The Activity's normal startup recomputed the selected instant; theme-action before/after in the recreated host kept its then-current instant and both counters unchanged. Original rotation setting `0` was restored. |
| `am force-stop`, `am start` without reinstall/import/select, [new-process log](release-cold-restore-logcat.txt), [main](release-cold-restore-main.png), [Settings](release-cold-restore-settings.png) and [hierarchy](release-cold-restore-settings.xml) | **PASS**. New PID `10833` began at event 1/request 1 and published the approved content identity by event 6. Saved and committed IDs matched; the active row returned. Source-load and catalog-save counters were both 0 for this restore. |
| Focused second pass with approved world active: [before](release-installed-gesture-before.xml), [after gesture](release-installed-gesture-after.xml), [screen](release-installed-gesture-after.png), [location route](release-installed-location-route.xml), [ledger](release-installed-gesture-logcat.txt) | **PASS**. Main-area horizontal gesture changed the selected day and weather facts while keeping the local clock time; the location control opened the existing Locations screen. The separate earlier bottom timeline drag changed the selected instant from 7:17:58 PM CST to 5:13:02 PM CST (`release-gesture-before.xml`, `release-timeline-after.xml`). In the focused selection action, before/after selected instant was exactly `2027-01-01T23:13:02.870279144Z`, location ID was unchanged, and both counters stayed 0. |
| Cleanup: same-signed Release → Debug in place, force-stop, remove only test-created fixture root and preference; verify absence; relaunch Debug; update Release in place; remove staged ZIPs | **PASS**, twice (the second time after the focused gesture pass). [Debug hierarchy](debug-after-cleanup.xml) again lacked the Registered Park row. The [Release final Settings capture](release-after-cleanup-settings.png) showed Urban Park active; [startup log](release-after-cleanup-logcat.txt) recorded `startup-restore:no-saved-world` with null saved/committed IDs. Final pulled installed APK matched the signed Release byte-for-byte. |

`adb shell uiautomator dump`/`adb pull` and `adb exec-out screencap -p` created the linked XML/PNG pairs. Interaction taps and swipes used `adb shell input`; the relevant locations and actions are stated in the rows above. The device run changed ordinary timeline selection and may have changed normal app cache/catalog state. Restoration was limited by the approved plan to the two exact theme-storage paths, orientation, staged picker files, and final Release variant; it is not a whole-device rollback.

## Source boundary and limits

`ApprovedWorldReleaseGateway.kt` enforces the exact archive allowlist before installation and repeats current-generation policy during catalog restore/resolve. `MainActivity.kt` owns the system picker, process gateway hookup, saved ID, and Release ledger. `ReleaseWorldSelection.kt`, `CatalogTimeLabScreen.kt`, `WorldPackHostOwnership.kt`, and `WorldPackRuntimePolicy.kt` implement request serializing, retained visible world, current-generation transaction, publication/persistence order, and draw-owner retirement. `CatalogSettingsScreen.kt` presents the import action and compatible/active row. The unchanged bottom timeline and location routes remain in `CatalogTimeLabScreen.kt`; installed observations above exercised both. `app/build.gradle.kts` selects the focused test variant through `oxygenTestBuildType`.

Source review of `MainActivity.kt` found the existing diagnostic intent extras guarded by `isDebuggable`; Release receives null Debug resolver/proof callbacks and uses only the gateway's content-URI import. The gateway exposes no caller-supplied filesystem path. The installed Release package omitted `DEBUGGABLE`.

This cycle covers the single accepted fixture, one Pixel 3 XL on Android 12, and the focused authorized suites. It does not prove arbitrary archives, different artwork, Play signing, RTL, TalkBack parity, performance, or a device matrix. At evidence capture, no commit or push had occurred; Gate 2 and Gate 3 require separate owner decisions.

## Gate 2 documentation inventory

The complete agent-prepared Gate 2 documentation package is this `README.md`; `.codex/concepts/OX-RUN.4-release-activation/behavior-board.md`, `behavior-board.dot`, `behavior-board.svg`, `behavior-board.png`, and `ui-artwork-board.md`; the current `.codex/plans/247-ox-run4-release-pack-activation.md` checkpoint; `.codex/current.md`; and the OX-RUN.4 lifecycle status in `docs/ROADMAP.md`. The PNG/XML/logcat files in this directory are the original evidence referenced by the package. The generated cycle history and archived plan will be included in the exact Gate 3 candidate and reviewed before publication, when the corrected workflow prepares final closeout. `scripts/codex_cycle.py` workflow changes and the preexisting owner edit to `AGENTS.md` remain outside this OX-RUN.4 candidate.
