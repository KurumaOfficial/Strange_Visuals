#version 330

uniform sampler2D FirstSampler;
uniform sampler2D SecondSampler;
uniform sampler2D DepthSampler;

layout(std140) uniform HandEffect {
    vec4 Colors[4];
    vec4 Values;
    vec4 Values2;
    vec2 Resolution;
    float Time;
    int Flags;
};

in vec2 texCoord;
out vec4 fragColor;

void main() {
    if (texture(DepthSampler, texCoord).r >= 0.9999) {
        discard;
    }
    vec3 base = texture(FirstSampler, texCoord).rgb;
    vec3 liquid = base * Values.y;
    vec3 solid = texture(SecondSampler, texCoord).rgb * Values.z;
    vec3 mixed;
    switch (Flags) {
        case 0: mixed = 0.5 * (liquid + solid); break;
        case 1: mixed = liquid + solid; break;
        case 2: mixed = liquid * solid; break;
        default: mixed = abs(liquid - solid); break;
    }
    fragColor = vec4(clamp(mix(base, mixed, Values.x), 0.0, 1.0), 1.0);
}
