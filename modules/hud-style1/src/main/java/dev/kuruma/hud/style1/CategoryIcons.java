package dev.kuruma.hud.style1;

import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.hud.CategoryIconMode;
import dev.kuruma.render.Draw;
import dev.kuruma.render.GuiTexture;
import java.util.Locale;
import net.minecraft.client.gui.GuiGraphics;

/**
 * The category icon in front of a line of the modules list or the hot keys list (ADR-0356). These layouts draw none by
 * themselves, as their reference has none; the setting of the list adds it. The images are this style's own, the ones of its
 * menu's rail.
 */
final class CategoryIcons {

    /** The size of the icon in the units of a line, and the gap after it. */
    static final float SIZE = 7;
    static final float GAP = 3;

    private static final GuiTexture[] TEXTURES = new GuiTexture[FeatureCategory.values().length];

    static {
        for (FeatureCategory category : FeatureCategory.values()) {
            TEXTURES[category.ordinal()] = GuiTexture.classpath("/assets/kuruma/textures/hud/category/"
                + category.name().toLowerCase(Locale.ROOT) + ".png");
        }
    }

    private CategoryIcons() {
    }

    /** Whether these layouts draw the icon: only when the setting asks for it, none being their own look. */
    static boolean shown(CategoryIconMode mode) {
        return mode.shown(false);
    }

    /** What the icon adds to the front of a line: its size and the gap, or nothing. */
    static float lead(boolean shown) {
        return shown ? SIZE + GAP : 0;
    }

    /** Draws the icon of {@code category} with its top left at {@code x}, {@code y}. */
    static void draw(GuiGraphics graphics, FeatureCategory category, float x, float y, int color) {
        Draw.sprite(graphics, TEXTURES[category.ordinal()], x, y, SIZE, SIZE, color);
    }
}
