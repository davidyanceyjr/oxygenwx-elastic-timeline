# Cycle 250 · OX-OBJ.2 bounded wind debris

Date: 2026-12-30
Roadmap item: OX-OBJ.2

## Result

The Registered Park v5 scene pack adds three transparent PNG components while
keeping its four source plane/receiver PNGs byte-identical to v4. Trusted app
code draws exactly three instances during a supported, non-calm wind pair:
the single leaf behind Middleground, the leaf cluster between Middleground and
Foreground, and the dust wisp in front of Foreground. Selected-time path
integration drives their positions and depth-specific speeds. Re-evaluating the
same selected evidence and viewport produces the same positions. Calm or
unsupported wind and reduced motion suppress the draws.

The scene was installed in the non-debuggable Release on Pixel 3 XL
`8AKY0M32X` (Android 12, SDK 31). The v5 pack restored with its exact content
identity. Matched hourly captures and scoped Release traces show two different
selected instants in the same supported wind pair.

## Pack and compatibility

| Item | Observed value |
| --- | --- |
| Pack ID | `registered-park-wind-debris-v5` |
| Manifest / renderer policy | `(5, 4)` |
| Capability | `world.wind-debris.sprites-png` |
| References | 7 total: 4 existing planes/receiver + 3 sprites |
| Content identity | `sha256:31010d924d3457a83de488fd9a8c3072e2c94a0bb6d1da6db9d316e725b93203` |
| Archive | `registered-park-wind-debris-v5.zip`, 3,969,514 bytes |
| Archive SHA-256 | `f3c4ab8b4634995d9019e0e39cc7d59bc0e11bd197a7f11d784199c83c956a2b` |
| Candidate accounting estimate | 25,347,488 decoded RGBA8888 bytes |
| Encoded resources | 3,965,412 bytes across all 7 resources |

Rebuild from the editable source pack with:

```sh
python3 scripts/build_scene_pack.py \
  --source docs/scene-pack-examples/multi-plane-fixture-v5 \
  --output /tmp/registered-park-wind-debris-v5.zip
```

The rebuilt archive SHA-256 matches the registered archive above. Without the
optional capability, the v5 shape remains the four existing references and
omits `windDebrisSprites`; with it, the strict array has exactly three entries
and the record has seven references. Existing v2–v4 record shapes and exact
fixture identities remain covered by the focused suites. The v4 builder output
remains `23236887a84cdafae1962949858af67c9085ff24db05cc4b534f555624cd106e`
with content identity
`sha256:b307a66597a3551ce13f1ded37b153f7ed11dfd195f9fb4ce34ca4bd76e48e2e`.

The v4 base-resource SHA-256 values are unchanged in v5:

| Resource | SHA-256 |
| --- | --- |
| Background | `518a1f7d051c5d034324ff41ef4c9d9bdc9793cad77dfa6d8e1d81efcfae2f85` |
| Middleground | `335b83c9f9a7e9fab5e0f6f72c2909b24bc8ce50d7d8e0f79ab672beb9bab0dd` |
| Foreground | `793d571aee363a2389172d11c3d4fc3c5e14f32bffec063424f958191941e183` |
| Walkway receiver | `1f80e96a26af799194dec87f206f507434d5a6f688a513c5811de0829f3f2bed` |

## Sprite resources

Editable SVG sources live in
[`docs/scene-pack-examples/wind-debris-artwork/`](../../../docs/scene-pack-examples/wind-debris-artwork/README.md).
The app owns depth, scale, phase, speed, alpha, and motion policy.

| Sprite | PNG size | Alpha bounds | Nonzero alpha pixels | Encoded bytes | Decoded estimate | PNG SHA-256 |
| --- | ---: | --- | ---: | ---: | ---: | --- |
| Single leaf | 112 × 92 | `[0,9..99,92)` | 4,523 | 13,456 | 41,216 | `6bbb56b09064b053f2701878f91e4e2063673e313c816abc194a2bdf19e700e7` |
| Leaf cluster | 148 × 112 | `[15,7..128,93)` | 4,630 | 14,533 | 66,304 | `2ce5dce5052148848a2c3361923b7a0d47c0d9645ee627ef4b75ee202b55b805` |
| Dust wisp | 180 × 88 | `[0,0..180,80)` | 9,153 | 20,681 | 63,360 | `7f4e7b26a55a2fbd03497feef64730f6c5a5dd9031d7384e4a6393f40d19a3b3` |
| **Three sprites** |  |  |  | **48,670** | **170,880** |  |

All three are non-interlaced RGBA8 PNGs with transparent pixels. They fit
existing per-resource, candidate, and RUN.2 admission limits. No plane or
receiver bytes were edited. Existing cloud artwork and motion remain as they
were.

## Renderer behavior

Draw order follows app-owned composition roles:

`BACKGROUND → WEATHER_SKY / atmosphere → single leaf → MIDDLEGROUND → leaf cluster → FOREGROUND → existing fixture / WALKWAY_RESPONSE → dust wisp`

| Depth band | Asset | Width cap | Speed multiplier | Alpha |
| --- | --- | ---: | ---: | ---: |
| Behind Middleground | Single leaf | 4.125% viewport width | 0.55× | 0.68 |
| Between Middleground and Foreground | Leaf cluster | 9.43% viewport width | 1.00× | 0.84 |
| In front of Foreground | Dust wisp | 15% viewport width | 1.45× | 0.94 |

Each width cap preserves the PNG aspect ratio; all draws wrap and clip within
the actual scene viewport. The trusted code uses the paired canonical wind
speed/direction track, caps its speed fraction at 50 km/h, converts the
wind-from bearing to a downwind Canvas vector, and integrates from the track's
start. The pack contains no path, phase, size, timing, or draw-count fields.

## Installed Release evidence

| Item | Observed value |
| --- | --- |
| Device | Pixel 3 XL `8AKY0M32X`, Android 12 / SDK 31 |
| Screen | 1440 × 2960 px; rotation 0 |
| Package | `com.oxygen.weather.timeline` `0.1.0-prototype`, versionCode 1 |
| Installed flags | `HAS_CODE ALLOW_CLEAR_USER_DATA`; `DEBUGGABLE` absent |
| APK signer SHA-256 | `bacfd98b5332deaee1f3b424cd7a386268c92045aa847b516beef2b6899112ab` |
| Local signed APK SHA-256 | `a5209fa55b9d5f801a8bc017cbfd3753a55be176d45d800e5279dcc52ac00786` |
| Restored content identity | `sha256:31010d924d3457a83de488fd9a8c3072e2c94a0bb6d1da6db9d316e725b93203` |
| Retained decoded bytes | 25,347,488 |

The final matched captures are
[`installed-three-sprite-hourly-a.png`](installed-three-sprite-hourly-a.png)
and [`installed-three-sprite-hourly-b.png`](installed-three-sprite-hourly-b.png),
with corresponding `.xml` hierarchies and `.json` capture sidecars. The first
is the later selected time. Both show the same pack, location label, scene,
hourly timeline mode, and active wind pair. The sidecar labels are requests;
the XML and Release trace verify the actual selected state.

| State | Selected instant | Active wind pair | Speed / wind-from | Displacement `(x,y)` viewport lengths | Assets / instances |
| --- | --- | --- | --- | --- | --- |
| Earlier | `2026-12-30T20:14:20.257994Z` (2:14:20 PM CST) | `[20:00Z,21:00Z)` | 8.4 km/h / 86° | `(37.5802736387, -36.0826892865)` | 3 / 3 |
| Later | `2026-12-30T20:26:25.055357281Z` (2:26:25 PM CST) | `[20:00Z,21:00Z)` | 8.4 km/h / 86° | `(37.5465321550, -36.0803298521)` | 3 / 3 |

Both events come from process `29688` in
[`release-scene-trace-final.log`](release-scene-trace-final.log). The two
selected instants use the same half-open wind pair, speed, bearing, pack
identity, process, and 1440 × 2733 scene viewport. Their integrated path
values differ with selected time; the Release renderer reports three sprite
assets and three draw instances. Scene-trace events intentionally omit
location and catalog identifiers; the matching screenshot/XML capture shows
Chicago and the same 2 mph southeast readout.

Earlier files named `installed-trace-*`, `installed-traced-current.*`,
`release-scene-trace.log`, and `release-scene-trace-latest.log` are checkpoints
from the interim nine-instance renderer. The
`release-scene-trace-three-instance-pre-phase-adjustment.log` records the
three-instance renderer before its last visual phase adjustment. Keep these as
implementation checkpoints; the final three-instance evidence above is
authoritative.

## Verification

The focused Debug suite ran 83 tests with no failures or errors. One optional
artifact-backed test was assumption-skipped because `OX26_PACK_ARTIFACT` was
not supplied; the other 82 tests passed. The focused Release suite ran 12 tests
with no skips, failures, or errors. Release APK assembly also passed.

Commands:

```sh
OX91_PACK_BASELINE_ARTIFACT="$PWD/.codex/test-artifacts/163-ox91-pack-resource-validation/first-city-canopy-baseline-v2.zip" \
OX91_PACK_OLIVE_ARTIFACT="$PWD/.codex/test-artifacts/163-ox91-pack-resource-validation/first-city-canopy-olive-v2.zip" \
OX_PACK3_ARCHIVE="$PWD/.codex/test-artifacts/243-ox-pack5-definition-acceptance/registered-park-fixture-v3.zip" \
./gradlew :app:testDebugUnitTest \
  --tests 'com.oxygen.weather.timeline.data.scenepack.ScenePackManifestDecoderTest' \
  --tests 'com.oxygen.weather.timeline.data.scenepack.ScenePackResourceValidatorTest' \
  --tests 'com.oxygen.weather.timeline.data.scenepack.ScenePackInstallerTest' \
  --tests 'com.oxygen.weather.timeline.data.scenepack.ApprovedWorldReleasePolicyTest' \
  --tests 'com.oxygen.weather.timeline.ui.WorldPackCandidateTest' \
  --tests 'com.oxygen.weather.timeline.ui.WorldPackCompositionTest' \
  --tests 'com.oxygen.weather.timeline.presentation.scene.SemanticScenePlanWindPairTest' \
  --tests 'com.oxygen.weather.timeline.ui.WindDebrisRendererTest' --console=plain

./gradlew :app:testReleaseUnitTest -PoxygenTestBuildType=release \
  --tests 'com.oxygen.weather.timeline.data.scenepack.ApprovedWorldReleasePolicyTest' \
  --tests 'com.oxygen.weather.timeline.ui.ReleaseWorldSelectionTest' \
  --tests 'com.oxygen.weather.timeline.ui.ReleaseObservationLedgerTest' \
  :app:assembleRelease --console=plain
```

The Release was updated in place with `adb -s 8AKY0M32X install -r` using the
existing signer; no app data was cleared. `scripts/dev.py screenshot` wrote the
final screenshot sidecars. `adb shell uiautomator dump` supplied the matching
timeline and wind readouts. The trace logger used the `OXReleaseWorld` tag.

## Limits and scope

Visual evidence is one installed Release on one Pixel 3 XL, using one supported
wind pair and two selected instants. It demonstrates the component order and
selected-time movement for this fixture and viewport; it is not a broad device
performance or graphics benchmark. Cloud redesign remains a later slice.
The implementation was committed and pushed to `origin/main` as
`41c401b19f503b52dde640f70b3200aefaeeb735` after the user authorized
publication.
