#!/usr/bin/env python3
"""Checks the client's style 4 panel shader against the reference's shaders, output for output.

Both are compiled on the same GPU driver and drawn with the same quad: the reference's
"rectangle", "white_rectangle" and "corner_bracket" shaders with the uniforms the reference gives
them, and the client's "style4_rect" with the same values packed as the client packs them (the
theme in a texture of float bits, size and radius as float bits in the vertices). Every pixel of
both images, colour and alpha, is compared, for panels of several sizes, radii and sub-pixel
positions, in the standard and silver themes and with changed gradient settings, and for light
controls, swatches, brackets and outlines (the target HUD's health bar).

    python3 tools/verify/style4_rect_port_check.py REFERENCE_SHADER_DIR CLIENT_SHADER_DIR
"""
import struct
import sys
from pathlib import Path

import moderngl
import numpy as np

CTX = moderngl.create_standalone_context(backend="egl")


def rgba(argb):
    # As the reference divides in Java: in float.
    return tuple(float(np.float32(argb >> shift & 255) / np.float32(255.0)) for shift in (16, 8, 0, 24))


STANDARD = [0xFF2B2E32, 0xFF191A1D, 0xFF0F0F11, 0xFF040404, 0xFF484C53, 0xFF262626, 0x00101010, 0x00000000,
            0xFF1F1F1F, 0xFF181818, 0xFF1F1F1F, 0xFF1C1C1C]
SILVER = [0xFFABADB0, 0xFF767673, 0xFF434445, 0xFF212121, 0xFFACAEB0, 0xFFBCBDBB, 0x00FFFFFF, 0x00FFFFFF,
          0xFFABADB0, 0xFF767673, 0xFF434445, 0xFF212121]


def proj(fw, fh):
    m = np.array([[2 / fw, 0, 0, -1], [0, -2 / fh, 0, 1], [0, 0, 1, 0], [0, 0, 0, 1]], dtype="f4")
    return m


def draw(prog, vbo_bytes, fmt, attrs, fw, fh, texture=None):
    vbo = CTX.buffer(vbo_bytes)
    ibo = CTX.buffer(np.array([0, 1, 2, 2, 3, 0], dtype="i4").tobytes())
    vao = CTX.vertex_array(prog, [(vbo, fmt, *attrs)], ibo)
    fbo = CTX.simple_framebuffer((fw, fh), components=4)
    fbo.use()
    CTX.clear(0, 0, 0, 0)
    if texture is not None:
        texture.use(0)
    vao.render(moderngl.TRIANGLES)
    return np.frombuffer(fbo.read(components=4), dtype=np.uint8).reshape(fh, fw, 4)


def reference(shader_dir, name, uniforms, x, y, w, h, margin, fw, fh):
    prog = CTX.program(vertex_shader=(shader_dir / f"{name}.vsh").read_text(),
                       fragment_shader=(shader_dir / f"{name}.fsh").read_text())
    if "ModelViewMat" in prog:
        prog["ModelViewMat"].value = tuple(np.eye(4, dtype="f4").flatten())
    prog["ProjMat"].value = tuple(proj(fw, fh).T.flatten())
    for key, value in uniforms.items():
        if key in prog:
            prog[key].value = value
    # The reference's corners: the near side less the offset, the far side that plus the size and
    # the offset twice, in float.
    f = np.float32
    x0, y0 = f(x) - f(margin), f(y) - f(margin)
    x1, y1 = x0 + (f(w) + f(margin) * f(2)), y0 + (f(h) + f(margin) * f(2))
    verts = np.array([[x0, y0, 0], [x0, y1, 0], [x1, y1, 0], [x1, y0, 0]], dtype="f4")
    return draw(prog, verts.tobytes(), "3f", ["Position"], fw, fh)


def float_bits(value):
    return struct.unpack("<I", struct.pack("<f", value))[0]


def theme_texture(colors, center, scale, radius, noise):
    values = []
    for argb in colors:
        values.extend(rgba(argb))
    values.extend([center[0], center[1], scale[0], scale[1], radius, noise])
    data = bytearray(64 * 4)
    for i, value in enumerate(values):
        data[i * 4:i * 4 + 4] = struct.pack("<I", float_bits(value))
    texture = CTX.texture((64, 1), 4, bytes(data))
    texture.filter = (moderngl.NEAREST, moderngl.NEAREST)
    return texture


def client(shader_dir, kind, x, y, w, h, radius, margin, alpha, fw, fh, texture, color=0):
    prog = CTX.program(vertex_shader=(shader_dir / "style4_rect.vsh").read_text(),
                       fragment_shader=(shader_dir / "style4_rect.fsh").read_text())
    transforms = np.zeros(16 + 4 + 4 + 16, dtype="f4")
    transforms[0:16] = np.eye(4, dtype="f4").flatten()
    transforms[16:20] = 1.0
    transforms[24:40] = np.eye(4, dtype="f4").flatten()
    projection = proj(fw, fh).T.flatten().astype("f4")
    block1 = CTX.buffer(transforms.tobytes())
    block2 = CTX.buffer(projection.tobytes())
    prog["DynamicTransforms"].binding = 1
    prog["Projection"].binding = 2
    block1.bind_to_uniform_block(1)
    block2.bind_to_uniform_block(2)
    if "Sampler0" in prog:
        prog["Sampler0"].value = 0
    rbits = float_bits(radius)
    wbits = float_bits(w)
    hbits = float_bits(h)
    if kind in (3, 4):
        r, g, b, a = color >> 16 & 255, color >> 8 & 255, color & 255, color >> 24 & 255
    else:
        r, g, b, a = rbits & 255, rbits >> 8 & 255, rbits >> 16 & 255, rbits >> 24 & 255
    normal = {0: (0, 0, 0), 1: (1.0, 0, 0), 2: (0, 1.0, 0), 3: (0, 0, 1.0), 4: (0, 0, -1.0), 5: (-1.0, 0, 0)}[kind]
    rows = []
    f = np.float32
    span_x, span_y = f(w) + f(margin) * f(2), f(h) + f(margin) * f(2)
    left, top = f(x) - f(margin), f(y) - f(margin)
    right, bottom = left + span_x, top + span_y
    near, far_x, far_y = -f(margin), span_x - f(margin), span_y - f(margin)
    for px, py, lx, ly in ((left, top, near, near), (left, bottom, near, far_y), (right, bottom, far_x, far_y),
                           (right, top, far_x, near)):
        rows.append(struct.pack("<3f4B2f2h2h3ff", px, py, 0, r, g, b, a, lx, ly,
                                np.int16(np.uint16(wbits & 0xFFFF)), np.int16(np.uint16(wbits >> 16)),
                                np.int16(np.uint16(hbits & 0xFFFF)), np.int16(np.uint16(hbits >> 16)),
                                *normal, alpha))
    return draw(prog, b"".join(rows), "3f 4f1 2f 2i2 2i2 3f f",
                ["Position", "Color", "UV0", "UV1", "UV2", "Normal", "LineWidth"], fw, fh, texture)


def compare(label, a, b, clear_equal=False):
    if clear_equal:
        # Where both leave the pixel fully clear, its colour cannot be seen through any blending:
        # the reference writes white there, the client discards the pixel.
        clear = (a[..., 3] == 0) & (b[..., 3] == 0)
        a = a.copy()
        b = b.copy()
        a[clear] = 0
        b[clear] = 0
    diff = np.abs(a.astype(int) - b.astype(int))
    exact = np.count_nonzero(diff.max(axis=2) == 0)
    total = diff.shape[0] * diff.shape[1]
    print(f"{label}: {exact} of {total} pixels identical, largest difference {diff.max()}")
    return diff.max() == 0


def main():
    ref_dir, client_dir = Path(sys.argv[1]), Path(sys.argv[2])
    ok = True
    for theme_name, colors in (("standard", STANDARD), ("silver", SILVER)):
        for center, scale, radius_g, noise in (((1.0, 0.0), (0.7, -0.4), 1.9, 1.0), ((0.3, 0.6), (1.5, 2.0), 0.8, 2.5)):
            texture = theme_texture(colors, center, scale, radius_g, noise)
            for (w, h, r, fx, fy) in ((286, 201, 8, 0, 0), (175, 30, 8, 0.25, 0.5), (40, 20, 10, 0.37, 0.81),
                                      (5, 71, 2.5, 0.0, 0.33), (1100, 600, 8, 0, 0)):
                margin = 3.5
                fw, fh = int(w + 16), int(h + 16)
                x, y = 8 + fx, 8 + fy
                uniforms = {"Size": (w, h), "Offset": (margin, margin), "CornerRadius": r, "BlurRadius": 1.2,
                            "ShadowOffset": -2.0, "ShadowStrength": 0.5, "BorderThickness": 1.0,
                            "BorderSoftness": 0.3, "EdgeSoftness": 0.3, "DitherStrength": 0.003, "Margin": 0.0,
                            "GlobalAlpha": 0.8, "NoiseStrength": noise, "RadialScale": scale,
                            "RadialRadius": radius_g, "RadialCenter": center, "RingMode": 0}
                for i in range(4):
                    uniforms[f"GradientColor{i + 1}"] = rgba(colors[i])
                    uniforms[f"BorderColor{i + 1}"] = rgba(colors[4 + i])
                a = reference(ref_dir, "rectangle", uniforms, x, y, w, h, margin, fw, fh)
                b = client(client_dir, 0, x, y, w, h, r, margin, 0.8, fw, fh, texture)
                ok &= compare(f"panel {theme_name} {center} {w}x{h} r{r} at +{fx},+{fy}", a, b)
            for (w, h, r, fx, fy) in ((16, 16, 8, 0.0, 0.935), (120, 2, 1, 0.5, 0.25)):
                margin = 14.0
                fw, fh = int(w + 40), int(h + 40)
                x, y = 20 + fx, 20 + fy
                uniforms = {"Size": (w, h), "Offset": (margin, margin), "CornerRadius": r, "BlurRadius": 6.0,
                            "ShadowOffset": 5.0, "ShadowStrength": 0.3, "BorderThickness": 0.3,
                            "BorderSoftness": 2.5, "EdgeSoftness": 1.0, "DitherStrength": 0.008, "Margin": 0.0,
                            "NoiseStrength": 1.5, "GlobalAlpha": 0.8, "BorderColor": (1.0, 1.0, 1.0)}
                for i in range(4):
                    c = rgba(colors[8 + i])
                    uniforms[f"GradientColor{i + 1}"] = (c[0], c[1], c[2], c[3] * 0.8)
                a = reference(ref_dir, "white_rectangle", uniforms, x, y, w, h, margin, fw, fh)
                b = client(client_dir, 1, x, y, w, h, r, margin, 0.8, fw, fh, texture)
                ok &= compare(f"control {theme_name} {w}x{h} at +{fx},+{fy}", a, b)
    texture = theme_texture(STANDARD, (1.0, 0.0), (0.7, -0.4), 1.9, 1.0)
    for color in (0xFF3A7BF0, 0x80E91E63, 0xFFF0F0F0):
        w = h = 20
        margin = 2.3
        x, y = 10.5, 10.25
        uniforms = {"Size": (w, h), "Offset": (margin, margin), "CornerRadius": 4.0, "BlurRadius": 0.0,
                    "ShadowOffset": 0.0, "ShadowStrength": 0.0, "BorderThickness": 0.5, "BorderSoftness": 1.5,
                    "EdgeSoftness": 0.3, "DitherStrength": 0.003, "Margin": 0.0, "NoiseStrength": 0.0,
                    "GlobalAlpha": 0.9}
        c = rgba(color)
        for i in range(4):
            uniforms[f"GradientColor{i + 1}"] = c
        # As the reference computes it in Java: float arithmetic.
        uniforms["BorderColor"] = tuple(float(min(np.float32(1.0), np.float32(v) + np.float32(0.15))) for v in c[:3])
        a = reference(ref_dir, "white_rectangle", uniforms, x, y, w, h, margin, 44, 44)
        b = client(client_dir, 3, x, y, w, h, 4.0, margin, 0.9, 44, 44, texture, color)
        ok &= compare(f"swatch {color:08X}", a, b)
    uniforms = {"Size": (18.0, 17.0), "Radius": 5.0, "Thickness": 1.5, "StrokeColor": (0.22352941, 0.23921569, 0.25490198),
                "Alpha": 0.7, "Offset": 2.0}
    a = reference(ref_dir, "corner_bracket", uniforms, 10.25, 10.5, 18.0, 17.0, 2.0, 40, 40)
    b = client(client_dir, 2, 10.25, 10.5, 18.0, 17.0, 5.0, 2.0, 0.7, 40, 40, texture)
    ok &= compare("bracket", a, b)
    for (w, h, r, alpha, fx, fy) in ((79.0, 10.0, 4.0, 1.0, 0.0, 0.0), (31.6, 10.0, 4.0, 0.55, 0.3, 0.7),
                                     (10.0, 10.0, 5.0, 0.8, 0.5, 0.25), (140.25, 10.0, 4.0, 0.2, 0.0, 0.5)):
        # The reference's offset: the thickness and the softness and two more, in float.
        margin = float(np.float32(np.float32(0.3) + np.float32(1.0)) + np.float32(2.0))
        fw, fh = int(w + 20), int(h + 20)
        x, y = 10 + fx, 10 + fy
        uniforms = {"Size": (w, h), "Offset": (margin, margin), "CornerRadius": r, "BorderThickness": 0.3,
                    "BorderSoftness": 1.0, "Margin": 0.0, "GlobalAlpha": alpha,
                    "BorderColor": (1.0, 1.0, 1.0, float(np.float32(1.0) * np.float32(alpha)))}
        a = reference(ref_dir, "outline", uniforms, x, y, w, h, margin, fw, fh)
        b = client(client_dir, 5, x, y, w, h, r, margin, alpha, fw, fh, texture)
        ok &= compare(f"outline {w}x{h} r{r} at {alpha}", a, b, clear_equal=True)
    print("ALL IDENTICAL" if ok else "DIFFERENCES FOUND")


if __name__ == "__main__":
    main()
