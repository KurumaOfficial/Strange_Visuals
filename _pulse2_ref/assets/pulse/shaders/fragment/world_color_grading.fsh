#version 150

in vec2 uv;
out vec4 fragColor;

uniform sampler2D InSampler;
uniform vec3 Tint;
uniform float Vibrance;
uniform float Exposure;

void main() {
    vec4 src = texture(InSampler, uv);
    vec3 color = src.rgb;

    color *= exp2(Exposure);

    float luma = dot(color, vec3(0.299, 0.587, 0.114));
    float maxC = max(color.r, max(color.g, color.b));
    float minC = min(color.r, min(color.g, color.b));
    float sat = maxC - minC;
    float amount = Vibrance * (1.0 - sat);
    color = mix(vec3(luma), color, 1.0 + amount);

    fragColor = vec4(color * Tint, src.a);
}
