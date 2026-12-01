#version 330

// Style 6's progress ring around an item icon, from the 2.0 reference's progress_ring.fsh: bottom to
// top, a level inside the circle rising with the progress, the track, a soft glow of the arc, the arc
// clockwise from the top with rounded ends, and the completion flash. Everything is in screen pixels
// so the edges are equally sharp at any scale; the layers are composed premultiplied and turned back
// to straight alpha at the end.
//
// The formulas below are the reference's, in one pass as there; only the inputs differ: the
// reference's uniforms arrive through the vertex (see style6_progress_ring.vsh), and the GUI units of
// the quad are turned into screen pixels with the derivative of the position.

layout(std140) uniform DynamicTransforms {
    mat4 ModelViewMat;
    vec4 ColorModulator;
    vec3 ModelOffset;
    mat4 TextureMat;
};

in vec2 ringLocal;
flat in vec4 ringArc;
flat in vec4 ringTrack;
flat in vec2 ringSize;
flat in vec2 ringAmount;
flat in float ringTime;
flat in float ringOpacity;

out vec4 fragColor;

const float TAU = 6.2831853;
const float EDGE = 0.75;           // half width of the edge's smoothing, px
const float INNER_GAP = 1.5;       // gap between the ring and the level, px
const float LEVEL_ALPHA = 0.38;    // density of the level
const float CREST_ALPHA = 0.26;    // light crest of the level's surface
const float GLOW_ALPHA = 0.40;

vec4 over(vec4 top, vec4 bottom) {
    return top + bottom * (1.0 - top.a);
}

vec4 layer(vec3 rgb, float alpha) {
    return vec4(rgb * alpha, alpha);
}

float fill(float signedDistance) {
    return 1.0 - smoothstep(-EDGE, EDGE, signedDistance);
}

void main() {
    // GUI units covered by one screen pixel, independent of the pose's scale.
    float pixel = max(length(dFdx(ringLocal)), length(dFdy(ringLocal)));
    vec2 p = ringLocal / pixel;
    float radius = ringSize.x / pixel;
    float thickness = ringSize.y / pixel;
    float progress = ringAmount.x;
    float flash = ringAmount.y;
    float time = ringTime;
    float opacity = ringOpacity;
    vec4 color = ringArc;
    vec4 track = ringTrack;
    float dist = length(p);
    float amount = clamp(progress, 0.0, 1.0);
    float ringAlpha = fill(abs(dist - radius) - thickness * 0.5);
    vec4 result = vec4(0.0);

    // The level: rises from the bottom, its surface rippling, still at the bottom and the top -
    // otherwise the wave would stick out of the empty circle and keep it from filling completely.
    float inner = radius - thickness * 0.5 - INNER_GAP;
    float insideAlpha = fill(dist - inner);
    float surface = mix(inner, -inner, amount);
    float swell = smoothstep(0.0, 0.08, amount) * (1.0 - smoothstep(0.92, 1.0, amount));
    float wave = (sin(p.x * 0.24 + time * 3.2) * 0.9 + sin(p.x * 0.13 - time * 2.1) * 0.7) * swell;
    float depth = p.y - (surface + wave);
    float bodyAlpha = smoothstep(-EDGE, EDGE, depth) * insideAlpha * smoothstep(0.0, 0.02, amount);
    float crestAlpha = (1.0 - smoothstep(0.0, 1.5, abs(depth))) * insideAlpha * swell;
    result = over(layer(color.rgb, bodyAlpha * LEVEL_ALPHA), result);
    result = over(layer(mix(color.rgb, vec3(1.0), 0.35), crestAlpha * CREST_ALPHA), result);

    result = over(layer(track.rgb, ringAlpha * track.a), result);

    // Clockwise from the top. The screen's y points down, hence -p.y.
    float theta = atan(p.x, -p.y);
    if (theta < 0.0) theta += TAU;
    float sweep = amount * TAU;

    // Distance to the arc's middle line: on its angle to the circle, past it to the nearer end.
    vec2 tailPoint = vec2(0.0, -radius);
    vec2 headPoint = radius * vec2(sin(sweep), -cos(sweep));
    float toTail = length(p - tailPoint);
    float toHead = length(p - headPoint);
    float arcDist;
    float along;
    if (theta <= sweep) {
        arcDist = abs(dist - radius);
        along = theta / max(sweep, 1e-4);
    } else {
        arcDist = min(toTail, toHead);
        along = toTail < toHead ? 0.0 : 1.0;
    }

    // At zero progress the rounded end must not stay behind as a dot on the track.
    float start = smoothstep(0.0, 0.02, amount);
    float arcAlpha = fill(arcDist - thickness * 0.5) * start;

    float outside = max(arcDist - thickness * 0.5, 0.0);
    float sigma = thickness * 0.95;
    float glow = exp(-outside * outside / (2.0 * sigma * sigma)) * GLOW_ALPHA * start;
    result = over(layer(color.rgb, glow * (1.0 - arcAlpha)), result);

    // The tail darker, the head lighter, so the direction shows; a light highlight at the head.
    vec3 arcColor = mix(color.rgb * 0.8, color.rgb, smoothstep(0.0, 0.9, along));
    float head = exp(-toHead * toHead / (thickness * thickness * 1.4));
    arcColor = mix(arcColor, vec3(1.0), head * 0.42);
    result = over(layer(arcColor, arcAlpha), result);

    if (flash > 0.0) {
        float burst = (1.0 - flash) * (1.0 - flash);
        float flashRadius = radius + flash * thickness * 2.4;
        float flashWidth = thickness * mix(1.1, 0.25, flash);
        float flashRing = fill(abs(dist - flashRadius) - flashWidth * 0.5);
        vec3 flashColor = mix(color.rgb, vec3(1.0), 0.45);
        result = over(layer(flashColor, flashRing * burst), result);
        result = over(layer(flashColor, insideAlpha * burst * 0.30), result);
    }

    result *= opacity;
    if (result.a <= 0.0) discard;
    fragColor = vec4(result.rgb / result.a, result.a) * ColorModulator;
}
