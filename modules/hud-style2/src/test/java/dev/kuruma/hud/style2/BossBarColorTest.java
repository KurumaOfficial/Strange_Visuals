package dev.kuruma.hud.style2;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import dev.kuruma.api.hud.BossBarColorMode;
import dev.kuruma.render.hud.BossBarColors;
import net.minecraft.world.BossEvent;
import org.junit.jupiter.api.Test;

/** The fill of a boss bar by the colour choice (ADR-0355): by itself these layouts paint the theme's colour. */
final class BossBarColorTest {

    @Test
    void theseLayoutsPaintTheThemeByItselfAndTheBossColourWhenAsked() {
        for (BossEvent.BossBarColor color : BossEvent.BossBarColor.values()) {
            assertEquals(0, BossBarsRenderer.fill(BossBarColorMode.STYLE, color), "0 means the theme's main colour");
            assertEquals(0, BossBarsRenderer.fill(BossBarColorMode.THEME, color));
            int boss = BossBarsRenderer.fill(BossBarColorMode.BOSS, color);
            assertEquals(BossBarColors.bright(color), boss);
            assertNotEquals(0, boss);
            assertEquals(0xFF, boss >>> 24, "opaque, so the card's alpha is applied over it");
        }
    }
}
