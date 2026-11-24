#version 330
// Third-party shader taken as an asset; source, author and licence: Docs/THIRD_PARTY_NOTICES.md.

// JFA init: каждый пиксель маски кодирует свои координаты как seed (16 бит на ось,
// упакованы в RGBA), пустые пиксели получают "бесконечность" (65535).
uniform sampler2D InSampler;

in vec2 texCoord;
out vec4 fragColor;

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
