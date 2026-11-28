#version 330
#extension GL_ARB_separate_shader_objects : require

// Dual-kawase upsample: 8 выборок по ромбу — пирамида Fog Blur (своя копия trail_kawase_up: шейдер принадлежит пакету пайплайна).
uniform sampler2D InSampler;

layout(std140) uniform KawaseParams {
    vec4 Params; // x — смещение выборок, y — сила свечения на композите
};

layout(location = 0) in vec2 texCoord;
layout(location = 0) out vec4 fragColor;

void main() {
    vec2 halfpixel = 0.5 / vec2(textureSize(InSampler, 0));
    float o = Params.x;

    vec4 sum = texture(InSampler, texCoord + vec2(-halfpixel.x * 2.0, 0.0) * o);
    sum += texture(InSampler, texCoord + vec2(-halfpixel.x, halfpixel.y) * o) * 2.0;
    sum += texture(InSampler, texCoord + vec2(0.0, halfpixel.y * 2.0) * o);
    sum += texture(InSampler, texCoord + vec2(halfpixel.x, halfpixel.y) * o) * 2.0;
    sum += texture(InSampler, texCoord + vec2(halfpixel.x * 2.0, 0.0) * o);
    sum += texture(InSampler, texCoord + vec2(halfpixel.x, -halfpixel.y) * o) * 2.0;
    sum += texture(InSampler, texCoord + vec2(0.0, -halfpixel.y * 2.0) * o);
    sum += texture(InSampler, texCoord + vec2(-halfpixel.x, -halfpixel.y) * o) * 2.0;

    fragColor = sum / 12.0;
}
