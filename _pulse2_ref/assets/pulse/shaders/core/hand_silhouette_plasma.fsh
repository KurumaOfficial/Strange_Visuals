#version 330
#extension GL_ARB_separate_shader_objects : require

// Hand silhouette shader (plasma variant).
layout(location = 0) in vec4 vertexColor;
layout(location = 1) in vec2 texCoord0;
layout(location = 2) in vec2 lightCoord;
uniform sampler2D Sampler0;
layout(location = 0) out vec4 fragColor;

vec3 plasmaEffect(vec2 uv, float t, vec3 baseColor) {
    vec2 p = uv * 4.0;

    float v = sin(p.x + t);
    v += sin(p.y + t * 0.5);
    v += sin((p.x + p.y + t) * 0.5);
    v += sin(length(p) + t);
    v = v * 0.5;

    vec3 color = baseColor * (0.5 + 0.5 * sin(v * 3.14159));
    color += baseColor * 0.3 * (0.5 + 0.5 * cos(v * 3.14159 + 2.0));

    return clamp(color, 0.0, 1.0);
}

void main() {
    vec4 itemSample = texture(Sampler0, texCoord0);
    if (itemSample.a < 0.1) discard;
    float time = (lightCoord.x + lightCoord.y * 256.0) * 0.005;
    vec2 screenUV = gl_FragCoord.xy / 600.0;
    vec3 effect = plasmaEffect(screenUV, time, vertexColor.rgb);
    fragColor = vec4(effect, vertexColor.a);
}
