#!/usr/bin/env python3
"""Checks the client's style 4 text shader against the reference's "msdf_font" shader.

Both draw the same glyphs from the reference's own atlas (so only the shaders differ), on the same
GPU driver, blended over a clear target as the game blends: white text shaded towards the foot,
grey flat text, and a pass of the soft shadow. The reference's quads get its vertex colours (the
glyph's place across lands in blue, so its shader reads 0 across), the client's get the client's
packing. Every pixel, colour and alpha, is compared.

    python3 tools/verify/style4_text_port_check.py REFERENCE_SHADER_DIR REFERENCE_FONT_DIR CLIENT_SHADER_DIR
"""
import json
import struct
import sys
from pathlib import Path

import moderngl
import numpy as np
from PIL import Image

CTX = moderngl.create_standalone_context(backend="egl")
F = np.float32
W, H = 320, 64


def proj():
    return np.array([[2 / W, 0, 0, -1], [0, -2 / H, 0, 1], [0, 0, 1, 0], [0, 0, 0, 1]], dtype="f4")


def glyph_quads(atlas, text, size, x, y):
    """The reference's placement (MSDFFont.b, Glyph.a) in float, as Java computes it."""
    glyphs = {g["unicode"]: g for g in atlas["glyphs"]}
    aw, ah = atlas["atlas"]["width"], atlas["atlas"]["height"]
    ascender = F(atlas["metrics"]["lineHeight"]) + F(atlas["metrics"]["descender"])
    size = F(size)
    baseline = F(y) + ascender * size
    pen = F(x)
    quads = []
    for ch in text:
        g = glyphs.get(ord(ch))
        if g is None:
            continue
        pb, ab = g.get("planeBounds"), g.get("atlasBounds")
        if pb:
            top_pos = F(pb["top"])
            width = F(pb["right"]) - F(pb["left"])
            height = F(pb["top"]) - F(pb["bottom"])
            y0 = baseline - top_pos * size
            w = width * size
            h = height * size
            u0, u1 = F(ab["left"]) / F(aw), F(ab["right"]) / F(aw)
            v0, v1 = F(1) - F(ab["top"]) / F(ah), F(1) - F(ab["bottom"]) / F(ah)
            quads.append((pen, y0, pen + w, y0 + h, u0, v0, u1, v1))
        pen = pen + (F(g["advance"]) * size + F(0)) + F(-0.3)
    return quads


def render(prog, data, fmt, attrs, texture):
    vbo = CTX.buffer(data)
    n_quads = len(data) // VERTEX_SIZE[fmt] // 4
    indices = []
    for q in range(n_quads):
        b = q * 4
        indices += [b, b + 1, b + 2, b + 2, b + 3, b]
    ibo = CTX.buffer(np.array(indices, dtype="i4").tobytes())
    vao = CTX.vertex_array(prog, [(vbo, fmt, *attrs)], ibo)
    fbo = CTX.simple_framebuffer((W, H), components=4)
    fbo.use()
    CTX.clear(0, 0, 0, 0)
    CTX.enable(moderngl.BLEND)
    CTX.blend_func = (moderngl.SRC_ALPHA, moderngl.ONE_MINUS_SRC_ALPHA, moderngl.ONE, moderngl.ONE_MINUS_SRC_ALPHA)
    texture.use(0)
    vao.render(moderngl.TRIANGLES)
    return np.frombuffer(fbo.read(components=4), dtype=np.uint8).reshape(H, W, 4)


VERTEX_SIZE = {"3f 2f 4f1": 12 + 8 + 4, "3f 4f1 2f 2i2 2i2 3f f": 12 + 4 + 8 + 4 + 4 + 12 + 4}


def reference(shader_dir, texture, quads, color, alpha, gradient, smoothness):
    prog = CTX.program(vertex_shader=(shader_dir / "msdf_font.vsh").read_text(),
                       fragment_shader=(shader_dir / "msdf_font.fsh").read_text())
    prog["ModelViewMat"].value = tuple(np.eye(4, dtype="f4").flatten())
    prog["ProjMat"].value = tuple(proj().T.flatten())
    rgba = [F(color >> s & 255) / F(255) for s in (16, 8, 0, 24)]
    values = {"Range": 12.0, "Thickness": 0.0, "Smoothness": float(smoothness), "Outline": 0,
              "TextColor": (float(rgba[0]), float(rgba[1]), float(rgba[2]), float(rgba[3] * F(alpha))),
              "UseGradient": 1 if gradient else 0, "GradientColor1": tuple(float(F(31) / F(255)) for _ in range(3)) + (1.0,),
              "GradientColor2": (1.0, 1.0, 1.0, 1.0), "GradientCenter": (0.5, 1.0), "Sampler0": 0}
    for key, value in values.items():
        if key in prog:
            prog[key].value = value
    rows = []
    for x0, y0, x1, y1, u0, v0, u1, v1 in quads:
        # Glyph.a: alpha 255; corners 0x000000, 0x00FF00, 0x00FFFF, 0x0000FF as R, G, B.
        for px, py, u, v, c in ((x0, y0, u0, v0, (0, 0, 0)), (x0, y1, u0, v1, (0, 255, 0)),
                                (x1, y1, u1, v1, (0, 255, 255)), (x1, y0, u1, v0, (0, 0, 255))):
            rows.append(struct.pack("<3f2f4B", px, py, 0, u, v, *c, 255))
    return render(prog, b"".join(rows), "3f 2f 4f1", ["Position", "UV0", "Color"], texture)


def client(shader_dir, texture, quads, color, alpha, gradient, smoothness):
    prog = CTX.program(vertex_shader=(shader_dir / "style4_text.vsh").read_text(),
                       fragment_shader=(shader_dir / "style4_text.fsh").read_text())
    transforms = np.zeros(40, dtype="f4")
    transforms[0:16] = np.eye(4, dtype="f4").flatten()
    transforms[16:20] = 1.0
    transforms[24:40] = np.eye(4, dtype="f4").flatten()
    b1 = CTX.buffer(transforms.tobytes())
    b2 = CTX.buffer(proj().T.flatten().astype("f4").tobytes())
    prog["DynamicTransforms"].binding = 1
    prog["Projection"].binding = 2
    b1.bind_to_uniform_block(1)
    b2.bind_to_uniform_block(2)
    prog["Sampler0"].value = 0
    bits = struct.unpack("<I", struct.pack("<f", float(F(smoothness))))[0]
    lo, hi = np.int16(np.uint16(bits & 0xFFFF)), np.int16(np.uint16(bits >> 16))
    r, g, b, a = color >> 16 & 255, color >> 8 & 255, color & 255, color >> 24 & 255
    shade = 1.0 if gradient else 0.0
    rows = []
    for x0, y0, x1, y1, u0, v0, u1, v1 in quads:
        for px, py, u, v, down in ((x0, y0, u0, v0, 0), (x0, y1, u0, v1, 16384), (x1, y1, u1, v1, 16384),
                                   (x1, y0, u1, v0, 0)):
            rows.append(struct.pack("<3f4B2f2h2h3ff", px, py, 0, r, g, b, a, u, v, 0, down, lo, hi, shade, 0, 0,
                                    float(F(alpha))))
    return render(prog, b"".join(rows), "3f 4f1 2f 2i2 2i2 3f f",
                  ["Position", "Color", "UV0", "UV1", "UV2", "Normal", "LineWidth"], texture)


def main():
    ref_dir, font_dir, client_dir = Path(sys.argv[1]), Path(sys.argv[2]), Path(sys.argv[3])
    atlas = json.load(open(font_dir / "unbounded-medium-atlas.json"))
    # Rows top first, as the game uploads images: v grows downwards.
    image = Image.open(font_dir / "unbounded-medium-atlas.png").convert("RGBA")
    texture = CTX.texture(image.size, 4, image.tobytes())
    texture.filter = (moderngl.LINEAR, moderngl.LINEAR)
    ok = True
    cases = [("white shaded", "System DLC 123", 16, 10.3, 12.7, 0xFFFFFFFF, 1.0, True, 0.4),
             ("grey flat", "Fog Distance", 13, 7.6, 30.25, 0x647E7E7E, 0.8, False, 0.4),
             ("shadow pass", "System DLC 123", 16, 10.3 + 1.2, 12.7 + 1.6 - 1.2, 0xFF000000,
              float(F(0.25) * F(0.9) / F(9)), False, float(F(0.4) + F(0.15) * F(2.0))),
             ("small", "Search...", 9, 3.5, 40.9, 0xFFFFFFFF, 0.6, True, 0.4)]
    for label, text, size, x, y, color, alpha, gradient, smooth in cases:
        quads = glyph_quads(atlas, text, size, x, y)
        a = reference(ref_dir, texture, quads, color, alpha, gradient, smooth)
        b = client(client_dir, texture, quads, color, alpha, gradient, smooth)
        diff = np.abs(a.astype(int) - b.astype(int))
        same = np.count_nonzero(diff.max(axis=2) == 0)
        inked = np.count_nonzero(a[..., 3] > 0)
        print(f"{label}: {same} of {W * H} pixels identical ({inked} inked), largest difference {diff.max()}")
        ok &= diff.max() == 0
    print("ALL IDENTICAL" if ok else "DIFFERENCES FOUND")


if __name__ == "__main__":
    main()
