# Cycle 190-urban-park-default-and-settings-return

Date: 2026-12-01
Roadmap items: OX-121

## Outcome

OX-121 completed: Urban Park is now the bundled free/default theme, Living Urban Park remains selectable, and selecting a theme returns from Settings to the forecast after commit. Installed Pixel 3 XL captures verify cold launch and both bundled theme selections. The approved behavior and UI artwork board packages and exact verification limitations are archived with the cycle.

## Slice outcomes

- **OX-121 — DONE:** Urban Park is the bundled free default, Living Urban Park remains selectable, and successful theme selection returns to the forecast. Pixel 3 XL captures verify cold launch and both bundled selection returns; focused tests pass. Full suite has six unrelated failures, and app-owned selection was not exercised on-device. Evidence: .codex/test-artifacts/190-urban-park-default-and-settings-return/README.md, .codex/concepts/OX-121-urban-park-default-behavior-board.dot, .codex/concepts/OX-121-urban-park-default-ui-artwork-board.svg.

## Verification actually performed

- python scripts/dev.py workflow — passed at initial IDLE, BOARDS, and ACTIVE EXECUTE checkpoints.
- ./gradlew :app:testDebugUnitTest --tests 'com.oxygen.weather.timeline.ui.CatalogWorldChoiceTest' --tests 'com.oxygen.weather.timeline.data.scenepack.ScenePackInstallerTest' — BUILD SUCCESSFUL.
- python scripts/dev.py test — 266 tests completed; 6 failed, 2 skipped. Failures are in SimulatedCatalogSourceTest (3), DebugOx05AstronomySidecarTest, OpenMeteoCatalogMapperTest, and ScenePackResourceValidatorTest; details are in the evidence README.
- python scripts/dev.py run --serial 8AKY0M32X — debug build, install, and launch succeeded; installed interactions captured for both bundled themes and cold launch.
- git diff --check — passed.

## Evidence and limits

Cycle evidence: `.codex/test-artifacts/190-urban-park-default-and-settings-return/`. Archived plan: `.codex/history/plans/190-urban-park-default-and-settings-return.md`. See the plan for stage checkpoints and exact boundaries.
