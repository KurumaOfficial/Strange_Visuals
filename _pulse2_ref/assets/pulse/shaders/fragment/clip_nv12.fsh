#version 150

// Кадр игры → NV12 для записи откатов, BT.709 в узком диапазоне, за один проход.
//
// Цель шириной в четверть кадра и высотой в полтора: четыре байта цвета хранят четыре байта
// плоскости, и один glReadPixels всей цели отдаёт NV12 байт в байт — сначала плоскость Y,
// потом UV. Строка 0 — верх картинки, поэтому чтение снизу вверх отдаёт кадр не перевёрнутым.
//
// Строки до высоты кадра — яркость: четыре соседних пикселя строки. Ниже — цветность: по паре
// U, V на квадрат 2×2 пикселя, две пары на RGBA.
//
// Кадр уменьшается здесь же: пиксель записи — среднее четырёх выборок по его площади.
// Выборки билинейные через texelFetch, чтобы не зависеть от фильтра, который игра поставила
// своему буферу.

in vec2 uv;
out vec4 fragColor;

uniform sampler2D Source;
uniform vec2 SourceSize;
uniform vec2 OutputSize;
// курсор мыши: xy — кончик стрелки в пикселях кадра (y сверху), z — масштаб; z <= 0 — нет курсора.
// Системный курсор рисует Windows поверх окна, в кадре игры его нет — дорисовывается здесь
uniform vec3 Cursor;

// стрелка Windows в своих единицах: кончик в (0, 0), y вниз
const int ARROW_POINTS = 7;
const vec2 ARROW[ARROW_POINTS] = vec2[](
    vec2(0.0, 0.0), vec2(0.0, 16.0), vec2(4.0, 12.5), vec2(6.8, 18.6),
    vec2(9.2, 17.6), vec2(6.5, 11.6), vec2(11.5, 11.6)
);

// расстояние до контура стрелки: минус — внутри
float arrowDistance(vec2 p) {
    float d = dot(p - ARROW[0], p - ARROW[0]);
    float s = 1.0;
    for (int i = 0, j = ARROW_POINTS - 1; i < ARROW_POINTS; j = i, i++) {
        vec2 e = ARROW[j] - ARROW[i];
        vec2 w = p - ARROW[i];
        vec2 b = w - e * clamp(dot(w, e) / dot(e, e), 0.0, 1.0);
        d = min(d, dot(b, b));
        bvec3 c = bvec3(p.y >= ARROW[i].y, p.y < ARROW[j].y, e.x * w.y > e.y * w.x);
        if (all(c) || all(not(c))) s = -s;
    }
    return s * sqrt(d);
}

// поверх цвета точки кадра p (координаты текстуры, y снизу) — белая стрелка с чёрной обводкой
vec3 withCursor(vec3 color, vec2 p) {
    if (Cursor.z <= 0.0) return color;
    vec2 local = (vec2(p.x, SourceSize.y - p.y) - Cursor.xy) / Cursor.z;
    if (local.x < -2.0 || local.y < -2.0 || local.x > 14.0 || local.y > 21.0) return color;
    float d = arrowDistance(local);
    // полпикселя кадра сглаживания по краям
    float edge = 0.5 / Cursor.z;
    float outline = 1.0 - smoothstep(1.0 - edge, 1.0 + edge, d);
    float fill = 1.0 - smoothstep(-edge, edge, d);
    color = mix(color, vec3(0.0), outline);
    return mix(color, vec3(1.0), fill);
}

vec3 fetch(vec2 p) {
    vec2 q = p - 0.5;
    ivec2 base = ivec2(floor(q));
    vec2 f = q - vec2(base);
    ivec2 limit = ivec2(SourceSize) - 1;
    vec3 a = texelFetch(Source, clamp(base, ivec2(0), limit), 0).rgb;
    vec3 b = texelFetch(Source, clamp(base + ivec2(1, 0), ivec2(0), limit), 0).rgb;
    vec3 c = texelFetch(Source, clamp(base + ivec2(0, 1), ivec2(0), limit), 0).rgb;
    vec3 d = texelFetch(Source, clamp(base + ivec2(1, 1), ivec2(0), limit), 0).rgb;
    return withCursor(mix(mix(a, b, f.x), mix(c, d, f.x), f.y), p);
}

// пиксель записи (x, y), y — сверху
vec3 pixel(vec2 xy) {
    vec2 scale = SourceSize / OutputSize;
    if (scale.x < 1.001 && scale.y < 1.001) {
        ivec2 exact = ivec2(int(xy.x), int(SourceSize.y) - 1 - int(xy.y));
        return withCursor(texelFetch(Source, clamp(exact, ivec2(0), ivec2(SourceSize) - 1), 0).rgb, vec2(exact) + 0.5);
    }
    vec2 center = vec2((xy.x + 0.5) * scale.x, SourceSize.y - (xy.y + 0.5) * scale.y);
    vec2 step = scale * 0.25;
    return 0.25 * (fetch(center + vec2(-step.x, -step.y)) + fetch(center + vec2(step.x, -step.y))
                 + fetch(center + vec2(-step.x, step.y)) + fetch(center + vec2(step.x, step.y)));
}

// средний цвет квадрата 2×2 пикселей записи с левым верхним углом (x, y)
vec3 block(vec2 xy) {
    vec2 scale = SourceSize / OutputSize;
    vec2 center = vec2((xy.x + 1.0) * scale.x, SourceSize.y - (xy.y + 1.0) * scale.y);
    vec2 step = scale * 0.5;
    return 0.25 * (fetch(center + vec2(-step.x, -step.y)) + fetch(center + vec2(step.x, -step.y))
                 + fetch(center + vec2(-step.x, step.y)) + fetch(center + vec2(step.x, step.y)));
}

float luma(vec3 c) {
    return (16.0 + 219.0 * dot(c, vec3(0.2126, 0.7152, 0.0722))) / 255.0;
}

vec2 chroma(vec3 c) {
    float u = 128.0 + 224.0 * dot(c, vec3(-0.1146, -0.3854, 0.5));
    float v = 128.0 + 224.0 * dot(c, vec3(0.5, -0.4542, -0.0458));
    return vec2(u, v) / 255.0;
}

void main() {
    ivec2 o = ivec2(gl_FragCoord.xy);
    int lumaRows = int(OutputSize.y);
    float x = float(o.x * 4);
    if (o.y < lumaRows) {
        float row = float(o.y);
        fragColor = vec4(luma(pixel(vec2(x, row))), luma(pixel(vec2(x + 1.0, row))),
                         luma(pixel(vec2(x + 2.0, row))), luma(pixel(vec2(x + 3.0, row))));
    } else {
        float row = float((o.y - lumaRows) * 2);
        fragColor = vec4(chroma(block(vec2(x, row))), chroma(block(vec2(x + 2.0, row))));
    }
}
