#version 330

layout(std140) uniform Fog {
    vec4 FogColor;
    float FogEnvironmentalStart;
    float FogEnvironmentalEnd;
    float FogRenderDistanceStart;
    float FogRenderDistanceEnd;
    float FogSkyEnd;
    float FogCloudsEnd;
};

float fog_spherical_distance(vec3 pos) {
    return length(pos);
}

float fog_cylindrical_distance(vec3 pos) {
    float distXZ = length(pos.xz);
    float distY = abs(pos.y);
    return max(distXZ, distY);
}

layout(std140) uniform DynamicTransforms {
    mat4 ModelViewMat;
    vec4 ColorModulator;
    vec3 ModelOffset;
    mat4 TextureMat;
};
layout(std140) uniform Projection {
    mat4 ProjMat;
};

// enchant_glint: the glint layer drawn with its own pattern and colours; uniforms in the GlintBlock block
// written by the render module (layout in the fragment shader). The code below is unchanged.

layout(std140) uniform GlintBlock {
    vec4 GlintColorA;
    vec4 GlintColorB;
    vec4 GlintParams;
    vec4 GlintBase;
};

in vec3 Position;
in vec2 UV0;

out float sphericalVertexDistance;
out float cylindricalVertexDistance;
out vec2 texelCoord;
out vec2 baseCoord;

void main() {
    gl_Position = ProjMat * ModelViewMat * vec4(Position, 1.0);

    sphericalVertexDistance = fog_spherical_distance(Position);
    cylindricalVertexDistance = fog_cylindrical_distance(Position);
    // Тексели текстуры под блеском: по ним «Змейка» и «Пиксели» встают в сетку предмета
    texelCoord = UV0 * GlintBase.xy;
    // Единицы узоров с учётом масштаба: без него предмет 16×16 — четыре единицы
    baseCoord = texelCoord * GlintBase.z;
}
