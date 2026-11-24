#version 330

// Soap bubbles painted over the finished world: each refracts what lies behind it through a
// wobbling film, with a thin-film sheen and two specular highlights. A bubble is drawn only where
// the camera ray meets it before the depth buffer's surface.

uniform sampler2D SceneColor;
uniform sampler2D SceneDepth;
layout(std140) uniform Lens {
    vec4 Frame;          // width, height, seconds, count
    vec4 Tint;           // rgb
    vec4 Spot[8];        // camera-relative centre, radius
    vec4 Phase[8];       // strength, bend, age 0..1, unused
    mat4 Unproject;      // inverse of projection x view
    mat4 Project;        // projection x view
};

in vec2 texCoord;
out vec4 fragColor;

float pointHash(vec3 point) {
    return fract(sin(dot(point, vec3(127.1, 311.7, 74.7))) * 43758.5453);
}

float valueNoise3(vec3 at) {
    vec3 base = floor(at);
    vec3 t = fract(at);
    t = t * t * (3.0 - 2.0 * t);
    float c000 = pointHash(base);
    float c100 = pointHash(base + vec3(1.0, 0.0, 0.0));
    float c010 = pointHash(base + vec3(0.0, 1.0, 0.0));
    float c110 = pointHash(base + vec3(1.0, 1.0, 0.0));
    float c001 = pointHash(base + vec3(0.0, 0.0, 1.0));
    float c101 = pointHash(base + vec3(1.0, 0.0, 1.0));
    float c011 = pointHash(base + vec3(0.0, 1.0, 1.0));
    float c111 = pointHash(base + vec3(1.0, 1.0, 1.0));
    return mix(mix(mix(c000, c100, t.x), mix(c010, c110, t.x), t.y),
               mix(mix(c001, c101, t.x), mix(c011, c111, t.x), t.y), t.z);
}

// Interference of a film of the given thickness, 0.1..1.
float interference(float thickness) {
    return 0.55 + 0.45 * cos(6.2831853 * thickness);
}

void main() {
    float depth = texture(SceneDepth, texCoord).r;
    vec3 scene = texture(SceneColor, texCoord).rgb;
    vec4 world = Unproject * vec4(texCoord * 2.0 - 1.0, min(depth, 0.99999) * 2.0 - 1.0, 1.0);
    vec3 surface = world.xyz / world.w;
    float away = length(surface);
    vec3 dir = surface / max(away, 0.0001);
    if (depth > 0.99999) {
        away = 4096.0;
    }
    float seconds = Frame.z;
    vec3 color = scene;
    int count = int(Frame.w + 0.5);

    for (int i = 0; i < 8; i++) {
        if (i >= count) {
            break;
        }
        vec3 centre = Spot[i].xyz;
        float radius = Spot[i].w;
        float strength = Phase[i].x;
        float bend = Phase[i].y;
        float age = Phase[i].z;
        if (radius <= 0.0 || strength <= 0.003) {
            continue;
        }

        float along = dot(dir, centre);
        float c = dot(centre, centre) - radius * radius;
        float under = along * along - c;
        if (under <= 0.0) {
            continue;
        }
        float root = sqrt(under);
        float entry = along - root;
        float exit_ = along + root;
        if (exit_ <= 0.0 || entry >= away) {
            continue;
        }
        entry = max(entry, 0.0);

        vec3 hit = dir * entry;
        vec3 normal = normalize(hit - centre);
        vec3 wobble = vec3(
            valueNoise3(normal * 3.1 + vec3(0.0, seconds * 0.55, 0.0)),
            valueNoise3(normal * 3.4 + vec3(seconds * 0.45, 0.0, 2.7)),
            valueNoise3(normal * 2.9 + vec3(5.1, 0.0, seconds * 0.5))) - 0.5;
        normal = normalize(normal + wobble * 0.22);

        float facing = clamp(abs(dot(normal, dir)), 0.0, 1.0);
        float grazing = 1.0 - facing;
        float drain = 0.55 + normal.y * 0.28 + age * 0.5;
        float crawl = valueNoise3(normal * 2.2 + vec3(seconds * 0.25, seconds * 0.18, 0.0)) * 0.5;
        float thickness = (drain + crawl) / max(0.22, facing);
        vec3 sheen = Tint.rgb * (0.7 + 0.6 * interference(thickness));

        // Through the film and out again, water's index of refraction.
        vec3 inside = refract(dir, normal, 1.0 / 1.34);
        float chord = -2.0 * dot(inside, hit - centre);
        vec3 leaving = hit + inside * max(chord, 0.001);
        vec3 leavingNormal = normalize(leaving - centre);
        vec3 bent = refract(inside, -leavingNormal, 1.34);
        if (dot(bent, bent) < 0.0001) {
            bent = reflect(inside, -leavingNormal);
        }
        bent = normalize(mix(dir, bent, clamp(bend * 26.0, 0.0, 1.0)));

        float reach = max(1.0, min(away, 48.0) - entry) * (1.0 + entry * 0.45);
        vec4 landed = Project * vec4(leaving + bent * reach, 1.0);
        vec2 seen = landed.w > 0.0001 ? landed.xy / landed.w * 0.5 + 0.5 : texCoord;
        vec3 behind = texture(SceneColor, clamp(seen, vec2(0.002), vec2(0.998))).rgb;

        float edge = pow(grazing, 2.4);
        float presence = strength * (0.62 + edge * 0.38);
        vec3 wall = mix(behind, behind * 0.92 + sheen * 0.4, clamp(0.1 + edge, 0.0, 1.0));
        vec3 key = normalize(vec3(-0.4, 0.75, -0.5));
        vec3 fill = normalize(vec3(0.6, 0.3, 0.6));
        vec3 mirrored = reflect(dir, normal);
        float highlight = pow(max(dot(mirrored, key), 0.0), 90.0)
            + pow(max(dot(mirrored, fill), 0.0), 40.0) * 0.35;

        color = mix(color, wall, presence);
        color += sheen * edge * strength * 0.35;
        color += Tint.rgb * edge * strength * 0.25;
        color += vec3(1.0) * highlight * strength;
    }
    fragColor = vec4(color, 1.0);
}
