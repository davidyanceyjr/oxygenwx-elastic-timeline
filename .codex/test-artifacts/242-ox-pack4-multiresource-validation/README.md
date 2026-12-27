# OX-PACK.4 implementation evidence

Cycle: `242-ox-pack4-multiresource-validation`  
Slice: `OX-PACK.4` — Validate multi-resource archive identity and finite admission  
Owner Gate 1 approval: received in the 2026-12-27 conversation  
Current gate status: recorded in the cycle plan

## Result

The validator accepts the PACK.2 v3 archive as one complete typed declaration,
four exact resource byte arrays, and the recorded OX-54 identity. V3 resource
bytes are privately owned by the accepted value and copied on access. The v2
acceptance path and its identity and size behavior remain covered by the
baseline and olive artifact checks. The installer returns its existing
`OX91_MANIFEST_REJECTED` reason for an `AcceptedV3` result before entering the
write path.

## Changed files

- `.codex/current.md`
- `.codex/plans/242-ox-pack4-multiresource-validation.md`
- `.gitignore`
- `app/src/main/java/com/oxygen/weather/timeline/data/scenepack/ScenePackResourceValidator.kt`
- `app/src/main/java/com/oxygen/weather/timeline/data/scenepack/ScenePackInstaller.kt`
- `app/src/test/java/com/oxygen/weather/timeline/data/scenepack/ScenePackResourceValidatorTest.kt`
- `docs/ROADMAP.md`
- `docs/SCENE_PACK_RESOURCE_VALIDATION.md`
- `.codex/test-artifacts/242-ox-pack4-multiresource-validation/README.md`
- `.codex/test-artifacts/242-ox-pack4-multiresource-validation/validator-evidence.md`
- `.codex/test-artifacts/242-ox-pack4-multiresource-validation/behavior-board.dot`
- `.codex/test-artifacts/242-ox-pack4-multiresource-validation/behavior-board.svg`
- `.codex/test-artifacts/242-ox-pack4-multiresource-validation/behavior-board.png`

## Verification

The exact approved focused command ran once from the repository root:

```bash
OX91_PACK_BASELINE_ARTIFACT="$PWD/.codex/test-artifacts/163-ox91-pack-resource-validation/first-city-canopy-baseline-v2.zip" \
OX91_PACK_OLIVE_ARTIFACT="$PWD/.codex/test-artifacts/163-ox91-pack-resource-validation/first-city-canopy-olive-v2.zip" \
OX_PACK3_ARCHIVE="$PWD/.codex/test-artifacts/240-ox-pack2-deterministic-builder/registered-park-fixture-v3-a.zip" \
./gradlew :app:testDebugUnitTest --tests 'com.oxygen.weather.timeline.data.scenepack.ScenePackResourceValidatorTest'
```

Observed result: `BUILD SUCCESSFUL`; 20 tests, 0 skipped, 0 failures, 0
errors. The full per-case evidence and boundaries are in
[`validator-evidence.md`](validator-evidence.md).

The board shows source-backed validator branches and the installer/Olive
consumer boundary. Review the [PNG](behavior-board.png), [SVG](behavior-board.svg),
or editable [DOT source](behavior-board.dot). It is not an installed-product
capture. No UI or device behavior was in scope. PNG IDAT data was not inflated;
no live memory use or candidate overlap was measured.
