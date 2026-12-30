#!/usr/bin/env python3
"""Build a local, data-only ZIP from an asset-bearing scene-pack manifest."""

import argparse
import hashlib
import json
import math
import os
import re
import stat
import sys
import tempfile
import zipfile
import zlib
from pathlib import Path


ROOT = Path(__file__).resolve().parents[1]
DEFAULT_SOURCE = ROOT / "docs/scene-pack-examples/first-city-canopy-baseline"
MANIFEST_MEMBERS = {
    "packId",
    "manifestVersion",
    "worldDefinitionRef",
    "engineCompatibility",
    "rendererPolicyVersion",
    "requiredCapabilities",
    "assetReferences",
}
ASSET_REFERENCE_MEMBERS = {"refId", "path", "mediaType", "sha256"}
SUPPORTED_CAPABILITY = "first-city.canopy.image-png"
CONTENT_IDENTITY_DOMAIN = b"oxygen-scene-pack-content-v1\0"
V2_VERSION_PAIR = (2, 1)
V3_VERSION_PAIR = (3, 2)
V4_VERSION_PAIR = (4, 3)
V5_VERSION_PAIR = (5, 4)
V3_ROOT_MEMBERS = {
    "packId", "manifestVersion", "worldDefinitionRef", "engineCompatibility",
    "rendererPolicyVersion", "requiredCapabilities", "optionalCapabilities",
    "assetReferences", "canvas", "planes", "receiver",
}
V3_REFERENCE_MEMBERS = {"refId", "path", "mediaType", "sha256"}
V3_PLANE_MEMBERS = {"role", "assetRef"}
V3_RECEIVER_MEMBERS = {"assetRef", "planeRole", "bounds"}
V3_BOUNDS_MEMBERS = {"left", "top", "right", "bottom"}
V3_SKY_MEMBERS = {"skyTintArgb", "horizonTintArgb"}
V3_REQUIRED_CAPABILITIES = {"world.planes.image-png", "world.receiver.mask-png"}
V3_SKY_CAPABILITY = "world.sky.fixed-tint"
V4_EMITTER_ANCHOR_CAPABILITY = "world.fixture.emitter-anchor"
V5_WIND_DEBRIS_CAPABILITY = "world.wind-debris.sprites-png"
V3_PLANE_ROLES = {"Background", "Middleground", "Foreground"}
V3_MAX_MANIFEST_BYTES = 16_384
V3_MAX_JSON_DEPTH = 4
V3_MAX_JSON_TOKENS = 256
V3_MAX_PATH_BYTES = 194
V3_MAX_PATH_SEGMENTS = 3
V3_MAX_PATH_SEGMENT_BYTES = 64
V3_MAX_RESOURCE_BYTES = 2_097_152
V3_MAX_RESOURCE_TOTAL_BYTES = 8_388_608
V3_MAX_ARCHIVE_ENTRIES = 16
V3_MAX_CENTRAL_DIRECTORY_BYTES = 16_384
V3_MAX_LOCAL_AND_EOCD_BYTES = 8_192
V3_MAX_ARCHIVE_BYTES = 8_429_568
V3_CANVAS_MAX_AXIS = 2_048
V3_CANVAS_MAX_PIXELS = 2_097_152


class BuildError(ValueError):
    """A source or output does not satisfy the local builder contract."""


def _unique_object(pairs: list[tuple[str, object]]) -> dict[str, object]:
    result: dict[str, object] = {}
    for key, value in pairs:
        if key in result:
            raise BuildError(f"duplicate JSON object member: {key}")
        result[key] = value
    return result


def _reject_json_constant(value: str) -> None:
    raise BuildError(f"invalid JSON numeric constant: {value}")


def _parse_v2_manifest(raw: bytes) -> dict[str, object]:
    try:
        text = raw.decode("utf-8")
        manifest = json.loads(
            text,
            object_pairs_hook=_unique_object,
            parse_constant=_reject_json_constant,
        )
    except UnicodeDecodeError as exc:
        raise BuildError(f"manifest.json: invalid UTF-8: {exc}") from exc
    except json.JSONDecodeError as exc:
        raise BuildError(f"manifest.json: invalid JSON at line {exc.lineno}, column {exc.colno}: {exc.msg}") from exc
    except BuildError as exc:
        raise BuildError(f"manifest.json: {exc}") from exc

    if not isinstance(manifest, dict):
        raise BuildError("manifest.json: top-level value must be a JSON object")
    if set(manifest) != MANIFEST_MEMBERS:
        missing = sorted(MANIFEST_MEMBERS - set(manifest))
        extra = sorted(set(manifest) - MANIFEST_MEMBERS)
        details = []
        if missing:
            details.append("missing members: " + ", ".join(missing))
        if extra:
            details.append("unsupported members: " + ", ".join(extra))
        raise BuildError("manifest.json: expected exactly seven members (" + "; ".join(details) + ")")

    pack_id = manifest["packId"]
    if not isinstance(pack_id, str) or re.fullmatch(r"[a-z0-9](?:[a-z0-9.-]*[a-z0-9])?", pack_id) is None:
        raise BuildError("manifest.json: packId must follow the lowercase OX-20 identifier grammar")

    if type(manifest["manifestVersion"]) is not int or manifest["manifestVersion"] != 2:
        raise BuildError("manifest.json: manifestVersion must be JSON integer 2")
    if manifest["worldDefinitionRef"] != "first-city" or not isinstance(manifest["worldDefinitionRef"], str):
        raise BuildError("manifest.json: worldDefinitionRef must be the string first-city")
    if type(manifest["engineCompatibility"]) is not int or manifest["engineCompatibility"] != 1:
        raise BuildError("manifest.json: engineCompatibility must be JSON integer 1")
    if type(manifest["rendererPolicyVersion"]) is not int or manifest["rendererPolicyVersion"] != 1:
        raise BuildError("manifest.json: rendererPolicyVersion must be JSON integer 1")

    capabilities = manifest["requiredCapabilities"]
    if not isinstance(capabilities, list) or any(not isinstance(item, str) for item in capabilities):
        raise BuildError("manifest.json: requiredCapabilities must be an array of strings")
    if capabilities != [SUPPORTED_CAPABILITY]:
        raise BuildError("manifest.json: unsupported required capability declaration")

    references = manifest["assetReferences"]
    if not isinstance(references, list) or len(references) != 1:
        raise BuildError("manifest.json: assetReferences must contain exactly one asset reference")
    reference = references[0]
    if not isinstance(reference, dict) or set(reference) != ASSET_REFERENCE_MEMBERS:
        raise BuildError("manifest.json: asset reference must have exactly refId, path, mediaType, and sha256")
    if any(not isinstance(value, str) for value in reference.values()):
        raise BuildError("manifest.json: all asset-reference members must be strings")
    if not reference["refId"].strip():
        raise BuildError("manifest.json: asset refId must be non-empty")
    if reference["mediaType"] != "image/png":
        raise BuildError("manifest.json: unsupported asset mediaType; expected image/png")

    digest = reference["sha256"]
    if re.fullmatch(r"[0-9a-f]{64}", digest) is None:
        raise BuildError("manifest.json: asset sha256 must be lowercase 64-character hexadecimal")

    relative_path = reference["path"]
    if not relative_path or relative_path.startswith("/"):
        raise BuildError("manifest.json: asset path must be a non-empty relative path")
    if "\\" in relative_path:
        raise BuildError("manifest.json: backslashes are not canonical asset path separators")
    if re.match(r"^[A-Za-z]:", relative_path) or re.match(r"^[A-Za-z][A-Za-z0-9+.-]*:", relative_path):
        raise BuildError("manifest.json: drive-form and URI-form asset paths are rejected")
    segments = relative_path.split("/")
    if any(segment in {"", ".", ".."} for segment in segments):
        raise BuildError("manifest.json: asset path contains an empty, dot, or parent segment")
    if relative_path == "manifest.json":
        raise BuildError("manifest.json: asset path cannot replace the manifest")

    return manifest


def _source_files(source_root: Path) -> set[str]:
    files: set[str] = set()

    def visit(directory: Path) -> None:
        try:
            entries = sorted(os.scandir(directory), key=lambda entry: entry.name)
        except OSError as exc:
            raise BuildError(f"{directory}: cannot inspect source directory: {exc}") from exc

        for entry in entries:
            path = Path(entry.path)
            relative = path.relative_to(source_root).as_posix()
            if entry.is_symlink():
                raise BuildError(f"{relative}: symlink source entries are rejected")
            try:
                if entry.is_dir(follow_symlinks=False):
                    visit(path)
                    continue
                if not entry.is_file(follow_symlinks=False):
                    raise BuildError(f"{relative}: source entry must be a regular file or directory")
                mode = entry.stat(follow_symlinks=False).st_mode
            except OSError as exc:
                raise BuildError(f"{relative}: cannot inspect source entry: {exc}") from exc
            if mode & (stat.S_IXUSR | stat.S_IXGRP | stat.S_IXOTH):
                raise BuildError(f"{relative}: executable source files are rejected")
            files.add(relative)

    visit(source_root)
    return files


def _validate_v2_source(source: Path) -> tuple[Path, bytes, bytes, int]:
    if source.is_symlink():
        raise BuildError(f"{source}: source root cannot be a symlink")
    try:
        source_root = source.resolve(strict=True)
    except OSError as exc:
        raise BuildError(f"{source}: source root cannot be resolved: {exc}") from exc
    if not source_root.is_dir():
        raise BuildError(f"{source}: source root must be a directory")

    source_files = _source_files(source_root)
    if "manifest.json" not in source_files:
        raise BuildError(f"{source_root / 'manifest.json'}: required manifest is missing")

    manifest_path = source_root / "manifest.json"
    try:
        manifest_bytes = manifest_path.read_bytes()
    except OSError as exc:
        raise BuildError(f"{manifest_path}: cannot read manifest: {exc}") from exc
    manifest = _parse_v2_manifest(manifest_bytes)
    reference = manifest["assetReferences"][0]
    asset_name = reference["path"]
    asset_path = source_root.joinpath(*asset_name.split("/"))

    cursor = source_root
    for segment in asset_name.split("/"):
        cursor = cursor / segment
        if cursor.is_symlink():
            raise BuildError(f"{asset_name}: symlink asset path entries are rejected")
    try:
        resolved_asset = asset_path.resolve(strict=True)
    except OSError as exc:
        raise BuildError(f"{asset_name}: referenced asset is missing or cannot be resolved: {exc}") from exc
    try:
        resolved_asset.relative_to(source_root)
    except ValueError as exc:
        raise BuildError(f"{asset_name}: resolved asset escapes the source root") from exc
    if not resolved_asset.is_file():
        raise BuildError(f"{asset_name}: referenced asset must be a regular file")
    try:
        asset_bytes = resolved_asset.read_bytes()
    except OSError as exc:
        raise BuildError(f"{asset_name}: cannot read referenced asset: {exc}") from exc

    actual_digest = hashlib.sha256(asset_bytes).hexdigest()
    if actual_digest != reference["sha256"]:
        raise BuildError(f"{asset_name}: SHA-256 does not match the exact asset bytes")

    expected_files = {"manifest.json", asset_name}
    if source_files != expected_files:
        unexpected = sorted(source_files - expected_files)
        missing = sorted(expected_files - source_files)
        details = []
        if unexpected:
            details.append("undeclared files: " + ", ".join(unexpected))
        if missing:
            details.append("missing files: " + ", ".join(missing))
        raise BuildError(f"{source_root}: source inventory must contain only manifest.json and its declared PNG ({'; '.join(details)})")

    return source_root, manifest_bytes, asset_bytes, manifest["manifestVersion"]


def _canonical_content_identity(members: dict[str, bytes]) -> str:
    digest = hashlib.sha256()
    digest.update(CONTENT_IDENTITY_DOMAIN)
    digest.update(len(members).to_bytes(4, "big"))
    for member_path, payload in sorted(members.items(), key=lambda member: member[0].encode("utf-8")):
        path_bytes = member_path.encode("utf-8")
        digest.update(len(path_bytes).to_bytes(4, "big"))
        digest.update(path_bytes)
        digest.update(len(payload).to_bytes(8, "big"))
        digest.update(payload)
    return f"sha256:{digest.hexdigest()}"


def _is_within(path: Path, parent: Path) -> bool:
    try:
        path.relative_to(parent)
        return True
    except ValueError:
        return False


def _count_v3_json_tokens(text: str) -> None:
    """Bound structural/scalar parser work before constructing Python objects."""
    depth = 0
    token_count = 0
    index = 0

    def add_token() -> None:
        nonlocal token_count
        token_count += 1
        if token_count > V3_MAX_JSON_TOKENS:
            raise BuildError(f"manifest.json: JSON token count exceeds {V3_MAX_JSON_TOKENS}")

    while index < len(text):
        character = text[index]
        if character in " \t\r\n":
            index += 1
            continue
        if character == '"':
            add_token()
            index += 1
            while index < len(text):
                current = text[index]
                index += 1
                if current == "\\":
                    if index < len(text):
                        index += 1
                elif current == '"':
                    break
            continue
        if character in "[{":
            add_token()
            depth += 1
            if depth > V3_MAX_JSON_DEPTH:
                raise BuildError(f"manifest.json: JSON nesting exceeds {V3_MAX_JSON_DEPTH} containers")
            index += 1
            continue
        if character in "]}":
            add_token()
            depth -= 1
            if depth < 0:
                raise BuildError("manifest.json: invalid JSON container structure")
            index += 1
            continue
        if character in ",:":
            index += 1
            continue

        add_token()
        index += 1
        while index < len(text) and text[index] not in " \t\r\n,:[]{}":
            index += 1

    if depth != 0:
        raise BuildError("manifest.json: invalid JSON container structure")


def _reject_json_float(value: str) -> None:
    raise BuildError(f"manifest.json: JSON integer fields cannot use decimal or exponent form: {value[:32]}")


def _parse_v3_manifest(raw: bytes) -> dict[str, object]:
    if len(raw) > V3_MAX_MANIFEST_BYTES:
        raise BuildError(f"manifest.json: exceeds the {V3_MAX_MANIFEST_BYTES}-byte v3 limit")
    try:
        text = raw.decode("utf-8")
    except UnicodeDecodeError as exc:
        raise BuildError(f"manifest.json: invalid UTF-8: {exc}") from exc

    _count_v3_json_tokens(text)
    try:
        manifest = json.loads(
            text,
            object_pairs_hook=_unique_object,
            parse_int=int,
            parse_float=_reject_json_float,
            parse_constant=_reject_json_constant,
        )
    except UnicodeDecodeError as exc:
        raise BuildError(f"manifest.json: invalid UTF-8: {exc}") from exc
    except json.JSONDecodeError as exc:
        raise BuildError(f"manifest.json: invalid JSON at line {exc.lineno}, column {exc.colno}: {exc.msg}") from exc
    except (BuildError, ValueError, RecursionError) as exc:
        raise BuildError(f"manifest.json: {exc}") from exc
    if not isinstance(manifest, dict):
        raise BuildError("manifest.json: top-level value must be a JSON object")
    return manifest


def _require_exact_members(value: object, expected: set[str], description: str) -> dict[str, object]:
    if not isinstance(value, dict):
        raise BuildError(f"manifest.json: {description} must be an object")
    actual = set(value)
    if actual != expected:
        missing = sorted(expected - actual)
        extra = sorted(actual - expected)
        details = []
        if missing:
            details.append("missing members: " + ", ".join(missing))
        if extra:
            details.append("unsupported members: " + ", ".join(extra))
        raise BuildError(f"manifest.json: {description} has an invalid closed shape ({'; '.join(details)})")
    return value


def _require_ascii_string(value: object, description: str, minimum: int, maximum: int,
                          pattern: str | None = None) -> str:
    if not isinstance(value, str):
        raise BuildError(f"manifest.json: {description} must be a string")
    try:
        encoded = value.encode("ascii")
    except UnicodeEncodeError as exc:
        raise BuildError(f"manifest.json: {description} must contain ASCII only") from exc
    if not minimum <= len(encoded) <= maximum:
        raise BuildError(f"manifest.json: {description} must be {minimum}–{maximum} ASCII bytes")
    if pattern is not None and re.fullmatch(pattern, value) is None:
        raise BuildError(f"manifest.json: {description} has invalid syntax")
    return value


def _require_v3_integer(value: object, description: str, minimum: int, maximum: int) -> int:
    if type(value) is not int or not minimum <= value <= maximum:
        raise BuildError(f"manifest.json: {description} must be a JSON integer in {minimum}–{maximum}")
    return value


def _parse_v3_manifest_shape(raw: bytes) -> tuple[dict[str, object], list[dict[str, str]], tuple[int, int]]:
    manifest = _parse_v3_manifest(raw)
    version_pair = (manifest.get("manifestVersion"), manifest.get("rendererPolicyVersion"))
    if version_pair not in {V3_VERSION_PAIR, V4_VERSION_PAIR, V5_VERSION_PAIR}:
        raise BuildError("manifest.json: unsupported multi-plane manifest/policy version tuple")
    supports_emitter_anchor = version_pair in {V4_VERSION_PAIR, V5_VERSION_PAIR}
    supports_wind_debris = version_pair == V5_VERSION_PAIR

    optional_value = manifest.get("optionalCapabilities")
    max_optional = 3 if supports_wind_debris else 2 if supports_emitter_anchor else 1
    if not isinstance(optional_value, list) or len(optional_value) > max_optional or any(not isinstance(item, str) for item in optional_value):
        raise BuildError(f"manifest.json: optionalCapabilities must be an array of zero to {max_optional} strings")
    supported_optional = {V3_SKY_CAPABILITY}
    if supports_emitter_anchor:
        supported_optional.add(V4_EMITTER_ANCHOR_CAPABILITY)
    if supports_wind_debris:
        supported_optional.update({V4_EMITTER_ANCHOR_CAPABILITY, V5_WIND_DEBRIS_CAPABILITY})
    if len(set(optional_value)) != len(optional_value) or any(item not in supported_optional for item in optional_value):
        raise BuildError("manifest.json: unsupported or duplicate optional capability declaration")
    has_sky = V3_SKY_CAPABILITY in optional_value
    has_emitter_anchor = V4_EMITTER_ANCHOR_CAPABILITY in optional_value
    has_wind_debris = V5_WIND_DEBRIS_CAPABILITY in optional_value
    expected_root = V3_ROOT_MEMBERS | ({"skyProfile"} if has_sky else set())
    if has_emitter_anchor:
        expected_root.add("emitterAnchors")
    if has_wind_debris:
        expected_root.add("windDebrisSprites")
    manifest = _require_exact_members(manifest, expected_root, "root object")

    _require_ascii_string(manifest["packId"], "packId", 1, 64,
                          r"[a-z0-9](?:[a-z0-9.-]*[a-z0-9])?")
    if manifest["worldDefinitionRef"] != "registered-multi-plane" or not isinstance(manifest["worldDefinitionRef"], str):
        raise BuildError("manifest.json: worldDefinitionRef must be registered-multi-plane")
    if type(manifest["engineCompatibility"]) is not int or manifest["engineCompatibility"] != 1:
        raise BuildError("manifest.json: engineCompatibility must be JSON integer 1")

    required = manifest["requiredCapabilities"]
    if (not isinstance(required, list) or len(required) != len(V3_REQUIRED_CAPABILITIES)
            or any(not isinstance(item, str) for item in required)
            or len(set(required)) != len(required) or set(required) != V3_REQUIRED_CAPABILITIES):
        raise BuildError("manifest.json: requiredCapabilities must name the two registered v3 capabilities exactly once")

    canvas = _require_exact_members(manifest["canvas"], {"width", "height"}, "canvas")
    width = _require_v3_integer(canvas["width"], "canvas.width", 1, V3_CANVAS_MAX_AXIS)
    height = _require_v3_integer(canvas["height"], "canvas.height", 1, V3_CANVAS_MAX_AXIS)
    if width * height > V3_CANVAS_MAX_PIXELS:
        raise BuildError(f"manifest.json: canvas area exceeds {V3_CANVAS_MAX_PIXELS} pixels")

    if has_emitter_anchor:
        anchor_entries = manifest["emitterAnchors"]
        if not isinstance(anchor_entries, list) or len(anchor_entries) != 1:
            raise BuildError("manifest.json: emitterAnchors must contain exactly one registered anchor")
        anchor_entry = _require_exact_members(anchor_entries[0], {"id", "anchor"}, "emitterAnchors[0]")
        _require_ascii_string(anchor_entry["id"], "emitterAnchors[0].id", 1, 64,
                              r"[a-z0-9](?:[a-z0-9._-]*[a-z0-9])?")
        point = _require_exact_members(anchor_entry["anchor"], {"x", "y"}, "emitterAnchors[0].anchor")
        _require_v3_integer(point["x"], "emitterAnchors[0].anchor.x", 0, width - 1)
        _require_v3_integer(point["y"], "emitterAnchors[0].anchor.y", 0, height - 1)

    references_value = manifest["assetReferences"]
    expected_reference_count = 7 if has_wind_debris else 4
    if not isinstance(references_value, list) or len(references_value) != expected_reference_count:
        raise BuildError(f"manifest.json: assetReferences must contain exactly {expected_reference_count} references")
    references: list[dict[str, str]] = []
    ref_ids: set[str] = set()
    paths: set[str] = set()
    for index, value in enumerate(references_value):
        reference = _require_exact_members(value, V3_REFERENCE_MEMBERS, f"assetReferences[{index}]")
        ref_id = _require_ascii_string(reference["refId"], f"assetReferences[{index}].refId", 1, 64,
                                       r"[a-z0-9](?:[a-z0-9._-]*[a-z0-9])?")
        path = _require_ascii_string(reference["path"], f"assetReferences[{index}].path", 1, V3_MAX_PATH_BYTES)
        segments = path.split("/")
        if (len(segments) > V3_MAX_PATH_SEGMENTS or any(
                segment in {"", ".", ".."}
                or re.fullmatch(r"[A-Za-z0-9._-]{1,64}", segment) is None
                for segment in segments)):
            raise BuildError(f"manifest.json: assetReferences[{index}].path is not a canonical relative path")
        if path == "manifest.json":
            raise BuildError("manifest.json: asset path cannot replace the root manifest")
        if reference["mediaType"] != "image/png" or not isinstance(reference["mediaType"], str):
            raise BuildError(f"manifest.json: assetReferences[{index}].mediaType must be image/png")
        digest = reference["sha256"]
        if not isinstance(digest, str) or re.fullmatch(r"[0-9a-f]{64}", digest) is None:
            raise BuildError(f"manifest.json: assetReferences[{index}].sha256 must be lowercase SHA-256")
        if ref_id in ref_ids or path in paths:
            raise BuildError("manifest.json: asset reference IDs and paths must be unique")
        ref_ids.add(ref_id)
        paths.add(path)
        references.append({"refId": ref_id, "path": path, "mediaType": "image/png", "sha256": digest})

    planes_value = manifest["planes"]
    if not isinstance(planes_value, list) or len(planes_value) != 3:
        raise BuildError("manifest.json: planes must contain exactly three plane bindings")
    roles: set[str] = set()
    used_refs: list[str] = []
    for index, value in enumerate(planes_value):
        plane = _require_exact_members(value, V3_PLANE_MEMBERS, f"planes[{index}]")
        role = plane["role"]
        asset_ref = plane["assetRef"]
        if not isinstance(role, str) or role not in V3_PLANE_ROLES:
            raise BuildError(f"manifest.json: planes[{index}].role is unsupported")
        if not isinstance(asset_ref, str) or asset_ref not in ref_ids:
            raise BuildError(f"manifest.json: planes[{index}].assetRef is unresolved")
        if role in roles:
            raise BuildError("manifest.json: each plane role must be declared exactly once")
        roles.add(role)
        used_refs.append(asset_ref)
    if roles != V3_PLANE_ROLES:
        raise BuildError("manifest.json: Background, Middleground, and Foreground roles are required")

    receiver = _require_exact_members(manifest["receiver"], V3_RECEIVER_MEMBERS, "receiver")
    receiver_ref = receiver["assetRef"]
    if not isinstance(receiver_ref, str) or receiver_ref not in ref_ids:
        raise BuildError("manifest.json: receiver.assetRef is unresolved")
    if receiver["planeRole"] != "Foreground" or not isinstance(receiver["planeRole"], str):
        raise BuildError("manifest.json: receiver.planeRole must be Foreground")
    bounds = _require_exact_members(receiver["bounds"], V3_BOUNDS_MEMBERS, "receiver.bounds")
    left = _require_v3_integer(bounds["left"], "receiver.bounds.left", 0, width)
    top = _require_v3_integer(bounds["top"], "receiver.bounds.top", 0, height)
    right = _require_v3_integer(bounds["right"], "receiver.bounds.right", 0, width)
    bottom = _require_v3_integer(bounds["bottom"], "receiver.bounds.bottom", 0, height)
    if not left < right or not top < bottom:
        raise BuildError("manifest.json: receiver.bounds must be non-empty and within canvas")
    used_refs.append(receiver_ref)
    if len(used_refs) != len(set(used_refs)) or len(used_refs) != 4 or not set(used_refs) <= ref_ids:
        raise BuildError("manifest.json: four base asset references must be used exactly once")

    if has_sky:
        sky = _require_exact_members(manifest["skyProfile"], V3_SKY_MEMBERS, "skyProfile")
        if type(sky["skyTintArgb"]) is not int or sky["skyTintArgb"] != 1_715_299_214:
            raise BuildError("manifest.json: skyProfile.skyTintArgb is not the registered fixed tint")
        if type(sky["horizonTintArgb"]) is not int or sky["horizonTintArgb"] != 1_724_023_656:
            raise BuildError("manifest.json: skyProfile.horizonTintArgb is not the registered fixed tint")

    if has_wind_debris:
        sprites = manifest["windDebrisSprites"]
        if not isinstance(sprites, list) or len(sprites) != 3:
            raise BuildError("manifest.json: windDebrisSprites must contain exactly three registered sprites")
        expected_sprites = [
            ("park-wind-leaf-single", "wind-debris-leaf-single"),
            ("park-wind-leaf-cluster", "wind-debris-leaf-cluster"),
            ("park-wind-dust-wisp", "wind-debris-dust-wisp"),
        ]
        sprite_ids: set[str] = set()
        sprite_refs: set[str] = set()
        for index, (value, expected) in enumerate(zip(sprites, expected_sprites)):
            sprite = _require_exact_members(
                value, {"id", "assetRef"}, f"windDebrisSprites[{index}]"
            )
            if (sprite["id"], sprite["assetRef"]) != expected:
                raise BuildError(f"manifest.json: windDebrisSprites[{index}] does not match its registered ID and ref")
            if sprite["assetRef"] not in ref_ids or sprite["id"] in sprite_ids or sprite["assetRef"] in sprite_refs:
                raise BuildError(f"manifest.json: windDebrisSprites[{index}] is duplicate or unresolved")
            sprite_ids.add(sprite["id"])
            sprite_refs.add(sprite["assetRef"])
        if set(used_refs) | sprite_refs != ref_ids:
            raise BuildError("manifest.json: all base and wind-debris references must be used exactly once")
    elif set(used_refs) != ref_ids:
        raise BuildError("manifest.json: every asset reference must be used exactly once")

    return manifest, references, (width, height)


def _resolve_v3_source_root(source: Path) -> Path:
    source = source.expanduser()
    try:
        source_stat = source.lstat()
    except OSError as exc:
        raise BuildError(f"{source}: source root cannot be inspected: {exc}") from exc
    if stat.S_ISLNK(source_stat.st_mode):
        raise BuildError(f"{source}: source root cannot be a symlink")
    if not stat.S_ISDIR(source_stat.st_mode):
        raise BuildError(f"{source}: source root must be a directory")
    try:
        return source.resolve(strict=True)
    except OSError as exc:
        raise BuildError(f"{source}: source root cannot be resolved: {exc}") from exc


def _check_regular_non_executable(path: Path, label: str) -> os.stat_result:
    try:
        result = path.lstat()
    except OSError as exc:
        raise BuildError(f"{label}: cannot inspect source file: {exc}") from exc
    if not stat.S_ISREG(result.st_mode):
        raise BuildError(f"{label}: source entry must be a regular file")
    if result.st_mode & (stat.S_IXUSR | stat.S_IXGRP | stat.S_IXOTH):
        raise BuildError(f"{label}: executable source files are rejected")
    return result


def _read_regular_file(path: Path, limit: int | None, label: str) -> bytes:
    before = _check_regular_non_executable(path, label)
    if limit is not None and before.st_size > limit:
        raise BuildError(f"{label}: exceeds the {limit}-byte limit")
    flags = os.O_RDONLY | getattr(os, "O_NOFOLLOW", 0)
    try:
        descriptor = os.open(path, flags)
    except OSError as exc:
        raise BuildError(f"{label}: cannot open source file: {exc}") from exc
    try:
        opened = os.fstat(descriptor)
        if not stat.S_ISREG(opened.st_mode) or opened.st_mode & (stat.S_IXUSR | stat.S_IXGRP | stat.S_IXOTH):
            raise BuildError(f"{label}: source file changed type or mode while opening")
        if limit is not None and opened.st_size > limit:
            raise BuildError(f"{label}: exceeds the {limit}-byte limit")
        with os.fdopen(descriptor, "rb", closefd=True) as stream:
            descriptor = -1
            data = stream.read(None if limit is None else limit + 1)
        if limit is not None and len(data) > limit:
            raise BuildError(f"{label}: exceeds the {limit}-byte limit")
        if len(data) != opened.st_size:
            raise BuildError(f"{label}: source file changed while being read")
        return data
    except OSError as exc:
        raise BuildError(f"{label}: cannot read source file: {exc}") from exc
    finally:
        if descriptor >= 0:
            os.close(descriptor)


def _bounded_source_label(relative: str) -> str:
    return relative if len(relative) <= 220 else relative[:217] + "..."


def _validate_v3_source_inventory(source_root: Path, expected_files: set[str]) -> None:
    expected_directories: set[str] = set()
    for member in expected_files:
        segments = member.split("/")[:-1]
        for index in range(1, len(segments) + 1):
            expected_directories.add("/".join(segments[:index]))
    if len(expected_files) > 8 or len(expected_directories) > 8:
        raise BuildError("manifest.json: declared source inventory exceeds the v3/v4/v5 filesystem-node budget")

    visited_files: set[str] = set()
    visited_directories: set[str] = set()

    def visit(directory: Path, relative_directory: str) -> None:
        try:
            with os.scandir(directory) as entries:
                for entry in entries:
                    relative = f"{relative_directory}/{entry.name}" if relative_directory else entry.name
                    label = _bounded_source_label(relative)
                    if relative not in expected_files and relative not in expected_directories:
                        raise BuildError(f"{label}: undeclared source entry is rejected")
                    try:
                        if entry.is_symlink():
                            raise BuildError(f"{label}: symlink source entries are rejected")
                        entry_stat = entry.stat(follow_symlinks=False)
                    except OSError as exc:
                        raise BuildError(f"{label}: cannot inspect source entry: {exc}") from exc
                    if relative in expected_directories:
                        if not stat.S_ISDIR(entry_stat.st_mode):
                            raise BuildError(f"{label}: expected a regular directory")
                        visited_directories.add(relative)
                        if len(visited_directories) > 8:
                            raise BuildError(f"{label}: source directory count exceeds the v3 limit of 8")
                        visit(Path(entry.path), relative)
                        continue
                    if not stat.S_ISREG(entry_stat.st_mode):
                        raise BuildError(f"{label}: source entry must be a regular file")
                    if entry_stat.st_mode & (stat.S_IXUSR | stat.S_IXGRP | stat.S_IXOTH):
                        raise BuildError(f"{label}: executable source files are rejected")
                    visited_files.add(relative)
                    if len(visited_files) > 8:
                        raise BuildError(f"{label}: source file count exceeds the multi-plane limit of 8")
        except BuildError:
            raise
        except OSError as exc:
            label = relative_directory or str(source_root)
            raise BuildError(f"{_bounded_source_label(label)}: cannot inspect source directory: {exc}") from exc

    visit(source_root, "")
    missing_files = expected_files - visited_files
    missing_directories = expected_directories - visited_directories
    if missing_files or missing_directories:
        missing = sorted(missing_files | missing_directories)
        raise BuildError(f"{source_root}: missing declared source entry: {_bounded_source_label(missing[0])}")


def _validate_png_container(
    raw: bytes,
    expected_canvas: tuple[int, int] | None,
    relative_path: str,
    require_transparent_rgba: bool = False,
) -> None:
    label = _bounded_source_label(relative_path)
    signature = b"\x89PNG\r\n\x1a\n"
    if not raw.startswith(signature):
        raise BuildError(f"{label}: invalid PNG signature")
    position = len(signature)
    chunk_index = 0
    seen_ihdr = False
    seen_plte = False
    seen_idat = False
    ended_idat = False
    seen_iend = False
    idat_parts: list[bytes] = []
    bit_depth = -1
    color_type = -1
    interlace = -1
    width = height = bit_depth = color_type = 0
    known_critical = {b"IHDR", b"PLTE", b"IDAT", b"IEND"}

    while position < len(raw):
        if len(raw) - position < 12:
            raise BuildError(f"{label}: truncated PNG chunk framing")
        length = int.from_bytes(raw[position:position + 4], "big")
        chunk_type = raw[position + 4:position + 8]
        data_start = position + 8
        data_end = data_start + length
        chunk_end = data_end + 4
        if chunk_end > len(raw):
            raise BuildError(f"{label}: PNG chunk length exceeds the bounded file")
        if any(not (65 <= value <= 90 or 97 <= value <= 122) for value in chunk_type):
            raise BuildError(f"{label}: PNG chunk type must contain four ASCII letters")
        if chunk_type[2] & 0x20:
            raise BuildError(f"{label}: PNG chunk type uses a lowercase reserved bit")
        chunk_data = raw[data_start:data_end]
        stored_crc = int.from_bytes(raw[data_end:chunk_end], "big")
        actual_crc = zlib.crc32(chunk_type + chunk_data) & 0xFFFFFFFF
        if stored_crc != actual_crc:
            raise BuildError(f"{label}: PNG {chunk_type.decode('ascii')} chunk CRC mismatch")
        if chunk_index == 0 and chunk_type != b"IHDR":
            raise BuildError(f"{label}: PNG IHDR must be the first chunk")
        if chunk_type == b"IHDR":
            if seen_ihdr or chunk_index != 0 or length != 13:
                raise BuildError(f"{label}: PNG must contain one 13-byte IHDR as its first chunk")
            width = int.from_bytes(chunk_data[0:4], "big")
            height = int.from_bytes(chunk_data[4:8], "big")
            bit_depth = chunk_data[8]
            color_type = chunk_data[9]
            compression = chunk_data[10]
            filter_method = chunk_data[11]
            interlace = chunk_data[12]
            legal_depths = {
                0: {1, 2, 4, 8, 16}, 2: {8, 16}, 3: {1, 2, 4, 8},
                4: {8, 16}, 6: {8, 16},
            }
            if width == 0 or height == 0 or color_type not in legal_depths or bit_depth not in legal_depths[color_type]:
                raise BuildError(f"{label}: PNG IHDR dimensions, color type, or bit depth are invalid")
            if compression != 0 or filter_method != 0 or interlace not in {0, 1}:
                raise BuildError(f"{label}: PNG IHDR methods are unsupported")
            if (width > V3_CANVAS_MAX_AXIS or height > V3_CANVAS_MAX_AXIS or
                    width * height > V3_CANVAS_MAX_PIXELS):
                raise BuildError(f"{label}: PNG dimensions exceed the registered resource limits")
            if expected_canvas is not None and (width, height) != expected_canvas:
                raise BuildError(f"{label}: PNG IHDR grid does not match the declared canvas")
            seen_ihdr = True
        elif chunk_type == b"PLTE":
            if not seen_ihdr or seen_plte or seen_idat or not 3 <= length <= 768 or length % 3 != 0:
                raise BuildError(f"{label}: PNG PLTE placement or length is invalid")
            if color_type in {0, 4}:
                raise BuildError(f"{label}: PNG PLTE is forbidden for this color type")
            entries = length // 3
            if color_type == 3 and entries > (1 << bit_depth):
                raise BuildError(f"{label}: PNG PLTE has too many entries for its bit depth")
            seen_plte = True
        elif chunk_type == b"IDAT":
            if not seen_ihdr or ended_idat:
                raise BuildError(f"{label}: PNG IDAT chunks must be consecutive after IHDR")
            if color_type == 3 and not seen_plte:
                raise BuildError(f"{label}: indexed-color PNG requires PLTE before IDAT")
            seen_idat = True
            idat_parts.append(chunk_data)
        elif chunk_type == b"IEND":
            if length != 0 or not seen_idat:
                raise BuildError(f"{label}: PNG IEND must be empty and follow IDAT")
            seen_iend = True
            position = chunk_end
            if position != len(raw):
                raise BuildError(f"{label}: bytes follow PNG IEND")
            break
        else:
            if chunk_type[0] & 0x20 == 0 and chunk_type not in known_critical:
                raise BuildError(f"{label}: unsupported critical PNG chunk {chunk_type.decode('ascii')}")
            if seen_idat and chunk_type != b"IDAT":
                ended_idat = True
            if chunk_type == b"PLTE":
                raise BuildError(f"{label}: PNG PLTE placement is invalid")
        if seen_idat and chunk_type != b"IDAT" and chunk_type != b"IEND":
            ended_idat = True
        position = chunk_end
        chunk_index += 1

    if not seen_ihdr or not seen_idat or not seen_iend:
        raise BuildError(f"{label}: PNG must contain IHDR, one or more IDAT chunks, and final IEND")
    if require_transparent_rgba:
        if color_type != 6 or bit_depth != 8 or interlace != 0:
            raise BuildError(f"{label}: wind-debris sprite must be a non-interlaced 8-bit RGBA PNG")
        try:
            decoded = zlib.decompress(b"".join(idat_parts))
        except zlib.error as exc:
            raise BuildError(f"{label}: PNG image data cannot be decompressed: {exc}") from exc
        row_bytes = width * 4
        if len(decoded) != height * (row_bytes + 1):
            raise BuildError(f"{label}: PNG image data size does not match its RGBA dimensions")
        previous = bytearray(row_bytes)
        has_transparent = False
        cursor = 0
        for _ in range(height):
            filter_type = decoded[cursor]
            cursor += 1
            filtered = decoded[cursor:cursor + row_bytes]
            cursor += row_bytes
            current = bytearray(row_bytes)
            if filter_type > 4:
                raise BuildError(f"{label}: PNG uses an invalid scanline filter")
            for index, value in enumerate(filtered):
                left = current[index - 4] if index >= 4 else 0
                up = previous[index]
                upper_left = previous[index - 4] if index >= 4 else 0
                if filter_type == 0:
                    predictor = 0
                elif filter_type == 1:
                    predictor = left
                elif filter_type == 2:
                    predictor = up
                elif filter_type == 3:
                    predictor = (left + up) // 2
                else:
                    estimate = left + up - upper_left
                    distances = (abs(estimate - left), abs(estimate - up), abs(estimate - upper_left))
                    predictor = left if distances[0] <= distances[1] and distances[0] <= distances[2] else (
                        up if distances[1] <= distances[2] else upper_left
                    )
                current[index] = (value + predictor) & 0xff
            if any(current[index] == 0 for index in range(3, row_bytes, 4)):
                has_transparent = True
            previous = current
        if not has_transparent:
            raise BuildError(f"{label}: wind-debris sprite must contain at least one fully transparent pixel")


def _validate_v3_source(source: Path, manifest_bytes: bytes) -> tuple[Path, bytes, dict[str, bytes], int]:
    source_root = _resolve_v3_source_root(source)
    manifest_path = source_root / "manifest.json"
    _check_regular_non_executable(manifest_path, "manifest.json")
    # Dispatch already read this manifest through the same bounded path. Recheck the
    # limit here so this routine remains safe when called independently.
    if len(manifest_bytes) > V3_MAX_MANIFEST_BYTES:
        raise BuildError(f"manifest.json: exceeds the {V3_MAX_MANIFEST_BYTES}-byte v3 limit")
    manifest, references, canvas = _parse_v3_manifest_shape(manifest_bytes)
    on_disk_manifest = _read_regular_file(manifest_path, V3_MAX_MANIFEST_BYTES, "manifest.json")
    if on_disk_manifest != manifest_bytes:
        raise BuildError("manifest.json: source changed after version dispatch")
    expected_files = {"manifest.json", *(reference["path"] for reference in references)}
    _validate_v3_source_inventory(source_root, expected_files)

    members: dict[str, bytes] = {"manifest.json": manifest_bytes}
    sprites_by_reference = {
        sprite["assetRef"]: sprite for sprite in manifest.get("windDebrisSprites", [])
    }
    aggregate_bytes = 0
    for reference in references:
        path = reference["path"]
        asset_path = source_root.joinpath(*path.split("/"))
        payload = _read_regular_file(asset_path, V3_MAX_RESOURCE_BYTES, path)
        aggregate_bytes += len(payload)
        if aggregate_bytes > V3_MAX_RESOURCE_TOTAL_BYTES:
            raise BuildError(f"{path}: aggregate PNG bytes exceed the {V3_MAX_RESOURCE_TOTAL_BYTES}-byte v3 limit")
        actual_digest = hashlib.sha256(payload).hexdigest()
        if actual_digest != reference["sha256"]:
            raise BuildError(f"{path}: SHA-256 does not match the exact asset bytes")
        sprite = sprites_by_reference.get(reference["refId"])
        expected_grid = canvas if sprite is None else None
        _validate_png_container(payload, expected_grid, path, require_transparent_rgba=sprite is not None)
        members[path] = payload
    return source_root, manifest_bytes, members, manifest["manifestVersion"]


def _peek_oversized_manifest_pair(path: Path) -> tuple[int | None, int | None] | None:
    """Read only enough of an oversized manifest to preserve the legacy v2 route."""
    descriptor = -1
    try:
        descriptor = os.open(path, os.O_RDONLY | getattr(os, "O_NOFOLLOW", 0))
        with os.fdopen(descriptor, "rb", closefd=True) as stream:
            descriptor = -1
            lookahead: bytes | None = None

            def take() -> bytes:
                nonlocal lookahead
                if lookahead is not None:
                    result = lookahead
                    lookahead = None
                    return result
                return stream.read(1)

            def peek() -> bytes:
                nonlocal lookahead
                if lookahead is None:
                    lookahead = stream.read(1)
                return lookahead

            def whitespace() -> None:
                while peek() in {b" ", b"\t", b"\r", b"\n"}:
                    take()

            def string_token(save: bool) -> bytes | None:
                if take() != b'"':
                    return None
                raw = bytearray(b'"') if save else None
                escaped = False
                too_long = False
                while True:
                    current = take()
                    if not current:
                        return None
                    if raw is not None:
                        if len(raw) < 1_024:
                            raw.extend(current)
                        else:
                            too_long = True
                    if escaped:
                        escaped = False
                    elif current == b"\\":
                        escaped = True
                    elif current == b'"':
                        break
                return None if raw is None or too_long else bytes(raw)

            def skip_value(capture_scalar: bool) -> bytes | None | bool:
                whitespace()
                first = peek()
                if not first:
                    return False
                if first == b'"':
                    token = string_token(capture_scalar)
                    return token if capture_scalar else True
                if first in {b"{", b"["}:
                    opening = take()
                    closings = [b"}" if opening == b"{" else b"]"]
                    while closings:
                        current = take()
                        if not current:
                            return False
                        if current == b'"':
                            if string_token(False) is False:
                                return False
                        elif current == b"{":
                            closings.append(b"}")
                        elif current == b"[":
                            closings.append(b"]")
                        elif current in {b"}", b"]"}:
                            if current != closings[-1]:
                                return False
                            closings.pop()
                    return True
                raw = bytearray() if capture_scalar else None
                too_long = False
                while True:
                    current = peek()
                    if not current or current in {b" ", b"\t", b"\r", b"\n", b",", b"}", b"]"}:
                        break
                    current = take()
                    if raw is not None:
                        if len(raw) < 64:
                            raw.extend(current)
                        else:
                            too_long = True
                if raw is None:
                    return True
                return None if too_long else bytes(raw)

            whitespace()
            if take() != b"{":
                return None
            values: dict[str, int | None] = {}
            while True:
                whitespace()
                if peek() == b"}":
                    take()
                    break
                key_bytes = string_token(True)
                if key_bytes is None:
                    return None
                try:
                    key = json.loads(key_bytes.decode("utf-8"))
                except (UnicodeDecodeError, json.JSONDecodeError):
                    return None
                whitespace()
                if take() != b":":
                    return None
                if key in {"manifestVersion", "rendererPolicyVersion"}:
                    raw_value = skip_value(True)
                    if isinstance(raw_value, bytes) and re.fullmatch(rb"-?(?:0|[1-9][0-9]*)", raw_value):
                        try:
                            values[key] = int(raw_value)
                        except ValueError:
                            values[key] = None
                    else:
                        values[key] = None
                else:
                    if skip_value(False) is False:
                        return None
                # Once a top-level v2 signature is known, hand the remaining
                # bytes to the legacy parser so its syntax and field errors win.
                if (values.get("manifestVersion") == V2_VERSION_PAIR[0]
                        or values.get("rendererPolicyVersion") == V2_VERSION_PAIR[1]):
                    return values.get("manifestVersion"), values.get("rendererPolicyVersion")
                if len(values) == 2:
                    return values.get("manifestVersion"), values.get("rendererPolicyVersion")
                whitespace()
                separator = take()
                if separator == b"}":
                    break
                if separator != b",":
                    return None
            return values.get("manifestVersion"), values.get("rendererPolicyVersion")
    except OSError:
        return None
    finally:
        if descriptor >= 0:
            os.close(descriptor)


def _parse_dispatch_pair(raw: bytes) -> tuple[int | None, int | None]:
    try:
        text = raw.decode("utf-8")
        manifest = json.loads(
            text,
            object_pairs_hook=_unique_object,
            parse_constant=_reject_json_constant,
        )
    except UnicodeDecodeError as exc:
        raise BuildError(f"manifest.json: invalid UTF-8: {exc}") from exc
    except json.JSONDecodeError as exc:
        raise BuildError(f"manifest.json: invalid JSON at line {exc.lineno}, column {exc.colno}: {exc.msg}") from exc
    except (BuildError, ValueError, RecursionError) as exc:
        raise BuildError(f"manifest.json: {exc}") from exc
    if not isinstance(manifest, dict):
        raise BuildError("manifest.json: top-level value must be a JSON object")
    version = manifest.get("manifestVersion")
    policy = manifest.get("rendererPolicyVersion")
    return (version if type(version) is int else None, policy if type(policy) is int else None)


def _dispatch_source(source: Path) -> tuple[Path, tuple[int | None, int | None], bytes | None]:
    source_root = _resolve_v3_source_root(source)
    manifest_path = source_root / "manifest.json"
    file_stat = _check_regular_non_executable(manifest_path, "manifest.json")
    if file_stat.st_size <= V3_MAX_MANIFEST_BYTES:
        raw = _read_regular_file(manifest_path, V3_MAX_MANIFEST_BYTES, "manifest.json")
        return source_root, _parse_dispatch_pair(raw), raw

    pair = _peek_oversized_manifest_pair(manifest_path)
    # Preserve the established v2 validator's field-specific rejection behavior
    # for inputs shaped like v2, including mismatched version/policy values.
    if pair is not None and (pair[0] == V2_VERSION_PAIR[0] or pair[1] == V2_VERSION_PAIR[1]):
        return source_root, pair, None
    if pair is not None and (pair[0] == V3_VERSION_PAIR[0] or pair[1] == V3_VERSION_PAIR[1]):
        raise BuildError(f"manifest.json: exceeds the {V3_MAX_MANIFEST_BYTES}-byte v3 limit")
    if pair is not None and (pair[0] in {V4_VERSION_PAIR[0], V5_VERSION_PAIR[0]} or
                             pair[1] in {V4_VERSION_PAIR[1], V5_VERSION_PAIR[1]}):
        version = "v5" if pair[0] == V5_VERSION_PAIR[0] or pair[1] == V5_VERSION_PAIR[1] else "v4"
        raise BuildError(f"manifest.json: exceeds the {V3_MAX_MANIFEST_BYTES}-byte {version} limit")
    raise BuildError("manifest.json: unsupported or invalid manifest/policy version tuple")


def _build_v2_archive(payload_members: dict[str, bytes], output_path: Path) -> None:
    try:
        output_path.parent.mkdir(parents=True, exist_ok=True)
    except OSError as exc:
        raise BuildError(f"{output_path.parent}: cannot create output directory: {exc}") from exc
    temporary_path: Path | None = None
    try:
        with tempfile.NamedTemporaryFile(
            mode="wb", prefix=output_path.name + ".", suffix=".tmp", dir=output_path.parent, delete=False
        ) as temporary_file:
            temporary_path = Path(temporary_file.name)
        with zipfile.ZipFile(temporary_path, "w", compression=zipfile.ZIP_STORED) as archive:
            for name, payload in payload_members.items():
                entry = zipfile.ZipInfo(name)
                entry.compress_type = zipfile.ZIP_STORED
                entry.create_system = 3
                entry.external_attr = (stat.S_IFREG | 0o644) << 16
                archive.writestr(entry, payload)
        os.replace(temporary_path, output_path)
        temporary_path = None
    except OSError as exc:
        raise BuildError(f"{output_path}: cannot write pack artifact: {exc}") from exc
    finally:
        if temporary_path is not None:
            try:
                temporary_path.unlink(missing_ok=True)
            except OSError:
                pass


def _build_v3_archive(payload_members: dict[str, bytes], output_path: Path, expected_member_count: int = 5) -> None:
    names = sorted(payload_members, key=lambda name: name.encode("utf-8"))
    if len(names) != expected_member_count or len(names) > V3_MAX_ARCHIVE_ENTRIES:
        raise BuildError("manifest.json: multi-plane archive member count does not match its exact resource declarations")
    manifest_bytes = len(payload_members.get("manifest.json", b""))
    resource_bytes = sum(len(payload_members[name]) for name in names if name != "manifest.json")
    if manifest_bytes > V3_MAX_MANIFEST_BYTES:
        raise BuildError(f"manifest.json: exceeds the {V3_MAX_MANIFEST_BYTES}-byte v3 limit")
    if resource_bytes > V3_MAX_RESOURCE_TOTAL_BYTES:
        raise BuildError(f"v3 resource aggregate exceeds the {V3_MAX_RESOURCE_TOTAL_BYTES}-byte limit")

    central_directory_bytes = 0
    local_and_eocd_bytes = 22
    for name in names:
        name_size = len(name.encode("utf-8"))
        central_directory_bytes += 46 + name_size
        local_and_eocd_bytes += 30 + name_size
    if central_directory_bytes > V3_MAX_CENTRAL_DIRECTORY_BYTES:
        raise BuildError("v3 ZIP central directory exceeds the 16,384-byte limit")
    if local_and_eocd_bytes > V3_MAX_LOCAL_AND_EOCD_BYTES:
        raise BuildError("v3 ZIP local headers and EOCD exceed the 8,192-byte reserve")
    expected_archive_size = sum(len(payload_members[name]) for name in names) + central_directory_bytes + local_and_eocd_bytes
    if expected_archive_size > V3_MAX_ARCHIVE_BYTES:
        raise BuildError(f"v3 ZIP exceeds the {V3_MAX_ARCHIVE_BYTES}-byte archive limit")

    try:
        output_path.parent.mkdir(parents=True, exist_ok=True)
    except OSError as exc:
        raise BuildError(f"{output_path.parent}: cannot create output directory: {exc}") from exc
    temporary_path: Path | None = None
    try:
        with tempfile.NamedTemporaryFile(
            mode="wb", prefix=output_path.name + ".", suffix=".tmp", dir=output_path.parent, delete=False
        ) as temporary_file:
            temporary_path = Path(temporary_file.name)
        with zipfile.ZipFile(
            temporary_path, "w", compression=zipfile.ZIP_STORED, allowZip64=False
        ) as archive:
            archive.comment = b""
            for name in names:
                entry = zipfile.ZipInfo(name, date_time=(1980, 1, 1, 0, 0, 0))
                entry.compress_type = zipfile.ZIP_STORED
                entry.create_system = 3
                entry.create_version = 20
                entry.extract_version = 20
                entry.flag_bits = 0
                entry.internal_attr = 0
                entry.external_attr = (stat.S_IFREG | 0o644) << 16
                entry.extra = b""
                entry.comment = b""
                archive.writestr(entry, payload_members[name])
        actual_size = temporary_path.stat().st_size
        if actual_size != expected_archive_size or actual_size > V3_MAX_ARCHIVE_BYTES:
            raise BuildError("v3 ZIP output does not match the bounded classic stored profile")
        with zipfile.ZipFile(temporary_path, "r") as archive:
            if archive.comment or archive.namelist() != names:
                raise BuildError("v3 ZIP output has an unexpected comment or member order")
            for entry in archive.infolist():
                if (entry.compress_type != zipfile.ZIP_STORED
                        or entry.date_time != (1980, 1, 1, 0, 0, 0)
                        or entry.create_system != 3
                        or entry.create_version != 20
                        or entry.extract_version != 20
                        or entry.flag_bits != 0
                        or entry.internal_attr != 0
                        or entry.external_attr != (stat.S_IFREG | 0o644) << 16
                        or entry.extra or entry.comment):
                    raise BuildError(f"{entry.filename}: v3 ZIP member metadata is not canonical")
                if archive.read(entry.filename) != payload_members[entry.filename]:
                    raise BuildError(f"{entry.filename}: v3 ZIP payload bytes changed during writing")
        os.replace(temporary_path, output_path)
        temporary_path = None
    except BuildError:
        raise
    except (OSError, zipfile.BadZipFile, zipfile.LargeZipFile) as exc:
        raise BuildError(f"{output_path}: cannot write pack artifact: {exc}") from exc
    finally:
        if temporary_path is not None:
            try:
                temporary_path.unlink(missing_ok=True)
            except OSError:
                pass


def build_pack(source: Path, output: Path) -> tuple[Path, int, str]:
    source_root, version_pair, dispatched_manifest = _dispatch_source(source)
    output_path = output.expanduser().resolve(strict=False)
    if _is_within(output_path, source_root):
        raise BuildError(f"{output_path}: output must be outside the source root")

    # Route v2-shaped inputs through the original validator so malformed v2
    # fields retain its established diagnostics and rejection behavior.
    if version_pair[0] == V2_VERSION_PAIR[0] or version_pair[1] == V2_VERSION_PAIR[1]:
        validated_root, manifest_bytes, asset_bytes, manifest_version = _validate_v2_source(source.expanduser())
        reference = _parse_v2_manifest(manifest_bytes)["assetReferences"][0]
        asset_name = reference["path"]
        payload_members = {"manifest.json": manifest_bytes, asset_name: asset_bytes}
        content_identity = _canonical_content_identity(payload_members)
        _build_v2_archive(payload_members, output_path)
        return output_path, manifest_version, content_identity

    if version_pair not in {V3_VERSION_PAIR, V4_VERSION_PAIR, V5_VERSION_PAIR} or dispatched_manifest is None:
        raise BuildError("manifest.json: unsupported or invalid manifest/policy version tuple")
    validated_root, manifest_bytes, payload_members, manifest_version = _validate_v3_source(source_root, dispatched_manifest)
    content_identity = _canonical_content_identity(payload_members)
    _build_v3_archive(payload_members, output_path, expected_member_count=8 if version_pair == V5_VERSION_PAIR and
                      len(payload_members) == 8 else 5)
    return output_path, manifest_version, content_identity


def main(argv: list[str] | None = None) -> int:
    parser = argparse.ArgumentParser(description="Build a local data-only ZIP scene pack from a supported v2, v3, v4, or v5 source.")
    parser.add_argument("--source", type=Path, default=DEFAULT_SOURCE, help="source pack root (default: committed First City baseline example)")
    parser.add_argument("--output", type=Path, required=True, help="ZIP artifact path outside the source root")
    args = parser.parse_args(argv)

    try:
        artifact, manifest_version, content_identity = build_pack(args.source, args.output)
    except BuildError as exc:
        print(f"Rejected: {exc}", file=sys.stderr)
        return 2

    print(f"Built scene pack: {artifact} (manifestVersion={manifest_version}, contentIdentity={content_identity})")
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
