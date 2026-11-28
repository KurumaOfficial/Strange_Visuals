#version 330
#extension GL_ARB_separate_shader_objects : require

// 1.21.11: рисуется пайплайном через VertexBatch; юниформы 1.21.4 собраны в блок WeatherBolt
// (пишет WeatherRenderer), ProjMat/ModelViewMat — ванильные Projection/DynamicTransforms.

layout(std140) uniform WeatherBolt {
    mat4 ViewProj;
    vec3 BoltColor;
};

// Weather, молния: лента из четырёхугольников, повёрнутых к камере. Position — точка мира
// относительно камеры, UV0.x — яркость (ядро 0..1, ореол 2..3), UV0.y — поперёк ленты −1..1.

layout(location = 0) in vec3 Position;
layout(location = 1) in vec2 UV0;


layout(location = 0) out vec2 bolt;

void main() {
    gl_Position = ViewProj * vec4(Position, 1.0);
    bolt = UV0;
}
