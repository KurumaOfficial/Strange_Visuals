#version 330
#extension GL_ARB_separate_shader_objects : require

// 1.21.11: рисуется пайплайном через VertexBatch; юниформы 1.21.4 собраны в блок EchoParams
// (пишет TrailEcho), ProjMat/ModelViewMat — ванильные Projection/DynamicTransforms.

#include <minecraft:dynamictransforms.glsl>
#include <minecraft:projection.glsl>

layout(std140) uniform EchoParams {
    mat4 WorldMat;
    vec4 color;      // rgb + прозрачность из пикера
    float progress;  // 0..1 — доля жизни копии
    float time;      // секунды с появления
    float skinMix;   // 0 — чистый цвет, 1 — скин проступает полностью
    float height;    // высота модели в блоках
};

// Trails «Эхо»: вершины снимка модели игрока лежат в координатах от ног
// (оси мира, блоки). WorldMat переносит их к камере и поворачивает видом.

layout(location = 0) in vec3 Position;
layout(location = 1) in vec2 UV0;
layout(location = 2) in vec2 FaceUV;   // 0..1 внутри грани кубоида — по нему светятся рёбра


layout(location = 0) out vec2 texCoord;
layout(location = 1) out vec2 faceUV;
layout(location = 2) out vec3 localPos;
layout(location = 3) out vec3 viewPos;

void main() {
    vec4 view = ModelViewMat * WorldMat * vec4(Position, 1.0);
    gl_Position = ProjMat * view;
    texCoord = UV0;
    faceUV = FaceUV;
    localPos = Position;
    viewPos = view.xyz;
}
