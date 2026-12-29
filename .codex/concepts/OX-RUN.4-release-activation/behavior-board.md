# OX-RUN.4 — Release activation behavior

**Prepared for Gate 2 review.** The diagram is derived from the current `ApprovedWorldReleaseGateway`, `ReleaseWorldSelection`, `MainActivity`, `CatalogTimeLabScreen`, and `WorldPackHostOwnership` implementations. It describes only the single approved PACK.5 fixture.

![Release activation behavior](behavior-board.svg)

The connected Pixel 3 XL run observed an unavailable saved ID falling back to Urban Park, exact archive import, compatible row selection, rejection of a one-byte-altered archive, same-process Activity recreation, new-process cold restore, and restoration of the original absent theme preference and fixture directory. The [cycle evidence](../../test-artifacts/247-ox-run4-release-pack-activation/README.md) records the signed APK identity, commands, log events, screenshots, and limits.

Release trust is an app-owned exact allowlist. Importing an archive updates availability; selection remains explicit. A rejected import or failed candidate load does not commit a new world. The process gateway serializes storage operations and protects a selected current generation through publication or rejection. The draw subtree detaches before its previous decoded owner closes. The Release observation ledger is diagnostic evidence; it does not drive selection.

This board does not claim arbitrary pack support, remote acquisition, different artwork, or full release readiness. RUN.5 remains the broader release integration slice.
