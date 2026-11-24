#version 330

layout(std140) uniform Globals {
    ivec3 CameraBlockPos;
    vec3 CameraOffset;
    vec2 ScreenSize;
    float GlintAlpha;
    float GameTime;
    int MenuBlurRadius;
    int UseRgss;
};

layout(std140) uniform DynamicTransforms {
    mat4 ModelViewMat;
    vec4 ColorModulator;
    vec3 ModelOffset;
    mat4 TextureMat;
};

layout(std140) uniform Projection {
    mat4 ProjMat;
};

// A line widened in screen space past its width by a halo of a few pixels on each side.
in vec3 Position;
in vec4 Color;
in vec3 Normal;
in float LineWidth;

out vec4 vertexColor;
noperspective out float sideDistance;
flat out float coreHalfWidth;

const float HALO_PX = 6.0;
// Pulled a hair towards the eye, as vanilla's lines are, so they win over the faces they lie on.
const mat4 TOWARDS_EYE = mat4(
    1.0 - 1.0 / 256.0, 0.0, 0.0, 0.0,
    0.0, 1.0 - 1.0 / 256.0, 0.0, 0.0,
    0.0, 0.0, 1.0 - 1.0 / 256.0, 0.0,
    0.0, 0.0, 0.0, 1.0);

void main() {
    vec4 start = ProjMat * TOWARDS_EYE * ModelViewMat * vec4(Position, 1.0);
    vec4 along = ProjMat * TOWARDS_EYE * ModelViewMat * vec4(Position + Normal, 1.0);
    vec3 startNdc = start.xyz / start.w;
    vec3 alongNdc = along.xyz / along.w;
    vec2 direction = normalize((alongNdc.xy - startNdc.xy) * ScreenSize);
    coreHalfWidth = max(LineWidth * 0.5, 0.5);
    float reach = coreHalfWidth + HALO_PX + 1.0;
    vec2 offset = vec2(-direction.y, direction.x) * (2.0 * reach) / ScreenSize;
    float side = (gl_VertexID % 2 == 0) ? 1.0 : -1.0;
    gl_Position = vec4((startNdc + vec3(offset * side, 0.0)) * start.w, start.w);
    sideDistance = reach * side;
    vertexColor = Color;
}
