#version 330
#extension GL_ARB_separate_shader_objects : require

// Hit-range ground circle — FILL pass. Adapted for Mojang's RenderPipeline in 1.21.11
// (ported from the old raw-GL fragment/hit_range.fsh). Shares core/block_overlay.vsh.
// Convention (encoded by Java side, same as pulse's player_ping_ring):
//   vertexColor.rgb = circle colour
//   vertexColor.a   = fillAlpha (flat alpha of the inner disc; 0 => nothing)
//   texCoord.xy     = quad-local UV (0..1), circle inscribed in the quad

layout(location = 0) in vec4 vertexColor;
layout(location = 1) in vec2 texCoord;
layout(location = 0) out vec4 fragColor;

void main() {
    // Map UV (0..1) to centered coords (-1..1); circle is inscribed in the quad.
    vec2 c = (texCoord - 0.5) * 2.0;
    float dist = length(c);
    if (dist > 1.0) discard;

    float fillAlpha = vertexColor.a;

    // Screen-space derivative of dist => constant-width AA in pixels.
    float aa = max(fwidth(dist), 1e-6);

    // Flat fill across the whole disc, anti-aliased only at the very edge.
    float fillMask = 1.0 - smoothstep(1.0 - aa, 1.0, dist);
    float a = fillAlpha * fillMask;

    if (a <= 0.001) discard;
    fragColor = vec4(vertexColor.rgb, a);
}
