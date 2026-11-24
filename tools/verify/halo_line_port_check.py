#!/usr/bin/env python3
"""Compares the client's world_glow_line shaders with the sixth style's reference glow_line, pixel for pixel.

Both pairs are compiled on one driver (moderngl, EGL) with Minecraft's include files inlined and
drawn with the same line segments: each endpoint twice (gl_VertexID even/odd), two triangles per
segment, as vanilla expands LINES. Uniforms are given as plain uniforms after stripping the blocks.

    python3 tools/verify/halo_line_port_check.py REFERENCE_SHADER_DIR CLIENT_SHADER_DIR INCLUDE_DIR

INCLUDE_DIR holds globals.glsl, dynamictransforms.glsl and projection.glsl from the game's
assets/minecraft/shaders/include.
"""
import re, sys
from pathlib import Path
import moderngl, numpy as np

ctx = moderngl.create_standalone_context(backend="egl")
W, H = 400, 300

def source(path, include_dir):
    text = Path(path).read_text()
    def inc(m):
        body = (Path(include_dir) / (m.group(1).split(':')[1])).read_text()
        return body.replace('#version 330', '')
    text = re.sub(r'#moj_import <([^>]+)>', inc, text)
    # turn uniform blocks into plain uniforms so they can be set directly
    text = re.sub(r'layout\(std140\) uniform \w+ \{([^}]*)\};', lambda m: '\n'.join('uniform ' + l.strip() + ';' for l in m.group(1).split(';') if l.strip()) + '\n', text)
    return text

def program(vsh, fsh, inc):
    return ctx.program(vertex_shader=source(vsh, inc), fragment_shader=source(fsh, inc))

def draw(prog, segments):
    data = []
    for (a, b, color, width) in segments:
        n = np.array(b) - np.array(a)
        n = n / np.linalg.norm(n)
        for p in (a, a, b, b):
            data += list(p) + list(color) + list(n) + [width]
    vbo = ctx.buffer(np.array(data, dtype='f4').tobytes())
    idx = []
    for s in range(len(segments)):
        o = s * 4
        idx += [o, o + 1, o + 2, o + 1, o + 3, o + 2]
    ibo = ctx.buffer(np.array(idx, dtype='i4').tobytes())
    vao = ctx.vertex_array(prog, [(vbo, '3f 4f 3f 1f', 'Position', 'Color', 'Normal', 'LineWidth')], ibo)
    fbo = ctx.simple_framebuffer((W, H), components=4, dtype='f4')
    fbo.use()
    fbo.clear(0, 0, 0, 0)
    for name, value in (('ModelViewMat', np.eye(4, dtype='f4')), ('ColorModulator', (1, 1, 1, 1)), ('ScreenSize', (W, H))):
        if name in prog:
            prog[name].write(np.array(value, dtype='f4').tobytes()) if name != 'ScreenSize' else prog[name].__setattr__('value', value)
    proj = np.array([[1.2, 0, 0, 0], [0, 1.6, 0, 0], [0, 0, -1.002, -1], [0, 0, -0.1, 0]], dtype='f4')
    prog['ProjMat'].write(proj.tobytes())
    vao.render(moderngl.TRIANGLES)
    return np.frombuffer(fbo.read(components=4, dtype='f4'), dtype='f4').reshape(H, W, 4)

reference_dir, client_dir, inc = sys.argv[1:4]
reference = program(f'{reference_dir}/glow_line.vsh', f'{reference_dir}/glow_line.fsh', inc)
client = program(f'{client_dir}/world_glow_line.vsh', f'{client_dir}/world_glow_line.fsh', inc)
segments = [((-0.5, -0.2, -2.0), (0.6, 0.3, -2.5), (0.2, 1.0, 0.5, 0.9), 2.0),
            ((0.0, -0.6, -1.5), (0.1, 0.7, -3.0), (1.0, 0.4, 0.1, 0.6), 3.0),
            ((-0.7, 0.5, -2.2), (-0.2, 0.55, -2.2), (1, 1, 1, 1), 1.0)]
a = draw(reference, segments)
b = draw(client, segments)
diff = np.abs(a - b)
covered = (a[..., 3] > 0).sum()
print('covered pixels', covered, 'max difference', float(diff.max()), 'differing pixels', int((diff > 1e-6).any(axis=2).sum()))
sys.exit(0 if diff.max() <= 1e-6 and covered > 0 else 1)
