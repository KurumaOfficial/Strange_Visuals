#version 330

layout(std140) uniform Fog {
    vec4 FogColor;
    float FogEnvironmentalStart;
    float FogEnvironmentalEnd;
    float FogRenderDistanceStart;
    float FogRenderDistanceEnd;
    float FogSkyEnd;
    float FogCloudsEnd;
};

float linear_fog_value(float vertexDistance, float fogStart, float fogEnd) {
    if (vertexDistance <= fogStart) {
        return 0.0;
    } else if (vertexDistance >= fogEnd) {
        return 1.0;
    }

    return (vertexDistance - fogStart) / (fogEnd - fogStart);
}

float total_fog_value(float sphericalVertexDistance, float cylindricalVertexDistance, float environmentalStart, float environmantalEnd, float renderDistanceStart, float renderDistanceEnd) {
    return max(linear_fog_value(sphericalVertexDistance, environmentalStart, environmantalEnd), linear_fog_value(cylindricalVertexDistance, renderDistanceStart, renderDistanceEnd));
}

layout(std140) uniform Globals {
    ivec3 CameraBlockPos;
    vec3 CameraOffset;
    vec2 ScreenSize;
    float GlintAlpha;
    float GameTime;
    int MenuBlurRadius;
    int UseRgss;
};

// enchant_glint: the enchantment glint in one's own colour and pattern, drawn over the glint layer (or instead
// of vanilla's). The vanilla glint texture is not used: all patterns are procedural. Uniforms, one block:
//   GlintColorA.rgb - first colour, GlintColorA.a - brightness
//   GlintColorB.rgb - second colour, for the gradient (both already multiplied by the picker's alpha: the glint
//                     adds to the item's light, so a transparent colour is just a weaker light)
//   GlintParams     - x: colour (0 static, 1 gradient, 2 pearl), y: pattern (0 silk, 1 snake, 2 pixels),
//                     z: time in seconds with speed applied
//   GlintBase       - xy: size in texels of the texture under the glint, z: pattern units per texel (the .vsh
//                     applies it)
// Blend: colour added, alpha not written: the result lies on the item as light.

layout(std140) uniform GlintBlock {
    vec4 GlintColorA;
    vec4 GlintColorB;
    vec4 GlintParams;
    vec4 GlintBase;
};

in float sphericalVertexDistance;
in float cylindricalVertexDistance;
in vec2 texelCoord;
in vec2 baseCoord;

out vec4 fragColor;

const float TAU = 6.2831853;

float hash12(vec2 p) {
    vec3 p3 = fract(vec3(p.xyx) * 0.1031);
    p3 += dot(p3, p3.yzx + 33.33);
    return fract((p3.x + p3.y) * p3.z);
}

float noise(vec2 p) {
    vec2 i = floor(p);
    vec2 f = fract(p);
    vec2 u = f * f * (3.0 - 2.0 * f);
    return mix(mix(hash12(i), hash12(i + vec2(1.0, 0.0)), u.x),
               mix(hash12(i + vec2(0.0, 1.0)), hash12(i + vec2(1.0, 1.0)), u.x), u.y);
}

float fbm(vec2 p) {
    float s = 0.0;
    float a = 0.5;
    for (int i = 0; i < 4; i++) {
        s += noise(p) * a;
        p = p * 2.03 + vec2(13.7, 7.9);
        a *= 0.5;
    }
    return s;
}

vec3 hsv2rgb(vec3 c) {
    vec3 p = abs(fract(c.xxx + vec3(0.0, 2.0 / 3.0, 1.0 / 3.0)) * 6.0 - 3.0);
    return c.z * mix(vec3(1.0), clamp(p - 1.0, 0.0, 1.0), c.y);
}

vec3 rgb2hsv(vec3 c) {
    vec4 k = vec4(0.0, -1.0 / 3.0, 2.0 / 3.0, -1.0);
    vec4 p = mix(vec4(c.bg, k.wz), vec4(c.gb, k.xy), step(c.b, c.g));
    vec4 q = mix(vec4(p.xyw, c.r), vec4(c.r, p.yzx), step(p.x, c.r));
    float d = q.x - min(q.w, q.y);
    return vec3(abs(q.z + (q.w - q.y) / (6.0 * d + 1.0e-10)), d / (q.x + 1.0e-10), q.x);
}

// Цвет по фазе: узор сам решает, как фаза ложится на предмет
vec3 paint(float phase) {
    int mode = int(GlintParams.x + 0.5);
    if (mode == 1) {
        // Градиент туда и обратно: на стыке периода цвета не рвутся
        float s = 0.5 - 0.5 * cos(phase * TAU);
        return mix(GlintColorA.rgb, GlintColorB.rgb, s);
    }
    if (mode == 2) {
        // Перламутр: оттенок гуляет вокруг своего цвета, цвет мягче, по гребням светлый
        // отблеск. Серый цвет без оттенка остаётся серым, с одним отблеском
        vec3 hsv = rgb2hsv(GlintColorA.rgb);
        float drift = 0.10 * sin(phase * TAU) + 0.05 * sin(phase * TAU * 2.3 + 1.7);
        float sheen = pow(0.5 + 0.5 * cos(phase * TAU * 1.5), 6.0);
        vec3 shifted = hsv2rgb(vec3(fract(hsv.x + drift), hsv.y * 0.65, hsv.z));
        return mix(shifted, vec3(hsv.z), sheen * 0.5);
    }
    return GlintColorA.rgb;
}

// Белая сердцевина той же яркости, что цвет: вспышки светлеют, но не ярче выбранного цвета
vec3 hot(vec3 c, float amount) {
    return mix(c, vec3(max(c.r, max(c.g, c.b))), amount);
}

// 0 — Шёлк: тонкие волнистые ленты текут по предмету, как складки ткани на ветру, под ними —
// широкая мягкая волна. Свет лежит на всём предмете, ленты его только сгущают
vec3 silkPattern(vec2 p, float t) {
    float warp = sin(dot(p, vec2(-0.42, 0.91)) * 1.8 + t * 0.9);
    float flow = dot(p, vec2(0.86, 0.50));
    float ribbon = pow(0.5 + 0.5 * sin(flow * 5.0 + warp * 2.2 - t * 1.6), 6.0);
    float swell = pow(0.5 + 0.5 * sin(flow * 1.4 - warp * 0.8 - t * 0.6), 3.0);
    float light = 0.15 + ribbon * 0.9 + swell * 0.4;
    return hot(paint(flow * 0.12 - t * 0.08 + warp * 0.05), ribbon * 0.25) * light;
}

// Сторона «пикселя» пиксельных узоров в текселях: масштаб больше единицы укрупняет пиксели
float pixelBlock() {
    return max(1.0, floor(1.0 / (GlintBase.z * 4.0) + 0.5));
}

// Номер клетки на кривой Гильберта 16×16: кривая обходит каждую клетку по разу, и соседние
// номера — соседние клетки
int hilbertIndex(ivec2 p) {
    int d = 0;
    for (int s = 8; s > 0; s /= 2) {
        int rx = (p.x & s) > 0 ? 1 : 0;
        int ry = (p.y & s) > 0 ? 1 : 0;
        d += s * s * ((3 * rx) ^ ry);
        // Четверть разворачивается так, чтобы кривая в ней шла от входа к выходу
        if (ry == 0) {
            if (rx == 1) p = ivec2(15) - p;
            p = p.yx;
        }
    }
    return d;
}

// 1 — Змейка: по пикселям предмета ползут четыре светящиеся змейки с гаснущим хвостом. Путь —
// кривая Гильберта через весь квадрат 16×16, поэтому змейки петляют, как в лабиринте
vec3 snakePattern(float t) {
    float block = pixelBlock();
    vec2 cell = floor(texelCoord / block);
    float d = float(hilbertIndex(ivec2(mod(cell, 16.0))));
    // У каждого квадрата 16×16 свой сдвиг: у предметов в атласе это у каждого спрайта
    float shift = hash12(floor(cell / 16.0)) * 256.0;
    // Сколько клеток позади головы: 256 клеток пути на четыре змейки, ползут к большим номерам
    float behind = mod(t * 14.0 - d + shift, 64.0);
    float len = 18.0;
    float body = behind < len ? pow(1.0 - behind / len, 1.3) : 0.0;
    float head = step(behind, 0.999);
    float light = 0.06 + body + head * 0.6;
    return hot(paint(d / 256.0 - t * 0.05), head * 0.6) * light;
}

// 2 — Пиксели: по колонкам текселей предмета сверху вниз падают светящиеся капли с хвостами,
// как цифровой дождь; между каплями изредка мигают отдельные пиксели
vec3 pixelPattern(float t) {
    float block = pixelBlock();
    vec2 cell = floor(texelCoord / block);
    float h1 = hash12(vec2(cell.x, 7.0));
    float h2 = hash12(vec2(cell.x, 19.0));
    float h3 = hash12(vec2(cell.x, 31.0));
    float speed = (5.0 + 7.0 * h1) / block;
    float cycle = 22.0 + 18.0 * h2;
    float len = 3.0 + 5.0 * h3;
    // Сколько клеток позади головы капли: у текстуры v растёт вниз, капля падает
    float behind = mod(t * speed + h2 * 97.0 - cell.y, cycle);
    float drop = behind < len ? pow(1.0 - behind / len, 1.6) : 0.0;
    float head = step(behind, 0.999);
    float blink = step(0.93, hash12(cell + floor(t * 3.0 + h1 * 5.0)));
    float light = drop * 1.1 + head * 0.8 + blink * 0.25 + 0.07;
    return hot(paint(cell.x * 0.05 + h1 * 0.25 - t * 0.08), head * 0.5) * light;
}

void main() {
    float t = GlintParams.z;
    int pattern = int(GlintParams.y + 0.5);
    vec3 glow;
    if (pattern == 1) {
        glow = snakePattern(t);
    } else if (pattern == 2) {
        glow = pixelPattern(t);
    } else {
        glow = silkPattern(baseCoord, t);
    }
    float fade = (1.0 - total_fog_value(sphericalVertexDistance, cylindricalVertexDistance,
            FogEnvironmentalStart, FogEnvironmentalEnd, FogRenderDistanceStart, FogRenderDistanceEnd)) * GlintAlpha;
    fragColor = vec4(glow * GlintColorA.a * fade, 1.0);
}
