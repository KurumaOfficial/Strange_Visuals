package dev.kuruma.api.client;

/**
 * The menu sounds of style 9 as the player set them (ADR-0396): a recording and a loudness (0 to 1) for the pointer
 * coming onto a feature, for a left press and for a right press. Nothing plays by default.
 */
public record Style9Sounds(Style9Sound hover, float hoverVolume, Style9Sound leftClick, float leftClickVolume,
                           Style9Sound rightClick, float rightClickVolume) {

    public static final Style9Sounds OFF = new Style9Sounds(Style9Sound.NONE, 1, Style9Sound.NONE, 1,
        Style9Sound.NONE, 1);
}
