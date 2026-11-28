#version 330
#extension GL_ARB_separate_shader_objects : require

// Контуры (int(Anim.w + 0.5) 0) и траектория (int(Anim.w + 0.5) 1) стилизованных зон. int(Anim.z + 0.5) — номер ZoneStyle.
// 1.21.11: рисуется пайплайном StyledZones через VertexBatch — юниформы 1.21.4 собраны в блок
// ZoneParams, ViewMat вошёл в ModelViewMat (DynamicTransforms).

layout(std140) uniform ZoneParams {
    vec4 ZoneColor;  // цвет зоны
    vec4 Viewport;   // x, y, ширина, высота
    vec4 Widths;     // полуширина квада, ядро, свечение (px), радиус круга (блоки)
    vec4 Anim;       // время, фаза волны, стиль, вид
};

layout(location = 0) flat in vec2 screenA;
layout(location = 1) flat in vec2 screenB;
layout(location = 2) flat in vec2 invW;
layout(location = 3) flat in vec4 colorA;
layout(location = 4) flat in vec4 colorB;
layout(location = 5) flat in vec4 params;


layout(location = 0) out vec4 fragColor;

float gauss(float x) {
    return exp(-x * x);
}

vec3 hueRotate(vec3 c, float a) {
    const vec3 k = vec3(0.57735);
    float ca = cos(a);
    return c * ca + cross(k, c) * sin(a) + k * dot(k, c) * (1.0 - ca);
}

void main() {
    // Расстояние до отрезка (капсула) и перспективно-правильный параметр вдоль него
    vec2 p = gl_FragCoord.xy;
    vec2 ab = screenB - screenA;
    float t = clamp(dot(p - screenA, ab) / max(dot(ab, ab), 1e-6), 0.0, 1.0);
    float dist = length(p - (screenA + ab * t));
    float s = t * invW.y / max((1.0 - t) * invW.x + t * invW.y, 1e-9);

    vec4 col = mix(colorA, colorB, s);
    float along = mix(params.x, params.y, s);
    float h01 = mix(params.z, params.w, s);
    bool trail = int(Anim.w + 0.5) == 1;

    float halfCore = Widths.y * 0.5;
    float core = 1.0 - smoothstep(halfCore - 0.5, halfCore + 0.5, dist);
    float glow = Widths.z > 0.0 ? gauss(max(dist - halfCore, 0.0) / (Widths.z * 0.5)) : 0.0;

    // a — обычное покрытие ядра (держит цвет на ярком фоне), g — свечение, только прибавляет свет
    vec3 c = col.rgb;
    float a = 0.0;
    float g = 0.0;
    float white = 0.0;

    if (int(Anim.z + 0.5) == 1) {
        // Неон: плотное ядро и широкий ореол
        a = core;
        g = glow * 0.6;
        white = core * 0.35;
    } else if (int(Anim.z + 0.5) == 2) {
        // Аврора: мягкая лента, контур тает кверху, оттенок переливается
        float fade = trail ? 1.0 : pow(1.0 - clamp(h01, 0.0, 1.0), 1.3);
        a = core * 0.85 * fade;
        g = glow * 0.35 * fade;
        c = hueRotate(c, (trail ? along * 0.12 : h01 * 1.1) + 0.35 * sin(Anim.x * 0.4));
        white = 0.1;
    }

    a = clamp(a, 0.0, 1.0) * col.a;
    g = clamp(g, 0.0, 1.0) * col.a;
    if (a + g < 0.002) {
        discard;
    }
    fragColor = vec4(mix(c, vec3(1.0), clamp(white, 0.0, 1.0)) * (a + g), a);
}
