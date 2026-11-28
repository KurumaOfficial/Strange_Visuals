#version 150

// Общий фрагментный шейдер заливки и линий WorldShapes — как ванильный position_color.fsh.

in vec4 vertexColor;

out vec4 fragColor;

void main() {
    // полностью прозрачный фрагмент выбрасывается целиком, не трогая и глубину
    if (vertexColor.a == 0.0) {
        discard;
    }
    fragColor = vertexColor;
}
