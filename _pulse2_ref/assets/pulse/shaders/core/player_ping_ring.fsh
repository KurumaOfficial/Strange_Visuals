#version 330
#extension GL_ARB_separate_shader_objects : require

// Кольцо командного пинга на земле — вариант 1543:30751 из макета: тонкое кольцо (обводка
// 2 пикселя) и его размытая копия (размытие слоя 6.1). Обводка считается в пикселях экрана,
// поэтому кольцо остаётся тонким и не пропадает и вблизи, и издалека.
//
// Анимация: кольцо раскрывается из центра с лёгким перелётом, пока метка стоит — от него раз
// в RIPPLE_PERIOD расходится волна, в конце кольцо немного сжимается и гаснет.

// 1.21.11: рисуется пайплайном (PingLayers.RING), юниформов нет — цвет игрока в vertexColor.rgb,
// доля прожитого времени метки в vertexColor.a, координаты квада в texCoord.

layout(location = 0) in vec4 vertexColor;
layout(location = 1) in vec2 texCoord;
layout(location = 0) out vec4 fragColor;

const float LIFE = 5.0;          // время жизни метки, секунды (PlayerPingHandler.PING_LIFETIME_MS)
const float RADIUS = 0.32;       // радиус кольца в координатах квада (PlayerPingHandler.RING_RADIUS)

const float APPEAR = 0.35;        // раскрытие
const float FADE = 0.4;           // угасание в конце жизни
const float RIPPLE_DELAY = 0.3;   // первая волна — когда кольцо уже встало после перелёта
const float RIPPLE_PERIOD = 1.6;
const float RIPPLE_TIME = 0.9;    // волна уходит за это время
const float RIPPLE_SCALE = 1.55;  // докуда расходится волна
const float SIGMA = 3.05;         // размытая копия: σ = 6.1 / 2

float easeOutBack(float x) {
    const float c1 = 1.70158;
    const float c3 = c1 + 1.0;
    float t = x - 1.0;
    return 1.0 + c3 * t * t * t + c1 * t * t;
}

float easeOutCubic(float x) {
    float t = 1.0 - x;
    return 1.0 - t * t * t;
}

// плотность кольца радиуса r: обводка 2 пикселя и её размытая копия поверх
float ring(float dist, float r, float px) {
    float off = abs(dist - r) / px;
    float line = clamp(1.5 - off, 0.0, 1.0);
    float glow = 2.0 / (SIGMA * 2.5066283) * exp(-off * off / (2.0 * SIGMA * SIGMA));
    return 1.0 - (1.0 - line) * (1.0 - glow);
}

void main() {
    float life = LIFE;
    float time = vertexColor.a * LIFE;
    float radius = RADIUS;
    vec4 color = vec4(vertexColor.rgb, 1.0);
    vec2 c = texCoord - 0.5;
    float dist = length(c);
    // сколько координат квада приходится на пиксель экрана
    float px = max(fwidth(dist), 1e-6);

    float fadeOut = smoothstep(life - FADE, life, time);
    float appear = clamp(time / APPEAR, 0.0, 1.0);

    float r = radius * mix(0.55, 1.0, easeOutBack(appear)) * mix(1.0, 0.85, fadeOut);
    float a = ring(dist, r, px) * clamp(time / 0.15, 0.0, 1.0);

    // волна: та же линия, расходится наружу и гаснет
    float rippleTime = time - RIPPLE_DELAY;
    if (rippleTime >= 0.0) {
        float rt = mod(rippleTime, RIPPLE_PERIOD) / RIPPLE_TIME;
        if (rt < 1.0) {
            float rr = radius * mix(1.0, RIPPLE_SCALE, easeOutCubic(rt));
            float ra = ring(dist, rr, px) * (1.0 - rt) * (1.0 - rt) * 0.6;
            a = 1.0 - (1.0 - a) * (1.0 - ra);
        }
    }

    a *= 1.0 - fadeOut;
    fragColor = vec4(color.rgb, a);
}
