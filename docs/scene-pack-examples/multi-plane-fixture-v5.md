# Park fixture v5: bounded wind debris

This v5 source preserves all four v4 plane and receiver PNG bytes. It adds the
optional `world.wind-debris.sprites-png` capability and three standalone
transparent sprites: one leaf, a leaf cluster, and a dust wisp. The pack lists
only each sprite's stable ID and asset reference. Trusted app code draws each
sprite once in its fixed depth band: the leaf behind Middleground, the leaf
cluster between Middleground and Foreground, and the dust wisp in front of
Foreground. Movement comes from the supported selected-time wind pair. The
app draws at most three debris instances at one selected time.

The sprite artwork sources are in
[`wind-debris-artwork/`](wind-debris-artwork/README.md). Clouds, their artwork,
and their motion remain unchanged.

Build the exact Release import archive with:

```sh
python3 scripts/build_scene_pack.py \
  --source docs/scene-pack-examples/multi-plane-fixture-v5 \
  --output /path/outside/the/source/registered-park-wind-debris-v5.zip
```

Expected contract identity:

- Manifest and renderer policy: `(5, 4)`
- Capability: `world.wind-debris.sprites-png`
- Pack ID: `registered-park-wind-debris-v5`
- Content identity: `sha256:31010d924d3457a83de488fd9a8c3072e2c94a0bb6d1da6db9d316e725b93203`
- Archive SHA-256: `f3c4ab8b4634995d9019e0e39cc7d59bc0e11bd197a7f11d784199c83c956a2b`
- Resource count: 7 (the existing four plus three RGBA8 sprites)
- Sprite encoded bytes: 48,670 total; estimated decoded bytes: 170,880 total
- All seven resources: 3,965,412 encoded bytes and 25,347,488 estimated RGBA8888 decoded bytes

The registered release archive and installed-device evidence are recorded in
`.codex/test-artifacts/250-ox-obj2-bounded-wind-debris/README.md`.
