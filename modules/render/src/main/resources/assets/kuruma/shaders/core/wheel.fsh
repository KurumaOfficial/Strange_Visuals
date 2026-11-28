#version 330

// Kuruma wheel: coverage of a ring sector, a whole ring or a disc by signed distance, inside
// positive, faded over about one screen pixel through the distance's screen-space derivative.
// A sector also keeps clear of its sides by the open angle: its distance to them is the arc
// length (half opening - |angle|) * radius, so the gap has the same angular width at every radius.

layout(std140) uniform DynamicTransforms {
    mat4 ModelViewMat;
    vec4 ColorModulator;
    vec3 ModelOffset;
    mat4 TextureMat;
};

in vec4 wheelColor;
in vec2 wheelLocal;
flat in float wheelInner;
flat in int wheelKind;
flat in float wheelOpen;

out vec4 fragColor;

float coverage(float sd) {
    float w = fwidth(sd);
    return clamp(sd / max(w, 1e-5) + 0.5, 0.0, 1.0);
}

void main() {
    float dist = length(wheelLocal);
    float cov;
    if (wheelKind == 2) {
        cov = coverage(1.0 - dist);
    } else {
        cov = coverage(min(dist - wheelInner, 1.0 - dist));
        if (wheelKind == 0) {
            float angle = abs(atan(wheelLocal.y, wheelLocal.x));
            cov *= coverage((wheelOpen - angle) * dist);
        }
    }
    vec4 color = wheelColor * ColorModulator;
    if (cov * color.a <= 0.0) {
        discard;
    }
    fragColor = vec4(color.rgb, color.a * cov);
}
