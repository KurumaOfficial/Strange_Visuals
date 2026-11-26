#version 330

uniform sampler2D InSampler;

out vec4 fragColor;

vec4 storePixel(ivec2 pixel) {
    ivec2 low = pixel & 255;
    ivec2 high = pixel >> 8;
    return vec4(low, high) / 255.0;
}

void main() {
    ivec2 position = ivec2(gl_FragCoord.xy);
    ivec2 maximum = textureSize(InSampler, 0) - 1;
    ivec2 first = position * 2;
    float coverage = 0.0;
    for (int y = 0; y < 2; ++y) {
        for (int x = 0; x < 2; ++x) {
            ivec2 pixel = min(first + ivec2(x, y), maximum);
            coverage = max(coverage, texelFetch(InSampler, pixel, 0).r);
        }
    }
    fragColor = coverage > 0.5 ? storePixel(position) : vec4(1.0);
}
