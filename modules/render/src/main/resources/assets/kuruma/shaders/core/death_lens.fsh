#version 330

// Death effects painted over the finished world: a gateway sphere with a grid shell and a
// shock ring, or a funnel of swirling bands marched through. Each is added onto the scene where
// the camera ray reaches it before the depth buffer's surface.

uniform sampler2D SceneColor;
uniform sampler2D SceneDepth;
layout(std140) uniform Lens {
    vec4 Frame;          // width, height, seconds, count
    vec4 Tint;           // rgb
    vec4 Spot[4];        // camera-relative centre, size
    vec4 Phase[4];       // progress 0..1, 0 gateway / 1 funnel, funnel height, unused
    mat4 Unproject;      // inverse of projection x view
};

in vec2 texCoord;
out vec4 fragColor;

const float PI = 3.14159265;

float cellHash(vec2 cell) {
    cell = fract(cell * vec2(443.8975, 397.2973));
    cell += dot(cell, cell + 19.19);
    return fract(cell.x * cell.y);
}

float pointHash(vec3 point) {
    return fract(sin(dot(point, vec3(127.1, 311.7, 74.7))) * 43758.5453);
}

float valueNoise2(vec2 at) {
    vec2 base = floor(at);
    vec2 t = fract(at);
    t = t * t * (3.0 - 2.0 * t);
    return mix(mix(cellHash(base), cellHash(base + vec2(1.0, 0.0)), t.x),
               mix(cellHash(base + vec2(0.0, 1.0)), cellHash(base + vec2(1.0, 1.0)), t.x), t.y);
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

float layered2(vec2 at) {
    float sum = 0.0;
    float weight = 0.5;
    for (int octave = 0; octave < 3; octave++) {
        sum += weight * valueNoise2(at);
        at *= 2.07;
        weight *= 0.5;
    }
    return sum;
}

float layered3(vec3 at) {
    float sum = 0.0;
    float weight = 0.5;
    for (int octave = 0; octave < 3; octave++) {
        sum += weight * valueNoise3(at);
        at *= 2.11;
        weight *= 0.5;
    }
    return sum;
}

vec3 spinY(vec3 v, float angle) {
    float c = cos(angle);
    float s = sin(angle);
    return vec3(v.x * c - v.z * s, v.y, v.x * s + v.z * c);
}

// Fades in over the first tenth (gateway) or twelfth (funnel), out from 62 % of the life.
float lifeCurve(float progress, float rise) {
    return smoothstep(0.0, rise, progress) * (1.0 - smoothstep(0.62, 1.0, progress));
}

vec3 gateway(vec3 dir, float away, vec3 centre, float size, float progress, float seconds, vec3 tint) {
    float alive = lifeCurve(progress, 0.10);
    if (alive <= 0.002) {
        return vec3(0.0);
    }
    float radius = size * (0.35 + 0.65 * smoothstep(0.0, 0.32, progress)) * (0.94 + 0.06 * sin(seconds * 3.1));
    float along = dot(dir, centre);
    if (along <= 0.0) {
        return vec3(0.0);
    }
    float missSq = max(dot(centre, centre) - along * along, 0.0);
    float miss = sqrt(missSq);
    float open = step(along - radius, away);
    if (open <= 0.0 && miss > radius * 3.0) {
        return vec3(0.0);
    }

    vec3 light = vec3(0.0);
    float core = exp(-pow(miss / max(radius, 0.001), 2.0) * 2.6);
    light += tint * core * 0.5 * alive * open;
    light += vec3(1.0) * pow(core, 6.0) * (1.2 - 0.7 * progress) * alive * open;

    if (miss < radius && open > 0.0) {
        float half_ = sqrt(max(radius * radius - missSq, 0.0));
        float entry = along - half_;
        if (entry > 0.0 && entry < away) {
            vec3 normal = normalize(dir * entry - centre);
            vec3 turned = spinY(normal, seconds * 0.45);
            float meridian = fract(atan(turned.z, turned.x) * (14.0 / (2.0 * PI)) + seconds * 0.05);
            float parallel = fract(asin(clamp(turned.y, -1.0, 1.0)) * (9.0 / PI));
            float grid = max(smoothstep(0.90, 1.0, max(meridian, 1.0 - meridian)),
                             smoothstep(0.93, 1.0, max(parallel, 1.0 - parallel)));
            float threads = smoothstep(0.52, 0.86, layered3(turned * 3.4 + vec3(0.0, seconds * 0.7, 0.0)));
            float sparks = smoothstep(0.88, 1.0, layered3(turned * 11.0 - vec3(0.0, seconds * 1.6, 0.0)));
            float edge = pow(1.0 - abs(dot(normal, dir)), 3.2);
            vec3 shell = tint * (grid * 0.9 + threads * 0.55 + edge * 1.1)
                + vec3(1.0) * (sparks * 0.5 + edge * edge * 0.35);
            light += shell * alive;
        }
    }

    float waveAt = radius * (1.0 + 2.6 * progress);
    float wave = exp(-pow((miss - waveAt) / (radius * 0.14), 2.0));
    light += tint * wave * (1.0 - progress) * 0.9 * alive * step(along, away);
    return light;
}

vec3 funnel(vec3 dir, float away, vec3 centre, float size, float progress, float height, float seconds, vec3 tint) {
    float alive = lifeCurve(progress, 0.08);
    if (alive <= 0.002) {
        return vec3(0.0);
    }
    float wide = size * 1.15;
    float tall = height;

    // The part of the ray inside a cylinder of radius 2.1 x width round the centre.
    float bound = wide * 2.1;
    vec2 flatDir = dir.xz;
    float a = dot(flatDir, flatDir);
    if (a < 1.0e-8) {
        return vec3(0.0);
    }
    float b = -dot(flatDir, centre.xz);
    float c = dot(centre.xz, centre.xz) - bound * bound;
    float under = b * b - a * c;
    if (under <= 0.0) {
        return vec3(0.0);
    }
    float root = sqrt(under);
    float enter = (-b - root) / a;
    float leave = (-b + root) / a;
    if (leave <= 0.0) {
        return vec3(0.0);
    }
    enter = max(enter, 0.05);
    if (abs(dir.y) > 1.0e-5) {
        float atFoot = (centre.y - 0.0) / dir.y;
        float atTop = (centre.y + tall) / dir.y;
        enter = max(enter, min(atFoot, atTop));
        leave = min(leave, max(atFoot, atTop));
    } else if (centre.y > 0.0 || centre.y + tall < 0.0) {
        return vec3(0.0);
    }
    leave = min(leave, away);
    if (leave <= enter) {
        return vec3(0.0);
    }

    float grown = smoothstep(0.0, 0.30, progress);
    float top = tall * (0.15 + 0.85 * grown);
    const int MARCHES = 26;
    float stride = (leave - enter) / float(MARCHES);
    float offset = cellHash(gl_FragCoord.xy + vec2(seconds)) * stride;
    vec3 gathered = vec3(0.0);
    float opacity = 0.0;
    for (int i = 0; i < MARCHES; i++) {
        float t = enter + stride * float(i) + offset;
        if (t > leave || opacity > 0.98) {
            break;
        }
        vec3 at = dir * t;
        float up = at.y - centre.y;
        if (up < 0.0 || up > top) {
            continue;
        }
        float h = up / max(tall, 0.001);
        vec2 rel = at.xz - centre.xz;
        float span = wide * mix(0.10, 1.0, pow(h, 1.35));
        float r = length(rel) / max(span, 1.0e-4);
        float wall = exp(-pow((r - 0.78) / 0.30, 2.0)) * (1.0 - smoothstep(1.35, 1.95, r));
        float angle = atan(rel.y, rel.x);
        float swirl = layered2(vec2(angle * 1.7 + h * 5.5 - seconds * 2.4, h * 4.2 - seconds * 1.1));
        float bands = smoothstep(0.30, 0.78, swirl);
        float lip = 1.0 - smoothstep(top - tall * 0.12, top, up);
        float foot = smoothstep(0.0, tall * 0.05, up);
        float density = wall * bands * lip * foot;
        float throat = exp(-r * r * 5.5) * lip * foot * (0.5 + 0.5 * sin(seconds * 3.0 + h * 9.0));
        float take = (density * 0.55 + throat * 0.5) * stride * 2.4 * alive;
        vec3 shade = tint * (0.55 + 0.45 * bands) + vec3(1.0) * throat * 0.6;
        gathered += shade * take * (1.0 - opacity);
        opacity += take;
    }

    float ringAt = wide * (0.6 + 2.4 * progress);
    float along = dot(dir, centre);
    float miss = sqrt(max(dot(centre, centre) - along * along, 0.0));
    float ring = exp(-pow((miss - ringAt) / (wide * 0.16), 2.0)) * (1.0 - progress);
    gathered += tint * ring * 0.5 * alive * step(along, away) * step(0.0, along);
    return gathered;
}

void main() {
    float depth = texture(SceneDepth, texCoord).r;
    vec3 color = texture(SceneColor, texCoord).rgb;
    vec4 world = Unproject * vec4(texCoord * 2.0 - 1.0, min(depth, 0.99999) * 2.0 - 1.0, 1.0);
    vec3 surface = world.xyz / world.w;
    float away = length(surface);
    vec3 dir = surface / max(away, 0.0001);
    if (depth > 0.99999) {
        away = 4096.0;
    }
    int count = int(Frame.w + 0.5);
    for (int i = 0; i < 4; i++) {
        if (i >= count) {
            break;
        }
        float size = Spot[i].w;
        float progress = Phase[i].x;
        if (size <= 0.0 || progress >= 1.0) {
            continue;
        }
        if (Phase[i].y < 0.5) {
            color += gateway(dir, away, Spot[i].xyz, size, progress, Frame.z, Tint.rgb);
        } else {
            color += funnel(dir, away, Spot[i].xyz, size, progress, Phase[i].z, Frame.z, Tint.rgb);
        }
    }
    fragColor = vec4(color, 1.0);
}
