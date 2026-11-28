#version 330
#extension GL_ARB_separate_shader_objects : require

// 1.21.11: рисуется пайплайном через VertexBatch; юниформы 1.21.4 собраны в блок KillFormParams
// (пишет KillFormRenderer), ProjMat/ModelViewMat — ванильные Projection/DynamicTransforms.

#include <minecraft:dynamictransforms.glsl>
#include <minecraft:projection.glsl>

layout(std140) uniform KillFormParams {
    mat4 WorldMat;
    float progress;
    float duration;  // секунды на весь эффект
    float height;    // рост цели
    vec4 color;      // rgb — оттенок льда, a — прозрачность из пикера
};

// Kill Effect «Заморозка»: тело с бронёй и ледяные шипы собраны в крупные глыбы — у всех
// треугольников глыбы общая опора (Pivot) и общее случайное (Aux.x). До SHATTER глыбы стоят
// и под конец дрожат; потом откалываются, падают, один раз отскакивают, скользят и тают
// в землю. Координаты — от ног цели в осях мира.

layout(location = 0) in vec3 Position;
layout(location = 1) in vec2 UV0;
layout(location = 2) in vec3 Pivot;
layout(location = 3) in vec4 Aux;        // x — случайное глыбы, y — вид, z — радиус глыбы, w — случайное треугольника
layout(location = 4) in vec3 Edge;
layout(location = 5) in vec3 Tint;


layout(location = 0) out vec2 texCoord;
layout(location = 1) out vec3 localPos;
layout(location = 2) out vec3 viewPos;
layout(location = 3) out vec4 aux;
layout(location = 4) out vec3 edge;
layout(location = 5) out vec3 tint;
layout(location = 6) out float flying;
layout(location = 7) out float melt;

const float SHATTER = 0.44;   // то же число в kill_freeze.fsh и KillFormRenderer.SHATTER_AT
const float GRAVITY = 18.0;

mat3 rotation(vec3 axis, float angle) {
    float s = sin(angle), c = cos(angle), t = 1.0 - c;
    return mat3(t * axis.x * axis.x + c,          t * axis.x * axis.y + s * axis.z, t * axis.x * axis.z - s * axis.y,
                t * axis.x * axis.y - s * axis.z, t * axis.y * axis.y + c,          t * axis.y * axis.z + s * axis.x,
                t * axis.x * axis.z + s * axis.y, t * axis.y * axis.z - s * axis.x, t * axis.z * axis.z + c);
}

void main() {
    vec3 p = Position;
    float age = (progress - SHATTER) * duration;
    float r1 = fract(Aux.x * 7.31), r2 = fract(Aux.x * 13.7), r3 = fract(Aux.x * 5.17);
    flying = 0.0;
    melt = 0.0;
    if (age > 0.0) {
        vec3 rel = Pivot - vec3(0.0, height * 0.45, 0.0);
        vec3 dirH = vec3(rel.x, 0.0, rel.z);
        float lh = length(dirH);
        dirH = lh > 0.0001 ? dirH / lh : vec3(cos(Aux.x * 40.0), 0.0, sin(Aux.x * 40.0));
        float scale = 0.6 + 0.4 * height / 1.8;
        // глыбы тяжёлые: отходят от тела, а не разлетаются
        float speed = (0.6 + 1.3 * r1) * scale;
        float vy = (0.8 + 1.4 * r2) * scale + max(rel.y, 0.0) * 0.6;
        float rest = clamp(Aux.z * 0.45, 0.03, 0.35);   // высота опоры у лежащей глыбы
        float y0 = max(Pivot.y - rest, 0.0);
        float land = (vy + sqrt(vy * vy + 2.0 * GRAVITY * y0)) / GRAVITY;
        // отскок: треть скорости удара вверх
        float bounce = 0.28 * (GRAVITY * land - vy);
        float land2 = land + 2.0 * bounce / GRAVITY;
        float t1 = min(age, land);
        float t2 = clamp(age - land, 0.0, land2 - land);
        float t3 = max(age - land2, 0.0);
        float along = speed * (t1 + 0.45 * t2) + speed * 0.45 * 0.12 * (1.0 - exp(-t3 * 8.0));
        float y = age < land ? Pivot.y + vy * t1 - 0.5 * GRAVITY * t1 * t1
                             : rest + bounce * t2 - 0.5 * GRAVITY * t2 * t2;
        vec3 axis = normalize(vec3(r1 - 0.5, r2 - 0.5, r3 - 0.5) + vec3(0.001));
        float spin = (2.5 + 5.0 * r3) * (t1 + 0.5 * t2);
        vec3 center = vec3(Pivot.x, y, Pivot.z) + dirH * along;
        p = center + rotation(axis, spin) * (Position - Pivot);
        // таяние: глыба оседает и сжимается к точке на земле под собой
        melt = smoothstep(0.7 + 0.12 * r1, 1.0, progress);
        vec3 ground = vec3(center.x, 0.0, center.z);
        p = ground + (p - ground) * vec3(1.0 - 0.6 * melt, 1.0 - melt, 1.0 - 0.6 * melt);
        p.y = max(p.y, 0.012);
        flying = 1.0;
    } else {
        // перед раскалыванием глыбы дрожат порознь — трещины расходятся
        float shake = smoothstep(0.38, SHATTER, progress);
        float time = progress * duration;
        p += vec3(sin(time * 90.0 + Aux.x * 30.0), 0.0, cos(time * 83.0 + r2 * 21.0)) * 0.01 * shake;
    }
    vec4 view = ModelViewMat * WorldMat * vec4(p, 1.0);
    gl_Position = ProjMat * view;
    texCoord = UV0;
    localPos = p;
    viewPos = view.xyz;
    aux = Aux;
    edge = Edge;
    tint = Tint;
}
