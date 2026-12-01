#!/usr/bin/env python3
"""Cost and soundness review of the eighth style's shaders (ADR-0216, ADR-0219): the sky's eleven looks,
the hand trail and the hand outline, offscreen on EGL, against the sixth style's sky and outline as the
yardstick already in the game.

For each shader: the time of one 1920 x 1080 frame (the least of several runs; the machine is shared and
renders in software, so only the ratios mean anything), at several camera directions for the sky; whether
any pixel of a 32-bit target is not finite at the edges of its inputs (straight up and down, the smallest and
largest pattern size, the wrapped time); and how the time grows from 1920 x 1080 to 3840 x 2160.

    python3 -I tools/verify/style8_shader_review.py REFERENCE_SHADER_DIR CLIENT_SHADER_DIR [--menu]
"""
import math
import struct
import sys
import time
from pathlib import Path

import moderngl
import numpy as np

CTX = moderngl.create_standalone_context(backend="egl")
VERTEX = """#version 330
out vec2 texCoord;
out vec2 uv;
void main() {
    vec2 corner = vec2((gl_VertexID << 1) & 2, gl_VertexID & 2);
    texCoord = corner;
    uv = corner;
    gl_Position = vec4(corner * 2.0 - 1.0, 0.0, 1.0);
}
"""
W, H = 1920, 1080


def program(source):
    return CTX.program(vertex_shader=VERTEX, fragment_shader=source)


def axes(yaw, pitch):
    yaw, pitch = math.radians(yaw), math.radians(pitch)
    forward = np.array([-math.sin(yaw) * math.cos(pitch), math.sin(pitch), math.cos(yaw) * math.cos(pitch)], np.float32)
    right = np.array([-math.cos(yaw), 0.0, -math.sin(yaw)], np.float32)
    return forward, right, np.cross(right, forward).astype(np.float32)


def vec4(v, w=0.0):
    return [float(v[0]), float(v[1]), float(v[2]), float(w)]


def frame(prog, blocks, w, h, samplers=(), repeats=3, dtype="f1"):
    """Draws one screen triangle; returns (the least time in ms, the pixels read back)."""
    texture = CTX.texture((w, h), 4, dtype=dtype)
    fbo = CTX.framebuffer(color_attachments=[texture])
    fbo.use()
    CTX.viewport = (0, 0, w, h)
    buffers = []
    for binding, (name, data) in enumerate(blocks):
        buffer = CTX.buffer(struct.pack(f"{len(data)}f", *data))
        buffer.bind_to_uniform_block(binding)
        prog[name].binding = binding
        buffers.append(buffer)
    for unit, (name, tex) in enumerate(samplers):
        tex.use(unit)
        prog[name].value = unit
    array = CTX.vertex_array(prog, [])
    array.render(moderngl.TRIANGLES, vertices=3)
    CTX.finish()
    best = 1e9
    for _ in range(repeats):
        start = time.perf_counter()
        array.render(moderngl.TRIANGLES, vertices=3)
        CTX.finish()
        best = min(best, time.perf_counter() - start)
    pixels = np.frombuffer(texture.read(), dtype=np.float32 if dtype == "f4" else np.uint8)
    for buffer in buffers:
        buffer.release()
    fbo.release()
    texture.release()
    return best * 1000.0, pixels


def with_direction(reference_text):
    """The reference's sky with its direction made a value set in main(): what the client's input edit does."""
    text = reference_text.replace("in vec3 vDirection;", "vec3 vDirection;").replace("void main()", "void referenceMain()")
    return text + """
layout(std140) uniform Rig { vec4 Common; vec4 CamForward; vec4 CamRight; vec4 CamUp; };
in vec2 texCoord;
void main() {
    vec2 ndc = texCoord * 2.0 - 1.0;
    vDirection = CamForward.xyz + CamRight.xyz * (ndc.x * Common.y * Common.x) + CamUp.xyz * (ndc.y * Common.x);
    referenceMain();
}
"""


def sky_blocks(look, camera, w, h, tan_half=0.7, t=10.0, stars=0.75, scale=1.0):
    forward, right, up = axes(*camera)
    uniforms = [w, h, t, 0.0, 1.0, stars, float(look), scale, 0.68, 0.78, 1.0, 1.0, 0.79, 0.71, 1.0, 1.0]
    rig = [tan_half, w / h, 0.0, 0.0] + vec4(forward) + vec4(right) + vec4(up)
    return [("Uniforms", uniforms), ("Rig", rig)]


def sky_review(ref_dir, our_dir, table):
    reference = program(with_direction((ref_dir / "shader_sky.fsh").read_text()))
    client = program((our_dir / "style8_sky.fsh").read_text())
    six = program((our_dir / "style6_sky.fsh").read_text())
    cameras = [(0, 0), (0, 25), (0, -15), (0, -40)]
    print("sky, ms for 1920 x 1080: the reference's text / the client's (early return below the horizon)")
    print("pitch   " + "".join(f"{c[1]:>16}" for c in cameras))
    totals = [[0.0, 0.0] for _ in cameras]
    for look in range(11):
        cells = []
        for index, camera in enumerate(cameras):
            blocks = sky_blocks(look, camera, W, H)
            before = min(frame(reference, blocks, W, H, repeats=2)[0] for _ in range(3))
            after = min(frame(client, blocks, W, H, repeats=2)[0] for _ in range(3))
            totals[index][0] += before
            totals[index][1] += after
            cells.append(f"{before:7.0f} /{after:5.0f}")
        print(f"look {look:>2} " + " ".join(cells), flush=True)
    print("sum     " + " ".join(f"{a:7.0f} /{b:5.0f}" for a, b in totals))
    print("the sixth style's sky (the yardstick), modes 0 to 7 at pitch 0, 25, -15, -40, ms:")
    for mode in range(8):
        times = []
        for camera in cameras:
            forward, right, up = axes(*camera)
            data = [10.0, mode, 0.7, W / H] + vec4(forward) + vec4(right) + vec4(up)
            times.append(min(frame(six, [("Sky", data)], W, H, repeats=2)[0] for _ in range(2)))
        print(f"mode {mode}   " + "".join(f"{t:8.0f}" for t in times))

    print("edges of the sky's inputs (32-bit target, every pixel finite?):")
    bad = 0
    for look in range(11):
        for camera in [(0, 89.9), (0, -89.9), (0, 0), (33, 3.1), (200, -3.2)]:
            for t, scale, stars in [(0.0, 0.4, 0.0), (99999.9, 2.5, 1.0), (4000.5, 1.0, 0.75)]:
                _, pixels = frame(client, sky_blocks(look, camera, 640, 360, 1.4, t, stars, scale), 640, 360,
                                  repeats=0, dtype="f4")
                if not np.isfinite(pixels).all():
                    bad += 1
                    print(f"  NOT FINITE: look {look} camera {camera} time {t} scale {scale}")
    print(f"  {11 * 5 * 3} combinations, {bad} with a pixel that is not finite")

    print("growth with the size of the screen (client, looks 1 and 9, pitch 0):")
    for look in (1, 9):
        small = frame(client, sky_blocks(look, (0, 0), W, H), W, H, repeats=2)[0]
        big = frame(client, sky_blocks(look, (0, 0), 3840, 2160), 3840, 2160, repeats=2)[0]
        print(f"  look {look}: {small:.0f} ms at 1920 x 1080, {big:.0f} ms at 3840 x 2160, x{big / small:.2f} for x4 pixels")


def textures(w, h):
    y, x = np.mgrid[0:h, 0:w].astype(np.float32)

    def ellipse(cx, cy, rx, ry):
        return ((x - cx) / rx) ** 2 + ((y - cy) / ry) ** 2 < 1.0

    hand = ellipse(w * 0.72, h * 0.8, w * 0.14, h * 0.26)
    trail = ellipse(w * 0.66, h * 0.7, w * 0.17, h * 0.3)
    buffer = np.zeros((h, w, 4), np.uint8)
    buffer[..., 1] = hand * 255
    buffer[..., 0] = np.maximum(trail * 140, hand * 255)
    buffer[..., 3] = 255
    scene = np.zeros((h, w, 4), np.uint8)
    scene[..., 0] = x * 255 / w
    scene[..., 1] = y * 255 / h
    scene[..., 2] = 90
    scene[..., 3] = 255
    mask = np.zeros((h, w, 4), np.uint8)
    mask[..., 3] = hand * 255

    def make(data):
        tex = CTX.texture((w, h), 4, data.tobytes())
        tex.filter = (moderngl.LINEAR, moderngl.LINEAR)
        tex.repeat_x = tex.repeat_y = False
        return tex

    return make(scene), make(buffer), make(mask), make(np.zeros((h, w, 4), np.uint8))


def hand_review(our_dir):
    outline = program((our_dir / "style8_hand_outline.fsh").read_text())
    trail = program((our_dir / "style8_hand_trail.fsh").read_text())
    six = program((our_dir / "style6_hand_outline.fsh").read_text())
    scene, buffer, mask, empty = textures(W, H)
    print("hand outline, ms for 1920 x 1080 (a hand on the screen / no hand):")
    on = frame(six, [("OutlineParams", [0.7, 0.8, 1.0, 1.0, W, H, 0.0, 0.0])], W, H, [("InSampler", mask)], 2)[0]
    off = frame(six, [("OutlineParams", [0.7, 0.8, 1.0, 1.0, W, H, 0.0, 0.0])], W, H, [("InSampler", empty)], 2)[0]
    print(f"  the sixth style's outline (the yardstick): {on:.0f} / {off:.0f}")
    for look, name in enumerate(("none", "line", "glow", "aura", "energy")):
        strength = 1.2
        data = [W, H, 10.0, float(look), 1.4 + strength * 1.1, strength, 1.2, 10 + strength * 14, 0.68, 0.78, 1, 1,
                0.9, 0.7, 0.5, 1] + [0.0] * 8
        on = frame(outline, [("Uniforms", data)], W, H, [("Sampler0", scene), ("Sampler1", buffer)], 2)[0]
        off = frame(outline, [("Uniforms", data)], W, H, [("Sampler0", scene), ("Sampler1", empty)], 2)[0]
        print(f"  style 8 outline {name}: {on:.0f} / {off:.0f}")
    depth = CTX.texture((W, H), 1, np.full((H, W), 0.5, np.float32).tobytes(), dtype="f4")
    depth.filter = (moderngl.LINEAR, moderngl.LINEAR)
    for name, (decay, spread, rise, wander) in {"soft": (0.93, 2.4, 0, 0), "smoke": (0.975, 3.1, 1.4, 3.2)}.items():
        ms = frame(trail, [("Uniforms", [W, H, decay, spread, rise, wander, 10.0, 0.0])], W, H,
                   [("Sampler0", depth), ("Sampler1", depth), ("Sampler2", buffer)], 2)[0]
        print(f"  style 8 trail {name}: {ms:.0f}")


def menu_review(our_dir):
    menu = program((our_dir / "style8_menu_background.fsh").read_text())
    print("main menu background (ADR-0220), ms for 1920 x 1080 per preset (0 = Cosmos, the default); not finite pixels:")
    for preset in range(15):
        data = [W, H, 0.0, 0.35, 12.0, 1.0, float(preset), 1.0, 0.68, 0.78, 1.0, 0.85]
        ms = min(frame(menu, [("MenuBackgroundData", data)], W, H, repeats=2)[0] for _ in range(2))
        bad = 0
        for opened in (0.0, 0.5, 1.0):
            for t in (0.0, 99999.9):
                small = [640, 360, 0.0, 0.35, t, opened, float(preset), 1.0, 0.68, 0.78, 1.0, 0.85]
                _, pixels = frame(menu, [("MenuBackgroundData", small)], 640, 360, repeats=0, dtype="f4")
                bad += 0 if np.isfinite(pixels).all() else 1
        print(f"  preset {preset:>2}: {ms:6.0f} ms, {bad} of 6 edge cases with a pixel that is not finite")


def main():
    ref_dir, our_dir = Path(sys.argv[1]), Path(sys.argv[2])
    print(CTX.info["GL_RENDERER"])
    if "--menu" in sys.argv:
        menu_review(our_dir)
        return
    sky_review(ref_dir, our_dir, "--table" in sys.argv)
    hand_review(our_dir)


if __name__ == "__main__":
    main()
