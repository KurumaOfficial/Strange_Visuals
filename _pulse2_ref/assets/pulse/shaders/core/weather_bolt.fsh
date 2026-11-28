#version 330
#extension GL_ARB_separate_shader_objects : require

// 1.21.11: рисуется пайплайном через VertexBatch; юниформы 1.21.4 собраны в блок WeatherBolt
// (пишет WeatherRenderer), ProjMat/ModelViewMat — ванильные Projection/DynamicTransforms.

layout(std140) uniform WeatherBolt {
    mat4 ViewProj;
    vec3 BoltColor;
};

// Weather, молния: раскалённое белое ядро с цветным краем и широкий мягкий ореол. Складывается
// с кадром (ONE, ONE), рельеф и дома её закрывают — глубина мира в буфере есть.

layout(location = 0) in vec2 bolt;


layout(location = 0) out vec4 fragColor;

void main() {
    float v = bolt.y;
    vec3 col;
    if (bolt.x >= 2.0) {
        float b = bolt.x - 2.0;
        col = BoltColor * exp(-v * v * 3.5) * 0.34 * b;
    } else {
        float b = bolt.x;
        float core = exp(-v * v * 30.0);
        float body = exp(-v * v * 5.0);
        col = (mix(BoltColor, vec3(1.0), core) * body * 1.4 + vec3(core) * 1.2) * b;
    }
    fragColor = vec4(col, 1.0);
}
