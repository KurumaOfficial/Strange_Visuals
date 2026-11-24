#version 330

// Kuruma style 7 rect, written from style 7's rect shader (rect/rectangle.fsh and its
// math_utils): the box measured from its centre, shrunk one unit on every side, each quarter with
// its own corner radius; the fill fades out over 0.2 to 1 unit past that edge, a border blends in
// within its width of the edge (1 - smoothstep(width - 1, width, |d|)). The colour is the four
// corners mixed across then down. A blurred box mixes the blurred scene (dev.kuruma.render.Style7Blur)
// under its colour by style 7's mix (0.95 in its menu, 0.9 in its HUD, 1 for its dots), its alpha
// times the colour's; a textured box shows its
// texture by the given opacity. Style 7 draws no other kinds in its click menu and HUD.

layout(std140) uniform DynamicTransforms {
    mat4 ModelViewMat;
    vec4 ColorModulator;
    vec3 ModelOffset;
    mat4 TextureMat;
};

#ifdef STYLE7_SAMPLED
uniform sampler2D Sampler0;
#endif

in vec2 rectLocal;
in vec2 rectScreen;
flat in vec2 rectSize;
flat in vec4 rectRadius;
flat in vec4 rectFirst;
flat in vec4 rectSecond;
flat in float rectSecondFloat;
flat in float rectBorderWidth;
flat in float rectMix;
flat in int rectKind;
flat in int rectBorder;
flat in int rectGradient;

out vec4 fragColor;

float selectRadius(vec2 pos, vec4 radius) {
    return (pos.x > 0.0)
               ? ((pos.y > 0.0) ? radius.x : radius.y)
               : ((pos.y > 0.0) ? radius.z : radius.w);
}

float rdist(vec2 pos, vec2 size, vec4 radius) {
    float r = selectRadius(pos, radius);

    vec2 v = abs(pos) - size + r;
    return min(max(v.x, v.y), 0.0) + length(max(v, 0.0)) - r;
}

float sd_dist(vec2 size, vec2 coord, vec4 radius) {
    vec2 center = size * 0.5;
    vec2 pos = center - (coord * size);
    vec2 bounds = center - 1.0;
    return rdist(pos, bounds, radius);
}

vec4 sd_render(vec4 baseColor, vec4 borderColor, float dist, float borderWidth) {
    float alpha = 1.0 - smoothstep(0.2, 1.0, dist);
    if (alpha == 0.0) return vec4(0.0);

    float borderMix = 0.0;
    if (borderWidth > 0.0) {
        borderMix = 1.0 - smoothstep(borderWidth - 1.0, borderWidth, abs(dist));
    }

    vec4 finalColor = mix(baseColor, borderColor, borderMix);
    finalColor.a *= alpha;

    return finalColor;
}

void main() {
    vec2 uv = rectLocal;
    vec4 topLeft = rectFirst;
    vec4 topRight = rectGradient != 0 ? rectSecond : rectFirst;
    vec4 bottomLeft = rectGradient == 2 ? vec4(0.0, 0.0, 0.0, rectFirst.a) : topLeft;
    vec4 bottomRight = rectGradient == 2 ? vec4(0.0, 0.0, 0.0, rectFirst.a) : topRight;
    vec4 topColor = mix(topLeft, topRight, uv.x);
    vec4 bottomColor = mix(bottomLeft, bottomRight, uv.x);
    vec4 gradientColor = mix(topColor, bottomColor, uv.y);
    float dist = sd_dist(rectSize, uv, rectRadius);
    vec4 borderColor = rectBorder != 0 ? rectSecond : vec4(0.0);
    float borderWidth = rectBorder != 0 ? rectBorderWidth : 0.0;

#ifdef STYLE7_SAMPLED
    if (rectKind == 1) {
        vec4 texColor = texture(Sampler0, rectScreen);
        vec4 baseColor = mix(texColor, gradientColor, rectMix);
        baseColor.a *= topRight.a;
        fragColor = sd_render(baseColor, borderColor, dist, borderWidth);
    } else {
        // Style 7's textured rect: the texture's top row at the box's bottom, as its UVs run.
        vec4 texColor = texture(Sampler0, vec2(uv.x, 1.0 - uv.y));
        vec4 baseColor = mix(texColor, gradientColor, 0.0);
        baseColor.a *= rectSecondFloat;
        fragColor = sd_render(baseColor, vec4(0.0), dist, 0.0);
    }
#else
    fragColor = sd_render(gradientColor, borderColor, dist, borderWidth);
#endif

    if (fragColor.a == 0.0) {
        discard;
    }
    fragColor *= ColorModulator;
}
