#version 330

// Death effects painted over the finished world, one camera ray per pixel:
//  - a gateway: a glowing core, a sphere shell with a turning grid, threads and sparks, and a
//    shock ring running out from it;
//  - a funnel: a swirling wall marched in 26 steps between ground and top, with a bright throat,
//    and a ring spreading on the ground.
// Light is only added where the ray reaches the effect before the depth buffer's surface.

uniform sampler2D SceneColor;
uniform sampler2D SceneDepth;
layout(std140) uniform Lens {
    mat4 Unproject;      // inverse of projection x view
    vec4 Frame;          // width, height, seconds, count
    vec4 Tint;           // rgb
    // Per effect two rows: camera-relative centre and size; then progress 0..1,
    // 0 gateway / 1 funnel, funnel height and an unused slot.
    vec4 Event[8];
};

in vec2 texCoord;
out vec4 fragColor;

const float PI = 3.14159265;
const vec3 HASH_KEY = vec3(127.1, 311.7, 74.7);
const float HASH_SCALE = 43758.5453;
const vec2 CELL_KEY = vec2(443.8975, 397.2973);
const float CELL_SHIFT = 19.19;
const int FUNNEL_STEPS = 26;
const float GRID_MERIDIANS = 14.0;
const float GRID_PARALLELS = 9.0;

// Hash of a lattice point, from the sine of its dot product with a fixed key.
float latticeHash(vec3 corner) {
    return fract(HASH_SCALE * sin(dot(corner, HASH_KEY)));
}

float cellHash(vec2 cell) {
    vec2 folded = fract(cell * CELL_KEY);
    folded += dot(folded, folded + CELL_SHIFT);
    return fract(folded.x * folded.y);
}

vec3 hermite(vec3 t) {
    return t * t * (3.0 - 2.0 * t);
}

// Trilinear value noise: the eight corners of the cell, blended along x, then y, then z.
float latticeNoise(vec3 at) {
    vec3 cell = floor(at);
    vec3 w = hermite(fract(at));
    float corners[8];
    for (int i = 0; i < 8; i++) {
        corners[i] = latticeHash(cell + vec3(float(i & 1), float((i >> 1) & 1), float((i >> 2) & 1)));
    }
    float nearY0 = mix(corners[0], corners[1], w.x);
    float nearY1 = mix(corners[2], corners[3], w.x);
    float farY0 = mix(corners[4], corners[5], w.x);
    float farY1 = mix(corners[6], corners[7], w.x);
    return mix(mix(nearY0, nearY1, w.y), mix(farY0, farY1, w.y), w.z);
}

float cellNoise(vec2 at) {
    vec2 cell = floor(at);
    vec2 w = fract(at);
    w = w * w * (3.0 - 2.0 * w);
    float bottom = mix(cellHash(cell), cellHash(cell + vec2(1.0, 0.0)), w.x);
    float top = mix(cellHash(cell + vec2(0.0, 1.0)), cellHash(cell + vec2(1.0, 1.0)), w.x);
    return mix(bottom, top, w.y);
}

// Three octaves, each twice and a bit as fine and half as strong.
float octaves2(vec2 at) {
    vec2 second = at * 2.07;
    vec2 third = second * 2.07;
    return 0.5 * cellNoise(at) + 0.25 * cellNoise(second) + 0.125 * cellNoise(third);
}

float octaves3(vec3 at) {
    vec3 second = at * 2.11;
    vec3 third = second * 2.11;
    return 0.5 * latticeNoise(at) + 0.25 * latticeNoise(second) + 0.125 * latticeNoise(third);
}

// exp(-(offset / width)^2 * sharpness): a soft band round zero.
float bell(float offset, float width, float sharpness) {
    return exp(-pow(offset / width, 2.0) * sharpness);
}

// In over [0, rise] of the life, out over its last 38 %.
float lifeCurve(float progress, float rise) {
    float fadeIn = smoothstep(0.0, rise, progress);
    float fadeOut = 1.0 - smoothstep(0.62, 1.0, progress);
    return fadeIn * fadeOut;
}

// How far along the ray its closest point to the centre lies, the squared and the plain miss distance.
vec3 closest(vec3 dir, vec3 centre) {
    float along = dot(dir, centre);
    float missSquared = max(dot(centre, centre) - along * along, 0.0);
    return vec3(along, missSquared, sqrt(missSquared));
}

// The shell's light at the point the ray enters the sphere.
// How close a coordinate wrapped to 0..1 is to a grid line, sharpening from {@code from}.
float gridLine(float wrapped, float from) {
    return smoothstep(from, 1.0, max(wrapped, 1.0 - wrapped));
}

vec3 shell(vec3 normal, vec3 dir, float seconds, vec3 tint) {
    float spin = seconds * 0.45;
    float cosSpin = cos(spin);
    float sinSpin = sin(spin);
    vec3 turned = normal;
    turned.x = normal.x * cosSpin - normal.z * sinSpin;
    turned.z = normal.x * sinSpin + normal.z * cosSpin;
    float edge = pow(1.0 - abs(dot(normal, dir)), 3.2);
    float sparks = smoothstep(0.88, 1.0, octaves3(turned * 11.0 - vec3(0.0, seconds * 1.6, 0.0)));
    float threads = smoothstep(0.52, 0.86, octaves3(turned * 3.4 + vec3(0.0, seconds * 0.7, 0.0)));
    float longitude = atan(turned.z, turned.x) * (GRID_MERIDIANS / (2.0 * PI)) + seconds * 0.05;
    float latitude = asin(clamp(turned.y, -1.0, 1.0)) * (GRID_PARALLELS / PI);
    float lines = max(gridLine(fract(longitude), 0.90), gridLine(fract(latitude), 0.93));
    vec3 colored = tint * (lines * 0.9 + threads * 0.55 + edge * 1.1);
    return colored + vec3(1.0) * (sparks * 0.5 + edge * edge * 0.35);
}

vec3 gateway(vec3 dir, float away, vec3 centre, float size, float progress, float seconds, vec3 tint) {
    float alive = lifeCurve(progress, 0.10);
    if (alive <= 0.002) {
        return vec3(0.0);
    }
    float pulse = 0.94 + 0.06 * sin(seconds * 3.1);
    float radius = size * (0.35 + 0.65 * smoothstep(0.0, 0.32, progress)) * pulse;
    vec3 hit = closest(dir, centre);
    if (hit.x <= 0.0) {
        return vec3(0.0);
    }
    float unblocked = step(hit.x - radius, away);
    if (unblocked <= 0.0 && hit.z > radius * 3.0) {
        return vec3(0.0);
    }
    float core = bell(hit.z, max(radius, 0.001), 2.6);
    vec3 light = (tint * core * 0.5 * alive + vec3(1.0) * pow(core, 6.0) * (1.2 - 0.7 * progress) * alive) * unblocked;
    if (hit.z < radius && unblocked > 0.0) {
        float entry = hit.x - sqrt(max(radius * radius - hit.y, 0.0));
        if (entry > 0.0 && entry < away) {
            light += shell(normalize(dir * entry - centre), dir, seconds, tint) * alive;
        }
    }
    float wave = bell(hit.z - radius * (1.0 + 2.6 * progress), radius * 0.14, 1.0);
    return light + tint * wave * (1.0 - progress) * 0.9 * alive * step(hit.x, away);
}

// The stretch of the ray inside a cylinder round the funnel, cut to its height and the scene.
bool funnelSpan(vec3 dir, float away, vec3 centre, float bound, float tall, out vec2 span) {
    float a = dot(dir.xz, dir.xz);
    if (a < 1.0e-8) {
        return false;
    }
    float b = -dot(dir.xz, centre.xz);
    float discriminant = b * b - a * (dot(centre.xz, centre.xz) - bound * bound);
    if (discriminant <= 0.0) {
        return false;
    }
    float root = sqrt(discriminant);
    span = vec2((-b - root) / a, (-b + root) / a);
    if (span.y <= 0.0) {
        return false;
    }
    span.x = max(span.x, 0.05);
    if (abs(dir.y) > 1.0e-5) {
        vec2 planes = vec2(centre.y - 0.0, centre.y + tall) / dir.y;
        span = vec2(max(span.x, min(planes.x, planes.y)), min(span.y, max(planes.x, planes.y)));
    } else if (centre.y > 0.0 || centre.y + tall < 0.0) {
        return false;
    }
    span.y = min(span.y, away);
    return span.y > span.x;
}

// The funnel's colour and density at a point {@code rel} from its axis and {@code up} above its foot.
vec4 funnelSample(vec2 rel, float up, float tall, float top, float wide, float seconds, vec3 tint) {
    float h = up / max(tall, 0.001);
    float foot = smoothstep(0.0, tall * 0.05, up);
    float lip = 1.0 - smoothstep(top - tall * 0.12, top, up);
    float r = length(rel) / max(wide * mix(0.10, 1.0, pow(h, 1.35)), 1.0e-4);
    float swirl = octaves2(vec2(atan(rel.y, rel.x) * 1.7 + h * 5.5 - seconds * 2.4, h * 4.2 - seconds * 1.1));
    float bands = smoothstep(0.30, 0.78, swirl);
    float throat = exp(-r * r * 5.5) * lip * foot * (0.5 + 0.5 * sin(seconds * 3.0 + h * 9.0));
    float wall = bell(r - 0.78, 0.30, 1.0) * (1.0 - smoothstep(1.35, 1.95, r));
    vec3 shade = tint * (0.55 + 0.45 * bands) + vec3(1.0) * throat * 0.6;
    return vec4(shade, wall * bands * lip * foot * 0.55 + throat * 0.5);
}

vec3 funnel(vec3 dir, float away, vec3 centre, float size, float progress, float tall, float seconds, vec3 tint) {
    float alive = lifeCurve(progress, 0.08);
    if (alive <= 0.002) {
        return vec3(0.0);
    }
    float wide = size * 1.15;
    vec2 span;
    if (!funnelSpan(dir, away, centre, wide * 2.1, tall, span)) {
        return vec3(0.0);
    }
    float top = tall * (0.15 + 0.85 * smoothstep(0.0, 0.30, progress));
    float stride = (span.y - span.x) / float(FUNNEL_STEPS);
    float jitter = cellHash(gl_FragCoord.xy + vec2(seconds)) * stride;
    vec4 gathered = vec4(0.0);
    for (int i = 0; i < FUNNEL_STEPS && gathered.w <= 0.98; i++) {
        float t = span.x + stride * float(i) + jitter;
        if (t > span.y) {
            break;
        }
        vec3 at = dir * t;
        float up = at.y - centre.y;
        if (up >= 0.0 && up <= top) {
            vec4 probe = funnelSample(at.xz - centre.xz, up, tall, top, wide, seconds, tint);
            float take = probe.w * stride * 2.4 * alive;
            gathered += vec4(probe.rgb * take * (1.0 - gathered.w), take);
        }
    }
    vec3 hit = closest(dir, centre);
    float ring = bell(hit.z - wide * (0.6 + 2.4 * progress), wide * 0.16, 1.0) * (1.0 - progress);
    return gathered.rgb + tint * ring * 0.5 * alive * step(hit.x, away) * step(0.0, hit.x);
}

void main() {
    float depth = texture(SceneDepth, texCoord).r;
    vec4 clip = vec4(texCoord * 2.0 - 1.0, min(depth, 0.99999) * 2.0 - 1.0, 1.0);
    vec4 world = Unproject * clip;
    vec3 surface = world.xyz / world.w;
    float away = length(surface);
    vec3 dir = surface / max(away, 0.0001);
    away = depth > 0.99999 ? 4096.0 : away;
    vec3 color = texture(SceneColor, texCoord).rgb;
    int count = int(Frame.w + 0.5);
    for (int i = 0; i < count && i < 4; i++) {
        vec4 spot = Event[2 * i];
        vec4 phase = Event[2 * i + 1];
        if (spot.w > 0.0 && phase.x < 1.0) {
            color += phase.y < 0.5
                ? gateway(dir, away, spot.xyz, spot.w, phase.x, Frame.z, Tint.rgb)
                : funnel(dir, away, spot.xyz, spot.w, phase.x, phase.z, Frame.z, Tint.rgb);
        }
    }
    fragColor = vec4(color, 1.0);
}
