# Cycle plan — 197-urban-park-wind-banner-refresh

State: CLOSED
Plan maturity: FINAL
Cycle ID: `197-urban-park-wind-banner-refresh`
Roadmap items: OX-127
Objective: Refine the Urban Park wind banner typography and selected-time reading

## Cycle roster and board approvals

Edit the structured roster below. Record each slice's dependency order, concrete exit,
approved behavior board, and UI artwork applicability/approval before finalizing.
The activation command rejects incomplete or unapproved records.

<!-- cycle-manifest:start -->
```json
{
  "schema_version": 1,
  "cycle_id": "197-urban-park-wind-banner-refresh",
  "plan_maturity": "FINAL",
  "active_slice": null,
  "slices": [
    {
      "id": "OX-127",
      "depends_on": [
        "OX-124"
      ],
      "status": "DONE",
      "exit": "The focused banner test verifies direction and formatted speed share one line, unsupported fields remain unavailable, and the accessibility description contains wind direction and speed without feels-like temperature. The installed Pixel banner shows the UnifrakturCook heading with the icon-free, left-aligned direction/speed line; a focused hourly scrub changes the reading with the selected point. The original fixture code and values remain unchanged.",
      "boards": {
        "behavior": {
          "path": ".codex/concepts/OX-127-urban-park-wind-banner-refresh/behavior.dot",
          "approved": true,
          "approved_by": "Product owner",
          "approved_on": "2026-12-04",
          "artifacts": [
            {
              "path": ".codex/concepts/OX-127-urban-park-wind-banner-refresh/behavior.dot",
              "sha256": "f5ef1cdf08bec2f7577733408d44959ef49b14aeef18d7f169aa14af838aa279"
            },
            {
              "path": ".codex/concepts/OX-127-urban-park-wind-banner-refresh/behavior.svg",
              "sha256": "e89ebb091326d9c4689e09f77cc0b0fdba421f24d74cc7c05180cc191a40ae4a"
            },
            {
              "path": ".codex/concepts/OX-127-urban-park-wind-banner-refresh/behavior.png",
              "sha256": "f94ac06b15357aa474efd666140b237d62812ff70850c0c1d0eafac1eb06793b"
            },
            {
              "path": ".codex/concepts/OX-127-urban-park-wind-banner-refresh/behavior-contract.md",
              "sha256": "cdb3d9dec27661bbb18e36fca8faeae215c7b6a2b56aae7713be171c660b1213"
            }
          ]
        },
        "ui_artwork": {
          "required": true,
          "path": ".codex/concepts/OX-127-urban-park-wind-banner-refresh/ui-artwork.svg",
          "approved": true,
          "approved_by": "Product owner",
          "approved_on": "2026-12-04",
          "artifacts": [
            {
              "path": ".codex/concepts/OX-127-urban-park-wind-banner-refresh/ui-artwork.svg",
              "sha256": "17f70f95f8c4b6cf68899b3dd52a7708ebfde816e69f3e9114ff41fde0406fe1"
            },
            {
              "path": ".codex/concepts/OX-127-urban-park-wind-banner-refresh/ui-artwork.png",
              "sha256": "bdf87681e1a7fc597021a5df1b015733900dc041480a99550a7f2e955a8def9c"
            },
            {
              "path": ".codex/concepts/OX-127-urban-park-wind-banner-refresh/ui-artwork.md",
              "sha256": "2da23c9535c2d7ca40bae7d0ec8b1749fe00459b3bb3490e33267bff2e9f9d56"
            },
            {
              "path": ".codex/concepts/OX-127-urban-park-wind-banner-refresh/banner-before-detail.png",
              "sha256": "000f7ebe1033096e62b46ed83cf92667af45c3ab88a7d93b47ac39a53fb6ebec"
            },
            {
              "path": ".codex/concepts/OX-127-urban-park-wind-banner-refresh/banner-after-detail.png",
              "sha256": "c1ec30c1dfbe0e3a46757fde127be25d64ef1336e44a65d1889af8bbdf59df8c"
            }
          ]
        }
      },
      "outcome": "The approved icon-free UnifrakturCook heading and left-aligned selected direction/speed line are installed on the Urban Park flag. Focused tests pass; Pixel 3 XL daily/hourly captures show the intended banner, and hourly scrubbing changed the reading from S 6 mph at 7:00 AM to N 7 mph at 5:42 AM. Feels-like is absent from banner content and accessibility description; canonical fixtures are unchanged. Owner-approved boards and evidence are recorded.",
      "evidence": [
        ".codex/test-artifacts/197-urban-park-wind-banner-refresh/README.md",
        "docs/reports/ox127-urban-park-wind-banner-refresh.md",
        ".codex/test-artifacts/197-urban-park-wind-banner-refresh/before.png",
        ".codex/test-artifacts/197-urban-park-wind-banner-refresh/after.png",
        ".codex/test-artifacts/197-urban-park-wind-banner-refresh/hourly-before-scrub-final.png",
        ".codex/test-artifacts/197-urban-park-wind-banner-refresh/hourly-after-scrub-final.png"
      ]
    }
  ],
  "closeout": {
    "closed_on": "2026-12-04",
    "summary": "Completed OX-127 under the product-owner-authorized reverse sequence. The approved icon-free UnifrakturCook banner shows selected wind direction and formatted speed on one left-aligned line, excludes feels-like from display and accessibility description, and retains fixture data. Focused tests pass and Pixel 3 XL captures document the installed daily and hourly states and selected-time update. Approved boards, report, evidence index, and retrospective plan are archived; no broad system/accessibility matrix is claimed.",
    "verification": [
      "./gradlew :app:testDebugUnitTest --tests com.oxygen.weather.timeline.ui.UrbanParkWindBannerReadingTest — BUILD SUCCESSFUL",
      "python scripts/dev.py run --serial 8AKY0M32X — build succeeded, APK installed, MainActivity started on Pixel 3 XL",
      "Pixel 3 XL daily capture — icon-free Wind heading and E 1 mph line",
      "Pixel 3 XL hourly capture — S 6 mph at 7:00 AM changed to N 7 mph at 5:42 AM after focused scrub",
      "git diff -- app/src/main/java/com/oxygen/weather/timeline/data — empty; fixture source unchanged",
      "python scripts/dev.py workflow — passed at CLOSEOUT",
      "git diff --check — passed"
    ],
    "evidence_directory": ".codex/test-artifacts/197-urban-park-wind-banner-refresh/"
  }
}
```
<!-- cycle-manifest:end -->

## Workflow checkpoint

Update this record at every stage boundary. Keep its next-stage read set exact.

<!-- cycle-checkpoint:start -->
```json
{
  "cycle_id": "197-urban-park-wind-banner-refresh",
  "slice_ids": [
    "OX-127"
  ],
  "stage": "CLOSEOUT",
  "prior_cycle_state": "ACTIVE",
  "accepted_boards": [
    ".codex/concepts/OX-127-urban-park-wind-banner-refresh/behavior.dot",
    ".codex/concepts/OX-127-urban-park-wind-banner-refresh/behavior.svg",
    ".codex/concepts/OX-127-urban-park-wind-banner-refresh/behavior.png",
    ".codex/concepts/OX-127-urban-park-wind-banner-refresh/behavior-contract.md",
    ".codex/concepts/OX-127-urban-park-wind-banner-refresh/ui-artwork.svg",
    ".codex/concepts/OX-127-urban-park-wind-banner-refresh/ui-artwork.png",
    ".codex/concepts/OX-127-urban-park-wind-banner-refresh/ui-artwork.md",
    ".codex/concepts/OX-127-urban-park-wind-banner-refresh/banner-before-detail.png",
    ".codex/concepts/OX-127-urban-park-wind-banner-refresh/banner-after-detail.png"
  ],
  "completed_gates": [
    "OX-127 behavior and UI artwork board packages approved by the product owner on 2026-12-04.",
    "Behavior and UI artwork board approvals and fingerprints recorded for OX-127.",
    "Final plan matches the approved board scope and OX-127 exit.",
    "all_slice_boards_approved",
    "final_plan_reviewed",
    "OX-127 exit met by focused test, installed Pixel banner states, selected-time hourly scrub, and unchanged fixture sources."
  ],
  "decisions": [
    "Owner approved the icon-free implementation on 2026-12-04; the earlier black-icon variant was rejected and is retained only as an iteration capture.",
    "OX-127 behavior board approval refreshed on 2026-12-04.",
    "OX-127 ui_artwork board approval refreshed on 2026-12-04.",
    "Implementation, test, build/install, and focused Pixel evidence were completed before boards at the product owner’s direction."
  ],
  "open_questions": [],
  "completed_outputs": [
    "Owner approved the complete behavior and UI artwork packages; exact file fingerprints are recorded on the plan manifest and OX-127 roadmap entry.",
    "Accepted the owner-approved behavior and UI artwork packages and their complete fingerprints for OX-127.",
    "Finalized the bounded OX-127 plan and documented the implementation, focused verification, Pixel evidence, font license, and limits.",
    "Completed the final bounded plan from approved board packages and recorded exact verification/evidence and limitations.",
    "Activated OX-127 for execution.",
    "Closed slice OX-127 as DONE.",
    "Recorded OX-127 as DONE with the approved implementation outcome and installed/test evidence.",
    "Cycle closeout summary and verification archived."
  ],
  "evidence": [
    ".codex/concepts/OX-127-urban-park-wind-banner-refresh/behavior.dot;.codex/concepts/OX-127-urban-park-wind-banner-refresh/ui-artwork.svg;.codex/test-artifacts/197-urban-park-wind-banner-refresh/README.md",
    ".codex/plans/197-urban-park-wind-banner-refresh.md;docs/reports/ox127-urban-park-wind-banner-refresh.md;.codex/test-artifacts/197-urban-park-wind-banner-refresh/README.md",
    ".codex/test-artifacts/197-urban-park-wind-banner-refresh/README.md",
    "docs/reports/ox127-urban-park-wind-banner-refresh.md",
    ".codex/test-artifacts/197-urban-park-wind-banner-refresh/before.png",
    ".codex/test-artifacts/197-urban-park-wind-banner-refresh/after.png",
    ".codex/test-artifacts/197-urban-park-wind-banner-refresh/hourly-before-scrub-final.png",
    ".codex/test-artifacts/197-urban-park-wind-banner-refresh/hourly-after-scrub-final.png",
    ".codex/history/197-urban-park-wind-banner-refresh.md;.codex/test-artifacts/197-urban-park-wind-banner-refresh/README.md;docs/reports/ox127-urban-park-wind-banner-refresh.md",
    ".codex/history/197-urban-park-wind-banner-refresh.md"
  ],
  "next_stage_read_set": [
    "AGENTS.md;.codex/current.md;.codex/plans/197-urban-park-wind-banner-refresh.md;docs/ROADMAP.md;docs/reports/ox127-urban-park-wind-banner-refresh.md;.codex/test-artifacts/197-urban-park-wind-banner-refresh/README.md;git diff --check"
  ],
  "next_action": "Run final workflow and diff checks, archive cycle 197 with exact verification results, then inspect the commit content and push the completed work."
}
```
<!-- cycle-checkpoint:end -->

## Objective, scope, invariants, verification, and evidence

## Objective and scope

Refine the Urban Park wind banner typography and selected-time reading. This follow-up preserves completed OX-124 history while changing only the Urban Park banner presentation and its accessibility description.

The banner heading is `Wind` in bundled UnifrakturCook Bold. Beneath it, one left-aligned line joins the selected direction abbreviation, a space, and the already formatted speed with its active unit. The approved design contains no wind icon. Feels-like temperature is absent from banner visuals and its content description. Missing direction and speed stay independently unavailable. Canonical fixture source and values remain unchanged.

## Invariants and boundaries

- The selected instant remains authoritative; hourly scrubbing updates selected-time direction and speed.
- Presentation consumes the typed selected-time projection. Unit conversion remains in the presentation layer.
- Canonical fixture values are unchanged; this slice changes only the Urban Park rendering and projected banner description.
- Precipitation and humidity presentation and separately completed other-world wind layouts are preserved.
- No broad accessibility, RTL, system/environment, or other-world installed acceptance is in scope.

## Approved boards and acceptance

The owner approved the exact behavior and UI artwork packages on 2026-12-04 after implementation review. Their approved file paths, approval dates, constraints, and SHA-256 fingerprints are stored in the OX-127 manifest above and `docs/ROADMAP.md`. The behavior board governs selected-time flow, formatting, unavailable fields, accessibility wording, fixture preservation, and exclusions. The UI artwork board governs the icon-free UnifrakturCook heading and the one-line left-aligned direction/speed treatment on the existing flag. Both boards are post-implementation records under the owner-authorized reverse workflow.

The OX-127 exit is met when the focused banner test covers formatting, unavailable values, and the content description; installed Pixel captures show the approved heading and line; an hourly scrub changes the reading; and fixture source/value files remain untouched. The captured states show `S 6 mph` at 7:00 AM and `N 7 mph` at 5:42 AM after a focused scrub.

## Verification and evidence

- Focused test: `./gradlew :app:testDebugUnitTest --tests com.oxygen.weather.timeline.ui.UrbanParkWindBannerReadingTest` — passed.
- Installed verification: `python scripts/dev.py run --serial 8AKY0M32X` — build, install, and launch succeeded on Pixel 3 XL (`8AKY0M32X`, 1440 × 2960).
- Hourly interaction: entered hourly scale and swiped the timeline; direction and speed changed with the selected point.
- Evidence index: `.codex/test-artifacts/197-urban-park-wind-banner-refresh/README.md`.
- Report: `docs/reports/ox127-urban-park-wind-banner-refresh.md`.
- Board package: `.codex/concepts/OX-127-urban-park-wind-banner-refresh/`.

The implementation, focused test, build/install, and Pixel interaction evidence preceded board creation and plan finalization by explicit owner direction. `git diff --check` passed after implementation changes. No app-wide system or accessibility matrix was run, and no installed acceptance for other worlds is claimed.

## Plan and closeout sequence

This cycle records the already approved implementation through the authorized reverse sequence. After final review of this plan and evidence, mark the slice complete using its observed acceptance results, advance to closeout, archive the report and plan, and return the current pointer to IDLE. Do not reinterpret this retrospective plan as pre-implementation authorization.
