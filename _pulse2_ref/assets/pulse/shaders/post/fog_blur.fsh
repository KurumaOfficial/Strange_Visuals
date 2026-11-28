#version 330
#extension GL_ARB_separate_shader_objects : require

// Fog Blur — сведение резкого кадра с размытым (порт FogBlur из kimiko).
//
// Всё дальше дистанции тумана уходит в размытую и подкрашенную копию кадра, небо —
// целиком. Маска — smoothstep по настоящему расстоянию до пикселя в блоках: глубина
// разворачивается обратной MVP, а не линеаризуется по дальности прорисовки.
// 1.21.11: пайплайн FogBlur.PIPELINE_COMPOSITE, юниформы 1.21.4 — в блоке FogParams.
// 26.3: глубина reversed-Z (небо — 0.0), NDC z — по устройству (pulse:depth.glsl, RENDERPEARL_DEPTH_IS_ZERO_TO_ONE); InvMvp
// строится из reversed-Z проекции, которой нарисован кадр.

#include <pulse:depth.glsl>

uniform sampler2D InSampler;
uniform sampler2D BlurSampler;
uniform sampler2D DepthSampler;

layout(std140) uniform FogParams {
    mat4 InvMvp;
    vec4 Fog;   // начало и конец тумана (блоки), смещение выборок
    vec4 Tint;  // цвет подкраски, доля подкраски
};

#define FogStart Fog.x
#define FogEnd Fog.y
#define TintColor Tint.rgb
#define TintMix Tint.a

layout(location = 0) in vec2 texCoord;
layout(location = 0) out vec4 fragColor;

float fogFor(float depth) {
    // небо (и всё за дальней плоскостью) — туман целиком
    if (depth <= 0.00005) {
        return 1.0;
    }
    vec4 world = InvMvp * vec4(texCoord * 2.0 - 1.0, pulse_depth_to_ndc(depth), 1.0);
    return smoothstep(FogStart, FogEnd, length(world.xyz / world.w));
}

void main() {
    // Глубина — только своя. Трюк kimiko «дальняя глубина из креста соседей» давал
    // светлую кайму: крайний пиксель листвы брал глубину неба и уходил в туман целиком.
    float fog = fogFor(texture(DepthSampler, texCoord).r);

    vec4 src = texture(InSampler, texCoord);

    // Размытое приходит premultiplied по маске тумана (fog_blur_down.fsh): деление даёт
    // размытие одного того, что в тумане, без затёкшего ближнего плана. Защита от
    // ореолов по расхождению с кадром поэтому не нужна — она-то и рисовала кольцо
    // сырого неба вокруг деревьев и выдёргивала резкую луну из размытого пятна.
    // На почти нулевом весе деление вытаскивает ошибку округления восьми бит — там
    // плавно остаётся кадр (туман в таком пикселе всё равно почти нулевой).
    vec4 layer = texture(BlurSampler, texCoord);
    vec3 blurred = mix(src.rgb, layer.rgb / max(layer.a, 1.0e-4), smoothstep(0.004, 0.03, layer.a));

    blurred = mix(blurred, TintColor, TintMix);
    fragColor = vec4(mix(src.rgb, blurred, fog), src.a);
}
