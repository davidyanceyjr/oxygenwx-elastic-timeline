#!/usr/bin/env python3
"""Build deterministic OX-LUN.4 debug PNG phase sequences from the OX-LUN.3 master."""

from __future__ import annotations

import argparse
import io
import sys
import zipfile
from pathlib import Path


ROOT = Path(__file__).resolve().parents[1]
sys.path.insert(0, str(ROOT / "scripts"))

import lunar_artwork  # noqa: E402


ASSETS = ROOT / "app" / "src" / "debug" / "assets"
MASTER_PNG = lunar_artwork.MASTER
SEQUENCE_SIZES = (64, 128)


def make_sequence(count: int) -> bytes:
    master = lunar_artwork.decode_png(MASTER_PNG.read_bytes())
    frames: list[bytes] = []
    energies: list[int] = []
    expected_alpha = bytes(master[offset + 3] for offset in range(0, len(master), 4))
    for index in range(count):
        cycle_degrees = index * 360.0 / count
        rgba = lunar_artwork.make_phase(master, cycle_degrees)
        alpha = bytes(rgba[offset + 3] for offset in range(0, len(rgba), 4))
        if alpha != expected_alpha:
            raise AssertionError(f"{count}-phase frame {index} changed the source silhouette")
        png = lunar_artwork.encode_png(lunar_artwork.MASTER_SIZE, lunar_artwork.MASTER_SIZE, rgba)
        width, height, color_type = lunar_artwork.png_header(png)
        if (width, height, color_type) != (512, 512, 6):
            raise AssertionError(f"{count}-phase frame {index} is not 512x512 RGBA")
        frames.append(png)
        energies.append(sum(rgba[offset] for offset in range(0, len(rgba), 4)))

    quarter = count // 4
    full = count // 2
    if not (energies[0] < energies[count // 8] < energies[quarter] < energies[3 * count // 8] < energies[full]):
        raise AssertionError(f"{count}-phase waxing energy is not progressive")
    if not (energies[full] > energies[5 * count // 8] > energies[3 * quarter] > energies[7 * count // 8] > energies[0]):
        raise AssertionError(f"{count}-phase waning energy is not progressive")

    output = io.BytesIO()
    with zipfile.ZipFile(output, "w", compression=zipfile.ZIP_DEFLATED, compresslevel=9) as archive:
        for index, png in enumerate(frames):
            info = zipfile.ZipInfo(f"frame_{index:03d}.png", date_time=(1980, 1, 1, 0, 0, 0))
            info.compress_type = zipfile.ZIP_DEFLATED
            info.create_system = 3
            info.external_attr = 0o100644 << 16
            archive.writestr(info, png, compress_type=zipfile.ZIP_DEFLATED, compresslevel=9)
    return output.getvalue()


def build_outputs() -> dict[Path, bytes]:
    if not MASTER_PNG.is_file():
        raise RuntimeError(f"Missing OX-LUN.3 lunar master: {MASTER_PNG}")
    return {ASSETS / f"lunar-phase-sequence-{count}.zip": make_sequence(count) for count in SEQUENCE_SIZES}


def main() -> int:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--check-only", action="store_true", help="rebuild and compare with saved debug assets")
    args = parser.parse_args()
    outputs = build_outputs()
    if args.check_only:
        mismatches = [str(path.relative_to(ROOT)) for path, data in outputs.items() if not path.is_file() or path.read_bytes() != data]
        if mismatches:
            raise SystemExit("Experimental sequence assets are stale:\n" + "\n".join(mismatches))
        print("64- and 128-phase debug assets match their deterministic offline build.")
    else:
        for path, data in outputs.items():
            path.parent.mkdir(parents=True, exist_ok=True)
            path.write_bytes(data)
            print(f"{path.relative_to(ROOT)}: {len(data)} bytes")
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
