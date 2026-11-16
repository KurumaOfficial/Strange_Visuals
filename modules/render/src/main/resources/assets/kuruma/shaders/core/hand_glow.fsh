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

// A glowing outline: hand pixels near the edge light up, and the texel ring just outside the hand
// takes a faint glow. Colors[0]: glow colour; Values: radius (strength), power, spread in texels;
// Flags bit 0: fill the hand with the glow colour too.
void main() {
    float coverage = handCoverage(texCoord);
    if (coverage < 0.01) {
        discard;
    }
    vec2 texel = 1.0 / vec2(textureSize(DepthSampler, 0));
    float depth = texture(DepthSampler, texCoord).r;
    bool inside = onHand(depth);
    bool outside = offHand(depth);
    int spread = int(Values.z);
    float edge = 0.0;
    float halo = 0.0;
    for (int row = -spread; row <= spread; row++) {
        for (int column = -spread; column <= spread; column++) {
            if (row == 0 && column == 0) {
                continue;
            }
            float neighbour = texture(DepthSampler, texCoord + vec2(column, row) * texel).r;
            float distance = length(vec2(column, row));
            if (inside && offHand(neighbour)) {
                edge += 1.0 / (distance + 0.1);
            }
            if (outside && onHand(neighbour)) {
                halo += pow(1.0 - distance / float(spread), 2.5) * 0.2;
            }
        }
    }
    edge = clamp(edge * 0.15, 0.0, 1.0);
    halo = clamp(halo, 0.0, 1.0);
    float pulse = 0.9 + 0.1 * sin(Time * 2.0);
    vec3 glow = Colors[0].rgb;
    if (outside && halo > 0.01) {
        fragColor = vec4(glow * halo * Values.y * pulse * Values.x * 10.0, halo * 0.8);
        return;
    }
    vec3 scene = texture(SceneSampler, texCoord).rgb;
    vec3 lit;
    if ((Flags & 1) != 0) {
        lit = mix(scene, glow * Values.x * 10.0 + glow * edge * Values.y * pulse * 2.5, 0.75);
    } else {
        lit = scene + glow * edge * Values.y * pulse * Values.x * 25.0;
    }
    fragColor = vec4(lit, coverage);
}
