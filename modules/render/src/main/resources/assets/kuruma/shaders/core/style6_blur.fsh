#version 330

// The blurred frame under a style 6 card, cut by the card's rounded box: the 2.0 reference's
// ui_blur.fsh (its "background blur from the layout"). The blur itself is done once a frame for all the
// cards by a dual-Kawase cascade (dev.kuruma.render.HudBlur) and arrives as a texture, as there; here it is cut by
// the rounded box and mixed with the tint. The formulas are the reference's (the box's signed
// distance, the one-pixel soft edge inside it, the tint mix, the layer's opacity); the inputs differ: its
// uniforms arrive through the vertex (see style6_blur.vsh) and the pixels are counted with the
// derivative of the position instead of the frame's own coordinates. Not taken: the reference's
// edgeFade, a fade at the box's top edge that only its module list under the search uses.

uniform sampler2D Sampler0;

layout(std140) uniform DynamicTransforms {
    mat4 ModelViewMat;
    vec4 ColorModulator;
    vec3 ModelOffset;
    mat4 TextureMat;
};

in vec2 fxLocal;
flat in vec4 fxTint;
flat in float fxOpacity;
flat in vec2 fxSize;
flat in vec2 fxScreen;
flat in float fxRadius;

out vec4 fragColor;

float roundedSDF(vec2 p, vec2 halfSize, float r) {
    vec2 q = abs(p) - halfSize + r;
    return min(max(q.x, q.y), 0.0) + length(max(q, 0.0)) - r;
}

void main() {
    // GUI units covered by one screen pixel, independent of the pose's scale.
    float pixel = max(length(dFdx(fxLocal)), length(dFdy(fxLocal)));
    vec2 halfSize = fxSize * 0.5 / pixel;
    float cornerRadius = fxRadius / pixel;
    vec2 pos = fxLocal / pixel;

    float dist = roundedSDF(pos - halfSize, halfSize, cornerRadius);
    // the box's own shape: its edge is smoothed over a pixel, so it does not tear
    float mask = 1.0 - smoothstep(-1.0, 0.0, dist);
    float inside = mask;
    if (inside <= 0.0) discard;

    vec3 color = texture(Sampler0, gl_FragCoord.xy / fxScreen).rgb;
    color = mix(color, fxTint.rgb, fxTint.a);

    fragColor = vec4(color, inside * fxOpacity);
}
