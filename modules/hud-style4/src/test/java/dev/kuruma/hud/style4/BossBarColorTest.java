package dev.kuruma.hud.style4;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import dev.kuruma.api.hud.BossBarColorMode;
import dev.kuruma.render.hud.BossBarColors;
import net.minecraft.world.BossEvent;
import org.junit.jupiter.api.Test;

/** The fill of a boss bar by the colour choice (ADR-0355): by itself this layout takes the game's bar colour. */
final class BossBarColorTest {

    private static final int ACCENT = 0x123456;

    @Test
    void thisLayoutPaintsTheBossColourByItselfAndTheThemeWhenAsked() {
        for (BossEvent.BossBarColor color : BossEvent.BossBarColor.values()) {
            assertEquals(BossBarColors.bright(color), BossBarsRenderer.fill(BossBarColorMode.STYLE, color, ACCENT));
            assertEquals(BossBarColors.bright(color), BossBarsRenderer.fill(BossBarColorMode.BOSS, color, ACCENT));
            assertEquals(0xFF000000 | ACCENT, BossBarsRenderer.fill(BossBarColorMode.THEME, color, ACCENT));
        }
        assertNotEquals(BossBarColors.bright(BossEvent.BossBarColor.RED), BossBarColors.bright(BossEvent.BossBarColor.BLUE));
    }
}
