#version 330

// Colour grading of the finished world image: exposure in stops, vibrance that saturates dull
// colours more than vivid ones, then a tint multiplied in.

uniform sampler2D SceneSampler;

layout(std140) uniform ColorGrade {
    vec4 Tint;
    vec4 Amounts;
};

in vec2 texCoord;

out vec4 fragColor;

const vec3 LUMA = vec3(0.299, 0.587, 0.114);

void main() {
    vec4 scene = texture(SceneSampler, texCoord);
    vec3 rgb = scene.rgb * exp2(Amounts.y);
    float grey = dot(rgb, LUMA);
    float spread = max(rgb.r, max(rgb.g, rgb.b)) - min(rgb.r, min(rgb.g, rgb.b));
    rgb = mix(vec3(grey), rgb, 1.0 + Amounts.x * (1.0 - spread));
    fragColor = vec4(rgb * Tint.rgb, scene.a);
}
