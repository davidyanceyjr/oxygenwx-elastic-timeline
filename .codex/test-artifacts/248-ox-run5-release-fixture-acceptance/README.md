# Cycle 248 · OX-RUN.5 Release fixture acceptance

**Documentation review snapshot, 2026-12-29: the original Gate 2 package was owner approved; the fixture-reference correction is pending re-review. Gate 3 approval is pending.** This record covers one accepted Registered Park
v3 fixture on Pixel 3 XL `8AKY0M32X`, Android 12, installed as a
non-debuggable Release. It is an installed-device acceptance result for this
fixture and device, not a general release-readiness claim.

## Release and fixture identity

| Item | Observed value |
| --- | --- |
| Fixture archive | [PACK.5 definition-acceptance record](../243-ox-pack5-definition-acceptance/README.md); local source archive `.codex/test-artifacts/243-ox-pack5-definition-acceptance/registered-park-fixture-v3.zip`, 3,919,130 bytes; SHA-256 `e2cf08717c82ee1b0522816b0b0adf21bae975a842273e5286c7cd5840576075` |
| OX-54 content identity | `sha256:afafd444b9393f118ee60ee9505fff8ef95ccc022dbb430b53fa521f4a68f50e` |
| Release package | `com.oxygen.weather.timeline`, version `0.1.0-prototype`; pulled installed APK SHA-256 `34b489063d10b31bb5ad0137afb2bed5ea2acb122db5d30f395ddc242c2396c7` |
| Installed flags | `HAS_CODE ALLOW_CLEAR_USER_DATA`; `DEBUGGABLE` absent |
| APK signer SHA-256 | `bacfd98b5332deaee1f3b424cd7a386268c92045aa847b516beef2b6899112ab` |
| Device | Pixel 3 XL `8AKY0M32X`, Android 12 / SDK 31, rotation 0 |
| App source boundary | `git diff --quiet d5d613a..HEAD -- app/src` passed; no application source changes in this cycle |

The existing matching APK artifacts were reused. `./gradlew :app:signingReport
--console=plain` completed successfully and identified the locally configured
Debug certificate. The Release was verified with
`/home/opsman/project_git/oxygenwx-elastic-timeline/.android-sdk/build-tools/36.0.0/apksigner
verify --print-certs`; its pulled installed bytes matched the approved local
Release artifact. This is a local sideload signature, not a Play release key.

## Installed Release result

The system DocumentsUI picker imported the exact archive from Downloads. The
app displayed **Approved world imported. Select it to activate.** The explicit
Settings row selection published `registered-park-fixture-v3` with the exact
content identity above. The [selection capture](resumed-release-selected-settings.png)
shows the full Park scene and app-owned weather and location readouts. The
matching [hierarchy](resumed-release-selected-settings.xml) and
[Release observer log](resumed-release-selection-logcat.txt) are retained.

At the final selection action, the Release ledger moved from no candidate to
one retained candidate with 25,176,608 decoded bytes. It recorded zero source
loads and zero catalog-storage save attempts during the explicit theme action.
The selected instant stayed `2026-12-29T18:13:54.535575Z`; location remained
`geonames:4887398`, LIVE `forecast-28d`.

### Source-qualified startup observer entries

The log contains event labels that look like fallback outcomes after the
fixture was visibly published. Source review establishes their meaning for
this run. `CatalogTimeLabScreen.kt` lines 602–621 reevaluates the effect when
the selected installed ID or eligible-entry list changes, then calls
`ReleaseStartupRestoreGate.chooseOnce`. `ReleaseWorldSelection.kt` lines
32–43 consumes that gate on its first call; each later call returns `null`.
The `null` branch emits a `ReleaseWorldObservation` but does not submit a
selection request. Thus, later events with `requestId=null` and a
`startup-restore:*` label are no-op reevaluations, not an actual fallback or
replacement of the visible world.

| Event | Raw log label | Source-qualified reading |
| --- | --- | --- |
| 13, after initial explicit fixture publication and draw | `startup-restore:unavailable-id-fallback`, `requestId=null` | The one-shot restore gate was already consumed. No new selection request was submitted; fixture stayed visible. |
| 20, after switching to bundled Urban Park | `startup-restore:no-saved-world`, `requestId=null` | Later effect evaluation after the one-shot gate; no selection request. Urban Park selection continued normally. |
| 31, after selecting the fixture again while hourly | `startup-restore:unavailable-id-fallback`, `requestId=null` | Later effect evaluation after the one-shot gate; no selection request. Fixture identity and selected instant remained published. |

This classification follows the owner's 2026-12-29 choice to continue with the
source-qualified interpretation. Raw event labels are preserved in the
original logs.

## Fresh interaction acceptance

| Requirement | Actual observation | Evidence and result |
| --- | --- | --- |
| Fixture import, explicit selection and readable scene | Release accepted the exact ZIP; the user selected its Settings row; `selection-published` and `owner:drawn` report the exact ID and content identity. The scene shows the registered planes, fixture walkway, app-owned Chicago and weather facts, and bottom timeline. | [selection log](resumed-release-selection-logcat.txt), [screen](resumed-release-selected-settings.png), [hierarchy](resumed-release-selected-settings.xml) — **pass** |
| Entry to Hourly on another covered date | Daily timeline double-tap targeted Thu Dec 31, in catalog zone CST. UTC clock reads bracketed the input at `2026-12-29T18:40:12.131393370Z`–`2026-12-29T18:40:12.561321485Z`. Applying P.2.35's one-second `latestNow` lower-bound allowance and mapping the local wall-clock time onto the touched date gives an accepted target interval covering the shown `12:40:12 PM CST`. The hierarchy reports Thu Dec 31, `44°; Sunny`, with the selected time at 12:40:12 PM and the forecast source fact at 1:00 PM CST. | [clock before](hourly-entry-clock-before.txt), [clock after](hourly-entry-clock-after-input.txt), [entry screen](hourly-entry.png), [hierarchy](hourly-entry.xml) — **pass** |
| Hourly scrub | A horizontal scrub moved the selector later on the same Thu Dec 31 axis, from the 12:40:12 PM state to 2:44:23 PM CST. The fixed date/hour axis remained in place; the selected-time fact advanced to the 3:00 PM Cloudy/overcast sample without snapping to its marker. The exact logged instant used for subsequent switches was `2026-12-31T20:44:23.577155189Z`. | [scrub screen](hourly-scrub.png), [hierarchy](hourly-scrub.xml), [switch log](hourly-urban-selection-logcat.txt) — **pass** |
| Switch to bundled Urban Park while Hourly | Before/after selection snapshots both report `2026-12-31T20:44:23.577155189Z`, `geonames:4887398`, LIVE `forecast-28d`; the screenshot stays in Hourly mode. Source-load and catalog-save counters remain 0/0. | [Urban Park screen](hourly-after-urban.png), [hierarchy](hourly-after-urban.xml), [selection log](hourly-urban-selection-logcat.txt) — **pass** |
| Switch back to the fixture while Hourly | The fixture was explicitly selected again. Before/after snapshots retain the same full `Instant`, location and catalog; the exact fixture identity is published and the hourly screen remains visible. Counters remain 0/0. | [fixture screen](hourly-after-fixture.png), [hierarchy](hourly-after-fixture.xml), [selection log](hourly-fixture-selection-logcat.txt) — **pass** |
| Return to Daily | Hourly timeline double-tap returned to the Daily scale. A plan-authorized Settings snapshot action confirms `2026-12-31T20:44:23.577155189Z` before and after; the screen hierarchy and screenshot show Daily. | [Daily screen](hourly-exit.png), [snapshot log](daily-exit-snapshot-logcat.txt), [snapshot screen](daily-exit-snapshot-after.png) — **pass** |
| NOW | Tapping the existing blue today block selected `2026-12-29T18:47:19.331798Z`, inside the device clock bracket `18:47:18.888640778Z`–`18:47:20.151781373Z`. Theme-action source-load and catalog-save counters remained 0/0. | [clock before](now-clock-before.txt), [clock after](now-clock-after.txt), [screen](now-after-tap.png), [snapshot log](now-snapshot-logcat.txt) — **pass** |

The screenshots and UI hierarchies are original device captures. Evidence
includes a Settings row re-selection for the post-action snapshot because the
plan's Release observation ledger records the exact before/after selected
instant and counters on that path; these snapshots are not presented as a
second timeline gesture.

## Visible role and composition boundary

The selected visible comparison role was the Sun/daylight response at the
Foreground walkway receiver. `WorldPackCompositionAdapter.kt` lines 97–123
registers the three public planes and attaches the candidate mask and bounds
to `ScenePlane.FOREGROUND`. `EnvironmentalLightingState.kt` lines 53–87
resolves lighting from the selected `SceneReading`; it requires complete
solar events and an above-horizon position for available sunlight.
`UrbanParkDirectionalSolarResponse.kt` lines 28–69 bounds directional
response by selected-time mode, Sun direction and Park receiver orientation.
The fixture provides geometry and image resources; the app owns the lighting
inputs, response policy, Sun cue and fact/readout operations. Packs supply no
callbacks.

The [UI artwork board](../../concepts/OX-RUN.5-release-fixture-acceptance/ui-artwork-board.png)
shows the RUN.3 installed reference/candidate pair alongside the RUN.5
non-debuggable Release hourly entry. The RUN.3 portrait pair uses Phoenix at
`2026-12-18T14:35:00Z` and the pinned payload from that cycle. The RUN.5
capture uses Chicago on Thu Dec 31 at 12:40 PM CST, with a different forecast
fact and time. It supports qualitative placement: the physical planes and
required readouts remain legible while the selected daytime treatment stays
localized to the walkway. It does not establish pixel parity, equal
brightness or identical weather inputs.

## Resource admission and prior evidence

PACK.5 defines four same-grid 887 × 1774 RGBA resources, 3,916,742 encoded
resource bytes and a 25,176,608-byte RGBA8888 estimate for one candidate.
RUN.2 defines a checked 96 MiB (100,663,296 B) acquisition-accounting ceiling,
two live candidate slots, and one decode in flight. Its device report measured
40,352,820 B cold and 65,529,428 B with candidate A retained while B loaded.
Those are candidate-accounting peaks, not process RSS.

RUN.5 Release logs show one retained decoded candidate at 25,176,608 B. During
a same-fixture replacement, a transient snapshot showed two live slots and
50,353,216 retained decoded bytes, then one slot and 25,176,608 bytes after
retirement. Those Release snapshots are neither a refined accounting peak nor
a process-memory measurement. The unchanged RUN.2 accounting policy remains
the accepted basis; the Release run did not perform a new benchmark.

Prior evidence remains bounded to its original evidence level:

| Evidence | Reused conclusion | Limit |
| --- | --- | --- |
| PACK.5, `.codex/test-artifacts/243-ox-pack5-definition-acceptance/README.md` and `docs/SCENE_PACK_DEFINITION_ACCEPTANCE.md` | Exact fixture bytes, digest, v3 declaration, four resource bindings and definition caps. | Definition/encoded-resource acceptance does not prove Release install or activation. |
| RUN.1, `.codex/test-artifacts/244-ox-run1-atomic-multiresource-install/README.md` and `install-verification.md` | Exact v3 installed-generation record, resource digests, atomic pointer publication and schema-1 compatibility. | Test-owned app-private filesystem evidence; it does not prove bitmap decode, scene activation or target-device Release behavior. |
| RUN.1 and RUN.4, `.codex/test-artifacts/247-ox-run4-release-pack-activation/README.md` | Existing storage generation, system picker, Release selection/restore/fallback and ordinary gesture routes, where fixture/source inputs are unchanged. | Prior lifecycle observations do not replace the new fixture selection and hourly sequence. |
| RUN.2, `.codex/test-artifacts/245-ox-run2-bounded-world-candidate/load-verification.md` and `report.json` | Decode ownership and checked admission accounting, including device candidate-accounting peaks. | Not process-wide memory or GPU residency measurements. |
| RUN.3, `.codex/test-artifacts/246-ox-run3-trusted-world-composition/README.md` and `world-mapping-matrix.md` | Trusted plane/receiver mapping and the installed Sun pair used for qualitative comparison. | Debug internal proof route and Phoenix input; not RUN.5 Release proof or matching inputs. |
| LS.7 and ATM.7, `.codex/test-artifacts/223-oxls7-production-lighting-integration/README.md` and `.codex/test-artifacts/233-ox-atm7-production-integration/README.md` | Accepted receiver, selected-time lighting, atmosphere and support boundaries. | LS.7 has matched Debug pairs; ATM.7 uses selected SIMULATED Debug replay. Neither is this Release fixture or a new capability proof. |

See [capability ledger](capability-ledger.md) for declaration, omission,
authoring, resource and future-extension rules.

## Actual commands and verification results

| Command or operation | Result |
| --- | --- |
| `adb -s 8AKY0M32X devices -l`; package `dumpsys`; `pm path`; pull installed APK; `sha256sum`; `apksigner verify --print-certs` | **Pass.** Pixel 3 XL and package identity recorded; APK hash and signer matched; final package omitted `DEBUGGABLE`. See `device-preflight.txt`, `resumed-preflight.txt`, and `resume-cleanup-release-install-result.txt`. |
| `./gradlew :app:signingReport --console=plain` | **Pass.** Local Debug signer matched the installed app and both reused artifacts. See `signing-report-no-cache.txt`. |
| Same-signed in-place Debug installation; two direct `run-as` `ls -ld` checks for `shared_prefs/selected_installed_theme.xml` and `files/installed-scene-packs/registered-park-fixture-v3` | **Pass.** Both paths were absent before the resumed fixture import. See `debug-storage-inventory.txt`. |
| Install signed Release in place; `adb push` exact ZIP to the cycle-specific Downloads name; pull/compare SHA-256; open DocumentsUI and select ZIP and installed row | **Pass.** Transfer was 3,919,130 bytes and matched the approved hash; import and explicit selection accepted. See `picker-transfer.txt`, `picker-file-cleanup-verification.txt`, and selection logs. |
| `adb shell input` for timeline double-taps/scrub and NOW; device clock reads; `adb exec-out screencap -p`; `uiautomator dump`; `adb logcat` filtered to `OXReleaseWorld` | **Pass.** Required screen, hierarchy, clock and Release event evidence is retained in this directory. |
| Exact scoped cleanup via same-signed Debug update, force-stop, `run-as` removal of only the two inventoried run-created paths, staged ZIP removal, rotation check, and Release restoration | **Pass with install-method recovery.** `adb install --no-incremental -r` did not complete in 30 seconds; package remained Debuggable. Standard same-signed `adb install -r` completed with `Success`. Final pulled APK hash/signer/flags passed; explicit MainActivity launch logged `startup-restore:no-saved-world`; bundled Urban Park was visible. See `resume-cleanup-inventory.txt`, `resume-cleanup-verification.txt`, `resume-cleanup-release-install-result.txt`, `resume-cleanup-release-logcat.txt`, and `resume-cleanup-release-main.png`. |
| Automated tests and Gradle test tasks | **Not run.** They were not authorized by the approved plan. |
| Commit, push or publication | **Not run.** Gate 3 publication approval remains pending. |

Cleanup removed only the run-created theme preference, fixture root and staged
ZIP. Ordinary timeline selection and normal app cache/catalog activity may
have changed. This is not a whole-device rollback.

## Gate 2 documentation package

The cycle documentation prepared for review is:

- `.codex/test-artifacts/248-ox-run5-release-fixture-acceptance/README.md`
- `.codex/test-artifacts/248-ox-run5-release-fixture-acceptance/capability-ledger.md`
- `.codex/concepts/OX-RUN.5-release-fixture-acceptance/behavior-board.md`
- `.codex/concepts/OX-RUN.5-release-fixture-acceptance/behavior-board.svg` and `.png`
- `.codex/concepts/OX-RUN.5-release-fixture-acceptance/ui-artwork-board.md`
- `.codex/concepts/OX-RUN.5-release-fixture-acceptance/ui-artwork-board.svg` and `.png`
- `docs/ROADMAP.md` OX-RUN.5 status, advanced from NEXT to ACTIVE for this cycle
- `.codex/plans/248-ox-run5-release-fixture-acceptance.md` checkpoint and `.codex/current.md` stage pointer

The PNG/XML/log files under this artifact directory are the original evidence
linked above. The owner approved the original Gate 2 implementation and
documentation package on 2026-12-29. This revision records the tracked PACK.5
reference correction before owner re-review.
