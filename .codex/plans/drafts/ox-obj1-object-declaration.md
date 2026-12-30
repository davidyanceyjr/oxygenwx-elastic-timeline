# OX-OBJ.1 — registered fixture-anchor declaration implementation plan

**Maturity:** Owner-authorized implementation scope; revised from the static-image proposal by the owner.
**Objective:** Declare the existing Urban Park wall-sconce emitter anchor as bounded optional v4 scene-pack metadata. Keep the current three plane PNGs, sconce artwork, and app-owned emitter implementation. Preserve the accepted v3 Release fixture and other pack contracts.

## Evidence and dependencies

- `docs/ROADMAP.md` defines OX-OBJ.1 and marks its direct dependencies OX-RUN.5 and OX-43 DONE. OX-OBJ.2–.4 consume the resulting declaration pattern.
- OX-RUN.5's capability ledger records the closed `(manifestVersion, rendererPolicyVersion) = (3,2)` contract: three plane PNGs, one Foreground receiver PNG, and an optional fixed sky tint. V4 is required for a new public emitter-anchor capability.
- OX-RUN.4 limits Release import, catalog eligibility, and trusted composition to an exact v3 archive/content identity. V3 and its exact registration remain unchanged; v4 needs its own fixture record.
- The current Foreground remains the full scene plane, including the visible wall sconce. App-owned lighting in `UrbanParkArtificialEmitter.kt` already defines ID `wall-sconce-west`, `WALL_SCONCE` shape/masks, weather/time eligibility, and source anchor `(211, 870)` on the active 887×1774 Park canvas.
- Pack anchor metadata identifies the host and source-pixel location. It provides no image, emitter shape, mask, light strength, weather input, or executable behavior. The application keeps those owners.

## Owner-directed scope correction

The approved static-image object proposal is replaced by an optional fixture-anchor declaration. Do not extract a second PNG, amend Foreground, paint hidden wall pixels, or add a second lamp draw. The physical fixture stays baked into the existing Foreground plate; the existing code renders its light at the registered anchor. V2 and v3 contracts and exact fixture dispositions stay unchanged.

## V4 declaration to freeze

The contract pair is `(manifestVersion, rendererPolicyVersion) = (4,3)`. Required capabilities remain `world.planes.image-png` and `world.receiver.mask-png`. Optional capabilities are `world.sky.fixed-tint` and `world.fixture.emitter-anchor`.

| Field | V4 rule |
| --- | --- |
| `emitterAnchors` | Root array of exactly one entry when `world.fixture.emitter-anchor` is declared; absent otherwise. |
| `emitterAnchors[0].id` | A unique scene-local ID using the v3 reference-ID syntax and 64-byte ASCII limit. The approved fixture uses existing app-owned ID `wall-sconce-west`. |
| `emitterAnchors[0].anchor` | Exact object with integer source-canvas `x` and `y`; both must lie inside `canvas`. The approved fixture uses `(211, 870)`. |
| Resource effect | No new PNG or resource reference. The three image planes and one receiver remain the complete four-resource set. |
| Runtime binding | The trusted app consumer maps the approved ID to the existing `WALL_SCONCE` emitter and uses the declared point as its bulb anchor. The app retains emitter shape, masks, lighting policy, and draw pass. Unknown app-owned IDs reject trusted registration. |

No motion, animation, arbitrary emitter type, color, strength, weather read, object asset, or pack callback is exposed. The anchor only positions an existing app-owned emitter. V4 preserves the v3 canvas, manifest, ZIP, and four-resource budgets; decoded candidate estimates do not grow.

| Input | V4 disposition |
| --- | --- |
| Anchor capability and one valid anchor entry both present | Accept structurally; trusted registration binds only a known app-owned emitter ID. |
| Anchor capability and entry both absent | Accept the four-resource base shape; no pack-provided anchor is available. |
| Capability without entry, or entry without capability | Reject the complete manifest. |
| Multiple entries, duplicate IDs, invalid ID, non-integer/out-of-canvas point, extra field | Reject before installation. |
| Unknown capability, unsupported tuple, missing/corrupt resource, or invalid bytes | Reject before candidate publication. |
| Structurally valid v4 archive outside the exact approved Release fixture | Builder/validator may accept; Release import and selection reject. |

## Scope and implementation sequence

1. **Confirm the binding.** Trace the existing `wall-sconce-west` emitter through its anchor, glass/pool masks, and draw pass. Record the unchanged Foreground hash and canvas. No art edit or pixel extraction.
2. **Freeze the anchor contract.** Specify v4 schema dispatch, `world.fixture.emitter-anchor`, `emitterAnchors`, omission/rejection behavior, and exact `(211,870)` source coordinates. Keep v2/v3 decode, validation, install, and Release behavior unchanged.
3. **Extend the data path.** Update the local builder/example, v4 decoder and archive validation, persistence/resolve path, candidate snapshot, trusted adapter, and exact v4 Release fixture. Carry the immutable anchor into the existing app-owned emitter draw path. Keep selection atomic and v3 identity checks exact.
4. **Build and compare the fixture.** Build a deterministic v4 archive from the same four existing Park resources. Record manifest/archive hashes, anchor coordinates, unchanged artwork hashes, and resource/admission ledger. Compare v4 with bundled Park at matched selected time and viewport; inspect the fixture, light pool, receiver, and pass order. The visual art remains unchanged.
5. **Prove bounded Release selection.** Import/select the exact v4 fixture in a non-debuggable Release build, switch away and back, reject an invalid anchor/resource and unlisted archives while retaining selection, and restore both the legacy v3 and new v4 fixture with their recorded metadata. Reuse RUN.5 evidence for unchanged timeline mechanics.

## Interfaces and invariants

- `wall-sconce-west` remains the code-owned emitter identity. V4 pack metadata may supply its finite source-pixel anchor; it cannot author emitter behavior or change its weather/time eligibility.
- The pack provides the unchanged three planes and receiver plus optional anchor metadata. The application retains renderer, lighting, weather, motion, shadows, masks, information, and accessibility ownership.
- V3 remains the exact four-resource contract and exact accepted Release fixture. V4 receives a distinct app-owned pack ID, display name, opaque version, content identity, and exact archive hash.
- Import remains user initiated and does not auto-activate. Invalid imports preserve the selected world. Unknown capabilities, unsupported tuples, invalid anchors, and invalid bytes reject safely.
- Resource accounting remains the four-resource v3 profile because anchor metadata adds no decoded bitmap.

## Acceptance and verification

| Acceptance claim | Focused evidence |
| --- | --- |
| Anchor is authorable and versioned | V4 example manifest and local build; exact tuple/capability/field contract; decoder and validator acceptance. |
| Invalid and absent declarations have defined results | Source trace for omission, unsupported capability, duplicate/unknown ID, invalid point, and missing/corrupt resource. Automated tests require separate owner authorization and are not included here. |
| Release admission remains bounded | Exact legacy v3 and new v4 fixture import/select/restore; unlisted archives and invalid anchors reject without changing selection; registration metadata retained. |
| Existing scenes remain compatible | Source review and one unchanged bundled Park comparison; v2/v3 stay closed under existing schemas. |
| Existing emitter uses the pack anchor | Source-to-code binding table and matched Release observation showing one unchanged wall sconce and one app-owned light at `(211,870)`. |
| Resource lifetime remains bounded | Four-resource accounting, unchanged candidate memory limit, switch/retirement observation, and recorded current-generation state. |

## Evidence targets and closeout

Under the eventual cycle's `.codex/test-artifacts/<cycle-id>/`, save the anchor/ownership table, unchanged source-art hashes, exact manifest/archive identity, contract and resource ledger, focused command logs, matched Release captures, negative-case source results, and a README distinguishing installed observation from source review. Put the outcome in `.codex/history/<cycle-id>.md` and archive the final plan when the cycle is assigned. Boards are not prerequisites for implementation.
