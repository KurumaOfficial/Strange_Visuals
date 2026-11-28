#version 150

// Наложение размытого кадра внутри области — background blur из макета.
//
// Само размытие уже посчитано каскадом dual-Kawase (ru.pulse.render.UiBlur) и приходит
// готовой текстурой: здесь остаётся вырезать её по скруглённому прямоугольнику и подмешать
// оттенок. Считать размытие прямо здесь нельзя — на радиусе в 32 пикселя честная выборка
// стоит сотен текселей на фрагмент и всё равно идёт разводами.
//
// edgeFade — ширина, на которой размытие сходит на нет у ВЕРХНЕЙ границы. Только у неё:
// сверху область ни во что не упирается (список модулей под поиском) и резкий край читается
// прямоугольником, а снизу и с боков она доходит до края панели — там мягкий край съедал бы
// последние строки списка.

uniform sampler2D screen;
uniform vec2 screenSize;
// 1.21.11: сдвиг области отрисовки от левого нижнего угла кадра в пикселях. Внутри буфера
// прозрачности gl_FragCoord считается от его угла, а размытый кадр — во весь экран.
uniform vec2 screenOffset;
uniform vec2 location;
uniform vec2 rectSize;
uniform float cornerRadius;
uniform float edgeFade;
/** Прозрачность всего слоя: размытие проявляется вместе с окном, которое его просит. */
uniform float opacity;
uniform vec4 tint;

out vec4 fragColor;

float roundedSDF(vec2 p, vec2 halfSize, float r) {
    vec2 q = abs(p) - halfSize + r;
    return min(max(q.x, q.y), 0.0) + length(max(q, 0.0)) - r;
}

void main() {
    vec2 pos = gl_FragCoord.xy - location;
    vec2 halfSize = rectSize * 0.5;

    float dist = roundedSDF(pos - halfSize, halfSize, cornerRadius);
    // сама форма области: край сглажен на пиксель, чтобы не рвался
    float mask = 1.0 - smoothstep(-1.0, 0.0, dist);
    // затухание идёт от верхнего края внутрь (в кадре ось Y снизу вверх)
    float fade = smoothstep(0.0, edgeFade, rectSize.y - pos.y);
    float inside = mask * fade;
    if (inside <= 0.0) discard;

    vec3 color = texture(screen, (gl_FragCoord.xy + screenOffset) / screenSize).rgb;
    color = mix(color, tint.rgb, tint.a);

    fragColor = vec4(color, inside * opacity);
}
