#version 330
#extension GL_ARB_separate_shader_objects : require

// JFA init: каждый пиксель маски кодирует свои координаты как seed (16 бит на ось,
// упакованы в RGBA), пустые пиксели получают "бесконечность" (65535).
uniform sampler2D InSampler;

layout(location = 0) in vec2 texCoord;
layout(location = 0) out vec4 fragColor;

void main() {
    if (texture(InSampler, texCoord).a > 0.1) {
        vec2 p = floor(gl_FragCoord.xy);
        vec2 hi = floor(p / 256.0);
        vec2 lo = p - hi * 256.0;
        fragColor = vec4(hi.x, lo.x, hi.y, lo.y) / 255.0;
    } else {
        fragColor = vec4(1.0);
    }
}
