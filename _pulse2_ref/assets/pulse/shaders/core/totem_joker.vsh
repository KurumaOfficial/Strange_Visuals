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
    float scale;       // размер карт, 1 — у игрока
    float seed;
    float lookYaw;     // куда смотрела цель при сносе, atan2(x, z): от первого лица веер — там
    vec3 cameraLocal;
    vec4 color;        // rgb — цвет рубашки, a — прозрачность из пикера
    vec4 spriteRect;   // UV картинки тотема в атласе: u0, v0, u1, v1
    float hasSprite;
};

// Totem Effect «Джокер»: из груди цели вылетает колода и вихрем крутится вокруг тела, карты
// кувыркаются, мелькают масти. Вихрь сжимается в веер рубашками к зрителю — за спиной цели, а от
// первого лица перед глазами. Центральная карта выходит из веера, переворачивается — джокер с
// тотемом. Веер разлетается, карты планируют на землю и тают. Aux.y: 0 — карта, 1 — вспышка
// джокера, 2 — ореол за ним. Координаты — от ног цели в осях мира.

layout(location = 0) in vec3 Position;   // угол карты или квадрата ±1
layout(location = 1) in vec2 UV0;
layout(location = 2) in vec3 Pivot;      // номер карты (0 — джокер), масть 0..3, достоинство 1..10
layout(location = 3) in vec4 Aux;        // x — случайное, y — вид, z — доля колоды
layout(location = 4) in vec3 Tint;       // ещё три случайных карты


layout(location = 0) out vec2 texCoord;
layout(location = 1) out vec3 normal;
layout(location = 2) out vec3 viewPos;
layout(location = 3) out float kind;
layout(location = 4) out float suit;
layout(location = 5) out float rank;
layout(location = 6) out float joker;
layout(location = 7) out float revealed;
layout(location = 8) out float dissolve;
layout(location = 9) out float fade;
layout(location = 10) out float rnd;

const float GATHER = 1.0;    // вихрь начинает сходиться в веер
const float FAN = 1.32;      // веер собран, джокер выходит
const float FLIP = 1.42;     // джокер начинает переворот
const float REVEAL = 1.6;    // то же TotemFormRenderer.JOKER_REVEAL
const float SCATTER = 2.0;   // то же TotemFormRenderer.JOKER_SCATTER
const float FADE_OUT = 2.05; // джокер тает
const float TAU = 6.2831853;
const float CARDS = 32.0;    // то же TotemForms.CARDS
const vec3 UP = vec3(0.0, 1.0, 0.0);
const vec2 CARD = vec2(0.15, 0.21);

float easeOutBack(float x) {
    float k = x - 1.0;
    return 1.0 + 2.70158 * k * k * k + 1.70158 * k * k;
}

mat3 rotation(vec3 axis, float angle) {
    float s = sin(angle), c = cos(angle), t = 1.0 - c;
    return mat3(t * axis.x * axis.x + c,          t * axis.x * axis.y + s * axis.z, t * axis.x * axis.z - s * axis.y,
                t * axis.x * axis.y - s * axis.z, t * axis.y * axis.y + c,          t * axis.y * axis.z + s * axis.x,
                t * axis.x * axis.z + s * axis.y, t * axis.y * axis.z - s * axis.x, t * axis.z * axis.z + c);
}

// веер: центр, нормаль к зрителю, ось вправо; third — 1, если камера снаружи цели
float third;
vec3 fanPivot, fanNormal, fanRight;

void fanFrame() {
    vec2 ground = cameraLocal.xz;
    float d = length(ground);
    third = smoothstep(0.5, 1.2, d);
    vec3 look = vec3(sin(lookYaw), 0.0, cos(lookYaw));
    vec3 toCamera = d > 1.0e-3 ? vec3(ground.x, 0.0, ground.y) / d : -look;
    fanNormal = normalize(mix(-look, toCamera, third) + vec3(1.0e-4, 0.0, 0.0));
    fanRight = normalize(cross(UP, fanNormal));
    // снаружи — за спиной цели; от первого лица — перед глазами, чуть ниже взгляда
    vec3 behind = vec3(0.0, height * 0.55, 0.0) - fanNormal * (girth + 0.18 * scale);
    vec3 front = vec3(0.0, height * 0.9 - 0.45, 0.0) + look * 1.55;
    fanPivot = mix(front, behind, third);
}

float fanRadius() {
    return (0.5 * scale + CARD.y * scale) * (1.0 + 0.03 * sin((time - FAN) * 6.0) * step(FAN, time));
}

// карта в веере: j — её место среди 31 обычной (0..1), рубашкой к зрителю
void fanSlot(float j, out vec3 c, out vec3 ax, out vec3 ay) {
    float phi = mix(-1.32, 1.32, j);
    vec3 dir = sin(phi) * fanRight + cos(phi) * UP;
    c = fanPivot + dir * fanRadius() + fanNormal * (0.0035 * scale * j * (CARDS - 2.0));
    ax = -(cos(phi) * fanRight - sin(phi) * UP);
    ay = dir;
}

// вихрь вокруг тела: карта кувыркается вокруг касательной к своему кругу
void orbit(float t, out vec3 c, out vec3 ax, out vec3 ay) {
    float theta = Aux.x * TAU + seed * TAU + t * (4.0 + 1.6 * Tint.x);
    float y = (0.06 + 0.86 * Tint.z) * height + 0.16 * scale * sin(t * 3.1 + Aux.x * TAU);
    float rho = (girth + (0.38 + 0.3 * Tint.y) * scale) * (0.85 + 0.3 * y / max(height, 0.3));
    vec3 radial = vec3(cos(theta), 0.0, sin(theta));
    c = radial * rho + vec3(0.0, y, 0.0);
    float flip = t * (6.0 + 5.0 * Tint.x) + Tint.y * TAU;
    ax = vec3(-sin(theta), 0.0, cos(theta));
    ay = normalize(cos(flip) * UP + sin(flip) * radial);
}

// джокер после выхода из веера: над головой цели, лицом к зрителю
vec3 jokerSpot() {
    vec3 above = fanPivot + UP * (fanRadius() + 0.5 * scale) + fanNormal * 0.42 * scale;
    vec3 eyes = fanPivot + UP * fanRadius() * 0.75 + fanNormal * 0.35;
    return mix(eyes, above, third);
}

void cardPose(out vec3 c, out vec3 ax, out vec3 ay, out float size) {
    bool isJoker = Pivot.x < 0.5;
    float born = 0.02 + 0.36 * fract(Pivot.x * 0.618034 + 0.3);
    float since = time - born;
    size = 0.0;
    c = vec3(0.0, height * 0.62, 0.0);
    ax = fanRight;
    ay = UP;
    if (since < 0.0) return;

    // из колоды у груди — в вихрь
    vec3 oc, ox, oy;
    orbit(time, oc, ox, oy);
    float out_ = clamp(since / 0.3, 0.0, 1.0);
    float e = 1.0 - pow(1.0 - out_, 3.0);
    vec3 deck = vec3(0.0, height * 0.62, 0.0);
    c = mix(deck, oc, e);
    ax = normalize(mix(fanRight, ox, e) + vec3(1.0e-4));
    ay = mix(UP, oy, e);
    size = mix(0.4, 1.0, e);

    // вихрь сходится в веер
    vec3 sc, sx, sy;
    float j = clamp((Pivot.x - 1.0) / (CARDS - 2.0), 0.0, 1.0);
    if (isJoker) {
        sc = fanPivot + UP * fanRadius() + fanNormal * (0.0035 * scale * (CARDS - 2.0) + 0.012 * scale);
        sx = -fanRight;
        sy = UP;
    } else {
        fanSlot(j, sc, sx, sy);
    }
    float start = GATHER + 0.12 * fract(Pivot.x * 0.37);
    float g = smoothstep(start, FAN, time);
    c = mix(c, sc, g);
    ax = normalize(mix(ax, sx, g) + vec3(1.0e-4));
    ay = mix(ay, sy, g);

    if (isJoker) {
        // выходит из веера, растёт и переворачивается лицом
        float rise = smoothstep(FAN, FAN + 0.16, time);
        c = mix(c, jokerSpot(), easeOutBack(rise));
        size *= mix(1.0, 1.75, rise);
        float sway = 0.12 * sin((time - REVEAL) * 3.0) * smoothstep(REVEAL, REVEAL + 0.3, time);
        float angle = 3.14159 * smoothstep(FLIP, REVEAL + 0.02, time) + sway;
        ax = cos(angle) * -fanRight + sin(angle) * fanNormal;
        ay = UP;
        c.y += 0.03 * scale * sin((time - REVEAL) * 4.0) * step(REVEAL, time);
        size *= 1.0 + 0.15 * smoothstep(FADE_OUT, FADE_OUT + 0.35, time);
        return;
    }

    // веер разлетается: карта летит наружу, тормозит о воздух и планирует, покачиваясь
    float tau = time - SCATTER - 0.05 * fract(Pivot.x * 0.29);
    if (tau > 0.0) {
        vec3 dir = ay;
        vec3 v = (dir * (1.5 + 1.3 * Tint.x) + fanNormal * (1.2 * (Tint.y - 0.35)) + UP * (0.9 + 0.9 * Tint.z)) * scale;
        float k = 2.4;
        float e2 = (1.0 - exp(-k * tau)) / k;
        c += v * e2 - UP * 1.15 * scale * (tau - e2);
        c += cross(UP, normalize(v + vec3(1.0e-4))) * sin(tau * 5.5 + Aux.x * TAU) * 0.15 * scale * min(tau, 1.0);
        c.y = max(c.y, 0.02);
        vec3 axis = normalize(vec3(Tint.x - 0.5, Tint.y - 0.5, Tint.z - 0.5) + vec3(1.0e-3));
        mat3 spin = rotation(axis, tau * (5.0 + 7.0 * Aux.x));
        ax = spin * ax;
        ay = spin * ay;
        dissolve = smoothstep(0.6 + 0.35 * Aux.x, 1.0 + 0.35 * Aux.x, tau);
    }
}

vec3 billboard(vec3 center, float extent) {
    vec3 toCamera = normalize(cameraLocal - center);
    vec3 right = normalize(cross(UP, toCamera) + vec3(1.0e-4, 0.0, 0.0));
    vec3 up = cross(toCamera, right);
    return center + (right * Position.x + up * Position.y) * extent;
}

void main() {
    kind = Aux.y;
    rnd = Aux.x;
    suit = Pivot.y;
    rank = Pivot.z;
    joker = 1.0 - step(0.5, Pivot.x);
    revealed = step(FLIP, time);
    dissolve = 0.0;
    fade = 1.0;
    texCoord = Position.xy;
    fanFrame();
    vec3 p;
    if (Aux.y < 0.5) {
        vec3 c, ax, ay;
        float size;
        cardPose(c, ax, ay, size);
        ay = normalize(ay - ax * dot(ax, ay));
        if (joker > 0.5) dissolve = smoothstep(FADE_OUT, FADE_OUT + 0.35, time);
        p = c + (ax * Position.x * CARD.x + ay * Position.y * CARD.y) * size * scale;
        normal = mat3(ModelViewMat * WorldMat) * cross(ax, ay);
    } else {
        // свет джокера: позиция — та же, что у карты джокера после выхода
        vec3 spot = jokerSpot() - fanNormal * 0.02 * scale;
        if (Aux.y < 1.5) {
            float since = time - REVEAL;
            float flash = since > 0.0 ? exp(-since * 6.0) : smoothstep(REVEAL - 0.1, REVEAL, time) * 0.5;
            fade = flash;
            p = billboard(spot, (0.55 + 0.9 * flash) * scale);
        } else {
            fade = smoothstep(REVEAL - 0.08, REVEAL + 0.1, time) * (1.0 - smoothstep(FADE_OUT, FADE_OUT + 0.3, time));
            p = billboard(spot, 0.75 * scale);
        }
        normal = vec3(0.0, 0.0, 1.0);
    }
    vec4 view = ModelViewMat * WorldMat * vec4(p, 1.0);
    gl_Position = ProjMat * view;
    viewPos = view.xyz;
}
