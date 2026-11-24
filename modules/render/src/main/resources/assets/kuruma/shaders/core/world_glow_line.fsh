#version 330

layout(std140) uniform DynamicTransforms {
    mat4 ModelViewMat;
    vec4 ColorModulator;
    vec3 ModelOffset;
    mat4 TextureMat;
};

// A solid core of the line's width with a quarter-strength halo falling off exponentially.
in vec4 vertexColor;
noperspective in float sideDistance;
flat in float coreHalfWidth;

out vec4 fragColor;

const float HALO_RADIUS = 5.0;
const float HALO_STRENGTH = 0.25;

void main() {
    vec4 color = vertexColor * ColorModulator;
    float distance = abs(sideDistance);
    float core = clamp(coreHalfWidth - distance + 0.5, 0.0, 1.0);
    float outside = max(distance - coreHalfWidth, 0.0);
    float halo = exp(-4.0 * outside / HALO_RADIUS) * HALO_STRENGTH * (1.0 - core);
    fragColor = vec4(color.rgb * (1.0 + halo * 0.1), color.a * clamp(core + halo, 0.0, 1.0));
}
