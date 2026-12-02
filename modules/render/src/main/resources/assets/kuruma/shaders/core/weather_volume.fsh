#version 330

// 1.21.11: проход на весь экран пайплайном с vanilla core/screenquad; юниформы 1.21.4 собраны в блок WeatherVolume
// (пишет WeatherRenderer), ProjMat/ModelViewMat — ванильные Projection/DynamicTransforms.
// 26.3: глубина reversed-Z (небо — 0.0), NDC z — по устройству (pulse:depth.glsl, RENDERPEARL_DEPTH_IS_ZERO_TO_ONE); InvViewProj —
// обратная reversed-Z матрица, которой нарисован кадр.
// 26.3: 3D-текстур в пайплайнах нет — шум 64³ (R — fbm Перлина, G — fbm Ворли) читается из 2D-атласа NoiseAtlas
// (pulse:pulse_noise3d.glsl; noise3d(p) — то же, что выборка 3D-шума с LINEAR и REPEAT; docs/port/shaders-java-contract.md §8).

// Kuruma: the game's depth is the usual one (sky 1.0, nearer is smaller), the reference's is reversed (ADR-0369).
const float PULSE_DEPTH_FAR = 1.0;

float pulse_depth_to_ndc(float deviceDepth) {
    return deviceDepth * 2.0 - 1.0;
}
// 26.3 pipelines cannot sample 3D textures. The tiling 64^3 RG8 noise volume (former NoiseVolume:
// R - Perlin fbm, G - Worley fbm) lives in a 2D atlas (NoiseAtlas): slice z is a 66x66 tile, i.e.
// 64x64 voxels plus a 1-texel border copied from the opposite edge, at column z % 8, row z / 8 ->
// 528x528 RG8_UNORM, LINEAR, CLAMP_TO_EDGE, one mip level. noise3d(p) returns exactly what
// texture(sampler3D, p).rg returned with LINEAR filtering and REPEAT on all three axes.

uniform sampler2D NoiseAtlas;

const float NOISE3D_SIZE = 64.0;
const float NOISE3D_TILE = 66.0;
const float NOISE3D_COLUMNS = 8.0;
const float NOISE3D_ATLAS = 528.0;

vec2 noise3d(vec3 p) {
    vec3 t = fract(p);
    vec2 inTile = t.xy * NOISE3D_SIZE + 1.0;
    float z = t.z * NOISE3D_SIZE - 0.5;
    float z0 = floor(z);
    float s0 = mod(z0, NOISE3D_SIZE);
    float s1 = mod(z0 + 1.0, NOISE3D_SIZE);
    vec2 o0 = vec2(mod(s0, NOISE3D_COLUMNS), floor(s0 / NOISE3D_COLUMNS)) * NOISE3D_TILE;
    vec2 o1 = vec2(mod(s1, NOISE3D_COLUMNS), floor(s1 / NOISE3D_COLUMNS)) * NOISE3D_TILE;
    vec2 a = textureLod(NoiseAtlas, (o0 + inTile) / NOISE3D_ATLAS, 0.0).rg;
    vec2 b = textureLod(NoiseAtlas, (o1 + inTile) / NOISE3D_ATLAS, 0.0).rg;
    return mix(a, b, z - z0);
}

layout(std140) uniform WeatherVolume {
    mat4 InvViewProj;
    ivec3 CamBlock;
    vec3 CamFrac;
    vec3 CamWrap;
    ivec2 HeightMin;
    float Scale;          // во сколько раз буфер меньше экрана
    int Pass;             // 0 — частицы и огоньки, 1 — туман
    float Time;
    float PixelAngle;     // угол одного пикселя экрана по вертикали
    vec4 LayerCell[4];    // xyz — размер ячейки, w — доля ячеек с частицей
    vec4 LayerOrigin[4];  // xyz — камера в едущей решётке, w — дальность слоя
    vec4 LayerVel[4];     // xyz — скорость частиц, w — радиус частицы
    vec4 LayerShape[4];   // x — выдержка, y — колыхание, z — непрозрачность, w — сила слоя
    vec3 RainLight;
    vec3 SnowLight;
    vec3 EmberColor;
    float Flash;
    vec3 FlashColor;
    float Spooky;
    float Blizzard;
    float Cover;
    float FogScale;
    float Daylight;
    vec2 Wind;            // ветер, блоков в секунду
    vec2 Sweep;           // снос позёмки по ветру (мир по модулю 512)
    float AutumnSky;      // осеннее небо: воздух с лучами (уступает грозе и снегу)
    float Shafts;         // 1 — лучи солнца в просветах туч
    vec2 AutumnDeck;      // камера в координатах туч осени (мир / 256 со сносом, по модулю 2)
    float AutumnCover;    // сколько неба в тучах осени; 0 — своих туч нет
    float CloudHeight;    // плоскость туч над камерой, блоки
    vec3 SunDir;
    vec3 SunLight;        // тёплое солнце осени, уже со временем суток
    vec3 AirLight;        // рассеянный свет неба
    vec4 Wisps[8];
    vec4 WispTints[8];
    int WispCount;
};

// Weather, объём в уменьшенном буфере. Проход 0 (половина разрешения) — капли, снежинки, угольки,
// листья и огоньки; проход 1 (четверть) — стелющийся туман Хэллоуина, позёмка метели и воздух осени
// с лучами солнца: они плавные, а шаги луча со сдвигом шумят — weather_merge размывает их отдельно
// от резких частиц. Пишет premultiplied:
// rgb — что добавить, a — сколько кадра закрыть; weather_merge сводит это на экран по глубине.
//
// Частицы живут в мире, а не на экране: луч из камеры идёт по решётке ячеек (3D DDA), в каждой
// ячейке — не больше одной частицы со своим местом по хешу. Решётка едет вместе с частицами
// (LayerOrigin считает java), поэтому они падают и сносятся ветром, а поворот камеры их не
// двигает. Частица видна, только если она ближе стены (по глубине) и над крышей своего столбца
// (по карте столбцов) — в доме и под деревом сухо. След частицы — её путь за выдержку: дождь
// становится штрихом, метель — смазанными хлопьями. Тоньше пикселя частица не сжимается, а
// бледнеет — даль превращается в ровную пелену без ряби.

// проход на весь экран: vanilla core/screenquad отдаёт texCoord 0..1
in vec2 texCoord;
#define uv texCoord

uniform sampler2D SceneDepth;   // глубина во всё разрешение
uniform sampler2D Heights;
uniform sampler2D Lightmap;     // ванильный лайтмап мира 16×16: x — свет блоков, y — свет неба

/**
 * Чем мир освещён под открытым небом сейчас — тексель лайтмапа «блоки 0, небо 15»: им ваниль светит
 * землю и траву (луна ночью, яркость из настроек, Full Bright, ночное зрение). Небо и туман по таймлайну
 * ночью почти чёрные (небо ×0, туман ×0.06) — свет листа только от них давал чёрные пятна на земле,
 * которая светлее их в разы.
 */
vec3 WorldLight;



// слои: 0 — дождь, 1 — снег, 2 — угольки, 3 — листья





out vec4 fragColor;

const int HEIGHT_SIZE = 256;
const float UNKNOWN = -20000.0;

// Kuruma: the column map is RGBA8: R and G are the height as 16 bits, (y + 256) * 64, 0 for a column not known, B the flags.
vec2 heightCell(ivec2 at) {
    vec4 t = texelFetch(Heights, at, 0);
    float code = floor(t.r * 255.0 + 0.5) * 256.0 + floor(t.g * 255.0 + 0.5);
    return code < 0.5 ? vec2(UNKNOWN, 0.0) : vec2(code / 64.0 - 256.0, floor(t.b * 255.0 + 0.5));
}

uint mixBits(uint x) {
    x ^= x >> 16;
    x *= 0x7feb352dU;
    x ^= x >> 15;
    x *= 0x846ca68bU;
    x ^= x >> 16;
    return x;
}

vec4 hash4(ivec3 c, int salt) {
    uvec3 u = uvec3(c & 0xFFFFF);
    uint h = mixBits(u.x + mixBits(u.y + mixBits(u.z + uint(salt) * 0x9e3779b9U)));
    uint g = mixBits(h ^ 0x68e31da4U);
    return vec4(uvec4(h & 0xFFFFU, h >> 16, g & 0xFFFFU, g >> 16)) / 65535.0;
}

float perlin(vec3 p) {
    return clamp((noise3d(p).r - 0.46) * 1.7 + 0.5, 0.0, 1.0);
}

float worley(vec3 p) {
    return clamp((noise3d(p).g - 0.475) * 1.9 + 0.5, 0.0, 1.0);
}

vec3 unproject(vec2 ndc, float depth) {
    vec4 p = InvViewProj * vec4(ndc, pulse_depth_to_ndc(depth), 1.0);
    return p.xyz / p.w;
}

ivec2 columnOf(vec3 rel) {
    return CamBlock.xz + ivec2(floor(CamFrac.xz + rel.xz));
}

float worldY(vec3 rel) {
    return float(CamBlock.y) + CamFrac.y + rel.y;
}

/** Верх столбца; вне окна карты — неизвестно. */
float columnTop(ivec2 col) {
    ivec2 rel = col - HeightMin;
    if (rel.x < 0 || rel.y < 0 || rel.x >= HEIGHT_SIZE || rel.y >= HEIGHT_SIZE) return UNKNOWN;
    return heightCell(col & (HEIGHT_SIZE - 1)).r;
}

/** Флаги верхнего блока столбца (1 вода, 2 лава, 4 листва, 8 песок и снег, 16 трава); вне окна — 0. */
int columnFlags(ivec2 col) {
    ivec2 rel = col - HeightMin;
    if (rel.x < 0 || rel.y < 0 || rel.x >= HEIGHT_SIZE || rel.y >= HEIGHT_SIZE) return 0;
    return int(heightCell(col & (HEIGHT_SIZE - 1)).g + 0.5);
}

// ===================== тучи осени =====================
// та же форма, что autumnField в weather_scene: тени и лучи совпадают с тучами на небе

float autumnField(vec2 c) {
    return perlin(vec3(c * 0.5, Time * 0.0016)) * 0.6 + worley(vec3(c * 2.0 + 0.71, Time * 0.005)) * 0.28
            + perlin(vec3(c * 4.0 + 0.37, Time * 0.0047)) * 0.12;
}

/** Сколько солнца доходит сквозь тучи до точки q (относительно камеры). */
float cloudSun(vec3 q) {
    if (AutumnCover <= 0.001) return 1.0;
    float sy = max(SunDir.y, 0.12);
    vec2 hit = q.xz + SunDir.xz / sy * (CloudHeight - q.y);
    float n = autumnField(AutumnDeck + hit / 256.0);
    float th = 1.0 - AutumnCover;
    // край тени мягкий: свет огибает край тучи, а не режется по нему
    return 1.0 - smoothstep(th - 0.06, th + 0.2, n) * (0.55 + 0.4 * smoothstep(th, th + 0.4, n));
}

/** Солнце не закрыто ни кроной, ни крышей: две пробы вдоль луча к солнцу, на 1.5 и 5 блоков вверх. */
float terrainSun(vec3 q) {
    float sy = max(SunDir.y, 0.15);
    for (int i = 0; i < 2; i++) {
        float up = i == 0 ? 1.5 : 5.0;
        vec3 s = q + SunDir / sy * up;
        float top = columnTop(columnOf(s));
        if (top > UNKNOWN + 1.0 && worldY(s) < top) return 0.0;
    }
    return 1.0;
}

/**
 * Лист: плоская пластинка с острыми концами, кувыркается — плоскость качается маятником и
 * вертится вокруг отвесной оси, поэтому лист то виден целиком, то ребром. Вблизи луч пересекается
 * с плоскостью листа. Дальше, где лист в пару пикселей буфера, — пятно: проекция листа на экран
 * гауссом той же площади, вытянутым и повёрнутым как лист, но не тоньше пикселя. Форма в пиксель
 * проваливалась бы между лучами и, развернувшись ребром, вспыхивала — мигала. Цвет — палитра осени
 * по хешу, свет — небо и солнце (сквозь тучи), против солнца лист просвечивает. range — дальняя
 * граница слоя: к ней листья гаснут.
 */
void leaf(vec3 dir, vec3 c, vec4 h, float tEnd, float size, float pixel, float range, inout vec4 acc) {
    float tc = dot(dir, c);
    if (tc < 0.3 || tc > tEnd) return;
    float L = size * (0.85 + 0.6 * h.y), Wd = L * 0.52;
    // разброс пикселя в пятне — около полупикселя буфера: уже — проваливается между лучами
    float s2 = tc * pixel * tc * pixel * 0.6;
    vec3 r = dir * tc - c;
    float reach = L + 3.0 * sqrt(s2);
    if (dot(r, r) > reach * reach) return;
    // 1 — лист в несколько пикселей буфера: форма по плоскости; 0 — пятно
    float lod = smoothstep(2.0, 4.0, Wd / (tc * pixel));
    float ph = h.x * 6.2831853;
    float tilt = 0.75 + 0.6 * sin(Time * (1.4 + h.y * 1.1) + ph);
    float spin = Time * (0.5 + h.z * 1.3) * (h.y > 0.5 ? 1.0 : -1.0) + ph * 3.0;
    vec3 n = vec3(sin(tilt) * cos(spin), cos(tilt), sin(tilt) * sin(spin));
    vec3 t0 = normalize(cross(n, vec3(0.0, 0.0, 1.0) + vec3(0.3, 0.0, 0.0) * step(0.9, abs(n.z))));
    vec3 t1 = cross(n, t0);
    float roll = h.w * 40.0 + Time * (h.x - 0.5) * 1.4;
    vec3 A = t0 * cos(roll) + t1 * sin(roll), B = cross(n, A);
    float den = dot(dir, n);
    den = abs(den) < 1.0e-3 ? 1.0e-3 : den;
    vec3 q = dir * tc;
    float near = 0.0, u = 0.0, v = 1.0, aa = 0.8;
    if (lod > 0.0) {
        float th = dot(c, n) / den;
        if (th > 0.3 && th < tEnd) {
            vec3 lq = dir * th - c;
            u = dot(lq, A) / L;
            v = dot(lq, B) / Wd;
            // по ребру лист тонок: пиксель на нём шире, чем сам лист; край — в пиксель буфера
            float foot = th * pixel / max(abs(den), 0.25) * 0.9;
            aa = min(foot / Wd + 0.04, 0.8);
            near = (1.0 - smoothstep(-aa, aa, abs(v) - (1.0 - u * u))) * clamp(Wd * 2.0 / (th * pixel), 0.0, 1.0)
                    * smoothstep(0.03, 0.2, abs(den));
            if (near > 0.0) q = dir * th;
        }
    }
    float far = 0.0;
    if (lod < 1.0) {
        // пятно — гаусс с разбросом самого лепестка |v| < 1 − u² (0.2·L² вдоль, 0.229·Wd² поперёк),
        // повёрнутого и сплюснутого так, как лист виден с камеры, плюс разброс пикселя; вес —
        // видимая площадь 8/3·L·Wd·|cos|, ребром лист гаснет не до нуля
        vec3 e1 = normalize(cross(dir, abs(dir.y) < 0.99 ? vec3(0.0, 1.0, 0.0) : vec3(1.0, 0.0, 0.0)));
        vec3 e2 = cross(dir, e1);
        vec2 a2 = vec2(dot(A, e1), dot(A, e2)) * L, b2 = vec2(dot(B, e1), dot(B, e2)) * Wd;
        vec2 r2 = vec2(dot(r, e1), dot(r, e2));
        float sxx = 0.2 * a2.x * a2.x + 0.229 * b2.x * b2.x + s2;
        float syy = 0.2 * a2.y * a2.y + 0.229 * b2.y * b2.y + s2;
        float sxy = 0.2 * a2.x * a2.y + 0.229 * b2.x * b2.y;
        float det = sxx * syy - sxy * sxy;
        float m = (syy * r2.x * r2.x - 2.0 * sxy * r2.x * r2.y + sxx * r2.y * r2.y) / det;
        float area = 2.67 * L * Wd * mix(abs(den), 0.55, 0.5);
        far = min(area / (6.2831853 * sqrt(det)) * exp(-0.5 * m), 1.0);
    }
    float a = mix(far, near, lod);
    if (a <= 0.002) return;
    if (worldY(q) <= columnTop(columnOf(q)) && (columnFlags(columnOf(q)) & 4) == 0) return;
    float x = h.z;
    vec3 albedo = x < 0.32 ? vec3(0.8, 0.56, 0.1) : x < 0.62 ? vec3(0.8, 0.34, 0.07) : x < 0.84 ? vec3(0.58, 0.12, 0.05) : vec3(0.42, 0.25, 0.1);
    albedo *= 0.85 + 0.3 * h.w;
    // прожилка по длинной оси — темнее
    albedo *= 1.0 - 0.25 * lod * (1.0 - smoothstep(0.0, 0.12 + aa, abs(v))) * step(abs(u), 0.95);
    float sun = cloudSun(q) * terrainSun(q);
    // вдали блик от кувыркания приглушён
    float facing = mix(0.5, abs(dot(n, SunDir)), 0.5 + 0.5 * lod);
    float back = pow(max(dot(dir, SunDir), 0.0), 3.0) * (1.0 - facing * 0.5);
    vec3 light = AirLight * 0.62 + SunLight * sun * (facing * 0.55 + back * 0.9) + FlashColor * Flash * 0.7;
    // солнце село — лист не темнее земли под тем же светом (WorldLight); днём (Daylight 1) всё как было
    light = max(light, WorldLight * (0.8 * (1.0 - Daylight)));
    // к границе слоя гаснет, а не обрывается
    a *= smoothstep(0.3, 0.9, tc) * (1.0 - smoothstep(range * 0.8, range, tc));
    vec3 col = albedo * light;
    acc.rgb += (1.0 - acc.a) * col * a;
    acc.a += (1.0 - acc.a) * a;
}

/** Один слой частиц вдоль луча dir до sceneDist; копит цвет спереди назад и свечение. */
void layer(int k, vec3 dir, float sceneDist, inout vec4 acc, inout vec3 glow) {
    vec4 shape = LayerShape[k];
    if (shape.w <= 0.001) return;
    vec4 cellInfo = LayerCell[k];
    vec4 origin = LayerOrigin[k];
    vec4 vel = LayerVel[k];
    vec3 C = cellInfo.xyz;
    float density = cellInfo.w * min(shape.w, 1.0);
    float tEnd = min(sceneDist, origin.w);

    vec3 o = origin.xyz / C;
    vec3 d = dir / C;
    d = vec3(abs(d.x) < 1.0e-6 ? 1.0e-6 : d.x, abs(d.y) < 1.0e-6 ? 1.0e-6 : d.y, abs(d.z) < 1.0e-6 ? 1.0e-6 : d.z);
    ivec3 cell = ivec3(floor(o));
    ivec3 stp = ivec3(sign(d));
    vec3 inv = 1.0 / d;
    vec3 tMax = (vec3(cell) + max(vec3(stp), vec3(0.0)) - o) * inv;
    vec3 tDelta = abs(inv);

    vec3 e = vel.xyz * shape.x * 0.5;           // половина следа за выдержку
    float ee = dot(e, e);
    float de = dot(dir, e);
    float den = ee - de * de;
    // частица не тоньше пикселя этого буфера
    float pixel = PixelAngle * Scale * 0.6;
    float t = 0.0;

    // hash4(cell & 1023, k * 7 + 1) по слоям: z и y меняются не на каждом шаге — их слои
    // переносятся, на шаге пересчитывается только своё (целые — результат тот же бит в бит)
    uint salt = uint(k * 7 + 1) * 0x9e3779b9U;
    uint hz = mixBits(uint(cell.z & 1023) + salt);
    uint hyz = mixBits(uint(cell.y & 1023) + hz);
    for (int i = 0; i < 80; i++) {
        uint hx = mixBits(uint(cell.x & 1023) + hyz);
        uint hg = mixBits(hx ^ 0x68e31da4U);
        vec4 h = vec4(uvec4(hx & 0xFFFFU, hx >> 16, hg & 0xFFFFU, hg >> 16)) / 65535.0;
        if (h.w < density) {
            vec3 off = 0.5 + (h.xyz - 0.5) * vec3(0.5, 0.62, 0.5);
            vec3 c = (vec3(cell) + off) * C - origin.xyz;
            if (shape.y > 0.0) {
                float ph = h.x * 6.2831853;
                c += vec3(sin(Time * (1.1 + h.y) + ph), sin(Time * (0.7 + h.x) + ph * 2.3) * 0.4,
                        cos(Time * (0.9 + h.z) + ph * 1.7)) * shape.y;
            }
            if (k == 3) {
                // листьев больше у деревьев; в чистом поле — те, что принёс ветер
                if (h.w < density * 0.35 || (columnFlags(columnOf(c)) & 4) != 0) {
                    leaf(dir, c, hash4(cell & 1023, 37), tEnd, vel.w, pixel, origin.w, acc);
                }
            } else {
            float dc = dot(dir, c);
            float ec = dot(e, c);
            // след у каждой частицы своей длины: метель не строится в ровные чёрточки
            float len = 0.55 + 0.45 * h.z;
            float s = den > 1.0e-7 ? clamp((dc * de - ec) / (den * len), -1.0, 1.0) : 0.0;
            float tr = dc + s * de * len;
            if (tr > 0.25 && tr < tEnd) {
                vec3 q = dir * tr;
                vec3 off3 = q - c - e * (s * len);
                float dd2 = dot(off3, off3);
                float r = vel.w * (0.65 + 0.7 * h.y);
                // у самой камеры снежинки вне фокуса — крупнее и прозрачнее
                float blur = k == 1 ? max(0.0, 1.2 - tr) * 0.035 : 0.0;
                float re = max(max(r, tr * pixel), blur);
                if (dd2 < re * re * 6.0 && worldY(q) > columnTop(columnOf(q))) {
                    float cover = r / re;
                    float far = 1.0 - smoothstep(origin.w * 0.6, origin.w, tr);
                    float profile = exp(-dd2 / (re * re) * 2.2);
                    if (k == 0) {
                        // дождь: штрих тоньше к концам, у камеры гаснет
                        float a = shape.z * cover * profile * (1.0 - s * s) * far * smoothstep(0.3, 1.4, tr);
                        vec3 col = RainLight * (0.8 + 0.4 * h.z) + FlashColor * Flash * 0.9;
                        acc.rgb += (1.0 - acc.a) * col * a;
                        acc.a += (1.0 - acc.a) * a;
                    } else if (k == 1) {
                        float a = shape.z * cover * cover * profile * far * smoothstep(0.25, 0.6, tr);
                        vec3 col = SnowLight * (0.85 + 0.3 * h.z) + FlashColor * Flash * 0.7;
                        acc.rgb += (1.0 - acc.a) * col * a;
                        acc.a += (1.0 - acc.a) * a;
                    } else {
                        // уголёк: светится, мерцает, вокруг ореол
                        float flicker = 0.55 + 0.45 * sin(Time * (6.0 + h.z * 9.0) + h.x * 40.0);
                        float halo = 0.12 / (1.0 + dd2 / (re * re * 9.0)) * cover;
                        glow += EmberColor * flicker * (profile * cover * cover * 1.6 + halo) * far * smoothstep(0.3, 1.0, tr) * shape.z;
                    }
                }
            }
            }
        }
        if (tMax.x < tMax.y && tMax.x < tMax.z) {
            t = tMax.x;
            tMax.x += tDelta.x;
            cell.x += stp.x;
        } else if (tMax.y < tMax.z) {
            t = tMax.y;
            tMax.y += tDelta.y;
            cell.y += stp.y;
            hyz = mixBits(uint(cell.y & 1023) + hz);
        } else {
            t = tMax.z;
            tMax.z += tDelta.z;
            cell.z += stp.z;
            hz = mixBits(uint(cell.z & 1023) + salt);
            hyz = mixBits(uint(cell.y & 1023) + hz);
        }
        if (t > tEnd || acc.a > 0.97) break;
    }
}

/**
 * Хэллоуин: стелющийся туман. Жмётся к земле по карте столбцов (под крышей и в пещере его нет),
 * клочьями плывёт по ветру, у самой камеры редеет, светится от огоньков и луны.
 */
vec4 groundFog(vec3 dir, float dist) {
    const int STEPS = 16;
    float tMax = min(dist, 80.0);
    float dt = tMax / float(STEPS);
    float jitter = fract(52.9829189 * fract(dot(gl_FragCoord.xy, vec2(0.06711056, 0.00583715))));
    vec3 moonLight = vec3(0.3, 0.17, 0.4) * mix(0.55, 1.15, Daylight) + vec3(0.12, 0.04, 0.0);
    float T = 1.0;
    vec3 acc = vec3(0.0);
    for (int i = 0; i < STEPS; i++) {
        float t = (float(i) + jitter) * dt;
        vec3 q = dir * t;
        float top = columnTop(columnOf(q));
        float ground = top > UNKNOWN + 1.0 ? top : float(CamBlock.y) - 1.0;
        float above = worldY(q) - ground;
        if (above < -0.6) continue;
        float dens = exp(-max(above, 0.0) * 0.62);
        float n = perlin((CamWrap + q) / 32.0 + vec3(Time * 0.011, Time * 0.003, Time * 0.007));
        dens *= 0.12 + 1.4 * smoothstep(0.4, 0.85, n);
        dens *= 0.16 * Spooky * FogScale * smoothstep(1.5, 12.0, t);
        vec3 light = moonLight;
        for (int k = 0; k < WispCount; k++) {
            vec3 tw = Wisps[k].xyz - q;
            light += WispTints[k].rgb * Wisps[k].w / (1.0 + dot(tw, tw) * 0.25) * 1.5;
        }
        light += FlashColor * Flash * 0.5;
        float a = 1.0 - exp(-dens * dt);
        acc += T * a * light;
        T *= 1.0 - a;
    }
    return vec4(acc, 1.0 - T);
}

/**
 * Метель: позёмка — снег несётся по земле струями по ветру, до колена, гуще в порывы. Лежит на
 * верхах столбцов: под крышей и в пещере её нет, а без снежного покрова нечему и мести. Струи
 * вытянуты по ветру — шум берётся трижды со сдвигом вдоль ветра — и с высотой клонятся по нему:
 * верх струи уносит дальше низа, поэтому пятно шума не встаёт столбом. Толщина слоя гуляет с
 * порывами, над кронами не метёт. Масштабы шума — степени двойки: снос Sweep заворачивается на
 * 512 блоках, и при другом периоде позёмка прыгала бы на каждом завороте.
 *
 * Слой тонкий — луч, что смотрит вниз, проходит его за пару шагов, и если брать плотность в точке
 * шага, каждый пиксель попадает в слой по-своему: в 5–10 блоках это рябь, которая ползёт на ходу.
 * Поэтому высота берётся не выборкой, а средним профиля по всему отрезку шага (driftRise в
 * замкнутом виде), а шаги у камеры чаще, чем вдали.
 */

// профиль позёмки по высоте над верхом столбца: у земли 1 (и на 0.1 ниже — верх столбца неровный),
// к top спадает как (1 − a/top)²; driftRise — его первообразная
float driftProfile(float a, float top) {
    float u = clamp(1.0 - a / top, 0.0, 1.0);
    return a < -0.1 ? 0.0 : a < 0.0 ? 1.0 : u * u;
}

float driftRise(float a, float top) {
    float u = clamp(1.0 - a / top, 0.0, 1.0);
    return clamp(a + 0.1, 0.0, 0.1) + (a > 0.0 ? top / 3.0 * (1.0 - u * u * u) : 0.0);
}

// доля пути луча: шаг у камеры втрое мельче, чем у дальнего края
float driftT(float u, float tMax) {
    return tMax * u * (0.35 + 0.65 * u);
}

vec4 groundDrift(vec3 dir, float dist) {
    const int STEPS = 32;
    float tMax = min(dist, 34.0);
    float jitter = fract(52.9829189 * fract(dot(gl_FragCoord.xy, vec2(0.06711056, 0.00583715))));
    float speed = length(Wind);
    vec2 wd = speed > 1.0e-3 ? Wind / speed : vec2(1.0, 0.0);
    float strength = Blizzard * FogScale * smoothstep(0.2, 0.7, Cover) * smoothstep(1.5, 6.0, speed);
    vec3 light = SnowLight * 0.92 + FlashColor * Flash * 0.6;
    float T = 1.0;
    vec3 acc = vec3(0.0);
    for (int i = 0; i < STEPS; i++) {
        float ta = driftT(float(i) / float(STEPS), tMax), tb = driftT(float(i + 1) / float(STEPS), tMax);
        float t = mix(ta, tb, jitter), dt = tb - ta;
        vec3 q = dir * t;
        ivec2 col = columnOf(q);
        ivec2 rel = col - HeightMin;
        if (rel.x < 0 || rel.y < 0 || rel.x >= HEIGHT_SIZE || rel.y >= HEIGHT_SIZE) continue;
        vec2 c = heightCell(col & (HEIGHT_SIZE - 1)).rg;
        // по кронам не метёт
        if (c.x <= UNKNOWN + 1.0 || (int(c.y + 0.5) & 4) != 0) continue;
        float above = worldY(q) - c.x;
        float aa = above + dir.y * (ta - t), ab = above + dir.y * (tb - t);
        if (max(aa, ab) < -0.1 || min(aa, ab) > 1.45) continue;
        vec2 s = CamWrap.xz + q.xz - Sweep;
        float gust = perlin(vec3(s / 32.0, Time * 0.02));
        float top = 0.55 + 0.9 * gust;
        if (min(aa, ab) > top) continue;
        float prof = abs(ab - aa) > 1.0e-3 ? (driftRise(ab, top) - driftRise(aa, top)) / (ab - aa) : driftProfile(above, top);
        // струи: три выборки вдоль ветра, верх унесён по ветру дальше низа. Вдали струйки сжаты
        // перспективой в доли пикселя и рябили бы, пока бегут, — их место плавно занимает крупный
        // рисунок того же среднего, и порог у него мягче
        float hgt = clamp(above, 0.0, top);
        vec2 b = s - wd * (hgt * 1.8);
        float z = hgt * 0.45 + Time * 0.11;
        float far = smoothstep(4.0, 14.0, t);
        float n = perlin(vec3(b / 16.0, z * 0.4 + 0.37));
        if (far < 1.0) {
            float fine = (perlin(vec3(b / 4.0, z)) + perlin(vec3((b + wd) / 4.0, z)) + perlin(vec3((b + wd * 2.0) / 4.0, z))) / 3.0;
            n = mix(fine, n, far);
        }
        float w = 0.13 + 0.14 * far;
        float dens = prof * smoothstep(0.55 - w, 0.55 + w, n) * (0.3 + 1.4 * gust * gust);
        dens *= 1.2 * strength * smoothstep(0.8, 4.0, t);
        float a = 1.0 - exp(-dens * dt);
        acc += T * a * light;
        T *= 1.0 - a;
    }
    return vec4(acc, 1.0 - T);
}

/**
 * Осень: влажный воздух, в котором видно солнце. Тонкая дымка по всей дали и низовой туман у
 * земли; светит их небо и солнце — там, где до точки доходит солнце сквозь тучи и мимо крон.
 * Отсюда лучи: в просветах туч и между деревьями свет стоит столбами, против солнца — ярче
 * (рассеяние вперёд). Туман гасит кадр слабее, чем светится: лучи видны, а даль не тонет.
 */
vec4 autumnAir(vec3 dir, float dist) {
    const int STEPS = 20;
    float tMax = min(dist, 96.0);
    float jitter = fract(52.9829189 * fract(dot(gl_FragCoord.xy, vec2(0.06711056, 0.00583715))));
    float mu = dot(dir, SunDir);
    // Хеньи — Гринстейн, g 0.6 вперёд и изотропная часть; 1 — как рассеяние во все стороны
    float g = 0.5;
    float phase = 0.5 + 0.35 * (1.0 - g * g) / pow(1.0 + g * g - 2.0 * g * mu, 1.5);
    vec3 sky = AirLight * 0.4 + FlashColor * Flash * 0.4;
    float T = 1.0;
    vec3 acc = vec3(0.0);
    for (int i = 0; i < STEPS; i++) {
        float ta = driftT(float(i) / float(STEPS), tMax), tb = driftT(float(i + 1) / float(STEPS), tMax);
        float t = mix(ta, tb, jitter), dt = tb - ta;
        vec3 q = dir * t;
        ivec2 col = columnOf(q);
        float top = columnTop(col);
        float ground = top > UNKNOWN + 1.0 ? top : float(CamBlock.y) - 1.0;
        float above = worldY(q) - ground;
        // в доме тумана нет; под кроной — есть, там и лучи между листвой
        if (above < 0.0 && top > UNKNOWN + 1.0 && (columnFlags(col) & 4) == 0) continue;
        float mist = perlin((CamWrap + q) / 32.0 + vec3(Time * 0.006, Time * 0.002, Time * 0.004));
        float dens = 0.0012 + 0.022 * exp(-max(above, 0.0) * 0.6) * smoothstep(0.4, 0.8, mist);
        dens *= AutumnSky * FogScale * smoothstep(0.5, 6.0, t);
        float sun = Shafts > 0.5 ? cloudSun(q) * terrainSun(q) : 0.6;
        vec3 light = sky + SunLight * sun * phase * 0.6;
        float a = 1.0 - exp(-dens * dt);
        acc += T * a * light;
        T *= 1.0 - a * 0.55;
    }
    return vec4(acc, 1.0 - T);
}

void main() {
    ivec2 full = textureSize(SceneDepth, 0);
    // та же точка экрана, по которой сведение сверяет глубину
    ivec2 px = min(ivec2(gl_FragCoord.xy * Scale), full - 1);
    float depth = texelFetch(SceneDepth, px, 0).r;
    vec2 ndc = (vec2(px) + 0.5) / vec2(full) * 2.0 - 1.0;
    vec3 dir = normalize(unproject(ndc, PULSE_DEPTH_FAR));
    float dist = depth >= 1.0 ? 1.0e4 : length(unproject(ndc, depth));
    WorldLight = texelFetch(Lightmap, ivec2(0, 15), 0).rgb;
    if (Pass == 1) {
        vec4 f = Spooky > 0.001 ? groundFog(dir, dist) : vec4(0.0);
        if (Blizzard > 0.001) {
            vec4 d = groundDrift(dir, dist);
            f = vec4(f.rgb + (1.0 - f.a) * d.rgb, 1.0 - (1.0 - f.a) * (1.0 - d.a));
        }
        if (AutumnSky > 0.001) {
            vec4 d = autumnAir(dir, dist);
            f = vec4(f.rgb + (1.0 - f.a) * d.rgb, 1.0 - (1.0 - f.a) * (1.0 - d.a));
        }
        fragColor = f;
        return;
    }

    vec4 acc = vec4(0.0);
    vec3 glow = vec3(0.0);
    layer(0, dir, dist, acc, glow);
    layer(1, dir, dist, acc, glow);
    layer(2, dir, dist, acc, glow);
    layer(3, dir, dist, acc, glow);

    // огоньки: ядро и мягкий ореол, за стеной не видны
    for (int i = 0; i < WispCount; i++) {
        vec3 c = Wisps[i].xyz;
        float tr = dot(dir, c);
        if (tr > 0.1 && tr < dist + 0.2) {
            vec3 off = dir * tr - c;
            float dd2 = dot(off, off);
            float size = max(0.07, tr * PixelAngle * Scale);
            glow += WispTints[i].rgb * Wisps[i].w * (exp(-dd2 / (size * size)) * 2.2 + 0.5 / (1.0 + dd2 * 12.0));
        }
    }

    fragColor = vec4(acc.rgb + glow, acc.a);
}
