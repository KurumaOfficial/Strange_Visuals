#version 330
#extension GL_ARB_separate_shader_objects : require

#include <minecraft:fog.glsl>
#include <minecraft:dynamictransforms.glsl>
#include <minecraft:projection.glsl>

// Custom Enchant: блеск зачарований (CustomEnchantModule, GlintPipeline). Геометрия — ванильного
// слоя блеска, но ванильная развёртка текстуры блеска не нужна: узоры свои, им отдаются две
// координаты. 1.21.11: униформы — блок PulseGlint (раскладка — в enchant_glint.fsh), туман и
// матрицы — ванильные блоки, как у core/glint. 26.3: тот же шейдер рисует и второй вывод по буферу
// предмета (формат ENTITY / ENTITY_GLINT_SPECIAL) — из него берутся только Position и UV0 (UV3).

layout(std140) uniform PulseGlint {
    vec4 GlintColorA;
    vec4 GlintColorB;
    vec4 GlintParams;
    vec4 GlintBase;
};

layout(location = 0) in vec3 Position;
#ifdef GLINT_SPECIAL
// 26.3: «special»-блеск (компас, часы...) несёт координаты наклейки в UV3 — в 1.21.11 они приходили в UV0 слоя блеска
layout(location = 1) in vec2 UV3;
#else
layout(location = 1) in vec2 UV0;
#endif

layout(location = 0) out float sphericalVertexDistance;
layout(location = 1) out float cylindricalVertexDistance;
layout(location = 2) out vec2 texelCoord;
layout(location = 3) out vec2 baseCoord;

void main() {
    gl_Position = ProjMat * ModelViewMat * vec4(Position, 1.0);

    sphericalVertexDistance = fog_spherical_distance(Position);
    cylindricalVertexDistance = fog_cylindrical_distance(Position);
    // Тексели текстуры под блеском: по ним «Змейка» и «Пиксели» встают в сетку предмета
#ifdef GLINT_SPECIAL
    texelCoord = UV3 * GlintBase.xy;
#else
    texelCoord = UV0 * GlintBase.xy;
#endif
    // Единицы узоров с учётом масштаба: без него предмет 16×16 — четыре единицы
    baseCoord = texelCoord * GlintBase.z;
}
