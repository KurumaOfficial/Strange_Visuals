#version 330

in vec2 surfaceUV;
in vec4 surfaceColor;
flat in ivec2 fillData;

out vec4 fragColor;

const float TURN = 6.2831853;

vec2 cellJitter(vec2 cell) {
    vec2 phase = vec2(dot(cell, vec2(41.21, 64.79)), dot(cell, vec2(99.47, 17.31)));
    return fract(sin(phase) * vec2(436.21, 621.54));
}

float nebula(vec2 p, float phase) {
    vec2 warped = p + 0.37 * vec2(sin(p.y * 1.9 + phase), cos(p.x * 1.6 - phase));
    float veil = sin(warped.x * 2.6 + warped.y * 1.8) * cos(warped.y * 2.9 - phase);
    float filament = sin((warped.x - warped.y) * 4.7 + phase + veil * 2.0);
    return smoothstep(-0.25, 0.95, 0.7 * veil + 0.3 * filament);
}

float stars(vec2 p, float phase) {
    vec2 grid = p * 4.1;
    vec2 cell = floor(grid);
    vec2 random = cellJitter(cell);
    vec2 point = 0.16 + 0.68 * random;
    float radius = mix(0.045, 0.16, random.x * random.x);
    float distance = length(fract(grid) - point);
    float glow = 1.0 - smoothstep(0.0, radius * 1.9, distance);
    return glow * (0.52 + 0.48 * cos(phase + TURN * random.y));
}

float web(vec2 p, float phase) {
    vec2 grid = p * 2.0;
    vec2 offset = 0.26 * vec2(sin(grid.y * 1.9 + phase), cos(grid.x * 1.7 - phase));
    vec2 bands = abs(fract(grid + offset + 0.5) - 0.5);
    float seam = min(bands.x, min(bands.y, abs(fract(grid.x - grid.y + 0.5) - 0.5)));
    return 1.0 - smoothstep(0.017, 0.105, seam);
}

float plasma(vec2 p, float phase) {
    float waves = sin(p.x * 2.9 + phase) + cos(p.y * 2.6 - phase);
    waves += 0.65 * sin((p.x + p.y) * 2.2 + waves * 1.5 - phase);
    return smoothstep(-2.0, 2.4, waves);
}

void main() {
    vec2 screen = gl_FragCoord.xy / 110.0;
    float phase = float(fillData.y) * TURN / 32000.0;
    float detail;
    if (fillData.x == 0) detail = nebula(screen, phase);
    else if (fillData.x == 1) detail = stars(screen, phase);
    else if (fillData.x == 2) detail = web(screen, phase);
    else detail = plasma(screen, phase);

    float border = min(min(surfaceUV.x, 1.0 - surfaceUV.x), min(surfaceUV.y, 1.0 - surfaceUV.y));
    float edge = 0.11 * (1.0 - smoothstep(0.0, 0.08, border));
    vec3 shade = surfaceColor.rgb * (0.19 + 0.76 * detail + edge) + vec3(0.07 * detail);
    fragColor = vec4(shade, surfaceColor.a * (0.65 + 0.35 * detail));
}
