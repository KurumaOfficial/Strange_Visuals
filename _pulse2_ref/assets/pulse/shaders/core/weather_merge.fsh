#version 330
#extension GL_ARB_separate_shader_objects : require

// 1.21.11: проход на весь экран пайплайном с vanilla core/screenquad; юниформы 1.21.4 собраны в блок WeatherMerge
// (пишет WeatherRenderer), ProjMat/ModelViewMat — ванильные Projection/DynamicTransforms.
// 26.3: глубина reversed-Z (небо — 0.0), NDC z — по устройству (pulse:depth.glsl, RENDERPEARL_DEPTH_IS_ZERO_TO_ONE); InvViewProj —
// обратная reversed-Z матрица, которой нарисован кадр.

#include <pulse:depth.glsl>

layout(std140) uniform WeatherMerge {
    mat4 InvViewProj;
    float Scale;       // во сколько раз буфер частиц меньше экрана
    float FogDown;     // во сколько раз буфер тумана меньше экрана
    float FogPass;     // 1 — был проход тумана (Хэллоуин, позёмка)
    float Rain;
};

// Weather: объём из уменьшенных буферов (weather_volume) — на кадр. Частицы (половина
// разрешения): из четырёх ближних текселей берутся те, у которых глубина мира та же, что у
// пикселя, — дождь не расплывается за край стены и листвы; не совпал ни один (тонкий край) —
// ближайший по глубине. Туман (четверть): окно 3×3 с гауссом — шум шагов луча расходится в
// гладкую дымку, а по глубине туман так же не перетекает через край. Так же сводится позёмка. Сквозь плотный дождь мир
// чуть дрожит: капли — линзы.

// проход на весь экран: vanilla core/screenquad отдаёт texCoord 0..1
layout(location = 0) in vec2 texCoord;
#define uv texCoord

uniform sampler2D SceneColor;
uniform sampler2D SceneDepth;
uniform sampler2D Volume;
uniform sampler2D Fog;

layout(location = 0) out vec4 fragColor;

/** Расстояние вдоль взгляда по глубине: w после обратной проекции — 1 / глубина. */
float linear(vec2 ndc, float depth) {
    return 1.0 / (InvViewProj * vec4(ndc, pulse_depth_to_ndc(depth), 1.0)).w;
}

/** Расстояние до мира под центром текселя уменьшенного буфера — там же его мерил weather_volume. */
float texelDistance(ivec2 tap, float scale, ivec2 full) {
    ivec2 at = min(ivec2((vec2(tap) + 0.5) * scale), full - 1);
    vec2 atNdc = (vec2(at) + 0.5) / vec2(full) * 2.0 - 1.0;
    return linear(atNdc, texelFetch(SceneDepth, at, 0).r);
}

vec4 particles(float center, ivec2 full) {
    ivec2 low = textureSize(Volume, 0);
    vec2 pos = gl_FragCoord.xy / Scale - 0.5;
    ivec2 base = ivec2(floor(pos));
    vec2 f = pos - vec2(base);
    vec4 sum = vec4(0.0);
    float weights = 0.0;
    vec4 nearest = vec4(0.0);
    float nearestDiff = 1.0e9;
    for (int i = 0; i < 4; i++) {
        ivec2 o = ivec2(i & 1, i >> 1);
        ivec2 tap = clamp(base + o, ivec2(0), low - 1);
        vec4 v = texelFetch(Volume, tap, 0);
        float diff = abs(texelDistance(tap, Scale, full) - center) / max(center, 1.0e-3);
        float w = (o.x == 1 ? f.x : 1.0 - f.x) * (o.y == 1 ? f.y : 1.0 - f.y) * (1.0 - smoothstep(0.02, 0.08, diff));
        sum += v * w;
        weights += w;
        if (diff < nearestDiff) {
            nearestDiff = diff;
            nearest = v;
        }
    }
    return weights > 1.0e-3 ? sum / weights : nearest;
}

vec4 fog(float center, ivec2 full) {
    ivec2 low = textureSize(Fog, 0);
    vec2 pos = gl_FragCoord.xy / FogDown - 0.5;
    ivec2 base = ivec2(floor(pos + 0.5));
    vec4 sum = vec4(0.0);
    float weights = 0.0;
    vec4 nearest = vec4(0.0);
    float nearestDiff = 1.0e9;
    for (int y = -1; y <= 1; y++) {
        for (int x = -1; x <= 1; x++) {
            ivec2 tap = clamp(base + ivec2(x, y), ivec2(0), low - 1);
            vec4 v = texelFetch(Fog, tap, 0);
            vec2 dd = vec2(tap) - pos;
            float diff = abs(texelDistance(tap, FogDown, full) - center) / max(center, 1.0e-3);
            float w = exp(-dot(dd, dd) * 0.9) * (1.0 - smoothstep(0.03, 0.12, diff));
            sum += v * w;
            weights += w;
            if (diff < nearestDiff) {
                nearestDiff = diff;
                nearest = v;
            }
        }
    }
    return weights > 1.0e-3 ? sum / weights : nearest;
}

void main() {
    ivec2 full = textureSize(SceneDepth, 0);
    ivec2 px = ivec2(gl_FragCoord.xy);
    float center = linear(uv * 2.0 - 1.0, texelFetch(SceneDepth, px, 0).r);
    vec4 v = particles(center, full);

    vec3 scene = texelFetch(SceneColor, px, 0).rgb;
    if (v.a > 0.02 && Rain > 0.01) {
        vec2 shift = vec2(0.0025, -0.004) * v.a * Rain;
        scene = texture(SceneColor, clamp(uv + shift, vec2(0.0), vec2(1.0))).rgb;
    }
    if (FogPass > 0.5) {
        vec4 f = fog(center, full);
        scene = scene * (1.0 - f.a) + f.rgb;
    }
    fragColor = vec4(scene * (1.0 - v.a) + v.rgb, 1.0);
}
