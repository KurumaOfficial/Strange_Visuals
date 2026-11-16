#version 330

// Kuruma glass: Strange Visuals' liquid glass in a mask - the blurred scene, its saturation set,
// tinted, brightened a little, a glow along the mask's edge, and the blur bent by the mask's slope
// with a soft highlight along its upper edge.

uniform sampler2D SceneSampler;
uniform sampler2D BlurSampler;
uniform sampler2D MaskSampler;

layout(std140) uniform Glass {
    vec4 Screen;  // width, height, saturation, brighten (0 or 1)
    vec4 Tint;
    vec4 Effect;  // tint strength, edge glow, glow strength
    vec4 GlowColor;
};

in vec2 texCoord;
out vec4 fragColor;

vec3 saturate(vec3 color, float amount) {
    return mix(vec3(dot(color, vec3(0.2126, 0.7152, 0.0722))), color, amount);
}

vec2 inside(sampler2D sampler, vec2 uv) {
    vec2 half_texel = 0.5 / max(vec2(textureSize(sampler, 0)), vec2(1.0));
    return clamp(uv, half_texel, vec2(1.0) - half_texel);
}

float maskAt(vec2 uv) {
    return texture(MaskSampler, inside(MaskSampler, uv)).r;
}

void main() {
    vec2 sceneUv = inside(SceneSampler, texCoord);
    vec2 blurUv = inside(BlurSampler, texCoord);
    vec2 maskUv = inside(MaskSampler, texCoord);
    vec4 scene = texture(SceneSampler, sceneUv);
    float mask = maskAt(maskUv);
    if (mask < 0.01) {
        fragColor = scene;
        return;
    }
    vec3 glass = saturate(texture(BlurSampler, blurUv).rgb, Screen.z);
    if (Tint.a > 0.0) {
        glass = mix(glass, Tint.rgb, Effect.x * Tint.a);
    }
    if (Screen.w > 0.5) {
        glass = glass * 1.05 + vec3(0.02);
    }
    vec2 texel = 1.0 / Screen.xy;
    if (Effect.y > 0.0) {
        float edge = clamp((abs(maskAt(maskUv + vec2(texel.x, 0.0)) - maskAt(maskUv - vec2(texel.x, 0.0)))
            + abs(maskAt(maskUv + vec2(0.0, texel.y)) - maskAt(maskUv - vec2(0.0, texel.y)))) * 2.0, 0.0, 1.0);
        vec3 tint = mix(vec3(1.0), GlowColor.rgb, clamp(Effect.z * GlowColor.a, 0.0, 1.0));
        glass += tint * edge * Effect.y * (1.0 + Effect.z);
    }
    float left = maskAt(maskUv - vec2(texel.x * 2.0, 0.0));
    float right = maskAt(maskUv + vec2(texel.x * 2.0, 0.0));
    float top = maskAt(maskUv + vec2(0.0, texel.y * 2.0));
    float bottom = maskAt(maskUv - vec2(0.0, texel.y * 2.0));
    vec2 bent = clamp(blurUv + vec2(right - left, top - bottom) * 0.012, vec2(0.0), vec2(1.0));
    vec3 refracted = saturate(texture(BlurSampler, bent).rgb, Screen.z) + vec3(clamp(top - bottom, 0.0, 1.0) * 0.6) * 0.25;
    glass = mix(glass, refracted, 0.55);
    fragColor = vec4(mix(scene.rgb, glass, mask), 1.0);
}
