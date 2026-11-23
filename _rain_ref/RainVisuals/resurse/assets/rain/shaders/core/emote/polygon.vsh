#version 150

in vec4 Position;
in vec2 UV0;
in vec4 Color;

#include<matrices>

out vec2 TexCoord;
out vec4 FragColor;
out vec2 FragPos;

void main() {
    TexCoord = UV0;
    FragColor = Color;
    FragPos = Position.xy;
    gl_Position = projMat * ModelViewMat * Position;
}
