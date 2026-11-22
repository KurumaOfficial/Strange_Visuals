#version 330

uniform sampler2D PlayerDepth;
uniform sampler2D WorldDepth;
layout(std140) uniform PlayerOutline {
    vec4 Tint;
    vec4 Glow;
};
out vec4 fragColor;

const float DEPTH_EPSILON = 0.000001;
const ivec2 directions[8] = ivec2[8](
    ivec2(0, 1), ivec2(1, 0), ivec2(0, -1), ivec2(-1, 0),
    ivec2(1, 1), ivec2(1, -1), ivec2(-1, 1), ivec2(-1, -1)
);

float visible(ivec2 pixel, float centerDepth, ivec2 lastPixel) {
    pixel = clamp(pixel, ivec2(0), lastPixel);
    float player = texelFetch(PlayerDepth, pixel, 0).r;
    if (player >= 1.0) {
        return 0.0;
    }
    float world = texelFetch(WorldDepth, pixel, 0).r;
    return player <= min(world, centerDepth) + DEPTH_EPSILON ? 1.0 : 0.0;
}

void main() {
    ivec2 pixel = ivec2(gl_FragCoord.xy);
    ivec2 lastPixel = textureSize(PlayerDepth, 0) - 1;
    float depth = texelFetch(WorldDepth, pixel, 0).r;
    if (visible(pixel, depth, lastPixel) > 0.0) {
        discard;
    }

    float contour = 0.0;
    float haze = 0.0;
    int inner = max(1, int(round(Glow.x * 1.5)));
    int outer = max(2, int(round(Glow.x * 3.0)));
    for (int i = 0; i < 8; i++) {
        ivec2 direction = directions[i];
        float nearest = visible(pixel + direction, depth, lastPixel);
        contour = max(contour, nearest);
        if (Glow.y > 0.0) {
            haze += 0.65 * visible(pixel + inner * direction, depth, lastPixel);
            haze += 0.35 * visible(pixel + outer * direction, depth, lastPixel);
        }
    }
    float alpha = Tint.a * (1.0 - exp(-contour * Glow.z - haze * Glow.y * 0.25));
    if (alpha < 0.002) {
        discard;
    }
    fragColor = vec4(Tint.rgb, alpha);
}
