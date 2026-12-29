# OX-RUN.4 — Installed Release UI board

**Prepared for Gate 2 review.** These are original Pixel 3 XL captures from a locally signed, non-debuggable Release APK. The images are displayed at reduced width here; the source PNGs remain unmodified under the [cycle evidence directory](../../test-artifacts/247-ox-run4-release-pack-activation/README.md). Logcat records and XML hierarchies identify the corresponding app state.

| Unavailable saved ID: bundled fallback | Exact archive selected: approved world |
| --- | --- |
| <img src="../../test-artifacts/247-ox-run4-release-pack-activation/release-fallback-settings.png" width="300" alt="Release Settings with Urban Park active and no approved world row"> | <img src="../../test-artifacts/247-ox-run4-release-pack-activation/release-selected-active-row.png" width="300" alt="Release Settings with Registered Park Fixture v3 active"> |

The fallback startup record retained `savedPackId=registered-park-fixture-v3` while no compatible row existed. Importing the exact 3,919,130-byte archive created a compatible row; explicit selection published content identity `sha256:afafd444b9393f118ee60ee9505fff8ef95ccc022dbb430b53fa521f4a68f50e`. The action kept the selected instant, location ID, source-load count, and catalog-save count unchanged.

| Altered archive rejected | New-process restore of approved world |
| --- | --- |
| <img src="../../test-artifacts/247-ox-run4-release-pack-activation/release-altered-rejection.png" width="300" alt="Release Settings shows archive SHA-256 rejection and approved world still active"> | <img src="../../test-artifacts/247-ox-run4-release-pack-activation/release-cold-restore-settings.png" width="300" alt="Release Settings after force-stop shows approved world active again"> |

The rejected one-byte-altered archive did not replace the active world. The cold restore used a new process and a fresh event sequence, without another picker import or selection. The corresponding main view is [captured here](../../test-artifacts/247-ox-run4-release-pack-activation/release-cold-restore-main.png).

| Same-process Activity recreation | Final restored baseline |
| --- | --- |
| <img src="../../test-artifacts/247-ox-run4-release-pack-activation/release-recreated-landscape.png" width="450" alt="Approved world visible in landscape after Activity recreation"> | <img src="../../test-artifacts/247-ox-run4-release-pack-activation/release-after-cleanup-settings.png" width="300" alt="Release Settings shows Urban Park active after theme storage cleanup"> |

The orientation change kept process `10114` and advanced event IDs through another successful restore. Startup refreshed the selected instant during Activity recreation; the theme selection action itself did not change it. After the approved evidence run, the originally absent theme preference and fixture directory were restored to absence and the staged picker files were removed. The final Release startup logged no saved world.

The installed-world main-area gesture advanced the selected day while keeping the same local time. The location control opened the existing Locations screen; the captured [gesture hierarchy](../../test-artifacts/247-ox-run4-release-pack-activation/release-installed-gesture-after.xml) and [location hierarchy](../../test-artifacts/247-ox-run4-release-pack-activation/release-installed-location-route.xml) document those routes. This board does not claim arbitrary pack support, different artwork, TalkBack acceptance, or a device matrix.
