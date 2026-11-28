#version 330
#extension GL_ARB_separate_shader_objects : require

// Target ESP "Сканер": видимая маска силуэта. Геометрия модели рисуется с depth-тестом
// против сцены (стены режут), а здесь дополнительно режется ванильной маской обводки —
// она текстурная и знает про прозрачные пиксели скина и предметов (меч, рукава).

layout(std140) uniform ScannerParams {
    vec4 ScanColor;
    vec4 Scan;
    vec4 Sizes;      // xy — размер маски обводки
    vec4 Misc;
};

uniform sampler2D MaskSampler; // ванильный entity outline framebuffer

layout(location = 0) in vec3 relPos;

layout(location = 0) out vec4 fragColor;

void main() {
    if (texture(MaskSampler, gl_FragCoord.xy / Sizes.xy).a < 0.1) {
        discard;
    }
    fragColor = vec4(1.0);
}
