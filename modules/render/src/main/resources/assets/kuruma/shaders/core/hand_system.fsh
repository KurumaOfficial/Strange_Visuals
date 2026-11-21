#version 330

uniform sampler2D SceneSampler;
uniform sampler2D DepthSampler;

layout(std140) uniform HandEffect {
    vec4 Colors[4];
    vec4 Values;
    vec4 Values2;
    vec2 Resolution;
    float Time;
    int Flags;
};

in vec2 texCoord;
out vec4 fragColor;

const float FULL_TURN = 6.28318530718;
const float BACKGROUND = 0.9999;

vec3 radialAverage(vec2 center, float radius) {
    vec2 reach = radius / Resolution;
    vec3 sum = texture(SceneSampler, center).rgb;
    float samples = 1.0;
    float rings = Values2.y;
    for (float angle = 0.0; angle < FULL_TURN; angle += FULL_TURN / Values2.z) {
        vec2 ray = vec2(cos(angle), sin(angle)) * reach;
        for (float ring = 1.0; ring <= rings; ring += 1.0) {
            sum += texture(SceneSampler, center + ray * (ring / rings)).rgb;
            samples += 1.0;
        }
    }
    return sum / samples;
}

float rim(vec2 uv, float radius) {
    float proximity = 0.0;
    vec2 texel = 1.0 / Resolution;
    for (float angle = 0.0; angle < FULL_TURN; angle += FULL_TURN / Values2.w) {
        vec2 stepSize = vec2(cos(angle), sin(angle)) * texel;
        for (float step = 1.0; step <= radius; step += 1.0) {
            if (texture(DepthSampler, uv + stepSize * step * 2.0).r >= BACKGROUND) {
                proximity += 1.0 - (step - 1.0) / radius;
                break;
            }
        }
    }
    return clamp(pow(clamp(proximity / Values2.w, 0.001, 1.0), max(Time, 0.1)), 0.0, 1.0);
}

vec3 liquidGlass(vec2 uv) {
    float edge = rim(uv, Values.w);
    vec2 radial = uv - 0.5;
    vec2 direction = dot(radial, radial) > 0.0 ? normalize(radial) : vec2(0.0);
    vec2 sampleAt = uv + direction * edge * Values.x;
    vec3 background = Values.z > 0.0 ? radialAverage(sampleAt, Values.z) : texture(SceneSampler, sampleAt).rgb;
    return background * Values.y + vec3(edge * Values2.x);
}

vec3 solidGradient(vec2 uv) {
    float weight = 0.5 * sin(Time + uv.x * 3.14159 + uv.y * 2.0) + 0.5;
    float noise = fract(sin(dot(gl_FragCoord.xy, vec2(12.9898, 78.233))) * 43758.5453);
    return mix(Colors[0].rgb, Colors[1].rgb, weight) + (noise - 0.5) / 255.0;
}

vec3 plainGlass(vec2 uv) {
    if (Values2.x != 0.0) {
        vec3 background = Values.z > 0.0 ? radialAverage(uv, Values.z) : texture(SceneSampler, uv).rgb;
        return background * Values.y;
    }
    const vec2 spread = vec2(0.002, 0.0);
    return Values.y * vec3(radialAverage(uv + spread, 50.0).r, radialAverage(uv, 50.0).g,
        radialAverage(uv - spread, 50.0).b);
}

float gridValue(vec2 cell) {
    return fract(43758.5453 * sin(dot(cell, vec2(127.1, 311.7))));
}

float smoothGrid(vec2 at) {
    vec2 cell = floor(at);
    vec2 local = fract(at);
    vec2 weights = local * local * (3.0 - 2.0 * local);
    vec2 lower = vec2(gridValue(cell), gridValue(cell + vec2(1.0, 0.0)));
    vec2 upper = vec2(gridValue(cell + vec2(0.0, 1.0)), gridValue(cell + 1.0));
    return mix(mix(lower.x, lower.y, weights.x), mix(upper.x, upper.y, weights.x), weights.y);
}

float grain(vec2 at) {
    float sum = 0.0;
    float weight = 0.5;
    for (int octave = 0; octave != 5; ++octave) {
        sum += weight * smoothGrid(at);
        weight *= 0.5;
        at = 2.0 * at + 100.0;
    }
    return sum;
}

vec3 balatro(vec2 uv) {
    vec2 at = uv * Resolution / min(Resolution.x, Resolution.y);
    float phase = 0.5 * Time;
    float blue = grain(2.0 * at + vec2(0.3, 0.2) * phase);
    float green = grain(3.0 * at + vec2(-0.2, 0.4) * phase + 2.0 * blue);
    float brown = grain(1.5 * at + vec2(0.1, -0.3) * phase + 1.5 * green);
    vec3 paint = mix(vec3(0.87, 0.24, 0.19), vec3(0.0, 0.42, 0.87), smoothstep(0.2, 0.5, blue));
    paint = mix(paint, vec3(0.15, 0.52, 0.33), smoothstep(0.3, 0.6, green));
    return mix(paint, vec3(0.59, 0.27, 0.0), smoothstep(0.4, 0.7, brown));
}

void main() {
    vec2 uv = Flags == 1 ? gl_FragCoord.xy / Resolution : texCoord;
    if (texture(DepthSampler, uv).r >= BACKGROUND) {
        discard;
    }
    vec3 color;
    switch (Flags) {
        case 0: color = liquidGlass(uv); break;
        case 1: color = solidGradient(uv); break;
        case 2: color = plainGlass(uv); break;
        default: color = balatro(uv); break;
    }
    fragColor = vec4(color, 1.0);
}
