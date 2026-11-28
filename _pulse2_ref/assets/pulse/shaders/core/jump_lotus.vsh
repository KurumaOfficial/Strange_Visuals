#version 330
#extension GL_ARB_separate_shader_objects : require

// 1.21.11: рисуется пайплайном через VertexBatch; юниформы 1.21.4 собраны в блок LotusParams
// (пишет JumpLotusRenderer), ProjMat/ModelViewMat — ванильные Projection/DynamicTransforms.

#include <minecraft:dynamictransforms.glsl>
#include <minecraft:projection.glsl>

layout(std140) uniform LotusParams {
    mat4 WorldMat;
    int part;
    float progress;  // 0..1 — доля жизни цветка
    float time;      // секунды с прыжка — мерцание и бег пыльцы
    float seed;      // 0..1, своё на каждый прыжок
    vec4 color;      // rgb + прозрачность из пикера
};

// Jump Circles «Лотос»: геометрия уже в координатах от камеры в осях
// мира (JumpLotus), WorldMat только поворачивает её видом. Камера в нуле, поэтому
// направление на камеру — просто -worldPos.

layout(location = 0) in vec3 Position;
layout(location = 1) in vec2 UV0;
layout(location = 2) in vec3 Normal;


layout(location = 0) out vec2 texCoord;
layout(location = 1) out vec3 worldPos;
layout(location = 2) out vec3 worldNormal;

void main() {
    gl_Position = ProjMat * ModelViewMat * WorldMat * vec4(Position, 1.0);
    texCoord = UV0;
    worldPos = Position;
    worldNormal = Normal;
}
