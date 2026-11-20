#version 330

// Kuruma System text: glyph quads of a font atlas (see dev.kuruma.render.SystemText).
//   UV0        atlas coordinates
//   Color      the text colour, exactly
//   UV1        the vertex's place in the glyph's box of the reference font, in 1/16384
//   UV2.x      1 to shade white text from dark at the glyph's foot, 0 for a flat colour
//   LineWidth  the text's opacity

layout(std140) uniform DynamicTransforms {
    mat4 ModelViewMat;
    vec4 ColorModulator;
    vec3 ModelOffset;
    mat4 TextureMat;
};
layout(std140) uniform Projection {
    mat4 ProjMat;
};

in vec3 Position;
in vec4 Color;
in vec2 UV0;
in ivec2 UV1;
in ivec2 UV2;
in vec3 Normal;
in float LineWidth;

out vec2 atlasCoord;
out vec2 glyphCoord;
flat out vec4 textColor;
flat out int shaded;
flat out float opacity;

void main() {
    gl_Position = ProjMat * ModelViewMat * vec4(Position, 1.0);
    atlasCoord = UV0;
    glyphCoord = vec2(UV1) / 16384.0;
    textColor = Color;
    shaded = UV2.x;
    opacity = LineWidth;
}
