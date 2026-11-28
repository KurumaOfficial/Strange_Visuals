#version 330
#extension GL_ARB_separate_shader_objects : require

// Hand silhouette shader (cobweb variant).
layout(location = 0) in vec4 vertexColor;
layout(location = 1) in vec2 texCoord0;
layout(location = 2) in vec2 lightCoord;
uniform sampler2D Sampler0;
layout(location = 0) out vec4 fragColor;

const vec3 eps = vec3(0.001, 0., 0.);
const int iter = 64;
const float sq = 0.70710678;

float c(vec3 p) {
    vec3 q = abs(mod(p + vec3(cos(p.z*0.5), cos(p.x*0.5), cos(p.y*0.5)), 2.0) - 1.0);
    float a = q.x + q.y + q.z - min(min(q.x, q.y), q.z) - max(max(q.x, q.y), q.z);
    q = vec3(p.x+p.y, p.y+p.z, p.z+p.x) * sq;
    q = abs(mod(q, 2.0) - 1.0);
    float b = q.x + q.y + q.z - min(min(q.x, q.y), q.z) - max(max(q.x, q.y), q.z);
    return min(a, b);
}

vec3 n(vec3 p) {
    float o = c(p);
    return normalize(o - vec3(c(p - eps), c(p - eps.zxy), c(p - eps.yzx)));
}

vec3 cobwebEffect(vec2 screenUV, float t, vec3 baseColor) {
    vec2 screenSize = vec2(1920.0, 1080.0);
    float aspect = screenSize.x / screenSize.y;
    vec2 p = gl_FragCoord.xy / screenSize * 2.0 - 1.0;
    vec2 m = vec2(sin(t * 0.3) * 0.3, cos(t * 0.2) * 0.3);
    p.x *= aspect; m.x *= aspect;

    vec3 o = vec3(0., 0., t * 0.5);
    vec3 s = vec3(m, 0.);
    vec3 b = vec3(0.);
    vec3 d = vec3(p, 1.) / 32.;
    vec3 col = vec3(.5);
    vec3 a;

    for (int i = 0; i < iter; ++i) {
        float h = c(b + s + o);
        b += h * 10.0 * d;
        col += h;
    }
    col /= float(iter);
    a = n(b + s + o);
    float x = dot(a, col);

    col = (col + pow(x, 4.)) * (1. - col * .01) * baseColor;
    col *= b.z * 0.125;

    vec2 vig = p * 0.43;
    vig.y *= aspect;
    float vig_amount = 1.0 - length(vig) * 0.5;

    return col * 3.0 * vig_amount;
}

void main() {
    vec4 itemSample = texture(Sampler0, texCoord0);
    if (itemSample.a < 0.1) discard;
    float time = (lightCoord.x + lightCoord.y * 256.0) * 0.005;
    vec2 screenUV = gl_FragCoord.xy / 600.0;
    vec3 effect = cobwebEffect(screenUV, time, vertexColor.rgb);
    fragColor = vec4(effect, vertexColor.a);
}
