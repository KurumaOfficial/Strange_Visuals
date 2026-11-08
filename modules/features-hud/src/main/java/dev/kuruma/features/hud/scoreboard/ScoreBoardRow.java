package dev.kuruma.features.hud.scoreboard;

/**
 * One cached scoreboard row.
 *
 * @param name      team-formatted display name
 * @param width     pre-measured text width in GUI pixels
 * @param teamColor team RGB color, or {@code null} when the team has no color
 */
record ScoreBoardRow(String name, float width, Integer teamColor) {
}
