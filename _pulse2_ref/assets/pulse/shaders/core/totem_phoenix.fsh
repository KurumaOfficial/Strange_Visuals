#version 330
#extension GL_ARB_separate_shader_objects : require

// 1.21.11: рисуется пайплайном через VertexBatch; юниформы 1.21.4 собраны в блок TotemParams
// (пишет TotemFormRenderer), ProjMat/ModelViewMat — ванильные Projection/DynamicTransforms.

layout(std140) uniform TotemParams {
    mat4 WorldMat;
    float time;        // секунды от сноса тотема
    vec3 cameraLocal;  // камера в тех же осях
    vec4 color;        // rgb — цвет пламени, a — прозрачность из пикера
};

// Totem Effect «Феникс»: перо — опахало с горящим стержнем, по нему к кончику бежит огонь,
// край рвётся языками пламени; у корня перо раскалено добела, кончик тлеет тёмно-красным.
// Сорванное перо гаснет углём. Вывод premultiplied (ONE, ONE_MINUS_SRC_ALPHA): края закрывают
// фон, горячая середина светит.


layout(location = 0) in vec2 texCoord;
layout(location = 1) in vec3 viewPos;
layout(location = 2) in float kind;
layout(location = 3) in float rnd;
layout(location = 4) in float life;
layout(location = 5) in float burnt;
layout(location = 0) out vec4 fragColor;

float hash(vec2 p) {
    return fract(sin(dot(p, vec2(127.1, 311.7))) * 43758.5453);
}

float noise(vec2 p) {
    vec2 i = floor(p);
    vec2 f = fract(p);
    f = f * f * (3.0 - 2.0 * f);
    return mix(mix(hash(i), hash(i + vec2(1.0, 0.0)), f.x), mix(hash(i + vec2(0.0, 1.0)), hash(i + vec2(1.0, 1.0)), f.x), f.y);
}

float fbm(vec2 p) {
    float v = 0.0, a = 0.5;
    for (int i = 0; i < 4; i++) {
        v += a * noise(p);
        p = p * 2.03 + vec2(13.1, 7.7);
        a *= 0.5;
    }
    return v;
}

vec4 feather() {
    float u = texCoord.x, v = texCoord.y;
    float n = fbm(vec2(u * 4.0 - time * 3.4 + rnd * 9.0, v * 1.7 + rnd * 5.0));
    // опахало: узкое у корня, широкое к середине, острый кончик; передняя половина уже задней
    float w = sqrt(clamp(u / 0.08, 0.0, 1.0)) * pow(clamp(1.0 - u, 0.0, 1.0), 0.42) * (v < 0.0 ? 0.6 : 1.0);
    w *= 1.0 + (n - 0.5) * 0.6 * u;
    float shape = 1.0 - smoothstep(0.62, 1.0, abs(v) / max(w, 1.0e-3));
    // кончик рвётся языками пламени
    shape *= 1.0 - smoothstep(0.8, 1.0, u + (n - 0.5) * 0.4);
    // бородки — косые полосы от стержня к краю
    float barbs = 0.72 + 0.28 * smoothstep(0.1, 0.55, fract(u * 15.0 - abs(v) * 2.6 + rnd * 3.0));
    float rachis = exp(-v * v * 240.0) * smoothstep(0.0, 0.08, u) * (1.0 - 0.7 * u);

    float heat = clamp((1.0 - u) * 0.7 + rachis * 0.7 + (n - 0.42) * 0.7, 0.0, 1.4);
    heat *= 1.0 - 0.85 * burnt;
    vec3 deep = color.rgb * vec3(0.7, 0.26, 0.12);
    vec3 hot = mix(color.rgb, vec3(1.0, 0.95, 0.78), 0.72);
    vec3 col = mix(deep, color.rgb * 1.15, smoothstep(0.12, 0.55, heat));
    col = mix(col, hot, smoothstep(0.62, 1.05, heat));
    // догорающее перо: уголь с тлеющими искрами
    float ember = step(0.86, hash(floor(texCoord * vec2(26.0, 8.0)) + rnd * 13.0));
    col = mix(col, vec3(0.09, 0.05, 0.04) + color.rgb * ember * 0.9, smoothstep(0.35, 0.9, burnt));

    float cover = shape * barbs * life;
    return vec4(col * cover, cover * mix(0.85, 0.35, smoothstep(0.5, 1.0, heat)));
}

vec4 glow() {
    float r2 = dot(texCoord, texCoord);
    float g = exp(-r2 * 3.2) * 0.42 * life;
    // сложение: альфа 0 — фон не закрывается
    return vec4(color.rgb * g, 0.0);
}

void main() {
    vec4 col = kind < 0.5 ? feather() : glow();
    // возле камеры гаснет: от первого лица крыло не закрывает обзор
    col *= smoothstep(0.35, 1.1, length(viewPos)) * color.a;
    if (col.a < 0.003 && max(col.r, max(col.g, col.b)) < 0.003) discard;
    fragColor = col;
}
