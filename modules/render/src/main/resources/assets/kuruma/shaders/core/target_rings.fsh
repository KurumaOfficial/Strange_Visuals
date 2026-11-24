#version 330
// Third-party shader taken as an asset; source, author and licence: Docs/THIRD_PARTY_NOTICES.md.

// Кольца по дистанс-полю JFA: расстояние до силуэта цели режется на бегущие кольца,
// затухающие к краю. Seeds — в половинном разрешении (отсюда *2), рендер — в полном.
uniform sampler2D InSampler;   // seeds после JFA (половинное разрешение)
uniform sampler2D MaskSampler; // маска силуэта (полное разрешение)

in vec2 texCoord;
out vec4 fragColor;

layout(std140) uniform Rings {
    vec4 Shape; // x = шаг колец, y = толщина, z = фаза 0..1, w = дальность (в пикселях)
    vec4 Color; // rgb 0..1, w = глобальный множитель альфы
};

void main() {
    vec4 jfa = texture(InSampler, texCoord);
    vec4 enc = floor(jfa * 255.0 + 0.5);
    vec2 seed = vec2(enc.x * 256.0 + enc.y, enc.z * 256.0 + enc.w);
    if (seed.x > 65000.0) discard;
    if (texture(MaskSampler, texCoord).a > 0.1) discard;

    seed = seed * 2.0 + 1.0;
    vec2 self = floor(gl_FragCoord.xy);
    float dist = length(self - seed);
    if (dist > Shape.w) discard;

    // Пер-таргетная альфа закодирована в RGB маски (серый = анимация цели, см.
    // WorldRendererMixin). seed восстановлен из half-res и может промахнуться на
    // пиксель — берём максимум R по 2x2-кваду исходного half-res пикселя.
    vec2 maskSize = vec2(textureSize(MaskSampler, 0));
    vec2 base = seed - 1.0;
    float targetAlpha = texture(MaskSampler, (base + vec2(0.5, 0.5)) / maskSize).r;
    targetAlpha = max(targetAlpha, texture(MaskSampler, (base + vec2(1.5, 0.5)) / maskSize).r);
    targetAlpha = max(targetAlpha, texture(MaskSampler, (base + vec2(0.5, 1.5)) / maskSize).r);
    targetAlpha = max(targetAlpha, texture(MaskSampler, (base + vec2(1.5, 1.5)) / maskSize).r);

    float cell = fract(dist / Shape.x - Shape.z);
    float rd = abs(cell - 0.5) * Shape.x;
    float hw = Shape.y * 0.5;
    float a = 1.0 - smoothstep(hw - 0.7, hw + 0.7, rd);
    float fade = 1.0 - dist / Shape.w;
    a *= fade * fade * Color.w * targetAlpha;
    if (a <= 0.003) discard;
    fragColor = vec4(Color.rgb * a, a);
}
