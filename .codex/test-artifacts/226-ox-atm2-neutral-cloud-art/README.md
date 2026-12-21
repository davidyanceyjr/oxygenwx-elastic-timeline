# OX-ATM.2 static asset evidence

Cycle: `226-ox-atm2-neutral-cloud-art`
Slice: OX-ATM.2
Status: implementation evidence; Gate 2 boards prepared for owner review.
Evidence type: static source-derived asset proof. This is not installed behavior evidence.

## Outcome

Four neutral transparent PNG masters were prepared from the four source variation values in `drawStorybookCloud`. They cover the 13 current Park instances in the original three cloud tracks with source-order counts 2, 4, 5, and 2 for variations 0, 1, 2, and 3. No renderer or production drawing code changed. No separate illumination response masks were created: alpha is coverage only, and OX-ATM.3 owns any future runtime response contract.

## Files and visual review

- Masters: `app/src/main/res/drawable-nodpi/urban_park_cloud_v0.png` through `urban_park_cloud_v3.png`.
- Reproducible geometry/material/export source: `prepare_cloud_masters.py`; generated editable vectors: `cloud-master-v0.svg` through `cloud-master-v3.svg`.
- Pixel/channel and budget inspection: `inspect_cloud_masters.py`.
- Actual asset and Park placement review: `asset-compositing-placement-review.svg` and `.png`. It places actual master PNGs over light and dark fields, then shows each current role track separately over the actual `urban_park_background.png` plate at zero selected-time offset. It applies the current ±one-viewport track repeats and top-40% clip. This source-derived image is static; it does not claim an installed screenshot.
- Gate 2 behavior mapping: `behavior-board.md`, `.svg`, `.png`.
- Gate 2 UI/artwork review: `ui-artwork-board.md`.

## Geometry and registration

The geometry is traced from `app/src/main/java/com/oxygen/weather/timeline/ui/AtmosphericScene.kt`, `drawStorybookCloud` and `drawUrbanParkCloudLayer` (source variation values 0–3 and 13 normalized calls). The four center/right crown parameter combinations are preserved. A master is a reusable cloud shape, not a layer composition.

Each master is 1024 × 320 pixels. Its nominal source rectangle is `[32,32]–[992,288]` (960 × 256 pixels). To map it to an existing normalized instance `(x,y,w,h)` on a canvas of `(W,H)`, draw the full bitmap at:

- `left = W * (x - w * 32/960)`
- `top = H * (y - h * 32/256)`
- `width = W * w * 1024/960`
- `height = H * h * 320/256`

This keeps the source nominal rectangle aligned to its current placement and size, including the original path's small vertical extent beyond that nominal box. The nominal upper-left is the registration anchor; the nominal bottom edge is the source baseline. Actual nontransparent bounds in all four masters are pixel-exclusive `(32,51)–(992,290)`. The 32-pixel horizontal and 30-pixel bottom canvas margins remain transparent; the top margin is 51 pixels.

The current track renderer repeats each role at x offsets `-W`, `0`, and `+W`; the existing layer clip is the top 40% of the canvas. The masters contain no baked repeat, atlas seam, or role-specific placement. The static review uses the same normalized map and track repeat and clips at 40%.

## Channel and provenance

PNG color type is RGBA; decoded-memory accounting assumes RGBA_8888 at four bytes per pixel. Alpha 0 means transparent, alpha 255 means full shape coverage, and intermediate alpha values are antialiased edge coverage. Fully transparent pixels have RGB `(0,0,0)`; inspection found no transparent-RGB leakage. RGB within the silhouette is a fixed pale neutral `#d9e1e8` with a deterministic, very low-contrast, non-directional stipple texture. Texture dots are clipped to the source silhouette and are generated in the preparation script; there are no external texture sources, fixed highlights, directional shading, day/night duplicates, or shadows. No mask claims a physical optical quantity.

## Measured resource use

All masters are `drawable-nodpi`, one scale only. Actual encoded sizes are 13,079; 13,411; 13,507; and 12,937 bytes (52,934 bytes total), below the 350 KiB per-master and 1.4 MiB total caps. Each decodes to 1,310,720 bytes at RGBA_8888 (1.25 MiB); total decoded memory is 5,242,880 bytes (5 MiB), within the approved caps.

## Reproduction and inspection commands

Run from the repository root:

```sh
python3 -B .codex/test-artifacts/226-ox-atm2-neutral-cloud-art/prepare_cloud_masters.py
python3 -B .codex/test-artifacts/226-ox-atm2-neutral-cloud-art/inspect_cloud_masters.py
python3 -B .codex/test-artifacts/226-ox-atm2-neutral-cloud-art/render_review.py
```

`prepare_cloud_masters.py` writes the four editable SVG masters and rasterizes the PNGs with `rsvg-convert`. `inspect_cloud_masters.py` checks dimensions, RGBA channels, transparent-RGB leakage, active pixel bounds, encoded sizes, and decoded memory. `render_review.py` generates the actual-asset contrast and Park placement review. The approved plan authorizes changed-file and whitespace review only beyond this asset inspection; automated tests, builds, installs, and device captures were not run.

## Actual verification record

- PASS — `python3 -B .codex/test-artifacts/226-ox-atm2-neutral-cloud-art/prepare_cloud_masters.py` — generated all four PNGs from the editable source vectors.
- PASS — `python3 -B .codex/test-artifacts/226-ox-atm2-neutral-cloud-art/inspect_cloud_masters.py` — each file is 1024 × 320 RGBA; active bounds agree; no transparent-RGB leakage; per-file and aggregate budgets pass.
- PASS — `python3 -B .codex/test-artifacts/226-ox-atm2-neutral-cloud-art/render_review.py` — rendered actual assets over contrasting backgrounds and the actual Park background plate.
- PASS — `rsvg-convert --format=png --output=.codex/test-artifacts/226-ox-atm2-neutral-cloud-art/behavior-board.png .codex/test-artifacts/226-ox-atm2-neutral-cloud-art/behavior-board.svg` — editable behavior map rendered.
- PASS — repeated preparation reproduced the same four master SHA-256 values (`sha256sum --check` against the pre-regeneration capture).
- PASS — `git diff --check` — no whitespace errors in the tracked diff.
- PASS — a source-file whitespace scan across the cycle plan, roadmap update, and 14 text evidence files found no trailing spaces or tabs.
- PASS — `python3 -B scripts/dev.py workflow` — three-gate workflow validates at the active EXECUTE stage.
- NOT RUN — automated tests, build, install, or device capture; excluded by the approved asset-only plan.

## Changed-file inventory

- Workflow and roadmap: `.codex/current.md`, `.codex/plans/226-ox-atm2-neutral-cloud-art.md`, and `docs/ROADMAP.md`.
- Product resources: the four `app/src/main/res/drawable-nodpi/urban_park_cloud_v*.png` masters.
- Local cycle evidence: the README, behavior and UI/artwork boards, four editable SVG masters, preparation/inspection/review scripts, and static review SVG/PNG under `.codex/test-artifacts/226-ox-atm2-neutral-cloud-art/`.
- No production renderer source changed. The pre-existing `.codex/plans/drafts/` user file was left untouched.

## Limits

The board and composite show source-derived static raster placement over the actual Park background plate, not an app render. They do not establish runtime image loading, filtering, selected-time phase appearance, illumination, device behavior, or performance. Existing renderer and installed visual behavior remain unchanged by this asset-only slice.
