package dev.kuruma.render;

import dev.kuruma.api.feature.FeatureCategory;

/**
 * The glyphs of style 7's two icon fonts that stand for Kuruma's feature categories, chosen by meaning
 * from style 7's own category icons: an image for visuals (style 7's "Render"), a globe for the world,
 * sparkles for particles, sliders for the client, a grid for other features, style 7's own HUD glyph and
 * a star for player tiers.
 */
public final class Style7Icons {

    private Style7Icons() {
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

    public static Style7Font font(FeatureCategory category) {
        return switch (category) {
            case PARTICLES, CLIENT, MCTIERS -> Style7Font.ICON2;
            default -> Style7Font.ICON;
        };
    }
}
