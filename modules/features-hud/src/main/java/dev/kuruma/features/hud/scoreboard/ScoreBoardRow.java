package dev.kuruma.features.hud.scoreboard;

import java.util.List;

/**
 * One cached scoreboard row.
 *
 * @param spans         styled text spans
 * @param width         pre-measured text width in GUI pixels
 * @param fallbackColor team RGB color with alpha, or {@link ScoreBoardSpans#DEFAULT_COLOR}
 */
record ScoreBoardRow(List<ScoreBoardSpan> spans, float width, int fallbackColor) {
}
