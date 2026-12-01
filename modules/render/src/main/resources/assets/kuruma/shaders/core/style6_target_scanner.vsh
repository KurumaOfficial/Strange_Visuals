#version 330

layout(std140) uniform DynamicTransforms {
    mat4 ModelViewMat;
    vec4 ColorModulator;
    vec3 ModelOffset;
    mat4 TextureMat;
};
layout(std140) uniform Projection {
    mat4 ProjMat;
};

layout(std140) uniform ScannerParams {
    mat4 WorldMat;   // the world pose (the view's turn); the positions below are from the camera, in world axes
    vec4 ScanColor;  // rgb — colour, a — fade in and out
    vec4 Scan;       // x — height of the scanner plane from the camera, y, z — half width of the bright core and the halo, blocks; w — gain
    vec4 Sizes;      // unused
    vec4 Misc;       // x — pull towards the camera
};

// Target ESP scanner (ADR-0244): the target's model as a mesh for the band; Position is from the camera in
// world axes. The pull moves it a hair towards the camera: without it the band fights the model just drawn.
in vec3 Position;
in vec2 UV0;

out vec3 relPos;
out vec2 skinUv;

void main() {
    vec3 p = Position * Misc.x;
    relPos = p;
    skinUv = UV0;
    gl_Position = ProjMat * ModelViewMat * WorldMat * vec4(p, 1.0);
}
