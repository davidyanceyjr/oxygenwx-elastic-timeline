# OX-PACK.1 behavior board source notes

This board documents the approved design-time contract implemented in the
OX-PACK.1 documentation candidate. It does not claim that production v3
parsing, archive validation, installation, decoding, or activation exists.

## Evidence basis

- `docs/SCENE_PACK_MANIFEST_V3.md`: closed schema, exact version dispatch,
  field bindings, rejection rules, and provisional limits.
- `docs/SCENE_PACK_RENDERER_COMPATIBILITY.md`: public policy-2 registry and
  required / optional semantics.
- `docs/SCENE_PACK_RESOURCE_VALIDATION.md`: v2 limits preserved and v3 budget
  owner boundaries.
- `.codex/test-artifacts/238-ox-world3-independent-world-composition/ox-pack-1-handoff.md`
  and `resource-ledger.md`: source-proven fixture boundary and resource facts.
- `.codex/test-artifacts/239-ox-pack1-versioned-multiplane-contract/contract-registry-matrix.md`:
  disposition and slice ownership.
- `ScenePackManifestDecoder.kt` and `build_scene_pack.py`: current production
  builder/decoder remain v2 and policy 1.

## Reading the flow

The left side shows exact `(manifestVersion, rendererPolicyVersion)`
dispatch. `(2,1)` retains the existing one-capability / one-asset contract.
`(3,2)` selects the new closed contract. PACK.3 owns structural checks and
capability-to-field agreement; PACK.4 owns archive, actual bytes, PNG metadata,
and digest checks; PACK.5 hands off accepted fixture inventory. RUN.1 and
RUN.2 own installed storage and candidate loading/admission. RUN.3 must prove
the trusted role mapping before activation. Until then, a structurally valid
v3 candidate is rejected before visible activation and the existing safe
scene/fallback remains.

Policy IDs are public contract identifiers, not internal enum names. The
optional sky profile has one exact pair; omission preserves app-owned sky
selection and base fallback. The fixture uses reused Park art, so the diagram
does not claim different-art pack support.

## Rendering

Editable source: `behavior-board.dot`. Rendered files: `behavior-board.svg` and
`behavior-board.png`. UI artwork is not applicable because visible behavior is
unchanged. The board package has not been owner-approved.
