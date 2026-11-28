#version 330
#extension GL_ARB_separate_shader_objects : require

// 1.21.11: рисуется пайплайном через VertexBatch; юниформы 1.21.4 собраны в блок LotusParams
// (пишет JumpLotusRenderer), ProjMat/ModelViewMat — ванильные Projection/DynamicTransforms.

layout(std140) uniform LotusParams {
    mat4 WorldMat;
    int part;
    float progress;  // 0..1 — доля жизни цветка
    float time;      // секунды с прыжка — мерцание и бег пыльцы
    float seed;      // 0..1, своё на каждый прыжок
    vec4 color;      // rgb + прозрачность из пикера
};

// Jump Circles «Лотос»: у ног ярусами раскрывается светящийся цветок, в сердцевине — шар
// света с пыльцой; в конце лепестки опадают и сгорают тлеющей кромкой.
// part: 0 — лепестки, 1 — сердцевина, 2 — свечение на земле.


layout(location = 0) in vec2 texCoord;
layout(location = 1) in vec3 worldPos;
layout(location = 2) in vec3 worldNormal;
layout(location = 0) out vec4 fragColor;

const float PI = 3.14159265;
const float TAU = 6.2831853;

float sq(float x) {
    return x * x;
}

float hash(vec2 p) {
    return fract(sin(dot(p, vec2(127.1, 311.7)) + seed * 431.3) * 43758.5453);
}

float noise(vec2 p) {
    vec2 i = floor(p);
    vec2 f = fract(p);
    f = f * f * (3.0 - 2.0 * f);
    return mix(mix(hash(i), hash(i + vec2(1.0, 0.0)), f.x),
               mix(hash(i + vec2(0.0, 1.0)), hash(i + vec2(1.0, 1.0)), f.x), f.y);
}

// Лепесток: u — поперёк, v — от основания к кончику. Контур вырезается здесь,
// геометрия — прямоугольная полоса
vec4 petal() {
    float x = texCoord.x * 2.0 - 1.0;
    float y = texCoord.y;
    float halfW = pow(max(sin(PI * (0.08 + 0.92 * y)), 0.0), 0.55) * (1.0 - 0.25 * y);
    float d = abs(x) - halfW;
    float aa = fwidth(x) * 1.2;
    if (d > aa) discard;
    float cover = 1.0 - smoothstep(-aa, aa, d);
    float rim = smoothstep(-0.28, 0.0, d);
    float xs = x / max(halfW, 0.05);

    // жилки: средняя и боковые — вдоль контура
    float vein = exp(-sq(x / 0.045)) * smoothstep(0.0, 0.2, y) * (1.0 - smoothstep(0.65, 1.0, y));
    float veins = smoothstep(0.8, 1.0, cos(xs * 8.0 * PI / 2.0)) * 0.3 * (1.0 - rim);

    vec3 V = normalize(-worldPos);
    vec3 n = normalize(worldNormal);
    float back = dot(n, V) < 0.0 ? 1.0 : 0.0;
    if (back > 0.5) n = -n;
    float fres = pow(1.0 - clamp(dot(n, V), 0.0, 1.0), 2.5);

    vec3 base = color.rgb * 0.5;
    vec3 tip = mix(color.rgb, vec3(1.0), 0.6);
    vec3 col = mix(base, tip, smoothstep(0.0, 1.0, y));
    col += color.rgb * exp(-y * 3.0) * 0.5;            // отсвет сердцевины у основания
    col = mix(col, vec3(1.0), clamp(rim * 0.45 + fres * 0.3 + vein * 0.35, 0.0, 1.0));
    col += veins * color.rgb;
    col *= mix(1.0, 0.72, back);                      // изнанка темнее, но светится насквозь

    // искры на лепестках: точка в редкой клетке сетки, мерцает
    vec2 grid = texCoord * vec2(10.0, 18.0);
    vec2 cell = floor(grid);
    vec2 f = fract(grid) - 0.5;
    float star = step(0.9, hash(cell)) * exp(-dot(f, f) * 60.0) * (0.5 + 0.5 * sin(time * 9.0 + hash(cell + 3.1) * TAU));
    col += star * 0.8;

    // опадание: лепесток истлевает с кончика и краёв, кромка тлеет цветом лепестка
    float burn = smoothstep(0.74, 0.98, progress);
    float key = 0.6 * noise(texCoord * vec2(5.0, 7.0) + seed * 13.0) + 0.4 * (1.0 - y * 0.6 - abs(xs) * 0.4);
    if (key < burn) discard;
    float ember = burn > 0.0 ? 1.0 - smoothstep(0.0, 0.1, key - burn) : 0.0;
    col = mix(col, color.rgb * 1.35 + 0.15, ember);

    float alpha = (0.78 + 0.2 * rim) * cover * (1.0 - 0.5 * smoothstep(0.75, 1.0, progress));
    return vec4(col, clamp(alpha, 0.0, 1.0) * color.a);
}

// Сердцевина: шар света с лучами и кружащей пыльцой, на квадрате к камере
vec4 core() {
    vec2 p = texCoord * 2.0 - 1.0;
    float r2 = dot(p, p);
    float a = atan(p.y, p.x);
    float pulse = 0.85 + 0.15 * sin(time * 7.0);
    float glow = exp(-r2 * 6.0) * pulse;
    float hot = exp(-r2 * 40.0);
    float rays = pow(max(cos(a * 3.0 + time * 0.8 + seed * TAU), 0.0), 30.0) * exp(-sqrt(r2) * 3.0);
    float pollen = 0.0;
    for (int i = 0; i < 7; i++) {
        float fi = float(i);
        float ang = fi * TAU / 7.0 + time * 1.5 + seed * TAU;
        float rad = 0.45 + 0.15 * sin(time * 2.0 + fi * 1.7);
        vec2 c = vec2(cos(ang), sin(ang)) * rad;
        pollen += exp(-dot(p - c, p - c) * 500.0);
    }
    // к концу шар не тускнеет (серел бы на фоне лепестков), а сжимается в искру — JumpLotus
    float show = smoothstep(0.04, 0.3, progress) * (1.0 - smoothstep(0.86, 0.96, progress));
    vec3 col = mix(color.rgb, vec3(1.0), clamp(hot + 0.3 * glow + pollen, 0.0, 1.0));
    float alpha = clamp(glow * 0.8 + hot + rays * 0.5 + pollen, 0.0, 1.0) * show;
    return vec4(col, alpha * color.a);
}

// Свечение на земле: мягкое пятно и тонкий узор-кайма из лепестков
vec4 ground() {
    vec2 p = texCoord * 2.0 - 1.0;
    float r = length(p);
    float a = atan(p.y, p.x);
    float glow = exp(-r * r * 5.0) * 0.35;
    float scallop = 0.62 + 0.07 * (0.5 + 0.5 * cos(a * 8.0 + seed * TAU));
    float line = exp(-sq((r - scallop) / 0.012)) * 0.5;
    float dots = exp(-sq((r - 0.36) / 0.02)) * smoothstep(0.7, 1.0, cos(a * 16.0 - seed * TAU)) * 0.5;
    float show = smoothstep(0.0, 0.3, progress) * (1.0 - smoothstep(0.7, 1.0, progress));
    vec3 col = mix(color.rgb, vec3(1.0), clamp(line + dots, 0.0, 0.6));
    float alpha = clamp(glow + line + dots, 0.0, 1.0) * show * (1.0 - smoothstep(0.9, 1.0, r));
    return vec4(col, alpha * color.a);
}

void main() {
    if (part == 0) fragColor = petal();
    else if (part == 1) fragColor = core();
    else fragColor = ground();
    if (fragColor.a < 0.003) discard;
}
