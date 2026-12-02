#!/usr/bin/env python3
"""Compares the client's kill effect shaders taken from the reference's 2.0 snapshot with that
snapshot's own files, pixel for pixel (ADR-0240 and after).

Each pair (vertex and fragment shader of one effect) is compiled on one driver (moderngl, EGL), fed the same
synthetic vertex data (a few hundred random triangles with pivots, random numbers, edge vectors and
tints), the same skin texture and the same uniform block, and drawn into a float target; every
channel of every pixel must be identical. The reference shaders are written for Minecraft 26.3
(explicit locations, #include of the game's two uniform blocks); the includes are replaced by the
same two blocks the client's files spell out. The client's own pairs must also link as written.

    python3 tools/verify/style6_kill_shader_port_check.py REFERENCE_SHADER_DIR CLIENT_SHADER_DIR

REFERENCE_SHADER_DIR is the snapshot's assets/pulse/shaders/core, CLIENT_SHADER_DIR the client's
assets/kuruma/shaders/core. Prints one line per case and ALL IDENTICAL, or the first difference.
"""
import math
import struct
import sys
from pathlib import Path

import moderngl
import numpy as np

CTX = moderngl.create_standalone_context(backend="egl")
REFERENCE, CLIENT = (Path(p) for p in sys.argv[1:3])
FAILURES = []
CASES = []
DYNAMIC = """layout(std140) uniform DynamicTransforms {
    mat4 ModelViewMat;
    vec4 ColorModulator;
    vec3 ModelOffset;
    mat4 TextureMat;
};
"""
PROJECTION = """layout(std140) uniform Projection {
    mat4 ProjMat;
};
"""
ATTRIBUTES = [("Position", 3), ("UV0", 2), ("Pivot", 3), ("Aux", 4), ("Edge", 3), ("Tint", 3)]
WIDTH = HEIGHT = 192


FOG = """layout(std140) uniform Fog {
    vec4 FogColor;
    float FogEnvironmentalStart;
    float FogEnvironmentalEnd;
    float FogRenderDistanceStart;
    float FogRenderDistanceEnd;
    float FogSkyEnd;
    float FogCloudsEnd;
};
float linear_fog_value(float vertexDistance, float fogStart, float fogEnd) {
    if (vertexDistance <= fogStart) {
        return 0.0;
    } else if (vertexDistance >= fogEnd) {
        return 1.0;
    }
    return (vertexDistance - fogStart) / (fogEnd - fogStart);
}
float total_fog_value(float sphericalVertexDistance, float cylindricalVertexDistance, float environmentalStart, float environmantalEnd, float renderDistanceStart, float renderDistanceEnd) {
    return max(linear_fog_value(sphericalVertexDistance, environmentalStart, environmantalEnd), linear_fog_value(cylindricalVertexDistance, renderDistanceStart, renderDistanceEnd));
}
float fog_spherical_distance(vec3 pos) {
    return length(pos);
}
float fog_cylindrical_distance(vec3 pos) {
    float distXZ = length(pos.xz);
    float distY = abs(pos.y);
    return max(distXZ, distY);
}
"""
GLOBALS = """layout(std140) uniform Globals {
    ivec3 CameraBlockPos;
    vec3 CameraOffset;
    vec2 ScreenSize;
    float GlintAlpha;
    float GameTime;
    int MenuBlurRadius;
    int UseRgss;
};
"""


def reference_source(name):
    text = (REFERENCE / name).read_text(encoding="utf-8")
    return (text.replace("#include <minecraft:dynamictransforms.glsl>", DYNAMIC)
            .replace("#include <minecraft:projection.glsl>", PROJECTION)
            .replace("#include <minecraft:fog.glsl>", FOG)
            .replace("#include <minecraft:globals.glsl>", GLOBALS))


def perspective(fov, aspect, near, far):
    f = 1.0 / math.tan(fov / 2.0)
    m = np.zeros((4, 4), dtype="f4")
    m[0, 0] = f / aspect
    m[1, 1] = f
    m[2, 2] = (far + near) / (near - far)
    m[2, 3] = -1.0
    m[3, 2] = 2.0 * far * near / (near - far)
    return m  # column-major as written below


def translation(x, y, z):
    m = np.eye(4, dtype="f4")
    m[3, 0:3] = (x, y, z)
    return m


def block(program, name, data, binding):
    if name not in program:
        return None
    buffer = CTX.buffer(data)
    program[name].binding = binding
    buffer.bind_to_uniform_block(binding)
    return buffer


def vertices(rng, count, kinds):
    """count random triangles (3 vertices each); one chunk pivot, random and kind per triangle."""
    rows = []
    for _ in range(count):
        centre = rng.uniform((-0.5, 0.0, -0.5), (0.5, 1.8, 0.5))
        pivot = centre + rng.uniform(-0.1, 0.1, 3)
        aux_x = rng.uniform()
        kind = kinds[rng.integers(len(kinds))]
        aux = (aux_x, kind, rng.uniform(0.1, 0.5), rng.uniform())
        tint = rng.uniform(0.6, 1.0, 3)
        for corner in range(3):
            position = centre + rng.uniform(-0.15, 0.15, 3)
            uv = rng.uniform(0.0, 1.0, 2)
            if kind > 2.5:
                uv = np.array([(-1.0, 0.0), (1.0, 0.0), (1.0, 1.0)][corner])
                position = np.array([uv[0], uv[1], 0.0])
            edge = np.zeros(3)
            edge[corner] = 1.0
            rows.append(np.concatenate([position, uv, pivot, aux, edge, tint]).astype("f4"))
    return np.array(rows, dtype="f4")


def simple_vertices(rng, count, extra):
    """count random triangles; each vertex is position, uv and {extra} more floats (a normal or a face coordinate)."""
    rows = []
    for _ in range(count):
        centre = rng.uniform((-0.6, 0.0, -0.6), (0.6, 1.8, 0.6))
        normal = rng.normal(size=3)
        normal /= np.linalg.norm(normal)
        for corner in range(3):
            position = centre + rng.uniform(-0.25, 0.25, 3)
            uv = rng.uniform(0.0, 1.0, 2)
            more = normal if extra == 3 else rng.uniform(0.0, 1.0, 2)
            rows.append(np.concatenate([position, uv, more]).astype("f4"))
    return np.array(rows, dtype="f4")


def draw(program, data, blocks, texture, attributes=None):
    attributes = attributes or ATTRIBUTES
    keep = [block(program, name, payload, 2 + i) for i, (name, payload) in enumerate(blocks)]
    vbo = CTX.buffer(data.tobytes())
    content = []
    fmt = []
    names = []
    for name, size in attributes:
        fmt.append(f"{size}f" if name in program else f"{size * 4}x")
        if name in program:
            names.append(name)
    vao = CTX.vertex_array(program, [(vbo, " ".join(fmt), *names)])
    texture.use(0)
    if "Sampler0" in program:
        program["Sampler0"].value = 0
    colour = CTX.texture((WIDTH, HEIGHT), 4, dtype="f4")
    depth = CTX.depth_texture((WIDTH, HEIGHT))
    fbo = CTX.framebuffer(color_attachments=[colour], depth_attachment=depth)
    fbo.use()
    fbo.clear(0.2, 0.3, 0.4, 0.5)
    CTX.disable(moderngl.CULL_FACE)
    CTX.enable(moderngl.DEPTH_TEST)
    vao.render(moderngl.TRIANGLES)
    image = np.frombuffer(fbo.read(components=4, dtype="f4"), dtype="f4").reshape(HEIGHT, WIDTH, 4).copy()
    for item in keep + [vbo, vao, colour, depth, fbo]:
        if item is not None:
            item.release()
    return image


def compare(name, a, b):
    CASES.append(name)
    if a.tobytes() != b.tobytes():
        diff = np.argwhere(a != b)
        FAILURES.append(name)
        print(f"{name}: DIFFERENT, {len(diff)} channels, first at {tuple(diff[0])}: {a[tuple(diff[0])]} vs {b[tuple(diff[0])]}")
    else:
        print(f"{name}: identical ({len(np.unique(a.reshape(-1, 4), axis=0))} distinct pixels)")


def std140_transforms():
    """Camera: a perspective projection, the world matrix puts the feet four blocks ahead."""
    dynamic = np.eye(4, dtype="f4").tobytes() + struct.pack("4f", 1, 1, 1, 1) + struct.pack("3f1x", 0, 0, 0) \
        + np.eye(4, dtype="f4").tobytes()
    projection = perspective(math.radians(60.0), 1.0, 0.05, 100.0).tobytes()
    return dynamic, projection


def world(angle):
    c, s = math.cos(angle), math.sin(angle)
    m = np.array([[c, 0, -s, 0], [0, 1, 0, 0], [s, 0, c, 0], [0, 0, 0, 1]], dtype="f4")
    m[3, 0:3] = (0.0, -1.0, -4.0)
    return m.tobytes()


def pair(effect, kinds, params, times, seeds, reference=None, client=None, attributes=None, extra=0,
         block_name="KillFormParams"):
    reference = reference or f"kill_{effect}"
    client = client or f"style6_kill_{effect}"
    ref = CTX.program(vertex_shader=reference_source(f"{reference}.vsh"),
                      fragment_shader=reference_source(f"{reference}.fsh"))
    new = CTX.program(vertex_shader=(CLIENT / f"{client}.vsh").read_text(encoding="utf-8"),
                      fragment_shader=(CLIENT / f"{client}.fsh").read_text(encoding="utf-8"))
    print(f"{effect}: the client's vertex and fragment shaders link")
    rng = np.random.default_rng(7)
    skin = CTX.texture((32, 32), 4, np.concatenate([rng.uniform(0.2, 1.0, (32 * 32, 3)),
                                                    np.where(rng.uniform(size=(32 * 32, 1)) > 0.1, 1.0, 0.0)],
                                                   axis=1).astype("f4").tobytes(), dtype="f4")
    skin.filter = (moderngl.NEAREST, moderngl.NEAREST)
    dynamic, projection = std140_transforms()
    for seed in seeds:
        data = (simple_vertices(np.random.default_rng(seed), 260, extra) if attributes
                else vertices(np.random.default_rng(seed), 260, kinds))
        for time in times:
            for variant, angle in enumerate((0.0, 1.9)):
                images = [draw(program, data,
                               [("DynamicTransforms", dynamic), ("Projection", projection),
                                (block_name, params(world(angle), time, seed))], skin, attributes)
                          for program in (ref, new)]
                compare(f"{effect} seed={seed} p={time} view={variant}", *images)


def singularity_params(part):
    def build(world_matrix, progress, seed):
        # mat4, int part, float progress, float height, vec3 holeCenter, vec3 diskNormal, float time, float seed,
        # vec4 color, float holeRadius, vec3 cameraLocal, vec2 diskAxis, float flash (std140)
        data = world_matrix + struct.pack("i2f", part, progress, 1.8) + b"\0" * 4 + struct.pack("3f", 0.0, 1.0, 0.0)
        data += b"\0" * 4 + struct.pack("3f", 0.25, 0.9, 0.2) + struct.pack("2f", progress * 3.0, seed * 0.01)
        data += b"\0" * 12 + struct.pack("4f", 1.0, 0.65, 0.3, 0.9) + struct.pack("f", 0.5) + b"\0" * 12
        data += struct.pack("3f", 0.0, 1.0, 4.0) + b"\0" * 4 + struct.pack("2f", 0.4, 0.9) + struct.pack("f", 0.7)
        return data.ljust(192, b"\0")
    return build


def freeze_params(world_matrix, progress, seed):
    return world_matrix + struct.pack("3f", progress, 4.0, 1.8) + b"\0" * 4 + struct.pack("4f", 0.63, 0.86, 1.0, 0.9)


def burn_params(world_matrix, progress, seed):
    # mat4, 4 floats, vec3 wind, vec3 sweep, vec2 keyRange, float voxelSize, vec3 cameraLocal, vec4 color
    data = world_matrix + struct.pack("4f", progress, 3.5, seed * 0.1, 1.8)
    data += struct.pack("3f", 0.6, 0.0, 0.8) + b"\0" * 4 + struct.pack("3f", 0.2, -0.95, 0.25) + b"\0" * 4
    data += struct.pack("2f", -1.9, 0.4) + struct.pack("f", 0.075) + b"\0" * 4 + struct.pack("3f", 0.0, 1.0, 4.0) + b"\0" * 4
    data += struct.pack("4f", 1.0, 0.48, 0.12, 0.95)
    return data


for part in range(6):
    ref_kinds = [0.0]
    print(f"-- singularity part {part}")
    pair("singularity", ref_kinds, singularity_params(part), (0.05, 0.3, 0.6, 0.8, 0.9, 0.99), (1, 2))
print("-- freeze")
pair("freeze", [0.0, 2.0], freeze_params, (0.0, 0.2, 0.35, 0.44, 0.5, 0.7, 0.95), (1, 2, 3))
print("-- burn")
pair("burn", [0.0, 1.0, 3.0], burn_params, (0.02, 0.15, 0.3, 0.5, 0.7, 0.9), (1, 2, 3))

def lotus_params(part):
    def build(world_matrix, progress, seed):
        # mat4, int part, float progress, float time, float seed, vec4 color
        return world_matrix + struct.pack("i3f", part, progress, progress * 3.0, (seed % 7) / 7.0) \
            + struct.pack("4f", 1.0, 0.56, 0.78, 0.9)
    return build


def echo_params(world_matrix, progress, seed):
    # mat4, vec4 color, float progress, float time, float skinMix, float height
    return world_matrix + struct.pack("4f", 0.3, 0.8, 1.0, 0.9) + struct.pack("4f", progress, progress * 1.6, 0.6, 1.8)


print("-- lotus")
for part in range(3):
    pair("lotus", [0.0], lotus_params(part), (0.05, 0.3, 0.6, 0.8, 0.9, 0.99), (1, 2), reference="jump_lotus",
         client="style6_jump_lotus", attributes=[("Position", 3), ("UV0", 2), ("Normal", 3)], extra=3,
         block_name="LotusParams")
print("-- echo")
pair("echo", [0.0], echo_params, (0.01, 0.1, 0.3, 0.5, 0.8, 0.97), (1, 2, 3), reference="trail_echo",
     client="style6_trail_echo", attributes=[("Position", 3), ("UV0", 2), ("FaceUV", 2)], extra=2,
     block_name="EchoParams")

def glint_check():
    """The glint shader (ADR-0263): the reference's block is PulseGlint, the client's GlintBlock; every pattern,
    colour mode, scale, texture size and fog gets the same vertices and numbers in both."""
    ref = CTX.program(vertex_shader=reference_source("enchant_glint.vsh"),
                      fragment_shader=reference_source("enchant_glint.fsh"))
    new = CTX.program(vertex_shader=(CLIENT / "style6_enchant_glint.vsh").read_text(encoding="utf-8"),
                      fragment_shader=(CLIENT / "style6_enchant_glint.fsh").read_text(encoding="utf-8"))
    print("glint: the client's vertex and fragment shaders link")
    dynamic, projection = std140_transforms()
    fog = struct.pack("4f", 0.5, 0.5, 0.5, 1.0) + struct.pack("6f", 0.0, 7.0, 2.0, 9.0, 12.0, 20.0) + b"\0" * 8
    attributes = [("Position", 3), ("UV0", 2), ("Pad", 2)]
    skin = CTX.texture((4, 4), 4, np.zeros((4, 4, 4), dtype="f4").tobytes(), dtype="f4")
    for seed in (1, 2):
        data = simple_vertices(np.random.default_rng(seed), 260, 2)
        for pattern in range(3):
            for mode, (texels, scale, time) in ((0, (1024.0, 1.0, 0.7)), (1, (64.0, 1.0, 3.3)), (2, (1024.0, 2.5, 11.9)),
                                                (1, (1024.0, 0.25, 40.2)), (0, (64.0, 3.0, 7.7)), (2, (64.0, 1.0, 120.4))):
                block = struct.pack("4f", 0.9, 0.4, 0.2, 1.3) + struct.pack("4f", 0.1, 0.5, 1.0, 0.0) \
                    + struct.pack("4f", mode, pattern, time, 0.0) + struct.pack("4f", texels, texels, 0.25 * scale, 0.0)
                globals_ = struct.pack("3i", 0, 0, 0) + b"\0" * 4 + struct.pack("3f", 0, 0, 0) + b"\0" * 4 \
                    + struct.pack("2f", 1920.0, 1080.0) + struct.pack("2f", 0.8, time) + struct.pack("2i", 0, 0)
                images = [draw(program, data,
                               [("DynamicTransforms", dynamic), ("Projection", projection), ("Fog", fog),
                                ("Globals", globals_), (name, block)], skin, attributes)
                          for program, name in ((ref, "PulseGlint"), (new, "GlintBlock"))]
                compare(f"glint seed={seed} pattern={pattern} mode={mode} texels={texels} scale={scale} t={time}", *images)


print("-- glint")
glint_check()


def phoenix_params(world_matrix, seconds, seed):
    # mat4 WorldMat, float time, vec3 cameraLocal, vec4 color (std140: the vec3 starts at 80, the vec4 at 96)
    return world_matrix + struct.pack("f", seconds) + b"\0" * 12 + struct.pack("3f", 0.0, 1.3, 4.0) + b"\0" * 4 \
        + struct.pack("4f", 1.0, 0.48, 0.12, 0.9)


def soul_params(world_matrix, seconds, seed):
    # mat4 WorldMat, float time, float height, float seed, vec3 back (at 80), vec4 color (at 96)
    return world_matrix + struct.pack("3f", seconds, 1.8, seed * 0.17) + b"\0" * 4 + struct.pack("3f", 0.6, 0.0, -0.8) \
        + b"\0" * 4 + struct.pack("4f", 0.5, 0.85, 1.0, 0.9)


def chains_params(world_matrix, seconds, seed):
    # mat4 WorldMat, floats time, height, girth, scale, seed (end at 84), vec3 cameraLocal (at 96), vec4 color (at 112)
    return world_matrix + struct.pack("5f", seconds, 1.8, 0.35, 1.0 + 0.1 * seed, seed * 0.17) + b"\0" * 12 \
        + struct.pack("3f", 0.0, 1.3, 4.0) + b"\0" * 4 + struct.pack("4f", 0.7, 0.4, 1.0, 0.9)


def glitch_params(draw_pass):
    def build(world_matrix, seconds, seed):
        # floats time, height, girth, scale, seed, vec3 cameraLocal (96), float drawPass (108), vec3 ghost (112), vec4 color (128)
        return world_matrix + struct.pack("5f", seconds, 1.8, 0.35, 1.0, seed * 0.17) + b"\0" * 12 \
            + struct.pack("3f", 0.0, 1.3, 4.0) + struct.pack("f", draw_pass) + struct.pack("3f", 0.7, 0.0, -0.4) \
            + b"\0" * 4 + struct.pack("4f", 0.25, 1.0, 0.8, 0.9)
    return build


def joker_params(world_matrix, seconds, seed):
    # floats time, height, girth, scale, seed, lookYaw (end at 88), vec3 cameraLocal (96), vec4 color (112),
    # vec4 spriteRect (128), float hasSprite (144)
    return world_matrix + struct.pack("6f", seconds, 1.8, 0.35, 1.0, seed * 0.17, 0.4 * seed) + b"\0" * 8 \
        + struct.pack("3f", 0.0, 1.3, 4.0) + b"\0" * 4 + struct.pack("4f", 0.8, 0.15, 0.2, 0.9) \
        + struct.pack("4f", 0.25, 0.5, 0.3125, 0.5625) + struct.pack("f", seed % 2) + b"\0" * 12


print("-- totem phoenix")
pair("phoenix", [0.0, 1.0], phoenix_params, (0.1, 0.5, 1.0, 1.6, 2.2, 3.0, 3.7), (1, 2, 3), reference="totem_phoenix",
     client="style6_totem_phoenix", block_name="TotemParams")
print("-- totem soul")
pair("soul", [0.0, 1.0, 2.0], soul_params, (0.05, 0.3, 0.7, 0.95, 1.1, 1.4, 1.8), (1, 2, 3), reference="totem_soul",
     client="style6_totem_soul", block_name="TotemParams")

print("-- totem chains")
pair("chains", [0.0, 1.0, 2.0, 3.0], chains_params, (0.05, 0.3, 0.7, 0.85, 1.0, 1.4, 2.0), (1, 2, 3), reference="totem_chains",
     client="style6_totem_chains", block_name="TotemParams")
for draw_pass in (0, 1, 2, 3, 5, 6):
    print(f"-- totem glitch, pass {draw_pass}")
    pair(f"glitch{draw_pass}", [0.0, 1.0, 2.0, 3.0], glitch_params(draw_pass), (0.05, 0.4, 0.9, 1.2, 1.4), (1, 2),
         reference="totem_glitch", client="style6_totem_glitch", block_name="TotemParams")

print("-- totem joker")
pair("joker", [0.0, 1.0, 2.0], joker_params, (0.1, 0.5, 1.0, 1.4, 1.7, 2.0, 2.6, 3.4), (1, 2, 3), reference="totem_joker",
     client="style6_totem_joker", block_name="TotemParams")

if FAILURES:
    print(f"{len(FAILURES)} of {len(CASES)} DIFFERENT")
    sys.exit(1)
print(f"{len(CASES)} cases, ALL IDENTICAL")
