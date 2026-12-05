package dev.kuruma.render.hud;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.HudElementType;
import dev.kuruma.api.hud.HudElements;

/**
 * Which HUD elements style 5's interface scale grows or shrinks (ADR-0445): the ones its UI module
 * scales - the watermark, the effect lists, the armour, the inventory, the cooldowns, the key list, the
 * target card and the scoreboard - and the notification island, which grows about its own centre
 * ({@link dev.kuruma.api.hud.HudBox#scaleAboutCentre}, ADR-0470). The hotbar, the bars and the crosshair stay as
 * they are.
 */
public final class Style5Scale {

    private Style5Scale() {
    }

    /** The scale of {@code type} now: the theme's while it is one of those elements, else 1. */
    public static float of(ClientTheme theme, HudElementType<?> type) {
        HudElementType<?> kind = type.rendererType();
        if (kind == HudElements.WATERMARK || kind == HudElements.POTIONS || kind == HudElements.ARMOR
            || kind == HudElements.INVENTORY || kind == HudElements.COOLDOWNS || kind == HudElements.HOT_KEYS
            || kind == HudElements.TARGET_HUD || kind == HudElements.SCOREBOARD || kind == HudElements.NOTIFICATIONS) {
            return theme.style5HudScale();
        }
        return 1;
    }
}
