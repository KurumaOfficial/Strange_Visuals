#version 330

// Kuruma style 4 text: glyph quads of the distance-field atlas (see dev.kuruma.render.Style4Look).
//   UV0        atlas coordinates
//   Color      the text colour, divided out of its bytes as the reference divides its colours
//   UV1        the vertex's place in the glyph box: across always 0 (as the reference's
//              shader reads it), down 0 or 16384
//   UV2        the edge smoothing, the bits of a float in two shorts
//   Normal.x   full to shade white text towards the glyph's foot
//   LineWidth  the opacity the colour's alpha is multiplied by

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

out vec2 TexCoord;
out vec2 LocalCoord;
flat out vec4 TextColor;
flat out float Smoothness;
flat out int UseGradient;

void main() {
    gl_Position = ProjMat * ModelViewMat * vec4(Position, 1.0);
    TexCoord = UV0;
    LocalCoord = vec2(UV1) / 16384.0;
    uvec4 bytes = uvec4(round(Color * 255.0));
    vec4 color = vec4(bytes) / 255.0;
    TextColor = vec4(color.rgb, color.a * LineWidth);
    Smoothness = uintBitsToFloat(uint(UV2.x & 0xFFFF) | uint(UV2.y & 0xFFFF) << 16);
    UseGradient = Normal.x > 0.5 ? 1 : 0;
}
