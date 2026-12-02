package dev.kuruma.features.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.google.gson.JsonParser;
import dev.kuruma.api.anim.bedrock.ClipFile;
import dev.kuruma.features.client.HandClipPlayer.Input;
import dev.kuruma.features.client.HandClipPlayer.Kind;
import dev.kuruma.features.client.HandClipPlayer.Use;
import org.junit.jupiter.api.Test;

/** The choice and timing of hand clips, over a small clip set written for the test. */
class HandClipPlayerTest {

    private static final HandClipSet CLIPS = new HandClipSet(ClipFile.read(JsonParser.parseString("""
        {"animations": {
          "new_punch_attack": {"animation_length": 1.0, "timeline": {"0.0": "anim_speed_2;"},
            "bones": {"right_arm": {"rotation": {"0": [0, 0, 0], "0.5": [10, 20, 30], "1": [0, 0, 0]}},
                      "left_arm": {"rotation": {"0": [0, 0, 0], "1": [5, 6, 7]}}}},
          "attack_1": {"animation_length": 1.0, "bones": {"right_arm": {"rotation": {"0": [4, 0, 0], "1": [4, 0, 0]}}}},
          "attack_2": {"animation_length": 1.0, "bones": {"right_arm": {"rotation": {"0": [8, 0, 0], "1": [8, 0, 0]}}}},
          "attack_critical": {"animation_length": 1.0, "bones": {"right_arm": {"rotation": {"0": [9, 0, 0]}}}},
          "new_mining_forward_start": {"animation_length": 0.5, "bones": {"right_arm": {"rotation": {"0": [1, 0, 0]}}}},
          "new_mining_forward_loop": {"loop": true, "animation_length": 1.0,
            "bones": {"right_arm": {"rotation": {"0": [2, 0, 0], "1": [2, 0, 0]}}}},
          "new_mining_forward_end": {"animation_length": 0.5, "bones": {"right_arm": {"rotation": {"0": [3, 0, 0]}}}},
          "eat_loop": {"loop": true, "animation_length": 1.0,
            "bones": {"right_arm": {"rotation": {"0": [0, 10, 20], "1": [0, 10, 20]}, "position": {"0": [1, 2, 3]}}}}
        }}""").getAsJsonObject(), "test"));

    private static Input input(float swing, boolean mining, Use use, Kind kind) {
        return new Input(swing > 0, mining, use, false, kind, false, false);
    }

    @Test
    void aSwingPlaysItsClipAtTheClipSpeedAndEndsAtRest() {
        HandClipPlayer player = new HandClipPlayer();
        player.update(0, CLIPS, 1, true, input(0, false, Use.NONE, Kind.EMPTY));
        assertNull(player.playing());
        player.update(1, CLIPS, 1, true, input(0.2f, false, Use.NONE, Kind.EMPTY));
        assertEquals("new_punch_attack", player.playing());
        // The clip's speed is 2, so a quarter second in is half a second of the clip: the middle key.
        player.update(1.25, CLIPS, 1, true, input(0, false, Use.NONE, Kind.EMPTY));
        assertEquals(10, player.shown()[0], 0.01f);
        assertEquals(20, player.shown()[1], 0.01f);
        // The left arm plays the left bone, the right arm's values are the first twelve.
        assertEquals(2.5f, player.shown()[HandClipRig.ARM_VALUES], 0.01f);
        player.update(1.49, CLIPS, 1, true, input(0, false, Use.NONE, Kind.EMPTY));
        assertEquals(0, player.shown()[0], 0.5f);
        player.update(1.6, CLIPS, 1, true, input(0, false, Use.NONE, Kind.EMPTY));
        assertNull(player.playing());
        player.update(1.8, CLIPS, 1, true, input(0, false, Use.NONE, Kind.EMPTY));
        assertEquals(0, player.shown()[0], 0.01f);
    }

    @Test
    void theSwingsOfAWeaponGoThroughTheComboAndACriticalHasItsOwn() {
        HandClipPlayer player = new HandClipPlayer();
        player.update(0, CLIPS, 1, true, input(0.1f, false, Use.NONE, Kind.AXE));
        assertEquals("attack_1", player.playing());
        player.update(0.1, CLIPS, 1, true, input(0, false, Use.NONE, Kind.AXE));
        player.update(0.2, CLIPS, 1, true, input(0.1f, false, Use.NONE, Kind.AXE));
        assertEquals("attack_2", player.playing());
        player.update(5, CLIPS, 1, true, input(0, false, Use.NONE, Kind.AXE));
        player.update(5.1, CLIPS, 1, true, new Input(true, false, Use.NONE, false, Kind.AXE, true, false));
        assertEquals("attack_critical", player.playing());
    }

    @Test
    void breakingABlockStartsLoopsWhileHeldAndEnds() {
        HandClipPlayer player = new HandClipPlayer();
        player.update(0, CLIPS, 1, true, input(0.1f, true, Use.NONE, Kind.PICKAXE));
        assertEquals("new_mining_forward_start", player.playing());
        player.update(0.6, CLIPS, 1, true, input(0.1f, true, Use.NONE, Kind.PICKAXE));
        assertEquals("new_mining_forward_loop", player.playing());
        player.update(5.3, CLIPS, 1, true, input(0.1f, true, Use.NONE, Kind.PICKAXE));
        assertEquals("new_mining_forward_loop", player.playing());
        player.update(5.4, CLIPS, 1, true, input(0, false, Use.NONE, Kind.PICKAXE));
        assertEquals("new_mining_forward_end", player.playing());
        player.update(6.0, CLIPS, 1, true, input(0, false, Use.NONE, Kind.PICKAXE));
        assertNull(player.playing());
    }

    @Test
    void usingAnItemLoopsAndAClipThatIsMissingIsLeftOut() {
        HandClipPlayer player = new HandClipPlayer();
        player.update(0, CLIPS, 1, true, input(0, false, Use.EAT, Kind.OTHER));
        // The set has no eat_start: the loop begins at once; with no eat_end the arms return to rest.
        assertEquals("eat_loop", player.playing());
        player.update(0.5, CLIPS, 1, true, input(0, false, Use.EAT, Kind.OTHER));
        assertEquals(10, player.shown()[1], 0.01f);
        assertEquals(1, player.shown()[3], 0.01f);
        player.update(0.6, CLIPS, 1, true, input(0, false, Use.NONE, Kind.OTHER));
        player.update(1.0, CLIPS, 1, true, input(0, false, Use.NONE, Kind.OTHER));
        assertNull(player.playing());
        assertEquals(0, player.shown()[1], 0.01f);
    }

    @Test
    void aMirroredClipTurnsTheOtherArmOver() {
        float[] out = new float[HandClipRig.ARM_VALUES * 2];
        HandClipPlayer.fill(out, CLIPS.clip("eat_loop"), 0.5f, true);
        // The left arm takes the right bone with y and z rotation and x position reversed.
        int left = HandClipRig.offset(false);
        assertEquals(-10, out[left + 1], 0.01f);
        assertEquals(-20, out[left + 2], 0.01f);
        assertEquals(-1, out[left + 3], 0.01f);
        assertEquals(2, out[left + 4], 0.01f);
        assertEquals(0, out[HandClipRig.offset(true) + 1], 0.01f);
    }

    @Test
    void aStrongerBlendNeverOvershootsTheTwoPoses() {
        HandClipPlayer player = new HandClipPlayer();
        player.update(0, CLIPS, 1, true, input(0, false, Use.EAT, Kind.OTHER));
        player.update(0.03, CLIPS, 1, true, input(0, false, Use.EAT, Kind.OTHER));
        float shown = player.shown()[1];
        assertTrue(shown > 0 && shown < 10, "blending in from rest: " + shown);
    }
}
