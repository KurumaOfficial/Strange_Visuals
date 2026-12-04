#!/usr/bin/env python3
"""The client's weather chain at three volume resolutions, on the same driver and world as weather_shader_port_check.py (ADR-0373).

1. Look: scene -> merge -> post is drawn with the volume pass at FULL (Scale 1), HALF (2) and QUARTER (4) for each case; every frame is
   compared with FULL (mean error and 99th percentile in levels of 255, PSNR, share of pixels over 8 levels), and for scale the same
   numbers are given for FULL against FULL one frame later (1/60 s): what the eye already accepts between two neighbouring frames.
2. Cost: the draw work of each pass at the frame size, median of RUNS runs, the context finished after each run, for the reference's
   chain (the reference's own files, volume at half, fog at a quarter) and the client's at FULL, HALF and QUARTER. This machine's
   software renderer is not a graphics card: only the ratios between rows carry over.

    python3 tools/verify/weather_cost_check.py REFERENCE_ASSETS_PULSE_DIR CLIENT_SHADER_DIR [WxH]

Frames are written to KV_DUMP when it is set.
"""
import os
import statistics
import sys
import time

size = sys.argv[3] if len(sys.argv) > 3 else "960x540"
os.environ["KV_SIZE"] = size
sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
import numpy as np  # noqa: E402

import weather_shader_port_check as chk  # noqa: E402

W, H, CTX = chk.W, chk.H, chk.CTX
RUNS = 3
AUTUMN_RUNS = 15
LOOK_CASES = ("rain", "storm", "snow", "blizzard", "night rain")
SCALES = (("FULL", 1), ("HALF", 2), ("QUARTER", 4))


class World:
    def __init__(self):
        view, proj, f, r, u = chk.matrices()
        flip = np.diag([1.0, 1.0, -1.0, 1.0])
        self.vp_std, self.vp_rev = proj @ view, flip @ proj @ view
        self.inv_std, self.inv_rev = np.linalg.inv(self.vp_std), np.linalg.inv(self.vp_rev)
        color, depth, terrain = chk.render_world(view, proj, f, r, u)
        top, flags, known = chk.column_map()
        code = np.where(known, np.clip(np.round((top + 256.0) * 64.0), 1, 65535), 0).astype(np.uint32)
        heights = np.zeros((256, 256, 4), dtype=np.uint8)
        heights[..., 0], heights[..., 1] = code >> 8, code & 255
        heights[..., 2], heights[..., 3] = np.where(known, flags, 0).astype(np.uint8), 255
        ref_heights = np.zeros((256, 256, 2), dtype="<f4")
        ref_heights[..., 0], ref_heights[..., 1] = np.where(known, top, -20000.0), np.where(known, flags, 0.0)
        atlas = chk.noise_atlas()
        tracks, coarse = chk.track_maps()
        self.color = chk.tex(np.concatenate([color, np.ones((H, W, 1), dtype="<f4")], axis=-1), 4)
        self.depth = chk.tex(depth.reshape(H, W, 1), 1)
        self.terrain = chk.tex(terrain.reshape(H, W, 1), 1)
        self.depth_rev = chk.tex((1.0 - depth).reshape(H, W, 1).astype("<f4"), 1)
        self.terrain_rev = chk.tex((1.0 - terrain).reshape(H, W, 1).astype("<f4"), 1)
        self.heights = self.rgba(heights, 256)
        self.ref_heights = chk.tex(ref_heights, 2)
        self.noise = self.rgba(atlas, 528, linear=True)
        self.ref_noise = CTX.texture((528, 528), 2, atlas[..., :2].tobytes(), dtype="f1")
        self.ref_noise.filter = (chk.moderngl.LINEAR, chk.moderngl.LINEAR)
        self.ref_noise.repeat_x = self.ref_noise.repeat_y = False
        self.tracks = self.rgba(np.frombuffer(tracks.tobytes(), dtype=np.uint8).reshape(1024, 1024, 4), 1024)
        self.coarse = self.rgba(np.frombuffer(coarse.tobytes(), dtype=np.uint8).reshape(64, 64, 4), 64)
        self.ref_tracks, self.ref_coarse = chk.tex(tracks.reshape(1024, 1024, 1), 1), chk.tex(coarse.reshape(64, 64, 1), 1)
        self.lightmap = chk.tex(np.tile(np.array([0.9, 0.92, 1.0, 1.0], dtype="<f4"), (16, 16, 1)), 4)
        self.cam_block = [int(np.floor(c)) for c in chk.CAM]
        self.cam_frac = [float(c - np.floor(c)) for c in chk.CAM]
        self.cam_wrap = [float(c % 2048.0) for c in chk.CAM]
        self.client = {n: (chk.CLIENT / n).read_text(encoding="utf-8") for n in
                       ("weather_scene.fsh", "weather_volume.fsh", "weather_merge.fsh", "weather_post.fsh")}
        self.reference = {n: chk.reference_source(n) for n in self.client}

    @staticmethod
    def rgba(data, side, linear=False):
        t = CTX.texture((side, side), 4, np.ascontiguousarray(data).tobytes(), dtype="f1")
        mode = chk.moderngl.LINEAR if linear else chk.moderngl.NEAREST
        t.filter = (mode, mode)
        t.repeat_x = t.repeat_y = False
        return t

    def scene_values(self, name, delta=0.0, surface=1.0, override=None):
        v = chk.base_scene_values()
        v.update(chk.CASES[name])
        v.update(override or {})
        v["Time"] += delta
        v["Surface"] = surface
        return v

    def passes(self, name, scale, fog_down, delta=0.0, surface=1.0, reference=False, override=None, post_extra=None):
        """Returns the list of (label, thunk) of one frame's passes and the thunk of the final composite."""
        v = self.scene_values(name, delta, surface, override)
        src = self.reference if reference else self.client
        vp, inv = (self.vp_rev, self.inv_rev) if reference else (self.vp_std, self.inv_std)
        depth, terrain = (self.depth_rev, self.terrain_rev) if reference else (self.depth, self.terrain)
        heights = self.ref_heights if reference else self.heights
        noise = self.ref_noise if reference else self.noise
        tracks, coarse = (self.ref_tracks, self.ref_coarse) if reference else (self.tracks, self.coarse)
        common = dict(CamBlock=self.cam_block, CamFrac=self.cam_frac, CamWrap=self.cam_wrap, HeightMin=[-100, -100])
        scene_block = chk.pack(src["weather_scene.fsh"], "WeatherScene", dict(v, **common, ViewProj=vp, InvViewProj=inv))
        out = {}
        fog = v["Spooky"] > 0 or v["Blizzard"] > 0 or v["AutumnSky"] > 0

        def keep(key, texture):
            old = out.get(key)
            if old is not None:
                old.release()
            out[key] = texture

        def scene():
            keep("scene", chk.run(src["weather_scene.fsh"], "WeatherScene", scene_block,
                                   dict(SceneColor=self.color, SceneDepth=depth, TerrainDepth=terrain, Heights=heights, Tracks=tracks,
                                        TrackCoarse=coarse, NoiseAtlas=noise), (W, H), as_texture=True))

        def volume(passnumber, down):
            vv = chk.volume_values(v, passnumber, down, inv, self.cam_block, self.cam_frac, self.cam_wrap, [-100, -100])
            vv["PixelAngle"] = 2 * np.arctan(np.tan(np.radians(35)) / (H / 2))
            keep(f"volume{passnumber}", chk.run(src["weather_volume.fsh"], "WeatherVolume",
                                                chk.pack(src["weather_volume.fsh"], "WeatherVolume", vv),
                                                dict(SceneDepth=depth, Heights=heights, Lightmap=self.lightmap, NoiseAtlas=noise),
                                                (max(1, W // down), max(1, H // down)), as_texture=True))

        def merge():
            mv = dict(InvViewProj=inv, Scale=scale, FogDown=fog_down, FogPass=1.0 if fog else 0.0, Rain=v["Rain"])
            vol = out["volume0"]
            fogt = out["volume1"] if fog else vol
            for t in (out["scene"], vol, fogt):
                t.filter = (chk.moderngl.NEAREST, chk.moderngl.NEAREST)
            keep("merge", chk.run(src["weather_merge.fsh"], "WeatherMerge", chk.pack(src["weather_merge.fsh"], "WeatherMerge", mv),
                                  dict(SceneColor=out["scene"], SceneDepth=depth, Volume=vol, Fog=fogt), (W, H), as_texture=True))

        def post():
            pv = dict(Time=v["Time"], Rain=v["Rain"], Storm=v["Storm"], Snow=v["Snow"], Blizzard=v["Blizzard"], Spooky=v["Spooky"],
                      AutumnSky=v["AutumnSky"], AutumnGlow=v["AutumnGlow"], AutumnLite=0.0, AutumnLight=0.0, Flash=v["Flash"],
                      FlashColor=v["FlashColor"], Lens=0.9 if v["Rain"] > 0 else 0.0)
            pv.update(chk.POST_ONLY.get(name, {}) if post_extra is None else post_extra)
            out["merge"].filter = (chk.moderngl.LINEAR, chk.moderngl.LINEAR)
            keep("post", chk.run(src["weather_post.fsh"], "WeatherPost", chk.pack(src["weather_post.fsh"], "WeatherPost", pv),
                                 dict(SceneColor=out["merge"]), (W, H), as_texture=True))

        steps = [("scene", scene), ("volume", lambda: volume(0, scale))]
        if fog:
            steps.append(("fog", lambda: volume(1, fog_down)))
        steps += [("merge", merge), ("post", post)]
        return steps, out


def frame(world, name, scale, delta=0.0):
    steps, out = world.passes(name, scale, 2 * scale if scale > 1 else 2, delta)
    for _, work in steps:
        work()
    image = np.frombuffer(out["post"].read(), dtype="<f4").reshape(H, W, 4)[..., :3].copy()
    for t in out.values():
        t.release()
    return image


def metrics(a, b):
    d = np.abs(a - b) * 255.0
    mse = float(((a - b) ** 2).mean())
    psnr = 99.0 if mse == 0 else 10 * np.log10(1.0 / mse)
    return float(d.mean()), float(np.percentile(d, 99)), psnr, float((d.max(axis=-1) > 8).mean() * 100)


def look(world):
    print(f"LOOK at {W}x{H}: composite of scene, merge and post against FULL (levels of 255)")
    print(f"{'case':12s} {'volume':8s} {'mean':>7s} {'p99':>7s} {'PSNR dB':>8s} {'>8 lv %':>8s}")
    ok = True
    for name in LOOK_CASES:
        full = frame(world, name, 1)
        step = frame(world, name, 1, delta=1.0 / 60.0)
        m = metrics(full, step)
        print(f"{name:12s} {'next fr.':8s} {m[0]:7.3f} {m[1]:7.2f} {m[2]:8.2f} {m[3]:8.3f}   (FULL against FULL one frame later)")
        for label, scale in SCALES[1:]:
            img = frame(world, name, scale)
            m2 = metrics(full, img)
            print(f"{name:12s} {label:8s} {m2[0]:7.3f} {m2[1]:7.2f} {m2[2]:8.2f} {m2[3]:8.3f}")
            if chk.DUMP:
                from PIL import Image
                os.makedirs(chk.DUMP, exist_ok=True)
                safe = name.replace(" ", "_")
                Image.fromarray((np.clip(img, 0, 1) * 255).astype(np.uint8)[::-1]).save(f"{chk.DUMP}/{safe}_{label.lower()}.png")
                if scale == 2:
                    Image.fromarray((np.clip(full, 0, 1) * 255).astype(np.uint8)[::-1]).save(f"{chk.DUMP}/{safe}_full.png")
    return ok


def timed(work):
    work()
    CTX.finish()
    samples = []
    for _ in range(RUNS):
        started = time.perf_counter()
        work()
        CTX.finish()
        samples.append((time.perf_counter() - started) * 1000.0)
    return statistics.median(samples)


def cost(world):
    print(f"COST at {W}x{H}, median of {RUNS} runs, milliseconds on this machine's software renderer")
    rows = []
    for case in ("rain", "blizzard"):
        for label, scale, ref, surface in (("reference (half, own files)", 2, True, 1.0), ("client FULL", 1, False, 1.0),
                                           ("client HALF", 2, False, 1.0), ("client QUARTER", 4, False, 1.0),
                                           ("client HALF, Surface 0", 2, False, 0.0)):
            steps, out = world.passes(case, scale, 2 * scale if scale > 1 else 2, surface=surface, reference=ref)
            for _, work in steps:      # the inputs of every pass
                work()
            times = {pname: timed(work) for pname, work in steps}
            for t in out.values():
                t.release()
            rows.append((case, label, times))
    print(f"{'case':9s} {'chain':30s} " + " ".join(f"{k:>8s}" for k in ("scene", "volume", "fog", "merge", "post")) + f" {'total':>9s}")
    for case, label, times in rows:
        total = sum(times.values())
        print(f"{case:9s} {label:30s} " + " ".join(f"{times.get(k, 0.0):8.1f}" for k in ("scene", "volume", "fog", "merge", "post")) + f" {total:9.1f}")
    for case in ("rain", "blizzard"):
        base = next(t for c, l, t in rows if c == case and l.startswith("reference"))
        for c, l, t in rows:
            if c == case and not l.startswith("reference"):
                print(f"{case}: {l} = {sum(t.values()) / sum(base.values()) * 100:5.1f}% of the reference chain")


AUTUMN_ROWS = (
    # label, case, scene values over the case, Surface, post values
    ("full tone (paint, leaves, faces)", "autumn", {}, 1.0, {}),
    ("light tone (paint, leaves)", "autumn lite", {}, 1.0, None),
    ("light tone, no paint, no leaves", "autumn lite", dict(Foliage=0, Litter=0), 1.0, None),
    ("  same, Surface 0 (ADR-0450)", "autumn lite", dict(Foliage=0, Litter=0), 0.0, None),
    ("full tone, no paint, no leaves", "autumn", dict(Foliage=0, Litter=0), 1.0, {}),
    ("no tone, no paint, no leaves", "autumn", dict(Foliage=0, Litter=0, AutumnGlow=0), 1.0, {}),
    ("  same, Surface 0 (ADR-0450)", "autumn", dict(Foliage=0, Litter=0, AutumnGlow=0), 0.0, {}),
)


def cost_autumn(world):
    """Scene and post only (the other passes do not differ between the rows), rows interleaved, median of AUTUMN_RUNS runs."""
    print(f"AUTUMN COST at {W}x{H}, scene + post, median of {AUTUMN_RUNS} interleaved runs, ms on this machine's software renderer")
    prepared = []
    for label, case, override, surface, post_extra in AUTUMN_ROWS:
        steps, out = world.passes(case, 2, 4, surface=surface, override=override, post_extra=post_extra)
        for _, work in steps:
            work()
        prepared.append((label, dict(steps), out))
    samples = {label: {"scene": [], "post": []} for label, _, _ in prepared}
    for _ in range(AUTUMN_RUNS):
        for label, steps, _ in prepared:
            for key in ("scene", "post"):
                started = time.perf_counter()
                steps[key]()
                CTX.finish()
                samples[label][key].append((time.perf_counter() - started) * 1000.0)
    base = None
    for label, _, out in prepared:
        scene, post = (statistics.median(samples[label][k]) for k in ("scene", "post"))
        base = base or scene + post
        print(f"{label:36s} scene {scene:7.1f}  post {post:6.1f}  total {scene + post:7.1f} = {(scene + post) / base * 100:5.1f}% of the full tone")
        for t in out.values():
            t.release()


def main():
    world = World()
    look(world)
    cost(world)
    cost_autumn(world)


if __name__ == "__main__":
    main()
