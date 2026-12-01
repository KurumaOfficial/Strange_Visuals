#version 330

// The eighth style's full-screen triangle for the hand trail and outline passes (ADR-0218) and the main
// menu's shader background (ADR-0220): their fragment shaders read the screen position as `uv`, 0 to 1 over
// the visible screen.

out vec2 uv;

void main() {
    vec2 corner = vec2((gl_VertexID << 1) & 2, gl_VertexID & 2);
    uv = corner;
    gl_Position = vec4(corner * 2.0 - 1.0, 0.0, 1.0);
}
