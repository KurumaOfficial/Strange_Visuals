#!/usr/bin/env python3
"""Checks the client's colour grade (color_grade) against the reference's world colour grading
shader, output for output.

Both draw a full-screen triangle (vanilla's core/screenquad) over the same made-up scene - a
gradient with fine detail, greys and saturated patches - with the same tint, vibrance and
exposure. Every pixel, every channel, is compared.

    python3 tools/verify/color_grade_port_check.py REFERENCE_FRAGMENT_SHADER CLIENT_SHADER_DIR
"""
import struct
import sys
from pathlib import Path

import moderngl
import numpy as np

CTX = moderngl.create_standalone_context(backend="egl")

SCREENQUAD = """#version 330

out vec2 texCoord;

void main() {
    vec2 uv = vec2((gl_VertexID << 1) & 2, gl_VertexID & 2);
    vec4 pos = vec4(uv * vec2(2, 2) + vec2(-1, -1), 0, 1);

    gl_Position = pos;
    texCoord = uv;
}
"""

W, H = 256, 160


def scene():
    y, x = np.mgrid[0:H, 0:W]
    rng = np.random.default_rng(9)
    data = np.zeros((H, W, 4), dtype=np.uint8)
    data[..., 0] = (x * 255 // (W - 1)).astype(np.uint8)
    data[..., 1] = (y * 255 // (H - 1)).astype(np.uint8)
    data[..., 2] = rng.integers(0, 256, size=(H, W)).astype(np.uint8)
    data[..., 3] = 255
    data[0:40, 0:60, :3] = 128
    data[100:160, 180:256, :3] = (250, 10, 30)
    texture = CTX.texture((W, H), 4, data.tobytes())
    texture.filter = (moderngl.LINEAR, moderngl.LINEAR)
    texture.repeat_x = texture.repeat_y = False
    return texture


def render(fragment, block, sampler, tint, vibrance, exposure, color):
    prog = CTX.program(vertex_shader=SCREENQUAD, fragment_shader=fragment)
    rgb = [float(np.float32((tint >> shift & 255)) / np.float32(255.0)) for shift in (16, 8, 0)]
    ubo = CTX.buffer(struct.pack("<8f", *rgb, 0, vibrance, exposure, 0, 0))
    prog[block].binding = 0
    ubo.bind_to_uniform_block(0)
    color.use(0)
    prog[sampler].value = 0
    vao = CTX.vertex_array(prog, [])
    fbo = CTX.simple_framebuffer((W, H), components=4)
    fbo.use()
    CTX.clear(0, 0, 0, 0)
    vao.render(moderngl.TRIANGLES, vertices=3)
    return np.frombuffer(fbo.read(components=4), dtype=np.uint8).reshape(H, W, 4)


def main():
    reference = Path(sys.argv[1]).read_text()
    client = (Path(sys.argv[2]) / "color_grade.fsh").read_text()
    color = scene()
    ok = True
    for tint, vibrance, exposure in ((0xFFFFFFFF, 0.0, 0.0), (0xFFFFFFFF, 0.5, 0.0), (0xFFFFFFFF, -1.0, 0.0),
                                     (0xFFFFFFFF, 1.0, 0.0), (0xFFFFFFFF, 0.0, 1.0), (0xFFFFFFFF, 0.0, -2.0),
                                     (0xFFFFC890, 0.0, 0.0), (0xFF80A0FF, 0.37, -0.65), (0xFF20FF40, -0.42, 1.85)):
        a = render(reference, "Params", "InSampler", tint, vibrance, exposure, color)
        b = render(client, "ColorGrade", "SceneSampler", tint, vibrance, exposure, color)
        diff = np.abs(a.astype(int) - b.astype(int))
        exact = np.count_nonzero(diff.max(axis=2) == 0)
        print(f"tint {tint:08X} vibrance {vibrance} exposure {exposure}: {exact} of {W * H} pixels identical, "
              f"largest difference {diff.max()}")
        ok &= diff.max() == 0
    print("ALL IDENTICAL" if ok else "DIFFERENCES FOUND")


if __name__ == "__main__":
    main()
