#version 330

// Glass panel: the screen behind a rounded box, pulled towards the middle near the rim and
// softened, with a soft shadow below it. The formulas are written out in Docs/ADR/0110.
// Sampler0 is the screen as it was just before the panel (dev.kuruma.render.GlassBackdrop), read
// nearest and clamped; Sampler1 is the theme texture, one float per texel as its bits. Block
// names the first texel of the nine glass values the vertex picked.

layout(std140) uniform DynamicTransforms {
    mat4 ModelViewMat;
    vec4 ColorModulator;
    vec3 ModelOffset;
    mat4 TextureMat;
};

uniform sampler2D Sampler0;
uniform sampler2D Sampler1;

in vec2 FragCoord;
in vec2 TexCoord;
flat in vec2 Size;
flat in float CornerRadius;
flat in float GlobalAlpha;
flat in int Block;

out vec4 OutColor;

// The nine values, in the order they lie in the theme texture.
struct Glass {
    float rimPower;   // exponent of the rim weight
    float gain;       // brightness of the seen screen
    float feather;    // width of the edge's smoothing
    float roundness;  // exponent of the corner curve (2: a circle)
    float bend;       // how far the rim pulls the screen
    float spread;     // reach of the softening, in screen pixels
    float drop;       // the shadow's shift down
    float shade;      // the shadow's strength
    float haze;       // the shadow's softness
};

float themeFloat(int texel) {
    uvec4 b = uvec4(round(texelFetch(Sampler1, ivec2(texel, 0), 0) * 255.0));
    return uintBitsToFloat(b.x | (b.y << 8) | (b.z << 16) | (b.w << 24));
}

Glass readGlass(int first) {
    return Glass(themeFloat(first), themeFloat(first + 1), themeFloat(first + 2), themeFloat(first + 3),
                 themeFloat(first + 4), themeFloat(first + 5), themeFloat(first + 6), themeFloat(first + 7),
                 themeFloat(first + 8));
}

// Signed distance from p (relative to the centre) to a box of half extents e whose corners, of
// radius r, follow |x|^k + |y|^k = r^k. The same for p and -p.
float boxDistance(vec2 p, vec2 e, float r, float k) {
    vec2 d = abs(p) - e + r;
    vec2 o = max(d, 0.0);
    return min(max(d.x, d.y), 0.0) + pow(pow(o.x, k) + pow(o.y, k), 1.0 / k) - r;
}

// The mean of the screen at uv and at a third, two thirds and the whole of the reach along each
// of eight directions 45 degrees apart, counterclockwise from +x.
vec3 softened(vec2 uv, float reach) {
    vec2 unit = reach / vec2(textureSize(Sampler0, 0));
    vec3 total = texture(Sampler0, uv).rgb;
    vec2 straight = vec2(1.0, 0.0);
    vec2 slant = vec2(0.7071, 0.7071);
    for (int quarter = 0; quarter < 4; quarter++) {
        for (int side = 0; side < 2; side++) {
            vec2 arm = (side == 0 ? straight : slant) * unit;
            total += texture(Sampler0, uv + arm * 0.333).rgb;
            total += texture(Sampler0, uv + arm * 0.667).rgb;
            total += texture(Sampler0, uv + arm).rgb;
        }
        straight = vec2(-straight.y, straight.x);
        slant = vec2(-slant.y, slant.x);
    }
    return total / 25.0;
}

void main() {
    // Screen distance per unit of the panel's normalised position, along each screen axis; taken
    // before any pixel leaves.
    vec2 unitPos = FragCoord / Size;
    float stepX = dFdx(unitPos.x);
    float stepY = dFdy(unitPos.y);
    vec2 screenPerX = abs(stepX) > 0.0001 ? dFdx(TexCoord) / stepX : vec2(0.0);
    vec2 screenPerY = abs(stepY) > 0.0001 ? dFdy(TexCoord) / stepY : vec2(0.0);

    Glass glass = readGlass(Block);
    vec2 extent = Size * 0.5 - 1.0;
    vec2 p = FragCoord - Size * 0.5;
    float d = boxDistance(p, extent, CornerRadius, glass.roundness);
    float cover = 1.0 - smoothstep(1.0 - glass.feather, 1.0, d);

    float shadow = 0.0;
    if (glass.shade > 0.001 && d > 0.0) {
        float below = boxDistance(p - vec2(0.0, glass.drop), extent, CornerRadius, glass.roundness);
        float light = clamp(1.0 / (1.0 + exp(-(below / max(glass.haze, 0.01)))), 0.0, 1.0);
        shadow = (1.0 - light) * glass.shade * GlobalAlpha;
    }

    if (cover < 0.001) {
        if (shadow < 0.001) {
            discard;
        }
        OutColor = vec4(0.0, 0.0, 0.0, shadow) * ColorModulator;
        return;
    }

    float nearRim = clamp(1.0 - clamp(abs(d) / min(extent.x, extent.y), 0.0, 1.0), 0.001, 1.0);
    float rim = glass.rimPower > 20.0 ? exp(glass.rimPower * log(nearRim)) : pow(nearRim, glass.rimPower);
    rim = clamp(rim, 0.0, 1.0);

    vec2 offCentre = unitPos - 0.5;
    vec2 pull = offCentre.x * screenPerX + offCentre.y * screenPerY;
    vec2 uv = clamp(TexCoord - pull * rim * glass.bend, 0.002, 0.998);
    vec3 seen = glass.spread > 0.1 ? softened(uv, glass.spread) : texture(Sampler0, uv).rgb;

    OutColor = vec4(seen * glass.gain * cover, max(shadow, cover * GlobalAlpha)) * ColorModulator;
}
