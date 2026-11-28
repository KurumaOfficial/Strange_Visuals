#version 150

in vec2 uv;
out vec4 fragColor;

uniform sampler2D LowSampler;   // lower-resolution LOD being upsampled
uniform sampler2D HighSampler;  // next-higher LOD, added to the result

// 9-tap tent filter — smooth 2x upsample with no visible blocks.
vec3 tentUpsample(sampler2D tex, vec2 c) {
    vec2 px = 1.0 / vec2(textureSize(tex, 0));
    vec3 s = vec3(0.0);
    s += texture(tex, c).rgb                     * 0.25;
    s += texture(tex, c + vec2( px.x,  0.0)).rgb * 0.125;
    s += texture(tex, c + vec2(-px.x,  0.0)).rgb * 0.125;
    s += texture(tex, c + vec2( 0.0,   px.y)).rgb * 0.125;
    s += texture(tex, c + vec2( 0.0,  -px.y)).rgb * 0.125;
    s += texture(tex, c + vec2( px.x,  px.y)).rgb * 0.0625;
    s += texture(tex, c + vec2(-px.x,  px.y)).rgb * 0.0625;
    s += texture(tex, c + vec2( px.x, -px.y)).rgb * 0.0625;
    s += texture(tex, c + vec2(-px.x, -px.y)).rgb * 0.0625;
    return s;
}

void main() {
    vec3 low  = tentUpsample(LowSampler, uv);
    vec3 high = texture(HighSampler, uv).rgb;
    fragColor = vec4(low + high, 1.0);
}
