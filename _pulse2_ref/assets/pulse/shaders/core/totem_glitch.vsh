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
    float scale;
    float seed;
    vec3 cameraLocal;  // камера в осях снимка
    float drawPass;
    vec3 ghost;        // эхо: откуда сходится копия
    vec4 color;        // rgb — цвет сбоя, a — прозрачность из пикера
};

// Totem Effect «Сбой»: реальность откатывает сохранение. Снимок цели с бронёй (Aux.y = 0)
// рисуется проходами drawPass: 0 — порванные слои: горизонтальные полосы тела дёргаются вбок,
// неподвинутые не рисуются — там видна сама цель; 1, 2 — красная и голубая копии аберрации,
// после щелчка проход 1 — вспышка контура; 3–5 — эхо: копии с прошлых мест цели (ghost)
// рывками, как с пропущенными кадрами, сходятся в тело к щелчку SNAP. Осколки-пиксели
// (Aux.y = 1) скачут вокруг и втягиваются в тело, уголки рамки выделения (Aux.y = 2) дёргаются
// вокруг цели, после щелчка снизу вверх проходит полоса скана (Aux.y = 3).
// Координаты — от ног цели в осях снимка.

layout(location = 0) in vec3 Position;   // тело: вершина клетки; осколок — угол ±1; уголок, скан — x вдоль, y ±1 поперёк
layout(location = 1) in vec2 UV0;
layout(location = 2) in vec3 Pivot;      // тело: центр клетки; осколок — случайные; уголок — знаки угла рамки
layout(location = 3) in vec4 Aux;        // x — случайное, y — вид
layout(location = 4) in vec3 Tint;       // тело: оттенок вершины; уголок — направление от угла


layout(location = 0) out vec2 texCoord;
layout(location = 1) out vec3 localPos;
layout(location = 2) out vec3 viewPos;
layout(location = 3) out vec3 tint;
layout(location = 4) out float kind;
layout(location = 5) out float fade;
layout(location = 6) out float glitch;
layout(location = 7) out float shade;

const float SNAP = 1.15;   // щелчок — то же TotemFormRenderer.GLITCH_SNAP
const float FPS = 15.0;    // сбой дёргается кадрами, не плавно
const float TAU = 6.28318;

float hash(float n) {
    return fract(sin(n * 12.9898 + seed * 78.233) * 43758.5453);
}

float hash2(float a, float b) {
    return hash(a * 157.31 + b * 17.17);
}

// сила сбоя: всплеск со сноса, редкие удары, нарастает к щелчку и обрывается на нём
float intensity(float t, float frame) {
    float on = smoothstep(0.0, 0.03, t) * (1.0 - step(SNAP, t));
    float spike = step(0.72, hash2(frame, 3.0)) * 0.7;
    float ramp = smoothstep(0.6, SNAP, t) * 0.5;
    return on * clamp(0.3 + exp(-t * 5.0) + spike + ramp, 0.0, 1.4);
}

// вправо по экрану: сбой рвёт картинку по горизонтали кадра
vec3 screenRight(vec3 at) {
    vec3 toCam = cameraLocal - at;
    vec2 h = vec2(toCam.z, -toCam.x);
    float l = length(h);
    return l > 1.0e-4 ? vec3(h.x / l, 0.0, h.y / l) : vec3(1.0, 0.0, 0.0);
}

// поперёк полосы толщиной в кадре: dir — вдоль полосы
vec3 across(vec3 at, vec3 dir) {
    vec3 n = cross(dir, cameraLocal - at);
    float l = length(n);
    return l > 1.0e-5 ? n / l : vec3(0.0, 1.0, 0.0);
}

vec3 body(float frame, float g) {
    float unit = height / 1.8;
    vec3 center = vec3(0.0, height * 0.5, 0.0);
    vec3 right = screenRight(center);
    // полоса тела: число полос меняется с кадром, клетка двигается целиком
    float bands = 7.0 + floor(hash2(frame, 1.0) * 9.0);
    float band = floor(Pivot.y / max(height, 0.1) * bands + hash2(frame, 2.0));
    float moved = step(1.0 - 0.55 * g, hash2(band, frame));
    float side = hash2(band + 31.0, frame) < 0.5 ? -1.0 : 1.0;
    float amount = (0.07 + 0.28 * hash2(band + 57.0, frame) * g) * unit;
    vec3 shift = right * side * amount * moved
            + vec3(0.0, (hash2(band + 83.0, frame) - 0.5) * 0.04 * unit * moved, 0.0);

    if (drawPass < 0.5) {
        fade = 1.0;
        // неподвинутая клетка схлопывается в точку: на её месте видна сама цель
        return moved > 0.5 && g > 0.0 ? Position + shift : Pivot;
    }
    if (drawPass < 2.5) {
        if (time >= SNAP) {
            // щелчок: контур вспыхивает и гаснет
            fade = drawPass < 1.5 ? exp(-(time - SNAP) * 14.0) : 0.0;
            return center + (Position - center) * 1.03;
        }
        float split = drawPass < 1.5 ? -1.0 : 1.0;
        fade = smoothstep(0.15, 0.5, g);
        // копия чуть дальше от камеры: тело её закрывает, видна только кайма по контуру
        vec3 away = normalize(center - cameraLocal) * 0.06 * unit;
        return Position + shift + right * split * (0.025 + 0.06 * g) * unit + away;
    }
    // эхо: стоит на месте, потом рывками сходится в тело
    float k = drawPass - 3.0;
    float appear = 0.05 + 0.06 * k;
    float u = clamp((time - 0.42) / (SNAP - 0.42), 0.0, 1.0);
    float steps = 6.0;
    float stepped = clamp(floor(u * steps + hash2(frame, 11.0 + k) * 0.9) / steps, 0.0, 1.0);
    float twitch = step(0.6, hash2(frame, 41.0 + k)) * (hash2(frame, 21.0 + k) - 0.5) * 0.14 * unit;
    float flicker = 0.55 + 0.45 * step(0.25, hash2(frame, 61.0 + k));
    fade = step(appear, time) * (1.0 - step(SNAP, time)) * flicker;
    return Position + ghost * (1.0 - stepped) + right * twitch;
}

vec3 shardPoint(float frame) {
    float r1 = Pivot.x, r2 = Pivot.y, r3 = Pivot.z, r4 = Aux.x;
    // перескакивает раз в 2–4 кадра на новое место вокруг цели
    float hop = floor(frame / (2.0 + floor(r4 * 3.0)) + r1 * 7.0);
    float angle = TAU * hash2(hop, r1 * 91.0);
    float radius = girth + (0.1 + 0.55 * hash2(hop, r2 * 53.0)) * scale;
    vec3 c = vec3(cos(angle) * radius, hash2(hop, r3 * 37.0) * height * 1.1, sin(angle) * radius);
    // к щелчку втягиваются в тело
    float pull = smoothstep(SNAP - 0.28, SNAP, time);
    c = mix(c, vec3(0.0, height * (0.25 + 0.5 * r3), 0.0), pull * pull);
    // часть — вытянутые полоски, как сорванные строки
    float w = (0.025 + 0.06 * r2) * scale * (r4 > 0.6 ? 2.5 : 1.0) * (1.0 - 0.6 * pull);
    float h = (0.025 + 0.05 * r3) * scale * (1.0 - 0.6 * pull);
    vec3 toCam = cameraLocal - c;
    vec3 right = normalize(abs(toCam.x) + abs(toCam.z) > 1.0e-4 ? vec3(toCam.z, 0.0, -toCam.x) : vec3(1.0, 0.0, 0.0));
    vec3 up = normalize(cross(toCam, right));
    fade = step(0.04, time) * (1.0 - step(SNAP, time)) * step(0.35, hash2(frame, r4 * 77.0));
    shade = hash2(floor(r1 * 17.0), 5.0);
    return c + right * Position.x * w + up * Position.y * h;
}

vec3 bracketPoint(float frame, float g) {
    // рамка выделения дёргается со сбоем, к щелчку плотно обжимает тело
    float tight = smoothstep(SNAP - 0.15, SNAP, time);
    float reach = (girth + 0.2 * scale) * (1.0 - 0.25 * tight);
    float top = height + 0.12 * scale * (1.0 - tight);
    vec3 jitter = vec3(hash2(frame, 71.0) - 0.5, 0.0, hash2(frame, 73.0) - 0.5) * 0.08 * g * scale;
    vec3 corner = vec3(Pivot.x * reach, Pivot.y * top, Pivot.z * reach) + jitter;
    vec3 c = corner + Tint * Position.x * 0.2 * scale;
    float flicker = time < 0.3 ? step(0.3, hash2(frame, 81.0)) : 1.0;
    fade = smoothstep(0.03, 0.08, time) * flicker * (1.0 - smoothstep(SNAP, SNAP + 0.08, time));
    shade = 1.0;
    return c + across(c, Tint) * Position.y * 0.012 * scale;
}

vec3 scanPoint() {
    // после щелчка снизу вверх проходит полоса: тело загружено заново
    float s = clamp((time - SNAP) / 0.3, 0.0, 1.0);
    float y = height * 1.05 * (1.0 - (1.0 - s) * (1.0 - s));
    float radius = girth + 0.1 * scale;
    float angle = Position.x * TAU;
    fade = step(SNAP, time) * (1.0 - smoothstep(0.75, 1.0, s));
    shade = 1.0;
    return vec3(cos(angle) * radius, y + Position.y * 0.015 * scale, sin(angle) * radius);
}

void main() {
    kind = Aux.y;
    texCoord = UV0;
    tint = Tint;
    fade = 0.0;
    shade = 0.0;
    float frame = floor(time * FPS);
    glitch = intensity(time, frame);
    vec3 p;
    if (Aux.y < 0.5) {
        p = body(frame, glitch);
    } else if (Aux.y < 1.5) {
        p = shardPoint(frame);
    } else if (Aux.y < 2.5) {
        p = bracketPoint(frame, glitch);
    } else {
        p = scanPoint();
    }
    vec4 view = ModelViewMat * WorldMat * vec4(p, 1.0);
    gl_Position = ProjMat * view;
    localPos = p;
    viewPos = view.xyz;
}
