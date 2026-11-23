#version 330

#moj_import <minecraft:dynamictransforms.glsl>

in vec4 vertexColor;
noperspective in float edgeDist;
flat in float halfWidthPx;

out vec4 fragColor;

const float glowRadius = 5.0;
const float glowIntensity = 0.25;

void main() {
    vec4 color = vertexColor * ColorModulator;
    float distPx = abs(edgeDist);

    float coreSdf = halfWidthPx - distPx;
    float coreAlpha = clamp(coreSdf + 0.5, 0.0, 1.0);

    float edgeFromCore = max(distPx - halfWidthPx, 0.0);
    float glowT = exp(-4.0 * edgeFromCore / glowRadius);

    float glowAlpha = glowT * glowIntensity * (1.0 - coreAlpha);
    float alpha = color.a * clamp(coreAlpha + glowAlpha, 0.0, 1.0);
    vec3 rgb = color.rgb * (1.0 + glowAlpha*0.1);

    fragColor = vec4(rgb, alpha);
}
