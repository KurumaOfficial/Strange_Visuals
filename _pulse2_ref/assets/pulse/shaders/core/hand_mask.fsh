#version 330
#extension GL_ARB_separate_shader_objects : require

// 1.21.11: проход на весь экран пайплайном с vanilla core/screenquad; юниформы 1.21.4 собраны в блок HandMask
// (пишет HandLayers), ProjMat/ModelViewMat — ванильные Projection/DynamicTransforms.

layout(std140) uniform HandMask {
    vec2 screenSize;
    float block;
    int mainDrawn;
    int offDrawn;
};

// Маска покрытия рук: пиксель маски — клетка block×block кадра. R — основная рука,
// G — вторая. 4×4 билинейные выборки на стыках пар пикселей накрывают клетку целиком:
// один пиксель руки даёт в клетке не меньше четверти своей альфы.

layout(location = 0) out vec4 fragColor;

uniform sampler2D mainLayer;
uniform sampler2D offLayer;

void main() {
    vec2 origin = floor(gl_FragCoord.xy) * block;
    float stride = block * 0.25;
    float mainCover = 0.0;
    float offCover = 0.0;
    for (int y = 0; y < 4; y++) {
        for (int x = 0; x < 4; x++) {
            vec2 uv = (origin + (vec2(float(x), float(y)) + 0.5) * stride) / screenSize;
            mainCover = max(mainCover, texture(mainLayer, uv).a);
            offCover = max(offCover, texture(offLayer, uv).a);
        }
    }
    fragColor = vec4(mainDrawn == 1 ? mainCover : 0.0, offDrawn == 1 ? offCover : 0.0, 0.0, 1.0);
}
