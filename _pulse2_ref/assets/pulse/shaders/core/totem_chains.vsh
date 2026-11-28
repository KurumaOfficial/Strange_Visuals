#version 330
#extension GL_ARB_separate_shader_objects : require

// 1.21.11: рисуется пайплайном через VertexBatch; юниформы 1.21.4 собраны в блок TotemParams
// (пишет TotemFormRenderer), ProjMat/ModelViewMat — ванильные Projection/DynamicTransforms.

#include <minecraft:dynamictransforms.glsl>
#include <minecraft:projection.glsl>

layout(std140) uniform TotemParams {
    mat4 WorldMat;
    float time;        // секунды от сноса тотема
    float height;      // рост цели
    float girth;       // полуширина цели
    float scale;       // размер звеньев, 1 — у игрока
    float seed;
    vec3 cameraLocal;
    vec4 color;        // rgb — цвет оков, a — прозрачность из пикера
};

// Totem Effect «Оковы»: из воронки под ногами (Aux.y = 1) вылетают три цепи смерти (Aux.y = 0)
// и спиралью обвивают цель, затягиваются и дрожат от натяжения. Свет тотема рвёт их: вспышка
// (Aux.y = 3), оболочка (Aux.y = 2), звенья разлетаются, бьются о землю, отскакивают и
// рассыпаются. Координаты — от ног цели в осях мира.

layout(location = 0) in vec3 Position;   // звено: точка в осях звена (x — вдоль цепи); остальное — угол квадрата ±1 или точка сферы
layout(location = 1) in vec2 UV0;
layout(location = 2) in vec3 Pivot;      // звено: номер цепи, доля пути 0..1, поворот (0 или 1)
layout(location = 3) in vec4 Aux;        // x — случайное, y — вид
layout(location = 4) in vec3 Tint;       // звено: нормаль в осях звена


layout(location = 0) out vec2 texCoord;
layout(location = 1) out vec3 localPos;
layout(location = 2) out vec3 linkPos;
layout(location = 3) out vec3 normal;
layout(location = 4) out vec3 viewPos;
layout(location = 5) out float kind;
layout(location = 6) out float along;
layout(location = 7) out float rnd;
layout(location = 8) out float heat;
layout(location = 9) out float broken;
layout(location = 10) out float dissolve;
layout(location = 11) out float fade;

const float BREAK = 0.82;      // то же TotemFormRenderer.CHAINS_BREAK
const float LINKS = 16.0;      // то же TotemForms.CHAIN_LINKS
const float SPACING = 0.24;    // шаг звеньев при scale = 1
const float GRAVITY = 16.0;

// путь цепи c: s от 0 (земля) до 1 (у шеи), ниже нуля — под землёй
vec3 path(float c, float s, float t) {
    float tight = smoothstep(0.32, 0.6, t);
    float theta = seed * 6.2832 + c * 2.0944 + s * 1.25 * 6.2832 + 0.7 * tight;
    // у земли цепь ближе к ногам: выходит из воронки, а не из травы вокруг
    float flare = mix(0.75, 1.0, smoothstep(0.0, 0.3, s));
    float radius = mix(girth + 0.5 * scale, girth + 0.07 * scale, tight) * flare;
    float y = mix(-0.05, height * 0.86, s);
    return vec3(cos(theta) * radius, y, sin(theta) * radius);
}

mat3 rotation(vec3 axis, float angle) {
    float s = sin(angle), c = cos(angle), t = 1.0 - c;
    return mat3(t * axis.x * axis.x + c,          t * axis.x * axis.y + s * axis.z, t * axis.x * axis.z - s * axis.y,
                t * axis.x * axis.y - s * axis.z, t * axis.y * axis.y + c,          t * axis.y * axis.z + s * axis.x,
                t * axis.x * axis.z + s * axis.y, t * axis.y * axis.z - s * axis.x, t * axis.z * axis.z + c);
}

vec3 billboard(vec3 center, float size) {
    vec3 toCamera = normalize(cameraLocal - center);
    vec3 right = normalize(cross(vec3(0.0, 1.0, 0.0), toCamera) + vec3(1.0e-4, 0.0, 0.0));
    vec3 up = cross(toCamera, right);
    return center + (right * Position.x + up * Position.y) * size;
}

void main() {
    kind = Aux.y;
    rnd = Aux.x;
    texCoord = Position.xy;
    linkPos = Position;
    along = Pivot.y;
    heat = 0.0;
    broken = 0.0;
    dissolve = 0.0;
    fade = 1.0;
    normal = Position;
    vec3 p;
    if (Aux.y < 0.5) {
        float c = Pivot.x, s = Pivot.y;
        float r = Aux.x, r2 = fract(r * 7.13), r3 = fract(r * 3.71), r4 = fract(r * 11.3);
        // цепь выползает из земли: голова идёт по спирали, звенья — за ней
        float grow = 1.0 - pow(1.0 - clamp((time - 0.03 * c) / 0.42, 0.0, 1.0), 3.0);
        float q = s - (1.0 - grow) * 1.05;
        float tb = BREAK + 0.05 * r;
        float poseT = min(time, tb);
        vec3 center = path(c, q, poseT);
        vec3 t = normalize(path(c, q + 0.01, poseT) - path(c, q - 0.01, poseT));
        vec3 n = normalize(cross(t, vec3(0.0, 1.0, 0.0)));
        vec3 b = cross(n, t);
        if (Pivot.z > 0.5) {
            vec3 k = n;
            n = b;
            b = -k;
        }
        float actual = length(path(c, 1.0, poseT) - path(c, 0.98, poseT)) / 0.02 / (LINKS - 1.0);
        float stretch = clamp(actual / (SPACING * scale), 0.75, 1.35);
        vec3 x = t * stretch * scale, y = n * scale, z = b * scale;
        // натяжение: цепи дрожат перед разрывом
        float shake = smoothstep(0.45, BREAK, poseT);
        center += vec3(sin(time * 70.0 + s * 30.0 + c), sin(time * 63.0 + s * 21.0), cos(time * 67.0 + s * 25.0 + c)) * 0.008 * scale * shake;
        float visible = step(-0.03, q);
        heat = smoothstep(0.6, BREAK, time);
        float tau = time - tb;
        if (tau > 0.0) {
            // звено отлетает от тела, падает, один раз отскакивает и скользит
            vec3 radial = normalize(vec3(center.x, 0.0, center.z) + vec3(1.0e-4));
            vec3 vh = radial * (2.4 + 2.0 * r2) * scale + t * (r4 - 0.5) * scale;
            float vy = (1.5 + 2.0 * r3) * scale;
            float rest = 0.04 * scale;
            float y0 = max(center.y - rest, 0.0);
            float land = (vy + sqrt(vy * vy + 2.0 * GRAVITY * y0)) / GRAVITY;
            float bounce = 0.3 * (GRAVITY * land - vy);
            float land2 = land + 2.0 * bounce / GRAVITY;
            float t1 = min(tau, land);
            float t2 = clamp(tau - land, 0.0, land2 - land);
            float t3 = max(tau - land2, 0.0);
            float run = t1 + 0.4 * t2 + 0.06 * (1.0 - exp(-t3 * 8.0));
            float yy = tau < land ? center.y + vy * t1 - 0.5 * GRAVITY * t1 * t1
                                  : rest + bounce * t2 - 0.5 * GRAVITY * t2 * t2;
            center = vec3(center.x + vh.x * run, yy, center.z + vh.z * run);
            vec3 axis = normalize(vec3(r2 - 0.5, r3 - 0.5, r4 - 0.5) + vec3(1.0e-3));
            mat3 spin = rotation(axis, (8.0 + 10.0 * r) * (t1 + 0.5 * t2));
            x = spin * x;
            y = spin * y;
            z = spin * z;
            broken = 1.0;
            heat = exp(-tau * 2.5);
            dissolve = smoothstep(0.55 + 0.35 * r, 1.25 + 0.2 * r, tau);
        }
        p = center + (x * Position.x + y * Position.y + z * Position.z) * visible;
        normal = normalize(t * Tint.x + (y / scale) * Tint.y + (z / scale) * Tint.z);
        if (tau > 0.0) normal = normalize(x * Tint.x / (stretch * scale) + y * Tint.y / scale + z * Tint.z / scale);
    } else if (Aux.y < 1.5) {
        // воронка открывается под ногами и закрывается после разрыва
        float open = smoothstep(0.0, 0.18, time);
        fade = open * (1.0 - smoothstep(BREAK, BREAK + 0.45, time));
        float radius = (girth + 0.75 * scale) * (0.45 + 0.55 * open);
        p = vec3(Position.x * radius, 0.03, Position.y * radius);
    } else if (Aux.y < 2.5) {
        float e = clamp((time - BREAK) / 0.45, 0.0, 1.0);
        float radius = height * (0.25 + 1.2 * (1.0 - pow(1.0 - e, 3.0)));
        p = vec3(0.0, height * 0.55, 0.0) + Position * radius;
        fade = (e > 0.0 ? 1.0 : 0.0) * (1.0 - e);
        normal = mat3(ModelViewMat * WorldMat) * Position;
    } else {
        float flash = time > BREAK ? exp(-(time - BREAK) * 6.0) : smoothstep(BREAK - 0.18, BREAK, time) * 0.5;
        fade = flash;
        p = billboard(vec3(0.0, height * 0.55, 0.0), height * (0.45 + 0.8 * flash));
    }
    vec4 view = ModelViewMat * WorldMat * vec4(p, 1.0);
    gl_Position = ProjMat * view;
    localPos = p;
    viewPos = view.xyz;
}
