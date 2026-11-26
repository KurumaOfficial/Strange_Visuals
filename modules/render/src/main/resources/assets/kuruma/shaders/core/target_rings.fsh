#version 330

uniform sampler2D InSampler;
uniform sampler2D MaskSampler;

layout(std140) uniform Rings {
    vec4 Shape;
    vec4 Color;
};

out vec4 fragColor;

void main() {
    ivec2 pixel = ivec2(gl_FragCoord.xy);
    if (texelFetch(MaskSampler, pixel, 0).r > 0.5) {
        discard;
    }
    vec4 candidate = texelFetch(InSampler, pixel / 2, 0);
    ivec4 bytes = ivec4(round(candidate * 255.0));
    ivec2 seed = bytes.xy + bytes.zw * 256;
    if (any(equal(seed, ivec2(65535)))) {
        discard;
    }
    float separation = distance(vec2(pixel), vec2(2 * seed) + vec2(0.5));
    if (separation >= Shape.w) {
        discard;
    }
    float cycle = fract(separation / Shape.x - Shape.z);
    float bandDistance = min(cycle, 1.0 - cycle) * Shape.x;
    float edge = 1.0 - smoothstep(Shape.y * 0.5 - 0.8, Shape.y * 0.5 + 0.8, bandDistance);
    float fade = 1.0 - separation / Shape.w;
    float opacity = edge * fade * fade * Color.a;
    fragColor = vec4(Color.rgb * opacity, opacity);
}
