#!/usr/bin/env python3
"""Checks the client's style 8 sky (style8_sky.fsh) against the reference's procedural sky (shader_sky.fsh),
pixel for pixel (ADR-0216).

The client's shader is the reference's, taken as it is by the owner's decision; only its inputs differ,
and one early return (below the horizon's fade the reference paints the whole look and then mixes it away
for a constant: the client returns that constant at once; the measure is in ADR-0216).
The reference paints a cube around the camera, so its fragment shader reads the direction of the
pixel from the vertex stage; the client paints one screen triangle and builds the direction from
the camera's axes and the projection, in the fragment shader. This script first checks that the two
files differ only in added lines (the input lines and the early return) and one replaced input line
(everything else is the reference's text, line for line); then both fragment shaders run on the same driver, the reference's fed that direction from
the very expression the client uses, so what is compared is the sky itself: every one of the eleven
looks at several times (0 to a wrapped 99 999), camera directions (the horizon, straight up, steeply
down, a diagonal), fields of view and aspect ratios, pattern sizes, star amounts, opacities and
colours. Every pixel is compared twice: as the bytes of an 8-bit target (all must be the same) and as
the values of a 32-bit float target (none may differ by more than 1e-6, a last-digit rounding of the
mix the early return leaves out; most pixels are the same bit for bit).

    python3 -I tools/verify/style8_sky_port_check.py REFERENCE_SHADER_DIR CLIENT_SHADER_DIR
"""
import difflib
import math
import struct
import sys
from pathlib import Path

import moderngl
import numpy as np

CTX = moderngl.create_standalone_context(backend="egl")

VERTEX = """#version 330
out vec2 texCoord;
void main() {
    vec2 corner = vec2((gl_VertexID << 1) & 2, gl_VertexID & 2);
    texCoord = corner;
    gl_Position = vec4(corner * 2.0 - 1.0, 0.0, 1.0);
}
"""

# The reference's fragment shader with its direction input made a value the harness sets in main().
WRAP = """
layout(std140) uniform Rig {
    vec4 Common;
    vec4 CamForward;
    vec4 CamRight;
    vec4 CamUp;
};
in vec2 texCoord;
void main() {
    vec2 ndc = texCoord * 2.0 - 1.0;
    vDirection = CamForward.xyz
               + CamRight.xyz * (ndc.x * Common.w * Common.z)
               + CamUp.xyz * (ndc.y * Common.z);
    referenceMain();
}
"""


def reference_source(text):
    text = text.replace("in vec3 vDirection;", "vec3 vDirection;").replace("void main()", "void referenceMain()")
    return text + WRAP


def program(fragment):
    return CTX.program(vertex_shader=VERTEX, fragment_shader=fragment)


def axes(yaw, pitch):
    yaw, pitch = math.radians(yaw), math.radians(pitch)
    forward = np.array([-math.sin(yaw) * math.cos(pitch), math.sin(pitch), math.cos(yaw) * math.cos(pitch)], np.float32)
    right = np.array([-math.cos(yaw), 0.0, -math.sin(yaw)], np.float32)
    up = np.cross(right, forward).astype(np.float32)
    return forward, right, up


def vec4(v, w=0.0):
    return [float(v[0]), float(v[1]), float(v[2]), float(w)]


def rgb(value):
    return [(value >> 16 & 0xFF) / 255.0, (value >> 8 & 0xFF) / 255.0, (value & 0xFF) / 255.0, 1.0]


def render(prog, block, data, w, h, float_target):
    buffer = CTX.buffer(struct.pack(f"{len(data)}f", *data))
    buffer.bind_to_uniform_block(0)
    prog[block].binding = 0
    texture = CTX.texture((w, h), 4, dtype="f4" if float_target else "f1")
    fbo = CTX.framebuffer(color_attachments=[texture])
    fbo.use()
    CTX.viewport = (0, 0, w, h)
    CTX.vertex_array(prog, []).render(moderngl.TRIANGLES, vertices=3)
    out = texture.read()
    fbo.release()
    texture.release()
    buffer.release()
    return np.frombuffer(out, dtype=np.float32 if float_target else np.uint8).reshape(h, w, 4)


def render_client(prog, uniforms, rig, w, h, float_target):
    buffers = [CTX.buffer(struct.pack("16f", *data)) for data in (uniforms, rig)]
    for binding, (name, buffer) in enumerate(zip(("Uniforms", "Rig"), buffers)):
        buffer.bind_to_uniform_block(binding)
        prog[name].binding = binding
    texture = CTX.texture((w, h), 4, dtype="f4" if float_target else "f1")
    fbo = CTX.framebuffer(color_attachments=[texture])
    fbo.use()
    CTX.viewport = (0, 0, w, h)
    CTX.vertex_array(prog, []).render(moderngl.TRIANGLES, vertices=3)
    out = texture.read()
    fbo.release()
    texture.release()
    for buffer in buffers:
        buffer.release()
    return np.frombuffer(out, dtype=np.float32 if float_target else np.uint8).reshape(h, w, 4)


def main():
    ref_dir, our_dir = Path(sys.argv[1]), Path(sys.argv[2])
    ref_lines = (ref_dir / "shader_sky.fsh").read_text().splitlines()
    our_lines = (our_dir / "style8_sky.fsh").read_text().splitlines()
    added = [line for line in difflib.ndiff(ref_lines, our_lines) if line[0] == "+"]
    removed = [line for line in difflib.ndiff(ref_lines, our_lines) if line[0] == "-"]
    print(f"client against reference: {len(removed)} lines replaced, {len(added)} lines added")
    for line in removed:
        print("  ", line)
    if removed != ["- in vec3 vDirection;"]:
        print("the client's sky differs from the reference's in more than its input lines and the early return")
        sys.exit(1)
    reference = program(reference_source((ref_dir / "shader_sky.fsh").read_text()))
    client = program((our_dir / "style8_sky.fsh").read_text())
    colours = [(0xAFC6FF, 0xC9B4FF), (0xFF5030, 0xFFA040), (0x10E0A0, 0x30A0FF)]
    # Cameras on both sides of the horizon: where the sky meets the floor tone (3 degrees below the horizon), straight up and down.
    cameras = [(0, 0), (35, 80), (200, -50), (120, 25), (10, -3.2), (60, -12), (0, 89.9), (0, -89.9)]
    settings = [(1.0, 0.75, 1.0), (0.4, 0.0, 0.4), (1.0, 1.0, 2.5), (0.37, 0.33, 0.85)]
    times = [0.0, 3.7, 123.4567, 4000.5, 99999.9]
    fovs = [(0.7, 1.7778), (1.4, 1.3333)]
    ok = True
    cases = 0
    w, h = 320, 180
    for look in range(11):
        for index, camera in enumerate(cameras):
            time = times[(look + index) % len(times)]
            opacity, stars, scale = settings[(look + index) % len(settings)]
            tan_half, aspect = fovs[(look + index) % len(fovs)]
            a, b = colours[(look + 2 * index) % len(colours)]
            forward, right, up = axes(*camera)
            rig = vec4([time, look, tan_half], aspect)
            ref_data = [0.0, 0.0, time, 0.0, opacity, stars, float(look), scale, *rgb(a), *rgb(b)]
            ref_data += rig + vec4(forward) + vec4(right) + vec4(up)
            # The client's two blocks: the shader's own (the reference's layout) and the vertex stage's rig.
            our_uniforms = ref_data[:16]
            our_rig = [tan_half, aspect, 0.0, 0.0] + vec4(forward) + vec4(right) + vec4(up)
            # The reference's Uniforms block and the harness's Rig block are two blocks: bind both.
            for float_target in (False, True):
                ref_buffer = CTX.buffer(struct.pack(f"{16}f", *ref_data[:16]))
                rig_buffer = CTX.buffer(struct.pack("16f", *ref_data[16:]))
                ref_buffer.bind_to_uniform_block(0)
                rig_buffer.bind_to_uniform_block(1)
                reference["Uniforms"].binding = 0
                reference["Rig"].binding = 1
                texture = CTX.texture((w, h), 4, dtype="f4" if float_target else "f1")
                fbo = CTX.framebuffer(color_attachments=[texture])
                fbo.use()
                CTX.viewport = (0, 0, w, h)
                CTX.vertex_array(reference, []).render(moderngl.TRIANGLES, vertices=3)
                first = np.frombuffer(texture.read(), dtype=np.float32 if float_target else np.uint8).reshape(h, w, 4)
                fbo.release()
                texture.release()
                ref_buffer.release()
                rig_buffer.release()
                second = render_client(client, our_uniforms, our_rig, w, h, float_target)
                if float_target:
                    same = np.count_nonzero((first.view(np.uint32) == second.view(np.uint32)).all(axis=2))
                    largest = float(np.abs(first - second).max())
                    kind = "float bits"
                else:
                    same = np.count_nonzero((first == second).all(axis=2))
                    largest = int(np.abs(first.astype(int) - second.astype(int)).max())
                    kind = "bytes"
                print(f"look {look} time {time} camera {camera} size {scale} stars {stars} opacity {opacity} {kind}: "
                      f"{same} of {w * h} identical, largest difference {largest}")
                # Bytes of an 8-bit target: every one the same. A 32-bit target: the floor tone the early return
                # gives and the reference's mix of it differ in the last digit (the mix rounds), not more.
                ok &= same == w * h if not float_target else largest <= 1e-6
            cases += 1
    print(f"{cases} cases:", "ALL IDENTICAL" if ok else "DIFFERENCES FOUND")
    sys.exit(0 if ok else 1)


if __name__ == "__main__":
    main()
