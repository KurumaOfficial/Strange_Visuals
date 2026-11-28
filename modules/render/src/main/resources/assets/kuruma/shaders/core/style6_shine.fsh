#version 330

// The running shine of style 6's cards, from the 2.0 reference's card_shine.fsh (an effect of the
// reference's main menu, where its hero image shines and its border shines): a diagonal band,
// linear-gradient(135deg, transparent, colour, transparent), built by projecting the point on the
// gradient's axis and not from a texture, so the size of the box does not matter. With a thickness of
// nothing the shine fills the whole rounded box; with a thickness it stays on the border.
//
// The formulas are the reference's; only the inputs differ: its uniforms arrive through the vertex
// (see style6_effect.vsh), the pixels come from the derivative of the position, and the axis of the
// band, its line length and its centre are derived from the box (135 degrees; the line of a
// 135-degree gradient is (width + height) / sqrt 2 long; the centre is the box's, shifted by the
// sweep) where the reference passes them.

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

const vec2 AXIS = vec2(0.70710678, 0.70710678);

float roundRectSDF(vec2 p, vec2 halfSize, float r) {
    vec2 q = abs(p) - halfSize + r;
    return length(max(q, 0.0)) + min(max(q.x, q.y), 0.0) - r;
}

void main() {
    // GUI units covered by one screen pixel, independent of the pose's scale.
    float pixel = max(length(dFdx(fxLocal)), length(dFdy(fxLocal)));
    vec2 rectSize = fxSize / pixel;
    float radius = fxParams.x / pixel;
    float thickness = fxParams.y / pixel;
    vec3 stops = fxStops;
    vec4 shineColor = fxColor;
    float lineLength = (rectSize.x + rectSize.y) * AXIS.x;
    vec2 bandCenter = rectSize * 0.5 + AXIS * (fxExtra / pixel);

    // The layout's own coordinates, y down.
    vec2 p = fxLocal / pixel;

    // Where the point lies along the gradient's line, as in CSS: 0.5 in the middle.
    float t = 0.5 + dot(p - bandCenter, AXIS) / lineLength;

    // Between the stops the interpolation is linear: a smoothing curve would change the shape of the shine.
    float band;
    if (t <= stops.x || t >= stops.z) {
        band = 0.0;
    } else if (t < stops.y) {
        band = (t - stops.x) / max(stops.y - stops.x, 0.0001);
    } else {
        band = 1.0 - (t - stops.y) / max(stops.z - stops.y, 0.0001);
    }

    vec2 halfSize = rectSize * 0.5;
    float d = roundRectSDF(p - halfSize, halfSize, radius);
    // One pixel of smoothing on the outer edge and, for the border, on the inner one.
    float mask = clamp(0.5 - d, 0.0, 1.0);
    if (thickness > 0.0) {
        mask *= clamp(d + thickness + 0.5, 0.0, 1.0);
    }

    fragColor = vec4(shineColor.rgb, shineColor.a * band * mask);
}
