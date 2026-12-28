# OX-RUN.3 trusted composition proof and limits

**Scope:** OX-RUN.3, cycle `246-ox-run3-trusted-world-composition`  
**Status:** Installed debug proof documented for Gate 2 review  
**Evidence build:** Debug APK SHA-256 `94beebd32b8fbb008deda0444d8aaaf51d32fa1cb2f92a4edf800a5bb008c992`

OX-RUN.3 maps the accepted v3 registered-world fixture into the existing
scene operations. Its proof compares the installed PACK.5 fixture candidate
with the app-owned internal reference while both use the same selected reading
and host. The visible comparison and exact identity inputs are recorded in
the [cycle evidence README](../.codex/test-artifacts/246-ox-run3-trusted-world-composition/README.md).

This is a debug-only proof for these two known compositions. It does not
establish general activation for arbitrary or third-party packs, release
activation, a public import or persistence flow, trusted origin, entitlement,
different-art acceptance, or new resource and memory limits. The v3 schema,
policy-2 meanings, rejection contract, and v2 behavior remain unchanged.

## Mapping into existing scene operations

The candidate manifest uses `manifestVersion: 3`, `rendererPolicyVersion: 2`,
`engineCompatibility: 1`, and `worldDefinitionRef: registered-multi-plane`.
The candidate loader admits and owns four decoded resources. The RUN.3
adapter checks the open owner and fixture identity, resolves the three plane
roles by their explicit role IDs, verifies the shared pixel grid, and
registers them through `RegisteredWorldPlanes`. It registers the walkway mask
as a `RegisteredSceneReceiver` on Foreground with the existing half-open
bounds. It does not reparse the archive or build a generic renderer graph.

| Fact | Internal reference | Installed fixture candidate |
| --- | --- | --- |
| World identity | `catalog-world3-internal-reference` / `bundled-debug-fixture` / `app-resources:urban-park-three-plane-fixture` | `registered-park-fixture-v3` / `run2-device-proof-v1` / `sha256:afafd444b9393f118ee60ee9505fff8ef95ccc022dbb430b53fa521f4a68f50e` |
| Background | `drawable:urban_park_background` | `plane-background` |
| Middleground | `drawable:urban_park_middleground` | `plane-middleground` |
| Foreground | `drawable:urban_park_foreground_matte` | `plane-foreground` |
| Foreground receiver | `drawable:urban_park_walkway_solar_mask` | `receiver-walkway` |
| Receiver bounds and grid | `(298,1208,698,1773)` on `887 × 1774` | `(298,1208,698,1773)` on `887 × 1774` |
| Fixed sky palette | Present: sky `1715299214`, horizon `1724023656` | Present: sky `1715299214`, horizon `1724023656` |

The policy order is app-owned: Background, weather sky, eligible fog/haze,
stars, eligible Sun and Moon, Middleground, Foreground, then eligible walkway
response. Eligibility comes from the selected reading and existing lighting
rules, not manifest-array order. The captures below demonstrate only the
roles and facts visible in those states; they do not claim a Moon or stars
proof. Missing or rejected registration is fail-closed and does not publish a
partial candidate.

## Installed evidence

The reference and candidate pairs use the same retained source facts within
each comparison. The Sun proof-entry route is an exact-time, cache-only LIVE
request. It pins the Phoenix record to `asOf`
`2026-12-28T04:39:46.316656Z` and stored-payload SHA-256
`88fbe8388d3d76ae7911d08fdf4ed8e3fc44a077c15cf486feeb17edfad82c1e`; the
selected instant is `2026-12-18T14:35:00Z` (07:35 MST). The typed Sunny event
is from `14:00Z`; nearest condition and visibility samples are from `15:00Z`.
Both worlds show Sunny, 44°F, apparent 37°F, and 5 mph wind. The cold-start
route and its Activity recreation reload the pinned cache row and selected
instant with zero source-load calls and zero storage-write attempts.

The FOG pair uses the existing debug REPLAY activation, not the new
cache-only LIVE proof-entry mode. Both worlds use Chicago record
`sg11-visibility-wind-typed-v2`, captured from SIMULATED, with `asOf`
`2026-10-28T12:00:00Z`, payload SHA-256
`adab57aaf3d14e6616e70d94471089272400171f098e461868d3b61d2c765308`, and
selected instant `2026-10-28T14:00:00Z` (09:00 CDT). Both show FOG code 45,
48°F, unavailable apparent temperature, 0 mph wind, and Chicago as the saved
place label.

| Pair | Installed state and result |
| --- | --- |
| Sun portrait | Reference and candidate use the pinned LIVE row and 07:35 MST. Both report a `1440 × 2733` Canvas and the same composition geometry. |
| Sun landscape | After Activity recreation, both proof choices reload the same pinned LIVE row and selected instant. Both report a `2789 × 1286` Canvas and retain matching plane and receiver geometry. |
| FOG portrait | The existing debug REPLAY route retains Chicago name and display label with the same replay facts in both worlds. |
| Candidate rejection | Candidate B fails with typed `CLOSED_OWNER`; candidate A remains open, visible, and selected at the same Sun instant. The later lifecycle trace records detach before close and then zero loader slots and decoded bytes. |

All eight inherited proof images were recaptured on Pixel 3 XL `8AKY0M32X`
with the post-proof-entry APK. Portrait screenshots are `1440 × 2960`; the
landscape screenshots are `2960 × 1440`. The source grid is `887 × 1774`.
Portrait center-crop uses offset `(0,-73)` and size `1440 × 2880`; landscape
uses offset `(0,-2146)` and size `2789 × 5578`. Each reference/candidate pair
has matching measured Canvas bounds and receiver geometry. The screenshots
remain direct device captures; their JSON sidecars link each image to its
hierarchy, trace, identity facts, geometry, and SHA-256.

The FOG label check is visible proof of the narrow activation metadata fix:
saved place name and display label travel with the saved location selected by
debug activation. It does not change the saved record or REPLAY source facts.

## Candidate ownership and rejection

The host publishes a candidate only after the current request is prepared and
registration succeeds. A candidate rejected before publication is closed
without replacing the visible world. Replacing or leaving a visible candidate
first requests draw-node detachment; the keyed draw subtree acknowledges
detachment; the host then closes the bitmap owner. The installed lifecycle
trace records `detach-requested`, `detached`, and `closed:detached`, followed
by zero loader slots and zero retained decoded bytes. The candidate A/B
rejection pair preserves A's visible scene and selected time while B remains
unpublished.

## Debug route and failure boundary

The proof-entry extra is `debug_catalog_run3_world_proof`, with accepted
values `internal_reference` or `installed_candidate`. It is accepted only on
the exact-time cache-only LIVE route with a saved location ID, the LIVE
dataset, no replay ID, a selected instant, `forceRefresh=false`, and the
required exact `asOf` and payload digest. Unknown values or incomplete
combinations reject. The requested mode reaches the screen only after cache
activation and selected-instant validation succeed. It is not persisted.

After Activity recreation, the retained exact-time route reloads the same
pinned record and reapplies the proof choice only after success. Missing,
invalid, or mismatched cache rows fail closed; the route does not fall back to
a provider request. Normal LIVE activation keeps its existing refresh
behavior. The added debug storage-write counter and source-load counter remain
at zero across the successful cache-only proof and recreation.

## Source and verification record

Relevant sources are `WorldPackCompositionPolicy.kt`,
`WorldPackCompositionAdapter.kt`, `WorldPackHostOwnership.kt`,
`CatalogTimeLabScreen.kt`, `CatalogPickerDelegate.kt`,
`CatalogActivationCoordinator.kt`, and `CatalogDatasetStorage.kt`. The
cycle-specific [mapping matrix](../.codex/test-artifacts/246-ox-run3-trusted-world-composition/world-mapping-matrix.md),
[ownership trace](../.codex/test-artifacts/246-ox-run3-trusted-world-composition/world-ownership-trace.md),
and [verification results](../.codex/test-artifacts/246-ox-run3-trusted-world-composition/verification-results.md)
link the exact installed captures and commands.

The previously authorized focused Debug unit suite passed, and the Debug APK
build passed. The final post-proof-entry APK digest verifies against the
recorded file. This cycle used the Pixel 3 XL only; it does not establish a
device matrix, process-wide memory peak, or release installation.
