#version 330

// Part of the eighth style's hand outline culling (ADR-0390): one pixel of this small target answers, for the 8 x 8
// block of the trail buffer it stands for, "is any pixel of the block not zero" in two channels: red for the trail
// (the channel the outline pass reads at its own pixel only), green for the hand itself (the channel its ring and
// field samples read from a distance). Own text.

uniform sampler2D Sampler0;

out vec4 fragColor;

void main() {
    ivec2 size = textureSize(Sampler0, 0);
    ivec2 origin = ivec2(gl_FragCoord.xy) * 8;
    float held = 0.0;
    float hand = 0.0;
    for (int y = 0; y < 8; y++) {
        for (int x = 0; x < 8; x++) {
            vec2 found = texelFetch(Sampler0, min(origin + ivec2(x, y), size - 1), 0).rg;
            held = max(held, found.r);
            hand = max(hand, found.g);
        }
    }
    fragColor = vec4(held > 0.0 ? 1.0 : 0.0, hand > 0.0 ? 1.0 : 0.0, 0.0, 1.0);
}
