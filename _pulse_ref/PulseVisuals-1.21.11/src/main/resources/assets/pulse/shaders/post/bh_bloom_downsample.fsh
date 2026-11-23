#version 330

uniform sampler2D InSampler;

in vec2 texCoord;
out vec4 fragColor;

// Pure 4-tap box downsample. Used to take the already-blurred LOD0 bloom
// into LOD1 resolution for the wide-halo pass (no bright-pass — that has
// already been applied to LOD0).
void main() {
    vec2 px = 1.0 / vec2(textureSize(InSampler, 0));

    vec3 c = vec3(0.0);
    c += texture(InSampler, texCoord + vec2( px.x,  px.y)).rgb;
    c += texture(InSampler, texCoord + vec2(-px.x,  px.y)).rgb;
    c += texture(InSampler, texCoord + vec2( px.x, -px.y)).rgb;
    c += texture(InSampler, texCoord + vec2(-px.x, -px.y)).rgb;
    c *= 0.25;

    fragColor = vec4(c, 1.0);
}
