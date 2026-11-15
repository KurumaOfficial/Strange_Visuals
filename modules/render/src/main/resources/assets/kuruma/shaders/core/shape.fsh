#version 330

// Kuruma shape: signed distance to a box with four independent corner radii.
// Coverage fades over one screen pixel on each side of the edge, widened outwards by the
// softness, so the same geometry draws crisp panels and soft shadows. A non-zero stroke
// turns the box into a ring of that width lying inside the edge.

layout(std140) uniform DynamicTransforms {
    mat4 ModelViewMat;
    vec4 ColorModulator;
    vec3 ModelOffset;
    mat4 TextureMat;
};

in vec4 shapeColor;
in vec2 shapeLocal;
flat in vec2 shapeHalfSize;
flat in vec4 shapeRadii;
flat in float shapeSoftness;
flat in float shapeStroke;

out vec4 fragColor;

// radii: x top-left, y top-right, z bottom-right, w bottom-left; GUI y grows downwards.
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
    if (shapeStroke > 0.0) {
        distance = abs(distance + shapeStroke * 0.5) - shapeStroke * 0.5;
    }
    // GUI units covered by one screen pixel, independent of the pose's scale and rotation.
    float pixel = max(length(dFdx(shapeLocal)), length(dFdy(shapeLocal)));
    float coverage = 1.0 - smoothstep(-pixel, shapeSoftness + pixel, distance);
    float alpha = shapeColor.a * coverage;
    if (alpha <= 0.0) {
        discard;
    }
    // Half a colour step of noise keeps long gradients free of banding.
    float noise = fract(sin(dot(gl_FragCoord.xy, vec2(12.9898, 78.233))) * 43758.5453) - 0.5;
    fragColor = vec4(shapeColor.rgb + noise / 255.0, alpha) * ColorModulator;
}
