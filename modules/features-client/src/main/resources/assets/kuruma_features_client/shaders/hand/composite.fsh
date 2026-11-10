#version 330

#moj_import <minecraft:globals.glsl>

in vec2 texCoord;
out vec4 outColor;

uniform sampler2D EffectTextureSampler;
uniform sampler2D BaseTextureSampler;

void main() {
    vec4 effect = texture(EffectTextureSampler, texCoord);
    vec4 base = texture(BaseTextureSampler, texCoord);
    outColor = vec4(mix(base.rgb, effect.rgb, clamp(effect.a, 0.0, 1.0)), 1.0);
}
