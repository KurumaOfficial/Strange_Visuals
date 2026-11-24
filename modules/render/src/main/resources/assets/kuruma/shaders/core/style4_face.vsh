#version 330

// Kuruma style 4 face: the reference's "texture" shader as its target HUD draws a face - the quad
// exactly the box, its normalised position and texture coordinates interpolated from the corners
// as there. The vertices are the shape format's (see dev.kuruma.render.ShapeFormat), the quad
// sent without a margin:
//   UV0        position relative to the box centre, GUI units (so the corners are exactly 0 or 1)
//   UV1        half extents in 1/8 GUI unit
//   UV2        corner radii in 1/2 GUI unit, 7 bits each
//   Color      the colour of the corner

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

out vec2 FragCoord;
out vec2 TexCoord;
out vec4 FragColor;
flat out vec2 Size;
flat out vec4 Radius;

void main() {
    gl_Position = ProjMat * ModelViewMat * vec4(Position, 1.0);
    Size = vec2(UV1) * 0.125 * 2.0;
    // The reference's corner order: top-left, bottom-left, bottom-right, top-right.
    vec4 radii = vec4(UV2.x & 127, (UV2.x >> 7) & 127, UV2.y & 127, (UV2.y >> 7) & 127) * 0.5;
    Radius = radii.xwzy;
    FragCoord = vec2(UV0.x > 0.0 ? 1.0 : 0.0, UV0.y > 0.0 ? 1.0 : 0.0);
    // The bare face of a 64 by 64 skin: 0.125 to 0.25 both ways.
    TexCoord = vec2(0.125) + FragCoord * 0.125;
    FragColor = Color;
}
