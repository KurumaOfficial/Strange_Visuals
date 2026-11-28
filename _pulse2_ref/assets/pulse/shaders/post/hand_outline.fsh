#version 330
#extension GL_ARB_separate_shader_objects : require

// CustomHand outline — screen-space post-process, port of pulse-1.21.4 hand_shader.fsh
// applyOutline(). Reads a hand silhouette MASK (InSampler.a captured into a side FBO),
// blurs it (Gaussian Vogel spiral) for an anti-aliased edge, then paints a soft coloured
// outline band straddling the silhouette edge + a faint outer glow. The hand itself is
// already on the main framebuffer (drawn by the geometry path), so this pass adds ONLY
// the outline/glow on top.

layout(location = 0) in vec2 texCoord;

uniform sampler2D InSampler;

layout(std140) uniform OutlineParams {
    vec4 baseColor;    // rgb = outline colour
    vec4 screenInfo;   // xy = screen size (px)
};

layout(location = 0) out vec4 fragColor;

#define GLOW_TAPS 48

// Gaussian-weighted golden-angle (Vogel) spiral blur of the silhouette alpha.
float smoothGlow(vec2 uv, vec2 texel, float radiusPx) {
    float acc = 0.0;
    float wsum = 0.0;
    for (int i = 0; i < GLOW_TAPS; i++) {
        float fi = (float(i) + 0.5) / float(GLOW_TAPS);
        float r = sqrt(fi) * radiusPx;
        float ang = float(i) * 2.39996323;
        vec2 o = vec2(cos(ang), sin(ang)) * r * texel;
        float w = exp(-fi * 3.0);
        acc += texture(InSampler, uv + o).a * w;
        wsum += w;
    }
    return acc / wsum;
}

void main() {
    vec2 screenSize = screenInfo.xy;
    vec2 texel = 1.0 / screenSize;
    vec2 uv = texCoord;

    float mask = texture(InSampler, uv).a;
    float reachPx = 12.0;

    // Cheap early reject for empty pixels far from the hand.
    if (mask < 0.01) {
        float near = 0.0;
        for (int i = 1; i <= 8; i++) {
            float f = float(i) / 8.0;
            float ang = f * 6.2831853;
            near = max(near, texture(InSampler, uv + vec2(cos(ang), sin(ang)) * reachPx * f * texel).a);
        }
        if (near < 0.01) {
            discard;
        }
    }

    float edge = smoothGlow(uv, texel, 4.5);
    float softField = smoothGlow(uv, texel, 10.0);

    float ring = 1.0 - abs(edge * 2.0 - 1.0);
    float outline = smoothstep(0.5, 1.0, ring);

    vec3 outlineCol = baseColor.rgb * 1.9;
    vec3 glowCol = baseColor.rgb * 1.15;

    float outsideFade = 1.0 - smoothstep(0.32, 0.72, edge);
    float glow = smoothstep(0.025, 0.30, softField) * outsideFade * 0.28;

    // Straight-alpha output (TRANSLUCENT blend composites it over the hand on main).
    vec3 col = glowCol;
    float a = glow * 0.12;
    col = mix(col, outlineCol, outline);
    a = max(a, outline);

    if (a < 0.002) {
        discard;
    }
    fragColor = vec4(col, a);
}
