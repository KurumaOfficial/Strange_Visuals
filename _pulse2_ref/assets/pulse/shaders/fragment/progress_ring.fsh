#version 150

// Кольцо прогресса вокруг иконки предмета. Снизу вверх: уровень внутри круга, который
// поднимается вместе с прогрессом, дорожка, мягкий ореол дуги, сама дуга по часовой стрелке от
// верхней точки со скруглёнными концами и, под конец, вспышка завершения.
//
// Всё считается в пикселях экрана, поэтому края одинаково чёткие на любом масштабе элемента.
// Слои складываются в premultiplied-виде и только на выходе возвращаются к обычной альфе:
// смешивание у HUD обычное, а ореол под дугой иначе темнит её края.

in vec2 texCoord;
out vec4 fragColor;

uniform vec2 rectSize;    // размер квада, px
uniform float radius;     // радиус средней линии кольца, px
uniform float thickness;  // толщина кольца, px
uniform float progress;   // заполнение, 0..1
uniform float flash;      // вспышка завершения: 0 — её нет, дальше до 1 она расходится и гаснет
uniform float time;       // секунды — движение поверхности уровня
uniform float opacity;
uniform vec4 color;       // цвет дуги — акцент клиента
uniform vec4 track;       // цвет дорожки

const float TAU = 6.2831853;
const float EDGE = 0.75;           // полуширина сглаживания края, px
const float INNER_GAP = 1.5;       // зазор между кольцом и уровнем, px
const float LEVEL_ALPHA = 0.38;    // плотность уровня
const float CREST_ALPHA = 0.26;    // светлая кромка поверхности уровня
const float GLOW_ALPHA = 0.40;

vec4 over(vec4 top, vec4 bottom) {
    return top + bottom * (1.0 - top.a);
}

vec4 layer(vec3 rgb, float alpha) {
    return vec4(rgb * alpha, alpha);
}

float fill(float signedDistance) {
    return 1.0 - smoothstep(-EDGE, EDGE, signedDistance);
}

void main() {
    vec2 p = (texCoord - 0.5) * rectSize;
    float dist = length(p);
    float amount = clamp(progress, 0.0, 1.0);
    float ringAlpha = fill(abs(dist - radius) - thickness * 0.5);
    vec4 result = vec4(0.0);

    // Уровень: растёт снизу вверх, поверхность слегка колышется, у дна и у верха замирает —
    // иначе волна торчит из пустого круга и не даёт ему заполниться до конца
    float inner = radius - thickness * 0.5 - INNER_GAP;
    float insideAlpha = fill(dist - inner);
    float surface = mix(inner, -inner, amount);
    float swell = smoothstep(0.0, 0.08, amount) * (1.0 - smoothstep(0.92, 1.0, amount));
    float wave = (sin(p.x * 0.24 + time * 3.2) * 0.9 + sin(p.x * 0.13 - time * 2.1) * 0.7) * swell;
    float depth = p.y - (surface + wave);
    float bodyAlpha = smoothstep(-EDGE, EDGE, depth) * insideAlpha * smoothstep(0.0, 0.02, amount);
    float crestAlpha = (1.0 - smoothstep(0.0, 1.5, abs(depth))) * insideAlpha * swell;
    result = over(layer(color.rgb, bodyAlpha * LEVEL_ALPHA), result);
    result = over(layer(mix(color.rgb, vec3(1.0), 0.35), crestAlpha * CREST_ALPHA), result);

    result = over(layer(track.rgb, ringAlpha * track.a), result);

    // Угол по часовой от верхней точки. Экранный y смотрит вниз, поэтому -p.y
    float theta = atan(p.x, -p.y);
    if (theta < 0.0) theta += TAU;
    float sweep = amount * TAU;

    // Расстояние до средней линии дуги: на её угле — до окружности, за ней — до ближнего конца.
    vec2 tailPoint = vec2(0.0, -radius);
    vec2 headPoint = radius * vec2(sin(sweep), -cos(sweep));
    float toTail = length(p - tailPoint);
    float toHead = length(p - headPoint);
    float arcDist;
    float along;
    if (theta <= sweep) {
        arcDist = abs(dist - radius);
        along = theta / max(sweep, 1e-4);
    } else {
        arcDist = min(toTail, toHead);
        along = toTail < toHead ? 0.0 : 1.0;
    }

    // при нулевом прогрессе скруглённый конец не должен оставаться точкой на дорожке
    float start = smoothstep(0.0, 0.02, amount);
    float arcAlpha = fill(arcDist - thickness * 0.5) * start;

    float outside = max(arcDist - thickness * 0.5, 0.0);
    float sigma = thickness * 0.95;
    float glow = exp(-outside * outside / (2.0 * sigma * sigma)) * GLOW_ALPHA * start;
    result = over(layer(color.rgb, glow * (1.0 - arcAlpha)), result);

    // Хвост дуги темнее, голова светлее: так видно направление, а на конце — светлый блик
    vec3 arcColor = mix(color.rgb * 0.8, color.rgb, smoothstep(0.0, 0.9, along));
    float head = exp(-toHead * toHead / (thickness * thickness * 1.4));
    arcColor = mix(arcColor, vec3(1.0), head * 0.42);
    result = over(layer(arcColor, arcAlpha), result);

    if (flash > 0.0) {
        float burst = (1.0 - flash) * (1.0 - flash);
        float flashRadius = radius + flash * thickness * 2.4;
        float flashWidth = thickness * mix(1.1, 0.25, flash);
        float flashRing = fill(abs(dist - flashRadius) - flashWidth * 0.5);
        vec3 flashColor = mix(color.rgb, vec3(1.0), 0.45);
        result = over(layer(flashColor, flashRing * burst), result);
        result = over(layer(flashColor, insideAlpha * burst * 0.30), result);
    }

    result *= opacity;
    if (result.a <= 0.0) discard;
    fragColor = vec4(result.rgb / result.a, result.a);
}
