#version 150

// Рука в правке HUD: выводится поверх фона правки и обводится по своему силуэту.
// Слой руки — с умноженной альфой, на выходе тоже умноженная: ONE / ONE_MINUS_SRC_ALPHA.
// Снизу вверх: свечение вокруг руки, сама рука, обводка. Обводка и свечение лежат только
// снаружи силуэта — рука внутри остаётся чистой.

in vec2 texCoord;
out vec4 fragColor;

uniform sampler2D layer;
uniform sampler2D snapshot;
uniform sampler2D coverage;
uniform int useSnapshot;
uniform int channel;          // 0 — основная рука (R маски), 1 — вторая (G)
uniform vec2 screenSize;      // пиксели кадра
uniform float block;          // сторона клетки маски
uniform float handAlpha;      // насколько рука проступает над фоном
uniform float brightness;
uniform float outlineAlpha;
uniform float outlineWidth;   // px
uniform float glowRadius;     // px
uniform vec4 outlineColor;
uniform vec4 glowColor;
uniform vec4 bounds;          // x0, y0, x1, y1 руки в пикселях кадра, снизу вверх
uniform float shine;          // где блик по диагонали руки; -1 — блика нет
uniform float shineStrength;

#define LINE_TAPS 32
#define GLOW_TAPS 48
#define MAX_REACH 4

float coverAt(ivec2 cell, ivec2 size) {
    vec4 value = texelFetch(coverage, clamp(cell, ivec2(0), size - ivec2(1)), 0);
    return channel == 0 ? value.r : value.g;
}

// Рядом ли рука: обводка и свечение дотягиваются до пикселя из клеток не дальше reach —
// их и смотрим, тогда ничего не обрезается. Остальной экран отбрасывается сразу.
bool nearHand(float radius) {
    ivec2 size = textureSize(coverage, 0);
    ivec2 cell = ivec2(gl_FragCoord.xy) / int(block);
    int reach = min(int(ceil(radius / block)), MAX_REACH);
    for (int y = -reach; y <= reach; y++) {
        for (int x = -reach; x <= reach; x++) {
            if (coverAt(cell + ivec2(x, y), size) > 0.004) return true;
        }
    }
    return false;
}

// Доля руки в круге радиуса radius: выборки по спирали Фогеля заполняют круг ровно, без колец.
// У прямого края на расстоянии t снаружи это доля сегмента круга: 0.5 на самом краю и 0 на радиусе.
float spread(vec2 uv, vec2 texel, float radius, int taps) {
    float sum = 0.0;
    for (int i = 0; i < taps; i++) {
        float f = (float(i) + 0.5) / float(taps);
        float angle = float(i) * 2.39996323;
        vec2 offset = vec2(cos(angle), sin(angle)) * sqrt(f) * radius;
        sum += texture(layer, uv + offset * texel).a;
    }
    return sum / float(taps);
}

void main() {
    float lineRadius = outlineWidth / 0.7;
    if (!nearHand(max(lineRadius, glowRadius))) {
        discard;
    }

    vec2 texel = 1.0 / screenSize;
    vec2 uv = gl_FragCoord.xy * texel;

    vec4 hand = texture(layer, uv);
    float a = hand.a;
    vec3 rgb = hand.rgb;
    // с эффектами Custom Hand цвет руки — из кадра после них: над фоном она та же, что в мире
    if (useSnapshot == 1 && a > 0.002) {
        rgb = texture(snapshot, uv).rgb * a;
    }
    rgb = min(rgb * brightness, vec3(a));
    vec4 color = vec4(rgb, a) * handAlpha;

    if (a < 0.999) {
        float outside = 1.0 - a;

        // блик пробегает по обводке от верхнего левого угла руки к нижнему правому
        float glint = 0.0;
        if (shine > -0.5) {
            float diagonal = max((bounds.z - bounds.x) + (bounds.w - bounds.y), 1.0);
            float along = ((gl_FragCoord.x - bounds.x) + (bounds.w - gl_FragCoord.y)) / diagonal;
            float d = (along - shine) / 0.08;
            glint = exp(-d * d) * shineStrength;
        }

        // обводка: полоса снаружи края шириной около 0.7 радиуса выборки
        float edge = spread(uv, texel, lineRadius, LINE_TAPS);
        float line = smoothstep(0.02, 0.11, edge) * outside;

        // свечение: у края полное и плавно гаснет к радиусу
        float field = spread(uv, texel, glowRadius, GLOW_TAPS);
        float halo = pow(clamp(field * 2.0, 0.0, 1.0), 0.75) * outside;

        // свечение светит, а не темнит: цвета в нём больше, чем альфы; блик его подсвечивает
        float glowA = halo * clamp(glowColor.a + glint * 0.3, 0.0, 1.0) * outlineAlpha;
        vec3 glowRgb = mix(glowColor.rgb, vec3(1.0), clamp(glint, 0.0, 1.0) * 0.35);
        vec4 glow = vec4(glowRgb * glowA, glowA * 0.6);
        color += glow * (1.0 - color.a);

        float lineA = clamp(line * outlineColor.a * (1.0 + glint * 1.6), 0.0, 1.0) * outlineAlpha;
        vec3 lineRgb = mix(outlineColor.rgb, vec3(1.0), clamp(glint, 0.0, 1.0) * 0.7);
        color = vec4(lineRgb * lineA, lineA) + color * (1.0 - lineA);
    }

    if (color.a < 0.002 && dot(color.rgb, color.rgb) < 0.00001) {
        discard;
    }
    fragColor = color;
}
