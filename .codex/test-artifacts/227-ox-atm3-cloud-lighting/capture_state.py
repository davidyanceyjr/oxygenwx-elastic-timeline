#!/usr/bin/env python3
"""Capture an installed OX-ATM.3 state and its UI-selected-time evidence."""
import argparse
from datetime import datetime, timezone
import json
from pathlib import Path
import struct
import subprocess


ROOT = Path(__file__).resolve().parents[3]
OUT = Path(__file__).resolve().parent
DEVICE = "8AKY0M32X"


def adb(*args: str) -> bytes:
    return subprocess.check_output(["adb", "-s", DEVICE, *args])


def main() -> None:
    parser = argparse.ArgumentParser()
    parser.add_argument("name", help="capture filename stem, such as final-day")
    parser.add_argument("state", help="state label, such as Day / OX-05 Chicago fixture")
    args = parser.parse_args()

    ui_path = f"/sdcard/oxatm3-{args.name}-ui.xml"
    adb("shell", "uiautomator", "dump", ui_path)
    hierarchy = adb("shell", "cat", ui_path).decode("utf-8")
    image = adb("exec-out", "screencap", "-p")
    stem = OUT / args.name
    (stem.with_suffix(".png")).write_bytes(image)
    stem.with_name(f"{args.name}-ui.xml").write_text(hierarchy, encoding="utf-8")

    props = adb("shell", "getprop").decode("utf-8")
    fingerprint = next(
        (line.split(":", 1)[1].strip().strip("[]")
         for line in props.splitlines() if "[ro.build.fingerprint]:" in line),
        "unknown",
    )
    model = adb("shell", "getprop", "ro.product.model").decode().strip()
    metadata = {
        "image": str(stem.with_suffix(".png").relative_to(ROOT)),
        "requested_state": args.state,
        "state_verification": "selected-time and fact sample recorded in adjacent UI hierarchy",
        "captured_at_utc": datetime.now(timezone.utc).isoformat(timespec="seconds"),
        "device_serial": DEVICE,
        "device_model": model,
        "build_fingerprint": fingerprint,
        "image_width_px": struct.unpack(">I", image[16:20])[0],
        "image_height_px": struct.unpack(">I", image[20:24])[0],
        "capture": "adb exec-out screencap -p",
    }
    stem.with_name(f"{args.name}-metadata.json").write_text(
        json.dumps(metadata, indent=2) + "\n", encoding="utf-8"
    )
    print(f"Captured {args.name}: {args.state}; UI hierarchy saved")


if __name__ == "__main__":
    main()
