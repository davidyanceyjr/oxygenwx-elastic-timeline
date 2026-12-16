---
name: oxygen-build-slice-boards
description: Document actual implementation behavior and applicable UI results in editable, rendered boards.
---

# Build implementation documentation boards

**Purpose:** Produce objective-specific behavior documentation and, when requested and applicable, UI artwork documentation from an implemented result.

**Required inputs:** Actual implemented source or diff; documentation purpose/scope; relevant types, logic, contracts, assets, and available verification evidence; requested output location and formats.

**Optional inputs:** Original connected-device before/after captures, traces, measurements, review instructions, and an existing board supplied for revision. Existing boards and screenshots are optional; absence does not block a logic-only board or regeneration from implementation evidence.

**Operation:** Derive diagrams from actual types, logic, and traces. Where original matched installed captures are supplied and relevant, use them as primary visual evidence, arrange comparable states side by side, and identify labels, annotations, source paths, and differences. Keep originals separate from crops and illustrations. Never fabricate screenshots, behavior, or measurements. If comparison is requested but evidence is missing or mismatched, report that limitation; do not block unrelated logic documentation. A UI board is produced only when requested/applicable.

**Outputs:** Editable sources and rendered behavior/UI board files as requested, plus source references and truthful limitations, missing evidence, debug/replay conditions, or mismatches.

**Side effects:** May create or render only the authorized documentation files using repository tools. Do not change application code, capture/install/run the app, require a board as input, record approval, or change workflow state.

**Completion:** Requested board artifacts and their evidence basis are returned, or a specific missing input/tool failure is reported.
