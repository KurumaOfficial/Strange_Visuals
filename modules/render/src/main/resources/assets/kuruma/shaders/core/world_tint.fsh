#version 330

uniform sampler2D SceneSampler;

layout(std140) uniform WorldTint {
    vec4 Multiplier;
};

out vec4 fragColor;

void main() {
    vec4 scene = texelFetch(SceneSampler, ivec2(gl_FragCoord.xy), 0);
    // Round once to the main target's RGBA8 precision before the attachment store.
    vec3 rgb = roundEven(scene.rgb * 255.0 * Multiplier.rgb) / 255.0;
    fragColor = vec4(rgb, scene.a);
}
