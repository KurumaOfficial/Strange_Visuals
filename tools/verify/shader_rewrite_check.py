#!/usr/bin/env python3
"""Proves that a rewritten shader draws exactly what the text it replaced drew (ADR-0110).

The earlier text is read from git at a given revision, the new one from the working tree; both are
compiled on the same driver and drawn from the same vertices, textures and uniforms, and every byte
of every pixel (colour and alpha, cleared pixels included) is compared. Shaders covered:

* style4_glass - the glass panel: sizes from 20 x 20 to 1100 x 600 and narrow ones, corner radii
  0 to 24, sub-pixel positions, opacities, rim powers below and above 20, brightnesses, the panel
  and veil value sets and changed ones (no shadow, no softening, other corner curves, a negative
  shadow shift, no shadow softness), colour modulators, and four screens (a gradient with fine
  detail, white noise, one flat colour, a one-pixel checkerboard) of the framebuffer's size and of
  another size;
* style4_face - the skin face: sizes, positions, a different radius on every corner, tints and
  skins with clear and half-clear texels;
* style4_rect - every kind of shape (panel, light control, bracket, swatch, flat, outline) in the
  standard and silver themes with changed blends and grain, sizes from 5 x 2 to 1100 x 600, radii,
  margins, sub-pixel positions and opacities.

    python3 tools/verify/shader_rewrite_check.py [REVISION [SHADER_DIR]]

REVISION defaults to 3b3490b1, the last commit with the earlier text; SHADER_DIR to the module's
shader folder. Prints one line per case and
ALL IDENTICAL or the largest difference and where it is.
"""
import itertools
import struct
import subprocess
import sys
import tempfile
from pathlib import Path

import moderngl
import numpy as np

sys.path.insert(0, str(Path(__file__).parent))
import style4_rect_port_check as rect  # noqa: E402

CTX = rect.CTX
ROOT = Path(__file__).resolve().parents[2]
SHADERS = "modules/render/src/main/resources/assets/kuruma/shaders/core"
f = np.float32


def earlier(revision, names):
    folder = Path(tempfile.mkdtemp(prefix="shader-rewrite-"))
    for name in names:
        # Before ADR-0085 the files were named after their reference style: style4_* was system_*.
        text = subprocess.run(["git", "-C", str(ROOT), "show",
                               f"{revision}:{SHADERS}/{name.replace('style4_', 'system_')}"], check=True,
                              capture_output=True, text=True).stdout
        (folder / name).write_text(text)
    return folder


def program(folder, name):
    return CTX.program(vertex_shader=(folder / f"{name}.vsh").read_text(),
                       fragment_shader=(folder / f"{name}.fsh").read_text())


def bind_transforms(prog, fw, fh, modulator):
    transforms = np.zeros(16 + 4 + 4 + 16, dtype="f4")
    transforms[0:16] = np.eye(4, dtype="f4").flatten()
    transforms[16:20] = modulator
    transforms[24:40] = np.eye(4, dtype="f4").flatten()
    block1 = CTX.buffer(transforms.tobytes())
    block2 = CTX.buffer(rect.proj(fw, fh).T.flatten().astype("f4").tobytes())
    prog["DynamicTransforms"].binding = 1
    prog["Projection"].binding = 2
    block1.bind_to_uniform_block(1)
    block2.bind_to_uniform_block(2)
    return block1, block2


def render(prog, rows, fmt, attrs, fw, fh, textures):
    vbo = CTX.buffer(rows)
    ibo = CTX.buffer(np.array([0, 1, 2, 2, 3, 0], dtype="i4").tobytes())
    vao = CTX.vertex_array(prog, [(vbo, fmt, *attrs)], ibo)
    fbo = CTX.simple_framebuffer((fw, fh), components=4)
    fbo.use()
    CTX.clear(0.25, 0.5, 0.75, 0.125)
    for unit, texture in enumerate(textures):
        texture.use(unit)
    vao.render(moderngl.TRIANGLES)
    out = np.frombuffer(fbo.read(components=4), dtype=np.uint8).reshape(fh, fw, 4)
    for item in (vao, ibo, vbo, fbo):
        item.release()
    return out


def texture_of(data, nearest=True):
    texture = CTX.texture((data.shape[1], data.shape[0]), 4, np.ascontiguousarray(data[::-1]).tobytes())
    texture.filter = (moderngl.NEAREST, moderngl.NEAREST) if nearest else (moderngl.LINEAR, moderngl.LINEAR)
    texture.repeat_x = texture.repeat_y = False
    return texture


def screens(fw, fh):
    rng = np.random.default_rng(fw * 7919 + fh)
    y, x = np.mgrid[0:fh, 0:fw]
    gradient = np.zeros((fh, fw, 4), dtype=np.uint8)
    gradient[..., 0] = (x * 255 // max(fw - 1, 1)).astype(np.uint8)
    gradient[..., 1] = (y * 255 // max(fh - 1, 1)).astype(np.uint8)
    gradient[..., 2] = ((x // 3 + y // 5) % 2 * 160 + rng.integers(0, 60, size=(fh, fw))).astype(np.uint8)
    gradient[..., 3] = 255
    noise = rng.integers(0, 256, size=(fh, fw, 4), dtype=np.uint8)
    noise[..., 3] = 255
    flat = np.zeros((fh, fw, 4), dtype=np.uint8)
    flat[...] = (37, 141, 222, 255)
    checker = np.zeros((fh, fw, 4), dtype=np.uint8)
    checker[..., :3] = ((x + y) % 2 * 255)[..., None]
    checker[..., 3] = 255
    wide = rng.integers(0, 256, size=(int(fh * 1.5) + 3, int(fw * 1.25) + 5, 4), dtype=np.uint8)
    wide[..., 3] = 255
    return {"gradient": gradient, "noise": noise, "flat": flat, "checker": checker, "larger noise": wide}


# Glass values in texture order after the rim power and brightness: feather, roundness, bend,
# spread, drop, shade, haze.
PANEL = (2.0, 2.0, 0.5, 5.5, 2.0, 0.7, 2.0)
VEIL = (1.0, 4.0, 1.0, 10.0, 0.0, 0.0, 8.0)
SETS = {
    "panel": PANEL,
    "veil": VEIL,
    "no shadow": (2.0, 2.0, 0.5, 5.5, 2.0, 0.0, 2.0),
    "no softening": (2.0, 2.0, 0.5, 0.05, 2.0, 0.7, 2.0),
    "curve 3.7, sharp": (0.5, 3.7, 2.0, 3.0, -3.0, 1.0, 0.0),
    "curve 1.3, soft": (3.0, 1.3, 0.25, 12.0, 5.0, 0.4, 6.0),
}


def theme(rim, gain, values, block):
    data = bytearray(128 * 4)
    for offset, value in enumerate((rim, gain) + values):
        index = block + offset
        data[index * 4:index * 4 + 4] = struct.pack("<I", rect.float_bits(value))
    texture = CTX.texture((128, 1), 4, bytes(data))
    texture.filter = (moderngl.NEAREST, moderngl.NEAREST)
    return texture


def glass(folder, case, screen, modulator):
    w, h, radius, alpha, rim, gain, fx, fy, values, veil = case
    fw, fh = int(w + 40), int(h + 40)
    prog = program(folder, "style4_glass")
    keep = bind_transforms(prog, fw, fh, modulator)
    prog["Sampler0"].value = 0
    prog["Sampler1"].value = 1
    # The client's quad: the shadow's reach and two more past the panel, only with a shadow.
    margin = float(f(abs(f(values[4]))) + f(values[6]) + f(2.0)) if values[5] > 0.001 else 0.0
    x, y = 20 + fx, 20 + fy
    rbits, wbits, hbits = rect.float_bits(radius), rect.float_bits(w), rect.float_bits(h)
    r, g, b, a = rbits & 255, rbits >> 8 & 255, rbits >> 16 & 255, rbits >> 24 & 255
    span_x, span_y = f(w) + f(margin) * f(2), f(h) + f(margin) * f(2)
    left, top = f(x) - f(margin), f(y) - f(margin)
    right, bottom = left + span_x, top + span_y
    near, far_x, far_y = -f(margin), span_x - f(margin), span_y - f(margin)
    rows = []
    for px, py, lx, ly in ((left, top, near, near), (left, bottom, near, far_y), (right, bottom, far_x, far_y),
                           (right, top, far_x, near)):
        rows.append(struct.pack("<3f4B2f2h2h", px, py, 0, r, g, b, a, lx, ly,
                                np.int16(np.uint16(wbits & 0xFFFF)), np.int16(np.uint16(wbits >> 16)),
                                np.int16(np.uint16(hbits & 0xFFFF)), np.int16(np.uint16(hbits >> 16)))
                    + struct.pack("<3ff", 1.0 if veil else 0.0, 0, 0, alpha))
    themes = theme(rim, gain, values, 64 if veil else 54)
    out = render(prog, b"".join(rows), "3f 4f1 2f 2i2 2i2 3f f",
                 ["Position", "Color", "UV0", "UV1", "UV2", "Normal", "LineWidth"], fw, fh, [screen, themes])
    themes.release()
    prog.release()
    del keep
    return out


def skins():
    rng = np.random.default_rng(7)
    opaque = rng.integers(0, 256, size=(64, 64, 4), dtype=np.uint8)
    opaque[..., 3] = 255
    holes = opaque.copy()
    holes[8:16, 8:16, 3] = rng.choice([255, 255, 255, 0, 128, 1], size=(8, 8))
    return {"opaque skin": opaque, "skin with holes": holes}


def face(folder, case, skin, modulator):
    x, y, size, radii, tint = case
    fw = fh = int(size + 12)
    prog = program(folder, "style4_face")
    keep = bind_transforms(prog, fw, fh, modulator)
    prog["Sampler0"].value = 0
    left, top = f(x), f(y)
    right, bottom = f(x) + f(size), f(y) + f(size)
    cx, cy = f(x) + f(size) * f(0.5), f(y) + f(size) * f(0.5)
    half = round(min(max(size * 0.5, 0.0), 4095.0) * 8)
    steps = [round(r * 2) for r in radii]
    packed = (steps[0] | steps[1] << 7, steps[2] | steps[3] << 7)
    r, g, b, a = tint >> 16 & 255, tint >> 8 & 255, tint & 255, tint >> 24 & 255
    rows = []
    for px, py in ((left, top), (left, bottom), (right, bottom), (right, top)):
        rows.append(struct.pack("<3f4B2f2h2h3ff", px, py, 0, r, g, b, a, px - cx, py - cy, half, half, *packed,
                                0, 0, 0, 0.0))
    out = render(prog, b"".join(rows), "3f 4f1 2f 2i2 2i2 12x 4x", ["Position", "Color", "UV0", "UV1", "UV2"],
                 fw, fh, [skin])
    prog.release()
    del keep
    return out


def compare(label, a, b):
    diff = np.abs(a.astype(int) - b.astype(int))
    worst = int(diff.max())
    where = ""
    if worst:
        yx = np.argwhere(diff.max(axis=2) == worst)[0]
        where = f" at x {yx[1]}, y {a.shape[0] - 1 - yx[0]} (old {a[tuple(yx)]}, new {b[tuple(yx)]})"
    same = np.count_nonzero(diff.max(axis=2) == 0)
    print(f"{label}: {same} of {a.shape[0] * a.shape[1]} pixels identical, largest difference {worst}{where}")
    return worst


def main():
    revision = sys.argv[1] if len(sys.argv) > 1 else "3b3490b1"
    names = ["style4_glass.fsh", "style4_glass.vsh", "style4_face.fsh", "style4_face.vsh", "style4_rect.fsh",
             "style4_rect.vsh"]
    old = earlier(revision, names)
    new = Path(sys.argv[2]) if len(sys.argv) > 2 else ROOT / SHADERS
    worst = 0
    pixels = 0
    modulators = ((1.0, 1.0, 1.0, 1.0), (0.5, 0.8, 1.0, 0.75))

    shapes = ((286.0, 201.0, 8.0), (245.0, 89.5, 8.0), (60.0, 60.0, 8.0), (275.0, 150.0, 12.0),
              (20.0, 20.0, 4.0), (199.0, 60.0, 0.0), (1100.0, 600.0, 24.0), (300.0, 7.0, 3.0),
              (9.0, 140.0, 4.5), (33.3, 21.7, 10.0))
    looks = ((1.0, 4.5, 0.8), (0.8, 4.5, 0.8), (0.55, 1.0, 0.1), (0.3, 100.0, 3.0), (1.0, 20.0, 0.8),
             (1.0, 30.0, 1.4), (0.05, 0.0, 1.0), (1.0, 50.0, 1.0))
    offsets = ((0.0, 0.0), (0.37, 0.61), (0.5, 0.25), (0.93, 0.07))
    combos = list(itertools.product(range(len(shapes)), range(len(looks)), range(len(offsets)), SETS))
    rng = np.random.default_rng(3)
    rng.shuffle(combos)
    screens_by_size = {}
    for n, (si, li, oi, set_name) in enumerate(combos[:160]):
        w, h, radius = shapes[si]
        alpha, rim, gain = looks[li]
        fx, fy = offsets[oi]
        values = SETS[set_name]
        veil = set_name == "veil"
        fw, fh = int(w + 40), int(h + 40)
        if (fw, fh) not in screens_by_size:
            screens_by_size[(fw, fh)] = {k: texture_of(v) for k, v in screens(fw, fh).items()}
        screen_name = list(screens_by_size[(fw, fh)])[n % 5]
        screen = screens_by_size[(fw, fh)][screen_name]
        modulator = modulators[n % 2]
        case = (w, h, radius, alpha, rim, gain, fx, fy, values, veil)
        a = glass(old, case, screen, modulator)
        b = glass(new, case, screen, modulator)
        pixels += a.shape[0] * a.shape[1]
        worst = max(worst, compare(f"glass {w}x{h} r{radius} a{alpha} rim {rim} gain {gain} +{fx},+{fy} "
                                   f"{set_name}, {screen_name}, modulator {modulator}", a, b))

    skin_textures = {k: texture_of(v) for k, v in skins().items()}
    faces = ((5.0, 5.0, 50.0, (4.0, 4.0, 4.0, 4.0), 0xFFFFFFFF), (5.25, 5.5, 50.0, (4.0, 4.0, 4.0, 4.0), 0x80FFFFFF),
             (5.0, 5.0, 50.0, (24.0, 24.0, 24.0, 24.0), 0xFFFF7F7F), (3.37, 4.81, 37.5, (4.0, 0.0, 9.5, 2.0), 0xC0FFFFFF),
             (5.0, 5.0, 100.0, (8.0, 30.0, 0.5, 63.5), 0xFFFFFFFF), (6.6, 2.2, 21.0, (0.0, 0.0, 0.0, 0.0), 0x01FFFFFF),
             (2.0, 7.0, 64.0, (12.0, 3.0, 20.0, 7.5), 0xFF00FF80))
    for n, (case, (skin_name, skin)) in enumerate(itertools.product(faces, skin_textures.items())):
        modulator = modulators[n % 2]
        a = face(old, case, skin, modulator)
        b = face(new, case, skin, modulator)
        pixels += a.shape[0] * a.shape[1]
        worst = max(worst, compare(f"face {case[2]} radii {case[3]} at {case[0]},{case[1]} tint {case[4]:08X} "
                                   f"{skin_name}, modulator {modulator}", a, b))
    themes = []
    for colors in (rect.STANDARD, rect.SILVER):
        for center, scale, reach, grain in (((1.0, 0.0), (0.7, -0.4), 1.9, 1.0), ((0.3, 0.6), (1.5, 2.0), 0.8, 2.5),
                                            ((0.5, 0.5), (0.2, 0.2), 0.3, 0.0)):
            themes.append(rect.theme_texture(colors, center, scale, reach, grain))
    shapes = ((286, 201, 8, 3.5), (175, 30, 8, 3.5), (40, 20, 10, 3.5), (5, 71, 2.5, 3.5), (1100, 600, 8, 3.5),
              (16, 16, 8, 14.0), (120, 2, 1, 14.0), (20, 20, 4.0, 2.3), (18, 17, 5.0, 2.0), (79, 10, 4.0, 3.3),
              (5, 2, 0.0, 6.0), (60, 45, 22.5, 9.0))
    swatches = (0xFF3A7BF0, 0x80E91E63, 0xFFF0F0F0, 0xFF000000)
    for n, (kind, (w, h, r, margin)) in enumerate(itertools.product(range(6), shapes)):
        fx, fy = offsets[n % len(offsets)]
        alpha = (0.8, 1.0, 0.35, 0.55)[n % 4]
        fw, fh = int(w + 2 * margin + 8), int(h + 2 * margin + 8)
        x, y = margin + 4 + fx, margin + 4 + fy
        texture = themes[n % len(themes)]
        color = swatches[n % len(swatches)]
        a = rect.client(old, kind, x, y, w, h, r, margin, alpha, fw, fh, texture, color)
        b = rect.client(new, kind, x, y, w, h, r, margin, alpha, fw, fh, texture, color)
        pixels += a.shape[0] * a.shape[1]
        worst = max(worst, compare(f"rect kind {kind} {w}x{h} r{r} margin {margin} +{fx},+{fy} a{alpha} "
                                   f"theme {n % len(themes)} colour {color:08X}", a, b))
    print(f"{pixels} pixels compared")
    print("ALL IDENTICAL" if worst == 0 else f"DIFFERENCES FOUND, largest {worst}")
    sys.exit(0 if worst == 0 else 1)


if __name__ == "__main__":
    main()
