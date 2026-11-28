#version 150

in vec2 texCoord;
out vec4 fragColor;

// Колесо фраз (Figma 1370:24135). Размеры — в единицах кода: макетный пиксель поделён на два.
//
// Формы и эффекты взяты из экспорта самих узлов, а не на глаз:
//   обычный сектор  — кольцо 134..251 макетных, заливка #191921 70%, внутренняя обводка 2px 3%;
//   выбранный       — кольцо 129.5..259, заливка акцентом, обводка 2px 5%;
//   центр           — круг 206 с заливкой #262631 70% и обводкой в пиксель;
//   дужка           — 101.5..105 с закруглёнными концами.
// Секторы стоят вплотную: полоска между ними — это их собственные обводки, а не зазор.
//
// Эффекты — гауссовы тени Figma, каждая со своей сигмой и сдвигом вниз:
//   выбранный сектор — акцент 30%, сдвиг 32, сигма 32 (в макете это Light/Buttons);
//   центральный круг — #111117 30%, сдвиг 16, сигма 12;
//   дужка            — белая 25%, сдвиг 2, сигма 6.85.
// Тень вырезана под своей же формой (в Figma это feComposite operator="out"), поэтому
// свечение выбранного сектора ложится на соседей, но не проступает сквозь него самого.
//
// Полупрозрачные поверхности берут под собой размытый кадр — тот же background blur, что
// у карточек интерфейса. Размытие считается снаружи (dual-Kawase) и приходит текстурой.

uniform sampler2D screen;      // размытый кадр
uniform vec2 screenSize;       // его размер в пикселях кадра
uniform float hasBlur;         // 0 — размытие не готово, поверхности рисуются как есть
uniform float size;            // сторона квадрата

uniform int   count;           // число секторов (0 — сплошное кольцо пустого состояния)
uniform float innerR;          // обычный сектор
uniform float outerR;
uniform float selInnerR;       // выбранный: он шире в обе стороны
uniform float selOuterR;
uniform float strokeW;         // ширина внутренней обводки сектора

uniform float centerR;
uniform float centerStroke;

uniform float selectedAngle;   // направление выбора: меняется мгновенно, без переезда
uniform float selectedStrength;// 0 — ничего не выбрано
uniform float prevAngle;       // прошлый выбор: догорает на своём месте
uniform float prevStrength;
uniform float fade;            // насколько гаснет противоположный сектор
uniform float blurMax;         // размытие самого дальнего сектора

uniform float glowSigma;       // свечение выбранного сектора
uniform float glowOffset;
uniform float glowAlpha;

uniform float shadowSigma;     // тень под центральным кругом
uniform float shadowOffset;
uniform float shadowAlpha;
uniform vec4  shadowColor;

uniform float markInner;       // дужка-указатель: идёт за курсором
uniform float markOuter;
uniform float markHalfAngle;
uniform float markAngle;
uniform float markAlpha;
uniform float markGlowSigma;
uniform float markGlowOffset;
uniform float markGlowAlpha;

uniform float opacity;         // общая прозрачность (анимация открытия)

uniform vec4 sectorColor;
uniform vec4 sectorOutline;
uniform vec4 accentColor;
uniform vec4 accentOutline;
uniform vec4 centerColor;
uniform vec4 centerOutline;
uniform vec4 markColor;

const float PI      = 3.14159265359;
const float TWO_PI  = 6.28318530718;
const float HALF_PI = 1.57079632679;

/** Покрытие края по знаковому расстоянию (sd > 0 — внутри), сглаживание в пиксель экрана. */
float coverage(float sd) {
    float w = fwidth(sd);
    return clamp(sd / max(w, 1e-5) + 0.5, 0.0, 1.0);
}

/** «src over dst» с честной альфой. */
vec4 over(vec4 dst, vec4 src) {
    float a = src.a + dst.a * (1.0 - src.a);
    vec3 c = (src.rgb * src.a + dst.rgb * dst.a * (1.0 - src.a)) / max(a, 1e-4);
    return vec4(c, a);
}

/** Кратчайший угол между направлениями. */
float angleDelta(float a, float b) {
    return abs(mod(a - b + PI, TWO_PI) - PI);
}

/**
 * Функция распределения нормального закона — логистическое приближение, ошибка меньше процента.
 * По ней считается гауссово размытие формы: ровно так тени и устроены в макете.
 */
float gauss(float x) {
    return 1.0 / (1.0 + exp(-1.702 * clamp(x, -8.0, 8.0)));
}

/**
 * Размытый край: то же гауссово размытие формы, что у теней. Дальние секторы в макете
 * не просто бледнее — они расплываются, и край сектора перестаёт быть краем.
 */
float blurredEdge(float sd, float sigma) {
    return gauss(sd / max(sigma, 0.01));
}

/**
 * Размытая кольцевая секция. Локально это произведение двух одномерных размытий — поперёк
 * кольца и вдоль дуги: радиус кривизны много больше сигмы, поэтому произведение совпадает
 * с честным двумерным гауссом. Так свечение получается мягким и по краю, и на концах дуги,
 * а не «обрубленным» кольцом, как выходит при размытии одной лишь дистанции.
 */
float blurredSector(vec2 p, float inner, float outer, float mid, float halfAngle, float sigma) {
    float r = length(p);
    float radial = gauss((r - inner) / sigma) - gauss((r - outer) / sigma);
    float arc = (halfAngle - angleDelta(atan(p.y, p.x), mid)) * clamp(r, inner, outer);
    return radial * gauss(arc / sigma);
}

/** То же для круга — им размывается тень под центром. */
float blurredCircle(vec2 p, float radius, float sigma) {
    return gauss((radius - length(p)) / sigma);
}

/** Поверхность поверх размытого кадра: полупрозрачная заливка становится непрозрачной. */
vec4 surface(vec4 fill, vec3 back) {
    if (hasBlur > 0.5) return vec4(mix(back, fill.rgb, fill.a), 1.0);
    return fill;
}

/**
 * Один сектор кольца: заливка, внутренняя обводка, гашение и размытие по удалённости
 * от выбора. Покрытие берётся ТОЛЬКО по радиусу — угловую границу закрывает соседний
 * сектор, и на стыке они смешиваются в вызывающем коде. Иначе на границе обе стороны
 * гаснут в полупрозрачность, сквозь неё просвечивает фон и получается светлая линия
 * шириной в пару пикселей, которой в макете нет: там сегменты стоят вплотную.
 *
 * edgeSD — расстояние до своей угловой границы (у соседа оно со знаком минус).
 */
vec4 sectorLayer(float idx, float per, float halfPer, float r, float edgeSD, vec3 back) {
    float mid = idx * per - HALF_PI;

    // «насколько этот сектор выбран» — сумма долей нового и догорающего выбора:
    // при смене фразы акцент переливается между секторами, ничего не двигаясь
    float dCur = angleDelta(mid, selectedAngle);
    float dPrev = angleDelta(mid, prevAngle);
    float closeness = min(1.0, (1.0 - smoothstep(0.0, halfPer, dCur)) * selectedStrength
                             + (1.0 - smoothstep(0.0, halfPer, dPrev)) * prevStrength);
    float presence = min(selectedStrength + prevStrength, 1.0);
    float dsel = (dCur * selectedStrength + dPrev * prevStrength)
            / max(selectedStrength + prevStrength, 1e-3);
    // дальние секторы гаснут ровно так же, как в макете: 100 / 80 / 60 / 40 процентов
    float dim = mix(1.0, 1.0 - fade, presence * dsel / PI);
    // и расплываются: соседние ещё резкие, дальше край размывается всё сильнее
    float sigma = blurMax * clamp(1.5 * dsel / PI - 0.5, 0.0, 1.0) * presence;

    float inner = mix(innerR, selInnerR, closeness);
    float outer = mix(outerR, selOuterR, closeness);
    float radial = min(r - inner, outer - r);
    float cov = mix(coverage(radial), blurredEdge(radial, sigma), step(0.01, sigma));

    // обводка идёт по всем четырём краям сектора, включая угловые — это и есть та
    // тонкая полоска между фразами
    float sd = min(radial, edgeSD);
    float band = cov - mix(coverage(sd - strokeW), blurredEdge(sd - strokeW, sigma), step(0.01, sigma));

    vec4 fill = surface(mix(sectorColor, accentColor, closeness), back);
    vec4 line = mix(sectorOutline, accentOutline, closeness);
    fill.rgb = mix(fill.rgb, line.rgb, line.a * max(band, 0.0));
    return vec4(fill.rgb, fill.a * cov * dim);
}

/**
 * Свечение сектора: гауссово размытие его формы со сдвигом вниз, вырезанное под ней самой.
 * Зовётся дважды — для текущего выбора и для догорающего, поэтому при смене фразы свечение
 * не переезжает, а переливается.
 */
vec4 sectorGlow(vec2 p, float r, float ang, float mid, float halfPer, float strength) {
    if (strength <= 0.001) return vec4(0.0);
    float g = blurredSector(p - vec2(0.0, glowOffset), selInnerR, selOuterR, mid, halfPer, glowSigma);
    float sd = min(min(r - selInnerR, selOuterR - r), (halfPer - angleDelta(ang, mid)) * r);
    g *= 1.0 - coverage(sd);
    return vec4(accentColor.rgb, glowAlpha * g * strength);
}

void main() {
    vec2 p = texCoord * size - vec2(size * 0.5);
    float r = length(p);
    float ang = atan(p.y, p.x);

    vec3 back = hasBlur > 0.5 ? texture(screen, gl_FragCoord.xy / screenSize).rgb : vec3(0.0);
    vec4 col = vec4(0.0);

    float centerCov = coverage(centerR - r);

    // ---- тень центрального круга: смещена вниз и вырезана под самим кругом
    if (shadowAlpha > 0.001 && centerR > 0.0) {
        float s = blurredCircle(p - vec2(0.0, shadowOffset), centerR, shadowSigma);
        col = over(col, vec4(shadowColor.rgb, shadowAlpha * s * (1.0 - centerCov)));
    }

    // ---- центральный круг
    vec4 centerFill = surface(centerColor, back);
    float centerBand = centerCov - coverage(centerR - centerStroke - r);
    centerFill.rgb = mix(centerFill.rgb, centerOutline.rgb, centerOutline.a * centerBand);
    col = over(col, vec4(centerFill.rgb, centerFill.a * centerCov));

    // ---- дужка-указатель со своим свечением
    if (markAlpha > 0.001 && markOuter > 0.0) {
        float mid = (markInner + markOuter) * 0.5;
        float halfT = (markOuter - markInner) * 0.5;

        // капсула вдоль дуги: концы закруглены, как в макете
        float v = max(0.0, angleDelta(ang, markAngle) - markHalfAngle) * r;
        float sd = halfT - length(vec2(r - mid, v));
        float cov = coverage(sd);

        vec2 gp = p - vec2(0.0, markGlowOffset);
        float gr = length(gp);
        float gv = max(0.0, angleDelta(atan(gp.y, gp.x), markAngle) - markHalfAngle) * gr;
        float glow = gauss((halfT - length(vec2(gr - mid, gv))) / markGlowSigma);

        col = over(col, vec4(markColor.rgb, markGlowAlpha * glow * markAlpha * (1.0 - cov)));
        col = over(col, vec4(markColor.rgb, markColor.a * cov * markAlpha));
    }

    // ---- секторы
    float halfPer = count > 0 ? PI / float(count) : PI;
    if (count > 0) {
        float per = TWO_PI / float(count);
        // сектор отцентрован по своему направлению: первый смотрит ровно вверх
        float local = mod(ang + HALF_PI + halfPer, TWO_PI);
        float idx = floor(local / per);
        float edge = (halfPer - abs(local - (idx + 0.5) * per)) * r;

        // на стыке подмешиваем соседа: его доля ровно та, которой не хватает своей,
        // поэтому кольцо остаётся сплошным и лишней светлой линии не возникает
        float neighbour = local - idx * per < halfPer ? idx - 1.0 : idx + 1.0;
        float w = coverage(edge);
        vec4 own = sectorLayer(idx, per, halfPer, r, edge, back);
        vec4 nb = sectorLayer(neighbour, per, halfPer, r, -edge, back);
        col = over(col, mix(nb, own, w));
    } else {
        // фраз нет — кольцо сплошное, как в пустом состоянии макета
        float sd = min(r - innerR, outerR - r);
        float cov = coverage(sd);
        vec4 fill = surface(sectorColor, back);
        float band = cov - coverage(sd - strokeW);
        fill.rgb = mix(fill.rgb, sectorOutline.rgb, sectorOutline.a * band);
        col = over(col, vec4(fill.rgb, fill.a * cov));
    }

    // ---- свечение выбранного сектора: поверх соседей, но вырезано под ним самим
    if (count > 0 && glowAlpha > 0.001) {
        col = over(col, sectorGlow(p, r, ang, selectedAngle, halfPer, selectedStrength));
        col = over(col, sectorGlow(p, r, ang, prevAngle, halfPer, prevStrength));
    }

    col.a *= opacity;
    fragColor = col;
}
