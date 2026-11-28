#version 150

// Шахматка прозрачности под дорожкой альфы в колорпикере.
//
// В макете это картинка-плитка под градиентом; здесь клетка считается прямо во фрагменте,
// поэтому она не мылится при любом размере и режется по скруглению дорожки.

uniform vec2 location;
uniform vec2 rectSize;
uniform float radius;
/** Сторона клетки в пикселях кадра. */
uniform float cell;
uniform vec4 colorA;
uniform vec4 colorB;

out vec4 fragColor;

float roundedSDF(vec2 p, vec2 halfSize, float r) {
    vec2 q = abs(p) - halfSize + r;
    return min(max(q.x, q.y), 0.0) + length(max(q, 0.0)) - r;
}

void main() {
    vec2 pos = gl_FragCoord.xy - location;
    vec2 halfSize = rectSize * 0.5;

    float dist = roundedSDF(pos - halfSize, halfSize, radius);
    float inside = 1.0 - smoothstep(-1.0, 1.0, dist);
    if (inside <= 0.0) discard;

    vec2 index = floor(pos / max(cell, 1.0));
    float odd = mod(index.x + index.y, 2.0);
    vec4 color = mix(colorA, colorB, odd);

    fragColor = vec4(color.rgb, color.a * inside);
}
