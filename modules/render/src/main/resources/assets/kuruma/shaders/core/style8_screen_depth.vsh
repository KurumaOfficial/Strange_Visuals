#version 330

// The full-screen triangle of style8_screen.vsh, but at a depth strictly between the near and far plane (0.5 in clip
// space is 0.5 or 0.75 of the depth range, whichever way the range is set), for the hand outline pass that is tested
// against the culling depth (ADR-0390).

out vec2 uv;

void main() {
    vec2 corner = vec2((gl_VertexID << 1) & 2, gl_VertexID & 2);
    uv = corner;
    gl_Position = vec4(corner * 2.0 - 1.0, 0.5, 1.0);
}
