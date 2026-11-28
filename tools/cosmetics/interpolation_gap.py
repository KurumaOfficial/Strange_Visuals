"""How far linear interpolation would be from Catmull-Rom in the shipped animations (ADR-0176).

For every rotation segment between two keyframes without an explicit mode, compares the two at the
segment's middle and prints the largest difference in degrees, for short (at most 0.05 s) and
long segments.

    python3 -I tools/cosmetics/interpolation_gap.py modules/features-visuals/src/main/resources/assets/kuruma/models/cosmetics
"""

import glob
import json
import os
import sys


def catmull_rom(p0, p1, p2, p3, t):
    t2 = t * t
    t3 = t2 * t
    return 0.5 * (2 * p1 + (-p0 + p2) * t + (2 * p0 - 5 * p1 + 4 * p2 - p3) * t2 + (-p0 + 3 * p1 - 3 * p2 + p3) * t3)


def main(folder):
    worst = {"short": 0.0, "long": 0.0}
    count = {"short": 0, "long": 0}
    for path in sorted(glob.glob(os.path.join(folder, "*.animation.json"))):
        with open(path, encoding="utf-8") as src:
            animations = json.load(src)["animations"]
        for clip in animations.values():
            for bone in clip.get("bones", {}).values():
                channel = bone.get("rotation")
                if not isinstance(channel, dict):
                    continue
                keys = []
                for time, value in channel.items():
                    if isinstance(value, dict):
                        if "lerp_mode" in value or "easing" in value:
                            continue
                        value = value.get("vector") or value.get("post") or value.get("pre")
                    if isinstance(value, list):
                        keys.append((float(time), [float(x) for x in value]))
                keys.sort()
                for i in range(len(keys) - 1):
                    p0, p1 = keys[max(i - 1, 0)][1], keys[i][1]
                    p2, p3 = keys[i + 1][1], keys[min(i + 2, len(keys) - 1)][1]
                    gap = max(abs(catmull_rom(p0[a], p1[a], p2[a], p3[a], 0.5) - (p1[a] + p2[a]) / 2) for a in range(3))
                    kind = "short" if keys[i + 1][0] - keys[i][0] <= 0.051 else "long"
                    worst[kind] = max(worst[kind], gap)
                    count[kind] += 1
    for kind in ("short", "long"):
        print("%s segments: %d, largest difference at the middle: %.1f degrees" % (kind, count[kind], worst[kind]))


if __name__ == "__main__":
    if len(sys.argv) != 2:
        sys.exit(__doc__)
    main(sys.argv[1])
