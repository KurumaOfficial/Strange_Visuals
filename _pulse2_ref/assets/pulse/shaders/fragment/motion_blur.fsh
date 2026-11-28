#version 150

// Camera motion blur — порт из aesthetic (1.21.6+ RenderPipeline) на старый GL-путь.
// Репроекция: текущий пиксель -> NDC прошлого кадра через Reproj = prevMVP * T(camDelta) * invMVP.
// Вектор размытия ограничен мягким tanh-капом, сэмплы взвешены по яркости в линейном
// пространстве (приближение gamma 2.0), джиттер по золотому сечению убирает бандинг.

uniform sampler2D InSampler;
uniform sampler2D DepthSampler;
uniform mat4 Reproj;
uniform float Strength;

in vec2 uv;
out vec4 fragColor;

void main() {
    vec4 color = texture(InSampler, uv);
    float depth = texture(DepthSampler, uv).r;
    // GL-глубина [0..1] -> NDC z [-1..1] (в новом пайплайне диапазон другой — тут стандартный)
    float clipDepth = depth * 2.0 - 1.0;
    vec4 prevClip = Reproj * vec4(uv * 2.0 - 1.0, clipDepth, 1.0);
    if (prevClip.w <= 0.0) {
        fragColor = color;
        return;
    }
    vec2 prevUv = prevClip.xy / prevClip.w * 0.5 + 0.5;
    vec2 blur = (uv - prevUv) * Strength;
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
        vec3 c = texture(InSampler, uv + blur * ((float(i) + jitter) / 16.0 - 0.5)).rgb;
        vec3 lin = c * c;
        float w = 1.0 + 4.0 * dot(lin, vec3(0.2126, 0.7152, 0.0722));
        acc += lin * w;
        total += w;
    }
    fragColor = vec4(sqrt(acc / total), color.a);
}
