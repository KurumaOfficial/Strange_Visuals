#version 330

// Camera motion blur. Each pixel is carried, by its depth, to where the previous frame's camera
// saw it; the colour is then averaged along the path between the two, sixteen taps, the taps
// weighed up by their brightness so highlights streak. The path is softly capped at 0.08 of the
// screen, and interleaved gradient noise shifts the taps per pixel instead of banding.

uniform sampler2D SceneSampler;
uniform sampler2D DepthSampler;

layout(std140) uniform CameraBlur {
    mat4 Reprojection;
    vec4 Scale;
};

in vec2 texCoord;

out vec4 fragColor;

const int TAPS = 16;
const float CAP = 0.08;
const vec3 LUMA = vec3(0.2126, 0.7152, 0.0722);

vec2 previousPosition(vec2 uv, out bool valid) {
    float depth = texture(DepthSampler, uv).r;
    vec4 clip = Reprojection * vec4(uv * 2.0 - 1.0, depth * 2.0 - 1.0, 1.0);
    valid = clip.w > 0.0;
    return clip.xy / clip.w * 0.5 + 0.5;
}

void main() {
    vec4 here = texture(SceneSampler, texCoord);
    bool valid;
    vec2 before = previousPosition(texCoord, valid);
    if (!valid) {
        fragColor = here;
        return;
    }
    vec2 path = (texCoord - before) * Scale.x;
    float reach = length(path);
    if (reach < 0.0002) {
        fragColor = here;
        return;
    }
    path *= CAP * tanh(reach / CAP) / reach;
    float shift = fract(52.9829189 * fract(dot(gl_FragCoord.xy, vec2(0.06711056, 0.00583715))));
    vec3 sum = vec3(0.0);
    float weights = 0.0;
    for (int tap = 0; tap < TAPS; tap++) {
        vec3 color = texture(SceneSampler, texCoord + path * ((float(tap) + shift) / float(TAPS) - 0.5)).rgb;
        // Squared for an approximately linear light, weighed by brightness.
        vec3 light = color * color;
        float weight = 1.0 + 4.0 * dot(light, LUMA);
        sum += light * weight;
        weights += weight;
    }
    fragColor = vec4(sqrt(sum / weights), here.a);
}
