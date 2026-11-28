#version 150

in vec2 uv;
out vec4 fragColor;

uniform sampler2D InSampler;

// Soft-knee bright pass + 4-tap box downsample → 1/2-res bloom source.
void main() {
    vec2 px = 1.0 / vec2(textureSize(InSampler, 0));

    vec3 c = vec3(0.0);
    c += texture(InSampler, uv + vec2( px.x,  px.y)).rgb;
    c += texture(InSampler, uv + vec2(-px.x,  px.y)).rgb;
    c += texture(InSampler, uv + vec2( px.x, -px.y)).rgb;
    c += texture(InSampler, uv + vec2(-px.x, -px.y)).rgb;
    c *= 0.25;

    float luma = dot(c, vec3(0.299, 0.587, 0.114));
    float weight = smoothstep(0.22, 0.65, luma);
    c = c * weight * 2.4;

    fragColor = vec4(c, 1.0);
}
