#version 330

// Kuruma's cosmos paint (ADR-0130). Where the mask is set, a moving field of the chosen theme is
// laid over a dark ground, three layers of twinkling stars over it and a glow along the mask's
// border; the four additive themes (numbers 24 to 26 and 23) are added onto what the masked drawing
// left. In marker mode (Switches.z) a GUI marker's shape is painted into a texture of its own and
// the theme is returned with the shape as alpha. Every formula is written out in ADR-0130.

uniform sampler2D SceneSampler;
uniform sampler2D SceneAfterSampler;
uniform sampler2D MaskSampler;

layout(std140) uniform Cosmos {
    vec4 View;      // screen width and height in pixels, seconds, star density
    vec4 Drive;     // star speed, field strength, border glow, theme number
    vec4 Ground;    // the theme's base colour
    vec4 Spark;     // the theme's accent colour
    vec4 Grain;     // pattern scale, sparkle, star share, additive strength
    vec4 Switches;  // additive only, mask alpha, marker mode
    vec4 Shape;     // marker mode: the shape's box, x and y from the screen's top left, size, in pixels
    vec4 Cover;     // marker mode: the screen pixels the marker's texture covers, as Shape
};

in vec2 texCoord;
out vec4 fragColor;

// What every field reads, set once per fragment by main().
vec3 tone;
vec3 glint;
float clock;
float zoom;
float gain;

// ---- shared pieces ----------------------------------------------------------------------------

/** Hermite ramp from {@code from} to {@code to}; also falls when from > to. */
float ramp(float from, float to, float v) {
    float k = clamp((v - from) / (to - from), 0.0, 1.0);
    return (k * k) * (3.0 - 2.0 * k);
}

/** A turn given by its cosine and sine, as columns (c, s) and (-s, c). */
mat2 rotationT(float c, float s) {
    return mat2(c, s, -s, c);
}

/** A turn by {@code angle}, as columns (c, -s) and (s, c). */
mat2 rotation(float angle) {
    return rotationT(cos(angle), -sin(angle));
}


float grain(vec2 cell) {
    float wave = sin(dot(cell, vec2(127.1, 311.7)));
    return fract(wave * 43758.5453123);
}

vec2 grain2(vec2 cell) {
    vec2 waves = vec2(sin(dot(cell, vec2(127.1, 311.7))), sin(dot(cell, vec2(269.5, 183.3))));
    return fract(waves * 43758.5453);
}

float lattice(vec2 at) {
    vec2 corner = floor(at);
    vec2 w = fract(at);
    w = (w * w) * (3.0 - 2.0 * w);
    float low = mix(grain(corner), grain(corner + vec2(1.0, 0.0)), w.x);
    float high = mix(grain(corner + vec2(0.0, 1.0)), grain(corner + vec2(1.0, 1.0)), w.x);
    return mix(low, high, w.y);
}

/** Five octaves of lattice noise, each turned by 0.55 rad, doubled and shifted. */
float layered(vec2 at) {
    mat2 twist = rotation(0.55);
    float total = 0.0;
    float share = 0.5;
    for (int octave = 0; octave < 5; octave++) {
        total += share * lattice(at);
        share *= 0.5;
        at = twist * at * 2.0 + vec2(0.17, -0.11);
    }
    return total;
}

/** {@code uv} (already widened by the aspect) about the screen's middle. */
vec2 aroundMiddle(vec2 uv) {
    float wide = View.x / View.y;
    return vec2(wide * uv.x - wide * 0.5, uv.y - 0.5);
}

/** mix of the base dimmed by {@code low} and the base itself. */
vec3 murk(float low, float amount) {
    return mix(tone * low, tone, amount);
}

// ---- the stars ---------------------------------------------------------------------------------

/** One layer of one- to two-pixel stars on a jittered grid, about half the cells lit. */
float starLayer(vec2 uv, float density, float speed, float layer, float sparkle) {
    float spacing = max(density, 0.001);
    float pixel = spacing / max(View.y, 1.0);
    float pace = clock * speed;
    vec2 cellSpace = (uv + vec2(pace * (0.06 + layer * 0.025), pace * 0.018)) * spacing * (1.0 + layer * 0.45);
    vec2 home = floor(cellSpace);
    vec2 inCell = fract(cellSpace);
    float light = 0.0;
    for (int row = -1; row <= 1; row++) {
        for (int col = -1; col <= 1; col++) {
            vec2 offset = vec2(float(col), float(row));
            vec2 cell = home + offset;
            float lit = step(0.50 + layer * 0.07, grain(cell + layer * 17.3));
            float radius = mix(2.0, 1.0, grain(cell + layer * 9.1)) * pixel;
            float gap = length(offset + grain2(cell + layer * 31.71) - inCell);
            float flicker = 0.55 + 0.45 * sin(clock * (1.8 + grain(cell) * 5.0) + grain(cell + 2.7) * 6.2831);
            light += ramp(radius, 0.0, gap) * lit * mix(0.45, flicker, sparkle);
        }
    }
    return light;
}

// ---- the fields of the themes -------------------------------------------------------------------

vec3 nebulaField(vec2 uv) {
    float deep = ramp(0.28, 0.72, layered(2.5 * uv + 0.035 * clock));
    float veil = ramp(0.42, 0.82, layered(5.0 * uv - 0.022 * clock + vec2(5.2, 1.3)));
    float wisp = ramp(0.52, 0.92, layered(2.0 * uv + 0.016 * clock + vec2(1.7, 9.2)));
    vec3 shade = mix(tone * vec3(0.12, 0.09, 0.22), tone, deep);
    shade = mix(shade, mix(tone, glint, 0.55), veil * 0.55);
    return (shade + glint * wisp * 0.24) * gain;
}

vec3 auroraField(vec2 uv) {
    float shimmer = layered(vec2(3.2 * uv.x, 8.5 * uv.y - 0.22 * clock));
    float sway = layered(2.5 * uv + 0.18 * clock);
    float curtain = ramp(0.18, 0.92, 0.5 * sin(zoom * (4.0 * uv.x + 1.4 * sway) - 0.7 * clock) + 0.5);
    return mix(0.35 * tone, glint, curtain) * (0.9 * curtain + 0.25) * (0.75 * shimmer + 0.45) * gain;
}

vec3 oceanField(vec2 uv) {
    vec2 at = (4.2 * zoom) * uv;
    float haze = layered(0.7 * at - clock * vec2(0.08, 0.05));
    float swell = sin(2.2 * (at.x + 0.35 * clock) + 2.5 * layered(at + vec2(0.0, 0.12 * clock)));
    float light = ramp(0.62, 0.94, 0.5 * swell + 0.5);
    return (glint * light * 0.85 + murk(0.20, 0.7 * haze)) * gain;
}

vec3 toxinField(vec2 uv) {
    vec2 at = (3.4 * zoom) * uv;
    float bubbles = ramp(0.72, 0.95, layered(1.6 * at - 0.25 * clock));
    return (murk(0.18, layered(at + clock * vec2(0.18, -0.12))) + glint * bubbles * 0.95) * gain;
}

vec3 thunderField(vec2 uv) {
    vec2 at = (4.8 * zoom) * uv;
    float arc = sin(2.8 * (at.x + 2.5 * layered(at + 0.15 * clock)) - 3.2 * clock);
    float bolt = ramp(0.88, 0.99, abs(arc));
    return (glint * bolt * 1.65 + murk(0.15, 0.85 * layered(at - clock * vec2(0.12, 0.08)))) * gain;
}

vec3 sunsetField(vec2 uv) {
    float horizon = ramp(-0.2, 0.8, 1.0 - uv.y);
    float clouds = layered(vec2(zoom * (3.0 * uv.x) + 0.08 * clock, 2.2 * uv.y));
    float gold = ramp(0.62, 0.88, 0.25 * horizon + clouds);
    return (glint * gold * 0.55 + mix(tone, glint, horizon) * (0.65 * clouds + 0.35)) * gain;
}

vec3 voidField(vec2 uv) {
    vec2 at = aroundMiddle(uv);
    float angle = atan(at.y, at.x);
    float swirl = layered(zoom * vec2(1.4 * angle, 1.8 * (3.0 * length(at)) - 0.22 * clock));
    float rift = ramp(0.74, 0.96, sin(4.5 * swirl + (5.0 * angle + 0.8 * clock)));
    return (glint * rift * 0.45 + mix(0.10 * tone, 0.7 * glint, 0.65 * swirl)) * gain;
}

vec3 solarisField(vec2 uv) {
    vec2 at = (4.0 * zoom) * aroundMiddle(uv);
    float core = ramp(1.05, 0.10, length(at));
    float boil = ramp(0.42, 0.86, layered(3.1 * at - 0.35 * clock));
    float spokes = sin(3.0 * layered(2.4 * at) + (6.0 * atan(at.y, at.x) - 1.55 * clock));
    float flare = ramp(0.58, 0.96, 0.5 * spokes + 0.5);
    vec3 warm = tone * (0.42 * boil + 0.62 * core);
    return (glint * (0.92 * core + 1.3 * (flare * (1.0 - core))) + warm) * gain;
}

vec3 fractalField(vec2 uv) {
    vec2 z = (3.2 * zoom) * aroundMiddle(uv);
    float rings = 0.0;
    float glow = 0.0;
    int fold = 0;
    while (fold < 4) {
        z = abs(z) / clamp(dot(z, z), 0.25, 2.8) - vec2(0.78, 0.62);
        z = z * rotation(0.65 + clock * 0.05);
        glow += exp(-8.0 * abs(z.x * z.y));
        rings += exp(-3.4 * abs(length(z) - 0.75));
        fold++;
    }
    vec3 lit = glint * glow * 0.24 + tone * rings * 0.24;
    return (lit + mix(tone, glint, 0.5) * ramp(0.58, 0.95, layered(2.0 * z + 0.1 * clock)) * 0.28) * gain;
}

vec3 monsoonField(vec2 uv) {
    vec2 at = zoom * uv;
    float drops = ramp(0.05, 0.0, abs(fract(18.0 * ((uv.x + 0.08 * layered(3.2 * at)) + 0.18 * clock)) - 0.5));
    float streak = ramp(0.34, 0.0, abs(fract(8.0 * ((1.7 * uv.y - 1.4 * clock) + 0.16 * layered(2.0 * at))) - 0.5));
    float flash = ramp(0.92, 0.99, 0.5 * sin(14.0 * (uv.x + uv.y) - 2.8 * clock) + 0.5);
    vec3 sky = murk(0.18, layered((4.4 * zoom) * uv - clock * vec2(0.12, 0.05)));
    return (glint * (0.45 * flash + drops * streak * 0.95) + sky) * gain;
}

vec3 bloomField(vec2 uv) {
    vec2 at = (3.2 * zoom) * aroundMiddle(uv);
    float pollen = ramp(0.72, 0.95, layered(5.0 * at + 0.12 * clock));
    float petal = sin(6.0 * atan(at.y, at.x) + 2.0 * layered(2.4 * at) - 0.18 * clock);
    float petals = ramp(0.48, 0.94, 0.5 * petal + 0.5);
    petals = petals * ramp(0.92, 0.10, length(at));
    return (glint * (0.35 * pollen + 0.96 * petals) + tone * (0.22 * pollen + 0.48 * petals)) * gain;
}

// ---- the additive fields --------------------------------------------------------------------------

float speck(vec2 at) {
    float wave = sin(dot(at, vec2(13.9898, 78.233)));
    return fract(wave * 43758.5453123);
}

float speckNoise(vec2 at) {
    vec2 corner = floor(at);
    vec2 w = fract(at);
    float a = speck(corner);
    float b = speck(corner + vec2(1.0, 0.0));
    vec2 u = (w * w) * (3.0 - 2.0 * w);
    float d = speck(corner + vec2(1.0, 1.0));
    float c = speck(corner + vec2(0.0, 1.0));
    return mix(a, b, u.x) + (c - a) * u.y * (1.0 - u.x) + (d - b) * u.x * u.y;
}

/** Five octaves, drifting with {@code t} one way on even octaves and the other on odd ones. */
float speckLayers(vec2 at, float t) {
    mat2 twist = rotationT(cos(0.5), sin(0.5));
    float total = 0.0;
    float share = 0.5;
    for (int octave = 0; octave < 5; octave++) {
        float drift = (octave % 2 == 1 ? t : -t) * 0.3;
        total += share * speckNoise(at + drift);
        share *= 0.5;
        at = twist * at * 2.0 + vec2(100.0);
    }
    return total;
}

vec3 swirlField(vec2 uv) {
    vec2 at = (6.0 * zoom) * aroundMiddle(uv);
    vec2 warp = vec2(speckLayers(at, 0.8 * clock), speckLayers(at + vec2(1.0, 1.0), 0.6 * clock));
    vec2 bend = vec2(speckLayers(at + warp + vec2(1.7, 1.2), 0.7 * clock), speckLayers(at + warp + vec2(8.3, 2.8), 0.9 * clock));
    float f = speckLayers(at + bend, clock);
    vec3 bright = mix(1.25 * tone, glint, 0.18);
    vec3 shade = mix(bright, 0.52 * tone, clamp(4.0 * (f * f), 0.0, 1.0));
    shade = mix(shade, bright, clamp(length(warp), 0.0, 1.0));
    shade = mix(shade, vec3(0.42 * tone.r, 0.28 * tone.g, glint.b), clamp(abs(bend.x), 0.0, 1.0));
    float weight = (f * f) * f + (0.6 * f) * f + 0.5 * f;
    return clamp(gain * (1.75 * (weight * shade)), 0.0, 1.0);
}

float haloDensity(vec3 at) {
    float pull = 7.0 + 0.03 * log(1e-6 + fract(4373.11 * sin(clock)));
    float spread = exp(-pull * pow(abs(dot(at, at)), 2.3));
    return max(0.0, 5.0 * spread - 0.7);
}

vec3 starfieldField(vec2 uv) {
    const float folding = 0.79;
    const float stride = 0.390;
    const float cell = 0.850;
    vec2 view = 2.0 * aroundMiddle(uv);
    mat2 turnXY = rotationT(cos(0.9 + 0.08 * clock), sin(0.9 + 0.08 * clock));
    mat2 turnXZ = rotationT(cos(0.9), sin(0.9));
    mat2 turnYZ = rotationT(cos(-0.6), sin(-0.6));

    vec3 ray = vec3(zoom * (0.900 * view), 1.0);
    vec3 ahead = vec3(0.0, 0.0, 1.0);
    vec3 eye = vec3(1.8 * cos(0.01 * clock) + 0.001 * clock, 1.8 * sin(0.01 * clock) + 0.001 * clock, 0.003 * clock);
    ray.xy = ray.xy * turnXY;
    ray.xz = ray.xz * turnXZ;
    ray.yz = ray.yz * turnYZ;
    ahead.xy = ahead.xy * turnXY;
    ahead.xz = ahead.xz * turnXZ;
    ahead.yz = ahead.yz * turnYZ;
    eye.xy = eye.xy * -turnXY;
    eye.xz = eye.xz * turnXZ;
    eye.yz = eye.yz * turnYZ;

    float pace = 0.01 * cos(0.02 * clock + 3.1415926 / 4.0);
    float gone = pace * (clock - 3311.0);
    eye += ahead * gone;
    float slide = mod(gone, stride);
    float back = -slide;
    slide /= stride;

    float near = 0.24;
    float middle = near + stride / 2.0;
    vec3 glow = vec3(0.0);
    vec3 mist = vec3(0.0);
    for (int shell = 0; shell < 5; shell++) {
        vec3 folded = abs(vec3(cell) - mod(eye + (near + back) * ray, vec3(cell * 2.0)));
        float haze = haloDensity(abs(vec3(cell) - mod(eye + (middle + back) * ray, vec3(cell * 2.0))));
        float previous = 0.0;
        float sum = 0.0;
        for (int fold = 0; fold < 14; fold++) {
            folded = abs(folded) / max(dot(folded, folded), 0.001) - folding;
            float size = length(folded);
            float change = abs(size - previous);
            sum += fold > 7 ? min(12.0, change) : change;
            previous = size;
        }
        sum = sum * (sum * sum);
        float fade = pow(0.560, max(0.0, float(shell) - slide));
        if (shell == 0) {
            fade = fade * (1.0 - slide);
        } else if (shell == 4) {
            fade = fade * slide;
        }
        float depth = near + back;
        glow += vec3(depth, depth * depth, depth * depth * depth * depth) * sum * 0.003 * fade;
        mist += vec3(1.8 * haze * haze * haze, 1.4 * haze * haze, haze) * fade;
        near += stride;
        middle += stride;
    }
    glow = mix(vec3(length(glow)), glow, 0.800);
    mist = mist * 0.11;
    float blue = 0.5 * mix(mist.g, 1.8 * mist.b, 0.8);
    float green = 0.0;
    float red = 0.05 * mist.r;
    vec2 swapped = mix(vec2(green, blue), vec2(blue, green), 0.5 * (cos(0.01 * clock) + 1.0));
    vec3 colour = glow * 0.01 + vec3(red, swapped.y, swapped.x);
    colour = mix(colour, colour * mix(tone, glint, 0.38) * 2.0, 0.5);
    return clamp(gain * colour, 0.0, 1.0);
}

float middleOfThree(vec3 q) {
    return q.x + q.y + q.z - min(min(q.x, q.y), q.z) - max(max(q.x, q.y), q.z);
}

float webField(vec3 at) {
    const float diagonal = 0.70710678;
    vec3 wobble = vec3(cos(0.5 * at.z), cos(0.5 * at.x), cos(0.5 * at.y));
    float first = middleOfThree(abs(mod(at + wobble, 2.0) - 1.0));
    float second = middleOfThree(abs(mod(diagonal * vec3(at.x + at.y, at.y + at.z, at.z + at.x), 2.0) - 1.0));
    return min(first, second);
}

vec3 webSlope(vec3 at) {
    float here = webField(at);
    vec3 around = vec3(webField(at - vec3(0.001, 0.0, 0.0)), webField(at - vec3(0.0, 0.001, 0.0)),
        webField(at - vec3(0.0, 0.0, 0.001)));
    return normalize(here - around);
}

vec3 cobwebField(vec2 uv) {
    float wide = View.x / max(View.y, 1.0);
    vec2 sway = vec2(0.3 * sin(0.3 * clock), 0.3 * cos(0.2 * clock));
    vec2 at = 2.0 * uv - 1.0;
    sway.x = sway.x * wide;
    at.x = at.x * wide;
    vec3 start = vec3(sway, 0.5 * clock);
    vec3 dir = vec3(zoom * at, 1.0) / 32.0;
    vec3 walked = vec3(0.0);
    vec3 shade = vec3(0.5);
    for (int march = 0; march < 64; march++) {
        float d = webField(start + walked);
        shade += d;
        walked += (10.0 * d) * dir;
    }
    shade = shade / 64.0;
    float shine = dot(webSlope(start + walked), shade);
    vec3 colour = (pow(shine, 4.0) + shade) * (1.0 - 0.01 * shade) * mix(tone, glint, 0.18);
    colour = colour * (0.125 * walked.z);
    vec2 edge = 0.43 * at;
    edge.y = edge.y * wide;
    return clamp(gain * (max(0.0, 1.0 - 0.5 * length(edge)) * (3.0 * colour)), 0.0, 1.0);
}

vec3 fromHsv(vec3 hsv) {
    vec4 k = vec4(1.0, 2.0 / 3.0, 1.0 / 3.0, 3.0);
    vec3 ramp3 = abs(6.0 * fract(hsv.xxx + k.xyz) - k.www);
    return hsv.z * mix(k.xxx, clamp(ramp3 - k.xxx, 0.0, 1.0), hsv.y);
}

vec3 plasmaField(vec2 uv) {
    vec2 at = (10.0 * zoom) * uv;
    float beat = 0.8 * clock;
    vec2 fromCorner = at - vec2(5.0 * zoom);
    vec2 fromWanderer = at - vec2(5.0 + 3.0 * sin(0.4 * clock), 5.0 + 3.0 * cos(0.56 * clock));
    float plasma = sin(at.x + beat) + sin(0.5 * (at.y + beat)) + sin(0.5 * (at.x + at.y + beat));
    plasma += sin(sqrt(fromCorner.x * fromCorner.x + fromCorner.y * fromCorner.y + 1.0) + beat);
    plasma += sin(sqrt(fromWanderer.x * fromWanderer.x + fromWanderer.y * fromWanderer.y + 1.0) + 1.2 * clock);
    plasma = 0.2 * plasma;
    float hue = plasma + 0.1 * clock;
    vec3 colour = fromHsv(vec3(0.35 * hue + 0.25 * tone.r + 0.15 * glint.b, 0.3 * sin(3.14159 * plasma) + 0.7,
        0.4 * plasma + 0.8));
    colour = mix(colour, fromHsv(vec3(hue, 0.8, 1.0)), 0.38);
    colour += 0.5 * (pow(abs(sin(2.0 * (3.14159 * plasma))), 2.0) * mix(tone, glint, 0.3));
    colour = colour * (0.2 * sin(2.0 * clock + 5.0 * plasma) + 0.8);
    return clamp(gain * colour, 0.0, 1.0);
}

// ---- choosing the field ---------------------------------------------------------------------------

/** Which field a theme number draws: 0 to 14, by the number's place between the edges. */
int fieldOf(float number) {
    const float edges[14] = float[14](0.5, 1.5, 3.5, 5.5, 6.5, 8.5, 11.5, 15.5, 16.5, 21.5, 22.5, 23.5, 24.5, 25.5);
    int passed = 0;
    for (int i = 0; i < 14; i++) {
        passed += number < edges[i] ? 0 : 1;
    }
    return passed;
}

vec3 themeField(int which, vec2 uv) {
    switch (which) {
        case 0: return nebulaField(uv);
        case 1: return auroraField(uv);
        case 2: return oceanField(uv);
        case 3: return toxinField(uv);
        case 4: return thunderField(uv);
        case 5: return sunsetField(uv);
        case 6: return voidField(uv);
        case 7: return solarisField(uv);
        case 8: return fractalField(uv);
        case 9: return monsoonField(uv);
        case 10: return bloomField(uv);
        case 11: return swirlField(uv);
        case 12: return starfieldField(uv);
        case 13: return cobwebField(uv);
        default: return plasmaField(uv);
    }
}

// ---- the mask ----------------------------------------------------------------------------------------

vec2 withinTexels(sampler2D image, vec2 at) {
    vec2 margin = 0.5 / max(vec2(textureSize(image, 0)), vec2(1.0));
    return clamp(at, margin, vec2(1.0) - margin);
}

float coverage(vec2 at) {
    vec4 texel = texture(MaskSampler, withinTexels(MaskSampler, at));
    return (Switches.z > 0.5 ? texel.a : texel.r) * clamp(Switches.y, 0.0, 1.0);
}

/** How sharply the mask changes across {@code at}, one texel each way. */
float border(vec2 at, vec2 texel) {
    float across = abs(coverage(at + vec2(texel.x, 0.0)) - coverage(at - vec2(texel.x, 0.0)));
    float down = abs(coverage(at + vec2(0.0, texel.y)) - coverage(at - vec2(0.0, texel.y)));
    return clamp(3.2 * (across + down), 0.0, 1.0);
}

// ---- the paint -----------------------------------------------------------------------------------------

vec3 painted(vec2 screenUv, vec2 maskUv, vec2 texel) {
    vec2 uv = screenUv;
    uv.x = uv.x * (View.x / View.y);
    float density = View.w;
    float speed = Drive.x;
    float share = Grain.z;
    float sparkle = Grain.y;
    vec3 paint = themeField(fieldOf(Drive.w), uv) + mix(vec3(0.003, 0.002, 0.012), 0.08 * tone, 0.55);
    paint += mix(vec3(1.0, 0.97, 1.0), glint, 0.18) * starLayer(uv, density, speed, 0.0, sparkle) * share * 1.25;
    paint += mix(tone, glint, 0.45) * starLayer(uv, 1.55 * density, 0.68 * speed, 1.0, 0.85 * sparkle) * share * 0.72;
    paint += mix(tone, vec3(1.0), 0.25) * starLayer(uv, 2.35 * density, 0.42 * speed, 2.0, 0.72 * sparkle) * share * 0.36;
    if (Drive.z > 0.0) {
        paint += mix(tone, glint, 0.65) * border(maskUv, texel) * Drive.z;
    }
    return clamp(paint, 0.0, 1.0);
}

void main() {
    bool marker = Switches.z > 0.5;
    vec4 scene = vec4(0.0);
    vec2 screenUv;
    vec2 maskUv;
    vec2 texel;
    if (!marker) {
        screenUv = withinTexels(SceneSampler, texCoord);
        scene = texture(SceneSampler, screenUv);
        maskUv = screenUv;
        texel = 1.0 / View.xy;
    } else {
        // The marker texture's first row is its top, as the GUI samples it.
        vec2 pixel = Cover.xy + texCoord * Cover.zw;
        vec2 box = max(Shape.zw, vec2(1.0));
        maskUv = (pixel - Shape.xy) / box;
        if (any(lessThan(maskUv, vec2(0.0))) || any(greaterThan(maskUv, vec2(1.0)))) {
            fragColor = vec4(0.0);
            return;
        }
        texel = 1.0 / box;
        screenUv = vec2(pixel.x / View.x, 1.0 - pixel.y / View.y);
    }
    float mask = coverage(maskUv);
    if (mask < 0.01) {
        fragColor = marker ? vec4(0.0) : scene;
        return;
    }
    tone = Ground.rgb;
    glint = Spark.rgb;
    clock = View.z;
    zoom = Grain.x;
    gain = Drive.y;
    vec3 paint = painted(screenUv, maskUv, texel);
    if (!(Drive.w >= 23.5)) {
        fragColor = marker ? vec4(paint, mask) : vec4(mix(scene.rgb, paint, mask), 1.0);
        return;
    }
    vec3 added = clamp(paint * max(0.0, Grain.w), 0.0, 1.0);
    if (marker) {
        fragColor = vec4(added, mask);
    } else if (Switches.x > 0.5) {
        fragColor = vec4(mix(scene.rgb, added, clamp(mask * min(Grain.w, 1.0), 0.0, 1.0)), 1.0);
    } else {
        vec3 left = texture(SceneAfterSampler, withinTexels(SceneAfterSampler, texCoord)).rgb;
        fragColor = vec4(mix(scene.rgb, clamp(left + added, 0.0, 1.0), mask), 1.0);
    }
}
