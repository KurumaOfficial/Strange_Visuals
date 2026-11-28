#version 330
#extension GL_ARB_separate_shader_objects : require

// 1.21.11: проход на весь экран пайплайном с vanilla core/screenquad; юниформы 1.21.4 собраны в блок WeatherPost
// (пишет WeatherRenderer), ProjMat/ModelViewMat — ванильные Projection/DynamicTransforms.

layout(std140) uniform WeatherPost {
    float Time;
    float Rain;
    float Storm;
    float Snow;
    float Blizzard;
    float Spooky;
    float AutumnSky;
    float AutumnGlow;     // 1 — осенний тон кадра
    float AutumnLite;     // 1 — лёгкий осенний тон: свет без граней, по яркости
    float AutumnLight;    // сила света осени (солнце над горизонтом, день)
    float Flash;
    vec3 FlashColor;
    float Lens;       // сколько капель на камере 0..1
};

// Weather, последний проход — уже с рукой: тон кадра под погоду (дождь приглушает и холодит,
// гроза темнит, Хэллоуин красит тени в фиолетовый, а свет в тыквенный, осень греет и чуть
// сгущает краски), виньетка и капли на
// камере. Капля — линза не в фокусе: показывает мир за собой перевёрнутым и размытым, края у неё
// мягкие, снизу она полнее (тянет вниз); мелкие висят и сохнут, крупные сползают, оставляя бисер
// следа.

// проход на весь экран: vanilla core/screenquad отдаёт texCoord 0..1
layout(location = 0) in vec2 texCoord;
#define uv texCoord

uniform sampler2D SceneColor;


layout(location = 0) out vec4 fragColor;

uint mixBits(uint x) {
    x ^= x >> 16;
    x *= 0x7feb352dU;
    x ^= x >> 15;
    x *= 0x846ca68bU;
    x ^= x >> 16;
    return x;
}

vec4 hash4(ivec3 c, int salt) {
    uvec3 u = uvec3(c & 0xFFFFF);
    uint h = mixBits(u.x + mixBits(u.y + mixBits(u.z + uint(salt) * 0x9e3779b9U)));
    uint g = mixBits(h ^ 0x68e31da4U);
    return vec4(uvec4(h & 0xFFFFU, h >> 16, g & 0xFFFFU, g >> 16)) / 65535.0;
}

/** Капля-линза с центром c и радиусом r (в долях высоты экрана): xy — наклон, z — покрытие. */
vec3 bead(vec2 p, vec2 c, float r) {
    vec2 d = (p - c) / r;
    d.y *= d.y < 0.0 ? 0.88 : 1.18;     // верх поджат, низ отвисает
    float l2 = dot(d, d);
    if (l2 >= 1.0) return vec3(0.0);
    return vec3(d, smoothstep(1.0, 0.45, l2));
}

struct Drop {
    float cover;
    vec2 d;
    float r;
};

void keep(inout Drop best, vec3 b, float r) {
    if (b.z > best.cover) {
        best.cover = b.z;
        best.d = b.xy;
        best.r = r;
    }
}

/** Самая заметная капля в точке p (экран, высота = 1). */
Drop lens(vec2 p) {
    Drop best = Drop(0.0, vec2(0.0), 0.0);

    // мелкие: висят по ячейкам, набухают и сохнут
    for (int layer = 0; layer < 2; layer++) {
        float cells = layer == 0 ? 11.0 : 19.0;
        ivec2 c = ivec2(floor(p * cells));
        vec4 h = hash4(ivec3(c, layer), 41);
        if (h.w < Lens * (layer == 0 ? 0.12 : 0.16)) {
            float life = fract(Time * (0.05 + h.z * 0.06) + h.x);
            float grow = smoothstep(0.0, 0.08, life) * (1.0 - smoothstep(0.55, 1.0, life));
            float r = (0.12 + 0.24 * h.y) * grow / cells;
            vec2 center = (vec2(c) + 0.25 + h.xy * 0.5) / cells;
            keep(best, bead(p, center, max(r, 1.0e-4)), r);
        }
    }

    // крупные: сползают рывками, за собой оставляют бисер
    float columns = 7.0;
    float col = floor(p.x * columns);
    vec4 h = hash4(ivec3(int(col), 3, 7), 43);
    if (h.w < Lens * 0.35) {
        float speed = 0.06 + h.y * 0.08;
        float phase = Time * speed + h.z;
        float y = 1.15 - fract(phase) * 1.4;
        y += sin(phase * 31.0) * 0.012;      // рывки: то цепляется, то срывается
        float x = (col + 0.3 + h.x * 0.4) / columns + sin(y * 9.0 + h.z * 6.0) * 0.008;
        float r = 0.022 + 0.018 * h.y;
        keep(best, bead(p, vec2(x, y), r), r);
        // след: бисер выше капли
        float above = p.y - y;
        if (above > 0.0 && above < 0.35) {
            float k = floor(above * 70.0);
            vec4 th = hash4(ivec3(int(col), int(k), int(floor(phase))), 47);
            if (th.w > 0.45) {
                vec2 tc = vec2(x + (th.x - 0.5) * 0.006, y + (k + 0.5) / 70.0);
                float tr = 0.0035 * (0.5 + th.y) * (1.0 - above / 0.35);
                keep(best, bead(p, tc, max(tr, 1.0e-4)), tr);
            }
        }
    }
    return best;
}

void main() {
    float aspect = float(textureSize(SceneColor, 0).x) / float(textureSize(SceneColor, 0).y);
    vec3 c = texture(SceneColor, uv).rgb;
    if (Lens > 0.001) {
        Drop drop = lens(vec2(uv.x * aspect, uv.y));
        if (drop.cover > 0.0) {
            float l2 = dot(drop.d, drop.d);
            // мир за каплей вверх ногами; капля не в фокусе — картинка в ней размыта
            vec2 shift = -drop.d * drop.r * 2.6;
            vec2 suv = uv + vec2(shift.x / aspect, shift.y);
            vec2 blur = vec2(drop.r * 0.2 / aspect, drop.r * 0.2);
            vec3 seen = texture(SceneColor, clamp(suv, vec2(0.0), vec2(1.0))).rgb * 0.4
                    + texture(SceneColor, clamp(suv + blur, vec2(0.0), vec2(1.0))).rgb * 0.15
                    + texture(SceneColor, clamp(suv - blur, vec2(0.0), vec2(1.0))).rgb * 0.15
                    + texture(SceneColor, clamp(suv + vec2(blur.x, -blur.y), vec2(0.0), vec2(1.0))).rgb * 0.15
                    + texture(SceneColor, clamp(suv + vec2(-blur.x, blur.y), vec2(0.0), vec2(1.0))).rgb * 0.15;
            seen *= 1.0 - 0.2 * smoothstep(0.45, 1.0, l2);
            // блик неба на верхнем скате, у крошечных капель не виден
            vec2 g = drop.d - vec2(-0.3, 0.42);
            float spark = exp(-dot(g, g) * 40.0) * smoothstep(0.004, 0.015, drop.r);
            c = mix(c, seen, drop.cover) + vec3(0.9, 0.95, 1.0) * spark * drop.cover * 0.2;
        }
    }

    float l = dot(c, vec3(0.2126, 0.7152, 0.0722));
    if (AutumnLite > 0.5 && AutumnLight > 0.001) {
        // лёгкий тон: свет осени без граней и без копии мира — освещённое (светлое) теплее, тень
        // (тёмное) холоднее; у самого светлого (небо) слабее. Подобрано под полный тон по снимкам
        vec3 shade = mix(vec3(0.68, 0.72, 0.82), vec3(1.14, 1.06, 0.94), smoothstep(0.03, 0.4, l));
        c *= mix(vec3(1.0), shade, AutumnLight * 0.9 * (1.0 - smoothstep(0.65, 0.8, l)));
        l = dot(c, vec3(0.2126, 0.7152, 0.0722));
    }
    float desat = 0.16 * Rain + 0.24 * Storm + 0.1 * Snow + 0.18 * Blizzard;
    c = mix(c, vec3(l), clamp(desat, 0.0, 0.6));
    // дождь холодит кадр; снег и так холодный — ему чуть-чуть, иначе всё уходит в голубое
    c *= mix(vec3(1.0), vec3(0.93, 0.97, 1.05), clamp(Rain + Snow * 0.35, 0.0, 1.0) * 0.8);
    c *= 1.0 - 0.1 * Storm;
    if (AutumnSky > 0.001 && (AutumnGlow > 0.5 || AutumnLite > 0.5)) {
        // тёплый свет, тени чуть глубже, краски чуть гуще
        vec3 warm = c * mix(vec3(0.96, 0.97, 1.0), vec3(1.04, 1.0, 0.92), smoothstep(0.05, 0.6, l));
        warm = mix(vec3(dot(warm, vec3(0.2126, 0.7152, 0.0722))), warm, 1.06);
        c = mix(c, max(warm, vec3(0.0)), AutumnSky);
    }
    if (Spooky > 0.001) {
        vec3 shadow = vec3(0.52, 0.28, 0.74);
        vec3 light = vec3(1.12, 0.78, 0.5);
        vec3 toned = c * mix(shadow * 1.45, light, smoothstep(0.03, 0.55, l));
        c = mix(c, toned * 0.92, Spooky);
    }
    vec2 q = uv - 0.5;
    c *= 1.0 - dot(q, q) * (0.3 * Storm + 0.65 * Spooky + 0.2 * Blizzard);
    c += FlashColor * Flash * 0.035;
    fragColor = vec4(c, 1.0);
}
