#version 150

in vec2 texCoord;
out vec4 fragColor;

uniform float time;     // 0..1 over ping lifetime
uniform vec4 color;     // base ring color (rgb used)

void main() {
    vec2 uv = texCoord;
    vec2 c = uv - 0.5;
    float dist = length(c);

    float t = time;

    // Appearance: smooth fill from center outward, first 8% of lifetime (~0.4s)
    float baseFill = smoothstep(0.00, 0.08, t);

    // Idle pulsation: after fill, ring slightly shrinks and refills (loop)
    float pulse = 1.0 - 0.04 * (1.0 - cos(t * 18.0));
    float pulseEnvelope = smoothstep(0.08, 0.15, t);
    float fillProgress = baseFill * mix(1.0, pulse, pulseEnvelope);

    // Disappearance: fade out last 15%
    float fadeOut = 1.0 - smoothstep(0.85, 1.00, t);

    // Subtle breathing during idle
    float breath = 0.92 + 0.08 * sin(t * 8.0);

    const float RING_R = 0.30;
    const float RING_W = 0.020;

    float currentR = RING_R * fillProgress;
    float ring = exp(-(dist - currentR) * (dist - currentR) / (RING_W * RING_W));

    float fillMask = step(dist, currentR);
    float fill = (1.0 - dist / max(currentR, 1e-4)) * fillMask * 0.55;

    float halo = exp(-(dist - currentR) * (dist - currentR) / 0.030) * 0.20;

    float intensity = (ring + fill + halo) * breath * fadeOut;

    float mask = smoothstep(0.50, 0.42, dist);

    float a = clamp(intensity * mask, 0.0, 1.0);
    fragColor = vec4(color.rgb, a);
}
