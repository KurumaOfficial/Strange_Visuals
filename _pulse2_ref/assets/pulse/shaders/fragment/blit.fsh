#version 150

in vec2 uv;
out vec4 fragColor;

uniform sampler2D InSampler;

void main() {
    fragColor = texture(InSampler, uv);
}
