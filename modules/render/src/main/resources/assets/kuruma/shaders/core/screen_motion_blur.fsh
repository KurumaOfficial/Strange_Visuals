#version 330

uniform sampler2D CurrentFrame;
uniform sampler2D AccumulatedFrame;

layout(std140) uniform MotionBlur {
    vec4 Persistence;
};

out vec4 fragColor;

void main() {
    ivec2 pixel = ivec2(gl_FragCoord.xy);
    vec3 scene = pow(texelFetch(CurrentFrame, pixel, 0).rgb, vec3(2.2));
    vec3 history = pow(texelFetch(AccumulatedFrame, pixel, 0).rgb, vec3(2.2));
    vec3 light = mix(scene, history, Persistence.x);
    fragColor = vec4(pow(light, vec3(1.0 / 2.2)), 1.0);
}
