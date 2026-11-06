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
    float radius = min(sdfParams.x, min(halfSize.x, halfSize.y));
    float softness = max(sdfParams.y, 0.5);

    vec2 point = localCoord * rectSize - halfSize;
    float distance = roundedBoxSdf(point, halfSize, radius);
    float alpha = 1.0 - smoothstep(-softness, softness, distance);

    vec4 color = vertexColor;
    color.a *= alpha;
    if (color.a <= 0.0) {
        discard;
    }
    fragColor = color * ColorModulator;
}
