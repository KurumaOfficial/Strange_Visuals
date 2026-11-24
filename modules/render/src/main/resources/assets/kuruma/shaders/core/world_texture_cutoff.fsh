#version 150
// Third-party shader taken as an asset; source, author and licence: Docs/THIRD_PARTY_NOTICES.md.

in vec4 vertexColor;
in vec2 texCoord;

uniform sampler2D Sampler0;

out vec4 fragColor;

void main() {
    vec4 sample = texture(Sampler0, texCoord);
    if (sample.a < 0.01) discard;
    fragColor = sample * vertexColor;
}
