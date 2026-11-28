#version 150

// Затухание содержимого у нижнего края панели: сверху прозрачно, снизу — цвет фона.
// Отдельный шейдер, потому что общий gradient считает вертикаль в обратную сторону,
// а здесь направление и скруглённые нижние углы должны совпадать с макетом один в один.

in vec2 texCoord;
out vec4 fragColor;

uniform vec2 location;      // левый нижний угол в координатах экрана
uniform vec2 rectSize;      // размер в пикселях экрана
uniform vec4 fadeColor;     // цвет, в который уходит затухание
uniform float bottomRadius; // скругление нижних углов

// Упорядоченный шум 4x4: в отличие от случайного, он не «шевелится» между кадрами
// и разбивает ступени равномерно.
float dither(vec2 coord) {
    int x = int(mod(coord.x, 4.0));
    int y = int(mod(coord.y, 4.0));
    int index = x + y * 4;
    float m[16] = float[16](
         0.0,  8.0,  2.0, 10.0,
        12.0,  4.0, 14.0,  6.0,
         3.0, 11.0,  1.0,  9.0,
        15.0,  7.0, 13.0,  5.0);
    return (m[index] / 16.0) - 0.5;
}

float bottomRoundedSDF(vec2 p, vec2 halfSize, float radius) {
    // радиус работает только у нижней пары углов, верх остаётся прямым
    float r = (p.y < 0.0) ? radius : 0.0;
    vec2 q = abs(p) - halfSize + r;
    return min(max(q.x, q.y), 0.0) + length(max(q, 0.0)) - r;
}

void main() {
    vec2 pos = gl_FragCoord.xy - location;
    vec2 halfSize = rectSize * 0.5;

    // gl_FragCoord растёт вверх, значит 0 — нижний край прямоугольника
    float t = clamp(pos.y / rectSize.y, 0.0, 1.0);
    // градиент линейный, как в макете: S-кривая сжимает переход к середине и он читается полосой
    float alpha = fadeColor.a * (1.0 - t);
    // дизерить нужно именно альфу: на сорока пикселях она меняется по шесть единиц за пиксель
    // и без подмешивания шума переход идёт видимыми ступенями
    // шаг альфы между соседними пикселями тут около 1/40, поэтому и рассеиваем на эту величину
    alpha += dither(gl_FragCoord.xy) / rectSize.y;

    float dist = bottomRoundedSDF(pos - halfSize, halfSize, bottomRadius);
    alpha *= 1.0 - smoothstep(-1.0, 1.0, dist);

    fragColor = vec4(fadeColor.rgb, clamp(alpha, 0.0, 1.0));
}
