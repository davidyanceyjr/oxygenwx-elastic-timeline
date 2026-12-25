# OX-WORLD.1 implementation and installed evidence

Cycle `236-ox-world1-registered-plane-geometry` · Pixel 3 XL `8AKY0M32X` · published baseline `90b0fe84f9c2443cff7802d0446ad3c543d04b9c` · candidate working tree based on that revision.

## Implemented result

[`ScenePlaneStack`](../../../scene-core/src/main/java/com/oxygen/weather/scenecore/ScenePlaneStack.kt) now rejects nonpositive or unequal required image dimensions in its constructor, before the Park Canvas can draw any plane. The same file exposes `ScenePlanePoint.toViewport(transform)`, using the existing Background-derived destination. [`ScenePaintedDataSurface`](../../../scene-core/src/main/java/com/oxygen/weather/scenecore/ScenePaintedDataSurface.kt) routes its four-corner viewport projection through that helper. There are no app drawing-owner, anchor, resource, sky, lighting, mural, timeline, or input source changes in this implementation.

The [registration table](source-registration-table.md) gives actual full image sizes, formats, SHA-256 hashes, nonzero-alpha bounds, source coordinate conventions, landmark owners, valid and invalid geometry, and optional-role behavior. The [behavior board](behavior-board.md) traces the source contract. The [UI artwork board](ui-artwork-board.md) uses actual matched baseline/candidate captures; its [editable SVG](ui-artwork-board.svg) and [rendered PNG](ui-artwork-board.png) retain separate original PNGs in [`captures/`](captures/).

The owner approved the original plan and then approved replacing its unavailable OX-114 capture instants with two documented Phoenix events. The old OX-114/OX-115 capture filenames are recorded in historical boards, but those originals are absent from this checkout and Git history. The replacement states were already recorded in OX-LS.7; its [Sunny metadata](../223-oxls7-production-lighting-integration/clear-day-candidate-metadata.json) and [bright-Moon metadata](../223-oxls7-production-lighting-integration/bright-moon-candidate-metadata.json) establish the chosen source-valid roles. The new matched captures below were taken at the changed `:scene-core` seam on this cycle's two installed builds.

## Matched installed captures

| State | Published `90b0fe8` baseline | Candidate | Observed result |
| --- | --- | --- | --- |
| Phoenix Sunny, Dec 18 2026, **10:07:55 AM MST** | [PNG](captures/sun-baseline.png) · [metadata](captures/sun-baseline.json) · [UI XML](captures/sun-baseline.xml) | [PNG](captures/sun-candidate.png) · [metadata](captures/sun-candidate.json) · [UI XML](captures/sun-candidate.xml) | Same Sun, skyline/horizon crop, kiosk/wall registration, source-alpha boundaries, foreground banner, and order. |
| Phoenix Clear night, Dec 17 2026, **7:02:13 PM MST**; supported bright Moon | [PNG](captures/moon-baseline.png) · [metadata](captures/moon-baseline.json) · [UI XML](captures/moon-baseline.xml) | [PNG](captures/moon-candidate.png) · [metadata](captures/moon-candidate.json) · [UI XML](captures/moon-candidate.xml) | Same Moon/glow, sky and skyline crop, kiosk/wall registration, lamp/banner depth, foreground edge, and order. |

Each saved UI hierarchy confirms the selected instant to the second, Phoenix, condition, mural facts, default Park sky profile, and scene content-description node bounds `[0,171][1440,2386]`. Source ties that node to the `CatalogUrbanParkScene` Canvas tagged `catalogWindBanner`; the test tag is not exported as a `uiautomator` resource ID. The Canvas is 1440×2215 inside the 1440×2960 device screenshot. Its shared destination is 1440×2880 at local `(0,−332)`. Screenshot metadata records the device, capture time, revision, APK SHA-256, hierarchy path, and scene state. The baseline APK hash is `bfdece7b7c614871fe8f6976af285fb0f641ffafe3bb7faba0698ccb00312e7c`; candidate APK hash is `00460556c6fe9951a371a38f862967d48ff0bf1c7dec09142a5f93036e5640b4`.

Visual review found no registration or order change. Canvas-only `magick compare -metric MAE` returned normalized values `2.97228e-7` (Sunny) and `2.93509e-6` (Moon). These tiny nonzero values support a close match and do not claim exact pixel identity. The full screenshot status-bar clock differs and was excluded from that Canvas measurement. Existing OX-114/OX-115 focused-scrub evidence remains the timeline reference because no interaction seam changed.

## Verification record

| Command / review | Result |
| --- | --- |
| `git archive 90b0fe84f9c2443cff7802d0446ad3c543d04b9c | tar -x -C /tmp/oxygenwx-236-baseline`, then `cp local.properties /tmp/oxygenwx-236-baseline/local.properties` | **PASS** — isolated published source and local SDK configuration. An initial process launch with the not-yet-created archive directory as its working directory failed before any command ran; creating the directory resolved it. |
| In `/tmp/oxygenwx-236-baseline`: `python scripts/dev.py run --serial 8AKY0M32X` | **PASS** — `:app:assembleDebug` built in 2m 46s; streamed install succeeded; `MainActivity` launched. |
| In the working tree: `python scripts/dev.py run --serial 8AKY0M32X` | **PASS** — `:app:assembleDebug` built in 9s; streamed install succeeded; `MainActivity` launched. [Build output](candidate-build-install.txt). |
| `python scripts/dev.py screenshot --serial 8AKY0M32X --output <capture PNG> --state <exact Phoenix state> --metadata <capture JSON>` followed by `adb -s 8AKY0M32X shell uiautomator dump /sdcard/window.xml` and saved XML | **PASS** — four 1440×2960 PNGs, JSON metadata, and hierarchies. Exact selected instants and Canvas bounds verified from each matching XML. |
| For each of the 12 listed resources: `file`, `sha256sum`, `identify`, and `magick -alpha extract -bordercolor black -border 1 -trim` | **PASS** — [raw inventory](resource-inventory.txt) and [registration table](source-registration-table.md). The alpha rectangle offsets in raw output include the added one-pixel border; the table subtracts it. |
| Source review of `ScenePlaneStack` constructor, `centerCropTransform`, `ScenePlanePoint.toViewport`, painted-surface corner projection, mask destination draws, and `CatalogUrbanParkScene` construction before Canvas | **PASS** — matching 887×1774 inputs construct; a hypothetical 886×1774 Middleground triggers `require` before any drawing. This is source-path review, not an executed mismatch test. |
| Crop four originals to each hierarchy's 1440×2215 Canvas rectangle, then `magick compare -metric MAE <baseline Canvas> <candidate Canvas> null:` | **PASS** — Sunny `0.0194789 (2.97228e-7)`; Moon `0.192351 (2.93509e-6)`. |
| `dot -Tsvg/-Tpng behavior-board.dot`, `rsvg-convert -o ui-artwork-board.png ui-artwork-board.svg` | **PASS** — editable and rendered boards inspected. |
| `python scripts/dev.py workflow` and `git diff --check` | **PASS** at the recorded stage check; final hygiene check follows documentation completion. |
| Automated tests | **NOT RUN** — the approved plan does not authorize additions or runs. |

## Limits and next gate

The installed comparison covers the two owner-approved Phoenix states on one debug device and the measured Canvas viewport. A mismatch example was reviewed in source rather than executed as an automated test. The source coordinate and full-plane-mask contract is ready for OX-WORLD.2; no second world or optional physical plane was implemented. Gate 2 owner approval is still required for this complete behavior, registration, and UI documentation package. No publication approval or commit is claimed.
