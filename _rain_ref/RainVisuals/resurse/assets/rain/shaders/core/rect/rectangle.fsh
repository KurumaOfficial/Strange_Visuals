#version 150

#include<math_utils>
#include<scissor_check>

in vec4 TopRightColor;
in vec4 TopLeftColor;
in vec4 BottomRightColor;
in vec4 BottomLeftColor;
in vec2 TexCoord;
in vec2 Size;
in vec4 Radius;
in float Mix;
in float Alpha;
in float Mode;
in float BorderWidth;
in vec4 BorderColor;
in float Type;
in vec4 Scissor;

in vec2 fragCoord;

uniform sampler2D uTexture;

out vec4 fragColor;

vec4 SuperKuniOtDonichki(vec2 uv) {
    vec4 topColor = mix(TopLeftColor, TopRightColor, uv.x);
    vec4 bottomColor = mix(BottomLeftColor, BottomRightColor, uv.x);

    return mix(topColor, bottomColor, uv.y);
}

vec4 radialGradientColor(vec2 uv) {
    vec2 radialPosition = (uv - vec2(0.5, 0.0)) * vec2(0.72, 1.0);
    float gradientProgress = clamp(length(radialPosition), 0.0, 1.0);
    return mix(TopLeftColor, BottomLeftColor, gradientProgress);
}

vec4 sampleTexture(vec2 uv) {
    if (Mode > 0.5) {
        vec2 grid = vec2(Mode);
        vec2 snappedUv = (floor(uv * grid) + 0.5) / grid;
        return textureLod(uTexture, snappedUv, 0.0);
    }

    return texture(uTexture, uv);
}

float cubicBezier(float p0, float p1, float p2, float p3, float t) {
    float inverse = 1.0 - t;
    return inverse * inverse * inverse * p0
        + 3.0 * inverse * inverse * t * p1
        + 3.0 * inverse * t * t * p2
        + t * t * t * p3;
}

float pointerBezierHeight(float progress) {
    vec4 xPoints;
    vec4 yPoints;

    if (progress <= 0.5) {
        xPoints = vec4(0.0, 0.218388427, 0.436776854, 0.5);
        yPoints = vec4(1.0, 1.0, 0.833334659, 0.5);
    } else {
        xPoints = vec4(0.5, 0.555626590, 0.762338134, 1.0);
        yPoints = vec4(0.5, 0.206706711, 0.0, 0.0);
    }

    float lower = 0.0;
    float upper = 1.0;
    for (int iteration = 0; iteration < 7; iteration++) {
        float parameter = (lower + upper) * 0.5;
        float curveX = cubicBezier(
            xPoints.x,
            xPoints.y,
            xPoints.z,
            xPoints.w,
            parameter
        );
        if (curveX < progress) {
            lower = parameter;
        } else {
            upper = parameter;
        }
    }

    float parameter = (lower + upper) * 0.5;
    return cubicBezier(
        yPoints.x,
        yPoints.y,
        yPoints.z,
        yPoints.w,
        parameter
    );
}

float pointerRectDist(vec2 size, vec2 coord, vec4 radius, float pointerWidth, float pointerHeight) {
    vec2 pixel = coord * size;
    float panelHeight = size.y - pointerHeight;
    vec2 panelCenter = vec2(size.x * 0.5, panelHeight * 0.5);
    float panelDist = rdist(panelCenter - pixel, panelCenter - 1.0, radius);

    float halfPointerWidth = pointerWidth * 0.5;
    float pointerX = abs(pixel.x - panelCenter.x);
    float progress = clamp(pointerX / halfPointerWidth, 0.0, 1.0);
    float curve = pointerBezierHeight(progress);
    float pointerTop = panelHeight - 1.0;
    float pointerBottom = pointerTop + pointerHeight * curve;
    float pointerDist = max(
        max(pixel.y - pointerBottom, pointerX - halfPointerWidth),
        pointerTop - pixel.y
    );

    return min(panelDist, pointerDist);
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

void main() {
    applyScissor(Scissor, gl_FragCoord.xy);

    int sex = int(round(Type));
    if (sex == 3) {
        vec2 halfSize = Size * 0.5 - vec2(BorderWidth);
        vec2 position = (0.5 - fragCoord) * Size;
        float shapeDistance = rdist(position, halfSize - vec2(1.0), Radius);
        float outside = smoothstep(0.2, 1.0, shapeDistance);
        if (outside <= 0.0) discard;

        vec2 shadowHalfSize = halfSize + vec2(Mode);
        vec4 shadowRadius = min(Radius + vec4(Mode), vec4(min(shadowHalfSize.x, shadowHalfSize.y)));
        float shadow = roundedRectShadow(position, shadowHalfSize, shadowRadius, Mix);
        fragColor = vec4(TopLeftColor.rgb, TopLeftColor.a * shadow * outside);
        if (fragColor.a <= 0.0001) discard;
        return;
    }

    vec4 gradientColor = Mode < -0.5
        ? radialGradientColor(fragCoord)
        : SuperKuniOtDonichki(fragCoord);
    float dist = sex == 2
        ? pointerRectDist(Size, fragCoord, Radius, Mix, Alpha)
        : sd_dist(Size, fragCoord, Radius, Mode);

    if (sex == 0) { // RECT (GRADIENT & BASIC)
        fragColor = sd_render(gradientColor, BorderColor, dist, BorderWidth);
    } else if (sex == 1) { // TEXTURE & BLUR
        vec4 texColor = sampleTexture(TexCoord);
        vec4 baseColor = mix(texColor, gradientColor, Mix);
        baseColor.a *= Alpha;
        fragColor = sd_render(baseColor, BorderColor, dist, BorderWidth);
    } else if (sex == 2) { // RECT WITH BOTTOM POINTER
        vec4 texColor = sampleTexture(TexCoord);
        vec4 baseColor = mix(texColor, gradientColor, BorderWidth);
        baseColor.a *= gradientColor.a;
        fragColor = sd_render(baseColor, vec4(0.0), dist, 0.0);
    } else {
        fragColor = vec4(0, 0, 0, 0);
    }

    if (fragColor.a == 0.0) {
        discard;
    }
}
