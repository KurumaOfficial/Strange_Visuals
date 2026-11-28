#version 150

// Размытие кадра и поверхность с обводкой одним проходом — подложка элементов HUD.
//
// По отдельности это ui_blur и panel_surface: сначала размытый кадр ложится на экран со
// своей альфой, потом поверх него — заливка с обводкой. Два прохода на каждый элемент — это
// два draw-а, два набора uniform-ов и две загрузки буфера на каждый кадр. Здесь они сведены
// в один с той же математикой смешивания: слой с альфой a2 поверх слоя с альфой a1 равен
// одному слою с альфой A = a1 + a2 - a1*a2 и цветом (c2*a2 + c1*a1*(1 - a2)) / A.
// Результат тот же, что у двух проходов подряд, с точностью до округления в 8 бит.
//
// Формулы обоих слоёв скопированы из ui_blur.fsh и panel_surface.fsh без изменений —
// у размытия своя маска (cornerRadius, edgeFade), у поверхности своя (topRadius,
// bottomRadius, thickness), как и было.

uniform sampler2D screen;
uniform vec2 screenSize;
// 1.21.11: сдвиг области отрисовки от левого нижнего угла кадра в пикселях. Внутри буфера
// прозрачности gl_FragCoord считается от его угла, а размытый кадр — во весь экран.
uniform vec2 screenOffset;
uniform vec2 location;
uniform vec2 rectSize;

// слой размытия — ui_blur
uniform float cornerRadius;
uniform float edgeFade;
uniform float opacity;
uniform vec4 tint;

// слой поверхности — panel_surface
uniform vec4 fillColor;
uniform vec4 outlineColor;
uniform float topRadius;
uniform float bottomRadius;
uniform float thickness;

out vec4 fragColor;

float blurSDF(vec2 p, vec2 halfSize, float r) {
    vec2 q = abs(p) - halfSize + r;
    return min(max(q.x, q.y), 0.0) + length(max(q, 0.0)) - r;
}

float surfaceSDF(vec2 p, vec2 halfSize, float rTop, float rBottom) {
    float r = (p.y > 0.0) ? rBottom : rTop;
    vec2 q = abs(p) - halfSize + r;
    return min(max(q.x, q.y), 0.0) + length(max(q, 0.0)) - r;
}

void main() {
    vec2 pos = gl_FragCoord.xy - location;
    vec2 halfSize = rectSize * 0.5;
    vec2 centered = pos - halfSize;

    // слой 1: размытый кадр, вырезанный по скруглённому прямоугольнику
    float blurDist = blurSDF(centered, halfSize, cornerRadius);
    float mask = 1.0 - smoothstep(-1.0, 0.0, blurDist);
    float fade = smoothstep(0.0, edgeFade, rectSize.y - pos.y);
    float blurAlpha = mask * fade * opacity;
    vec3 blurColor = mix(texture(screen, (gl_FragCoord.xy + screenOffset) / screenSize).rgb, tint.rgb, tint.a);

    // слой 2: заливка с обводкой по внутреннему краю
    // gl_FragCoord растёт вверх, поэтому верх макета — это отрицательная половина
    float dist = surfaceSDF(centered, halfSize, bottomRadius, topRadius);
    float inside = 1.0 - smoothstep(-1.0, 1.0, dist);
    float edge = smoothstep(-thickness - 0.5, -thickness + 0.5, dist);
    vec3 surfaceColor = mix(fillColor.rgb, outlineColor.rgb, outlineColor.a * edge);
    float surfaceAlpha = mix(fillColor.a, max(fillColor.a, outlineColor.a), edge) * inside;

    // оба слоя одним: поверхность поверх размытия
    float alpha = blurAlpha + surfaceAlpha - blurAlpha * surfaceAlpha;
    if (alpha <= 0.0) discard;
    vec3 color = (surfaceColor * surfaceAlpha + blurColor * blurAlpha * (1.0 - surfaceAlpha)) / alpha;

    fragColor = vec4(color, alpha);
}
