#!/usr/bin/env python3
"""Checks the client's style 7 shaders against style 7's own shaders, output for output.

Both are compiled on the same GPU driver and drawn with the same quads: style 7's "rect/rectangle"
with the vertex data its AdvancedRectRenderer writes (float colours per corner, size, radius in its
order, mix, alpha, mode, border, type, no scissor) and the client's "style7_rect" with the same values
packed as Style7RectElement packs them (size, radius and opacity as float bits, flags in the normal's
bytes). Then style 7's "font/text" against the client's "style4_text" vertices with "style7_text", glyph
quads of the Google Sans atlas placed as both place them. Every pixel, colour and alpha, is
compared; pixels both leave fully clear are equal whatever colour a discard would have left.

    python3 tools/verify/style7_port_check.py STYLE7_SHADER_DIR CLIENT_SHADER_DIR FONT_DIR
"""
import json
import re
import struct
import sys
from pathlib import Path

import moderngl
import numpy as np
from PIL import Image

CTX = moderngl.create_standalone_context(backend="egl")
FW, FH = 640, 360
SCALE = 2.4
f32 = np.float32


def proj(fw, fh):
    return np.array([[2 / fw, 0, 0, -1], [0, -2 / fh, 0, 1], [0, 0, 1, 0], [0, 0, 0, 1]], dtype="f4")


def style7_source(shader_dir, path):
    text = (shader_dir / path).read_text()
    return re.sub(r"#include<(\w+)>", lambda m: (shader_dir / "include" / f"{m.group(1)}.glsl").read_text(), text)


def float_bits(value):
    return struct.unpack("<I", struct.pack("<f", value))[0]


def short_pair(bits):
    return np.int16(np.uint16(bits & 0xFFFF)), np.int16(np.uint16(bits >> 16))


def unit(argb):
    # Style 7's RenderColors.normalizeInto: each channel over 255 in float.
    return [float(f32(argb >> s & 255) / f32(255.0)) for s in (16, 8, 0, 24)]


def target(texture=None):
    fbo = CTX.simple_framebuffer((FW, FH), components=4)
    fbo.use()
    CTX.clear(0, 0, 0, 0)
    if texture is not None:
        texture.use(0)
    return fbo


def read(fbo):
    return np.frombuffer(fbo.read(components=4), dtype=np.uint8).reshape(FH, FW, 4)


def place(x, y, w, h):
    # The menu's pose: units times 2.4 from an offset, transformed on the CPU as both do.
    ox, oy = f32(37.3), f32(21.7)
    s = f32(SCALE)
    return (ox + s * f32(x), oy + s * f32(y), ox + s * f32(x + w), oy + s * f32(y + h))


def style7_rect(shader_dir, case, texture):
    prog = CTX.program(vertex_shader=style7_source(shader_dir, "core/rect/rectangle.vsh"),
                       fragment_shader=style7_source(shader_dir, "core/rect/rectangle.fsh"))
    projection = CTX.buffer(proj(FW, FH).T.flatten().astype("f4").tobytes())
    prog["ProjMat"].binding = 3
    projection.bind_to_uniform_block(3)
    prog["ModelViewMat"].value = tuple(np.eye(4, dtype="f4").flatten())
    if "uTexture" in prog:
        prog["uTexture"].value = 0
    x0, y0, x1, y1 = place(case["x"], case["y"], case["w"], case["h"])
    tl, tr, bl, br = case["corners"]
    r = case["radius"]
    # Style 7's Vector4f radius (top-left, top-right, bottom-left, bottom-right) goes in as (x, z, y, w).
    radius = (r[0], r[2], r[1], r[3])
    kind = case["kind"]
    rtype = 1 if kind in ("blur", "texture", "glass") else 3 if kind == "shadow" else 0
    mix = case.get("mix", 0.95) if kind in ("blur", "glass") else case["sigma"] if kind == "shadow" else 0.0
    mode = -1.0 if kind == "glass" else 0.0
    alpha = case.get("opacity", unit(tr)[3])
    if kind in ("blur", "glass"):
        # BlurredRectRenderer's alpha is its first colour's (the top-left; the client's glass is white there).
        alpha = unit(tr)[3] if kind == "blur" else unit(tl)[3]
    border = case.get("border", 0.0)
    if kind == "shadow":
        border = case["sigma"] * 3.0
    if kind in ("blur", "glass"):
        uv = lambda px, py: (px / FW, 1.0 - py / FH)
    else:
        uv = None
    rows = []
    for vx, vy, cu, cv in ((x0, y0, 0, 1), (x0, y1, 0, 0), (x1, y1, 1, 0), (x1, y0, 1, 1)):
        u, v = uv(vx, vy) if uv else (cu, cv)
        rows.append(struct.pack("<3f16f2f2f4f4f4ff4f", vx, vy, 0, *unit(tr), *unit(tl), *unit(br), *unit(bl),
                                u, v, case["w"], case["h"], *radius, mix, alpha, mode, border,
                                *unit(case.get("border_color", 0)), rtype, -100000.0, -100000.0, 100000.0, 100000.0))
    vbo = CTX.buffer(b"".join(rows))
    ibo = CTX.buffer(np.array([0, 1, 2, 2, 3, 0], dtype="i4").tobytes())
    names = ["Position", "TopRightColor0", "TopLeftColor0", "BottomRightColor0", "BottomLeftColor0", "UV0", "Size0",
             "Radius0", "Mix0", "Alpha0", "Mode0", "BorderWidth0", "BorderColor0", "Type0", "Scissor0"]
    parts = ["3f", "4f", "4f", "4f", "4f", "2f", "2f", "4f", "1f", "1f", "1f", "1f", "4f", "1f", "4f"]
    present = [n for n in names if n in prog]
    layout = " ".join(p if n in present else "%dx" % (4 * int(p[0])) for p, n in zip(parts, names))
    vao = CTX.vertex_array(prog, [(vbo, layout, *present)], ibo)
    fbo = target(texture)
    vao.render(moderngl.TRIANGLES)
    return read(fbo)


def client_rect(shader_dir, case, texture):
    source = (shader_dir / "style7_rect.fsh").read_text()
    if case["kind"] in ("blur", "texture", "glass"):
        source = source.replace("#version 330\n", "#version 330\n#define STYLE7_SAMPLED\n", 1)
    prog = CTX.program(vertex_shader=(shader_dir / "style7_rect.vsh").read_text(), fragment_shader=source)
    transforms = np.zeros(16 + 4 + 4 + 16, dtype="f4")
    transforms[0:16] = np.eye(4, dtype="f4").flatten()
    transforms[16:20] = 1.0
    transforms[24:40] = np.eye(4, dtype="f4").flatten()
    block1 = CTX.buffer(transforms.tobytes())
    block2 = CTX.buffer(proj(FW, FH).T.flatten().astype("f4").tobytes())
    prog["DynamicTransforms"].binding = 1
    prog["Projection"].binding = 2
    block1.bind_to_uniform_block(1)
    block2.bind_to_uniform_block(2)
    if "Sampler0" in prog:
        prog["Sampler0"].value = 0
    x0, y0, x1, y1 = place(case["x"], case["y"], case["w"], case["h"])
    tl, tr, bl, br = case["corners"]
    kind = case["kind"]
    flags = {"plain": 0, "blur": 1, "texture": 2, "glass": 1 | 96, "shadow": 3}[kind]
    second = 0
    if case.get("border", 0) > 0:
        flags |= 4
        second = case["border_color"]
    if tl != tr:
        flags |= 8 if bl == tl else 16
        second = tr
    elif kind == "plain" and bl != tl:
        flags |= 24
        second = bl
    if kind == "texture":
        second = float_bits(case["opacity"])
    if kind == "glass":
        # The client's glass: white at the top, the first colour the bottom one, the mix as the second value.
        tl = bl
        second = float_bits(case["mix"])
    if kind == "shadow":
        second = float_bits(case["sigma"])
    if kind in ("glass", "shadow"):
        pass
    elif case.get("mix", 0.95) == 0.9:
        flags |= 32
    elif case.get("mix", 0.95) == 1.0:
        flags |= 64
    r = case["radius"]
    if r[0] and r[2] and r[0] != r[2]:
        # Two radii: the top corners take the first, the others the second (its bits in place of a colour).
        radius = r[0]
        corners = 1 | 2 | 16
        second = float_bits(r[2])
    else:
        radius = max(r)
        corners = (1 if r[0] else 0) | (2 if r[1] else 0) | (8 if r[2] else 0) | (4 if r[3] else 0)
    normal = (flags / 127.0, corners / 127.0, round(case.get("border", 0.0) * 10) / 127.0)
    rb = float_bits(radius)
    rows = []
    for vx, vy, u, v in ((x0, y0, 0, 0), (x0, y1, 0, 1), (x1, y1, 1, 1), (x1, y0, 1, 0)):
        rows.append(struct.pack("<3f4B2f2h2h3ff", vx, vy, case["w"], tl >> 16 & 255, tl >> 8 & 255, tl & 255,
                                tl >> 24 & 255, u, v, *short_pair(second), *short_pair(rb), *normal, case["h"]))
    vbo = CTX.buffer(b"".join(rows))
    ibo = CTX.buffer(np.array([0, 1, 2, 2, 3, 0], dtype="i4").tobytes())
    vao = CTX.vertex_array(prog, [(vbo, "3f 4f1 2f 2i2 2i2 3f f", "Position", "Color", "UV0", "UV1", "UV2", "Normal",
                                   "LineWidth")], ibo)
    fbo = target(texture)
    vao.render(moderngl.TRIANGLES)
    return read(fbo)


def compare(label, a, b):
    clear = (a[..., 3] == 0) & (b[..., 3] == 0)
    a = a.copy()
    b = b.copy()
    a[clear] = 0
    b[clear] = 0
    diff = np.abs(a.astype(int) - b.astype(int))
    exact = np.count_nonzero(diff.max(axis=2) == 0)
    total = diff.shape[0] * diff.shape[1]
    print(f"{label}: {exact} of {total} pixels identical, largest difference {diff.max()}")
    return diff.max()


def rect_cases():
    white = 0xFFFFFFFF
    s = lambda a: int(a * 255) << 24
    return [
        dict(label="window panel", kind="blur", x=0, y=0, w=425, h=120, radius=(10, 10, 10, 10),
             corners=(0xFF080808,) * 4),
        dict(label="sidebar, left corners", kind="blur", x=3.3, y=1.7, w=100, h=120, radius=(10, 0, 10, 0),
             corners=(s(30 / 255) | 0xFFFFFF,) * 4),
        dict(label="card with border", kind="blur", x=10.25, y=5.5, w=150.83, h=33, radius=(4, 4, 4, 4),
             corners=(s(0.05) | 0xFFFFFF,) * 4, border=1.0, border_color=s(0.08) | 0xECECF0),
        dict(label="top bar box", kind="plain", x=4.1, y=7.9, w=189.22, h=27, radius=(4, 4, 4, 4),
             corners=(s(0.01) | 0xFFFFFF,) * 4, border=1.0, border_color=s(0.06) | 0xFFFFFF),
        dict(label="indicator", kind="plain", x=7, y=66, w=86, h=20, radius=(4, 4, 4, 4), corners=(white,) * 4),
        dict(label="switch knob", kind="plain", x=60.4, y=40.2, w=6.25, h=6.25, radius=(2.0833333,) * 4,
             corners=(s(0.9) | 0xECECF0,) * 4),
        dict(label="state dot", kind="plain", x=140.6, y=5, w=2.5, h=2.5, radius=(0.3,) * 4, corners=(0xFFECECF0,) * 4),
        dict(label="swatch across", kind="plain", x=20.2, y=30.4, w=16, h=9, radius=(2, 2, 2, 2),
             corners=(s(0.28) | 0x555555, s(0.28) | 0x1C1C1C, s(0.28) | 0x555555, s(0.28) | 0x1C1C1C)),
        dict(label="colour field", kind="plain", x=8.6, y=12.3, w=140.6, h=34, radius=(2, 2, 2, 2),
             corners=(0xFFFFFFFF, 0xFF00FF55, 0xFF000000, 0xFF000000)),
        dict(label="colour field half shown", kind="plain", x=8.6, y=60.3, w=140.6, h=34, radius=(2, 2, 2, 2),
             corners=(0x80FFFFFF, 0x8000FF55, 0x80000000, 0x80000000)),
        dict(label="HUD panel", kind="blur", mix=0.9, x=12.3, y=6.1, w=118.8, h=60.72, radius=(7.2,) * 4,
             corners=(0xFF080808,) * 4),
        dict(label="HUD header, two radii", kind="blur", mix=0.9, x=12.3, y=6.1, w=118.8, h=26.64,
             radius=(6.6, 6.6, 7.2, 7.2), corners=(s(25 / 255) | 0xFFFFFF,) * 4),
        dict(label="HUD value badge", kind="blur", mix=0.9, x=90.4, y=40.3, w=21.5, h=15.6, radius=(3.6,) * 4,
             corners=(s(0.2) | 0xFFFFFF,) * 4, border=1.2, border_color=s(0.1) | 0xFFFFFF),
        dict(label="HUD dot", kind="blur", mix=1.0, x=120.3, y=13.3, w=3, h=3, radius=(0.9,) * 4,
             corners=(0xFFFFFFFF,) * 4),
        dict(label="start glass at rest", kind="glass", mix=0.03, x=20.3, y=30.6, w=120, h=30.5, radius=(11,) * 4,
             corners=(white, white, 0xFFBDBDBD, 0xFFBDBDBD)),
        dict(label="start glass hovered half", kind="glass", mix=0.03 + 0.97 * 0.4137, x=150.1, y=30.6, w=120,
             h=30.5, radius=(11,) * 4, corners=(white, white, 0xFFBDBDBD, 0xFFBDBDBD)),
        dict(label="start glass hovered", kind="glass", mix=1.0, x=20.3, y=80.2, w=251, h=30, radius=(11,) * 4,
             corners=(white, white, 0xFFBDBDBD, 0xFFBDBDBD)),
        dict(label="start button shadow", kind="shadow", sigma=13.75, x=20.3 - 41.25, y=30.6 - 41.25, w=120 + 82.5,
             h=30.5 + 82.5, radius=(11,) * 4, corners=(0x8C000000,) * 4),
        dict(label="small shadow", kind="shadow", sigma=4.0, x=200.0, y=100.0, w=30 + 24, h=30 + 24, radius=(15,) * 4,
             corners=(0x8C000000,) * 4),
        dict(label="exit slider fill down", kind="plain", x=40.5, y=150.5, w=95.3, h=29, radius=(10.5,) * 4,
             corners=(0x1AFFFFFF, 0x1AFFFFFF, 0x1ABDBDBD, 0x1ABDBDBD)),
        dict(label="hue bar", kind="texture", x=8.6, y=100.2, w=140.6, h=5, radius=(1.4,) * 4, corners=(white,) * 4,
             opacity=0.7310000),
    ]


def text_check(style7_dir, client_dir, font_dir):
    atlas = json.loads((font_dir / "google_sans_medium.json").read_text())
    image = Image.open(font_dir / "google_sans_medium.png").convert("RGBA")
    texture = CTX.texture(image.size, 4, image.tobytes())
    texture.filter = (moderngl.LINEAR, moderngl.LINEAR)
    glyphs = {g["unicode"]: g for g in atlas["glyphs"]}
    aw, ah = atlas["atlas"]["width"], atlas["atlas"]["height"]
    baseline = f32(atlas["metrics"]["lineHeight"]) + f32(atlas["metrics"]["descender"])
    worst = 0
    for text, size, color in (("Kuruma Visuals", 6.2, 0xFFFFFFFF), ("Модули интерфейса", 6.75, 0x66808080),
                              ("Damage Numbers 0.7", 8.0, 0xD9ECECF0), ("Search..", 6.48, 0x72808080)):
        quads = []
        pen = f32(5.3)
        top = f32(9.7)
        base = top + baseline * f32(size)
        for ch in text:
            g = glyphs.get(ord(ch))
            if g is None:
                continue
            if "planeBounds" in g:
                p, b = g["planeBounds"], g["atlasBounds"]
                gt = base - f32(p["top"]) * f32(size)
                gw = (f32(p["right"]) - f32(p["left"])) * f32(size)
                gh = (f32(p["top"]) - f32(p["bottom"])) * f32(size)
                u0, u1 = f32(b["left"]) / f32(aw), f32(b["right"]) / f32(aw)
                v0, v1 = f32(1) - f32(b["top"]) / f32(ah), f32(1) - f32(b["bottom"]) / f32(ah)
                quads.append((pen, gt, pen + gw, gt + gh, u0, v0, u1, v1))
            pen += f32(g["advance"]) * f32(size)
        s = f32(SCALE)

        def screen(x, y):
            return f32(37.3) + s * x, f32(21.7) + s * y

        # Style 7's text shader.
        prog = CTX.program(vertex_shader=style7_source(style7_dir, "core/font/text.vsh"),
                           fragment_shader=style7_source(style7_dir, "core/font/text.fsh"))
        projection = CTX.buffer(proj(FW, FH).T.flatten().astype("f4").tobytes())
        prog["ProjMat"].binding = 3
        projection.bind_to_uniform_block(3)
        prog["ModelViewMat"].value = tuple(np.eye(4, dtype="f4").flatten())
        prog["uRange"].value = float(atlas["atlas"]["distanceRange"])
        prog["uTexture"].value = 0
        rows = []
        for x0, y0, x1, y1, u0, v0, u1, v1 in quads:
            for gx, gy, gu, gv in ((x0, y0, u0, v0), (x0, y1, u0, v1), (x1, y1, u1, v1), (x1, y0, u1, v0)):
                px, py = screen(gx, gy)
                rows.append(struct.pack("<3f2f4f3f4f4f4f", px, py, 0, gu, gv, *unit(color), 0.0, 0.7, 0.0,
                                        *unit(0xFFFFFFFF), -1000000.0, 1000000.0, 0.0, 0.0,
                                        -100000.0, -100000.0, 100000.0, 100000.0))
        idx = []
        for q in range(len(quads)):
            idx += [q * 4, q * 4 + 1, q * 4 + 2, q * 4 + 2, q * 4 + 3, q * 4]
        names = ["Position", "UV0", "Color", "Style0", "OutlineColor0", "Fade0", "Scissor0"]
        parts = ["3f", "2f", "4f", "3f", "4f", "4f", "4f"]
        present = [n for n in names if n in prog]
        layout = " ".join(p if n in present else "%dx" % (4 * int(p[0])) for p, n in zip(parts, names))
        vao = CTX.vertex_array(prog, [(CTX.buffer(b"".join(rows)), layout, *present)],
                               CTX.buffer(np.array(idx, dtype="i4").tobytes()))
        fbo = target(texture)
        vao.render(moderngl.TRIANGLES)
        reference = read(fbo)
        # The client's style 4 text vertices with the style 7 text shader.
        prog = CTX.program(vertex_shader=(client_dir / "style4_text.vsh").read_text(),
                           fragment_shader=(client_dir / "style7_text.fsh").read_text())
        transforms = np.zeros(16 + 4 + 4 + 16, dtype="f4")
        transforms[0:16] = np.eye(4, dtype="f4").flatten()
        transforms[16:20] = 1.0
        transforms[24:40] = np.eye(4, dtype="f4").flatten()
        b1 = CTX.buffer(transforms.tobytes())
        b2 = CTX.buffer(proj(FW, FH).T.flatten().astype("f4").tobytes())
        prog["DynamicTransforms"].binding = 1
        prog["Projection"].binding = 2
        b1.bind_to_uniform_block(1)
        b2.bind_to_uniform_block(2)
        prog["Sampler0"].value = 0
        smooth = float_bits(0.7)
        rows = []
        for x0, y0, x1, y1, u0, v0, u1, v1 in quads:
            for gx, gy, gu, gv, far in ((x0, y0, u0, v0, 0), (x0, y1, u0, v1, 16384), (x1, y1, u1, v1, 16384),
                                        (x1, y0, u1, v0, 0)):
                px, py = screen(gx, gy)
                rows.append(struct.pack("<3f4B2f2h2h3ff", px, py, 0, color >> 16 & 255, color >> 8 & 255,
                                        color & 255, color >> 24 & 255, gu, gv, 0, far, *short_pair(smooth),
                                        0.0, 0.0, 0.0, 1.0))
        vao = CTX.vertex_array(prog, [(CTX.buffer(b"".join(rows)), "3f 4f1 2f 2i2 2i2 3f f", "Position", "Color", "UV0",
                                       "UV1", "UV2", "Normal", "LineWidth")],
                               CTX.buffer(np.array(idx, dtype="i4").tobytes()))
        fbo = target(texture)
        vao.render(moderngl.TRIANGLES)
        client = read(fbo)
        worst = max(worst, compare(f"text '{text}' {size}", reference, client))
    return worst


def main():
    style7_dir, client_dir, font_dir = (Path(p) for p in sys.argv[1:4])
    rng = np.random.default_rng(7)
    scene = CTX.texture((FW, FH), 4, rng.integers(0, 256, (FH, FW, 4), dtype=np.uint8).tobytes())
    scene.filter = (moderngl.LINEAR, moderngl.LINEAR)
    hue = Image.open(client_dir.parent.parent / "textures" / "style7" / "hue.png").convert("RGBA")
    hue_texture = CTX.texture(hue.size, 4, hue.tobytes())
    hue_texture.filter = (moderngl.LINEAR, moderngl.LINEAR)
    hue_texture.repeat_x = False
    hue_texture.repeat_y = False
    worst = 0
    for case in rect_cases():
        tex = scene if case["kind"] in ("blur", "glass") else hue_texture if case["kind"] == "texture" else None
        worst = max(worst, compare(case["label"], style7_rect(style7_dir, case, tex), client_rect(client_dir, case, tex)))
    worst = max(worst, text_check(style7_dir, client_dir, font_dir))
    print("all identical" if worst == 0 else f"largest difference {worst}")
    sys.exit(0 if worst == 0 else 1)


if __name__ == "__main__":
    main()
