#version 330
#extension GL_ARB_separate_shader_objects : require

uniform sampler2D InSampler;

layout(location = 0) in vec2 texCoord;
layout(location = 0) out vec4 fragColor;

// Soft-knee bright pass + 4-tap box downsample.
// Outputs to a 1/4-resolution bloom texture.
void main() {
    vec2 px = 1.0 / vec2(textureSize(InSampler, 0));

    vec3 c = vec3(0.0);
    c += texture(InSampler, texCoord + vec2( px.x,  px.y)).rgb;
    c += texture(InSampler, texCoord + vec2(-px.x,  px.y)).rgb;
    c += texture(InSampler, texCoord + vec2( px.x, -px.y)).rgb;
    c += texture(InSampler, texCoord + vec2(-px.x, -px.y)).rgb;
    c *= 0.25;

    // Soft-knee threshold (similar in spirit to iterationT's HDR bright-pass)
    float luma = dot(c, vec3(0.299, 0.587, 0.114));
    float weight = smoothstep(0.22, 0.65, luma);
    // Boost the bloom source so the disc's already-bright pixels really push
    c = c * weight * 2.4;

    fragColor = vec4(c, 1.0);
}
