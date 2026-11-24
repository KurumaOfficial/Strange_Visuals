#version 330

// Kuruma style 4 liquid glass: the reference's "liquidglass" fragment shader with the values its
// panels pass in the LiquidGlass theme - smoothness 2, corner smoothness 2, distortion 0.5, blur
// 5.5, shadow 2 down at 0.7 blurred over 2, white colour - and the theme's fresnel power and
// brightness (theme texels 54 and 55). Sampler0 is the screen as it was just before this panel was
// drawn (dev.kuruma.render.GlassBackdrop), sampled nearest and clamped as the reference's
// framebuffer copy; Sampler1 is the style 4 theme texture.

layout(std140) uniform DynamicTransforms {
    mat4 ModelViewMat;
    vec4 ColorModulator;
    vec3 ModelOffset;
    mat4 TextureMat;
};

uniform sampler2D Sampler0;
uniform sampler2D Sampler1;

in vec2 FragCoord;
in vec2 TexCoord;
flat in vec2 Size;
flat in float CornerRadius;
flat in float GlobalAlpha;
flat in int Block;

out vec4 OutColor;

const int FRESNEL = 0;
const int BRIGHTNESS = 1;
const int SMOOTHNESS = 2;
const int CORNER_SMOOTHNESS = 3;
const int DISTORT = 4;
const int BLUR = 5;
const int SHADOW_OFFSET = 6;
const int SHADOW_STRENGTH = 7;
const int SHADOW_BLUR = 8;

// The reference passes these as uniforms; read at run time they cannot be folded into constants
// the compiler would round differently.
float Smoothness;
float CornerSmoothness;
float DistortStrength;
float BlurRadius;
float ShadowOffset;
float ShadowStrength;
float ShadowBlurRadius;

float themeValue(int index) {
    uvec4 bytes = uvec4(round(texelFetch(Sampler1, ivec2(index, 0), 0) * 255.0));
    return uintBitsToFloat(bytes.r | bytes.g << 8 | bytes.b << 16 | bytes.a << 24);
}

vec3 blurSample(sampler2D tex, vec2 uv) {
    vec2 texel = BlurRadius / vec2(textureSize(tex, 0));
    vec3 sum = texture(tex, uv).rgb;
    const vec2 dirs[8] = vec2[8](
        vec2( 1.0,     0.0    ),
        vec2( 0.7071,  0.7071 ),
        vec2( 0.0,     1.0    ),
        vec2(-0.7071,  0.7071 ),
        vec2(-1.0,     0.0    ),
        vec2(-0.7071, -0.7071 ),
        vec2( 0.0,    -1.0    ),
        vec2( 0.7071, -0.7071 )
    );
    for (int d = 0; d < 8; d++) {
        sum += texture(tex, uv + dirs[d] * texel * 0.333).rgb;
        sum += texture(tex, uv + dirs[d] * texel * 0.667).rgb;
        sum += texture(tex, uv + dirs[d] * texel).rgb;
    }
    return sum / 25.0;
}

float sigmoid(float t) {
    return 1.0 / (1.0 + exp(-t));
}

float roundedBoxSDF(vec2 p, vec2 b, vec4 r, float smoothness) {
    r.xy = (p.x > 0.0) ? r.xy : r.zw;
    r.x = (p.y > 0.0) ? r.x : r.y;
    vec2 q = abs(p) - b + r.x;
    vec2 q_clamped = max(q, 0.0);
    float len = pow(pow(q_clamped.x, smoothness) + pow(q_clamped.y, smoothness), 1.0/smoothness);
    return min(max(q.x, q.y), 0.0) + len - r.x;
}

void main() {
    float FresnelPower = themeValue(Block + FRESNEL);
    float Brightness = themeValue(Block + BRIGHTNESS);
    Smoothness = themeValue(Block + SMOOTHNESS);
    CornerSmoothness = themeValue(Block + CORNER_SMOOTHNESS);
    DistortStrength = themeValue(Block + DISTORT);
    BlurRadius = themeValue(Block + BLUR);
    ShadowOffset = themeValue(Block + SHADOW_OFFSET);
    ShadowStrength = themeValue(Block + SHADOW_STRENGTH);
    ShadowBlurRadius = themeValue(Block + SHADOW_BLUR);
    vec4 Radius = vec4(CornerRadius);
    vec2 center = Size * 0.5;
    vec2 box_half_size = center - 1.0;
    vec2 pos = FragCoord - center;

    float distance = roundedBoxSDF(-pos, box_half_size, Radius, CornerSmoothness);
    float alpha = 1.0 - smoothstep(1.0 - Smoothness, 1.0, distance);

    float shadowAlpha = 0.0;
    if (ShadowStrength > 0.001) {
        float shadowDist = roundedBoxSDF(-pos + vec2(0.0, ShadowOffset), box_half_size, Radius, CornerSmoothness);
        float distShadow = clamp(sigmoid(shadowDist / max(ShadowBlurRadius, 0.01)), 0.0, 1.0);
        if (distance > 0.0) {
            shadowAlpha = (1.0 - distShadow) * ShadowStrength * GlobalAlpha;
        }
    }

    if (alpha < 0.001 && shadowAlpha < 0.001) {
        discard;
    }

    if (alpha < 0.001) {
        OutColor = vec4(0.0, 0.0, 0.0, shadowAlpha) * ColorModulator;
        return;
    }

    float distToEdge = abs(roundedBoxSDF(pos, box_half_size, Radius, CornerSmoothness));

    float edgeWidth = min(box_half_size.x, box_half_size.y);
    float edge_gradient = 1.0 - clamp(distToEdge / edgeWidth, 0.0, 1.0);

    float fresnel;
    if (FresnelPower > 20.0) {
        fresnel = exp(FresnelPower * log(clamp(edge_gradient, 0.001, 1.0)));
    } else {
        fresnel = pow(clamp(edge_gradient, 0.001, 1.0), FresnelPower);
    }
    fresnel = clamp(fresnel, 0.0, 1.0);

    vec2 normPos = FragCoord / Size;
    vec2 fromCenter = normPos - 0.5;

    float dfx = dFdx(normPos.x);
    float dfy = dFdy(normPos.y);
    vec2 texPerFragX = abs(dfx) > 0.0001 ? dFdx(TexCoord) / dfx : vec2(0.0);
    vec2 texPerFragY = abs(dfy) > 0.0001 ? dFdy(TexCoord) / dfy : vec2(0.0);

    vec2 texOffset = fromCenter.x * texPerFragX + fromCenter.y * texPerFragY;

    vec2 distortedTexCoord = TexCoord - texOffset * fresnel * DistortStrength;
    distortedTexCoord = clamp(distortedTexCoord, 0.002, 0.998);

    vec3 blurred;
    if (BlurRadius > 0.1) {
        blurred = blurSample(Sampler0, distortedTexCoord);
    } else {
        blurred = texture(Sampler0, distortedTexCoord).rgb;
    }

    vec4 texColor = vec4(blurred, 1.0);

    texColor.rgb *= Brightness;

    float finalAlpha = max(shadowAlpha, alpha * GlobalAlpha);
    vec3 finalColor = mix(vec3(0.0), texColor.rgb, alpha);

    OutColor = vec4(finalColor, finalAlpha) * ColorModulator;
}
