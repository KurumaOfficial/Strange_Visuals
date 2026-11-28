#version 150

in vec2 uv;
out vec4 fragColor;

uniform sampler2D InSampler;

// Pure 4-tap box downsample (bright-pass already applied to LOD0).
void main() {
    vec2 px = 1.0 / vec2(textureSize(InSampler, 0));

    vec3 c = vec3(0.0);
    c += texture(InSampler, uv + vec2( px.x,  px.y)).rgb;
    c += texture(InSampler, uv + vec2(-px.x,  px.y)).rgb;
    c += texture(InSampler, uv + vec2( px.x, -px.y)).rgb;
    c += texture(InSampler, uv + vec2(-px.x, -px.y)).rgb;
    c *= 0.25;

    fragColor = vec4(c, 1.0);
}
