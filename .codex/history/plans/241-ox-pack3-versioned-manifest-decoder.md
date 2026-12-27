# Cycle plan — 241-ox-pack3-versioned-manifest-decoder

State: CLOSED
Plan maturity: FINAL
Cycle ID: `241-ox-pack3-versioned-manifest-decoder`
Roadmap items: OX-PACK.3
Objective: Decode the approved v3 manifest into strict typed declarations while preserving v2 behavior and bounded rejection

## Cycle roster and approval records

Edit the structured roster below. For the legacy profile, retain the existing
board-first record requirements. The three_gate profile binds Gate 1 to this
plan, records boards after implementation at Gate 2, and binds publication at
Gate 3. It does not require board inputs to draft or approve a plan.

<!-- cycle-manifest:start -->
```json
{
  "schema_version": 2,
  "workflow_profile": "three_gate",
  "cycle_id": "241-ox-pack3-versioned-manifest-decoder",
  "plan_maturity": "FINAL",
  "active_slice": null,
  "slices": [
    {
      "id": "OX-PACK.3",
      "depends_on": [
        "OX-PACK.1",
        "OX-26"
      ],
      "status": "DONE",
      "exit": "The approved v3 fixture decodes into exact immutable typed declarations, and representative malformed or unsupported declarations return bounded reasons without partial acceptance. A v2 sentinel retains its established accepted value, unsupported version/shape rejection, and parser limits. No resource, installation, activation, or timeline behavior changes.",
      "outcome": "Published the strict v2/v3 manifest decoder and typed v3 declaration, retained bounded v2 behavior, and verified that the current resource validator rejects v3 before reading declared resources. Focused decoder and validator-boundary verification passed; the approved behavior board and evidence package are recorded.",
      "evidence": [
        ".codex/test-artifacts/241-ox-pack3-versioned-manifest-decoder/README.md",
        ".codex/test-artifacts/241-ox-pack3-versioned-manifest-decoder/behavior-board.md",
        ".codex/test-artifacts/241-ox-pack3-versioned-manifest-decoder/behavior-board.dot",
        ".codex/test-artifacts/241-ox-pack3-versioned-manifest-decoder/behavior-board.svg",
        ".codex/test-artifacts/241-ox-pack3-versioned-manifest-decoder/behavior-board.png"
      ],
      "ui_artwork_required": false
    }
  ],
  "approvals": {
    "plan": {
      "status": "approved",
      "rejections": []
    },
    "boards": {
      "ui_artwork_required": false,
      "behavior": {
        "path": ".codex/test-artifacts/241-ox-pack3-versioned-manifest-decoder/behavior-board.md",
        "approved": true,
        "status": "approved",
        "approved_by": "owner",
        "approved_on": "2026-12-27",
        "artifacts": [
          {"path": ".codex/test-artifacts/241-ox-pack3-versioned-manifest-decoder/behavior-board.md", "sha256": "ac710161059f99fb6a26b58221021ce5f7bc5994a1070c28cce7496d112c161e"},
          {"path": ".codex/test-artifacts/241-ox-pack3-versioned-manifest-decoder/behavior-board.dot", "sha256": "cb27035370bc52815e94d57106dac672708f449b1a7d97165e3a8bb7663793ef"},
          {"path": ".codex/test-artifacts/241-ox-pack3-versioned-manifest-decoder/behavior-board.svg", "sha256": "b578d08abe85110abcbaabf058498544a3a9213ab186141a969984f18161e9f8"},
          {"path": ".codex/test-artifacts/241-ox-pack3-versioned-manifest-decoder/behavior-board.png", "sha256": "bef10d0dfd25fb134ad9fe2c35d5d2aad7f03583b7382530951d58ec27ac1fa6"}
        ],
        "rejections": []
      },
      "ui_artwork": {
        "path": null,
        "approved": false,
        "artifacts": [],
        "rejections": []
      }
    },
    "publication": {
      "status": "published",
      "approved_by": "owner",
      "approved_on": "2026-12-27",
      "scope_sha256": "873728b89fd2bd1775aaaffcd09ad9034fb6422c830a9f942a3067c2d5d2b95b",
      "base_commit": "6365d5187258b1dad83cb716538d257604bc9e87",
      "remote": "origin",
      "remote_url": "https://github.com/davidyanceyjr/oxygenwx-elastic-timeline.git",
      "branch": "main",
      "message": "feat(scene-pack): decode versioned manifest declarations",
      "commit": "8af287ea4733cb413e688b187834381c10e0a68c",
      "remote_tip": "8af287ea4733cb413e688b187834381c10e0a68c",
      "remote_ref_verified": true,
      "verified_on": "2026-12-27"
    }
  },
  "closeout": {
    "closed_on": "2026-12-27",
    "summary": "OX-PACK.3 published the strict versioned manifest decoder with a separate immutable v3 declaration while preserving the existing v2 parser path. The current validator rejects v3 immediately after manifest decoding and before reading declared resources. Focused decoder and validator-boundary verification passed; the owner-approved Gate 2 evidence and behavior board were published. Resource-byte validation remains PACK.4 work, and trusted runtime mapping remains RUN.3 work.",
    "verification": [
      "Focused Gradle decoder and validator-boundary selections — PASS; decoder 19 tests, zero failures, one pre-existing optional artifact test skipped; selected validator test passed.",
      "Synthetic and PACK.2 archive read probes — PASS; each recorded only manifest.json before v3 rejection.",
      "git diff --cached --check — PASS for the exact Gate 3 candidate.",
      "Gate 3: feat(scene-pack): decode versioned manifest declarations; commit 8af287ea4733cb413e688b187834381c10e0a68c pushed to origin/main; git ls-remote verified the exact commit — PASS."
    ],
    "limitations": [
      "V3 decoding validates declaration structure only; archive membership, path confinement, PNG metadata, and resource digests remain PACK.4 work.",
      "A schema-valid v3 declaration remains unavailable for activation until RUN.3 proves the trusted runtime mapping.",
      "No broad test suite, Android build, or device run was performed."
    ],
    "evidence_directory": ".codex/test-artifacts/241-ox-pack3-versioned-manifest-decoder/"
  }
}
```
<!-- cycle-manifest:end -->

## Workflow checkpoint

Update this record at every stage boundary. Keep its next-stage read set exact.

<!-- cycle-checkpoint:start -->
```json
{
  "cycle_id": "241-ox-pack3-versioned-manifest-decoder",
  "slice_ids": [
    "OX-PACK.3"
  ],
  "stage": "CLOSEOUT",
  "prior_cycle_state": "ACTIVE",
  "accepted_boards": [
    ".codex/test-artifacts/241-ox-pack3-versioned-manifest-decoder/behavior-board.md",
    ".codex/test-artifacts/241-ox-pack3-versioned-manifest-decoder/behavior-board.dot",
    ".codex/test-artifacts/241-ox-pack3-versioned-manifest-decoder/behavior-board.svg",
    ".codex/test-artifacts/241-ox-pack3-versioned-manifest-decoder/behavior-board.png"
  ],
  "completed_gates": [
    "GATE_1",
    "GATE_2_DOCUMENTATION_APPROVED",
    "GATE_3_PUBLICATION_APPROVED",
    "GATE_3_PUBLICATION_VERIFIED"
  ],
  "decisions": [
    "Owner approved this plan before implementation and selected the recommended resolution for each audit finding: strict UTF-8 on non-v2 paths, explicit engineCompatibility reasons, and a portable validator boundary test that also exercises the PACK.2 archive.",
    "Owner approved the complete Gate 2 documentation package on 2026-12-27 after reviewing the displayed behavior board; UI artwork does not apply.",
    "Owner approved the exact Gate 3 candidate on 2026-12-27. Commit 8af287ea4733cb413e688b187834381c10e0a68c was pushed to origin/main and the remote ref was verified at that commit."
  ],
  "open_questions": [],
  "completed_outputs": [
    "Resolved the plan audit findings: strict UTF-8 on non-v2 paths, explicit v3 engineCompatibility reasons, and a portable validator boundary test with optional PACK.2 archive coverage.",
    "Implemented the bounded v2/v3 decoder, immutable AcceptedV3 declaration, and early v3 rejection in the current v2 resource validator.",
    "Added focused v3 fixture, dispatch, encoding, capability, reference, geometry, immutability, and parser-limit cases; the authorized decoder and validator boundary selections passed.",
    "Updated the decoder guide and prepared the README, editable behavior board, and rendered behavior board for Gate 2 review.",
    "Owner approved the complete Gate 2 documentation package on 2026-12-27; board artifact fingerprints match the approved files.",
    "Published and verified the 14-file Gate 3 candidate from base 6365d5187258b1dad83cb716538d257604bc9e87 as 8af287ea4733cb413e688b187834381c10e0a68c on origin/main."
  ],
  "evidence": [
    "Reviewed commits 6365d51, 2736b0a, 66d0ac2, 0ec8af9, 30d34ed, and 68b9c64 with their PACK/WORLD board sources during Gate 1 audit.",
    "Authorized focused Gradle command: PASS twice; after the first pass, acceptance-matrix review added the missing (3,1) mixed-pair assertion. Final reports: decoder 18 passed / 1 skipped, validator boundary 1 passed.",
    "git diff --check: PASS; dot -Tsvg and dot -Tpng behavior board renders: PASS.",
    "PACK.2 archive: 3,919,130 bytes, SHA-256 e2cf08717c82ee1b0522816b0b0adf21bae975a842273e5286c7cd5840576075; synthetic and real-archive probe each recorded only manifest.json."
  ],
  "next_stage_read_set": [
    ".codex/current.md",
    "docs/ROADMAP.md",
    ".codex/history/plans/241-ox-pack3-versioned-manifest-decoder.md"
  ],
  "next_action": "Cycle closeout is recorded after the approved decoder publication was verified; later slices require separate owner selection and planning."
}
```
<!-- cycle-checkpoint:end -->

## Intended outcome and authority

Implement only OX-PACK.3: decode the closed `(manifestVersion, rendererPolicyVersion) = (3,2)` declaration into a bounded, immutable typed value. Keep the `(2,1)` decoder contract and its existing consumers intact. The scope authority is `docs/ROADMAP.md`; exact v3 fields and limits are `docs/SCENE_PACK_MANIFEST_V3.md` and `docs/SCENE_PACK_RENDERER_COMPATIBILITY.md`; the existing v2 behavior is `docs/SCENE_PACK_MANIFEST_DECODER.md` and `ScenePackManifestDecoder.kt`. OX-PACK.1 and OX-26 are DONE. PACK.2's published fixture source may supply the v3 input, but this decoder does not depend on archive bytes or builder trust.

## Implementation changes

1. Add bounded top-level version preflight in `ScenePackManifestDecoder.kt`. Read at most 16,384 bytes; preflight with depth at most 4 and at most 256 tokens. On an exact integer `manifestVersion: 2` or `rendererPolicyVersion: 1`, immediately pass the original bytes to the unchanged v2 parser with its 128-token limit and validation order. This follows the published PACK.2 v2-signature routing. An exact `(3,2)` pair without a v2 signature selects a separate 256-token v3 parser. For every non-v2 path, require well-formed UTF-8 bytes before returning a semantic dispatch or validation result; valid UTF-16/UTF-32 JSON is `MALFORMED_JSON` there. The v2 path retains the existing parser's encoding behavior. Preflight cannot accept a manifest: the selected parser must still check the entire input, including duplicate keys and trailing content. Record when the 128-token threshold is crossed so unclassified malformed input beyond that point cannot turn a legacy limit failure into a later syntax failure. Apply this dispatch table:

   | Top-level input after bounded preflight | Selected result |
   | --- | --- |
   | V2 signature (`manifestVersion` integer 2 or `rendererPolicyVersion` integer 1), including mixed pairs | Existing v2 parser, shape checks and rejection order; only `(2,1)` can accept. |
   | Exact integer pair `(3,2)`, with no v2 signature and valid UTF-8 | V3 parser and closed-schema validation; a v2-shaped object with this pair is `INVALID_MANIFEST`. |
   | Complete, well-formed unsupported integer pair with no v2 signature and valid UTF-8 | `UNSUPPORTED_VERSION`; do not reinterpret with either registry. |
   | Missing or wrongly typed version field in an otherwise well-formed object, with no v2 signature and valid UTF-8 | `INVALID_MANIFEST`. |
   | `engineCompatibility` with a non-integer or missing value on a v3 branch | `INVALID_MANIFEST`. An exact integer other than `1` is `UNSUPPORTED_VERSION`, matching the established v2 reason mapping. |
   | Malformed JSON, duplicate key, trailing content, invalid UTF-8, or valid non-UTF-8 encoding before a non-v2 branch can accept | `MALFORMED_JSON`, subject to a parser limit reached first. A v2-signature input uses its existing parser result. |
   | Byte, depth or selected parser-token cap exceeded; or unclassified syntax after the recorded 128-token crossing | `LIMIT_EXCEEDED`. |

   A JSON object bearing v2 fields but declaring `(3,2)` belongs to the v3 branch; its old-schema shape is invalid. The unchanged v2 rejection guarantee applies to inputs with a top-level v2 signature.
2. Add a distinct immutable v3 declaration and `AcceptedV3` result carrying the exact v3 identity fields (`packId`, `manifestVersion`, `worldDefinitionRef`, `engineCompatibility`, and `rendererPolicyVersion`), capabilities, four references, canvas, three named plane bindings, Foreground receiver/bounds, and optional fixed sky profile. Preserve the existing v2 `ScenePackManifest` and `Accepted` result. Use fixed fields or unmodifiable collection copies so callers cannot mutate accepted declarations. Update both exhaustive `when` callers: `ScenePackResourceValidator.kt` must return `MANIFEST_REJECTED` on `AcceptedV3` before any v2 resource processing, and the existing `ScenePackManifestDecoderTest.kt` v2 helper must handle the new variant explicitly.
3. Validate all v3 root and nested keys, exact JSON types and integer spellings, ASCII ID/path grammar and length, `image/png`, lowercase SHA-256 syntax, bounded canvas and receiver geometry, unique roles/IDs/paths, resolved one-use references, required capability set regardless of order, and optional sky capability/profile agreement with the one fixed ARGB pair. Validly shaped unknown required or optional IDs return `UNSUPPORTED_CAPABILITY`; wrong array shape/type returns `INVALID_MANIFEST`. Return no declaration on any rejection. Actual PNG bytes, dimensions and digests remain PACK.4 work.
4. Update `docs/SCENE_PACK_MANIFEST_DECODER.md` with the dispatch table, v2/v3 limits, typed result, encoding and reason mapping, and PACK.4/RUN.3 handoffs. At Gate 2, record actual decoder evidence and an editable/rendered behavior board. No UI artwork applies.

## Exclusions and invariants

The decoder does not inspect ZIPs or admit resource bytes. Installer, renderer, provider, timeline, and visible scene behavior remain unchanged. V2 limits and field meanings stay fixed. A schema-valid v3 declaration remains unavailable for activation until RUN.3 proves its trusted mapping.

## Acceptance and proposed verification authorization

1. Decode `docs/scene-pack-examples/multi-plane-fixture-v3/manifest.json` to `AcceptedV3` with the exact identity, four reference identities, 887 × 1774 canvas, three role bindings, `(298,1208,698,1773)` receiver bounds, and fixed sky profile. Decode a derivative with `world.sky.fixed-tint` omitted from `optionalCapabilities` and `skyProfile` absent; it must return a declaration without a pack overlay.
2. Exercise dispatch with v2 `(2,1)`, mixed pairs, v2-shaped `(3,2)`, unsupported integer pair, missing/wrong-type versions, engine compatibility `1`, non-`1` integer, wrong-type value, invalid UTF-8, and valid UTF-16. Confirm a valid v2 UTF-16 input retains its existing parser result while a valid v3 UTF-16 input rejects as `MALFORMED_JSON`. Check exact categories for unknown required/optional IDs, malformed shape/reference/geometry, duplicate key, and v3 token overrun. Inspect source for the remaining rules and bounded input handling.
3. Preserve the v2 sentinel's exact accepted value and existing unsupported version/shape results, plus its 128-token failure. The validator test must always build a temporary structurally valid multi-resource ZIP from the v3 manifest and placeholder entries, assert `MANIFEST_REJECTED`, and use the read probe to prove only the manifest was read. When `OX_PACK3_ARCHIVE` is set, the same test also validates that file and proves no declared PNG was read. If the existing PACK.2 archive is unavailable, build it once from the committed source using the documented command and record its output identity.
4. Add focused decoder cases and the validator case `rejectsV3ArchiveBeforeResourceReads`. Run `ScenePackManifestDecoderTest` and that validator method through `:app:testDebugUnitTest` once with `OX_PACK3_ARCHIVE` set to the PACK.2 artifact; repeat only to resolve a concrete failure. Record exact commands and outcomes and inspect the source diff. No broad suite, Android build, or device run is proposed.

Evidence target: `.codex/test-artifacts/241-ox-pack3-versioned-manifest-decoder/` with actual commands/results, typed fixture and rejection matrix, v2 and validator-boundary results, source review, README and behavior board; eventual history record and archived plan. Logic-only evidence applies because visible behavior is outside scope.

## Risks, assumptions and context estimate

- Preflight must preserve the v2 branch's 128-token failure even when a v2 signature appears late. The dispatch table and focused legacy cases govern this; a broader model or parser migration requires renewed Gate 1 review.
- Expected execution reads are this plan, the manifest contracts, renderer policy, targeted decoder/validator code and focused tests, plus the published fixture and PACK.2 evidence. Expected edits are decoder/model, one validator boundary branch, decoder guide, focused evidence, and the behavior board. Rough demand is 25,000–35,000 tokens. Keep the task within 70% of available context and reserve 30% for corrections; checkpoint and resume this same scope if needed. Obtain owner approval before any scope split.
