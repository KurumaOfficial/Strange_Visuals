#version 330

// Panels of style 4, one shader for six kinds of shape (Kind, set by the vertex):
//   0 panel         - a radial blend of the theme's four fills around the theme's centre, ordered
//                     dither, a soft shadow 2 below, a rim 1 wide coloured top to bottom by the
//                     theme's four border colours, a dark grain of the theme's strength;
//   1 light control - a blend of the theme's four control colours outwards from the bottom-left
//                     corner, a shadow 5 above, a white rim, grain 1.5;
//   2 bracket       - a stroke 1.5 wide down the left side, round the corner and along the bottom;
//   3 swatch        - one colour with a rim 0.15 lighter;
//   4 flat          - the colour at the opacity, nothing smoothed;
//   5 outline       - a white line 0.3 wide on the edge, the opacity counted twice.
// All lengths are in GUI units of the shape. Sampler0 is the theme texture: one float per texel,
// as its bits. The formulas are those of the reference shaders the style follows (Docs/ADR/0027).

layout(std140) uniform DynamicTransforms {
    mat4 ModelViewMat;
    vec4 ColorModulator;
    vec3 ModelOffset;
    mat4 TextureMat;
};

uniform sampler2D Sampler0;

in vec2 FragCoord;
flat in vec2 Resolution;
flat in float CornerRadius;
flat in int Kind;
flat in float GlobalAlpha;
flat in vec4 SwatchColor;

out vec4 OutColor;

// Texels of the theme: four colours from 0 (fills), 4 (borders) and 8 (controls), then the blend.
const int FILLS = 0;
const int BORDERS = 4;
const int CONTROLS = 8;
const int BLEND_CENTRE = 48;
const int BLEND_SCALE = 50;
const int BLEND_REACH = 52;
const int GRAIN = 53;

// Where the border colours meet, as fractions of the height from the top.
const float FIRST_STOP = 0.19;
const float SECOND_STOP = 0.43;

float themeFloat(int texel) {
    uvec4 b = uvec4(round(texelFetch(Sampler0, ivec2(texel, 0), 0) * 255.0));
    return uintBitsToFloat(b.x | (b.y << 8) | (b.z << 16) | (b.w << 24));
}

vec4 themeColour(int slot) {
    int t = slot * 4;
    return vec4(themeFloat(t), themeFloat(t + 1), themeFloat(t + 2), themeFloat(t + 3));
}

// Signed distance from p (relative to the centre) to a box of half extents e with round corners r.
float boxDistance(vec2 p, vec2 e, float r) {
    vec2 d = abs(p) - e + r;
    return min(max(d.x, d.y), 0.0) + length(max(d, 0.0)) - r;
}

// Ordered dither: the 8 x 8 Bayer threshold of the pixel, 0 to 63/64. The matrix entry is built
// from the bits of the column (xor the row) and the row, interleaved from the lowest bit up.
float ordered(vec2 at) {
    int cell = int(mod(at.y, 8.0)) * 8 + int(mod(at.x, 8.0));
    int row = cell >> 3;
    int mixed = (cell & 7) ^ (row & 7);
    int level = 0;
    for (int bit = 0; bit < 3; bit++) {
        level |= ((mixed >> bit) & 1) << (5 - 2 * bit);
        level |= ((row >> bit) & 1) << (4 - 2 * bit);
    }
    return float(level) / 64.0;
}

float scatter(vec2 v) {
    return fract(sin(dot(v, vec2(12.9898, 78.233))) * 43758.5453);
}

// A quarter of the size of a centred random value of the given strength.
float darkGrain(float strength) {
    return abs((scatter(FragCoord + scatter(FragCoord)) - 0.5) * strength) * 0.25;
}

// Four colours spread evenly over 0..1.
vec4 blend4(vec4 a, vec4 b, vec4 c, vec4 d, float t) {
    vec4 stops[4] = vec4[4](a, b, c, d);
    float scaled = t * 3.0;
    int span = int(scaled);
    return span >= 0 && span < 3 ? mix(stops[span], stops[span + 1], fract(scaled)) : d;
}

vec4 themeBlend(int first, float t) {
    return blend4(themeColour(first), themeColour(first + 1), themeColour(first + 2), themeColour(first + 3), t);
}

// The shadow's share of light: a sigmoid of the distance to the box moved by shift and widened by
// soft, over soft.
float lit(vec2 p, vec2 shift, vec2 e, float soft) {
    float d = boxDistance(p + shift, e, CornerRadius + soft) / soft;
    return clamp(1.0 / (1.0 + exp(-d)), 0.0, 1.0);
}

vec4 panel() {
    vec2 rel = FragCoord - vec2(themeFloat(BLEND_CENTRE), themeFloat(BLEND_CENTRE + 1)) * Resolution;
    float longest = max(Resolution.x, Resolution.y);
    vec2 scaled = vec2(rel.x / (themeFloat(BLEND_SCALE) * longest), rel.y / (themeFloat(BLEND_SCALE + 1) * longest));
    vec3 fill = themeBlend(FILLS, clamp(length(scaled) / themeFloat(BLEND_REACH), 0.0, 1.0)).rgb;
    fill += (ordered(FragCoord) - 0.5) * 0.003;

    vec2 extent = Resolution / 2.0;
    vec2 p = FragCoord - extent;
    float edge = boxDistance(p, extent, CornerRadius);
    float inside = 1.0 - smoothstep(-0.3, 0.3, edge);
    float rim = 1.03 - smoothstep(1.0, 1.0 + 0.3, abs(edge));

    float down = FragCoord.y / Resolution.y;
    vec4 rimColour;
    if (down < FIRST_STOP) {
        rimColour = mix(themeColour(BORDERS), themeColour(BORDERS + 1), down / FIRST_STOP);
    } else if (down < SECOND_STOP) {
        rimColour = mix(themeColour(BORDERS + 1), themeColour(BORDERS + 2), (down - FIRST_STOP) / (SECOND_STOP - FIRST_STOP));
    } else {
        rimColour = mix(themeColour(BORDERS + 2), themeColour(BORDERS + 3), (down - SECOND_STOP) / (1.0 - SECOND_STOP));
    }

    float shade = edge > 0.0 ? (1.0 - lit(p, vec2(0.0, -2.0), extent, 1.2)) * 0.5 * GlobalAlpha : 0.0;
    vec3 colour = fill * inside;
    colour = mix(colour, rimColour.rgb, rim * inside * rimColour.a);
    colour = mix(colour, vec3(0.0), darkGrain(themeFloat(GRAIN)) * inside);
    return vec4(colour, max(shade, inside * GlobalAlpha));
}

vec4 lightControl() {
    float t = length(vec2(FragCoord.x, Resolution.y - FragCoord.y)) / length(Resolution);
    vec3 fill = themeBlend(CONTROLS, t).rgb;
    fill += (ordered(FragCoord) - 0.5) * 0.008;

    vec2 extent = Resolution / 2.0;
    vec2 p = FragCoord - extent;
    float edge = boxDistance(p, extent, CornerRadius);
    float inside = 1.0 - smoothstep(-1.0, 1.0, edge);
    float rim = 1.03 - smoothstep(0.3, 0.3 + 2.5, abs(edge));

    float shade = edge > 0.0 ? (1.0 - lit(p, vec2(0.0, 5.0), extent, 6.0)) * 0.3 : 0.0;
    vec3 colour = fill * inside;
    colour = mix(colour, vec3(1.0), rim * inside);
    colour = mix(colour, vec3(0.0), darkGrain(1.5) * inside);
    return vec4(colour, max(shade, inside) * GlobalAlpha);
}

// Distance from p to the segment from a to b.
float toSegment(vec2 p, vec2 a, vec2 b) {
    vec2 ap = p - a;
    vec2 ab = b - a;
    return length(ap - ab * clamp(dot(ap, ab) / dot(ab, ab), 0.0, 1.0));
}

vec4 bracket() {
    float r = CornerRadius;
    vec2 turn = vec2(r + 0.5, Resolution.y - r - 0.5);
    float bottom = Resolution.y - 0.5;
    float side = toSegment(FragCoord, vec2(0.5, 0.0), vec2(0.5, turn.y));
    float along = toSegment(FragCoord, vec2(turn.x, bottom), vec2(Resolution.x - 0.5, bottom));
    // The quarter circle from the side's end to the bottom's start; past its ends, the nearer end.
    vec2 off = FragCoord - turn;
    float corner = off.x <= 0.0 && off.y >= 0.0 ? abs(length(off) - r)
        : min(length(FragCoord - (turn + vec2(-r, 0.0))), length(FragCoord - (turn + vec2(0.0, r))));
    float coverage = 1.0 - smoothstep(0.75 - 0.6, 0.75 + 0.6, min(side, min(corner, along)));
    return coverage < 0.01 ? vec4(0.0) : vec4(0.22352941, 0.23921569, 0.25490198, coverage * GlobalAlpha);
}

vec4 swatch() {
    // Blended with itself along the same ramp as a control: the blend of a colour with itself can
    // land a hair off it.
    float t = length(vec2(FragCoord.x, Resolution.y - FragCoord.y)) / length(Resolution);
    vec3 fill = blend4(SwatchColor, SwatchColor, SwatchColor, SwatchColor, t).rgb;
    fill += (ordered(FragCoord) - 0.5) * 0.003;
    vec2 extent = Resolution / 2.0;
    float edge = boxDistance(FragCoord - extent, extent, CornerRadius);
    float inside = 1.0 - smoothstep(-0.3, 0.3, edge);
    float rim = 1.03 - smoothstep(0.5, 0.5 + 1.5, abs(edge));
    vec3 colour = mix(fill * inside, min(vec3(1.0), SwatchColor.rgb + 0.15), rim * inside);
    return vec4(colour, inside * GlobalAlpha);
}

vec4 outline() {
    vec2 extent = Resolution / 2.0;
    float line = 1.0 - smoothstep(0.3, 0.3 + 1.0, abs(boxDistance(FragCoord - extent, extent, CornerRadius)));
    return vec4(vec3(1.0), line * GlobalAlpha * GlobalAlpha);
}

void main() {
    vec4 colour;
    switch (Kind) {
        case 1: colour = lightControl(); break;
        case 2: colour = bracket(); break;
        case 3: colour = swatch(); break;
        case 4: colour = vec4(SwatchColor.rgb, GlobalAlpha); break;
        case 5: colour = outline(); break;
        default: colour = panel(); break;
    }
    if (colour.a <= 0.0) {
        discard;
    }
    OutColor = colour * ColorModulator;
}
