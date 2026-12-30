# Park fixture v4: wall-sconce anchor

This source keeps the four v3 PNG resource bytes unchanged and adds one optional
fixture anchor declaration. The wall and visible sconce remain part of the
Foreground plane. The application maps `wall-sconce-west` to its existing
`WALL_SCONCE` emitter and uses `(211, 870)` as the source-canvas bulb anchor.

The declaration adds no image resource and supplies no emitter shape, masks,
light strength, tint, eligibility, weather input, or drawing code.

Build the exact Release import archive with:

```sh
python3 scripts/build_scene_pack.py \
  --source docs/scene-pack-examples/multi-plane-fixture-v4 \
  --output /path/outside/the/source/registered-park-sconce-anchor-v4.zip
```

Expected contract identity:

- Manifest and renderer policy: `(4, 3)`
- Capability: `world.fixture.emitter-anchor`
- Pack ID: `registered-park-sconce-anchor-v4`
- Content identity: `sha256:b307a66597a3551ce13f1ded37b153f7ed11dfd195f9fb4ce34ca4bd76e48e2e`
- Archive SHA-256: `23236887a84cdafae1962949858af67c9085ff24db05cc4b534f555624cd106e`
- Anchor: `wall-sconce-west` at `(211, 870)`
- Resource count: 4, with the same SHA-256 values as the v3 fixture
