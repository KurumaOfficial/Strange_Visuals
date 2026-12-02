package dev.kuruma.render.hud;

import net.minecraft.world.BossEvent;

/** The colours of the game's own boss bars, for the layouts that paint a bar in the boss's colour (ADR-0355). */
public final class BossBarColors {

    private BossBarColors() {
    }

    /** The colour of the bright top row of the game's bar sprite of that colour, opaque. */
    public static int bright(BossEvent.BossBarColor color) {
        return switch (color) {
            case PINK -> 0xFFEC00B8;
            case BLUE -> 0xFF00B7EC;
            case RED -> 0xFFEC3500;
            case GREEN -> 0xFF1DEC00;
            case YELLOW -> 0xFFE9EC00;
            case PURPLE -> 0xFF7B00EC;
            case WHITE -> 0xFFECECEC;
        };
    }
}
