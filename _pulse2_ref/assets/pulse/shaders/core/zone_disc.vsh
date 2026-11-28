#version 330
#extension GL_ARB_separate_shader_objects : require

// Диск-кольцо стилизованного круга (StyledZones): горизонтальный квад вокруг центра.
// 1.21.11: рисуется пайплайном StyledZones через VertexBatch — юниформы 1.21.4 собраны в блок
// ZoneParams, ViewMat вошёл в ModelViewMat (DynamicTransforms).

#include <minecraft:dynamictransforms.glsl>
#include <minecraft:projection.glsl>

layout(std140) uniform ZoneParams {
    vec4 ZoneColor;  // цвет зоны
    vec4 Viewport;   // x, y, ширина, высота
    vec4 Widths;     // полуширина квада, ядро, свечение (px), радиус круга (блоки)
    vec4 Anim;       // время, фаза волны, стиль, вид
};

layout(location = 0) in vec3 Position;  // камера-относительно, без поворота вида
layout(location = 1) in vec2 UV0;       // смещение от центра круга по x и z, блоки


layout(location = 0) out vec2 local;

void main() {
    gl_Position = ProjMat * ModelViewMat * vec4(Position, 1.0);
    local = UV0;
}
