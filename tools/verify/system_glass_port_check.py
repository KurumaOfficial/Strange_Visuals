#!/usr/bin/env python3
"""Checks the client's System liquid glass (system_glass) against the reference's "liquidglass"
shader, output for output.

The reference draws a panel in its LiquidGlass theme with that shader over a copy of the screen
(smoothness 2, corner smoothness 2, distortion 0.5, blur 5.5, shadow 2 down at 0.7 over 2, white
colour with the opacity in its alpha byte, the opacity again as GlobalAlpha) and the theme's fresnel
power and brightness. The client packs the panel as all System panels (size, radius and opacity as
float bits in the vertices, the quad 6 past the panel) and reads the fresnel power, brightness and
the fixed values from the theme texture. Both sample the same made-up screen - a smooth gradient with fine detail -
nearest and clamped, as the reference's framebuffer copy. Every pixel, colour and alpha, is
compared, where either draws it, for several sizes, radii, sub-pixel positions, opacities, fresnel
powers (below and above 20, where the reference switches formula) and brightnesses.

    python3 tools/verify/system_glass_port_check.py REFERENCE_SHADER_DIR CLIENT_SHADER_DIR
"""
import struct
import sys
from pathlib import Path

import moderngl
import numpy as np

sys.path.insert(0, str(Path(__file__).parent))
import system_rect_port_check as rect  # noqa: E402

CTX = rect.CTX
f = np.float32


def scene(fw, fh):
    y, x = np.mgrid[0:fh, 0:fw]
    rng = np.random.default_rng(11)
    data = np.zeros((fh, fw, 4), dtype=np.uint8)
    data[..., 0] = (x * 255 // max(fw - 1, 1)).astype(np.uint8)
    data[..., 1] = (y * 255 // max(fh - 1, 1)).astype(np.uint8)
    data[..., 2] = ((x // 3 + y // 5) % 2 * 160 + rng.integers(0, 60, size=(fh, fw))).astype(np.uint8)
    data[..., 3] = 255
    # Texture rows run from the bottom, as a framebuffer's.
    texture = CTX.texture((fw, fh), 4, np.ascontiguousarray(data[::-1]).tobytes())
    texture.filter = (moderngl.NEAREST, moderngl.NEAREST)
    texture.repeat_x = texture.repeat_y = False
    return texture


def theme(fresnel, brightness):
    data = bytearray(64 * 4)
    for index, value in ((54, fresnel), (55, brightness), (56, 2.0), (57, 2.0), (58, 0.5), (59, 5.5), (60, 2.0),
                         (61, 0.7), (62, 2.0)):
        data[index * 4:index * 4 + 4] = struct.pack("<I", rect.float_bits(value))
    texture = CTX.texture((64, 1), 4, bytes(data))
    texture.filter = (moderngl.NEAREST, moderngl.NEAREST)
    return texture


def render(prog, rows, fmt, attrs, fw, fh, textures):
    vbo = CTX.buffer(rows)
    ibo = CTX.buffer(np.array([0, 1, 2, 2, 3, 0], dtype="i4").tobytes())
    vao = CTX.vertex_array(prog, [(vbo, fmt, *attrs)], ibo)
    fbo = CTX.simple_framebuffer((fw, fh), components=4)
    fbo.use()
    CTX.clear(0, 0, 0, 0)
    for unit, texture in enumerate(textures):
        texture.use(unit)
    vao.render(moderngl.TRIANGLES)
    return np.frombuffer(fbo.read(components=4), dtype=np.uint8).reshape(fh, fw, 4)


MARGIN = float(f(abs(f(2.0))) + f(2.0) + f(2.0))


def reference(shader_dir, x, y, w, h, radius, alpha, fresnel, brightness, fw, fh, screen):
    prog = CTX.program(vertex_shader=(shader_dir / "liquidglass.vsh").read_text(),
                       fragment_shader=(shader_dir / "liquidglass.fsh").read_text())
    prog["ModelViewMat"].value = tuple(np.eye(4, dtype="f4").flatten())
    prog["ProjMat"].value = tuple(rect.proj(fw, fh).T.flatten())
    values = {"Size": (w, h), "Offset": (MARGIN, MARGIN), "Radius": (radius,) * 4, "Smoothness": 2.0,
              "CornerSmoothness": 2.0, "GlobalAlpha": alpha, "FresnelPower": fresnel, "DistortStrength": 0.5,
              "BlurRadius": 5.5, "Brightness": brightness, "ShadowOffset": 2.0, "ShadowStrength": 0.7,
              "ShadowBlurRadius": 2.0, "Sampler0": 0}
    for key, value in values.items():
        if key in prog:
            prog[key].value = value
    a = int(alpha * 255.0)
    x0, y0 = f(x) - f(MARGIN), f(y) - f(MARGIN)
    x1, y1 = x0 + (f(w) + f(MARGIN) * f(2)), y0 + (f(h) + f(MARGIN) * f(2))
    rows = b"".join(struct.pack("<3f4B", px, py, 0, 255, 255, 255, a)
                    for px, py in ((x0, y0), (x0, y1), (x1, y1), (x1, y0)))
    return render(prog, rows, "3f 4f1", ["Position", "Color"], fw, fh, [screen])


def client(shader_dir, x, y, w, h, radius, alpha, fresnel, brightness, fw, fh, screen):
    prog = CTX.program(vertex_shader=(shader_dir / "system_glass.vsh").read_text(),
                       fragment_shader=(shader_dir / "system_glass.fsh").read_text())
    transforms = np.zeros(16 + 4 + 4 + 16, dtype="f4")
    transforms[0:16] = np.eye(4, dtype="f4").flatten()
    transforms[16:20] = 1.0
    transforms[24:40] = np.eye(4, dtype="f4").flatten()
    block1 = CTX.buffer(transforms.tobytes())
    block2 = CTX.buffer(rect.proj(fw, fh).T.flatten().astype("f4").tobytes())
    prog["DynamicTransforms"].binding = 1
    prog["Projection"].binding = 2
    block1.bind_to_uniform_block(1)
    block2.bind_to_uniform_block(2)
    prog["Sampler0"].value = 0
    prog["Sampler1"].value = 1
    rbits, wbits, hbits = rect.float_bits(radius), rect.float_bits(w), rect.float_bits(h)
    r, g, b, a = rbits & 255, rbits >> 8 & 255, rbits >> 16 & 255, rbits >> 24 & 255
    span_x, span_y = f(w) + f(MARGIN) * f(2), f(h) + f(MARGIN) * f(2)
    left, top = f(x) - f(MARGIN), f(y) - f(MARGIN)
    right, bottom = left + span_x, top + span_y
    near, far_x, far_y = -f(MARGIN), span_x - f(MARGIN), span_y - f(MARGIN)
    rows = []
    for px, py, lx, ly in ((left, top, near, near), (left, bottom, near, far_y), (right, bottom, far_x, far_y),
                           (right, top, far_x, near)):
        rows.append(struct.pack("<3f4B2f2h2h", px, py, 0, r, g, b, a, lx, ly,
                                np.int16(np.uint16(wbits & 0xFFFF)), np.int16(np.uint16(wbits >> 16)),
                                np.int16(np.uint16(hbits & 0xFFFF)), np.int16(np.uint16(hbits >> 16)))
                    + struct.pack("<3ff", 0, 0, 0, alpha))
    # The shader reads neither the normal; its bytes are skipped.
    return render(prog, b"".join(rows), "3f 4f1 2f 2i2 2i2 12x f",
                  ["Position", "Color", "UV0", "UV1", "UV2", "LineWidth"], fw, fh, [screen, theme(fresnel, brightness)])


def main():
    ref_dir, client_dir = Path(sys.argv[1]), Path(sys.argv[2])
    ok = True
    cases = ((286.0, 201.0, 8.0, 1.0, 4.5, 0.8, 0.0, 0.0), (245.0, 89.5, 8.0, 0.8, 4.5, 0.8, 0.37, 0.61),
             (60.0, 60.0, 8.0, 1.0, 30.0, 1.4, 0.5, 0.25), (1100.0 / 4, 600.0 / 4, 12.0, 0.55, 1.0, 0.1, 0.0, 0.5),
             (20.0, 20.0, 4.0, 0.3, 100.0, 3.0, 0.2, 0.9), (199.0, 60.0, 8.0, 1.0, 20.0, 0.8, 0.0, 0.0))
    for (w, h, radius, alpha, fresnel, brightness, fx, fy) in cases:
        fw, fh = int(w + 40), int(h + 40)
        screen = scene(fw, fh)
        x, y = 20 + fx, 20 + fy
        a = reference(ref_dir, x, y, w, h, radius, alpha, fresnel, brightness, fw, fh, screen)
        b = client(client_dir, x, y, w, h, radius, alpha, fresnel, brightness, fw, fh, screen)
        ok &= rect.compare(f"glass {w}x{h} r{radius} a{alpha} fresnel {fresnel} brightness {brightness}", a, b,
                           clear_equal=True)
    print("ALL IDENTICAL" if ok else "DIFFERENCES FOUND")


if __name__ == "__main__":
    main()
