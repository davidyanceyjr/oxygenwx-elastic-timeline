# OX-PACK.5 inventory and verification record

Cycle `243-ox-pack5-definition-acceptance`; slice `OX-PACK.5`.
All commands ran from the repository root on 2026-12-27. The full build and
Gradle output logs and the fresh XML test report are retained in this directory.

## Input state and reproducible archive

Before building, this fixture-source check exited `0`:

```bash
git diff --quiet HEAD -- \
  docs/scene-pack-examples/multi-plane-fixture-v3 \
  docs/scene-pack-examples/multi-plane-fixture-v3.json \
  app/src/main/res/drawable-nodpi/urban_park_background.png \
  app/src/main/res/drawable-nodpi/urban_park_middleground.png \
  app/src/main/res/drawable-nodpi/urban_park_foreground_matte.png \
  app/src/main/res/drawable-nodpi/urban_park_walkway_solar_mask.png
```

Those fixture sources had no worktree changes. After the test, the
broader approved input check below also exited `0`, including decoder,
validator, installer, v2 candidate loader and fixtures. The output archive and
build log did not exist before the build.

```bash
git diff --quiet HEAD -- \
  docs/scene-pack-examples/multi-plane-fixture-v3 \
  docs/scene-pack-examples/multi-plane-fixture-v3.json \
  docs/scene-pack-examples/first-city-canopy-baseline \
  docs/scene-pack-examples/first-city-canopy-olive \
  app/src/main/java/com/oxygen/weather/timeline/data/scenepack/ScenePackManifestDecoder.kt \
  app/src/main/java/com/oxygen/weather/timeline/data/scenepack/ScenePackResourceValidator.kt \
  app/src/main/java/com/oxygen/weather/timeline/data/scenepack/ScenePackInstaller.kt \
  app/src/main/java/com/oxygen/weather/timeline/ui/OlivePackCandidate.kt \
  app/src/test/java/com/oxygen/weather/timeline/data/scenepack/ScenePackResourceValidatorTest.kt \
  scripts/build_scene_pack.py
```

Result: exit `0`; the tracked builder, validator, decoder, installer, v2
candidate, focused test and fixture sources remained unchanged.

The authorized builder command ran once:

```bash
python scripts/build_scene_pack.py \
  --source docs/scene-pack-examples/multi-plane-fixture-v3 \
  --output .codex/test-artifacts/243-ox-pack5-definition-acceptance/registered-park-fixture-v3.zip
```

Result: exit `0`; builder reported manifest version `3` and OX-54 identity
`sha256:afafd444b9393f118ee60ee9505fff8ef95ccc022dbb430b53fa521f4a68f50e`.

The approved comparison ran once:

```bash
cmp .codex/test-artifacts/240-ox-pack2-deterministic-builder/registered-park-fixture-v3-a.zip \
  .codex/test-artifacts/243-ox-pack5-definition-acceptance/registered-park-fixture-v3.zip
```

Result: exit `0`, no output. Both archives are 3,919,130 bytes with SHA-256
`e2cf08717c82ee1b0522816b0b0adf21bae975a842273e5286c7cd5840576075`.

## Read-only archive and source inventory

The standard-library inspector ran as:

```bash
python3 .codex/test-artifacts/243-ox-pack5-definition-acceptance/inspect_archive.py
```

It rejects duplicate manifest keys and checks the exact ZIP member set/order,
single-disk EOCD, stored method, fixed timestamps, empty flags/extras/comments,
member hashes, standalone manifest equality, per-resource digest declarations,
byte equality against both fixture and app-owned sources, PNG signature/IHDR,
and checked pixel/RGBA arithmetic. It wrote
`fixture-inventory.json`. Result: pass; 5 archive members, 355 central-directory
bytes, 1,736 manifest bytes, 3,916,742 encoded resource bytes, four 887 × 1774
8-bit RGBA PNGs, 1,573,538 pixels per resource, and 25,176,608 total estimated
RGBA8888 bytes. Its `budget_checks` also computes each resource's headroom,
archive/entry/directory/pixel-limit headroom, maximum RGBA arithmetic, and the
two-fixture decoded-plus-encoded arithmetic. It records that the 58,186,700-byte
two-set arithmetic is 7,855,052 bytes above the provisional 48 MiB figure,
without claiming a measured live peak. The four payload hashes, member hashes
and source paths are in the JSON output and tracked acceptance document.

This inspection does not inflate PNG IDAT data. It does not claim pixel-stream
decodability or runtime bitmap admission.

## Focused validator test

The exact approved command ran once with forced tasks and cache bypass:

```bash
OX_PACK3_ARCHIVE="$PWD/.codex/test-artifacts/243-ox-pack5-definition-acceptance/registered-park-fixture-v3.zip" \
./gradlew :app:testDebugUnitTest --rerun-tasks --no-build-cache \
  --tests 'com.oxygen.weather.timeline.data.scenepack.ScenePackResourceValidatorTest.acceptsTheRealV3FixtureAsAnImmutableCompleteResourceSet'
```

Recorded run interval: `2026-12-27T17:15:06Z`–`2026-12-27T17:16:34Z`. Result:
exit `0`, `BUILD SUCCESSFUL`, 43 actionable tasks executed. Fresh report
`app/build/test-results/testDebugUnitTest/TEST-com.oxygen.weather.timeline.data.scenepack.ScenePackResourceValidatorTest.xml`
contains exactly the selected method: 1 test, 0 skipped, 0 failures, 0 errors.
The report copy is `selected-validator-test-report.xml`. Existing Kotlin
warnings were emitted in unrelated catalog/test code and the existing scene
pack decoder/validator; they did not affect the run.

The selected test compares all four returned resources to the archive,
validates each declared digest and the exact complete member set, checks the
recorded OX-54 identity, and verifies that mutation of a returned map/array
does not change later reads.

## Documentation and workflow checks

The behavior board was rendered from its editable DOT source:

```bash
dot -Tsvg .codex/test-artifacts/243-ox-pack5-definition-acceptance/behavior-board.dot \
  -o .codex/test-artifacts/243-ox-pack5-definition-acceptance/behavior-board.svg
dot -Tpng .codex/test-artifacts/243-ox-pack5-definition-acceptance/behavior-board.dot \
  -o .codex/test-artifacts/243-ox-pack5-definition-acceptance/behavior-board.png
DISPLAY=:0 feh --auto-zoom .codex/test-artifacts/243-ox-pack5-definition-acceptance/behavior-board.png
```

Result: both render commands exited `0`; the rendered PNG was visually
inspected on display `:0`. This is review of the board artifact, not installed
application evidence.

Additional authorized checks passed:

| Command | Result |
| --- | --- |
| `git diff --check` | Exit `0`; no whitespace errors in tracked changes. |
| `python3 .codex/test-artifacts/243-ox-pack5-definition-acceptance/check_docs.py` | Pass; no trailing whitespace in the package's text files and every local Markdown link resolves. |
| `python scripts/dev.py workflow` | Exit `0`; workflow scaffold valid, cycle active at `DOCUMENT`, Gate 1 approved, Gate 2 pending, publication pending. |

The initial `python scripts/codex_cycle.py approve-plan --approved-by owner
--approved-on 2026-12-27` attempt was rejected because the current cycle pointer
was still `PAUSED`. The owner decision was recorded, the cycle resumed, and
Gate 1 approval plus activation then succeeded. This was a workflow-state
transition; it did not change application or test sources.

## Reused predecessor evidence and limits

PACK.4's unchanged
[`validator-evidence.md`](../242-ox-pack4-multiresource-validation/validator-evidence.md)
records accepted v2 baseline and Olive candidates and the injected final
resource read failure: `READ_FAILURE` after prior members passed, with no
accepted partial set. The PACK.4 resource validator and test sources remained
unchanged for this cycle. The same report records membership, digest, PNG/IHDR,
v2 limit and finite v3-limit results. PACK.3's decoder report records that
omitting `world.sky.fixed-tint` with no `skyProfile` returns a typed v3
declaration with a null profile.

Source review of `ScenePackInstaller.install` confirms that `AcceptedV3`
returns `REJECTED` with `OX91_MANIFEST_REJECTED` before the accepted write
path. No installer test, install, device run, bitmap decode, IDAT inflation,
memory profiling, candidate-overlap measurement, or broad test suite was run
for OX-PACK.5.
