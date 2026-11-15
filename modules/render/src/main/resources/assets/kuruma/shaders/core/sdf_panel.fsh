#version 330

layout(std140) uniform DynamicTransforms {
    mat4 ModelViewMat;
    vec4 ColorModulator;
    vec3 ModelOffset;
    mat4 TextureMat;
};

in vec2 localCoord;
in vec2 rectSize;
in vec2 sdfParams;
in vec4 vertexColor;

out vec4 fragColor;

float roundedBoxSdf(vec2 point, vec2 halfSize, float radius) {
    vec2 q = abs(point) - (halfSize - vec2(radius));
    return length(max(q, 0.0)) + min(max(q.x, q.y), 0.0) - radius;
}

void main() {
    vec2 halfSize = rectSize * 0.5;
    float radius = sdfParams.x;
    int cornerMask = 15;
    if (radius < 0.0) {
        float packedCorners = -radius * 16.0;
        radius = floor(packedCorners / 16.0);
        cornerMask = int(mod(packedCorners, 16.0) + 0.5);
    }

    vec2 point = localCoord * rectSize - halfSize;
    float cornerRadius = radius;
    if (point.x < 0.0 && point.y < 0.0) {
        cornerRadius = (cornerMask & 1) != 0 ? radius : 0.0;
    } else if (point.x >= 0.0 && point.y < 0.0) {
        cornerRadius = (cornerMask & 2) != 0 ? radius : 0.0;
    } else if (point.x < 0.0 && point.y >= 0.0) {
        cornerRadius = (cornerMask & 4) != 0 ? radius : 0.0;
    } else {
        cornerRadius = (cornerMask & 8) != 0 ? radius : 0.0;
    }
    cornerRadius = min(cornerRadius, min(halfSize.x, halfSize.y));
    float distance = roundedBoxSdf(point, halfSize, cornerRadius);

    float alpha;
    if (sdfParams.y >= 0.0) {
        float softness = max(sdfParams.y, 0.5);
        alpha = 1.0 - smoothstep(-softness, softness, distance);
    } else {
        float thickness = max(-sdfParams.y, 0.5);
        float softness = 1.0;
        float outer = 1.0 - smoothstep(-softness, softness, distance);
        float inner = 1.0 - smoothstep(-thickness - softness, -thickness + softness, distance);
        alpha = max(outer - inner, 0.0);
    }

    vec4 color = vertexColor;
    color.a *= alpha;
    if (color.a <= 0.0) {
        discard;
    }
    fragColor = color * ColorModulator;
}
