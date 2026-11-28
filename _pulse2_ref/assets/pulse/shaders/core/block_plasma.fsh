#version 330
#extension GL_ARB_separate_shader_objects : require

layout(location = 0) in vec4 vertexColor;
layout(location = 1) in vec2 texCoord;
layout(location = 0) out vec4 fragColor;

float plasma(vec2 uv, float t) {
    float v = 0.0;

    v += sin(uv.x * 10.0 + t);
    v += sin((uv.y * 10.0 + t) * 0.5);
    v += sin((uv.x * 10.0 + uv.y * 10.0 + t) * 0.5);

    vec2 c = uv * 10.0 - vec2(5.0);
    v += sin(sqrt(c.x * c.x + c.y * c.y + 1.0) + t);

    c = uv * 10.0 - vec2(5.0 + sin(t * 0.5) * 3.0, 5.0 + cos(t * 0.7) * 3.0);
    v += sin(sqrt(c.x * c.x + c.y * c.y + 1.0) + t * 1.5);

    return v * 0.2;
}

vec3 hsv2rgb(vec3 c) {
    vec4 K = vec4(1.0, 2.0 / 3.0, 1.0 / 3.0, 3.0);
    vec3 p = abs(fract(c.xxx + K.xyz) * 6.0 - K.www);
    return c.z * mix(K.xxx, clamp(p - K.xxx, 0.0, 1.0), c.y);
}

void main() {
    float time = texCoord.x;
    vec3 baseColorRgb = vertexColor.rgb;
    float alpha = vertexColor.a;

    vec2 uv = gl_FragCoord.xy / 600.0;

    float t = time * 0.8;

    float p = plasma(uv, t);

    float baseHue = 0.0;
    float baseSat = 0.0;
    float baseVal = max(max(baseColorRgb.r, baseColorRgb.g), baseColorRgb.b);

    if (baseVal > 0.0) {
        float minVal = min(min(baseColorRgb.r, baseColorRgb.g), baseColorRgb.b);
        baseSat = (baseVal - minVal) / baseVal;

        if (baseColorRgb.r >= baseColorRgb.g && baseColorRgb.r >= baseColorRgb.b) {
            baseHue = (baseColorRgb.g - baseColorRgb.b) / (baseVal - minVal + 0.001);
        } else if (baseColorRgb.g >= baseColorRgb.r && baseColorRgb.g >= baseColorRgb.b) {
            baseHue = 2.0 + (baseColorRgb.b - baseColorRgb.r) / (baseVal - minVal + 0.001);
        } else {
            baseHue = 4.0 + (baseColorRgb.r - baseColorRgb.g) / (baseVal - minVal + 0.001);
        }
        baseHue /= 6.0;
        if (baseHue < 0.0) baseHue += 1.0;
    }

    float flowHue = baseHue + p * 0.15 + sin(time * 0.3) * 0.05;
    // Насыщенность не выше, чем у самого цвета: у белого и серого оттенка нет (выходит 0 —
    // красный), и градиент цвета клиента через белый мигал в заливке красным. От 20% — как было.
    float flowSat = (0.7 + sin(p * 3.14159) * 0.3) * smoothstep(0.0, 0.2, baseSat);
    float flowVal = 0.8 + p * 0.4;

    vec3 color = hsv2rgb(vec3(flowHue, flowSat, flowVal));

    float glow = pow(abs(sin(p * 3.14159 * 2.0)), 2.0) * 0.5;
    color += baseColorRgb * glow;

    float pulse = 0.8 + sin(time * 2.0 + p * 5.0) * 0.2;
    color *= pulse;

    color = clamp(color, 0.0, 1.0);

    float finalAlpha = alpha * (0.3 + abs(sin(p * 3.14159)) * 0.4);

    fragColor = vec4(color, finalAlpha);
}
