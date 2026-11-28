#version 330
#extension GL_ARB_separate_shader_objects : require

// 1.21.11: рисуется пайплайном через VertexBatch; юниформы 1.21.4 собраны в блок TotemParams
// (пишет TotemFormRenderer), ProjMat/ModelViewMat — ванильные Projection/DynamicTransforms.

#include <minecraft:dynamictransforms.glsl>
#include <minecraft:projection.glsl>

layout(std140) uniform TotemParams {
    mat4 WorldMat;
    float time;     // секунды от сноса тотема
    float height;   // рост цели
    float seed;
    vec3 back;      // горизонтально назад от цели в осях снимка, единичный
    vec4 color;     // rgb — цвет души, a — прозрачность из пикера
};

// Totem Effect «Душа»: снимок цели с бронёй (Aux.y = 0, порезан на клетки) — душа, которую
// удар выбил из тела. Она вылетает вверх и назад, колышется, как пламя свечи, края рвутся
// клочьями; серебряная нить (Aux.y = 1) держит её у груди. Тотем рывком возвращает душу в
// тело — та вытягивается вдоль пути, вспыхивает, от груди расходится оболочка (Aux.y = 2).
// Координаты — от ног цели в осях снимка.

layout(location = 0) in vec3 Position;   // тело: вершина клетки; нить: x — доля длины, y, z — cos и sin обхвата; оболочка — точка сферы
layout(location = 1) in vec2 UV0;
layout(location = 2) in vec3 Pivot;      // тело: центр клетки
layout(location = 3) in vec4 Aux;        // x — случайное клетки, y — вид
layout(location = 4) in vec3 Tint;


layout(location = 0) out vec2 texCoord;
layout(location = 1) out vec3 localPos;
layout(location = 2) out vec3 viewPos;
layout(location = 3) out vec3 normalView;
layout(location = 4) out vec3 tint;
layout(location = 5) out float kind;
layout(location = 6) out float along;
layout(location = 7) out float glow;
layout(location = 8) out float fade;
layout(location = 9) out float wisp;
layout(location = 10) out float tailFade;

const float OUT = 0.16;      // душа вылетела
const float HOLD = 0.86;     // тотем потянул её назад
const float RETURN = 1.06;   // вернулась — то же TotemFormRenderer.SOUL_RETURN

float returning(float t) {
    float r = clamp((t - HOLD) / (RETURN - HOLD), 0.0, 1.0);
    return r * r * r;
}

vec3 soulOffset(float t) {
    float k = 1.0 - pow(1.0 - clamp(t / OUT, 0.0, 1.0), 3.0);
    float drift = smoothstep(OUT, HOLD, t);
    float stay = 1.0 - returning(t);
    // вверх над головой — убийца смотрит в лицо, и душа за спиной пряталась бы за телом
    return (back * height * (0.1 * k + 0.05 * drift) + vec3(0.0, height * (0.72 * k + 0.12 * drift), 0.0)) * stay;
}

void main() {
    kind = Aux.y;
    texCoord = UV0;
    tint = Tint;
    along = 0.0;
    glow = 0.0;
    fade = 1.0;
    wisp = 0.0;
    tailFade = 1.0;
    normalView = vec3(0.0, 0.0, 1.0);
    float ret = returning(time);
    vec3 side = vec3(-back.z, 0.0, back.x);
    vec3 p;
    if (Aux.y < 0.5) {
        float r = Aux.x;
        float hover = smoothstep(0.04, OUT, time) * (1.0 - ret);
        // клочья: редкие клетки отрываются вверх, тают и при возврате влетают обратно
        float start = 0.2 + 0.35 * fract(r * 5.3);
        float peel = step(0.88, r) * smoothstep(start, start + 0.35, time) * (1.0 - ret);
        vec3 drift = vec3(0.0, 0.25 + 0.35 * fract(r * 3.7), 0.0) + back * (0.05 + 0.15 * fract(r * 9.1))
                + side * (fract(r * 13.7) - 0.5) * 0.35;
        p = Pivot + (Position - Pivot) * (1.0 - 0.5 * peel) + drift * peel * height / 1.8;
        wisp = peel;
        // ноги души сходятся в призрачный хвост
        float tail = smoothstep(0.0, 0.5 * height, Position.y);
        p.xz *= mix(1.0, mix(0.35, 1.0, tail), hover);
        tailFade = mix(1.0, mix(0.1, 1.0, tail), hover);
        // колышется: волна бежит снизу вверх
        p += side * sin(p.y * 6.0 - time * 9.0 + seed * 6.28) * 0.035 * hover;
        p += back * sin(p.y * 4.3 - time * 7.0 + seed * 3.0) * 0.025 * hover;
        // рывок назад вытягивает душу вдоль пути, после возврата она чуть раздувается и гаснет
        vec3 center = vec3(0.0, height * 0.5, 0.0);
        vec3 rel = p - center;
        float stretch = sin(3.14159 * ret);
        float swell = 1.0 + 0.05 * smoothstep(RETURN, RETURN + 0.12, time);
        rel.y *= (1.0 + 0.32 * stretch) * swell;
        rel.xz *= (1.0 - 0.14 * stretch) * swell;
        p = center + rel + soulOffset(time);
        glow = exp(-abs(time - RETURN) * 11.0);
        fade = smoothstep(0.0, 0.07, time) * (1.0 - smoothstep(RETURN + 0.05, RETURN + 0.55, time));
    } else if (Aux.y < 1.5) {
        // нить от макушки тела к поясу души, живая S-образная дуга
        vec3 a = vec3(0.0, height * 0.95, 0.0);
        vec3 b = vec3(0.0, height * 0.5, 0.0) + soulOffset(time);
        vec3 axis = b - a;
        float len = max(length(axis), 1.0e-3);
        vec3 t = axis / len;
        vec3 n = normalize(cross(t, abs(t.y) < 0.95 ? vec3(0.0, 1.0, 0.0) : vec3(1.0, 0.0, 0.0)));
        vec3 bn = cross(t, n);
        float u = Position.x;
        vec3 c = a + axis * u + n * sin(3.14159 * u) * 0.14 * sin(time * 5.0 + u * 4.0) * len
                + bn * sin(6.28318 * u) * 0.06 * len;
        fade = smoothstep(0.07, 0.2, time) * (1.0 - smoothstep(RETURN - 0.1, RETURN, time));
        float radius = 0.022 * (1.0 - 0.35 * u) * fade * height / 1.8;
        p = c + (n * Position.y + bn * Position.z) * radius;
        along = u;
    } else {
        // оболочка возврата расходится от груди
        float e = clamp((time - RETURN) / 0.5, 0.0, 1.0);
        float radius = height * (0.3 + 1.1 * (1.0 - pow(1.0 - e, 3.0)));
        p = vec3(0.0, height * 0.55, 0.0) + Position * radius;
        fade = (e > 0.0 ? 1.0 : 0.0) * (1.0 - e);
        normalView = mat3(ModelViewMat * WorldMat) * Position;
    }
    vec4 view = ModelViewMat * WorldMat * vec4(p, 1.0);
    gl_Position = ProjMat * view;
    localPos = p;
    viewPos = view.xyz;
}
