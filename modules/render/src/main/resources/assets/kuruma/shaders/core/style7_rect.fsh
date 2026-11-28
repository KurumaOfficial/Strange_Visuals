#version 330

// Kuruma style 7 rect, written from style 7's rect shader (rect/rectangle.fsh and its
// math_utils): the box measured from its centre, shrunk one unit on every side, each quarter with
// its own corner radius; the fill fades out over 0.2 to 1 unit past that edge, a border blends in
// within its width of the edge (1 - smoothstep(width - 1, width, |d|)). The colour is the four
// corners mixed across then down. A blurred box mixes the blurred scene (dev.kuruma.render.Style7Blur)
// under its colour by style 7's mix (0.95 in its menu, 0.9 in its HUD, 1 for its dots), its alpha
// times the colour's; a textured box shows its
// texture by the given opacity. A box can carry style 7's pointer under its bottom edge (its
// waypoint panel). Style 7's start screen adds two kinds: glass, a blurred box under a radial
// gradient from white at the top middle by a free mix, and a shadow, a Gaussian blur of the box's
// shape (sigma half the spread) drawn only outside it.

layout(std140) uniform DynamicTransforms {
    mat4 ModelViewMat;
    vec4 ColorModulator;
    vec3 ModelOffset;
    mat4 TextureMat;
};

#ifdef STYLE7_SAMPLED
uniform sampler2D Sampler0;
#endif

in vec2 rectLocal;
in vec2 rectScreen;
flat in vec2 rectSize;
flat in vec4 rectRadius;
flat in vec4 rectFirst;
flat in vec4 rectSecond;
flat in float rectSecondFloat;
flat in float rectBorderWidth;
flat in float rectMix;
flat in int rectKind;
flat in int rectBorder;
flat in int rectGradient;
flat in vec2 rectPointer;

out vec4 fragColor;

float selectRadius(vec2 pos, vec4 radius) {
    return (pos.x > 0.0)
               ? ((pos.y > 0.0) ? radius.x : radius.y)
               : ((pos.y > 0.0) ? radius.z : radius.w);
}

float rdist(vec2 pos, vec2 size, vec4 radius) {
    float r = selectRadius(pos, radius);

    vec2 v = abs(pos) - size + r;
    return min(max(v.x, v.y), 0.0) + length(max(v, 0.0)) - r;
}

float sd_dist(vec2 size, vec2 coord, vec4 radius) {
    vec2 center = size * 0.5;
    vec2 pos = center - (coord * size);
    vec2 bounds = center - 1.0;
    return rdist(pos, bounds, radius);
}

// The pointer's edge over its half width: two cubic curves, full height at the middle, half
// height halfway out and none at the end, with style 7's control points. Each curve is solved for
// its parameter at x by Newton steps, which converge in a handful as the curves only rise in x.
float curveHeight(vec4 xs, vec4 ys, float x) {
    float t = clamp((x - xs.x) / (xs.w - xs.x), 0.0, 1.0);
    for (int step = 0; step < 6; step++) {
        float s = 1.0 - t;
        float at = s * s * s * xs.x + 3.0 * s * s * t * xs.y + 3.0 * s * t * t * xs.z + t * t * t * xs.w;
        float slope = 3.0 * s * s * (xs.y - xs.x) + 6.0 * s * t * (xs.z - xs.y) + 3.0 * t * t * (xs.w - xs.z);
        t = clamp(t - (at - x) / max(slope, 1.0e-4), 0.0, 1.0);
    }
    float s = 1.0 - t;
    return s * s * s * ys.x + 3.0 * s * s * t * ys.y + 3.0 * s * t * t * ys.z + t * t * t * ys.w;
}

float pointerHeight(float across) {
    if (across > 0.5) {
        return curveHeight(vec4(0.5, 0.555626590, 0.762338134, 1.0), vec4(0.5, 0.206706711, 0.0, 0.0), across);
    }
    return curveHeight(vec4(0.0, 0.218388427, 0.436776854, 0.5), vec4(1.0, 1.0, 0.833334659, 0.5), across);
}

// The box above the pointer as any box, the pointer hanging from one unit above its bottom edge.
float pointer_dist(vec2 size, vec2 coord, vec4 radius, vec2 pointer) {
    vec2 here = coord * size;
    vec2 middle = vec2(size.x, size.y - pointer.y) * 0.5;
    float box = rdist(middle - here, middle - 1.0, radius);
    float half_width = pointer.x * 0.5;
    float off = abs(here.x - middle.x);
    float hang = middle.y * 2.0 - 1.0;
    float tip = hang + pointer.y * pointerHeight(clamp(off / half_width, 0.0, 1.0));
    return min(box, max(max(here.y - tip, off - half_width), hang - here.y));
}

vec2 gaussianIntegral(vec2 value) {
    vec2 magnitude = abs(value);
    vec2 t = 1.0 / (1.0 + 0.3275911 * magnitude);
    vec2 polynomial = (((1.061405429 * t - 1.453152027) * t + 1.421413741) * t
        - 0.284496736) * t + 0.254829592;
    return 0.5 + 0.5 * sign(value) * (1.0 - polynomial * t * exp(-magnitude * magnitude));
}

float roundedRectShadow(vec2 position, vec2 halfSize, vec4 radius, float sigma) {
    float lower = max(-halfSize.y, position.y - 3.0 * sigma);
    float upper = min(halfSize.y, position.y + 3.0 * sigma);
    if (lower >= upper) return 0.0;

    float stepSize = (upper - lower) / 16.0;
    float result = 0.0;
    for (int sampleIndex = 0; sampleIndex < 16; sampleIndex++) {
        float sampleY = lower + (float(sampleIndex) + 0.5) * stepSize;
        vec2 sampleRadius = sampleY > 0.0 ? radius.zx : radius.wy;
        vec2 cornerY = max(abs(sampleY) - (halfSize.y - sampleRadius), 0.0);
        vec2 halfWidth = halfSize.x - sampleRadius + sqrt(max(sampleRadius * sampleRadius - cornerY * cornerY, 0.0));
        vec2 integral = gaussianIntegral((vec2(-halfWidth.x, halfWidth.y) - position.x) / (sigma * 1.41421356237));
        float normalizedY = (sampleY - position.y) / sigma;
        float weight = exp(-0.5 * normalizedY * normalizedY) * 0.3989422804 / sigma;
        result += (integral.y - integral.x) * weight * stepSize;
    }
    return clamp(result, 0.0, 1.0);
}

vec4 sd_render(vec4 baseColor, vec4 borderColor, float dist, float borderWidth) {
    float alpha = 1.0 - smoothstep(0.2, 1.0, dist);
    if (alpha == 0.0) return vec4(0.0);

    float borderMix = 0.0;
    if (borderWidth > 0.0) {
        borderMix = 1.0 - smoothstep(borderWidth - 1.0, borderWidth, abs(dist));
    }

    vec4 finalColor = mix(baseColor, borderColor, borderMix);
    finalColor.a *= alpha;

    return finalColor;
}

void main() {
    vec2 uv = rectLocal;
    if (rectKind == 3) {
        // The shadow's box is the shape grown by three sigmas and the spread on every side.
        float inset = rectMix * 3.0 + 0.0;
        vec2 halfSize = rectSize * 0.5 - vec2(inset);
        vec2 position = (0.5 - uv) * rectSize;
        float shapeDistance = rdist(position, halfSize - vec2(1.0), rectRadius);
        float outside = smoothstep(0.2, 1.0, shapeDistance);
        if (outside <= 0.0) discard;

        vec2 shadowHalfSize = halfSize + vec2(0.0);
        vec4 shadowRadius = min(rectRadius + vec4(0.0), vec4(min(shadowHalfSize.x, shadowHalfSize.y)));
        float shadow = roundedRectShadow(position, shadowHalfSize, shadowRadius, rectMix);
        fragColor = vec4(rectFirst.rgb, rectFirst.a * shadow * outside);
        if (fragColor.a <= 0.0001) discard;
        fragColor *= ColorModulator;
        return;
    }
    vec4 topLeft = rectFirst;
    // Glass's top colour, whose alpha the blur takes, is white.
    vec4 topRight = rectGradient == 3 ? vec4(1.0) : rectGradient == 4 ? rectFirst : rectGradient != 0 ? rectSecond : rectFirst;
    vec4 bottomLeft = rectGradient == 2 ? vec4(0.0, 0.0, 0.0, rectFirst.a) : rectGradient == 4 ? rectSecond : topLeft;
    vec4 bottomRight = rectGradient == 2 ? vec4(0.0, 0.0, 0.0, rectFirst.a) : rectGradient == 4 ? rectSecond : topRight;
    vec4 topColor = mix(topLeft, topRight, uv.x);
    vec4 bottomColor = mix(bottomLeft, bottomRight, uv.x);
    vec4 gradientColor = mix(topColor, bottomColor, uv.y);
    if (rectGradient == 3) {
        vec2 radialPosition = (uv - vec2(0.5, 0.0)) * vec2(0.72, 1.0);
        float gradientProgress = clamp(length(radialPosition), 0.0, 1.0);
        gradientColor = mix(vec4(1.0), rectFirst, gradientProgress);
    }
    float dist = rectPointer.y > 0.0 ? pointer_dist(rectSize, uv, rectRadius, rectPointer)
        : sd_dist(rectSize, uv, rectRadius);
    vec4 borderColor = rectBorder != 0 ? rectSecond : vec4(0.0);
    float borderWidth = rectBorder != 0 ? rectBorderWidth : 0.0;

#ifdef STYLE7_SAMPLED
    if (rectKind == 1) {
        vec4 texColor = texture(Sampler0, rectScreen);
        vec4 baseColor = mix(texColor, gradientColor, rectMix);
        baseColor.a *= topRight.a;
        fragColor = sd_render(baseColor, borderColor, dist, borderWidth);
    } else {
        // Style 7's textured rect: the texture's top row at the box's bottom, as its UVs run.
        vec4 texColor = texture(Sampler0, vec2(uv.x, 1.0 - uv.y));
        vec4 baseColor = mix(texColor, gradientColor, 0.0);
        baseColor.a *= rectSecondFloat;
        fragColor = sd_render(baseColor, vec4(0.0), dist, 0.0);
    }
#else
    fragColor = sd_render(gradientColor, borderColor, dist, borderWidth);
#endif

    if (fragColor.a == 0.0) {
        discard;
    }
    fragColor *= ColorModulator;
}
