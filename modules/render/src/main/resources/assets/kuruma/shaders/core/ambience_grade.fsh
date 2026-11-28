#version 330

// Ambience look of the world image: the glow added, then exposure, contrast about mid grey,
// saturation against Rec. 709 luminance, the look's tint laid into the shadows and an edge
// darkening that keeps the screen's proportions.

uniform sampler2D SceneSampler;
uniform sampler2D GlowSampler;

layout(std140) uniform AmbienceGrade {
    vec4 Grade;   // exposure, contrast, saturation, edge darkening
    vec4 Tint;    // rgb, strength
    vec4 Glow;    // cut-off, strength
    vec4 Screen;  // width, height
};

in vec2 texCoord;

out vec4 fragColor;

vec3 shadowTint(vec3 rgb, float light) {
    float dark = 1.0 - smoothstep(0.0, 0.75, light);
    return mix(rgb, rgb * Tint.rgb + Tint.rgb * 0.06, dark * Tint.w);
}

float edges(vec2 at) {
    vec2 fromCentre = (at - 0.5) * vec2(Screen.x / max(Screen.y, 1.0), 1.0);
    return 1.0 - Grade.w * smoothstep(0.35, 1.15, 1.35 * length(fromCentre));
}

void main() {
    vec3 rgb = (texture(SceneSampler, texCoord).rgb + Glow.y * texture(GlowSampler, texCoord).rgb) * Grade.x;
    rgb = 0.5 + Grade.y * (rgb - 0.5);
    float light = dot(rgb, vec3(0.2126, 0.7152, 0.0722));
    rgb = mix(vec3(light), rgb, Grade.z);
    rgb = shadowTint(rgb, light) * edges(texCoord);
    fragColor = vec4(max(rgb, 0.0), 1.0);
}
