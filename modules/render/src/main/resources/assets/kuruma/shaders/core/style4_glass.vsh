#version 330

// Kuruma style 4 liquid glass: a style 4 panel drawn as the reference's "liquidglass" shader draws
// it in its LiquidGlass theme. The vertices are a style 4 panel's (see style4_rect.vsh and
// dev.kuruma.render.Style4RectElement): UV0 the panel-local position (the quad reaching 6 past the
// panel, the reference's offset), Color the corner radius's bits, UV1 and UV2 the width's and
// height's bits, LineWidth the opacity, Normal.x which set of values the glass takes. As there, the scene coordinate is the clip position mapped
// to 0..1 at each corner.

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
flat out vec2 Size;
flat out float CornerRadius;
flat out float GlobalAlpha;
flat out int Block;

float shortsToFloat(ivec2 halves) {
    return uintBitsToFloat(uint(halves.x & 0xFFFF) | uint(halves.y & 0xFFFF) << 16);
}

void main() {
    gl_Position = ProjMat * ModelViewMat * vec4(Position, 1.0);
    FragCoord = UV0;
    TexCoord = gl_Position.xy * 0.5 + 0.5;
    Size = vec2(shortsToFloat(UV1), shortsToFloat(UV2));
    uvec4 bytes = uvec4(round(Color * 255.0));
    CornerRadius = uintBitsToFloat(bytes.r | bytes.g << 8 | bytes.b << 16 | bytes.a << 24);
    GlobalAlpha = LineWidth;
    // The values to read: the panels' (texel 54) or, with Normal.x set, the bind veil's (texel 64).
    Block = Normal.x > 0.5 ? 64 : 54;
}
