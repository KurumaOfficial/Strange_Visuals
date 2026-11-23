#version 330

// Camera motion blur — порт из aesthetic (1.21.6+ RenderPipeline), адаптирован под
// пайплайн 1.21.11 (core/screenquad → texCoord, std140-UBO вместо plain-юниформов).
// Репроекция: текущий пиксель -> NDC прошлого кадра через Reproj = prevMVP * T(camDelta) * invMVP.
// Вектор размытия ограничен мягким tanh-капом, сэмплы взвешены по яркости в линейном
// пространстве (приближение gamma 2.0), джиттер по золотому сечению убирает бандинг.

uniform sampler2D InSampler;
uniform sampler2D DepthSampler;

layout(std140) uniform Params {
    mat4 Reproj;
    vec4 Params0;   // x = Strength (масштаб вектора размытия)
};

in vec2 texCoord;
out vec4 fragColor;

void main() {
    float strength = Params0.x;

    vec4 color = texture(InSampler, texCoord);
    float depth = texture(DepthSampler, texCoord).r;
    // GL-глубина [0..1] -> NDC z [-1..1] (та же конвенция, что jump_shockwave.fsh в 1.21.11)
    float clipDepth = depth * 2.0 - 1.0;
    vec4 prevClip = Reproj * vec4(texCoord * 2.0 - 1.0, clipDepth, 1.0);
    if (prevClip.w <= 0.0) {
        fragColor = color;
        return;
    }
    vec2 prevUv = prevClip.xy / prevClip.w * 0.5 + 0.5;
    vec2 blur = (texCoord - prevUv) * strength;
    float len = length(blur);
    if (len < 0.0002) {
        fragColor = color;
        return;
    }
    blur *= 0.08 * tanh(len / 0.08) / len;
    float jitter = fract(52.9829189 * fract(dot(gl_FragCoord.xy, vec2(0.06711056, 0.00583715))));
    vec3 acc = vec3(0.0);
    float total = 0.0;
    for (int i = 0; i < 16; i++) {
        vec3 c = texture(InSampler, texCoord + blur * ((float(i) + jitter) / 16.0 - 0.5)).rgb;
        vec3 lin = c * c;
        float w = 1.0 + 4.0 * dot(lin, vec3(0.2126, 0.7152, 0.0722));
        acc += lin * w;
        total += w;
    }
    fragColor = vec4(sqrt(acc / total), color.a);
}
