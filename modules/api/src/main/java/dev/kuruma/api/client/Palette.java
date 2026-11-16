package dev.kuruma.api.client;

/**
 * The colours a style draws its panels with, ARGB.
 *
 * @param mainGui background of a main window
 * @param guiRect background of controls
 * @param guiRect2 background of headers
 * @param rect panel fill
 * @param rectDarker darker panel fill
 * @param text text
 * @param description secondary text
 * @param outline outlines and separators
 * @param friend highlight for friends
 * @param dark whether the palette is dark, for parts that pick a light or dark variant
 */
public record Palette(
    int mainGui, int guiRect, int guiRect2, int rect, int rectDarker,
    int text, int description, int outline, int friend, boolean dark
) {
}
