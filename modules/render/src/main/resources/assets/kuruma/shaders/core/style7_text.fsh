#version 330

// Kuruma style 7 text, written from style 7's text shader (font/text.fsh): the median of the
// atlas's three channels less a half, plus style 7's weight bias of 0.035 (its atlases are MTSDF and
// it draws with a positive smoothness, so the median is read and the bias applies; its thickness is
// 0), turned into screen pixels by the atlas's distance range of 10 and the glyph's size on screen,
// and smoothed over the given width. Style 7's edge fades are off in its menu; none here. The vertices
// are the style 4 text's (style4_text.vsh), its shading never asked for.

layout(std140) uniform DynamicTransforms {
    mat4 ModelViewMat;
    vec4 ColorModulator;
    vec3 ModelOffset;
    mat4 TextureMat;
};

uniform sampler2D Sampler0;

in vec2 TexCoord;
in vec2 LocalCoord;
flat in vec4 TextColor;
flat in float Smoothness;
flat in int UseGradient;

out vec4 OutColor;

const float uRange = 10.0;
const float LEGACY_WEIGHT_BIAS = 0.035;
const float thickness = 0.0;

float median(vec3 color) {
    return max(min(color.r, color.g), min(max(color.r, color.g), color.b));
}

void main() {
    float smoothness = abs(Smoothness);
    vec4 distanceSample = texture(Sampler0, TexCoord);
    float encodedDistance = median(distanceSample.rgb);
    float dist = encodedDistance - 0.5 + thickness + LEGACY_WEIGHT_BIAS;
    vec2 d = vec2(dFdx(TexCoord.x), dFdy(TexCoord.y)) * textureSize(Sampler0, 0);
    float pixels = uRange * inversesqrt(d.x * d.x + d.y * d.y);
    float alpha = smoothstep(-smoothness, smoothness, dist * pixels);
    vec4 color = vec4(TextColor.rgb, TextColor.a * alpha);
    if (color.a <= 0.0) {
        discard;
    }
    OutColor = color * ColorModulator;
}
