#version 150

in vec2 uv;
out vec4 fragColor;

uniform sampler2D InSampler;
uniform float Offset;

// Dual-kawase downsample: 5 tap (центр x4 + диагонали)
void main() {
    vec2 halfpixel = 0.5 / vec2(textureSize(InSampler, 0));
    float o = Offset;

    vec4 sum = texture(InSampler, uv) * 4.0;
    sum += texture(InSampler, uv - halfpixel * o);
    sum += texture(InSampler, uv + halfpixel * o);
    sum += texture(InSampler, uv + vec2(halfpixel.x, -halfpixel.y) * o);
    sum += texture(InSampler, uv - vec2(halfpixel.x, -halfpixel.y) * o);

    fragColor = sum / 8.0;
}
