# Post-label-fix APK verification

- Device: Pixel 3 XL `8AKY0M32X`; Android build `google/crosshatch/crosshatch:12/SP1A.210812.016.C1/8029091:user/release-keys`.
- Install command: `adb -s 8AKY0M32X install -r app/build/outputs/apk/debug/app-debug.apk` — PASS (package update time reported as 2026-12-28 07:32 local).
- Built APK SHA-256: `25bb7fe4b485e1279e4ca8af48cf8395236cfbea25386bb2ebedadbfc93a3adb`.
- Installed `base.apk` was pulled read-only from the package path reported by `adb shell pm path com.oxygen.weather.timeline`; its SHA-256 matches the built APK exactly.
- Original `debug-apk.sha256` is preserved as the earlier recorded build digest. `debug-apk-post-label-fix.sha256` records the installed build used for the corrected FOG pair.
- Reference and candidate screenshots were captured after that install at 2026-12-28 13:52:15Z and 13:53:06Z, respectively. Both are 1440 × 2960 px. The device reported physical size 1440 × 2960 and density 560 dpi.

## Commands and results

| Command | Result |
| --- | --- |
| `./gradlew :app:testDebugUnitTest --tests 'com.oxygen.weather.timeline.ui.WorldPackCompositionTest' --tests 'com.oxygen.weather.timeline.data.catalog.CatalogActivationCoordinatorTest' --rerun-tasks` | PASS; `BUILD SUCCESSFUL in 1m49s`, 43 actionable tasks executed. Existing Kotlin warnings were emitted in unrelated source/test files. |
| `./gradlew :app:assembleDebug` | PASS; `BUILD SUCCESSFUL in 2s` (tasks up-to-date). |
| `adb -s 8AKY0M32X install -r app/build/outputs/apk/debug/app-debug.apk` | PASS; installed package metadata reports update time above. |
| `sha256sum` on built APK and read-only pulled installed `base.apk` | PASS; both match `25bb7fe4…`. |
| `git diff --check` | PASS. |
| `python scripts/dev.py workflow` | PASS. |
