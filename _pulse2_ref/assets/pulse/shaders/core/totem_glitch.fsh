#version 330
#extension GL_ARB_separate_shader_objects : require

// 1.21.11: рисуется пайплайном через VertexBatch; юниформы 1.21.4 собраны в блок TotemParams
// (пишет TotemFormRenderer), ProjMat/ModelViewMat — ванильные Projection/DynamicTransforms.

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

// Totem Effect «Сбой». Порванные слои (drawPass 0) — настоящий скин, только грубее по цветам,
// со строками развёртки и битыми блоками; закрывают фон и пишут глубину (SRC_ALPHA). Остальное
// — свет premultiplied (ONE, ONE_MINUS_SRC_ALPHA): красная и голубая копии аберрации, вспышка
// контура на щелчке, эхо-голограммы с бегущими полосами, осколки-пиксели, рамка и скан.

uniform sampler2D Sampler0;

layout(location = 0) in vec2 texCoord;
layout(location = 1) in vec3 localPos;
layout(location = 2) in vec3 viewPos;
layout(location = 3) in vec3 tint;
layout(location = 4) in float kind;
layout(location = 5) in float fade;
layout(location = 6) in float glitch;
layout(location = 7) in float shade;
layout(location = 0) out vec4 fragColor;

const float SNAP = 1.15;
const float FPS = 15.0;

float hash(vec3 p) {
    return fract(sin(dot(p, vec3(127.1, 311.7, 74.7)) + seed * 17.0) * 43758.5453);
}

// цвета битых пикселей: свой цвет, голубой, пурпурный, белый
vec3 pixelColor(float k) {
    if (k < 0.35) return color.rgb;
    if (k < 0.6) return vec3(0.15, 1.0, 1.0);
    if (k < 0.85) return vec3(1.0, 0.2, 0.75);
    return vec3(1.0);
}

float rim() {
    vec3 n = cross(dFdx(viewPos), dFdy(viewPos));
    float nl = length(n);
    float facing = nl > 1.0e-8 ? abs(dot(n / nl, normalize(-viewPos))) : 1.0;
    return pow(1.0 - facing, 2.0);
}

vec4 body() {
    vec4 skin = texture(Sampler0, texCoord);
    if (skin.a < 0.1) discard;
    vec3 base = skin.rgb * tint;
    float lum = dot(base, vec3(0.299, 0.587, 0.114));
    float frame = floor(time * FPS);
    // строки развёртки — по пикселям экрана
    float line = 0.8 + 0.2 * step(0.5, fract(gl_FragCoord.y * 0.25));
    if (drawPass < 0.5) {
        // порванный слой: пять уровней на канал и битые блоки в 7 см
        vec3 col = floor(base * 5.0 + 0.5) / 5.0;
        vec3 cell = floor(localPos * 14.0);
        if (hash(cell + frame) > 1.0 - 0.12 * glitch) col = pixelColor(hash(cell + vec3(7.0, 3.1 * frame, 1.0)));
        return vec4(mix(col, color.rgb, 0.15) * line, color.a);
    }
    if (drawPass < 2.5) {
        if (time >= SNAP) {
            return vec4(mix(color.rgb, vec3(1.0), 0.6) * (0.35 + 1.4 * rim()) * fade, 0.0);
        }
        vec3 channel = drawPass < 1.5 ? vec3(1.0, 0.12, 0.2) : vec3(0.1, 0.85, 1.0);
        return vec4(channel * (0.3 + 0.8 * lum) * fade * line, 0.0);
    }
    // эхо — голограмма: полосы бегут вверх, край светит ярче
    float bands = smoothstep(0.0, 0.3, fract(localPos.y * 9.0 - time * 3.0));
    float r = rim();
    vec3 col = color.rgb * (0.4 + 0.9 * lum) + mix(color.rgb, vec3(1.0), 0.5) * r * 0.8;
    float alpha = (0.3 + 0.45 * r) * (0.55 + 0.45 * bands) * line * fade;
    return vec4(col * alpha, alpha * 0.35);
}

vec4 shard() {
    // texCoord — угол квадрата ±1: светлая кромка
    vec2 q = abs(texCoord);
    float edge = step(0.7, max(q.x, q.y));
    vec3 col = pixelColor(shade) * (0.9 + 0.5 * edge);
    return vec4(col * fade, fade * 0.45);
}

vec4 bracket() {
    return vec4(mix(color.rgb, vec3(1.0), 0.35) * fade, fade * 0.25);
}

vec4 scanLine() {
    float core = 1.0 - abs(texCoord.y);
    return vec4(mix(color.rgb, vec3(1.0), 0.5) * core * fade * 1.2, 0.0);
}

void main() {
    // возле камеры гаснет: от первого лица свой сбой не закрывает обзор; осколки, пролетая у
    // самой камеры, разрастаются на пол-экрана — им дальше
    float near = kind > 0.5 && kind < 1.5 ? smoothstep(0.8, 1.9, length(viewPos)) : smoothstep(0.35, 1.2, length(viewPos));
    if (kind < 0.5 && drawPass < 0.5) {
        vec4 col = body();
        col.a *= near;
        if (col.a < 0.01) discard;
        fragColor = col;
        return;
    }
    vec4 col = kind < 0.5 ? body() : (kind < 1.5 ? shard() : (kind < 2.5 ? bracket() : scanLine()));
    col *= near * color.a;
    if (col.a < 0.003 && max(col.r, max(col.g, col.b)) < 0.003) discard;
    fragColor = col;
}
