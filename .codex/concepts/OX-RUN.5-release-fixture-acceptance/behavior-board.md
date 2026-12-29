# OX-RUN.5 — Registered Park fixture in non-debuggable Release

**Gate 2 owner approval recorded 2026-12-29; Gate 3 approval pending.** **Device:** Pixel 3 XL `8AKY0M32X`, Android 12. **Fixture:** `registered-park-fixture-v3`, manifest v3 / policy 2 / engine 1.

## Behavior summary

1. The system picker passes the exact approved archive to the Release import
   route. The import validates the complete generation before publishing it.
2. Selecting the installed row resolves and decodes one complete candidate.
   The trusted adapter registers three ordered image planes and one Foreground
   receiver. An optional fixed sky palette is used only when both declaration
   and profile are present.
3. Weather, location, selected-time lighting, Sun response, readouts, timeline
   and gesture ownership stay in the application. The pack supplies image
   resources, role bindings, receiver mask/bounds and the optional two-value
   sky profile. It supplies no executable callback.
4. Theme actions preserve the exact selected `Instant`, catalog/place and
   current timeline mode. Release logs showed zero forecast source loads and
   zero catalog-save attempts through explicit theme selections.
5. Daily double-tap entered Hourly on the touched Thu Dec 31 date at the
   bracketed CST wall-clock time; scrub stayed on that date. Bundled Urban Park
   and the fixture switches preserved `2026-12-31T20:44:23.577155189Z`.
   Hourly double-tap returned to Daily at that exact instant. NOW selected an
   instant inside its direct device clock bracket.

## Release lifecycle

```mermaid
flowchart LR
  A[Approved v3 ZIP<br/>system picker] --> B[Release import gateway<br/>exact archive and identity policy]
  B --> C[Complete installed generation<br/>no partial candidate]
  C --> D[Candidate loader<br/>4 PNG resources; bounded decode]
  D --> E[Trusted composition adapter<br/>3 ordered planes + Foreground receiver]
  E --> F[App-owned scene renderer<br/>time, weather, lighting, facts]
  F --> G[Visible fixture scene<br/>Release, DEBUGGABLE absent]
  H[Optional sky profile<br/>exact tint + horizon tint] --> E
```

The admitted public contract is closed: exactly four unique PNG refs and the
registered Background/Middleground/Foreground planes plus one Foreground
receiver. The fixture's optional fixed palette has exactly two ARGB values.
The app binds the trusted operation set; there is no pack callback surface.

## Interaction and preservation trace

| Step | Installed action | Observed state |
| --- | --- | --- |
| Import and select | Picker import; explicit fixture row selection | Exact fixture identity published and drawn in Release; Chicago and LIVE `forecast-28d` retained. |
| Hourly entry | Daily timeline double-tap on Thu Dec 31 | `12:40:12 PM CST`, Sunny, 44°. UI hierarchy discloses the selected time and the 1:00 PM CST source fact. Device UTC bracket was `18:40:12.131393370Z`–`18:40:12.561321485Z`; P.2.35's one-second lower-bound allowance was applied. |
| Scrub | Move selector on the same hourly date | Selected `2:44:23 PM CST`; selector changes while date/hour axis stays fixed. Exact later Release snapshot: `2026-12-31T20:44:23.577155189Z`. |
| World switch | Fixture → bundled Urban Park → fixture | Same exact instant, location, catalog and Hourly mode before/after each; theme action counters 0 source loads / 0 catalog-save attempts. |
| Hourly exit | Double-tap the hourly timeline | Daily scale returns; exact selected instant remains `2026-12-31T20:44:23.577155189Z`. |
| NOW | Tap existing NOW block in Daily | Selected `2026-12-29T18:47:19.331798Z`, inside `18:47:18.888640778Z`–`18:47:20.151781373Z`. |

## One-shot startup restore observer

The installed log's later `startup-restore:*` labels are interpreted by the
actual source call path. `LaunchedEffect` can re-run after installed ID or
eligible entries change, but `ReleaseStartupRestoreGate.chooseOnce` returns
`null` on every call after the first. The `null` branch emits an observation
and does not submit a restore selection. Logs after explicit selection have
`requestId=null`; the visible selected fixture or bundled choice remains in
place. Raw labels remain in the log files.

| Log sequence | Raw label | Source-qualified result |
| ---: | --- | --- |
| 13 | `startup-restore:unavailable-id-fallback` | One-shot gate already consumed; no request and no visible-world replacement. |
| 20 | `startup-restore:no-saved-world` | Later no-op effect evaluation; no restore request. |
| 31 | `startup-restore:unavailable-id-fallback` | Later no-op effect evaluation; no restore request. |

The owner chose this interpretation on 2026-12-29. It supersedes the earlier
direction to make a logger correction and add a focused test.

## Source, limits and evidence

- `CatalogTimeLabScreen.kt:602–621` — effect keys, one-shot restore call,
  observer-only null branch, and explicit restore request path.
- `ReleaseWorldSelection.kt:32–43` — one evaluation per host.
- `WorldPackCompositionAdapter.kt:97–125` — three plane roles and the
  Foreground receiver registration.
- `EnvironmentalLightingState.kt:53–87` and
  `UrbanParkDirectionalSolarResponse.kt:28–69` — selected-time daylight
  eligibility and bounded Park directional response.
- PACK.5 limits: 4 PNGs; 2 MiB per PNG; 8 MiB total encoded resources; canvas
  at most 2,048 per axis and 2,097,152 pixels.
- RUN.2 accounting: 2 live slots, 1 decode job, 96 MiB ceiling; device
  candidate-accounting peaks 40,352,820 B cold and 65,529,428 B with one
  retained candidate. RUN.5's logged decoded-byte snapshots are not peaks or
  process-memory measurements.
- Fresh images/logs: `.codex/test-artifacts/248-ox-run5-release-fixture-acceptance/`.
  Earlier contracts and the exact reused evidence boundaries are indexed in
  that cycle's `README.md` and `capability-ledger.md`.

## Board files

- Editable/rendered flow: [SVG](behavior-board.svg) · [PNG](behavior-board.png)
- Gate 2 owner approval is recorded. Gate 3 publication approval is pending.
