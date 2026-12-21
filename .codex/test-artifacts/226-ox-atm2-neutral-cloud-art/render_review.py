#!/usr/bin/env python3
"""Render source asset comparison and normalized Park placement over the actual Park plate."""
from pathlib import Path
import base64
import subprocess

ROOT = Path(__file__).resolve().parents[3]
EVIDENCE = Path(__file__).resolve().parent
RES = '../../../app/src/main/res/drawable-nodpi'
CANVAS_W, CANVAS_H = 887, 1774
instances = [
    # role 1
    (0.02,.139,.23,.080,0), (.33,.151,.19,.074,1), (.70,.132,.25,.084,2),
    # role 2
    (-.06,.178,.50,.088,3), (.56,.186,.49,.084,1),
    # role 3
    (-.18,.151,.43,.106,2), (.07,.143,.43,.110,0), (.32,.153,.43,.105,1),
    (.57,.141,.44,.110,3), (.82,.152,.43,.105,2),
    (-.04,.205,.45,.122,2), (.28,.215,.45,.118,1), (.56,.205,.45,.125,2),
]

def data_uri(name):
    data = (ROOT / 'app/src/main/res/drawable-nodpi' / name).read_bytes()
    return 'data:image/png;base64,' + base64.b64encode(data).decode('ascii')


def image(variant, x, y, w, h):
    # The 960 x 256 nominal source box maps to the existing width/height.
    bx, by = x - w * 32/960, y - h * 32/256
    bw, bh = w * 1024/960, h * 320/256
    return (f'<image href="{data_uri(f"urban_park_cloud_v{variant}.png")}" '
            f'x="{bx*CANVAS_W:.2f}" y="{by*CANVAS_H:.2f}" '
            f'width="{bw*CANVAS_W:.2f}" height="{bh*CANVAS_H:.2f}" '
            'preserveAspectRatio="none"/>')


def main():
    parts = ['''<svg xmlns="http://www.w3.org/2000/svg" width="1500" height="1450" viewBox="0 0 1500 1450">
<style>text{font-family:Arial,sans-serif;fill:#172534}.title{font-size:32px;font-weight:bold}.label{font-size:20px;font-weight:bold}.note{font-size:16px}</style>
<rect width="1500" height="1450" fill="#e8edf1"/><text class="title" x="44" y="48">OX-ATM.2 · static asset proof</text>
<text class="note" x="44" y="78">Actual generated masters · composited over contrasting backgrounds · source normalized placement on actual Park background plate</text>''']
    for i in range(4):
        x = 44 + i * 356
        for j, (bg, fg) in enumerate((('#f8fafc','#25384a'),('#15202b','#dce4eb'))):
            xx, yy = x, 112 + j * 154
            parts.append(f'<rect x="{xx}" y="{yy}" width="330" height="136" rx="9" fill="{bg}" stroke="#647789"/>')
            parts.append(f'<image href="{data_uri(f"urban_park_cloud_v{i}.png")}" x="{xx+20}" y="{yy+18}" width="290" height="90" preserveAspectRatio="none"/>')
            parts.append(f'<text class="label" style="fill:{fg}" x="{xx+12}" y="{yy+124}">variation {i} · {"light" if j == 0 else "dark"} field</text>')
    parts.append('<text class="label" x="44" y="444">Each current role separately at zero track offset (static source mapping)</text>')
    role_groups = (instances[:3], instances[3:5], instances[5:])
    role_names = ('Layer 1 · 3 clouds', 'Layer 2 · 2 clouds', 'Layer 3 · 8 clouds')
    for index, (role, name) in enumerate(zip(role_groups, role_names)):
        sx, sy, sw, sh = 44 + index * 482, 470, 443, 886
        parts.append(f'<text class="label" x="{sx}" y="{sy-12}">{name}</text>')
        parts.append(f'<rect x="{sx}" y="{sy}" width="{sw}" height="{sh}" fill="#fff" stroke="#263b4b" stroke-width="2"/>')
        parts.append(f'<svg x="{sx}" y="{sy}" width="{sw}" height="{sh}" viewBox="0 0 {CANVAS_W} {CANVAS_H}" preserveAspectRatio="none">')
        parts.append(f'<image href="{data_uri("urban_park_background.png")}" x="0" y="0" width="{CANVAS_W}" height="{CANVAS_H}" preserveAspectRatio="none"/>')
        parts.append(f'<defs><clipPath id="park-cloud-clip-{index}"><rect x="0" y="0" width="{CANVAS_W}" height="{CANVAS_H*.40:.2f}"/></clipPath></defs><g clip-path="url(#park-cloud-clip-{index})">')
        # drawUrbanParkCloudTrack draws each complete role at -1, 0, +1 viewport widths.
        for shift in (-1, 0, 1):
            for x,y,w,h,v in role: parts.append(image(v, x+shift,y,w,h))
        parts.append('</g></svg>')
    parts.append('<text class="note" x="44" y="1400">Registration maps nominal source rectangle (32,32)–(992,288) to each existing box; path overhang is retained.</text>')
    parts.append('<text class="note" x="44" y="1425">Each role repeats at −W/0/+W and clips to the top 40%. Actual Park background plate; static asset proof, not installed behavior.</text>')
    parts.append('</svg>')
    svg = EVIDENCE / 'asset-compositing-placement-review.svg'
    png = EVIDENCE / 'asset-compositing-placement-review.png'
    svg.write_text(''.join(parts), encoding='utf-8')
    subprocess.run(['rsvg-convert','--format=png','--output',str(png),str(svg)], check=True)
    print(f'{svg.name} -> {png.name}')

if __name__ == '__main__': main()
