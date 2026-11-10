#version 330

#moj_import <minecraft:globals.glsl>

in vec2 texCoord;
out vec4 outColor;

uniform sampler2D ColorTextureSampler;
uniform sampler2D DepthTextureSampler;

layout(std140) uniform HandUniforms {
    vec4 solidColor1;
    vec4 solidColor2;
    vec4 smokeColor;
    vec4 stripesColor1;
    vec4 stripesColor2;
    vec4 balatroColor1;
    vec4 balatroColor2;
    vec4 balatroColor3;
    vec4 balatroColor4;
    vec4 snowColor;
    vec4 glowColor;
    vec4 params0;
    vec4 params1;
    vec4 params2;
    vec4 params3;
    vec4 params4;
    vec4 params5;
    vec4 flags;
    vec4 flags2;
};

void main() {
    vec2 uv = texCoord;
    vec4 originalColor = texture(ColorTextureSampler, uv);
    vec2 texelSize = 1.0 / textureSize(DepthTextureSampler, 0);

    float minDepth = 1.0;
    float centerDepth = texture(DepthTextureSampler, uv).r;

    for (int y = -1; y <= 1; y++) {
        for (int x = -1; x <= 1; x++) {
            vec2 offset = vec2(x, y) * texelSize;
            float neighborDepth = texture(DepthTextureSampler, uv + offset).r;
            minDepth = min(minDepth, neighborDepth);
        }
    }

    float mask = smoothstep(0.99, 0.98, minDepth);
    if (mask < 0.01) {
        outColor = vec4(0.0);
        return;
    }

    float edgeStrength = 0.0;
    float outwardGlow = 0.0;
    int disperseRadius = int(glowColor.a);

    for (int y = -disperseRadius; y <= disperseRadius; y++) {
        for (int x = -disperseRadius; x <= disperseRadius; x++) {
            if (x == 0 && y == 0) {
                continue;
            }

            vec2 offset = vec2(x, y) * texelSize;
            float neighborDepth = texture(DepthTextureSampler, uv + offset).r;
            float dist = length(vec2(x, y));

            if (neighborDepth > 0.99 && centerDepth < 0.99) {
                edgeStrength += (1.0 / (dist + 0.1));
            }

            if (centerDepth > 0.99 && neighborDepth < 0.99) {
                float falloff = 1.0 - (dist / float(disperseRadius));
                falloff = pow(falloff, 2.5);
                outwardGlow += falloff * 0.2;
            }
        }
    }

    edgeStrength = clamp(edgeStrength * 0.15, 0.0, 1.0);
    outwardGlow = clamp(outwardGlow, 0.0, 1.0);
    float pulse = 0.9 + sin(GameTime * 2.0) * 0.1;

    if (centerDepth > 0.99 && outwardGlow > 0.01) {
        vec3 dispersedGlow = glowColor.rgb * outwardGlow * params3.x * pulse * params2.w * 10.0;
        outColor = vec4(dispersedGlow, outwardGlow * 0.8);
        return;
    }

    vec3 finalColor;
    if (flags.x != 0.0) {
        vec3 handGlow = glowColor.rgb * (params2.w * 10.0);
        vec3 edgeGlow = glowColor.rgb * edgeStrength * params3.x * pulse * 2.5;
        finalColor = mix(originalColor.rgb, handGlow + edgeGlow, 0.75);
    } else {
        vec3 edgeGlow = glowColor.rgb * edgeStrength * params3.x * pulse * params2.w * 25.0;
        finalColor = originalColor.rgb + edgeGlow;
    }

    outColor = vec4(finalColor, mask);
}
