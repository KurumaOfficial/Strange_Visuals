#version 330

// One step of the player glow's mip chain (ADR-0210): the next level down, each texel the average
// of the four above it (a bilinear read at the texel's centre), the same box filter as the driver's.

uniform sampler2D Source;
in vec2 uv;
out vec4 fragColor;

void main() {
    fragColor = texture(Source, uv);
}
