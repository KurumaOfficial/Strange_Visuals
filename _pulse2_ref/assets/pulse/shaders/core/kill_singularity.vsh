#version 330
#extension GL_ARB_separate_shader_objects : require

// 1.21.11: рисуется пайплайном через VertexBatch; юниформы 1.21.4 собраны в блок KillFormParams
// (пишет KillFormRenderer), ProjMat/ModelViewMat — ванильные Projection/DynamicTransforms.

#include <minecraft:dynamictransforms.glsl>
#include <minecraft:projection.glsl>

layout(std140) uniform KillFormParams {
    mat4 WorldMat;
    int part;
    float progress;
    float height;
    vec3 holeCenter;
    vec3 diskNormal;
    float time;
    float seed;
    vec4 color;        // rgb — цвет диска, a — прозрачность из пикера
    float holeRadius;
    vec3 cameraLocal;  // камера в координатах от ног цели
    vec2 diskAxis;     // нормаль диска в осях квадрата горизонта
    float flash;
};

// Kill Effect «Сингулярность»: part 0 — модель цели с бронёй, порезанная на мелкие клетки: точки
// по очереди (ближние к дыре раньше) закручиваются вокруг оси диска, прижимаются к его
// плоскости и падают в центр — тело вытягивается спиралью. Остальные части — квадраты,
// собранные на кадр (KillForms.holeParts), их вершины не двигаются.

layout(location = 0) in vec3 Position;
layout(location = 1) in vec2 UV0;
layout(location = 2) in vec3 Pivot;
layout(location = 3) in vec4 Aux;
layout(location = 4) in vec3 Tint;


layout(location = 0) out vec2 texCoord;
layout(location = 1) out vec3 localPos;
layout(location = 2) out vec3 viewPos;
layout(location = 3) out float pull;
layout(location = 4) out vec3 tint;

void main() {
    vec3 p = Position;
    pull = 0.0;
    if (part == 0) {
        vec3 rel = Position - holeCenter;
        // плавный разброс по месту, а не по куску: соседние клетки не рвутся друг от друга
        float jitter = 0.06 * sin(dot(Position, vec3(9.1, 7.3, 8.7)) + Aux.y);
        float start = 0.1 + 0.3 * clamp(length(rel) / (height * 1.3), 0.0, 1.0) + jitter;
        float k = smoothstep(start, start + 0.36, progress);
        pull = k;
        float along = dot(rel, diskNormal);
        vec3 planar = rel - along * diskNormal;
        float angle = k * k * 6.0;
        planar = planar * cos(angle) + cross(diskNormal, planar) * sin(angle);
        float shrink = 1.0 - k;
        p = holeCenter + planar * shrink + diskNormal * along * shrink * shrink;
    }
    vec4 view = ModelViewMat * WorldMat * vec4(p, 1.0);
    gl_Position = ProjMat * view;
    texCoord = UV0;
    localPos = p;
    viewPos = view.xyz;
    tint = Tint;
}
