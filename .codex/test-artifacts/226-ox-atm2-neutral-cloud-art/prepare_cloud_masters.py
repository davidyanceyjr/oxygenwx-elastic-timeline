#!/usr/bin/env python3
"""Rebuild OX-ATM.2 variation 0–3 neutral cloud masters from AtmosphericScene.kt geometry."""
from pathlib import Path
import subprocess

ROOT = Path(__file__).resolve().parents[3]
OUT = ROOT / 'app/src/main/res/drawable-nodpi'
EVIDENCE = Path(__file__).resolve().parent
WIDTH, HEIGHT = 1024, 320
# The nominal source rectangle is x=32..992, y=32..288. The source path
# intentionally reaches y=-.04..1.035 relative to that nominal box.
NOMINAL = (32, 32, 960, 256)


def path_for(variation: int) -> str:
    center = (0.59, 0.55, 0.63)[variation % 3]
    right = 0.84 if variation % 2 == 0 else 0.81
    # Same normalized cubic control points and path order as drawStorybookCloud.
    return (
        'M 0 1 '
        'C .02 .83, .08 .68, .19 .71 '
        'C .16 .48, .25 .25, .38 .32 '
        f'C .42 .03, {center - .08:.4f} -.04, {center:.4f} .33 '
        f'C {center + .07:.4f} .12, {right - .02:.4f} .21, {right:.4f} .52 '
        'C .94 .54, .99 .66, 1 1 '
        'C .95 1.02, .82 .96, .70 .98 '
        'C .57 1.035, .46 .94, .34 .965 '
        'C .18 1.025, .07 .975, 0 1 Z'
    )


def svg_for(variation: int) -> str:
    x, y, w, h = NOMINAL
    path = path_for(variation)
    # A repeatable, low-contrast, non-directional stipple pattern. The whole
    # treatment is clipped to the authored silhouette; it is not a light cue.
    dots = []
    for row, cy in enumerate(range(7, 37, 6)):
        for col, cx in enumerate(range(5, 53, 6)):
            phase = (col * 17 + row * 29 + variation * 11) % 9
            if phase in (0, 3, 6):
                radius = 8.0 + (phase % 3) * 2.0
                opacity = 0.055 + (phase % 2) * 0.015
                dots.append(f'<circle cx="{cx * 18 + (row % 2) * 9}" cy="{cy * 7}" r="{radius:.2f}" fill="#8494a3" opacity="{opacity:.3f}"/>')
    dots_text = ''.join(dots)
    return f'''<svg xmlns="http://www.w3.org/2000/svg" width="{WIDTH}" height="{HEIGHT}" viewBox="0 0 {WIDTH} {HEIGHT}">
  <defs>
    <clipPath id="cloud"><path d="{path}" transform="translate({x} {y}) scale({w} {h})"/></clipPath>
    <pattern id="grain" width="960" height="252" patternUnits="userSpaceOnUse">{dots_text}</pattern>
  </defs>
  <path d="{path}" transform="translate({x} {y}) scale({w} {h})" fill="#d9e1e8"/>
  <rect x="{x}" y="{y - 12}" width="{w}" height="280" fill="url(#grain)" clip-path="url(#cloud)"/>
</svg>
'''


def main() -> None:
    OUT.mkdir(parents=True, exist_ok=True)
    for variation in range(4):
        svg_path = EVIDENCE / f'cloud-master-v{variation}.svg'
        png_path = OUT / f'urban_park_cloud_v{variation}.png'
        svg_path.write_text(svg_for(variation), encoding='utf-8')
        subprocess.run(['rsvg-convert', '--format=png', '--width', str(WIDTH), '--height', str(HEIGHT),
                        '--output', str(png_path), str(svg_path)], check=True)
        print(f'{svg_path.relative_to(ROOT)} -> {png_path.relative_to(ROOT)}')


if __name__ == '__main__':
    main()
