#!/usr/bin/env python3
"""Create OX-ATM.3 registered grayscale masks with uniform ambient response."""
from pathlib import Path
import struct
import zlib


ROOT = Path(__file__).resolve().parents[3]
OUT = ROOT / "app/src/main/res/drawable-nodpi"
WIDTH, HEIGHT = 1024, 320


def chunk(kind: bytes, payload: bytes) -> bytes:
    return (
        struct.pack(">I", len(payload))
        + kind
        + payload
        + struct.pack(">I", zlib.crc32(kind + payload) & 0xFFFFFFFF)
    )


def main() -> None:
    # 255 across the full raster means uniform response where the master has
    # coverage. The companion never repeats or feathers the master silhouette.
    scanline = b"\x00" + b"\xff" * WIDTH
    image = (
        b"\x89PNG\r\n\x1a\n"
        + chunk(b"IHDR", struct.pack(">2I5B", WIDTH, HEIGHT, 8, 0, 0, 0, 0))
        + chunk(b"IDAT", zlib.compress(scanline * HEIGHT, level=9))
        + chunk(b"IEND", b"")
    )
    OUT.mkdir(parents=True, exist_ok=True)
    for variation in range(4):
        path = OUT / f"urban_park_cloud_response_v{variation}.png"
        path.write_bytes(image)
        print(path.relative_to(ROOT))


if __name__ == "__main__":
    main()
