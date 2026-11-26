#version 330

uniform sampler2D SceneColor;
uniform sampler2D SceneDepth;

layout(std140) uniform Lens {
    mat4 Unproject;
    mat4 Project;
    vec4 Frame;
    vec4 Tint;
    // A world-relative center and front radius, then width, envelope and amplitude.
    vec4 Crest[16];
};

in vec2 texCoord;
out vec4 fragColor;

vec2 screenPosition(vec4 clip) {
    return clip.xy / clip.w * 0.5 + 0.5;
}

void main() {
    vec4 scene = texture(SceneColor, texCoord);
    float depth = texture(SceneDepth, texCoord).r;
    if (depth >= 0.99999) {
        fragColor = scene;
        return;
    }

    vec4 samplePoint = Unproject * vec4(2.0 * vec3(texCoord, depth) - 1.0, 1.0);
    if (abs(samplePoint.w) < 0.00001) {
        fragColor = scene;
        return;
    }
    vec3 surface = samplePoint.xyz / samplePoint.w;
    float bend = 0.0;
    float illumination = 0.0;
    for (int i = 0; i < int(Frame.w); ++i) {
        vec4 origin = Crest[i * 2];
        vec3 wave = Crest[i * 2 + 1].xyz;
        vec3 offset = surface - origin.xyz;
        float radial = (length(offset.xz) - origin.w) / wave.x;
        if (abs(radial) > 3.0) {
            continue;
        }
        float response = wave.y * exp(-radial * radial - 0.18 * abs(offset.y));
        bend -= sin(radial * 3.14159265) * response * wave.z * 0.6;
        illumination += response;
    }
    if (illumination <= 0.0003) {
        fragColor = scene;
        return;
    }

    vec4 warped = Project * vec4(surface + vec3(0.0, bend, 0.0), 1.0);
    if (warped.w <= 0.0001) {
        fragColor = scene;
        return;
    }
    vec2 center = screenPosition(warped);
    vec4 below = Project * vec4(surface - vec3(0.0, 1.0, 0.0), 1.0);
    vec2 axis = below.w > 0.0001 ? screenPosition(below) - texCoord : vec2(0.0);
    float magnitude = length(axis);
    axis = magnitude > 0.00001 ? axis / magnitude : vec2(0.0, 1.0);
    float crest = min(illumination, 1.0);
    vec2 separation = 5.0 * crest * axis / Frame.xy;
    vec3 spectrum = vec3(texture(SceneColor, center + separation).r, texture(SceneColor, center).g,
                         texture(SceneColor, center - separation).b);
    fragColor = vec4(spectrum + Tint.rgb * (0.25 * crest), scene.a);
}
