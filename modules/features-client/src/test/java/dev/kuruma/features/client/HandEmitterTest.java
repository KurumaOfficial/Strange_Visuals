package dev.kuruma.features.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.google.gson.JsonParser;
import org.junit.jupiter.api.Test;

/** The particle emitters of the clips' tuning table (ADR-0443). */
class HandEmitterTest {

    @Test
    void theTablesEmittersAreReadWithTheirTriggersTargetsAndTints() {
        for (HandClipSet.Choice choice : HandClipSet.Choice.values()) {
            HandTuning tuning = choice.tuning();
            // Green leaves: a cherry leaf tinted green, on running, mining and swinging, and another while falling.
            HandEmitter[] oak = tuning.resolve("minecraft:oak_leaves", null).emitters;
            assertEquals(2, oak.length, choice.name());
            assertEquals("minecraft:cherry_leaves", oak[0].type());
            assertEquals((78 << 16) | (176 << 8) | 84, oak[0].tint());
            assertTrue(oak[0].on(HandEmitter.SPRINTING) && oak[0].on(HandEmitter.MINING) && oak[0].on(HandEmitter.ATTACKING));
            assertFalse(oak[0].on(HandEmitter.FALLING));
            assertEquals(HandEmitter.Target.ITEM_CENTER, oak[0].target());
            assertEquals(2, oak[0].count());
            assertEquals(0.3f, oak[0].spreadX(), 1.0e-6f);
            assertEquals(0.2f, oak[0].spreadY(), 1.0e-6f);
            assertTrue(oak[1].on(HandEmitter.FALLING) && !oak[1].on(HandEmitter.SPRINTING));
            // A bucket drips while its block is mined, from the top of milk and lava.
            HandEmitter[] lava = tuning.resolve("minecraft:lava_bucket", null).emitters;
            assertEquals(1, lava.length);
            assertEquals("minecraft:dripping_lava", lava[0].type());
            assertEquals(HandEmitter.Target.ITEM_TOP, lava[0].target());
            assertEquals(HandEmitter.UNTINTED, lava[0].tint());
            // Petals: once for each use, at the block aimed at.
            HandEmitter[] petals = tuning.resolve("minecraft:pink_petals", null).emitters;
            assertEquals(HandEmitter.Target.BLOCK_FACE, petals[0].target());
            assertEquals(10, petals[0].count());
            assertTrue(petals[0].on(HandEmitter.USE_ITEM));
            assertEquals(0, tuning.resolve("minecraft:diamond_sword", "SWORD").emitters.length);
        }
    }

    @Test
    void aTintIsWholeNumbersOrFractionsAndAnythingElseIsNone() {
        assertEquals(0xFF0000, HandEmitter.tint(JsonParser.parseString("[255, 0, 0]")));
        assertEquals(0x000100, HandEmitter.tint(JsonParser.parseString("[0, 1, 0]")));
        assertEquals((255 << 16) | (158 << 8) | 209, HandEmitter.tint(JsonParser.parseString("[1.0, 0.62, 0.82]")));
        assertEquals(HandEmitter.UNTINTED, HandEmitter.tint(JsonParser.parseString("[1, 2]")));
        assertEquals(HandEmitter.UNTINTED, HandEmitter.tint(JsonParser.parseString("\"red\"")));
        assertEquals(HandEmitter.UNTINTED, HandEmitter.tint(null));
        assertEquals(0, HandEmitter.read(JsonParser.parseString("{}")).length);
    }

    @Test
    void anEmitterFiresOnItsTriggersAtItsOwnPaceAndSpreadIsRead() {
        HandEmitter run = new HandEmitter("minecraft:snowflake", HandEmitter.UNTINTED, HandEmitter.Target.ITEM_TOP,
            HandEmitter.SPRINTING | HandEmitter.MINING, 2, 0, 0, 0, 0);
        assertTrue(run.fires(HandEmitter.SPRINTING, 0, 0));
        assertFalse(run.fires(HandEmitter.SPRINTING, 1, 0));
        assertTrue(run.fires(HandEmitter.MINING, 5, 0));
        assertFalse(run.fires(HandEmitter.FALLING, 0, 3));
        assertFalse(run.fires(0, 0, 0));
        HandEmitter fall = new HandEmitter("minecraft:cherry_leaves", HandEmitter.UNTINTED,
            HandEmitter.Target.ITEM_CENTER, HandEmitter.FALLING, 2, 0, 0, 0, 1.5f);
        assertFalse(fall.fires(HandEmitter.FALLING, 0, 1.0f));
        assertTrue(fall.fires(HandEmitter.FALLING, 3, 2.0f));
        HandEmitter use = new HandEmitter("minecraft:cherry_leaves", HandEmitter.UNTINTED,
            HandEmitter.Target.BLOCK_FACE, HandEmitter.USE_ITEM, 10, 0, 0, 0, 0);
        assertTrue(use.fires(HandEmitter.USE_ITEM, 7, 0));
        float[] spread = HandEmitter.spread("0.3:0.2:x");
        assertEquals(0.3f, spread[0], 1.0e-6f);
        assertEquals(0.2f, spread[1], 1.0e-6f);
        assertEquals(0.0f, spread[2], 1.0e-6f);
    }
}
