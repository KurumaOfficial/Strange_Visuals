#version 330

// Kuruma style 6 HUD blur, up a level: the 2.0 reference's dual-Kawase upsample (its
// trail_kawase_up.fsh, also used by its fog pyramid) - eight taps round a diamond, the four on the
// diagonals twice, over twelve. The formulas are the reference's; only the inputs differ (see
// style6_blur_down.fsh).

uniform sampler2D Sampler0;

layout(std140) uniform Style6Blur {
    vec4 Params;   // x: the offset, yz: the output texel's width and height
};

out vec4 fragColor;

void main() {
    vec2 uv = gl_FragCoord.xy * Params.yz;
    vec2 halfpixel = 0.5 / vec2(textureSize(Sampler0, 0));
    float o = Params.x;

    vec4 sum = texture(Sampler0, uv + vec2(-halfpixel.x * 2.0, 0.0) * o);
    sum += texture(Sampler0, uv + vec2(-halfpixel.x, halfpixel.y) * o) * 2.0;
    sum += texture(Sampler0, uv + vec2(0.0, halfpixel.y * 2.0) * o);
    sum += texture(Sampler0, uv + vec2(halfpixel.x, halfpixel.y) * o) * 2.0;
    sum += texture(Sampler0, uv + vec2(halfpixel.x * 2.0, 0.0) * o);
    sum += texture(Sampler0, uv + vec2(halfpixel.x, -halfpixel.y) * o) * 2.0;
    sum += texture(Sampler0, uv + vec2(0.0, -halfpixel.y * 2.0) * o);
    sum += texture(Sampler0, uv + vec2(-halfpixel.x, -halfpixel.y) * o) * 2.0;

    fragColor = sum / 12.0;
}
