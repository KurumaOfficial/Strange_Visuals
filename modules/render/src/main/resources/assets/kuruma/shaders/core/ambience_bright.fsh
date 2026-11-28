#version 330

// Ambience glow, first step: keeps only what is brighter than the look's cut-off. A pixel keeps the
// share of its colour that lies above the cut-off (by Rec. 709 luminance), eased in over the first
// 0.35 above it, so the glow does not start with a hard edge.

uniform sampler2D SceneSampler;

layout(std140) uniform AmbienceGrade {
    vec4 Grade;
    vec4 Tint;
    vec4 Glow;
    vec4 Screen;
};

in vec2 texCoord;

out vec4 fragColor;

void main() {
    vec3 rgb = texture(SceneSampler, texCoord).rgb;
    float light = dot(rgb, vec3(0.2126, 0.7152, 0.0722));
    float over = max(light - Glow.x, 0.0);
    float keep = smoothstep(0.0, 0.35, over) * (over / max(light, 0.0001));
    fragColor = vec4(rgb * keep, 1.0);
}
