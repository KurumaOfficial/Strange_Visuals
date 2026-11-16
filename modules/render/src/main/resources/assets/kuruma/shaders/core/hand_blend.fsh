#version 330

// Combines two hand effects drawn on their own into the hand. Values: amount of the second,
// strength of the first, strength of the second; Flags: the blend mode (0 mix, 1 add, 2 multiply,
// 3 screen, 4 overlay, 5 difference).

uniform sampler2D FirstSampler;
uniform sampler2D SecondSampler;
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

vec3 combine(vec3 a, vec3 b, int mode) {
    if (mode == 1) {
        return min(a + b, vec3(1.0));
    }
    if (mode == 2) {
        return a * b;
    }
    if (mode == 3) {
        return 1.0 - (1.0 - a) * (1.0 - b);
    }
    if (mode == 4) {
        return mix(2.0 * a * b, 1.0 - 2.0 * (1.0 - a) * (1.0 - b), step(0.5, a));
    }
    if (mode == 5) {
        return abs(a - b);
    }
    return b;
}

void main() {
    float coverage = handCoverage(texCoord);
    if (coverage < 0.01) {
        discard;
    }
    vec3 first = texture(FirstSampler, texCoord).rgb * Values.y;
    vec3 second = texture(SecondSampler, texCoord).rgb * Values.z;
    int mode = Flags;
    vec3 blended = mode >= 0 && mode <= 5 ? mix(first, combine(first, second, mode), Values.x) : first;
    fragColor = vec4(blended, coverage);
}
