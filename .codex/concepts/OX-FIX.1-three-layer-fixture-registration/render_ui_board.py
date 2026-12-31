#!/usr/bin/env python3
"""Embed referenced source PNGs and render the editable SVG board with rsvg-convert."""

from __future__ import annotations

import base64
import re
import subprocess
from pathlib import Path


BOARD_DIR = Path(__file__).resolve().parent
SOURCE = BOARD_DIR / "ui-artwork-board.svg"
OUTPUT = BOARD_DIR / "ui-artwork-board.png"


def embed_image(match: re.Match[str]) -> str:
    relative_path = match.group(1)
    image_path = (BOARD_DIR / relative_path).resolve(strict=True)
    image_data = base64.b64encode(image_path.read_bytes()).decode("ascii")
    return f'xlink:href="data:image/png;base64,{image_data}"'


svg_text = SOURCE.read_text(encoding="utf-8")
svg_text, embedded_count = re.subn(r'xlink:href="([^"]+)"', embed_image, svg_text)
if embedded_count != 4:
    raise SystemExit(f"Expected to embed 4 board images; found {embedded_count}.")

subprocess.run(
    ["rsvg-convert", "-o", str(OUTPUT), "-"],
    input=svg_text,
    text=True,
    check=True,
)
print(f"Rendered {OUTPUT}")
