package dev.kuruma.features.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.anim.bedrock.ClipFile;
import org.junit.jupiter.api.Test;

/** The two shipped sets: their size, and that every clip the player picks by name is in them. */
class HandClipSetTest {

    @Test
    void bothSetsAreReadWithTheirClips() {
        assertEquals(213, HandClipSet.Choice.SET1.get().size());
        assertEquals(193, HandClipSet.Choice.SET2.get().size());
    }

    @Test
    void everyClipTheAttackMiningAndUseTablesNameIsInBothSets() {
        for (HandClipSet.Choice choice : HandClipSet.Choice.values()) {
            HandClipSet set = choice.get();
            for (HandClipPlayer.Kind kind : HandClipPlayer.Kind.values()) {
                for (String name : HandClipPlayer.miningClips(kind)) {
                    assertNotNull(set.clip(name), choice + " " + name);
                }
                for (int combo = 0; combo < 3; combo++) {
                    assertNotNull(set.clip(HandClipPlayer.attackClip(kind, combo, false)), choice + " attack " + kind);
                }
            }
            assertNotNull(set.clip("attack_critical"), choice.name());
            assertNotNull(set.clip("hand_out"), choice.name());
            for (HandClipPlayer.Use use : HandClipPlayer.Use.values()) {
                for (boolean left : new boolean[] {false, true}) {
                    for (String name : HandClipPlayer.useClips(use, left)) {
                        if (name != null) {
                            assertNotNull(set.clip(name), choice + " " + name);
                        }
                    }
                }
            }
        }
    }

    @Test
    void theClipsMoveTheArmsAndTheSpeedComesFromTheTimeline() {
        ClipFile.Clip attack = HandClipSet.Choice.SET1.get().clip("attack_1");
        assertEquals(2.2f, attack.speed(), 1.0e-6f);
        assertEquals(2.75f, attack.length(), 1.0e-6f);
        assertNotNull(attack.bones().get("right_arm").rotation());
        assertTrue(HandClipSet.Choice.SET2.get().clip("hand_in").bones().containsKey("itemgrip_right"));
        assertEquals(1.0f, HandClipSet.Choice.SET1.get().clip("swiming").speed(), 1.0e-6f);
    }
}
