#version 150

in vec2 texCoord;
out vec4 fragColor;

uniform float time;   // секунды, монотонно растёт (скорость анимации уже учтена)
uniform vec4 color;   // базовый цвет метки (используется rgb)
uniform float alpha;  // общая непрозрачность 0..1 (появление/исчезание)

void main() {
    // UV (0..1) -> центрированные координаты (-1..1), круг вписан в квад
    vec2 c = (texCoord - 0.5) * 2.0;
    float dist = length(c);
    if (dist > 1.0) discard;

    // Мягкая пульсирующая заливка, ярче к центру
    float pulse = 0.8 + 0.2 * sin(time * 2.2);
    float fill = (1.0 - dist) * (1.0 - dist) * 0.32 * pulse;

    // Чёткое внешнее кольцо
    float ring = exp(-pow((dist - 0.9) / 0.025, 2.0));

    // Штриховое кольцо, медленно вращающееся внутри
    float ang = atan(c.y, c.x);
    float dashes = smoothstep(0.25, 0.85, 0.5 + 0.5 * cos(ang * 6.0 - time * 1.5));
    float dashRing = exp(-pow((dist - 0.66) / 0.02, 2.0)) * dashes * 0.55;

    // Смягчаем срез на границе квада
    float intensity = (fill + ring + dashRing) * smoothstep(1.0, 0.95, dist);

    float a = clamp(intensity, 0.0, 1.0) * alpha;
    fragColor = vec4(color.rgb, a);
}
