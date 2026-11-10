#version 330

#moj_import <minecraft:globals.glsl>

in vec2 texCoord;
out vec4 outColor;

uniform sampler2D Shader1TextureSampler;
uniform sampler2D Shader2TextureSampler;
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

vec3 blendMix(vec3 base, vec3 blend, float intensity) {
    return mix(base, blend, intensity);
}

vec3 blendAdd(vec3 base, vec3 blend) {
    return min(base + blend, vec3(1.0));
}

vec3 blendMultiply(vec3 base, vec3 blend) {
    return base * blend;
}

vec3 blendScreen(vec3 base, vec3 blend) {
    return vec3(1.0) - (vec3(1.0) - base) * (vec3(1.0) - blend);
}

vec3 blendOverlay(vec3 base, vec3 blend) {
    vec3 result;
    result.r = base.r < 0.5 ? (2.0 * base.r * blend.r) : (1.0 - 2.0 * (1.0 - base.r) * (1.0 - blend.r));
    result.g = base.g < 0.5 ? (2.0 * base.g * blend.g) : (1.0 - 2.0 * (1.0 - base.g) * (1.0 - blend.g));
    result.b = base.b < 0.5 ? (2.0 * base.b * blend.b) : (1.0 - 2.0 * (1.0 - base.b) * (1.0 - blend.b));
    return result;
}

vec3 blendDifference(vec3 base, vec3 blend) {
    return abs(base - blend);
}

void main() {
    vec2 uv = texCoord;
    vec4 shader1Color = texture(Shader1TextureSampler, uv);
    vec4 shader2Color = texture(Shader2TextureSampler, uv);

    vec2 texelSize = 1.0 / textureSize(DepthTextureSampler, 0);
    float minDepth = 1.0;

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

    vec3 color1 = shader1Color.rgb * params5.x;
    vec3 color2 = shader2Color.rgb * params5.y;
    float intensity = params4.w;

    vec3 blendedColor;
    if (flags2.x == 0.0) {
        blendedColor = blendMix(color1, color2, intensity);
    } else if (flags2.x == 1.0) {
        blendedColor = mix(color1, blendAdd(color1, color2), intensity);
    } else if (flags2.x == 2.0) {
        blendedColor = mix(color1, blendMultiply(color1, color2), intensity);
    } else if (flags2.x == 3.0) {
        blendedColor = mix(color1, blendScreen(color1, color2), intensity);
    } else if (flags2.x == 4.0) {
        blendedColor = mix(color1, blendOverlay(color1, color2), intensity);
    } else if (flags2.x == 5.0) {
        blendedColor = mix(color1, blendDifference(color1, color2), intensity);
    } else {
        blendedColor = color1;
    }

    outColor = vec4(blendedColor, mask);
}
