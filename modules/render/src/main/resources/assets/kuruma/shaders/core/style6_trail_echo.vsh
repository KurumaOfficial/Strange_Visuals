#version 330

// trail_echo: uniforms in a block written by ModelForms; the code below is unchanged.


layout(std140) uniform DynamicTransforms {
    mat4 ModelViewMat;
    vec4 ColorModulator;
    vec3 ModelOffset;
    mat4 TextureMat;
};
layout(std140) uniform Projection {
    mat4 ProjMat;
};

layout(std140) uniform EchoParams {
    mat4 WorldMat;
    vec4 color;      // rgb + прозрачность из пикера
    float progress;  // 0..1 — доля жизни копии
    float time;      // секунды с появления
    float skinMix;   // 0 — чистый цвет, 1 — скин проступает полностью
    float height;    // высота модели в блоках
};

// Trails «Эхо»: вершины снимка модели игрока лежат в координатах от ног
// (оси мира, блоки). WorldMat переносит их к камере и поворачивает видом.

in vec3 Position;
in vec2 UV0;
in vec2 FaceUV;   // 0..1 внутри грани кубоида — по нему светятся рёбра


out vec2 texCoord;
out vec2 faceUV;
out vec3 localPos;
out vec3 viewPos;

void main() {
    vec4 view = ModelViewMat * WorldMat * vec4(Position, 1.0);
    gl_Position = ProjMat * view;
    texCoord = UV0;
    faceUV = FaceUV;
    localPos = Position;
    viewPos = view.xyz;
}
