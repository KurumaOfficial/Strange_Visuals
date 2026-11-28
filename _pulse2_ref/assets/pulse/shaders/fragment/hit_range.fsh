#version 150

in vec2 texCoord;
out vec4 fragColor;

uniform vec4 color;       // circle color (rgb used)
uniform float fillAlpha;  // flat alpha of the inner fill (0 => outline only)
uniform float lineWidth;  // outline thickness in pixels

void main() {
    // Map UV (0..1) to centered coords (-1..1); circle is inscribed in the quad.
    vec2 c = (texCoord - 0.5) * 2.0;
    float dist = length(c);
    if (dist > 1.0) discard;

    // Screen-space derivative of dist => lets us keep widths constant in pixels.
    float aa = max(fwidth(dist), 1e-6);

    // Flat fill across the whole disc, anti-aliased only at the very edge.
    float fillMask = 1.0 - smoothstep(1.0 - aa, 1.0, dist);
    float fillA = fillAlpha * fillMask;

    // Crisp opaque outline of constant pixel width hugging the edge.
    float edgePx = (1.0 - dist) / aa;            // distance from edge, in pixels
    float ringA = 1.0 - smoothstep(lineWidth, lineWidth + 1.0, edgePx);

    // color.a — прозрачность из пикера: гасит и заливку, и обводку разом
    float a = max(fillA, ringA) * color.a;
    fragColor = vec4(color.rgb, a);
}
