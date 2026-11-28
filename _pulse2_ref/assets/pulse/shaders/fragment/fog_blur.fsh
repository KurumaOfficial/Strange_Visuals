#version 150

// Fog Blur — сведение резкого кадра с размытым (порт FogBlur из kimiko).
//
// Всё дальше дистанции тумана уходит в размытую и подкрашенную копию кадра, небо —
// целиком. Маска — smoothstep по настоящему расстоянию до пикселя в блоках: глубина
// разворачивается обратной MVP, а не линеаризуется по дальности прорисовки.

uniform sampler2D InSampler;
uniform sampler2D BlurSampler;
uniform sampler2D DepthSampler;
uniform mat4 InvMvp;
uniform float FogStart;
uniform float FogEnd;
uniform vec3 TintColor;
uniform float TintMix;

in vec2 uv;
out vec4 fragColor;

float fogFor(float depth) {
    // небо (и всё за дальней плоскостью) — туман целиком
    if (depth >= 0.99995) {
        return 1.0;
    }
    vec4 world = InvMvp * vec4(uv * 2.0 - 1.0, depth * 2.0 - 1.0, 1.0);
    return smoothstep(FogStart, FogEnd, length(world.xyz / world.w));
}

void main() {
    // Глубина — только своя. Трюк kimiko «дальняя глубина из креста соседей» давал
    // светлую кайму: крайний пиксель листвы брал глубину неба и уходил в туман целиком.
    float fog = fogFor(texture(DepthSampler, uv).r);

    vec4 src = texture(InSampler, uv);

    // Размытое приходит premultiplied по маске тумана (fog_blur_down.fsh): деление даёт
    // размытие одного того, что в тумане, без затёкшего ближнего плана. Защита от
    // ореолов по расхождению с кадром поэтому не нужна — она-то и рисовала кольцо
    // сырого неба вокруг деревьев и выдёргивала резкую луну из размытого пятна.
    // На почти нулевом весе деление вытаскивает ошибку округления восьми бит — там
    // плавно остаётся кадр (туман в таком пикселе всё равно почти нулевой).
    vec4 layer = texture(BlurSampler, uv);
    vec3 blurred = mix(src.rgb, layer.rgb / max(layer.a, 1.0e-4), smoothstep(0.004, 0.03, layer.a));

    blurred = mix(blurred, TintColor, TintMix);
    fragColor = vec4(mix(src.rgb, blurred, fog), src.a);
}
