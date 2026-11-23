#version 330

// Kuruma shape: one quad per rounded box, every parameter carried by the vertex.
// The layout is decoded here once per vertex and handed to the fragment stage flat.
// Encoding (see dev.kuruma.render.ShapeFormat):
//   UV0        position relative to the box centre, GUI units
//   UV1        half extents in 1/8 GUI unit
//   UV2        corner radii in 1/2 GUI unit, 7 bits each: x = top-left | top-right << 7,
//              y = bottom-right | bottom-left << 7
//   Normal.x   edge softness in units of 8 (normalised byte)
//   Normal.y   edge profile in halves: 0 plain, 1 border band, 2 fill under a border band
//   Normal.z   Strange Legacy edge mode in quarters: 0 none, 1 inset fill, 2 inset border,
//              3 outer shadow (see ShapeFormat); -1 a drop glow fading over the stroke
//   LineWidth  stroke width; 0 fills the box
// Softness and stroke are GUI units in the plain profile and screen pixels in the border ones.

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

out vec4 shapeColor;
out vec2 shapeLocal;
flat out vec2 shapeHalfSize;
flat out vec4 shapeRadii;
flat out float shapeSoftness;
flat out float shapeStroke;
flat out int shapeProfile;
flat out int shapeMode;

void main() {
    gl_Position = ProjMat * ModelViewMat * vec4(Position, 1.0);
    shapeColor = Color;
    shapeLocal = UV0;
    shapeHalfSize = vec2(UV1) * 0.125;
    shapeRadii = vec4(UV2.x & 127, (UV2.x >> 7) & 127, UV2.y & 127, (UV2.y >> 7) & 127) * 0.5;
    shapeSoftness = max(Normal.x, 0.0) * 8.0;
    shapeStroke = LineWidth;
    shapeProfile = int(round(Normal.y * 2.0));
    shapeMode = int(round(Normal.z * 4.0));
}
