# OX-WORLD.2 implementation and installed evidence

Cycle `237-ox-world2-neutral-receiver-eligibility` · Pixel 3 XL `8AKY0M32X` · baseline revision `68b9c64b44209cc1c449947487b9393b5d0c94f2` · candidate is the same revision plus the two implementation files listed below.

## Implemented result

[`UrbanParkSceneResources`](../../../app/src/main/java/com/oxygen/weather/timeline/presentation/scene/UrbanParkSceneResources.kt) declares the Background as a nonreceiver and the Foreground walkway as the one registered receiver. The Background declaration has no receiver mask. The walkway registration uses the matching full-plane image and mask, measured bounds, and existing shared plane transform; it stores no separate receiver anchor. The owner selected this mask-grid registration and confirmed that the two shadow anchors remain distinct.

[`CatalogUrbanParkScene`](../../../app/src/main/java/com/oxygen/weather/timeline/ui/AtmosphericScene.kt) decodes the required plane images and walkway mask and registers them before constructing any Park drawing entries. Nonpositive dimensions, unequal planes, an invalid mask size, or invalid/mismatched receiver bounds reject registration. If a required decode or registration fails, the renderer calls the existing First City renderer with `composition.firstCity` and returns before Park drawing. This invalid-resource fallback is the owner-selected behavior.

Valid walkway resources route to the existing solar/lunar directional response calls and contact-shadow operation. Existing source policy, response math, ordering, blue-wall operation, emitter behavior, and fixed shadow artwork are unchanged. The Background keeps its selected-time grade and receives no walkway response. With no natural source above the horizon, directional tint and projected silhouettes are omitted; the neutral plane grade and fixed contact shadows remain.

The [receiver registration table](receiver-registration-table.md) records selected asset hashes, dimensions, alpha bounds, receiver bounds, shadow anchors, and decoded-cost inputs. The [behavior board](behavior-board.md) traces the validated draw route and invalid-resource fallback. The [UI artwork board](ui-artwork-board.md) arranges the actual installed screenshot pairs. The [build/install record](candidate-build-install.txt) binds the candidate APK hash to its verification command. The external-pack manifest, validator, installer, and runtime-loading boundary remain deferred.

## Installed comparison

| State | Pre-change baseline | Candidate | Result |
| --- | --- | --- | --- |
| Phoenix Sunny · Dec 26, 2026 · displayed **11:24 AM MST** | [PNG](captures/sun-baseline.png) · [metadata](captures/sun-baseline.json) · [hierarchy](captures/sun-baseline.xml) · selected 11:24:59 | [PNG](captures/sun-candidate.png) · [metadata](captures/sun-candidate.json) · [hierarchy](captures/sun-candidate.xml) · selected 11:24:14 | Both have positive Sun elevation and the same displayed minute. The selected instants differ by 45 seconds. Canvas normalized MAE: `6.71327e-5`. |
| Phoenix Clear night · Dec 10, 2026 · **12:00 AM MST** | [PNG](captures/no-source-baseline.png) · [metadata](captures/no-source-baseline.json) · [hierarchy](captures/no-source-baseline.xml) | [PNG](captures/no-source-candidate.png) · [metadata](captures/no-source-candidate.json) · [hierarchy](captures/no-source-candidate.xml) | Exact selected-instant match; neither Sun nor Moon is above the horizon. Canvas normalized MAE: `0`; all pixels match. |

The measured Park Canvas is `[0,171][1440,2386]`, or 1440×2215, inside each 1440×2960 screenshot. UI hierarchies confirm Phoenix, selected date/time, condition, mural facts, and timeline bounds. The Sunny baseline is 45 seconds later than the candidate, though both show 11:24 AM in the UI; the mismatch is preserved in metadata rather than hidden. The no-source pair is exact to the selected second and pixel-identical on the Canvas.

## Verification record

| Command / review | Result |
| --- | --- |
| `python scripts/dev.py build` | **PASS** — debug build completed. |
| `python scripts/dev.py run --serial 8AKY0M32X` | **PASS** — debug APK built, streamed install succeeded, and `MainActivity` launched. Candidate APK SHA-256: `a13ca6fe84467ce192c0efe6722d5b1417aef4bd5b585780e39103dd8071d3a7`. |
| `git diff --check` | **PASS** — no whitespace errors in the implementation diff at verification time. |
| `file`, `sha256sum`, `identify`, and the recorded alpha-trim command for selected plane/mask resources | **PASS** — see [resource inventory](resource-inventory.txt). All four decoded inputs have source size 887×1774. |
| Source review of `loadRequiredUrbanParkBitmap`, `UrbanParkSceneResources.register`, the Park Canvas construction boundary, existing response calls, and `ScenePlaneDirectionalResponse` / `ScenePlaneDirectionalShadow` | **PASS** — invalid required resources return before Park draw entries; response and contact operations remain mask- and source-alpha-clipped. |
| NREL SPA calculations at the selected Sunny instants | **PASS** — Sun elevation +31.197445° (baseline) and +31.150914° (candidate); both source directions are eligible. |
| NREL SPA and Astronomy Engine calculations at Dec 10 12:00 AM MST | **PASS** — Sun −78.503569° and Moon −71.8597°; both are below the horizon. |
| `magick compare -metric MAE` on each 1440×2215 Canvas crop | **PASS** — Sunny `4.39954 (6.71327e-5)`; no-source `0 (0)`. |
| Automated tests | **NOT RUN** — the approved plan excludes test additions and execution. |

The invalid-resource route was verified by source review; no resource-failure fixture was executed. Installed evidence covers one Pixel 3 XL debug device. The Sunny pair has a 45-second selected-instant difference. No publication approval, commit, or push is claimed. Gate 2 owner approval remains pending for this documentation package.
