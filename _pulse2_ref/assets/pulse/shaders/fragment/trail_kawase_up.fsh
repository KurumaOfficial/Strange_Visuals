#version 150

in vec2 uv;
out vec4 fragColor;

uniform sampler2D InSampler;
uniform float Offset;

// Dual-kawase upsample: 8 tap по ромбу
void main() {
    vec2 halfpixel = 0.5 / vec2(textureSize(InSampler, 0));
    float o = Offset;

    vec4 sum = texture(InSampler, uv + vec2(-halfpixel.x * 2.0, 0.0) * o);
    sum += texture(InSampler, uv + vec2(-halfpixel.x, halfpixel.y) * o) * 2.0;
    sum += texture(InSampler, uv + vec2(0.0, halfpixel.y * 2.0) * o);
    sum += texture(InSampler, uv + vec2(halfpixel.x, halfpixel.y) * o) * 2.0;
    sum += texture(InSampler, uv + vec2(halfpixel.x * 2.0, 0.0) * o);
    sum += texture(InSampler, uv + vec2(halfpixel.x, -halfpixel.y) * o) * 2.0;
    sum += texture(InSampler, uv + vec2(0.0, -halfpixel.y * 2.0) * o);
    sum += texture(InSampler, uv + vec2(-halfpixel.x, -halfpixel.y) * o) * 2.0;

    fragColor = sum / 12.0;
}
