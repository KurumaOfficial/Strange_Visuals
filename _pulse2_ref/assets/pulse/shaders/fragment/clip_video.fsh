#version 150

// Кадр отката в студии: NV12 из двух текстур (Y и UV) → RGB по BT.709, узкий диапазон.
// Углы скруглены так же, как у остальных скруглённых текстур клиента.

in vec2 texCoord;
out vec4 fragColor;

uniform sampler2D LumaTex;
uniform sampler2D ChromaTex;
uniform vec2 location;
uniform vec2 rectSize;
uniform float radius;
uniform float alpha;

float roundRect(vec2 p, vec2 halfSize, float r) {
    vec2 q = abs(p) - halfSize + r;
    return min(max(q.x, q.y), 0.0) + length(max(q, 0.0)) - r;
}

void main() {
    float y = texture(LumaTex, texCoord).r * 255.0 - 16.0;
    vec2 c = texture(ChromaTex, texCoord).rg * 255.0 - 128.0;
    vec3 rgb = vec3(y * 1.164384 + c.y * 1.792741,
                    y * 1.164384 - c.x * 0.213249 - c.y * 0.532909,
                    y * 1.164384 + c.x * 2.112402) / 255.0;

    vec2 halfSize = rectSize * 0.5;
    float d = roundRect(gl_FragCoord.xy - location - halfSize, halfSize, min(radius, min(halfSize.x, halfSize.y)));
    float mask = clamp(0.5 - d, 0.0, 1.0);
    if (mask <= 0.0) discard;
    fragColor = vec4(clamp(rgb, 0.0, 1.0), mask * alpha);
}
