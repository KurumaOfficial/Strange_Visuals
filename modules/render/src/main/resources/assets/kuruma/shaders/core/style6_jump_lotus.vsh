#version 330

// jump_lotus: uniforms in a block written by ModelForms; the code below is unchanged.


layout(std140) uniform DynamicTransforms {
    mat4 ModelViewMat;
    vec4 ColorModulator;
    vec3 ModelOffset;
    mat4 TextureMat;
};
layout(std140) uniform Projection {
    mat4 ProjMat;
};

layout(std140) uniform LotusParams {
    mat4 WorldMat;
    int part;
    float progress;  // 0..1 — доля жизни цветка
    float time;      // секунды с прыжка — мерцание и бег пыльцы
    float seed;      // 0..1, своё на каждый прыжок
    vec4 color;      // rgb + прозрачность из пикера
};

// Jump Circles «Лотос»: геометрия уже в координатах от камеры в осях
// мира (JumpLotus), WorldMat только поворачивает её видом. Камера в нуле, поэтому
// направление на камеру — просто -worldPos.

in vec3 Position;
in vec2 UV0;
in vec3 Normal;


out vec2 texCoord;
out vec3 worldPos;
out vec3 worldNormal;

void main() {
    gl_Position = ProjMat * ModelViewMat * WorldMat * vec4(Position, 1.0);
    texCoord = UV0;
    worldPos = Position;
    worldNormal = Normal;
}
