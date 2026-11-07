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
    float softness = 6.0 / max(1.0, length(vec2(size, size)));

    float inner = smoothstep(radius - softness, radius + softness, distance);
    float outer = 1.0 - smoothstep(
        radius + thickness - softness,
        radius + thickness + softness,
        distance
    );
    float bandAlpha = max(inner * outer, 0.0);

    float angle = atan(point.y, point.x) + PI;
    float angleAlpha;
    if (endAngle >= TWO_PI - 0.0001) {
        angleAlpha = 1.0;
    } else {
        float startAlpha = smoothstep(startAngle - softness, startAngle + softness, angle);
        float endAlpha = 1.0 - smoothstep(endAngle - softness, endAngle + softness, angle);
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
