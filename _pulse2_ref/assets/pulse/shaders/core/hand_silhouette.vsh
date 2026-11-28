#version 330
#extension GL_ARB_separate_shader_objects : require

// Vertex shader for hand-silhouette shader pass. Vertex format =
// POSITION_COLOR_TEXTURE_OVERLAY_LIGHT_NORMAL (matches MC item rendering).
// Forwards UV0 (item texture) and Color to fragment for masking + tinting.
// 26.3: Projection/DynamicTransforms come from the vanilla includes (the inline 1.21.11 copy of
// DynamicTransforms had the old member order and would read garbage).

#include <minecraft:dynamictransforms.glsl>
#include <minecraft:projection.glsl>

layout(location = 0) in vec3 Position;
layout(location = 1) in vec4 Color;
layout(location = 2) in vec2 UV0;
layout(location = 3) in ivec2 UV1;
layout(location = 4) in ivec2 UV2;
layout(location = 5) in vec3 Normal;

layout(location = 0) out vec4 vertexColor;
layout(location = 1) out vec2 texCoord0;
layout(location = 2) out vec2 lightCoord;

void main() {
    gl_Position = ProjMat * ModelViewMat * vec4(Position, 1.0);
    // tints encode user baseColor (rgb), alpha is full opaque (0xFF). Time animation
    // travels via UV2 (light coord) — HeldItemRendererMixin packs a 16-bit time value
    // into the light parameter of state.render, giving smooth animation (vs. 8-bit if
    // we used vertex Color.alpha which had only 256 discrete steps).
    vertexColor = Color;
    texCoord0 = UV0;
    lightCoord = vec2(UV2);
}
