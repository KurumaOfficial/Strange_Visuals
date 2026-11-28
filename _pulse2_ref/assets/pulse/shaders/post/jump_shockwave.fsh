#version 330
#extension GL_ARB_separate_shader_objects : require

// 26.3: depth is reversed-Z (sky = 0.0), NDC z follows the device (pulse:depth.glsl, RENDERPEARL_DEPTH_IS_ZERO_TO_ONE);
// InvMvp/Mvp must be built from the reversed-Z projection the frame was rendered with.
#include <pulse:depth.glsl>

uniform sampler2D InSampler;
uniform sampler2D DepthSampler;

layout(location = 0) in vec2 texCoord;
layout(location = 0) out vec4 fragColor;

layout(std140) uniform Wave {
    mat4 InvMvp;
    mat4 Mvp;
    vec4 Common;        // (lifetime, maxRadius, thickness, speed)
    vec4 WaveA[8];      // (dx, dy, dz, elapsed)
    vec4 WaveB[8];      // (effectiveAmp, _, _, _) - amp <= 0 marks inactive
};

void main() {
    float rawDepth = texture(DepthSampler, texCoord).r;

    if (rawDepth <= 0.00001) {
        fragColor = texture(InSampler, texCoord);
        return;
    }

    vec4 clip = vec4(texCoord * 2.0 - 1.0, pulse_depth_to_ndc(rawDepth), 1.0);
    vec4 wp = InvMvp * clip;
    vec3 worldRel = wp.xyz / wp.w;

    float lifetime = max(Common.x, 0.01);
    float maxRadius = max(Common.y, 0.01);
    float thickness = max(Common.z, 0.05);
    float speed = Common.w;

    float totalDisplace = 0.0;
    float totalStrength = 0.0;

    for (int i = 0; i < 8; i++) {
        float amp = WaveB[i].x;
        if (amp <= 0.0) continue;

        vec3 impactDelta = WaveA[i].xyz;
        float elapsed = WaveA[i].w;

        float dx = worldRel.x - impactDelta.x;
        float dz = worldRel.z - impactDelta.z;
        float dy = worldRel.y - impactDelta.y;
        float distXZ = sqrt(dx * dx + dz * dz);

        float ringRadius = elapsed * speed;
        float ringDelta = distXZ - ringRadius;
        float gauss = exp(-(ringDelta * ringDelta) / (thickness * thickness));

        float phase = ringDelta / thickness;
        float wavy = -sin(phase * 3.14159) * gauss;

        float age = clamp(elapsed / lifetime, 0.0, 1.0);
        float attack = smoothstep(0.0, 0.06, age);
        float rt = max(0.0, (age - 0.15) / 0.85);
        float timeFade = exp2(-5.0 * rt);
        float life = attack * timeFade;

        float verticalFade = exp(-abs(dy) * 0.18);

        float u = ringRadius / maxRadius;
        float ut = clamp((u - 0.55) / 0.7, 0.0, 1.0);
        float radiusAtten = exp2(-6.0 * ut * ut);

        float envelope = life * verticalFade * radiusAtten;
        totalDisplace += wavy * envelope * amp * 0.6;
        totalStrength += gauss * envelope;
    }

    if (totalStrength < 0.0003) {
        fragColor = texture(InSampler, texCoord);
        return;
    }

    vec3 sunkPos = worldRel + vec3(0.0, totalDisplace, 0.0);
    vec4 sunkClip = Mvp * vec4(sunkPos, 1.0);

    if (sunkClip.w <= 0.0001) {
        fragColor = texture(InSampler, texCoord);
        return;
    }

    vec2 sunkUV = (sunkClip.xy / sunkClip.w) * 0.5 + 0.5;

    vec2 downHere;
    {
        vec4 belowClip = Mvp * vec4(worldRel + vec3(0.0, -1.0, 0.0), 1.0);
        vec2 belowUV = (belowClip.xy / belowClip.w) * 0.5 + 0.5;
        downHere = belowUV - texCoord;
        float dlen = length(downHere);
        downHere = dlen > 0.00001 ? downHere / dlen : vec2(0.0, 1.0);
    }

    float clampedStrength = min(totalStrength, 1.0);
    vec2 px = 1.0 / vec2(textureSize(InSampler, 0));
    vec2 caShift = downHere * px * clampedStrength * 5.0;
    float r = texture(InSampler, sunkUV + caShift).r;
    float g = texture(InSampler, sunkUV).g;
    float b = texture(InSampler, sunkUV - caShift).b;

    vec3 color = vec3(r, g, b);
    float flash = clampedStrength * 0.25;
    color += vec3(0.55, 0.78, 1.0) * flash;

    fragColor = vec4(color, 1.0);
}
