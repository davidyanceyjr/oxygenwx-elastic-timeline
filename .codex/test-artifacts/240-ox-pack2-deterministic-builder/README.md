# OX-PACK.2 implementation evidence

Cycle: `240-ox-pack2-deterministic-builder`  
Slice: `OX-PACK.2`  
Gate: 2 documentation package approved by the owner on 2026-12-26.

## Source and fixture

The builder accepts the exact manifest/policy pairs `(2,1)` and `(3,2)`. Inputs
with a top-level v2 signature field route through the existing v2 validator;
that validator admits only `(2,1)` and retains its field-specific rejection
paths. For oversized manifests, the bounded scanner routes immediately when
it sees either v2 signature field, before scanning the remainder of the input.
The v3 source is the approved four-resource fixture under
`docs/scene-pack-examples/multi-plane-fixture-v3/`.

The fixture manifest is byte-identical to
`docs/scene-pack-examples/multi-plane-fixture-v3.json`. Its PNG files are
byte-identical to the app-owned sources identified in the OX-PACK.1 provenance
record. SHA-256 and byte counts:

| Fixture member | Bytes | SHA-256 |
| --- | ---: | --- |
| `assets/world/background.png` | 1,176,132 | `518a1f7d051c5d034324ff41ef4c9d9bdc9793cad77dfa6d8e1d81efcfae2f85` |
| `assets/world/foreground.png` | 1,726,943 | `793d571aee363a2389172d11c3d4fc3c5e14f32bffec063424f958191941e183` |
| `assets/world/middleground.png` | 1,000,733 | `335b83c9f9a7e9fab5e0f6f72c2909b24bc8ce50d7d8e0f79ab672beb9bab0dd` |
| `assets/world/walkway-mask.png` | 12,934 | `1f80e96a26af799194dec87f206f507434d5a6f688a513c5811de0829f3f2bed` |
| `manifest.json` | 1,736 | `1a84944f092e590316d7652222a0022d0a6a8ff006b7e7658bd5981887648c42` |

The four exact PNG paths have narrow `.gitignore` exceptions. They appear as
ordinary untracked files in the current worktree.

## Authorized direct CLI verification

The following commands were run after the final builder and ignore-rule edits.
The three successful invocations each exited `0`.

```bash
python scripts/build_scene_pack.py \
  --source docs/scene-pack-examples/multi-plane-fixture-v3 \
  --output .codex/test-artifacts/240-ox-pack2-deterministic-builder/registered-park-fixture-v3-a.zip

python scripts/build_scene_pack.py \
  --source docs/scene-pack-examples/multi-plane-fixture-v3 \
  --output .codex/test-artifacts/240-ox-pack2-deterministic-builder/registered-park-fixture-v3-b.zip

python scripts/build_scene_pack.py \
  --source docs/scene-pack-examples/first-city-canopy-baseline \
  --output .codex/test-artifacts/240-ox-pack2-deterministic-builder/first-city-canopy-baseline-v2.zip
```

Both v3 invocations reported the same OX-54 identity:
`sha256:afafd444b9393f118ee60ee9505fff8ef95ccc022dbb430b53fa521f4a68f50e`.
Both ZIP files are 3,919,130 bytes with SHA-256
`e2cf08717c82ee1b0522816b0b0adf21bae975a842273e5286c7cd5840576075`; `cmp`
reported identical bytes.

The v2 baseline invocation reported OX-54 identity
`sha256:38a4b402d8a997e2c248c52b342bace98bb5553ae15142c072d1524fd9e65e1f`.
Its 1,260,645-byte archive SHA-256 is
`54f68637584c390743a42c5078a66b04da032058736250e7e02847a57394e07c`, matching
the archived OX-30 baseline byte-for-byte.

The one plan-authorized invalid invocation exited `2`:

```bash
python scripts/build_scene_pack.py \
  --source .codex/test-artifacts/240-ox-pack2-deterministic-builder/invalid-undeclared-source \
  --output .codex/test-artifacts/240-ox-pack2-deterministic-builder/invalid-undeclared-source.zip
```

It printed `Rejected: unexpected.py: undeclared source entry is rejected`.
The requested `.zip` file and its matching temporary-file pattern were absent
after rejection.

## Archive inspection

Read-only inspection used Python's standard-library `zipfile` and `hashlib`.
It confirmed exactly these five members, in UTF-8 path-byte order:

| Member | Bytes | SHA-256 |
| --- | ---: | --- |
| `assets/world/background.png` | 1,176,132 | `518a1f7d051c5d034324ff41ef4c9d9bdc9793cad77dfa6d8e1d81efcfae2f85` |
| `assets/world/foreground.png` | 1,726,943 | `793d571aee363a2389172d11c3d4fc3c5e14f32bffec063424f958191941e183` |
| `assets/world/middleground.png` | 1,000,733 | `335b83c9f9a7e9fab5e0f6f72c2909b24bc8ce50d7d8e0f79ab672beb9bab0dd` |
| `assets/world/walkway-mask.png` | 12,934 | `1f80e96a26af799194dec87f206f507434d5a6f688a513c5811de0829f3f2bed` |
| `manifest.json` | 1,736 | `1a84944f092e590316d7652222a0022d0a6a8ff006b7e7658bd5981887648c42` |

Every member payload matched its source bytes. Members are stored, have the
fixed `1980-01-01 00:00:00` timestamp, Unix creator and version fields set to
20, flags and internal attributes set to zero, external mode `0100644`, and no
extra fields or comments. The archive has no comment and is below the
8,429,568-byte cap.

The source-copy comparison passed for the manifest and all four PNGs. The
first comparison attempt referenced a nonexistent manifest path
`docs/scene-pack-examples/registered-park-v3/manifest.json`; that command
failed on the path lookup. It was corrected to the actual example path above,
and all five byte comparisons passed.

## Verification limits

- Source inspection confirms v2 validation remains the original v2 parser,
  schema, source inventory, and ZIP path. No malformed-v2 CLI matrix was run.
- Automated tests, Android builds, and device runs were not run; the plan did
  not authorize them.
- PNG validation checks the bounded container profile and CRCs. It does not
  inflate image data or decode pixels.
- The archive is declarative data. This result does not prove trusted origin,
  runtime acceptance, installation, or activation.
