#version 330

// Ambience glow, halving step: the mean of four samples one source texel away on the diagonals.

uniform sampler2D SceneSampler;

in vec2 texCoord;

out vec4 fragColor;

void main() {
    vec2 step = vec2(1.0) / vec2(textureSize(SceneSampler, 0));
    vec3 sum = texture(SceneSampler, texCoord - step).rgb
        + texture(SceneSampler, texCoord + vec2(step.x, -step.y)).rgb
        + texture(SceneSampler, texCoord + vec2(-step.x, step.y)).rgb
        + texture(SceneSampler, texCoord + step).rgb;
    fragColor = vec4(sum * 0.25, 1.0);
}
