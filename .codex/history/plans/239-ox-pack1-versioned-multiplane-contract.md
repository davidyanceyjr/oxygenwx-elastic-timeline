# Cycle plan — 239-ox-pack1-versioned-multiplane-contract

State: CLOSED
Plan maturity: FINAL
Cycle ID: `239-ox-pack1-versioned-multiplane-contract`
Roadmap items: OX-PACK.1
Objective: Define the closed versioned multi-plane manifest and public capability policy from the OX-WORLD.3 fixture without runtime changes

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
  "cycle_id": "239-ox-pack1-versioned-multiplane-contract",
  "plan_maturity": "FINAL",
  "active_slice": null,
  "slices": [
    {
      "id": "OX-PACK.1",
      "depends_on": [
        "OX-WORLD.3",
        "OX-20",
        "OX-52",
        "OX-53"
      ],
      "status": "DONE",
      "exit": "An owner-approved public contract fixes the new closed manifest and renderer-policy versions, exact field shapes and bounds, cross-reference and rejection rules, a compact example tied to the four actual OX-WORLD.3 fixture resources, a valid/invalid/optional disposition matrix, legacy-v2 compatibility, and fixture-derived provisional budgets. Every declaration traces to the proven trusted consumer or a named later implementation blocker. Source and diff inspection confirm no production rendering or timeline change.",
      "outcome": "Published the design-time v3 multi-plane contract and policy-2 registry, a fixture-derived example and provisional budget, and the approved behavior board. The v2/policy-1 contract is preserved; no production runtime or timeline behavior changed.",
      "evidence": [
        ".codex/test-artifacts/239-ox-pack1-versioned-multiplane-contract/README.md",
        ".codex/test-artifacts/239-ox-pack1-versioned-multiplane-contract/contract-registry-matrix.md",
        ".codex/test-artifacts/239-ox-pack1-versioned-multiplane-contract/resource-provenance.md",
        ".codex/test-artifacts/239-ox-pack1-versioned-multiplane-contract/inspection-record.md",
        "docs/SCENE_PACK_ASSET_REFERENCES.md",
        "docs/SCENE_PACK_MANIFEST_V2.md",
        "docs/SCENE_PACK_MANIFEST_V3.md",
        "docs/SCENE_PACK_RENDERER_COMPATIBILITY.md",
        "docs/SCENE_PACK_RESOURCE_VALIDATION.md",
        "docs/scene-pack-examples/multi-plane-fixture-v3.json",
        ".codex/concepts/OX-PACK.1-versioned-contract/behavior-board.dot",
        ".codex/concepts/OX-PACK.1-versioned-contract/behavior-board.md",
        ".codex/concepts/OX-PACK.1-versioned-contract/behavior-board.svg",
        ".codex/concepts/OX-PACK.1-versioned-contract/behavior-board.png"
      ],
      "ui_artwork_required": false
    }
  ],
  "approvals": {
    "plan": {
      "status": "approved",
      "approved_by": "owner",
      "approved_on": "2026-12-26",
      "sha256": "ff9afe75455f3f606e109d27cd7bff8301ba5b1e892a0c3105862ed38d41cf35",
      "rejections": []
    },
    "boards": {
      "ui_artwork_required": false,
      "behavior": {
        "path": ".codex/concepts/OX-PACK.1-versioned-contract/behavior-board.md",
        "approved": true,
        "status": "approved",
        "approved_by": "owner",
        "approved_on": "2026-12-26",
        "artifacts": [
          {
            "path": "docs/SCENE_PACK_ASSET_REFERENCES.md",
            "sha256": "e63652f8f7485ade51d41aea93842ceeafa8b52ce01853386510377bac1c48e9"
          },
          {
            "path": "docs/SCENE_PACK_MANIFEST_V2.md",
            "sha256": "f08059d99f1cc6a7a3b9254c5f911f1ad0e6ba681a9c3a4a175d7e3a7d547ea3"
          },
          {
            "path": "docs/SCENE_PACK_MANIFEST_V3.md",
            "sha256": "a151849bb48e4dec107a8f06f7a975bb2e0c437a3085e8c57ebc1db02f370e88"
          },
          {
            "path": "docs/SCENE_PACK_RENDERER_COMPATIBILITY.md",
            "sha256": "ff582074c1aff54451aa8465da2ba4a7ee15ab63db49d19bc39c1889dd440f2e"
          },
          {
            "path": "docs/SCENE_PACK_RESOURCE_VALIDATION.md",
            "sha256": "029b6acac859dfd0e087c7bc4131e94d93f95190efe97bca31196dc4a3208570"
          },
          {
            "path": "docs/scene-pack-examples/multi-plane-fixture-v3.json",
            "sha256": "1a84944f092e590316d7652222a0022d0a6a8ff006b7e7658bd5981887648c42"
          },
          {
            "path": ".codex/concepts/OX-PACK.1-versioned-contract/behavior-board.dot",
            "sha256": "f306115ee8176df99c0d0633e9e3c030d7720c9b9f6a9e842f015852e80bebb7"
          },
          {
            "path": ".codex/concepts/OX-PACK.1-versioned-contract/behavior-board.md",
            "sha256": "905256519e76fab6524d51645a725516e5a79af6af73517941e66c65d83a8d5b"
          },
          {
            "path": ".codex/concepts/OX-PACK.1-versioned-contract/behavior-board.svg",
            "sha256": "95653baac5d62f5732c9b2068d8e0f491023a056c8b5c3a2e8fbb1a4617b75b0"
          },
          {
            "path": ".codex/concepts/OX-PACK.1-versioned-contract/behavior-board.png",
            "sha256": "f71e08e5cafd41080868b9bdfd64b4b5cf823e2509e0700ed6944fb2e6efc2d9"
          }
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
      "approved_on": "2026-12-26",
      "scope_sha256": "ce56dd8e0fdc018ef704c311ab44eff4294dc58f1c10ef625cca6f56e5950d56",
      "base_commit": "0ec8af986aa8bb791511c84812cb0ea775f88d48",
      "remote": "origin",
      "remote_url": "https://github.com/davidyanceyjr/oxygenwx-elastic-timeline.git",
      "branch": "main",
      "message": "docs(scene-pack): define v3 multi-plane contract",
      "commit": "66d0ac2e3140ffc759c5428781ff09d218e03632",
      "remote_tip": "66d0ac2e3140ffc759c5428781ff09d218e03632",
      "remote_ref_verified": true,
      "verified_on": "2026-12-26"
    }
  },
  "closeout": {
    "closed_on": "2026-12-26",
    "summary": "OX-PACK.1 published a closed design-time scene-pack manifest v3 and renderer policy 2, with a fixture-derived example, bounded provisional resource contract, legacy-v2 disposition, and approved behavior board. Production builder/decoder and runtime rendering remain v2/policy 1; registered-multi-plane stays unavailable for activation until RUN.3 proves its trusted mapping.",
    "verification": [
      "Source review — PASS; current production builder and decoder remain v2/policy 1 and contain no v3 runtime implementation.",
      "Four source PNG SHA-256 values and 887 × 1774 IHDR dimensions — PASS; matched the fixture and provenance record.",
      "python3 -m json.tool docs/scene-pack-examples/multi-plane-fixture-v3.json >/dev/null — PASS.",
      "One-off design-time JSON cross-reference inspection — PASS for closed root shape, unique/resolved references, roles, bounds, palette, hashes, path depth, and budget arithmetic.",
      "Graphviz DOT → SVG and rsvg-convert SVG → PNG; rendered board visually inspected — PASS.",
      "git diff --cached --check — PASS for the exact approved publication candidate.",
      "Gate 3: docs(scene-pack): define v3 multi-plane contract; commit 66d0ac2e3140ffc759c5428781ff09d218e03632 pushed to origin/main; git ls-remote verified that exact commit — PASS.",
      "Automated tests, build, device run, and runtime checks — NOT RUN; not authorized by the approved plan."
    ],
    "limitations": [
      "The contract and example are design-time only. No v3 builder, decoder, validator, installer, or renderer support was implemented.",
      "registered-multi-plane is schema-valid but must be rejected before visible activation until RUN.3 proves the trusted composition mapping.",
      "Encoded, decoded, and candidate-peak budgets are proposals, not measured runtime peaks; later PACK/RUN slices own enforcement and measurement.",
      "The accepted fixture uses the existing Park resources; different-art binding and full archive/runtime admission remain unproved."
    ],
    "evidence_directory": ".codex/test-artifacts/239-ox-pack1-versioned-multiplane-contract/"
  }
}
```
<!-- cycle-manifest:end -->

## Workflow checkpoint

Update this record at every stage boundary. Keep its next-stage read set exact.

<!-- cycle-checkpoint:start -->
```json
{
  "cycle_id": "239-ox-pack1-versioned-multiplane-contract",
  "slice_ids": [
    "OX-PACK.1"
  ],
  "stage": "CLOSEOUT",
  "prior_cycle_state": "PLANNED",
  "accepted_boards": [
    ".codex/concepts/OX-PACK.1-versioned-contract/behavior-board.dot",
    ".codex/concepts/OX-PACK.1-versioned-contract/behavior-board.md",
    ".codex/concepts/OX-PACK.1-versioned-contract/behavior-board.svg",
    ".codex/concepts/OX-PACK.1-versioned-contract/behavior-board.png"
  ],
  "completed_gates": [
    "gate1_plan_approved",
    "gate2_documentation_approved",
    "gate3_publication_approved",
    "gate3_publication_verified"
  ],
  "decisions": [
    "Owner approved this exact FINAL plan before implementation on 2026-12-26.",
    "Owner selected the 3-segment path limit while retaining the 16-entry archive cap; this yields at most 13 fixture entries and 3 entries of headroom.",
    "Owner approved the complete documentation package on 2026-12-26; no UI artwork applies.",
    "Owner approved exact per-board .gitignore exceptions for the SVG/PNG renders as part of Gate 3 candidate preparation.",
    "No runtime v3 activation is claimed; registered-multi-plane requires RUN.3 trusted mapping proof."
  ],
  "open_questions": [],
  "completed_outputs": [
    "Published the normative v3 contract, policy-2 registry, fixture example, legacy links, and provisional budget documentation.",
    "Published the approved editable/rendered behavior board and exact render allowlist entries.",
    "Published docs(scene-pack): define v3 multi-plane contract as 66d0ac2e3140ffc759c5428781ff09d218e03632 on origin/main and verified the remote branch at the same commit.",
    "Recorded source/document verification, runtime limits, and no-test boundary."
  ],
  "evidence": [
    ".codex/test-artifacts/239-ox-pack1-versioned-multiplane-contract/README.md",
    ".codex/test-artifacts/239-ox-pack1-versioned-multiplane-contract/contract-registry-matrix.md",
    ".codex/test-artifacts/239-ox-pack1-versioned-multiplane-contract/resource-provenance.md",
    ".codex/test-artifacts/239-ox-pack1-versioned-multiplane-contract/inspection-record.md",
    "docs/SCENE_PACK_ASSET_REFERENCES.md",
    "docs/SCENE_PACK_MANIFEST_V2.md",
    "docs/SCENE_PACK_MANIFEST_V3.md",
    "docs/SCENE_PACK_RENDERER_COMPATIBILITY.md",
    "docs/SCENE_PACK_RESOURCE_VALIDATION.md",
    "docs/scene-pack-examples/multi-plane-fixture-v3.json",
    ".codex/concepts/OX-PACK.1-versioned-contract/behavior-board.dot",
    ".codex/concepts/OX-PACK.1-versioned-contract/behavior-board.md",
    ".codex/concepts/OX-PACK.1-versioned-contract/behavior-board.svg",
    ".codex/concepts/OX-PACK.1-versioned-contract/behavior-board.png"
  ],
  "next_stage_read_set": [
    "docs/ROADMAP.md",
    ".codex/current.md",
    ".codex/history/239-ox-pack1-versioned-multiplane-contract.md"
  ],
  "next_action": "Cycle closeout is recorded after the approved contract publication was verified; later slices require separate owner selection and planning."
}
```
<!-- cycle-checkpoint:end -->

## Objective, scope, invariants, verification, and evidence

## Intended outcome and authority

Define a design-time, data-only contract for the registered three-plane world and one eligible receiver shown by OX-WORLD.3. This cycle does not activate an external pack or change runtime behavior. `docs/ROADMAP.md` is the bounded scope authority; OX-WORLD.3's handoff and resource ledger establish the actual fixture, and the v1/v2 pack contracts establish the legacy boundary. OX-WORLD.3 and OX-20/OX-52/OX-53 are DONE. Its trusted fixture reuses Park art, so different-art binding remains a later validation and renderer acceptance obligation.

## Proposed contract decisions to finalize within this scope

1. Publish a new closed `manifestVersion: 3` and separately versioned `rendererPolicyVersion: 2`. Preserve `engineCompatibility: 1` as the OX-20 identity-contract marker. Dispatch by exact integer versions; preserve v2/policy-1 meanings and one-capability/one-asset cardinality without migration or reinterpretation. Keep `packId` as logical pack identity. Use `worldDefinitionRef: "registered-multi-plane"` as a closed public definition identifier. It is schema-valid in v3, but it is not runtime-activatable until OX-RUN.3 implements and proves its trusted composition mapping. Before that proof, a runtime consumer that encounters it must reject the candidate before visible activation and retain the existing safe scene/fallback. It is not a generic registry or permission to compose arbitrary worlds.
2. Define a closed v3 root with `packId`, `manifestVersion`, `worldDefinitionRef`, `engineCompatibility`, `rendererPolicyVersion`, `requiredCapabilities`, `optionalCapabilities`, `assetReferences`, `canvas`, `planes`, `receiver`, and optional `skyProfile`. Specify exact nested key names, JSON types, cardinalities, ASCII/string/length constraints, version combinations, and reference uniqueness. `canvas` declares one positive bounded source grid. The three plane roles are Background, Middleground and Foreground; each binds one PNG asset. The required receiver binds a same-grid PNG mask, Foreground role and integer source-image bounds. It has no independent anchor. Preserve source pixel coordinates, top-left origin, half-open bounds, full-plane registration and source-alpha/mask clipping from WORLD.1/.2. The only v3 authored sky profile is the OX-WORLD.3 packed-ARGB pair `0x663D638E`/`0x66C28368`. If the optional sky capability is declared, the exact pair is required in `skyProfile`; if the capability is omitted, `skyProfile` must be absent. Omission means no pack-supplied palette overlay: retain the app-owned weather-sky selection and base fallback behavior. The fixed palette is drawn only when the existing selected-time lighting frame is available. This choice does not authorize arbitrary color behavior.
3. Define policy-2 public IDs for the registered three-plane PNG stack (`world.planes.image-png`), the one directional receiver/mask (`world.receiver.mask-png`), and the optional fixed sky profile (`world.sky.fixed-tint`). The first two are required. The sky capability may be omitted with the exact behavior defined above. Bind IDs to fields and fixed semantics as follows:

   | Policy-2 ID | Required fields and binding | Cardinality and role rule | Later support owner |
   | --- | --- | --- | --- |
   | `world.planes.image-png` | `planes` entries resolve through `assetReferences`; `canvas` supplies their shared source grid. | Exactly one PNG each for Background, Middleground, and Foreground; each uses the full shared grid and one unique reference/path. | PACK.3 decodes the declaration; PACK.4 verifies complete archive membership, PNG metadata, and digests; PACK.5 accepts the actual fixture; RUN.2 loads bounded resources; RUN.3 maps the three roles to trusted composition operations. |
   | `world.receiver.mask-png` | `receiver` names one asset reference, one target plane role, and integer source bounds on the `canvas` grid. | Exactly one same-grid PNG mask bound to Foreground; bounds use top-left source pixels and half-open edges, with no independent anchor. | PACK.3 checks metadata relationships; PACK.4 verifies the referenced PNG and dimensions; PACK.5 accepts the registered fixture; RUN.2 loads and accounts for the mask; RUN.3 maps it to the trusted receiver operation. |
   | `world.sky.fixed-tint` | `skyProfile` contains only the exact OX-WORLD.3 packed-ARGB pair. | Zero or one profile, present exactly when this optional capability is declared; omission preserves app-owned sky selection and fallback. | PACK.3 checks policy/field agreement; PACK.4 validates the declaration with the archive; PACK.5 accepts the fixture; RUN.3 proves composition against the existing selected-time lighting frame. |

   All dispositions must distinguish source-proven fixture behavior from runtime pack support. App-owned weather, time, celestial and atmospheric defaults remain non-pack inputs. Do not expose internal role enum values as capability IDs. Each later owner must report its slice-specific evidence; no single PACK/RUN slice can claim another owner's boundary.
4. Keep v2 asset-reference integrity rules: unique `refId`, canonical pack-root-relative path, exact `image/png`, lower-case 64-hex SHA-256 of exact bytes. Define reference/role uniqueness and prevent one path or reference from filling conflicting roles. Reject duplicate object keys, extra or missing members, unsupported version pairs, unknown required IDs, unknown optional IDs without an explicit policy, malformed geometry, mismatched declared dimensions and unresolved references as whole-candidate failures. Distinguish metadata checks from resource-byte checks and admission. A missing required asset always rejects; optional omission is allowed only by a named policy with a safe, exact fallback.
5. Set provisional finite bounds for v3 manifest bytes, nesting/tokens, IDs/paths, role and archive-member counts, per-resource and aggregate encoded bytes, dimensions/pixels, decoded RGBA estimate and candidate peak. Derive the minimum from the four measured 887 × 1774 fixture PNGs: 3,916,742 encoded PNG bytes (largest individual resource: 1,726,943 bytes) and 25,176,608 RGBA8888 pixel bytes before overhead. Keep existing v2 caps untouched. The existing 8 MiB OX-55 value is a v2 candidate-load cap covering retained bytes, decoded pixels and reserve; it is not a single-image limit and does not size the four-resource v3 candidate. Assign enforcement and later evidence by boundary: PACK.3 owns manifest structure/count limits; PACK.4 owns archive/member and actual encoded-byte limits; PACK.5 records the accepted fixture inventory and hands off checked estimates; RUN.1 owns installed-generation storage limits; RUN.2 owns decoded-resource and candidate/old-new overlap admission; RUN.3 owns no new byte budget and must demonstrate the accepted trusted mapping. Keep archive, decoded estimate and runtime peak distinct. Label assumptions and required later measurements. Propose caps with arithmetic and headroom, not as measurements of live process memory.

Exact public spelling and numeric thresholds are the output of this contract cycle, within the evidence-bound roles and version decisions above. Any additional role, asset class or arbitrary sky palette is a material scope change requiring Gate 1 review.

## Changes after Gate 1 approval

- Add `docs/SCENE_PACK_MANIFEST_V3.md` as the normative v3 schema and cross-reference contract. Add one compact `manifest.json` example under `docs/scene-pack-examples/` that references the four actual OX-WORLD.3 images by documented pack-relative names and their measured SHA-256 hashes. The example is design-time only; identify the app-owned source path and file size for each reference without copying or claiming a built archive in this slice.
- Extend `docs/SCENE_PACK_RENDERER_COMPATIBILITY.md` with the policy-2 registry and exact required/optional outcomes. Extend `docs/SCENE_PACK_RESOURCE_VALIDATION.md` with a clearly labeled provisional v3 budget and boundary table, preserving the existing v2 numeric rules. Add a short v3 link/disposition to `docs/SCENE_PACK_MANIFEST_V2.md` and `docs/SCENE_PACK_ASSET_REFERENCES.md` only where needed to prevent ambiguity.
- Create a compact validity/disposition and ownership matrix in the cycle evidence directory. After implementation, prepare an editable/rendered behavior board showing version dispatch, capability-to-field binding, rejection ownership, and the `registered-multi-plane` runtime-unavailable boundary before RUN.3, plus a documentation README and resource-provenance table. No UI artwork board applies because visible behavior is unchanged.
- Record actual source-review and document-inspection results in the cycle checkpoint and history. Prepare Gate 3 only after owner approval of the complete Gate 2 documentation package.

## Exclusions and invariants

No Kotlin or Python builder/decoder/validator/installer changes; no pack loading, runtime renderer, scene choice, timeline, weather interpretation, new artwork, arbitrary dimensions, external URLs, scripts, shaders, fonts, executable behavior, or new optional environmental objects. Existing v1 identity and v2/policy-1 contracts, examples and limits remain exactly as accepted. A matching digest establishes integrity, not origin or entitlement. The bundled free scene remains independent of pack acceptance.

## Acceptance and authorized verification

1. The v3 document enumerates every root and nested field, types, permitted values/ranges, cardinality, relation, and fallback; one example is internally consistent with its four source PNG hashes, sizes, dimensions, plane roles and receiver bounds `(298,1208,698,1773)`.
2. A matrix covers valid fixture, unsupported schema/policy, duplicate and extra keys, missing/malformed/duplicate/conflicting references, malformed dimensions/bounds, unknown required/optional capability, missing required asset, and safe optional omission. It assigns decoder, archive validator, installed-generation, or candidate-load ownership to the matching PACK/RUN slice without claiming those paths are implemented.
3. The policy registry links every public ID and parameter to exact v3 fields, cardinality, role binding, source-proven fixture behavior, and the PACK/RUN slice that must implement and evidence each boundary. It states that `registered-multi-plane` is schema-valid but unavailable for runtime activation until RUN.3 proves its trusted mapping, with pre-activation rejection and safe fallback. The legacy compatibility section states exact v2/policy-1 behavior and preserves old caps.
4. Budget arithmetic reconciles the four source PNGs and RGBA estimates, distinguishes compressed archive/storage from decoded/peak cost, and assigns each enforcement and measurement boundary to PACK.3/.4/.5 or RUN.1/.2. No threshold is presented as a measured runtime peak.
5. Inspect the docs and example JSON, calculate source hashes and PNG IHDR dimensions, inspect cross-references and `git diff` for scope. This source/document verification is authorized. Automated tests, builds, device runs and repeated runtime checks are **not authorized** for this plan.

Evidence target: `.codex/test-artifacts/239-ox-pack1-versioned-multiplane-contract/` (README, contract/registry matrix, example provenance/budget table, inspection record, behavior board source/render); eventual `.codex/history/239-ox-pack1-versioned-multiplane-contract.md` and archived plan. The board follows actual implementation at Gate 2. Owner approval of this exact Gate 1 plan and verification is required before any contract files are edited.

## Risks, assumptions and context

- The OX-WORLD.3 valid fixture uses Park art. The v3 contract can name that provenance, but support for different artwork, load-time memory, and full archive admission are unproved. PACK.2–.5 and RUN.2/.3 own those outcomes.
- The fixture's four-resource decoded estimate is 25,176,608 bytes, far above the existing 8 MiB OX-55 v2 candidate-load cap. Proposed v3 candidate limits remain estimates until later runtime measurement.
- If source review shows a required runtime input beyond plane assets, receiver/mask/bounds and fixed sky profile, stop for Gate 1 reconciliation instead of expanding the schema.
- Expected read set for execution: the four cited legacy pack contracts, WORLD.1/.2 geometry tables, WORLD.3 handoff/ledger, targeted decoder/builder source for ownership, and the four PNG headers/hashes. This bounded documentation read set follows the roadmap's 45–60% context target; avoid unrelated application and history reads.

## Gate 1 plan review

Reviewed the roadmap, legacy contracts, WORLD.1/.2 geometry evidence, WORLD.3 handoff and ledger, and recent WORLD/SKY boards. This revision resolved the audit findings with explicit capability bindings, slice ownership, and the pre-RUN.3 rejection boundary. The owner approved this exact FINAL plan on 2026-12-26 before implementation; no scope decision changed after that approval.
