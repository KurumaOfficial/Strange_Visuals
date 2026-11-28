#version 330

// Kuruma frosted shape: a box that shows the scene behind it blurred, tinted by its colour.
// The blur reproduces style 1's panel look: a disc of 16 directions times 5 rings around the pixel,
// BLUR_RADIUS screen pixels wide, averaged with the pixel itself. The tint is laid over the blur the
// way style 1 composes it - blur weighted by the tint's transparency plus the full tint colour - with
// the tint's alpha doubled. Geometry and coverage are the shape shader's.

layout(std140) uniform DynamicTransforms {
    mat4 ModelViewMat;
    vec4 ColorModulator;
    vec3 ModelOffset;
    mat4 TextureMat;
};

uniform sampler2D Sampler0;

in vec4 shapeColor;
in vec2 shapeLocal;
flat in vec2 shapeHalfSize;
flat in vec4 shapeRadii;
flat in float shapeSoftness;
flat in float shapeStroke;
flat in int shapeMode;

out vec4 fragColor;

const float TAU = 6.28318530718;
const float BLUR_RADIUS = 20.0;
// Style 1 divides the 81 samples by 80; kept so the panels match its brightness.
const float BLUR_DIVISOR = 80.0;

float boxDistance(vec2 point, vec2 halfSize, vec4 radii) {
    float radius = point.x < 0.0
        ? (point.y < 0.0 ? radii.x : radii.w)
        : (point.y < 0.0 ? radii.y : radii.z);
    radius = min(radius, min(halfSize.x, halfSize.y));
    vec2 corner = abs(point) - halfSize + radius;
    return min(max(corner.x, corner.y), 0.0) + length(max(corner, 0.0)) - radius;
}

vec3 blurredScene() {
    vec2 resolution = vec2(textureSize(Sampler0, 0));
    vec2 uv = gl_FragCoord.xy / resolution;
    vec2 reach = BLUR_RADIUS / resolution;
    vec3 sum = texture(Sampler0, uv).rgb;
    for (int direction = 0; direction < 16; direction++) {
        float angle = TAU * float(direction) / 16.0;
        vec2 ray = vec2(cos(angle), sin(angle)) * reach;
        for (int ring = 1; ring <= 5; ring++) {
            sum += texture(Sampler0, uv + ray * (float(ring) * 0.2)).rgb;
        }
    }
    return sum / BLUR_DIVISOR;
}

// The style 4 style's backdrop blur: the same disc, written as its reference writes the loops, with
// float steps (2 pi / 16 and 0.2) accumulated until they pass 2 pi and 1. That accumulation decides
// how many directions and rings are taken, as in the reference; the sum is divided by 80 either way.
vec3 style4BlurredScene(float radius) {
    vec2 resolution = vec2(textureSize(Sampler0, 0));
    vec2 uv = gl_FragCoord.xy / resolution;
    vec2 multiplier = radius / resolution;
    vec3 average = texture(Sampler0, uv).rgb;
    const float DPI = 6.28318530718;
    const float STEP = DPI / 16.0;
    for (float d = 0.0; d < DPI; d += STEP) {
        for (float i = 0.2; i <= 1.0; i += 0.2) {
            average += texture(Sampler0, uv + vec2(cos(d), sin(d)) * multiplier * i).rgb;
        }
    }
    return average / 80.0;
}

void main() {
    float distance = boxDistance(shapeLocal, shapeHalfSize, shapeRadii);
    float pixel = max(length(dFdx(shapeLocal)), length(dFdy(shapeLocal)));
    float coverage = 1.0 - smoothstep(-pixel, shapeSoftness + pixel, distance);
    if (coverage <= 0.0) {
        discard;
    }
    if (shapeMode == 4 && shapeStroke > 0.0) {
        // The style 4 style's backdrop: its blur of the stroke's radius in screen pixels.
        fragColor = vec4(style4BlurredScene(shapeStroke), coverage * shapeColor.a) * ColorModulator;
        return;
    }
    if (shapeMode == 4) {
        // The blurred scene times the colour: the style 2 window's see-through backing (white,
        // untinted) or the eighth style's tinted glass. The colour's alpha fades it in and out.
        fragColor = vec4(blurredScene() * shapeColor.rgb, coverage * shapeColor.a) * ColorModulator;
        return;
    }
    vec3 color = blurredScene() * (1.0 - shapeColor.a) + shapeColor.rgb;
    fragColor = vec4(color, min(shapeColor.a * 2.0, 1.0) * coverage) * ColorModulator;
}
