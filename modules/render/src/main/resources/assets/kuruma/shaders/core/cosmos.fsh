#version 330

// Kuruma cosmos: Strange Visuals' shader themes painted into a mask over the scene - a theme's
// field over a dark base, three layers of twinkling stars, a glow along the mask's edge. The
// "pulse" themes are added onto what the masked drawing left instead.
//
// Themes by the reference's index: 0 cosmos (soft nebula), 1 aurora, 3 ocean, 5 toxin, 6 thunder,
// 8 sunset, 11 void, 15 solaris, 16 fractal, 21 monsoon, 22 bloom, 23 pulse nebula, 24 pulse
// starfield, 25 pulse cobweb, 26 pulse plasma.
//
// With Flags.z set this paints a GUI marker into a texture of its own: the mask is a shape image's
// alpha over the box Rect, the texture covers the screen pixels Painted (both in pixels from the
// screen's top left), the field is the whole screen's seen there, and the result is the theme with
// the mask as its alpha (for the GUI to lay over what is behind).

uniform sampler2D SceneSampler;
uniform sampler2D SceneAfterSampler;
uniform sampler2D MaskSampler;

layout(std140) uniform Cosmos {
    vec4 Screen;     // width, height, seconds, star density
    vec4 Params;     // star speed, field intensity, edge glow, theme
    vec4 Base;       // the theme's base colour
    vec4 Accent;     // the theme's accent colour
    vec4 Theme;      // pattern scale, sparkle, star mix, pulse alpha
    vec4 Flags;      // pulse effect only, mask alpha, shape in a box
    vec4 Rect;       // the shape's box: x, y from the top left, width, height, in pixels
    vec4 Painted;    // the screen pixels the marker's texture covers, as Rect
};

in vec2 texCoord;
out vec4 fragColor;

// smoothstep that also takes falling edges (a > b), which GLSL leaves undefined.
float ease(float a, float b, float x) {
    float t = clamp((x - a) / (b - a), 0.0, 1.0);
    return t * t * (3.0 - 2.0 * t);
}

mat2 turn(float angle) {
    float c = cos(angle);
    float s = sin(angle);
    return mat2(c, -s, s, c);
}

float hash(vec2 p) {
    return fract(sin(dot(p, vec2(127.1, 311.7))) * 43758.5453123);
}

vec2 hash2(vec2 p) {
    return vec2(fract(sin(dot(p, vec2(127.1, 311.7))) * 43758.5453),
                fract(sin(dot(p, vec2(269.5, 183.3))) * 43758.5453));
}

float noise(vec2 p) {
    vec2 i = floor(p);
    vec2 f = fract(p);
    f = f * f * (3.0 - 2.0 * f);
    return mix(mix(hash(i), hash(i + vec2(1.0, 0.0)), f.x), mix(hash(i + vec2(0.0, 1.0)), hash(i + vec2(1.0, 1.0)), f.x), f.y);
}

float fbm(vec2 p) {
    float sum = 0.0;
    float weight = 0.5;
    mat2 step2 = turn(0.55);
    for (int i = 0; i < 5; i++) {
        sum += weight * noise(p);
        p = step2 * p * 2.0 + vec2(0.17, -0.11);
        weight *= 0.5;
    }
    return sum;
}

vec2 centred(vec2 uv) {
    float aspect = Screen.x / Screen.y;
    return vec2(uv.x * aspect - 0.5 * aspect, uv.y - 0.5);
}

// Stars of one to two pixels on a jittered grid, about half the cells lit, twinkling by sparkle.
float stars(vec2 uv, float density, float time, float speed, float layer, float sparkle) {
    float sum = 0.0;
    vec2 drift = vec2(time * speed * (0.06 + layer * 0.025), time * speed * 0.018);
    vec2 p = (uv + drift) * max(density, 0.001) * (1.0 + layer * 0.45);
    vec2 cell = floor(p);
    vec2 f = fract(p);
    float pixel = max(density, 0.001) / max(Screen.y, 1.0);
    for (int dy = -1; dy <= 1; dy++) {
        for (int dx = -1; dx <= 1; dx++) {
            vec2 near = vec2(float(dx), float(dy));
            vec2 id = cell + near;
            float d = length(near + hash2(id + layer * 31.71) - f);
            float lit = step(0.50 + layer * 0.07, hash(id + layer * 17.3));
            float size = mix(2.0, 1.0, hash(id + layer * 9.1)) * pixel;
            float twinkle = 0.55 + 0.45 * sin(time * (1.8 + hash(id) * 5.0) + hash(id + 2.7) * 6.2831);
            sum += ease(size, 0.0, d) * lit * mix(0.45, twinkle, sparkle);
        }
    }
    return sum;
}

vec3 nebula(vec2 uv, float time, float intensity, vec3 base, vec3 accent) {
    float a = fbm(uv * 2.5 + time * 0.035);
    float b = fbm(uv * 5.0 - time * 0.022 + vec2(5.2, 1.3));
    float c = fbm(uv * 2.0 + time * 0.016 + vec2(1.7, 9.2));
    vec3 col = mix(base * vec3(0.12, 0.09, 0.22), base, ease(0.28, 0.72, a));
    col = mix(col, mix(base, accent, 0.55), ease(0.42, 0.82, b) * 0.55);
    col += accent * ease(0.52, 0.92, c) * 0.24;
    return col * intensity;
}

vec3 aurora(vec2 uv, float time, vec3 base, vec3 accent, float scale, float intensity) {
    float bands = sin((uv.x * 4.0 + fbm(uv * 2.5 + time * 0.18) * 1.4) * scale - time * 0.7);
    float curtain = ease(0.18, 0.92, bands * 0.5 + 0.5);
    float shimmer = fbm(vec2(uv.x * 3.2, uv.y * 8.5 - time * 0.22));
    return mix(base * 0.35, accent, curtain) * (0.25 + 0.9 * curtain) * (0.45 + shimmer * 0.75) * intensity;
}

vec3 ocean(vec2 uv, float time, vec3 base, vec3 accent, float scale, float intensity) {
    vec2 p = uv * (4.2 * scale);
    float waves = sin((p.x + time * 0.35) * 2.2 + fbm(p + vec2(0.0, time * 0.12)) * 2.5);
    float caustics = ease(0.62, 0.94, 0.5 + 0.5 * waves);
    float fog = fbm(p * 0.7 - vec2(time * 0.08, time * 0.05));
    return (mix(base * 0.20, base, fog * 0.7) + accent * caustics * 0.85) * intensity;
}

vec3 toxin(vec2 uv, float time, vec3 base, vec3 accent, float scale, float intensity) {
    vec2 p = uv * (3.4 * scale);
    float fumes = fbm(p + vec2(time * 0.18, -time * 0.12));
    float bubbles = ease(0.72, 0.95, fbm(p * 1.6 - time * 0.25));
    return (mix(base * 0.18, base, fumes) + accent * bubbles * 0.95) * intensity;
}

vec3 thunder(vec2 uv, float time, vec3 base, vec3 accent, float scale, float intensity) {
    vec2 p = uv * (4.8 * scale);
    float cloud = fbm(p - vec2(time * 0.12, time * 0.08));
    float bolt = ease(0.88, 0.99, abs(sin((p.x + fbm(p + time * 0.15) * 2.5) * 2.8 - time * 3.2)));
    return (mix(base * 0.15, base, cloud * 0.85) + accent * bolt * 1.65) * intensity;
}

vec3 sunset(vec2 uv, float time, vec3 base, vec3 accent, float scale, float intensity) {
    float horizon = ease(-0.2, 0.8, 1.0 - uv.y);
    float clouds = fbm(vec2(uv.x * 3.0 * scale + time * 0.08, uv.y * 2.2));
    float gold = ease(0.62, 0.88, clouds + horizon * 0.25);
    return (mix(base, accent, horizon) * (0.35 + clouds * 0.65) + accent * gold * 0.55) * intensity;
}

vec3 hollow(vec2 uv, float time, vec3 base, vec3 accent, float scale, float intensity) {
    vec2 p = centred(uv);
    float angle = atan(p.y, p.x);
    float swirl = fbm(vec2(angle * 1.4, length(p) * 3.0 * 1.8 - time * 0.22) * scale);
    float rift = ease(0.74, 0.96, sin(angle * 5.0 + time * 0.8 + swirl * 4.5));
    return (mix(base * 0.10, accent * 0.7, swirl * 0.65) + accent * rift * 0.45) * intensity;
}

vec3 solaris(vec2 uv, float time, vec3 base, vec3 accent, float scale, float intensity) {
    vec2 p = centred(uv) * (4.0 * scale);
    float radius = length(p);
    float core = ease(1.05, 0.10, radius);
    float flare = ease(0.58, 0.96, sin(atan(p.y, p.x) * 6.0 - time * 1.55 + fbm(p * 2.4) * 3.0) * 0.5 + 0.5);
    float convection = ease(0.42, 0.86, fbm(p * 3.1 - time * 0.35));
    return (base * (core * 0.62 + convection * 0.42) + accent * (flare * (1.0 - core) * 1.3 + core * 0.92)) * intensity;
}

vec3 fractal(vec2 uv, float time, vec3 base, vec3 accent, float scale, float intensity) {
    vec2 z = centred(uv) * (3.2 * scale);
    float rings = 0.0;
    float glow = 0.0;
    for (int i = 0; i < 4; i++) {
        z = abs(z) / clamp(dot(z, z), 0.25, 2.8) - vec2(0.78, 0.62);
        z *= turn(0.65 + time * 0.05);
        rings += exp(-3.4 * abs(length(z) - 0.75));
        glow += exp(-8.0 * abs(z.x * z.y));
    }
    vec3 col = base * rings * 0.24 + accent * glow * 0.24;
    col += mix(base, accent, 0.5) * ease(0.58, 0.95, fbm(z * 2.0 + time * 0.1)) * 0.28;
    return col * intensity;
}

vec3 monsoon(vec2 uv, float time, vec3 base, vec3 accent, float scale, float intensity) {
    vec2 p = uv * scale;
    float rain = ease(0.05, 0.0, abs(fract((uv.x + fbm(p * 3.2) * 0.08 + time * 0.18) * 18.0) - 0.5));
    float streak = ease(0.34, 0.0, abs(fract((uv.y * 1.7 - time * 1.4 + fbm(p * 2.0) * 0.16) * 8.0) - 0.5));
    float clouds = fbm(uv * (4.4 * scale) - vec2(time * 0.12, time * 0.05));
    float flash = ease(0.92, 0.99, sin((uv.x + uv.y) * 14.0 - time * 2.8) * 0.5 + 0.5);
    return (mix(base * 0.18, base, clouds) + accent * (rain * streak * 0.95 + flash * 0.45)) * intensity;
}

vec3 blossom(vec2 uv, float time, vec3 base, vec3 accent, float scale, float intensity) {
    vec2 p = centred(uv) * (3.2 * scale);
    float petals = ease(0.48, 0.94, sin(atan(p.y, p.x) * 6.0 + fbm(p * 2.4) * 2.0 - time * 0.18) * 0.5 + 0.5);
    petals *= ease(0.92, 0.10, length(p));
    float pollen = ease(0.72, 0.95, fbm(p * 5.0 + time * 0.12));
    return (base * (petals * 0.48 + pollen * 0.22) + accent * (petals * 0.96 + pollen * 0.35)) * intensity;
}

// --- pulse themes ------------------------------------------------------------------------------

float pulseRandom(vec2 p) {
    return fract(sin(dot(p, vec2(13.9898, 78.233))) * 43758.5453123);
}

float pulseNoise(vec2 p) {
    vec2 i = floor(p);
    vec2 f = fract(p);
    float a = pulseRandom(i);
    float b = pulseRandom(i + vec2(1.0, 0.0));
    float c = pulseRandom(i + vec2(0.0, 1.0));
    float d = pulseRandom(i + vec2(1.0, 1.0));
    vec2 u = f * f * (3.0 - 2.0 * f);
    return mix(a, b, u.x) + (c - a) * u.y * (1.0 - u.x) + (d - b) * u.x * u.y;
}

float pulseFbm(vec2 p, float t) {
    float sum = 0.0;
    float weight = 0.5;
    mat2 step2 = mat2(cos(0.5), sin(0.5), -sin(0.5), cos(0.5));
    for (int i = 0; i < 5; i++) {
        float way = mod(float(i), 2.0) > 0.5 ? 1.0 : -1.0;
        sum += weight * pulseNoise(p + way * t * 0.3);
        p = step2 * p * 2.0 + vec2(100.0);
        weight *= 0.5;
    }
    return sum;
}

vec3 pulseNebula(vec2 uv, float time, vec3 base, vec3 accent, float scale, float intensity) {
    vec2 p = centred(uv) * (6.0 * scale);
    vec2 q = vec2(pulseFbm(p, time * 0.8), pulseFbm(p + vec2(1.0, 1.0), time * 0.6));
    vec2 r = vec2(pulseFbm(p + q + vec2(1.7, 1.2), time * 0.7), pulseFbm(p + q + vec2(8.3, 2.8), time * 0.9));
    float f = pulseFbm(p + r, time);
    vec3 bright = mix(base * 1.25, accent, 0.18);
    vec3 col = mix(bright, base * 0.52, clamp(f * f * 4.0, 0.0, 1.0));
    col = mix(col, bright, clamp(length(q), 0.0, 1.0));
    col = mix(col, vec3(base.r * 0.42, base.g * 0.28, accent.b), clamp(abs(r.x), 0.0, 1.0));
    col = (f * f * f + 0.6 * f * f + 0.5 * f) * col;
    return clamp(col * 1.75 * intensity, 0.0, 1.0);
}

float pulseField(vec3 p, float time) {
    float strength = 7.0 + 0.03 * log(1e-6 + fract(sin(time) * 4373.11));
    float mag = dot(p, p);
    float accum = exp(-strength * pow(abs(mag), 2.3));
    return max(0.0, 5.0 * accum - 0.7);
}

vec3 pulseStarfield(vec2 uv, float time, vec3 base, vec3 accent, float scale, float intensity) {
    vec2 screen = centred(uv) * 2.0;
    float speed = 0.01 * cos(time * 0.02 + 3.1415926 / 4.0);
    const float form = 0.79;
    const float stepSize = 0.390;
    const float tile = 0.850;
    mat2 xz = mat2(cos(0.9), sin(0.9), -sin(0.9), cos(0.9));
    mat2 yz = mat2(cos(-0.6), sin(-0.6), -sin(-0.6), cos(-0.6));
    float axy = 0.9 + time * 0.08;
    mat2 xy = mat2(cos(axy), sin(axy), -sin(axy), cos(axy));

    vec3 dir = vec3(screen * 0.900 * scale, 1.0);
    vec3 from = vec3(1.8 * cos(0.01 * time) + 0.001 * time, 1.8 * sin(0.01 * time) + 0.001 * time, 0.003 * time);
    vec3 forward = vec3(0.0, 0.0, 1.0);
    dir.xy *= xy;
    forward.xy *= xy;
    dir.xz *= xz;
    forward.xz *= xz;
    dir.yz *= yz;
    forward.yz *= yz;
    from.xy *= -xy;
    from.xz *= xz;
    from.yz *= yz;

    float travel = (time - 3311.0) * speed;
    from += forward * travel;
    float shift = mod(travel, stepSize);
    float zOffset = -shift;
    shift /= stepSize;

    float s = 0.24;
    float s3 = s + stepSize / 2.0;
    vec3 volume = vec3(0.0);
    vec3 cloud = vec3(0.0);
    for (int r = 0; r < 5; r++) {
        vec3 p2 = abs(vec3(tile) - mod(from + (s + zOffset) * dir, vec3(tile * 2.0)));
        vec3 p3 = abs(vec3(tile) - mod(from + (s3 + zOffset) * dir, vec3(tile * 2.0)));
        float t3 = pulseField(p3, time);
        float last = 0.0;
        float a = 0.0;
        for (int i = 0; i < 14; i++) {
            p2 = abs(p2) / max(dot(p2, p2), 0.001) - form;
            float d = abs(length(p2) - last);
            a += i > 7 ? min(12.0, d) : d;
            last = length(p2);
        }
        a *= a * a;
        float fade = pow(0.560, max(0.0, float(r) - shift));
        if (r == 0) {
            fade *= 1.0 - shift;
        }
        if (r == 4) {
            fade *= shift;
        }
        float s1 = s + zOffset;
        volume += vec3(s1, s1 * s1, s1 * s1 * s1 * s1) * a * 0.003 * fade;
        cloud += vec3(1.8 * t3 * t3 * t3, 1.4 * t3 * t3, t3) * fade;
        s += stepSize;
        s3 += stepSize;
    }
    volume = mix(vec3(length(volume)), volume, 0.800);
    cloud *= 0.11;
    cloud.b *= 1.8;
    cloud.r *= 0.05;
    cloud.b = 0.5 * mix(cloud.g, cloud.b, 0.8);
    cloud.g = 0.0;
    cloud.bg = mix(cloud.gb, cloud.bg, 0.5 * (cos(time * 0.01) + 1.0));
    vec3 result = volume * 0.01 + cloud;
    result = mix(result, result * mix(base, accent, 0.38) * 2.0, 0.5);
    return clamp(result * intensity, 0.0, 1.0);
}

float webDistance(vec3 p) {
    const float diagonal = 0.70710678;
    vec3 q = abs(mod(p + vec3(cos(p.z * 0.5), cos(p.x * 0.5), cos(p.y * 0.5)), 2.0) - 1.0);
    float a = q.x + q.y + q.z - min(min(q.x, q.y), q.z) - max(max(q.x, q.y), q.z);
    q = abs(mod(vec3(p.x + p.y, p.y + p.z, p.z + p.x) * diagonal, 2.0) - 1.0);
    float b = q.x + q.y + q.z - min(min(q.x, q.y), q.z) - max(max(q.x, q.y), q.z);
    return min(a, b);
}

vec3 webNormal(vec3 p) {
    vec3 e = vec3(0.001, 0.0, 0.0);
    float o = webDistance(p);
    return normalize(o - vec3(webDistance(p - e), webDistance(p - e.zxy), webDistance(p - e.yzx)));
}

vec3 pulseCobweb(vec2 uv, float time, vec3 base, vec3 accent, float scale, float intensity) {
    float aspect = Screen.x / max(Screen.y, 1.0);
    vec2 p = uv * 2.0 - 1.0;
    vec2 motion = vec2(sin(time * 0.3) * 0.3, cos(time * 0.2) * 0.3);
    p.x *= aspect;
    motion.x *= aspect;
    vec3 origin = vec3(motion, time * 0.5);
    vec3 ray = vec3(p * scale, 1.0) / 32.0;
    vec3 trace = vec3(0.0);
    vec3 shade = vec3(0.5);
    for (int i = 0; i < 64; i++) {
        float d = webDistance(trace + origin);
        trace += d * 10.0 * ray;
        shade += d;
    }
    shade /= 64.0;
    float spec = dot(webNormal(trace + origin), shade);
    vec3 col = (shade + pow(spec, 4.0)) * (1.0 - shade * 0.01) * mix(base, accent, 0.18);
    col *= trace.z * 0.125;
    vec2 vignette = p * 0.43;
    vignette.y *= aspect;
    return clamp(col * 3.0 * max(0.0, 1.0 - length(vignette) * 0.5) * intensity, 0.0, 1.0);
}

vec3 hsv(vec3 c) {
    vec4 k = vec4(1.0, 2.0 / 3.0, 1.0 / 3.0, 3.0);
    vec3 p = abs(fract(c.xxx + k.xyz) * 6.0 - k.www);
    return c.z * mix(k.xxx, clamp(p - k.xxx, 0.0, 1.0), c.y);
}

vec3 pulsePlasma(vec2 uv, float time, vec3 base, vec3 accent, float scale, float intensity) {
    vec2 p = uv * (10.0 * scale);
    float plasma = sin(p.x + time * 0.8) + sin((p.y + time * 0.8) * 0.5) + sin((p.x + p.y + time * 0.8) * 0.5);
    vec2 c1 = p - vec2(5.0 * scale);
    plasma += sin(sqrt(c1.x * c1.x + c1.y * c1.y + 1.0) + time * 0.8);
    vec2 c2 = p - vec2(5.0 + sin(time * 0.4) * 3.0, 5.0 + cos(time * 0.56) * 3.0);
    plasma += sin(sqrt(c2.x * c2.x + c2.y * c2.y + 1.0) + time * 1.2);
    plasma *= 0.2;
    float hue = plasma + time * 0.1;
    vec3 col = hsv(vec3(hue * 0.35 + base.r * 0.25 + accent.b * 0.15, 0.7 + sin(plasma * 3.14159) * 0.3, 0.8 + plasma * 0.4));
    col = mix(col, hsv(vec3(hue, 0.8, 1.0)), 0.38);
    col += mix(base, accent, 0.3) * pow(abs(sin(plasma * 3.14159 * 2.0)), 2.0) * 0.5;
    col *= 0.8 + sin(time * 2.0 + plasma * 5.0) * 0.2;
    return clamp(col * intensity, 0.0, 1.0);
}

vec3 field(float theme, vec2 uv, float time, vec3 base, vec3 accent, float scale, float intensity) {
    if (theme < 0.5) return nebula(uv, time, intensity, base, accent);
    if (theme < 1.5) return aurora(uv, time, base, accent, scale, intensity);
    if (theme < 3.5) return ocean(uv, time, base, accent, scale, intensity);
    if (theme < 5.5) return toxin(uv, time, base, accent, scale, intensity);
    if (theme < 6.5) return thunder(uv, time, base, accent, scale, intensity);
    if (theme < 8.5) return sunset(uv, time, base, accent, scale, intensity);
    if (theme < 11.5) return hollow(uv, time, base, accent, scale, intensity);
    if (theme < 15.5) return solaris(uv, time, base, accent, scale, intensity);
    if (theme < 16.5) return fractal(uv, time, base, accent, scale, intensity);
    if (theme < 21.5) return monsoon(uv, time, base, accent, scale, intensity);
    if (theme < 22.5) return blossom(uv, time, base, accent, scale, intensity);
    if (theme < 23.5) return pulseNebula(uv, time, base, accent, scale, intensity);
    if (theme < 24.5) return pulseStarfield(uv, time, base, accent, scale, intensity);
    if (theme < 25.5) return pulseCobweb(uv, time, base, accent, scale, intensity);
    return pulsePlasma(uv, time, base, accent, scale, intensity);
}

vec2 inside(sampler2D sampler, vec2 uv) {
    vec2 half_texel = 0.5 / max(vec2(textureSize(sampler, 0)), vec2(1.0));
    return clamp(uv, half_texel, vec2(1.0) - half_texel);
}

float maskAt(vec2 uv) {
    if (Flags.z > 0.5) {
        return texture(MaskSampler, inside(MaskSampler, uv)).a * clamp(Flags.y, 0.0, 1.0);
    }
    return texture(MaskSampler, inside(MaskSampler, uv)).r * clamp(Flags.y, 0.0, 1.0);
}

void main() {
    bool marker = Flags.z > 0.5;
    vec2 sceneUv;
    vec4 scene;
    vec2 maskUv;
    vec2 maskTexel;
    if (marker) {
        // The marker texture's first row is its top, as the GUI samples it.
        vec2 pixel = Painted.xy + texCoord * Painted.zw;
        vec2 size = max(Rect.zw, vec2(1.0));
        maskUv = (pixel - Rect.xy) / size;
        maskTexel = 1.0 / size;
        sceneUv = vec2(pixel.x / Screen.x, 1.0 - pixel.y / Screen.y);
        scene = vec4(0.0);
        if (maskUv.x < 0.0 || maskUv.x > 1.0 || maskUv.y < 0.0 || maskUv.y > 1.0) {
            fragColor = vec4(0.0);
            return;
        }
    } else {
        sceneUv = inside(SceneSampler, texCoord);
        scene = texture(SceneSampler, sceneUv);
        maskUv = sceneUv;
        maskTexel = 1.0 / Screen.xy;
    }
    float mask = maskAt(maskUv);
    if (mask < 0.01) {
        fragColor = marker ? vec4(0.0) : scene;
        return;
    }
    float time = Screen.z;
    float theme = Params.w;
    vec3 base = Base.rgb;
    vec3 accent = Accent.rgb;
    vec2 uv = sceneUv;
    uv.x *= Screen.x / Screen.y;

    vec3 cosmos = mix(vec3(0.003, 0.002, 0.012), base * 0.08, 0.55)
        + field(theme, uv, time, base, accent, Theme.x, Params.y);
    float sparkle = Theme.y;
    cosmos += mix(vec3(1.0, 0.97, 1.0), accent, 0.18) * stars(uv, Screen.w, time, Params.x, 0.0, sparkle) * Theme.z * 1.25;
    cosmos += mix(base, accent, 0.45) * stars(uv, Screen.w * 1.55, time, Params.x * 0.68, 1.0, sparkle * 0.85) * Theme.z * 0.72;
    cosmos += mix(base, vec3(1.0), 0.25) * stars(uv, Screen.w * 2.35, time, Params.x * 0.42, 2.0, sparkle * 0.72) * Theme.z * 0.36;

    if (Params.z > 0.0) {
        vec2 texel = maskTexel;
        float edge = clamp((abs(maskAt(maskUv + vec2(texel.x, 0.0)) - maskAt(maskUv - vec2(texel.x, 0.0)))
            + abs(maskAt(maskUv + vec2(0.0, texel.y)) - maskAt(maskUv - vec2(0.0, texel.y)))) * 3.2, 0.0, 1.0);
        cosmos += mix(base, accent, 0.65) * edge * Params.z;
    }
    cosmos = clamp(cosmos, 0.0, 1.0);

    if (theme >= 23.5) {
        vec3 effect = clamp(cosmos * max(0.0, Theme.w), 0.0, 1.0);
        if (marker) {
            fragColor = vec4(effect, mask);
            return;
        }
        if (Flags.x > 0.5) {
            fragColor = vec4(mix(scene.rgb, effect, clamp(mask * min(Theme.w, 1.0), 0.0, 1.0)), 1.0);
        } else {
            vec3 drawn = texture(SceneAfterSampler, inside(SceneAfterSampler, texCoord)).rgb;
            fragColor = vec4(mix(scene.rgb, clamp(drawn + effect, 0.0, 1.0), mask), 1.0);
        }
        return;
    }
    fragColor = marker ? vec4(cosmos, mask) : vec4(mix(scene.rgb, cosmos, mask), 1.0);
}
