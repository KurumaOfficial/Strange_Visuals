#version 330

// Kuruma shape: signed distance to a box with four independent corner radii.
// Coverage fades over one screen pixel on each side of the edge, widened outwards by the
// softness, so the same geometry draws crisp panels and soft shadows. A non-zero stroke
// turns the box into a ring of that width lying inside the edge.
//
// The border profiles draw a box the way a panel with a border is drawn in the reference style,
// in two passes: the fill, then a band centred on the edge. Inside, the band is solid up to two
// pixels short of its width and then fades; outside, it fades over the softness.

layout(std140) uniform DynamicTransforms {
    mat4 ModelViewMat;
    vec4 ColorModulator;
    vec3 ModelOffset;
    mat4 TextureMat;
};

in vec4 shapeColor;
in vec2 shapeLocal;
flat in vec2 shapeHalfSize;
flat in vec4 shapeRadii;
flat in float shapeSoftness;
flat in float shapeStroke;
flat in int shapeProfile;
flat in int shapeMode;

out vec4 fragColor;

// radii: x top-left, y top-right, z bottom-right, w bottom-left; GUI y grows downwards.
float boxDistance(vec2 point, vec2 halfSize, vec4 radii) {
    float radius = point.x < 0.0
        ? (point.y < 0.0 ? radii.x : radii.w)
        : (point.y < 0.0 ? radii.y : radii.z);
    radius = min(radius, min(halfSize.x, halfSize.y));
    vec2 corner = abs(point) - halfSize + radius;
    return min(max(corner.x, corner.y), 0.0) + length(max(corner, 0.0)) - radius;
}

float borderCoverage(float distance, float pixel) {
    float d = distance / pixel;
    float edge = 1.0 - smoothstep(-1.0, 1.0, d);
    float band = 1.0 - smoothstep(shapeStroke - 2.0, shapeStroke, abs(d));
    if (shapeProfile == 1) {
        if (edge < 0.49) {
            float softness = max(shapeSoftness, 0.001);
            return 1.0 - smoothstep(-softness, softness, d);
        }
        return edge * band;
    }
    return edge < 0.49 ? 0.0 : edge * edge * (1.0 - band);
}

// As boxDistance, without limiting the radius to the box: the style 2 style does not.
float unclampedBoxDistance(vec2 point, vec2 halfSize, vec4 radii) {
    float radius = point.x < 0.0
        ? (point.y < 0.0 ? radii.x : radii.w)
        : (point.y < 0.0 ? radii.y : radii.z);
    vec2 corner = abs(point) - halfSize + radius;
    return min(max(corner.x, corner.y), 0.0) + length(max(corner, 0.0)) - radius;
}

// The style 2 edges, all measured from the box shrunk by one GUI unit on every side:
// 1 a fill fading over the last softness units before that edge; 2 a line on it, stroke wide,
// fading one unit to either side; 3 a shadow only outside it, fading over stroke units.
float style2Coverage(int mode) {
    float d = unclampedBoxDistance(shapeLocal, shapeHalfSize - 1.0, shapeRadii);
    if (mode == 1) {
        return 1.0 - smoothstep(1.0 - shapeSoftness, 1.0, d);
    }
    if (mode == 2) {
        return smoothstep(-1.0 - shapeStroke, -shapeStroke, d) * (1.0 - smoothstep(0.0, 1.0, d));
    }
    if (d <= 0.0) {
        return 0.0;
    }
    float coverage = 1.0 - smoothstep(0.0, max(shapeStroke, 1.0), d);
    if (shapeSoftness > 0.0) {
        coverage = max(coverage, (1.0 - smoothstep(-shapeSoftness, shapeSoftness, d)) * 0.5);
    }
    return coverage;
}

void main() {
    if (shapeMode == -2) {
        // A round light: strongest at the centre, f * f * (0.6 + 0.4 * f) with f the share of the
        // way left to the edge of the circle the box holds.
        float left = 1.0 - clamp(length(shapeLocal) / max(shapeHalfSize.x, 0.0001), 0.0, 1.0);
        float light = left * left * (0.6 + 0.4 * left);
        if (light <= 0.002) {
            discard;
        }
        fragColor = vec4(shapeColor.rgb, shapeColor.a * light) * ColorModulator;
        return;
    }
    if (shapeMode == -1) {
        // A drop glow: full inside the box, fading to nothing over the stroke outside it.
        float glowDistance = max(boxDistance(shapeLocal, shapeHalfSize, shapeRadii), 0.0);
        float glowAlpha = shapeColor.a * (1.0 - smoothstep(0.0, max(shapeStroke, 0.001), glowDistance));
        if (glowAlpha <= 0.0) {
            discard;
        }
        fragColor = vec4(shapeColor.rgb, glowAlpha) * ColorModulator;
        return;
    }
    if (shapeMode != 0) {
        float style2Alpha = shapeColor.a * style2Coverage(shapeMode);
        if (style2Alpha <= 0.0) {
            discard;
        }
        fragColor = vec4(shapeColor.rgb, style2Alpha) * ColorModulator;
        return;
    }
    float distance = boxDistance(shapeLocal, shapeHalfSize, shapeRadii);
    // GUI units covered by one screen pixel, independent of the pose's scale and rotation.
    float pixel = max(length(dFdx(shapeLocal)), length(dFdy(shapeLocal)));
    float coverage;
    if (shapeProfile != 0) {
        coverage = borderCoverage(distance, pixel);
    } else {
        if (shapeStroke > 0.0) {
            distance = abs(distance + shapeStroke * 0.5) - shapeStroke * 0.5;
        }
        coverage = 1.0 - smoothstep(-pixel, shapeSoftness + pixel, distance);
    }
    float alpha = shapeColor.a * coverage;
    if (alpha <= 0.0) {
        discard;
    }
    // Half a colour step of noise keeps long gradients free of banding.
    float noise = fract(sin(dot(gl_FragCoord.xy, vec2(12.9898, 78.233))) * 43758.5453) - 0.5;
    fragColor = vec4(shapeColor.rgb + noise / 255.0, alpha) * ColorModulator;
}
