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

// Bright swirling smoke lines: the plane is folded by nine cosine passes and lit where a moving
// diagonal crosses it. Colors[0]: smoke colour; Values.x: intensity. Time is already scaled.
void main() {
    float coverage = handCoverage(texCoord);
    if (coverage < 0.01) {
        discard;
    }
    vec2 p = (texCoord * 2.0 - 1.0) * Resolution.y / min(Resolution.x, Resolution.y);
    for (float pass = 1.0; pass < 10.0; pass++) {
        p.x += 0.6 / pass * cos(pass * 2.5 * p.y + Time);
        p.y += 0.6 / pass * cos(pass * 1.5 * p.x + Time);
    }
    float glow = 0.1 / abs(sin(Time - p.y - p.x));
    vec3 smoke = Colors[0].rgb * glow * Values.x;
    vec3 scene = texture(SceneSampler, texCoord).rgb;
    fragColor = vec4(mix(scene, smoke, 0.85), coverage);
}
