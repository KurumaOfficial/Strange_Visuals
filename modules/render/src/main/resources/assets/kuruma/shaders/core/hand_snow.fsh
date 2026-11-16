#version 330

// Kuruma hand effect: drawn over the whole screen after the first-person hand, kept to the hand by
// the depth buffer, which then holds the hand alone (vanilla clears it before drawing the hand).

uniform sampler2D SceneSampler;
uniform sampler2D DepthSampler;

layout(std140) uniform HandEffect {
    vec4 Colors[4];
    vec4 Values;
    vec4 Values2;
    vec2 Resolution;
    float Time;
    int Flags;
};

in vec2 texCoord;
out vec4 fragColor;

// 1 over the hand and one texel around it, 0 elsewhere: the nearest depth of the 3x3 block
// around the pixel, eased between 0.98 and 0.99.
float handCoverage(vec2 at) {
    vec2 texel = 1.0 / vec2(textureSize(DepthSampler, 0));
    float nearest = 1.0;
    for (int row = -1; row <= 1; row++) {
        for (int column = -1; column <= 1; column++) {
            nearest = min(nearest, texture(DepthSampler, at + vec2(column, row) * texel).r);
        }
    }
    // Eased from 1 at depth 0.98 to 0 at 0.99, spelled out because smoothstep with falling edges is
    // undefined in GLSL.
    float t = clamp((nearest - 0.99) / (0.98 - 0.99), 0.0, 1.0);
    return t * t * (3.0 - 2.0 * t);
}

// The hand's own pixels are closer than 0.99; the cleared background is further than 0.99 (a depth
// of exactly 0.99 is neither, as the effects were tuned).
bool onHand(float depth) {
    return depth < 0.99;
}

bool offHand(float depth) {
    return depth > 0.99;
}

// Snowflakes falling through a small box in front of a fixed camera, seen through the hand.
// Colors[0]: snow colour; Values: intensity, fall speed.

const int FLAKES = 500;
const vec3 BOX = vec3(2.5, 3.0, 2.5);

float noise(float seed) {
    return fract(sin(seed) * 753.5453123);
}

float between(float low, float high, float seed) {
    return low + (high - low) * noise(seed);
}

vec2 turn(vec2 v, float angle) {
    return vec2(v.x * cos(angle) - v.y * sin(angle), v.x * sin(angle) + v.y * cos(angle));
}

float signedPow(float x, float power) {
    return sign(x) * pow(abs(x), power);
}

vec3 flakeAt(int index, float time) {
    float id = float(index);
    float speed = between(0.8, 2.0, id * 348.0 + 173.0) * Values.y;
    float y = mod(-(time + 15.0 * noise(id * 1613.0 + 1354.0)) * speed, BOX.y * 2.0) - BOX.y;
    float x = between(-BOX.x, BOX.x, id * 743.0 + 514.0) + y * 0.25;
    float z = between(-BOX.z, BOX.z, id * 284.0 + 483.0) + y * 0.05;
    float sway = between(0.015, 0.035, id * 842.0 + 951.0);
    float frequency = between(3.0, 8.0, id * 348.0 + 173.0);
    float split = noise(id * 235.0 + 934.0);
    x += sway * sin(time * frequency) * split;
    z += sway * sin(time * frequency) * sqrt(1.0 - split * split);
    return vec3(x, y, z);
}

// How bright a flake looks along the ray: a six-armed star close up, a soft disc further away.
float flakeLight(float alignment, float distance, vec3 flake, vec3 ray, vec3 eye, int index) {
    float spread = -log(1.0 - alignment);
    if (distance < 1.5) {
        vec3 offset = (flake - eye) - dot(flake - eye, ray) * ray;
        vec3 across = vec3(1.0, 0.0, 0.0);
        across.xy = turn(across.xy, 2.0 * float(index) * 152.5 + Time * 0.4);
        across = normalize(across - dot(across, ray) * ray);
        vec3 up = cross(ray, across);
        float arm = 1.0 + signedPow(sin(atan(dot(offset, across), dot(offset, up)) * 6.0), 1.5);
        spread += 1.3 * arm * pow(smoothstep(1.6, 0.1, distance), 2.0);
    }
    float width = 1.5 - 0.9 / pow(distance + 1.0, 0.3);
    float middle = 10.0 / pow(distance + 0.1, 0.3);
    float shape = smoothstep(middle - width * 0.5, middle + width * 0.5, spread);
    float rim = 1.0 - pow(abs(1.0 - 2.0 * shape), 2.0);
    float falloff = 1.3 / pow(distance + 0.8, 2.5);
    if (spread < 8.0) {
        shape += 32.0 * pow(falloff, 1.5) * max(0.0, distance - 2.0) * rim
            * (0.5 + 0.5 * sin(spread * 230.0 / (3.8 + distance) - middle * 90.0));
    }
    return shape * falloff;
}

vec3 snowAlong(vec3 ray, vec3 eye) {
    vec3 total = vec3(0.0);
    vec3 brightest = vec3(0.0);
    for (int index = 0; index < FLAKES; index++) {
        vec3 flake = flakeAt(index, Time);
        float alignment = max(0.0, dot(ray, normalize(flake - eye)));
        if (alignment <= 0.996) {
            continue;
        }
        float fromEye = distance(eye, flake);
        float apparent = max(5.2 * pow(length(flake) / fromEye, 1.7), 0.32);
        float light = flakeLight(alignment, apparent, flake, ray, eye, index);
        light *= clamp(exp(-pow(0.08 * fromEye, 2.0)), 0.0, 1.0);
        light *= smoothstep(-BOX.y, -BOX.y * 0.75, flake.y);
        light *= smoothstep(BOX.y, BOX.y * 0.75, flake.y);
        vec3 tinted = clamp(normalize(mix(Colors[0].rgb, vec3(1.0), 0.55 * light)) * light, 0.0, 1.0);
        total += tinted;
        brightest = max(brightest, tinted);
    }
    return mix(total, brightest, 0.7);
}

void main() {
    float coverage = handCoverage(texCoord);
    if (coverage < 0.01) {
        discard;
    }
    vec2 screen = texCoord * 2.0 - 1.0;
    screen.x *= Resolution.x / Resolution.y;
    // Camera looking down -z from z = 3.5 with a narrow field (focal length 3.8).
    vec3 ray = normalize(vec3(-screen.x, screen.y, -3.8));
    vec3 snow = snowAlong(ray, vec3(0.0, 0.0, 3.5)) * Values.x * 1.8;
    fragColor = vec4(texture(SceneSampler, texCoord).rgb + snow, coverage);
}
