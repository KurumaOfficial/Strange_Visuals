#version 330
#extension GL_ARB_separate_shader_objects : require

// Грани стилизованных зон FT Helper. int(Anim.z + 0.5) — номер ZoneStyle (0 — классика, сюда не попадает).
// 1.21.11: рисуется пайплайном StyledZones через VertexBatch — юниформы 1.21.4 собраны в блок
// ZoneParams, ViewMat вошёл в ModelViewMat (DynamicTransforms).

layout(std140) uniform ZoneParams {
    vec4 ZoneColor;  // цвет зоны
    vec4 Viewport;   // x, y, ширина, высота
    vec4 Widths;     // полуширина квада, ядро, свечение (px), радиус круга (блоки)
    vec4 Anim;       // время, фаза волны, стиль, вид
};

layout(location = 0) in vec3 relPos;
layout(location = 1) in vec3 worldNormal;
layout(location = 2) in vec2 local;
layout(location = 3) flat in vec4 faceRect;
layout(location = 4) flat in float zoneHeight;
layout(location = 5) flat in float edgeMask;
layout(location = 6) in vec3 zonePos;


layout(location = 0) out vec4 fragColor;

float hash13(vec3 p3) {
    p3 = fract(p3 * 0.1031);
    p3 += dot(p3, p3.zyx + 31.32);
    return fract((p3.x + p3.y) * p3.z);
}

float p_noise3(vec3 p) {
    vec3 i = floor(p);
    vec3 f = fract(p);
    vec3 u = f * f * (3.0 - 2.0 * f);
    float n000 = hash13(i);
    float n100 = hash13(i + vec3(1.0, 0.0, 0.0));
    float n010 = hash13(i + vec3(0.0, 1.0, 0.0));
    float n110 = hash13(i + vec3(1.0, 1.0, 0.0));
    float n001 = hash13(i + vec3(0.0, 0.0, 1.0));
    float n101 = hash13(i + vec3(1.0, 0.0, 1.0));
    float n011 = hash13(i + vec3(0.0, 1.0, 1.0));
    float n111 = hash13(i + vec3(1.0, 1.0, 1.0));
    return mix(mix(mix(n000, n100, u.x), mix(n010, n110, u.x), u.y),
               mix(mix(n001, n101, u.x), mix(n011, n111, u.x), u.y), u.z);
}

float fbm3(vec3 p) {
    float v = 0.0;
    float a = 0.5;
    for (int i = 0; i < 3; i++) {
        v += a * p_noise3(p);
        p = p * 2.02 + vec3(1.7, 9.2, 4.1);
        a *= 0.5;
    }
    return v / 0.875;
}

vec3 hueRotate(vec3 c, float a) {
    const vec3 k = vec3(0.57735);
    float ca = cos(a);
    return c * ca + cross(k, c) * sin(a) + k * dot(k, c) * (1.0 - ca);
}

void main() {
    vec3 c = ZoneColor.rgb;
    vec3 n = normalize(worldNormal);
    float h01 = clamp(zonePos.y / max(zoneHeight, 1e-3), 0.0, 1.0);

    // a — обычное покрытие (держит настоящий цвет на ярком фоне), g — свечение, только
    // прибавляет свет. Выход premultiplied: смешивание ONE, ONE_MINUS_SRC_ALPHA.
    vec3 rgb = c;
    float a = 0.0;
    float g = 0.0;

    if (int(Anim.z + 0.5) == 1) {
        // Неон: почти пустая грань, свечение от рёбер внутрь. Внутренние швы соседних
        // граней группы блоков в маску рёбер не входят и не светятся.
        int mask = int(edgeMask + 0.5);
        vec4 d = max(vec4(local.x - faceRect.x, faceRect.z - local.x, local.y - faceRect.y, faceRect.w - local.y), 0.0);
        float edgeB = 1e4;
        if ((mask & 1) != 0) edgeB = min(edgeB, d.x);
        if ((mask & 2) != 0) edgeB = min(edgeB, d.y);
        if ((mask & 4) != 0) edgeB = min(edgeB, d.z);
        if ((mask & 8) != 0) edgeB = min(edgeB, d.w);
        float edgeGlow = exp(-edgeB * 7.0);
        float fres = clamp(1.0 - abs(dot(normalize(-relPos), n)), 0.0, 1.0);

        a = 0.035 + fres * fres * 0.05 + edgeGlow * 0.18;
        g = edgeGlow * 0.35;
        rgb = mix(c, mix(c, vec3(1.0), 0.55), edgeGlow * 0.3);
    } else if (int(Anim.z + 0.5) == 2 && int(Anim.w + 0.5) == 1) {
        // Аврора, круг: занавес сияния над кольцом. Лучи тянутся вверх на разную высоту и
        // перетекают, складки занавеса медленно колышутся; ярче всего у кольца, к верху тают.
        // Шум берётся по xz — вокруг круга он замкнут без шва и по высоте не меняется (лучи).
        float fold = fbm3(vec3(zonePos.x * 0.25, zonePos.z * 0.25, Anim.x * 0.15));
        float rays = fbm3(vec3(zonePos.x * 1.8, zonePos.z * 1.8, Anim.x * 0.35));
        float reach = 0.35 + 0.65 * smoothstep(0.25, 0.75, rays);
        float fade = pow(clamp(1.0 - h01 / reach, 0.0, 1.0), 1.6);
        float body = smoothstep(0.0, 0.06, h01) * fade * (0.45 + 0.55 * fold);
        a = body * 0.42;
        g = body * (0.15 + 0.25 * rays);
        // оттенок держится у выбранного цвета: лёгкий сдвиг к верху и по складкам
        rgb = hueRotate(c, h01 * 0.45 + (fold - 0.5) * 0.3);
        rgb = mix(rgb, vec3(1.0), (1.0 - h01) * 0.2);
    } else if (int(Anim.z + 0.5) == 2) {
        // Аврора: туман гуще у земли, переливы оттенка и колышущиеся занавеси
        if (abs(n.y) > 0.5) {
            a = n.y < 0.0 ? 0.18 : 0.015;
        } else {
            float curtain = fbm3(vec3(zonePos.x * 0.55, zonePos.z * 0.55, Anim.x * 0.12));
            float streak = 0.55 + 0.45 * sin((zonePos.x + zonePos.z) * 2.2 + curtain * 6.0 + Anim.x * 0.8);
            a = pow(1.0 - h01, 1.6) * (0.16 + 0.3 * curtain * streak);
        }
        rgb = hueRotate(c, h01 * 1.1 + 0.35 * sin(Anim.x * 0.4 + (zonePos.x + zonePos.z) * 0.3));
        rgb = mix(rgb, vec3(1.0), 0.1);
    }

    a = clamp(a, 0.0, 1.0) * ZoneColor.a;
    g = clamp(g, 0.0, 1.0) * ZoneColor.a;
    if (a + g < 0.002) {
        discard;
    }
    fragColor = vec4(rgb * (a + g), a);
}
