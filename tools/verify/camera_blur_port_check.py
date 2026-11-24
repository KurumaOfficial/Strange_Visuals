#!/usr/bin/env python3
"""Checks the client's camera motion blur (camera_motion_blur) against the reference's camera
motion blur shader, output for output.

Both draw a full-screen triangle (vanilla's core/screenquad) over the same made-up scene - a
gradient with fine detail and a few bright spots - and the same made-up depth: near on the left,
far on the right, with a sky band at depth 1. The reprojection matrix is built as the client builds
it on the CPU (previous view-projection, moved by the camera step, times the inverse of the current
one) for several camera turns and steps, and with several smear scales, from a barely visible one
to the cap of 4. Every pixel, every channel, is compared.

    python3 tools/verify/camera_blur_port_check.py REFERENCE_FRAGMENT_SHADER CLIENT_SHADER_DIR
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

W, H = 320, 180


def scene():
    y, x = np.mgrid[0:H, 0:W]
    rng = np.random.default_rng(5)
    data = np.zeros((H, W, 4), dtype=np.uint8)
    data[..., 0] = (x * 255 // (W - 1)).astype(np.uint8)
    data[..., 1] = (y * 255 // (H - 1)).astype(np.uint8)
    data[..., 2] = ((x // 4 + y // 3) % 2 * 150 + rng.integers(0, 90, size=(H, W))).astype(np.uint8)
    data[..., 3] = 255
    for cx, cy in ((60, 40), (200, 120), (280, 30)):
        spot = (x - cx) ** 2 + (y - cy) ** 2 < 36
        data[spot, :3] = 255
    texture = CTX.texture((W, H), 4, data.tobytes())
    texture.filter = (moderngl.LINEAR, moderngl.LINEAR)
    texture.repeat_x = texture.repeat_y = False
    return texture


def depth():
    y, x = np.mgrid[0:H, 0:W]
    values = (0.90 + 0.0999 * x / (W - 1)).astype("f4")
    values[(y > 70) & (y < 90)] = 1.0
    texture = CTX.texture((W, H), 1, values.tobytes(), dtype="f4")
    texture.filter = (moderngl.NEAREST, moderngl.NEAREST)
    texture.repeat_x = texture.repeat_y = False
    return texture


def perspective(fov, aspect, near, far):
    f = 1.0 / np.tan(np.radians(fov) / 2)
    m = np.zeros((4, 4), dtype="f4")
    m[0, 0] = f / aspect
    m[1, 1] = f
    m[2, 2] = (far + near) / (near - far)
    m[2, 3] = 2 * far * near / (near - far)
    m[3, 2] = -1
    return m


def rotation(yaw, pitch):
    cy, sy = np.cos(np.radians(yaw)), np.sin(np.radians(yaw))
    cp, sp = np.cos(np.radians(pitch)), np.sin(np.radians(pitch))
    ry = np.array([[cy, 0, sy, 0], [0, 1, 0, 0], [-sy, 0, cy, 0], [0, 0, 0, 1]], dtype="f4")
    rx = np.array([[1, 0, 0, 0], [0, cp, -sp, 0], [0, sp, cp, 0], [0, 0, 0, 1]], dtype="f4")
    return (rx @ ry).astype("f4")


def translation(dx, dy, dz):
    m = np.eye(4, dtype="f4")
    m[0:3, 3] = (dx, dy, dz)
    return m


def reprojection(yaw0, pitch0, yaw1, pitch1, step):
    proj = perspective(70, W / H, 0.05, 512)
    previous = (proj @ rotation(yaw0, pitch0)).astype("f4")
    current = (proj @ rotation(yaw1, pitch1)).astype("f4")
    return (previous @ translation(*step) @ np.linalg.inv(current)).astype("f4")


def render(fragment, block, matrix, scale, color, depth_texture):
    prog = CTX.program(vertex_shader=SCREENQUAD, fragment_shader=fragment)
    data = matrix.T.flatten().tobytes() + struct.pack("<4f", scale, 0, 0, 0)
    ubo = CTX.buffer(data)
    prog[block].binding = 0
    ubo.bind_to_uniform_block(0)
    names = [name for name in prog if isinstance(prog[name], moderngl.Uniform)]
    samplers = sorted(names, key=lambda name: 0 if "In" in name or "Scene" in name else 1)
    color.use(0)
    depth_texture.use(1)
    prog[samplers[0]].value = 0
    prog[samplers[1]].value = 1
    vao = CTX.vertex_array(prog, [])
    fbo = CTX.simple_framebuffer((W, H), components=4)
    fbo.use()
    CTX.clear(0, 0, 0, 0)
    vao.render(moderngl.TRIANGLES, vertices=3)
    return np.frombuffer(fbo.read(components=4), dtype=np.uint8).reshape(H, W, 4)


def main():
    reference = Path(sys.argv[1]).read_text()
    client = (Path(sys.argv[2]) / "camera_motion_blur.fsh").read_text()
    color, depth_texture = scene(), depth()
    ok = True
    cases = (
        ("still", (0, 0, 0, 0, (0, 0, 0)), 1.0),
        ("slow turn", (10, 5, 11, 5, (0, 0, 0)), 0.5),
        ("fast turn", (10, 5, 25, -3, (0, 0, 0)), 1.0),
        ("turn at the cap", (0, 0, 9, 4, (0, 0, 0)), 4.0),
        ("step forward", (30, 10, 30, 10, (0.0, 0.0, -0.8)), 2.0),
        ("strafe and turn", (-40, 20, -36, 18, (0.3, 0.05, 0.1)), 0.05),
    )
    for label, (yaw0, pitch0, yaw1, pitch1, step), scale in cases:
        matrix = reprojection(yaw0, pitch0, yaw1, pitch1, step)
        a = render(reference, "Params", matrix, scale, color, depth_texture)
        b = render(client, "CameraBlur", matrix, scale, color, depth_texture)
        diff = np.abs(a.astype(int) - b.astype(int))
        exact = np.count_nonzero(diff.max(axis=2) == 0)
        changed = np.count_nonzero(np.abs(a.astype(int) - (np.frombuffer(color.read(), dtype=np.uint8)
                                                             .reshape(H, W, 4)).astype(int)).max(axis=2))
        print(f"{label} x{scale}: {exact} of {W * H} pixels identical, largest difference {diff.max()}, "
              f"{changed} pixels blurred")
        ok &= diff.max() == 0
    print("ALL IDENTICAL" if ok else "DIFFERENCES FOUND")


if __name__ == "__main__":
    main()
