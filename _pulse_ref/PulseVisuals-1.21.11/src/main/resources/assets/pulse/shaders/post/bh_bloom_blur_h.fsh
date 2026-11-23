#version 330

uniform sampler2D InSampler;

in vec2 texCoord;
out vec4 fragColor;

// Separable 13-tap Gaussian (horizontal), weights from sigma~4.5.
// Step multiplier 1.5 widens reach without increasing tap count.
const float W[7] = float[](
    0.196482, 0.174666, 0.131444, 0.082088, 0.043198, 0.019360, 0.006762
);

void main() {
    vec2 px = 1.0 / vec2(textureSize(InSampler, 0));
    vec3 c = texture(InSampler, texCoord).rgb * W[0];
    for (int i = 1; i < 7; i++) {
        vec2 off = vec2(px.x * float(i) * 2.4, 0.0);
        c += texture(InSampler, texCoord + off).rgb * W[i];
        c += texture(InSampler, texCoord - off).rgb * W[i];
    }
    fragColor = vec4(c, 1.0);
}
