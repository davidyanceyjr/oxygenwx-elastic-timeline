# OX-RUN.2 load verification

## Exact fixture and target

- Source archive: `.codex/test-artifacts/243-ox-pack5-definition-acceptance/registered-park-fixture-v3.zip`
- SHA-256: `e2cf08717c82ee1b0522816b0b0adf21bae975a842273e5286c7cd5840576075` (matches the plan's expected hash)
- Device: authorized Pixel 3 XL, `8AKY0M32X`
- Installed proof entry: debug-only `com.oxygen.weather.timeline/.data.debug.DebugWorldCandidateProofActivity`
- App-private fixture/report: `files/ox-run2-proof/fixture.zip` and `files/ox-run2-proof/report.json`

## Commands and results

| Command | Result |
| --- | --- |
| `sha256sum .codex/test-artifacts/243-ox-pack5-definition-acceptance/registered-park-fixture-v3.zip` | Pass; exact expected fixture SHA-256 |
| `adb devices -l` | Pass; `8AKY0M32X` listed as an authorized device |
| `./gradlew :app:testDebugUnitTest --tests 'com.oxygen.weather.timeline.ui.WorldPackCandidateTest'` | Pass; Gradle task was up-to-date on the recorded rerun; JUnit report has 9 tests, 0 skipped, 0 failures, 0 errors |
| `./gradlew :app:assembleDebug` | Pass; debug APK assembled (task up-to-date on the recorded rerun) |
| `git diff --check` | Pass |
| `python scripts/dev.py workflow` | Pass; workflow scaffold validated with cycle 245 in DOCUMENT and publication pending |
| `adb -s 8AKY0M32X install -r app/build/outputs/apk/debug/app-debug.apk` | Pass; streamed install succeeded |
| `adb -s 8AKY0M32X shell run-as com.oxygen.weather.timeline mkdir -p files/ox-run2-proof` | Pass |
| `adb -s 8AKY0M32X exec-in run-as com.oxygen.weather.timeline sh -c 'cat > files/ox-run2-proof/fixture.zip' < .codex/test-artifacts/243-ox-pack5-definition-acceptance/registered-park-fixture-v3.zip` | Pass; transfer completed from the exact hashed archive |
| `adb -s 8AKY0M32X shell am start -W -n com.oxygen.weather.timeline/.data.debug.DebugWorldCandidateProofActivity` | Pass; `Status: ok`, activity completed |
| `adb -s 8AKY0M32X exec-out run-as com.oxygen.weather.timeline cat files/ox-run2-proof/report.json` | Pass; report extracted here; `passed` is true and actual fixture hash matches expected |

The focused unit tests cover checked fixture/maximum arithmetic and overflow,
resolver size metadata immutability, resource set and allocation rejection,
registration and optional-sky snapshots, opaque-plane/receiver alpha policy,
two-owner admission, partial cleanup and idempotent close, cancellation after
two fake resources, and cancelled handoff cleanup.

## Actual device report

The report records pack `registered-park-fixture-v3`, version
`run2-device-proof-v1`, content identity
`sha256:afafd444b9393f118ee60ee9505fff8ef95ccc022dbb430b53fa521f4a68f50e`,
roles Background, Middleground, Foreground, and optional sky present. Candidates
A and B each decoded all four 887 × 1774 `ARGB_8888` resources. Every bitmap
was alpha-capable, immutable, premultiplied, and used 6,294,152 allocation
bytes. Encoded resource bytes totaled 3,916,742 B; decoded allocations totaled
25,176,608 B per candidate.

| Observation | Actual result |
| --- | ---: |
| Candidate A cold refined/accounted peak | 40,352,820 B |
| Candidate B while A remained retained | 65,529,428 B |
| Candidate B close | all four B images recycled; A remained valid; one slot and 25,176,608 B retained |
| Cancellation after acquired resource 2 | attempt cancelled; both temporary images recycled; A remained valid; temporary slot released |
| Candidate A repeated close | all images recycled; 0 live slots; 0 retained decoded bytes; no decode in flight |
| Decode worker | `DefaultDispatcher-worker-3` |

The report's `reservedWorstCaseBytes` was 59,768,832 B for cold A and
84,945,440 B for B while A was retained. Exact refined peaks stayed below the
100,663,296 B (96 MiB) ceiling.

## Limits

This proves the approved fixture and cooperative cancellation/ownership path
on one Pixel 3 XL. It does not measure process RSS, total heap peak, frame
timing, allocator overhead, native decoder interruption, process-death
cleanup, GPU upload/residency, or other devices. The approved decode scratch
reserve remains a policy assumption. No production world was activated and
there is no visible UI behavior to capture.

## Raw outputs

- `report.json`
- `selected-test-report.xml`
- `focused-test.log`
- `debug-build.log`
- `device-install.log`
- `device-proof-root.log`
- `device-fixture-transfer.log`
- `device-proof-start.log`
- `fixture-sha256.log`
- `adb-devices.log`
