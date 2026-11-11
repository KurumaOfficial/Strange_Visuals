#version 330

layout(std140) uniform DynamicTransforms {
    mat4 ModelViewMat;
    vec4 ColorModulator;
    vec3 ModelOffset;
    mat4 TextureMat;
};

in vec2 localCoord;
flat in ivec2 arcUv1;
flat in ivec2 arcUv2;
in vec3 arcColor;
in vec4 vertexColor;

out vec4 fragColor;

#define PI 3.141592653589793
#define TWO_PI 6.283185307179586

void main() {
    float radius = float(arcUv1.y) / 10000.0;
    float thickness = float(arcUv2.x) / 10000.0;
    float startAngle = 0.0;
    float endAngle = min(radians(float(arcUv2.y) / 10.0), TWO_PI);

    float size = max(float(arcUv1.x), 1.0);
    vec2 point = localCoord * 2.0 - 1.0;
    float distance = length(point);
    // Soup's shader uses 6 physical pixels over a physical-pixel size vector. Kuruma passes
    // GUI-pixel sizes, so 3.0 keeps the same antialias width at GUI scale 2.
    float softness = 3.0 / max(1.0, length(vec2(size, size)));

    // Match Soup's one-sided edge ramps: the band starts fading in at `radius` and is fully
    // opaque at `radius + thickness - softness`, instead of widening past both edges.
    float inner = smoothstep(radius, radius + softness, distance);
    float outer = 1.0 - smoothstep(
        radius + thickness - softness,
        radius + thickness,
        distance
    );
    float bandAlpha = max(inner * outer, 0.0);

    float angle = atan(point.y, point.x) + PI;
    float angleAlpha;
    if (endAngle >= TWO_PI - 0.0001) {
        angleAlpha = 1.0;
    } else {
        // Soup pads the sweep by 0.1 rad and ramps inward from each cap, so partial arcs keep
        // the same angular falloff instead of growing by a full softness on both sides.
        float startAlpha = smoothstep(startAngle - 0.1, startAngle - 0.1 + softness, angle);
        float endAlpha = 1.0 - smoothstep(endAngle + 0.1 - softness, endAngle + 0.1, angle);
        angleAlpha = startAlpha * endAlpha;
    }

    float alpha = bandAlpha * angleAlpha;
    if (alpha <= 0.0) {
        discard;
    }

    float angleDegrees = degrees(angle);
    angleDegrees = angleDegrees >= 180.0
        ? (360.0 - angleDegrees) * 2.0
        : angleDegrees * 2.0;
    vec3 color2Rgb = clamp(arcColor * 0.5 + 0.5, 0.0, 1.0);
    vec4 color2 = vec4(color2Rgb, vertexColor.a);
    vec4 color = mix(vertexColor, color2, clamp(angleDegrees / 360.0, 0.0, 1.0));
    color.a *= alpha;
    if (color.a <= 0.0) {
        discard;
    }
    fragColor = color * ColorModulator;
}
