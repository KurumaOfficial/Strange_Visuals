#version 330

// Part of the eighth style's hand outline culling (ADR-0390): widens the green (hand) channel of the block mask by
// uGrow.x blocks along one axis (uGrow.yz is the step), the red (trail) channel stays as it is. Run once along x and
// once along y, which widens it to a square. Own text.

layout(std140) uniform Uniforms {
    vec4 uGrow;
};

uniform sampler2D Sampler0;

out vec4 fragColor;

void main() {
    ivec2 size = textureSize(Sampler0, 0);
    ivec2 at = ivec2(gl_FragCoord.xy);
    ivec2 step = ivec2(uGrow.y + 0.5, uGrow.z + 0.5);
    int blocks = int(uGrow.x + 0.5);
    vec2 own = texelFetch(Sampler0, at, 0).rg;
    float near = own.g;
    for (int i = 1; i <= blocks; i++) {
        near = max(near, texelFetch(Sampler0, clamp(at + step * i, ivec2(0), size - 1), 0).g);
        near = max(near, texelFetch(Sampler0, clamp(at - step * i, ivec2(0), size - 1), 0).g);
    }
    fragColor = vec4(own.r, near, 0.0, 1.0);
}
