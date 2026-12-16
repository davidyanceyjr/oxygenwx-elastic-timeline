#!/usr/bin/env python3
"""Oxygen-style cross-platform developer entry point for the isolated UI prototype."""
import argparse
import datetime as dt
import json
import os
import pathlib
import shutil
import struct
import subprocess
import sys
import xml.etree.ElementTree as ET

from codex_cycle import WorkflowError, validate_workflow

ROOT = pathlib.Path(__file__).resolve().parents[1]
PACKAGE = "com.oxygen.weather.timeline"
SKILLS = (
    "oxygen-plan-next-slice", "oxygen-review-plan", "oxygen-execute-plan",
    "oxygen-build-slice-boards", "resolve-plan-ambiguity",
    "audit-planned-context", "rate-plan", "compact-history",
)
SKILL_CONTRACT_FIELDS = (
    "**Purpose:**", "**Required inputs:**", "**Optional inputs:**",
    "**Operation:**", "**Outputs:**", "**Side effects:**", "**Completion:**",
)


def gradle(*tasks: str) -> None:
    exe = ROOT / ("gradlew.bat" if os.name == "nt" else "gradlew")
    subprocess.run([str(exe), *tasks], cwd=ROOT, check=True)


def workflow(publication_check: bool = False, cycle_id: str | None = None) -> None:
    required = [
        "AGENTS.md", "docs/SPECIFICATION.md", "docs/ROADMAP_SPECIFICATION.md", "docs/ROADMAP.md",
        "docs/UI_DEVELOPMENT_WORKFLOW.md", ".codex/current.md",
        ".codex/README.md", "scripts/codex_cycle.py", "app/build.gradle.kts",
        "app/src/main/java/com/oxygen/weather/timeline/presentation/ElasticTimeAxis.kt",
    ]
    absent = [name for name in required if not (ROOT / name).is_file()]
    if absent:
        raise RuntimeError("Incomplete prototype scaffold: " + ", ".join(absent))
    skill_errors = []
    for skill in SKILLS:
        skill_path = ROOT / ".agents/skills" / skill / "SKILL.md"
        if not skill_path.is_file():
            skill_errors.append(f"missing .agents/skills/{skill}/SKILL.md")
            continue
        content = skill_path.read_text(encoding="utf-8")
        missing_fields = [field for field in SKILL_CONTRACT_FIELDS if field not in content]
        if missing_fields:
            skill_errors.append(f"{skill} missing contract fields: {', '.join(missing_fields)}")
    agent_instructions = (ROOT / "AGENTS.md").read_text(encoding="utf-8")
    if ".agents/skills/" not in agent_instructions or "capabilities" not in agent_instructions:
        skill_errors.append("AGENTS.md must make repository-local skills discoverable as optional capabilities")
    if skill_errors:
        raise RuntimeError("Invalid skill contracts: " + "; ".join(skill_errors))
    try:
        validate_workflow(ROOT)
    except WorkflowError as exc:
        raise RuntimeError(f"Invalid cycle workflow: {exc}") from exc
    print("Workflow scaffold: OK")
    print(f"Skill contracts: {len(SKILLS)} independent capabilities available")
    print((ROOT / ".codex/current.md").read_text(encoding="utf-8").strip())
    bootstrap_path = ROOT / ".codex/bootstrap/skills-workflow-compatibility.json"
    if bootstrap_path.is_file():
        bootstrap = json.loads(bootstrap_path.read_text(encoding="utf-8"))
        approval_path = ROOT / ".codex/approvals/bootstrap-publication.json"
        publication = json.loads(approval_path.read_text(encoding="utf-8")) if approval_path.is_file() else {"status": "pending"}
        print("Bootstrap gates: " + ", ".join((
            "Gate 1 " + bootstrap.get("gate1", {}).get("status", "missing"),
            "Gate 2 " + bootstrap.get("gate2", {}).get("status", "missing"),
            "Gate 3 " + publication.get("status", "pending"),
        )))
    approval_dir = ROOT / ".codex/approvals"
    if approval_dir.is_dir():
        pending = []
        for path in sorted(approval_dir.glob("*-publication.json")):
            record = json.loads(path.read_text(encoding="utf-8"))
            if record.get("status") != "published":
                pending.append(path.stem.removesuffix("-publication") + ": " + record.get("status", "invalid"))
        if pending:
            print("Publication pending: " + "; ".join(pending))
    if publication_check:
        if not cycle_id:
            raise RuntimeError("--publication-check requires --cycle <cycle-id>")
        subprocess.run([sys.executable, str(ROOT / "scripts/codex_cycle.py"), "publication-check", "--cycle", cycle_id],
                       cwd=ROOT, check=True)


def contract() -> None:
    build = (ROOT / "app/build.gradle.kts").read_text()
    projection = (ROOT / "app/src/main/java/com/oxygen/weather/timeline/presentation/ElasticTimeAxis.kt").read_text()
    transport = (ROOT / "app/src/main/java/com/oxygen/weather/timeline/data/openmeteo/OpenMeteoTransport.kt").read_text()
    assert 'applicationId = "com.oxygen.weather.timeline"' in build
    assert "fun xForHour" in projection and "fun scrub" in projection
    assert 'https://api.open-meteo.com/v1/forecast' in transport
    assert 'followRedirects(false)' in transport and 'followSslRedirects(false)' in transport
    assert 'newCall(request(location))' in transport

    android = "{http://schemas.android.com/apk/res/android}"
    manifests = [ROOT / "app/src/main/AndroidManifest.xml", ROOT / "app/src/debug/AndroidManifest.xml"]
    manifests += sorted((ROOT / "app/build/intermediates/merged_manifests").glob("*/process*Manifest/AndroidManifest.xml"))
    manifests += sorted((ROOT / "app/build/intermediates/merged_manifest").glob("*/process*Manifest/AndroidManifest.xml"))
    for path in manifests:
        tree = ET.parse(path)
        root = tree.getroot()
        permissions = {node.get(android + "name") for node in root if node.tag.startswith("uses-permission")}
        baseline_permission = PACKAGE + ".DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION"
        allowed = {"android.permission.INTERNET"}
        if "build/intermediates" in str(path):
            allowed.add(baseline_permission)
        assert permissions <= allowed, (path, permissions)
        if path.name == "AndroidManifest.xml" and ("src/main" in str(path) or "build/intermediates" in str(path)):
            assert "android.permission.INTERNET" in permissions, path
        app = root.find("application")
        assert app is not None
        assert app.get(android + "usesCleartextTraffic") != "true", path
        assert app.get(android + "networkSecurityConfig") is None, path
        baseline_components = {
            ("provider", "androidx.startup.InitializationProvider"),
            ("receiver", "androidx.profileinstaller.ProfileInstallReceiver"),
            ("service", "androidx.room.MultiInstanceInvalidationService"),
        } if "build/intermediates" in str(path) else set()
        allowed_activities = {".MainActivity", PACKAGE + ".MainActivity"}
        if "debug" in str(path):
            allowed_activities |= {
                ".data.debug.DebugForecastActivity",
                PACKAGE + ".data.debug.DebugForecastActivity",
                ".data.debug.DebugCatalogActivity",
                PACKAGE + ".data.debug.DebugCatalogActivity",
                ".data.debug.DebugOx18SceneReviewActivity",
                PACKAGE + ".data.debug.DebugOx18SceneReviewActivity",
                ".data.debug.DebugLunarPhaseExperimentActivity",
                PACKAGE + ".data.debug.DebugLunarPhaseExperimentActivity",
                ".data.debug.DebugLunarProductionSceneActivity",
                PACKAGE + ".data.debug.DebugLunarProductionSceneActivity",
                "androidx.activity.ComponentActivity",
                "androidx.compose.ui.tooling.PreviewActivity",
            }
        for node in app:
            if node.tag in {"service", "receiver", "provider"}:
                assert (node.tag, node.get(android + "name")) in baseline_components, (path, node.tag, node.get(android + "name"))
            if node.tag == "activity":
                assert node.get(android + "name") in allowed_activities, (path, node.get(android + "name"))
            if "release" in str(path):
                assert "debug" not in (node.get(android + "name") or "").lower(), path
        if "release" in str(path):
            assert all("debug" not in (node.get(android + "name") or "").lower() for node in app), path
    print("Transport contract: isolated package, approved Internet only, no location/background/cleartext/release debug exposure, pure projection — OK")


def adb(*args: str) -> None:
    executable = shutil.which("adb")
    if not executable:
        raise RuntimeError("adb is not installed/on PATH")
    subprocess.run([executable, *args], cwd=ROOT, check=True)


def main() -> None:
    parser = argparse.ArgumentParser(description="Oxygen Time Lab development workflow")
    parser.add_argument("command", choices=[
        "workflow", "contract", "build", "test", "lint", "check", "run", "screenshot"
    ])
    parser.add_argument("--serial", help="Device/emulator serial for adb")
    parser.add_argument("--output", help="Screenshot destination path")
    parser.add_argument("--state", help="Requested visible state/instructions for an installed-device capture")
    parser.add_argument("--metadata", help="Optional JSON metadata destination for a device capture")
    parser.add_argument("--variant", choices=("debug", "release"), default="debug", help="Android build variant for run")
    parser.add_argument("--activity", default=".MainActivity", help="Installed activity to launch with run")
    parser.add_argument("--publication-check", action="store_true", help="Also require Gate 3 approval for the current publication target")
    parser.add_argument("--cycle", help="Cycle ID for --publication-check")
    args = parser.parse_args()
    if args.command == "workflow":
        workflow(publication_check=args.publication_check, cycle_id=args.cycle)
    elif args.command == "contract":
        contract()
    elif args.command == "build":
        gradle(f":app:assemble{args.variant.capitalize()}")
    elif args.command == "test":
        gradle(":app:testDebugUnitTest")
    elif args.command == "lint":
        gradle(":app:lintDebug")
    elif args.command == "check":
        workflow()
        contract()
        gradle(":app:testDebugUnitTest", ":app:lintDebug", ":app:assembleDebug")
    elif args.command == "run":
        variant = args.variant.capitalize()
        gradle(f":app:assemble{variant}")
        device = ["-s", args.serial] if args.serial else []
        output_dir = ROOT / "app/build/outputs/apk" / args.variant
        apk = output_dir / f"app-{args.variant}.apk"
        if args.variant == "release" and not apk.is_file():
            unsigned = output_dir / "app-release-unsigned.apk"
            if unsigned.is_file():
                raise RuntimeError(f"Release APK is unsigned and cannot be installed: {unsigned}")
        if not apk.is_file():
            raise RuntimeError(f"Build did not produce an installable APK: {apk}")
        adb(*device, "install", "-r", str(apk))
        activity = args.activity if args.activity.startswith(".") or "." in args.activity else f".{args.activity}"
        adb(*device, "shell", "am", "start", "-n", f"{PACKAGE}/{activity}")
    elif args.command == "screenshot":
        if not args.output:
            parser.error("screenshot requires --output")
        if not args.state or not args.state.strip():
            parser.error("screenshot requires --state describing the requested visible state")
        dest = ROOT / args.output
        metadata_dest = ROOT / args.metadata if args.metadata else None
        if metadata_dest is not None and metadata_dest.resolve() == dest.resolve():
            parser.error("screenshot image and metadata destinations must be different files")
        device = ["-s", args.serial] if args.serial else []
        exe = shutil.which("adb")
        if not exe:
            raise RuntimeError("adb not found")
        capture = subprocess.run([exe, *device, "exec-out", "screencap", "-p"],
                                 stdout=subprocess.PIPE, stderr=subprocess.PIPE, check=True)
        if not capture.stdout.startswith(b"\x89PNG\r\n\x1a\n"):
            raise RuntimeError("Connected target returned no valid PNG screenshot")
        if len(capture.stdout) < 24:
            raise RuntimeError("Connected target returned a truncated PNG screenshot")
        image_width, image_height = struct.unpack(">II", capture.stdout[16:24])
        dest.parent.mkdir(parents=True, exist_ok=True)
        dest.write_bytes(capture.stdout)
        def device_value(*command: str) -> str | None:
            try:
                return subprocess.run([exe, *device, *command], check=True, capture_output=True,
                                      text=True, timeout=5).stdout.strip() or None
            except (subprocess.SubprocessError, OSError):
                return None
        serial = args.serial or device_value("get-serialno")
        metadata = {
            "image": str(dest.relative_to(ROOT)) if dest.is_relative_to(ROOT) else str(dest),
            "requested_state": args.state.strip(),
            "state_verification": "not independently verified; image is the connected target's current screen",
            "captured_at_utc": dt.datetime.now(dt.timezone.utc).isoformat(timespec="seconds"),
            "device_serial": serial,
            "device_model": device_value("shell", "getprop", "ro.product.model"),
            "build_fingerprint": device_value("shell", "getprop", "ro.build.fingerprint"),
            "image_width_px": image_width,
            "image_height_px": image_height,
            "capture": "adb exec-out screencap -p",
        }
        if args.metadata:
            metadata_path = metadata_dest
            metadata_path.parent.mkdir(parents=True, exist_ok=True)
            metadata_path.write_text(json.dumps(metadata, indent=2) + "\n", encoding="utf-8")
            metadata["metadata_file"] = str(metadata_path.relative_to(ROOT)) if metadata_path.is_relative_to(ROOT) else str(metadata_path)
        print(json.dumps(metadata, indent=2))


if __name__ == "__main__":
    try:
        main()
    except (RuntimeError, subprocess.CalledProcessError) as exc:
        print(f"Error: {exc}", file=sys.stderr)
        raise SystemExit(1)
