# Validator evidence

Cycle: `242-ox-pack4-multiresource-validation`  
Slice: `OX-PACK.4`  
Evidence source: implementation and focused unit tests in the installed source tree

## PACK.2 fixture inventory

The test used the existing archive at
`.codex/test-artifacts/240-ox-pack2-deterministic-builder/registered-park-fixture-v3-a.zip`.
It contains one root manifest and exactly the four declared resources.

| Member | Uncompressed bytes | Manifest SHA-256 |
| --- | ---: | --- |
| `manifest.json` | 1,736 | Not a declared resource |
| `assets/world/background.png` | 1,176,132 | `518a1f7d051c5d034324ff41ef4c9d9bdc9793cad77dfa6d8e1d81efcfae2f85` |
| `assets/world/middleground.png` | 1,000,733 | `335b83c9f9a7e9fab5e0f6f72c2909b24bc8ce50d7d8e0f79ab672beb9bab0dd` |
| `assets/world/foreground.png` | 1,726,943 | `793d571aee363a2389172d11c3d4fc3c5e14f32bffec063424f958191941e183` |
| `assets/world/walkway-mask.png` | 12,934 | `1f80e96a26af799194dec87f206f507434d5a6f688a513c5811de0829f3f2bed` |

The resource aggregate is 3,916,742 bytes. The uncompressed member total is
3,918,478 bytes. The ZIP file is 3,919,130 bytes and its SHA-256 is
`e2cf08717c82ee1b0522816b0b0adf21bae975a842273e5286c7cd5840576075`.
The accepted manifest canvas is 887 × 1,774. The observed content identity is
`sha256:afafd444b9393f118ee60ee9505fff8ef95ccc022dbb430b53fa521f4a68f50e`.

The acceptance test compared each returned resource with the same archive
member, checked each exact-byte digest against the typed declaration, checked
the exact member set, and matched the recorded OX-54 identity.

## Expected and observed outcomes

| Probe | Expected | Observed |
| --- | --- | --- |
| PACK.2 archive | `AcceptedV3`, typed manifest, four exact resources, recorded identity | Pass; all four archive members and hashes matched |
| Mutate a returned resource array and clear the returned map | Later reads retain original bytes and identity | Pass; fresh reads retained each declared digest and identity |
| Fail the final fixture resource read after prior resources pass | `READ_FAILURE`, with no accepted partial set | Pass; manifest and first three resources were read before the final injected failure |
| Missing or undeclared file | `ARCHIVE_REJECTED` | Pass |
| Safe explicit ancestor directories | Accepted | Pass |
| Declared file/ancestor conflict, including implicit directories and `manifest.json/…` | `ARCHIVE_REJECTED` | Pass |
| Local or central extra fields, central entry comments, or EOCD archive comment | `ARCHIVE_REJECTED` | Pass |
| Valid PNG with declared digest mismatch | `DIGEST_MISMATCH` | Pass |
| Malformed PNG container or IHDR/canvas mismatch | `UNSUPPORTED_RESOURCE` | Pass |
| One v3 resource at 2,097,152 bytes and four-resource aggregate at 8,388,608 bytes | Accepted at inclusive limits | Pass |
| One v3 resource at 2,097,153 bytes | `LIMIT_EXCEEDED` | Pass |
| 17 entries, with the shared legacy ceiling still respected | `LIMIT_EXCEEDED` after manifest read | Pass; only `manifest.json` was read |
| 16,385 central-directory bytes, with the shared legacy ceiling still respected | `LIMIT_EXCEEDED` after manifest read | Pass; only `manifest.json` was read |
| 8,429,569 total archive bytes, entry and central-directory counts below v3 caps | `LIMIT_EXCEEDED` after manifest read | Pass; only `manifest.json` was read |
| Existing v2 baseline and olive artifacts | Accepted with builder-recorded identity and old limits | Pass |
| Existing v2 64-entry and 65,536-byte directory boundaries | Exact cap accepted; one over rejected before central-record scan and `ZipFile` open | Pass |

The 17-entry and 16,385-byte directory probes deliberately use invalid
padding/comment metadata. Those invalidities are below the shared legacy
ceilings; the v3 inventory limit is observed before v3 profile or membership
checks. The total-archive one-over probe uses an EOCD comment to reach exactly
8,429,569 bytes. That comment violates the v3 profile, but the ordered total
archive limit wins before profile checks. These are limit-order probes, not
claims that those invalid archives are otherwise valid.

The four-resource aggregate cannot exceed 8,388,608 bytes while all four
resources stay within the individual 2,097,152-byte cap. The test accepts the
exact aggregate boundary and source inspection confirms checked accumulation
and the aggregate guard; no independently reachable aggregate-only rejection
is claimed.

## V2 and downstream compatibility

The baseline builder identity remains
`sha256:38a4b402d8a997e2c248c52b342bace98bb5553ae15142c072d1524fd9e65e1f`.
The olive builder identity remains
`sha256:f985286099435fe8aab7d2d31beb8c702006b2241ba8c2f71ddd05f507dd665a`.
Their artifact acceptance and existing v2 resource and archive boundary tests
passed in the same focused test class.

Source review confirms `ScenePackInstaller.install` handles `AcceptedV3` by
returning `REJECTED` with `OX91_MANIFEST_REJECTED` before calling the accepted
write path. `OlivePackCandidate` continues to cast only to the v2 `Accepted`
result. No v3 installation, bitmap decoding, or activation path was added.

The v3 checked decoded RGBA8888 estimates are arithmetic inputs for later
handoff, not runtime admission or measured process memory:

| Canvas | Calculation for the four resources | Estimate |
| --- | --- | ---: |
| Fixture, 887 × 1,774 | 887 × 1,774 × 4 × 4 | 25,176,608 bytes |
| Maximum, 2,097,152 pixels | 2,097,152 × 4 × 4 | 33,554,432 bytes |

No live memory or old/new candidate overlap was measured. The validator
checks PNG container framing but does not inflate IDAT or prove image
pixel-stream decodability.

## Verification record

The approved command ran once from the repository root:

```bash
OX91_PACK_BASELINE_ARTIFACT="$PWD/.codex/test-artifacts/163-ox91-pack-resource-validation/first-city-canopy-baseline-v2.zip" \
OX91_PACK_OLIVE_ARTIFACT="$PWD/.codex/test-artifacts/163-ox91-pack-resource-validation/first-city-canopy-olive-v2.zip" \
OX_PACK3_ARCHIVE="$PWD/.codex/test-artifacts/240-ox-pack2-deterministic-builder/registered-park-fixture-v3-a.zip" \
./gradlew :app:testDebugUnitTest --tests 'com.oxygen.weather.timeline.data.scenepack.ScenePackResourceValidatorTest'
```

Observed: exit code 0, `BUILD SUCCESSFUL`; 20 tests, 0 skipped, 0 failures,
0 errors. Gradle emitted three existing unnecessary-safe-call warnings in
`ScenePackResourceValidator.kt`; they did not affect compilation or test
execution.

## Source basis

- `ScenePackResourceValidator.kt`: version dispatch, retained archive lengths,
  v2 path, ordered v3 admission, membership, actual byte reads, PNG/IHDR,
  digest, OX-54 framing, and defensive result copies.
- `ScenePackInstaller.kt`: v3 compatibility rejection before the write path.
- `OlivePackCandidate.kt`: existing v2-only cast boundary.
- `ScenePackResourceValidatorTest.kt`: fixture acceptance, v2 fixtures,
  bounded rejection cases, byte limits, and probe ordering.
- `SCENE_PACK_MANIFEST_V3.md` and `SCENE_PACK_CONTENT_IDENTITY.md`: typed
  declaration, fixture digests, canvas contract, and OX-54 framing.
