#version 330
#extension GL_ARB_separate_shader_objects : require

uniform sampler2D LowSampler;   // lower-resolution LOD (the one being upsampled)
uniform sampler2D HighSampler;  // next-higher LOD (added to the upsample result)

layout(location = 0) in vec2 texCoord;
layout(location = 0) out vec4 fragColor;

// 9-tap tent filter on the low-res source. Each upsample step in a Kawase /
// COD-style pyramid bloom only doubles the LOD resolution, so tent filtering
// gives a smooth gradient with no visible blocks.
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
    vec3 low  = tentUpsample(LowSampler, texCoord);
    vec3 high = texture(HighSampler, texCoord).rgb;
    fragColor = vec4(low + high, 1.0);
}
