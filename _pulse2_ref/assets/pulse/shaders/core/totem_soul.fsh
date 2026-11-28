#version 330
#extension GL_ARB_separate_shader_objects : require

// 1.21.11: рисуется пайплайном через VertexBatch; юниформы 1.21.4 собраны в блок TotemParams
// (пишет TotemFormRenderer), ProjMat/ModelViewMat — ванильные Projection/DynamicTransforms.

layout(std140) uniform TotemParams {
    mat4 WorldMat;
    float time;     // секунды от сноса тотема
    float height;   // рост цели
    float seed;
    vec3 back;      // горизонтально назад от цели в осях снимка, единичный
    vec4 color;     // rgb — цвет души, a — прозрачность из пикера
};

// Totem Effect «Душа»: призрачная копия цели — скин угадывается сквозь свечение, край горит
// ярче, вверх по ней текут светлые струи; в миг возврата вспыхивает. Нить светится, по ней к
// телу бегут импульсы; оболочка возврата — кольцо по краю сферы. Вывод premultiplied (ONE,
// ONE_MINUS_SRC_ALPHA): душа светит и чуть закрывает фон, нить и оболочка только светят.

uniform sampler2D Sampler0;

layout(location = 0) in vec2 texCoord;
layout(location = 1) in vec3 localPos;
layout(location = 2) in vec3 viewPos;
layout(location = 3) in vec3 normalView;
layout(location = 4) in vec3 tint;
layout(location = 5) in float kind;
layout(location = 6) in float along;
layout(location = 7) in float glow;
layout(location = 8) in float fade;
layout(location = 9) in float wisp;
layout(location = 10) in float tailFade;
layout(location = 0) out vec4 fragColor;

float hash3(vec3 p) {
    return fract(sin(dot(p, vec3(127.1, 311.7, 74.7))) * 43758.5453);
}

float p_noise3(vec3 p) {
    vec3 i = floor(p);
    vec3 f = fract(p);
    f = f * f * (3.0 - 2.0 * f);
    float a = mix(mix(hash3(i), hash3(i + vec3(1, 0, 0)), f.x), mix(hash3(i + vec3(0, 1, 0)), hash3(i + vec3(1, 1, 0)), f.x), f.y);
    float b = mix(mix(hash3(i + vec3(0, 0, 1)), hash3(i + vec3(1, 0, 1)), f.x), mix(hash3(i + vec3(0, 1, 1)), hash3(i + vec3(1, 1, 1)), f.x), f.y);
    return mix(a, b, f.z);
}

vec4 body() {
    vec4 skin = texture(Sampler0, texCoord);
    if (skin.a < 0.1) discard;
    float lum = dot(skin.rgb * tint, vec3(0.299, 0.587, 0.114));
    vec3 n = cross(dFdx(viewPos), dFdy(viewPos));
    float nl = length(n);
    float facing = nl > 1.0e-8 ? abs(dot(n / nl, normalize(-viewPos))) : 1.0;
    float fres = pow(1.0 - facing, 2.0);
    // струи текут вверх
    float flow = p_noise3(localPos * vec3(5.0, 3.0, 5.0) + vec3(0.0, -time * 2.6, 0.0) + seed * 7.0);
    flow = smoothstep(0.45, 0.9, flow);
    vec3 pale = mix(color.rgb, vec3(1.0), 0.55);
    vec3 col = color.rgb * (0.55 + 0.8 * lum) + pale * (fres * 0.9 + flow * 0.4) + vec3(1.0) * glow * 1.4;
    float alpha = (0.42 + 0.45 * fres + 0.2 * flow + 0.4 * glow) * fade * tailFade * (1.0 - 0.8 * wisp);
    // свет складывается с фоном, но и чуть закрывает его — днём душа не выцветает в белое
    return vec4(col * alpha * 0.85, alpha * 0.7);
}

vec4 cord() {
    float pulse = smoothstep(0.55, 1.0, sin(along * 15.0 + time * 13.0));
    vec3 col = mix(color.rgb, vec3(1.0), 0.65) * (0.75 + 0.9 * pulse);
    return vec4(col * 0.85 * fade, 0.0);
}

vec4 shell() {
    float facing = abs(dot(normalize(normalView), normalize(-viewPos)));
    // только кромка: заливка превращала волну в мыльный пузырь
    float fres = pow(1.0 - facing, 5.0);
    return vec4(mix(color.rgb, vec3(1.0), 0.4) * fres * fade, 0.0);
}

void main() {
    vec4 col = kind < 0.5 ? body() : (kind < 1.5 ? cord() : shell());
    // возле камеры гаснет: от первого лица своя душа не закрывает обзор
    col *= smoothstep(0.35, 1.2, length(viewPos)) * color.a;
    if (col.a < 0.003 && max(col.r, max(col.g, col.b)) < 0.003) discard;
    fragColor = col;
}
