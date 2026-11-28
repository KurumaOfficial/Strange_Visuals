#version 330

// Kuruma wheel: one quad per ring sector, ring or disc, every parameter carried by the vertex.
// Encoding (see dev.kuruma.render.WheelElement):
//   UV0        position relative to the centre in outer radii, turned so the piece points along +x
//   UV1.x      inner radius as a fraction of the outer one, in 1/32767
//   UV1.y      kind: 0 sector, 1 whole ring, 2 disc
//   LineWidth  half of the sector's angle left open, radians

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
in float LineWidth;

out vec4 wheelColor;
out vec2 wheelLocal;
flat out float wheelInner;
flat out int wheelKind;
flat out float wheelOpen;

void main() {
    gl_Position = ProjMat * ModelViewMat * vec4(Position, 1.0);
    wheelColor = Color;
    wheelLocal = UV0;
    wheelInner = float(UV1.x) / 32767.0;
    wheelKind = UV1.y;
    wheelOpen = LineWidth;
}
