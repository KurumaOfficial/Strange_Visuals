#version 330

// The coverage mask of the player glow (ADR-0210): white where a captured player pixel is the
// nearest thing on screen, black everywhere else. A player pixel counts only if its depth is not
// behind the world's depth at the same pixel, so a player behind a wall, or any part of one, never
// reaches the glow program. Level 0 of the mip chain the program samples.

uniform sampler2D PlayerDepth;
uniform sampler2D WorldDepth;
out vec4 fragColor;

const float DEPTH_EPSILON = 0.000001;

void main() {
    ivec2 pixel = ivec2(gl_FragCoord.xy);
    float player = texelFetch(PlayerDepth, pixel, 0).r;
    float world = texelFetch(WorldDepth, pixel, 0).r;
    fragColor = vec4(vec3(player < 1.0 && player <= world + DEPTH_EPSILON ? 1.0 : 0.0), 1.0);
}
