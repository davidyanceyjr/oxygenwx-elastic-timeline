# Cycle plan — 240-ox-pack2-deterministic-builder

State: CLOSED
Plan maturity: FINAL
Cycle ID: `240-ox-pack2-deterministic-builder`
Roadmap items: OX-PACK.2
Objective: Build a deterministic data-only v3 multi-asset scene-pack archive from the approved fixture while preserving v2 behavior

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
  "cycle_id": "240-ox-pack2-deterministic-builder",
  "plan_maturity": "FINAL",
  "active_slice": null,
  "slices": [
    {
      "id": "OX-PACK.2",
      "depends_on": [
        "OX-PACK.1",
        "OX-30",
        "OX-54"
      ],
      "status": "DONE",
      "exit": "A documented invocation builds the approved four-PNG v3 fixture into a deterministic stored ZIP with exact declared payload bytes, five expected non-executable members, stable ZIP-byte digest and OX-54 identity across two builds; the existing v2 baseline retains its established result; one selected invalid input rejects clearly without a new or partial archive; no application or timeline code changes.",
      "outcome": "The developer builder produces deterministic non-executable v3 multi-asset ZIPs from the approved fixture and routes top-level v2 signatures through the existing validator; the v2 baseline result is preserved.",
      "evidence": [
        ".codex/test-artifacts/240-ox-pack2-deterministic-builder/README.md",
        "docs/SCENE_PACK_BUILDER.md",
        ".codex/test-artifacts/240-ox-pack2-deterministic-builder/behavior-board.svg"
      ],
      "ui_artwork_required": false
    }
  ],
  "approvals": {
    "plan": {
      "status": "approved",
      "approved_by": "owner",
      "approved_on": "2026-12-26",
      "sha256": "74e8154a07c97176b291d6c46d465b73f5ab8af41e91d4a36308880f6cdc44c5",
      "rejections": []
    },
    "boards": {
      "ui_artwork_required": false,
      "behavior": {
        "path": ".codex/test-artifacts/240-ox-pack2-deterministic-builder/README.md",
        "approved": true,
        "status": "approved",
        "approved_by": "owner",
        "approved_on": "2026-12-26",
        "artifacts": [
          {
            "path": ".codex/test-artifacts/240-ox-pack2-deterministic-builder/README.md",
            "sha256": "7f5437b1607b3bca8326556df0f5eb34f64c3555fd7401d94490a7ad06e92429"
          },
          {
            "path": ".codex/test-artifacts/240-ox-pack2-deterministic-builder/behavior-board.dot",
            "sha256": "2c5c48048eb55f890f5e77b218799455397a76fe0aaeb62ce448b91717044a04"
          },
          {
            "path": ".codex/test-artifacts/240-ox-pack2-deterministic-builder/behavior-board.svg",
            "sha256": "7042c767b322e261de6a57e97b0deb7e7532b55fffe8eefe1aca7e76fa933a08"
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
      "status": "pending"
    }
  },
  "closeout": {
    "closed_on": "2026-12-26",
    "summary": "Prepared OX-PACK.2 closeout: the deterministic v3 builder, reusable fixture, exact v2 routing, documentation, and Gate 2 behavior package are complete. Gate 3 publication remains pending.",
    "verification": [
      "Two v3 fixture builds exited 0 and produced identical 3919130-byte ZIPs with SHA-256 e2cf08717c82ee1b0522816b0b0adf21bae975a842273e5286c7cd5840576075 and OX-54 identity sha256:afafd444b9393f118ee60ee9505fff8ef95ccc022dbb430b53fa521f4a68f50e.",
      "The v2 baseline build exited 0 with OX-54 identity sha256:38a4b402d8a997e2c248c52b342bace98bb5553ae15142c072d1524fd9e65e1 and an archive byte-identical to the OX-30 reference.",
      "The selected invalid v3 source exited 2 for undeclared unexpected.py and left no output archive or temporary file.",
      "Standard-library archive inspection confirmed five sorted stored members, exact source payload bytes, fixed 1980 timestamp, Unix 0644 modes, zero extra fields/comments, and an archive below its cap.",
      "Source review confirmed immediate oversized top-level v2 signature routing to the existing validator. Automated tests, Android builds, and device runs were not run because the approved plan did not authorize them."
    ],
    "evidence_directory": ".codex/test-artifacts/240-ox-pack2-deterministic-builder/"
  }
}
```
<!-- cycle-manifest:end -->

## Workflow checkpoint

Update this record at every stage boundary. Keep its next-stage read set exact.

<!-- cycle-checkpoint:start -->
```json
{
  "cycle_id": "240-ox-pack2-deterministic-builder",
  "slice_ids": [
    "OX-PACK.2"
  ],
  "stage": "PUBLISH",
  "prior_cycle_state": "ACTIVE",
  "accepted_boards": [
    ".codex/test-artifacts/240-ox-pack2-deterministic-builder/README.md",
    ".codex/test-artifacts/240-ox-pack2-deterministic-builder/behavior-board.dot",
    ".codex/test-artifacts/240-ox-pack2-deterministic-builder/behavior-board.svg"
  ],
  "completed_gates": [
    "gate1_plan_approved",
    "gate2_behavior_approved"
  ],
  "decisions": [
    "Owner chose immediate routing to the existing v2 validator as soon as the oversized-manifest scanner observes a top-level exact v2 signature field.",
    "Reopened implementation: Gate 2 source review found that an oversized malformed v2 manifest could fail in tuple preflight before the existing v2 parser sees it. Owner chose immediate routing to the legacy validator on a top-level exact v2 signature."
  ],
  "open_questions": [],
  "completed_outputs": [
    "Implemented v3 source validation, deterministic ZIP output, reusable fixture source, and builder documentation; authorized v3 reproducibility, v2 sentinel, and undeclared-file rejection checks currently pass.",
    "Implemented exact version dispatch with v2-shaped inputs routed through the existing v2 validator; only (2,1) and (3,2) can succeed.",
    "Built two byte-identical v3 archives from the approved four-PNG fixture; v2 baseline identity and archive bytes match the OX-30 reference.",
    "Prepared the actual-result README and editable DOT / rendered SVG behavior board.",
    "Completed final authorized v3 reproducibility, v2 baseline, and selected invalid-input CLI checks against the immediate top-level v2 signature routing implementation.",
    "Refreshed the Gate 2 README, editable behavior-board source, and rendered SVG with the final scanner behavior and actual command results.",
    "Recorded Gate 2 behavior approval.",
    "Recorded the owner approved status correction in the README and refreshed the Gate 2 documentation fingerprints.",
    "The cycle now enters PUBLISH for prepared closeout and exact Gate 3 candidate review; no commit or push is authorized yet.",
    "Closed slice OX-PACK.2 as DONE.",
    "Cycle closeout summary and verification archived."
  ],
  "evidence": [
    "Final source review: oversized manifest scanner returns immediately after seeing top-level manifestVersion=2 or rendererPolicyVersion=1, then dispatch routes that input to the existing v2 validator.",
    "Final authorized CLI: two v3 builds exited 0 with matching OX-54 identity sha256:afafd444b9393f118ee60ee9505fff8ef95ccc022dbb430b53fa521f4a68f50e and identical 3919130-byte ZIP SHA-256 e2cf08717c82ee1b0522816b0b0adf21bae975a842273e5286c7cd5840576075.",
    "Final authorized v2 baseline build exited 0 with OX-54 identity sha256:38a4b402d8a997e2c248c52b342bace98bb5553ae15142c072d1524fd9e65e1 and byte-identical archive to the OX-30 reference.",
    "The selected invalid v3 source exited 2 with the undeclared unexpected.py rejection; no output ZIP or matching temporary file remained.",
    "Read-only ZIP inspection confirmed five sorted stored members, exact source payload hashes, fixed 1980 timestamp, Unix 0644 mode, no extra fields or comments, and the rendered behavior board was visually inspected.",
    ".codex/test-artifacts/240-ox-pack2-deterministic-builder/README.md",
    "docs/SCENE_PACK_BUILDER.md",
    ".codex/test-artifacts/240-ox-pack2-deterministic-builder/behavior-board.svg",
    ".codex/history/240-ox-pack2-deterministic-builder.md"
  ],
  "next_stage_read_set": [
    ".codex/current.md",
    ".codex/plans/240-ox-pack2-deterministic-builder.md",
    "docs/ROADMAP.md"
  ],
  "next_action": "Record the verified closeout and publication outcome."
}
```
<!-- cycle-checkpoint:end -->

## Intended outcome and authority

Extend the local developer builder to accept the exact `(manifestVersion, rendererPolicyVersion)` pairs `(2,1)` and `(3,2)`. Build one byte-reproducible, data-only v3 archive from the approved four-resource Park fixture while preserving the existing v2 builder contract and OX-54 content-identity framing. OX-PACK.1, OX-30, and OX-54 are DONE. Authority is the OX-PACK.2 roadmap entry and `docs/SCENE_PACK_MANIFEST_V3.md`; PNG checks use `docs/SCENE_PACK_RESOURCE_VALIDATION.md`, and fixture facts use `.codex/test-artifacts/239-ox-pack1-versioned-multiplane-contract/resource-provenance.md`. The OX-PACK.1 approval record is `.codex/history/239-ox-pack1-versioned-multiplane-contract.md`; the board Markdown's pending-approval sentence is stale.

## Implementation changes after Gate 1 approval

1. Refactor `scripts/build_scene_pack.py` into exact version dispatch and separate v2/v3 manifest validation. Keep the existing v2 accepted fields, one-asset shape, source checks, output semantics, and content identity. Reject unsupported or mismatched version tuples. For v3, enforce the closed root and nested shapes, exact JSON integer spellings, IDs, capability/sky agreement, three unique plane roles, one distinct Foreground receiver, four references used exactly once, canvas/bounds, and path grammar. Before constructing a JSON object, reject a manifest over 16,384 bytes, nesting deeper than four containers, or more than 256 parser tokens; count object/array starts and ends, field names, and scalar values as parser tokens, matching the existing decoder convention. Map malformed or limit-exceeding input to a readable `BuildError`, not an uncaught parser exception. Preserve exact manifest bytes in the output.
2. Admit only regular, non-executable source files named by the four canonical references plus root `manifest.json`. Check the manifest with `lstat` before its bounded read. Derive the expected file and ancestor-directory set from the validated manifest, then stream directory entries without sorting or materializing the entire tree; reject the first symlink, unsupported node, or undeclared entry. At most five expected files and eight ancestor directories may be visited; stop at the first additional entry and report its path with a bounded reason. Reject unsafe paths, duplicate IDs/paths, missing files, and output inside the source root. Bound PNG reads before loading bytes: 2,097,152 per PNG and 8,388,608 aggregate; paths are at most 194 ASCII bytes and three segments. Apply the PNG container profile in the "PNG container validation" section of `docs/SCENE_PACK_RESOURCE_VALIDATION.md`: signature; bounded chunk framing, type, ordering and CRC; legal IHDR fields; PLTE/IDAT/IEND requirements; no trailing bytes. Require each IHDR grid to equal the declared valid v3 canvas and compare exact-byte SHA-256 with its declaration. Do not inflate IDAT or decode pixels. Use standard-library code and no image transformation.
3. Write v3 members in UTF-8 path-byte order as classic, single-disk, stored ZIP with no ZIP64, encryption, extras, comments, directory entries, or data descriptors. Set every member's DOS date/time to 1980-01-01 00:00:00, creator system to Unix (3), create/extract ZIP version to 20, general-purpose flags and internal attributes to zero, and external attributes to regular-file mode 0644; use no archive comment. Require exactly the root manifest and four PNGs, and enforce the 16-entry, 16,384-byte central-directory and 8,192-byte local-header/EOCD reserve ceilings. Compute the existing OX-54 identity from exact sorted payload members. Check the produced archive against the v3 8,429,568-byte cap; publish via a same-directory temporary file and atomic replace only on success. A rejected source creates no new archive or temporary artifact; an already existing output remains unchanged.
4. Add a reusable fixture source at `docs/scene-pack-examples/multi-plane-fixture-v3/`: copy the approved example JSON byte-for-byte to `manifest.json`, and copy the four app-owned PNGs to their declared paths without re-encoding. Document the exact invocation and version-specific build rules in `docs/SCENE_PACK_BUILDER.md`. Record source hashes, member inventory and archive/content identities in the cycle evidence. At Gate 2, prepare an editable/rendered behavior board for version dispatch, source admission, rejection, and output. No UI artwork applies.

## Exclusions and invariants

No Kotlin or app code, runtime decoder, validator, installer, renderer, timeline, visible UI, new import route, remote fetch, executable pack content, image artwork, or new schema/capability. `registered-multi-plane` remains unavailable for runtime activation until OX-RUN.3. Preserve the v2/policy-1 contract and numeric limits; do not claim that a builder-produced archive is trusted or runtime accepted. Do not change the OX-54 identity algorithm or conflate it with the ZIP-byte digest.

## Acceptance and authorized verification

1. A documented command builds the real v3 fixture from its declared source. Two separate invocations produce identical ZIP bytes and SHA-256, the same reported OX-54 content identity, exactly five expected stored members in stable order, exact source payload bytes and non-executable fixed metadata. The archive stays within the v3 count and byte ceilings.
2. One existing v2 baseline invocation succeeds with its established member set and OX-54 content identity; source/diff inspection confirms the legacy validation branch and limits are unchanged.
3. One risk-selected invalid v3 source (for example a mismatched PNG digest or an undeclared executable file) rejects at a fresh output path with a clear reason, no output archive, and no temporary artifact. Source inspection confirms that invalid input cannot replace an existing archive and covers the remaining path, budget, cross-reference, PNG, parser, and source-inventory checks.
4. Review the exact fixture provenance, manifest/source hashes, ZIP member inventory, archive digest, builder output, documentation and diff. This plan authorizes the necessary direct CLI builds and one invalid CLI invocation as manual verification. It does **not** authorize running automated test suites, Android builds, device runs, or broad input matrices. Record all commands and pass/fail/not-run results.

Evidence target: `.codex/test-artifacts/240-ox-pack2-deterministic-builder/` with README, reproducible commands/results, source/member hash inventory, two-build comparison, v2 sentinel, invalid-case record and behavior board evidence; eventual `.codex/history/240-ox-pack2-deterministic-builder.md` and archived plan. Because visible app behavior is outside scope, source and archive evidence suffices.

## Risks, assumptions, and context estimate

- The four fixture PNGs are copied into a new source directory, adding about 3.9 MB of duplicate binaries to the candidate. This preserves a declared, stable build input for later PACK slices. No art is regenerated.
- The build-time PNG profile does not inflate IDAT or decode pixels. PACK.4 makes its own archive/resource trust decision.
- Expected execution reads: this plan, v3 contract, OX-54 identity document, targeted builder code, legacy baseline example, the four PNG headers and provenance, and the roadmap entry. Expected edits: builder, fixture source, builder guide, evidence, and behavior board. Rough context demand is 20,000–30,000 tokens including implementation and review, with uncertainty from PNG edge cases; the available context window is unknown, so a percentage cannot be established. Keep reads targeted, reserve correction room, and checkpoint before any scope split.
