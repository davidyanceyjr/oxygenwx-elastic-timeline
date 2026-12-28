# Scene pack runtime candidates

**Scope:** OX-RUN.2, cycle `245-ox-run2-bounded-world-candidate`

**State:** This document records the verified OX-RUN.2 runtime contract and limits. Gate approvals and publication state are recorded in the cycle plan.

## Contract

`WorldPackCandidateLoader.load(entry, resolve)` admits one complete installed
v3 multi-plane world candidate. It resolves the selected generation once on
`Dispatchers.IO`; it does not read an archive path, choose a world, update
preferences, construct a draw list, or dispatch rendering. The loader is an
acquisition seam for RUN.3.

The catalog entry must be app-owned, compatible, enabled, and match the
resolved registration's pack ID, display name, and opaque version. The
resolved manifest must use manifest v3, renderer policy 2, engine 1, and the
closed `registered-multi-plane` contract. Required capabilities are
`world.planes.image-png` and `world.receiver.mask-png`. The only recognized
optional capability is `world.sky.fixed-tint`; its declared capability and
sky profile must either both be present or both be absent.

The accepted definition has a valid bounded canvas, four unique PNG resource
references, exactly one Background, Middleground, and Foreground plane, and
one receiver registered to Foreground. The receiver bounds are nonempty,
half-open, and within the canvas. Reference paths, role bindings, registration,
canvas, receiver bounds, sky profile, and content identity are copied into
read-only candidate state. The identity retains the exact resolver value.

Before decoding, the loader checks the exact resource path set and each
encoded size through the resolver's immutable size-only metadata. It refines
the reservation before accessing `resourcesByPath`, whose one access makes the
defensive byte-array copy. It checks that the copied path set and byte lengths
still match the metadata, then checks each PNG signature and IHDR CRC and
requires its declared grid to match the canvas.

Planes and the receiver are decoded sequentially on the worker as software
`ARGB_8888` bitmaps, with scaling and mutability disabled and premultiplication
requested. The accepted decoded dimensions and config must match the
declaration. A bitmap must be immutable, stay within its per-resource
allocation cap, and report premultiplied alpha when it has alpha. Opaque planes
are allowed; the receiver must be alpha-capable. The loader does not add an
encoded PNG color-type restriction or transform pixels to create a mask.
Actual `allocationByteCount` values are recorded in the returned ledger.

`WorldPackLoadResult.Success` transfers all four resources to one
`WorldPackCandidate` owner. `plane(role)` and `receiverMask` are guarded
borrowed accessors: they work while the owner is open and throw after close.
Closing recycles all owned bitmaps and releases its admission slot exactly
once, including repeated or concurrent close calls. Borrowed references held
by a caller become invalid when the candidate closes. The loader returns no
partial candidate. Failure recycles acquired resources and releases the
reservation; cancellation propagates after cleanup. If cancellation wins the
worker-to-caller handoff, the undelivered complete candidate is also closed.

## Admission accounting

These are explicit acquisition accounting limits, not measurements of process
RSS, total heap use, allocator overhead, or GPU residency. Checked nonnegative
`Long` arithmetic is used for products and sums. The synchronous reservation
is made before worker dispatch, so only one decode can be in flight and no
third live candidate slot can be admitted.

| Term | OX-RUN.2 limit |
| --- | ---: |
| PNG resource count | 4 |
| Encoded bytes per PNG | 2,097,152 B |
| Encoded bytes for one candidate | 8,388,608 B |
| Canvas axis / total pixels | 2,048 / 2,097,152 |
| Decoded bytes per resource | `width × height × 4`, at most 8,388,608 B; actual allocation must fit |
| Decoded bytes per candidate | 33,554,432 B |
| Live candidate slots | 2 |
| Decode jobs in flight | 1 |
| Encoded input accounting | 2 copies of the new generation's encoded resources |
| Sequential decode scratch reserve | one largest decoded resource, at most 8,388,608 B |
| Metadata and buffer reserve | 1,048,576 B per acquisition |
| Total admission ceiling | 100,663,296 B (96 MiB) |
| New candidate cache / GPU upload | 0 / 0 |

For a candidate load, the refined ledger is:

```text
old retained decoded allocations
+ new candidate decoded allocations (or estimate before decode)
+ 2 × exact encoded resource bytes
+ largest decoded resource as sequential decode reserve
+ 1,048,576 B metadata/buffer reserve
```

The initial reservation uses the accepted maxima before resolution. Once the
typed generation provides immutable encoded-size metadata, the loader checks
the exact set and refines the reservation before copying the resource arrays.
After the copy, it checks each copied length, validates PNG grid headers, and
refines again with the exact declared dimensions. During decode, it updates
the ledger from actual bitmap allocations. The full maximum accounting case
is 93,323,264 B (89 MiB), below the 96 MiB ceiling.

## Actual device evidence

The fixed PACK.5 fixture has SHA-256
`e2cf08717c82ee1b0522816b0b0adf21bae975a842273e5286c7cd5840576075` and
content identity
`sha256:afafd444b9393f118ee60ee9505fff8ef95ccc022dbb430b53fa521f4a68f50e`.
On the Pixel 3 XL, two complete candidates each decoded all four 887 × 1774
resources to immutable, premultiplied `ARGB_8888` bitmaps. Each candidate held
25,176,608 B of decoded allocations from 3,916,742 B of encoded resources.
The cold refined peak was 40,352,820 B. Holding candidate A while loading B
produced a 65,529,428 B refined peak.

Closing B recycled all four B bitmaps and left A usable. The debug proof then
cancelled a third attempt after its second bitmap; both temporary bitmaps were
recycled, its reservation was released, and A remained valid. Closing A twice
left zero tracked owner slots, retained decoded bytes, and decode work. The
actual JSON report and command logs are in
`.codex/test-artifacts/245-ox-run2-bounded-world-candidate/`.

## Boundaries and limitations

- The established v2 candidate and its 8 MiB policy are unchanged.
- RUN.2 does not activate a world, update release UI or preferences, or add a
  scene renderer. It does not claim installed visible product behavior.
- The fixture proves this bounded installed generation on one Pixel 3 XL. It
  does not establish a broad device matrix or process-wide memory peak.
- The decode scratch reserve is the approved policy assumption. Android
  decoder internals, allocator overhead, delayed reclamation, an already
  visible app world, and future GPU residency are outside this ledger.
- The debug proof hook and activity are debug-only. Cancellation is
  cooperative after the second acquired bitmap; it is not process-death or
  native-decoder interruption evidence.
- Gate approvals and publication state are tracked in the cycle plan; this
  runtime contract describes the implementation and its limits.

## Source and verification references

- `app/src/main/java/com/oxygen/weather/timeline/ui/WorldPackCandidate.kt`
- `app/src/main/java/com/oxygen/weather/timeline/ui/WorldPackRuntimePolicy.kt`
- `app/src/main/java/com/oxygen/weather/timeline/data/scenepack/ScenePackInstaller.kt`
- `app/src/debug/java/com/oxygen/weather/timeline/data/debug/DebugWorldCandidateProofActivity.kt`
- `app/src/test/java/com/oxygen/weather/timeline/ui/WorldPackCandidateTest.kt`
- `.codex/concepts/OX-RUN.2-bounded-candidate-load/behavior-board.{dot,svg,png}`
- `.codex/test-artifacts/245-ox-run2-bounded-world-candidate/README.md`
- `.codex/test-artifacts/245-ox-run2-bounded-world-candidate/load-verification.md`
