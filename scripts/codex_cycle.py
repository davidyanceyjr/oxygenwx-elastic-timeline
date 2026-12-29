#!/usr/bin/env python3
"""Bounded cycle tracker with ordered slice rosters and durable checkpoints."""
from __future__ import annotations

import argparse
import datetime as dt
import hashlib
import json
import os
import pathlib
import re
import subprocess
import tempfile
from typing import Any

ROOT = pathlib.Path(__file__).resolve().parents[1]
STAGES = ("SLICE", "BOARDS", "DRAFT", "REVIEW", "EXECUTE", "DOCUMENT", "PUBLISH", "CLOSEOUT")
PLANNING_STAGES = STAGES[:4]
THREE_GATE_PROFILE = "three_gate"
TERMINAL_SLICE_STATES = {"DONE", "BLOCKED", "CANCELLED", "SUPERSEDED", "DEFERRED"}
SLICE_STATES = TERMINAL_SLICE_STATES | {"PLANNED", "ACTIVE"}
RESOLVED_DEPENDENCY_STATES = {"DONE", "CANCELLED", "SUPERSEDED"}
MANIFEST_START = "<!-- cycle-manifest:start -->"
MANIFEST_END = "<!-- cycle-manifest:end -->"
CHECKPOINT_START = "<!-- cycle-checkpoint:start -->"
CHECKPOINT_END = "<!-- cycle-checkpoint:end -->"


class WorkflowError(ValueError):
    """Raised when cycle records disagree or omit required fields."""


def _today() -> str:
    return dt.date.today().isoformat()


def _inside_repo(root: pathlib.Path, relative_path: str) -> pathlib.Path:
    path = (root / relative_path).resolve()
    if root.resolve() not in path.parents:
        raise WorkflowError(f"Path must remain inside the repository: {relative_path}")
    return path


def _read_fields(path: pathlib.Path) -> dict[str, str]:
    fields: dict[str, str] = {}
    for line in path.read_text(encoding="utf-8").splitlines():
        match = re.match(r"^([\w ]+):\s*(.+)$", line)
        if match:
            fields[match.group(1).strip()] = match.group(2).strip()
    return fields


def _write_json_block(text: str, start: str, end: str, value: dict[str, Any]) -> str:
    block = f"{start}\n```json\n{json.dumps(value, indent=2, ensure_ascii=False)}\n```\n{end}"
    pattern = re.compile(re.escape(start) + r".*?" + re.escape(end), re.S)
    if not pattern.search(text):
        raise WorkflowError(f"Missing structured record marker: {start}")
    return pattern.sub(lambda _: block, text, count=1)


def _read_json_block(text: str, start: str, end: str) -> dict[str, Any]:
    pattern = re.compile(re.escape(start) + r"\s*```json\s*(.*?)\s*```\s*" + re.escape(end), re.S)
    match = pattern.search(text)
    if not match:
        raise WorkflowError(f"Missing or malformed structured record: {start}")
    try:
        value = json.loads(match.group(1))
    except json.JSONDecodeError as exc:
        raise WorkflowError(f"Invalid JSON in {start}: {exc}") from exc
    if not isinstance(value, dict):
        raise WorkflowError(f"Structured record must be a JSON object: {start}")
    return value


def _plan_content_digest(text: str) -> str:
    """Fingerprint plan prose and stable scope while excluding later workflow mutations."""
    manifest = _read_json_block(text, MANIFEST_START, MANIFEST_END)
    manifest.pop("active_slice", None)
    manifest.pop("closeout", None)
    approvals = manifest.get("approvals")
    if isinstance(approvals, dict):
        manifest.pop("approvals", None)
        ui_required = approvals.get("boards", {}).get("ui_artwork_required")
        if ui_required is not None:
            manifest["ui_artwork_required"] = ui_required
    for entry in manifest.get("slices", []):
        for mutable in ("status", "outcome", "evidence"):
            entry.pop(mutable, None)
    canonical_manifest = json.dumps(manifest, sort_keys=True, ensure_ascii=False, separators=(",", ":"))
    text = re.sub(re.escape(MANIFEST_START) + r".*?" + re.escape(MANIFEST_END),
                  MANIFEST_START + canonical_manifest + MANIFEST_END, text, flags=re.S)
    text = re.sub(re.escape(CHECKPOINT_START) + r".*?" + re.escape(CHECKPOINT_END), "", text, flags=re.S)
    text = re.sub(r"(?m)^State: (?:PLANNED|ACTIVE|CLOSED)\s*$", "State: <workflow-state>", text)
    return hashlib.sha256(text.encode("utf-8")).hexdigest()


def _validate_three_gate_manifest(root: pathlib.Path, manifest: dict[str, Any], plan_text: str,
                                  stage: str) -> None:
    if manifest.get("schema_version") != 2 or manifest.get("workflow_profile") != THREE_GATE_PROFILE:
        raise WorkflowError("Unsupported three-gate workflow manifest")
    if not isinstance(manifest.get("cycle_id"), str) or not manifest["cycle_id"].strip():
        raise WorkflowError("Three-gate manifest requires cycle_id")
    if manifest.get("plan_maturity") not in {"DRAFT", "FINAL"}:
        raise WorkflowError("Three-gate plan_maturity must be DRAFT or FINAL")
    if stage == "REVIEW" and manifest.get("plan_maturity") != "FINAL":
        raise WorkflowError("REVIEW requires a FINAL plan")
    slices = manifest.get("slices")
    if not isinstance(slices, list) or len(slices) != 1 or not isinstance(slices[0], dict):
        raise WorkflowError("Three-gate cycles contain exactly one bounded slice")
    entry = slices[0]
    slice_id = entry.get("id")
    roadmap = _roadmap_items(root)
    if not isinstance(slice_id, str) or slice_id not in roadmap:
        raise WorkflowError("Three-gate cycle slice must exist in docs/ROADMAP.md")
    if entry.get("status") not in SLICE_STATES:
        raise WorkflowError(f"Invalid three-gate slice status: {entry.get('status')}")
    deps = entry.get("depends_on")
    if not isinstance(deps, list) or set(deps) != set(roadmap[slice_id]["dependencies"]):
        raise WorkflowError(f"Three-gate dependencies for {slice_id} do not match the roadmap")
    for dep in deps:
        if dep not in roadmap or roadmap[dep]["status"] not in RESOLVED_DEPENDENCY_STATES:
            raise WorkflowError(f"Three-gate dependency {dep} for {slice_id} is unresolved")
    if manifest.get("active_slice") not in {None, slice_id}:
        raise WorkflowError("Three-gate active_slice must identify the single roster slice")
    if (entry["status"] == "ACTIVE") != (manifest.get("active_slice") == slice_id):
        raise WorkflowError("Three-gate slice status and active_slice disagree")
    approvals = manifest.get("approvals")
    if not isinstance(approvals, dict):
        raise WorkflowError("Three-gate manifest requires approval records")
    plan_approval = approvals.get("plan")
    boards = approvals.get("boards")
    publication = _load_publication_record(root, manifest["cycle_id"])
    if not isinstance(plan_approval, dict) or not isinstance(boards, dict) or not isinstance(publication, dict):
        raise WorkflowError("Three-gate approval records must include plan, boards, and publication")
    plan_status = plan_approval.get("status", "pending")
    if plan_status not in {"pending", "rejected", "approved"}:
        raise WorkflowError("Plan approval status must be pending, rejected, or approved")
    _validate_rejections(plan_approval, "Gate 1")
    if plan_status == "rejected" and not plan_approval.get("rejections"):
        raise WorkflowError("A rejected Gate 1 plan must retain owner feedback")
    if plan_status == "approved":
        digest = _plan_content_digest(plan_text)
        if plan_approval.get("sha256") != digest or not plan_approval.get("approved_by") or not plan_approval.get("approved_on"):
            raise WorkflowError("Plan approval is missing its owner record or no longer matches the approved plan")
    if stage in {"EXECUTE", "DOCUMENT", "PUBLISH", "CLOSEOUT"} and plan_status != "approved":
        raise WorkflowError("Implementation requires Gate 1 plan approval")
    ui_required = boards.get("ui_artwork_required")
    if not isinstance(ui_required, bool):
        raise WorkflowError("Three-gate boards must state whether UI artwork documentation applies")
    if entry.get("ui_artwork_required") != ui_required:
        raise WorkflowError("Three-gate UI artwork applicability disagrees between plan and approval records")
    for kind in ("behavior", "ui_artwork"):
        board = boards.get(kind)
        required = kind == "behavior" or ui_required
        if not isinstance(board, dict):
            raise WorkflowError(f"Three-gate manifest requires a {kind} board record")
        _validate_rejections(board, f"Gate 2 {kind}")
        if board.get("status") == "rejected" and not board.get("rejections"):
            raise WorkflowError(f"A rejected Gate 2 {kind} board must retain owner feedback")
        if not required:
            continue
        approved = board.get("approved") is True
        if stage in {"PUBLISH", "CLOSEOUT"} and not approved:
            raise WorkflowError(f"Gate 2 requires approved {kind} documentation before publication")
        if approved:
            if not board.get("approved_by") or not board.get("approved_on") or not board.get("artifacts"):
                raise WorkflowError(f"Approved {kind} board record is incomplete")
            paths = set()
            for artifact in board["artifacts"]:
                if not isinstance(artifact, dict) or not isinstance(artifact.get("path"), str):
                    raise WorkflowError(f"Malformed {kind} board artifact record")
                path = _inside_repo(root, artifact["path"])
                if not path.is_file() or hashlib.sha256(path.read_bytes()).hexdigest() != artifact.get("sha256"):
                    raise WorkflowError(f"Approved {kind} documentation changed or is missing: {artifact['path']}")
                paths.add(artifact["path"])
            if board.get("path") not in paths:
                raise WorkflowError(f"Primary {kind} board is not in its fingerprinted package")
    pub_status = publication.get("status", "pending")
    if pub_status == "missing":
        raise WorkflowError(publication.get("recovery_error", "Gate 3 owner approval record is missing; owner decision is required"))
    if pub_status not in {"pending", "rejected", "approved", "publication_pending", "published"}:
        raise WorkflowError("Invalid Gate 3 publication status")
    _validate_rejections(publication, "Gate 3")
    if pub_status == "rejected" and not publication.get("rejections"):
        raise WorkflowError("A rejected Gate 3 publication must retain owner feedback")
    if pub_status in {"approved", "publication_pending", "published"}:
        for key in ("message", "remote", "branch", "scope_sha256", "approved_by", "approved_on"):
            if not isinstance(publication.get(key), str) or not publication[key].strip():
                raise WorkflowError(f"Gate 3 record requires {key}")
        if not re.fullmatch(r"[0-9a-f]{64}", publication["scope_sha256"]):
            raise WorkflowError("Gate 3 scope_sha256 must be a SHA-256 digest")
        _validate_publication_record(root, publication)
    if stage == "CLOSEOUT" and pub_status != "published":
        raise WorkflowError("Closeout requires confirmed publication; failed publication remains pending")


def validate_bootstrap_checkpoint(root: pathlib.Path = ROOT) -> None:
    """Validate the non-roadmap compatibility task's explicit approval record."""
    path = root / ".codex/bootstrap/skills-workflow-compatibility.json"
    if not path.exists():
        return
    try:
        record = json.loads(path.read_text(encoding="utf-8"))
    except (OSError, json.JSONDecodeError) as exc:
        raise WorkflowError(f"Invalid compatibility bootstrap checkpoint: {exc}") from exc
    if record.get("workstream_id") is not None or record.get("roadmap_adopted") is not False:
        raise WorkflowError("Bootstrap compatibility task must not claim a roadmap slice or adoption")
    gate1 = record.get("gate1")
    if not isinstance(gate1, dict) or gate1.get("status") != "approved":
        raise WorkflowError("Bootstrap checkpoint requires explicit Gate 1 plan approval")
    plan_path = _inside_repo(root, gate1.get("plan", ""))
    if not plan_path.is_file() or hashlib.sha256(plan_path.read_bytes()).hexdigest() != gate1.get("sha256"):
        raise WorkflowError("Bootstrap Gate 1 plan is missing or changed after approval")
    if not gate1.get("approved_by") or not gate1.get("approved_on"):
        raise WorkflowError("Bootstrap Gate 1 approval requires owner and date")
    gate2 = record.get("gate2")
    if not isinstance(gate2, dict) or gate2.get("status") not in {"pending", "rejected", "approved"}:
        raise WorkflowError("Bootstrap Gate 2 status must be pending or approved")
    if gate2.get("required_boards") != ["behavior"]:
        raise WorkflowError("Bootstrap compatibility task requires only its behavior board")
    _validate_rejections(gate2, "Bootstrap Gate 2")
    if gate2.get("status") == "rejected" and not gate2.get("rejections"):
        raise WorkflowError("A rejected bootstrap Gate 2 board must retain owner feedback")
    artifacts = gate2.get("artifacts")
    if not isinstance(artifacts, list) or not artifacts:
        raise WorkflowError("Bootstrap Gate 2 requires the generated board package")
    artifact_paths = set()
    for artifact in artifacts:
        item = _inside_repo(root, artifact.get("path", ""))
        if not item.is_file() or hashlib.sha256(item.read_bytes()).hexdigest() != artifact.get("sha256"):
            raise WorkflowError(f"Bootstrap Gate 2 board changed or is missing: {artifact.get('path')}")
        artifact_paths.add(artifact["path"])
    if gate2.get("primary") not in artifact_paths:
        raise WorkflowError("Bootstrap Gate 2 primary board is absent from its fingerprinted package")
    if gate2["status"] == "approved":
        if not gate2.get("approved_by") or not gate2.get("approved_on"):
            raise WorkflowError("Approved bootstrap Gate 2 requires fingerprinted board files and owner/date")
    gate3 = _load_publication_record(root, "bootstrap")
    allowed = {"pending", "rejected", "approved", "publication_pending", "published"}
    if not isinstance(gate3, dict) or gate3.get("status") not in allowed:
        raise WorkflowError("Bootstrap Gate 3 has an invalid status")
    _validate_rejections(gate3, "Bootstrap Gate 3")
    if gate3.get("status") == "rejected" and not gate3.get("rejections"):
        raise WorkflowError("A rejected bootstrap Gate 3 publication must retain owner feedback")
    if gate3["status"] in {"approved", "publication_pending", "published"}:
        if gate2.get("status") != "approved" or not gate2.get("approved_by") or not gate2.get("approved_on"):
            raise WorkflowError("Bootstrap Gate 3 requires an explicitly approved Gate 2 behavior board")
        for key in ("message", "remote", "branch", "approved_by", "approved_on", "scope_sha256"):
            if not gate3.get(key):
                raise WorkflowError(f"Bootstrap Gate 3 requires {key}")
        if gate3.get("schema") == "git-candidate-v1":
            _validate_publication_record(root, gate3)
        elif gate3.get("status") == "published":
            _validate_legacy_published_record(root, gate3)
        else:
            files = gate3.get("files")
            if not isinstance(files, list) or not files:
                raise WorkflowError("Bootstrap Gate 3 requires a fingerprinted publication scope")
            scope = []
            for artifact in files:
                item = _inside_repo(root, artifact.get("path", ""))
                if not item.is_file() or hashlib.sha256(item.read_bytes()).hexdigest() != artifact.get("sha256"):
                    raise WorkflowError(f"Bootstrap Gate 3 approved file changed or is missing: {artifact.get('path')}")
                scope.append(artifact)
            digest = hashlib.sha256(json.dumps(scope, sort_keys=True, separators=(",", ":")).encode("utf-8")).hexdigest()
            if digest != gate3["scope_sha256"]:
                raise WorkflowError("Bootstrap Gate 3 scope no longer matches its approval")
    if gate3["status"] == "published" and (not gate3.get("commit") or not gate3.get("push_result")):
        raise WorkflowError("Published bootstrap requires commit identity and confirmed push result")


def load_plan_records(plan: pathlib.Path) -> tuple[str, dict[str, Any], dict[str, Any]]:
    text = plan.read_text(encoding="utf-8")
    return text, _read_json_block(text, MANIFEST_START, MANIFEST_END), _read_json_block(text, CHECKPOINT_START, CHECKPOINT_END)


def save_plan_records(plan: pathlib.Path, text: str, manifest: dict[str, Any], checkpoint: dict[str, Any]) -> None:
    text = _write_json_block(text, MANIFEST_START, MANIFEST_END, manifest)
    text = _write_json_block(text, CHECKPOINT_START, CHECKPOINT_END, checkpoint)
    plan.write_text(text, encoding="utf-8")


def _set_plan_state(text: str, state: str) -> str:
    updated, count = re.subn(r"(?m)^State: [A-Z]+\s*$", f"State: {state}", text, count=1)
    if count != 1:
        raise WorkflowError("Plan must contain exactly one top-level State field")
    return updated


def _render_current(state: str, cycle_id: str | None = None,
                    slice_ids: list[str] | None = None, active_slice: str | None = None,
                    stage: str | None = None, plan: str | None = None,
                    resume_state: str | None = None, updated_on: str | None = None) -> str:
    lines = ["# Current Development Cycle", "", f"State: {state}"]
    if resume_state:
        lines.append(f"Resume state: {resume_state}")
    if cycle_id:
        lines.append(f"Cycle ID: {cycle_id}")
    if slice_ids:
        lines.append(f"Cycle slices: {', '.join(slice_ids)}")
        if len(slice_ids) == 1:
            lines.append(f"Roadmap item: {slice_ids[0]}")
        else:
            lines.append(f"Roadmap items: {', '.join(slice_ids)}")
    if active_slice:
        lines.append(f"Active slice: {active_slice}")
    elif slice_ids:
        lines.append("Active slice: None")
    if stage:
        lines.append(f"Stage: {stage}")
    if plan:
        lines.append(f"Plan: {plan}")
    lines += [f"Last updated: {updated_on or _today()}", ""]
    return "\n".join(lines)


def _write_current(root: pathlib.Path, state: str, cycle_id: str | None = None,
                   slice_ids: list[str] | None = None, active_slice: str | None = None,
                   stage: str | None = None, plan: str | None = None,
                   resume_state: str | None = None) -> None:
    (root / ".codex/current.md").write_text(
        _render_current(state, cycle_id, slice_ids, active_slice, stage, plan, resume_state),
        encoding="utf-8")


def _normalize_slice_ids(fields: dict[str, str]) -> list[str]:
    raw = fields.get("Cycle slices") or fields.get("Roadmap items") or fields.get("Roadmap item", "")
    if not raw:
        return []
    return [part.strip() for part in raw.split(",") if part.strip()]


def _roadmap_items(root: pathlib.Path) -> dict[str, dict[str, Any]]:
    path = root / "docs/ROADMAP.md"
    if not path.exists():
        raise WorkflowError("Missing docs/ROADMAP.md")
    headings: list[tuple[str, str, int]] = []
    heading_re = re.compile(r"^###\s+(\S+)\s+—\s+(.+?)\s+—\s+(NEXT|ACTIVE|PLANNED|DONE|CANCELLED|SUPERSEDED|BLOCKED|DEFERRED)\s*$")
    lines = path.read_text(encoding="utf-8").splitlines()
    for index, line in enumerate(lines):
        match = heading_re.match(line)
        if match:
            headings.append((match.group(1), match.group(3), index))
    result: dict[str, dict[str, Any]] = {}
    for position, (slice_id, status, start) in enumerate(headings):
        if slice_id in result:
            raise WorkflowError(f"Duplicate roadmap slice ID: {slice_id}")
        end = headings[position + 1][2] if position + 1 < len(headings) else len(lines)
        body = "\n".join(lines[start:end])
        dependency_match = re.search(r"(?m)^\*\*Depends on:\*\*\s*(.+?)\s*$", body)
        dependency_text = dependency_match.group(1).strip() if dependency_match else "None"
        dependencies = [] if dependency_text.rstrip(".").lower() == "none" else [x.strip().rstrip(".") for x in re.split(r",|\band\b", dependency_text) if x.strip()]
        result[slice_id] = {"status": status, "dependencies": dependencies, "line": start + 1}
    return result


def _set_roadmap_status(root: pathlib.Path, slice_id: str, status: str) -> None:
    path = root / "docs/ROADMAP.md"
    path.write_text(_roadmap_status_text(path.read_text(encoding="utf-8"), slice_id, status),
                    encoding="utf-8")


def _roadmap_status_text(text: str, slice_id: str, status: str) -> str:
    lines = text.splitlines()
    pattern = re.compile(rf"^(###\s+{re.escape(slice_id)}\s+—\s+.+?\s+—\s+)(NEXT|ACTIVE|PLANNED|DONE|CANCELLED|SUPERSEDED|BLOCKED|DEFERRED)(\s*)$")
    matches = [i for i, line in enumerate(lines) if pattern.match(line)]
    if len(matches) != 1:
        raise WorkflowError(f"Expected one roadmap heading for {slice_id}, found {len(matches)}")
    lines[matches[0]] = pattern.sub(rf"\g<1>{status}\g<3>", lines[matches[0]])
    return "\n".join(lines) + "\n"


def _latest_cycle_number(root: pathlib.Path) -> int:
    paths = []
    for directory in (root / ".codex/plans", root / ".codex/history", root / ".codex/history/plans"):
        if directory.is_dir():
            paths.extend(directory.glob("*.md"))
    numbers = []
    for path in paths:
        match = re.match(r"^(\d{3})-", path.name)
        if match:
            numbers.append(int(match.group(1)))
    return max(numbers, default=0)


def _record_state(plan_text: str) -> str:
    match = re.search(r"(?m)^State:\s*([A-Z]+)\s*$", plan_text)
    if not match:
        raise WorkflowError("Plan has no State field")
    return match.group(1)


def _validate_checkpoint(checkpoint: dict[str, Any], manifest: dict[str, Any]) -> None:
    required = {
        "cycle_id", "slice_ids", "stage", "prior_cycle_state", "accepted_boards",
        "completed_gates", "decisions", "open_questions", "completed_outputs",
        "evidence", "next_stage_read_set", "next_action",
    }
    missing = sorted(required - checkpoint.keys())
    if missing:
        raise WorkflowError("Checkpoint missing fields: " + ", ".join(missing))
    if checkpoint["cycle_id"] != manifest.get("cycle_id"):
        raise WorkflowError("Checkpoint cycle_id does not match the cycle manifest")
    ids = [entry.get("id") for entry in manifest.get("slices", [])]
    if checkpoint["slice_ids"] != ids:
        raise WorkflowError("Checkpoint slice_ids do not match the ordered cycle roster")
    if checkpoint["stage"] not in STAGES:
        raise WorkflowError(f"Invalid checkpoint stage: {checkpoint['stage']}")
    if checkpoint["prior_cycle_state"] not in {"IDLE", "PLANNED", "ACTIVE"}:
        raise WorkflowError("Checkpoint prior_cycle_state must be IDLE, PLANNED, or ACTIVE")
    for key in ("slice_ids", "accepted_boards", "completed_gates", "decisions", "open_questions", "completed_outputs", "evidence", "next_stage_read_set"):
        value = checkpoint[key]
        if not isinstance(value, list) or any(not isinstance(item, str) or not item.strip() for item in value):
            raise WorkflowError(f"Checkpoint {key} must be a list of non-empty strings")
    if not isinstance(checkpoint["next_action"], str) or not checkpoint["next_action"].strip():
        raise WorkflowError("Checkpoint next_action must be a non-empty string")
    if not checkpoint["next_stage_read_set"]:
        raise WorkflowError("Checkpoint next_stage_read_set must identify the next stage's exact inputs")


def _validate_manifest(root: pathlib.Path, manifest: dict[str, Any], plan_text: str,
                       require_final: bool = False) -> None:
    if manifest.get("schema_version") != 1:
        raise WorkflowError("Unsupported or missing cycle manifest schema_version")
    if not isinstance(manifest.get("cycle_id"), str) or not manifest["cycle_id"].strip():
        raise WorkflowError("Cycle manifest requires cycle_id")
    maturity = manifest.get("plan_maturity")
    if maturity not in {"DRAFT", "FINAL"}:
        raise WorkflowError("plan_maturity must be DRAFT or FINAL")
    if require_final and maturity != "FINAL":
        raise WorkflowError("Activation requires a FINAL plan")
    slices = manifest.get("slices")
    if not isinstance(slices, list) or not slices:
        raise WorkflowError("Cycle manifest requires a non-empty ordered slices list")
    ids: list[str] = []
    roadmap = _roadmap_items(root)
    for entry in slices:
        if not isinstance(entry, dict):
            raise WorkflowError("Every cycle roster entry must be an object")
        slice_id = entry.get("id")
        if not isinstance(slice_id, str) or not slice_id.strip():
            raise WorkflowError("Every cycle roster entry requires a stable id")
        if slice_id in ids:
            raise WorkflowError(f"Duplicate slice ID in cycle roster: {slice_id}")
        ids.append(slice_id)
        if slice_id not in roadmap:
            raise WorkflowError(f"Cycle slice {slice_id} is missing from docs/ROADMAP.md")
        if entry.get("status") not in SLICE_STATES:
            raise WorkflowError(f"Invalid status for cycle slice {slice_id}: {entry.get('status')}")
        exit_text = entry.get("exit")
        if require_final and (not isinstance(exit_text, str) or not exit_text.strip()):
            raise WorkflowError(f"Final plan requires a concrete exit for {slice_id}")
        dependencies = entry.get("depends_on")
        if not isinstance(dependencies, list) or any(not isinstance(dep, str) or not dep.strip() for dep in dependencies):
            raise WorkflowError(f"depends_on must be a list of slice IDs for {slice_id}")
        if len(set(dependencies)) != len(dependencies):
            raise WorkflowError(f"Duplicate dependency in roster entry {slice_id}")
        if set(dependencies) != set(roadmap[slice_id]["dependencies"]):
            raise WorkflowError(f"Cycle dependencies for {slice_id} do not match its roadmap dependencies")
        boards = entry.get("boards")
        if not isinstance(boards, dict):
            raise WorkflowError(f"Slice {slice_id} requires a boards record")
        behavior = boards.get("behavior")
        artwork = boards.get("ui_artwork")
        if not isinstance(behavior, dict):
            raise WorkflowError(f"Slice {slice_id} requires a behavior board record")
        if not isinstance(artwork, dict) or not isinstance(artwork.get("required"), bool):
            raise WorkflowError(f"Slice {slice_id} requires an explicit UI artwork applicability record")
        for label, board, needed in (("behavior", behavior, True), ("ui_artwork", artwork, artwork.get("required", False))):
            if not needed:
                continue
            board_path = board.get("path")
            if not isinstance(board_path, str) or not board_path.strip():
                if require_final:
                    raise WorkflowError(f"Final plan is missing the {label} board path for {slice_id}")
                continue
            if require_final and not _inside_repo(root, board_path).is_file():
                raise WorkflowError(f"Approved {label} board does not exist for {slice_id}: {board_path}")
            if require_final and (board.get("approved") is not True or not board.get("approved_by") or not board.get("approved_on")):
                raise WorkflowError(f"Final plan lacks recorded {label} board approval for {slice_id}")
            if require_final or board.get("approved") is True:
                artifacts = board.get("artifacts")
                if not isinstance(artifacts, list) or (require_final and not artifacts):
                    raise WorkflowError(f"Final plan must fingerprint the complete {label} board package for {slice_id}")
                artifact_paths = set()
                for artifact in artifacts:
                    if not isinstance(artifact, dict) or not isinstance(artifact.get("path"), str) or not isinstance(artifact.get("sha256"), str):
                        raise WorkflowError(f"Malformed {label} board fingerprint for {slice_id}")
                    artifact_path = _inside_repo(root, artifact["path"])
                    if not artifact_path.is_file():
                        raise WorkflowError(f"Approved board package file is missing: {artifact['path']}")
                    current_hash = hashlib.sha256(artifact_path.read_bytes()).hexdigest()
                    if current_hash != artifact["sha256"]:
                        raise WorkflowError(f"Approved board input changed after approval: {artifact['path']}")
                    artifact_paths.add(artifact["path"])
                if (require_final or board.get("approved") is True) and board_path not in artifact_paths:
                    raise WorkflowError(f"Primary {label} board path is not included in its fingerprinted package")
        if not isinstance(entry.get("outcome"), (str, type(None))):
            raise WorkflowError(f"Slice {slice_id} outcome must be text or null")
        if not isinstance(entry.get("evidence"), list) or any(not isinstance(p, str) for p in entry["evidence"]):
            raise WorkflowError(f"Slice {slice_id} evidence must be a list of paths")

    id_positions = {slice_id: index for index, slice_id in enumerate(ids)}
    for index, entry in enumerate(slices):
        for dep in entry["depends_on"]:
            if dep in id_positions:
                if id_positions[dep] >= index:
                    raise WorkflowError(f"Cycle dependency order is invalid: {entry['id']} depends on later/equal slice {dep}")
            else:
                if dep not in roadmap:
                    raise WorkflowError(f"Unknown dependency {dep} for {entry['id']}")
                if roadmap[dep]["status"] not in RESOLVED_DEPENDENCY_STATES:
                    raise WorkflowError(f"External dependency {dep} for {entry['id']} is unresolved")

    active = [entry["id"] for entry in slices if entry["status"] == "ACTIVE"]
    active_slice = manifest.get("active_slice")
    if active_slice:
        if active != [active_slice]:
            raise WorkflowError("active_slice must match the single ACTIVE roster entry")
    elif active:
        raise WorkflowError("Cycle roster has an ACTIVE slice but manifest active_slice is empty")


def _validate_approved_boards(root: pathlib.Path, manifest: dict[str, Any]) -> None:
    for entry in manifest["slices"]:
        for kind in ("behavior", "ui_artwork"):
            board = entry["boards"][kind]
            if kind == "ui_artwork" and not board["required"]:
                continue
            if board.get("approved") is not True or not board.get("approved_by") or not board.get("approved_on"):
                raise WorkflowError(f"Required {kind} board is not approved for {entry['id']}")
            path = board.get("path")
            artifacts = board.get("artifacts")
            if not isinstance(path, str) or not isinstance(artifacts, list) or not artifacts:
                raise WorkflowError(f"Required {kind} board package is incomplete for {entry['id']}")
            paths = set()
            for artifact in artifacts:
                artifact_path = _inside_repo(root, artifact["path"])
                if not artifact_path.is_file() or hashlib.sha256(artifact_path.read_bytes()).hexdigest() != artifact["sha256"]:
                    raise WorkflowError(f"Approved board input changed after approval: {artifact['path']}")
                paths.add(artifact["path"])
            if path not in paths:
                raise WorkflowError(f"Primary {kind} board path is not in the approved package for {entry['id']}")


def _validate_roadmap_state(root: pathlib.Path, state: str, resume_state: str | None,
                            manifest: dict[str, Any] | None, active_slice: str | None) -> None:
    items = _roadmap_items(root)
    next_items = [key for key, value in items.items() if value["status"] == "NEXT"]
    active_items = [key for key, value in items.items() if value["status"] == "ACTIVE"]
    if len(next_items) > 1:
        raise WorkflowError("Roadmap contains more than one NEXT slice")
    if len(active_items) > 1:
        raise WorkflowError("Roadmap contains more than one ACTIVE slice")
    effective_state = resume_state if state == "PAUSED" else state
    expected_active = active_slice if effective_state == "ACTIVE" else None
    if active_items != ([expected_active] if expected_active else []):
        raise WorkflowError("Roadmap ACTIVE status does not match the current cycle pointer")
    if manifest:
        for entry in manifest["slices"]:
            roadmap_status = items[entry["id"]]["status"]
            roster_status = entry["status"]
            if roster_status == "ACTIVE" and roadmap_status != "ACTIVE":
                raise WorkflowError(f"Roadmap status for active roster slice {entry['id']} is {roadmap_status}")
            if roster_status == "DONE" and roadmap_status != "DONE":
                raise WorkflowError(f"Roadmap status for completed slice {entry['id']} is {roadmap_status}")
            if roster_status in {"BLOCKED", "CANCELLED", "SUPERSEDED", "DEFERRED"} and roadmap_status != roster_status:
                raise WorkflowError(f"Roadmap status for {entry['id']} disagrees with the cycle roster")
            if roster_status == "PLANNED" and roadmap_status not in {"PLANNED", "NEXT"}:
                raise WorkflowError(f"Roadmap status for planned slice {entry['id']} is {roadmap_status}")


def validate_workflow(root: pathlib.Path = ROOT) -> None:
    """Validate the live pointer, checkpoint, roster, approvals, and roadmap state."""
    current = root / ".codex/current.md"
    if not current.is_file():
        raise WorkflowError("Missing .codex/current.md")
    validate_bootstrap_checkpoint(root)
    fields = _read_fields(current)
    state = fields.get("State")
    if state not in {"IDLE", "PLANNED", "ACTIVE", "PAUSED"}:
        raise WorkflowError(f"Invalid current cycle State: {state}")
    if state == "IDLE":
        if any(key in fields for key in ("Cycle ID", "Cycle slices", "Roadmap item", "Roadmap items", "Plan", "Active slice", "Stage", "Resume state")):
            raise WorkflowError("IDLE current pointer must not retain cycle, plan, active-slice, stage, or resume fields")
        _validate_roadmap_state(root, state, None, None, None)
        return
    cycle_id = fields.get("Cycle ID")
    plan_name = fields.get("Plan")
    if not cycle_id or not plan_name:
        raise WorkflowError("Non-IDLE current pointer requires Cycle ID and Plan")
    plan = _inside_repo(root, plan_name)
    if not plan.is_file():
        raise WorkflowError(f"Current plan does not exist: {plan_name}")
    plan_text = plan.read_text(encoding="utf-8")
    expected_plan_state = fields.get("Resume state") if state == "PAUSED" else state
    if state == "PAUSED" and expected_plan_state not in {"PLANNED", "ACTIVE"}:
        raise WorkflowError("PAUSED pointer requires Resume state PLANNED or ACTIVE")
    if _record_state(plan_text) != expected_plan_state:
        raise WorkflowError("Current plan State does not match the current cycle pointer")

    # Preserve readability of pre-schema, single-slice records. New pointers always
    # contain Stage and Cycle slices and therefore cannot silently omit checkpoints.
    if MANIFEST_START not in plan_text or CHECKPOINT_START not in plan_text:
        if "Stage" in fields or "Cycle slices" in fields or state == "PAUSED":
            raise WorkflowError("New-format current pointer requires cycle manifest and checkpoint records")
        slice_ids = _normalize_slice_ids(fields)
        if len(slice_ids) != 1 or not fields.get("Roadmap item"):
            raise WorkflowError("Legacy current pointer compatibility is limited to one roadmap item")
        _validate_roadmap_state(root, state, None, None, slice_ids[0] if state == "ACTIVE" else None)
        return

    _, manifest, checkpoint = load_plan_records(plan)
    if manifest.get("cycle_id") != cycle_id:
        raise WorkflowError("Current Cycle ID does not match the referenced plan")
    plan_fields = _read_fields(plan)
    plan_cycle_id = plan_fields.get("Cycle ID", "").strip("`")
    if plan_cycle_id != cycle_id:
        raise WorkflowError("Plan header Cycle ID does not match the current pointer")
    if plan_fields.get("Plan maturity") != manifest.get("plan_maturity"):
        raise WorkflowError("Plan header maturity does not match the cycle manifest")
    slice_ids = [entry.get("id") for entry in manifest.get("slices", [])]
    plan_slice_ids = _normalize_slice_ids(plan_fields)
    if plan_slice_ids != slice_ids:
        raise WorkflowError("Plan header slice list does not match the ordered cycle roster")
    if _normalize_slice_ids(fields) != slice_ids:
        raise WorkflowError("Current cycle slice list does not match the ordered plan roster")
    active_slice = manifest.get("active_slice")
    current_active = fields.get("Active slice")
    expected_active = active_slice or "None"
    if current_active != expected_active:
        raise WorkflowError("Current Active slice does not match the plan manifest")
    if fields.get("Stage") != checkpoint.get("stage"):
        raise WorkflowError("Current Stage does not match the durable plan checkpoint")
    if checkpoint.get("stage") in PLANNING_STAGES and expected_plan_state != "PLANNED":
        raise WorkflowError("Planning-stage checkpoint requires a PLANNED cycle")
    if checkpoint.get("stage") in STAGES[4:] and expected_plan_state != "ACTIVE":
        raise WorkflowError("Execution/closeout checkpoint requires an ACTIVE cycle")
    _validate_checkpoint(checkpoint, manifest)
    require_final = expected_plan_state == "ACTIVE" or checkpoint.get("stage") == "REVIEW"
    if manifest.get("workflow_profile") == THREE_GATE_PROFILE:
        _validate_three_gate_manifest(root, manifest, plan_text, checkpoint.get("stage"))
    else:
        _validate_manifest(root, manifest, plan_text, require_final=require_final)
        if checkpoint.get("stage") == "DRAFT":
            _validate_approved_boards(root, manifest)
    approved_paths = set(_board_approval_paths(manifest))
    if not set(checkpoint["accepted_boards"]).issubset(approved_paths):
        raise WorkflowError("Checkpoint lists a board as accepted without a matching approved roster record")
    _validate_roadmap_state(root, state, expected_plan_state if state == "PAUSED" else None,
                            manifest, active_slice)


def _template_plan(cycle_id: str, slice_ids: list[str], objective: str,
                   dependencies: dict[str, list[str]], profile: str = "legacy") -> tuple[str, dict[str, Any], dict[str, Any]]:
    slices = []
    for slice_id in slice_ids:
        entry = {
            "id": slice_id,
            "depends_on": dependencies.get(slice_id, []),
            "status": "PLANNED",
            "exit": "TODO: copy the observable roadmap exit for this slice",
            "outcome": None,
            "evidence": [],
        }
        if profile == THREE_GATE_PROFILE:
            entry["ui_artwork_required"] = True
        else:
            entry["boards"] = {
                "behavior": {"path": None, "approved": False, "approved_by": None, "approved_on": None, "artifacts": []},
                "ui_artwork": {"required": True, "path": None, "approved": False, "approved_by": None, "approved_on": None, "artifacts": []},
            }
        slices.append(entry)
    if profile == THREE_GATE_PROFILE:
        manifest = {
            "schema_version": 2, "workflow_profile": THREE_GATE_PROFILE,
            "cycle_id": cycle_id, "plan_maturity": "DRAFT", "active_slice": None,
            "slices": slices,
            "approvals": {
                "plan": {"status": "pending", "rejections": []},
                "boards": {
                    "ui_artwork_required": slices[0]["ui_artwork_required"],
                    "behavior": {"path": None, "approved": False, "artifacts": [], "rejections": []},
                    "ui_artwork": {"path": None, "approved": False, "artifacts": [], "rejections": []},
                },
                "publication": {"status": "pending"},
            },
        }
    else:
        manifest = {"schema_version": 1, "cycle_id": cycle_id, "plan_maturity": "DRAFT", "active_slice": None, "slices": slices}
    checkpoint = {
        "cycle_id": cycle_id,
        "slice_ids": slice_ids,
        "stage": "SLICE",
        "prior_cycle_state": "IDLE",
        "accepted_boards": [],
        "completed_gates": [],
        "decisions": [],
        "open_questions": [],
        "completed_outputs": [],
        "evidence": [],
        "next_stage_read_set": ["AGENTS.md", "docs/ROADMAP_SPECIFICATION.md", "docs/ROADMAP.md"],
        "next_action": "Prepare the bounded plan and identify applicable constraints and verification.",
    }
    text = f"""# Cycle plan — {cycle_id}

State: PLANNED
Plan maturity: DRAFT
Cycle ID: `{cycle_id}`
Roadmap items: {', '.join(slice_ids)}
Objective: {objective}

## Cycle roster and approval records

Edit the structured roster below. For the legacy profile, retain the existing
board-first record requirements. The three_gate profile binds Gate 1 to this
plan, records boards after implementation at Gate 2, and binds publication at
Gate 3. It does not require board inputs to draft or approve a plan.

{MANIFEST_START}
```json
{json.dumps(manifest, indent=2, ensure_ascii=False)}
```
{MANIFEST_END}

## Workflow checkpoint

Update this record at every stage boundary. Keep its next-stage read set exact.

{CHECKPOINT_START}
```json
{json.dumps(checkpoint, indent=2, ensure_ascii=False)}
```
{CHECKPOINT_END}

## Objective, scope, invariants, verification, and evidence

TODO: complete the approved, bounded cycle plan before advancing to REVIEW.
"""
    return text, manifest, checkpoint


def _plan_path(root: pathlib.Path, fields: dict[str, str]) -> pathlib.Path:
    name = fields.get("Plan")
    if not name:
        raise WorkflowError("Current cycle pointer has no Plan path")
    path = (root / name).resolve()
    if root.resolve() not in path.parents:
        raise WorkflowError("Plan path must remain inside the repository")
    return path


def _publication_record_path(root: pathlib.Path, cycle_id: str) -> pathlib.Path:
    return root / ".codex/approvals" / f"{cycle_id}-publication.json"


def _publication_preview_path(root: pathlib.Path, cycle_id: str) -> pathlib.Path:
    return root / ".codex/approvals" / f"{cycle_id}-publication-preview.json"


def _load_publication_preview(root: pathlib.Path, cycle_id: str) -> dict[str, Any]:
    path = _publication_preview_path(root, cycle_id)
    if not path.is_file():
        raise WorkflowError(f"Gate 3 requires a prepared closeout preview: {path.relative_to(root)}")
    try:
        value = json.loads(path.read_text(encoding="utf-8"))
    except (OSError, json.JSONDecodeError) as exc:
        raise WorkflowError(f"Invalid publication closeout preview: {exc}") from exc
    if value.get("cycle_id") != cycle_id or not isinstance(value.get("overrides"), dict):
        raise WorkflowError("Publication closeout preview is malformed or belongs to another cycle")
    return value


def _save_publication_preview(root: pathlib.Path, cycle_id: str, value: dict[str, Any]) -> pathlib.Path:
    path = _publication_preview_path(root, cycle_id)
    path.parent.mkdir(parents=True, exist_ok=True)
    path.write_text(json.dumps(value, indent=2, ensure_ascii=False) + "\n", encoding="utf-8")
    return path


def _clear_publication_preview(root: pathlib.Path, cycle_id: str) -> None:
    _publication_preview_path(root, cycle_id).unlink(missing_ok=True)


def _load_publication_record(root: pathlib.Path, cycle_id: str) -> dict[str, Any]:
    path = _publication_record_path(root, cycle_id)
    if not path.is_file():
        recovered = _recover_publication_from_git(root, cycle_id)
        if recovered.get("status") == "missing" and not (root / ".codex/history/plans" / f"{cycle_id}.md").is_file():
            return {"status": "pending"}
        return recovered
    try:
        value = json.loads(path.read_text(encoding="utf-8"))
    except (OSError, json.JSONDecodeError) as exc:
        raise WorkflowError(f"Invalid publication approval record: {exc}") from exc
    if not isinstance(value, dict):
        raise WorkflowError("Publication approval record must be a JSON object")
    return value


def _save_publication_record(root: pathlib.Path, cycle_id: str, value: dict[str, Any]) -> None:
    path = _publication_record_path(root, cycle_id)
    path.parent.mkdir(parents=True, exist_ok=True)
    path.write_text(json.dumps(value, indent=2, ensure_ascii=False) + "\n", encoding="utf-8")


def _git(root: pathlib.Path, *args: str, env: dict[str, str] | None = None,
         check: bool = True) -> subprocess.CompletedProcess[str]:
    try:
        result = subprocess.run(["git", *args], cwd=root, env=env, text=True,
                                encoding="utf-8", errors="surrogateescape",
                                stdout=subprocess.PIPE, stderr=subprocess.PIPE, check=False)
    except OSError as exc:
        raise WorkflowError(f"Git is unavailable: {exc}") from exc
    if check and result.returncode:
        raise WorkflowError(result.stderr.strip() or f"git {' '.join(args)} failed")
    return result


def _git_pathspec(path: str) -> str:
    if not path or pathlib.PurePosixPath(path).is_absolute() or "\\" in path:
        raise WorkflowError(f"Publication paths must be repository-relative POSIX paths: {path!r}")
    if any(part in {"", ".", ".."} for part in path.split("/")):
        raise WorkflowError(f"Publication path is not canonical: {path!r}")
    return ":(literal)" + path


def _git_candidate(root: pathlib.Path, paths: list[str], base: str | None = None,
                   overrides: dict[str, str | None] | None = None) -> dict[str, Any]:
    """Build an exact candidate tree in a temporary index without touching the user's index."""
    if not paths or len(set(paths)) != len(paths):
        raise WorkflowError("Publication candidate requires unique repository-relative paths")
    pathspecs = [_git_pathspec(path) for path in paths]
    base = base or _git(root, "rev-parse", "HEAD").stdout.strip()
    base_tree = _git(root, "rev-parse", f"{base}^{{tree}}").stdout.strip()
    overrides = overrides or {}
    if set(overrides) - set(paths):
        raise WorkflowError("Publication preview overrides must be included in the approved input paths")
    with tempfile.TemporaryDirectory(prefix="codex-publication-index-") as temporary:
        index = pathlib.Path(temporary) / "index"
        env = os.environ.copy()
        env["GIT_INDEX_FILE"] = str(index)
        _git(root, "read-tree", base, env=env)
        # Publication paths are an explicit owner-reviewed allowlist. Some
        # evidence roots (for example .codex/test-artifacts/) are intentionally
        # ignored for ordinary development, but must still be publishable when
        # named in a Gate 3 candidate.
        existing_specs = []
        for relative, pathspec in zip(paths, pathspecs):
            worktree_path = _inside_repo(root, relative)
            in_base = _git(root, "cat-file", "-e", f"{base}:{relative}", check=False).returncode == 0
            if worktree_path.exists() or in_base:
                existing_specs.append(pathspec)
        if existing_specs:
            _git(root, "add", "--all", "--force", "--", *existing_specs, env=env)
        for relative, content in overrides.items():
            if content is None:
                _git(root, "update-index", "--force-remove", "--", relative, env=env, check=False)
                continue
            blob = subprocess.run(["git", "hash-object", "-w", "--stdin"], cwd=root,
                                  input=content.encode("utf-8"), stdout=subprocess.PIPE,
                                  stderr=subprocess.PIPE, check=False)
            if blob.returncode:
                raise WorkflowError(blob.stderr.decode("utf-8", errors="replace").strip()
                                    or f"Could not write preview blob for {relative}")
            object_id = blob.stdout.decode("ascii").strip()
            _git(root, "update-index", "--add", "--cacheinfo", f"100644,{object_id},{relative}", env=env)
        candidate_tree = _git(root, "write-tree", env=env).stdout.strip()
        diff = _git(root, "diff", "--cached", "--binary", "--full-index", "--find-renames",
                    base, env=env).stdout
        raw_names = _git(root, "diff", "--cached", "--name-status", "-z", "--find-renames",
                         base, env=env).stdout
    if not diff:
        raise WorkflowError("Publication candidate has no changes from its base commit")
    fields = raw_names.split("\0")
    changes: list[dict[str, str]] = []
    index = 0
    while index < len(fields) and fields[index]:
        status = fields[index]
        index += 1
        if status.startswith("R") or status.startswith("C"):
            if index + 1 >= len(fields):
                raise WorkflowError("Git returned a malformed rename/copy record")
            old_path, new_path = fields[index:index + 2]
            index += 2
            changes.append({"status": status, "old_path": old_path, "path": new_path})
        else:
            if index >= len(fields):
                raise WorkflowError("Git returned a malformed change record")
            changes.append({"status": status, "path": fields[index]})
            index += 1
    return {
        "base": base,
        "base_tree": base_tree,
        "tree": candidate_tree,
        "changes": changes,
        "diff_sha256": hashlib.sha256(diff.encode("utf-8", errors="surrogateescape")).hexdigest(),
    }


def _scope_digest(message: str, remote: str, branch: str, candidate: dict[str, Any]) -> str:
    bound = {"message": message, "remote": remote, "branch": branch, **candidate}
    return hashlib.sha256(json.dumps(bound, sort_keys=True, ensure_ascii=False,
                                     separators=(",", ":")).encode("utf-8")).hexdigest()


def _validate_approval_message(message: str, cycle_id: str, remote: str, branch: str,
                               approved_by: str, approved_on: str) -> None:
    trailers = {}
    for line in message.splitlines():
        match = re.match(r"^(Gate3-Cycle|Gate3-Approved-By|Gate3-Approved-On|Gate3-Remote|Gate3-Branch):\s*(.*?)\s*$", line)
        if match:
            trailers[match.group(1)] = match.group(2)
    expected = {
        "Gate3-Cycle": cycle_id,
        "Gate3-Approved-By": approved_by.strip(),
        "Gate3-Approved-On": approved_on.strip(),
        "Gate3-Remote": remote.strip(),
        "Gate3-Branch": branch.strip(),
    }
    if any(trailers.get(key) != value for key, value in expected.items()):
        raise WorkflowError("Exact commit message must contain matching Gate3-Cycle, Gate3-Approved-By, Gate3-Approved-On, Gate3-Remote, and Gate3-Branch trailers")


def _validate_candidate_record(root: pathlib.Path, approval: dict[str, Any]) -> None:
    candidate = {key: approval.get(key) for key in ("base", "base_tree", "tree", "changes", "diff_sha256")}
    try:
        _validate_preview_source_snapshot(root, approval.get("source_snapshot", {}))
    except WorkflowError:
        if not _preview_state_matches_source_or_candidate(root, approval.get("source_snapshot", {}),
                                                          approval.get("overrides", {})):
            raise
    for key, value in _git_candidate(root, approval.get("input_paths", []), approval.get("base", ""),
                                     approval.get("overrides", {})).items():
        if value != candidate.get(key):
            raise WorkflowError("Gate 3 Git change set no longer matches its approval")
    if _scope_digest(approval["message"], approval["remote"], approval["branch"], candidate) != approval.get("scope_sha256"):
        raise WorkflowError("Gate 3 publication scope fingerprint is inconsistent")


def _prepare_publication_index(root: pathlib.Path, approval: dict[str, Any]) -> tuple[pathlib.Path, pathlib.Path]:
    """Prepare an isolated Git index and exact message file for the approved commit."""
    if approval.get("overrides"):
        _validate_candidate_record(root, approval)
    git_dir = pathlib.Path(_git(root, "rev-parse", "--git-path", "codex-publication-index").stdout.strip())
    if not git_dir.is_absolute():
        git_dir = (root / git_dir).resolve()
    git_dir.parent.mkdir(parents=True, exist_ok=True)
    message_file = git_dir.with_name("codex-publication-message")
    index_env = os.environ.copy()
    index_env["GIT_INDEX_FILE"] = str(git_dir)
    _git(root, "read-tree", approval["base"], env=index_env)
    pathspecs = []
    for relative in approval["input_paths"]:
        worktree_path = _inside_repo(root, relative)
        in_base = _git(root, "cat-file", "-e", f"{approval['base']}:{relative}", check=False).returncode == 0
        if worktree_path.exists() or in_base:
            pathspecs.append(_git_pathspec(relative))
    if pathspecs:
        _git(root, "add", "--all", "--force", "--", *pathspecs, env=index_env)
    for relative, content in approval.get("overrides", {}).items():
        if content is None:
            _git(root, "update-index", "--force-remove", "--", relative, env=index_env, check=False)
            continue
        blob = subprocess.run(["git", "hash-object", "-w", "--stdin"], cwd=root,
                              input=content.encode("utf-8"), stdout=subprocess.PIPE,
                              stderr=subprocess.PIPE, check=False)
        if blob.returncode:
            raise WorkflowError(blob.stderr.decode("utf-8", errors="replace").strip()
                                or f"Could not write approved preview blob for {relative}")
        object_id = blob.stdout.decode("ascii").strip()
        _git(root, "update-index", "--add", "--cacheinfo", f"100644,{object_id},{relative}", env=index_env)
    tree = _git(root, "write-tree", env=index_env).stdout.strip()
    if tree != approval["tree"]:
        raise WorkflowError("Prepared Git index no longer matches the approved publication tree")
    message_file.write_text(approval["message"] + "\n", encoding="utf-8")
    return git_dir, message_file


def _refresh_approved_index_paths(root: pathlib.Path, approval: dict[str, Any]) -> None:
    """Sync only published paths in the user's index; leave every other staged path alone."""
    _git(root, "reset", "--quiet", "HEAD", "--",
         *[_git_pathspec(path) for path in approval["input_paths"]])


def _validate_preview_source_snapshot(root: pathlib.Path, snapshot: dict[str, Any]) -> None:
    if not snapshot:
        return
    for relative, expected in snapshot.items():
        path = _inside_repo(root, relative)
        actual = hashlib.sha256(path.read_bytes()).hexdigest() if path.is_file() else None
        if actual != expected:
            raise WorkflowError(f"Gate 3 closeout preview source changed after preparation: {relative}")


def _preview_overrides_match_worktree(root: pathlib.Path, overrides: dict[str, str | None]) -> bool:
    if not overrides:
        return False
    for relative, expected in overrides.items():
        path = _inside_repo(root, relative)
        if expected is None:
            if path.exists():
                return False
        elif not path.is_file() or path.read_text(encoding="utf-8") != expected:
            return False
    return True


def _preview_state_matches_source_or_candidate(root: pathlib.Path, snapshot: dict[str, str | None],
                                               overrides: dict[str, str | None]) -> bool:
    """Accept only the untouched preview sources or their exact approved final contents."""
    if not snapshot or set(snapshot) != set(overrides):
        return False
    for relative, source_hash in snapshot.items():
        path = _inside_repo(root, relative)
        if path.is_file():
            actual_hash = hashlib.sha256(path.read_bytes()).hexdigest()
        elif path.exists():
            actual_hash = "<non-file>"
        else:
            actual_hash = None
        final = overrides[relative]
        final_hash = hashlib.sha256(final.encode("utf-8")).hexdigest() if final is not None else None
        if actual_hash not in {source_hash, final_hash}:
            return False
    return True


def _promote_published_candidate(root: pathlib.Path, approval: dict[str, Any], commit: str) -> None:
    """Apply the approved final closeout only after the remote branch contains its commit."""
    overrides = approval.get("overrides", {})
    if _preview_overrides_match_worktree(root, overrides):
        _clear_publication_preview(root, approval["cycle_id"])
        return
    snapshot = approval.get("source_snapshot", {})
    if not _preview_state_matches_source_or_candidate(root, snapshot, overrides):
        raise WorkflowError("Gate 3 closeout preview paths changed outside the approved source or final state")
    head = _git(root, "rev-parse", "HEAD").stdout.strip()
    published_commit = _git(root, "rev-parse", f"{commit}^{{commit}}").stdout.strip()
    if head != published_commit:
        raise WorkflowError("The verified published commit must be HEAD before its closeout can be materialized")
    materialized = [path for path, content in overrides.items() if content is not None]
    if materialized:
        _git(root, "checkout", "--force", published_commit, "--", *[_git_pathspec(path) for path in materialized])
    for relative, content in overrides.items():
        if content is None:
            path = _inside_repo(root, relative)
            if path.exists():
                path.unlink()
    if not _preview_overrides_match_worktree(root, overrides):
        raise WorkflowError("Published closeout did not fully materialize; retry after inspecting the worktree")
    _clear_publication_preview(root, approval["cycle_id"])


def _commit_details(root: pathlib.Path, commit: str) -> tuple[str, str, str]:
    commit = _git(root, "rev-parse", f"{commit}^{{commit}}").stdout.strip()
    parent = _git(root, "rev-parse", f"{commit}^").stdout.strip()
    tree = _git(root, "rev-parse", f"{commit}^{{tree}}").stdout.strip()
    message = _git(root, "show", "-s", "--format=%B", commit).stdout.rstrip("\n")
    return parent, tree, message


def _recover_publication_from_git(root: pathlib.Path, cycle_id: str) -> dict[str, Any]:
    """Recover explicit Gate 3 provenance from the exact published commit message."""
    missing = {"status": "missing", "recovery_error":
               f"No portable Gate 3 record or commit provenance exists for {cycle_id}; owner decision is required."}
    history = _git(root, "log", "--all", "--format=%H%x00%B%x1e", check=False)
    if history.returncode:
        return missing
    matches = []
    for record in history.stdout.split("\x1e"):
        if "\x00" not in record:
            continue
        commit, message = record.split("\x00", 1)
        trailers = {}
        for line in message.splitlines():
            match = re.match(r"^(Gate3-Cycle|Gate3-Approved-By|Gate3-Approved-On|Gate3-Remote|Gate3-Branch):\s*(.*?)\s*$", line)
            if match:
                trailers[match.group(1)] = match.group(2)
        if trailers.get("Gate3-Cycle") == cycle_id:
            matches.append((commit.strip(), message.rstrip("\n"), trailers))
    if len(matches) != 1:
        if len(matches) > 1:
            return {**missing, "recovery_error": f"Multiple commits claim Gate 3 approval for {cycle_id}; owner decision is required."}
        return missing
    commit, message, trailers = matches[0]
    if not all(trailers.get(key) for key in ("Gate3-Approved-By", "Gate3-Approved-On", "Gate3-Remote", "Gate3-Branch")):
        return missing
    remote, branch = trailers["Gate3-Remote"], trailers["Gate3-Branch"]
    try:
        parent, tree, actual_message = _commit_details(root, commit)
        if actual_message != message:
            return missing
        diff = _git(root, "diff", "--binary", "--full-index", "--find-renames", parent, commit).stdout
        names = _git(root, "diff", "--name-status", "-z", "--find-renames", parent, commit).stdout.split("\0")
        changes: list[dict[str, str]] = []
        input_paths: list[str] = []
        index = 0
        while index < len(names) and names[index]:
            status = names[index]
            index += 1
            if status.startswith("R") or status.startswith("C"):
                old_path, new_path = names[index:index + 2]
                index += 2
                changes.append({"status": status, "old_path": old_path, "path": new_path})
                input_paths.extend((old_path, new_path))
            else:
                path = names[index]
                index += 1
                changes.append({"status": status, "path": path})
                input_paths.append(path)
        candidate = {
            "base": parent,
            "base_tree": _git(root, "rev-parse", f"{parent}^{{tree}}").stdout.strip(),
            "tree": tree,
            "changes": changes,
            "diff_sha256": hashlib.sha256(diff.encode("utf-8", errors="surrogateescape")).hexdigest(),
        }
        approval = {
            "status": "publication_pending", "schema": "git-candidate-v1", "cycle_id": cycle_id,
            "message": message, "remote": remote, "branch": branch,
            "input_paths": list(dict.fromkeys(input_paths)), **candidate,
            "approved_by": trailers["Gate3-Approved-By"],
            "approved_on": trailers["Gate3-Approved-On"],
            "scope_sha256": _scope_digest(message, remote, branch, candidate),
            "commit": commit,
        }
        _validate_approval_message(message, cycle_id, remote, branch,
                                   approval["approved_by"], approval["approved_on"])
        _validate_published_commit(root, approval, commit, verify_remote=False)
        try:
            _validate_published_commit(root, approval, commit, verify_remote=True)
            approval["status"] = "published"
        except WorkflowError as exc:
            approval["status"] = "publication_pending"
            approval["last_error"] = str(exc)
        return approval
    except (WorkflowError, IndexError, ValueError) as exc:
        return {**missing, "recovery_error": f"Git provenance for {cycle_id} could not be verified: {exc}"}


def _validate_published_commit(root: pathlib.Path, approval: dict[str, Any], commit: str,
                               verify_remote: bool) -> str:
    commit = _git(root, "rev-parse", f"{commit}^{{commit}}").stdout.strip()
    parent, tree, message = _commit_details(root, commit)
    if (parent != approval.get("base") or tree != approval.get("tree") or
            message != approval.get("message")):
        raise WorkflowError("Actual commit parent, tree, or exact message does not match Gate 3 approval")
    base_tree = _git(root, "rev-parse", f"{parent}^{{tree}}").stdout.strip()
    diff = _git(root, "diff", "--binary", "--full-index", "--find-renames", parent, commit).stdout
    if (base_tree != approval.get("base_tree") or
            hashlib.sha256(diff.encode("utf-8", errors="surrogateescape")).hexdigest() != approval.get("diff_sha256")):
        raise WorkflowError("Actual commit Git change set does not match its approved base/tree fingerprint")
    _validate_approval_message(message, approval["cycle_id"], approval["remote"], approval["branch"],
                               approval["approved_by"], approval["approved_on"])
    if verify_remote:
        branch_ref = f"refs/heads/{approval['branch']}"
        if _git(root, "check-ref-format", branch_ref, check=False).returncode:
            raise WorkflowError("Approved publication branch is not a valid Git branch name")
        _git(root, "fetch", "--quiet", approval["remote"], branch_ref)
        remote_tip = _git(root, "rev-parse", "FETCH_HEAD").stdout.strip()
        if _git(root, "merge-base", "--is-ancestor", commit, remote_tip, check=False).returncode:
            raise WorkflowError("Approved remote branch does not contain the intended commit")
        approval["remote_tip"] = remote_tip
        return commit
    return commit


def _new_publication_approval(root: pathlib.Path, cycle_id: str, message: str, remote: str, branch: str,
                              paths: list[str], approved_by: str, approved_on: str,
                              rejections: list[dict[str, str]],
                              overrides: dict[str, str | None] | None = None,
                              source_snapshot: dict[str, str | None] | None = None) -> dict[str, Any]:
    message, remote, branch = message.strip(), remote.strip(), branch.strip()
    approved_by, approved_on = approved_by.strip(), approved_on.strip()
    if not message or not remote or not branch or not paths or not approved_by or not approved_on:
        raise WorkflowError("Gate 3 approval requires exact message, remote, branch, paths, approver, and date")
    _validate_approval_message(message, cycle_id, remote, branch, approved_by, approved_on)
    overrides = overrides or {}
    source_snapshot = source_snapshot or {}
    candidate = _git_candidate(root, paths, overrides=overrides)
    return {
        "status": "approved", "schema": "git-candidate-v1", "cycle_id": cycle_id, "message": message,
        "remote": remote, "branch": branch, "input_paths": paths,
        "overrides": overrides, "source_snapshot": source_snapshot,
        **candidate,
        "scope_sha256": _scope_digest(message, remote, branch, candidate),
        "approved_by": approved_by, "approved_on": approved_on,
        "rejections": rejections,
    }


def _validate_publication_record(root: pathlib.Path, approval: dict[str, Any]) -> None:
    if approval.get("schema") != "git-candidate-v1":
        raise WorkflowError("Publication approval has no portable Git change-set identity; owner approval is required")
    candidate = {key: approval.get(key) for key in ("base", "base_tree", "tree", "changes", "diff_sha256")}
    if _scope_digest(approval["message"], approval["remote"], approval["branch"], candidate) != approval.get("scope_sha256"):
        raise WorkflowError("Gate 3 publication scope fingerprint is inconsistent")
    _validate_approval_message(approval["message"], approval["cycle_id"], approval["remote"], approval["branch"],
                               approval["approved_by"], approval["approved_on"])
    if approval.get("overrides") and approval.get("status") != "published":
        _validate_candidate_record(root, approval)
    commit = approval.get("commit")
    head = _git(root, "rev-parse", "HEAD").stdout.strip()
    if approval.get("status") == "published":
        if not commit:
            raise WorkflowError("Published Gate 3 record is missing its commit")
        _validate_published_commit(root, approval, commit, verify_remote=False)
    elif commit:
        _validate_published_commit(root, approval, commit, verify_remote=False)
    elif head == approval.get("base"):
        _validate_candidate_record(root, approval)
    else:
        _validate_published_commit(root, approval, head, verify_remote=False)


def _validate_legacy_published_record(root: pathlib.Path, approval: dict[str, Any]) -> None:
    """Validate an older file-list record against its published commit, not today's files."""
    commit = _git(root, "rev-parse", f"{approval['commit']}^{{commit}}").stdout.strip()
    message = _git(root, "show", "-s", "--format=%B", commit).stdout.strip()
    if message != approval.get("message", "").strip():
        raise WorkflowError("Legacy publication commit message no longer matches its record")
    files = approval.get("files")
    if not isinstance(files, list) or not files:
        raise WorkflowError("Legacy published record requires its original file fingerprints")
    for item in files:
        path = _git_pathspec(item.get("path", ""))[len(":(literal)"):]
        content = subprocess.run(["git", "show", f"{commit}:{path}"], cwd=root,
                                 stdout=subprocess.PIPE, stderr=subprocess.PIPE, check=False)
        if content.returncode or hashlib.sha256(content.stdout).hexdigest() != item.get("sha256"):
            raise WorkflowError(f"Legacy published file does not match commit {commit}: {path}")
    branch_ref = f"refs/heads/{approval['branch']}"
    if _git(root, "check-ref-format", branch_ref, check=False).returncode:
        raise WorkflowError("Legacy publication branch is not a valid Git branch name")
    _git(root, "fetch", "--quiet", approval["remote"], branch_ref)
    remote_tip = _git(root, "rev-parse", "FETCH_HEAD").stdout.strip()
    if _git(root, "merge-base", "--is-ancestor", commit, remote_tip, check=False).returncode:
        raise WorkflowError("Legacy published record's remote branch does not contain its commit")


def _archived_plan_path(root: pathlib.Path, cycle_id: str) -> pathlib.Path:
    path = root / ".codex/history/plans" / f"{cycle_id}.md"
    if not path.is_file():
        raise WorkflowError(f"Archived plan for cycle {cycle_id} does not exist")
    return path


def _ensure_no_pending_publication(root: pathlib.Path) -> None:
    directory = root / ".codex/approvals"
    if not directory.is_dir():
        return
    pending = []
    for path in directory.glob("*-publication.json"):
        if path.name == "bootstrap-publication.json":
            continue
        try:
            record = json.loads(path.read_text(encoding="utf-8"))
        except (OSError, json.JSONDecodeError):
            raise WorkflowError(f"Cannot start work while publication record is unreadable: {path}")
        if record.get("status") != "published":
            pending.append(path.stem.removesuffix("-publication"))
    if pending:
        raise WorkflowError("Prior publication is unresolved; do not start another cycle: " + ", ".join(pending))
    plans = root / ".codex/history/plans"
    if plans.is_dir():
        unresolved = []
        for plan in plans.glob("*.md"):
            try:
                _, manifest, checkpoint = load_plan_records(plan)
            except (OSError, WorkflowError):
                continue
            if manifest.get("workflow_profile") != THREE_GATE_PROFILE or checkpoint.get("stage") != "PUBLISH":
                continue
            cycle_id = manifest.get("cycle_id")
            if not isinstance(cycle_id, str) or cycle_id == "bootstrap":
                continue
            publication = _load_publication_record(root, cycle_id)
            if publication.get("status") != "published":
                unresolved.append(cycle_id)
        if unresolved:
            raise WorkflowError("Prior publication is unresolved; do not start another cycle: " + ", ".join(unresolved))


def approve_board(root: pathlib.Path, slice_id: str, kind: str, paths: list[str],
                  approved_by: str, approved_on: str) -> None:
    fields = _read_fields(root / ".codex/current.md")
    paused = fields.get("State") == "PAUSED"
    plan = _plan_path(root, fields)
    text, manifest, checkpoint = load_plan_records(plan)
    if manifest.get("workflow_profile") == THREE_GATE_PROFILE:
        if fields.get("State") != "ACTIVE" or checkpoint.get("stage") not in {"DOCUMENT", "PUBLISH"}:
            raise WorkflowError("Gate 2 board approval is recorded after implementation at DOCUMENT")
        if kind not in {"behavior", "ui_artwork"} or not paths or len(set(paths)) != len(paths) or not approved_by.strip() or not approved_on.strip():
            raise WorkflowError("Board approval requires kind, package paths, approver, and approval date")
        entry = manifest["slices"][0]
        if slice_id != entry["id"]:
            raise WorkflowError(f"Slice {slice_id} is not in the current cycle")
        boards = manifest["approvals"]["boards"]
        if kind == "ui_artwork" and not boards["ui_artwork_required"]:
            raise WorkflowError(f"UI artwork documentation is not applicable to {slice_id}")
        artifacts = []
        for relative in paths:
            path = _inside_repo(root, relative)
            if not path.is_file():
                raise WorkflowError(f"Board package file does not exist: {relative}")
            artifacts.append({"path": relative, "sha256": hashlib.sha256(path.read_bytes()).hexdigest()})
        rejections = boards[kind].get("rejections", [])
        boards[kind] = {"path": paths[0], "approved": True, "status": "approved",
                        "approved_by": approved_by.strip(), "approved_on": approved_on.strip(),
                        "artifacts": artifacts, "rejections": rejections}
        checkpoint["accepted_boards"] = [artifact["path"]
                                         for board_record in boards.values() if isinstance(board_record, dict) and board_record.get("approved") is True
                                         for artifact in board_record.get("artifacts", [])]
        checkpoint["completed_gates"] = [gate for gate in checkpoint["completed_gates"] if gate != f"gate2_{kind}_approved"]
        if checkpoint.get("stage") == "PUBLISH":
            checkpoint["stage"] = "DOCUMENT"
            pub_record = _load_publication_record(root, manifest["cycle_id"])
            if pub_record.get("status") != "pending":
                _save_publication_record(root, manifest["cycle_id"], {
                    "status": "pending", "rejections": pub_record.get("rejections", [])})
        checkpoint["accepted_boards"] = _append_unique(checkpoint["accepted_boards"], paths)
        checkpoint["completed_gates"] = _append_unique(checkpoint["completed_gates"], [f"gate2_{kind}_approved"])
        checkpoint["completed_outputs"] = _append_unique(checkpoint["completed_outputs"], [f"Recorded Gate 2 {kind} approval."])
        save_plan_records(plan, text, manifest, checkpoint)
        if fields.get("Stage") == "PUBLISH":
            _write_current(root, "ACTIVE", fields["Cycle ID"], [entry["id"]], manifest.get("active_slice"), "DOCUMENT", fields["Plan"])
        validate_workflow(root)
        return
    if fields.get("State") != "PLANNED" and not paused:
        raise WorkflowError("Board approval can be recorded during planning or while a changed board is paused")
    if paused and fields.get("Resume state") not in {"PLANNED", "ACTIVE"}:
        raise WorkflowError("Paused cycle has no valid prior state")
    if fields.get("State") == "PLANNED" and checkpoint.get("stage") != "BOARDS":
        raise WorkflowError("Board approval can be recorded only at the BOARDS stage")
    if kind not in {"behavior", "ui_artwork"} or not paths or len(set(paths)) != len(paths) or not approved_by.strip() or not approved_on.strip():
        raise WorkflowError("Board approval requires kind, package paths, approver, and approval date")
    entry = next((item for item in manifest["slices"] if item["id"] == slice_id), None)
    if entry is None:
        raise WorkflowError(f"Slice {slice_id} is not in the current cycle roster")
    board = entry["boards"][kind]
    if kind == "ui_artwork" and not board["required"]:
        raise WorkflowError(f"UI artwork board is not applicable to {slice_id}")
    artifacts = []
    for relative in paths:
        path = _inside_repo(root, relative)
        if not path.is_file():
            raise WorkflowError(f"Board package file does not exist: {relative}")
        artifacts.append({"path": relative, "sha256": hashlib.sha256(path.read_bytes()).hexdigest()})
    board.update({"path": paths[0], "approved": True, "approved_by": approved_by.strip(),
                  "approved_on": approved_on.strip(), "artifacts": artifacts})
    checkpoint["accepted_boards"] = _append_unique(checkpoint["accepted_boards"], paths)
    checkpoint["completed_gates"] = _append_unique(checkpoint["completed_gates"], [f"{slice_id}_{kind}_board_approved"])
    checkpoint["completed_outputs"] = _append_unique(checkpoint["completed_outputs"], [f"Recorded {kind} board approval for {slice_id}."])
    checkpoint["decisions"] = _append_unique(checkpoint["decisions"], [f"{slice_id} {kind} board approval refreshed on {approved_on.strip()}."])
    if paused:
        question = f"Re-review {slice_id}'s updated {kind} board against its current plan before resuming."
        checkpoint["open_questions"] = _append_unique(checkpoint["open_questions"], [question])
    save_plan_records(plan, text, manifest, checkpoint)
    validate_workflow(root)


def reject_board(root: pathlib.Path, cycle_id: str, slice_id: str | None, kind: str,
                 feedback: str, rejected_by: str, rejected_on: str,
                 implementation_defect: bool = False) -> None:
    if not feedback.strip() or not rejected_by.strip() or not rejected_on.strip():
        raise WorkflowError("Board rejection requires owner feedback, approver, and date")
    if cycle_id == "bootstrap":
        if kind != "behavior" or implementation_defect:
            raise WorkflowError("Bootstrap rejection supports its behavior board only")
        checkpoint_path = root / ".codex/bootstrap/skills-workflow-compatibility.json"
        checkpoint = json.loads(checkpoint_path.read_text(encoding="utf-8"))
        gate2 = checkpoint.get("gate2", {})
        if gate2.get("status") not in {"pending", "approved", "rejected"} or not gate2.get("artifacts"):
            raise WorkflowError("Bootstrap behavior board is not ready for review")
        gate2["status"] = "rejected"
        gate2["rejections"] = _append_rejection(gate2, feedback, rejected_by, rejected_on)
        gate2.pop("approved_by", None)
        gate2.pop("approved_on", None)
        publication = _load_publication_record(root, "bootstrap")
        if publication.get("status") == "published":
            raise WorkflowError("A published bootstrap package cannot be rejected retroactively")
        if publication.get("status") != "pending":
            publication = {"status": "pending", "rejections": publication.get("rejections", [])}
            _save_publication_record(root, "bootstrap", publication)
        checkpoint_path.write_text(json.dumps(checkpoint, indent=2) + "\n", encoding="utf-8")
        validate_bootstrap_checkpoint(root)
        return

    fields = _read_fields(root / ".codex/current.md")
    restored = fields.get("State") == "IDLE"
    if restored:
        plan, text, manifest, checkpoint, fields = _restore_prepared_cycle(root, cycle_id, "DOCUMENT")
    elif fields.get("State") == "ACTIVE":
        plan = _plan_path(root, fields)
        text, manifest, checkpoint = load_plan_records(plan)
    else:
        raise WorkflowError("Gate 2 rejection requires the active or unpublished prepared cycle")
    if fields.get("Cycle ID") != cycle_id:
        raise WorkflowError("Gate 2 rejection cycle ID does not match the active cycle")
    if manifest.get("workflow_profile") != THREE_GATE_PROFILE or checkpoint.get("stage") not in {"DOCUMENT", "PUBLISH"}:
        raise WorkflowError("Gate 2 rejection requires a three_gate cycle at DOCUMENT or PUBLISH")
    if kind not in {"behavior", "ui_artwork"}:
        raise WorkflowError("Board kind must be behavior or ui_artwork")
    if kind == "ui_artwork" and not manifest["approvals"]["boards"]["ui_artwork_required"]:
        raise WorkflowError("UI artwork documentation is not applicable to this cycle")
    entry = manifest["slices"][0]
    if slice_id is not None and slice_id != entry["id"]:
        raise WorkflowError(f"Slice {slice_id} is not the active cycle slice")
    board = manifest["approvals"]["boards"][kind]
    board["approved"] = False
    board["status"] = "rejected"
    board.pop("approved_by", None)
    board.pop("approved_on", None)
    board["rejections"] = _append_rejection(board, feedback, rejected_by, rejected_on)
    checkpoint["completed_gates"] = [gate for gate in checkpoint["completed_gates"] if gate != f"gate2_{kind}_approved"]
    checkpoint["accepted_boards"] = [artifact["path"]
                                     for record in manifest["approvals"]["boards"].values()
                                     if isinstance(record, dict) and record.get("approved") is True
                                     for artifact in record.get("artifacts", [])]
    checkpoint["decisions"] = _append_unique(checkpoint["decisions"], [
        f"Gate 2 {kind} rejected by {rejected_by.strip()} on {rejected_on.strip()}: {feedback.strip()}"])
    checkpoint["completed_outputs"] = _append_unique(checkpoint["completed_outputs"], [
        f"Recorded Gate 2 {kind} rejection and owner feedback."])
    if implementation_defect:
        checkpoint["decisions"] = _append_unique(checkpoint["decisions"], [
            "Gate 2 review identified an implementation defect; return to implementation and verification."])
        save_plan_records(plan, text, manifest, checkpoint)
        reopen_execution(root, feedback)
        return
    if checkpoint.get("stage") == "PUBLISH":
        checkpoint["stage"] = "DOCUMENT"
        publication = _load_publication_record(root, manifest["cycle_id"])
        _save_publication_record(root, manifest["cycle_id"], {
            "status": "pending", "rejections": publication.get("rejections", [])})
    save_plan_records(plan, text, manifest, checkpoint)
    _clear_publication_preview(root, manifest["cycle_id"])
    if fields.get("Stage") == "PUBLISH":
        _write_current(root, "ACTIVE", fields["Cycle ID"], [entry["id"]], manifest.get("active_slice"),
                       "DOCUMENT", fields["Plan"])
    validate_workflow(root)


def approve_plan(root: pathlib.Path, approved_by: str, approved_on: str) -> None:
    fields = _read_fields(root / ".codex/current.md")
    if fields.get("State") != "PLANNED":
        raise WorkflowError("Gate 1 approval can only be recorded for a PLANNED cycle")
    plan = _plan_path(root, fields)
    text, manifest, checkpoint = load_plan_records(plan)
    if manifest.get("workflow_profile") != THREE_GATE_PROFILE:
        raise WorkflowError("Separate plan approval applies only to the three_gate profile")
    if checkpoint.get("stage") != "REVIEW" or manifest.get("plan_maturity") != "FINAL":
        raise WorkflowError("Gate 1 requires a final reviewed plan at REVIEW")
    if not approved_by.strip() or not approved_on.strip():
        raise WorkflowError("Gate 1 approval requires approver and date")
    rejections = manifest["approvals"]["plan"].get("rejections", [])
    manifest["approvals"]["plan"] = {
        "status": "approved", "approved_by": approved_by.strip(),
        "approved_on": approved_on.strip(), "sha256": _plan_content_digest(text),
        "rejections": rejections,
    }
    checkpoint["completed_gates"] = _append_unique(checkpoint["completed_gates"], ["gate1_plan_approved"])
    checkpoint["completed_outputs"] = _append_unique(checkpoint["completed_outputs"], ["Recorded Gate 1 plan approval."])
    save_plan_records(plan, text, manifest, checkpoint)
    validate_workflow(root)


def reject_plan(root: pathlib.Path, feedback: str, rejected_by: str, rejected_on: str) -> None:
    fields = _read_fields(root / ".codex/current.md")
    if fields.get("State") != "PLANNED":
        raise WorkflowError("Gate 1 rejection requires a PLANNED cycle")
    plan = _plan_path(root, fields)
    text, manifest, checkpoint = load_plan_records(plan)
    if manifest.get("workflow_profile") != THREE_GATE_PROFILE or checkpoint.get("stage") != "REVIEW":
        raise WorkflowError("Gate 1 rejection requires a three_gate plan at REVIEW")
    if not feedback.strip() or not rejected_by.strip() or not rejected_on.strip():
        raise WorkflowError("Gate 1 rejection requires owner feedback, approver, and date")
    approval = manifest["approvals"]["plan"]
    if approval.get("status") == "approved":
        raise WorkflowError("An approved Gate 1 plan must use reopen-plan for a material change")
    approval["status"] = "rejected"
    approval["rejections"] = _append_rejection(approval, feedback, rejected_by, rejected_on)
    approval.pop("sha256", None)
    approval.pop("approved_by", None)
    approval.pop("approved_on", None)
    manifest["plan_maturity"] = "DRAFT"
    text = re.sub(r"(?m)^Plan maturity: [A-Z]+\s*$", "Plan maturity: DRAFT", text, count=1)
    checkpoint["stage"] = "DRAFT"
    checkpoint["completed_gates"] = [gate for gate in checkpoint["completed_gates"] if gate != "gate1_plan_approved"]
    checkpoint["decisions"] = _append_unique(checkpoint["decisions"], [f"Gate 1 rejected by {rejected_by.strip()} on {rejected_on.strip()}: {feedback.strip()}"])
    checkpoint["completed_outputs"] = _append_unique(checkpoint["completed_outputs"], ["Recorded Gate 1 rejection and returned to plan revision."])
    checkpoint["next_stage_read_set"] = [fields["Plan"], "AGENTS.md", "docs/ROADMAP_SPECIFICATION.md"]
    checkpoint["next_action"] = "Apply the owner feedback, review and finalize the plan, then resubmit Gate 1."
    text = _set_plan_state(text, "PLANNED")
    save_plan_records(plan, text, manifest, checkpoint)
    _write_current(root, "PLANNED", fields["Cycle ID"], [manifest["slices"][0]["id"]], None, "DRAFT", fields["Plan"])
    validate_workflow(root)


def _restore_prepared_cycle(root: pathlib.Path, cycle_id: str, stage: str,
                            allow_pending: bool = False,
                            reason: str | None = None) -> tuple[pathlib.Path, str, dict[str, Any], dict[str, Any], dict[str, str]]:
    fields = _read_fields(root / ".codex/current.md")
    if fields.get("State") != "IDLE":
        raise WorkflowError("An archived publication can be reopened only when no other cycle is active")
    publication = _load_publication_record(root, cycle_id)
    if publication.get("status") == "published":
        raise WorkflowError("A published cycle cannot be reopened retroactively")
    if publication.get("status") != "rejected" and not (allow_pending and publication.get("status") == "pending"):
        raise WorkflowError("Record Gate 3 owner rejection before recovering this prepared cycle")
    if publication.get("status") == "rejected" and not publication.get("rejections"):
        raise WorkflowError("Publication recovery requires the retained owner feedback")
    archive = _archived_plan_path(root, cycle_id)
    text, manifest, checkpoint = load_plan_records(archive)
    if (manifest.get("workflow_profile") != THREE_GATE_PROFILE or checkpoint.get("stage") != "PUBLISH"
            or _record_state(text) != "CLOSED" or manifest.get("cycle_id") != cycle_id):
        raise WorkflowError("Recovery requires this cycle's prepared three_gate closeout")
    plan = root / ".codex/plans" / archive.name
    if plan.exists():
        raise WorkflowError(f"Cannot restore prepared cycle because its working plan already exists: {plan}")
    history = root / ".codex/history" / f"{cycle_id}.md"
    if history.is_file() and not history.read_text(encoding="utf-8").startswith(f"# Prepared closeout {cycle_id}\n"):
        raise WorkflowError(f"Refusing to remove a non-prepared history record during recovery: {history}")
    plan.parent.mkdir(parents=True, exist_ok=True)
    entry = manifest["slices"][0]
    entry["status"] = "PLANNED" if stage == "REVIEW" else "ACTIVE"
    manifest["active_slice"] = None if stage == "REVIEW" else entry["id"]
    manifest.pop("closeout", None)
    if stage == "EXECUTE":
        entry["outcome"] = None
        entry["evidence"] = []
    checkpoint["stage"] = stage
    checkpoint["prior_cycle_state"] = "PLANNED" if stage == "REVIEW" else "ACTIVE"
    restore_note = reason.strip() if reason and reason.strip() else f"owner-directed revision to {stage}"
    checkpoint["decisions"] = _append_unique(checkpoint["decisions"], [
        f"Restored unpublished prepared cycle {cycle_id} to {stage}: {restore_note}."])
    checkpoint["completed_outputs"] = [item for item in checkpoint["completed_outputs"]
                                        if not item.startswith("Closed slice ")
                                        and item != "Cycle closeout summary and verification archived."]
    checkpoint["completed_outputs"] = _append_unique(checkpoint["completed_outputs"], [
        f"Restored {cycle_id} to active publication preparation; final completion waits for Gate 3."])
    checkpoint["next_stage_read_set"] = [str(plan.relative_to(root)), ".codex/current.md", "docs/ROADMAP.md"]
    checkpoint["next_action"] = "Prepare and review the exact Gate 3 candidate while the slice remains ACTIVE."
    text = _set_plan_state(text, "PLANNED" if stage == "REVIEW" else "ACTIVE")
    save_plan_records(plan, text, manifest, checkpoint)
    archive.unlink()
    if history.is_file():
        history.unlink()
    _set_roadmap_status(root, entry["id"], "PLANNED" if stage == "REVIEW" else "ACTIVE")
    _write_current(root, "PLANNED" if stage == "REVIEW" else "ACTIVE", cycle_id,
                   [entry["id"]], manifest.get("active_slice"), stage,
                   str(plan.relative_to(root)))
    _save_publication_record(root, cycle_id, {
        "status": "pending", "rejections": publication.get("rejections", [])})
    _clear_publication_preview(root, cycle_id)
    return plan, text, manifest, checkpoint, _read_fields(root / ".codex/current.md")


def restore_pending_publication(root: pathlib.Path, cycle_id: str, reason: str) -> None:
    if not reason.strip():
        raise WorkflowError("Restoring a pending prepared closeout requires a recorded correction reason")
    plan, text, manifest, checkpoint, fields = _restore_prepared_cycle(
        root, cycle_id, "DOCUMENT", allow_pending=True, reason=reason)
    boards = manifest["approvals"]["boards"]
    for kind in ("behavior", "ui_artwork"):
        if kind == "ui_artwork" and not boards["ui_artwork_required"]:
            continue
        rejections = boards[kind].get("rejections", [])
        boards[kind] = {"path": None, "approved": False, "status": "pending",
                        "artifacts": [], "rejections": rejections}
    checkpoint["accepted_boards"] = []
    checkpoint["completed_gates"] = [gate for gate in checkpoint["completed_gates"]
                                     if not gate.startswith("gate2_")]
    checkpoint["decisions"] = _append_unique(checkpoint["decisions"], [
        "Gate 2 package returned for owner re-review after the authorized workflow correction changed the publication handoff."])
    checkpoint["next_stage_read_set"] = [str(plan.relative_to(root)), ".codex/current.md",
                                         ".codex/test-artifacts/" + cycle_id + "/README.md",
                                         ".codex/concepts/OX-RUN.4-release-activation/behavior-board.md",
                                         ".codex/concepts/OX-RUN.4-release-activation/ui-artwork-board.md",
                                         "docs/ROADMAP.md"]
    checkpoint["next_action"] = "Review the corrected cycle and evidence package, then reapprove the required Gate 2 boards."
    save_plan_records(plan, text, manifest, checkpoint)
    _write_current(root, "ACTIVE", fields["Cycle ID"], [entry["id"] for entry in manifest["slices"]],
                   manifest.get("active_slice"), "DOCUMENT", fields["Plan"])
    validate_workflow(root)


def reopen_plan(root: pathlib.Path, reason: str, cycle_id: str | None = None) -> None:
    fields = _read_fields(root / ".codex/current.md")
    if not reason.strip():
        raise WorkflowError("Reopening Gate 1 requires a recorded reason")
    if fields.get("State") == "IDLE":
        if not cycle_id:
            raise WorkflowError("Reopening an unpublished Gate 1 cycle requires --cycle")
        plan, text, manifest, checkpoint, fields = _restore_prepared_cycle(root, cycle_id, "REVIEW")
    else:
        if fields.get("State") != "ACTIVE" or (cycle_id and fields.get("Cycle ID") != cycle_id):
            raise WorkflowError("Reopening Gate 1 requires the matching ACTIVE cycle")
        plan = _plan_path(root, fields)
        text, manifest, checkpoint = load_plan_records(plan)
    if manifest.get("workflow_profile") != THREE_GATE_PROFILE:
        raise WorkflowError("Gate 1 reopening applies only to the three_gate profile")
    entry = manifest["slices"][0]
    if entry["status"] != "ACTIVE" and not (fields.get("State") == "PLANNED" and entry["status"] == "PLANNED"):
        raise WorkflowError("Only an active slice can return to Gate 1 review")
    entry["status"] = "PLANNED"
    manifest["active_slice"] = None
    plan_rejections = manifest["approvals"]["plan"].get("rejections", [])
    manifest["approvals"]["plan"] = {"status": "pending", "rejections": plan_rejections}
    for kind in ("behavior", "ui_artwork"):
        rejections = manifest["approvals"]["boards"][kind].get("rejections", [])
        manifest["approvals"]["boards"][kind] = {"path": None, "approved": False, "artifacts": [], "rejections": rejections}
    publication = _load_publication_record(root, manifest["cycle_id"])
    _save_publication_record(root, manifest["cycle_id"], {
        "status": "pending", "rejections": publication.get("rejections", [])})
    _set_roadmap_status(root, entry["id"], "PLANNED")
    checkpoint["stage"] = "REVIEW"
    checkpoint["prior_cycle_state"] = "PLANNED"
    checkpoint["accepted_boards"] = []
    checkpoint["completed_gates"] = [gate for gate in checkpoint["completed_gates"]
                                      if not gate.startswith("gate2_") and gate != "gate1_plan_approved"]
    checkpoint["decisions"] = _append_unique(checkpoint["decisions"], [f"Reopened Gate 1: {reason.strip()}"])
    checkpoint["next_stage_read_set"] = [fields["Plan"], "docs/ROADMAP.md", "docs/ROADMAP_SPECIFICATION.md"]
    checkpoint["next_action"] = "Revise and review the plan against the recorded material change, then obtain Gate 1 approval."
    text = _set_plan_state(text, "PLANNED")
    save_plan_records(plan, text, manifest, checkpoint)
    _write_current(root, "PLANNED", fields["Cycle ID"], [entry["id"]], None, "REVIEW", fields["Plan"])
    validate_workflow(root)


def reopen_execution(root: pathlib.Path, reason: str, cycle_id: str | None = None) -> None:
    fields = _read_fields(root / ".codex/current.md")
    if not reason.strip():
        raise WorkflowError("Reopening implementation requires a recorded reason")
    if fields.get("State") == "IDLE":
        if not cycle_id:
            raise WorkflowError("Reopening an unpublished implementation requires --cycle")
        plan, text, manifest, checkpoint, fields = _restore_prepared_cycle(root, cycle_id, "EXECUTE")
    else:
        if fields.get("State") != "ACTIVE" or (cycle_id and fields.get("Cycle ID") != cycle_id):
            raise WorkflowError("Reopening implementation requires the matching ACTIVE cycle")
        plan = _plan_path(root, fields)
        text, manifest, checkpoint = load_plan_records(plan)
    if manifest.get("workflow_profile") != THREE_GATE_PROFILE or checkpoint.get("stage") not in {"DOCUMENT", "PUBLISH", "EXECUTE"}:
        raise WorkflowError("Implementation can be reopened from documentation or publication preparation")
    entry = manifest["slices"][0]
    if entry["status"] != "ACTIVE":
        raise WorkflowError("Only the active slice can return to implementation")
    entry["outcome"] = None
    entry["evidence"] = []
    for kind in ("behavior", "ui_artwork"):
        rejections = manifest["approvals"]["boards"][kind].get("rejections", [])
        manifest["approvals"]["boards"][kind] = {
            "path": None, "approved": False, "artifacts": [], "rejections": rejections}
    publication = _load_publication_record(root, manifest["cycle_id"])
    _save_publication_record(root, manifest["cycle_id"], {
        "status": "pending", "rejections": publication.get("rejections", [])})
    checkpoint["stage"] = "EXECUTE"
    checkpoint["accepted_boards"] = []
    checkpoint["completed_gates"] = [gate for gate in checkpoint["completed_gates"] if not gate.startswith("gate2_")]
    checkpoint["decisions"] = _append_unique(checkpoint["decisions"], [f"Reopened implementation: {reason.strip()}"])
    checkpoint["next_stage_read_set"] = [fields["Plan"], "docs/ROADMAP_SPECIFICATION.md"]
    checkpoint["next_action"] = "Correct the approved implementation within Gate 1 scope, verify it, and regenerate affected boards."
    save_plan_records(plan, text, manifest, checkpoint)
    _clear_publication_preview(root, manifest["cycle_id"])
    _write_current(root, "ACTIVE", fields["Cycle ID"], [entry["id"]], entry["id"], "EXECUTE", fields["Plan"])
    validate_workflow(root)


def approve_publication(root: pathlib.Path, cycle_id: str, message: str, remote: str, branch: str,
                        files: list[str], approved_by: str, approved_on: str) -> None:
    if cycle_id == "bootstrap":
        checkpoint_path = root / ".codex/bootstrap/skills-workflow-compatibility.json"
        checkpoint = json.loads(checkpoint_path.read_text(encoding="utf-8"))
        if checkpoint.get("gate2", {}).get("status") != "approved":
            raise WorkflowError("Bootstrap Gate 3 is blocked until the behavior board receives Gate 2 approval")
        if not checkpoint["gate2"].get("approved_by") or not checkpoint["gate2"].get("approved_on"):
            raise WorkflowError("Bootstrap Gate 2 owner and date are required before Gate 3")
        if checkpoint["gate2"].get("primary") not in {artifact.get("path") for artifact in checkpoint["gate2"].get("artifacts", [])}:
            raise WorkflowError("Bootstrap Gate 2 primary behavior board is not fingerprinted")
        gate1 = checkpoint.get("gate1", {})
        plan_path = _inside_repo(root, gate1.get("plan", ""))
        if gate1.get("status") != "approved" or not plan_path.is_file() or hashlib.sha256(plan_path.read_bytes()).hexdigest() != gate1.get("sha256"):
            raise WorkflowError("Bootstrap Gate 1 plan approval is missing or invalid")
        for artifact in checkpoint["gate2"].get("artifacts", []):
            path = _inside_repo(root, artifact.get("path", ""))
            if not path.is_file() or hashlib.sha256(path.read_bytes()).hexdigest() != artifact.get("sha256"):
                raise WorkflowError(f"Bootstrap Gate 2 board changed: {artifact.get('path')}")
        previous = _load_publication_record(root, "bootstrap")
        approval = _new_publication_approval(root, "bootstrap", message, remote, branch, files,
                                             approved_by, approved_on,
                                             previous.get("rejections", []))
        _save_publication_record(root, "bootstrap", approval)
        validate_bootstrap_checkpoint(root)
        return
    fields = _read_fields(root / ".codex/current.md")
    overrides: dict[str, str | None] = {}
    source_snapshot: dict[str, str | None] = {}
    if fields.get("State") == "ACTIVE" and fields.get("Cycle ID") == cycle_id:
        plan = _plan_path(root, fields)
        text, manifest, checkpoint = load_plan_records(plan)
        if (manifest.get("workflow_profile") != THREE_GATE_PROFILE or checkpoint.get("stage") != "PUBLISH"
                or _record_state(text) != "ACTIVE"):
            raise WorkflowError("Gate 3 approval requires an ACTIVE three_gate cycle at PUBLISH")
        preview = _load_publication_preview(root, cycle_id)
        overrides = preview["overrides"]
        source_snapshot = preview.get("source_snapshot", {})
        _validate_preview_source_snapshot(root, source_snapshot)
        for required_path in overrides:
            covered = any(required_path == item or required_path.startswith(item.rstrip("/") + "/")
                          for item in files)
            if not covered:
                raise WorkflowError(f"Gate 3 candidate must include the prepared closeout path: {required_path}")
    else:
        plan = _archived_plan_path(root, cycle_id)
        text, manifest, checkpoint = load_plan_records(plan)
        if (manifest.get("workflow_profile") != THREE_GATE_PROFILE or checkpoint.get("stage") != "PUBLISH"
                or _record_state(text) != "CLOSED"):
            raise WorkflowError("Gate 3 approval requires an active PUBLISH cycle or legacy prepared closeout")
        if manifest.get("cycle_id") != cycle_id:
            raise WorkflowError("Archived plan cycle ID does not match the requested publication")
    boards = manifest["approvals"]["boards"]
    for kind in ("behavior", "ui_artwork"):
        if kind == "ui_artwork" and not boards["ui_artwork_required"]:
            continue
        board = boards[kind]
        if board.get("approved") is not True:
            raise WorkflowError(f"Gate 3 is blocked until Gate 2 approves the {kind} board")
        for artifact in board.get("artifacts", []):
            path = _inside_repo(root, artifact["path"])
            if not path.is_file() or hashlib.sha256(path.read_bytes()).hexdigest() != artifact["sha256"]:
                raise WorkflowError(f"Gate 2 approved board changed: {artifact['path']}")
    previous = _load_publication_record(root, manifest["cycle_id"])
    approval = _new_publication_approval(root, cycle_id, message, remote, branch, files,
                                         approved_by, approved_on,
                                         previous.get("rejections", []), overrides, source_snapshot)
    _save_publication_record(root, manifest["cycle_id"], {
        "status": "pending", "rejections": previous.get("rejections", [])})
    _validate_three_gate_manifest(root, manifest, text, "PUBLISH")
    _validate_publication_record(root, approval)
    _save_publication_record(root, manifest["cycle_id"], approval)


def reject_publication(root: pathlib.Path, cycle_id: str, feedback: str,
                       rejected_by: str, rejected_on: str) -> None:
    if not feedback.strip() or not rejected_by.strip() or not rejected_on.strip():
        raise WorkflowError("Gate 3 rejection requires owner feedback, approver, and date")
    if cycle_id == "bootstrap":
        checkpoint = json.loads((root / ".codex/bootstrap/skills-workflow-compatibility.json").read_text(encoding="utf-8"))
        if checkpoint.get("gate2", {}).get("status") != "approved":
            raise WorkflowError("Bootstrap Gate 3 rejection requires Gate 2 approval")
        publication = _load_publication_record(root, cycle_id)
        if publication.get("status") == "published":
            raise WorkflowError("A published bootstrap cannot be rejected retroactively")
        publication["status"] = "rejected"
        publication["rejections"] = _append_rejection(publication, feedback, rejected_by, rejected_on)
        _save_publication_record(root, cycle_id, publication)
        validate_bootstrap_checkpoint(root)
        return

    fields = _read_fields(root / ".codex/current.md")
    if fields.get("State") == "ACTIVE" and fields.get("Cycle ID") == cycle_id:
        plan = _plan_path(root, fields)
        text, manifest, checkpoint = load_plan_records(plan)
        plan_state = "ACTIVE"
    else:
        plan = _archived_plan_path(root, cycle_id)
        text, manifest, checkpoint = load_plan_records(plan)
        plan_state = "CLOSED"
    if (manifest.get("workflow_profile") != THREE_GATE_PROFILE or checkpoint.get("stage") != "PUBLISH"
            or _record_state(text) != plan_state):
        raise WorkflowError("Gate 3 rejection requires an active PUBLISH cycle or legacy prepared closeout")
    publication = _load_publication_record(root, cycle_id)
    if publication.get("status") == "published":
        raise WorkflowError("A published cycle cannot be rejected retroactively")
    _save_publication_record(root, cycle_id, {
        "status": "pending", "rejections": publication.get("rejections", [])})
    try:
        _validate_three_gate_manifest(root, manifest, text, "PUBLISH")
    except Exception:
        _save_publication_record(root, cycle_id, publication)
        raise
    publication["status"] = "rejected"
    publication["rejections"] = _append_rejection(publication, feedback, rejected_by, rejected_on)
    _save_publication_record(root, cycle_id, publication)


def record_publication(root: pathlib.Path, cycle_id: str, result: str, commit: str = "", push_result: str = "") -> None:
    if cycle_id == "bootstrap":
        validate_bootstrap_checkpoint(root)
        approval = _load_publication_record(root, "bootstrap")
        if approval.get("status") not in {"approved", "publication_pending"}:
            raise WorkflowError("Bootstrap publication is blocked until Gate 3 approval")
        _validate_publication_record(root, approval)
        if result == "published":
            if not commit.strip() or not push_result.strip():
                raise WorkflowError("Successful publication requires a commit identity and publication result")
            _validate_published_commit(root, approval, commit.strip(), verify_remote=True)
            _refresh_approved_index_paths(root, approval)
            approval.update({"status": "published", "commit": commit.strip(), "push_result": push_result.strip()})
        elif result == "pending":
            if commit.strip():
                _validate_published_commit(root, approval, commit.strip(), verify_remote=False)
                approval["commit"] = commit.strip()
            approval.update({"status": "publication_pending", "last_error": push_result.strip() or "Publication did not complete"})
        else:
            raise WorkflowError("Publication result must be published or pending")
        _save_publication_record(root, "bootstrap", approval)
        return
    fields = _read_fields(root / ".codex/current.md")
    active_cycle = fields.get("State") == "ACTIVE" and fields.get("Cycle ID") == cycle_id
    plan = _plan_path(root, fields) if active_cycle else _archived_plan_path(root, cycle_id)
    text, manifest, checkpoint = load_plan_records(plan)
    expected_state = "ACTIVE" if active_cycle else "CLOSED"
    if (manifest.get("workflow_profile") != THREE_GATE_PROFILE or checkpoint.get("stage") != "PUBLISH"
            or manifest.get("cycle_id") != cycle_id or _record_state(text) != expected_state):
        raise WorkflowError("Publication result requires an active PUBLISH cycle or legacy prepared closeout")
    _validate_three_gate_manifest(root, manifest, text, "PUBLISH")
    approval = _load_publication_record(root, cycle_id)
    if approval.get("status") not in {"approved", "publication_pending"}:
        raise WorkflowError("Publication is blocked until Gate 3 approval")
    _validate_publication_record(root, approval)
    if result == "published":
        if not commit.strip() or not push_result.strip():
            raise WorkflowError("Successful publication requires a commit identity and publication result")
        _validate_published_commit(root, approval, commit.strip(), verify_remote=True)
        if active_cycle and approval.get("overrides"):
            _promote_published_candidate(root, approval, commit.strip())
        else:
            _refresh_approved_index_paths(root, approval)
        approval.update({"status": "published", "commit": commit.strip(), "push_result": push_result.strip()})
    elif result == "pending":
        if commit.strip():
            _validate_published_commit(root, approval, commit.strip(), verify_remote=False)
            approval["commit"] = commit.strip()
        approval.update({"status": "publication_pending", "last_error": push_result.strip() or "Publication did not complete"})
    else:
        raise WorkflowError("Publication result must be published or pending")
    _save_publication_record(root, cycle_id, approval)
    if result == "published" and active_cycle and approval.get("overrides"):
        validate_workflow(root)


def start_cycle(root: pathlib.Path, cycle_id: str, slice_ids: list[str], objective: str,
                profile: str = "legacy") -> None:
    validate_workflow(root)
    fields = _read_fields(root / ".codex/current.md")
    if fields.get("State") != "IDLE":
        raise WorkflowError("Cannot start: another cycle is planned, active, or paused")
    _ensure_no_pending_publication(root)
    cycle_match = re.fullmatch(r"(\d{3})-([a-z0-9][a-z0-9-]{2,75})", cycle_id)
    if not cycle_match:
        raise WorkflowError("Cycle ID must be a three-digit chronological number and lowercase slug, e.g. 118-workflow-slice-roster")
    expected_number = _latest_cycle_number(root) + 1
    if int(cycle_match.group(1)) != expected_number:
        raise WorkflowError(f"Next cycle number is {expected_number:03d}; do not reuse or skip cycle IDs")
    if not slice_ids or len(set(slice_ids)) != len(slice_ids):
        raise WorkflowError("Start requires one or more unique roadmap slice IDs")
    if profile not in {"legacy", THREE_GATE_PROFILE}:
        raise WorkflowError(f"Unsupported workflow profile: {profile}")
    if profile == THREE_GATE_PROFILE and len(slice_ids) != 1:
        raise WorkflowError("The three_gate profile requires one slice per cycle")
    if profile == THREE_GATE_PROFILE:
        bootstrap_path = root / ".codex/bootstrap/skills-workflow-compatibility.json"
        if not bootstrap_path.is_file():
            raise WorkflowError("Three-gate activation is unavailable until the compatibility bootstrap is recorded and published")
        bootstrap = json.loads(bootstrap_path.read_text(encoding="utf-8"))
        if bootstrap.get("gate2", {}).get("status") != "approved" or _load_publication_record(root, "bootstrap").get("status") != "published":
            raise WorkflowError("Three-gate activation is blocked until bootstrap Gate 2 approval and Gate 3 publication are complete")
    path = root / ".codex/plans" / f"{cycle_id}.md"
    if path.exists() or (root / ".codex/history" / f"{cycle_id}.md").exists() or (root / ".codex/history/plans" / path.name).exists():
        raise WorkflowError(f"Plan already exists: {path}")
    roadmap = _roadmap_items(root)
    unknown = [slice_id for slice_id in slice_ids if slice_id not in roadmap]
    if unknown:
        raise WorkflowError("Unknown roadmap slice IDs: " + ", ".join(unknown))
    if roadmap[slice_ids[0]]["status"] != "NEXT":
        raise WorkflowError("The first cycle slice must be the current eligible NEXT roadmap item")
    later_ineligible = [slice_id for slice_id in slice_ids[1:] if roadmap[slice_id]["status"] != "PLANNED"]
    if later_ineligible:
        raise WorkflowError("Later cycle slices must be PLANNED: " + ", ".join(later_ineligible))
    text, manifest, _ = _template_plan(cycle_id, slice_ids, objective,
                                      {slice_id: roadmap[slice_id]["dependencies"] for slice_id in slice_ids}, profile)
    if profile == THREE_GATE_PROFILE:
        _validate_three_gate_manifest(root, manifest, text, "SLICE")
    else:
        _validate_manifest(root, manifest, text, require_final=False)
    path.write_text(text, encoding="utf-8")
    _write_current(root, "PLANNED", cycle_id, slice_ids, None, "SLICE", str(path.relative_to(root)))
    if profile == THREE_GATE_PROFILE:
        _save_publication_record(root, cycle_id, {"status": "pending"})
    validate_workflow(root)


def _board_approval_paths(manifest: dict[str, Any]) -> list[str]:
    if manifest.get("workflow_profile") == THREE_GATE_PROFILE:
        return [artifact["path"]
                for kind in ("behavior", "ui_artwork")
                if manifest["approvals"]["boards"].get(kind, {}).get("approved") is True
                for artifact in manifest["approvals"]["boards"].get(kind, {}).get("artifacts", [])]
    result: list[str] = []
    for entry in manifest["slices"]:
        for kind in ("behavior", "ui_artwork"):
            board = entry["boards"][kind]
            if kind == "ui_artwork" and not board.get("required"):
                continue
            result.extend(artifact["path"] for artifact in board["artifacts"])
    return result


def activate_cycle(root: pathlib.Path, next_reads: list[str] | None = None, next_action: str | None = None) -> None:
    validate_workflow(root)
    fields = _read_fields(root / ".codex/current.md")
    if fields.get("State") != "PLANNED":
        raise WorkflowError("No PLANNED cycle to activate")
    plan = _plan_path(root, fields)
    text, manifest, checkpoint = load_plan_records(plan)
    if _record_state(text) != "PLANNED":
        raise WorkflowError("Activation requires a PLANNED cycle plan")
    if manifest.get("workflow_profile") == THREE_GATE_PROFILE:
        _validate_three_gate_manifest(root, manifest, text, "REVIEW")
        if manifest.get("plan_maturity") != "FINAL" or checkpoint.get("stage") != "REVIEW":
            raise WorkflowError("Activation requires a final reviewed plan at REVIEW")
        if manifest["approvals"]["plan"].get("status") != "approved":
            raise WorkflowError("Activation requires explicit Gate 1 plan approval")
        if checkpoint.get("open_questions"):
            raise WorkflowError("Activation is blocked while owner questions remain open")
        eligible = manifest["slices"][0]
        if eligible["status"] != "PLANNED":
            raise WorkflowError("The planned slice is not eligible for activation")
        manifest["active_slice"] = eligible["id"]
        eligible["status"] = "ACTIVE"
        checkpoint["stage"] = "EXECUTE"
        checkpoint["prior_cycle_state"] = "PLANNED"
        checkpoint["completed_gates"] = _append_unique(checkpoint["completed_gates"], ["gate1_plan_approved"])
        checkpoint["completed_outputs"] = _append_unique(checkpoint["completed_outputs"], [f"Activated {eligible['id']} after Gate 1."])
        checkpoint["next_stage_read_set"] = next_reads or ["AGENTS.md", ".codex/current.md", fields["Plan"]]
        checkpoint["next_action"] = next_action or f"Implement {eligible['id']} within its approved plan."
        text = _set_plan_state(text, "ACTIVE")
        save_plan_records(plan, text, manifest, checkpoint)
        _set_roadmap_status(root, eligible["id"], "ACTIVE")
        _write_current(root, "ACTIVE", fields["Cycle ID"], [eligible["id"]], eligible["id"], "EXECUTE", fields["Plan"])
        validate_workflow(root)
        return
    _validate_manifest(root, manifest, text, require_final=True)
    if any(entry["status"] != "PLANNED" for entry in manifest["slices"]):
        raise WorkflowError("Activation requires every in-scope slice to be PLANNED")
    if checkpoint.get("stage") != "REVIEW":
        raise WorkflowError("Activation requires the cycle checkpoint at REVIEW")
    if checkpoint.get("open_questions"):
        raise WorkflowError("Activation is blocked while owner questions remain open")
    eligible = _eligible_slice(manifest)
    if not eligible:
        raise WorkflowError("No dependency-eligible PLANNED slice is available to activate")
    manifest["active_slice"] = eligible["id"]
    eligible["status"] = "ACTIVE"
    checkpoint["stage"] = "EXECUTE"
    checkpoint["prior_cycle_state"] = "PLANNED"
    checkpoint["accepted_boards"] = _board_approval_paths(manifest)
    checkpoint["completed_gates"] = _append_unique(checkpoint["completed_gates"], ["all_slice_boards_approved", "final_plan_reviewed"])
    checkpoint["completed_outputs"] = _append_unique(checkpoint["completed_outputs"], [f"Activated {eligible['id']} for execution."])
    checkpoint["next_stage_read_set"] = next_reads or ["AGENTS.md", ".codex/current.md", fields["Plan"], "docs/ROADMAP_SPECIFICATION.md"]
    checkpoint["next_action"] = next_action or f"Execute {eligible['id']} within its approved scope and capture the authorized evidence."
    text = _set_plan_state(text, "ACTIVE")
    save_plan_records(plan, text, manifest, checkpoint)
    _set_roadmap_status(root, eligible["id"], "ACTIVE")
    _write_current(root, "ACTIVE", fields["Cycle ID"], [entry["id"] for entry in manifest["slices"]], eligible["id"], "EXECUTE", fields["Plan"])
    validate_workflow(root)


def _append_unique(existing: list[str], additions: list[str]) -> list[str]:
    return list(dict.fromkeys([*existing, *additions]))


def _append_rejection(record: dict[str, Any], feedback: str, rejected_by: str,
                      rejected_on: str) -> list[dict[str, str]]:
    rejections = list(record.get("rejections", []))
    rejections.append({
        "feedback": feedback.strip(),
        "rejected_by": rejected_by.strip(),
        "rejected_on": rejected_on.strip(),
    })
    return rejections


def _validate_rejections(record: dict[str, Any], label: str) -> None:
    rejections = record.get("rejections", [])
    if not isinstance(rejections, list):
        raise WorkflowError(f"{label} rejections must be a list")
    for item in rejections:
        if not isinstance(item, dict) or any(
                not isinstance(item.get(key), str) or not item[key].strip()
                for key in ("feedback", "rejected_by", "rejected_on")):
            raise WorkflowError(f"{label} rejection must retain feedback, owner, and date")


def _eligible_slice(manifest: dict[str, Any]) -> dict[str, Any] | None:
    entries = manifest["slices"]
    positions = {entry["id"]: i for i, entry in enumerate(entries)}
    for entry in entries:
        if entry["status"] != "PLANNED":
            continue
        ready = True
        for dep in entry["depends_on"]:
            if dep in positions:
                ready = ready and entries[positions[dep]]["status"] in RESOLVED_DEPENDENCY_STATES
            else:
                # The dependency's roadmap state was validated before this helper runs.
                ready = ready and True
        if ready:
            return entry
    return None


def update_checkpoint(root: pathlib.Path, next_reads: list[str], next_action: str,
                      outputs: list[str] | None = None, gates: list[str] | None = None,
                      accepted_boards: list[str] | None = None, decisions: list[str] | None = None,
                      open_questions: list[str] | None = None, evidence: list[str] | None = None) -> None:
    fields = _read_fields(root / ".codex/current.md")
    if fields.get("State") not in {"PLANNED", "ACTIVE", "PAUSED"}:
        raise WorkflowError("No open cycle checkpoint to update")
    plan = _plan_path(root, fields)
    text, manifest, checkpoint = load_plan_records(plan)
    checkpoint["next_stage_read_set"] = next_reads
    checkpoint["next_action"] = next_action
    for key, value in (("completed_outputs", outputs), ("completed_gates", gates),
                       ("accepted_boards", accepted_boards), ("decisions", decisions),
                       ("open_questions", open_questions), ("evidence", evidence)):
        if value is not None:
            checkpoint[key] = value
    save_plan_records(plan, text, manifest, checkpoint)
    validate_workflow(root)


def advance_stage(root: pathlib.Path, next_reads: list[str], next_action: str,
                  outputs: list[str] | None = None, gates: list[str] | None = None,
                  decisions: list[str] | None = None, evidence: list[str] | None = None) -> None:
    if not outputs:
        raise WorkflowError("Stage advancement requires a saved output from the current stage")
    fields = _read_fields(root / ".codex/current.md")
    if fields.get("State") in {"PLANNED", "ACTIVE"}:
        validate_workflow(root)
    if fields.get("State") == "ACTIVE":
        plan = _plan_path(root, fields)
        text, manifest, checkpoint = load_plan_records(plan)
        if manifest.get("workflow_profile") == THREE_GATE_PROFILE:
            stage = checkpoint.get("stage")
            if stage == "EXECUTE":
                next_stage = "DOCUMENT"
            elif stage == "DOCUMENT":
                _validate_three_gate_manifest(root, manifest, text, "PUBLISH")
                next_stage = "PUBLISH"
            elif stage == "PUBLISH":
                raise WorkflowError("PUBLISH is the Gate 3 stage; prepare a final closeout preview without archiving the active cycle")
            else:
                raise WorkflowError(f"Cannot advance three_gate cycle from {stage}")
            checkpoint["stage"] = next_stage
            checkpoint["prior_cycle_state"] = "ACTIVE"
            checkpoint["next_stage_read_set"] = next_reads
            checkpoint["next_action"] = next_action
            if outputs is not None:
                checkpoint["completed_outputs"] = _append_unique(checkpoint["completed_outputs"], outputs)
            if gates is not None:
                checkpoint["completed_gates"] = _append_unique(checkpoint["completed_gates"], gates)
            if decisions is not None:
                checkpoint["decisions"] = _append_unique(checkpoint["decisions"], decisions)
            if evidence is not None:
                checkpoint["evidence"] = _append_unique(checkpoint["evidence"], evidence)
            save_plan_records(plan, text, manifest, checkpoint)
            _write_current(root, "ACTIVE", fields["Cycle ID"], [item["id"] for item in manifest["slices"]],
                           manifest.get("active_slice"), next_stage, fields["Plan"])
            validate_workflow(root)
            return
        if checkpoint.get("stage") != "EXECUTE":
            raise WorkflowError("Only an EXECUTE cycle can advance to CLOSEOUT")
        if checkpoint.get("open_questions"):
            raise WorkflowError("CLOSEOUT is blocked while owner questions remain open")
        if manifest.get("active_slice") or any(entry["status"] not in TERMINAL_SLICE_STATES for entry in manifest["slices"]):
            raise WorkflowError("CLOSEOUT requires every included slice completed or assigned a terminal outcome")
        checkpoint["stage"] = "CLOSEOUT"
        checkpoint["prior_cycle_state"] = "ACTIVE"
        checkpoint["next_stage_read_set"] = next_reads
        checkpoint["next_action"] = next_action
        if outputs is not None:
            checkpoint["completed_outputs"] = _append_unique(checkpoint["completed_outputs"], outputs)
        if gates is not None:
            checkpoint["completed_gates"] = _append_unique(checkpoint["completed_gates"], gates)
        if decisions is not None:
            checkpoint["decisions"] = _append_unique(checkpoint["decisions"], decisions)
        if evidence is not None:
            checkpoint["evidence"] = _append_unique(checkpoint["evidence"], evidence)
        save_plan_records(plan, text, manifest, checkpoint)
        _write_current(root, "ACTIVE", fields["Cycle ID"], [item["id"] for item in manifest["slices"]], None, "CLOSEOUT", fields["Plan"])
        validate_workflow(root)
        return
    if fields.get("State") != "PLANNED":
        raise WorkflowError("Only a PLANNED cycle advances planning stages; ACTIVE cycles advance EXECUTE to CLOSEOUT")
    plan = _plan_path(root, fields)
    text, manifest, checkpoint = load_plan_records(plan)
    stage = checkpoint["stage"]
    if stage not in PLANNING_STAGES[:-1]:
        raise WorkflowError(f"Cannot advance planning stage from {stage}; REVIEW proceeds through activation")
    if checkpoint.get("open_questions"):
        raise WorkflowError("Cannot advance while owner questions remain open")
    next_stage = STAGES[STAGES.index(stage) + 1]
    if next_stage == "DRAFT" and manifest.get("workflow_profile") != THREE_GATE_PROFILE:
        _validate_manifest(root, manifest, text, require_final=False)
        for entry in manifest["slices"]:
            board = entry["boards"]["behavior"]
            if board.get("approved") is not True or not board.get("approved_by") or not board.get("approved_on"):
                raise WorkflowError(f"Cannot draft before behavior board approval for {entry['id']}")
            artwork = entry["boards"]["ui_artwork"]
            if artwork["required"] and (artwork.get("approved") is not True or not artwork.get("approved_by") or not artwork.get("approved_on")):
                raise WorkflowError(f"Cannot draft before UI artwork board approval for {entry['id']}")
    if next_stage == "REVIEW":
        if manifest.get("workflow_profile") == THREE_GATE_PROFILE:
            if manifest.get("plan_maturity") != "FINAL":
                raise WorkflowError("REVIEW requires a complete FINAL plan")
            _validate_three_gate_manifest(root, manifest, text, "REVIEW")
        else:
            _validate_manifest(root, manifest, text, require_final=True)
    checkpoint["stage"] = next_stage
    checkpoint["prior_cycle_state"] = "PLANNED"
    checkpoint["next_stage_read_set"] = next_reads
    checkpoint["next_action"] = next_action
    if outputs is not None:
        checkpoint["completed_outputs"] = _append_unique(checkpoint["completed_outputs"], outputs)
    if gates is not None:
        checkpoint["completed_gates"] = _append_unique(checkpoint["completed_gates"], gates)
    if decisions is not None:
        checkpoint["decisions"] = _append_unique(checkpoint["decisions"], decisions)
    if evidence is not None:
        checkpoint["evidence"] = _append_unique(checkpoint["evidence"], evidence)
    text = _set_plan_state(text, "PLANNED")
    save_plan_records(plan, text, manifest, checkpoint)
    _write_current(root, "PLANNED", fields["Cycle ID"], [entry["id"] for entry in manifest["slices"]], None, next_stage, fields["Plan"])
    validate_workflow(root)


def pause_cycle(root: pathlib.Path) -> None:
    fields = _read_fields(root / ".codex/current.md")
    state = fields.get("State")
    if state not in {"PLANNED", "ACTIVE"}:
        raise WorkflowError("Only a PLANNED or ACTIVE cycle can be paused")
    validate_workflow(root)
    ids = _normalize_slice_ids(fields)
    _write_current(root, "PAUSED", fields["Cycle ID"], ids,
                   None if fields.get("Active slice") == "None" else fields.get("Active slice"),
                   fields["Stage"], fields["Plan"], resume_state=state)
    validate_workflow(root)


def resume_cycle(root: pathlib.Path) -> None:
    fields = _read_fields(root / ".codex/current.md")
    if fields.get("State") != "PAUSED":
        raise WorkflowError("No PAUSED cycle to resume")
    validate_workflow(root)
    plan = _plan_path(root, fields)
    _, _, checkpoint = load_plan_records(plan)
    if checkpoint["open_questions"]:
        raise WorkflowError("Resolve and record every open owner question before resuming")
    resume_state = fields["Resume state"]
    ids = _normalize_slice_ids(fields)
    active = fields.get("Active slice")
    _write_current(root, resume_state, fields["Cycle ID"], ids,
                   None if active == "None" else active, fields["Stage"], fields["Plan"])
    validate_workflow(root)


def finish_slice(root: pathlib.Path, slice_id: str, status: str, outcome: str,
                 evidence: list[str]) -> None:
    fields = _read_fields(root / ".codex/current.md")
    if fields.get("State") != "ACTIVE":
        raise WorkflowError("A slice can be closed only in an ACTIVE cycle")
    if status not in TERMINAL_SLICE_STATES:
        raise WorkflowError("Slice close status must be DONE or a recorded terminal outcome")
    if not outcome.strip():
        raise WorkflowError("Every closed slice requires an exact outcome")
    if not evidence:
        raise WorkflowError("Every closed slice requires at least one evidence path or recorded evidence artifact")
    missing_evidence = [path for path in evidence if not _inside_repo(root, path).exists()]
    if missing_evidence:
        raise WorkflowError("Slice evidence paths do not exist: " + ", ".join(missing_evidence))
    validate_workflow(root)
    plan = _plan_path(root, fields)
    text, manifest, checkpoint = load_plan_records(plan)
    three_gate = manifest.get("workflow_profile") == THREE_GATE_PROFILE
    if three_gate and checkpoint.get("stage") != "PUBLISH":
        raise WorkflowError("Three-gate slice outcomes are prepared at PUBLISH")
    entry = next((item for item in manifest["slices"] if item["id"] == slice_id), None)
    if entry is None:
        raise WorkflowError(f"{slice_id} is not in the current cycle roster")
    was_active = manifest.get("active_slice") == slice_id
    if three_gate:
        publication_status = _load_publication_record(root, manifest["cycle_id"]).get("status")
        if publication_status not in {"pending", "rejected"}:
            raise WorkflowError("Record the verified slice outcome before Gate 3; final completion waits for publication")
        if status != "DONE":
            raise WorkflowError("A three-gate slice can be marked terminal only after its approved candidate is published")
        if not was_active or entry["status"] != "ACTIVE":
            raise WorkflowError("A three-gate slice remains ACTIVE until Gate 3 publication is verified")
        entry["outcome"] = outcome.strip()
        entry["evidence"] = evidence
        checkpoint["completed_outputs"] = _append_unique(checkpoint["completed_outputs"], [
            f"Recorded the verified outcome for {slice_id}; final completion remains pending Gate 3 publication."])
        checkpoint["evidence"] = _append_unique(checkpoint["evidence"], evidence)
        checkpoint["next_stage_read_set"] = [fields["Plan"], "docs/ROADMAP.md",
                                              ".codex/test-artifacts/" + manifest["cycle_id"] + "/README.md"]
        checkpoint["next_action"] = "Prepare the final closeout preview, then obtain Gate 3 approval for the exact candidate."
        save_plan_records(plan, text, manifest, checkpoint)
        validate_workflow(root)
        return
    if not was_active and (status == "DONE" or entry["status"] != "PLANNED"):
        raise WorkflowError("Only the ACTIVE slice can be marked DONE; an incomplete outcome may be recorded for a PLANNED slice")
    entry["status"] = status
    entry["outcome"] = outcome.strip()
    entry["evidence"] = evidence
    _set_roadmap_status(root, slice_id, status)
    next_entry = None
    if was_active:
        manifest["active_slice"] = None
    if not three_gate and not manifest.get("active_slice"):
        next_entry = _eligible_slice(manifest)
        if next_entry:
            next_entry["status"] = "ACTIVE"
            manifest["active_slice"] = next_entry["id"]
            _set_roadmap_status(root, next_entry["id"], "ACTIVE")
    checkpoint["completed_outputs"] = _append_unique(checkpoint["completed_outputs"], [f"Closed slice {slice_id} as {status}."])
    checkpoint["evidence"] = _append_unique(checkpoint["evidence"], evidence)
    checkpoint["next_stage_read_set"] = [".codex/current.md", fields["Plan"], "docs/ROADMAP.md"]
    if manifest.get("active_slice"):
        checkpoint["next_action"] = f"Continue the active slice {manifest['active_slice']} in dependency order."
    elif next_entry:
        checkpoint["next_action"] = f"Continue with {next_entry['id']} in dependency order."
    else:
        checkpoint["next_action"] = "Record the verified closeout and publication outcome."
    save_plan_records(plan, text, manifest, checkpoint)
    _write_current(root, "ACTIVE", fields["Cycle ID"], [item["id"] for item in manifest["slices"]],
                   manifest.get("active_slice"), checkpoint["stage"], fields["Plan"])
    validate_workflow(root)


def _prepare_publication_closeout(root: pathlib.Path, plan: pathlib.Path, text: str,
                                  manifest: dict[str, Any], checkpoint: dict[str, Any],
                                  summary: str, verification: list[str]) -> tuple[pathlib.Path, pathlib.Path]:
    cycle_id = manifest["cycle_id"]
    entry = manifest["slices"][0]
    if checkpoint.get("stage") != "PUBLISH" or entry["status"] != "ACTIVE" or manifest.get("active_slice") != entry["id"]:
        raise WorkflowError("A three-gate closeout preview requires the active slice at PUBLISH")
    if not entry.get("outcome") or not entry.get("evidence"):
        raise WorkflowError("Record the verified slice outcome and evidence before preparing closeout")
    publication = _load_publication_record(root, cycle_id)
    if publication.get("status") not in {"pending", "rejected"}:
        raise WorkflowError("Closeout preview cannot change after Gate 3 approval or a pending push")
    if checkpoint.get("open_questions"):
        raise WorkflowError("Closeout preview is blocked while owner questions remain open")
    if not summary.strip() or not verification or any(not item.strip() for item in verification):
        raise WorkflowError("Closeout preview requires a summary and exact verification results")

    today = _today()
    preview_manifest = json.loads(json.dumps(manifest))
    preview_checkpoint = json.loads(json.dumps(checkpoint))
    preview_entry = preview_manifest["slices"][0]
    preview_entry["status"] = "DONE"
    preview_manifest["active_slice"] = None
    preview_manifest["closeout"] = {
        "closed_on": today,
        "summary": summary.strip(),
        "verification": verification,
        "evidence_directory": f".codex/test-artifacts/{cycle_id}/",
    }
    preview_checkpoint["completed_outputs"] = _append_unique(
        preview_checkpoint["completed_outputs"], ["Cycle closeout summary and verification are included in the Gate 3 candidate."])
    preview_checkpoint["evidence"] = _append_unique(
        preview_checkpoint["evidence"], [f".codex/test-artifacts/{cycle_id}/README.md",
                                         f".codex/history/{cycle_id}.md"])
    preview_checkpoint["next_stage_read_set"] = [".codex/approvals/" + f"{cycle_id}-publication.json"]
    preview_checkpoint["next_action"] = "Verify the approved commit on its approved remote branch before finalizing the published cycle."

    preview_plan = _write_json_block(text, MANIFEST_START, MANIFEST_END, preview_manifest)
    preview_plan = _write_json_block(preview_plan, CHECKPOINT_START, CHECKPOINT_END, preview_checkpoint)
    preview_plan = _set_plan_state(preview_plan, "CLOSED")
    history = root / ".codex/history" / f"{cycle_id}.md"
    archive = root / ".codex/history/plans" / plan.name
    if history.exists() or archive.exists():
        raise WorkflowError("Closeout preview destinations already exist; refusing to overwrite them")

    outcomes = (f"- **{preview_entry['id']} — DONE:** {preview_entry['outcome']} "
                f"Evidence: {', '.join(preview_entry['evidence'])}.")
    history_text = (
        f"# Cycle {cycle_id}\n\nDate: {today}\nRoadmap items: {preview_entry['id']}\n\n"
        f"## Outcome\n\n{summary.strip()}\n\n## Slice outcomes\n\n{outcomes}\n\n"
        "## Publication state\n\nThe final closeout and slice status are part of the exact Gate 3 candidate. "
        "This working cycle remains active until the approved commit is verified on the approved remote branch. "
        "The commit message binds the cycle, owner, date, remote, and branch.\n\n"
        "## Verification actually performed\n\n" + "\n".join(f"- {item}" for item in verification) +
        f"\n\n## Evidence and limits\n\nCycle evidence: `.codex/test-artifacts/{cycle_id}/`. "
        f"Archived plan: `.codex/history/plans/{plan.name}`. See the plan for stage checkpoints and exact boundaries.\n"
    )
    current_text = _render_current("IDLE", updated_on=today)
    roadmap_text = _roadmap_status_text((root / "docs/ROADMAP.md").read_text(encoding="utf-8"),
                                        preview_entry["id"], "DONE")
    overrides: dict[str, str | None] = {
        ".codex/current.md": current_text,
        str(plan.relative_to(root)): None,
        str(history.relative_to(root)): history_text,
        str(archive.relative_to(root)): preview_plan,
        "docs/ROADMAP.md": roadmap_text,
    }
    snapshot_paths = [".codex/current.md", str(plan.relative_to(root)), "docs/ROADMAP.md",
                      str(history.relative_to(root)), str(archive.relative_to(root))]
    source_snapshot = {
        relative: hashlib.sha256(_inside_repo(root, relative).read_bytes()).hexdigest()
        if _inside_repo(root, relative).is_file() else None
        for relative in snapshot_paths
    }
    preview_path = _save_publication_preview(root, cycle_id, {
        "cycle_id": cycle_id,
        "prepared_on": today,
        "overrides": overrides,
        "source_snapshot": source_snapshot,
    })
    return preview_path, archive


def close_cycle(root: pathlib.Path, summary: str, verification: list[str]) -> tuple[pathlib.Path, pathlib.Path]:
    fields = _read_fields(root / ".codex/current.md")
    if fields.get("State") != "ACTIVE":
        raise WorkflowError("No ACTIVE cycle to close")
    validate_workflow(root)
    plan = _plan_path(root, fields)
    text, manifest, checkpoint = load_plan_records(plan)
    three_gate = manifest.get("workflow_profile") == THREE_GATE_PROFILE
    if three_gate:
        _validate_three_gate_manifest(root, manifest, text, "PUBLISH")
        return _prepare_publication_closeout(root, plan, text, manifest, checkpoint, summary, verification)
    elif checkpoint.get("stage") != "CLOSEOUT":
        raise WorkflowError("Cycle close requires the CLOSEOUT checkpoint")
    if checkpoint.get("open_questions"):
        raise WorkflowError("Cycle close is blocked while owner questions remain open")
    unfinished = [entry["id"] for entry in manifest["slices"] if entry["status"] not in TERMINAL_SLICE_STATES]
    if unfinished:
        raise WorkflowError("Close requires every slice completed or assigned a recorded terminal outcome: " + ", ".join(unfinished))
    if any(not entry.get("outcome") or not entry.get("evidence") for entry in manifest["slices"]):
        raise WorkflowError("Close requires an outcome and evidence record for every roster slice")
    if not summary.strip():
        raise WorkflowError("Close requires a cycle summary")
    if not verification or any(not item.strip() for item in verification):
        raise WorkflowError("Close requires non-empty exact verification results")
    cycle_id = manifest["cycle_id"]
    history = root / ".codex/history" / f"{cycle_id}.md"
    archive = root / ".codex/history/plans" / plan.name
    restored_prepared_closeout = three_gate and history.exists() and plan.is_file() and not archive.exists()
    if archive.exists() or (history.exists() and not restored_prepared_closeout):
        raise WorkflowError("Refusing to overwrite archived cycle records")
    history.parent.mkdir(parents=True, exist_ok=True)
    archive.parent.mkdir(parents=True, exist_ok=True)
    today = _today()
    outcomes = "\n".join(
        f"- **{entry['id']} — {entry['status']}:** {entry['outcome']} Evidence: {', '.join(entry['evidence'])}."
        for entry in manifest["slices"]
    )
    manifest["closeout"] = {
        "closed_on": today,
        "summary": summary.strip(),
        "verification": verification,
        "evidence_directory": f".codex/test-artifacts/{cycle_id}/",
    }
    checkpoint["completed_outputs"] = _append_unique(checkpoint["completed_outputs"], ["Cycle closeout summary and verification archived."])
    checkpoint["evidence"] = _append_unique(checkpoint["evidence"], [f".codex/test-artifacts/{cycle_id}/README.md", str(history.relative_to(root))])
    publication_note = (
        "## Publication state\n\nThis is a prepared three-gate closeout. It does not establish successful publication. "
        "Gate 3 remains unresolved until the approved commit is verified on its approved remote branch. "
        "The portable approval record is the exact commit message and verified Git ancestry.\n\n"
        if three_gate else ""
    )
    history_title = "Prepared closeout" if three_gate else "Cycle"
    history.write_text(
        f"# {history_title} {cycle_id}\n\nDate: {today}\nRoadmap items: {', '.join(entry['id'] for entry in manifest['slices'])}\n\n"
        f"## Outcome\n\n{summary.strip()}\n\n## Slice outcomes\n\n{outcomes}\n\n"
        + publication_note +
        f"## Verification actually performed\n\n" + "\n".join(f"- {item}" for item in verification) +
        f"\n\n## Evidence and limits\n\nCycle evidence: `.codex/test-artifacts/{cycle_id}/`. Archived plan: `.codex/history/plans/{plan.name}`. See the plan for stage checkpoints and exact boundaries.\n",
        encoding="utf-8",
    )
    text = _set_plan_state(text, "CLOSED")
    checkpoint["stage"] = "PUBLISH" if three_gate else "CLOSEOUT"
    checkpoint["prior_cycle_state"] = "ACTIVE"
    save_plan_records(plan, text, manifest, checkpoint)
    plan.replace(archive)
    _write_current(root, "IDLE")
    validate_workflow(root)
    return history, archive


def _cmd_start(args: argparse.Namespace) -> None:
    try:
        start_cycle(ROOT, args.id, args.slice, args.objective, args.workflow_profile)
        print(f"Planned {args.id} with ordered slices: {', '.join(args.slice)}")
    except WorkflowError as exc:
        raise SystemExit(str(exc)) from exc


def _cmd_activate(args: argparse.Namespace) -> None:
    try:
        activate_cycle(ROOT, args.next_read, args.next_action)
        print("Activated " + _read_fields(ROOT / ".codex/current.md")["Cycle ID"])
    except WorkflowError as exc:
        raise SystemExit(str(exc)) from exc


def _cmd_checkpoint(args: argparse.Namespace) -> None:
    try:
        open_questions = [] if args.clear_open_questions else args.open_question
        update_checkpoint(ROOT, args.next_read, args.next_action, args.output, args.gate,
                          args.accepted_board, args.decision, open_questions, args.evidence)
        print("Checkpoint updated")
    except WorkflowError as exc:
        raise SystemExit(str(exc)) from exc


def _cmd_advance(args: argparse.Namespace) -> None:
    try:
        advance_stage(ROOT, args.next_read, args.next_action, args.output, args.gate, args.decision, args.evidence)
        print("Advanced to " + _read_fields(ROOT / ".codex/current.md")["Stage"])
    except WorkflowError as exc:
        raise SystemExit(str(exc)) from exc


def _cmd_finish_slice(args: argparse.Namespace) -> None:
    try:
        finish_slice(ROOT, args.slice, args.status, args.outcome, args.evidence)
        fields = _read_fields(ROOT / ".codex/current.md")
        if fields.get("State") == "ACTIVE":
            _, manifest, _ = load_plan_records(_plan_path(ROOT, fields))
            entry = next(item for item in manifest["slices"] if item["id"] == args.slice)
            if manifest.get("workflow_profile") == THREE_GATE_PROFILE and entry["status"] == "ACTIVE":
                print(f"Recorded the verified outcome for {args.slice}; it remains ACTIVE until Gate 3 publication")
                return
        print(f"Recorded {args.slice} as {args.status}")
    except WorkflowError as exc:
        raise SystemExit(str(exc)) from exc


def _cmd_approve_board(args: argparse.Namespace) -> None:
    try:
        approve_board(ROOT, args.slice, args.kind, args.file, args.approved_by, args.approved_on)
        print(f"Recorded approved {args.kind} board package for {args.slice}")
    except WorkflowError as exc:
        raise SystemExit(str(exc)) from exc


def _cmd_reject_plan(args: argparse.Namespace) -> None:
    try:
        reject_plan(ROOT, args.feedback, args.rejected_by, args.rejected_on)
        print("Recorded Gate 1 rejection; returned to plan revision")
    except WorkflowError as exc:
        raise SystemExit(str(exc)) from exc


def _cmd_reopen_plan(args: argparse.Namespace) -> None:
    try:
        reopen_plan(ROOT, args.reason, args.cycle)
        print("Reopened Gate 1 for plan revision")
    except WorkflowError as exc:
        raise SystemExit(str(exc)) from exc


def _cmd_reopen_execution(args: argparse.Namespace) -> None:
    try:
        reopen_execution(ROOT, args.reason, args.cycle)
        print("Returned to implementation and verification")
    except WorkflowError as exc:
        raise SystemExit(str(exc)) from exc


def _cmd_restore_pending_publication(args: argparse.Namespace) -> None:
    try:
        restore_pending_publication(ROOT, args.cycle, args.reason)
        print("Restored the unpublished cycle to ACTIVE DOCUMENT; Gate 2 approvals are pending re-review")
    except WorkflowError as exc:
        raise SystemExit(str(exc)) from exc


def _cmd_reject_board(args: argparse.Namespace) -> None:
    try:
        reject_board(ROOT, args.cycle, args.slice, args.kind, args.feedback,
                     args.rejected_by, args.rejected_on, args.implementation_defect)
        print("Recorded Gate 2 rejection and owner feedback")
    except WorkflowError as exc:
        raise SystemExit(str(exc)) from exc


def _cmd_approve_plan(args: argparse.Namespace) -> None:
    try:
        approve_plan(ROOT, args.approved_by, args.approved_on)
        print("Recorded Gate 1 plan approval")
    except WorkflowError as exc:
        raise SystemExit(str(exc)) from exc


def _cmd_approve_publication(args: argparse.Namespace) -> None:
    try:
        approve_publication(ROOT, args.cycle, args.message, args.remote, args.branch, args.file,
                            args.approved_by, args.approved_on)
        print("Recorded Gate 3 publication approval")
    except WorkflowError as exc:
        raise SystemExit(str(exc)) from exc


def _cmd_reject_publication(args: argparse.Namespace) -> None:
    try:
        reject_publication(ROOT, args.cycle, args.feedback, args.rejected_by, args.rejected_on)
        print("Recorded Gate 3 rejection; returned to publication preparation")
    except WorkflowError as exc:
        raise SystemExit(str(exc)) from exc


def _cmd_record_publication(args: argparse.Namespace) -> None:
    try:
        record_publication(ROOT, args.cycle, args.result, args.commit, args.push_result)
        print("Recorded publication result: " + args.result)
    except WorkflowError as exc:
        raise SystemExit(str(exc)) from exc


def _cmd_publication_check(args: argparse.Namespace) -> None:
    try:
        validate_workflow(ROOT)
        if args.cycle == "bootstrap":
            publication = _load_publication_record(ROOT, "bootstrap")
            if publication.get("status") not in {"approved", "publication_pending"}:
                raise WorkflowError("Commit/push is blocked until bootstrap Gate 3 approval")
            print(f"Approved target: {publication['remote']} {publication['branch']}")
            print(f"Approved message: {publication['message']}")
            print(f"Approved scope SHA-256: {publication['scope_sha256']}")
            if publication.get("schema") == "git-candidate-v1":
                print(f"Approved base/tree: {publication['base']} {publication['tree']}")
                print("Approved changes: " + json.dumps(publication["changes"], ensure_ascii=False))
                index, message_file = _prepare_publication_index(ROOT, publication)
                print(f"Prepared isolated Git index: {index}")
                print(f"Commit command: GIT_INDEX_FILE='{index}' git commit --file '{message_file}'")
            return
        fields = _read_fields(ROOT / ".codex/current.md")
        active_cycle = fields.get("State") == "ACTIVE" and fields.get("Cycle ID") == args.cycle
        plan = _plan_path(ROOT, fields) if active_cycle else _archived_plan_path(ROOT, args.cycle)
        plan_text = plan.read_text(encoding="utf-8")
        _, manifest, checkpoint = load_plan_records(plan)
        expected_state = "ACTIVE" if active_cycle else "CLOSED"
        if (manifest.get("workflow_profile") != THREE_GATE_PROFILE or checkpoint.get("stage") != "PUBLISH"
                or _record_state(plan_text) != expected_state):
            raise WorkflowError("No active PUBLISH cycle or legacy prepared closeout is ready for the Gate 3 check")
        _validate_three_gate_manifest(ROOT, manifest, plan_text, "PUBLISH")
        publication = _load_publication_record(ROOT, args.cycle)
        if publication.get("status") not in {"approved", "publication_pending"}:
            raise WorkflowError("Commit/push is blocked until Gate 3 approval")
        print(f"Approved target: {publication['remote']} {publication['branch']}")
        print(f"Approved message: {publication['message']}")
        print(f"Approved scope SHA-256: {publication['scope_sha256']}")
        print(f"Approved base/tree: {publication['base']} {publication['tree']}")
        print("Approved changes: " + json.dumps(publication["changes"], ensure_ascii=False))
        index, message_file = _prepare_publication_index(ROOT, publication)
        print(f"Prepared isolated Git index: {index}")
        print(f"Commit command: GIT_INDEX_FILE='{index}' git commit --file '{message_file}'")
    except WorkflowError as exc:
        raise SystemExit(str(exc)) from exc


def _cmd_close(args: argparse.Namespace) -> None:
    try:
        result, archive = close_cycle(ROOT, args.summary, args.verification)
        if _read_fields(ROOT / ".codex/current.md").get("State") == "ACTIVE":
            print(f"Prepared Gate 3 closeout preview: {result.relative_to(ROOT)}; cycle remains ACTIVE")
        else:
            print(f"Closed cycle: {result.relative_to(ROOT)}; plan: {archive.relative_to(ROOT)}")
    except WorkflowError as exc:
        raise SystemExit(str(exc)) from exc


def main() -> None:
    parser = argparse.ArgumentParser(description="Oxygen Time Lab cycle and checkpoint tracker")
    sub = parser.add_subparsers(dest="command", required=True)

    start = sub.add_parser(
        "start",
        help="Create a PLANNED cycle for related, dependency-ordered roadmap slices",
        description=(
            "Create one bounded cycle for related roadmap slices that share an objective. "
            "Repeat --slice in dependency order: the first slice must be the sole eligible NEXT, "
            "later slices must be PLANNED, in-cycle dependencies must come first, and external "
            "dependencies must be resolved before activation. Use separate cycles for unrelated outcomes. "
            "Every slice keeps its own acceptance, exit, authorization, status, and evidence. A shared "
            "board package is allowed only when each covered slice remains independently reviewable; "
            "record its approval and file fingerprints separately on each covered slice entry."
        ),
        epilog=(
            'Example: codex_cycle.py start --id 171-related --slice A.1 --slice A.2 '
            '--objective "One shared bounded objective"'
        ),
    )
    start.add_argument("--id", required=True)
    start.add_argument(
        "--roadmap", "--slice", dest="slice", action="append", required=True,
        help="Roadmap slice ID; repeat for each roster entry in dependency order (alias: --roadmap)",
    )
    start.add_argument("--objective", required=True, help="Shared bounded objective for the related roster")
    start.add_argument("--workflow-profile", choices=("legacy", THREE_GATE_PROFILE), default="legacy",
                       help="Use the three owner-gate lifecycle for a compatible workstream")
    start.set_defaults(func=_cmd_start)

    activate = sub.add_parser("activate", help="Activate after the applicable plan approval gate")
    activate.add_argument("--next-read", action="append")
    activate.add_argument("--next-action")
    activate.set_defaults(func=_cmd_activate)

    checkpoint = sub.add_parser("checkpoint", help="Update the current stage handoff")
    checkpoint.add_argument("--next-read", action="append", required=True)
    checkpoint.add_argument("--next-action", required=True)
    checkpoint.add_argument("--output", action="append")
    checkpoint.add_argument("--gate", action="append")
    checkpoint.add_argument("--accepted-board", action="append")
    checkpoint.add_argument("--decision", action="append")
    checkpoint.add_argument("--open-question", action="append")
    checkpoint.add_argument("--clear-open-questions", action="store_true")
    checkpoint.add_argument("--evidence", action="append")
    checkpoint.set_defaults(func=_cmd_checkpoint)

    advance = sub.add_parser("advance", help="Save a planning-stage output and advance one stage")
    advance.add_argument("--next-read", action="append", required=True)
    advance.add_argument("--next-action", required=True)
    advance.add_argument("--output", action="append")
    advance.add_argument("--gate", action="append")
    advance.add_argument("--decision", action="append")
    advance.add_argument("--evidence", action="append")
    advance.set_defaults(func=_cmd_advance)

    pause = sub.add_parser("pause", help="Pause the same cycle at its saved stage")
    pause.set_defaults(func=lambda _args: _dispatch_simple(pause_cycle, "Paused"))
    resume = sub.add_parser("resume", help="Resume the same cycle at its saved stage")
    resume.set_defaults(func=lambda _args: _dispatch_simple(resume_cycle, "Resumed"))

    finish = sub.add_parser("finish-slice", help="Record a completed or incomplete slice outcome")
    finish.add_argument("--slice", required=True)
    finish.add_argument("--status", choices=sorted(TERMINAL_SLICE_STATES), required=True)
    finish.add_argument("--outcome", required=True)
    finish.add_argument("--evidence", action="append", required=True)
    finish.set_defaults(func=_cmd_finish_slice)

    board = sub.add_parser("approve-board", help="Record approval and fingerprints for a board package")
    board.add_argument("--slice", required=True)
    board.add_argument("--kind", choices=("behavior", "ui_artwork"), required=True)
    board.add_argument("--file", action="append", required=True)
    board.add_argument("--approved-by", required=True)
    board.add_argument("--approved-on", required=True)
    board.set_defaults(func=_cmd_approve_board)

    reject_plan_parser = sub.add_parser("reject-plan", help="Record Gate 1 owner feedback and return a plan to revision")
    reject_plan_parser.add_argument("--feedback", required=True)
    reject_plan_parser.add_argument("--rejected-by", required=True)
    reject_plan_parser.add_argument("--rejected-on", required=True)
    reject_plan_parser.set_defaults(func=_cmd_reject_plan)

    reopen_plan_parser = sub.add_parser("reopen-plan", help="Reopen Gate 1 after a material implementation deviation")
    reopen_plan_parser.add_argument("--reason", required=True, help="Material change requiring a revised plan and renewed approval")
    reopen_plan_parser.add_argument("--cycle", help="Prepared unpublished cycle to restore when current state is IDLE")
    reopen_plan_parser.set_defaults(func=_cmd_reopen_plan)

    reopen_execution_parser = sub.add_parser("reopen-execution", help="Return from documentation/publication to fix an approved-scope implementation defect")
    reopen_execution_parser.add_argument("--reason", required=True, help="Implementation defect found during review")
    reopen_execution_parser.add_argument("--cycle", help="Prepared unpublished cycle to restore when current state is IDLE")
    reopen_execution_parser.set_defaults(func=_cmd_reopen_execution)

    restore_pending_parser = sub.add_parser("restore-pending-publication", help="Restore an unpublished prepared cycle to active DOCUMENT and return Gate 2 for re-review")
    restore_pending_parser.add_argument("--cycle", required=True)
    restore_pending_parser.add_argument("--reason", required=True)
    restore_pending_parser.set_defaults(func=_cmd_restore_pending_publication)

    reject_board_parser = sub.add_parser("reject-board", help="Record Gate 2 feedback and return documentation or implementation for revision")
    reject_board_parser.add_argument("--cycle", required=True, help="Current cycle ID, or bootstrap")
    reject_board_parser.add_argument("--slice", help="Slice ID for a three_gate cycle")
    reject_board_parser.add_argument("--kind", choices=("behavior", "ui_artwork"), required=True)
    reject_board_parser.add_argument("--feedback", required=True)
    reject_board_parser.add_argument("--rejected-by", required=True)
    reject_board_parser.add_argument("--rejected-on", required=True)
    reject_board_parser.add_argument("--implementation-defect", action="store_true", help="Return to implementation and verification before rebuilding boards")
    reject_board_parser.set_defaults(func=_cmd_reject_board)

    plan_approval = sub.add_parser("approve-plan", help="Record explicit Gate 1 approval for a reviewed three_gate plan")
    plan_approval.add_argument("--approved-by", required=True)
    plan_approval.add_argument("--approved-on", required=True)
    plan_approval.set_defaults(func=_cmd_approve_plan)

    reject_publication_parser = sub.add_parser("reject-publication", help="Record Gate 3 feedback and return the exact candidate for revision")
    reject_publication_parser.add_argument("--cycle", required=True, help="Cycle ID, or bootstrap")
    reject_publication_parser.add_argument("--feedback", required=True)
    reject_publication_parser.add_argument("--rejected-by", required=True)
    reject_publication_parser.add_argument("--rejected-on", required=True)
    reject_publication_parser.set_defaults(func=_cmd_reject_publication)

    publication = sub.add_parser("approve-publication", help="Record explicit Gate 3 approval bound to message, files, remote, and branch")
    publication.add_argument("--cycle", required=True)
    publication.add_argument("--message", required=True)
    publication.add_argument("--remote", required=True)
    publication.add_argument("--branch", required=True)
    publication.add_argument("--file", action="append", required=True)
    publication.add_argument("--approved-by", required=True)
    publication.add_argument("--approved-on", required=True)
    publication.set_defaults(func=_cmd_approve_publication)

    record_pub = sub.add_parser("record-publication", help="Record published or publication-pending outcome after Gate 3")
    record_pub.add_argument("--cycle", required=True)
    record_pub.add_argument("--result", choices=("published", "pending"), required=True)
    record_pub.add_argument("--commit", default="")
    record_pub.add_argument("--push-result", default="")
    record_pub.set_defaults(func=_cmd_record_publication)

    pub_check = sub.add_parser("publication-check", help="Verify Gate 3 approval before commit/push")
    pub_check.add_argument("--cycle", required=True)
    pub_check.set_defaults(func=_cmd_publication_check)

    close = sub.add_parser("close", help="Prepare a three-gate closeout preview or close a legacy cycle")
    close.add_argument("--summary", required=True)
    close.add_argument("--verification", action="append", required=True)
    close.set_defaults(func=_cmd_close)

    args = parser.parse_args()
    args.func(args)


def _dispatch_simple(operation: Any, message: str) -> None:
    try:
        operation(ROOT)
        print(message)
    except WorkflowError as exc:
        raise SystemExit(str(exc)) from exc


if __name__ == "__main__":
    main()
