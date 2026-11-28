#version 330
#extension GL_ARB_separate_shader_objects : require

// JFA step: jump flooding — каждый пиксель смотрит 8 соседей на дистанции Jump.x
// и забирает ближайший к себе seed.
uniform sampler2D InSampler;

layout(location = 0) in vec2 texCoord;
layout(location = 0) out vec4 fragColor;

layout(std140) uniform Jfa {
    vec4 Jump; // x = дистанция прыжка в пикселях
};

void main() {
    vec2 size = vec2(textureSize(InSampler, 0));
    vec2 self = floor(gl_FragCoord.xy);
    float best = 1e20;
    vec4 bestSeed = vec4(1.0);
    for (int dy = -1; dy <= 1; dy++) {
        for (int dx = -1; dx <= 1; dx++) {
            vec2 q = self + vec2(float(dx), float(dy)) * Jump.x;
            if (q.x < 0.0 || q.y < 0.0 || q.x >= size.x || q.y >= size.y) continue;
            vec4 c = texture(InSampler, (q + 0.5) / size);
            vec4 enc = floor(c * 255.0 + 0.5);
            vec2 seed = vec2(enc.x * 256.0 + enc.y, enc.z * 256.0 + enc.w);
            if (seed.x > 65000.0) continue;
            vec2 d = seed - self;
            float dist = dot(d, d);
            if (dist < best) {
                best = dist;
                bestSeed = c;
            }
        }
    }
    fragColor = bestSeed;
}
