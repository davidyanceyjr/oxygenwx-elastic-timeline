# OX-PACK.3 behavior board

This board documents the implementation and focused verification for the
versioned manifest decoder. It is a logic-only board; no visible app behavior
changed and no UI artwork applies.

## Evidence basis

- `ScenePackManifestDecoder.kt`: bounded dispatch, separate v2/v3 validators,
  typed result values, and rejection mapping.
- `ScenePackResourceValidator.kt`: explicit rejection of the v3 typed result
  before declared resource reads.
- `ScenePackManifestDecoderTest.kt`: fixture acceptance, optional sky omission,
  dispatch, encoding, rejection, immutability, and limit cases.
- `ScenePackResourceValidatorTest.kt`: synthetic and PACK.2 archive read-probe
  boundary.
- `docs/SCENE_PACK_MANIFEST_V3.md` and
  `docs/SCENE_PACK_RENDERER_COMPATIBILITY.md`: v3 contract and policy.
- `README.md`: exact command, observed results, fixture values, archive
  identity, rejection matrix, and scope limits.

## Reading the flow

Input is read under the existing 16 KiB ceiling and scanned with depth 4 and a
256-token preflight cap. An exact top-level v2 signature routes to the v2
parser, which keeps its 128-token limit and existing validation order. A
non-v2 path requires UTF-8; only exact `(3,2)` selects the closed v3 schema.
That branch returns an immutable `AcceptedV3` declaration or one rejection
reason. It does not inspect resource bytes.

The current resource validator consumes the v2 result. If it receives
`AcceptedV3`, it rejects after reading `manifest.json`; both probe runs observed
no declared PNG member reads. PACK.4 owns v3 archive and byte checks. RUN.3
owns the trusted mapping before runtime activation.

## Rendering

Editable source: `behavior-board.dot`. Rendered output: `behavior-board.svg`
and `behavior-board.png`. UI artwork is not applicable. The board package is a
Gate 2 candidate and has not been owner-approved.
