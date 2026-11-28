#version 330

// Kuruma round sprite: a whole texture stretched over a rounded box and tinted by its colour.
// Geometry and coverage are the shape shader's; the box maps onto the texture from its top-left
// corner to its bottom-right.

layout(std140) uniform DynamicTransforms {
    mat4 ModelViewMat;
    vec4 ColorModulator;
    vec3 ModelOffset;
    mat4 TextureMat;
};

uniform sampler2D Sampler0;

in vec4 shapeColor;
in vec2 shapeLocal;
flat in vec2 shapeHalfSize;
flat in vec4 shapeRadii;
flat in float shapeSoftness;
flat in float shapeStroke;

out vec4 fragColor;

float boxDistance(vec2 point, vec2 halfSize, vec4 radii) {
    float radius = point.x < 0.0
        ? (point.y < 0.0 ? radii.x : radii.w)
        : (point.y < 0.0 ? radii.y : radii.z);
    radius = min(radius, min(halfSize.x, halfSize.y));
    vec2 corner = abs(point) - halfSize + radius;
    return min(max(corner.x, corner.y), 0.0) + length(max(corner, 0.0)) - radius;
}

void main() {
    float distance = boxDistance(shapeLocal, shapeHalfSize, shapeRadii);
    float pixel = max(length(dFdx(shapeLocal)), length(dFdy(shapeLocal)));
    float coverage = 1.0 - smoothstep(-pixel, shapeSoftness + pixel, distance);
    if (coverage <= 0.0) {
        discard;
    }
    vec2 unit = clamp(shapeLocal / (2.0 * shapeHalfSize) + 0.5, 0.0, 1.0);
    vec4 color = texture(Sampler0, unit) * shapeColor;
    fragColor = vec4(color.rgb, color.a * coverage) * ColorModulator;
}
