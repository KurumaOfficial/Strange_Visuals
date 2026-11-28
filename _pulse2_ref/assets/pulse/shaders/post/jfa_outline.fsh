#version 330
#extension GL_ARB_separate_shader_objects : require

// Target ESP "Сканер": 2D-обводка силуэта цели по дистанс-полю JFA — сплошная линия,
// прижатая к силуэту снаружи, и мягкий ореол за ней. Seeds и рендер — в полном
// разрешении (обводка тонкая, half-res дала бы рваный край).
uniform sampler2D InSampler;   // seeds после JFA
uniform sampler2D MaskSampler; // маска силуэта

layout(location = 0) in vec2 texCoord;
layout(location = 0) out vec4 fragColor;

layout(std140) uniform Outline {
    vec4 Shape; // x = толщина линии, y = ширина ореола, w = дальность (всё в пикселях)
    vec4 Color; // rgb 0..1, w = глобальный множитель альфы
};

void main() {
    vec4 jfa = texture(InSampler, texCoord);
    vec4 enc = floor(jfa * 255.0 + 0.5);
    vec2 seed = vec2(enc.x * 256.0 + enc.y, enc.z * 256.0 + enc.w);
    if (seed.x > 65000.0) discard;
    // внутри силуэта ничего: там полоса-скан, она рисуется по геометрии
    if (texture(MaskSampler, texCoord).a > 0.1) discard;

    vec2 self = floor(gl_FragCoord.xy);
    float dist = length(self - seed);
    if (dist > Shape.w) discard;

    // Пер-таргетная альфа закодирована в RGB маски (у маски сканера — белый)
    vec2 maskSize = vec2(textureSize(MaskSampler, 0));
    float targetAlpha = texture(MaskSampler, (seed + 0.5) / maskSize).r;

    // dist ≥ 1 сразу за краем маски: линия начинается у силуэта и тянется на толщину
    float line = 1.0 - smoothstep(Shape.x - 0.7, Shape.x + 0.7, dist);
    float halo = 1.0 - smoothstep(Shape.x, Shape.x + Shape.y, dist);
    halo *= halo;
    float a = clamp(line + halo * 0.45, 0.0, 1.0) * Color.w * targetAlpha;
    if (a <= 0.003) discard;
    fragColor = vec4(Color.rgb * a, a);
}
