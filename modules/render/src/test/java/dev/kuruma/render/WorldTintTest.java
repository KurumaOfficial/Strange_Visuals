package dev.kuruma.render;

import static org.junit.jupiter.api.Assertions.assertEquals;

import dev.kuruma.api.client.OverrideSlots.WorldTintValue;
import org.junit.jupiter.api.Test;

final class WorldTintTest {

    @Test
    void saturationDrivesTheRgbMultiplierAndIgnoresAlpha() {
        var neutral = WorldTintValue.NEUTRAL;
        assertEquals(neutral, WorldTint.fromRgb(0xFF000000));
        assertEquals(neutral, WorldTint.fromRgb(0xFF808080));
        assertEquals(neutral, WorldTint.fromRgb(0xFFFFFFFF));
        assertEquals(new WorldTintValue(1, 0, 0), WorldTint.fromRgb(0xFFFF0000));
        assertEquals(WorldTint.fromRgb(0xFF80FF80), WorldTint.fromRgb(0x0080FF80));
        assertEquals(48_896.0f / 65_025.0f, WorldTint.fromRgb(0xFF80FF80).red(), 0.000_000_1f);
        assertEquals(1.0f, WorldTint.fromRgb(0xFF80FF80).green());
    }
}
