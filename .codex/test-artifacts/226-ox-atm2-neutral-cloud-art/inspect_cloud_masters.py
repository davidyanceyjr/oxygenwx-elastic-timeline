#!/usr/bin/env python3
"""Inspect the four OX-ATM.2 PNG masters and enforce their approved budgets."""
from pathlib import Path
import subprocess

ROOT = Path(__file__).resolve().parents[3]
RES = ROOT / 'app/src/main/res/drawable-nodpi'
paths = [RES / f'urban_park_cloud_v{i}.png' for i in range(4)]
PER_ENCODED = 350 * 1024
TOTAL_ENCODED = 1400 * 1024
PER_DECODED = 1024 * 320 * 4
TOTAL_DECODED = 4 * PER_DECODED
failures = []
encoded_total = 0

for path in paths:
    info = subprocess.check_output(['identify', '-format', '%w %h %[channels]', str(path)], text=True)
    width_s, height_s, *channel_parts = info.split()
    channels = channel_parts[0]
    width, height = int(width_s), int(height_s)
    raw = subprocess.check_output(['magick', str(path), '-depth', '8', 'RGBA:-'])
    active = []
    partial = 0
    leakage = 0
    for i in range(0, len(raw), 4):
        x, y = (i // 4) % width, (i // 4) // width
        r, g, b, a = raw[i:i+4]
        if a:
            active.append((x, y))
            partial += a != 255
        elif r or g or b:
            leakage += 1
    bounds = (min(x for x,y in active), min(y for x,y in active),
              max(x for x,y in active) + 1, max(y for x,y in active) + 1)
    size = path.stat().st_size
    decoded = width * height * 4
    encoded_total += size
    good = (width, height, channels) == (1024, 320, 'srgba') and size <= PER_ENCODED and decoded <= PER_DECODED and leakage == 0
    if not good:
        failures.append(path.name)
    print(f'{path.name}: {width}x{height} {channels}; encoded={size} B; decoded RGBA_8888={decoded} B; alpha_bounds={bounds}; partial_alpha_pixels={partial}; transparent_RGB_leak={leakage}; {"PASS" if good else "FAIL"}')

total_decoded = sum(1024 * 320 * 4 for _ in paths)
print(f'total: files={len(paths)}; encoded={encoded_total} B; decoded RGBA_8888={total_decoded} B; encoded budget={TOTAL_ENCODED} B; decoded budget={TOTAL_DECODED} B')
if encoded_total > TOTAL_ENCODED or total_decoded > TOTAL_DECODED or failures:
    raise SystemExit(1)
print('PASS: all master shape, channel, per-asset, aggregate, and transparent-RGB checks')
