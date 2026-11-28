#version 330

// Kuruma style 7 rect: one quad per box of the style 7 style (see dev.kuruma.render.Style7RectElement).
// Every float reaches the shader unrounded:
//   Position   x, y on the screen; z the box's width
//   LineWidth  the box's height
//   UV0        the vertex's place in the box, 0 to 1 from its top-left corner (style 7's fragCoord)
//   Color      the first colour: the fill, or the top-left of a gradient
//   UV1        the second colour's bits (border, top-right of a gradient) or, for a texture, the
//              opacity's bits
//   UV2        the corner radius's bits
//   Normal.x   the kind in 127ths: 0 plain, 1 blurred, 2 textured, 3 a shadow; plus 4 for a border;
//              plus 8 for a gradient to the second colour across, 16 for a gradient falling to black,
//              24 for a gradient down to the second colour;
//              plus 32 for style 7's HUD mix of the blur (0.9), 64 for a full mix (1), 96 for glass:
//              the mix is the second colour's bits as a float and the colour a radial gradient from
//              white to the first colour (style 7's start screen buttons). A shadow's spread is the
//              second colour's bits as a float
//   Normal.y   the corners that take the radius in 127ths: 1 top-left, 2 top-right, 4 bottom-right,
//              8 bottom-left; plus 16 when the others take a second radius, the second colour's bits;
//              plus 32 for a pointer under the bottom edge, its width (low half) and height (high half)
//              in 128ths of a unit as the second colour's bits, the box's height taking it in
//   Normal.z   the border width in 127ths of 12.7 units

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

out vec2 rectLocal;
out vec2 rectScreen;
flat out vec2 rectSize;
flat out vec4 rectRadius;
flat out vec4 rectFirst;
flat out vec4 rectSecond;
flat out float rectSecondFloat;
flat out float rectBorderWidth;
flat out float rectMix;
flat out int rectKind;
flat out int rectBorder;
flat out int rectGradient;
flat out vec2 rectPointer;

uint bitsOf(ivec2 shorts) {
    return uint(shorts.x & 0xFFFF) | uint(shorts.y & 0xFFFF) << 16;
}

void main() {
    gl_Position = ProjMat * ModelViewMat * vec4(Position.xy, 0.0, 1.0);
    rectScreen = gl_Position.xy / gl_Position.w * 0.5 + 0.5;
    rectLocal = UV0;
    rectSize = vec2(Position.z, LineWidth);
    float radius = uintBitsToFloat(bitsOf(UV2));
    int corners = int(round(Normal.y * 127.0));
    uint second = bitsOf(UV1);
    float other = (corners & 16) != 0 ? uintBitsToFloat(second) : 0.0;
    // Style 7's corner order: x the top-left, y the bottom-left, z the top-right, w the bottom-right.
    rectRadius = vec4((corners & 1) != 0 ? radius : other, (corners & 8) != 0 ? radius : other,
        (corners & 2) != 0 ? radius : other, (corners & 4) != 0 ? radius : other);
    rectFirst = Color;
    rectSecond = vec4(float((second >> 16) & 0xFFu), float((second >> 8) & 0xFFu), float(second & 0xFFu),
        float(second >> 24)) / 255.0;
    rectSecondFloat = uintBitsToFloat(second);
    int flags = int(round(Normal.x * 127.0));
    rectKind = flags & 3;
    rectBorder = (flags & 4) != 0 ? 1 : 0;
    rectGradient = (flags & 24) == 24 ? 4 : (flags & 8) != 0 ? 1 : (flags & 16) != 0 ? 2 : 0;
    int mixKind = (flags >> 5) & 3;
    rectMix = mixKind == 1 ? 0.9 : mixKind == 2 ? 1.0 : mixKind == 3 || rectKind == 3 ? rectSecondFloat : 0.95;
    if (mixKind == 3) {
        rectGradient = 3;
    }
    rectBorderWidth = round(Normal.z * 127.0) * 0.1;
    rectPointer = (corners & 32) != 0 ? vec2(float(second & 0xFFFFu), float(second >> 16)) / 128.0 : vec2(0.0);
}
