# OX-RUN.3 installed candidate ownership trace

The installed proof uses the candidate owner from RUN.2 and the host's
draw-node lifecycle. The trace below summarizes actual `OX19WorldProbe`
events in the named log. Owner ID is abbreviated in this table to the
registered pack ID plus the recorded content digest.

| Order | Recorded event | Visible / retiring state | Loader state | Meaning |
| ---: | --- | --- | --- | --- |
| 1 | `request:1` | none / none | 0 slots, 0 decoded bytes | Host accepts the initial candidate request. |
| 2 | `prepared:1:registered-park-fixture-v3:sha256:afafd444…` | none / none | 1 slot, 25,176,608 decoded bytes | Four decoded candidate resources are owned and registration is prepared. |
| 3 | `published:1:registered-park-fixture-v3:sha256:afafd444…` | candidate A / none | 1 slot, 25,176,608 decoded bytes | Candidate A becomes the visible registered composition. |
| 4 | `request:2` | candidate A / none | 1 slot, 25,176,608 decoded bytes | A second candidate request begins while A remains visible. |
| 5 | `rejected:2:current:CLOSED_OWNER` | candidate A / none | 1 slot, 25,176,608 decoded bytes | Candidate B is rejected before publication; A remains open and visible. |
| 6 | `request-invalidated:3:select-internal-reference` | candidate A / none | 1 slot, 25,176,608 decoded bytes | A later world choice invalidates pending work and requests the internal reference. |
| 7 | `detach-requested:...:select-internal-reference` | none / candidate A | 1 slot, 25,176,608 decoded bytes | Host removes A from visible state but keeps its owner open while the draw node detaches. |
| 8 | `detached:...` | none / none | 1 slot, 25,176,608 decoded bytes | The keyed Canvas subtree acknowledges detachment. |
| 9 | `closed:detached:...` | none / none | 0 slots, 0 decoded bytes | The host closes A after detachment and releases its loader accounting. |

The recorded sequence proves the rejection and the later detach-before-close
path. It does not claim process-death recovery, GPU residency, or a
process-wide memory measurement.

## Trace files

- Rejection and visible-state events: `sun-rejection-post-proof-entry-logcat.log`
- Detach and close events: `sun-rejection-post-proof-entry-lifecycle-logcat.log`
- Paired direct screenshots and JSON/XML sidecars:
  - `captures/sun-rejection-post-proof-entry-before.png`
  - `captures/sun-rejection-post-proof-entry-after.png`
  - matching `.json` and `.xml` files under `captures/`
- Implementation: `app/src/main/java/com/oxygen/weather/timeline/ui/WorldPackHostOwnership.kt`
