#version 330

// Soap bubbles painted over the finished world. For each bubble the camera ray is intersected
// with its sphere; the film's wobbling normal bends the ray in through water and out again, and
// what the world shows along the bent ray is seen through it, under a thin-film sheen and two
// highlights. A bubble behind the depth buffer's surface is left out.

uniform sampler2D SceneColor;
uniform sampler2D SceneDepth;
layout(std140) uniform Lens {
    mat4 Unproject;      // inverse of projection x view
    mat4 Project;        // projection x view
    vec4 Frame;          // width, height, seconds, count
    vec4 Tint;           // rgb
    // Per bubble two rows: camera-relative centre and radius; then strength, bend, age 0..1, unused.
    vec4 Event[16];
};

in vec2 texCoord;
out vec4 fragColor;

const vec3 HASH_KEY = vec3(127.1, 311.7, 74.7);
const float HASH_SCALE = 43758.5453;
const float WATER = 1.34;
const vec3 KEY_LIGHT = vec3(-0.4, 0.75, -0.5);
const vec3 FILL_LIGHT = vec3(0.6, 0.3, 0.6);

float latticeHash(vec3 corner) {
    return fract(HASH_SCALE * sin(dot(corner, HASH_KEY)));
}

// Trilinear value noise over the eight corners of the cell.
float latticeNoise(vec3 at) {
    vec3 cell = floor(at);
    vec3 w = fract(at);
    w = w * w * (3.0 - 2.0 * w);
    float corners[8];
    for (int i = 0; i < 8; i++) {
        corners[i] = latticeHash(cell + vec3(float(i & 1), float((i >> 1) & 1), float((i >> 2) & 1)));
    }
    float lowY = mix(mix(corners[0], corners[1], w.x), mix(corners[2], corners[3], w.x), w.y);
    float highY = mix(mix(corners[4], corners[5], w.x), mix(corners[6], corners[7], w.x), w.y);
    return mix(lowY, highY, w.z);
}

// The film's normal at the sphere point with normal {@code n}, shaken by slow noise.
vec3 filmNormal(vec3 n, float seconds) {
    float wx = latticeNoise(n * 3.1 + vec3(0.0, seconds * 0.55, 0.0));
    float wy = latticeNoise(n * 3.4 + vec3(seconds * 0.45, 0.0, 2.7));
    float wz = latticeNoise(n * 2.9 + vec3(5.1, 0.0, seconds * 0.5));
    return normalize(n + (vec3(wx, wy, wz) - 0.5) * 0.22);
}

// Where the ray, bent in and out of the bubble, meets the world: a point on screen.
vec2 throughBubble(vec3 dir, vec3 hit, vec3 centre, vec3 normal, float bend, float entry, float away) {
    vec3 inside = refract(dir, normal, 1.0 / WATER);
    vec3 leaving = hit + inside * max(-2.0 * dot(inside, hit - centre), 0.001);
    vec3 outNormal = -normalize(leaving - centre);
    vec3 bent = refract(inside, outNormal, WATER);
    bent = dot(bent, bent) < 0.0001 ? reflect(inside, outNormal) : bent;
    bent = normalize(mix(dir, bent, clamp(bend * 26.0, 0.0, 1.0)));
    float reach = max(1.0, min(away, 48.0) - entry) * (1.0 + entry * 0.45);
    vec4 landed = Project * vec4(leaving + bent * reach, 1.0);
    return landed.w > 0.0001 ? landed.xy / landed.w * 0.5 + 0.5 : texCoord;
}

vec3 bubble(vec3 color, vec3 dir, float away, vec4 spot, vec4 phase, float seconds) {
    vec3 centre = spot.xyz;
    float radius = spot.w;
    float strength = phase.x;
    float along = dot(dir, centre);
    float discriminant = along * along - (dot(centre, centre) - radius * radius);
    if (discriminant <= 0.0) {
        return color;
    }
    float half_ = sqrt(discriminant);
    if (along + half_ <= 0.0 || along - half_ >= away) {
        return color;
    }
    float entry = max(along - half_, 0.0);
    vec3 hit = dir * entry;
    vec3 normal = filmNormal(normalize(hit - centre), seconds);

    float facing = clamp(abs(dot(normal, dir)), 0.0, 1.0);
    float edge = pow(1.0 - facing, 2.4);
    float crawl = latticeNoise(normal * 2.2 + vec3(seconds * 0.25, seconds * 0.18, 0.0)) * 0.5;
    float thickness = (0.55 + normal.y * 0.28 + phase.z * 0.5 + crawl) / max(0.22, facing);
    vec3 sheen = Tint.rgb * (0.7 + 0.6 * (0.55 + 0.45 * cos(6.2831853 * thickness)));

    vec2 seen = throughBubble(dir, hit, centre, normal, phase.y, entry, away);
    vec3 behind = texture(SceneColor, clamp(seen, vec2(0.002), vec2(0.998))).rgb;
    vec3 wall = mix(behind, behind * 0.92 + sheen * 0.4, clamp(0.1 + edge, 0.0, 1.0));

    vec3 mirrored = reflect(dir, normal);
    float key = pow(max(dot(mirrored, normalize(KEY_LIGHT)), 0.0), 90.0);
    float fill = pow(max(dot(mirrored, normalize(FILL_LIGHT)), 0.0), 40.0) * 0.35;

    vec3 result = mix(color, wall, strength * (0.62 + edge * 0.38));
    result += sheen * edge * strength * 0.35;
    result += Tint.rgb * edge * strength * 0.25;
    return result + vec3(1.0) * (key + fill) * strength;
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
    for (int i = 0; i < count && i < 8; i++) {
        vec4 spot = Event[2 * i];
        vec4 phase = Event[2 * i + 1];
        if (spot.w > 0.0 && phase.x > 0.003) {
            color = bubble(color, dir, away, spot, phase, Frame.z);
        }
    }
    fragColor = vec4(color, 1.0);
}
