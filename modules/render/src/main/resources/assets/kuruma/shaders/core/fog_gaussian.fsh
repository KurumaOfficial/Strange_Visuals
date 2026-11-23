#version 330

uniform sampler2D Source;
layout(std140) uniform FogKernel {
    vec4 AxisCenterCount;
    vec4 Taps[20];
};
in vec2 texCoord;
out vec4 fragColor;

void main() {
    vec3 sum = texture(Source, texCoord).rgb * AxisCenterCount.z;
    for (int index = 0; index < int(AxisCenterCount.w); ++index) {
        vec2 offset = AxisCenterCount.xy * Taps[index].x;
        vec3 samples = texture(Source, texCoord - offset).rgb + texture(Source, texCoord + offset).rgb;
        sum += samples * Taps[index].y;
    }
    fragColor = vec4(sum, 1.0);
}
