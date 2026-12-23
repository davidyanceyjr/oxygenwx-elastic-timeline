# OX-ATM.6 UI-artwork board

**Cycle 232 · Gate 2 documentation candidate**  
**Capture basis:** actual Pixel 3 XL debug build, same Chicago replay, same supported visibility, two selected instants.

![Installed DEBUG FOG and no-event comparison](ui-artwork-board.png)

## Installed comparison

| State | Selected instant | Source facts | Observed scene |
|---|---|---|---|
| FOG | 2026-10-28 09:00 CDT (`2026-10-28T14:00:00Z`) | `FOG`, code 45, `visibilityKm=0.3` | Bounded skyline veil appears; selected time and forecast card remain readable. |
| No-event control | 2026-10-28 16:00 CDT (`2026-10-28T21:00:00Z`) | No weather event, `visibilityKm=0.3` | No veil; low visibility by itself leaves the scene neutral. |

Both originals are in `captures/` and visibly identify the content as DEMO DATA / REPLAY captured from SIMULATED. They are installed DEBUG evidence, not LIVE-source evidence. No crop or illustration replaces either original. The comparison verifies one supported visibility value, not every curve endpoint. No performance benchmark or resource profiler was run.

## Evidence files

- [FOG capture](captures/debug-catalog-fog-2026-10-28-0900.png)
- [No-event capture](captures/debug-catalog-neutral-2026-10-28-1600.png)
- [Evidence README](README.md)
