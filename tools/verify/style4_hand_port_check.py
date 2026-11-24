#!/usr/bin/env python3
"""Compare style 4 hand effects as RGBA8 on one OpenGL driver.

Requires moderngl and numpy. Pass the style 4 and Kuruma core shader directories.
Only the reference shader files run, against a synthetic scene and depth mask.
"""
import os
import struct
import sys
from pathlib import Path

import moderngl
import numpy as np


REFERENCE_NAMES = ('liquidglass', 'solid', 'glass', 'balatro', 'blend')
SOLID = ((230 / 255, 100 / 255, 80 / 255), (80 / 255, 100 / 255, 230 / 255))
BALATRO = ((0.87, 0.24, 0.19), (0.0, 0.42, 0.87), (0.15, 0.52, 0.33), (0.59, 0.27, 0.0))


def texture(ctx, size, components, data=None, dtype='f1'):
    tex = ctx.texture(size, components, data, dtype=dtype)
    tex.filter = moderngl.LINEAR, moderngl.LINEAR
    tex.repeat_x = tex.repeat_y = False
    return tex


def inputs(ctx, size):
    width, height = size
    y, x = np.mgrid[:height, :width]
    u, v = (x + 0.5) / width, (y + 0.5) / height
    mask = ((u - 0.82) ** 2 + 2.0 * (v - 0.2) ** 2 < 0.019) | ((u < 0.11) & (v < 0.22))
    mask &= ~((u > 0.8) & (u < 0.84) & (v > 0.19) & (v < 0.23))
    depth = np.ones((height, width), dtype='f4')
    depth[mask] = np.where((x[mask] // 31) % 2 == 0, 0.97, 0.9997)
    world = np.stack((x * 255 // width, y * 255 // height, 20 + (x // 5 + y // 9) % 2 * 206,
                      np.full_like(x, 255)), axis=2).astype('u1')
    scene = world.copy()
    scene[mask, :3] = (169, 107, 28)
    return mask, texture(ctx, size, 4, world.tobytes()), texture(ctx, size, 4, scene.tobytes()), \
        texture(ctx, size, 1, depth.tobytes(), dtype='f4')


class Draw:
    def __init__(self, ctx, reference, client):
        self.ctx = ctx
        self.uniform = ctx.buffer(reserve=112)
        self.uniform.bind_to_uniform_block(0)
        self.quad = ctx.buffer(struct.pack('12f', -1, -1, 0, 1, -1, 0, -1, 1, 0, 1, 1, 0))
        self.reference = {}
        for name in REFERENCE_NAMES:
            program = ctx.program(vertex_shader=(reference / f'hand_{name}.vsh').read_text(),
                                  fragment_shader=(reference / f'hand_{name}.fsh').read_text())
            identity = np.eye(4, dtype='f4').tobytes()
            for key in ('ModelViewMat', 'ProjMat'):
                if key in program:
                    program[key].write(identity)
            self.reference[name] = program, ctx.simple_vertex_array(program, self.quad, 'Position')
        self.client = {}
        for name in ('style4', 'style4_blend'):
            program = ctx.program(vertex_shader=(client / 'hand_style4.vsh').read_text(),
                                  fragment_shader=(client / f'hand_{name}.fsh').read_text())
            program['HandEffect'].binding = 0
            self.client[name] = program, ctx.vertex_array(program, [])

    def draw(self, pair, target, samplers, values, background):
        program, vao = pair
        output = self.ctx.framebuffer(color_attachments=[target])
        if background is not None:
            source = self.ctx.framebuffer(color_attachments=[background])
            self.ctx.copy_framebuffer(output, source)
            source.release()
        output.use()
        for key, value in values.items():
            if key in program:
                program[key].value = value
        for unit, (name, tex) in enumerate(samplers):
            if name in program:
                tex.use(unit)
                program[name].value = unit
        vao.render(moderngl.TRIANGLE_STRIP, vertices=4)
        output.release()

    def ref(self, name, out, samplers, values):
        bindings = ((f'Sampler{i}', tex) for i, tex in enumerate(samplers))
        self.draw(self.reference[name], out, bindings, values, None)

    def kuruma(self, out, samplers, mode, values=(), colors=(), time=0.0, base=None, blend=False):
        color_data = tuple(c for rgb in colors for c in (*rgb, 1.0))
        color_data += (0,) * (16 - len(color_data))
        values += (0,) * (8 - len(values))
        self.uniform.write(struct.pack('<27fi', *color_data, *values, *out.size, time, mode))
        keys = ('FirstSampler', 'SecondSampler', 'DepthSampler') if blend else ('SceneSampler', 'DepthSampler')
        self.draw(self.client['style4_blend' if blend else 'style4'], out, zip(keys, samplers), {}, base)


def compare(name, expected, actual, scene, mask):
    width, height = expected.size
    image = lambda tex: np.frombuffer(tex.read(), dtype='u1').reshape(height, width, 4)
    before, ref, client = map(image, (scene, expected, actual))
    if not np.array_equal(before[~mask], client[~mask]):
        raise AssertionError(f'{name}: client changes pixels outside the hand mask')
    delta = np.abs(ref.astype('i2') - client.astype('i2'))
    different = np.any(delta != 0, axis=2)
    print(f'{width}x{height} {name}: {np.count_nonzero(different)}/{height * width} pixels differ; max {delta.max()}')
    return bool(np.any(different))


def verify(ctx, shader, size):
    mask, world, scene, depth = inputs(ctx, size)
    ref, client, fog, solid, ref_fog, ref_solid = [texture(ctx, size, 4) for _ in range(6)]
    count = 0
    for distortion, brightness, blur, rim in ((0.08, 1.1, 70, 4), (0, 0.5, 0, 1), (0.3, 2, 150, 10)):
        liquid_settings = dict(Resolution=size, DistortStrength=distortion, FresnelPower=0.5,
                               GlassBrightness=brightness, BackgroundBlur=blur, EdgeRadius=rim,
                               Quality=3.0, Direction=10.0, EdgeDirections=4.0, FresnelHighlight=0.01)
        shader.ref('liquidglass', ref_fog, (scene, depth, world), liquid_settings)
        shader.kuruma(fog, (world, depth), 0, (distortion, brightness, blur, rim, 0.01, 3, 10, 4), time=0.5, base=scene)
        count += compare('LiquidGlass', ref_fog, fog, scene, mask)

    phase = 1.25
    shader.ref('solid', ref_solid, (scene, depth), dict(Resolution=size, Color1=SOLID[0], Color2=SOLID[1],
                                                        EffectAlpha=1.0, Time=phase))
    shader.kuruma(solid, (depth, depth), 1, colors=SOLID, time=phase, base=scene)
    count += compare('Solid', ref_solid, solid, scene, mask)

    for mode, name in enumerate(('Mix', 'Add', 'Multiply', 'Difference')):
        for amount, fog_strength, solid_strength in ((1.0, 1.0, 1.0), (0.6, 0.75, 0.35)):
            shader.ref('blend', ref, (ref_fog, ref_solid, depth), dict(BlendMode=mode, BlendIntensity=amount,
                       Shader1Strength=fog_strength, Shader2Strength=solid_strength))
            shader.kuruma(client, (fog, solid, depth), mode, (amount, fog_strength, solid_strength),
                         base=scene, blend=True)
            count += compare(f'{name} ({amount:g})', ref, client, scene, mask)

    for hide_hand in (True, False):
        shader.ref('glass', ref, (scene, depth, world), dict(Resolution=size, BlurSize=50.0, Quality=10.0,
                   Direction=10.0, Refraction=1.0, GlassBrightness=1.1, EnableChromatic=1, EnableDistortion=0,
                   HideHand=int(hide_hand), BackgroundBlur=70.0, Time=0.0))
        shader.kuruma(client, (world if hide_hand else scene, depth), 2, (0, 1.1, 70, 0, int(hide_hand), 10, 10), base=scene)
        count += compare(f'Glass (hide hand {hide_hand})', ref, client, scene, mask)

    for phase in (0.0, 5.5):
        colors = {f'BColor{i}': color for i, color in enumerate(BALATRO, 1)}
        shader.ref('balatro', ref, (scene, depth), dict(Resolution=size, Time=phase, **colors))
        shader.kuruma(client, (depth, depth), 3, time=phase, base=scene)
        count += compare(f'Balatro ({phase:g})', ref, client, scene, mask)
    for tex in (world, scene, depth, ref, client, fog, solid, ref_fog, ref_solid):
        tex.release()
    return count


def main(reference, client):
    backend = {'backend': os.environ['KURUMA_GL_BACKEND']} if 'KURUMA_GL_BACKEND' in os.environ else {}
    ctx = moderngl.create_standalone_context(require=330, **backend)
    ctx.disable(moderngl.BLEND | moderngl.DEPTH_TEST)
    print(ctx.info['GL_RENDERER'])
    shader = Draw(ctx, Path(reference), Path(client))
    return int(sum(verify(ctx, shader, size) for size in ((1920, 1080), (407, 239))) != 0)


if __name__ == '__main__':
    sys.exit(main(*sys.argv[1:]))
