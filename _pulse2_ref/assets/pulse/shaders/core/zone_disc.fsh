#version 330
#extension GL_ARB_separate_shader_objects : require

// Кольцо стилизованного круга. Ширины линий — в пикселях через fwidth, поэтому кольцо
// не рассыпается, даже когда на него смотрят почти с ребра.
// 1.21.11: рисуется пайплайном StyledZones через VertexBatch — юниформы 1.21.4 собраны в блок
// ZoneParams, ViewMat вошёл в ModelViewMat (DynamicTransforms).

layout(std140) uniform ZoneParams {
    vec4 ZoneColor;  // цвет зоны
    vec4 Viewport;   // x, y, ширина, высота
    vec4 Widths;     // полуширина квада, ядро, свечение (px), радиус круга (блоки)
    vec4 Anim;       // время, фаза волны, стиль, вид
};

layout(location = 0) in vec2 local;


layout(location = 0) out vec4 fragColor;

float gauss(float x) {
    return exp(-x * x);
}

vec3 hueRotate(vec3 c, float a) {
    const vec3 k = vec3(0.57735);
    float ca = cos(a);
    return c * ca + cross(k, c) * sin(a) + k * dot(k, c) * (1.0 - ca);
}

float r;   // расстояние от центра, блоки
float fw;  // блоков на пиксель вдоль радиуса

// окружность радиуса radius шириной widthPx пикселей
float ringAt(float radius, float widthPx) {
    return 1.0 - smoothstep(widthPx * 0.5 - 0.5, widthPx * 0.5 + 0.5, abs(r - radius) / fw);
}

void main() {
    vec3 c = ZoneColor.rgb;
    r = length(local);
    fw = max(fwidth(r), 1e-6);
    float rd = r - Widths.w;
    float ang = atan(local.y, local.x);
    float inside = 1.0 - smoothstep(-fw, fw, rd);

    // Волна-скан: из центра к краю вылетает второе кольцо, замедляясь, и гаснет у края.
    // За фронтом тянется затухающий след — как от луча сканера.
    float front = Widths.w * (1.0 - pow(1.0 - Anim.y, 3.0));
    float envelope = smoothstep(0.0, 0.06, Anim.y) * (1.0 - smoothstep(0.7, 1.0, Anim.y));
    float frontSoft = gauss((r - front) / 0.3) * envelope;
    float behind = 1.0 - smoothstep(front - fw, front + fw, r);
    float wake = behind * exp(-(front - r) * 1.2) * envelope * inside;

    float a = 0.0;
    float g = 0.0;
    float white = 0.0;

    if (int(Anim.z + 0.5) == 1) {
        // Неон: плотное кольцо с ореолом, вылетающее кольцо светится так же
        float core = ringAt(Widths.w, 2.5);
        float innerGlow = inside * (0.025 + exp(-(Widths.w - r) * 1.3) * 0.12);
        float wave = ringAt(front, 2.5) * envelope;
        a = core + innerGlow * 0.6 + wave * 0.9;
        g = gauss(rd / 0.32) * 0.5 + innerGlow * 0.4 + frontSoft * 0.5 + wake * 0.4;
        white = core * 0.35 + wave * 0.45;
    } else if (int(Anim.z + 0.5) == 2) {
        // Аврора: основание занавеса — мягкая светящаяся линия и слабый отсвет под ней,
        // без заливки на весь круг; волна мягкая, как сполох
        float rim = ringAt(Widths.w, 2.0);
        float rimSoft = gauss(rd / 0.22);
        float underGlow = inside * exp(-(Widths.w - r) * 2.5) * 0.12;
        float wave = ringAt(front, 2.0) * envelope;
        a = rim * 0.75 + rimSoft * 0.3 + underGlow + wave * 0.55 + frontSoft * 0.3 + wake * 0.22;
        g = rimSoft * 0.25 + wave * 0.2;
        c = hueRotate(c, 0.12 * sin(ang * 3.0 + Anim.x * 0.4));
        white = 0.15 + rim * 0.1 + wave * 0.2;
    }

    a = clamp(a, 0.0, 1.0) * ZoneColor.a;
    g = clamp(g, 0.0, 1.0) * ZoneColor.a;
    if (a + g < 0.002) {
        discard;
    }
    fragColor = vec4(mix(c, vec3(1.0), clamp(white, 0.0, 1.0)) * (a + g), a);
}
