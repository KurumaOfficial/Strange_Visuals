#!/usr/bin/env python3
"""Draws the frames dumped by PrisonRigTest and ShahedRigTest (KURUMA_SCENE_DUMP=<dir>) with the client's own
shaders offscreen (moderngl, EGL), so that the models and their scenarios can be looked at without starting the
game (ADR-0270, ADR-0271).

    python3 tools/verify/style6_kill_scene_preview.py DUMP_DIR CLIENT_SHADER_DIR OUT_DIR

Draws, as the game does: the ground (cracks, soot and crater), the model with depth, then the prison's outline from
the reversed triangles with back faces culled. The camera stands six blocks before the target at eye height, looking
at it; for the drone, before the hit, it follows the drone from the side.
"""
import json
import math
import struct
import sys
from pathlib import Path

import moderngl
import numpy as np
from PIL import Image

DUMP, CLIENT, OUT = (Path(p) for p in sys.argv[1:4])
OUT.mkdir(parents=True, exist_ok=True)
CTX = moderngl.create_standalone_context(backend="egl")
WIDTH, HEIGHT = 960, 540
FLOATS = 24
DYNAMIC = """layout(std140) uniform DynamicTransforms {
    mat4 ModelViewMat;
    vec4 ColorModulator;
    vec3 ModelOffset;
    mat4 TextureMat;
};
"""


def look_at(eye, target, up=(0.0, 1.0, 0.0)):
    eye, target, up = (np.array(v, dtype="f4") for v in (eye, target, up))
    f = target - eye
    f /= np.linalg.norm(f)
    s = np.cross(f, up)
    s /= np.linalg.norm(s)
    u = np.cross(s, f)
    m = np.eye(4, dtype="f4")
    m[0:3, 0] = s
    m[0:3, 1] = u
    m[0:3, 2] = -f
    m[3, 0:3] = (-np.dot(s, eye), -np.dot(u, eye), np.dot(f, eye))
    return m  # numpy [column, row], written as is: column-major in memory


def perspective(fov, aspect, near, far):
    f = 1.0 / math.tan(fov / 2.0)
    m = np.zeros((4, 4), dtype="f4")
    m[0, 0] = f / aspect
    m[1, 1] = f
    m[2, 2] = (far + near) / (near - far)
    m[2, 3] = -1.0
    m[3, 2] = 2.0 * far * near / (near - far)
    return m


EYE = (0.0, 1.7, -6.0)
VIEW = look_at(EYE, (0.0, 1.5, 0.0))


def set_camera(eye, target):
    global EYE, VIEW
    EYE = tuple(float(v) for v in eye)
    VIEW = look_at(EYE, target)

FOV = math.radians(70.0)
PROJECTION = perspective(FOV, WIDTH / HEIGHT, 0.05, 100.0)
PIXEL = FOV / HEIGHT


def program(name, define=None):
    def text(file):
        t = (CLIENT / file).read_text(encoding="utf-8")
        if define:
            head, rest = t.split("\n", 1)
            t = f"{head}\n#define {define}\n{rest}"
        return t
    return CTX.program(vertex_shader=text(f"{name}.vsh"), fragment_shader=text(f"{name}.fsh"))


def drone_block(frame, matrices, part, blur=0.0):
    data = bytearray(960)
    data[0:64] = np.eye(4, dtype="f4").tobytes()
    data[64:64 + 12 * 64] = matrices.astype("f4").tobytes()
    struct.pack_into("i", data, 832, part)
    struct.pack_into("3f", data, 848, *EYE)
    struct.pack_into("3f", data, 864, 0.35, 0.85, 0.4)
    struct.pack_into("7f", data, 876, 0.95, frame["appear"], frame["tau"], frame["paint"], frame["propAngle"], blur, 0.0)
    struct.pack_into("4f", data, 912, 0.0, 0.0, frame["scorch"], frame["alpha"])
    struct.pack_into("4f", data, 928, 0.0, 0.0, frame["crater"], frame["alpha"])
    struct.pack_into("3f", data, 944, frame["debris"], frame["glow"], frame["seed"])
    return bytes(data)


def draw_drone(frame, body, drone, bind):
    matrices, prop = drone
    solid = program("style6_kill_shahed")
    attributes = [("Position", 3), ("Normal", 3), ("Mat", 4), ("Local", 3)]
    fmt = " ".join(f"{s}f" if n in solid else f"{s * 4}x" for n, s in attributes)
    names = [n for n, _ in attributes if n in solid]
    dynamic = VIEW.tobytes() + struct.pack("4f", 1, 1, 1, 1) + struct.pack("3f1x", 0, 0, 0) + np.eye(4, dtype="f4").tobytes()
    keep = []
    for data, part, blend in ((body, 0, False), (prop, 1, True)):
        for n, payload, index in (("DynamicTransforms", dynamic, 0), ("Projection", PROJECTION.tobytes(), 1),
                                  ("ShahedParams", drone_block(frame, matrices, part, 0.0 if frame["tau"] >= 0 else 1.2), 2)):
            if n in solid:
                buf = CTX.buffer(payload)
                solid[n].binding = index
                buf.bind_to_uniform_block(index)
                keep.append(buf)
        vbo = CTX.buffer(data.tobytes())
        vao = CTX.vertex_array(solid, [(vbo, fmt, *names)])
        if blend:
            CTX.enable(moderngl.BLEND)
            CTX.blend_func = moderngl.ONE, moderngl.ONE_MINUS_SRC_ALPHA
            CTX.depth_mask = False
        vao.render(moderngl.TRIANGLES)
        CTX.disable(moderngl.BLEND)
        CTX.depth_mask = True


def block(frame, part):
    data = bytearray(240)
    data[0:64] = np.eye(4, dtype="f4").tobytes()
    struct.pack_into("i", data, 64, part)
    struct.pack_into("3f", data, 80, *EYE)
    struct.pack_into("2f", data, 92, PIXEL, frame["time"])
    struct.pack_into("f", data, 100, frame["seed"])
    struct.pack_into("3f", data, 112, 0.35, 0.85, 0.4)
    struct.pack_into("2f", data, 124, 0.95, frame["dissolve"])
    struct.pack_into("4f", data, 144, 0.0, 0.0, frame["crackReach"], frame["crackAlpha"])
    struct.pack_into("f", data, 160, frame["crater"])
    struct.pack_into("12f", data, 176, *frame["seams"])
    struct.pack_into("f", data, 224, frame["tearing"])
    return bytes(data)


def render(frame, vertices, name, drone=None):
    colour = CTX.texture((WIDTH, HEIGHT), 4, dtype="f1")
    depth = CTX.depth_texture((WIDTH, HEIGHT))
    fbo = CTX.framebuffer(color_attachments=[colour], depth_attachment=depth)
    fbo.use()
    fbo.clear(0.58, 0.72, 0.9, 1.0)
    dynamic = VIEW.tobytes() + struct.pack("4f", 1, 1, 1, 1) + struct.pack("3f1x", 0, 0, 0) + np.eye(4, dtype="f4").tobytes()
    projection = PROJECTION.tobytes()
    buffers = []

    def bind(prog, part, slot):
        params = ("ShahedParams", drone_block(frame, drone[0], part), 2) if drone is not None \
            else ("PrisonParams", block(frame, part), 2)
        for n, payload, index in (("DynamicTransforms", dynamic, 0), ("Projection", projection, 1), params):
            if n in prog:
                buf = CTX.buffer(payload)
                prog[n].binding = index + slot * 3
                buf.bind_to_uniform_block(index + slot * 3)
                buffers.append(buf)

    CTX.enable(moderngl.DEPTH_TEST)
    # the floor: a plain green square
    floor = CTX.program(vertex_shader="""#version 330
layout(std140) uniform DynamicTransforms { mat4 ModelViewMat; vec4 C; vec3 O; mat4 T; };
layout(std140) uniform Projection { mat4 ProjMat; };
in vec3 Position; void main() { gl_Position = ProjMat * ModelViewMat * vec4(Position, 1.0); }""",
                        fragment_shader="""#version 330
out vec4 f; void main() { f = vec4(0.36, 0.52, 0.26, 1.0); }""")
    quad = np.array([(-30, 0, -30), (30, 0, -30), (30, 0, 30), (-30, 0, -30), (30, 0, 30), (-30, 0, 30)], dtype="f4")
    bind(floor, 0, 0)
    vbo = CTX.buffer(quad.tobytes())
    vao = CTX.vertex_array(floor, [(vbo, "3f", "Position")])
    CTX.disable(moderngl.CULL_FACE)
    vao.render(moderngl.TRIANGLES)

    # cracks, soot and crater: squares of the ground, blended
    ground = program("style6_kill_shahed" if drone is not None else "style6_kill_prison", "GROUND_FORMAT")
    bind(ground, 2, 1)
    tiles = []
    for x in range(-8, 8):
        for z in range(-8, 8):
            for dx, dz in ((0, 1), (1, 1), (1, 0), (0, 1), (1, 0), (0, 0)):
                tiles += [x + dx, 0.012, z + dz, 0.0, 0.0]
    gvbo = CTX.buffer(np.array(tiles, dtype="f4").tobytes())
    gvao = CTX.vertex_array(ground, [(gvbo, "3f 2f", "Position", "UV0")])
    CTX.enable(moderngl.BLEND)
    CTX.blend_func = moderngl.ONE, moderngl.ONE_MINUS_SRC_ALPHA
    CTX.depth_mask = False
    if drone is None or frame["tau"] >= 0:
        gvao.render(moderngl.TRIANGLES)
    CTX.depth_mask = True
    CTX.disable(moderngl.BLEND)

    if drone is not None:
        draw_drone(frame, vertices, drone, bind)
    elif len(vertices):
        solid = program("style6_kill_prison")
        attributes = [("Position", 3), ("Normal", 3), ("Face", 4), ("Mat", 4), ("Look", 4), ("Hull", 3), ("Local", 3)]
        fmt = " ".join(f"{s}f" if n in solid else f"{s * 4}x" for n, s in attributes)
        names = [n for n, _ in attributes if n in solid]
        bind(solid, 0, 2)
        svbo = CTX.buffer(vertices.tobytes())
        svao = CTX.vertex_array(solid, [(svbo, fmt, *names)])
        CTX.disable(moderngl.CULL_FACE)
        svao.render(moderngl.TRIANGLES)
        # the outline: the same triangles reversed, front faces culled
        reversed_data = vertices.reshape(-1, 3, FLOATS)[:, [0, 2, 1], :].reshape(-1, FLOATS)
        bind(solid, 1, 3)
        ovbo = CTX.buffer(np.ascontiguousarray(reversed_data).tobytes())
        ovao = CTX.vertex_array(solid, [(ovbo, fmt, *names)])
        CTX.enable(moderngl.CULL_FACE)
        ovao.render(moderngl.TRIANGLES)
        CTX.disable(moderngl.CULL_FACE)
    image = np.frombuffer(fbo.read(components=4), dtype="u1").reshape(HEIGHT, WIDTH, 4)[::-1, :, :3]
    Image.fromarray(image).save(OUT / f"{name}.png")


for meta in sorted(DUMP.glob("prison_*.json")):
    frame = json.loads(meta.read_text())
    data = np.fromfile(meta.with_suffix(".bin"), dtype="<f4").reshape(-1, FLOATS)
    render(frame, data, meta.stem)
    print(meta.stem, len(data), "vertices")

if (DUMP / "drone_body.bin").exists():
    body = np.fromfile(DUMP / "drone_body.bin", dtype="<f4").reshape(-1, 13)
    prop = np.fromfile(DUMP / "drone_prop.bin", dtype="<f4").reshape(-1, 13)
    for meta in sorted(DUMP.glob("drone_0*.json")):
        frame = json.loads(meta.read_text())
        matrices = np.fromfile(meta.with_suffix(".bin"), dtype="<f4").reshape(12, 16)
        if frame["tau"] < 0:
            at = matrices[0][12:15]
            set_camera(at + np.array([6.0, 2.0, -8.0]), at)
        else:
            set_camera((-7.0, 3.0, -9.0), (0.0, 1.0, 0.0))
        render(frame, body, meta.stem, drone=(matrices, prop))
        print(meta.stem, len(body), "vertices")
