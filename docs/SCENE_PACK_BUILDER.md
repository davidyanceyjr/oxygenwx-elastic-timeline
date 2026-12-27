# Local scene-pack builder

`scripts/build_scene_pack.py` creates a local, data-only ZIP scene-pack
artifact. It supports only the exact manifest/policy pairs `(2,1)` and `(3,2)`.
From the repository root, the v2 First City baseline command is:

```bash
python scripts/build_scene_pack.py \
  --source docs/scene-pack-examples/first-city-canopy-baseline \
  --output build/scene-packs/first-city-canopy-baseline-v2.zip
```

The v2 branch keeps its existing closed seven-member manifest, one declared
PNG, capability, path, source inventory, digest, and build behavior. The
committed baseline is the default source; the olive example uses the same
v2 contract by changing `--source` and `--output`. Inputs carrying either v2
version field are sent through the existing v2 validator, which accepts only
`(2,1)` and retains its established rejection reasons for malformed v2 input.

The v3 registered multi-plane fixture command is:

```bash
python scripts/build_scene_pack.py \
  --source docs/scene-pack-examples/multi-plane-fixture-v3 \
  --output build/scene-packs/registered-park-fixture-v3.zip
```

The v3 branch accepts only the closed manifest v3 / renderer-policy 2 pair.
It checks exact root and nested fields, supported required and optional
capabilities, the registered three planes and Foreground receiver, bounded
canvas and receiver geometry, unique references, canonical paths, and the
sky-profile/capability pairing. It reads only the root manifest and the four
declared resources. The source tree must contain exactly those files and their
required ancestor directories. Symlinks, executable files, unsupported nodes,
missing or extra entries, path escapes, oversized resources, and digest
mismatches reject before an output archive is published.

Each v3 PNG is checked for its signature, chunk framing and type, CRC, legal
IHDR fields, matching canvas dimensions, PLTE and IDAT rules, final IEND, and
absence of trailing bytes. The builder does not inflate IDAT or decode pixels.
The manifest is bounded to 16 KiB, depth 4, and 256 parser tokens; each PNG is
bounded to 2 MiB and the aggregate to 8 MiB. These v3 checks do not change the
v2 resource limits or schema.

V3 writes exactly the root manifest and four PNG members in UTF-8 path-byte
order as a classic stored ZIP. Timestamps are fixed at 1980-01-01 00:00:00;
member modes are regular non-executable 0644. ZIP64, encryption, compression,
extras, comments, directory members, and data descriptors are excluded. The
builder checks the v3 entry, central-directory, local-header/EOCD, and total
archive ceilings before atomic publication. On invalid input, a new output is
not created and an existing output is left in place.

Both profiles preserve exact manifest and resource bytes and report the OX-54
content identity derived from the declared payload member set. For v3, archive
byte SHA-256 is a separate reproducibility measure and is not OX-54 identity.
A successful build is declarative data only; it does not establish trusted
origin, entitlement, runtime validation, installation, or activation.
`registered-multi-plane` remains unavailable to a runtime consumer until
OX-RUN.3 proves its trusted mapping.

OX-54 now reports a canonical content identity derived from the exact
validated payload members before ZIP creation. Its byte-level definition and
the distinction from archive/transport-byte integrity are specified in
[`SCENE_PACK_CONTENT_IDENTITY.md`](SCENE_PACK_CONTENT_IDENTITY.md).

OX-PACK.5's accepted registered Park archive, exact source provenance,
reproducibility comparison, and checked definition/runtime budget handoff are
recorded in
[`SCENE_PACK_DEFINITION_ACCEPTANCE.md`](SCENE_PACK_DEFINITION_ACCEPTANCE.md).
The builder result remains a data-only archive; validator acceptance is a
separate step.
