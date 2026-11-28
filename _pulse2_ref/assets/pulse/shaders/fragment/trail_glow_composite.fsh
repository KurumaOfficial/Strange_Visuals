#version 150

in vec2 uv;
out vec4 fragColor;

uniform sampler2D InSampler;
uniform float Intensity;

// Аддитивный композит размытого glow-буфера на основной кадр (blend GL_ONE/GL_ONE снаружи)
void main() {
    fragColor = texture(InSampler, uv) * Intensity;
}
