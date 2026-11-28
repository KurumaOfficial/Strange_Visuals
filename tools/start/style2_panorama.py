#!/usr/bin/env python3
"""Cuts the six faces of the style 2 menu panorama out of its backdrop picture.

The reference turns a menu picture that is not 2:1 into a cube map: four side faces, each a window
of the picture (72 % of its width, its whole height, centred at 0.75, 0.25, 0.5 and 1.0 of the
width and mirrored past the edges), and two caps, each a strip 14 % high across the whole width
(centred at 0.16 and 0.84 of the height), the sides softened by a box blur of radius 3 and the caps by two
passes of radius 10. Faces are 1024 square (the picture's short side, between 256 and 1024).

This script writes the same faces as files for the game's own cube map loader, which reads the
faces of layer 0..5 from the files _1, _3, _5, _4, _0, _2 (that is the loader's order).

Usage: style2_panorama.py <picture.png> <output directory>
"""
import sys
from pathlib import Path

import numpy as np
from PIL import Image

LAYER_FILE = [1, 3, 5, 4, 0, 2]


def lerp(a, b, t):
    """The reference's colour lerp: every channel rounded half up."""
    t = np.float32(t)
    return np.floor(a.astype(np.float32) + (b.astype(np.float32) - a.astype(np.float32)) * t + np.float32(0.5)).astype(np.int32)


def bilinear(img, xs, ys, wrap_x):
    """Samples img (h, w, 3 ints) at float32 positions xs, ys (2-D arrays)."""
    h, w = img.shape[:2]
    if wrap_x:
        sx = np.mod(xs, np.float32(w)).astype(np.float32)
    else:
        sx = np.clip(xs, 0.0, np.float32(w - 1))
    sy = np.clip(ys, 0.0, np.float32(h - 1))
    x0 = np.floor(sx).astype(np.int64)
    y0 = np.floor(sy).astype(np.int64)
    x1 = (x0 + 1) % w if wrap_x else np.minimum(w - 1, x0 + 1)
    y1 = np.minimum(h - 1, y0 + 1)
    tx = (sx - x0)[..., None]
    ty = (sy - y0)[..., None]
    top = lerp(img[y0, x0], img[y0, x1], tx)
    bottom = lerp(img[y1, x0], img[y1, x1], tx)
    return lerp(top, bottom, ty)


def mirror(values, size):
    period = np.float32((size - 1) * 2)
    wrapped = np.mod(values, period).astype(np.float32)
    return np.where(wrapped <= size - 1, wrapped, period - wrapped).astype(np.float32)


def side(img, size, centre_x):
    h, w = img.shape[:2]
    cx = np.float32(w) * np.float32(centre_x)
    cy = np.float32(h) * np.float32(0.54)
    sw = max(np.float32(1), np.float32(w) * np.float32(0.72))
    sh = max(np.float32(1), np.float32(h) * np.float32(1.0))
    f = (np.arange(size, dtype=np.float32) + np.float32(0.5)) / np.float32(size) - np.float32(0.5)
    xs = mirror(cx + f * sw, w)
    ys = cy + f * sh
    return bilinear(img, np.broadcast_to(xs[None, :], (size, size)), np.broadcast_to(ys[:, None], (size, size)), False)


def cap(img, size, centre_y):
    h, w = img.shape[:2]
    cy = np.float32(h) * np.float32(centre_y)
    sh = max(np.float32(1), np.float32(h) * np.float32(0.14))
    f = (np.arange(size, dtype=np.float32) + np.float32(0.5)) / np.float32(size) - np.float32(0.5)
    ys = cy + f * sh
    xs = (np.arange(size, dtype=np.float32) + np.float32(0.5)) * np.float32(w) / np.float32(size)
    return bilinear(img, np.broadcast_to(xs[None, :], (size, size)), np.broadcast_to(ys[:, None], (size, size)), True)


def box_axis(img, radius, axis):
    """Mean over 2 * radius + 1 samples with clamped edges, integer division as the reference."""
    n = img.shape[axis]
    pad = [(0, 0)] * img.ndim
    pad[axis] = (radius, radius)
    padded = np.pad(img.astype(np.int64), pad, mode="edge")
    csum = np.cumsum(padded, axis=axis)
    zero_shape = list(csum.shape)
    zero_shape[axis] = 1
    csum = np.concatenate([np.zeros(zero_shape, dtype=np.int64), csum], axis=axis)
    window = 2 * radius + 1
    upper = np.take(csum, np.arange(window, n + window), axis=axis)
    lower = np.take(csum, np.arange(0, n), axis=axis)
    return ((upper - lower) // window).astype(np.int32)


def soften(face, radius, passes):
    for _ in range(passes):
        face = box_axis(box_axis(face, radius, 1), radius, 0)
    return face


def main():
    source, out = Path(sys.argv[1]), Path(sys.argv[2])
    img = np.asarray(Image.open(source).convert("RGB"), dtype=np.int32)
    h, w = img.shape[:2]
    size = min(1024, max(256, min(w, h)))
    faces = [
        soften(side(img, size, 0.75), 3, 1),
        soften(side(img, size, 0.25), 3, 1),
        soften(cap(img, size, 0.16), 10, 2),
        soften(cap(img, size, 0.84), 10, 2),
        soften(side(img, size, 0.50), 3, 1),
        soften(side(img, size, 1.00), 3, 1),
    ]
    out.mkdir(parents=True, exist_ok=True)
    for layer, face in enumerate(faces):
        # RGBA: the game's image reader refuses three-channel PNGs.
        Image.fromarray(face.astype(np.uint8), "RGB").convert("RGBA").save(out / f"panorama_{LAYER_FILE[layer]}.png", optimize=True)


if __name__ == "__main__":
    main()
