#version 330

// Style 6's progress ring: one quad, every parameter carried by the vertex
// (dev.kuruma.render.Style6Ring writes them):
//   Position.z the track's red, green and blue as one whole number, 0xRRGGBB (exact in a float);
//              the quad itself lies at depth 0
//   Color      the arc's red, green and blue; its alpha is the track's alpha
//   UV0        position relative to the ring's centre, GUI units
//   UV1        radius of the ring's middle line and its thickness, 1/64 GUI unit
//   UV2        progress and flash, 0..32767 for 0..1
//   LineWidth  time and opacity as one whole number: time in 1/1024 s (repeating every 20 pi s,
//              where both waves of the level repeat) times 256, plus the opacity in 255ths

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

out vec2 ringLocal;
flat out vec4 ringArc;
flat out vec4 ringTrack;
flat out vec2 ringSize;
flat out vec2 ringAmount;
flat out float ringTime;
flat out float ringOpacity;

void main() {
    gl_Position = ProjMat * ModelViewMat * vec4(Position.xy, 0.0, 1.0);
    ringLocal = UV0;
    uint track = uint(Position.z);
    ringTrack = vec4(float((track >> 16) & 255u), float((track >> 8) & 255u), float(track & 255u), 0.0) / 255.0;
    ringTrack.a = Color.a;
    ringArc = vec4(Color.rgb, 1.0);
    ringSize = vec2(UV1) / 64.0;
    ringAmount = vec2(UV2) / 32767.0;
    uint bits = uint(LineWidth);
    ringTime = float(bits >> 8) / 1024.0;
    ringOpacity = float(bits & 255u) / 255.0;
}
