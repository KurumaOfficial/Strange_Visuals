#version 330

// A development probe (ADR-0369): shows a depth image as the distance along the view in blocks, one grey level per
// quarter block up to 64 blocks, and the sky (depth 1.0) as magenta, so that a frame can be compared with the world.

uniform sampler2D Depth;
layout(std140) uniform ProbeParams {
    vec4 NearFarScale;
};
in vec2 texCoord;
out vec4 fragColor;

void main() {
    float d = texelFetch(Depth, ivec2(gl_FragCoord.xy), 0).r;
    if (d >= 1.0) {
        fragColor = vec4(1.0, 0.0, 1.0, 1.0);
        return;
    }
    float n = NearFarScale.x;
    float f = NearFarScale.y;
    float blocks = n * f / (f - d * (f - n));
    fragColor = vec4(vec3(clamp(blocks / NearFarScale.z, 0.0, 1.0)), 1.0);
}
