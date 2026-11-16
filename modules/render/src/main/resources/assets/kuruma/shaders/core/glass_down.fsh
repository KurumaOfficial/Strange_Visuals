#version 330

// Kuruma glass blur, down a level (dual Kawase): the pixel four times and its four diagonal
// neighbours at the offset, over eight.

uniform sampler2D Sampler0;

layout(std140) uniform Blur {
    vec4 Size;  // source width, height, offset
};

in vec2 texCoord;
out vec4 fragColor;

void main() {
    vec2 h = Size.z / Size.xy;
    vec4 sum = texture(Sampler0, texCoord) * 4.0;
    sum += texture(Sampler0, texCoord - h);
    sum += texture(Sampler0, texCoord + h);
    sum += texture(Sampler0, texCoord + vec2(h.x, -h.y));
    sum += texture(Sampler0, texCoord - vec2(h.x, -h.y));
    fragColor = sum / 8.0;
}
