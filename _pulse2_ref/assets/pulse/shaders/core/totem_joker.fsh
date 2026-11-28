#version 330
#extension GL_ARB_separate_shader_objects : require

// 1.21.11: рисуется пайплайном через VertexBatch; юниформы 1.21.4 собраны в блок TotemParams
// (пишет TotemFormRenderer), ProjMat/ModelViewMat — ванильные Projection/DynamicTransforms.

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

// Totem Effect «Джокер»: карта со скруглёнными углами. Лицо — бумага, рамка и масти по
// раскладке достоинства (нижние вверх ногами, как у настоящих карт), рубашка — цвет из пикера с
// косой решёткой и ромбом-гербом. У джокера до переворота рубашка с обеих сторон, после — золотая
// рамка, снесённый тотем из атласа предметов и звёзды по углам. Вспышка и ореол — золотой свет.

uniform sampler2D Sampler0;   // атлас с картинкой снесённого тотема

layout(location = 0) in vec2 texCoord;
layout(location = 1) in vec3 normal;
layout(location = 2) in vec3 viewPos;
layout(location = 3) in float kind;
layout(location = 4) in float suit;
layout(location = 5) in float rank;
layout(location = 6) in float joker;
layout(location = 7) in float revealed;
layout(location = 8) in float dissolve;
layout(location = 9) in float fade;
layout(location = 10) in float rnd;
layout(location = 0) out vec4 fragColor;

const float ASPECT = 0.714;
const vec3 PAPER = vec3(0.97, 0.955, 0.925);
const vec3 RED = vec3(0.8, 0.07, 0.13);
const vec3 INK = vec3(0.09, 0.09, 0.12);
const vec3 GOLD = vec3(1.0, 0.78, 0.33);

// раскладка мастей 2..10: x — колонка -1..1, y — ряд -1..1
const vec2 PIPS[54] = vec2[54](
    vec2(0, 1), vec2(0, -1),
    vec2(0, 1), vec2(0, 0), vec2(0, -1),
    vec2(-1, 1), vec2(1, 1), vec2(-1, -1), vec2(1, -1),
    vec2(-1, 1), vec2(1, 1), vec2(-1, -1), vec2(1, -1), vec2(0, 0),
    vec2(-1, 1), vec2(1, 1), vec2(-1, 0), vec2(1, 0), vec2(-1, -1), vec2(1, -1),
    vec2(-1, 1), vec2(1, 1), vec2(-1, 0), vec2(1, 0), vec2(-1, -1), vec2(1, -1), vec2(0, 0.5),
    vec2(-1, 1), vec2(1, 1), vec2(-1, 0), vec2(1, 0), vec2(-1, -1), vec2(1, -1), vec2(0, 0.5), vec2(0, -0.5),
    vec2(-1, 1), vec2(1, 1), vec2(-1, 0.333), vec2(1, 0.333), vec2(-1, -0.333), vec2(1, -0.333), vec2(-1, -1), vec2(1, -1), vec2(0, 0),
    vec2(-1, 1), vec2(1, 1), vec2(-1, 0.333), vec2(1, 0.333), vec2(-1, -0.333), vec2(1, -0.333), vec2(-1, -1), vec2(1, -1), vec2(0, 0.667), vec2(0, -0.667)
);
const int PIP_START[11] = int[11](0, 0, 0, 2, 5, 9, 14, 20, 27, 35, 44);

float hash3(vec3 p) {
    return fract(sin(dot(p, vec3(127.1, 311.7, 74.7))) * 43758.5453);
}

float p_noise2(vec2 p) {
    vec2 i = floor(p);
    vec2 f = fract(p);
    f = f * f * (3.0 - 2.0 * f);
    float a = hash3(vec3(i, rnd)), b = hash3(vec3(i + vec2(1, 0), rnd));
    float c = hash3(vec3(i + vec2(0, 1), rnd)), d = hash3(vec3(i + vec2(1, 1), rnd));
    return mix(mix(a, b, f.x), mix(c, d, f.x), f.y);
}

float dot2(vec2 v) {
    return dot(v, v);
}

// сердце (по Inigo Quilez): остриё в нуле, верх около 1.06
float heart(vec2 p) {
    p.x = abs(p.x);
    if (p.y + p.x > 1.0) return sqrt(dot2(p - vec2(0.25, 0.75))) - sqrt(2.0) / 4.0;
    return sqrt(min(dot2(p - vec2(0.0, 1.0)), dot2(p - 0.5 * max(p.x + p.y, 0.0)))) * sign(p.x - p.y);
}

// ножка пик и треф: расширяется книзу
float stem(vec2 p) {
    float w = 0.035 + 0.38 * clamp(-0.12 - p.y, 0.0, 0.4);
    return max(abs(p.x) - w, max(-0.5 - p.y, p.y + 0.05));
}

// масть в квадрате около ±0.5; меньше нуля — внутри
float suitShape(vec2 p, float s) {
    if (s < 0.5) return heart(p / 0.95 + vec2(0.0, 0.53)) * 0.95;
    if (s < 1.5) return (abs(p.x) * 1.4 + abs(p.y) - 0.5) * 0.6;
    if (s < 2.5) return min(heart(vec2(p.x, 0.08 - p.y) / 0.85 + vec2(0.0, 0.5)) * 0.85, stem(p));
    float d = min(length(p - vec2(0.0, 0.2)) - 0.19, min(length(p - vec2(-0.21, -0.08)) - 0.19, length(p - vec2(0.21, -0.08)) - 0.19));
    return min(d, stem(p));
}

float fill(float d) {
    float w = max(fwidth(d), 1.0e-4);
    return 1.0 - smoothstep(-w, w, d);
}

// пятиконечная звезда (по Inigo Quilez)
float star(vec2 p, float r) {
    const vec2 k1 = vec2(0.809016994, -0.587785252);
    const vec2 k2 = vec2(-k1.x, k1.y);
    p.x = abs(p.x);
    p -= 2.0 * max(dot(k1, p), 0.0) * k1;
    p -= 2.0 * max(dot(k2, p), 0.0) * k2;
    p.x = abs(p.x);
    p.y -= r;
    vec2 ba = 0.42 * vec2(-k1.y, k1.x) - vec2(0.0, 1.0);
    float h = clamp(dot(p, ba) / dot(ba, ba), 0.0, r);
    return length(p - ba * h) * sign(p.y * ba.x - p.x * ba.y);
}

// расстояние до края карты: отрицательное — внутри
float cardEdge(vec2 p) {
    vec2 q = abs(p) - vec2(ASPECT - 0.1, 0.9);
    return length(max(q, 0.0)) + min(max(q.x, q.y), 0.0) - 0.1;
}

vec3 front(vec2 p, float edge) {
    vec3 col = PAPER;
    // тонкая рамка внутри поля
    col = mix(col, vec3(0.72, 0.74, 0.8), fill(abs(edge + 0.07) - 0.006));
    // черви и бубны красные, пики и трефы чёрные
    vec3 ink = suit < 1.5 ? RED : INK;
    float d = 1.0e3;
    int r = int(rank + 0.5);
    if (r <= 1) {
        d = suitShape(p / 0.34, suit) * 0.34;
    } else {
        int start = PIP_START[r];
        for (int i = 0; i < 10; i++) {
            if (i >= r) break;
            vec2 at = PIPS[start + i] * vec2(0.26, 0.6);
            vec2 q = p - at;
            // нижняя половина — вверх ногами
            if (at.y < -0.01) q = -q;
            d = min(d, suitShape(q / 0.17, suit) * 0.17);
        }
    }
    // уголки: маленькая масть сверху слева и, перевёрнутая, снизу справа
    d = min(d, suitShape((p - vec2(-0.52, 0.76)) / 0.1, suit) * 0.1);
    d = min(d, suitShape(-(p - vec2(0.52, -0.76)) / 0.1, suit) * 0.1);
    return mix(col, ink, fill(d));
}

vec3 jokerFace(vec2 p, float edge) {
    vec3 col = PAPER;
    // золотая двойная рамка
    col = mix(col, GOLD * 0.85, fill(abs(edge + 0.06) - 0.012));
    col = mix(col, GOLD * 0.85, fill(abs(edge + 0.1) - 0.005));
    // сияние за картинкой
    float r = length(p - vec2(0.0, 0.02));
    float ang = atan(p.y - 0.02, p.x);
    float rays = pow(max(0.0, sin(ang * 10.0 + time * 1.2)), 5.0) * exp(-r * 2.6);
    col = mix(col, mix(GOLD, vec3(1.0), 0.4), clamp(exp(-r * r * 9.0) * 0.55 + rays * 0.5, 0.0, 1.0));
    // снесённый тотем — пиксели как есть
    vec2 uv = (p - vec2(-0.47, -0.45)) / 0.94;
    if (hasSprite > 0.5 && all(greaterThan(uv, vec2(0.0))) && all(lessThan(uv, vec2(1.0)))) {
        vec2 at = mix(spriteRect.xy, spriteRect.zw, vec2(uv.x, 1.0 - uv.y));
        vec4 s = textureLod(Sampler0, at, 0.0);
        col = mix(col, s.rgb, step(0.5, s.a));
    } else if (hasSprite < 0.5) {
        col = mix(col, GOLD, fill(star(p - vec2(0.0, 0.02), 0.32)));
    }
    // звёзды по углам — цвета рубашки
    col = mix(col, color.rgb, fill(star(p - vec2(-0.5, 0.74), 0.09)));
    col = mix(col, color.rgb, fill(star(-(p - vec2(0.5, -0.74)), 0.09)));
    // блик бежит по лицу наискосок
    float sweep = exp(-pow((p.x + p.y * 0.6) - mix(-1.6, 1.6, fract((time - 1.6) * 0.6)), 2.0) * 30.0);
    return col + vec3(1.0, 0.95, 0.8) * sweep * 0.35;
}

vec3 back(vec2 p, float edge) {
    vec3 base = color.rgb * 0.78;
    vec3 light = mix(color.rgb, vec3(1.0), 0.35);
    // косая решётка
    vec2 q = mat2(0.7071, 0.7071, -0.7071, 0.7071) * p * 7.0;
    vec2 g = abs(fract(q) - 0.5);
    float lattice = 1.0 - smoothstep(0.06, 0.1, min(g.x, g.y));
    vec3 col = mix(base, light, lattice * 0.45);
    // ромб-герб в центре
    float rhomb = abs(p.x) * 1.5 + abs(p.y) - 0.34;
    col = mix(col, base * 0.8, fill(rhomb));
    col = mix(col, mix(GOLD, light, 0.3), fill(abs(rhomb) - 0.018));
    col = mix(col, mix(GOLD, light, 0.3), fill(length(p) - 0.07));
    // тонкая линия и белое поле по краю
    col = mix(col, light, fill(abs(edge + 0.1) - 0.008));
    return mix(col, PAPER, fill(-0.075 - edge));
}

vec4 card() {
    vec2 p = vec2(texCoord.x * ASPECT, texCoord.y);
    float edge = cardEdge(p);
    if (edge > 0.0) discard;
    // тает: бумага съедается шумом, по краю съеденного тлеет
    float grain = p_noise2(p * 9.0) * 0.75 + p_noise2(p * 23.0) * 0.25;
    if (grain < dissolve) discard;
    float ember = (1.0 - smoothstep(0.0, 0.08, grain - dissolve)) * step(0.001, dissolve);

    bool faceSide = gl_FrontFacing && (joker < 0.5 || revealed > 0.5);
    vec3 col;
    if (!faceSide) col = back(p, edge);
    else if (joker > 0.5) col = jokerFace(p, edge);
    else col = front(p, edge);

    // плашмя к камере — светлее и с глянцевым бликом, ребром — темнее
    vec3 n = normalize(normal) * (gl_FrontFacing ? 1.0 : -1.0);
    float facing = max(dot(n, normalize(-viewPos)), 0.0);
    col *= 0.72 + 0.28 * facing;
    col += vec3(1.0) * pow(facing, 40.0) * 0.18;
    col = mix(col, joker > 0.5 ? GOLD * 1.5 : mix(color.rgb, vec3(1.0), 0.5) * 1.3, ember);
    return vec4(col, 1.0);
}

vec4 flash() {
    vec2 uv = texCoord;
    float r2 = dot(uv, uv);
    float core = exp(-r2 * 14.0) * 1.3 + exp(-r2 * 3.5) * 0.5;
    float rays = exp(-abs(uv.x) * 30.0) * exp(-abs(uv.y) * 2.0) + exp(-abs(uv.y) * 30.0) * exp(-abs(uv.x) * 2.0);
    vec3 col = mix(GOLD, vec3(1.0), clamp(core, 0.0, 1.0) * 0.6) * (core + rays * 0.8);
    return vec4(col * fade * (1.0 - smoothstep(0.8, 1.0, sqrt(r2))), 0.0);
}

vec4 halo() {
    vec2 uv = texCoord;
    float r = length(uv);
    if (r > 1.0) discard;
    float ang = atan(uv.y, uv.x);
    float rays = pow(max(0.0, sin(ang * 8.0 + time * 1.4)), 6.0) * exp(-r * 2.2);
    float glow = exp(-r * r * 5.0) * 0.6 + rays * 0.55;
    return vec4(GOLD * glow * fade * (1.0 - smoothstep(0.7, 1.0, r)), 0.0);
}

void main() {
    vec4 col;
    float near = smoothstep(0.3, 0.9, length(viewPos)) * color.a;
    if (kind < 0.5) {
        col = card();
        col.a *= near;
    } else {
        col = (kind < 1.5 ? flash() : halo()) * near;
        if (max(col.r, max(col.g, col.b)) < 0.003) discard;
    }
    fragColor = col;
}
