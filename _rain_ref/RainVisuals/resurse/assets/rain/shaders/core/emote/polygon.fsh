#version 150

in vec2 TexCoord;
in vec4 FragColor;
in vec2 FragPos;

uniform sampler2D uTexture;
uniform float uMix;
uniform vec2 uCenter;
uniform vec2 uRadii;
uniform vec2 uDirection;
uniform vec2 uHalfAngles;
uniform vec2 uShadow;

out vec4 fragColor;

float gaussianTail(float value) {
    float magnitude = abs(value);
    float t = 1.0 / (1.0 + 0.3275911 * magnitude);
    float polynomial = (((1.061405429 * t - 1.453152027) * t + 1.421413741) * t
        - 0.284496736) * t + 0.254829592;
    return 0.5 - 0.5 * sign(value) * (1.0 - polynomial * t * exp(-magnitude * magnitude));
}

void main() {
    vec2 delta = FragPos - uCenter;
    float radius = length(delta);
    vec2 innerEdge = uRadii.x * vec2(cos(uHalfAngles.x), sin(uHalfAngles.x));
    vec2 outerEdge = uRadii.y * vec2(cos(uHalfAngles.y), sin(uHalfAngles.y));
    vec2 side = normalize(outerEdge - innerEdge);
    vec2 localPosition = vec2(dot(delta, uDirection), abs(dot(delta, vec2(-uDirection.y, uDirection.x))));
    float angularDistance = dot(localPosition - innerEdge, vec2(-side.y, side.x));
    float radialDistance = max(uRadii.x - radius, radius - uRadii.y);
    float distance = max(radialDistance, angularDistance);
    float edge = max(fwidth(distance), 0.001);
    float coverage = 1.0 - smoothstep(-0.5 * edge, 0.5 * edge, distance);

    if (uShadow.x > 0.0) {
        float shadow = gaussianTail((distance - uShadow.y) / (uShadow.x * 1.41421356237));
        fragColor = vec4(FragColor.rgb, FragColor.a * shadow * (1.0 - coverage));
        if (fragColor.a <= 0.0001) discard;
        return;
    }

    if (coverage <= 0.001) {
        discard;
    }

    vec4 texColor = texture(uTexture, TexCoord);
    if (uMix == 0.0 && texColor.a > 0.0001) {
        texColor.rgb /= texColor.a;
    }
    vec4 baseColor = mix(texColor, FragColor, uMix);
    baseColor.a *= FragColor.a * coverage;
    fragColor = baseColor;
}
