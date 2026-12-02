#!/usr/bin/env python3
"""The one place that says how the client's weather shaders differ from the reference's (ADR-0369).

The reference's five weather shaders (Pulse 2.0 for Minecraft 26.3, assets/pulse/shaders/core/weather_*) are taken as
they are, by the owner's decision of 2026-11-28. Only what the two games' formats force differs, and every such
edit is listed here with the number of places it must apply to; a count that is off stops the script, so a
reference that changes cannot be taken silently.

    python3 tools/verify/weather_shader_port.py REFERENCE_SHADER_DIR CLIENT_SHADER_DIR           # check the files
    python3 tools/verify/weather_shader_port.py REFERENCE_SHADER_DIR CLIENT_SHADER_DIR --write   # (re)make the files

The edits (adapt() below):
  1. `#extension` line and `layout(location = N)` on stage inputs and outputs: dropped (this game's shaders are 330 core).
  2. `#include <pulse:depth.glsl>`: this game's depth is the usual one (sky 1.0, nearer is smaller) where the
     reference's is reversed (sky 0.0). The far depth is 1.0 and the sky tests and the nearer-than tests turn round
     (ADR-0359 gives the rule; for the same planes a reversed value is exactly 1 minus the usual one).
  3. `#include <pulse:pulse_noise3d.glsl>`: the include file's text, as is (the atlas is the client's NoiseAtlas).
  4. The height map (`Heights`) is RGBA8 here, not a two-channel float: two bytes of height, one of flags (heightCell).
  5. The snow track maps are RGBA8 holding a float's four bytes (trackFloat).
  6. Identifiers that carry a mod's name are renamed whole-word (RENAMES): PULSE_DEPTH_FAR -> DEPTH_FAR, pulse_depth_to_ndc ->
     depth_to_ndc, the uniform members Rain -> Downpour and RainLight -> DownpourLight, rainShafts -> downpourShafts, rain ->
     downpour; the include names in comments lose their `pulse:` prefix. The formulas do not change.
"""
import re
import sys
from pathlib import Path

DEPTH_BLOCK = """// Kuruma: the game's depth is the usual one (sky 1.0, nearer is smaller), the reference's is reversed (ADR-0369).
const float PULSE_DEPTH_FAR = 1.0;

float pulse_depth_to_ndc(float deviceDepth) {
    return deviceDepth * 2.0 - 1.0;
}
"""

HEIGHT_CELL = """
// Kuruma: the column map is RGBA8: R and G are the height as 16 bits, (y + 256) * 64, 0 for a column not known, B the flags.
vec2 heightCell(ivec2 at) {
    vec4 t = texelFetch(Heights, at, 0);
    float code = floor(t.r * 255.0 + 0.5) * 256.0 + floor(t.g * 255.0 + 0.5);
    return code < 0.5 ? vec2(UNKNOWN, 0.0) : vec2(code / 64.0 - 256.0, floor(t.b * 255.0 + 0.5));
}
"""

TRACK_FLOAT = """
// Kuruma: the track maps are RGBA8 holding the four bytes of a float, least significant first.
float trackFloat(vec4 t) {
    uvec4 b = uvec4(t * 255.0 + 0.5);
    return uintBitsToFloat(b.r | (b.g << 8) | (b.b << 16) | (b.a << 24));
}
"""

# name -> list of (old, new, count)
SHARED_HEADER = [
    ("#extension GL_ARB_separate_shader_objects : require\n", "", 1),
    ("layout(location = 0) in vec2 texCoord;", "in vec2 texCoord;", 1),
    ("layout(location = 0) out vec4 fragColor;", "out vec4 fragColor;", 1),
]

EDITS = {
    "weather_scene.fsh": SHARED_HEADER + [
        ("#include <pulse:depth.glsl>", "@DEPTH", 1),
        ("#include <pulse:pulse_noise3d.glsl>", "@NOISE", 1),
        ("const float UNKNOWN = -20000.0;\n", "const float UNKNOWN = -20000.0;\n@HEIGHT", 1),
        ("texelFetch(Heights, col & (HEIGHT_SIZE - 1), 0)", "heightCell(col & (HEIGHT_SIZE - 1))", 1),
        ("const vec3 SNOW_ALBEDO = vec3(0.8, 0.83, 0.88);\n", "const vec3 SNOW_ALBEDO = vec3(0.8, 0.83, 0.88);\n@TRACKS", 1),
        ("texelFetch(TrackCoarse, b & (TRACK_BLOCKS - 1), 0).r > TrackClock",
         "trackFloat(texelFetch(TrackCoarse, b & (TRACK_BLOCKS - 1), 0)) > TrackClock", 1),
        ("float v = texelFetch(Tracks, w & (TRACK_SIZE - 1), 0).r;",
         "float v = trackFloat(texelFetch(Tracks, w & (TRACK_SIZE - 1), 0));", 1),
        ("if (sd > 0.0) {   // 26.3: не небо (reversed-Z: небо — 0.0)", "if (sd < 1.0) {   // не небо (небо — 1.0)", 1),
        ("if (md > 0.0 && mc.w > viewW(mn, md)) hi = mid; else lo = mid;",
         "if (md < 1.0 && mc.w > viewW(mn, md)) hi = mid; else lo = mid;", 1),
        ("if (depth <= 0.0) {\n        color = skyColor(dir, scene);", "if (depth >= 1.0) {\n        color = skyColor(dir, scene);", 1),
        ("Overlaid = Masked > 0.5 && depth > texelFetch(TerrainDepth, px, 0).r + 1.0e-6;",
         "Overlaid = Masked > 0.5 && depth < texelFetch(TerrainDepth, px, 0).r - 1.0e-6;", 1),
        ("// 26.3: reversed-Z — ближе значит больше", "// ближе — меньше", 1),
    ],
    "weather_volume.fsh": SHARED_HEADER + [
        ("#include <pulse:depth.glsl>", "@DEPTH", 1),
        ("#include <pulse:pulse_noise3d.glsl>", "@NOISE", 1),
        ("const float UNKNOWN = -20000.0;\n", "const float UNKNOWN = -20000.0;\n@HEIGHT", 1),
        ("texelFetch(Heights, col & (HEIGHT_SIZE - 1), 0)", "heightCell(col & (HEIGHT_SIZE - 1))", 3),
        ("float dist = depth <= 0.0 ? 1.0e4 : length(unproject(ndc, depth));",
         "float dist = depth >= 1.0 ? 1.0e4 : length(unproject(ndc, depth));", 1),
    ],
    "weather_merge.fsh": SHARED_HEADER + [
        ("#include <pulse:depth.glsl>", "@DEPTH", 1),
    ],
    "weather_post.fsh": SHARED_HEADER,
    "weather_bolt.vsh": [
        ("#extension GL_ARB_separate_shader_objects : require\n", "", 1),
        ("layout(location = 0) out vec2 bolt;", "out vec2 bolt;", 1),
    ],
    "weather_bolt.fsh": [
        ("#extension GL_ARB_separate_shader_objects : require\n", "", 1),
        ("layout(location = 0) in vec2 bolt;", "in vec2 bolt;", 1),
        ("layout(location = 0) out vec4 fragColor;", "out vec4 fragColor;", 1),
    ],
}


# Names of other mods stay out of the code (ADR-0085), so identifiers that carry one are renamed, whole words only, after the edits
# above; formulas are untouched. name -> new name, count in the five files together: (shader file -> count). A count that is off
# stops the script. The Java names the uniform members by the new names (ADR-0369).
RENAMES = [
    ("PULSE_DEPTH_FAR", "DEPTH_FAR"),
    ("pulse_depth_to_ndc", "depth_to_ndc"),
    ("RainLight", "DownpourLight"),
    ("Rain", "Downpour"),
    ("rainShafts", "downpourShafts"),
    ("rain", "downpour"),
]
TEXT_RENAMES = [("pulse:pulse_noise3d.glsl", "noise3d.glsl"), ("pulse:depth.glsl", "depth.glsl")]
NOISE_RENAME = ("pulse_noise3d", "noise3d")


def rename(text):
    for old, new in TEXT_RENAMES:
        text = text.replace(old, new)
    for old, new in RENAMES:
        text = re.sub(r"\b" + re.escape(old) + r"\b", new, text)
    return text


def adapt(name, text, include_dir):
    """The reference's text of shader `name` as the client's file must read."""
    for old, new, count in EDITS[name]:
        found = text.count(old)
        if found != count:
            raise SystemExit(f"{name}: {old!r} found {found} times, expected {count}")
        text = text.replace(old, new)
    noise = (include_dir / "pulse_noise3d.glsl").read_text(encoding="utf-8")
    noise = re.sub(r"#ifndef PULSE_NOISE3D_GLSL\n#define PULSE_NOISE3D_GLSL\n\n", "", noise)
    noise = re.sub(r"\n#endif\n?$", "\n", noise)
    text = (text.replace("@DEPTH", DEPTH_BLOCK.rstrip("\n")).replace("@NOISE", noise.rstrip("\n"))
            .replace("@HEIGHT", HEIGHT_CELL).replace("@TRACKS", TRACK_FLOAT))
    return rename(text)


def main():
    reference = Path(sys.argv[1])
    client = Path(sys.argv[2])
    write = "--write" in sys.argv
    bad = 0
    for name in EDITS:
        wanted = adapt(name, (reference / name).read_text(encoding="utf-8"), reference.parent / "include")
        target = client / name
        if write:
            target.write_text(wanted, encoding="utf-8")
            print("wrote", target)
        elif not target.exists() or target.read_text(encoding="utf-8") != wanted:
            print("DIFFERS", name)
            bad += 1
        else:
            print("same as the adapted reference:", name)
    sys.exit(1 if bad else 0)


if __name__ == "__main__":
    main()
