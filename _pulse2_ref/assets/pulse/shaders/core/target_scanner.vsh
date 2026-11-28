#version 330
#extension GL_ARB_separate_shader_objects : require

// Target ESP "Сканер": геометрия модели цели (TargetScanner) для маски и полосы.
// 1.21.11: рисуется пайплайном через VertexBatch — юниформы 1.21.4 собраны в блок
// ScannerParams, ViewMat вошёл в ModelViewMat (DynamicTransforms).

#include <minecraft:dynamictransforms.glsl>
#include <minecraft:projection.glsl>

layout(std140) uniform ScannerParams {
    vec4 ScanColor;  // rgb — цвет клиента, a — анимация появления
    vec4 Scan;       // плоскость сканера по Y, полуширина ядра и ореола (блоки), усиление цвета
    vec4 Sizes;      // размер маски обводки, размер текущего буфера
    vec4 Misc;       // x — притяжка к камере
};

layout(location = 0) in vec3 Position;

layout(location = 0) out vec3 relPos;

void main() {
    // Position — камера-относительные мировые координаты без поворота вида.
    // Pull чуть притягивает к камере: иначе z-fighting с только что нарисованной ванильной моделью.
    vec3 p = Position * Misc.x;
    relPos = p;
    gl_Position = ProjMat * ModelViewMat * vec4(p, 1.0);
}
