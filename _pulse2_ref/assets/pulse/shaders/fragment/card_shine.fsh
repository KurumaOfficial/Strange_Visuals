#version 150

// Пробегающий блик — перенос эффекта из главного меню ReallyVisuals (там это hero-image-shine
// и hero-image-border с сайта).
//
// Полоса диагональная: linear-gradient(135deg, прозрачный -> цвет -> прозрачный). Строится она
// не текстурой, а проекцией точки на ось градиента, поэтому размер элемента ни на что не влияет.
// Два слоя различаются только маской: с нулевой толщиной блик заливает всю скруглённую область,
// с ненулевой — остаётся лишь на рамке.

uniform vec2 location;
uniform vec2 rectSize;
uniform float radius;
/** 0 — заливка всей области; больше нуля — только рамка такой толщины. */
uniform float thickness;
/** Центр полосы в координатах области и единичное направление её оси. */
uniform vec2 bandCenter;
uniform vec2 bandAxis;
/** Длина линии градиента: по ней стопы переводятся из долей в пиксели. */
uniform float lineLength;
/** Три стопа в долях линии: начало подъёма, пик, конец спада. */
uniform vec3 stops;
uniform vec4 shineColor;

out vec4 fragColor;

float roundRectSDF(vec2 p, vec2 halfSize, float r) {
    vec2 q = abs(p) - halfSize + r;
    return length(max(q, 0.0)) + min(max(q.x, q.y), 0.0) - r;
}

void main() {
    // gl_FragCoord растёт вверх, а полоса задана в координатах макета — переворачиваем ось Y,
    // иначе диагональ пойдёт в другую сторону
    vec2 p = vec2(gl_FragCoord.x - location.x, location.y + rectSize.y - gl_FragCoord.y);

    // Положение точки вдоль линии градиента, как в CSS: 0.5 в центре.
    float t = 0.5 + dot(p - bandCenter, bandAxis) / lineLength;

    // Между стопами интерполяция линейная — сглаживающая кривая заметно изменила бы форму блика.
    float band;
    if (t <= stops.x || t >= stops.z) {
        band = 0.0;
    } else if (t < stops.y) {
        band = (t - stops.x) / max(stops.y - stops.x, 0.0001);
    } else {
        band = 1.0 - (t - stops.y) / max(stops.z - stops.y, 0.0001);
    }

    vec2 halfSize = rectSize * 0.5;
    float d = roundRectSDF(p - halfSize, halfSize, radius);
    // Пиксель сглаживания по внешнему краю и, для рамки, по внутреннему.
    float mask = clamp(0.5 - d, 0.0, 1.0);
    if (thickness > 0.0) {
        mask *= clamp(d + thickness + 0.5, 0.0, 1.0);
    }

    fragColor = vec4(shineColor.rgb, shineColor.a * band * mask);
}
