package dev.kuruma.features.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.google.gson.JsonParser;
import dev.kuruma.api.anim.bedrock.ClipFile;
import org.junit.jupiter.api.Test;

/** Putting an item away follows the vanilla progress; taking one out plays hand_in by time. */
class HandEquipTest {

    private static final HandClipSet CLIPS = new HandClipSet(ClipFile.read(JsonParser.parseString("""
        {"animations": {
          "hand_out": {"animation_length": 1.0,
            "bones": {"right_arm": {"rotation": {"0": [0, 0, 0], "1": [40, 0, 0]}}}},
          "hand_in": {"animation_length": 2.0, "timeline": {"0.0": "anim_speed_2;"},
            "bones": {"right_arm": {"rotation": {"0": [40, 0, 0], "2": [0, 0, 0]}}}}
        }}""").getAsJsonObject(), "test"));

    @Test
    void lowerFollowsTheProgressAndRaisePlaysTheInClipByTime() {
        HandEquip equip = new HandEquip();
        float[] out = new float[HandClipRig.ARM_VALUES * 2];
        assertFalse(equip.pose(0, 0, 0, CLIPS, "hand_in", 1, out));
        assertTrue(equip.pose(0.1, 0, 0.5f, CLIPS, "hand_in", 1, out));
        assertEquals(20, out[0], 0.01f);
        java.util.Arrays.fill(out, 0);
        assertTrue(equip.pose(0.2, 0, 1, CLIPS, "hand_in", 1, out));
        assertEquals(40, out[0], 0.01f);
        // The progress turns back at 1.0 s: from here the clip is read by time, whatever the progress does.
        java.util.Arrays.fill(out, 0);
        assertTrue(equip.pose(1.0, 0, 0.6f, CLIPS, "hand_in", 1, out));
        assertEquals(40, out[0], 0.5f);
        java.util.Arrays.fill(out, 0);
        // Speed 2: half a second of time is one second of the clip, half way from 40 to 0.
        assertTrue(equip.pose(1.5, 0, 0, CLIPS, "hand_in", 1, out));
        assertEquals(20, out[0], 0.5f);
        java.util.Arrays.fill(out, 0);
        // The clip is one second long in time; after it the hand is at rest and nothing is written.
        assertFalse(equip.pose(2.2, 0, 0, CLIPS, "hand_in", 1, out));
    }

    @Test
    void theOtherArmKeepsItsOwnState() {
        HandEquip equip = new HandEquip();
        float[] out = new float[HandClipRig.ARM_VALUES * 2];
        equip.pose(0, 1, 1, CLIPS, "hand_in", 1, out);
        equip.pose(0.1, 1, 0.5f, CLIPS, "hand_in", 1, out);
        // The right arm was never lowered: it has nothing to play.
        java.util.Arrays.fill(out, 0);
        assertFalse(equip.pose(0.2, 0, 0, CLIPS, "hand_in", 1, out));
    }
}
