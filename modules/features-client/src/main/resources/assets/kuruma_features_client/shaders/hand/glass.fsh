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

#define PI 3.14159265

vec4 liquidGlassBlur(sampler2D tex, vec2 uv, float dir, float qual, float size) {
    vec2 radius = (size / ScreenSize.y) / ScreenSize;
    vec4 color = texture(tex, uv);
    float total = 1.0;

    for (float d = 0.0; d < PI; d += PI / dir) {
        for (float i = 1.0 / qual; i <= 1.0; i += 1.0 / qual) {
            vec2 offset = vec2(cos(d), sin(d)) * radius * i;
            color += texture(tex, uv + offset);
            total += 1.0;
        }
    }

    return color / total;
}

vec4 matteBlur(sampler2D tex, vec2 uv, float blurRadius) {
    const float TAU = 6.28318530718;
    vec2 radius = blurRadius / ScreenSize.xy;
    vec4 blur = texture(tex, uv);

    float step = TAU / 16.0;
    for (float d = 0.0; d < TAU; d += step) {
        for (float i = 0.2; i <= 1.0; i += 0.2) {
            blur += texture(tex, uv + vec2(cos(d), sin(d)) * radius * i);
        }
    }

    blur /= 81.0;
    return blur;
}

vec2 glassDistortion(vec2 uv, float time, float strength) {
    float wave1 = sin(uv.y * 10.0 + time * 2.0) * 0.01 * strength;
    float wave2 = cos(uv.x * 8.0 - time * 1.5) * 0.01 * strength;

    vec2 center = vec2(0.5, 0.5);
    vec2 toCenter = uv - center;
    float dist = length(toCenter);
    vec2 radial = toCenter * sin(dist * 15.0 - time * 3.0) * 0.005 * strength;

    return vec2(wave1 + radial.x, wave2 + radial.y);
}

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

    vec2 distortedUV = uv;
    if (flags.z != 0.0) {
        distortedUV += glassDistortion(uv, GameTime, params4.x);
    }

    vec4 handColor = texture(ColorTextureSampler, distortedUV);
    vec3 glassColor;

    if (centerDepth < 0.99) {
        if (flags.w != 0.0) {
            if (params4.z > 0.1) {
                glassColor = matteBlur(ColorTextureSampler, uv, params4.z).rgb;
            } else {
                glassColor = texture(ColorTextureSampler, uv).rgb;
            }
            glassColor *= params4.y;
        } else {
            glassColor = liquidGlassBlur(ColorTextureSampler, distortedUV, params3.w, params3.z, params3.y).rgb;

            if (flags.y != 0.0) {
                float aberration = 0.003 * params4.x;
                float r = liquidGlassBlur(ColorTextureSampler, distortedUV + vec2(aberration, 0.0), params3.w, params3.z, params3.y * 0.5).r;
                float b = liquidGlassBlur(ColorTextureSampler, distortedUV - vec2(aberration, 0.0), params3.w, params3.z, params3.y * 0.5).b;
                glassColor.r = r;
                glassColor.b = b;
            }

            glassColor *= params4.y;
        }
    } else {
        glassColor = handColor.rgb;
    }

    float edgeStrength = 0.0;
    for (int y = -1; y <= 1; y++) {
        for (int x = -1; x <= 1; x++) {
            if (x == 0 && y == 0) {
                continue;
            }
            vec2 offset = vec2(x, y) * texelSize;
            float neighborDepth = texture(DepthTextureSampler, uv + offset).r;

            if (neighborDepth > 0.99 && centerDepth < 0.99) {
                float dist = length(vec2(x, y));
                edgeStrength += (1.0 / (dist + 0.1));
            }
        }
    }
    edgeStrength = clamp(edgeStrength * 0.1, 0.0, 1.0);

    vec3 highlight = vec3(1.0) * edgeStrength * 0.3;
    glassColor += highlight;

    float reflection = sin(GameTime * 2.0 + uv.x * 20.0) * 0.5 + 0.5;
    reflection *= sin(GameTime * 1.5 + uv.y * 15.0) * 0.5 + 0.5;
    glassColor += vec3(reflection * 0.1);

    vec3 finalColor = mix(handColor.rgb, glassColor, 0.7);
    outColor = vec4(finalColor, mask);
}
