#version 330

// Kuruma glass blur, up a level (dual Kawase): the four sides at twice the offset and the four
// diagonals, twice as heavy, over twelve.

uniform sampler2D Sampler0;

layout(std140) uniform Blur {
    vec4 Size;  // source width, height, offset
};

in vec2 texCoord;
out vec4 fragColor;

void main() {
    vec2 h = Size.z / Size.xy;
    vec4 sum = texture(Sampler0, texCoord + vec2(-h.x * 2.0, 0.0));
    sum += texture(Sampler0, texCoord + vec2(-h.x, h.y)) * 2.0;
    sum += texture(Sampler0, texCoord + vec2(0.0, h.y * 2.0));
    sum += texture(Sampler0, texCoord + vec2(h.x, h.y)) * 2.0;
    sum += texture(Sampler0, texCoord + vec2(h.x * 2.0, 0.0));
    sum += texture(Sampler0, texCoord + vec2(h.x, -h.y)) * 2.0;
    sum += texture(Sampler0, texCoord + vec2(0.0, -h.y * 2.0));
    sum += texture(Sampler0, texCoord + vec2(-h.x, -h.y)) * 2.0;
    fragColor = sum / 12.0;
}
