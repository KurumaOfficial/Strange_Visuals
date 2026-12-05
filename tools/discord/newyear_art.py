"""Turns the owner's New Year video into the animated picture of the Discord status (ADR-0477).

    python tools/discord/newyear_art.py <video> <out folder>

Writes:
  newyear.webp  - animated WebP, the picture the status links to (Discord shows linked GIF and WebP animated,
                  pictures uploaded to the application's page only as still images);
  newyear.gif   - the same as GIF, a spare in case the WebP is ever refused;
  newyear.png   - one still frame, 1024x1024, to upload to the application's page under the key "newyear"
                  (the status falls back to it when the link cannot be used).

ffmpeg comes from PATH or from the imageio_ffmpeg package.
"""
import os
import shutil
import subprocess
import sys

SIZE = 320
FPS = 30
# The GIF is only a spare: smaller and slower, so it stays a few megabytes.
GIF_SIZE = 240
GIF_FPS = 20


def ffmpeg():
    found = shutil.which("ffmpeg")
    if found:
        return found
    import imageio_ffmpeg
    return imageio_ffmpeg.get_ffmpeg_exe()


def run(*args):
    subprocess.run([ffmpeg(), "-hide_banner", "-loglevel", "error", "-y", *args], check=True)


def main():
    if len(sys.argv) != 3:
        sys.exit(__doc__)
    video, out = sys.argv[1], sys.argv[2]
    os.makedirs(out, exist_ok=True)
    scale = f"fps={FPS},scale={SIZE}:{SIZE}:flags=lanczos"
    run("-i", video, "-vf", scale, "-c:v", "libwebp_anim", "-lossless", "0", "-q:v", "80",
        "-compression_level", "6", "-loop", "0", "-an", os.path.join(out, "newyear.webp"))
    spare = f"fps={GIF_FPS},scale={GIF_SIZE}:{GIF_SIZE}:flags=lanczos"
    run("-i", video, "-vf", f"{spare},split[a][b];[a]palettegen=max_colors=96:stats_mode=full[p];"
        "[b][p]paletteuse=dither=bayer:bayer_scale=4", "-loop", "0", os.path.join(out, "newyear.gif"))
    run("-i", video, "-vf", "select=eq(n\\,0),scale=1024:1024:flags=lanczos", "-frames:v", "1",
        os.path.join(out, "newyear.png"))
    for name in ("newyear.webp", "newyear.gif", "newyear.png"):
        print(name, os.path.getsize(os.path.join(out, name)), "bytes")


if __name__ == "__main__":
    main()
