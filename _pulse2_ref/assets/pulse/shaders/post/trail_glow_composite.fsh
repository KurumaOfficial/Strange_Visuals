#version 330
#extension GL_ARB_separate_shader_objects : require

// Аддитивный композит размытого glow-буфера на основной кадр (блендинг ADDITIVE у пайплайна).
uniform sampler2D InSampler;

layout(std140) uniform KawaseParams {
    vec4 Params; // x — смещение выборок, y — сила свечения на композите
};

layout(location = 0) in vec2 texCoord;
layout(location = 0) out vec4 fragColor;

void main() {
    fragColor = texture(InSampler, texCoord) * Params.y;
}
