#version 330

// Skin face cut to a rounded box: the box drawn in by one unit, its edge smoothed over the unit
// outside that, the texel times the vertex colour; a pixel left fully clear is dropped. The
// formulas are written out in Docs/ADR/0110.

layout(std140) uniform DynamicTransforms {
    mat4 ModelViewMat;
    vec4 ColorModulator;
    vec3 ModelOffset;
    mat4 TextureMat;
};

uniform sampler2D Sampler0;

in vec2 FragCoord;
in vec2 TexCoord;
in vec4 FragColor;
flat in vec2 Size;
flat in vec4 Radius;

out vec4 OutColor;

// The radius of the corner on the side of p, measured from the centre towards the box's origin.
float cornerRadius(vec2 p) {
    if (p.x > 0.0) {
        return p.y > 0.0 ? Radius.x : Radius.y;
    }
    return p.y > 0.0 ? Radius.w : Radius.z;
}

void main() {
    vec2 middle = Size * 0.5;
    vec2 p = middle - FragCoord * Size;
    float r = cornerRadius(p);
    vec2 d = abs(p) - (middle - 1.0) + r;
    float outside = min(max(d.x, d.y), 0.0) + length(max(d, 0.0)) - r;
    float cover = 1.0 - smoothstep(0.0, 1.0, outside);

    vec4 texel = texture(Sampler0, TexCoord);
    float alpha = cover * texel.a * FragColor.a;
    if (alpha == 0.0) {
        discard;
    }
    OutColor = vec4(texel.rgb * FragColor.rgb, alpha) * ColorModulator;
}
