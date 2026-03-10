#version 150

/**
 * Round Rectangle Vertex Shader
 * Port of original round.vsh from Holo_Visuals.
 *
 * Placed in minecraft namespace for automatic loading in 1.21.4.
 *
 * @author Padej_ (original), Kuruma (port)
 * @since 4.0.0
 */

#moj_import <minecraft:common.glsl>

in vec3 Position;
in vec4 Color;

uniform mat4 ModelViewMat;
uniform mat4 ProjMat;

out vec2 FragCoord;
out vec4 FragColor;

void main() {
    FragCoord = rvertexcoord(gl_VertexID);
    FragColor = Color;

    gl_Position = ProjMat * ModelViewMat * vec4(Position, 1.0);
}
