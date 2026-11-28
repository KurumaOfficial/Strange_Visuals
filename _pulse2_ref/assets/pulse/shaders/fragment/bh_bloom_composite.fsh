#version 150

in vec2 uv;
out vec4 fragColor;

uniform sampler2D InSampler;     // original (snapshot of main FB)
uniform sampler2D BloomSampler;  // summed pyramid LOD0
uniform float Strength;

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
    vec3 base  = texture(InSampler, uv).rgb;
    vec3 bloom = tentUpsample(BloomSampler, uv);
    fragColor = vec4(base + bloom * Strength, 1.0);
}
