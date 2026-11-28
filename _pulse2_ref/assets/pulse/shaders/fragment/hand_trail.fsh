#version 150

in vec2 texCoord;
out vec4 fragColor;

uniform sampler2D trailTexture; // accumulated trail intensity (in .r)
uniform float time;
uniform vec2 screenSize;
uniform vec4 baseColor;
uniform float density;          // overall opacity / thickness of the fog

// ---- value noise / fbm for a smoky look ----
float random(vec2 p) {
    return fract(sin(dot(p, vec2(12.9898, 78.233))) * 43758.5453123);
}

float noise(vec2 p) {
    vec2 i = floor(p);
    vec2 f = fract(p);
    float a = random(i);
    float b = random(i + vec2(1.0, 0.0));
    float c = random(i + vec2(0.0, 1.0));
    float d = random(i + vec2(1.0, 1.0));
    vec2 u = f * f * (3.0 - 2.0 * f);
    return mix(a, b, u.x) + (c - a) * u.y * (1.0 - u.x) + (d - b) * u.x * u.y;
}

float fbm(vec2 p) {
    float v = 0.0;
    float a = 0.5;
    for (int i = 0; i < 5; i++) {
        v += a * noise(p);
        p *= 2.0;
        a *= 0.5;
    }
    return v;
}

// Area-uniform golden-angle (Vogel) spiral blur with Gaussian falloff — turns the
// hard accumulated silhouette into a soft, diffuse cloud with no ringing.
#define TAPS 32
float blurTrail(vec2 uv, vec2 texel, float radiusPx) {
    float acc = 0.0;
    float wsum = 0.0;
    for (int i = 0; i < TAPS; i++) {
        float fi = (float(i) + 0.5) / float(TAPS);
        float r = sqrt(fi) * radiusPx;
        float ang = float(i) * 2.39996323;
        vec2 o = vec2(cos(ang), sin(ang)) * r * texel;
        float w = exp(-fi * 2.5);
        acc += texture(trailTexture, uv + o).r * w;
        wsum += w;
    }
    return acc / wsum;
}

void main(void) {
    vec2 uv = vec2(texCoord.x, 1.0 - texCoord.y);
    vec2 texel = 1.0 / screenSize;

    float t = blurTrail(uv, texel, 14.0);
    if (t < 0.004) {
        discard;
    }

    // Drifting smoke modulation so the trail looks like dissipating fog, not a blob.
    vec2 suv = gl_FragCoord.xy / screenSize;
    float smoke = 0.55 + 0.7 * fbm(suv * 6.0 + vec2(time * 0.35, -time * 0.22));

    float fog = clamp(t * smoke * density, 0.0, 1.0);
    fog = pow(fog, 1.25); // emphasise the wispy low-density edges

    if (fog < 0.003) {
        discard;
    }

    // Brighter core where the trail is densest; coloured by the shader colour.
    vec3 col = baseColor.rgb * (0.65 + 0.9 * fog);
    float a = fog;

    // Premultiplied output to match the renderer's blend func (ONE, 1-SRC_ALPHA).
    fragColor = vec4(col * a, a);
}
