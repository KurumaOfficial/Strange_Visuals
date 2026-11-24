package dev.kuruma.render;

import dev.kuruma.api.client.ClientTheme;
import net.minecraft.client.Minecraft;

/**
 * Style 6's unit: its reference lays out its HUD and menu in units of two screen pixels whatever
 * the game's GUI scale; with {@link ClientTheme.Style6Scale#GAME} the unit is the game's GUI unit,
 * as every other style uses. Shared by the style 6 HUD and menu, so both follow one setting.
 */
public final class Style6Units {

    /** Screen pixels per unit in the fixed scale. */
    public static final float PIXELS = 2;

    private Style6Units() {
    }

    /** GUI units per style 6 unit now: {@code 2 / guiScale} in the fixed scale, 1 in the game's. */
    public static float factor(ClientTheme theme) {
        if (theme.style6Scale() == ClientTheme.Style6Scale.GAME) {
            return 1;
        }
        double guiScale = Minecraft.getInstance().getWindow().getGuiScale();
        return guiScale <= 0 ? 1 : (float) (PIXELS / guiScale);
    }
}
