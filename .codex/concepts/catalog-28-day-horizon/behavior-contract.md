# 28-day Catalog Horizon — Behavior Contract

**Review state:** Implementation and focused tests are complete. Board approval is pending.

## Objective

Reduce the canonical weather catalog from 44 local dates to 28: 14 historical dates and 14 forecast dates. `D` is the location-local date containing `asOf` and is the first forecast date.

## Required behavior

- Canonical dates are D−14 through D+13, inclusive: D−14…D−1 historical and D…D+13 forecast.
- Date windows use the selected location's IANA time zone. DST dates keep their actual 23, 24, or 25 hourly instants.
- The Open-Meteo request asks for 14 past days and 15 forecast days. The additional D+14 date is a provider tail; only its midnight boundary fact may support the final D+13 accumulation interval. It is not a canonical date or daily summary.
- The deterministic SIMULATED source publishes exactly 28 dates, preserving the corresponding terminal 28 rows of its existing ordered sample sequence and all unchanged values for those rows.
- Older wider recordings decode to the current 28-date range. Current encodings remain subject to the 28-date contract.
- The LIVE dataset identity changes to `forecast-28d`, avoiding use of stored `forecast-44d` data as current data.
- Coverage, product provenance, canonical units, missing-versus-zero meaning, and selected-time authority remain intact.

## Exclusions

- No change to forecast value semantics, timeline gestures, selected-time rules, or weather artwork.
- No screen capture or device acceptance is required for this data-window slice.
- No broad system, accessibility, or environment matrix is included.

## Acceptance evidence

The focused catalog, replay, storage, authored-catalog, Open-Meteo mapper, and request tests pass. See `.codex/test-artifacts/catalog-28-day-horizon/README.md` for the exact command and copied XML reports.
