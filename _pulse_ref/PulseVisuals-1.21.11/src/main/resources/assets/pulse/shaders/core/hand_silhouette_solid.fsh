#version 150

// Hand silhouette shader (solid/flat variant) — used by the CustomHand motion trail.
// Renders a flat coloured silhouette of the item, masked by the sprite alpha. The
// per-vertex Color carries the trail tint (rgb) and the per-ghost fade (alpha), so the
// trail's afterimages fade out by passing decreasing vertex alpha from the Java side.

in vec4 vertexColor;
in vec2 texCoord0;
in vec2 lightCoord;

uniform sampler2D Sampler0;

out vec4 fragColor;

void main() {
    vec4 itemSample = texture(Sampler0, texCoord0);
    if (itemSample.a < 0.1) discard;
    fragColor = vec4(vertexColor.rgb, vertexColor.a * itemSample.a);
}
