#version 330

// Takes the hand off the screen: wherever the hand wrote depth, the scene as it was before the
// hand returns. The reference drew a hidden hand with colour writes off, so no part of it showed.

uniform sampler2D SceneSampler;
uniform sampler2D DepthSampler;

in vec2 texCoord;
out vec4 fragColor;

void main() {
    if (texture(DepthSampler, texCoord).r >= 1.0) {
        discard;
    }
    fragColor = texture(SceneSampler, texCoord);
}
