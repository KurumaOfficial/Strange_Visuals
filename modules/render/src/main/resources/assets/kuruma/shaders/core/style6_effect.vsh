#version 330

// Style 6's panel effects (the alpha track's checkerboard and the card's running shine): one quad,
// every parameter carried by the vertex (dev.kuruma.render.Style6Effects writes them):
//   Position.z the second colour's red, green and blue as one whole number, 0xRRGGBB (exact in a
//              float); the quad itself lies at depth 0
//   Color      the first or only colour, with its alpha
//   UV0        position relative to the box's top left corner, GUI units
//   UV1        the box's width and height, 1/64 GUI unit
//   UV2        the corner radius and the second size (the cell or the border's thickness), 1/64 GUI unit
//   Normal     three fractions in 1/127 (the shine's stops)
//   LineWidth  one more number: the second colour's alpha in 255ths, or the shine's shift in GUI units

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

out vec2 fxLocal;
flat out vec4 fxColor;
flat out vec3 fxSecond;
flat out vec2 fxSize;
flat out vec2 fxParams;
flat out vec3 fxStops;
flat out float fxExtra;

void main() {
    gl_Position = ProjMat * ModelViewMat * vec4(Position.xy, 0.0, 1.0);
    fxLocal = UV0;
    fxColor = Color;
    uint second = uint(Position.z);
    fxSecond = vec3(float((second >> 16) & 255u), float((second >> 8) & 255u), float(second & 255u)) / 255.0;
    fxSize = vec2(UV1) / 64.0;
    fxParams = vec2(UV2) / 64.0;
    fxStops = Normal;
    fxExtra = LineWidth;
}
