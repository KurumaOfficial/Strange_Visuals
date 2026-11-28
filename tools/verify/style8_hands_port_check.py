#!/usr/bin/env python3
"""Checks the client's style 8 hand trail and outline (style8_hand_trail.fsh, style8_hand_outline.fsh)
against the reference's (hand_trail.fsh, hand_outline.fsh), pixel for pixel (ADR-0218).

The client's two fragment shaders are the reference's, byte for byte (taken as they are by the owner's
decision, ADR-0216); this script first checks that. The client's own vertex shader (style8_screen.vsh) draws
the full-screen triangle they read their position from; the reference draws its screen the same way. The
frames below then make sure the client's passes, driven the way its Java drives them, give the reference's
pixels.

Both run the whole chain the way their Java drives it, over several frames: the trail pass reads the
depth the world had before the hand and the depth after it (a hand moving over a changing world,
the sky at the far plane) and last frame's trail buffer, an 8-bit target, linear and clamped; then
the outline pass reads the scene with the hand drawn and the trail buffer. Every outline look and
every trail (none, soft, long, smoke), several strengths and colours, at 320 x 180 and at an odd
301 x 173. The trail buffer after every frame and the final image are compared, every pixel and
channel, as bytes of an 8-bit target; the final image also as the raw bits of a 32-bit float target.
The depth textures are 32-bit float, linear and clamped, as in the game.

    python3 -I tools/verify/style8_hands_port_check.py REFERENCE_SHADER_DIR CLIENT_SHADER_DIR
"""
import struct
import sys
from pathlib import Path

import moderngl
import numpy as np

CTX = moderngl.create_standalone_context(backend="egl")

# The reference's own screen triangle (menu_background.vsh's corners, uv = 0 to 1 over the screen);
# the client's is style8_screen.vsh, read from its directory in main().
VERTEX = """#version 330
out vec2 uv;
void main() {
    vec2 corner = vec2((gl_VertexID << 1) & 2, gl_VertexID & 2);
    uv = corner;
    gl_Position = vec4(corner * 2.0 - 1.0, 0.0, 1.0);
}
"""

TRAILS = {"none": (0.0, 2.4, 0.0, 0.0), "soft": (0.93, 2.4, 0.0, 0.0), "long": (0.966, 2.4, 0.0, 0.0),
          "smoke": (0.975, 3.1, 1.4, 3.2)}
TINTS = [0xAFC6FF, 0xFF5030, 0x20E090]


def program(path, vertex=VERTEX):
    return CTX.program(vertex_shader=vertex, fragment_shader=path.read_text())


def texture(size, components, dtype, data=None, linear=True):
    tex = CTX.texture(size, components, data, dtype=dtype)
    tex.filter = (moderngl.LINEAR, moderngl.LINEAR) if linear else (moderngl.NEAREST, moderngl.NEAREST)
    tex.repeat_x = tex.repeat_y = False
    return tex


def draw(prog, block, uniforms, samplers, target):
    fbo = CTX.framebuffer(color_attachments=[target])
    fbo.use()
    CTX.viewport = (0, 0, target.width, target.height)
    for unit, (name, tex) in enumerate(samplers):
        tex.use(unit)
        prog[name].value = unit
    buffer = CTX.buffer(struct.pack(f"{len(uniforms)}f", *uniforms))
    buffer.bind_to_uniform_block(0)
    prog[block].binding = 0
    CTX.vertex_array(prog, []).render(moderngl.TRIANGLES, vertices=3)
    buffer.release()
    fbo.release()


def rgb(value):
    return [(value >> 16 & 0xFF) / 255.0, (value >> 8 & 0xFF) / 255.0, (value & 0xFF) / 255.0, 1.0]


def shift_hue(value, degrees):
    r, g, b = (value >> 16 & 0xFF) / 255.0, (value >> 8 & 0xFF) / 255.0, (value & 0xFF) / 255.0
    top, bottom = max(r, g, b), min(r, g, b)
    spread = top - bottom
    hue = 0.0
    if spread > 0.00001:
        hue = ((g - b) / spread if top == r else (b - r) / spread + 2.0 if top == g else (r - g) / spread + 4.0) / 6.0
    hue = (hue + degrees / 360.0) % 1.0
    sector = hue * 6.0
    whole = int(sector)
    f = sector - whole
    v, s = top, 0.0 if top <= 0 else spread / top
    p, q, t = v * (1 - s), v * (1 - s * f), v * (1 - s * (1 - f))
    r, g, b = [(v, t, p), (q, v, p), (p, v, t), (p, q, v), (t, p, v), (v, p, q)][whole % 6]
    return round(r * 255) << 16 | round(g * 255) << 8 | round(b * 255)


def frames(w, h, count):
    y, x = np.mgrid[0:h, 0:w].astype(np.float32)
    rng = np.random.default_rng(5)
    world = np.minimum(1.0, 0.25 + 0.75 * (x / w) * (0.6 + 0.4 * rng.random((h, w)))).astype(np.float32)
    world[: h // 5] = 1.0
    for frame in range(count):
        cx, cy = w * (0.3 + 0.08 * frame), h * (0.75 - 0.05 * frame)
        inside = ((x - cx) / (w * 0.14)) ** 2 + ((y - cy) / (h * 0.3)) ** 2 < 1.0
        hand = np.where(inside, np.float32(0.05 + 0.1 * rng.random()), np.float32(1.0)).astype(np.float32)
        yield world, hand


def scene(w, h, frame):
    y, x = np.mgrid[0:h, 0:w]
    data = np.zeros((h, w, 4), dtype=np.uint8)
    data[..., 0] = (x * 255 // (w - 1)).astype(np.uint8)
    data[..., 1] = (y * 255 // (h - 1)).astype(np.uint8)
    data[..., 2] = ((x // 4 + y // 3 + frame) % 2 * 140 + 60).astype(np.uint8)
    data[..., 3] = 255
    return data


def run(shaders, names, w, h, look, trail, strength, trail_strength, tint):
    trail_prog, outline_prog = shaders
    (t_block, t_samplers), (o_block, o_samplers) = names
    decay, spread, rise, wander = TRAILS[trail]
    back = texture((w, h), 4, "f1", bytes(w * h * 4))
    front = texture((w, h), 4, "f1", bytes(w * h * 4))
    results = []
    for frame, (world, hand) in enumerate(frames(w, h, 5)):
        world_tex = texture((w, h), 1, "f4", np.ascontiguousarray(world[::-1]).tobytes())
        hand_tex = texture((w, h), 1, "f4", np.ascontiguousarray(hand[::-1]).tobytes())
        clock = 0.0173 * (frame + 1) * 7.0
        draw(trail_prog, t_block, [w, h, decay, spread, rise, wander, clock, 0.0],
             [(t_samplers[0], world_tex), (t_samplers[1], hand_tex), (t_samplers[2], back)], front)
        trail_bytes = np.frombuffer(front.read(), dtype=np.uint8).copy()
        scene_tex = texture((w, h), 4, "f1", scene(w, h, frame).tobytes())
        outline_uniforms = [w, h, clock, float(look), 1.4 + strength * 1.1, strength, trail_strength,
                            10.0 + strength * 14.0, *rgb(tint), *rgb(shift_hue(tint, 30.0))]
        # The reference's last two blocks (a hand picked in its editor) are zero: not used.
        outline_uniforms += [0.0] * 8
        finals = []
        for dtype in ("f1", "f4"):
            out = texture((w, h), 4, dtype)
            draw(outline_prog, o_block, outline_uniforms, [(o_samplers[0], scene_tex), (o_samplers[1], front)], out)
            finals.append(np.frombuffer(out.read(), dtype=np.uint8 if dtype == "f1" else np.uint32).copy())
            out.release()
        results.append((trail_bytes, finals[0], finals[1]))
        for t in (world_tex, hand_tex, scene_tex):
            t.release()
        back, front = front, back
    return results


def main():
    ref = Path(sys.argv[1])
    ours = Path(sys.argv[2])
    reference = ([program(ref / "hand_trail.fsh"), program(ref / "hand_outline.fsh")],
                 (("Uniforms", ("Sampler0", "Sampler1", "Sampler2")), ("Uniforms", ("Sampler0", "Sampler1"))))
    for name, client_name in (("hand_trail.fsh", "style8_hand_trail.fsh"), ("hand_outline.fsh", "style8_hand_outline.fsh")):
        if (ref / name).read_bytes() != (ours / client_name).read_bytes():
            print(f"{client_name} is not the reference's {name} byte for byte")
            sys.exit(1)
    print("both fragment shaders are the reference's, byte for byte")
    vertex = (ours / "style8_screen.vsh").read_text()
    client = ([program(ours / "style8_hand_trail.fsh", vertex), program(ours / "style8_hand_outline.fsh", vertex)],
              (("Uniforms", ("Sampler0", "Sampler1", "Sampler2")), ("Uniforms", ("Sampler0", "Sampler1"))))
    ok = True
    cases = 0
    for w, h in ((320, 180), (301, 173)):
        for look in range(5):
            for index, trail in enumerate(TRAILS):
                for strength, trail_strength, tint in ((1.2, 1.2, TINTS[0]), (0.2, 3.0, TINTS[1]), (2.5, 0.2, TINTS[2])):
                    a = run(reference[0], reference[1], w, h, look, trail, strength, trail_strength, tint)
                    b = run(client[0], client[1], w, h, look, trail, strength, trail_strength, tint)
                    same = all(np.array_equal(x[i], y[i]) for x, y in zip(a, b) for i in range(3))
                    largest = max(int(np.abs(x[i].astype(np.int64) - y[i].astype(np.int64)).max())
                                  for x, y in zip(a, b) for i in range(2))
                    print(f"{w}x{h} look {look} trail {trail} strength {strength} trail strength {trail_strength}: "
                          f"{'identical' if same else 'DIFFERENT, largest byte difference ' + str(largest)}")
                    ok &= same
                    cases += 1
    print(f"{cases} cases:", "ALL IDENTICAL" if ok else "DIFFERENCES FOUND")
    sys.exit(0 if ok else 1)


if __name__ == "__main__":
    main()
