#version 330

// Part of the eighth style's hand outline culling (ADR-0390): over the whole screen it writes the depth the outline
// pass tests against (0.0 where the block mask says nothing is near, 1.0 where something is) and, as colour, what the
// outline pass would write where it finds nothing: the scene with an alpha of 1. The outline pass then runs only where
// the depth is 1.0 and overwrites those pixels; the others are already what it would have made, to the last bit,
// alpha included. Own text.

uniform sampler2D Sampler0;
uniform sampler2D Sampler1;

out vec4 fragColor;

void main() {
    ivec2 at = ivec2(gl_FragCoord.xy);
    vec2 mask = texelFetch(Sampler0, at / 8, 0).rg;
    gl_FragDepth = mask.r > 0.0 || mask.g > 0.0 ? 1.0 : 0.0;
    fragColor = vec4(texelFetch(Sampler1, at, 0).rgb, 1.0);
}
