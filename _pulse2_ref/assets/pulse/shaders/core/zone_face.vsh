#version 330
#extension GL_ARB_separate_shader_objects : require

// Грани стилизованных зон (StyledZones): боксы, группы блоков и стенки кругов.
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

layout(location = 0) in vec3 Position;  // камера-относительные мировые координаты, без поворота вида
layout(location = 1) in vec3 Normal;    // мировая нормаль грани
layout(location = 2) in vec2 Local;     // координаты в плоскости грани, блоки от угла зоны
layout(location = 3) in vec4 FaceRect;  // границы самой грани в тех же координатах: u0, v0, u1, v1
layout(location = 4) in vec2 Extra;     // высота зоны, маска рёбер с контуром (u0, u1, v0, v1 — биты 1, 2, 4, 8)
layout(location = 5) in vec3 ZonePos;   // положение относительно зоны, блоки; y — от низа зоны


layout(location = 0) out vec3 relPos;
layout(location = 1) out vec3 worldNormal;
layout(location = 2) out vec2 local;
layout(location = 3) flat out vec4 faceRect;
layout(location = 4) flat out float zoneHeight;
layout(location = 5) flat out float edgeMask;
layout(location = 6) out vec3 zonePos;

void main() {
    gl_Position = ProjMat * ModelViewMat * vec4(Position, 1.0);
    relPos = Position;
    worldNormal = Normal;
    local = Local;
    faceRect = FaceRect;
    zoneHeight = Extra.x;
    edgeMask = Extra.y;
    zonePos = ZonePos;
}
