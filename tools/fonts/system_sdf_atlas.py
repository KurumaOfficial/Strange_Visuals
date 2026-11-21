#!/usr/bin/env python3
"""Builds the distance-field atlas of Unbounded Medium for the System style's text.

System DLC draws its text from a signed-distance atlas of Unbounded Medium (64 pixels to the em,
a distance range of 12 pixels) through a shader that smooths the edge over a fixed fraction of a
screen pixel. Its own atlas holds only ASCII, so the client builds its own from the same typeface
with the same layout - every glyph's box is its ink grown by half the range (6/64 em) and widened
evenly to whole atlas pixels, the box's edges falling on texel centres - and the same encoding
(0.5 + signed distance / range, inside positive). The distance is the exact Euclidean distance to
the outline (quadratic curves split finely, then point-to-segment), the sign by the non-zero
winding rule TrueType uses; the three colour channels carry the same value, so the reference's
median of three reads it unchanged.

    python3 tools/fonts/system_sdf_atlas.py FONT.ttf OUT.png OUT.json [REFERENCE.json]

(the reference's atlas picture is then copied beside OUT.png as `unbounded_medium_msdf_ascii.png`).

The characters are those of the client's character set (render/CharacterSet). Given the reference's
own atlas (System DLC's `unbounded-medium-atlas`, an MSDF of an earlier build of the same typeface,
ASCII only), its characters are drawn from that atlas itself - page 0, the reference's file shipped
as it is, its advances, boxes and atlas bounds kept so the texture coordinates come out as the very
floats the reference computes - and the rest from this atlas, page 1. Either way the shader reads
the median of the three channels.
"""
import json
import math
import sys

import numpy as np
from fontTools.pens.boundsPen import BoundsPen
from fontTools.pens.recordingPen import DecomposingRecordingPen
from fontTools.ttLib import TTFont
from PIL import Image

PX = 64
RANGE = 12
PAD = RANGE / 2 / PX
RANGES = [(0x20, 0x7F), (0xA0, 0x100), (0x400, 0x460), (0x2010, 0x2028), (0x2030, 0x203B), (0x20AC, 0x20AD),
          (0x2116, 0x2117), (0x2122, 0x2123), (0x2190, 0x2195)]
ATLAS_WIDTH = 2048
CURVE_STEPS = 24


def contours(glyph_set, name, upm):
    pen = DecomposingRecordingPen(glyph_set)
    glyph_set[name].draw(pen)
    result, current, start = [], [], None
    for op, args in pen.value:
        if op == "moveTo":
            current = [np.array(args[0], float) / upm]
            start = current[0]
        elif op == "lineTo":
            current.append(np.array(args[0], float) / upm)
        elif op == "qCurveTo":
            points = [np.array(p, float) / upm if p is not None else None for p in args]
            if points[-1] is None:
                points[-1] = start
            prev = current[-1]
            # Implied on-curve points between consecutive off-curve points.
            offs = points[:-1]
            on_end = points[-1]
            segs = []
            for i, off in enumerate(offs):
                end = on_end if i == len(offs) - 1 else (off + offs[i + 1]) / 2
                segs.append((prev, off, end))
                prev = end
            for p0, p1, p2 in segs:
                for k in range(1, CURVE_STEPS + 1):
                    t = k / CURVE_STEPS
                    current.append((1 - t) ** 2 * p0 + 2 * (1 - t) * t * p1 + t * t * p2)
        elif op == "curveTo":
            p0 = current[-1]
            p1, p2, p3 = (np.array(p, float) / upm for p in args)
            for k in range(1, CURVE_STEPS + 1):
                t = k / CURVE_STEPS
                current.append((1 - t) ** 3 * p0 + 3 * (1 - t) ** 2 * t * p1 + 3 * (1 - t) * t * t * p2 + t ** 3 * p3)
        elif op in ("closePath", "endPath"):
            if current:
                if np.linalg.norm(current[-1] - current[0]) > 1e-12:
                    current.append(current[0])
                result.append(np.array(current))
            current = []
    return result


def signed_distance(polys, xs, ys):
    """Signed distance (em, inside positive) at the grid of points xs x ys."""
    px, py = np.meshgrid(xs, ys)
    p = np.stack([px.ravel(), py.ravel()], axis=1)
    best = np.full(len(p), np.inf)
    winding = np.zeros(len(p), int)
    for poly in polys:
        a = poly[:-1]
        b = poly[1:]
        ab = b - a
        lengths = np.einsum("ij,ij->i", ab, ab)
        lengths[lengths == 0] = 1e-30
        for start in range(0, len(a), 256):
            sa, sab, sl = a[start:start + 256], ab[start:start + 256], lengths[start:start + 256]
            ap = p[:, None, :] - sa[None, :, :]
            t = np.clip(np.einsum("nmk,mk->nm", ap, sab) / sl[None, :], 0, 1)
            closest = sa[None, :, :] + t[..., None] * sab[None, :, :]
            d = np.sqrt(((p[:, None, :] - closest) ** 2).sum(axis=2))
            best = np.minimum(best, d.min(axis=1))
            # Non-zero winding: upward crossings count +1, downward -1.
            y0 = sa[:, 1][None, :]
            y1 = (sa + sab)[:, 1][None, :]
            x0 = sa[:, 0][None, :]
            x1 = (sa + sab)[:, 0][None, :]
            yy = p[:, 1][:, None]
            xx = p[:, 0][:, None]
            up = (y0 <= yy) & (y1 > yy)
            down = (y0 > yy) & (y1 <= yy)
            with np.errstate(divide="ignore", invalid="ignore"):
                cross_x = x0 + (yy - y0) * (x1 - x0) / (y1 - y0)
            right = cross_x > xx
            winding += (up & right).sum(axis=1) - (down & right).sum(axis=1)
    sign = np.where(winding != 0, 1.0, -1.0)
    return (best * sign).reshape(len(ys), len(xs))


def main():
    font = TTFont(sys.argv[1])
    upm = font["head"].unitsPerEm
    cmap = font.getBestCmap()
    glyph_set = font.getGlyphSet()
    hmtx = font["hmtx"]
    glyphs = {}
    cells = []
    reference = {}
    if len(sys.argv) > 4:
        ref = json.load(open(sys.argv[4]))
        if ref["atlas"]["distanceRange"] != RANGE or ref["atlas"]["size"] != PX:
            raise SystemExit("The reference atlas has another range or size")
        for g in ref["glyphs"]:
            reference[g["unicode"]] = g
    for first, end in RANGES:
        for cp in range(first, end):
            if cp in reference:
                g = reference[cp]
                if "atlasBounds" in g:
                    plane = g["planeBounds"]
                    bounds = g["atlasBounds"]
                    glyphs[cp] = {"advance": g["advance"], "page": 0,
                                  "plane": [plane["left"], plane["bottom"], plane["right"], plane["top"]],
                                  "bounds": [bounds["left"], bounds["bottom"], bounds["right"], bounds["top"]]}
                else:
                    glyphs[cp] = {"advance": g["advance"]}
                continue
            name = cmap.get(cp)
            if name is None:
                continue
            advance = hmtx[name][0] / upm
            polys = contours(glyph_set, name, upm)
            if not polys:
                glyphs[cp] = {"advance": advance}
                continue
            # The ink box: the outline's exact bounds, as the reference's atlas generator takes them.
            bounds_pen = BoundsPen(glyph_set)
            glyph_set[name].draw(bounds_pen)
            x0, y0, x1, y1 = (v / upm for v in bounds_pen.bounds)
            w = (x1 - x0 + 2 * PAD) * PX
            h = (y1 - y0 + 2 * PAD) * PX
            wide = math.ceil(w - 1e-9)
            high = math.ceil(h - 1e-9)
            left = x0 - PAD - (wide - w) / PX / 2
            bottom = y0 - PAD - (high - h) / PX / 2
            right = left + wide / PX
            top = bottom + high / PX
            xs = left + np.arange(wide + 1) / PX
            ys = top - np.arange(high + 1) / PX
            sdf = signed_distance(polys, xs, ys)
            value = np.clip(0.5 + sdf * PX / RANGE, 0, 1)
            grey = np.round(value * 255).astype(np.uint8)
            cells.append((cp, np.stack([grey, grey, grey], axis=2)))
            glyphs[cp] = {"advance": advance, "page": 1, "plane": [left, bottom, right, top], "size": [wide, high]}
    # Shelf packing, a texel of air between cells.
    x = y = shelf = 0
    places = {}
    for cp, cell in sorted(cells, key=lambda c: -c[1].shape[0]):
        ch, cw = cell.shape[:2]
        if x + cw > ATLAS_WIDTH:
            x = 0
            y += shelf + 1
            shelf = 0
        places[cp] = (x, y)
        x += cw + 1
        shelf = max(shelf, ch)
    height = 1
    needed = y + shelf
    while height < needed:
        height *= 2
    atlas = np.zeros((height, ATLAS_WIDTH, 3), np.uint8)
    for cp, cell in cells:
        ax, ay = places[cp]
        atlas[ay:ay + cell.shape[0], ax:ax + cell.shape[1]] = cell
        glyphs[cp]["atlas"] = [ax, ay]
    Image.fromarray(atlas, "RGB").save(sys.argv[2], optimize=True)
    hhea = font["hhea"]
    meta = {"pixelsPerEm": PX, "distanceRange": RANGE, "width": ATLAS_WIDTH, "height": height,
            "reference": {"width": ref["atlas"]["width"], "height": ref["atlas"]["height"]} if reference else None,
            "ascender": hhea.ascent / upm, "glyphs": {str(cp): g for cp, g in sorted(glyphs.items())}}
    with open(sys.argv[3], "w") as out:
        json.dump(meta, out, separators=(",", ":"))


if __name__ == "__main__":
    main()
