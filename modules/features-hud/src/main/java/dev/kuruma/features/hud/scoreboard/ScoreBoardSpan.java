package dev.kuruma.features.hud.scoreboard;

/**
 * One styled scoreboard text span.
 *
 * @param text  span text
 * @param color ARGB color, or {@link ScoreBoardSpans#DEFAULT_COLOR}
 * @param bold  whether the span uses the bold font
 */
record ScoreBoardSpan(String text, int color, boolean bold) {
}
