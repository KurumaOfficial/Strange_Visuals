#version 330
#extension GL_ARB_separate_shader_objects : require

// Hit-range ground circle — OUTLINE pass. Adapted for Mojang's RenderPipeline in 1.21.11
// (ported from the old raw-GL fragment/hit_range.fsh). Shares core/block_overlay.vsh.
// Convention (encoded by Java side, same as pulse's player_ping_ring):
//   vertexColor.rgb = circle colour
//   vertexColor.a   = lineWidth normalised as lineWidthPx / 16.0 (decoded below)
//   texCoord.xy     = quad-local UV (0..1), circle inscribed in the quad

layout(location = 0) in vec4 vertexColor;
layout(location = 1) in vec2 texCoord;
layout(location = 0) out vec4 fragColor;

void main() {
    // Map UV (0..1) to centered coords (-1..1); circle is inscribed in the quad.
    vec2 c = (texCoord - 0.5) * 2.0;
    float dist = length(c);
    if (dist > 1.0) discard;

    // Decode line width (pixels) from the normalised alpha channel.
    float lineWidth = vertexColor.a * 16.0;

    // Screen-space derivative of dist => constant-width outline in pixels.
    float aa = max(fwidth(dist), 1e-6);

    // Crisp outline of constant pixel width hugging the edge.
    float edgePx = (1.0 - dist) / aa;            // distance from edge, in pixels
    float a = 1.0 - smoothstep(lineWidth, lineWidth + 1.0, edgePx);

    if (a <= 0.001) discard;
    fragColor = vec4(vertexColor.rgb, a);
}
