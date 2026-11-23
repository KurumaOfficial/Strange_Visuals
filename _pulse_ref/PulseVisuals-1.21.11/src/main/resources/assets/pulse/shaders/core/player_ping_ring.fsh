#version 150

// Player ping ring — adapted for Mojang's RenderPipeline in 1.21.11.
// Convention (matches pulse's block_overlay shader chain):
//   vertexColor.rgb = ring base color
//   vertexColor.a   = time (0..1 over ping lifetime, encoded by Java side)
//   texCoord.xy     = quad-local UV (0..1)

in vec4 vertexColor;
in vec2 texCoord;
out vec4 fragColor;

void main() {
    vec2 uv = texCoord;
    vec2 c = uv - 0.5;
    float dist = length(c);

    float t = vertexColor.a;

    float baseFill = smoothstep(0.00, 0.08, t);
    float pulse = 1.0 - 0.04 * (1.0 - cos(t * 18.0));
    float pulseEnvelope = smoothstep(0.08, 0.15, t);
    float fillProgress = baseFill * mix(1.0, pulse, pulseEnvelope);

    float fadeOut = 1.0 - smoothstep(0.85, 1.00, t);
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

    if (a <= 0.001) discard;
    fragColor = vec4(vertexColor.rgb, a);
}
