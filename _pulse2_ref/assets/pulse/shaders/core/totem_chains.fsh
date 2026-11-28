#version 330
#extension GL_ARB_separate_shader_objects : require

// 1.21.11: рисуется пайплайном через VertexBatch; юниформы 1.21.4 собраны в блок TotemParams
// (пишет TotemFormRenderer), ProjMat/ModelViewMat — ванильные Projection/DynamicTransforms.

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

// Totem Effect «Оковы»: звенья — тёмное железо с бликом, по цепи к шее бегут импульсы цвета
// оков, край горит им же. Перед разрывом железо трескается золотыми жилками света тотема,
// сорванные звенья остывают и рассыпаются пылью. Воронка — тёмный водоворот с горящей
// кромкой; вспышка и оболочка разрыва — золото, складываются с фоном.


layout(location = 0) in vec2 texCoord;
layout(location = 1) in vec3 localPos;
layout(location = 2) in vec3 linkPos;
layout(location = 3) in vec3 normal;
layout(location = 4) in vec3 viewPos;
layout(location = 5) in float kind;
layout(location = 6) in float along;
layout(location = 7) in float rnd;
layout(location = 8) in float heat;
layout(location = 9) in float broken;
layout(location = 10) in float dissolve;
layout(location = 11) in float fade;
layout(location = 0) out vec4 fragColor;

const vec3 GOLD = vec3(1.0, 0.8, 0.4);

float hash3(vec3 p) {
    return fract(sin(dot(p, vec3(127.1, 311.7, 74.7))) * 43758.5453);
}

float p_noise3(vec3 p) {
    vec3 i = floor(p);
    vec3 f = fract(p);
    f = f * f * (3.0 - 2.0 * f);
    float a = mix(mix(hash3(i), hash3(i + vec3(1, 0, 0)), f.x), mix(hash3(i + vec3(0, 1, 0)), hash3(i + vec3(1, 1, 0)), f.x), f.y);
    float b = mix(mix(hash3(i + vec3(0, 0, 1)), hash3(i + vec3(1, 0, 1)), f.x), mix(hash3(i + vec3(0, 1, 1)), hash3(i + vec3(1, 1, 1)), f.x), f.y);
    return mix(a, b, f.z);
}

float fbm(vec2 p) {
    float v = 0.0, a = 0.5;
    for (int i = 0; i < 4; i++) {
        v += a * p_noise3(vec3(p, seed * 7.0));
        p = p * 2.07 + vec2(11.3, 5.9);
        a *= 0.5;
    }
    return v;
}

vec4 link() {
    // рассыпание: железо съедается шумом, по краю съеденного тлеет золото
    float grain = p_noise3(linkPos * 90.0 + rnd * 17.0);
    if (grain < dissolve) discard;
    float rim1 = 1.0 - smoothstep(0.0, 0.12, grain - dissolve);

    vec3 n = normalize(normal);
    vec3 v = normalize(cameraLocal - localPos);
    vec3 l = normalize(vec3(0.35, 1.0, 0.25));
    float diffuse = 0.3 + 0.7 * max(dot(n, l), 0.0);
    float spec = pow(max(dot(reflect(-l, n), v), 0.0), 28.0);
    float rim = pow(1.0 - abs(dot(n, v)), 3.0);
    vec3 col = vec3(0.17, 0.16, 0.19) * diffuse + vec3(0.85) * spec * 0.6;

    // импульсы смерти бегут вверх по цепи
    float pulse = smoothstep(0.55, 1.0, sin(along * 20.0 - time * 11.0 + rnd * 2.0));
    col += color.rgb * (0.16 + 0.75 * pulse + 0.9 * rim) * (1.0 - broken);
    // трещины света: гребни шума проступают перед разрывом и горят у сорванных звеньев
    float ridge = 1.0 - abs(p_noise3(linkPos * 55.0 + rnd * 9.0) * 2.0 - 1.0);
    float cracks = smoothstep(0.82, 0.97, ridge);
    col += GOLD * (cracks * 2.2 + 0.6) * heat * heat;
    col = mix(col, GOLD * 1.4, rim1 * smoothstep(0.0, 0.05, dissolve));
    return vec4(col, 1.0);
}

vec4 portal() {
    vec2 uv = texCoord;
    float r = length(uv);
    if (r > 1.0) discard;
    float ang = atan(uv.y, uv.x);
    // водоворот: шум в закрученных полярных координатах
    float a2 = ang + r * 4.0 - time * 3.0;
    float n = fbm(vec2(cos(a2), sin(a2)) * (1.0 + r * 2.0) + vec2(r * 3.0, 0.0));
    float arms = smoothstep(0.48, 0.78, n) * (1.0 - smoothstep(0.55, 1.0, r));
    float hole = 1.0 - smoothstep(0.1, 0.8, r);
    float rim = exp(-pow((r - 0.82) / 0.07, 2.0)) * (0.7 + 0.6 * n);
    float edge = 1.0 - smoothstep(0.85, 1.0, r);
    vec3 col = color.rgb * (rim * 1.3 + arms * 0.7);
    float alpha = clamp(hole * 0.88 + arms * 0.35 + rim * 0.3, 0.0, 1.0) * edge;
    return vec4(col, alpha) * fade;
}

vec4 shell() {
    float facing = abs(dot(normalize(normal), normalize(-viewPos)));
    // только кромка: заливка превращала волну в мыльный пузырь
    float fres = pow(1.0 - facing, 5.0);
    return vec4(mix(GOLD, vec3(1.0), 0.3) * fres * 0.9 * fade, 0.0);
}

vec4 flash() {
    vec2 uv = texCoord;
    float r2 = dot(uv, uv);
    float core = exp(-r2 * 18.0) * 1.3 + exp(-r2 * 4.0) * 0.45;
    float rays = exp(-abs(uv.x) * 36.0) * exp(-abs(uv.y) * 2.4) + exp(-abs(uv.y) * 36.0) * exp(-abs(uv.x) * 2.4);
    vec3 col = mix(GOLD, vec3(1.0), clamp(core, 0.0, 1.0) * 0.6) * (core + rays * 0.7);
    return vec4(col * fade * (1.0 - smoothstep(0.8, 1.0, sqrt(r2))), 0.0);
}

void main() {
    vec4 col;
    float near = smoothstep(0.35, 1.1, length(viewPos)) * color.a;
    if (kind < 0.5) {
        col = link();
        col.a *= near;
    } else {
        col = kind < 1.5 ? portal() : (kind < 2.5 ? shell() : flash());
        col *= near;
        if (col.a < 0.003 && max(col.r, max(col.g, col.b)) < 0.003) discard;
    }
    fragColor = col;
}
