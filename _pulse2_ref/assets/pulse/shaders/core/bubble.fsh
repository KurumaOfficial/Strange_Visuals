#version 330
#extension GL_ARB_separate_shader_objects : require

// 26.3: понимает OIT («Улучшенная прозрачность») — слои BillboardLayers подаёт submit-код,
// и ваниль рисует их OIT-стадиями (шаблон — ванильный core/position_color.fsh). Без OIT_*
// дефайнов (свои проходы: частицы, пузыри, круги прыжка) — прежний вывод.
#include <minecraft:oit.glsl>

layout(location = 0) in vec4 vertexColor;
layout(location = 1) in vec2 texCoord;

uniform sampler2D Sampler0;

#ifndef OIT_ALPHA_ONLY
layout(location = 0) out vec4 fragColor;
#endif

vec4 calculateFinalColor(vec4 color) {
    #ifdef OIT_ACCUMULATE
    color = sampleColorForAccumulation(color);
    #endif
    return color;
}

void main() {
    vec4 sample = texture(Sampler0, texCoord);
    if (sample.a < 0.01) discard;
    vec4 color = sample * vertexColor;

    #ifdef OIT_ALPHA_ONLY
    executeAlphaOnlyPhase(gl_FragCoord.z, color.a);
    #else
    fragColor = calculateFinalColor(color);
    #endif
}
