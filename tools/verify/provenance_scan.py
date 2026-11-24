#!/usr/bin/env python3
"""Looks for code of the reference projects in Kuruma's modules, beyond byte-for-byte copies.

Every Java, Kotlin and GLSL file is reduced to tokens: comments and whitespace go, numbers are
written in one form (1.0, 1., 1.0f are one number). Two comparisons are made against every
reference file:

* text - each line as its tokens, identifiers kept: the share of a file's lines (of three tokens or
  more) that occur in one reference file;
* structure - the same tokens with every identifier that is not a language keyword or a GLSL
  built-in replaced by one placeholder, cut into runs of K tokens: the share of a file's tokens
  inside runs that occur in one reference file, and the longest such stretch in lines. This finds
  code that was copied and renamed.

Runs and lines that also occur in a common corpus (the vanilla shaders of Minecraft, given with
--common) or in three or more reference projects are boilerplate and are not counted.

    python3 tools/verify/provenance_scan.py --kuruma modules \
        --ref soup=../refs/_soup_ref --ref dento=../refs/_dento_ref ... \
        --common /tmp/vanilla [--k 24] [--top 60] [--blocks FILE]

The build gate (buildSrc Provenance, ADR-0111) applies the structure comparison with the
thresholds in provenance.txt; this script prints the full table for an audit.
"""
import argparse
import re
import sys
from collections import defaultdict
from pathlib import Path

import numpy as np

EXTENSIONS = {".java", ".kt", ".fsh", ".vsh", ".glsl", ".frag", ".vert"}

TOKEN = re.compile(r"""
    (?P<ws>\s+)
  | (?P<block>/\*.*?\*/)
  | (?P<line>//[^\n]*)
  | (?P<text>\"\"\".*?\"\"\")
  | (?P<str>"(?:\\.|[^"\\\n])*")
  | (?P<chr>'(?:\\.|[^'\\\n])+')
  | (?P<num>(?:0[xX][0-9a-fA-F_]+|(?:\d[\d_]*\.?[\d_]*|\.\d[\d_]*)(?:[eE][+-]?\d+)?)[fFdDlLuU]?)
  | (?P<id>[A-Za-z_$][A-Za-z0-9_$]*)
  | (?P<op>>>>=|<<=|>>=|>>>|\.\.\.|->|::|\+\+|--|&&|\|\||[=!<>+\-*/%&|^]=|<<|>>|[^\s])
""", re.S | re.X)

JAVA_KEYWORDS = set("""abstract assert boolean break byte case catch char class const continue default do
double else enum extends final finally float for goto if implements import instanceof int interface long
native new package private protected public return short static strictfp super switch synchronized this
throw throws transient try void volatile while var record yield sealed permits true false null
fun val when object is in out override open data companion lateinit""".split())
GLSL_WORDS = set("""attribute const uniform varying layout centroid flat smooth noperspective break continue
do for while switch case default if else in out inout float int uint void bool true false invariant discard
return mat2 mat3 mat4 vec2 vec3 vec4 ivec2 ivec3 ivec4 bvec2 bvec3 bvec4 uvec2 uvec3 uvec4 sampler2D
sampler3D samplerCube struct precision highp mediump lowp std140 version
radians degrees sin cos tan asin acos atan sinh cosh tanh pow exp log exp2 log2 sqrt inversesqrt abs sign
floor trunc round roundEven ceil fract mod modf min max clamp mix step smoothstep isnan isinf
floatBitsToInt floatBitsToUint intBitsToFloat uintBitsToFloat length distance dot cross normalize reflect
refract faceforward matrixCompMult transpose inverse lessThan greaterThan equal notEqual any all not
texture textureSize texelFetch textureLod dFdx dFdy fwidth gl_FragCoord gl_Position gl_FragColor
main""".split())
KEYWORDS = JAVA_KEYWORDS | GLSL_WORDS


def number(text):
    t = text.replace("_", "").rstrip("fFdDlLuU")
    try:
        if t.lower().startswith("0x"):
            return str(int(t, 16))
        value = float(t)
        return repr(int(value)) if value == int(value) and "e" not in t.lower() else repr(value)
    except ValueError:
        return t


def tokens(source):
    """[(text token, structure token, line)] of the source without comments, package and imports."""
    out = []
    line = 1
    skipping = False
    for m in TOKEN.finditer(source):
        kind, value = m.lastgroup, m.group()
        if kind in ("ws", "block", "line"):
            line += value.count("\n")
            continue
        if skipping or (kind == "id" and value in ("import", "package") and (not out or out[-1][0] in (";", "}"))):
            skipping = value != ";"
            continue
        if kind == "num":
            norm = number(value)
            out.append((norm, norm, line))
        elif kind == "id":
            out.append((value, value if value in KEYWORDS else "$", line))
        elif kind in ("str", "text", "chr"):
            out.append((value, "S", line))
        else:
            out.append((value, value, line))
        line += value.count("\n")
    return out


def h64(strings):
    # FNV-1a over the joined tokens; the same function the build gate uses.
    value = 0xcbf29ce484222325
    for byte in "\u0001".join(strings).encode():
        value = ((value ^ byte) * 0x100000001b3) & 0xFFFFFFFFFFFFFFFF
    return value


_TOKEN_HASHES = {}


def token_hash(token):
    value = _TOKEN_HASHES.get(token)
    if value is None:
        value = _TOKEN_HASHES[token] = h64([token])
    return value


def grams(struct_tokens, k):
    n = len(struct_tokens) - k + 1
    if n <= 0:
        return np.zeros(0, dtype=np.uint64)
    # Rolling: hash each token once, then combine windows by a polynomial over the token hashes.
    th = np.array([token_hash(t) for t in struct_tokens], dtype=np.uint64)
    out = np.zeros(n, dtype=np.uint64)
    base = np.uint64(0x100000001b3)
    acc = np.zeros(n, dtype=np.uint64)
    with np.errstate(over="ignore"):
        for j in range(k):
            acc = acc * base + th[j:j + n]
    out[:] = acc
    return out


def text_lines(toks):
    by_line = defaultdict(list)
    for text, _, line in toks:
        by_line[line].append(text)
    return {line: " ".join(t) for line, t in by_line.items() if len(t) >= 3}


def files_of(root):
    for path in sorted(Path(root).rglob("*")):
        if path.suffix in EXTENSIONS and path.is_file():
            yield path


class Corpus:
    def __init__(self, k):
        self.k = k
        self.names = []       # file index -> (project, path)
        self.hashes = []      # per file: unique gram hashes
        self.lines = []       # per file: set of text lines

    def add(self, project, path):
        toks = tokens(path.read_text(encoding="utf-8", errors="replace"))
        self.names.append((project, str(path)))
        self.hashes.append(np.unique(grams([t[1] for t in toks], self.k)))
        self.lines.append(set(text_lines(toks).values()))

    def index(self):
        sizes = [len(h) for h in self.hashes]
        allh = np.concatenate(self.hashes) if self.hashes else np.zeros(0, dtype=np.uint64)
        owner = np.repeat(np.arange(len(self.hashes), dtype=np.int32), sizes)
        order = np.argsort(allh, kind="stable")
        self.allh, self.owner = allh[order], owner[order]
        self.line_owner = defaultdict(set)
        for i, lines in enumerate(self.lines):
            for text in lines:
                self.line_owner[text].add(i)

    def files_with(self, gram):
        lo = np.searchsorted(self.allh, gram, "left")
        hi = np.searchsorted(self.allh, gram, "right")
        return self.owner[lo:hi]


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("--kuruma", required=True)
    ap.add_argument("--ref", action="append", default=[], help="NAME=DIR")
    ap.add_argument("--common", action="append", default=[])
    ap.add_argument("--k", type=int, default=24)
    ap.add_argument("--top", type=int, default=60)
    ap.add_argument("--long", type=int, default=60, help="tokens in a stretch counted as long")
    ap.add_argument("--blocks", help="print matched stretches for files whose path contains this")
    args = ap.parse_args()

    refs = Corpus(args.k)
    for spec in args.ref:
        name, root = spec.split("=", 1)
        for path in files_of(root):
            refs.add(name, path)
    refs.index()
    common = Corpus(args.k)
    for root in args.common:
        for path in files_of(root):
            common.add("common", path)
    common.index()
    common_set = set(common.allh.tolist())
    print(f"reference files {len(refs.names)}, common files {len(common.names)}", file=sys.stderr)

    rows = []
    for path in files_of(args.kuruma):
        toks = tokens(path.read_text(encoding="utf-8"))
        st = [t[1] for t in toks]
        g = grams(st, args.k)
        if len(g) == 0:
            continue
        # Which reference files hold each run, boilerplate dropped.
        covered = defaultdict(lambda: np.zeros(len(toks), dtype=bool))
        shared = defaultdict(set)
        distinct = set(g.tolist())
        for i, gram in enumerate(g.tolist()):
            if gram in common_set:
                continue
            owners = refs.files_with(np.uint64(gram))
            if len(owners) == 0:
                continue
            projects = {refs.names[o][0] for o in owners}
            if len(projects) >= 3:
                continue
            for o in set(owners.tolist()):
                covered[o][i:i + args.k] = True
                shared[o].add(gram)
        lines = text_lines(toks)
        best = None
        # A file's share: its distinct runs found in one reference file, so that a line pattern
        # repeated many times counts once.
        for o, mask in covered.items():
            share = len(shared[o]) / len(distinct)
            if best is None or share > best[1]:
                best = (o, share, mask, len(shared[o]))
        # Text lines.
        line_hits = defaultdict(int)
        for text in lines.values():
            owners = refs.line_owner.get(text)
            if not owners or text in common.line_owner:
                continue
            if len({refs.names[o][0] for o in owners}) >= 3:
                continue
            for o in owners:
                line_hits[o] += 1
        best_text = max(line_hits.items(), key=lambda kv: kv[1]) if line_hits else None
        if best is None and best_text is None:
            continue
        # Long stretches: consecutive positions whose run is in the same reference file.
        longest_run = 0
        long_grams = set()
        if best is not None:
            hit = np.zeros(len(g), dtype=bool)
            for i, gram in enumerate(g.tolist()):
                if gram in shared[best[0]]:
                    hit[i] = True
            run_len = 0
            for i in range(len(g) + 1):
                if i < len(g) and hit[i]:
                    run_len += 1
                    continue
                if run_len:
                    span = run_len + args.k - 1
                    longest_run = max(longest_run, span)
                    if span >= args.long:
                        long_grams.update(g[i - run_len:i].tolist())
                run_len = 0
            best = best + (longest_run, len(long_grams))
        run = 0
        if best is not None:
            mask = best[2]
            matched_lines = sorted({toks[i][2] for i in np.nonzero(mask)[0]})
            cur = longest = 0
            prev = None
            for ln in matched_lines:
                cur = cur + 1 if prev is not None and ln == prev + 1 else 1
                longest = max(longest, cur)
                prev = ln
            run = longest
        rows.append((path, best, best_text, len(lines), run, toks))

    rows.sort(key=lambda r: -(r[1][1] if r[1] else 0))
    print(f"{'struct%':>7} {'runs':>5} {'max':>5} {'long':>5} {'lines':>5} {'text':>9}  file  <-  reference")
    for path, best, best_text, nlines, run, toks in rows[:args.top]:
        sref = refs.names[best[0]] if best else ("-", "-")
        tref = refs.names[best_text[0]] if best_text else ("-", "-")
        share = (f"{best[1] * 100:6.1f}% {best[3]:>5} {best[4]:>5} {best[5]:>5}" if best
                 else "    -                    ")
        text = f"{best_text[1]}/{nlines}" if best_text else "-"
        print(f"{share} {run:>4} {text:>9}  {path}  <-  {sref[0]}:{sref[1]}"
              + (f"  [text: {tref[0]}:{tref[1]}]" if best_text and tref != sref else ""))
        if args.blocks and args.blocks in str(path) and best:
            mask = best[2]
            src = path.read_text(encoding="utf-8").splitlines()
            shown = sorted({toks[i][2] for i in np.nonzero(mask)[0]})
            for ln in shown:
                print(f"        {ln:4}: {src[ln - 1]}")


if __name__ == "__main__":
    main()
