# OX-PACK.5 definition acceptance evidence

- **Cycle:** `243-ox-pack5-definition-acceptance`
- **Slice:** `OX-PACK.5` — Accept actual registered fixture and definition budgets
- **Package snapshot:** Prepared for the initial Gate 2 review on 2026-12-27. Current owner approval records and roadmap status are maintained in the cycle plan and roadmap.
- **Scope:** Definition and encoded-resource acceptance only

## Result

One fresh v3 archive was built from the committed four-resource Park fixture.
It is byte-identical to PACK.2's published fixture archive. The approved
focused validator test accepted the exact archive as the complete four-resource
set and confirmed its OX-54 identity and defensive-copy behavior.

The tracked acceptance document records actual manifest/member bytes and
hashes, PNG IHDR geometry, source provenance, public fields, every WORLD.3
role disposition, enforced definition budgets, runtime-only estimates, and the
RUN handoff:
[`docs/SCENE_PACK_DEFINITION_ACCEPTANCE.md`](../../../docs/SCENE_PACK_DEFINITION_ACCEPTANCE.md).

## Gate 2 package

- [`docs/SCENE_PACK_DEFINITION_ACCEPTANCE.md`](../../../docs/SCENE_PACK_DEFINITION_ACCEPTANCE.md)
- [`docs/SCENE_PACK_MANIFEST_V3.md`](../../../docs/SCENE_PACK_MANIFEST_V3.md)
- [`docs/SCENE_PACK_BUILDER.md`](../../../docs/SCENE_PACK_BUILDER.md)
- [`docs/SCENE_PACK_RESOURCE_VALIDATION.md`](../../../docs/SCENE_PACK_RESOURCE_VALIDATION.md)
- [`inventory-verification.md`](inventory-verification.md)
- [`behavior-board.dot`](behavior-board.dot), [`behavior-board.svg`](behavior-board.svg), [`behavior-board.png`](behavior-board.png)

The slice has no visible UI change, so UI artwork is not applicable. Existing
WORLD.3 installed evidence is referenced with its exact Sun, FOG, invalid-mask
fallback, and return-to-Park limits; no capture of an archive being rendered
is claimed.

## Local verification artifacts

These files remain local under this evidence directory:

- `registered-park-fixture-v3.zip` and `registered-park-fixture-v3-build.log`
- `validator-test.log` and `selected-validator-test-report.xml`
- `inspect_archive.py` and its output `fixture-inventory.json`
- `check_docs.py`

The archive SHA-256 is
`e2cf08717c82ee1b0522816b0b0adf21bae975a842273e5286c7cd5840576075` and its
OX-54 identity is
`sha256:afafd444b9393f118ee60ee9505fff8ef95ccc022dbb430b53fa521f4a68f50e`.
Exact commands, actual outcomes, and limits are in
[`inventory-verification.md`](inventory-verification.md).

The predecessor PACK.4 report supplies unchanged v2 baseline/Olive acceptance
and the injected final-member `READ_FAILURE` with no partial accepted set.
The validator, decoder, installer, v2 candidate, test, builder, and fixture
inputs were unchanged when that evidence was reused. The current installer
still rejects `AcceptedV3` before writes with `OX91_MANIFEST_REJECTED`; no
installation or activation was run.
