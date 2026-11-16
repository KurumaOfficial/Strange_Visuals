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

// Liquid glass: the hand shows the scene blurred and lifted, with bright edges and a slow shimmer.
// Values: blur size, quality (steps along each direction), directions, refraction; Values2:
// brightness, background blur. Flags: 1 chromatic aberration, 2 wobble, 4 the hand itself is
// hidden (the scene is the view without the hand, softened by the background blur instead).

const float HALF_TURN = 3.14159265;
const float TURN = 6.28318530718;

// Samples along evenly spaced diameters; the loops step in floats, so the sample count follows
// float rounding exactly as written.
vec3 diameterBlur(vec2 at, float directions, float steps, float size) {
    vec2 reach = (size / Resolution.y) / Resolution;
    vec4 sum = texture(SceneSampler, at);
    float count = 1.0;
    for (float turn = 0.0; turn < HALF_TURN; turn += HALF_TURN / directions) {
        for (float along = 1.0 / steps; along <= 1.0; along += 1.0 / steps) {
            sum += texture(SceneSampler, at + vec2(cos(turn), sin(turn)) * reach * along);
            count += 1.0;
        }
    }
    return (sum / count).rgb;
}

// A soft matte blur: sixteen rays of five steps, averaged over the nominal 81 samples.
vec3 matteBlur(vec2 at, float size) {
    vec2 reach = size / Resolution;
    vec4 sum = texture(SceneSampler, at);
    for (float turn = 0.0; turn < TURN; turn += TURN / 16.0) {
        for (float along = 0.2; along <= 1.0; along += 0.2) {
            sum += texture(SceneSampler, at + vec2(cos(turn), sin(turn)) * reach * along);
        }
    }
    return (sum / 81.0).rgb;
}

vec2 wobble(vec2 at, float strength) {
    vec2 fromCentre = at - vec2(0.5);
    vec2 ripple = fromCentre * sin(length(fromCentre) * 15.0 - Time * 3.0) * 0.005 * strength;
    return vec2(sin(at.y * 10.0 + Time * 2.0), cos(at.x * 8.0 - Time * 1.5)) * 0.01 * strength + ripple;
}

void main() {
    float coverage = handCoverage(texCoord);
    if (coverage < 0.01) {
        discard;
    }
    float depth = texture(DepthSampler, texCoord).r;
    bool inside = onHand(depth);
    vec2 at = texCoord;
    if ((Flags & 2) != 0) {
        at += wobble(texCoord, Values.w);
    }
    vec3 behind = texture(SceneSampler, at).rgb;
    vec3 glass = behind;
    if (inside) {
        if ((Flags & 4) != 0) {
            glass = Values2.y > 0.1 ? matteBlur(texCoord, Values2.y) : texture(SceneSampler, texCoord).rgb;
        } else {
            glass = diameterBlur(at, Values.z, Values.y, Values.x);
            if ((Flags & 1) != 0) {
                float shift = 0.003 * Values.w;
                glass.r = diameterBlur(at + vec2(shift, 0.0), Values.z, Values.y, Values.x * 0.5).r;
                glass.b = diameterBlur(at - vec2(shift, 0.0), Values.z, Values.y, Values.x * 0.5).b;
            }
        }
        glass *= Values2.x;
    }
    vec2 texel = 1.0 / vec2(textureSize(DepthSampler, 0));
    float edge = 0.0;
    for (int row = -1; row <= 1; row++) {
        for (int column = -1; column <= 1; column++) {
            if (row == 0 && column == 0) {
                continue;
            }
            if (inside && offHand(texture(DepthSampler, texCoord + vec2(column, row) * texel).r)) {
                edge += 1.0 / (length(vec2(column, row)) + 0.1);
            }
        }
    }
    glass += vec3(clamp(edge * 0.1, 0.0, 1.0) * 0.3);
    float shimmer = (sin(Time * 2.0 + texCoord.x * 20.0) * 0.5 + 0.5) * (sin(Time * 1.5 + texCoord.y * 15.0) * 0.5 + 0.5);
    glass += vec3(shimmer * 0.1);
    fragColor = vec4(mix(behind, glass, 0.7), coverage);
}
