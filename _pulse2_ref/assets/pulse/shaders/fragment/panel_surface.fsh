#version 150

// Поверхность со скруглением и обводкой по внутреннему краю — как это рисует Figma.
//
// Обводка накладывается на уже готовый фон элемента внутри одного прохода. Двумя заливками
// то же самое не получается: при полупрозрачном фоне обводка смешивается с исходным цветом,
// а не с тем, что реально видно, и рамка выходит темнее макета.

in vec2 texCoord;
out vec4 fragColor;

uniform vec2 location;
uniform vec2 rectSize;
uniform vec4 fillColor;
uniform vec4 outlineColor;
uniform float topRadius;
uniform float bottomRadius;
uniform float thickness;

float roundedSDF(vec2 p, vec2 halfSize, float rTop, float rBottom) {
    float r = (p.y > 0.0) ? rBottom : rTop;
    vec2 q = abs(p) - halfSize + r;
    return min(max(q.x, q.y), 0.0) + length(max(q, 0.0)) - r;
}

void main() {
    vec2 pos = gl_FragCoord.xy - location;
    vec2 halfSize = rectSize * 0.5;

    // gl_FragCoord растёт вверх, поэтому верх макета — это отрицательная половина
    float dist = roundedSDF(pos - halfSize, halfSize, bottomRadius, topRadius);

    float inside = 1.0 - smoothstep(-1.0, 1.0, dist);
    float edge = smoothstep(-thickness - 0.5, -thickness + 0.5, dist);

    vec3 color = mix(fillColor.rgb, outlineColor.rgb, outlineColor.a * edge);
    float alpha = mix(fillColor.a, max(fillColor.a, outlineColor.a), edge);

    fragColor = vec4(color, alpha * inside);
}
