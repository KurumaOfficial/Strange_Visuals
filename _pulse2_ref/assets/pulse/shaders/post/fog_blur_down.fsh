#version 330
#extension GL_ARB_separate_shader_objects : require

// Fog Blur, первый шаг вниз: kawase-даунсэмпл кадра (выборки как у trail_kawase_down),
// но цвет каждой выборки домножен на её маску тумана, а сама маска идёт в альфу.
// Дальше по пирамиде размывается уже premultiplied, и сведение делит цвет на альфу:
// в размытое попадает только то, что в тумане. Ближний план (маска 0) в него не
// затекает — вокруг дерева на фоне неба нет ни тёмного ореола, ни кольца.
// 1.21.11: пайплайн FogBlur.PIPELINE_DOWN, юниформы 1.21.4 — в блоке FogParams.
// 26.3: глубина reversed-Z (небо — 0.0), NDC z — по устройству (pulse:depth.glsl, RENDERPEARL_DEPTH_IS_ZERO_TO_ONE); InvMvp
// строится из reversed-Z проекции, которой нарисован кадр.

#include <pulse:depth.glsl>

uniform sampler2D InSampler;
uniform sampler2D DepthSampler;

layout(std140) uniform FogParams {
    mat4 InvMvp;
    vec4 Fog;   // начало и конец тумана (блоки), смещение выборок
    vec4 Tint;  // цвет подкраски, доля подкраски
};

#define FogStart Fog.x
#define FogEnd Fog.y
#define Offset Fog.z

layout(location = 0) in vec2 texCoord;
layout(location = 0) out vec4 fragColor;

float fogAt(vec2 p) {
    float depth = texture(DepthSampler, p).r;
    // небо (и всё за дальней плоскостью) — туман целиком
    if (depth <= 0.00005) {
        return 1.0;
    }
    vec4 world = InvMvp * vec4(p * 2.0 - 1.0, pulse_depth_to_ndc(depth), 1.0);
    return smoothstep(FogStart, FogEnd, length(world.xyz / world.w));
}

vec4 tap(vec2 p) {
    float fog = fogAt(p);
    return vec4(texture(InSampler, p).rgb * fog, fog);
}

void main() {
    vec2 o = 0.5 / vec2(textureSize(InSampler, 0)) * Offset;

    vec4 sum = tap(texCoord) * 4.0;
    sum += tap(texCoord - o);
    sum += tap(texCoord + o);
    sum += tap(texCoord + vec2(o.x, -o.y));
    sum += tap(texCoord - vec2(o.x, -o.y));

    fragColor = sum / 8.0;
}
