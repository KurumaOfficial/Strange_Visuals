#version 330

// Kuruma style 4 panel: one quad per rounded panel of the style 4 style, every value it needs
// carried exactly by its vertices (see dev.kuruma.render.Style4RectElement):
//   UV0        the panel-local position, GUI units from the panel's top-left corner; the quad
//              reaches past the panel on every side so its shadow fits
//   Color      the corner radius, the bits of a float, one byte per channel; a swatch's colour
//   UV1, UV2   the panel's width and height, the bits of a float in two shorts each
//   Normal     the kind: x full for a light control, x negative for an outline, y for a corner
//              bracket, z for a colour swatch, z negative for a flat quad, else a panel
//   LineWidth  the panel's opacity
// The theme's colours and gradient come from the theme texture (Sampler0).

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
flat out vec2 Resolution;
flat out float CornerRadius;
flat out int Kind;
flat out float GlobalAlpha;
flat out vec4 SwatchColor;

float shortsToFloat(ivec2 halves) {
    return uintBitsToFloat(uint(halves.x & 0xFFFF) | uint(halves.y & 0xFFFF) << 16);
}

void main() {
    gl_Position = ProjMat * ModelViewMat * vec4(Position, 1.0);
    FragCoord = UV0;
    Resolution = vec2(shortsToFloat(UV1), shortsToFloat(UV2));
    uvec4 bytes = uvec4(round(Color * 255.0));
    CornerRadius = uintBitsToFloat(bytes.r | bytes.g << 8 | bytes.b << 16 | bytes.a << 24);
    Kind = Normal.x > 0.5 ? 1 : (Normal.x < -0.5 ? 5 : (Normal.y > 0.5 ? 2 : (Normal.z > 0.5 ? 3 : (Normal.z < -0.5 ? 4 : 0))));
    if (Kind == 3) {
        // A swatch's corners are always 4; its colour bytes stand where a radius would.
        CornerRadius = 4.0;
    }
    // The colour divided out of its bytes, as the reference divides its colours by 255, rather
    // than the attribute's own conversion, which may land a hair away.
    SwatchColor = vec4(bytes) / 255.0;
    GlobalAlpha = LineWidth;
}
