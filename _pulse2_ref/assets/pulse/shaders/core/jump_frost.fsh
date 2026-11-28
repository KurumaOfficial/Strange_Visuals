#version 330
#extension GL_ARB_separate_shader_objects : require

// 1.21.11: рисуется пайплайном через VertexBatch; юниформы 1.21.4 собраны в блок FrostParams
// (пишет JumpCirclesModule.renderImprints), ProjMat/ModelViewMat — ванильные Projection/DynamicTransforms.

layout(std140) uniform FrostParams {
    float progress;  // 0..1 — доля жизни узора
    float time;      // секунды с появления — мерцание искр
    float seed;      // 0..1, своё на каждый прыжок: поворот кристалла и рисунок изморози
    vec4 color;      // rgb + прозрачность из пикера
};

// Jump Circles «Иней»: из точки прыжка прорастает шестилучевой кристалл с веточками,
// под ним изморозь, по граням бегут искры; потом кристалл тает, рассыпаясь на куски.


layout(location = 0) in vec2 texCoord;
layout(location = 0) out vec4 fragColor;

const float PI = 3.14159265;

float hash(vec2 p) {
    return fract(sin(dot(p, vec2(127.1, 311.7)) + seed * 431.3) * 43758.5453);
}

float noise(vec2 p) {
    vec2 i = floor(p);
    vec2 f = fract(p);
    f = f * f * (3.0 - 2.0 * f);
    return mix(mix(hash(i), hash(i + vec2(1.0, 0.0)), f.x),
               mix(hash(i + vec2(0.0, 1.0)), hash(i + vec2(1.0, 1.0)), f.x), f.y);
}

float fbm(vec2 p) {
    float v = 0.0, a = 0.5;
    for (int i = 0; i < 4; i++) {
        v += noise(p) * a;
        p = p * 2.03 + 17.0;
        a *= 0.5;
    }
    return v;
}

// Отрезок с толщиной, сужающейся от w0 у начала до w1 у конца
float taper(vec2 p, vec2 a, vec2 b, float w0, float w1) {
    vec2 pa = p - a, ba = b - a;
    float h = clamp(dot(pa, ba) / max(dot(ba, ba), 1e-6), 0.0, 1.0);
    return length(pa - ba * h) - mix(w0, w1, h);
}

float sdHex(vec2 p, float r) {
    const vec3 k = vec3(-0.8660254, 0.5, 0.57735);
    p = abs(p);
    p -= 2.0 * min(dot(k.xy, p), 0.0) * k.xy;
    p -= vec2(clamp(p.x, -k.z * r, k.z * r), r);
    return length(p) * sign(p.y);
}

void main() {
    float turn = seed * 6.2831853;
    vec2 p = mat2(cos(turn), sin(turn), -sin(turn), cos(turn)) * (texCoord - 0.5) * 2.0;
    float r = length(p);
    float aa = max(fwidth(r), 1e-4);

    float grow = clamp(progress / 0.42, 0.0, 1.0);
    grow = 1.0 - pow(1.0 - grow, 3.0);
    float L = 0.86 * grow;

    // свёртка в клин 0..30°: шесть лучей и зеркальная симметрия каждого
    float a = atan(p.y, p.x);
    float af = mod(a, PI / 3.0);
    af = PI / 6.0 - abs(af - PI / 6.0);
    vec2 q = vec2(cos(af), sin(af)) * r;

    // ствол луча
    float d = taper(q, vec2(0.0), vec2(L, 0.0), 0.034, 0.006);

    // ветви под 60° и веточки на них
    const vec2 dir = vec2(0.5, 0.8660254);
    float base[4] = float[](0.20, 0.36, 0.52, 0.66);
    float len[4] = float[](0.27, 0.23, 0.17, 0.11);
    for (int k = 0; k < 4; k++) {
        float x0 = base[k];
        float l = clamp((L - x0) * 1.1, 0.0, len[k]);
        if (l <= 0.0) continue;
        vec2 s = vec2(x0, 0.0);
        vec2 e = s + dir * l;
        d = min(d, taper(q, s, e, 0.017, 0.004));
        // веточка от середины ветви идёт параллельно стволу
        vec2 m = s + dir * l * 0.5;
        float tl = l * 0.38;
        d = min(d, taper(q, m, m + vec2(tl, 0.0), 0.009, 0.003));
    }

    // шестигранная пластинка в центре
    float plateR = 0.15 * smoothstep(0.0, 0.5, grow);
    float plate = sdHex(p.yx, plateR);
    float plateRing = abs(sdHex(p.yx, plateR * 0.62)) - 0.004;

    // тает: шум съедает кристалл, порог растёт
    float melt = smoothstep(0.6, 1.0, progress);
    float erode = fbm(p * 7.0 + 3.0);
    float alive = smoothstep(melt * 1.05 - 0.04, melt * 1.05 + 0.02, erode);

    float fill = 1.0 - smoothstep(-aa, aa, d);
    float edge = 1.0 - smoothstep(0.0, 0.012 + aa, abs(d));
    float ridge = exp(-q.y * q.y / 0.00012) * step(q.x, L) * fill;

    float plateFill = 1.0 - smoothstep(-aa, aa, plate);
    float plateEdge = 1.0 - smoothstep(0.0, 0.01 + aa, abs(plate));
    float plateLine = 1.0 - smoothstep(-aa, aa, plateRing);

    // изморозь под кристаллом: зернистое пятно, растёт вместе с ним
    float frostR = L * 1.05 + 0.05;
    float hazeMask = smoothstep(frostR, frostR * 0.25, r);
    // перистые иглы изморози расходятся от центра
    // (по свёрнутому углу: у atan шов на ±π, а свёртка непрерывна)
    float feather = pow(noise(vec2(af * 40.0, r * 3.0)) * noise(vec2(af * 110.0, r * 1.5 + 4.0)), 0.7);
    float haze = (fbm(p * 5.0) * 0.6 + feather * 0.5) * hazeMask * 0.42;
    float grain = step(0.76, noise(p * 70.0)) * hazeMask * 0.3;

    // искры на гранях: редкие ячейки вспыхивают крестиком
    vec2 gp = p * 22.0;
    vec2 cellId = floor(gp);
    vec2 cp = fract(gp) - 0.5;
    float h = hash(cellId);
    float tw = pow(max(0.0, sin(time * 5.0 + h * 40.0)), 12.0) * step(0.82, h);
    float star = exp(-dot(cp, cp) * 40.0)
            + exp(-cp.x * cp.x * 900.0) * exp(-cp.y * cp.y * 18.0)
            + exp(-cp.y * cp.y * 900.0) * exp(-cp.x * cp.x * 18.0);
    float sparkle = tw * star * max(fill, plateFill * 0.8);

    // светящийся кончик растущего луча
    float tip = exp(-dot(q - vec2(L, 0.0), q - vec2(L, 0.0)) / 0.0015) * (1.0 - grow);

    vec3 ice = mix(color.rgb, vec3(1.0), 0.22);
    float body = fill * 0.42 + edge * 0.55 + plateFill * 0.22 + plateEdge * 0.5 + plateLine * 0.45;
    float glow = ridge * 0.6 + sparkle + tip * 1.2;

    vec3 col = ice * body + color.rgb * haze + mix(color.rgb, vec3(1.0), 0.6) * grain + vec3(1.0) * glow;
    float alpha = clamp(body + glow + haze + grain, 0.0, 1.0);
    col /= max(alpha, 1e-3);
    col = min(col, vec3(1.0));

    alpha *= alive * (1.0 - melt * 0.35);
    alpha *= smoothstep(1.0, 0.94, r);
    fragColor = vec4(col, alpha * color.a);
}
