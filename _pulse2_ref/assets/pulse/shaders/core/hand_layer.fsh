#version 330
#extension GL_ARB_separate_shader_objects : require

// 1.21.11: проход на весь экран пайплайном с vanilla core/screenquad (texCoord 0..1 снизу вверх —
// переворот строк 1.21.4 не нужен).

// Слой руки из правки HUD кладётся в кадр. Цвет в слое уже умножен на альфу —
// смешивание ONE / ONE_MINUS_SRC_ALPHA даёт ровно то, что дали бы сами вершины.

layout(location = 0) in vec2 texCoord;
layout(location = 0) out vec4 fragColor;

uniform sampler2D layer;

void main() {
    vec4 color = texture(layer, texCoord);
    if (color.a < 0.002) {
        discard;
    }
    fragColor = color;
}
