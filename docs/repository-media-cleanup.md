# Repository media cleanup evidence

Date: 2026-12-03

## Scope and result

The prior `main` tree contained 849 visual files with no direct app dependency,
totaling 965.16 MiB by working-file size. These files were removed from the
rewritten `main` history. The Git pack for the rewritten history is 30.65 MiB,
compared with 690.17 MiB before the rewrite.

The cleanup covered media in `.codex/concepts`, `.codex/test-artifacts`,
`.codex/history`, `design_draft`, `references`, `screenshots`, `docs/mockups`,
`docs/scene-pack-examples`, and `prior-drafts`. Text sources, reports, manifests,
and app resources were retained. The `app/src` resource files and the
instrumented-test asset remain tracked.

`.gitignore` now keeps these large visual resources local. All 849 paths from
the previous `main` tree were checked in this checkout: every file remains on
disk, every path is ignored, and none is in the current Git index. The
uncommitted `design_draft` files present during cleanup also remain on disk and
are ignored.

## Verification

- `PYTHONDONTWRITEBYTECODE=1 python scripts/dev.py workflow` — passed in the
  working checkout, where the local-only approved board files remain present.
- A fresh clone of the rewritten branch fails `python scripts/dev.py workflow`
  because `.codex/concepts/OX-123-urban-park-location-contrast-behavior-board.svg`
  is not present. Approved board media is now local-only, so the workflow board
  gate cannot be validated from a clean clone until that gate is adapted or the
  board artifact policy changes.
- `git diff --check` — passed.
- The old-tree audit found 0 missing local copies, 0 target media paths not
  ignored, and 0 target media paths still in the current index.
- No app build or tests were run; app code and app resources were not changed by
  this cleanup.

## Remote history limitation

The rewritten branch was pushed to GitHub as `b7145e3805f45caad9d39c2076bd0e1d3a795827`.
The old branch tip was `78f98d408fa15b6e6411c33627fbb1ededcdc9f8`.

GitHub still advertises its merged pull request ref
`refs/pull/1/head` at `57ceb1bcf6f857cd680bd11905551d87ed426578`. That ref contains
546 target media paths totaling 542.71 MiB by file size. GitHub-managed pull
request refs cannot be rewritten through the normal branch push used here, so
this cleanup does not establish that the remote has reclaimed all of the old
object storage. The `main` branch history is clean; complete remote reclamation
requires GitHub to release the remaining pull request ref and garbage-collect
unreachable objects. Remote storage usage was not available for direct
verification.

## Follow-up evidence cleanup — 2026-12-21

Removed local, untracked evidence-gathering files left by cycles 222 and 223:
213 superseded OX-LS.6 captures, five OX-LS.7 exploratory files, and the
supplied `Oxygen_Roadmaps_With_Migration_and_Integration_Guide.zip`. The final
OX-LS.6 evidence package remains tracked in the repository. No tracked app
source, final evidence, or application resource files were removed. This
follow-up records repository housekeeping only; no build or tests were run.
