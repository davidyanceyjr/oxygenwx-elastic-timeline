# Cycle 247-ox-run4-release-pack-activation

Date: 2026-12-29
Roadmap items: OX-RUN.4

## Outcome

OX-RUN.4 added the app-owned approved PACK.5 local import route and explicit Release activation, preserved selection through failure and restoration paths, and passed focused unit/build checks plus the planned non-debuggable Release device sequence. Evidence covers one approved fixture on one Pixel 3 XL running Android 12; it does not establish general archive, device-matrix, Play-signing, accessibility, or performance readiness.

## Slice outcomes

- **OX-RUN.4 — DONE:** The approved PACK.5 fixture imported through the system picker and became selectable in signed non-debuggable Release. The altered archive was rejected without replacing the active world; Activity recreation and new-process cold restore succeeded; unavailable-ID fallback, explicit recovery, weather/timeline gesture, location route, and scoped cleanup were recorded. Focused Release and Debug suites plus both APK assemblies passed. Scope and device limitations are recorded in the evidence README. Evidence: .codex/test-artifacts/247-ox-run4-release-pack-activation/README.md, .codex/concepts/OX-RUN.4-release-activation/behavior-board.md, .codex/concepts/OX-RUN.4-release-activation/ui-artwork-board.md.

## Publication state

The final closeout and slice status are part of the exact Gate 3 candidate. This working cycle remains active until the approved commit is verified on the approved remote branch. The commit message binds the cycle, owner, date, remote, and branch.

## Verification actually performed

- ./gradlew :app:testReleaseUnitTest -PoxygenTestBuildType=release --tests 'com.oxygen.weather.timeline.data.scenepack.ApprovedWorldImportStreamTest' --tests 'com.oxygen.weather.timeline.data.scenepack.ApprovedWorldReleasePolicyTest' --tests 'com.oxygen.weather.timeline.ui.ReleaseWorldSelectionTest' --tests 'com.oxygen.weather.timeline.ui.ReleaseObservationLedgerTest' --console=plain — PASS (17 tests)
- ./gradlew :app:testDebugUnitTest -PoxygenTestBuildType=debug --tests 'com.oxygen.weather.timeline.data.scenepack.ScenePackInstallerTest.commitsAcceptedBytesAndComposesTheAppOwnedCompatibleEntry' --tests 'com.oxygen.weather.timeline.ui.CatalogWorldChoiceTest.successfulCurrentInstalledResolutionKeepsTheInstalledWorld' --console=plain — PASS
- ./gradlew :app:assembleRelease --console=plain — PASS
- ./gradlew :app:assembleDebug --console=plain — PASS
- ./gradlew :app:signingReport --console=plain — PASS; local Debug certificate matched the installed app signer
- Pixel 3 XL 8AKY0M32X installed Release sequence — PASS; signer-checked in-place updates, exact and altered picker archives, fallback, activation, rejection, Activity recreation, cold restore, gesture/location routes, and scoped cleanup are recorded in the evidence README
- python3 scripts/dev.py workflow — PASS
- git diff --check — PASS; 24 local evidence links — PASS

## Evidence and limits

Cycle evidence: `.codex/test-artifacts/247-ox-run4-release-pack-activation/`. Archived plan: `.codex/history/plans/247-ox-run4-release-pack-activation.md`. See the plan for stage checkpoints and exact boundaries.
