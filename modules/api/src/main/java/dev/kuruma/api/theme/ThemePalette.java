package dev.kuruma.api.theme;

/**
 * Immutable GUI theme palette.
 *
 * @param mainGuiColor      main GUI background
 * @param guiRectColor      primary GUI rectangle
 * @param guiRectColor2     secondary GUI rectangle
 * @param rectColor         general rectangle
 * @param rectDarkerColor   darker rectangle
 * @param textColor         primary text
 * @param descriptionColor  secondary text
 * @param outlineColor      outline
 * @param friendColor       friend highlight
 * @param name              human-readable palette name
 * @param dark              whether the palette is dark
 */
public record ThemePalette(
    int mainGuiColor,
    int guiRectColor,
    int guiRectColor2,
    int rectColor,
    int rectDarkerColor,
    int textColor,
    int descriptionColor,
    int outlineColor,
    int friendColor,
    String name,
    boolean dark
) {
}
