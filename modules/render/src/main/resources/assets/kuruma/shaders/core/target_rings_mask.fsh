#version 330

// The marked target's visible pixels: where its own depth was written and nothing in the world
// lies in front of it. White there, clear elsewhere; the rings grow from this silhouette only.
uniform sampler2D TargetDepth;
uniform sampler2D WorldDepth;

out vec4 fragColor;

const float DEPTH_EPSILON = 0.000001;

void main() {
    ivec2 pixel = ivec2(gl_FragCoord.xy);
    float target = texelFetch(TargetDepth, pixel, 0).r;
    if (target >= 1.0 || target > texelFetch(WorldDepth, pixel, 0).r + DEPTH_EPSILON) {
        fragColor = vec4(0.0);
        return;
    }
    fragColor = vec4(1.0);
}
