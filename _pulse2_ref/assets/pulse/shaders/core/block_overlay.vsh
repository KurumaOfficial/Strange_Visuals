#version 330
#extension GL_ARB_separate_shader_objects : require

// 26.3: Projection/DynamicTransforms come from the vanilla includes (the inline 1.21.11 copy of
// DynamicTransforms had the old member order and would read garbage).
#include <minecraft:dynamictransforms.glsl>
#include <minecraft:projection.glsl>

layout(location = 0) in vec3 Position;
layout(location = 1) in vec2 UV0;
layout(location = 2) in vec4 Color;

layout(location = 0) out vec4 vertexColor;
layout(location = 1) out vec2 texCoord;

void main() {
    gl_Position = ProjMat * ModelViewMat * vec4(Position, 1.0);
    vertexColor = Color;
    texCoord = UV0;
}
