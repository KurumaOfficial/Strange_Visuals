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

const mat2 DIAGONALS = mat2(1.0, 1.0, 1.0, -1.0);

float foldedRadius(vec2 uv) {
    float span = length(Resolution);
    vec2 cells = 745.0 * Resolution / span;
    vec2 center = (floor(uv * cells) - 0.5 * cells) / 745.0;
    float twist = 286.8 - 5.0 * length(center);
    vec2 basis = vec2(cos(twist), sin(twist));
    mat2 turn = mat2(basis, vec2(-basis.y, basis.x));
    vec2 folds = DIAGONALS * (30.0 * (turn * center));
    vec2 travel = vec2(2.0 * folds.x, 0.0);
    vec2 clock = Time * vec2(0.917847, -0.791);
    for (int layer = 0; layer < 5; ++layer) {
        float ridge = 0.5 * (folds.x + abs(folds.y));
        travel += folds + vec2(2.0 * sin(ridge), 0.0);
        vec2 phase = 0.5 * DIAGONALS * travel;
        vec2 drift = vec2(cos(clock.x + 5.1123314 + phase.y * 0.353), sin(clock.y + phase.x));
        folds += 0.5 * DIAGONALS * drift;
        float slope = dot(folds, vec2(-0.1445, 0.8555));
        folds.x += 2.0 * (sin(slope) - cos(folds.x));
    }
    return length(folds) * inversesqrt(2.0);
}

vec3 palette(float radius) {
    float contrast = 10.0 * Colors[3].r;
    float edge = 1.325 + 0.25 * contrast;
    float band = min(radius * (0.035 * edge), 2.0);
    vec2 inks = max(vec2(0.0), vec2(1.0) - edge * abs(vec2(band - 1.0, band)));
    vec3 ink = Colors[2].rgb * max(0.0, 1.0 - inks.x - inks.y);
    ink += Colors[0].rgb * inks.x + Colors[1].rgb * inks.y;
    float light = dot(max(5.0 * inks - 4.0, vec2(0.0)), Colors[3].gg - vec2(0.2, 0.0));
    return mix(ink, Colors[0].rgb, 0.3 / contrast) + light;
}

void main() {
    float coverage = handCoverage(texCoord);
    if (coverage < 0.01) {
        discard;
    }
    vec3 scene = texture(SceneSampler, texCoord).rgb;
    fragColor = vec4(mix(scene, palette(foldedRadius(texCoord)), 0.85), coverage);
}
