#version 330

// Strange Visuals' screen filters over the finished world image: brightness, contrast, saturation,
// an exposure curve, gamma, a tint, a vignette and film grain, in that order.
uniform sampler2D SceneSampler;

layout(std140) uniform ScreenFilter {
    // brightness, contrast, saturation, exposure
    vec4 Tone;
    // gamma, vignette, grain, tint strength
    vec4 Finish;
    // tint colour, alpha its weight
    vec4 Tint;
    // seconds since the filter started, for the grain
    float Time;
};

in vec2 texCoord;
out vec4 fragColor;

float hash(vec2 p) {
    return fract(sin(dot(p, vec2(12.9898, 78.233))) * 43758.5453);
}

void main() {
    // Stay half a texel inside the image, so the edge never samples outside it.
    vec2 size = vec2(textureSize(SceneSampler, 0));
    vec2 halfTexel = 0.5 / max(size, vec2(1.0));
    vec2 uv = clamp(texCoord, halfTexel, 1.0 - halfTexel);
    vec4 scene = texture(SceneSampler, uv);

    vec3 c = scene.rgb + Tone.x;
    c = (c - 0.5) * Tone.y + 0.5;
    float luma = dot(c, vec3(0.2126, 0.7152, 0.0722));
    c = mix(vec3(luma), c, Tone.z);
    c = 1.0 - exp(-max(c, 0.0) * Tone.w);
    c = pow(max(c, 0.0), vec3(1.0 / max(Finish.x, 0.01)));
    if (Finish.w > 0.0) {
        c = mix(c, Tint.rgb, Finish.w * Tint.a);
    }
    if (Finish.y > 0.0) {
        vec2 d = uv * 2.0 - 1.0;
        c *= clamp(1.0 - dot(d, d) * Finish.y * 0.55, 0.0, 1.0);
    }
    if (Finish.z > 0.0) {
        c += (hash(gl_FragCoord.xy + Time * 60.0) - 0.5) * Finish.z * 0.08;
    }
    fragColor = vec4(clamp(c, 0.0, 1.0), scene.a);
}
