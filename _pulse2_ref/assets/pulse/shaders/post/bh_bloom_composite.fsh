#version 330
#extension GL_ARB_separate_shader_objects : require

uniform sampler2D InSampler;     // original main FB (copied to swap)
uniform sampler2D BloomSampler;  // final pyramid LOD0 — sum of upsample chain

layout(location = 0) in vec2 texCoord;
layout(location = 0) out vec4 fragColor;

layout(std140) uniform Params {
    vec4 BloomParams; // x = strength
};

// Same tent filter used in the upsample chain — applied once more here so
// the /2 -> full-res final step is also smoothed.
vec3 tentUpsample(sampler2D tex, vec2 uv) {
    vec2 px = 1.0 / vec2(textureSize(tex, 0));
    vec3 s = vec3(0.0);
    s += texture(tex, uv).rgb                                   * 0.25;
    s += texture(tex, uv + vec2( px.x,  0.0)).rgb               * 0.125;
    s += texture(tex, uv + vec2(-px.x,  0.0)).rgb               * 0.125;
    s += texture(tex, uv + vec2( 0.0,   px.y)).rgb              * 0.125;
    s += texture(tex, uv + vec2( 0.0,  -px.y)).rgb              * 0.125;
    s += texture(tex, uv + vec2( px.x,  px.y)).rgb              * 0.0625;
    s += texture(tex, uv + vec2(-px.x,  px.y)).rgb              * 0.0625;
    s += texture(tex, uv + vec2( px.x, -px.y)).rgb              * 0.0625;
    s += texture(tex, uv + vec2(-px.x, -px.y)).rgb              * 0.0625;
    return s;
}

void main() {
    vec3 base  = texture(InSampler, texCoord).rgb;
    vec3 bloom = tentUpsample(BloomSampler, texCoord);

    fragColor = vec4(base + bloom * BloomParams.x, 1.0);
}
