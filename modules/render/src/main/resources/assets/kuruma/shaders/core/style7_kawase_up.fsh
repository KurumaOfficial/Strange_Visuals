#version 330

// Kuruma style 7 blur, up a level: style 7's kawase upscale - four taps two offsets away along the
// axes and four diagonal ones weighted twice, over twelve, written opaque.

uniform sampler2D Sampler0;

layout(std140) uniform Style7Kawase {
    vec4 Texels;   // input texel width, height; output texel width, height
    vec4 Offset;   // x: the offset
};

out vec4 fragColor;

void main() {
    vec2 uHalfTexelSize = Texels.xy;
    float uOffset = Offset.x;
    vec2 texCoord = gl_FragCoord.xy * Texels.zw;

    fragColor = (
        texture(Sampler0, texCoord + vec2(-uHalfTexelSize.x * 2, 0) * uOffset) +
        texture(Sampler0, texCoord + vec2(-uHalfTexelSize.x, uHalfTexelSize.y) * uOffset) * 2 +
        texture(Sampler0, texCoord + vec2(0, uHalfTexelSize.y * 2) * uOffset) +
        texture(Sampler0, texCoord + uHalfTexelSize * uOffset) * 2 +
        texture(Sampler0, texCoord + vec2(uHalfTexelSize.x * 2, 0) * uOffset) +
        texture(Sampler0, texCoord + vec2(uHalfTexelSize.x, -uHalfTexelSize.y) * uOffset) * 2 +
        texture(Sampler0, texCoord + vec2(0, -uHalfTexelSize.y * 2) * uOffset) +
        texture(Sampler0, texCoord - uHalfTexelSize * uOffset) * 2
    ) / 12;

    fragColor.a = 1;
}
