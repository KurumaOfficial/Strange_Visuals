#version 330

in vec2 surfaceUV;
in vec4 surfaceColor;
flat in ivec2 fillData;
out vec4 fragColor;

const float TAU = 6.283185307;

float dust(vec2 pos, float cells, float phase) {
    vec2 grid = pos * cells;
    vec2 cell = floor(grid);
    float seed = fract(dot(cell, vec2(0.381966, 0.55319)));
    float spot = length(fract(grid) - vec2(0.25 + 0.5 * seed, 0.77 - 0.48 * seed));
    float pulse = 0.72 + 0.28 * cos(TAU * seed + phase);
    return (1.0 - smoothstep(0.045, 0.115, spot)) * pulse;
}

float burst(vec2 pos, vec2 center, float offset, float cycle) {
    vec2 local = pos - center;
    float age = fract(cycle + offset);
    float radius = length(local);
    float angle = atan(local.y, local.x + 0.00001);
    float spokes = pow(0.5 + 0.5 * cos(12.0 * angle + offset * TAU), 8.0);
    float ring = 1.0 - smoothstep(0.008, 0.052, abs(radius - (0.02 + 0.26 * age)));
    return spokes * ring * sin(age * 3.14159265);
}

vec3 pattern(vec2 uv, float cycle) {
    float t = cycle * TAU;
    vec2 p = uv - 0.5;
    if (fillData.x == 0) {
        float curtain = uv.y + 0.15 * sin(uv.x * 5.5 + t) + 0.05 * cos(uv.x * 11.0 - t);
        float ribbons = exp(-22.0 * abs(curtain - 0.44)) + 0.65 * exp(-17.0 * abs(curtain - 0.62));
        return mix(vec3(0.04, 0.14, 0.19), surfaceColor.rgb, clamp(ribbons + 0.14, 0.0, 1.0));
    }
    if (fillData.x == 1) {
        float streams = sin(uv.x * 12.0 + 3.0 * sin(uv.y * 7.0 + t) - t);
        float crossing = cos(uv.y * 10.0 - 3.0 * uv.x + t);
        return mix(vec3(0.14, 0.04, 0.38), vec3(0.85, 0.18, 0.95), 0.5 + 0.5 * streams)
            + vec3(0.04, 0.46, 0.44) * pow(0.5 + 0.5 * crossing, 3.0);
    }
    if (fillData.x == 2) {
        float radius = length(p * vec2(1.0, 1.45));
        float orbit = 1.0 - smoothstep(0.015, 0.065, abs(radius - 0.28 - 0.028 * sin(t)));
        return vec3(0.065, 0.10, 0.28) + vec3(0.30, 0.52, 0.85) * (0.6 * orbit + dust(uv, 13.0, t));
    }
    if (fillData.x == 3) {
        float angle = atan(p.y, p.x + 0.00001);
        float spokes = pow(abs(cos(angle * 6.0 + 0.25 * sin(t))), 32.0);
        float radius = length(p);
        float loops = pow(0.5 + 0.5 * cos(radius * 70.0 + 0.8 * cos(angle * 6.0)), 18.0);
        return vec3(0.11, 0.16, 0.22) + vec3(0.61, 0.73, 0.78) * max(spokes, loops * 0.8);
    }
    if (fillData.x == 4) {
        return vec3(0.18, 0.055, 0.13)
            + vec3(1.0, 0.24, 0.37) * burst(uv, vec2(0.30, 0.34), 0.0, cycle)
            + vec3(1.0, 0.78, 0.22) * burst(uv, vec2(0.68, 0.54), 0.36, cycle)
            + vec3(0.30, 0.58, 1.0) * burst(uv, vec2(0.28, 0.74), 0.66, cycle);
    }
    if (fillData.x == 5) {
        float radius = length(p);
        float angle = atan(p.y, p.x + 0.00001);
        float arms = pow(0.5 + 0.5 * cos(2.0 * angle - radius * 17.0 + t), 3.0);
        float halo = exp(-5.0 * radius * radius);
        return vec3(0.09, 0.045, 0.22) + vec3(0.56, 0.35, 0.75) * halo * arms
            + vec3(0.70, 0.72, 0.9) * dust(uv, 19.0, t);
    }
    if (fillData.x == 6) {
        float veil = sin(6.0 * uv.x + t + 2.0 * cos(uv.y * 8.0 - t));
        float eddy = cos(6.0 * uv.y - uv.x * 7.0 + t);
        return mix(vec3(0.20, 0.065, 0.38), vec3(0.62, 0.19, 0.72), 0.5 + 0.5 * veil)
            + vec3(0.02, 0.40, 0.49) * pow(0.5 + 0.5 * eddy, 4.0);
    }
    if (fillData.x == 7) {
        return vec3(0.045, 0.09, 0.23) + vec3(0.38, 0.59, 0.82) * dust(uv, 19.0, t)
            + vec3(0.67, 0.75, 0.89) * dust(uv + 0.19, 11.0, -t);
    }
    vec2 grid = uv * 5.0;
    vec2 cell = floor(grid);
    float seed = fract(dot(cell, vec2(0.637, 0.412)));
    vec2 q = abs(fract(grid) - vec2(0.28 + 0.44 * seed, 0.69 - 0.40 * seed));
    float star = 1.0 - smoothstep(0.002, 0.045, min(q.x, q.y) + 3.0 * q.x * q.y);
    return vec3(0.16, 0.10, 0.29) + vec3(0.84, 0.75, 0.48) * star * (0.65 + 0.35 * cos(t + TAU * seed));
}

void main() {
    vec3 color = pattern(surfaceUV, float(fillData.y) / 32000.0);
    fragColor = vec4(clamp(color, 0.0, 1.0), surfaceColor.a);
}
