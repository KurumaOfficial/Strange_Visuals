#version 150

in vec4 vertexColor;
in vec2 texCoord;

uniform sampler2D Sampler0;

out vec4 fragColor;

void main() {
    vec4 sample = texture(Sampler0, texCoord);
    if (sample.a < 0.01) discard;
    fragColor = sample * vertexColor;
}
