#version 330

// Kuruma System text. Coverage comes from the glyph atlas. White text is shaded as the System
// style's reference text shader shades it: from #1F1F1F at the middle of the foot of the glyph's
// box to white one box-size away, by distance; other colours are drawn flat.

layout(std140) uniform DynamicTransforms {
    mat4 ModelViewMat;
    vec4 ColorModulator;
    vec3 ModelOffset;
    mat4 TextureMat;
};

uniform sampler2D Sampler0;

in vec2 atlasCoord;
in vec2 glyphCoord;
flat in vec4 textColor;
flat in int shaded;
flat in float opacity;

out vec4 fragColor;

const vec3 FOOT = vec3(31.0 / 255.0);
const vec2 FOOT_CENTER = vec2(0.5, 1.0);

void main() {
    float coverage = texture(Sampler0, atlasCoord).a;
    float alpha = coverage * textColor.a * opacity;
    if (alpha <= 0.0) {
        discard;
    }
    vec3 rgb = textColor.rgb;
    if (shaded == 1) {
        rgb = mix(FOOT, vec3(1.0), clamp(length(glyphCoord - FOOT_CENTER), 0.0, 1.0));
    }
    fragColor = vec4(rgb, alpha) * ColorModulator;
}
