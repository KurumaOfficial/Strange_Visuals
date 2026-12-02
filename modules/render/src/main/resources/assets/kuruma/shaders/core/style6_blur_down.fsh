#version 330

// Kuruma style 6 HUD blur, down a level: the 2.0 reference's dual-Kawase downsample (its
// trail_kawase_down.fsh, also used by its fog pyramid) - the pixel four times and its four diagonal
// neighbours at the offset, over eight. The formulas are the reference's; only the inputs differ:
// the output pixel's place comes from the fragment's own coordinates and the output's texel size
// (the pass draws one big triangle, cut to the cards' boxes by a scissor), the offset from a uniform block.

uniform sampler2D Sampler0;

layout(std140) uniform Style6Blur {
    vec4 Params;   // x: the offset, yz: the output texel's width and height
};

out vec4 fragColor;

void main() {
    vec2 uv = gl_FragCoord.xy * Params.yz;
    vec2 halfpixel = 0.5 / vec2(textureSize(Sampler0, 0));
    float o = Params.x;

    vec4 sum = texture(Sampler0, uv) * 4.0;
    sum += texture(Sampler0, uv - halfpixel * o);
    sum += texture(Sampler0, uv + halfpixel * o);
    sum += texture(Sampler0, uv + vec2(halfpixel.x, -halfpixel.y) * o);
    sum += texture(Sampler0, uv - vec2(halfpixel.x, -halfpixel.y) * o);

    fragColor = sum / 8.0;
}
