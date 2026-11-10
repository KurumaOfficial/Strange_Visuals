#version 330

#moj_import <minecraft:globals.glsl>

in vec2 texCoord;
out vec4 outColor;

uniform sampler2D ColorTextureSampler;
uniform sampler2D DepthTextureSampler;

layout(std140) uniform HandUniforms {
    vec4 solidColor1;
    vec4 solidColor2;
    vec4 smokeColor;
    vec4 stripesColor1;
    vec4 stripesColor2;
    vec4 balatroColor1;
    vec4 balatroColor2;
    vec4 balatroColor3;
    vec4 balatroColor4;
    vec4 snowColor;
    vec4 glowColor;
    vec4 params0;
    vec4 params1;
    vec4 params2;
    vec4 params3;
    vec4 params4;
    vec4 params5;
    vec4 flags;
    vec4 flags2;
};

#define SPIN_ROTATION -2.0
#define SPIN_SPEED 7.0
#define OFFSET vec2(0.0)
#define SPIN_AMOUNT 0.25
#define PIXEL_FILTER 745.0
#define SPIN_EASE 1.0
#define PI 3.14159265359
#define IS_ROTATE false

vec4 effect(vec2 screenSize, vec2 screen_coords, float contrast, float lighting, float time) {
    float pixel_size = length(screenSize.xy) / PIXEL_FILTER;
    vec2 effectUv = (floor(screen_coords.xy * (1.0 / pixel_size)) * pixel_size - 0.5 * screenSize.xy) / length(screenSize.xy) - OFFSET;
    float uv_len = length(effectUv);

    float speed = (SPIN_ROTATION * SPIN_EASE * 0.2);
    if (IS_ROTATE) {
        speed = time * speed;
    }
    speed += 302.2;
    float new_pixel_angle = atan(effectUv.y, effectUv.x) + speed - SPIN_EASE * 20.0 * (1.0 * SPIN_AMOUNT * uv_len + (1.0 - 1.0 * SPIN_AMOUNT));
    vec2 mid = (screenSize.xy / length(screenSize.xy)) / 2.0;
    effectUv = (vec2((uv_len * cos(new_pixel_angle) + mid.x), (uv_len * sin(new_pixel_angle) + mid.y)) - mid);

    effectUv *= 30.0;
    speed = time * (SPIN_SPEED);
    vec2 uv2 = vec2(effectUv.x + effectUv.y);

    for (int i = 0; i < 5; i++) {
        uv2 += sin(max(effectUv.x, effectUv.y)) + effectUv;
        effectUv += 0.5 * vec2(cos(5.1123314 + 0.353 * uv2.y + speed * 0.131121), sin(uv2.x - 0.113 * speed));
        effectUv -= 1.0 * cos(effectUv.x + effectUv.y) - 1.0 * sin(effectUv.x * 0.711 - effectUv.y);
    }

    float contrast_mod = (0.25 * contrast + 0.5 * SPIN_AMOUNT + 1.2);
    float paint_res = min(2.0, max(0.0, length(effectUv) * (0.035) * contrast_mod));
    float c1p = max(0.0, 1.0 - contrast_mod * abs(1.0 - paint_res));
    float c2p = max(0.0, 1.0 - contrast_mod * abs(paint_res));
    float c3p = 1.0 - min(1.0, c1p + c2p);
    float light = (lighting - 0.2) * max(c1p * 5.0 - 4.0, 0.0) + lighting * max(c2p * 5.0 - 4.0, 0.0);

    vec4 colour1 = vec4(balatroColor1.rgb, 1.0);
    vec4 colour2 = vec4(balatroColor2.rgb, 1.0);
    vec4 colour3 = vec4(balatroColor3.rgb, 1.0);

    return (0.3 / contrast) * colour1 + (1.0 - 0.3 / contrast) * (colour1 * c1p + colour2 * c2p + vec4(c3p * colour3.rgb, c3p * colour1.a)) + light;
}

void main() {
    vec2 uv = texCoord;
    vec4 originalColor = texture(ColorTextureSampler, uv);
    vec2 texelSize = 1.0 / textureSize(DepthTextureSampler, 0);

    float minDepth = 1.0;
    for (int y = -1; y <= 1; y++) {
        for (int x = -1; x <= 1; x++) {
            vec2 offset = vec2(x, y) * texelSize;
            float neighborDepth = texture(DepthTextureSampler, uv + offset).r;
            minDepth = min(minDepth, neighborDepth);
        }
    }

    float mask = smoothstep(0.99, 0.98, minDepth);
    if (mask < 0.01) {
        outColor = vec4(0.0);
        return;
    }

    float contrast = balatroColor4.r * 10.0;
    float lighting = balatroColor4.g;
    float time = GameTime * params1.x;
    vec4 effectColor = effect(ScreenSize, uv * ScreenSize, contrast, lighting, time);
    vec4 finalHandColor = mix(originalColor, effectColor, 0.85);

    outColor = vec4(finalHandColor.rgb, mask);
}
