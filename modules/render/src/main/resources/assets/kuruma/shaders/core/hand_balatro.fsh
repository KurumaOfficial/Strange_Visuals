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

// The swirling, pixelated paint of the card game's backdrop. Colors[0..2]: the paints; Colors[3]:
// red is contrast (times ten), green is lighting. Time is already scaled.
vec4 swirl(vec2 size, vec2 pixel, float contrast, float lighting) {
    float diagonal = length(size);
    float block = diagonal / 745.0;
    vec2 p = (floor(pixel / block) * block - 0.5 * size) / diagonal;
    float radius = length(p);
    // A fixed twist (the paint does not spin by itself): the angle turns more towards the edge.
    // The offset by the middle and back is kept: the folds below magnify any rounding.
    float angle = atan(p.y, p.x) + (-0.4 + 302.2) - 20.0 * (0.25 * radius + (1.0 - 0.25));
    vec2 middle = (size / diagonal) / 2.0;
    p = (vec2(radius * cos(angle) + middle.x, radius * sin(angle) + middle.y) - middle) * 30.0;
    float flow = Time * 7.0;
    vec2 q = vec2(p.x + p.y);
    for (int fold = 0; fold < 5; fold++) {
        q += sin(max(p.x, p.y)) + p;
        p += 0.5 * vec2(cos(5.1123314 + 0.353 * q.y + flow * 0.131121), sin(q.x - 0.113 * flow));
        p -= cos(p.x + p.y) - sin(p.x * 0.711 - p.y);
    }
    float sharpness = 0.25 * contrast + 0.5 * 0.25 + 1.2;
    float paint = min(2.0, max(0.0, length(p) * 0.035 * sharpness));
    float first = max(0.0, 1.0 - sharpness * abs(1.0 - paint));
    float second = max(0.0, 1.0 - sharpness * abs(paint));
    float third = 1.0 - min(1.0, first + second);
    float light = (lighting - 0.2) * max(first * 5.0 - 4.0, 0.0) + lighting * max(second * 5.0 - 4.0, 0.0);
    vec4 base = vec4(Colors[0].rgb, 1.0);
    vec4 painted = base * first + vec4(Colors[1].rgb, 1.0) * second + vec4(third * Colors[2].rgb, third);
    float wash = 0.3 / contrast;
    return wash * base + (1.0 - wash) * painted + light;
}

void main() {
    float coverage = handCoverage(texCoord);
    if (coverage < 0.01) {
        discard;
    }
    vec4 paint = swirl(Resolution, texCoord * Resolution, Colors[3].r * 10.0, Colors[3].g);
    vec3 scene = texture(SceneSampler, texCoord).rgb;
    fragColor = vec4(mix(scene, paint.rgb, 0.85), coverage);
}
