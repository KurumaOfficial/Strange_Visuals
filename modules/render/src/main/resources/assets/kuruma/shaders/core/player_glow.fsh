#version 150

// The player glow (ADR-0210): a soft halo from the mips of a coverage mask plus a bright rim on the
// mask itself. Restored from the reference strings with only the dropped closing brace put back
// (ADR-0208); the two plain uniforms are gathered into one std140 block with the same names and types
// and a comment added; nothing else changed. The mask holds only what the client has already
// depth-tested: see player_glow_mask.fsh.

in vec2 uv;
out vec4 outColor;
uniform sampler2D mask;
layout(std140) uniform PlayerGlow {
    vec3 tint;
    float strength;
};
float m(float lod) { vec4 c = textureLod(mask, uv, lod); return max(c.a * max(c.r, max(c.g, c.b)), 0.0); }
void main() {
    float rim = m(0.0);
    float glow = m(1.0) * 0.30 + m(2.0) * 0.28 + m(3.0) * 0.24 + m(4.0) * 0.22 + m(5.0) * 0.20 + m(6.0) * 0.16;
    vec3 col = tint * glow * 2.2 + mix(tint, vec3(1.0), 0.55) * rim * 0.9;
    outColor = vec4(col * strength, 1.0);
}
