# OX-PACK.3 manifest decoder evidence

Cycle: `241-ox-pack3-versioned-manifest-decoder`

Slice: `OX-PACK.3`

Gate: 2 documentation candidate; owner approval pending.

## Implemented boundary

`ScenePackManifestDecoder` now returns the existing `Accepted` v2 value or a
separate `AcceptedV3` typed declaration. A top-level integer v2 signature
routes into the original v2 parser. Non-v2 input must be well-formed UTF-8;
only `(manifestVersion, rendererPolicyVersion) = (3,2)` selects the closed v3
schema. V2 retains its 128-token parser limit. Preflight and v3 parsing are
bounded to 256 tokens and depth 4, with the existing 16 KiB input ceiling.

The current resource validator accepts only the v2 result. It returns
`MANIFEST_REJECTED` for `AcceptedV3` immediately after reading the manifest.
The synthetic ZIP case and the PACK.2 archive probe both recorded exactly one
member read, `manifest.json`.

## Typed fixture result

The decoder accepted
`docs/scene-pack-examples/multi-plane-fixture-v3/manifest.json` as:

| Field | Value |
| --- | --- |
| Identity | `registered-park-fixture-v3`, manifest `3`, world `registered-multi-plane`, engine `1`, renderer policy `2` |
| Required capabilities | `world.planes.image-png`, `world.receiver.mask-png` (order independent) |
| Optional capability | `world.sky.fixed-tint` |
| Canvas | `887 × 1774` |
| Planes | Background → `plane-background`; Middleground → `plane-middleground`; Foreground → `plane-foreground` |
| Receiver | `receiver-walkway`, Foreground, half-open bounds `(298,1208,698,1773)` |
| Sky profile | `skyTintArgb=1715299214`, `horizonTintArgb=1724023656` |

| Reference ID | Path | SHA-256 |
| --- | --- | --- |
| `plane-background` | `assets/world/background.png` | `518a1f7d051c5d034324ff41ef4c9d9bdc9793cad77dfa6d8e1d81efcfae2f85` |
| `plane-middleground` | `assets/world/middleground.png` | `335b83c9f9a7e9fab5e0f6f72c2909b24bc8ce50d7d8e0f79ab672beb9bab0dd` |
| `plane-foreground` | `assets/world/foreground.png` | `793d571aee363a2389172d11c3d4fc3c5e14f32bffec063424f958191941e183` |
| `receiver-walkway` | `assets/world/walkway-mask.png` | `1f80e96a26af799194dec87f206f507434d5a6f688a513c5811de0829f3f2bed` |

The accepted lists are unmodifiable copies. A derivative with the optional sky
capability and `skyProfile` both absent also decoded successfully, with a null
profile.

## Rejection and compatibility matrix

| Case | Observed result | Test evidence |
| --- | --- | --- |
| Existing v2 sentinel `(2,1)` | `Accepted`; original exact identity and one asset are retained | `decodesTheSupportedManifestDeclaration` |
| Mixed v2-signature pairs | Existing v2 parser rejects unsupported values | `dispatchesVersionPairsAndKeepsV2SignatureRejections` |
| V2-shaped object with `(3,2)` | `INVALID_MANIFEST` | `dispatchesVersionPairsAndKeepsV2SignatureRejections` |
| Complete unsupported integer pair | `UNSUPPORTED_VERSION` | `dispatchesVersionPairsAndKeepsV2SignatureRejections` |
| Missing or wrongly typed v3 version fields | `INVALID_MANIFEST` | `dispatchesVersionPairsAndKeepsV2SignatureRejections` |
| V3 engine compatibility other integer | `UNSUPPORTED_VERSION` | `mapsV3EngineCompatibilityTypesAndValuesPrecisely` |
| V3 engine compatibility missing or wrong type | `INVALID_MANIFEST` | `mapsV3EngineCompatibilityTypesAndValuesPrecisely` |
| Unknown required or optional capability | `UNSUPPORTED_CAPABILITY` | `rejectsUnknownV3CapabilitiesAndInvalidCapabilityShape` |
| Wrong capability shape or duplicate required ID | `INVALID_MANIFEST` | `rejectsUnknownV3CapabilitiesAndInvalidCapabilityShape` |
| Duplicate key or trailing JSON | `MALFORMED_JSON` | `rejectsMalformedDuplicateAndTrailingJson` |
| Invalid UTF-8 or valid UTF-16 on a v3 path | `MALFORMED_JSON` | `rejectsInvalidUtf8OnV3ButPreservesV2ParserEncodingBehavior` |
| Valid UTF-16 v2 input | Accepted through the existing v2 parser | `rejectsInvalidUtf8OnV3ButPreservesV2ParserEncodingBehavior` |
| Invalid v3 reference, role, geometry, or sky declaration | `INVALID_MANIFEST` | `rejectsMalformedV3ReferencesRolesGeometryAndSkyValues` |
| Byte, nesting, v2 token, v3 preflight token, and post-128 syntax limits | `LIMIT_EXCEEDED` | `rejectsManifestByteNestingAndTokenLimitOverruns` |
| Caller stream failure | `INPUT_READ_FAILURE`; partial bytes are discarded | `reportsStreamReadFailureWithoutParsingPartialBytes` |
| V3 manifest sent to current resource validator | `MANIFEST_REJECTED`; only `manifest.json` is read | `rejectsV3ArchiveBeforeResourceReads` |

## Verification

Exact authorized command:

```bash
OX_PACK3_ARCHIVE=/home/opsman/project_git/oxygenwx-elastic-timeline/.codex/test-artifacts/240-ox-pack2-deterministic-builder/registered-park-fixture-v3-a.zip ./gradlew :app:testDebugUnitTest --tests 'com.oxygen.weather.timeline.data.scenepack.ScenePackManifestDecoderTest' --tests 'com.oxygen.weather.timeline.data.scenepack.ScenePackResourceValidatorTest.rejectsV3ArchiveBeforeResourceReads'
```

The command first exited `0` with `BUILD SUCCESSFUL`. A follow-up acceptance
matrix review found that the `(3,1)` mixed pair assertion was missing; that
case was added to the existing dispatch test, then the same authorized command
was run once more and again exited `0` with `BUILD SUCCESSFUL`. The final
decoder report contains 19 tests, zero failures, and one skip (the pre-existing
generated-v2-archive test was skipped because `OX26_PACK_ARTIFACT` was unset).
The selected validator test passed. Its synthetic ZIP and supplied real
archive each recorded exactly one member read, `manifest.json`.

The supplied PACK.2 archive is 3,919,130 bytes with SHA-256
`e2cf08717c82ee1b0522816b0b0adf21bae975a842273e5286c7cd5840576075`. The
fixture manifest is 1,736 bytes with SHA-256
`1a84944f092e590316d7652222a0022d0a6a8ff006b7e7658bd5981887648c42`.
`git diff --check` passed. The compiler reported a deprecation warning for
Jackson's `currentName` property in the new preflight code and existing
unnecessary-safe-call warnings in `ScenePackResourceValidator`; the build and
tests passed.

## Source review and limits

- The v2 validation body, `ScenePackManifest`, and `Accepted` result remain
  separate from v3; the only consumer handoff change is the explicit early
  `AcceptedV3` rejection.
- V3 validation is structural. It checks declarations, relationships, and
  budgets, but does not read ZIP members, inspect PNG bytes, compare digests,
  or activate a world.
- PACK.4 owns archive membership, confinement, PNG metadata, and resource
  digests. RUN.3 owns the trusted runtime mapping and pre-activation behavior.
- No broad test suite, Android build, device run, commit, or publication was
  performed.

## Board files

- Editable behavior board: `behavior-board.dot`
- Rendered behavior board: `behavior-board.svg` and `behavior-board.png`
- Board evidence notes: `behavior-board.md`
- UI artwork: not applicable; this slice changes no visible behavior.

The complete Gate 2 documentation package is awaiting owner review and
approval.
