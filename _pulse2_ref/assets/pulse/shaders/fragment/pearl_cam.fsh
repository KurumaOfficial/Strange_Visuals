#version 150

// Окно Pearl Cam: кадр второй камеры со скруглёнными углами. По краям — лёгкая виньетка, по
// контуру — тонкая линия обводки HUD. Если перл летит в пустоту или в лаву, линия краснеет и
// пульсирует, а от краёв внутрь идёт красный отсвет.
//
// Всё считается в пикселях экрана, поэтому скругление и линия чёткие на любом масштабе.

in vec2 texCoord;
out vec4 fragColor;

uniform sampler2D Source;
uniform vec2 rectSize;    // размер квада, px
uniform float radius;     // скругление, px
uniform float border;     // толщина линии контура, px
uniform float opacity;
uniform float danger;     // 0 — обычная точка, 1 — пустота или лава
uniform float time;
uniform float flipY;      // 1 — кадр в текстуре перевёрнут относительно квада
uniform vec4 color;       // обводка: цвет и плотность
uniform vec4 dangerColor;

const float EDGE = 0.75;

float roundedBox(vec2 p, vec2 halfSize, float r) {
    vec2 q = abs(p) - halfSize + r;
    return length(max(q, 0.0)) + min(max(q.x, q.y), 0.0) - r;
}

void main() {
    vec2 p = (texCoord - 0.5) * rectSize;
    float dist = roundedBox(p, rectSize * 0.5, radius);
    float mask = 1.0 - smoothstep(-EDGE, EDGE, dist);
    if (mask <= 0.0) discard;

    vec2 uv = vec2(texCoord.x, mix(texCoord.y, 1.0 - texCoord.y, flipY));
    vec3 image = texture(Source, uv).rgb;

    // виньетка
    float corner = length((texCoord - 0.5) * vec2(1.0, 0.82));
    image *= mix(1.0, 0.78, smoothstep(0.38, 0.76, corner));

    float beat = 0.5 + 0.5 * sin(time * 6.0);
    // красный отсвет от краёв внутрь
    float inner = smoothstep(-rectSize.y * 0.42, 0.0, dist);
    image = mix(image, dangerColor.rgb, danger * inner * (0.20 + 0.16 * beat));

    vec3 lineColor = mix(color.rgb, dangerColor.rgb, danger);
    float line = smoothstep(-border - EDGE, -border + EDGE, dist);
    float lineAlpha = mix(color.a, 0.70 + 0.30 * beat, danger);
    vec3 rgb = mix(image, lineColor, line * lineAlpha);

    fragColor = vec4(rgb, mask * opacity);
}
