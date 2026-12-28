# OX-RUN.2 bounded world candidate evidence

- **Cycle / slice:** `245-ox-run2-bounded-world-candidate` / `OX-RUN.2`
- **Plan:** cycle `245-ox-run2-bounded-world-candidate` (Gate 1 approved 2026-12-27)
- **Evidence state:** implementation, focused verification, and actual device proof are recorded; gate approvals and publication state are tracked in the cycle plan
- **Fixture:** `registered-park-fixture-v3.zip`, SHA-256 `e2cf08717c82ee1b0522816b0b0adf21bae975a842273e5286c7cd5840576075`
- **Device:** Pixel 3 XL, serial `8AKY0M32X`

## Package

- [`load-verification.md`](load-verification.md) records the exact authorized commands, results, measured bitmap properties, ownership/cancellation proof, and limits.
- [`report.json`](report.json) is the structured report extracted from the debug-only proof activity's fixed app-private report path.
- [`selected-test-report.xml`](selected-test-report.xml) is the focused JUnit XML report: 9 tests, 0 skipped, 0 failures, 0 errors.
- [`focused-test.log`](focused-test.log) and [`debug-build.log`](debug-build.log) retain the Gradle command output.
- [`device-install.log`](device-install.log), [`device-proof-root.log`](device-proof-root.log), [`device-fixture-transfer.log`](device-fixture-transfer.log), and [`device-proof-start.log`](device-proof-start.log) retain the install and proof launch output.
- [`fixture-sha256.log`](fixture-sha256.log) and [`adb-devices.log`](adb-devices.log) record fixture and device discovery.
- [Runtime contract](../../../docs/SCENE_PACK_RUNTIME_CANDIDATES.md) and [behavior board](../../concepts/OX-RUN.2-bounded-candidate-load/behavior-board.png) document the implementation.

The editable DOT board was rendered to SVG and PNG with Graphviz and visually
inspected from the generated PNG. It follows the loader's actual admission,
decode, ownership, failure, and cancellation paths.

No installed scene screenshot is applicable: this slice adds acquisition and
ownership proof only and does not change visible product behavior.
