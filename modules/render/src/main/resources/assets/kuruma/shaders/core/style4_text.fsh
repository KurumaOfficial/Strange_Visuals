#version 330

// Kuruma style 4 text, written from the reference's "msdf_font" shader: the distance read from the
// atlas (the median of three channels, here all equal), turned into screen pixels by the atlas's
// distance range and the glyph's size on screen, and smoothed over the given width. White text is
// shaded from #1F1F1F at the middle of the glyph box's foot to white one box away.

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

// The atlas's distance range, in atlas pixels.
const float Range = 12.0;
const float Thickness = 0.0;
const vec4 GradientColor1 = vec4(31.0 / 255.0, 31.0 / 255.0, 31.0 / 255.0, 1.0);
const vec4 GradientColor2 = vec4(1.0);
const vec2 GradientCenter = vec2(0.5, 1.0);

float median(vec3 color) {
    return max(min(color.r, color.g), min(max(color.r, color.g), color.b));
}

void main() {
    float dist = median(texture(Sampler0, TexCoord).rgb) - 0.5 + Thickness;
    vec2 h = vec2(dFdx(TexCoord.x), dFdy(TexCoord.y)) * textureSize(Sampler0, 0);
    float pixels = Range * inversesqrt(h.x * h.x + h.y * h.y);
    float textAlpha = smoothstep(-Smoothness, Smoothness, dist * pixels);
    vec4 baseColor = TextColor;
    if (UseGradient == 1) {
        float t = clamp(length(LocalCoord - GradientCenter), 0.0, 1.0);
        baseColor.rgb = mix(GradientColor1.rgb, GradientColor2.rgb, t);
    }
    float mainA = textAlpha * 1.0 * baseColor.a;
    if (mainA <= 0.0) {
        discard;
    }
    OutColor = vec4(baseColor.rgb, clamp(mainA, 0.0, 1.0)) * ColorModulator;
}
