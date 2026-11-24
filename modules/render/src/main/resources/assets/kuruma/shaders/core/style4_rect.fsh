#version 330

// Kuruma style 4 panel: the style 4 style's rounded panel, written from the formulas of its
// reference shaders ("rectangle" for panels, "white_rectangle" for light controls).
//
// Panel: a radial gradient of the theme's four fill colours around the theme's centre (fractions of
// the panel), its distance scaled per axis by the theme's scale times the longer side and divided
// by its radius; Bayer 8 x 8 dither; a soft drop shadow (offset 2 down, blur 1.2 through a
// sigmoid, strength 0.5) outside the edge; a border band 1 wide fading over 0.3, coloured by four
// colours running from the top (stops at 0.19 and 0.43 of the height); edges smoothed over 0.3;
// a dark grain of the theme's strength.
// Light control: a gradient of the theme's control colours outwards from the bottom-left corner,
// a shadow (offset 5 up, blur 6, strength 0.3), a white rim 0.3 wide fading over 2.5, edges
// smoothed over 1.0, dither 0.008, grain 1.5.
// Corner bracket: the stroke of the reference's "corner_bracket" shader.
// Every distance is in GUI units of the panel, as the reference measures them.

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

const int FILL = 0;
const int BORDER = 4;
const int KNOB = 8;
const int CENTER_X = 48;
const int CENTER_Y = 49;
const int SCALE_X = 50;
const int SCALE_Y = 51;
const int RADIUS = 52;
const int NOISE = 53;

const float BAYER[64] = float[](
     0.0, 32.0,  8.0, 40.0,  2.0, 34.0, 10.0, 42.0,
    48.0, 16.0, 56.0, 24.0, 50.0, 18.0, 58.0, 26.0,
    12.0, 44.0,  4.0, 36.0, 14.0, 46.0,  6.0, 38.0,
    60.0, 28.0, 52.0, 20.0, 62.0, 30.0, 54.0, 22.0,
     3.0, 35.0, 11.0, 43.0,  1.0, 33.0,  9.0, 41.0,
    51.0, 19.0, 59.0, 27.0, 49.0, 17.0, 57.0, 25.0,
    15.0, 47.0,  7.0, 39.0, 13.0, 45.0,  5.0, 37.0,
    63.0, 31.0, 55.0, 23.0, 61.0, 29.0, 53.0, 21.0);

// One float of the theme, stored as its bits in one texel.
float themeValue(int index) {
    uvec4 bytes = uvec4(round(texelFetch(Sampler0, ivec2(index, 0), 0) * 255.0));
    return uintBitsToFloat(bytes.r | bytes.g << 8 | bytes.b << 16 | bytes.a << 24);
}

vec4 themeColor(int slot) {
    int base = slot * 4;
    return vec4(themeValue(base), themeValue(base + 1), themeValue(base + 2), themeValue(base + 3));
}

float sdRoundRect(vec2 p, vec2 b, float r) {
    vec2 q = abs(p) - b + r;
    return min(max(q.x, q.y), 0.0) + length(max(q, 0.0)) - r;
}

float sigmoid(float t) {
    return 1.0 / (1.0 + exp(-t));
}

float bayer8x8(vec2 pos) {
    int x = int(mod(pos.x, 8.0));
    int y = int(mod(pos.y, 8.0));
    return BAYER[y * 8 + x] / 64.0;
}

float random(vec2 st) {
    return fract(sin(dot(st.xy, vec2(12.9898, 78.233))) * 43758.5453123);
}

float grain(float strength) {
    float noise = (random(FragCoord + fract(sin(dot(FragCoord, vec2(12.9898, 78.233))) * 43758.5453)) - 0.5) * strength;
    return abs(noise) * 0.25;
}

vec4 gradient(vec4 c1, vec4 c2, vec4 c3, vec4 c4, float position) {
    float x = position * 3.0;
    int n = int(x);
    float place = fract(x);
    if (n == 0) {
        return mix(c1, c2, place);
    } else if (n == 1) {
        return mix(c2, c3, place);
    } else if (n == 2) {
        return mix(c3, c4, place);
    }
    return c4;
}

vec4 panel() {
    vec2 centerPx = vec2(themeValue(CENTER_X), themeValue(CENTER_Y)) * Resolution;
    vec2 p = FragCoord - centerPx;
    float maxR = max(Resolution.x, Resolution.y);
    vec2 pRel = vec2(p.x / (themeValue(SCALE_X) * maxR), p.y / (themeValue(SCALE_Y) * maxR));
    float radial = clamp(length(pRel) / themeValue(RADIUS), 0.0, 1.0);
    vec4 gradientColor = gradient(themeColor(FILL), themeColor(FILL + 1), themeColor(FILL + 2), themeColor(FILL + 3), radial);
    gradientColor.rgb += (bayer8x8(FragCoord) - 0.5) * 0.003;

    vec2 center = Resolution / 2.0;
    vec2 hsize = Resolution / 2.0;
    float distShadow = clamp(sigmoid(sdRoundRect(FragCoord - center + vec2(0.0, -2.0), hsize, CornerRadius + 1.2) / 1.2), 0.0, 1.0);
    float distRect = sdRoundRect(FragCoord - center, hsize, CornerRadius);
    float smoothedAlpha = 1.0 - smoothstep(-0.3, 0.3, distRect);
    float borderAlpha = 1.03 - smoothstep(1.0, 1.0 + 0.3, abs(distRect));

    float position = FragCoord.y / Resolution.y;
    vec4 b1 = themeColor(BORDER);
    vec4 b2 = themeColor(BORDER + 1);
    vec4 b3 = themeColor(BORDER + 2);
    vec4 b4 = themeColor(BORDER + 3);
    vec4 border;
    if (position < 0.19) {
        border = mix(b1, b2, position / 0.19);
    } else if (position < 0.43) {
        border = mix(b2, b3, (position - 0.19) / (0.43 - 0.19));
    } else {
        border = mix(b3, b4, (position - 0.43) / (1.0 - 0.43));
    }

    float finalAlpha = 0.0;
    if (distRect > 0.0) {
        finalAlpha = (1.0 - distShadow) * 0.5 * GlobalAlpha;
    }
    vec3 finalCol = mix(vec3(0.0), gradientColor.rgb, smoothedAlpha);
    finalAlpha = max(finalAlpha, smoothedAlpha * GlobalAlpha);
    finalCol = mix(finalCol, border.rgb, borderAlpha * smoothedAlpha * border.a);
    finalCol = mix(finalCol, vec3(0.0), grain(themeValue(NOISE)) * smoothedAlpha);
    return vec4(finalCol, finalAlpha);
}

vec4 lightControl() {
    float dist = length(vec2(FragCoord.x, Resolution.y - FragCoord.y));
    float radial = dist / length(Resolution);
    vec4 gradientColor = gradient(themeColor(KNOB), themeColor(KNOB + 1), themeColor(KNOB + 2), themeColor(KNOB + 3), radial);
    gradientColor.rgb += (bayer8x8(FragCoord) - 0.5) * 0.008;

    vec2 center = Resolution / 2.0;
    vec2 hsize = Resolution / 2.0;
    float distShadow = clamp(sigmoid(sdRoundRect(FragCoord - center + vec2(0.0, 5.0), hsize, CornerRadius + 6.0) / 6.0), 0.0, 1.0);
    float distRect = sdRoundRect(FragCoord - center, hsize, CornerRadius);
    float smoothedAlpha = 1.0 - smoothstep(-1.0, 1.0, distRect);
    float borderAlpha = 1.03 - smoothstep(0.3, 0.3 + 2.5, abs(distRect));

    float finalAlpha = 0.0;
    if (distRect > 0.0) {
        finalAlpha = (1.0 - distShadow) * 0.3;
    }
    vec3 finalCol = mix(vec3(0.0), gradientColor.rgb, smoothedAlpha);
    finalAlpha = max(finalAlpha, smoothedAlpha);
    finalCol = mix(finalCol, vec3(1.0), borderAlpha * smoothedAlpha);
    finalCol = mix(finalCol, vec3(0.0), grain(1.5) * smoothedAlpha);
    return vec4(finalCol, finalAlpha * GlobalAlpha);
}

float sdSegment(vec2 p, vec2 a, vec2 b) {
    vec2 pa = p - a;
    vec2 ba = b - a;
    float h = clamp(dot(pa, ba) / dot(ba, ba), 0.0, 1.0);
    return length(pa - ba * h);
}

float sdArc(vec2 p, vec2 center, float r) {
    vec2 d = p - center;
    if (d.x <= 0.0 && d.y >= 0.0) {
        return abs(length(d) - r);
    }
    return min(length(p - (center + vec2(-r, 0.0))), length(p - (center + vec2(0.0, r))));
}

// The bracket joining a sub-category to its parent: down the left side, a quarter turn of the
// corner radius, then along the bottom; a stroke 1.5 wide, #393D41.
vec4 bracket() {
    float r = CornerRadius;
    float cx = r + 0.5;
    float cy = Resolution.y - r - 0.5;
    float d1 = sdSegment(FragCoord, vec2(0.5, 0.0), vec2(0.5, cy));
    float d2 = sdArc(FragCoord, vec2(cx, cy), r);
    float d3 = sdSegment(FragCoord, vec2(cx, Resolution.y - 0.5), vec2(Resolution.x - 0.5, Resolution.y - 0.5));
    float dist = min(d1, min(d2, d3));
    float a = 1.0 - smoothstep(0.75 - 0.6, 0.75 + 0.6, dist);
    if (a < 0.01) {
        return vec4(0.0);
    }
    return vec4(0.22352941, 0.23921569, 0.25490198, a * GlobalAlpha);
}

// A colour swatch: the reference's "white_rectangle" with all four colours the swatch's colour (its
// alpha not shown), corner radius 4, no shadow, a rim 0.5 wide fading over 1.5 in the colour 0.15
// lighter, edges smoothed over 0.3, dither 0.003 and no grain.
vec4 swatch() {
    // The reference blends its four (equal) colours along its gradient all the same; kept, as the
    // blend of a colour with itself can land a hair off it.
    float radial = length(vec2(FragCoord.x, Resolution.y - FragCoord.y)) / length(Resolution);
    vec3 color = gradient(SwatchColor, SwatchColor, SwatchColor, SwatchColor, radial).rgb;
    color += (bayer8x8(FragCoord) - 0.5) * 0.003;
    vec2 center = Resolution / 2.0;
    float distRect = sdRoundRect(FragCoord - center, Resolution / 2.0, CornerRadius);
    float smoothedAlpha = 1.0 - smoothstep(-0.3, 0.3, distRect);
    float borderAlpha = 1.03 - smoothstep(0.5, 0.5 + 1.5, abs(distRect));
    vec3 rim = min(vec3(1.0), SwatchColor.rgb + 0.15);
    vec3 finalCol = mix(vec3(0.0), color, smoothedAlpha);
    finalCol = mix(finalCol, rim, borderAlpha * smoothedAlpha);
    return vec4(finalCol, smoothedAlpha * GlobalAlpha);
}

// An outline: the reference's "outline" shader with a white border 0.3 thick softened over 1.0 and
// no margin. Its colour's alpha is the opacity and its output is multiplied by the opacity again,
// so the opacity counts twice, as there.
vec4 outline() {
    vec2 center = Resolution / 2.0;
    vec2 hsize = Resolution / 2.0 - vec2(0.0);
    float distRect = sdRoundRect(FragCoord - center, hsize, CornerRadius);
    float borderDist = abs(distRect);
    float borderAlpha = 1.0 - smoothstep(0.3, 0.3 + 1.0, borderDist);
    float finalAlpha = borderAlpha * GlobalAlpha;
    return vec4(vec3(1.0), finalAlpha * GlobalAlpha);
}

void main() {
    vec4 color;
    if (Kind == 5) {
        color = outline();
    } else if (Kind == 4) {
        // A flat quad: the colour at the opacity, nothing smoothed.
        color = vec4(SwatchColor.rgb, GlobalAlpha);
    } else {
        color = Kind == 1 ? lightControl() : (Kind == 2 ? bracket() : (Kind == 3 ? swatch() : panel()));
    }
    if (color.a <= 0.0) {
        discard;
    }
    OutColor = color * ColorModulator;
}
