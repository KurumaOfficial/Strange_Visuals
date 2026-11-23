#version 330 core

layout(std140) uniform ScreenInfo {
    vec2 u_Size;
};

out vec2 v_TexCoord;
out vec2 v_OneTexel;

void main() {
    vec2 uv = vec2((gl_VertexID << 1) & 2, gl_VertexID & 2);
    gl_Position = vec4(uv * 2.0 - 1.0, 0.0, 1.0);

    v_TexCoord = uv;
    v_OneTexel = 1.0 / u_Size;
}
