#version 330

uniform sampler2D InSampler;

layout(std140) uniform Jfa {
    vec4 Jump;
};

out vec4 fragColor;

ivec2 readPixel(vec4 encoded) {
    ivec4 bytes = ivec4(round(255.0 * encoded));
    return bytes.xy + 256 * bytes.zw;
}

void main() {
    ivec2 position = ivec2(gl_FragCoord.xy);
    ivec2 dimensions = textureSize(InSampler, 0);
    int stride = int(Jump.x);
    float bestDistance = 1e15;
    vec4 winner = vec4(1.0);
    for (int candidate = 0; candidate < 9; ++candidate) {
        ivec2 offset = ivec2(candidate % 3 - 1, candidate / 3 - 1);
        ivec2 tested = position + offset * stride;
        if (any(lessThan(tested, ivec2(0))) || any(greaterThanEqual(tested, dimensions))) {
            continue;
        }
        vec4 encoded = texelFetch(InSampler, tested, 0);
        ivec2 seed = readPixel(encoded);
        if (any(equal(seed, ivec2(65535)))) {
            continue;
        }
        vec2 difference = vec2(seed - position);
        float squared = dot(difference, difference);
        if (squared < bestDistance) {
            bestDistance = squared;
            winner = encoded;
        }
    }
    fragColor = winner;
}
