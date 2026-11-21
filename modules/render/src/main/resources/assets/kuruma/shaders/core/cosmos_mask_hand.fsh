#version 330

// Kuruma cosmos mask for the hand: where the hand drawing changed the scene - its colour, or the
// depth vanilla cleared to 1 for the hand - eased and widened by a pixel, as cosmos_mask; less what
// a hand painted before it this frame covers (ExcludeSampler, clear when none was).

uniform sampler2D BeforeSampler;
uniform sampler2D AfterSampler;
uniform sampler2D DepthSampler;
uniform sampler2D ExcludeSampler;

in vec2 texCoord;
out vec4 fragColor;

vec2 inside(vec2 uv) {
    vec2 half_texel = 0.5 / max(vec2(textureSize(BeforeSampler, 0)), vec2(1.0));
    return clamp(uv, half_texel, vec2(1.0) - half_texel);
}

float change(vec2 uv) {
    vec3 delta = abs(texture(AfterSampler, inside(uv)).rgb - texture(BeforeSampler, inside(uv)).rgb);
    return max(max(delta.r, delta.g), delta.b) + abs(texture(DepthSampler, inside(uv)).r - 1.0);
}

void main() {
    vec2 texel = 1.0 / vec2(textureSize(BeforeSampler, 0));
    float center = smoothstep(0.0008, 0.02, change(texCoord));
    float around = 0.0;
    for (int y = -1; y <= 1; y++) {
        for (int x = -1; x <= 1; x++) {
            around = max(around, smoothstep(0.0015, 0.03, change(texCoord + vec2(float(x), float(y)) * texel)));
        }
    }
    float mask = smoothstep(0.08, 0.92, mix(center, around, 0.45));
    fragColor = vec4(mask * (1.0 - texture(ExcludeSampler, texCoord).r));
}
