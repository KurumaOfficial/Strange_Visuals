#version 330
#extension GL_ARB_separate_shader_objects : require

// 1.21.11: рисуется пайплайном через VertexBatch; юниформы 1.21.4 собраны в блок EchoParams
// (пишет TrailEcho), ProjMat/ModelViewMat — ванильные Projection/DynamicTransforms.

layout(std140) uniform EchoParams {
    mat4 WorldMat;
    vec4 color;      // rgb + прозрачность из пикера
    float progress;  // 0..1 — доля жизни копии
    float time;      // секунды с появления
    float skinMix;   // 0 — чистый цвет, 1 — скин проступает полностью
    float height;    // высота модели в блоках
};

// Trails «Эхо»: застывшая голограмма игрока в позе, в которой он прошёл это место. Рёбра
// кубоидов светятся, грани под углом ярче (френель), сквозь цвет проступает скин, вверх
// бегут полосы развёртки; потом копия рассыпается снизу вверх по шумовой кромке.

uniform sampler2D Sampler0;

layout(location = 0) in vec2 texCoord;
layout(location = 1) in vec2 faceUV;
layout(location = 2) in vec3 localPos;
layout(location = 3) in vec3 viewPos;
layout(location = 0) out vec4 fragColor;

float hash(vec3 p) {
    p = fract(p * 0.3183099 + 0.1);
    p *= 17.0;
    return fract(p.x * p.y * p.z * (p.x + p.y + p.z));
}

float noise(vec3 x) {
    vec3 i = floor(x);
    vec3 f = fract(x);
    f = f * f * (3.0 - 2.0 * f);
    return mix(mix(mix(hash(i), hash(i + vec3(1, 0, 0)), f.x),
                   mix(hash(i + vec3(0, 1, 0)), hash(i + vec3(1, 1, 0)), f.x), f.y),
               mix(mix(hash(i + vec3(0, 0, 1)), hash(i + vec3(1, 0, 1)), f.x),
                   mix(hash(i + vec3(0, 1, 1)), hash(i + vec3(1, 1, 1)), f.x), f.y), f.z);
}

void main() {
    vec4 skin = texture(Sampler0, texCoord);
    // прозрачные пиксели внешнего слоя (шапка, куртка) не рисуем
    if (skin.a < 0.1) discard;

    float h = clamp(localPos.y / height, 0.0, 1.0);

    // распад: кромка идёт от ног к макушке, шум рвёт её на клочья
    float dissolve = smoothstep(0.28, 1.0, progress);
    float front = mix(-0.16, 1.16, dissolve);
    float n = noise(localPos * 9.0) * 0.65 + noise(localPos * 23.0) * 0.35;
    float field = h + (n - 0.5) * 0.26;
    float d = field - front;
    if (d < 0.0) discard;
    float burn = 1.0 - smoothstep(0.0, 0.07, d);

    // френель по плоской грани: нормаль из производных позиции
    vec3 crossed = cross(dFdx(viewPos), dFdy(viewPos));
    vec3 nrm = crossed / max(length(crossed), 1e-8);
    float facing = abs(dot(nrm, normalize(-viewPos)));
    float fres = pow(clamp(1.0 - facing, 0.0, 1.0), 1.6);

    // рёбра грани: тонкая линия в полтора пикселя экрана и мягкий ореол внутрь
    vec2 fw = max(fwidth(faceUV), vec2(1e-5));
    vec2 toEdge = min(faceUV, 1.0 - faceUV);
    float edgePx = min(toEdge.x / fw.x, toEdge.y / fw.y);
    float edge = 1.0 - smoothstep(0.5, 1.8, edgePx);
    float edgeGlow = exp(-min(toEdge.x, toEdge.y) * 9.0) * 0.45;

    // скин в оттенках цвета: светлые пиксели ярче, тёмные глубже
    float luma = dot(skin.rgb, vec3(0.299, 0.587, 0.114));
    vec3 base = color.rgb * mix(1.0, 0.45 + luma * 1.1, skinMix);

    // полосы развёртки ползут вверх
    float scan = 0.86 + 0.14 * sin(localPos.y * 130.0 - time * 14.0);

    // пиксельная сетка скина — едва заметная «цифровая» решётка
    vec2 texel = texCoord * 64.0;
    vec2 gridD = abs(fract(texel) - 0.5);
    vec2 gw = fwidth(texel);
    float grid = smoothstep(0.5 - max(gw.x, gw.y) * 1.2, 0.5, max(gridD.x, gridD.y));
    // издалека клетки мельче пикселя экрана — решётку гасим, чтобы не рябила
    grid *= 0.14 * skinMix * (1.0 - smoothstep(0.15, 0.35, max(gw.x, gw.y)));

    // лёгкая вспышка появления: копия рождается внутри игрока, сильная засветила бы его
    float flash = (1.0 - smoothstep(0.0, 0.14, progress)) * 0.35;

    vec3 col = base * scan + color.rgb * (fres * 0.6 + edgeGlow);
    col = mix(col, vec3(1.0), clamp(edge * 0.75 + burn * 0.85 + flash * 0.55 + grid, 0.0, 1.0));

    float alpha = (0.24 + 0.56 * fres) * scan + edge + edgeGlow + burn + flash * 0.4 + grid;
    alpha *= smoothstep(0.0, 0.04, progress);
    fragColor = vec4(col, clamp(alpha, 0.0, 1.0) * color.a);
}
