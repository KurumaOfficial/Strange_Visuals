#version 330
#extension GL_ARB_separate_shader_objects : require

// Контуры и траектория стилизованных зон (StyledZones). Отрезок — экранная капсула:
// квад вокруг него с запасом на ядро, свечение и скруглённые концы; форму и всё, что
// меняется вдоль отрезка, считает фрагментный шейдер по плоским varying.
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

layout(location = 0) in vec3 Position;  // начало отрезка, камера-относительно, без поворота вида
layout(location = 1) in vec3 LineEnd;   // конец отрезка
layout(location = 2) in vec4 Color;     // цвет начала
layout(location = 3) in vec4 EndColor;  // цвет конца
layout(location = 4) in vec4 Params;    // путь в начале и в конце (блоки), высота в зоне 0..1 в начале и в конце


layout(location = 0) flat out vec2 screenA;
layout(location = 1) flat out vec2 screenB;
layout(location = 2) flat out vec2 invW;
layout(location = 3) flat out vec4 colorA;
layout(location = 4) flat out vec4 colorB;
layout(location = 5) flat out vec4 params;

// x: 0 — начало, 1 — конец; y: сторона
const vec2 CORNERS[6] = vec2[6](
    vec2(0.0, -1.0), vec2(1.0, -1.0), vec2(1.0, 1.0),
    vec2(0.0, -1.0), vec2(1.0, 1.0), vec2(0.0, 1.0)
);

void main() {
    mat4 mvp = ProjMat * ModelViewMat;
    vec4 a = mvp * vec4(Position, 1.0);
    vec4 b = mvp * vec4(LineEnd, 1.0);
    vec4 ca = Color;
    vec4 cb = EndColor;
    vec4 pr = Params;

    // ближняя плоскость — до перспективного деления, как GL режет линию. 26.3: проекция
    // reversed-Z, ближняя плоскость — z = w (при глубине 0..1 и -1..1 одинаково), внутри z <= w;
    // в 1.21.11 было z >= -w (a.z + a.w)
    float da = a.w - a.z;
    float db = b.w - b.z;
    if (da < 0.0 && db < 0.0) {
        gl_Position = vec4(2.0, 2.0, 2.0, 1.0);
        screenA = vec2(0.0);
        screenB = vec2(0.0);
        invW = vec2(1.0);
        colorA = vec4(0.0);
        colorB = vec4(0.0);
        params = vec4(0.0);
        return;
    }
    if (da < 0.0) {
        float t = da / (da - db);
        a = mix(a, b, t);
        ca = mix(ca, cb, t);
        pr.xz = mix(pr.xz, pr.yw, t);
    } else if (db < 0.0) {
        float t = db / (db - da);
        b = mix(b, a, t);
        cb = mix(cb, ca, t);
        pr.yw = mix(pr.yw, pr.xz, t);
    }

    vec2 sa = (a.xy / a.w * 0.5 + 0.5) * Viewport.zw + Viewport.xy;
    vec2 sb = (b.xy / b.w * 0.5 + 0.5) * Viewport.zw + Viewport.xy;
    vec2 dir = sb - sa;
    float len = length(dir);
    dir = len > 1e-4 ? dir / len : vec2(1.0, 0.0);
    vec2 nrm = vec2(-dir.y, dir.x);

    // углы против часовой стрелки при любом направлении — cull face квад не выбросит
    vec2 corner = CORNERS[gl_VertexIndex % 6];
    bool atEnd = corner.x > 0.5;
    vec4 p = atEnd ? b : a;
    vec2 s = (atEnd ? sb + dir * Widths.x : sa - dir * Widths.x) + nrm * (corner.y * Widths.x);
    vec2 ndc = (s - Viewport.xy) / Viewport.zw * 2.0 - 1.0;
    gl_Position = vec4(ndc * p.w, p.z, p.w);

    screenA = sa;
    screenB = sb;
    invW = vec2(1.0 / a.w, 1.0 / b.w);
    colorA = ca;
    colorB = cb;
    params = pr;
}
