#version 150

// Затемнение обучения: весь экран уходит под цвет dimColor, а подсвеченный элемент остаётся
// виден сквозь скруглённый вырез. По краю выреза — тонкое кольцо и мягкое свечение цвета темы,
// оно слегка дышит (pulse). Без выреза (hole = 0) это просто ровное затемнение.
//
// Приветственное окно добавляет к затемнению сияние (aura): два медленно плывущих пятна цвета
// темы за карточкой. Градиенты широкие, поэтому альфа дизерится — иначе на тёмном видны ступени.

uniform vec2 screenSize;
uniform vec2 location;   // левый нижний угол выреза в пикселях кадра
uniform vec2 rectSize;   // размер выреза
uniform float radius;
uniform vec4 dimColor;
uniform vec4 glowColor;
uniform float hole;      // 0 — выреза нет, 1 — вырез открыт полностью
uniform float pulse;     // 0..1 — фаза дыхания свечения
uniform float aura;      // 0..1 — сила сияния приветствия
uniform float time;      // секунды
uniform float beacon;    // 0..1 — волны от выреза для мелкого элемента
uniform float beaconReach; // как далеко уходит волна, в пикселях кадра

out vec4 fragColor;

float roundSDF(vec2 p, vec2 halfSize, float r) {
    vec2 q = abs(p) - halfSize + r;
    return min(max(q.x, q.y), 0.0) + length(max(q, 0.0)) - r;
}

float dither(vec2 p) {
    return fract(sin(dot(p, vec2(12.9898, 78.233))) * 43758.5453) - 0.5;
}

void main() {
    vec2 halfSize = rectSize * 0.5;
    vec2 p = gl_FragCoord.xy - location - halfSize;
    float r = min(radius, min(halfSize.x, halfSize.y));
    float dist = roundSDF(p, halfSize, r);

    // затемнение: внутри выреза его нет
    float outside = smoothstep(-0.75, 0.75, dist);
    float dimAlpha = dimColor.a * mix(1.0, outside, hole);

    // кольцо по краю и свечение наружу
    float ring = 1.0 - smoothstep(0.0, 1.25, abs(dist - 0.75));
    float spread = 16.0 + 8.0 * pulse;
    float halo = outside * exp(-max(dist, 0.0) / spread);
    float glowAlpha = glowColor.a * hole * clamp(ring * 0.85 + halo * (0.22 + 0.14 * pulse), 0.0, 1.0);

    // маяк: от выреза расходятся две волны — мелкий элемент видно сразу
    if (beacon > 0.001) {
        float waves = 0.0;
        for (int i = 0; i < 2; i++) {
            float phase = fract(time * 0.6 + float(i) * 0.5);
            float crest = 1.0 - smoothstep(0.0, 1.5 + 2.5 * phase, abs(dist - phase * beaconReach));
            waves += crest * (1.0 - phase) * (1.0 - phase);
        }
        float bloom = exp(-max(dist, 0.0) / (beaconReach * 0.6));
        glowAlpha = clamp(glowAlpha + glowColor.a * hole * beacon * outside * (waves * 0.75 + bloom * 0.18), 0.0, 1.0);
    }

    // сияние приветствия
    if (aura > 0.001) {
        vec2 uv = gl_FragCoord.xy / screenSize;
        vec2 aspect = vec2(screenSize.x / screenSize.y, 1.0);
        vec2 first = (uv - vec2(0.5 + 0.20 * sin(time * 0.31), 0.58 + 0.10 * cos(time * 0.23))) * aspect;
        vec2 second = (uv - vec2(0.5 - 0.24 * cos(time * 0.19), 0.42 + 0.12 * sin(time * 0.27))) * aspect;
        float blobs = exp(-dot(first, first) * 5.0) * 0.50 + exp(-dot(second, second) * 7.0) * 0.36;
        glowAlpha = clamp(glowAlpha + glowColor.a * aura * blobs, 0.0, 1.0);
    }

    float alpha = glowAlpha + dimAlpha * (1.0 - glowAlpha);
    alpha += dither(gl_FragCoord.xy) / 255.0;
    if (alpha <= 0.0) discard;
    vec3 color = (glowColor.rgb * glowAlpha + dimColor.rgb * dimAlpha * (1.0 - glowAlpha)) / max(alpha, 0.0001);

    fragColor = vec4(color, clamp(alpha, 0.0, 1.0));
}
