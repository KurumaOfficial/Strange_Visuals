#version 330

layout(std140) uniform ScannerParams {
    mat4 WorldMat;
    vec4 ScanColor;  // rgb — colour, a — fade in and out
    vec4 Scan;       // x — height of the scanner plane from the camera, y, z — half width of the bright core and the halo, blocks; w — gain
    vec4 Sizes;      // unused
    vec4 Misc;
};

// Target ESP scanner (ADR-0244): a glowing band over the target's model. The band is cut by the skin's
// own alpha (the reference cuts it by the outline mask, which the client has no copy of), so it stays off
// the transparent parts of the skin and the flat sword.
uniform sampler2D Sampler0;

in vec3 relPos;
in vec2 skinUv;
out vec4 fragColor;

void main() {
    if (texture(Sampler0, skinUv).a < 0.1) {
        discard;
    }
    float d = abs(relPos.y - Scan.x);
    float core = 1.0 - smoothstep(0.0, Scan.y, d);
    float halo = 1.0 - smoothstep(0.0, Scan.z, d);
    halo *= halo;
    float a = clamp(core + halo * 0.6, 0.0, 1.0) * ScanColor.a;
    if (a < 0.003) {
        discard;
    }
    // the core is whitened, the halo is the pure colour; premultiplied alpha
    vec3 rgb = mix(ScanColor.rgb, vec3(1.0), core * 0.7);
    fragColor = vec4(rgb * a * Scan.w, a);
}
