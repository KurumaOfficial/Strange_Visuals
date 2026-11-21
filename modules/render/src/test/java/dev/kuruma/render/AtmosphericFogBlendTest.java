package dev.kuruma.render;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.client.OverrideSlots.FogValue;
import org.joml.Vector4f;
import org.junit.jupiter.api.Test;

class AtmosphericFogBlendTest {

    @Test
    void fadesFromTheLiveVanillaFogAndBack() {
        AtmosphericFogBlend blend = new AtmosphericFogBlend();
        FogValue target = new FogValue(0.0f, 30.0f, 0xFFFF0000, true);
        Vector4f color = new Vector4f(0.0f, 0.0f, 1.0f, 1.0f);

        assertFalse(blend.apply(target, 0L, color, 90, 500, 160, 192));
        assertTrue(blend.apply(target, 400_000_000L, color, 90, 500, 160, 192));
        assertEquals(45.0f, blend.start());
        assertEquals(111.0f, blend.end());
        assertEquals(new Vector4f(0.5f, 0.0f, 0.5f, 1.0f), color);

        assertTrue(blend.apply(target, 800_000_000L, color, 90, 500, 160, 192));
        assertEquals(30.0f, blend.end());
        assertEquals(new Vector4f(1.0f, 0.0f, 0.0f, 1.0f), color);

        color.set(0.0f, 0.0f, 1.0f, 1.0f);
        assertTrue(blend.apply(null, 1_200_000_000L, color, 90, 500, 160, 192));
        assertEquals(111.0f, blend.end());
        assertFalse(blend.apply(null, 1_600_000_000L, color, 90, 500, 160, 192));
        assertFalse(blend.active());
    }

    @Test
    void vanillaFogRangeAndOpacityRemainTheUpperVisibilityLimit() {
        AtmosphericFogBlend blend = new AtmosphericFogBlend();
        FogValue target = new FogValue(200.0f, 500.0f, 0x006699CC, true);
        Vector4f vanillaColor = new Vector4f(1, 0.25f, 0.5f, 1);

        blend.apply(target, 0L, vanillaColor, 20, 96, 160, 192);
        assertTrue(blend.apply(target, 800_000_000L, vanillaColor, 20, 96, 160, 192));
        assertEquals(20.0f, blend.start());
        assertEquals(96.0f, blend.end());
        assertEquals(new Vector4f(1, 0.25f, 0.5f, 1), vanillaColor);
    }
}
