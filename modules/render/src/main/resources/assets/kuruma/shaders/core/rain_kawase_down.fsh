#version 330

// Kuruma Rain blur, down a level: Rain Visuals' kawase downscale - the pixel four times and its four
// diagonal neighbours at the offset (in input texels), over eight, written opaque.

uniform sampler2D Sampler0;

layout(std140) uniform RainKawase {
    vec4 Texels;   // input texel width, height; output texel width, height
    vec4 Offset;   // x: the offset
};

out vec4 fragColor;

void main() {
    vec2 uHalfTexelSize = Texels.xy;
    float uOffset = Offset.x;
    vec2 texCoord = gl_FragCoord.xy * Texels.zw;

    fragColor = (
        texture(Sampler0, texCoord) * 4 +
        texture(Sampler0, texCoord - uHalfTexelSize.xy * uOffset) +
        texture(Sampler0, texCoord + uHalfTexelSize.xy * uOffset) +
        texture(Sampler0, texCoord + vec2(uHalfTexelSize.x, -uHalfTexelSize.y) * uOffset) +
        texture(Sampler0, texCoord - vec2(uHalfTexelSize.x, -uHalfTexelSize.y) * uOffset)
    ) / 8;

    fragColor.a = 1;
}
