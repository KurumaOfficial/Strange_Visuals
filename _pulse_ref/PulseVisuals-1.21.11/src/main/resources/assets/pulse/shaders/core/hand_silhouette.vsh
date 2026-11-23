#version 150

// Vertex shader for hand-silhouette shader pass. Vertex format =
// POSITION_COLOR_TEXTURE_OVERLAY_LIGHT_NORMAL (matches MC item rendering).
// Forwards UV0 (item texture) and Color to fragment for masking + tinting.

in vec3 Position;
in vec4 Color;
in vec2 UV0;
in ivec2 UV1;
in ivec2 UV2;
in vec3 Normal;

layout(std140) uniform DynamicTransforms {
    mat4 ModelViewMat;
    vec4 ColorModulator;
    vec3 ModelOffset;
    mat4 TextureMat;
};

layout(std140) uniform Projection {
    mat4 ProjMat;
};

out vec4 vertexColor;
out vec2 texCoord0;
out vec2 lightCoord;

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
