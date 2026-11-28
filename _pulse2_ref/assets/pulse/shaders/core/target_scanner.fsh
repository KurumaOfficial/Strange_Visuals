#version 330
#extension GL_ARB_separate_shader_objects : require

// Target ESP "Сканер": светящаяся полоса по модели цели.

layout(std140) uniform ScannerParams {
    vec4 ScanColor;  // rgb — цвет клиента, a — анимация появления
    vec4 Scan;       // x — плоскость сканера по Y (притянутое камера-относительное пространство, как relPos),
                     // y, z — полуширина яркого ядра и ореола, блоки; w — усиление цвета для glow-буфера
    vec4 Sizes;      // zw — размер текущего буфера (главный кадр или glow) — для uv по gl_FragCoord
    vec4 Misc;
};

// Ванильная маска обводки цели — текстурный силуэт; полоса обрезается по нему,
// иначе на плоском мече и прозрачных рукавах она рисовалась бы по всему квадy
uniform sampler2D MaskSampler;

layout(location = 0) in vec3 relPos;
layout(location = 0) out vec4 fragColor;

void main() {
    if (texture(MaskSampler, gl_FragCoord.xy / Sizes.zw).a < 0.1) {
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
    // ядро выбелено, ореол — чистый цвет; premultiplied alpha
    vec3 rgb = mix(ScanColor.rgb, vec3(1.0), core * 0.7);
    fragColor = vec4(rgb * a * Scan.w, a);
}
