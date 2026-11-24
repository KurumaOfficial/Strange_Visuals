#!/usr/bin/env python3
"""Checks the client's style 4 face (style4_face) against the reference's "texture" shader,
output for output.

The reference draws the target's face with that shader: a quad of the face's size, the skin's
bare face (u, v 0.125 to 0.25) sampled as the skin texture is (nearest), corners rounded,
smoothness 1, coloured by the vertices. The client draws it with its style4_face shaders from the
shape format's vertices, the quad exactly the box as Draw.face sends it without the hat. A made-up 64 by
64 skin of distinct texels stands in for a player's. Every pixel, colour and alpha, is compared,
where either draws it, for several positions, radii, sizes and tints.

    python3 tools/verify/style4_face_port_check.py REFERENCE_SHADER_DIR CLIENT_SHADER_DIR
"""
import struct
import sys
from pathlib import Path

import moderngl
import numpy as np

CTX = moderngl.create_standalone_context(backend="egl")


def proj(fw, fh):
    return np.array([[2 / fw, 0, 0, -1], [0, -2 / fh, 0, 1], [0, 0, 1, 0], [0, 0, 0, 1]], dtype="f4")


def skin():
    rng = np.random.default_rng(7)
    data = rng.integers(0, 256, size=(64, 64, 4), dtype=np.uint8)
    data[..., 3] = 255
    data[8:16, 8:16, 3] = rng.choice([255, 255, 255, 0, 128], size=(8, 8))
    texture = CTX.texture((64, 64), 4, data.tobytes())
    texture.filter = (moderngl.NEAREST, moderngl.NEAREST)
    texture.repeat_x = texture.repeat_y = False
    return texture


def render(prog, vbo_bytes, fmt, attrs, fw, fh, texture):
    vbo = CTX.buffer(vbo_bytes)
    ibo = CTX.buffer(np.array([0, 1, 2, 2, 3, 0], dtype="i4").tobytes())
    vao = CTX.vertex_array(prog, [(vbo, fmt, *attrs)], ibo)
    fbo = CTX.simple_framebuffer((fw, fh), components=4)
    fbo.use()
    CTX.clear(0, 0, 0, 0)
    texture.use(0)
    vao.render(moderngl.TRIANGLES)
    return np.frombuffer(fbo.read(components=4), dtype=np.uint8).reshape(fh, fw, 4)


def unit_bytes(argb):
    return argb >> 16 & 255, argb >> 8 & 255, argb & 255, argb >> 24 & 255


def reference(shader_dir, x, y, size, radius, tint, fw, fh, texture):
    prog = CTX.program(vertex_shader=(shader_dir / "texture.vsh").read_text(),
                       fragment_shader=(shader_dir / "texture.fsh").read_text())
    prog["ModelViewMat"].value = tuple(np.eye(4, dtype="f4").flatten())
    prog["ProjMat"].value = tuple(proj(fw, fh).T.flatten())
    prog["Size"].value = (size, size)
    prog["Radius"].value = (radius,) * 4
    prog["Smoothness"].value = 1.0
    prog["Sampler0"].value = 0
    f = np.float32
    u, v, du, dv = f(0.125), f(0.125), f(0.125), f(0.125)
    r, g, b, a = unit_bytes(tint)
    rows = []
    for px, py, tu, tv in ((f(x), f(y), u, v), (f(x), f(y) + f(size), u, v + dv),
                           (f(x) + f(size), f(y) + f(size), u + du, v + dv), (f(x) + f(size), f(y), u + du, v)):
        rows.append(struct.pack("<3f2f4B", px, py, 0, tu, tv, r, g, b, a))
    return render(prog, b"".join(rows), "3f 2f 4f1", ["Position", "UV0", "Color"], fw, fh, texture)


def client(shader_dir, x, y, size, radius, tint, fw, fh, texture):
    prog = CTX.program(vertex_shader=(shader_dir / "style4_face.vsh").read_text(),
                       fragment_shader=(shader_dir / "style4_face.fsh").read_text())
    transforms = np.zeros(16 + 4 + 4 + 16, dtype="f4")
    transforms[0:16] = np.eye(4, dtype="f4").flatten()
    transforms[16:20] = 1.0
    transforms[24:40] = np.eye(4, dtype="f4").flatten()
    block1 = CTX.buffer(transforms.tobytes())
    block2 = CTX.buffer(proj(fw, fh).T.flatten().astype("f4").tobytes())
    prog["DynamicTransforms"].binding = 1
    prog["Projection"].binding = 2
    block1.bind_to_uniform_block(1)
    block2.bind_to_uniform_block(2)
    prog["Sampler0"].value = 0
    f = np.float32
    margin = f(0.0)
    left, top = f(x) - margin, f(y) - margin
    right, bottom = f(x) + f(size) + margin, f(y) + f(size) + margin
    cx, cy = f(x) + f(size) * f(0.5), f(y) + f(size) * f(0.5)
    half = round(min(max(size * 0.5, 0.0), 4095.0) * 8)
    steps = round(radius * 2)
    radii = steps | steps << 7
    r, g, b, a = unit_bytes(tint)
    rows = []
    for px, py in ((left, top), (left, bottom), (right, bottom), (right, top)):
        rows.append(struct.pack("<3f4B2f2h2h3ff", px, py, 0, r, g, b, a, px - cx, py - cy, half, half, radii, radii,
                                0, 0, 0, 0.0))
    # The shader reads neither the normal nor the line width; their bytes are skipped.
    return render(prog, b"".join(rows), "3f 4f1 2f 2i2 2i2 12x 4x",
                  ["Position", "Color", "UV0", "UV1", "UV2"], fw, fh, texture)


def main():
    ref_dir, client_dir = Path(sys.argv[1]), Path(sys.argv[2])
    texture = skin()
    ok = True
    for (x, y, size, radius, tint) in ((5.0, 5.0, 50.0, 4.0, 0xFFFFFFFF), (5.25, 5.5, 50.0, 4.0, 0x80FFFFFF),
                                       (5.0, 5.0, 50.0, 24.0, 0xFFFF7F7F), (3.37, 4.81, 37.5, 4.0, 0xC0FFFFFF),
                                       (5.0, 5.0, 100.0, 8.0, 0xFFFFFFFF)):
        fw = fh = int(size + 12)
        a = reference(ref_dir, x, y, size, radius, tint, fw, fh, texture)
        b = client(client_dir, x, y, size, radius, tint, fw, fh, texture)
        # Pixels neither draws (the reference's discarded or never covered) count as equal.
        clear = (a[..., 3] == 0) & (b[..., 3] == 0)
        a2, b2 = a.copy(), b.copy()
        a2[clear] = 0
        b2[clear] = 0
        diff = np.abs(a2.astype(int) - b2.astype(int))
        exact = np.count_nonzero(diff.max(axis=2) == 0)
        print(f"face {size} r{radius} at {x},{y} tint {tint:08X}: {exact} of {fw * fh} pixels identical, "
              f"largest difference {diff.max()}")
        ok &= diff.max() == 0
    print("ALL IDENTICAL" if ok else "DIFFERENCES FOUND")


if __name__ == "__main__":
    main()
