#!/usr/bin/env python3
"""Restores the GLSL programs embedded in the Flower reference's DLL strings (ADR-0208).

The snapshot only has `strings -n 4` of the DLL, which drops every line shorter than four
characters. In these programs that is exactly the closing brace of each top-level block (a lone
`}` in column 0; nested braces are indented and survive). The restoration puts those braces back:
a line in column 0 while a block is open closes it, and the end of a program closes what is left.
Nothing else is changed.

    python3 tools/verify/strings_glsl.py STRINGS_FILE OUT_DIR

writes skyfx.vsh, skyfx.fsh, glow.fsh, blur.vsh and blur.fsh into OUT_DIR.
"""
import sys
from pathlib import Path

def depth_change(line):
    code = line.split("//", 1)[0]
    return code.count("{") - code.count("}")


def close_blocks(lines):
    out, depth = [], 0
    for line in lines:
        if depth > 0 and line and not line[0].isspace() and not line.startswith("#"):
            if depth != 1:
                raise ValueError(f"a nested block is open before a top-level line: {line!r}")
            out.append("}")
            depth = 0
        out.append(line)
        depth += depth_change(line)
    out.extend("}" for _ in range(depth))
    return out


def version_lines(lines):
    """The indices of every '#version 150' line: each starts a program."""
    return [i for i, line in enumerate(lines) if line == "#version 150"]


def extract(strings_path):
    lines = Path(strings_path).read_text(encoding="utf-8", errors="replace").split("\n")
    starts = version_lines(lines)
    result = {}

    def run_from(start, stop_text):
        end = start + 1
        while end < len(lines) and lines[end] != "#version 150" and lines[end] != stop_text:
            end += 1
        return lines[start:end]

    # skyfx vertex: the first '#version 150' after the GL loader names
    anchor = lines.index("glBindSampler")
    sky_v = next(s for s in starts if s > anchor)
    result["skyfx.vsh"] = run_from(sky_v, None)
    sky_f = next(s for s in starts if s > sky_v)
    result["skyfx.fsh"] = run_from(sky_f, None)
    glow = next(s for s in starts if s > sky_f)
    result["glow.fsh"] = run_from(glow, "skyfx: shader compile failed: %s")
    blur_anchor = lines.index("blur: missing %s")
    blur_v = next(s for s in starts if s > blur_anchor)
    result["blur.vsh"] = run_from(blur_v, None)
    blur_f = next(s for s in starts if s > blur_v)
    result["blur.fsh"] = run_from(blur_f, "blur: shader compile failed: %s")
    return {name: "\n".join(close_blocks(body)) + "\n" for name, body in result.items()}


def main():
    out = Path(sys.argv[2])
    out.mkdir(parents=True, exist_ok=True)
    for name, text in extract(sys.argv[1]).items():
        (out / name).write_text(text, encoding="utf-8")
        print(f"{name}: {text.count(chr(10))} lines")


if __name__ == "__main__":
    main()
