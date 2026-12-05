#!/usr/bin/env python3
"""Turns the start-up intro video into what the client plays in place of the game's loading logo.

The game cannot play a video, so the intro is kept as pictures and a sound:

- ``frames/000.png`` ... - every frame, 960 x 540, 8-bit grey (the intro is white on black, so no
  colour is lost), up to the last frame that still changes; the client holds the last one after it;
- ``intro.ogg`` - the sound track, Vorbis;
- ``intro.json`` - frame rate, frame count, frame size and the length of the whole intro in
  milliseconds (the video's), which the client plays to the end.

ffmpeg is taken from PATH, else from the ``imageio_ffmpeg`` package.

Usage: intro_frames.py <video> <output directory>
"""
import json
import shutil
import subprocess
import sys
from pathlib import Path

import numpy as np

WIDTH, HEIGHT = 960, 540
FPS = 50
CHANGE = 12  # a frame "changes" when some pixel moves by more than this (of 255)


def ffmpeg():
    found = shutil.which("ffmpeg")
    if found:
        return found
    import imageio_ffmpeg
    return imageio_ffmpeg.get_ffmpeg_exe()


def length_millis(tool, video):
    probe = subprocess.run([tool, "-hide_banner", "-i", str(video)], capture_output=True, text=True)
    for line in probe.stderr.splitlines():
        line = line.strip()
        if line.startswith("Duration:"):
            h, m, s = line.split(",")[0].split()[1].split(":")
            return round((int(h) * 3600 + int(m) * 60 + float(s)) * 1000)
    raise SystemExit("no duration in " + str(video))


def main():
    if len(sys.argv) != 3:
        raise SystemExit(__doc__)
    video, out = Path(sys.argv[1]), Path(sys.argv[2])
    tool = ffmpeg()
    frames_dir = out / "frames"
    if frames_dir.exists():
        shutil.rmtree(frames_dir)
    frames_dir.mkdir(parents=True)

    raw = subprocess.run([tool, "-v", "error", "-i", str(video), "-vf",
                          f"fps={FPS},scale={WIDTH}:{HEIGHT}:flags=lanczos,format=gray",
                          "-f", "rawvideo", "-"], capture_output=True, check=True).stdout
    size = WIDTH * HEIGHT
    frames = [np.frombuffer(raw, np.uint8, size, i * size).reshape(HEIGHT, WIDTH) for i in range(len(raw) // size)]
    last = 0
    for i in range(1, len(frames)):
        if np.abs(frames[i].astype(np.int16) - frames[i - 1].astype(np.int16)).max() > CHANGE:
            last = i
    kept = frames[:last + 1]

    from PIL import Image
    for i, frame in enumerate(kept):
        Image.fromarray(frame).save(frames_dir / f"{i:03d}.png", optimize=True)

    subprocess.run([tool, "-v", "error", "-y", "-i", str(video), "-vn", "-c:a", "libvorbis", "-q:a", "4",
                    str(out / "intro.ogg")], check=True)
    meta = {"fps": FPS, "frames": len(kept), "width": WIDTH, "height": HEIGHT,
            "length": length_millis(tool, video)}
    (out / "intro.json").write_text(json.dumps(meta, indent=2) + "\n", encoding="utf-8")
    print(f"{len(kept)} of {len(frames)} frames kept, {meta['length']} ms")


if __name__ == "__main__":
    main()
