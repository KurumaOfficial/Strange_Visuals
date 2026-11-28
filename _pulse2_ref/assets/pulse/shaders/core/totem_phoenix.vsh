#version 330
#extension GL_ARB_separate_shader_objects : require

// 1.21.11: рисуется пайплайном через VertexBatch; юниформы 1.21.4 собраны в блок TotemParams
// (пишет TotemFormRenderer), ProjMat/ModelViewMat — ванильные Projection/DynamicTransforms.

#include <minecraft:dynamictransforms.glsl>
#include <minecraft:projection.glsl>

layout(std140) uniform TotemParams {
    mat4 WorldMat;
    float time;        // секунды от сноса тотема
    vec3 cameraLocal;  // камера в тех же осях
    vec4 color;        // rgb — цвет пламени, a — прозрачность из пикера
};

// Totem Effect «Феникс»: из спины вырываются огненные крылья. Перья (Aux.y = 0) растут от
// плеча к кончику, крылья раскрываются, бьют вниз и парят; потом перья по одному срываются —
// кончики первыми, — кружат вниз и догорают. Свечение (Aux.y = 1) — мягкие пятна за крыльями.
// Координаты — от ног цели в осях тела (+Z — вперёд, +X — наружу у стороны +1), рост — 1.8.

layout(location = 0) in vec3 Position;   // перо: x — доля длины 0..1, y — поперёк -1..1; свечение: угол квадрата ±1
layout(location = 1) in vec2 UV0;
layout(location = 2) in vec3 Pivot;      // перо: место на руке крыла 0..1, угол в плоскости крыла (рад), длина
layout(location = 3) in vec4 Aux;        // x — случайное, y — вид, z — ряд (0 — маховые, 1 — второстепенные, 2 — кроющие)
layout(location = 4) in vec3 Tint;       // x — сторона ±1, y — полуширина пера, z — слой (сдвиг назад от плоскости)


layout(location = 0) out vec2 texCoord;
layout(location = 1) out vec3 viewPos;
layout(location = 2) out float kind;
layout(location = 3) out float rnd;
layout(location = 4) out float life;
layout(location = 5) out float burnt;

const float SPAN = 1.35;  // то же TotemForms.PHOENIX_SPAN

float easeOutBack(float x) {
    float k = x - 1.0;
    return 1.0 + 2.70158 * k * k * k + 1.70158 * k * k;
}

// те же функции, что TotemForms.phoenixOpen / phoenixFlap / phoenixPoint
float openAt(float t) {
    return easeOutBack(clamp(t / 0.34, 0.0, 1.0));
}

float flapAt(float t) {
    float b = mix(-0.2, 0.62, smoothstep(0.0, 0.32, t));
    b = mix(b, -0.5, smoothstep(0.42, 0.6, t));
    b = mix(b, 0.18, smoothstep(0.6, 1.0, t));
    return b + 0.12 * sin((t - 1.0) * 5.0) * smoothstep(0.95, 1.25, t);
}

vec3 arm(float t) {
    return vec3(SPAN * t, SPAN * 0.42 * t * (1.0 - 0.6 * t) - 0.04, 0.0);
}

// точка плоскости крыла (x — наружу, y — вверх, z — назад от плоскости) в осях тела
vec3 wingToBody(vec3 w, float side, float t) {
    float alpha = (1.0 - openAt(t)) * 1.35 + 0.34;
    float beta = flapAt(t);
    float cb = cos(beta), sb = sin(beta);
    // взмах — поворот вокруг оси «вперёд», сложение — вокруг вертикали к спине
    vec3 p = vec3(w.x * cb - w.y * sb, w.x * sb + w.y * cb, -w.z);
    float ca = cos(alpha), sa = sin(alpha);
    p = vec3(p.x * ca + p.z * sa, p.y, -p.x * sa + p.z * ca);
    return vec3(side * 0.13 + side * p.x, 1.33 + p.y, -0.17 + p.z);
}

mat3 rotation(vec3 axis, float angle) {
    float s = sin(angle), c = cos(angle), t = 1.0 - c;
    return mat3(t * axis.x * axis.x + c,          t * axis.x * axis.y + s * axis.z, t * axis.x * axis.z - s * axis.y,
                t * axis.x * axis.y - s * axis.z, t * axis.y * axis.y + c,          t * axis.y * axis.z + s * axis.x,
                t * axis.x * axis.z + s * axis.y, t * axis.y * axis.z - s * axis.x, t * axis.z * axis.z + c);
}

void main() {
    kind = Aux.y;
    rnd = Aux.x;
    texCoord = UV0;
    life = 1.0;
    burnt = 0.0;
    float side = Tint.x;
    vec3 p;
    if (Aux.y < 0.5) {
        float t = Pivot.x;
        float row = Aux.z;
        // перья вырастают от плеча к кончику
        float grow = smoothstep(0.02 + t * 0.14, 0.2 + t * 0.14, time);
        // срываются кончики маховых первыми, кроющие у плеча — последними
        float order = mix(1.0 - t, Aux.x, 0.45) * 0.8 + row * 0.1;
        float detach = 1.45 + 0.8 * order;
        float tau = max(time - detach, 0.0);
        float poseT = min(time, detach);

        float angle = Pivot.y + 0.05 * sin(time * 7.0 + Aux.x * 23.0) * Position.x;
        vec3 dir = vec3(cos(angle), sin(angle), 0.0);
        vec3 across = vec3(-dir.y, dir.x, 0.0);
        float length = Pivot.z * grow;
        float u = Position.x;
        // перо загибается назад к кончику — крыло выпуклое, а не плоское
        vec3 offset = dir * (u * length) + across * (Position.y * Tint.y * grow)
                + vec3(0.0, 0.0, Tint.z + 0.14 * u * u * length);
        vec3 root = wingToBody(arm(t), side, poseT);
        vec3 rel = wingToBody(arm(t) + offset, side, poseT) - root;
        if (tau > 0.0) {
            // сорванное перо кувыркается, его сносит наружу и вниз, качает из стороны в сторону
            vec3 axis = normalize(vec3(Aux.x - 0.5, 0.7, fract(Aux.x * 7.3) - 0.5));
            rel = rotation(axis, tau * (2.2 + 2.5 * fract(Aux.x * 3.1))) * rel;
            float sway = min(tau * 2.0, 1.0);
            root += vec3(side * 0.3 * tau, -(0.35 * tau + 0.6 * tau * tau), -0.2 * tau)
                    + vec3(sin(tau * 4.5 + Aux.x * 9.0) * 0.14, 0.0, cos(tau * 3.7 + Aux.x * 5.0) * 0.1) * sway;
            burnt = clamp(tau / (0.55 + 0.4 * Aux.x), 0.0, 1.0);
            rel *= 1.0 - 0.45 * burnt;
        }
        p = root + rel;
        life = grow * (1.0 - burnt);
    } else {
        // свечение за серединой крыла, к камере лицом
        float open = clamp(openAt(time), 0.0, 1.0);
        vec3 center = wingToBody(arm(0.5) + vec3(0.0, -0.45, 0.08), side, time);
        float size = 1.15 * open * (1.0 - smoothstep(1.6, 2.4, time));
        vec3 toCamera = normalize(cameraLocal - center);
        vec3 right = normalize(cross(vec3(0.0, 1.0, 0.0), toCamera) + vec3(1.0e-4, 0.0, 0.0));
        vec3 up = cross(toCamera, right);
        p = center + (right * Position.x + up * Position.y) * size;
        life = open;
    }
    vec4 view = ModelViewMat * WorldMat * vec4(p, 1.0);
    gl_Position = ProjMat * view;
    viewPos = view.xyz;
}
