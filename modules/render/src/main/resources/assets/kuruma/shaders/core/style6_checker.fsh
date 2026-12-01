#version 330

// The checkerboard under the alpha track of style 6's colour picker, from the 2.0 reference's
// checkerboard.fsh: the cells are counted in the fragment, so they stay sharp at any size, and the
// board is cut by the rounding of the track. The formulas are the reference's; only the inputs differ:
// its uniforms arrive through the vertex (see style6_effect.vsh), the pixels are counted with the
// derivative of the position instead of the frame's own coordinates, and, as there, the cells are
// counted from the box's bottom left corner.

layout(std140) uniform DynamicTransforms {
    mat4 ModelViewMat;
    vec4 ColorModulator;
    vec3 ModelOffset;
    mat4 TextureMat;
};

in vec2 fxLocal;
flat in vec4 fxColor;
flat in vec3 fxSecond;
flat in vec2 fxSize;
flat in vec2 fxParams;
flat in vec3 fxStops;
flat in float fxExtra;

out vec4 fragColor;

float roundedSDF(vec2 p, vec2 halfSize, float r) {
    vec2 q = abs(p) - halfSize + r;
    return min(max(q.x, q.y), 0.0) + length(max(q, 0.0)) - r;
}

void main() {
    // GUI units covered by one screen pixel, independent of the pose's scale.
    float pixel = max(length(dFdx(fxLocal)), length(dFdy(fxLocal)));
    vec2 rectSize = fxSize / pixel;
    float radius = fxParams.x / pixel;
    float cell = fxParams.y / pixel;
    vec4 colorA = fxColor;
    vec4 colorB = vec4(fxSecond, fxExtra / 255.0);

    // Pixels from the bottom left corner, y up, as the reference's fragment coordinates run.
    vec2 pos = vec2(fxLocal.x, fxSize.y - fxLocal.y) / pixel;
    vec2 halfSize = rectSize * 0.5;

    float dist = roundedSDF(pos - halfSize, halfSize, radius);
    float inside = 1.0 - smoothstep(-1.0, 1.0, dist);
    if (inside <= 0.0) discard;

    vec2 index = floor(pos / max(cell, 1.0));
    float odd = mod(index.x + index.y, 2.0);
    vec4 color = mix(colorA, colorB, odd);

    fragColor = vec4(color.rgb, color.a * inside);
}
