#version 330

// Copies the scene unchanged: the "none" side of a two-effect hand.
uniform sampler2D SceneSampler;

in vec2 texCoord;
out vec4 fragColor;

void main() {
    fragColor = texture(SceneSampler, texCoord);
}
