#version 330
#extension GL_ARB_separate_shader_objects : require

uniform sampler2D InSampler;

layout(location = 0) in vec2 texCoord;
layout(location = 0) out vec4 fragColor;

layout(std140) uniform Params {
    vec4 Tint;
    vec4 VibExposure;
};

void main() {
    vec3 tint = Tint.rgb;
    float vibrance = VibExposure.x;
    float exposure = VibExposure.y;

    vec4 src = texture(InSampler, texCoord);
    vec3 color = src.rgb;

    color *= exp2(exposure);

    float luma = dot(color, vec3(0.299, 0.587, 0.114));
    float maxC = max(color.r, max(color.g, color.b));
    float minC = min(color.r, min(color.g, color.b));
    float sat = maxC - minC;
    float amount = vibrance * (1.0 - sat);
    color = mix(vec3(luma), color, 1.0 + amount);

    fragColor = vec4(color * tint, src.a);
}
