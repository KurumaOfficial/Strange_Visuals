"""Shared pieces of the offscreen checks of the drone blast volume (ADR-0374, ADR-0376): a made-up frame (camera, depth
and colour of a ground, a wall and a pillar), the reference's two shaders and the client's two, and the passes that run them.

The reference's depth is reversed (the sky is 0, nearer is bigger) and its inverse matrix is the one of the reversed
projection; the client's is the game's ordinary depth. For the same planes the reversed value is exactly 1 minus the
ordinary one, and the reversed projection is the ordinary one with the sign of z flipped, so the inverse the reference
reads is the ordinary inverse times diag(1, 1, -1, 1) (ADR-0359). Each side is fed the depth image of its own
convention, each rounded to float once from the exact value.

Used by style6_kill_shader_port_check.py (the pairs), style6_shahed_volume_study.py (resolution, steps, 8-bit target) and
frame_cost_bench.py (cost). Needs moderngl with an EGL context and numpy.
"""
import math
import struct
from pathlib import Path

import moderngl
import numpy as np

FIRE_BYTES = 416
UP_BYTES = 80
NEAR = 0.05
FAR = 512.0

SCREENQUAD_REF = """#version 330
#extension GL_ARB_separate_shader_objects : require
layout(location = 0) out vec2 texCoord;
void main() {
    vec2 uv = vec2((gl_VertexID << 1) & 2, gl_VertexID & 2);
    gl_Position = vec4(uv * 2.0 - 1.0, 0.0, 1.0);
    texCoord = uv;
}
"""
SCREENQUAD_CLIENT = """#version 330
out vec2 texCoord;
void main() {
    vec2 uv = vec2((gl_VertexID << 1) & 2, gl_VertexID & 2);
    gl_Position = vec4(uv * 2.0 - 1.0, 0.0, 1.0);
    texCoord = uv;
}
"""


def reference_source(reference_dir, name):
    """The reference's fragment shader with its two includes spelled out (the files are in ../include of the core dir)."""
    include = Path(reference_dir).parent / "include"
    text = (Path(reference_dir) / name).read_text(encoding="utf-8")
    return (text.replace("#include <pulse:depth.glsl>", (include / "depth.glsl").read_text(encoding="utf-8"))
            .replace("#include <pulse:pulse_noise3d.glsl>", (include / "pulse_noise3d.glsl").read_text(encoding="utf-8")))


def programs(ctx, reference_dir, client_dir, fire_edit=None):
    """{'ref_fire','ref_up','fire','up'}; fire_edit(text) may change the client's fire shader (for the step study)."""
    fire_client = (Path(client_dir) / "style6_kill_shahed_fire.fsh").read_text(encoding="utf-8")
    if fire_edit:
        fire_client = fire_edit(fire_client)
    return {
        "ref_fire": ctx.program(vertex_shader=SCREENQUAD_REF, fragment_shader=reference_source(reference_dir, "kill_shahed_fire.fsh")),
        "ref_up": ctx.program(vertex_shader=SCREENQUAD_REF, fragment_shader=reference_source(reference_dir, "kill_shahed_up.fsh")),
        "fire": ctx.program(vertex_shader=SCREENQUAD_CLIENT, fragment_shader=fire_client),
        "up": ctx.program(vertex_shader=SCREENQUAD_CLIENT,
                          fragment_shader=(Path(client_dir) / "style6_kill_shahed_up.fsh").read_text(encoding="utf-8")),
    }


# ---- the made-up frame ----------------------------------------------------------------------------------

def perspective(fov_y, aspect, near, far):
    f = 1.0 / math.tan(fov_y / 2.0)
    m = np.zeros((4, 4))
    m[0, 0] = f / aspect
    m[1, 1] = f
    m[2, 2] = (far + near) / (near - far)
    m[2, 3] = 2.0 * far * near / (near - far)
    m[3, 2] = -1.0
    return m


class Frame:
    """Camera, projection and the depth and colour of a frame: a ground plane, a wall and a pillar, sky elsewhere.

    The scene's origin (the blast) is at (0, 0, 0); the camera stands at `camera` in those axes and looks at
    `target`. Image row 0 is the bottom row (GL's order).
    """

    def __init__(self, width, height, camera=(6.0, 1.62, -9.0), target=(0.0, 3.0, 0.0), fov=70.0, wall=True):
        self.width, self.height = width, height
        self.camera = np.array(camera, dtype=np.float64)
        direction = np.array(target, dtype=np.float64) - self.camera
        self.view = self._view(direction)
        self.proj = perspective(math.radians(fov), width / height, NEAR, FAR)
        self.vp = self.proj @ self.view
        self.inverse = np.linalg.inv(self.vp)
        self.wall = wall
        self._shoot()

    @staticmethod
    def _view(direction):
        f = direction / np.linalg.norm(direction)
        r = np.cross(f, [0.0, 1.0, 0.0])
        r /= np.linalg.norm(r)
        u = np.cross(r, f)
        m = np.eye(4)
        m[0, :3], m[1, :3], m[2, :3] = r, u, -f
        return m

    def _shoot(self):
        w, h = self.width, self.height
        xs = (np.arange(w) + 0.5) / w * 2.0 - 1.0
        ys = (np.arange(h) + 0.5) / h * 2.0 - 1.0
        nx, ny = np.meshgrid(xs, ys)
        far = np.stack([nx, ny, np.ones_like(nx), np.ones_like(nx)], axis=-1) @ self.inverse.T
        far = far[..., :3] / far[..., 3:4]
        d = far / np.linalg.norm(far, axis=-1, keepdims=True)
        o = self.camera
        t = np.full((h, w), np.inf)
        kind = np.zeros((h, w), dtype=np.int32)
        # ground y = 0
        with np.errstate(divide="ignore", invalid="ignore"):
            tg = -o[1] / d[..., 1]
        hit = (tg > 0) & (d[..., 1] < 0)
        t = np.where(hit, tg, t)
        kind = np.where(hit, 1, kind)
        if self.wall:
            # a wall 3 blocks high along x at z = 4 (x from -8 to -1) and a pillar of 1.2 x 1.2 at (3, 3)
            for (lo, hi), tag in (((np.array([-8.0, 0.0, 3.8]), np.array([-1.0, 3.0, 4.2])), 2),
                                  ((np.array([2.4, 0.0, 2.4]), np.array([3.6, 4.5, 3.6])), 3)):
                with np.errstate(divide="ignore", invalid="ignore"):
                    t1 = (lo - o) / d
                    t2 = (hi - o) / d
                tn = np.minimum(t1, t2).max(axis=-1)
                tf = np.maximum(t1, t2).min(axis=-1)
                hit = (tn <= tf) & (tf > 0) & (tn > 0) & (tn < t)
                t = np.where(hit, tn, t)
                kind = np.where(hit, tag, kind)
        self.t = t
        self.kind = kind
        point = o + d * np.where(np.isfinite(t), t, 0.0)[..., None]
        clip = np.concatenate([point, np.ones((h, w, 1))], axis=-1) @ self.vp.T
        depth = np.where(np.isfinite(t), (clip[..., 2] / clip[..., 3]) * 0.5 + 0.5, 1.0)
        self.depth64 = np.clip(depth, 0.0, 1.0)
        self.depth = self.depth64.astype("f4")
        self.depth_reversed = (1.0 - self.depth64).astype("f4")
        # colour: ground tan with a checker, wall grey-blue, pillar brick, sky gradient
        px = point[..., 0] + 0.5 * point[..., 2]
        pz = point[..., 2]
        check = ((np.floor(px) + np.floor(pz)) % 2) * 0.06
        colour = np.zeros((h, w, 3))
        sky = np.stack([0.45 + 0.2 * (ys[:, None] * np.ones((1, w))), 0.6 + 0.15 * (ys[:, None] * np.ones((1, w))),
                        0.9 + 0 * ys[:, None] * np.ones((1, w))], axis=-1)
        colour = np.where((kind == 0)[..., None], sky, colour)
        colour = np.where((kind == 1)[..., None], np.stack([0.50 + check, 0.45 + check, 0.34 + check], axis=-1), colour)
        colour = np.where((kind == 2)[..., None], np.array([0.42, 0.45, 0.5]), colour)
        colour = np.where((kind == 3)[..., None], np.array([0.55, 0.28, 0.22]), colour)
        self.colour = np.clip(colour, 0, 1).astype("f4")

    def inverse_for(self, reversed_depth):
        """The matrix the shader unprojects with, as column-major float32 bytes."""
        m = self.inverse @ np.diag([1.0, 1.0, -1.0, 1.0]) if reversed_depth else self.inverse
        return m.T.astype("f4").tobytes()

    def camera_local(self):
        return self.camera.astype("f4")


def load_block(path):
    data = bytearray(Path(path).read_bytes())
    assert len(data) == FIRE_BYTES, len(data)
    return data


def fire_block(template, frame, reversed_depth, scale):
    """The ShahedFire block bytes for this frame: the matrix, camera and scale are the frame's, the rest the scenario's."""
    data = bytearray(template)
    data[0:64] = frame.inverse_for(reversed_depth)
    data[64:76] = frame.camera_local().tobytes()
    struct.pack_into("<f", data, 76, float(scale))
    return bytes(data)


def up_block(frame, reversed_depth, scale):
    return frame.inverse_for(reversed_depth) + struct.pack("<4f", float(scale), 0, 0, 0)


# ---- the passes -----------------------------------------------------------------------------------------

def depth_texture(ctx, image):
    h, w = image.shape
    tex = ctx.depth_texture((w, h), image.astype("f4").tobytes())
    tex.filter = (moderngl.NEAREST, moderngl.NEAREST)
    tex.repeat_x = tex.repeat_y = False
    tex.compare_func = ""
    return tex


def noise_texture(ctx, atlas_path):
    raw = np.frombuffer(Path(atlas_path).read_bytes(), dtype=np.uint8)
    size = int(math.sqrt(raw.size // 4))
    tex = ctx.texture((size, size), 4, raw.tobytes(), dtype="f1")
    tex.filter = (moderngl.LINEAR, moderngl.LINEAR)
    tex.repeat_x = tex.repeat_y = False
    return tex


def fire_pass(ctx, program, depth_tex, noise_tex, block, low_size, dtype="f4", scissor=None):
    """Runs a fire shader into a (low_w, low_h) RGBA target cleared to 0; returns the image (rows from the bottom)."""
    lw, lh = low_size
    target = ctx.texture((lw, lh), 4, dtype=dtype)
    fbo = ctx.framebuffer(color_attachments=[target])
    fbo.use()
    fbo.clear(0.0, 0.0, 0.0, 0.0)
    ctx.disable(moderngl.BLEND)
    ctx.disable(moderngl.DEPTH_TEST)
    if scissor:
        fbo.scissor = scissor
    buffer = ctx.buffer(block)
    program["ShahedFire"].binding = 0
    buffer.bind_to_uniform_block(0)
    program["SceneDepth"].value = 0
    program["NoiseAtlas"].value = 1
    depth_tex.use(0)
    noise_tex.use(1)
    vao = ctx.vertex_array(program, [])
    vao.render(moderngl.TRIANGLES, vertices=3)
    vao.release()
    fbo.scissor = None
    result = np.frombuffer(fbo.read(components=4, dtype="f4" if dtype == "f4" else "f1"), dtype="f4" if dtype == "f4" else np.uint8)
    result = result.reshape(lh, lw, 4).copy()
    buffer.release()
    fbo.release()
    target.release()
    return result, None


def up_pass(ctx, program, depth_tex, volume_image, block, size, background, dtype="f4", scissor=None):
    """Blends the volume (an image from fire_pass, premultiplied) over `background` (h, w, 3 floats) at full size."""
    w, h = size
    lh, lw = volume_image.shape[:2]
    vol = ctx.texture((lw, lh), 4, volume_image.astype("f4").tobytes(), dtype="f4")
    vol.filter = (moderngl.NEAREST, moderngl.NEAREST)
    vol.repeat_x = vol.repeat_y = False
    base = np.concatenate([background, np.ones((h, w, 1), dtype="f4")], axis=-1).astype("f4")
    target = ctx.texture((w, h), 4, base.tobytes(), dtype="f4")
    fbo = ctx.framebuffer(color_attachments=[target])
    fbo.use()
    ctx.disable(moderngl.DEPTH_TEST)
    ctx.enable(moderngl.BLEND)
    ctx.blend_func = moderngl.ONE, moderngl.ONE_MINUS_SRC_ALPHA
    if scissor:
        fbo.scissor = scissor
    buffer = ctx.buffer(block)
    program["ShahedUp"].binding = 0
    buffer.bind_to_uniform_block(0)
    program["Volume"].value = 0
    program["SceneDepth"].value = 1
    vol.use(0)
    depth_tex.use(1)
    vao = ctx.vertex_array(program, [])
    vao.render(moderngl.TRIANGLES, vertices=3)
    vao.release()
    ctx.disable(moderngl.BLEND)
    fbo.scissor = None
    result = np.frombuffer(fbo.read(components=4, dtype="f4"), dtype="f4").reshape(h, w, 4)[..., :3].copy()
    buffer.release()
    fbo.release()
    vol.release()
    target.release()
    return result


def chain(ctx, progs, which, frame, template, noise_tex, scale, quantise=None, depth_tex=None):
    """Fire then up for 'ref' or 'client' on a frame; returns (volume image, composited float image)."""
    reference = which == "ref"
    depth_image = frame.depth_reversed if reference else frame.depth
    own = depth_tex is None
    if own:
        depth_tex = depth_texture(ctx, depth_image)
    lw, lh = -(-frame.width // scale), -(-frame.height // scale)
    volume, _ = fire_pass(ctx, progs["ref_fire" if reference else "fire"], depth_tex, noise_tex,
                          fire_block(template, frame, reference, scale), (lw, lh))
    if quantise:
        volume = quantise(volume)
    out = up_pass(ctx, progs["ref_up" if reference else "up"], depth_tex, volume, up_block(frame, reference, scale),
                  (frame.width, frame.height), frame.colour)
    if own:
        depth_tex.release()
    return volume, out


def to_bytes(image):
    return np.clip(np.rint(image * 255.0), 0, 255).astype(np.uint8)


def screen_rect(frame, block, scale, margin=6):
    """The pixel rectangle (x0, y0, x1, y1) the blast's bounds can cover, as the client computes it (ShahedVolume.screenRect):
    the screen box of the bounding sphere's cube and of the wave's cylinder box, plus a margin; None when off screen."""
    f = struct.unpack_from("<104f", block, 0)
    bound = f[32:36]
    surge = f[36:40]
    crater_y = f[41]
    boxes = [((bound[0] - bound[3], bound[1] - bound[3], bound[2] - bound[3]),
              (bound[0] + bound[3], bound[1] + bound[3], bound[2] + bound[3]))]
    if f[62] > 0.0:
        boxes.append(((surge[0] - surge[2], crater_y - 0.1, surge[1] - surge[2]),
                      (surge[0] + surge[2], crater_y + surge[3], surge[1] + surge[2])))
    lo_x = lo_y = 1e9
    hi_x = hi_y = -1e9
    seen = False
    for low, high in boxes:
        corners = np.array([[(high if i & 1 else low)[0], (high if i & 2 else low)[1], (high if i & 4 else low)[2], 1.0]
                            for i in range(8)]) - np.array([*frame.camera, 0.0])
        clip = corners @ frame.vp.T
        w = clip[:, 3]
        code = np.zeros(8, dtype=np.int32)
        code |= (clip[:, 0] < -w) * 1 | (clip[:, 0] > w) * 2 | (clip[:, 1] < -w) * 4 | (clip[:, 1] > w) * 8 | (clip[:, 2] < -w) * 16 | (clip[:, 2] > w) * 32
        if np.bitwise_and.reduce(code) != 0:
            continue
        seen = True
        if (w <= 1e-4).any():
            lo_x = lo_y = -1.0
            hi_x = hi_y = 1.0
        else:
            lo_x, hi_x = min(lo_x, max(-1, (clip[:, 0] / w).min())), max(hi_x, min(1, (clip[:, 0] / w).max()))
            lo_y, hi_y = min(lo_y, max(-1, (clip[:, 1] / w).min())), max(hi_y, min(1, (clip[:, 1] / w).max()))
    if not seen:
        return None
    W, H = frame.width, frame.height
    x0 = max(0, int(math.floor((lo_x * 0.5 + 0.5) * W)) - margin)
    y0 = max(0, int(math.floor((lo_y * 0.5 + 0.5) * H)) - margin)
    x1 = min(W, int(math.ceil((hi_x * 0.5 + 0.5) * W)) + margin)
    y1 = min(H, int(math.ceil((hi_y * 0.5 + 0.5) * H)) + margin)
    return (x0, y0, x1, y1) if x1 > x0 and y1 > y0 else None
