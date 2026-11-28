#version 330
#extension GL_ARB_separate_shader_objects : require

// Hand silhouette MASK — used to capture the first-person hand/item shape into a
// side framebuffer (alpha = 1 inside the item). The outline post-process then reads
// this alpha as the silhouette mask. Sampler0 = item atlas; its alpha is the shape.

layout(location = 0) in vec4 vertexColor;
layout(location = 1) in vec2 texCoord0;
layout(location = 2) in vec2 lightCoord;

uniform sampler2D Sampler0;

layout(location = 0) out vec4 fragColor;

void main() {
    float a = texture(Sampler0, texCoord0).a;
    if (a < 0.1) discard;
    fragColor = vec4(1.0, 1.0, 1.0, 1.0);
}
