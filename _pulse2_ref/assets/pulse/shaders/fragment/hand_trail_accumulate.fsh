#version 150

in vec2 texCoord;
out vec4 fragColor;

uniform sampler2D handTexture; // current hand silhouette (alpha = coverage)
uniform sampler2D prevTrail;   // last frame's accumulated trail (intensity in .r)
uniform float decay;           // 0..1 per-frame retention — higher = longer trail

void main(void) {
    // Both are FBOs (bottom-left origin); flip V to match the screen-space quad.
    vec2 uv = vec2(texCoord.x, 1.0 - texCoord.y);

    float hand = texture(handTexture, uv).a;
    float prev = texture(prevTrail, uv).r;

    // Deposit the current silhouette, keep a decayed echo of the past. max() so the
    // freshest coverage stays at full strength and only fades once the hand leaves.
    float v = max(hand, prev * decay);

    fragColor = vec4(v, v, v, v);
}
