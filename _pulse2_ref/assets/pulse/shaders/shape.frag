#version 330 core
in vec2 vLocalPx;
in vec2 vSize;
flat in vec4 vColorTL;
flat in vec4 vColorTR;
flat in vec4 vColorBR;
flat in vec4 vColorBL;
flat in vec4 vRadii;
flat in uint vFlags;
flat in ivec4 vClip;
flat in vec4 vClipRadii;
in vec2 vUV;
flat in vec2 vUvScale;
flat in vec2 vUvOffset;
flat in int vTexSlot;
in vec2 vPosPx;

uniform sampler2D uTextures[16];

// O2: смешивание с двумя источниками — GlBackend ставит (SRC1_ALPHA, ONE_MINUS_SRC_ALPHA, ONE, ONE_MINUS_SRC_ALPHA).
// Обычные фигуры отдают во втором выходе 1 (прежнее ONE для премультиплицированного цвета), поверхности —
// свою альфу (как SRC_ALPHA их сырых проходов): цвет на альфу умножает блок смешивания, а не шейдер.
layout(location = 0, index = 0) out vec4 FragColor;
layout(location = 0, index = 1) out vec4 FragBlend;

const float PI = 3.14159265;
const float TAU = 6.2831853;

vec4 sampleTexture(int slot, vec2 uv) {
    switch (slot) {
        case 0:  return texture(uTextures[0], uv);
        case 1:  return texture(uTextures[1], uv);
        case 2:  return texture(uTextures[2], uv);
        case 3:  return texture(uTextures[3], uv);
        case 4:  return texture(uTextures[4], uv);
        case 5:  return texture(uTextures[5], uv);
        case 6:  return texture(uTextures[6], uv);
        case 7:  return texture(uTextures[7], uv);
        case 8:  return texture(uTextures[8], uv);
        case 9:  return texture(uTextures[9], uv);
        case 10: return texture(uTextures[10], uv);
        case 11: return texture(uTextures[11], uv);
        case 12: return texture(uTextures[12], uv);
        case 13: return texture(uTextures[13], uv);
        case 14: return texture(uTextures[14], uv);
        case 15: return texture(uTextures[15], uv);
        default: return vec4(0.0);
    }
}

ivec2 textureDimensions(int slot) {
    switch (slot) {
        case 0:  return textureSize(uTextures[0], 0);
        case 1:  return textureSize(uTextures[1], 0);
        case 2:  return textureSize(uTextures[2], 0);
        case 3:  return textureSize(uTextures[3], 0);
        case 4:  return textureSize(uTextures[4], 0);
        case 5:  return textureSize(uTextures[5], 0);
        case 6:  return textureSize(uTextures[6], 0);
        case 7:  return textureSize(uTextures[7], 0);
        case 8:  return textureSize(uTextures[8], 0);
        case 9:  return textureSize(uTextures[9], 0);
        case 10: return textureSize(uTextures[10], 0);
        case 11: return textureSize(uTextures[11], 0);
        case 12: return textureSize(uTextures[12], 0);
        case 13: return textureSize(uTextures[13], 0);
        case 14: return textureSize(uTextures[14], 0);
        case 15: return textureSize(uTextures[15], 0);
        default: return ivec2(1, 1);
    }
}

float cornerRadius(vec2 p, vec4 radii){
    float right = step(0.0, p.x);
    float bottom = step(0.0, p.y);
    float top = mix(radii.x, radii.y, right);
    float bottomRadius = mix(radii.w, radii.z, right);
    return mix(top, bottomRadius, bottom);
}

float sdRoundBox(vec2 p, vec2 halfSize, vec4 radii){
    vec4 safeRadii = max(radii, vec4(0.0));
    float minHalf = min(halfSize.x, halfSize.y);
    
    // Проверяем полное закругление (все радиусы >= minHalf)
    float minR = min(min(safeRadii.x, safeRadii.y), min(safeRadii.z, safeRadii.w));
    if (minR >= minHalf - 0.5) {
        // Stadium/capsule SDF: круг радиусом minHalf, растянутый вдоль большей оси
        vec2 offset = max(halfSize - vec2(minHalf), vec2(0.0));
        float d = length(max(abs(p) - offset, vec2(0.0))) - minHalf;
        return d;
    }
    
    // Ограничиваем радиусы до минимальной половины размера
    vec4 clampedRadii = min(safeRadii, vec4(minHalf));
    float radius = cornerRadius(p, clampedRadii);
    vec2 inset = max(halfSize - vec2(radius), vec2(0.0));
    vec2 q = abs(p) - inset;
    return length(max(q, vec2(0.0))) + min(max(q.x, q.y), 0.0) - radius;
}

float lengthNO(vec2 v, float n) {
    v = abs(v);
    return pow(pow(v.x, n) + pow(v.y, n), 1.0 / n);
}

float roundedBoxSDFO(vec2 p, vec2 halfSize, vec4 r, float n) {
    n = max(n, 1.0);
    float rad = (p.x >= 0.0)
        ? ((p.y >= 0.0) ? r.x : r.y)
        : ((p.y >= 0.0) ? r.w : r.z);

    vec2 q = abs(p) - halfSize + rad;
    vec2 qpos = max(q, 0.0);

    float d = lengthNO(qpos, n) + min(max(q.x, q.y), 0.0) - rad;
    return d;
}


float sdCircle(vec2 p, float r){
    return length(p) - r;
}

float median(float r, float g, float b){
    return max(min(r, g), min(max(r, g), b));
}

// O2 (docs/perf/o2-report.md): поверхности нового интерфейса экземпляром батча — формулы panel_surface.fsh,
// card_shine.fsh, panel_fade.fsh и ui_blur_surface.fsh строка в строку. Параметры — те же числа, что сырой
// проход получал униформами (их кладёт GlBackend.enqueuePanel, вершинный шейдер передаёт их плоскими):
//   p0 = vColorTL, p1 = vColorTR, p2 = vColorBR, p3 = vColorBL, p4 = vRadii, p5 = vUvScale (2 числа).
// Обрезка — только прямоугольником (выше в main), как скиссор прохода: скругление обрезки проход не учитывал.
// На выходе — цвет и альфа как у прохода (без премультипликации), альфа ещё и во втором выходе: смешивание
// с двумя источниками умножает на неё так же, как SRC_ALPHA прохода (см. FragBlend).
uniform vec4 uBlurScreen;   // размытая поверхность: screenSize (xy) и screenOffset (zw) прохода

// panel_surface.fsh: roundedSDF
float panelSurfaceSDF(vec2 p, vec2 halfSize, float rTop, float rBottom) {
    float r = (p.y > 0.0) ? rBottom : rTop;
    vec2 q = abs(p) - halfSize + r;
    return min(max(q.x, q.y), 0.0) + length(max(q, 0.0)) - r;
}

// card_shine.fsh: roundRectSDF
float panelShineSDF(vec2 p, vec2 halfSize, float r) {
    vec2 q = abs(p) - halfSize + r;
    return length(max(q, 0.0)) + min(max(q.x, q.y), 0.0) - r;
}

// panel_fade.fsh: dither
float panelFadeDither(vec2 coord) {
    int x = int(mod(coord.x, 4.0));
    int y = int(mod(coord.y, 4.0));
    int index = x + y * 4;
    float m[16] = float[16](
         0.0,  8.0,  2.0, 10.0,
        12.0,  4.0, 14.0,  6.0,
         3.0, 11.0,  1.0,  9.0,
        15.0,  7.0, 13.0,  5.0);
    return (m[index] / 16.0) - 0.5;
}

// panel_fade.fsh: bottomRoundedSDF
float panelFadeSDF(vec2 p, vec2 halfSize, float radius) {
    float r = (p.y < 0.0) ? radius : 0.0;
    vec2 q = abs(p) - halfSize + r;
    return min(max(q.x, q.y), 0.0) + length(max(q, 0.0)) - r;
}

// ui_blur_surface.fsh: blurSDF
float panelBlurSDF(vec2 p, vec2 halfSize, float r) {
    vec2 q = abs(p) - halfSize + r;
    return min(max(q.x, q.y), 0.0) + length(max(q, 0.0)) - r;
}

// panel_surface: p0 fillColor, p1 outlineColor, p2 = (location, rectSize), p3.x topRadius, p3.y bottomRadius, p3.z thickness
vec4 panelSurface() {
    vec4 fillColor = vColorTL;
    vec4 outlineColor = vColorTR;
    vec2 location = vColorBR.xy;
    vec2 rectSize = vColorBR.zw;
    float topRadius = vColorBL.x;
    float bottomRadius = vColorBL.y;
    float thickness = vColorBL.z;

    vec2 pos = gl_FragCoord.xy - location;
    vec2 halfSize = rectSize * 0.5;

    // gl_FragCoord растёт вверх, поэтому верх макета — это отрицательная половина
    float dist = panelSurfaceSDF(pos - halfSize, halfSize, bottomRadius, topRadius);

    float inside = 1.0 - smoothstep(-1.0, 1.0, dist);
    float edge = smoothstep(-thickness - 0.5, -thickness + 0.5, dist);

    vec3 color = mix(fillColor.rgb, outlineColor.rgb, outlineColor.a * edge);
    float alpha = mix(fillColor.a, max(fillColor.a, outlineColor.a), edge);

    float a = alpha * inside;
    return vec4(color, a);
}

// card_shine: p0 shineColor, p1 = (location, rectSize), p2 = (radius, thickness, bandCenter),
// p3 = (bandAxis, lineLength, stops.x), p4.xy = stops.yz
vec4 panelShine() {
    vec4 shineColor = vColorTL;
    vec2 location = vColorTR.xy;
    vec2 rectSize = vColorTR.zw;
    float radius = vColorBR.x;
    float thickness = vColorBR.y;
    vec2 bandCenter = vColorBR.zw;
    vec2 bandAxis = vColorBL.xy;
    float lineLength = vColorBL.z;
    vec3 stops = vec3(vColorBL.w, vRadii.x, vRadii.y);

    // gl_FragCoord растёт вверх, а полоса задана в координатах макета — переворачиваем ось Y
    vec2 p = vec2(gl_FragCoord.x - location.x, location.y + rectSize.y - gl_FragCoord.y);

    float t = 0.5 + dot(p - bandCenter, bandAxis) / lineLength;

    float band;
    if (t <= stops.x || t >= stops.z) {
        band = 0.0;
    } else if (t < stops.y) {
        band = (t - stops.x) / max(stops.y - stops.x, 0.0001);
    } else {
        band = 1.0 - (t - stops.y) / max(stops.z - stops.y, 0.0001);
    }

    vec2 halfSize = rectSize * 0.5;
    float d = panelShineSDF(p - halfSize, halfSize, radius);
    float mask = clamp(0.5 - d, 0.0, 1.0);
    if (thickness > 0.0) {
        mask *= clamp(d + thickness + 0.5, 0.0, 1.0);
    }

    return vec4(shineColor.rgb, shineColor.a * band * mask);
}

// panel_fade: p0 fadeColor, p1 = (location, rectSize), p2.x bottomRadius
vec4 panelFade() {
    vec4 fadeColor = vColorTL;
    vec2 location = vColorTR.xy;
    vec2 rectSize = vColorTR.zw;
    float bottomRadius = vColorBR.x;

    vec2 pos = gl_FragCoord.xy - location;
    vec2 halfSize = rectSize * 0.5;

    float t = clamp(pos.y / rectSize.y, 0.0, 1.0);
    float alpha = fadeColor.a * (1.0 - t);
    alpha += panelFadeDither(gl_FragCoord.xy) / rectSize.y;

    float dist = panelFadeSDF(pos - halfSize, halfSize, bottomRadius);
    alpha *= 1.0 - smoothstep(-1.0, 1.0, dist);

    return vec4(fadeColor.rgb, clamp(alpha, 0.0, 1.0));
}

// ui_blur_surface: p0 tint, p1 fillColor, p2 outlineColor, p3 = (location, rectSize),
// p4 = (cornerRadius, edgeFade, opacity, topRadius), p5 = (bottomRadius, thickness); текстура — блок экземпляра
vec4 panelBlurSurface() {
    vec4 tint = vColorTL;
    vec4 fillColor = vColorTR;
    vec4 outlineColor = vColorBR;
    vec2 location = vColorBL.xy;
    vec2 rectSize = vColorBL.zw;
    float cornerRadius = vRadii.x;
    float edgeFade = vRadii.y;
    float opacity = vRadii.z;
    float topRadius = vRadii.w;
    float bottomRadius = vUvScale.x;
    float thickness = vUvScale.y;
    vec2 screenSize = uBlurScreen.xy;
    vec2 screenOffset = uBlurScreen.zw;

    vec2 pos = gl_FragCoord.xy - location;
    vec2 halfSize = rectSize * 0.5;
    vec2 centered = pos - halfSize;

    // слой 1: размытый кадр, вырезанный по скруглённому прямоугольнику
    float blurDist = panelBlurSDF(centered, halfSize, cornerRadius);
    float mask = 1.0 - smoothstep(-1.0, 0.0, blurDist);
    float fade = smoothstep(0.0, edgeFade, rectSize.y - pos.y);
    float blurAlpha = mask * fade * opacity;
    vec3 blurColor = mix(sampleTexture(vTexSlot, (gl_FragCoord.xy + screenOffset) / screenSize).rgb, tint.rgb, tint.a);

    // слой 2: заливка с обводкой по внутреннему краю
    float dist = panelSurfaceSDF(centered, halfSize, bottomRadius, topRadius);
    float inside = 1.0 - smoothstep(-1.0, 1.0, dist);
    float edge = smoothstep(-thickness - 0.5, -thickness + 0.5, dist);
    vec3 surfaceColor = mix(fillColor.rgb, outlineColor.rgb, outlineColor.a * edge);
    float surfaceAlpha = mix(fillColor.a, max(fillColor.a, outlineColor.a), edge) * inside;

    // оба слоя одним: поверхность поверх размытия
    float alpha = blurAlpha + surfaceAlpha - blurAlpha * surfaceAlpha;
    if (alpha <= 0.0) discard;
    vec3 color = (surfaceColor * surfaceAlpha + blurColor * blurAlpha * (1.0 - surfaceAlpha)) / alpha;

    return vec4(color, alpha);
}

void main(){
    FragBlend = vec4(1.0);
    uint mode = vFlags & 3u;
    float thickness = float((vFlags >> 2) & 0xFFu);
    float startRad = float((vFlags >> 10) & 0xFFu) / 255.0 * TAU;
    float arcPct = float((vFlags >> 18) & 0xFFu) / 255.0;
    float safeWx = (abs(vSize.x) > 1e-6) ? vSize.x : (vSize.x >= 0.0 ? 1e-6 : -1e-6);
    float safeHy = (abs(vSize.y) > 1e-6) ? vSize.y : (vSize.y >= 0.0 ? 1e-6 : -1e-6);
    vec2 gradUV = clamp(vLocalPx / vec2(safeWx, safeHy), 0.0, 1.0);
    vec4 colTop = mix(vColorTL, vColorTR, gradUV.x);
    vec4 colBottom = mix(vColorBL, vColorBR, gradUV.x);
    vec4 col = mix(colTop, colBottom, gradUV.y);
    vec2 halfSize = 0.5 * vSize;
    vec2 p = vLocalPx - halfSize;
    float d = 0.0;

    if (vClip.z <= 0 || vClip.w <= 0) {
        discard;
    }

    // Per-instance clipping (logical scissor with optional rounded corners)
    if (vPosPx.x < float(vClip.x) || vPosPx.y < float(vClip.y)
    || vPosPx.x >= float(vClip.x + vClip.z) || vPosPx.y >= float(vClip.y + vClip.w)) {
        discard;
    }

    // O2: поверхность нового интерфейса (флаги, биты 28-30) — своя формула, дальше не идёт
    uint panelMode = (vFlags >> 28) & 7u;
    if (panelMode != 0u) {
        if (panelMode == 1u) {
            FragColor = panelSurface();
        } else if (panelMode == 2u) {
            FragColor = panelShine();
        } else if (panelMode == 3u) {
            FragColor = panelFade();
        } else {
            FragColor = panelBlurSurface();
        }
        FragBlend = vec4(FragColor.a);
        return;
    }

    float clipMask = 1.0;
    vec4 clipRadii = max(vClipRadii, vec4(0.0));
    if (clipRadii.x + clipRadii.y + clipRadii.z + clipRadii.w > 1e-6) {
        vec2 clipSize = vec2(float(vClip.z), float(vClip.w));
        if (clipSize.x <= 0.0 || clipSize.y <= 0.0) {
            discard;
        }
        vec2 clipHalf = clipSize * 0.5;
        vec2 clipCenter = vec2(float(vClip.x), float(vClip.y)) + clipHalf;
        vec2 clipLocal = vPosPx - clipCenter;
        float clipDistance = sdRoundBox(clipLocal, clipHalf, clipRadii);
        float clipFeather = max(fwidth(clipDistance), 1e-3);
        clipMask = 1.0 - smoothstep(0.0, clipFeather, clipDistance);
        if (clipMask <= 0.0) {
            discard;
        }
    }

    vec4 cornerRadii = max(vRadii, vec4(0.0));
    vec3 baseRgb = col.rgb;
    float baseAlpha = col.a;

    bool shadowMode = ((vFlags >> 26) & 0x1u) == 1u;
    if (shadowMode) {
        vec2 innerSizeRaw = vUvScale;
        vec2 resolvedInner = vec2(
            innerSizeRaw.x > 0.0 ? innerSizeRaw.x : vSize.x,
            innerSizeRaw.y > 0.0 ? innerSizeRaw.y : vSize.y
        );
        vec2 innerHalf = max(resolvedInner * 0.5, vec2(0.0));
        vec2 pad = 0.5 * (vSize - resolvedInner);
        vec2 center = pad + innerHalf;
        vec2 local = vLocalPx - center;
        vec4 innerRadii = cornerRadii;

        float distInner = sdRoundBox(local, innerHalf, innerRadii);

        float blur = max(vUvOffset.x, 1e-3);
        float spread = max(vUvOffset.y, 0.0);
        // pulse-1.21.4 drop_shadow.fsh: filled radial glow, alpha=1 inside, fades over `blur`.
        float distFromSpread = max(distInner - spread, 0.0);
        float falloff = 1.0 - smoothstep(0.0, blur, distFromSpread);

        float alpha = baseAlpha * falloff * clipMask;
        if (alpha <= 0.001) {
            discard;
        }
        vec3 rgb = baseRgb * alpha;
        FragColor = vec4(rgb, alpha);
        return;
    }

    if (mode == 3u) {
        if (vTexSlot < 0 || vTexSlot >= 16) discard;

        bool isMsdf = ((vFlags >> 4) & 0x1u) == 1u;
        bool useScreenSpaceUv = ((vFlags >> 5) & 0x1u) == 1u;
        bool preservePremultiplied = ((vFlags >> 6) & 0x1u) == 1u;
        vec2 sampleUv;
        if (useScreenSpaceUv) {
            float u = clamp(vPosPx.x * vUvScale.x + vUvOffset.x, 0.0, 1.0);
            float v = clamp(vPosPx.y * vUvScale.y + vUvOffset.y, 0.0, 1.0);
            sampleUv = vec2(u, v);
        } else {
            sampleUv = vUV;
        }
        vec4 tex = sampleTexture(vTexSlot, sampleUv);

        if (isMsdf) {
            float pxRange = max(cornerRadii.x, 1e-6);
            vec2 atlasSize = vec2(textureDimensions(vTexSlot));
            vec2 unitRange = vec2(pxRange) / max(atlasSize, vec2(1.0));
            vec2 screenTexSize = vec2(1.0) / fwidth(vUV);
            float screenPxRange = max(0.5 * dot(unitRange, screenTexSize), 1.0);
            float dist = median(tex.r, tex.g, tex.b);
            float pxDist = screenPxRange * (dist - 0.5);
            float opacity = clamp(pxDist + 0.5, 0.0, 1.0);
            float alpha = col.a * opacity;
            vec3 rgb = col.rgb * alpha;
            if (alpha <= 0.001) discard;
            FragColor = vec4(rgb, alpha);
            return;
        }

        bool isRGBA = ((vFlags >> 2) & 0x1u) == 1u;
        bool forceOpaque = ((vFlags >> 3) & 0x1u) == 1u;

        vec2 dx = dFdx(vLocalPx);
        vec2 dy = dFdy(vLocalPx);
        float px = 0.5 * (length(dx) + length(dy)) + 1e-6;
        vec2 offs[4] = vec2[4](
            vec2(-0.33, -0.33), vec2(0.33, -0.33), vec2(0.33, 0.33), vec2(-0.33, 0.33)
        );
        float acc = 0.0;
        for (int i = 0; i < 4; i++) {
            vec2 ps = (vLocalPx + dx * offs[i].x + dy * offs[i].y) - (0.5 * vSize);
            float dS = sdRoundBox(ps, 0.5 * vSize, cornerRadii);
            float a = 1.0 - smoothstep(0.0, px, dS);
            acc += a;
        }
        float mask = acc * 0.25;

        vec4 sampled;
        if (isRGBA) {
            sampled = vec4(tex.rgb, forceOpaque ? 1.0 : tex.a);
        } else {
            float cov = tex.r;
            // Empirical gamma to counter bilinear filtering softness in sRGB output
            cov = pow(cov, 1.0/1.6);
            sampled = vec4(cov, cov, cov, cov);
        }
        vec4 colTex = sampled * col;
        if (!preservePremultiplied) {
            // Convert to premultiplied for the global blending state when the source texture
            // contains straight-alpha data. Premultiplied inputs (e.g., captured framebuffers)
            // request preservation to avoid double-multiplying RGB by alpha, which darkens output.
            colTex.rgb *= colTex.a;
        }
        colTex *= mask * clipMask;

        if (colTex.a <= 0.001) discard;
        FragColor = colTex;
        return;
    } else if (mode == 2u) {

        vec2 dx = dFdx(vLocalPx);
        vec2 dy = dFdy(vLocalPx);
        float px = 0.5 * (length(dx) + length(dy)) + 1e-6;

        // Улучшенный сэмплинг для лучшего качества circle
        vec2 offs[8] = vec2[8](
            vec2(-0.25, -0.25), vec2(0.25, -0.25), vec2(0.25, 0.25), vec2(-0.25, 0.25),
            vec2(-0.5, 0.0), vec2(0.5, 0.0), vec2(0.0, -0.5), vec2(0.0, 0.5)
        );
        float acc = 0.0;
        float radius = halfSize.x;
        float sectorWidth = arcPct * TAU;

        // Улучшенное вычисление px для более точного антиалиасинга
        float betterPx = max(px * 0.7, 0.5);

        for (int i = 0; i < 8; i++) {
            vec2 ps = p + dx * offs[i].x + dy * offs[i].y;
            float dC = length(ps) - radius;
            float aR = (thickness > 0.0)
                ? (1.0 - smoothstep(thickness - betterPx, thickness + betterPx, abs(dC)))
                : (1.0 - smoothstep(-betterPx, betterPx, dC));

            float aA = 1.0;
            if (sectorWidth < TAU - 1e-6) {
                float ang = atan(ps.y, ps.x);
                if (ang < 0.0) ang += TAU;
                float rel = mod(ang - startRad + TAU, TAU);
                float center = sectorWidth * 0.5;
                float delta = max(abs(rel - center) - center, 0.0);
                float sAng = radius * delta;
                aA = 1.0 - smoothstep(0.0, betterPx, sAng);
            }
            acc += aR * aA;
        }
        col.a *= acc * 0.125;
        col.a *= clipMask;
    } else if (mode == 1u) {
        // @shape 3 - Rounded outline rect with improved SDF
        float Smoothness = 1.0;
        float CornerSmoothness = 2.0;

        vec2 halfSizePix = halfSize - 0.5;

        float dOuter = roundedBoxSDFO(p, halfSizePix, cornerRadii, CornerSmoothness);
        float aa = max(fwidth(dOuter), 1e-4) * Smoothness;

        vec2 halfInner = max(halfSizePix - thickness, 0.0);
        vec4 innerRadius = max(cornerRadii - thickness, 0.0);
        float dInner = roundedBoxSDFO(p, halfInner, innerRadius, CornerSmoothness);

        float alphaOuter = 1.0 - smoothstep(-aa, aa, dOuter);
        float alphaInner = 1.0 - smoothstep(-aa, aa, dInner);

        col.a *= clamp(alphaOuter - alphaInner, 0.0, 1.0);
        col.a *= clipMask;
    } else {
        // Rectangle fill with rotation-aware AA and 4x subsampling
        vec2 dx = dFdx(vLocalPx);
        vec2 dy = dFdy(vLocalPx);
        float px = 0.5 * (length(dx) + length(dy)) + 1e-6;
        
        float minHalf = min(halfSize.x, halfSize.y);
        float minR = min(min(cornerRadii.x, cornerRadii.y), min(cornerRadii.z, cornerRadii.w));

        // Полоса сглаживания повторяет прежние шейдеры клиента (1.16.5/1.21.4), иначе фигуры
        // выходят на пиксель крупнее и с более мягким краем:
        //   round_rect: непрозрачно до края минус пиксель, дальше спад до края — полоса ВНУТРИ;
        //   gradient:   спад симметрично на пиксель в обе стороны от края.
        // Половина ширины пикселя px здесь как раз равна одному экранному пикселю.
        bool gradientAA = ((vFlags >> 27) & 0x1u) == 1u;
        float aaOuter = gradientAA ? px : 0.0;
        float aaInner = -px;

        // Если радиусы >= половины размера - рисуем stadium напрямую без сэмплинга
        if (minR >= minHalf - 0.5) {
            vec2 offset = max(halfSize - vec2(minHalf), vec2(0.0));
            float d = length(max(abs(p) - offset, vec2(0.0))) - minHalf;
            float a = 1.0 - smoothstep(aaInner, aaOuter, d);
            col.a *= a;
            col.a *= clipMask;
        } else {
            vec2 offs[4] = vec2[4](
                vec2(-0.33, -0.33), vec2(0.33, -0.33), vec2(0.33, 0.33), vec2(-0.33, 0.33)
            );
            float acc = 0.0;
            for (int i = 0; i < 4; i++) {
                vec2 ps = p + dx * offs[i].x + dy * offs[i].y;
                float dS = sdRoundBox(ps, halfSize, cornerRadii);
                float a = 1.0 - smoothstep(aaInner, aaOuter, dS);
                acc += a;
            }
            col.a *= acc * 0.25;
            col.a *= clipMask;
        }
    }

    // Premultiply for correct blending (ONE, ONE_MINUS_SRC_ALPHA) for non-textured paths
    col.rgb *= col.a;
    if (col.a <= 0.001) discard;
    FragColor = col;
}

