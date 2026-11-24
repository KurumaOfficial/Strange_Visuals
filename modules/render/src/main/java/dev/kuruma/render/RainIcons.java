package dev.kuruma.render;

import dev.kuruma.api.feature.FeatureCategory;

/**
 * The glyphs of Rain's two icon fonts that stand for Kuruma's feature categories, chosen by meaning
 * from Rain's own category icons: an image for visuals (Rain's "Render"), a globe for the world,
 * sparkles for particles, sliders for the client, a grid for other features, Rain's own HUD glyph and
 * a star for player tiers.
 */
public final class RainIcons {

    private RainIcons() {
    }

    public static String glyph(FeatureCategory category) {
        return switch (category) {
            case VISUALS -> "b";
            case WORLD -> "v";
            case PARTICLES -> "Y";
            case CLIENT -> "P";
            case OTHER -> "G";
            case HUD -> "d";
            case MCTIERS -> "x";
        };
    }

    public static RainFont font(FeatureCategory category) {
        return switch (category) {
            case PARTICLES, CLIENT, MCTIERS -> RainFont.ICON2;
            default -> RainFont.ICON;
        };
    }
}
