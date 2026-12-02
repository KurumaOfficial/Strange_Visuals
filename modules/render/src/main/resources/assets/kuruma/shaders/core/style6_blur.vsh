#version 330

// Style 6's blurred card backing: one quad of exactly the card's box, every parameter carried by the
// vertex (dev.kuruma.render.HudBlur writes them):
//   Position.z the layer's opacity, 0..1
//   Color      the tint (the reference's ui_blur tint; the cards use none, alpha 0)
//   UV0        position relative to the box's top left corner, GUI units
//   UV1        the box's width and height, 1/64 GUI unit
//   UV2        the screen's width and height, pixels
//   LineWidth  the corner radius, GUI units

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
in float LineWidth;

out vec2 fxLocal;
flat out vec4 fxTint;
flat out float fxOpacity;
flat out vec2 fxSize;
flat out vec2 fxScreen;
flat out float fxRadius;

void main() {
    gl_Position = ProjMat * ModelViewMat * vec4(Position.xy, 0.0, 1.0);
    fxLocal = UV0;
    fxTint = Color;
    fxOpacity = Position.z;
    fxSize = vec2(UV1) / 64.0;
    fxScreen = vec2(UV2);
    fxRadius = LineWidth;
}
