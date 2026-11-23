#version 150

in vec2 texCoord;
out vec4 fragColor;

// геометрия (в тех же единицах, что и Java, texCoord*size = координата)
uniform float size;        // сторона квадрата
uniform float innerR;      // внутренний радиус кольца
uniform float outerR;      // внешний радиус кольца
uniform float centerR;     // радиус центрального круга
uniform float accentR;     // радиус акцентной точки в центре
uniform float cursorR;     // радиус виртуального курсора (0 = выкл)
uniform int   count;       // число секторов
uniform int   selected;    // индекс наведённого сектора (-1 = нет)
uniform float gap;         // угловой зазор между секторами (радианы)
uniform float opacity;     // общая прозрачность (анимация открытия)
uniform vec2  cursor;      // смещение курсора от центра (y вниз)

uniform vec4 bgColor;
uniform vec4 hoverColor;
uniform vec4 centerColor;
uniform vec4 accentColor;
uniform vec4 cursorColor;

const float TWO_PI  = 6.28318530718;
const float HALF_PI = 1.57079632679;

// покрытие края по знаковому расстоянию (sd > 0 — внутри). Ровно ~1px сглаживания
// через производные экранного пространства, не зависит от масштаба.
float coverage(float sd) {
    float w = fwidth(sd);
    return clamp(sd / max(w, 1e-5) + 0.5, 0.0, 1.0);
}

// порядок «src over dst» с корректной альфой
vec4 over(vec4 dst, vec4 src) {
    float a = src.a + dst.a * (1.0 - src.a);
    vec3 c = (src.rgb * src.a + dst.rgb * dst.a * (1.0 - src.a)) / max(a, 1e-4);
    return vec4(c, a);
}

void main() {
    vec2 center = vec2(size * 0.5);
    vec2 p = texCoord * size - center;
    float dist = length(p);

    vec4 col = vec4(0.0);

    // --- кольцо из секторов ---
    if (count > 0 && dist <= outerR + 2.0 && dist >= innerR - 2.0) {
        float per = TWO_PI / float(count);
        float ang = mod(atan(p.y, p.x) + HALF_PI, TWO_PI);
        int sector = int(floor(ang / per));
        if (sector >= count) sector = count - 1;

        // кольцо: внутри если innerR < dist < outerR
        float ringSD = min(dist - innerR, outerR - dist);
        float cov = coverage(ringSD);

        // зазор между секторами — радиальные линии постоянной угловой ширины
        if (gap > 0.0001) {
            float localStart = float(sector) * per;
            float edgeArc = min(ang - localStart, (localStart + per) - ang) * dist;
            cov *= coverage(edgeArc - gap * dist);
        }

        vec4 base = (sector == selected) ? hoverColor : bgColor;
        col = over(col, vec4(base.rgb, base.a * cov));
    }

    // --- центральный круг ---
    if (centerR > 0.0) {
        col = over(col, vec4(centerColor.rgb, centerColor.a * coverage(centerR - dist)));
    }

    // --- акцентная точка ---
    if (accentR > 0.0) {
        col = over(col, vec4(accentColor.rgb, accentColor.a * coverage(accentR - dist)));
    }

    // --- виртуальный курсор (белый кружок) ---
    if (cursorR > 0.0) {
        float cd = length(p - cursor);
        col = over(col, vec4(cursorColor.rgb, cursorColor.a * coverage(cursorR - cd)));
    }

    col.a *= opacity;
    fragColor = col;
}
