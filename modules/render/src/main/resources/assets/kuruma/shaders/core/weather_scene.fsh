#version 330

// 1.21.11: проход на весь экран пайплайном с vanilla core/screenquad; юниформы 1.21.4 собраны в блок WeatherScene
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

layout(std140) uniform WeatherScene {
    mat4 ViewProj;      // мир относительно камеры → клип
    mat4 InvViewProj;
    ivec3 CamBlock;     // блок камеры
    vec3 CamFrac;       // камера внутри блока
    vec3 CamWrap;       // камера по модулю 2048 — для узоров, чтобы float не терял точность
    ivec2 HeightMin;    // угол окна карты столбцов в мире
    float Time;
    vec2 DeckScroll;    // снос туч ветром
    float Rain;         // сила дождя 0..1
    float Wet;          // насколько промок мир 0..1 (копится, пока идёт дождь)
    float Snow;         // сила снегопада
    float Cover;        // снежный покров 0..1 (копится)
    float Storm;        // гроза: тьма и тяжёлые тучи
    float Blizzard;     // метель: белая мгла
    float Spooky;       // Хэллоуин
    float Autumn;       // осень: краски, листва на земле
    float AutumnSky;    // осеннее небо: тучи с просветами, их тени, дымка (уступает грозе и снегу)
    float Foliage;      // 1 — кроны и трава в красках осени
    float Litter;       // 1 — опавшая листва на земле и воде
    float AutumnGlow;   // 1 — осенний тон: тёплый свет и тени туч на гранях, тёплое ясное небо
    float Surface;      // 1 — поверхностям есть что менять (WeatherRig.surface); 0 — только дымка и небо
    vec2 AutumnDeck;    // камера в координатах туч осени (мир / 256 со сносом, по модулю 2)
    float AutumnCover;  // сколько неба в тучах осени; 0 — своих туч нет
    float CloudHeight;  // плоскость туч над камерой, блоки
    vec3 SunLight;      // тёплое солнце осени, уже со временем суток
    float FogScale;     // множитель тумана из настроек
    float Puddles;      // 1 — лужи
    float Reflections;  // 1 — отражения мира в лужах
    float Clouds;       // 1 — свои тучи вместо неба
    float Indoor;       // 1 — камера под крышей: ближняя дымка редеет
    vec3 SkyColor;      // ванильный цвет неба (уже с дождём, ночью и вспышками)
    vec3 FogColor;      // ванильный цвет тумана
    vec3 SunDir;
    vec3 MoonDir;       // кровавая луна Хэллоуина
    float Daylight;     // 0 ночь .. 1 день
    float SkyLight;     // яркость неба мира 0.2..1
    float Flash;        // свет молнии сейчас
    vec3 FlashPos;      // где молния, относительно камеры
    vec3 FlashColor;
    vec2 FlashDeck;     // молния в координатах туч
    vec4 Wisps[8];      // огоньки: xyz относительно камеры, w — яркость
    vec4 WispTints[8];
    int WispCount;
    vec4 Splashes[16];  // шаги по лужам: xyz относительно камеры, w — возраст, секунды
    int SplashCount;
    vec2 Wind;          // ветер, блоков в секунду по x и z
    ivec2 TrackMin;     // угол окна следов в мире, тексели
    float TrackDepth;   // толщина снега, блоки: на столько ноги его и продавливают
    float Footprints;   // 1 — следы на снегу
    float TrackClock;   // часы снегопада: следы засыпает по ним
    float TrackFill;    // за сколько этих секунд след засыпает совсем
    float Masked;       // 1 — TerrainDepth снят в этом кадре
};

// Weather, первый проход по готовому кадру мира: намокание, лужи с отражениями и рябью от
// капель, снежный покров со снежными шапками и следами, тучи на месте неба, свет молний и
// огоньков, дымка. Пишет кадр целиком в свой буфер; капли, снежинки и туман Хэллоуина считает
// weather_volume.
//
// Где мокро и где лежит снег, решает карта столбцов вокруг камеры (Heights, 256×256 блоков,
// адрес по модулю): верх столбца по MOTION_BLOCKING и флаги верхнего блока. Грань сверху мокнет,
// только если лежит в верхнем блоке своего столбца — под крышей, листвой и в пещерах сухо, а
// сущности стоят выше верхнего блока, и покров на них не ложится.

// проход на весь экран: vanilla core/screenquad отдаёт texCoord 0..1
in vec2 texCoord;
#define uv texCoord

uniform sampler2D SceneColor;
uniform sampler2D SceneDepth;
uniform sampler2D TerrainDepth; // глубина мира до сущностей (см. Masked)
uniform sampler2D Heights;      // R — y над верхним блоком столбца, G — флаги верхнего блока







uniform sampler2D Tracks;       // продавленный снег: R32F по пикселю модели, тор (WeatherTracks)
uniform sampler2D TrackCoarse;  // по блокам: до какого момента по часам снегопада там есть следы

out vec4 fragColor;

const int HEIGHT_SIZE = 256;
const float UNKNOWN = -20000.0;

// Kuruma: the column map is RGBA8: R and G are the height as 16 bits, (y + 256) * 64, 0 for a column not known, B the flags.
vec2 heightCell(ivec2 at) {
    vec4 t = texelFetch(Heights, at, 0);
    float code = floor(t.r * 255.0 + 0.5) * 256.0 + floor(t.g * 255.0 + 0.5);
    return code < 0.5 ? vec2(UNKNOWN, 0.0) : vec2(code / 64.0 - 256.0, floor(t.b * 255.0 + 0.5));
}
const int TRACK_RES = 16;
const int TRACK_BLOCKS = 64;
const int TRACK_SIZE = TRACK_RES * TRACK_BLOCKS;
const float TRACK_RIM = 0.25;    // валик — до такой доли толщины снега
const vec3 SNOW_ALBEDO = vec3(0.8, 0.83, 0.88);

// Kuruma: the track maps are RGBA8 holding the four bytes of a float, least significant first.
float trackFloat(vec4 t) {
    uvec4 b = uvec4(t * 255.0 + 0.5);
    return uintBitsToFloat(b.r | (b.g << 8) | (b.b << 16) | (b.a << 24));
}

// угол одного пикселя экрана (считает main): след пикселя на ровной грани — по нему, а не по
// foot из соседей глубины, что скачет на скользящем угле и у краёв
float PixelRay = 0.001;
// пиксель нарисован поверх мира: игрок, моб, предмет, блок-сущность, прозрачный блок
bool Overlaid = false;

// ===================== общее =====================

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

// шум с растяжкой: сырые значения объёма лежат около 0.46 ± 0.14
float perlin(vec3 p) {
    return clamp((noise3d(p).r - 0.46) * 1.7 + 0.5, 0.0, 1.0);
}

float worley(vec3 p) {
    return clamp((noise3d(p).g - 0.475) * 1.9 + 0.5, 0.0, 1.0);
}

float luma(vec3 c) {
    return dot(c, vec3(0.2126, 0.7152, 0.0722));
}

vec3 unproject(vec2 ndc, float depth) {
    vec4 p = InvViewProj * vec4(ndc, pulse_depth_to_ndc(depth), 1.0);
    return p.xyz / p.w;
}

/** Глубина вдоль взгляда (w клипа) у точки экрана с глубиной depth. */
float viewW(vec2 ndc, float depth) {
    return 1.0 / (InvViewProj * vec4(ndc, pulse_depth_to_ndc(depth), 1.0)).w;
}

ivec2 columnOf(vec3 rel) {
    return CamBlock.xz + ivec2(floor(CamFrac.xz + rel.xz));
}

/**
 * Клетка узора со стороной 1/scale у точки L. Грань блока лежит ровно на границе клеток, и floor
 * от шума глубины прыгал бы между соседними — ось, по которой точка на границе, округляется.
 * Нормаль не нужна: у края и у дырявой листвы она ненадёжна.
 */
ivec3 cellOf(vec3 L, float scale, float dist) {
    vec3 q = L * scale, r = floor(q + 0.5);
    float tol = min((0.002 + dist * dist * 2.0e-6) * scale, 0.25);
    return ivec3(mix(floor(q), r, step(abs(q - r), vec3(tol))));
}

float worldY(vec3 rel) {
    return float(CamBlock.y) + CamFrac.y + rel.y;
}

/** Верх столбца и флаги; вне окна карты — неизвестно, считается открытым небом. */
vec2 column(ivec2 col) {
    ivec2 rel = col - HeightMin;
    if (rel.x < 0 || rel.y < 0 || rel.x >= HEIGHT_SIZE || rel.y >= HEIGHT_SIZE) return vec2(UNKNOWN, 0.0);
    return heightCell(col & (HEIGHT_SIZE - 1)).rg;
}

float depthNear(ivec2 px, vec2 size) {
    return texelFetch(SceneDepth, clamp(px, ivec2(0), ivec2(size) - 1), 0).r;
}

vec3 positionFrom(ivec2 px, float d, vec2 size) {
    return unproject((vec2(px) + 0.5) / size * 2.0 - 1.0, d);
}

/**
 * Нормаль по глубине. На плоской грани глубина буфера меняется по экрану линейно, поэтому из
 * соседей слева/справа (снизу/сверху) берётся тот, чьё продолжение через второго соседа точнее
 * приходит в эту точку. Просто ближний сосед на ребре блока бывает с другой грани — грань,
 * видная в лоб, плотнее по пикселям, — и пиксели у рёбер прыгали между гранями и мигали. Почти
 * осевую нормаль прижимает к оси: в мире из блоков почти все грани осевые, а вдали глубина шумит.
 * foot — размер пикселя на поверхности по длинной оси, блоки: по нему сглаживаются тонкие детали.
 */
vec3 normalAt(ivec2 px, vec3 c, vec2 size, out float foot) {
    float dc = depthNear(px, size);
    float l1 = depthNear(px - ivec2(1, 0), size), l2 = depthNear(px - ivec2(2, 0), size);
    float r1 = depthNear(px + ivec2(1, 0), size), r2 = depthNear(px + ivec2(2, 0), size);
    float b1 = depthNear(px - ivec2(0, 1), size), b2 = depthNear(px - ivec2(0, 2), size);
    float t1 = depthNear(px + ivec2(0, 1), size), t2 = depthNear(px + ivec2(0, 2), size);
    float er = abs(2.0 * r1 - r2 - dc), el = abs(2.0 * l1 - l2 - dc);
    float et = abs(2.0 * t1 - t2 - dc), eb = abs(2.0 * b1 - b2 - dc);
    vec3 dx = er < el ? positionFrom(px + ivec2(1, 0), r1, size) - c : c - positionFrom(px - ivec2(1, 0), l1, size);
    vec3 dy = et < eb ? positionFrom(px + ivec2(0, 1), t1, size) - c : c - positionFrom(px - ivec2(0, 1), b1, size);
    // по обеим осям глубина ровно продолжается через соседей: грань под пикселем точно эта
    bool planar = min(er, el) < 0.02 * abs(r1 - l1) + 3.0e-7 && min(et, eb) < 0.02 * abs(t1 - b1) + 3.0e-7;
    foot = max(length(dx), length(dy));
    vec3 n = normalize(cross(dx, dy));
    if (dot(n, c) > 0.0) n = -n;
    vec3 a = abs(n);
    float m = max(a.x, max(a.y, a.z));
    if (m > 0.9) n = vec3(a.x == m ? sign(n.x) : 0.0, a.y == m ? sign(n.y) : 0.0, a.z == m ? sign(n.z) : 0.0);

    // грань полного блока лежит на целой плоскости мира: там, где грань видна в пару рядов
    // пикселей (дальние уступы, листва с дырами), соседей для нормали нет, а плоскость — есть.
    // Грань на сетке в 1/16 (ступенька, плита, тропинка, лестница) — настоящая: её не трогать,
    // иначе у границы блока пиксели ступеньки перескакивали бы на соседнюю ось. Ровную окрестность
    // тоже: вода стоит на 8/9 блока, и на стыках водяных блоков (там x или z целые) нормаль
    // уходила вбок — по воде шла сетка
    if (m > 0.6 && !planar) {
        vec3 w = CamFrac + c;
        vec3 e = abs(w - floor(w + 0.5));
        float d2 = dot(c, c);
        float tol = 0.002 + d2 * 2.0e-6;
        int axis = a.x == m ? 0 : a.y == m ? 1 : 2;
        float e16 = abs(w[axis] * 16.0 - floor(w[axis] * 16.0 + 0.5)) / 16.0;
        if (e[axis] > tol && e16 > tol) {
            // своя ось не на плоскости, а другая — на ней: нормаль оттуда, лицом к камере
            int best = -1;
            for (int k = 0; k < 3; k++) {
                if (e[k] <= tol && (best < 0 || a[k] > a[best])) best = k;
            }
            if (best >= 0) {
                n = vec3(0.0);
                n[best] = c[best] > 0.0 ? -1.0 : 1.0;
            }
        }
    }
    return n;
}

// ===================== небо =====================

/** Ванильное небо по направлению: к горизонту — туман. Им же отражаются лужи. */
vec3 vanillaSky(vec3 d) {
    return mix(FogColor, SkyColor, smoothstep(-0.05, 0.45, d.y));
}

/** Рассеянный свет неба на мокром и на каплях. */
vec3 ambientSky() {
    return mix(FogColor, SkyColor, 0.5) * 1.15 + vec3(0.012);
}

/** Цвет дымки: в дождь — туман мира, в снег — холодная серая мгла, в метель темнее, не белая. */
vec3 hazeColor() {
    vec3 rain = mix(FogColor, SkyColor, 0.25);
    vec3 snow = mix(FogColor, vec3(0.6, 0.65, 0.72) * SkyLight, 0.55);
    vec3 blizzard = mix(FogColor, vec3(0.5, 0.55, 0.62) * SkyLight, 0.6);
    vec3 col = mix(rain, mix(snow, blizzard, Blizzard), clamp(Snow + Blizzard, 0.0, 1.0));
    // осень: влажная дымка, чуть тёплая
    col = mix(col, mix(FogColor, vec3(0.76, 0.72, 0.66) * SkyLight, 0.3), AutumnSky);
    return col + FlashColor * Flash * 0.12;
}

/** Тяжёлые тучи ливня и снегопада; у осени свои — AutumnCover. */
float deckCover() {
    return Clouds * (1.0 - AutumnSky) * clamp(max(Rain * 0.8 + Storm * 0.2, Snow * 0.86 + Blizzard * 0.14), 0.0, 1.0);
}

/** Слой туч: rgb — цвет, a — покрытие. Плоскость высоко над миром, ближе к горизонту плотнее. */
vec4 cloudDeck(vec3 d, float cover) {
    if (d.y <= 0.0 || cover <= 0.0) return vec4(0.0);
    vec2 p = d.xz / (d.y + 0.08) * 0.32 + DeckScroll;
    // множители кратны периоду сноса туч (64): на его стыке узор не прыгает
    float n = perlin(vec3(p * 0.5, Time * 0.0025)) * 0.55
            + perlin(vec3(p * 1.25 + 0.37, Time * 0.004)) * 0.3
            + worley(vec3(p * 2.5 + 0.71, Time * 0.006)) * 0.15;
    float shape = smoothstep(1.0 - cover - 0.12, 1.0 - cover + 0.3, n);
    float thick = smoothstep(0.42, 0.85, n);

    // подсветка с края, обращённого к солнцу: шум чуть дальше к солнцу тоньше — край светлее
    vec2 toSun = normalize(SunDir.xz + vec2(1.0e-4)) * 0.05;
    float ns = perlin(vec3((p + toSun) * 0.5, Time * 0.0025)) * 0.55
             + perlin(vec3((p + toSun) * 1.25 + 0.37, Time * 0.004)) * 0.3;
    float rim = clamp(0.5 + (n * 0.85 - ns) * 5.0, 0.0, 1.0) * max(SunDir.y + 0.2, 0.0) * Daylight;

    vec3 amb = ambientSky();
    // снеговые тучи — ровная серая пелена, ниже и плотнее дождевых: небо не светлее снега
    float wintry = clamp(Snow + Blizzard, 0.0, 1.0);
    amb = mix(amb, vec3(luma(amb)) * vec3(0.96, 0.99, 1.04), 0.55 * wintry) * (1.0 - 0.3 * wintry - 0.12 * Blizzard);
    vec3 light = amb * (0.9 + 0.18 * Daylight) * (1.0 - 0.22 * Storm) + vec3(0.02, 0.025, 0.035) * Daylight;
    vec3 dark = amb * mix(mix(0.5, 0.22, Storm), 0.64, wintry) * vec3(0.92, 0.95, 1.05);
    vec3 col = mix(light, dark, thick);
    col += amb * rim * (1.0 - Storm * 0.6) * (0.35 - 0.2 * wintry);

    // молния светит тучи изнутри
    float fl = Flash * exp(-length(p - FlashDeck) * 2.4) * (0.5 + thick);
    col += FlashColor * (fl * 1.6 + Flash * 0.12);

    // к горизонту тучи тонут в тумане
    float horizon = smoothstep(0.0, 0.32, d.y);
    col = mix(FogColor * 0.95 + FlashColor * Flash * 0.08, col, horizon);
    return vec4(col, shape * smoothstep(0.0, 0.06, d.y));
}

/** Ливень у горизонта: широкие мутные завесы от туч до земли. */
float rainShafts(vec3 d) {
    float az = atan(d.z, d.x) / 6.2831853;
    float n = perlin(vec3(az * 6.0, d.y * 0.7 + Time * 0.02, Time * 0.008));
    return smoothstep(0.5, 0.82, n) * (1.0 - smoothstep(0.0, 0.2, d.y)) * smoothstep(-0.1, 0.0, d.y);
}

vec3 spookySky(vec3 d) {
    float y = d.y;
    vec3 col = mix(vec3(0.62, 0.21, 0.07), vec3(0.17, 0.05, 0.2), smoothstep(-0.03, 0.22, y));
    col = mix(col, vec3(0.035, 0.016, 0.075), smoothstep(0.16, 0.85, y));
    col *= mix(1.0, 1.45, Daylight);

    // звёзды в просветах
    vec3 sd = d * 260.0;
    ivec3 sc = ivec3(floor(sd));
    vec4 sh = hash4(sc, 5);
    if (sh.w > 0.9965) {
        float s = smoothstep(0.42, 0.05, length(fract(sd) - 0.5 - (sh.xyz - 0.5) * 0.5));
        col += vec3(1.0, 0.9, 0.8) * s * (0.55 + 0.45 * sin(Time * 2.7 + sh.x * 40.0)) * smoothstep(0.08, 0.4, y);
    }

    // кровавая луна: диск в кратерах, затемнение к краю, ореол
    float c = dot(d, MoonDir);
    float ang = acos(clamp(c, -1.0, 1.0));
    const float R = 0.085;
    vec3 mu = normalize(cross(MoonDir, vec3(0.0, 1.0, 0.0)));
    vec3 mv = cross(mu, MoonDir);
    vec2 m = vec2(dot(d, mu), dot(d, mv)) / R;
    float crater = worley(vec3(m * 0.55 + 0.31, 0.42)) * 0.55 + perlin(vec3(m * 0.3 + 0.6, 0.8)) * 0.45;
    vec3 moon = mix(vec3(0.62, 0.1, 0.03), vec3(1.0, 0.5, 0.22), crater) * (1.0 - 0.45 * min(dot(m, m), 1.0));
    float outside = max(ang - R, 0.0);
    col += vec3(1.0, 0.28, 0.07) * (exp(-outside * 20.0) * 0.55 + exp(-outside * 4.5) * 0.16);

    // рваные тёмные тучи, подсвеченные луной с края и горизонтом снизу
    if (y > 0.0) {
        vec2 p = d.xz / (y + 0.1) * 0.3 + DeckScroll;
        float n = perlin(vec3(p * 0.5, Time * 0.003)) * 0.6 + worley(vec3(p * 1.75 + 0.4, Time * 0.005)) * 0.4;
        float shape = smoothstep(0.5, 0.72, n) * smoothstep(0.0, 0.12, y);
        float thin = 1.0 - smoothstep(0.55, 0.85, n);
        vec3 cc = vec3(0.05, 0.025, 0.075) * mix(1.0, 1.6, Daylight);
        cc += vec3(0.95, 0.32, 0.1) * pow(max(c, 0.0), 10.0) * thin * 0.7;
        cc += vec3(0.5, 0.15, 0.04) * (1.0 - smoothstep(0.0, 0.3, y)) * thin * 0.6;
        col = mix(col, cc, shape * 0.94);
        // луна сквозь тонкий край тучи
        float disc = smoothstep(R, R - 0.002, ang);
        col = mix(col, moon * 1.5, disc * (1.0 - shape * (1.0 - thin * 0.6)));
    }
    col += FlashColor * Flash * 0.18;
    return col;
}

// ===================== осень: тучи =====================

/**
 * Тучи осени — плоскость над миром на высоте CloudHeight, привязанная к миру: на неё же смотрят
 * тени на земле и лучи в weather_volume (там та же форма). Координаты туч — мир / 256 по модулю 2,
 * множители шума кратны 0.5: на завороте узор не прыгает. Крупные массы — Перлин, клубы по краю —
 * Ворли («цветная капуста» кучевых), мелочь — ещё Перлин.
 */
float autumnField(vec2 c) {
    return perlin(vec3(c * 0.5, Time * 0.0016)) * 0.6 + worley(vec3(c * 2.0 + 0.71, Time * 0.005)) * 0.28
            + perlin(vec3(c * 4.0 + 0.37, Time * 0.0047)) * 0.12;
}

/** Сколько солнца доходит сквозь тучи до точки P (относительно камеры). */
float cloudSun(vec3 P) {
    if (AutumnCover <= 0.001) return 1.0;
    float sy = max(SunDir.y, 0.12);
    vec2 hit = P.xz + SunDir.xz / sy * (CloudHeight - P.y);
    float n = autumnField(AutumnDeck + hit / 256.0);
    float th = 1.0 - AutumnCover;
    return 1.0 - smoothstep(th - 0.06, th + 0.2, n) * (0.55 + 0.4 * smoothstep(th, th + 0.4, n));
}

/**
 * Кучевые тучи осени с просветами. Верх и бок к солнцу освещены тёплым, низ серо-синий; тонкий
 * край у солнца светится серебром. thick — толща (0 — край), сквозь тонкое видно солнце.
 */
vec4 autumnClouds(vec3 d, out float thick) {
    thick = 0.0;
    if (d.y <= 0.0 || AutumnCover <= 0.001) return vec4(0.0);
    vec2 c = AutumnDeck + d.xz / (d.y + 0.035) * CloudHeight / 256.0;
    float n = autumnField(c);
    float th = 1.0 - AutumnCover;
    float shape = smoothstep(th - 0.03, th + 0.1, n);
    if (shape <= 0.0) return vec4(0.0);
    thick = smoothstep(th, th + 0.3, n);
    // шум чуть дальше к солнцу тоньше — эта сторона тучи освещена
    vec2 toSun = normalize(SunDir.xz + vec2(1.0e-4)) * 0.01;
    float lit = clamp(0.5 + (n - autumnField(c + toSun)) * 7.0, 0.0, 1.0);
    float mu = max(dot(d, SunDir), 0.0);
    vec3 amb = ambientSky();
    vec3 bright = amb * 1.02 + SunLight * 0.16 * (0.4 + 0.6 * lit);
    vec3 base = amb * vec3(0.6, 0.63, 0.7);
    vec3 col = mix(bright, base, thick * (1.0 - 0.45 * lit));
    // серебряный край: тонкое у самого солнца светится
    col += SunLight * (1.0 - thick) * (pow(mu, 12.0) * 0.45 + pow(mu, 80.0) * 0.9) + amb * lit * 0.1;
    col += FlashColor * Flash * 0.15;
    // к горизонту тучи тонут в дымке
    col = mix(hazeColor(), col, smoothstep(0.0, 0.22, d.y));
    return vec4(col, shape * smoothstep(0.0, 0.05, d.y) * (0.86 + 0.14 * thick));
}

/** Небо осени: ясное — чуть теплее у горизонта и светлее у солнца; поверх тучи, солнце сквозь тонкие. */
vec3 autumnSky(vec3 d, vec3 col) {
    float mu = max(dot(d, SunDir), 0.0);
    float low = 1.0 - smoothstep(0.0, 0.35, d.y);
    vec3 clear = AutumnGlow < 0.5 ? col : col * vec3(1.02, 1.0, 0.96) + vec3(0.05, 0.035, 0.01) * low * Daylight * SkyLight
            + SunLight * (pow(mu, 10.0) * 0.05 + pow(mu, 90.0) * 0.12);
    float thick;
    vec4 ac = autumnClouds(d, thick);
    vec3 sky = mix(clear, ac.rgb, ac.a);
    sky += SunLight * (pow(mu, 700.0) * 1.2 + pow(mu, 60.0) * 0.14) * ac.a * (1.0 - thick);
    return mix(col, sky, AutumnSky);
}

/** Небо в направлении d: ванильное, поверх тучи и ливень на горизонте, у Хэллоуина — своё. */
vec3 skyColor(vec3 d, vec3 base) {
    vec3 col = base + FlashColor * Flash * 0.1;
    vec4 deck = cloudDeck(d, deckCover());
    col = mix(col, deck.rgb, deck.a);
    if (AutumnSky > 0.001) col = autumnSky(d, col);
    float shafts = rainShafts(d) * Rain * Clouds;
    col = mix(col, FogColor * 0.88, shafts * 0.4);
    // снег и метель: к горизонту небо тонет в мгле
    col = mix(col, hazeColor(), (Snow * 0.2 + Blizzard * 0.5) * (1.0 - smoothstep(0.0, 0.4, d.y)));
    if (Spooky > 0.001) col = mix(col, spookySky(d), Spooky * max(Clouds, 0.65));
    return col;
}

// ===================== поверхности =====================

/** Рябь от капель: градиент высоты воды. Два слоя колец с разной частотой. */
vec2 ripples(vec2 p, float t) {
    vec2 g = vec2(0.0);
    for (int layer = 0; layer < 2; layer++) {
        float scale = layer == 0 ? 2.1 : 3.4;
        vec2 q = p * scale + float(layer) * 0.37;
        vec2 base = floor(q - 0.5);
        for (int k = 0; k < 4; k++) {
            vec2 c = base + vec2(k & 1, k >> 1);
            vec4 h = hash4(ivec3(ivec2(c), layer + 11), 3);
            float age = fract(t * (0.85 + h.z * 0.6) + h.w);
            vec2 d = q - (c + 0.25 + h.xy * 0.5);
            float r = length(d);
            float x = (r - age * 0.62) * 26.0;
            float env = (1.0 - age) * (1.0 - age) * smoothstep(0.0, 0.06, age);
            float slope = sin(x * 1.7) * exp(-x * x * 0.11);
            g += d / max(r, 1.0e-3) * slope * env;
        }
    }
    return g;
}

/**
 * Круги от шагов по луже: xy — градиент высоты воды, z — гребень волны (блик). Круг расходится
 * от ноги за 1.4 секунды (WeatherModule.SPLASH_LIFE) и затухает; только на высоте шага — этажом
 * ниже или выше под ним ничего не расходится.
 */
vec3 stepRings(vec3 P) {
    vec3 g = vec3(0.0);
    for (int i = 0; i < SplashCount; i++) {
        vec4 s = Splashes[i];
        if (abs(P.y - s.y) > 0.6) continue;
        vec2 d = P.xz - s.xz;
        float r = length(d);
        float front = 0.1 + s.w * 1.5;
        if (r > front + 0.6) continue;
        float life = clamp(1.0 - s.w / 1.4, 0.0, 1.0);
        float env = life * life * smoothstep(0.0, 0.05, s.w);
        float x = (r - front) * 13.0;
        float wave = exp(-x * x * 0.11);
        g.xy += d / max(r, 1.0e-3) * sin(x * 1.7) * wave * env;
        g.z += exp(-x * x * 0.5) * env;
    }
    return g;
}

/** Брызги на мокрой земле: точка и крошечное колечко на миг. */
float splashes(vec2 p, float t) {
    vec2 q = p * 4.0;
    vec2 c = floor(q);
    vec4 h = hash4(ivec3(ivec2(c), 29), 7);
    float age = fract(t * 1.8 + h.w);
    if (age > 0.12 || h.z > 0.45) return 0.0;
    float a = age / 0.12;
    float r = length(q - c - 0.2 - h.xy * 0.6);
    float ring = smoothstep(0.035, 0.0, abs(r - a * 0.15)) * (1.0 - a);
    float spot = smoothstep(0.05, 0.0, r) * (1.0 - a) * (1.0 - a);
    return ring * 0.6 + spot;
}

/** Отражение мира лучом по экрану; a — насколько удалось (0 — ушёл за экран или в небо). */
vec4 trace(vec3 origin, vec3 r) {
    float t = 0.12;
    float prevT = 0.0;
    for (int i = 0; i < 22; i++) {
        t *= 1.3;
        vec3 q = origin + r * t;
        vec4 c = ViewProj * vec4(q, 1.0);
        if (c.w <= 0.05) break;
        vec3 n = c.xyz / c.w;
        if (abs(n.x) > 1.0 || abs(n.y) > 1.0) break;
        float sd = texture(SceneDepth, n.xy * 0.5 + 0.5).r;
        if (sd < 1.0) {   // не небо (небо — 1.0)
            float diff = c.w - viewW(n.xy, sd);
            if (diff > 0.0) {
                if (diff > t * 0.4 + 0.25) break;   // ушёл за толстый предмет
                // уточнение пополам между прошлым и этим шагом
                float lo = prevT, hi = t;
                for (int j = 0; j < 5; j++) {
                    float mid = 0.5 * (lo + hi);
                    vec4 mc = ViewProj * vec4(origin + r * mid, 1.0);
                    vec2 mn = mc.xy / mc.w;
                    float md = texture(SceneDepth, mn * 0.5 + 0.5).r;
                    if (md < 1.0 && mc.w > viewW(mn, md)) hi = mid; else lo = mid;
                }
                vec4 hc = ViewProj * vec4(origin + r * hi, 1.0);
                vec2 hn = hc.xy / hc.w;
                float edge = 1.0 - smoothstep(0.8, 1.0, max(abs(hn.x), abs(hn.y)));
                return vec4(texture(SceneColor, hn * 0.5 + 0.5).rgb, edge * smoothstep(40.0, 18.0, hi));
            }
        }
        prevT = t;
    }
    return vec4(0.0);
}

// ===================== снег =====================

/** Ветер: xy — куда дует (единичный), z — сила 0..1 (метель — около 1). */
vec3 windInfo() {
    float s = length(Wind);
    return vec3(s > 1.0e-3 ? Wind / s : vec2(1.0, 0.0), clamp(s / 9.0, 0.0, 1.0));
}

/** Насколько сосед выше своего столбца: > 0 — стена, < 0 — обрыв; неизвестный — вровень. */
float rise(ivec2 col, float top) {
    float t = column(col).x;
    return t > UNKNOWN + 1.0 ? t - top : 0.0;
}

/** Подъём к краю: x — 1 у самого края .. 0 на расстоянии width, y — производная по расстоянию. */
vec2 ramp(float e, float width) {
    float t = clamp(e / width, 0.0, 1.0);
    return vec2(1.0 - t * t * (3.0 - 2.0 * t), -6.0 * t * (1.0 - t) / width);
}

/**
 * Доля пикселя (центр x, полуразмер aa) на полосе [0, w] грани, что начинается в 0: полоса тоньше
 * пикселя закрывает свою долю, а не половину — у шапки и намёта нулевой толщины снега нет совсем.
 */
float band(float x, float w, float aa) {
    float lo = max(x - aa, 0.0), hi = max(x + aa, lo + 1.0e-4);
    return clamp((min(hi, w) - lo) / (hi - lo), 0.0, 1.0);
}

/**
 * Рельеф снега, в блоках: пологие намёты и заструги — рябь поперёк былого ветра, наискось к
 * сетке блоков. Повороты целые (3, 4) и делители кратны периоду шума: узор не рвётся на стыке
 * модуля 2048.
 */
float snowRelief(vec2 p) {
    vec2 r = vec2(3.0 * p.x + 4.0 * p.y, 3.0 * p.y - 4.0 * p.x);
    return perlin(vec3(p / 16.0, 0.31)) * 0.11 + perlin(vec3(r.x / 32.0, r.y / 128.0, 0.69)) * 0.05;
}

float overcastSky() {
    return clamp(max(Snow, Rain) * 0.85 + Blizzard * 0.3, 0.0, 1.0);
}

/**
 * Откуда на снег главный свет: днём солнце, ночью луна напротив него. Путь светила чуть сдвинут
 * к югу — в полдень у сугробов есть теневая сторона; сквозь тучи свет приходит выше.
 */
vec3 keyDir() {
    vec3 key = Daylight > 0.2 ? SunDir : normalize(-SunDir + vec3(0.0, 0.3, 0.0));
    return normalize(key + vec3(0.0, 0.5 * overcastSky(), 0.35));
}

/**
 * Свет на снегу с нормалью n: небо сверху холодное, «солнце» сквозь тучи — мягкий ключ сбоку,
 * поэтому у сугробов есть светлая и голубая сторона, а не ровная белая заливка. Против низкого
 * солнца или луны наст блестит. Факелы — то, на сколько кадр под снегом был светлее неба.
 */
vec3 snowLight(vec3 n, float ao, float lum, vec3 V) {
    float overcast = overcastSky();
    vec3 key = keyDir();
    // низкое солнце красит снег в тёплое, луна — в голубое
    vec3 sunTint = mix(vec3(1.0, 0.66, 0.42), vec3(1.0, 0.96, 0.9), smoothstep(0.05, 0.5, SunDir.y));
    vec3 keyTint = mix(vec3(0.52, 0.6, 0.86), sunTint, Daylight);
    vec3 skyTint = mix(vec3(0.45, 0.54, 0.82), vec3(0.8, 0.85, 0.94), Daylight);
    float keyK = mix(0.5, 0.31, overcast) * smoothstep(-0.1, 0.25, key.y);
    float wrap = clamp(dot(n, key) * 0.6 + 0.4, 0.0, 1.0);
    // снег светится насквозь: полутень мягкая
    float hemi = 0.7 + 0.3 * n.y;
    vec3 light = (skyTint * hemi * 0.74 + keyTint * wrap * wrap * keyK) * SkyLight * ao;
    float sheen = pow(max(dot(reflect(V, n), key), 0.0), 6.0) * (1.0 - 0.8 * overcast) * smoothstep(-0.05, 0.2, key.y);
    light += keyTint * sheen * 0.4 * SkyLight * ao;
    // ночью снег светлее всего вокруг: держит свет луны и неба
    light *= 1.0 + 0.9 * (1.0 - Daylight);
    return light + vec3(1.0, 0.78, 0.5) * max(lum - SkyLight * 0.85, 0.0) * 1.8;
}

// ===================== продавленный снег =====================

int floorDiv16(int v) {
    return v >= 0 ? v / 16 : -((15 - v) / 16);
}

/** Есть ли у блока (мир) живые следы — по грубой карте, она с запасом в блок. */
bool trackBlock(ivec2 b) {
    ivec2 rel = b - TrackMin / TRACK_RES;
    if (rel.x < 0 || rel.y < 0 || rel.x >= TRACK_BLOCKS || rel.y >= TRACK_BLOCKS) return false;
    return trackFloat(texelFetch(TrackCoarse, b & (TRACK_BLOCKS - 1), 0)) > TrackClock;
}

/**
 * Тексель поля (от угла блока камеры, в пикселях модели): < 0 — яма, доля толщины снега,
 * > 0 — валик выдавленного снега. Засыпает по часам снегопада.
 */
float trackAt(ivec2 cell) {
    ivec2 w = CamBlock.xz * TRACK_RES + cell;
    ivec2 rel = w - TrackMin;
    if (rel.x < 0 || rel.y < 0 || rel.x >= TRACK_SIZE || rel.y >= TRACK_SIZE) return 0.0;
    float v = trackFloat(texelFetch(Tracks, w & (TRACK_SIZE - 1), 0));
    float k = clamp((abs(v) - TrackClock) / TrackFill, 0.0, 1.0);
    return v > 0.0 ? -k : k;
}

/**
 * Луч взгляда сквозь продавленный снег над верхней гранью в P: снег — столбики в пиксель модели
 * от дна ямы до гребня валика, и луч идёт по ним клетка за клеткой, как по блокам. Поэтому у ямы
 * видна дальняя стенка, ближнюю закрывает край, дно — в тени: след объёмный, а не нарисованный.
 * Чужой столбец (другая высота) — ровный снег: яма не уходит за край блока.
 * x — высота попадания над гранью (блоки), y — 1, если луч упёрся в стенку, zw — сдвиг попадания
 * от P по xz; n — нормаль там, k — продавленность клетки (−1 дно до земли .. 0 .. валик).
 */
vec4 trackMarch(vec3 P, vec3 V, float top, out vec3 n, out float k) {
    float rimH = TRACK_RIM * TrackDepth;
    float vy = min(V.y, -0.04);
    n = vec3(0.0, 1.0, 0.0);
    k = 0.0;
    vec2 s0 = (CamFrac.xz + P.xz) * float(TRACK_RES);
    vec2 d2 = V.xz * float(TRACK_RES);
    float u0 = rimH / vy, u1 = -TrackDepth / vy;
    vec2 sA = s0 + d2 * u0;
    ivec2 cell = ivec2(floor(sA));
    ivec2 stp = ivec2(sign(d2));
    vec2 inv = 1.0 / max(abs(d2), vec2(1.0e-5));
    vec2 tMax = u0 + vec2(stp.x > 0 ? float(cell.x + 1) - sA.x : sA.x - float(cell.x),
                          stp.y > 0 ? float(cell.y + 1) - sA.y : sA.y - float(cell.y)) * inv;
    float uIn = u0;
    int axis = -1;
    ivec2 own = ivec2(floorDiv16(int(floor(s0.x))), floorDiv16(int(floor(s0.y))));
    ivec2 seen = own;
    bool level = true;
    for (int i = 0; i < 28; i++) {
        ivec2 b = ivec2(floorDiv16(cell.x), floorDiv16(cell.y));
        if (b != seen) {
            seen = b;
            float t = column(CamBlock.xz + b).x;
            level = b == own || abs(t - top) < 0.01;
        }
        float c = level ? trackAt(cell) : 0.0;
        float h = c < 0.0 ? c * TrackDepth : c * rimH;
        if (vy * uIn <= h) {
            if (axis == 0) n = vec3(-float(stp.x), 0.0, 0.0);
            if (axis == 1) n = vec3(0.0, 0.0, -float(stp.y));
            k = c;
            return vec4(vy * uIn, axis >= 0 ? 1.0 : 0.0, V.xz * uIn);
        }
        float uOut = min(min(tMax.x, tMax.y), u1);
        if (vy * uOut <= h) {
            k = c;
            float uh = h / vy;
            return vec4(h, 0.0, V.xz * uh);
        }
        if (uOut >= u1) break;
        if (tMax.x < tMax.y) {
            cell.x += stp.x;
            uIn = tMax.x;
            tMax.x += inv.x;
            axis = 0;
        } else {
            cell.y += stp.y;
            uIn = tMax.y;
            tMax.y += inv.y;
            axis = 1;
        }
    }
    return vec4(0.0);
}

/** Издали: продавленность, усреднённая по пикселю — вдоль взгляда он вытянут. */
float trackSoft(vec3 P, vec3 V, float foot) {
    vec2 s = (CamFrac.xz + P.xz) * float(TRACK_RES);
    vec2 along = normalize(V.xz + vec2(1.0e-5)) * foot * float(TRACK_RES);
    float acc = 0.0;
    for (int i = 0; i < 4; i++) {
        vec2 q = s + along * ((float(i) + 0.5) * 0.25 - 0.5);
        acc += trackAt(ivec2(floor(q)));
    }
    return acc * 0.25;
}

/**
 * Снег на открытой грани: rgb — цвет, a — сколько снега (для альбедо под вспышку и огоньки).
 * Сверху покров сперва садится порошей по пикселям текстуры — раньше у стен, — потом лежит
 * сплошь, а с толщиной слоя у стен встают намёты, к обрыву он закругляется, в нём продавлены
 * следы. Сбоку — шапка с верхней грани и сосульки под ней над обрывом, намёт у подножия (больше
 * с подветренной стороны) и налипший снег с наветренной. Всё, что стоит на снегу (ноги, стебли),
 * у земли тонет в нём на толщину слоя.
 *
 * foot — размер пикселя на поверхности: всё, что мельче него (пиксели текстуры, кромка шапки,
 * сосульки), сглаживается до среднего, иначе мерцает при каждом движении камеры.
 */
vec4 snowCover(vec3 color, vec3 P, vec3 N, vec3 L, float wy, vec2 own, ivec2 ownCol, vec2 front, bool topFace, bool canopy,
               float dist, vec3 V, float lum, float foot) {
    vec3 wind = windInfo();
    float depth = smoothstep(0.3, 1.0, Cover);
    float dust = Cover * 1.8 - 0.12;
    float fade = smoothstep(22.0, 46.0, dist);
    // пиксель текстуры — 1/16 блока, клочья на листве — 1/4
    float texFade = max(fade, smoothstep(0.03, 0.08, foot));
    float leafFade = smoothstep(0.12, 0.3, foot);
    vec4 cellHash = hash4(cellOf(L, 16.0, dist), 23);
    float grain = mix(cellHash.x, 0.5, texFade);
    float eps = max(0.04 + dist * dist * 2.0e-5, foot * 0.6);
    float aa = max(0.012, foot * 0.7);

    vec3 n = N;
    float sn = 0.0, ao = 1.0, pressed = 0.0, under = 0.0;
    vec3 iceAdd = vec3(0.0);
    float icicle = 0.0;

    if (canopy) {
        // листва держит снег клочьями по четверти блока, гуще у верха кроны, под листьями — нет.
        // Всё по месту в мире, а не по грани: сквозь дыры листвы нормаль скачет от пикселя к
        // пикселю, и снег мигал бы. Свет — сверху, грань в нём лишь слабо: ошибка нормали у дыры
        // даёт чуть другой оттенок, а не снег вместо листьев
        float inside = clamp((own.x - wy) / 3.0, 0.0, 1.0);
        float clump = mix(hash4(cellOf(L, 4.0, dist), 29).x, 0.5, leafFade);
        float th = mix(clump, grain, 0.35) * 0.62 + perlin(L / 8.0 + 0.47) * 0.32 + inside * 0.45 + 0.36
                - 0.16 * smoothstep(0.5, 0.9, N.y) + 0.5 * smoothstep(-0.4, -0.8, N.y);
        float soft = 0.05 + 0.3 * leafFade;
        sn = smoothstep(th - soft, th + soft, min(dust, 0.98));
        n = normalize(vec3(0.0, 1.0, 0.0) + N * 0.45);
        ao = 1.0 - 0.25 * inside;
    } else if (topFace) {
        ivec2 c = ownCol;
        vec2 f = fract(CamFrac.xz + P.xz);
        vec4 rises = vec4(rise(c - ivec2(1, 0), own.x), rise(c + ivec2(1, 0), own.x),
                          rise(c - ivec2(0, 1), own.x), rise(c + ivec2(0, 1), own.x));
        vec4 edge = vec4(f.x, 1.0 - f.x, f.y, 1.0 - f.y);
        vec4 wall = step(0.5, rises);
        vec4 drop = step(rises, vec4(-0.5));
        // знак производной по f при удалении от края: к -x край ближе с ростом f.x — минус
        vec4 sgn = vec4(1.0, -1.0, 1.0, -1.0);
        vec2 g = vec2(0.0);
        float shelter = 0.0;
        for (int k = 0; k < 4; k++) {
            vec2 w = ramp(edge[k], 0.6), r = ramp(edge[k], 0.3);
            float dh = wall[k] * w.y * 0.2 * depth - drop[k] * r.y * 0.05 * depth;
            if (k < 2) g.x += dh * sgn[k]; else g.y += dh * sgn[k];
            shelter = max(shelter, wall[k] * w.x);
            // в углу у стены темнее, глубокий намёт угол заваливает
            ao -= wall[k] * ramp(edge[k], 0.32).x * 0.3 * (1.0 - 0.55 * depth);
        }
        ao = max(ao, 0.45);

        // пороша: сперва по пикселям текстуры и у стен, к полному покрову — сплошь
        float patchy = perlin(vec3(L.xz / 6.0, 0.47));
        float th = grain * 0.5 + patchy * 0.5 - shelter * 0.3;
        float soft = 0.05 + 0.3 * texFade;
        sn = smoothstep(th - soft, th + soft, dust) * smoothstep(0.0, 0.06, Cover);

        float relief = 0.5;
        if (depth > 0.0) {
            // рельеф наста — с запасом крутизны, иначе под пасмурным светом его не видно
            float s0 = snowRelief(L.xz);
            relief = s0 / 0.16;
            g += vec2(snowRelief(L.xz + vec2(0.1, 0.0)) - s0, snowRelief(L.xz + vec2(0.0, 0.1)) - s0) * 22.0 * depth * (1.0 - fade * 0.6);
        }

        // крутизна не больше ~50°: отвесный склон намёта под таким светом — чёрный
        g /= max(1.0, length(g) / 1.2);
        n = normalize(vec3(-g.x, 1.0, -g.y));
        // следы: вблизи луч идёт по продавленному снегу, издали — средняя продавленность пикселя
        if (Footprints > 0.5 && dist < 30.0 && sn > 0.0 && trackBlock(c)) {
            float far = 1.0 - smoothstep(22.0, 30.0, dist);
            float sharp = smoothstep(0.7, 1.1, (1.0 / float(TRACK_RES)) / foot);
            float k = 0.0;
            if (sharp > 0.0) {
                vec3 tn;
                float tk;
                vec4 hit = trackMarch(P, V, own.x, tn, tk);
                if (hit.y > 0.5 || tk != 0.0) {
                    k = tk;
                    // стенка ямы и дно: свет по их нормали, в глубине — тень от краёв; валик — мягкий
                    // бугорок, его бок пологий и светлый, а не обрыв
                    float low = clamp(-hit.x / max(TrackDepth, 1.0e-3), 0.0, 1.0);
                    bool wall = hit.y > 0.5;
                    bool lip = hit.x > 0.0;
                    vec3 hn = wall ? normalize(tn + vec3(0.0, lip ? 1.4 : 0.3, 0.0)) : vec3(0.0, 1.0, 0.0);
                    float hao = 1.0 - 0.34 * low - (wall && !lip ? 0.12 : 0.0);
                    L.xz += hit.zw;
                    n = normalize(mix(n, hn, sharp));
                    ao *= mix(1.0, hao, sharp);
                }
            }
            if (sharp < 1.0) k = mix(trackSoft(P, V, foot), k, sharp);
            k *= far;
            pressed = max(-k, 0.0);
            ao *= 1.0 - 0.28 * pressed * (1.0 - sharp) + 0.04 * max(k, 0.0);
            // в тонком снегу продавлено до земли
            sn *= 1.0 - pressed * (1.0 - depth) * 0.8;
        }
        // в ложбинках наста чуть голубее и темнее
        ao *= 0.95 + 0.08 * relief;
    } else if (own.x > UNKNOWN + 1.0) {
        float u = dot(L.xz, vec2(-N.z, N.x));
        float below = own.x - wy;
        bool frontKnown = front.x > UNKNOWN + 1.0;
        float lee = max(dot(N.xz, wind.xy), 0.0) * wind.z;
        float windward = max(-dot(N.xz, wind.xy), 0.0) * wind.z;
        vec3 up = vec3(0.0, 1.0, 0.0);

        if (below < -eps) {
            // стоит на снегу — у земли тонет в нём
            float sink = (0.03 + 0.1 * depth) * (0.75 + 0.5 * perlin(vec3(u / 2.0, wy / 8.0, 0.53)));
            sn = smoothstep(sink + aa, sink - aa, wy - own.x) * smoothstep(0.2, 0.5, Cover);
            n = normalize(N * 0.4 + up);
        } else {
            // шапка: слой с верхней грани свисает на бок верхнего блока, край волнистый
            float cap = (0.035 + 0.2 * depth) * (0.65 + 0.7 * perlin(vec3(u / 4.0, own.x / 16.0, 0.9)))
                    * smoothstep(0.1, 0.45, Cover);
            float inCap = band(below, cap, aa);
            float t = clamp(below / max(cap, 1.0e-3), 0.0, 1.0);
            vec3 capN = normalize(N * (0.35 + t) + up * (1.0 - t * 1.25));
            under = smoothstep(cap + 0.08, cap, below) * (1.0 - inCap) * smoothstep(0.3, 0.7, Cover);

            // намёт у подножия: с подветренной стороны выше
            float drift = 0.0;
            vec3 driftN = N;
            if (frontKnown) {
                float above = wy - front.x;
                float dh = depth * (0.06 + 0.32 * perlin(vec3(u / 5.0, front.x / 16.0, 0.4))) * (0.7 + 1.3 * lee);
                drift = band(above, dh, aa) * step(-eps, above);
                driftN = normalize(N + up * (1.4 - clamp(above / max(dh, 1.0e-3), 0.0, 1.0)));
            }

            // налипло с наветренной стороны — в метель клочьями по всей стене
            float stick = windward * (Blizzard * 0.85 + Snow * 0.2) * Cover;
            float pn = perlin(vec3(u / 2.0, wy / 2.0, 0.21)) * 0.7 + cellHash.y * 0.3;
            float plaster = smoothstep(pn - 0.06, pn + 0.06, stick * 1.4);

            sn = max(max(inCap, drift), plaster);
            n = inCap >= drift && inCap >= plaster ? capN : drift >= plaster ? driftN : N;

            // сосульки под шапкой над обрывом
            if (depth > 0.45 && foot < 0.08 && frontKnown && front.x < own.x - 0.9 && below > cap && below < cap + 0.45) {
                float k = floor(u * 5.0);
                vec4 ih = hash4(ivec3(int(k), int(own.x), int(floor(dot(L.xz, N.xz) + 0.5))), 61);
                if (ih.x > 0.8) {
                    float len = (0.07 + 0.32 * ih.y * ih.y) * depth;
                    float y = below - cap;
                    float x = abs(fract(u * 5.0) - 0.5 - (ih.z - 0.5) * 0.5);
                    float width = 0.16 * (1.0 - y / len) + 0.01;
                    icicle = smoothstep(width, width * 0.55, x) * step(y, len) * (1.0 - smoothstep(0.03, 0.08, foot));
                    iceAdd = vec3(0.75, 0.85, 0.95) * pow(1.0 - x / width, 3.0) * 0.4;
                }
            }
        }
    }
    if (sn <= 0.0 && under <= 0.0 && icicle <= 0.0) return vec4(color, 0.0);

    vec3 light = snowLight(n, ao, lum, V);
    vec3 col = SNOW_ALBEDO * light;
    // в тени и в ложбинках — голубее, на дне следа снег плотнее и серее
    col *= mix(vec3(1.0), vec3(0.84, 0.91, 1.07), clamp((1.0 - ao) * 1.6 + pressed * 0.4, 0.0, 1.0));
    col *= (0.95 + 0.07 * grain) * (1.0 - 0.06 * pressed);
    // пятнами: где снег слежался — серее, где свежий — светлее
    col *= 0.93 + 0.12 * perlin(vec3(L.xz / 32.0, 0.83));

    color *= 1.0 - 0.32 * under;
    vec3 iceCol = mix(color * 0.6, vec3(0.62, 0.74, 0.86) * SkyLight, 0.6) + iceAdd * SkyLight;
    color = mix(color, iceCol, icicle);
    return vec4(mix(color, col, sn), sn);
}

// ===================== осень: краски =====================

/** Палитра крон 0..1: ещё зеленоватое, золото, оранжевый, красный, бурый. */
vec3 autumnPalette(float x) {
    const vec3 P0 = vec3(0.6, 0.6, 0.16), P1 = vec3(0.88, 0.66, 0.12), P2 = vec3(0.9, 0.44, 0.08);
    const vec3 P3 = vec3(0.72, 0.18, 0.06), P4 = vec3(0.5, 0.27, 0.1);
    x = clamp(x, 0.0, 1.0) * 4.0;
    return x < 1.0 ? mix(P0, P1, x) : x < 2.0 ? mix(P1, P2, x - 1.0) : x < 3.0 ? mix(P2, P3, x - 2.0) : mix(P3, P4, x - 3.0);
}

/** Пожухлая трава: оливковая, соломенная, рыжая. */
vec3 grassPalette(float x) {
    const vec3 G0 = vec3(0.46, 0.52, 0.21), G1 = vec3(0.64, 0.6, 0.3), G2 = vec3(0.6, 0.47, 0.25);
    x = clamp(x, 0.0, 1.0) * 2.0;
    return x < 1.0 ? mix(G0, G1, x) : mix(G1, G2, x - 1.0);
}

/**
 * Насколько пиксель — зелень: зелёный выше красного и синего (камень, дерево, земля — нет).
 * broad — лиственное: у хвои зелень синеватая, она остаётся зелёной.
 */
float greenery(vec3 c, out float broad) {
    float lo = min(c.r, c.b), hi = max(c.r, c.b);
    broad = smoothstep(-0.02, -0.3, (c.b - c.r) / max(c.g - lo, 1.0e-3));
    return smoothstep(0.02, 0.14, (c.g - hi) / max(c.g, 1.0e-3));
}

/** Новый цвет той же яркости: узор текстуры остаётся, меняется краска. */
vec3 repaint(vec3 c, vec3 pal, float k, float gain) {
    return mix(c, pal * (luma(c) / max(luma(pal), 1.0e-3)) * gain, k);
}

/**
 * Опавший лист на решётке по 4 пикселя текстуры (1/16 блока): центр и поворот по хешу клетки,
 * длина 3–5 пикселей, концы острые. q — пиксель текстуры на грани.
 */
vec4 litterLeaf(vec2 q, ivec2 cell, int salt, float density) {
    vec4 h = hash4(ivec3(cell, salt), 71);
    if (h.w >= density) return vec4(0.0);
    vec2 c = vec2(cell) * 4.0 + 0.6 + h.xy * 2.8;
    float ang = h.z * 3.14159;
    vec2 a = vec2(cos(ang), sin(ang)), d = q - c;
    float len = 1.5 + 0.9 * fract(h.w * 13.7);
    float u = dot(d, a) / len, v = (d.x * a.y - d.y * a.x) / (len * 0.55);
    if (abs(v) >= 1.0 - u * u) return vec4(0.0);
    vec4 k = hash4(ivec3(cell, salt), 73);
    vec3 col = autumnPalette(k.x * 1.1 - 0.05) * (0.78 + 0.3 * k.y);
    if (abs(v) < 0.2 && abs(u) < 0.85) col *= 0.8;          // прожилка
    col = mix(col, vec3(0.42, 0.28, 0.14), k.z * k.z * 0.6); // засохший — бурее
    return vec4(col, 1.0);
}

/** Листва в одном пикселе текстуры; цвет умножен на покрытие — так её можно усреднять. */
vec4 litterAt(vec2 xz, float density, float mat) {
    vec2 q = floor(xz * 16.0) + 0.5;
    vec4 res = vec4(0.0);
    // подстилка: пиксель к пикселю своя краска, темнее листьев сверху
    if (mat > 0.0) {
        vec4 m = hash4(ivec3(ivec2(floor(q)), 5), 77);
        float under = mat * smoothstep(0.25, 0.6, m.w + mat * 0.4);
        res = vec4(autumnPalette(m.x * 0.9 + 0.1) * (0.55 + 0.2 * m.y), under);
    }
    for (int g = 0; g < 2; g++) {
        vec2 p = q + float(g) * 2.0;
        ivec2 base = ivec2(floor((p - 2.0) / 4.0));
        for (int i = 0; i < 4; i++) {
            ivec2 cell = base + ivec2(i & 1, i >> 1);
            vec4 l = litterLeaf(p, cell, g, density);
            if (l.a > 0.0) res = l;
        }
    }
    return vec4(res.rgb * res.a, res.a);
}

/**
 * Листва на верхней грани: две решётки со сдвигом — листья налегают, под ними, где гуще, —
 * сплошная подстилка. Где пиксель экрана вдоль взгляда тянется на несколько пикселей текстуры,
 * листва — средним по его следу (выборка в одной точке там рябит полосами), дальше — средним
 * цветом. a — сколько грани закрыто.
 */
vec4 litter(vec2 xz, float density, vec3 V, float dist) {
    // подстилка рваная: край кроны на земле не повторяет блоки
    float mat = smoothstep(0.45, 0.95, density) * smoothstep(0.25, 0.6, perlin(vec3(xz / 2.0, 0.4)) + density * 0.25);
    vec3 avg = mix(vec3(0.72, 0.42, 0.1), vec3(0.5, 0.22, 0.08), perlin(vec3(xz / 4.0, 0.66)));
    float avgCover = clamp(density * 0.75 + mat * 0.25, 0.0, 1.0);
    float across = dist * PixelRay, foot = across / max(abs(V.y), 0.08);
    float detail = 1.0 - smoothstep(0.08, 0.2, foot);
    if (detail <= 0.0) return vec4(avg, avgCover);
    vec4 res;
    if (foot < 0.025) {
        res = litterAt(xz, density, mat);
    } else {
        vec2 along = normalize(V.xz + vec2(1e-6, 0.0)) * foot, side = vec2(-along.y, along.x) / foot * across;
        res = (litterAt(xz - along * 0.375 + side * 0.25, density, mat) + litterAt(xz - along * 0.125 - side * 0.25, density, mat)
                + litterAt(xz + along * 0.125 + side * 0.25, density, mat) + litterAt(xz + along * 0.375 - side * 0.25, density, mat)) * 0.25;
    }
    res.rgb /= max(res.a, 1e-4);
    float a = mix(avgCover, res.a, detail);
    return vec4(mix(avg * avgCover, res.rgb * res.a, detail) / max(a, 1e-4), a);
}

/**
 * Осень на грани: кроны лиственных — золото, оранжевый, красный (каждое дерево своим), трава
 * жухнет пятнами, на земле листва: под кроной гуще всего, у деревьев гуще, в поле — что нанёс
 * ветер. Всё по месту в мире, без хешей по блокам: грань блока лежит на границе клеток.
 */
vec3 autumnPaint(vec3 color, vec3 P, vec3 L, float wy, vec2 own, bool known, int flags, float top,
                 float exposed, bool crown, bool water, bool lava, float dist, vec3 V, float eps) {
    float k = Autumn * Foliage;
    if (k > 0.001) {
        float broad;
        float green = greenery(color, broad);
        if (green > 0.0) {
            float tone = 0.38 + (perlin(vec3(L.xz / 16.0, 0.53)) - 0.5) * 2.4 + (perlin(L / 4.0 + 0.3) - 0.5) * 0.6;
            vec3 leafCol = repaint(color, autumnPalette(tone), 1.0, 1.15);
            vec3 grassCol = repaint(color, grassPalette(perlin(vec3(L.xz / 8.0, 0.29)) * 1.3 - 0.3
                    + (perlin(vec3(L.xz / 2.0, 0.81)) - 0.5) * 0.5), 1.0, 1.0);
            // пятнами: где-то трава ещё зелёная
            float patches = mix(0.15, 0.8, smoothstep(0.3, 0.75, perlin(vec3(L.xz / 32.0, 0.47))));
            // под кроной что за блок, не знаем — зелёное там трава
            bool grass = known && ((flags & 16) != 0 && wy > own.x - 1.0 - eps && wy < own.x + 2.2
                    || (flags & 4) != 0 && top > 0.5 && wy < own.x - 1.5);
            if (crown) color = mix(color, leafCol, green * mix(0.25, 1.0, broad) * k);
            else if (grass) color = mix(color, grassCol, green * patches * k);
            // вне карты столбцов не видно, что под пикселем: зелень — между кроной и травой
            else if (!known) color = mix(color, mix(grassCol, leafCol, 0.5), green * mix(0.25, 1.0, broad) * 0.7 * k);
        }
    }
    // плечи, шлем и броня — не земля: под кроной их высоту с землёй не сверить, и листва ложилась
    // на игрока. Прозрачный блок (лёд, стекло) тоже рисуется поверх мира, но он — верх столбца
    bool body = Overlaid && !(known && abs(wy - own.x) < eps);
    if (Litter > 0.5 && top > 0.5 && !water && !lava && !crown && !body && dist < 90.0) {
        // под кроной — доля четырёх ближних столбцов, где выше точки листва; у деревьев — листва
        // по решётке через 4 блока. Обе — смесью по месту: край кроны на земле не ступенькой
        vec2 w = CamFrac.xz + P.xz - 0.5;
        ivec2 b0 = CamBlock.xz + ivec2(floor(w));
        vec2 f = fract(w);
        ivec2 wb = columnOf(P);
        vec2 gf = (vec2(wb & 3) + fract(CamFrac.xz + P.xz)) / 4.0;
        ivec2 g0 = wb - (wb & 3);
        float under = 0.0, near = 0.0;
        for (int i = 0; i < 4; i++) {
            ivec2 o = ivec2(i & 1, i >> 1);
            vec2 c = column(b0 + o);
            if ((int(c.y + 0.5) & 4) != 0 && wy < c.x - 1.5) under += (o.x == 1 ? f.x : 1.0 - f.x) * (o.y == 1 ? f.y : 1.0 - f.y);
            if ((int(column(g0 + o * 4).y + 0.5) & 4) != 0) near += (o.x == 1 ? gf.x : 1.0 - gf.x) * (o.y == 1 ? gf.y : 1.0 - gf.y);
        }
        // край кучи под кроной рваный, а не по блокам
        under = smoothstep(0.15, 0.75, under + (perlin(vec3(L.xz / 2.0, 0.4)) - 0.5) * 0.7);
        float drift = perlin(vec3(L.xz / 16.0, 0.17)) * 0.7 + perlin(vec3(L.xz / 4.0, 0.91)) * 0.3;
        float density = clamp(0.05 + 0.5 * near + 0.45 * under + 0.35 * smoothstep(0.45, 0.85, drift), 0.0, 0.95);
        density *= Autumn * (exposed > 0.0 || under > 0.0 || !known ? 1.0 : 0.0) * (1.0 - smoothstep(60.0, 90.0, dist));
        if (density > 0.01) {
            vec4 lf = litter(L.xz, density, V, dist);
            // свет на грани — по тому, насколько она светлее среднего альбедо земли
            float light = clamp(luma(color) / 0.42, 0.0, 2.5) * 0.5 + SkyLight * 0.5;
            color = mix(color, lf.rgb * light, lf.a);
        }
    }
    return color;
}

/**
 * Свет осени на грани: тень тучи холодит и темнит, солнце в просвете греет — с тучами по земле
 * бегут пятна света. Грани к солнцу — сильнее, от солнца — слабее; под кроной и в доме — тень.
 */
vec3 autumnLight(vec3 color, vec3 P, vec3 N, float top, float side, float exposed, bool crown, bool known) {
    if (AutumnGlow < 0.5) return color;
    float k = AutumnSky * smoothstep(-0.05, 0.25, SunDir.y) * Daylight;
    if (k <= 0.001) return color;
    float open = crown ? 1.0 : top > 0.5 ? (known ? exposed : 1.0) : side > 0.5 ? exposed : 0.0;
    float face = top > 0.5 || crown ? smoothstep(0.0, 0.55, SunDir.y) : clamp(dot(N, SunDir) * 0.8 + 0.3, 0.0, 1.0);
    float sun = open > 0.0 ? cloudSun(P) : 0.0;
    vec3 shade = mix(vec3(0.68, 0.72, 0.82), vec3(1.14, 1.06, 0.94), sun * face);
    return color * mix(vec3(1.0), shade, k * mix(0.7, 1.0, open));
}

/**
 * Столбец, которому принадлежит точка P грани с нормалью N. Внутрь своего блока: на ребре точка
 * из буфера глубины может лечь на соседний столбец. Верхняя грань у стены или у обрыва вдоль
 * нормали не сдвинуть — там шум глубины перекидывает точку через границу столбцов, и ряд пикселей
 * у края мигал: снег то есть, то нет. Если верх столбца не совпадает с точкой, а у соседа за
 * ближней границей совпадает — точка его.
 */
ivec2 ownColumn(vec3 P, vec3 N, float wy, float foot, float dist, float eps) {
    ivec2 c = columnOf(P - N * clamp(0.02 + foot * 0.3, 0.02, 0.3));
    if (N.y < 0.7) return c;
    float t = column(c).x;
    if (t < UNKNOWN + 1.0 || abs(t - wy) < eps) return c;
    vec2 f = fract(CamFrac.xz + P.xz);
    float tol = 0.003 + dist * dist * 3.0e-6 + foot * 0.25;
    ivec2 sx = ivec2(f.x < tol ? -1 : f.x > 1.0 - tol ? 1 : 0, 0);
    ivec2 sz = ivec2(0, f.y < tol ? -1 : f.y > 1.0 - tol ? 1 : 0);
    if (sx.x != 0 && abs(column(c + sx).x - wy) < eps) return c + sx;
    if (sz.y != 0 && abs(column(c + sz).x - wy) < eps) return c + sz;
    if (sx.x != 0 && sz.y != 0 && abs(column(c + sx + sz).x - wy) < eps) return c + sx + sz;
    return c;
}

vec3 surface(vec3 scene, vec3 P, vec3 N, float dist, vec3 V, float foot) {
    vec3 L = CamWrap + P;
    float wy = worldY(P);
    float eps = max(0.04 + dist * dist * 2.0e-5, foot * 0.6);
    ivec2 col = ownColumn(P, N, wy, foot, dist, eps);
    vec2 own = column(col);
    bool known = own.x > UNKNOWN + 1.0;
    int flags = known ? int(own.y + 0.5) : 0;
    // крона: снег на листве — по месту, не по грани (у дырявых листьев грань не определить)
    bool canopy = known && (flags & 4) != 0 && wy > own.x - 3.0 && wy < own.x + eps;

    float top = 0.0, side = 0.0, exposed = 0.0;
    vec2 front = vec2(UNKNOWN, 0.0);
    if (N.y > 0.7) {
        top = 1.0;
        exposed = known ? float(wy > own.x - 0.99 - eps && wy < own.x + eps) : 1.0;
    } else if (abs(N.y) < 0.35) {
        side = 1.0;
        // мимо сетки в 1/16: грань ступеньки или плиты стоит на середине блока, и шаг ровно в
        // полблока ложился бы на границу столбцов
        front = column(columnOf(P + N * 0.53));
        exposed = front.x > UNKNOWN + 1.0 ? float(wy > front.x - eps) : 0.7;
    }
    bool water = (flags & 1) != 0 && top > 0.5;
    bool lava = (flags & 2) != 0;
    bool porous = (flags & 12) != 0;    // листва, песок, снег: луж не держат
    if (lava) exposed = 0.0;

    // ---- осень: краски крон и травы, листва на земле, тени туч ----
    // до намокания: мокнет уже рыжее
    if (Autumn > 0.001 && !lava) {
        // верхняя грань кроны — только вершина столбца: ниже под листвой земля, а не крона
        bool crown = known && (flags & 4) != 0 && wy < own.x + eps && wy > own.x - (top > 0.5 ? 0.5 + eps : 7.0);
        scene = autumnPaint(scene, P, L, wy, own, known, flags, top, exposed, crown, water, lava, dist, V, eps);
        scene = autumnLight(scene, P, N, top, side, exposed, crown, known);
    }

    vec3 color = scene;
    float lum = luma(scene);
    vec3 albedo = min(scene / max(SkyLight, 0.12), vec3(1.0));
    float near = 1.0 - smoothstep(26.0, 52.0, dist);

    // ---- намокание, лужи, рябь, отражения ----
    float w = Wet * exposed * (side > 0.5 ? 0.7 : 1.0);
    if (w > 0.001) {
        // темнеет по альбедо, а не по освещённому цвету, и ночью слабее: мир и так тёмный,
        // а мокрое не должно проваливаться в черноту
        vec3 dark = scene * (0.42 + 0.42 * albedo);
        color = mix(color, dark, w * mix(0.5, 0.78, smoothstep(0.2, 0.8, SkyLight)));

        float puddle = 0.0;
        if (top > 0.5 && Puddles > 0.5 && !porous) {
            float pn = perlin(vec3(L.xz / 64.0, 0.21)) * 0.62 + perlin(vec3(L.xz / 16.0, 0.63)) * 0.38;
            float level = mix(0.86, 0.6, Wet);
            puddle = smoothstep(level, level + 0.05, pn) * exposed;
        }
        if (water) puddle = exposed;

        vec3 nr = N;
        // круги от шагов: лужа лежит и после дождя, поэтому от силы дождя они не зависят
        vec3 rings = vec3(0.0);
        if (top > 0.5 && SplashCount > 0 && puddle > 0.01 && !water) rings = stepRings(P) * puddle;
        if (top > 0.5) {
            vec2 g = vec2(0.0);
            if (Rain > 0.01 && near > 0.0 && puddle > 0.01) g = ripples(L.xz, Time) * 0.09 * Rain * near * puddle;
            g += rings.xy * 0.22;
            // мокрая земля без луж — шероховатая, блик размыт шумом
            vec2 grain = (vec2(perlin(vec3(L.xz * 0.5, 0.11)), perlin(vec3(L.xz * 0.5, 0.77))) - 0.5) * 0.35 * (1.0 - puddle);
            nr = normalize(vec3(-g.x - grain.x, 1.0, -g.y - grain.y));
        }
        vec3 r = reflect(V, nr);
        float cosT = max(dot(-V, nr), 0.0);
        float fres = 0.025 + 0.975 * pow(1.0 - cosT, 5.0);
        // лужа отражает тучи и мир, шероховатая мокрая земля — только размытое небо
        vec3 env;
        if (puddle > 0.05) {
            env = skyColor(r, vanillaSky(r));
            if (Reflections > 0.5 && dist < 64.0) {
                vec4 hit = trace(P + N * 0.03, r);
                env = mix(env, hit.rgb, hit.a);
            }
        } else {
            env = mix(vanillaSky(r), ambientSky() * 0.8, max(deckCover(), AutumnCover) * smoothstep(0.0, 0.2, r.y)) + FlashColor * Flash * 0.1;
        }
        color = mix(color, color * 0.62, puddle * 0.7);
        float refl = mix(0.45 * w, 1.0, puddle) * fres;
        color = mix(color, env, clamp(refl, 0.0, 1.0));
        // гребень круга ловит свет неба: без блика круг виден только в отражении
        color += ambientSky() * rings.z * 0.22;

        // блик молнии в лужах
        if (Flash > 0.001) {
            vec3 toF = normalize(FlashPos - P);
            color += FlashColor * Flash * pow(max(dot(r, toF), 0.0), 140.0) * (puddle * 0.55 + w * 0.1);
        }

        // брызги на земле
        if (top > 0.5 && Rain > 0.01 && dist < 30.0 && !water) {
            color += ambientSky() * splashes(L.xz, Time) * Rain * exposed * (1.0 - smoothstep(14.0, 30.0, dist)) * 0.9;
        }

        // струйки по стенам
        if (side > 0.5 && dist < 22.0) {
            float u = dot(L.xz, vec2(-N.z, N.x)) * 9.0;
            float lane = floor(u);
            vec4 h = hash4(ivec3(int(lane), int(floor(L.y * 0.25)), 91), 13);
            float run = fract(L.y * 0.45 + Time * (0.22 + h.y * 0.3) + h.z);
            float across = smoothstep(0.22, 0.0, abs(fract(u) - 0.5));
            float streak = across * smoothstep(0.0, 0.04, run) * smoothstep(0.4, 0.06, run) * step(0.7, h.x);
            color += env * streak * 0.4 * w * (1.0 - smoothstep(12.0, 22.0, dist));
        }
    }

    // ---- листья на воде: лежат, где их прибило ----
    if (water && exposed > 0.0 && Autumn > 0.001 && Litter > 0.5 && dist < 60.0) {
        float drift = perlin(vec3(L.xz / 16.0, 0.17));
        vec4 lf = litter(L.xz + vec2(0.37, 0.61), Autumn * (0.04 + 0.22 * smoothstep(0.5, 0.85, drift)), V, dist);
        color = mix(color, lf.rgb * (SkyLight * 0.85 + 0.05), lf.a * (1.0 - smoothstep(40.0, 60.0, dist)));
    }

    // ---- снег ----
    // игрок, моб, предмет в руке — не грань блока. Ниже верха своего столбца (на плите, под навесом
    // и кроной, у стены) их пиксели принимались за бок или верх верхнего блока, и поперёк ног
    // ложились шапка, намёт, налипший снег. На верхе столбца сущность стоит на земле и тонет в снеге
    // ногами — если земля вровень с ним; на плите и ступеньке (флаг 64) верх столбца выше ног, и
    // полоса легла бы на голени. Сущность блока и полупрозрачный блок (флаг 32) тоже рисуются
    // поверх земли — в своей клетке это сам верх столбца
    bool cell = (flags & 32) != 0 && wy > own.x - 1.0 - eps && wy < own.x + eps;
    bool body = Overlaid && known && !cell && (wy < own.x - eps || (flags & 64) != 0);
    if (Cover > 0.001 && (exposed > 0.0 || canopy) && !lava && !water && !body) {
        // мороз: открытое, на что снег не лёг, бледнеет и холодеет
        if (!known || wy < own.x + eps) color = mix(color, vec3(luma(color)) * vec3(0.9, 0.96, 1.06), 0.3 * smoothstep(0.0, 0.6, Cover));
        vec4 s = snowCover(color, P, N, L, wy, own, col, front, top > 0.5, canopy, dist, V, lum, foot);
        color = s.rgb;
        albedo = mix(albedo, SNOW_ALBEDO, s.a);
    }

    // ---- свет молнии ----
    if (Flash > 0.001) {
        vec3 toF = FlashPos - P;
        float df = length(toF);
        float ndl = max(dot(N, toF / df), 0.0) * 0.75 + 0.25;
        float att = 1.0 / (1.0 + df * df * 6.0e-5);
        color += albedo * FlashColor * Flash * ndl * att * (0.3 + 0.7 * exposed);
    }

    // ---- огоньки Хэллоуина светят на землю ----
    for (int i = 0; i < WispCount; i++) {
        vec3 tw = Wisps[i].xyz - P;
        float d2 = dot(tw, tw);
        float ndl = max(dot(N, tw * inversesqrt(d2 + 1.0e-4)), 0.0) * 0.85 + 0.15;
        color += albedo * WispTints[i].rgb * Wisps[i].w * ndl / (1.0 + d2 * 0.5) * 1.4;
    }
    return color;
}

// ===================== туман =====================

/** Дымка осадков; стелющийся туман Хэллоуина считает weather_volume. */
vec3 fog(vec3 color, vec3 P, float dist) {
    float dens = FogScale * (0.0032 * Rain + 0.0055 * Storm + 0.0085 * Snow + 0.036 * Blizzard + 0.003 * Spooky
            + 0.0018 * AutumnSky);
    float d = max(dist - Indoor * 6.0, 0.0);
    float amount = 1.0 - exp(-dens * d);
    if (Blizzard > 0.001) {
        // порывы метели: мгла клочьями, несётся ветром
        float n = perlin((CamWrap + P) / 64.0 + vec3(DeckScroll.x * 3.0, Time * 0.05, DeckScroll.y * 3.0));
        amount *= mix(1.0, 0.65 + 0.7 * n, Blizzard);
    }
    return mix(color, hazeColor(), clamp(amount, 0.0, 0.97));
}

void main() {
    vec2 size = vec2(textureSize(SceneDepth, 0));
    ivec2 px = ivec2(gl_FragCoord.xy);
    vec3 scene = texelFetch(SceneColor, px, 0).rgb;
    float depth = texelFetch(SceneDepth, px, 0).r;
    vec2 ndc = uv * 2.0 - 1.0;
    vec3 dir = normalize(unproject(ndc, PULSE_DEPTH_FAR));
    PixelRay = length(normalize(unproject(ndc + vec2(2.0 / size.x, 0.0), PULSE_DEPTH_FAR)) - dir);

    vec3 color;
    if (depth >= 1.0) {
        color = skyColor(dir, scene);
    } else {
        vec3 P = unproject(ndc, depth);
        float dist = length(P);
        // ближе — меньше
        Overlaid = Masked > 0.5 && depth < texelFetch(TerrainDepth, px, 0).r - 1.0e-6;
        color = scene;
        // поверхность по глубине (13 выборок) — только если ей есть что менять: иначе surface
        // вернула бы кадр как есть
        if (Surface > 0.5) {
            float foot;
            vec3 N = normalAt(px, P, size, foot);
            color = surface(scene, P, N, dist, dir, foot);
        }
        color = fog(color, P, dist);
    }
    fragColor = vec4(max(color, vec3(0.0)), 1.0);
}
