#version 330

layout(std140) uniform DynamicTransforms {
    mat4 ModelViewMat;
    vec4 ColorModulator;
    vec3 ModelOffset;
    mat4 TextureMat;
};
layout(std140) uniform Projection {
    mat4 ProjMat;
};

in vec3 Position;
in vec4 Color;
in vec2 UV0;
in ivec2 UV1;
in ivec2 UV2;
in vec3 Normal;

out vec2 localCoord;
flat out ivec2 arcUv1;
flat out ivec2 arcUv2;
out vec3 arcColor;
out vec4 vertexColor;

void main() {
    gl_Position = ProjMat * ModelViewMat * vec4(Position, 1.0);
    localCoord = UV0;
    arcUv1 = UV1;
    arcUv2 = UV2;
    arcColor = Normal;
    vertexColor = Color;
}
