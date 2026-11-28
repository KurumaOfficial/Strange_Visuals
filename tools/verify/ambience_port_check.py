#!/usr/bin/env python3
"""Checks the client's style 8 look (ambience_bright, ambience_down, ambience_grade) against the
reference's Ambience shaders (bright_pass, downsample, ambience_composite), output for output.

Both run the whole chain the way their Java drives it - the cut-off pass into a half-size texture,
two four-tap halvings into a quarter and an eighth, then the grade of the scene with the eighth
added - over the same made-up scene: a gradient with fine detail, noise and a few bright spots, at
1280 x 720 and at an odd 853 x 479. Every look of the reference, several settings and no glow (the
cut-off pass then goes straight to the eighth) are tried. Every pixel, every channel, of the final
image is compared; textures are RGBA8, linear and clamped, as in the game.

    python3 -I tools/verify/ambience_port_check.py REFERENCE_SHADER_DIR CLIENT_SHADER_DIR
"""
import struct
import sys
from pathlib import Path

import moderngl
import numpy as np

CTX = moderngl.create_standalone_context(backend="egl")

# One full-screen triangle; the reference reads `uv`, the client (vanilla's screenquad) `texCoord`.
VERTEX = """#version 330
out vec2 uv;
out vec2 texCoord;
void main() {
    vec2 corner = vec2((gl_VertexID << 1) & 2, gl_VertexID & 2);
    uv = corner;
    texCoord = corner;
    gl_Position = vec4(corner * 2.0 - 1.0, 0.0, 1.0);
}
"""

LOOKS = [(1.00, 0xFFFFFF, 0.00, 0.72), (1.12, 0x6E8CFF, 0.30, 0.60), (1.18, 0x3F5BD1, 0.48, 0.52),
         (1.06, 0xFFB25E, 0.34, 0.64), (0.92, 0xC9A8FF, 0.42, 0.38)]


def scene(w, h):
    y, x = np.mgrid[0:h, 0:w]
    rng = np.random.default_rng(11)
    data = np.zeros((h, w, 4), dtype=np.uint8)
    data[..., 0] = (x * 255 // (w - 1)).astype(np.uint8)
    data[..., 1] = (y * 255 // (h - 1)).astype(np.uint8)
    data[..., 2] = ((x // 5 + y // 3) % 2 * 120 + rng.integers(0, 120, size=(h, w))).astype(np.uint8)
    data[..., 3] = 255
    for cx, cy, r in ((w // 5, h // 4, 30), (w // 2, h // 2, 12), (4 * w // 5, h // 3, 50)):
        data[(x - cx) ** 2 + (y - cy) ** 2 < r * r, :3] = 255
    return texture((w, h), data.tobytes())


def texture(size, data=None):
    tex = CTX.texture(size, 4, data)
    tex.filter = (moderngl.LINEAR, moderngl.LINEAR)
    tex.repeat_x = tex.repeat_y = False
    return tex


def program(fragment):
    return CTX.program(vertex_shader=VERTEX, fragment_shader=fragment)


def draw(prog, block, samplers, uniforms, target):
    fbo = CTX.framebuffer(color_attachments=[target])
    fbo.use()
    CTX.viewport = (0, 0, target.width, target.height)
    for unit, (name, tex) in enumerate(samplers):
        tex.use(unit)
        if name in prog:
            prog[name].value = unit
    if block is not None:
        uniforms.bind_to_uniform_block(0)
        prog[block].binding = 0
    CTX.vertex_array(prog, []).render(moderngl.TRIANGLES, vertices=3)
    fbo.release()


def chain(shaders, names, source, w, h, look, exposure, saturation, edge, glow):
    bright, down, grade = shaders
    block, scene_name, glow_name = names
    contrast, tint, tint_strength, cutoff = look
    data = struct.pack("16f", exposure, contrast, saturation, edge,
                       (tint >> 16 & 0xFF) / 255.0, (tint >> 8 & 0xFF) / 255.0, (tint & 0xFF) / 255.0, tint_strength,
                       cutoff, glow, 0.0, 0.0, float(w), float(h), 0.0, 0.0)
    uniforms = CTX.buffer(data)
    half, quarter, eighth = (texture((max(1, w // d), max(1, h // d))) for d in (2, 4, 8))
    if glow > 0.001:
        draw(bright, block, [(scene_name, source)], uniforms, half)
        draw(down, None, [(scene_name, half)], uniforms, quarter)
        draw(down, None, [(scene_name, quarter)], uniforms, eighth)
    else:
        draw(bright, block, [(scene_name, source)], uniforms, eighth)
    out = texture((w, h))
    draw(grade, block, [(scene_name, source), (glow_name, eighth)], uniforms, out)
    return np.frombuffer(out.read(), dtype=np.uint8).reshape(h, w, 4)


def main():
    ref = Path(sys.argv[1])
    ours = Path(sys.argv[2])
    reference = [program((ref / f).read_text()) for f in ("bright_pass.fsh", "downsample.fsh", "ambience_composite.fsh")]
    client = [program((ours / f).read_text()) for f in ("ambience_bright.fsh", "ambience_down.fsh", "ambience_grade.fsh")]
    cases = [(look, 1.0, 1.12, 0.30, 0.55) for look in LOOKS]
    cases += [(LOOKS[1], 0.5, 0.0, 0.0, 2.0), (LOOKS[2], 1.8, 2.0, 1.0, 0.0), (LOOKS[4], 1.37, 0.64, 0.73, 1.21),
              (LOOKS[3], 0.81, 1.5, 0.12, 0.0005)]
    ok = True
    for w, h in ((1280, 720), (853, 479)):
        source = scene(w, h)
        for look, exposure, saturation, edge, glow in cases:
            a = chain(reference, ("Uniforms", "Sampler0", "Sampler1"), source, w, h, look, exposure, saturation, edge, glow)
            b = chain(client, ("AmbienceGrade", "SceneSampler", "GlowSampler"), source, w, h, look, exposure, saturation,
                      edge, glow)
            diff = np.abs(a.astype(int) - b.astype(int))
            exact = np.count_nonzero(diff.max(axis=2) == 0)
            print(f"{w}x{h} look {look} exposure {exposure} colour {saturation} edge {edge} glow {glow}: "
                  f"{exact} of {w * h} pixels identical, largest difference {diff.max()}")
            ok &= diff.max() == 0
    print("ALL IDENTICAL" if ok else "DIFFERENCES FOUND")
    sys.exit(0 if ok else 1)


if __name__ == "__main__":
    main()
