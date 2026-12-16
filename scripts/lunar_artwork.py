#!/usr/bin/env python3
"""Rebuild and validate the neutral and Urban Park lunar artwork from source.

The source is a neutral near-side Moon disc. This offline tool creates the
shared production master, a deterministically lifted Urban Park lit master,
the independent glow, and separate eight-phase reference sheets. It does not
select or implement a runtime phase-rendering technique.
"""

from __future__ import annotations

import argparse
import base64
import math
import shutil
import struct
import subprocess
import tempfile
import zlib
from pathlib import Path


ROOT = Path(__file__).resolve().parents[1]
ARTWORK = ROOT / "artwork" / "lunar"
EVIDENCE = ROOT / ".codex" / "test-artifacts" / "OX-LUN.3-lunar-artwork"
SOURCE = ARTWORK / "moon-master-source.png"
MASTER = ROOT / "app" / "src" / "main" / "res" / "drawable-nodpi" / "moon_surface_neutral.png"
URBAN_PARK_MASTER = ROOT / "app" / "src" / "main" / "res" / "drawable-nodpi" / "moon_surface_urban_park.png"
GLOW = ROOT / "app" / "src" / "main" / "res" / "drawable-nodpi" / "moon_glow.png"
SHEET_SVG = ARTWORK / "phase-reference-sheet.svg"
SHEET_PNG = ARTWORK / "phase-reference-sheet.png"
URBAN_PARK_SHEET_SVG = ARTWORK / "phase-reference-sheet-urban-park.svg"
URBAN_PARK_SHEET_PNG = ARTWORK / "phase-reference-sheet-urban-park.png"
LIGHT_PREVIEW = EVIDENCE / "moon-assets-on-light.png"
DARK_PREVIEW = EVIDENCE / "moon-assets-on-dark.png"

MASTER_SIZE = 512
MASTER_CENTER = MASTER_SIZE / 2
MASTER_RADIUS = 236.0
GLOW_SIZE = 1024
GLOW_CENTER = GLOW_SIZE / 2
GLOW_RADIUS = 480.0
GLOW_PEAK_ALPHA = 42
URBAN_PARK_LIT_TONE_LIFT = 0.52
PHASE_THUMBNAIL_SIZE = 128
PHASE_TILE_WIDTH = 168
PHASE_ROW_HEIGHT = 232
PHASES = (
    ("New Moon", 0.0),
    ("Waxing Crescent", 45.0),
    ("First Quarter", 90.0),
    ("Waxing Gibbous", 135.0),
    ("Full Moon", 180.0),
    ("Waning Gibbous", 225.0),
    ("Last Quarter", 270.0),
    ("Waning Crescent", 315.0),
)

PNG_SIGNATURE = b"\x89PNG\r\n\x1a\n"


def require_tool(name: str) -> str:
    path = shutil.which(name)
    if path is None:
        raise RuntimeError(f"Required offline tool is missing from PATH: {name}")
    return path


def run_magick_rgba(source: Path, width: int, height: int) -> bytes:
    command = [
        require_tool("magick"),
        str(source),
        "-alpha",
        "on",
        "-colorspace",
        "sRGB",
        "-filter",
        "Lanczos",
        "-resize",
        f"{width}x{height}!",
        "-depth",
        "8",
        "RGBA:-",
    ]
    result = subprocess.run(command, check=True, stdout=subprocess.PIPE)
    expected = width * height * 4
    if len(result.stdout) != expected:
        raise RuntimeError(f"ImageMagick returned {len(result.stdout)} bytes; expected {expected}")
    return result.stdout


def chunk(kind: bytes, payload: bytes) -> bytes:
    checksum = zlib.crc32(kind + payload) & 0xFFFFFFFF
    return struct.pack(">I", len(payload)) + kind + payload + struct.pack(">I", checksum)


def encode_png(width: int, height: int, rgba: bytes) -> bytes:
    if len(rgba) != width * height * 4:
        raise ValueError("RGBA buffer size does not match PNG dimensions")
    rows = bytearray(height * (1 + width * 4))
    source_offset = 0
    row_offset = 0
    for _ in range(height):
        rows[row_offset] = 0  # PNG filter: None.
        row_offset += 1
        rows[row_offset : row_offset + width * 4] = rgba[source_offset : source_offset + width * 4]
        source_offset += width * 4
        row_offset += width * 4
    ihdr = struct.pack(">IIBBBBB", width, height, 8, 6, 0, 0, 0)  # 8-bit RGBA.
    return PNG_SIGNATURE + chunk(b"IHDR", ihdr) + chunk(b"IDAT", zlib.compress(bytes(rows), 9)) + chunk(b"IEND", b"")


def png_header(png: bytes) -> tuple[int, int, int]:
    if len(png) < 26 or png[:8] != PNG_SIGNATURE or png[12:16] != b"IHDR":
        raise AssertionError("Invalid PNG signature or IHDR")
    width, height, bit_depth, color_type = struct.unpack(">IIBB", png[16:26])
    if bit_depth != 8:
        raise AssertionError(f"Expected 8-bit PNG, got bit depth {bit_depth}")
    return width, height, color_type


def alpha_bounds(rgba: bytes, width: int, height: int) -> tuple[int, int, int, int] | None:
    left, top, right, bottom = width, height, -1, -1
    for y in range(height):
        for x in range(width):
            if rgba[(y * width + x) * 4 + 3]:
                left = min(left, x)
                top = min(top, y)
                right = max(right, x)
                bottom = max(bottom, y)
    if right < 0:
        return None
    return left, top, right + 1, bottom + 1


def make_master() -> bytes:
    source = run_magick_rgba(SOURCE, MASTER_SIZE, MASTER_SIZE)
    output = bytearray(MASTER_SIZE * MASTER_SIZE * 4)
    for y in range(MASTER_SIZE):
        py = y + 0.5
        for x in range(MASTER_SIZE):
            px = x + 0.5
            distance = math.hypot(px - MASTER_CENTER, py - MASTER_CENTER)
            # Hardly visible one-pixel antialiasing at a clean, centered circular edge.
            coverage = min(1.0, max(0.0, MASTER_RADIUS + 0.5 - distance))
            src = (y * MASTER_SIZE + x) * 4
            dst = src
            if coverage <= 0.0:
                output[dst : dst + 4] = b"\x00\x00\x00\x00"
                continue
            red, green, blue = source[src], source[src + 1], source[src + 2]
            luminance = round(0.2126 * red + 0.7152 * green + 0.0722 * blue)
            alpha = round(255 * coverage)
            output[dst : dst + 4] = bytes((luminance, luminance, luminance, alpha))
    return encode_png(MASTER_SIZE, MASTER_SIZE, bytes(output))


def make_urban_park_master(neutral_master: bytes) -> bytes:
    """Lift Park's lit reflectance while retaining the neutral alpha silhouette."""
    neutral = decode_png(neutral_master)
    output = bytearray(len(neutral))
    for offset in range(0, len(neutral), 4):
        value = neutral[offset]
        alpha = neutral[offset + 3]
        if alpha == 0:
            continue
        lifted = round(value + URBAN_PARK_LIT_TONE_LIFT * value * (255 - value) / 255.0)
        output[offset : offset + 4] = bytes((lifted, lifted, lifted, alpha))
    return encode_png(MASTER_SIZE, MASTER_SIZE, bytes(output))


def make_glow() -> bytes:
    rgba = bytearray(GLOW_SIZE * GLOW_SIZE * 4)
    for y in range(GLOW_SIZE):
        dy = y + 0.5 - GLOW_CENTER
        for x in range(GLOW_SIZE):
            dx = x + 0.5 - GLOW_CENTER
            distance = math.hypot(dx, dy)
            offset = (y * GLOW_SIZE + x) * 4
            if distance >= GLOW_RADIUS:
                continue
            alpha = round(GLOW_PEAK_ALPHA * math.exp(-4.0 * (distance / GLOW_RADIUS) ** 2))
            if alpha:
                rgba[offset : offset + 4] = bytes((255, 255, 255, alpha))
    return encode_png(GLOW_SIZE, GLOW_SIZE, bytes(rgba))


def smoothstep(edge0: float, edge1: float, value: float) -> float:
    t = min(1.0, max(0.0, (value - edge0) / (edge1 - edge0)))
    return t * t * (3.0 - 2.0 * t)


def make_phase(master: bytes, cycle_degrees: float, lit_master: bytes | None = None) -> bytes:
    lit_master = master if lit_master is None else lit_master
    if len(master) != len(lit_master):
        raise ValueError("Neutral and lit lunar masters must have matching dimensions")
    radians = math.radians(cycle_degrees)
    # New Moon points away from the observer; waxing illumination advances on the right.
    sun_x = math.sin(radians)
    sun_z = -math.cos(radians)
    result = bytearray(len(master))
    for y in range(MASTER_SIZE):
        ny = (MASTER_CENTER - (y + 0.5)) / MASTER_RADIUS
        for x in range(MASTER_SIZE):
            offset = (y * MASTER_SIZE + x) * 4
            alpha = master[offset + 3]
            if alpha == 0:
                continue
            nx = (x + 0.5 - MASTER_CENTER) / MASTER_RADIUS
            radius_squared = nx * nx + ny * ny
            nz = math.sqrt(max(0.0, 1.0 - radius_squared))
            cosine = nx * sun_x + nz * sun_z
            transition = smoothstep(-0.012, 0.012, cosine)
            direct = (max(0.0, cosine) ** 0.72) * transition
            luminance = round(master[offset] * 0.055 + lit_master[offset] * 0.945 * direct)
            result[offset : offset + 4] = bytes((luminance, luminance, luminance, alpha))
    return bytes(result)


def downsample_rgba(source: bytes, source_size: int, target_size: int) -> bytes:
    if source_size % target_size != 0:
        raise ValueError("Reference downsampling requires an integer scale ratio")
    ratio = source_size // target_size
    result = bytearray(target_size * target_size * 4)
    sample_count = ratio * ratio
    for y in range(target_size):
        for x in range(target_size):
            alpha_sum = 0
            premultiplied = [0, 0, 0]
            for oy in range(ratio):
                for ox in range(ratio):
                    offset = (((y * ratio + oy) * source_size) + x * ratio + ox) * 4
                    alpha = source[offset + 3]
                    alpha_sum += alpha
                    for channel in range(3):
                        premultiplied[channel] += source[offset + channel] * alpha
            target = (y * target_size + x) * 4
            alpha = round(alpha_sum / sample_count)
            if alpha_sum:
                rgb = [round(value / alpha_sum) for value in premultiplied]
                result[target : target + 4] = bytes((*rgb, alpha))
    return bytes(result)


def phase_sheet_svg(phases: list[tuple[str, bytes]]) -> str:
    width = PHASE_TILE_WIDTH * len(phases)
    height = PHASE_ROW_HEIGHT * 2
    row_specs = (
        ("Dark scene background", "#223247", "#F0F3F5"),
        ("Light scene background", "#ECE9E1", "#273344"),
    )
    parts = [
        f'<svg xmlns="http://www.w3.org/2000/svg" width="{width}" height="{height}" viewBox="0 0 {width} {height}">',
        '<rect width="100%" height="100%" fill="#141A22"/>',
    ]
    for row, (row_label, background, foreground) in enumerate(row_specs):
        y = row * PHASE_ROW_HEIGHT
        parts.append(f'<rect x="0" y="{y}" width="{width}" height="{PHASE_ROW_HEIGHT}" fill="{background}"/>')
        parts.append(
            f'<text x="14" y="{y + 18}" fill="{foreground}" '
            'font-family="sans-serif" font-size="12" font-weight="bold">'
            f'{row_label}</text>'
        )
        for index, (name, thumbnail) in enumerate(phases):
            x = index * PHASE_TILE_WIDTH + (PHASE_TILE_WIDTH - PHASE_THUMBNAIL_SIZE) // 2
            image_y = y + 26
            encoded = base64.b64encode(encode_png(PHASE_THUMBNAIL_SIZE, PHASE_THUMBNAIL_SIZE, thumbnail)).decode("ascii")
            parts.append(
                f'<image x="{x}" y="{image_y}" width="{PHASE_THUMBNAIL_SIZE}" '
                f'height="{PHASE_THUMBNAIL_SIZE}" href="data:image/png;base64,{encoded}"/>'
            )
            label_y = y + PHASE_ROW_HEIGHT - 16
            parts.append(
                f'<text x="{index * PHASE_TILE_WIDTH + PHASE_TILE_WIDTH / 2:g}" y="{label_y}" '
                f'fill="{foreground}" font-family="sans-serif" font-size="10" '
                f'text-anchor="middle">{name}</text>'
            )
    parts.append("</svg>")
    return "\n".join(parts) + "\n"


def render_phase_sheet(svg: str) -> bytes:
    with tempfile.TemporaryDirectory(prefix="oxygen-lunar-phase-sheet-") as temporary:
        svg_path = Path(temporary) / "phase-reference-sheet.svg"
        png_path = Path(temporary) / "phase-reference-sheet.png"
        svg_path.write_text(svg, encoding="utf-8")
        subprocess.run(
            [require_tool("rsvg-convert"), "--width", str(PHASE_TILE_WIDTH * len(PHASES)),
             "--height", str(PHASE_ROW_HEIGHT * 2), "--output", str(png_path), str(svg_path)],
            check=True,
        )
        return png_path.read_bytes()


def alpha_composite(background: tuple[int, int, int], foreground: bytes, offset_x: int, offset_y: int,
                    bg_size: int) -> bytes:
    output = bytearray(bg_size * bg_size * 4)
    for y in range(bg_size):
        for x in range(bg_size):
            offset = (y * bg_size + x) * 4
            output[offset : offset + 4] = bytes((*background, 255))
    source_size = round(math.sqrt(len(foreground) / 4))
    for y in range(source_size):
        target_y = y + offset_y
        if not 0 <= target_y < bg_size:
            continue
        for x in range(source_size):
            target_x = x + offset_x
            if not 0 <= target_x < bg_size:
                continue
            source_offset = (y * source_size + x) * 4
            alpha = foreground[source_offset + 3] / 255.0
            if alpha == 0:
                continue
            target = (target_y * bg_size + target_x) * 4
            for channel in range(3):
                output[target + channel] = round(
                    foreground[source_offset + channel] * alpha + output[target + channel] * (1.0 - alpha)
                )
    return bytes(output)


def make_background_preview(master: bytes, glow: bytes, background: tuple[int, int, int]) -> bytes:
    # The 1024 px glow is centered under the 512 px master, yielding independent bounds.
    with_glow = alpha_composite(background, glow, 0, 0, GLOW_SIZE)
    return composite_on(
        with_glow,
        master,
        (GLOW_SIZE - MASTER_SIZE) // 2,
        (GLOW_SIZE - MASTER_SIZE) // 2,
        GLOW_SIZE,
    )


def composite_on(destination: bytes, foreground: bytes, offset_x: int, offset_y: int, destination_size: int) -> bytes:
    output = bytearray(destination)
    source_size = round(math.sqrt(len(foreground) / 4))
    for y in range(source_size):
        for x in range(source_size):
            source_offset = (y * source_size + x) * 4
            alpha = foreground[source_offset + 3] / 255.0
            if alpha == 0:
                continue
            target = ((y + offset_y) * destination_size + x + offset_x) * 4
            for channel in range(3):
                output[target + channel] = round(
                    foreground[source_offset + channel] * alpha + output[target + channel] * (1.0 - alpha)
                )
            output[target + 3] = 255
    return bytes(output)


def make_outputs() -> dict[Path, bytes]:
    if not SOURCE.is_file():
        raise RuntimeError(f"Missing committed neutral source image: {SOURCE}")
    master_png = make_master()
    urban_park_master_png = make_urban_park_master(master_png)
    glow_png = make_glow()
    master_rgba = decode_png(master_png)
    urban_park_master_rgba = decode_png(urban_park_master_png)
    glow_rgba = decode_png(glow_png)
    phases: list[tuple[str, bytes]] = []
    urban_park_phases: list[tuple[str, bytes]] = []
    for name, cycle in PHASES:
        frame = make_phase(master_rgba, cycle)
        phases.append((name, downsample_rgba(frame, MASTER_SIZE, PHASE_THUMBNAIL_SIZE)))
        urban_park_frame = make_phase(master_rgba, cycle, urban_park_master_rgba)
        urban_park_phases.append((name, downsample_rgba(urban_park_frame, MASTER_SIZE, PHASE_THUMBNAIL_SIZE)))
    svg = phase_sheet_svg(phases)
    urban_park_svg = phase_sheet_svg(urban_park_phases)
    sheet_png = render_phase_sheet(svg)
    urban_park_sheet_png = render_phase_sheet(urban_park_svg)
    light = make_background_preview(master_rgba, glow_rgba, (232, 236, 239))
    dark = make_background_preview(master_rgba, glow_rgba, (32, 45, 64))
    return {
        MASTER: master_png,
        URBAN_PARK_MASTER: urban_park_master_png,
        GLOW: glow_png,
        SHEET_SVG: svg.encode("utf-8"),
        SHEET_PNG: sheet_png,
        URBAN_PARK_SHEET_SVG: urban_park_svg.encode("utf-8"),
        URBAN_PARK_SHEET_PNG: urban_park_sheet_png,
        LIGHT_PREVIEW: encode_png(GLOW_SIZE, GLOW_SIZE, light),
        DARK_PREVIEW: encode_png(GLOW_SIZE, GLOW_SIZE, dark),
    }


def decode_png(png: bytes) -> bytes:
    result = subprocess.run(
        [require_tool("magick"), "PNG:-", "-depth", "8", "RGBA:-"],
        input=png,
        check=True,
        stdout=subprocess.PIPE,
    )
    width, height, _ = png_header(png)
    expected = width * height * 4
    if len(result.stdout) != expected:
        raise RuntimeError(f"ImageMagick decoded {len(result.stdout)} bytes; expected {expected}")
    return result.stdout


def validate_rgba(name: str, png: bytes, expected_size: tuple[int, int]) -> bytes:
    width, height, color_type = png_header(png)
    if (width, height) != expected_size:
        raise AssertionError(f"{name}: expected {expected_size[0]}x{expected_size[1]}, got {width}x{height}")
    if color_type != 6:
        raise AssertionError(f"{name}: expected truecolor RGBA PNG (color type 6), got {color_type}")
    return decode_png(png)


def validate_outputs(outputs: dict[Path, bytes]) -> None:
    master = validate_rgba("moon_surface_neutral.png", outputs[MASTER], (MASTER_SIZE, MASTER_SIZE))
    urban_park_master = validate_rgba(
        "moon_surface_urban_park.png", outputs[URBAN_PARK_MASTER], (MASTER_SIZE, MASTER_SIZE),
    )
    glow = validate_rgba("moon_glow.png", outputs[GLOW], (GLOW_SIZE, GLOW_SIZE))
    if alpha_bounds(master, MASTER_SIZE, MASTER_SIZE) != (20, 20, 492, 492):
        raise AssertionError(f"Master alpha bounds are not centered: {alpha_bounds(master, MASTER_SIZE, MASTER_SIZE)}")
    if alpha_bounds(urban_park_master, MASTER_SIZE, MASTER_SIZE) != alpha_bounds(master, MASTER_SIZE, MASTER_SIZE):
        raise AssertionError("Urban Park master changed the neutral lunar silhouette")
    if alpha_bounds(glow, GLOW_SIZE, GLOW_SIZE) != (32, 32, 992, 992):
        raise AssertionError(f"Glow alpha bounds are not centered: {alpha_bounds(glow, GLOW_SIZE, GLOW_SIZE)}")
    for label, pixels in (("master", master), ("Urban Park master", urban_park_master), ("glow", glow)):
        for offset in range(0, len(pixels), 4):
            red, green, blue, alpha = pixels[offset : offset + 4]
            if alpha == 0 and (red or green or blue):
                raise AssertionError(f"{label}: transparent pixel contains colored edge data")
            if alpha and max(red, green, blue) - min(red, green, blue) > 1:
                raise AssertionError(f"{label}: non-neutral RGB pixel found")
    for offset in range(0, len(master), 4):
        if urban_park_master[offset] < master[offset] or urban_park_master[offset + 3] != master[offset + 3]:
            raise AssertionError("Urban Park master must only lift surface tones and preserve every alpha value")
    if max(master[offset + 3] for offset in range(0, len(master), 4)) != 255:
        raise AssertionError("Moon master has no fully opaque interior")
    if max(glow[offset + 3] for offset in range(0, len(glow), 4)) != GLOW_PEAK_ALPHA:
        raise AssertionError("Glow peak alpha changed")
    for svg_path, png_path in (
        (SHEET_SVG, SHEET_PNG),
        (URBAN_PARK_SHEET_SVG, URBAN_PARK_SHEET_PNG),
    ):
        svg = outputs[svg_path].decode("utf-8")
        if "Dark scene background" not in svg or "Light scene background" not in svg:
            raise AssertionError("Phase sheet must show both light and dark scene backgrounds")
        for name, _ in PHASES:
            if f">{name}</text>" not in svg:
                raise AssertionError(f"Phase sheet is missing phase label: {name}")
        sheet_w, sheet_h, sheet_type = png_header(outputs[png_path])
        if (sheet_w, sheet_h) != (PHASE_TILE_WIDTH * len(PHASES), PHASE_ROW_HEIGHT * 2):
            raise AssertionError(f"Unexpected phase sheet size: {sheet_w}x{sheet_h}")
        if sheet_type not in (2, 6):
            raise AssertionError(f"Unexpected phase sheet PNG color type: {sheet_type}")

    energies: list[float] = []
    urban_park_energies: list[float] = []
    phase_alphas: list[bytes] = []
    for name, cycle in PHASES:
        frame = make_phase(master, cycle)
        urban_park_frame = make_phase(master, cycle, urban_park_master)
        energies.append(sum(frame[offset] for offset in range(0, len(frame), 4)))
        urban_park_energies.append(sum(urban_park_frame[offset] for offset in range(0, len(urban_park_frame), 4)))
        phase_alphas.append(bytes(frame[offset + 3] for offset in range(0, len(frame), 4)))
        radians = math.radians(cycle)
        sun_x = math.sin(radians)
        sun_z = -math.cos(radians)
        for y in range(MASTER_SIZE):
            ny = (MASTER_CENTER - (y + 0.5)) / MASTER_RADIUS
            for x in range(MASTER_SIZE):
                nx = (x + 0.5 - MASTER_CENTER) / MASTER_RADIUS
                radius_squared = nx * nx + ny * ny
                if radius_squared > 1.0:
                    continue
                nz = math.sqrt(max(0.0, 1.0 - radius_squared))
                if nx * sun_x + nz * sun_z <= 0.0:
                    offset = (y * MASTER_SIZE + x) * 4
                    if frame[offset] != urban_park_frame[offset]:
                        raise AssertionError(f"Urban Park master changed the {name} dark side")
    if not all(a == b for a, b in zip(phase_alphas, phase_alphas[1:])):
        raise AssertionError("Phase variants changed the registered lunar silhouette")
    if not (energies[0] < energies[1] < energies[2] < energies[3] < energies[4]):
        raise AssertionError(f"Waxing phase illumination is not progressive: {energies[:5]}")
    if not (energies[4] > energies[5] > energies[6] > energies[7] > energies[0]):
        raise AssertionError(f"Waning phase illumination is not progressive: {energies[4:]}")
    if not (urban_park_energies[0] < urban_park_energies[1] < urban_park_energies[2] < urban_park_energies[3] < urban_park_energies[4]):
        raise AssertionError(f"Urban Park waxing illumination is not progressive: {urban_park_energies[:5]}")
    if not (urban_park_energies[4] > urban_park_energies[5] > urban_park_energies[6] > urban_park_energies[7] > urban_park_energies[0]):
        raise AssertionError(f"Urban Park waning illumination is not progressive: {urban_park_energies[4:]}")
    for path, color in ((LIGHT_PREVIEW, (232, 236, 239)), (DARK_PREVIEW, (32, 45, 64))):
        preview = validate_rgba(path.name, outputs[path], (GLOW_SIZE, GLOW_SIZE))
        corners = ((0, 0), (GLOW_SIZE - 1, 0), (0, GLOW_SIZE - 1), (GLOW_SIZE - 1, GLOW_SIZE - 1))
        for x, y in corners:
            offset = (y * GLOW_SIZE + x) * 4
            if tuple(preview[offset : offset + 3]) != color or preview[offset + 3] != 255:
                raise AssertionError(f"{path.name}: transparent asset halo contaminates a background corner")


def write_outputs(outputs: dict[Path, bytes]) -> None:
    for path, content in outputs.items():
        path.parent.mkdir(parents=True, exist_ok=True)
        path.write_bytes(content)


def compare_outputs(outputs: dict[Path, bytes]) -> None:
    mismatches = []
    for path, expected in outputs.items():
        if not path.is_file():
            mismatches.append(f"missing: {path.relative_to(ROOT)}")
        elif path.read_bytes() != expected:
            mismatches.append(f"different: {path.relative_to(ROOT)}")
    if mismatches:
        raise AssertionError("Generated files are stale:\n" + "\n".join(mismatches))


def main() -> int:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--check-only", action="store_true", help="rebuild in memory and compare with saved outputs")
    args = parser.parse_args()
    outputs = make_outputs()
    validate_outputs(outputs)
    if args.check_only:
        compare_outputs(outputs)
        print("Lunar artwork outputs match the deterministic offline build and passed validation.")
    else:
        write_outputs(outputs)
        print("Generated and validated:")
        for path in outputs:
            print(f"  {path.relative_to(ROOT)}")
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
