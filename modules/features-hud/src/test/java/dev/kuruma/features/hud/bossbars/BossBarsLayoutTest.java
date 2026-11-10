package dev.kuruma.features.hud.bossbars;

import net.minecraft.world.BossEvent;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class BossBarsLayoutTest {
    @Test
    void barsAreCentredWithSoupMetrics() {
        assertEquals(78.0f, BossBarsRenderer.barX(312), 0.0001f);
        assertEquals(213.5f - 78.0f, BossBarsRenderer.barX(427), 0.0001f);
        assertEquals(10.0f, BossBarsRenderer.nameY(0), 0.0001f);
        assertEquals(32.0f, BossBarsRenderer.nameY(1), 0.0001f);
        assertEquals(54.0f, BossBarsRenderer.nameY(2), 0.0001f);
        assertEquals(20.0f, BossBarsRenderer.trackY(0), 0.0001f);
        assertEquals(42.0f, BossBarsRenderer.trackY(1), 0.0001f);
    }

    @Test
    void colorTableMatchesSoup() {
        assertEquals(0xFFFF5AB4, BossBarsRenderer.barColor(BossEvent.BossBarColor.PINK));
        assertEquals(0xFF813CFF, BossBarsRenderer.barColor(BossEvent.BossBarColor.PURPLE));
        assertEquals(0xFFFF3737, BossBarsRenderer.barColor(BossEvent.BossBarColor.RED));
        assertEquals(0xFF00A0FF, BossBarsRenderer.barColor(BossEvent.BossBarColor.BLUE));
        assertEquals(0xFF55FF55, BossBarsRenderer.barColor(BossEvent.BossBarColor.GREEN));
    }

    @Test
    void defaultColorsUseFormattingRgb() {
        int yellow = BossBarsRenderer.barColor(BossEvent.BossBarColor.YELLOW);
        int white = BossBarsRenderer.barColor(BossEvent.BossBarColor.WHITE);

        assertEquals(0xFFFFFF55, yellow);
        assertEquals(0xFFFFFFFF, white);
    }
}
