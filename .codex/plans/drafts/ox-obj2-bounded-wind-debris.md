# OX-OBJ.2 — bounded wind debris

Status: Complete. The user selected exactly three drawn instances, one per depth band. Source plane PNGs and cloud artwork stay unchanged.

## Outcome

Add a component-based, selected-time wind effect to the Registered Park scene. A capability-present v5 pack supplies exactly three standalone RGBA PNGs: a single autumn leaf, a small leaf cluster, and a dust wisp. Trusted app code draws one instance in each scene depth band: the single leaf behind Middleground, the cluster between Middleground and Foreground, and the dust wisp in front of Foreground. Each band has app-owned size, speed, and phase bounds. The sprites travel in the direction the wind is blowing at speeds proportional to the selected supported wind speed.

The base Background, Middleground, Foreground, and walkway receiver bytes remain intact. There are no plane cutouts, replacement vegetation, pack-authored paths, timing values, counts, or callbacks. Existing cloud art and cloud motion remain unchanged.

## Accepted boundaries

- Use manifest v5 and renderer policy v4, exact compatibility tuple (5,4). Preserve (2,1), (3,2), and (4,3) behavior and exact installed fixture identities.
- Add optional capability world.wind-debris.sprites-png. V5 retains the v4 optional world.sky.fixed-tint and world.fixture.emitter-anchor declarations and their existing exact field shapes. Optional declarations remain independently present or absent with existing agreement rules.
- Without wind debris, v5 has exactly the four existing plane/receiver refs and no windDebrisSprites field. With wind debris, v5 has exactly seven refs and a windDebrisSprites array of exactly three entries.
- Registered sprite IDs and refs are fixed:
  - park-wind-leaf-single / wind-debris-leaf-single
  - park-wind-leaf-cluster / wind-debris-leaf-cluster
  - park-wind-dust-wisp / wind-debris-dust-wisp
  Each ID and ref appears once. Trusted app code draws the single leaf behind Middleground, the leaf cluster between Middleground and Foreground, and the dust wisp in front of Foreground. Packs declare no depth, motion, or placement data.
- Each entry has exactly id and assetRef. Asset dimensions come from the decoded PNG. Each image is a non-interlaced RGBA8 PNG with transparent pixels. Reject duplicate or unknown entries, wrong bindings, unresolved refs, malformed images, and every undeclared resource.
- Wind behavior is app-owned. Render exactly one instance in each of the three depth bands, for a fixed maximum of three visible instances. Assign deterministic per-band phase offsets. Cap each draw width at an app-owned fraction of the actual scene viewport width; preserve source aspect ratio. Cap wind speed at 50 km/h. No manifest field can alter speed, size, phase, copy count, path, opacity, or blend behavior.
- Keep existing limits: 16 KiB manifest; depth 4 and 256 JSON tokens; at most 16 ZIP entries; 2,097,152 encoded bytes per resource; 8,388,608 encoded bytes across resources; canvas axes at most 2,048 and total canvas pixels at most 2,097,152; 8,388,608 decoded bytes per resource; 33,554,432 decoded bytes per candidate; and 100,663,296 bytes for RUN.2 admission. Enforce aggregate checks over all seven resources. Never raise v2–v4 limits.
- Register one exact Release fixture named registered-park-wind-debris-v5 with its own archive SHA-256 and content identity computed from the final manifest and resource bytes. Release accepts only exact registered archives. V5 capability omission remains covered by strict validation and the installed v4 static route; do not add a second v5 omission fixture.

## Art preparation

Create three separate transparent PNGs with the GIMP 3 workflow, using the existing Urban Park illustration palette and leaf shapes as visual reference. Keep the source XCF and v4 plane PNGs read-only. Save editable artwork sources and final dimensions in the slice artifact record. Inspect transparency and at-size readability on the actual installed scene. The dust wisp must remain visually light enough to read as airborne dust and must not form a solid bar.

Measure and record actual PNG dimensions, alpha extent, encoded sizes, and decoded estimates. All seven installed resources must remain inside existing resource caps. Existing base four resources account for 25,176,608 estimated RGBA8888 bytes; the three new sprites share the remaining candidate allowance.

## Selected-time wind motion

Reuse the shared one-to-one selected-time wind pairing already used by ParkCloudMotionTrack. Both speed and wind-from direction must be finite canonical SUPPLIED points, their source-valid times differ by at most 3,600 seconds, and each pair is active from the later source time until the earliest of one hour later, the next pair, or selected-window end.

For active pair speed s and wind-from bearing b, clamp s to 0–50 km/h and use the downwind unit vector (sin(b + 180°), -cos(b + 180°)) in Canvas coordinates. Per-band speed is the clamped speed fraction multiplied by an app-owned viewport-diagonal-per-hour rate and depth multiplier. Integrate displacement over earlier active pairs, keeping the phase stable across pair changes; unsupported or missing intervals contribute no movement. Position is evaluated from selected time, never wall-clock time or accumulated frame deltas. Re-evaluating the same instant, evidence, and viewport yields the same sprite positions.

No active supported pair or calm wind yields no wind-debris draws. Reduced motion also yields no debris draws. Existing cloud fallback and cloud motion remain unchanged. Sprite drawing allocates no bitmap per frame and clips all effects to the scene viewport.

## Draw order

Draw the background depth band after the existing sky/cloud and sky-atmosphere passes but before Middleground. Draw the middle depth band after Middleground and before Foreground. Draw the foreground depth band after Foreground, fixture emitter, and WALKWAY_RESPONSE passes so debris is visibly in front of all scene planes and the receiver response. The existing receiver resource, bounds, mask, and eligibility remain unchanged.

## Implementation and evidence scope

Carry the v5 contract through builder, decoder, resource validator, content identity, installer and restore, candidate admission/decode, runtime policy, exact Release gateway, trusted adapter, and Park renderer. Preserve atomic generation publication, explicit selection, candidate ownership, and detach-before-close behavior.

Focused evidence must establish:

- Strict v5 schema, exact four-resource omission shape, exact seven-resource paired shape, resource totals, malformed/partial/duplicate/extra rejection, and unchanged v2–v4 identities.
- All three alpha PNG resources decode within the existing memory policy and Release exact-identity allowlist.
- Pure selected-time path behavior for cardinal bearings, speed proportionality and cap, stable repeated evaluation, pair changes, calm, reduced motion, gaps, and missing, unsupported, malformed, unpaired, or expired points.
- Correct three-band render order, viewport clipping, app-owned scale/count caps, exactly three total instances, unchanged base bytes, and unchanged walkway receiver/response.
- An installed Release observation with original screen capture and source logs. Compare two selected instants from the same wind pair to show deterministic movement while preserving matched catalog/location context. No mockup can replace installed evidence.
- Reuse prior install/restore, candidate admission, plane composition, exact Release route, and ATM.4 wind-pair evidence only within their recorded boundaries.

Update OX-OBJ.2 behavior and UI boards from implemented source and installed evidence. Record the exact fixture, artwork sources, measured sizes and totals, wind input/pair, selected instants, commands, results, prior evidence references, and limitations in the slice artifacts and history. Cloud shape redesign remains a later slice.

## Completion record

- The instance-count ambiguity was resolved with the user: exactly three total, mapped as single leaf behind Middleground, leaf cluster between Middleground and Foreground, and dust wisp in front of Foreground. The alternative nine-instance renderer was removed.
- Exact v5 fixture and content identity are recorded in `.codex/test-artifacts/250-ox-obj2-bounded-wind-debris/README.md`; the four v4 base PNG hashes match.
- Debug focused suite: 83 tests, 82 passed and one optional artifact-backed test skipped because `OX26_PACK_ARTIFACT` was not set; no failures or errors. Release focused suite: 12 passed; Release assembly passed.
- Installed Release on Pixel 3 XL `8AKY0M32X` restored and drew v5 with 25,347,488 retained decoded bytes. Matching hourly captures and the scoped Release trace show two instants in the same active one-hour wind pair and report three sprite assets / three draw instances.
- Editable and rendered boards: `.codex/concepts/OX-OBJ.2-bounded-wind-debris/`. Final screenshots, hierarchies, capture metadata, and Release trace are in the cycle artifact directory.
