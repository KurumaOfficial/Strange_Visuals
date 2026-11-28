#version 330
#extension GL_ARB_separate_shader_objects : require

// Hand silhouette shader (nebula variant).
// Renders nebula FBM-noise effect masked by item silhouette via Sampler0 alpha.
// Effect uses gl_FragCoord (screen coords) so the pattern is CONTINUOUS across all
// quads of the item (vs. UV-based per-quad pattern that produces "stripes").

layout(location = 0) in vec4 vertexColor;
layout(location = 1) in vec2 texCoord0;
layout(location = 2) in vec2 lightCoord;

uniform sampler2D Sampler0;

layout(location = 0) out vec4 fragColor;

#define NUM_OCTAVES 5

float random(vec2 pos) {
    return fract(sin(dot(pos.xy, vec2(12.9898, 78.233))) * 43758.5453123);
}

float noise(vec2 pos) {
    vec2 i = floor(pos);
    vec2 f = fract(pos);
    float a = random(i);
    float b = random(i + vec2(1.0, 0.0));
    float c = random(i + vec2(0.0, 1.0));
    float d = random(i + vec2(1.0, 1.0));
    vec2 u = f * f * (3.0 - 2.0 * f);
    return mix(a, b, u.x) + (c - a) * u.y * (1.0 - u.x) + (d - b) * u.x * u.y;
}

float fbm(vec2 pos, float t) {
    float v = 0.0;
    float a = 0.5;
    vec2 shift = vec2(100.0);
    mat2 rot = mat2(cos(0.5), sin(0.5), -sin(0.5), cos(0.5));
    for (int i = 0; i < NUM_OCTAVES; i++) {
        float dir = mod(float(i), 2.0) > 0.5 ? 1.0 : -1.0;
        v += a * noise(pos + dir * t * 0.3);
        pos = rot * pos * 2.0 + shift;
        a *= 0.5;
    }
    return v;
}

vec3 nebulaEffect(vec2 uv, float t, vec3 baseColor) {
    vec2 p = (uv * 2.0 - 1.0) * 3.0;
    vec2 q = vec2(fbm(p, t * 0.8), fbm(p + vec2(1.0), t * 0.6));
    vec2 r = vec2(fbm(p + q + vec2(1.7, 1.2), t * 0.7), fbm(p + q + vec2(8.3, 2.8), t * 0.9));
    float f = fbm(p + r, t);

    vec3 color1 = baseColor * 1.4;
    vec3 color2 = baseColor * 0.5;
    vec3 color3 = vec3(baseColor.r * 0.4, baseColor.g * 0.3, baseColor.b * 1.4);

    vec3 color = mix(color1, color2, clamp(f * f * 4.0, 0.0, 1.0));
    color = mix(color, color1, clamp(length(q), 0.0, 1.0));
    color = mix(color, color3, clamp(length(r.x), 0.0, 1.0));
    color = (f * f * f + 0.6 * f * f + 0.5 * f) * color;

    return clamp(color * 1.8, 0.0, 1.0);
}

void main() {
    // Mask by sprite alpha. The Java side groups quads by their sprite atlas and
    // routes them through the matching atlas-bound RenderLayer (BLOCK_ATLAS or
    // ITEMS_ATLAS), so Sampler0 always has the correct texture for sampling here.
    vec4 itemSample = texture(Sampler0, texCoord0);
    if (itemSample.a < 0.1) discard;

    float time = (lightCoord.x + lightCoord.y * 256.0) * 0.005;
    vec2 screenUV = gl_FragCoord.xy / 600.0;
    vec3 effect = nebulaEffect(screenUV, time, vertexColor.rgb);
    fragColor = vec4(effect, vertexColor.a);
}
