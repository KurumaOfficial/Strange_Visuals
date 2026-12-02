#version 330

uniform sampler2D Blurred;
uniform sampler2D SceneDepth;
layout(std140) uniform FogMask {
    vec4 PlanesAndEdges;
    vec4 ConstantTint;
    vec4 Rainbow;
    vec4 PhaseAndView;
    vec4 Focus;
};
in vec2 texCoord;
out vec4 fragColor;

vec3 hueColor(float hue) {
    vec3 lanes = fract(vec3(hue) + vec3(0.0, 2.0 / 3.0, 1.0 / 3.0));
    return clamp(abs(lanes * 6.0 - 3.0) - 1.0, 0.0, 1.0);
}

void main() {
    float coverage = 1.0;
    if (Focus.w > 0.5) {
        float stored = texelFetch(SceneDepth, ivec2(gl_FragCoord.xy), 0).r;
        float depth = PlanesAndEdges.x * PlanesAndEdges.y / (PlanesAndEdges.y - stored * (PlanesAndEdges.y - PlanesAndEdges.x));
        float offset = depth - Focus.x;
        if (offset < 0.0) {
            offset = Focus.w > 1.5 ? -offset : 0.0;
        }
        coverage = clamp((offset - Focus.y) / max(Focus.z, 0.001), 0.0, 1.0);
    } else if (PlanesAndEdges.z > 0.0) {
        float depth = texelFetch(SceneDepth, ivec2(gl_FragCoord.xy), 0).r;
        float twiceNear = PlanesAndEdges.x * 2.0;
        float distance = twiceNear / (twiceNear + (1.0 - depth) * (PlanesAndEdges.y - PlanesAndEdges.x));
        coverage = clamp((distance - PlanesAndEdges.z) / (PlanesAndEdges.w - PlanesAndEdges.z), 0.0, 1.0);
    }
    if (coverage <= 0.0) {
        discard;
    }

    vec4 tint = ConstantTint;
    if (Rainbow.w > 0.5) {
        vec2 pos = texCoord + vec2(PhaseAndView.y, -PhaseAndView.z);
        float phase = sin(pos.x * 6.2831853) * 0.23 + sin(pos.y * 9.424778 + pos.x) * 0.14;
        vec3 colored = mix(vec3(1.0), hueColor(phase - PhaseAndView.x), Rainbow.x);
        tint = vec4(Rainbow.y * colored, Rainbow.z);
    }
    vec3 blurred = texture(Blurred, texCoord).rgb;
    fragColor = vec4(mix(blurred, tint.rgb, tint.a), coverage);
}
