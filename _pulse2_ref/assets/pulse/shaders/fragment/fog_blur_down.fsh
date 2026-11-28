#version 150

// Fog Blur, первый шаг вниз: kawase-даунсэмпл кадра (выборки как у trail_kawase_down),
// но цвет каждой выборки домножен на её маску тумана, а сама маска идёт в альфу.
// Дальше по пирамиде размывается уже premultiplied, и сведение делит цвет на альфу:
// в размытое попадает только то, что в тумане. Ближний план (маска 0) в него не
// затекает — вокруг дерева на фоне неба нет ни тёмного ореола, ни кольца.

uniform sampler2D InSampler;
uniform sampler2D DepthSampler;
uniform mat4 InvMvp;
uniform float FogStart;
uniform float FogEnd;
uniform float Offset;

in vec2 uv;
out vec4 fragColor;

float fogAt(vec2 p) {
    float depth = texture(DepthSampler, p).r;
    // небо (и всё за дальней плоскостью) — туман целиком
    if (depth >= 0.99995) {
        return 1.0;
    }
    vec4 world = InvMvp * vec4(p * 2.0 - 1.0, depth * 2.0 - 1.0, 1.0);
    return smoothstep(FogStart, FogEnd, length(world.xyz / world.w));
}

vec4 tap(vec2 p) {
    float fog = fogAt(p);
    return vec4(texture(InSampler, p).rgb * fog, fog);
}

void main() {
    vec2 o = 0.5 / vec2(textureSize(InSampler, 0)) * Offset;

    vec4 sum = tap(uv) * 4.0;
    sum += tap(uv - o);
    sum += tap(uv + o);
    sum += tap(uv + vec2(o.x, -o.y));
    sum += tap(uv - vec2(o.x, -o.y));

    fragColor = sum / 8.0;
}
