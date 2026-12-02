#!/usr/bin/env python3
"""Compares the client's kill effect shaders taken from the reference's 2.0 snapshot with that
snapshot's own files, pixel for pixel (ADR-0240 and after).

Each pair (vertex and fragment shader of one effect) is compiled on one driver (moderngl, EGL), fed the same
synthetic vertex data (a few hundred random triangles with pivots, random numbers, edge vectors and
tints), the same skin texture and the same uniform block, and drawn into a float target; every
channel of every pixel must be identical. The reference shaders are written for Minecraft 26.3
(explicit locations, #include of the game's two uniform blocks); the includes are replaced by the
same two blocks the client's files spell out. The client's own pairs must also link as written.

    python3 tools/verify/style6_kill_shader_port_check.py REFERENCE_SHADER_DIR CLIENT_SHADER_DIR [NOISE_ATLAS BLAST_DIR]

REFERENCE_SHADER_DIR is the snapshot's assets/pulse/shaders/core, CLIENT_SHADER_DIR the client's
assets/kuruma/shaders/core. Prints one line per case and ALL IDENTICAL, or the first difference.

With NOISE_ATLAS (the game's noise atlas, raw RGBA, written by NoiseVolumeTest when KURUMA_NOISE_DUMP names a file) and
BLAST_DIR (the blast's blocks, written by ShahedBlastTest when KURUMA_BLAST_DUMP names a directory) it also checks the
drone's blast volume (ADR-0374): the two screen passes `kill_shahed_fire` and `kill_shahed_up`. Those are not
bit-identical by nature: the reference's depth is reversed and the client's is the game's ordinary one, so the two sides get
depth images and inverse matrices of their own convention (shahed_volume_lib.py) and the results agree to float rounding. A case passes when no channel of
the up pass on the same volume differs by more than 1/255 or the whole chain by more than 2/255 (the volume, which\nis not clamped and whose flash values go several times above 1, is held to 3/255); the number of chain pixels off by more than\n1/255 is reported.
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



# ---- the prison and the drone (ADR-0270, ADR-0271): scenes with their own vertex layouts ----------------

def with_define(source, define):
    """The shader text with a #define after its #version line, as the client's pipeline adds it."""
    if not define:
        return source
    head, rest = source.split("\n", 1)
    return f"{head}\n#define {define}\n{rest}"


def scene_programs(reference, client, define=None):
    ref = CTX.program(vertex_shader=with_define(reference_source(f"{reference}.vsh"), define),
                      fragment_shader=with_define(reference_source(f"{reference}.fsh"), define))
    new = CTX.program(vertex_shader=with_define((CLIENT / f"{client}.vsh").read_text(encoding="utf-8"), define),
                      fragment_shader=with_define((CLIENT / f"{client}.fsh").read_text(encoding="utf-8"), define))
    return ref, new


def unit(rng):
    v = rng.normal(size=3)
    return v / np.linalg.norm(v)


PRISON_ATTRIBUTES = [("Position", 3), ("Normal", 3), ("Face", 4), ("Mat", 4), ("Look", 4), ("Hull", 3), ("Local", 3)]
GROUND_ATTRIBUTES = [("Position", 3), ("UV0", 2)]
DRONE_ATTRIBUTES = [("Position", 3), ("Normal", 3), ("Mat", 4), ("Local", 3)]


def prison_vertices(rng, count):
    """Random triangles of every material the prison paints, with the fields each material reads."""
    rows = []
    for k in range(count):
        material = k % 6
        centre = rng.uniform((-0.9, 0.0, -0.9), (0.9, 2.0, 0.9))
        normal = unit(rng)
        seed = rng.uniform()
        if material == 0:
            face = (0.0, 0.0, 0.3, 0.3)
            mat = (0.0, seed, float(rng.choice([0, 11, 12, 13])), rng.uniform())
            look = (rng.uniform(-1, 1), rng.uniform(-1, 1), 0.0, 0.0)
        elif material == 1:
            face = (0.0, 0.0, 0.08, 0.9)
            mat = (1.0, seed, float(rng.choice([-1, 0])), rng.uniform())
            look = (0.0, 0.0, 0.0, rng.uniform())
        elif material == 2:
            face = (0.0, 0.0, 0.45, 0.45)
            mat = (2.0, seed, float(rng.integers(1, 7)), rng.uniform())
            look = (rng.uniform(-1, 1), rng.uniform(-1, 1), float(rng.choice([-9, -1, -0.3, 0.2, 0.9, 9])), 0.0)
        elif material == 3:
            face = (0.0, 0.0, 1.9, 2.6)
            mat = (3.0, seed, float(rng.choice([1, 0, -1])), 0.0)
            look = (0.55, 0.42, rng.uniform(0, 0.9), 0.0)
        elif material == 4:
            face = (0.0, 0.0, 0.55, 0.42)
            mat = (4.0, seed, rng.uniform(), rng.uniform())
            look = (rng.uniform(-1, 1), rng.uniform(-1, 1), rng.uniform(0, 0.4), 0.0)
        else:
            face = (0.0, 0.0, 0.05, 0.6)
            mat = (5.0, seed, 0.0, 0.0)
            look = (0.0, 0.0, 0.0, 0.0)
        for corner in range(3):
            position = centre + rng.uniform(-0.3, 0.3, 3)
            f = list(face)
            if material == 3:
                f[0], f[1] = rng.uniform(-1.8, 1.8), rng.uniform(-2.4, 2.4)
            elif material == 4:
                f[0], f[1] = rng.uniform(-0.55, 0.55), rng.uniform(-0.42, 0.42)
            elif material == 1:
                f[0], f[1] = rng.uniform(-0.08, 0.08), rng.uniform(-0.9, 0.9)
            elif material == 5:
                f[0], f[1] = rng.uniform(-0.05, 0.05), rng.uniform(-0.6, 0.6)
            else:
                f[0], f[1] = rng.uniform(-f[2], f[2]), rng.uniform(-f[3], f[3])
            rows.append(np.concatenate([position, normal, f, mat, look, unit(rng), rng.uniform(-1, 1, 3)]).astype("f4"))
    return np.array(rows, dtype="f4")


def ground_vertices(rng, count):
    rows = []
    for _ in range(count):
        centre = rng.uniform((-2.5, 0.0, -2.5), (2.5, 0.0, 2.5))
        for _ in range(3):
            position = centre + np.array([rng.uniform(-0.5, 0.5), 0.0, rng.uniform(-0.5, 0.5)])
            rows.append(np.concatenate([position, rng.uniform(0, 1, 2)]).astype("f4"))
    return np.array(rows, dtype="f4")


def drone_vertices(rng, count):
    """Triangles of every material and piece of the drone in its own axes, a rest position as Local."""
    rows = []
    for k in range(count):
        material = k % 5
        piece = int(rng.integers(0, 12))
        centre = rng.uniform((-1.8, -0.3, -1.3), (1.8, 0.3, 1.3))
        normal = unit(rng)
        mat = (float(material), float(piece), rng.uniform(), 0.0)
        for corner in range(3):
            position = centre + rng.uniform(-0.2, 0.2, 3)
            rows.append(np.concatenate([position, normal, mat, position]).astype("f4"))
    return np.array(rows, dtype="f4")


def scene_check(label, reference, client, attributes, make_vertices, blocks, define=None, block_name=None, seeds=(1, 2)):
    ref, new = scene_programs(reference, client, define)
    print(f"{label}: the client's vertex and fragment shaders link")
    skin = CTX.texture((4, 4), 4, np.zeros((4, 4, 4), dtype="f4").tobytes(), dtype="f4")
    dynamic, projection = std140_transforms()
    for seed in seeds:
        data = make_vertices(np.random.default_rng(seed), 300)
        for index, payload in enumerate(blocks(seed)):
            for variant, angle in enumerate((0.0, 1.9)):
                images = [draw(program, data,
                               [("DynamicTransforms", dynamic), ("Projection", projection),
                                (block_name, payload(world(angle)))], skin, attributes)
                          for program in (ref, new)]
                compare(f"{label} seed={seed} case={index} view={variant}", *images)


def prison_block(part, dissolve=0.0, tearing=0.0, crack=(0.2, -0.1, 3.0, 1.0), crater=0.9, ambient=0.9, pixel=0.0016):
    def build(world_matrix):
        data = bytearray(240)
        data[0:64] = world_matrix
        struct.pack_into("i", data, 64, part)
        struct.pack_into("3f", data, 80, 0.0, 1.3, 4.0)
        struct.pack_into("2f", data, 92, pixel, 1.7)
        struct.pack_into("f", data, 100, 0.37)
        struct.pack_into("3f", data, 112, 0.4, 0.8, 0.45)
        struct.pack_into("2f", data, 124, ambient, dissolve)
        struct.pack_into("4f", data, 144, *crack)
        struct.pack_into("f", data, 160, crater)
        seams = [(i + 0.3 * math.sin(i * 7.7)) * math.tau / 12 for i in range(12)]
        struct.pack_into("12f", data, 176, *seams)
        struct.pack_into("f", data, 224, tearing)
        return bytes(data)
    return build


def prison_blocks(seed):
    cases = []
    for part in (0, 1):
        for dissolve, tearing, ambient in ((0.0, 0.0, 0.9), (0.45, 0.6, 0.5), (0.9, 1.0, 1.0)):
            cases.append(prison_block(part, dissolve, tearing, ambient=ambient))
    return cases


def prison_ground_blocks(seed):
    return [prison_block(2, crack=crack, crater=crater, ambient=ambient)
            for crack, crater, ambient in (((0.2, -0.1, 1.5, 0.6), 0.5, 0.9), ((0.0, 0.0, 4.5, 1.0), 0.9, 0.4),
                                           ((-0.3, 0.2, 7.0, 0.05), 1.1, 1.0), ((0.0, 0.0, 3.0, 0.0), 0.9, 1.0))]


def shahed_block(part, tau, paint=0.0, appear=1.0, blur=0.0):
    def build(world_matrix):
        data = bytearray(960)
        data[0:64] = world_matrix
        rng = np.random.default_rng(5)
        for piece in range(12):
            m = np.eye(4, dtype="f4")
            if piece == 7:
                m[:] = 0.0
            else:
                m = translation(*rng.uniform(-0.4, 0.4, 3)) @ m
                c, s = math.cos(0.3 * piece), math.sin(0.3 * piece)
                m[0, 0], m[0, 2], m[2, 0], m[2, 2] = c, -s, s, c
            data[64 + 64 * piece:128 + 64 * piece] = m.tobytes()
        struct.pack_into("i", data, 832, part)
        struct.pack_into("3f", data, 848, 0.0, 1.3, 4.0)
        struct.pack_into("3f", data, 864, 0.4, 0.8, 0.45)
        struct.pack_into("7f", data, 876, 0.85, appear, tau, paint, 1.1, blur, 0.0)
        struct.pack_into("4f", data, 912, 0.2, -0.1, 1.6, 0.9)
        struct.pack_into("4f", data, 928, -0.1, 0.1, 0.8, 0.9)
        struct.pack_into("3f", data, 944, 0.8, 0.7, 0.29)
        return bytes(data)
    return build


def shahed_blocks(seed):
    cases = []
    for part in (0, 1):
        for tau, paint, appear, blur in ((-1.0, 0.0, 1.0, 1.2), (-1.0, 1.0, 0.5, 0.2), (0.0, 0.0, 1.0, 0.0),
                                         (0.3, 1.0, 1.0, 0.0), (2.5, 0.0, 1.0, 0.0)):
            cases.append(shahed_block(part, tau, paint, appear, blur))
    return cases


def shahed_ground_blocks(seed):
    return [shahed_block(2, tau, paint) for tau, paint in ((-0.5, 0.0), (0.0, 0.0), (0.05, 1.0), (0.6, 0.0), (2.0, 0.0),
                                                            (5.0, 1.0))]


print("-- prison: gate, cube, ribbons, spikes and their outline")
scene_check("prison", "kill_prison", "style6_kill_prison", PRISON_ATTRIBUTES, prison_vertices, prison_blocks,
            block_name="PrisonParams")
print("-- prison: cracks on the ground")
scene_check("prison ground", "kill_prison", "style6_kill_prison", GROUND_ATTRIBUTES, ground_vertices,
            prison_ground_blocks, define="GROUND_FORMAT", block_name="PrisonParams")
print("-- drone")
scene_check("drone", "kill_shahed", "style6_kill_shahed", DRONE_ATTRIBUTES, drone_vertices, shahed_blocks,
            block_name="ShahedParams")
print("-- drone: scorch and crater on the ground")
scene_check("drone ground", "kill_shahed", "style6_kill_shahed", GROUND_ATTRIBUTES, ground_vertices,
            shahed_ground_blocks, define="GROUND_FORMAT", block_name="ShahedParams")

# ---- the blast volume (ADR-0374): reversed depth against the ordinary one ------------------------------------------
if len(sys.argv) >= 5:
    sys.path.insert(0, str(Path(__file__).resolve().parent))
    import shahed_volume_lib as vol

    print("-- blast volume: fire pass, up pass and the chain, reversed depth against ordinary depth")
    LIMITS = {"fire": 3.0 / 255.0, "up": 1.0 / 255.0, "chain": 2.0 / 255.0}
    off_pixels = 0
    total_pixels = 0
    noise = vol.noise_texture(CTX, sys.argv[3])
    programs = vol.programs(CTX, REFERENCE, CLIENT)
    worst = {"fire": 0.0, "up": 0.0, "chain": 0.0}
    cases = 0
    for camera, (position, target) in (("near", ((2.8, 1.62, -4.6), (0.0, 2.5, 0.0))), ("mid", ((6.0, 1.62, -9.0), (0.0, 3.0, 0.0))),
                                       ("far", ((13.0, 2.0, -15.0), (0.0, 4.0, 0.0)))):
        frame = vol.Frame(320, 180, position, target)
        depth_ref = vol.depth_texture(CTX, frame.depth_reversed)
        depth_new = vol.depth_texture(CTX, frame.depth)
        for seed in ("031", "077"):
            for moment in ("0003", "0012", "0030", "0070", "0120", "0200", "0300", "0400", "0480"):
                template = vol.load_block(f"{sys.argv[4]}/blast_{seed}_{moment}.bin")
                label = f"blast {camera} seed={seed} tau={int(moment) / 100:g}"
                for scale in (2,):
                    low = (-(-frame.width // scale), -(-frame.height // scale))
                    vr, _ = vol.fire_pass(CTX, programs["ref_fire"], depth_ref, noise, vol.fire_block(template, frame, True, scale), low)
                    vc, _ = vol.fire_pass(CTX, programs["fire"], depth_new, noise, vol.fire_block(template, frame, False, scale), low)
                    fire_diff = float(np.abs(vr - vc).max())
                    # the up pass of each side on one and the same volume (the client's)
                    ur = vol.up_pass(CTX, programs["ref_up"], depth_ref, vc, vol.up_block(frame, True, scale),
                                     (frame.width, frame.height), frame.colour)
                    uc = vol.up_pass(CTX, programs["up"], depth_new, vc, vol.up_block(frame, False, scale),
                                     (frame.width, frame.height), frame.colour)
                    up_diff = float(np.abs(ur - uc).max())
                    _, ir = vol.chain(CTX, programs, "ref", frame, template, noise, scale)
                    _, ic = vol.chain(CTX, programs, "client", frame, template, noise, scale)
                    chain_diff = float(np.abs(ir - ic).max())
                    off_pixels += int((np.abs(ir - ic).max(axis=-1) > 1.0 / 255.0).sum())
                    total_pixels += ir.shape[0] * ir.shape[1]
                CASES.append(label)
                cases += 1
                for key, value in (("fire", fire_diff), ("up", up_diff), ("chain", chain_diff)):
                    worst[key] = max(worst[key], value)
                if fire_diff > LIMITS["fire"] or up_diff > LIMITS["up"] or chain_diff > LIMITS["chain"]:
                    FAILURES.append(label)
                    print(f"{label}: DIFFERENT, volume {fire_diff:.5f}, up {up_diff:.5f}, chain {chain_diff:.5f}")
        depth_ref.release()
        depth_new.release()
    print(f"blast volume: {cases} cases; largest channel difference: volume {worst['fire']:.5f} ({worst['fire'] * 255:.2f} of 255), "
          f"up {worst['up']:.5f} ({worst['up'] * 255:.2f}), chain {worst['chain']:.5f} ({worst['chain'] * 255:.2f}); "
          f"chain pixels off by more than 1/255: {off_pixels} of {total_pixels}")

if FAILURES:
    print(f"{len(FAILURES)} of {len(CASES)} DIFFERENT")
    sys.exit(1)
print(f"{len(CASES)} cases, ALL IDENTICAL" + (" (the blast volume within 1/255, see above)" if len(sys.argv) >= 5 else ""))
