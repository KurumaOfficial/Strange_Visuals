package dev.kuruma.features.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.google.gson.JsonParser;
import dev.kuruma.api.anim.bedrock.ClipFile;
import dev.kuruma.features.client.HandClipPlayer.Input;
import dev.kuruma.features.client.HandClipPlayer.Kind;
import dev.kuruma.features.client.HandClipPlayer.Moment;
import dev.kuruma.features.client.HandClipPlayer.Move;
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
    void usingAShieldPlaysNoClipAndEveryOtherUseStillDoes() {
        assertFalse(HandClipPlayer.playsClip(Use.SHIELD));
        for (Use use : Use.values()) {
            if (use != Use.SHIELD) {
                assertTrue(HandClipPlayer.playsClip(use), use.name());
            }
        }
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
        // The clip is not dual_handed: only the arm that acts plays it, the other one stays at rest.
        assertEquals(0, player.shown()[HandClipRig.ARM_VALUES], 0.01f);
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

    private static final HandClipSet TWO_HANDED = new HandClipSet(ClipFile.read(JsonParser.parseString("""
        {"animations": {
          "new_punch_attack": {"animation_length": 1.0, "timeline": {"0.0": "anim_speed_2;dual_handed;"},
            "bones": {"right_arm": {"rotation": {"0": [10, 0, 0]}}, "left_arm": {"rotation": {"0": [5, 6, 7]}}}},
          "attack_1": {"animation_length": 1.0,
            "bones": {"right_arm": {"rotation": {"0": [10, 20, 30]}}, "left_arm": {"rotation": {"0": [1, 2, 3]}}}}
        }}""").getAsJsonObject(), "test"));

    @Test
    void aDualHandedClipMovesBothArmsAndOtherClipsOnlyTheOneThatActs() {
        HandClipPlayer player = new HandClipPlayer();
        player.update(0, TWO_HANDED, 1, true, input(0.1f, false, Use.NONE, Kind.EMPTY));
        player.update(0.2, TWO_HANDED, 1, true, input(0, false, Use.NONE, Kind.EMPTY));
        assertEquals(10, player.shown()[0], 0.01f);
        assertEquals(5, player.shown()[HandClipRig.ARM_VALUES], 0.01f);
        // Not dual: a right main arm plays its bone and the left arm is at rest.
        HandClipPlayer right = new HandClipPlayer();
        right.update(0, TWO_HANDED, 1, true, input(0.1f, false, Use.NONE, Kind.OTHER));
        right.update(0.2, TWO_HANDED, 1, true, input(0, false, Use.NONE, Kind.OTHER));
        assertEquals(10, right.shown()[0], 0.01f);
        assertEquals(0, right.shown()[HandClipRig.ARM_VALUES], 0.01f);
        // A left main arm gets the right bone turned over on the left arm, and the right arm rests.
        HandClipPlayer left = new HandClipPlayer();
        left.update(0, TWO_HANDED, 1, true, new Input(true, false, Use.NONE, false, Kind.OTHER, false, true));
        left.update(0.2, TWO_HANDED, 1, true, new Input(false, false, Use.NONE, false, Kind.OTHER, false, true));
        assertEquals(0, left.shown()[0], 0.01f);
        assertEquals(10, left.shown()[HandClipRig.ARM_VALUES], 0.01f);
        assertEquals(-20, left.shown()[HandClipRig.ARM_VALUES + 1], 0.01f);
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

    private static final HandClipSet MOVES = new HandClipSet(ClipFile.read(JsonParser.parseString("""
        {"animations": {
          "handanim_moves_sprint": {"loop": true, "animation_length": 1.0,
            "bones": {"right_arm": {"rotation": {"0": [6, 0, 0], "1": [6, 0, 0]}}}},
          "handanim_moves_sprint_left": {"loop": true, "animation_length": 1.0,
            "bones": {"right_arm": {"rotation": {"0": [7, 0, 0], "1": [7, 0, 0]}}}},
          "handanim_moves_sprint_right": {"loop": true, "animation_length": 1.0,
            "bones": {"right_arm": {"rotation": {"0": [8, 0, 0], "1": [8, 0, 0]}}}},
          "handanim_moves_jump": {"animation_length": 0.5, "bones": {"right_arm": {"rotation": {"0": [30, 0, 0]}}}},
          "attack_1": {"animation_length": 1.0, "bones": {"right_arm": {"rotation": {"0": [4, 0, 0]}}}},
          "attack_spear_v2": {"animation_length": 1.0, "bones": {"right_arm": {"rotation": {"0": [41, 0, 0]}}}},
          "shears_left": {"animation_length": 1.0, "bones": {"left_arm": {"rotation": {"0": [51, 0, 0]}}}},
          "shears_right": {"animation_length": 1.0, "bones": {"right_arm": {"rotation": {"0": [52, 0, 0]}}}},
          "use_trident": {"loop": true, "animation_length": 1.0, "bones": {"right_arm": {"rotation": {"0": [61, 0, 0]}}}},
          "use_trident_throw": {"animation_length": 0.5, "bones": {"right_arm": {"rotation": {"0": [62, 0, 0]}}}},
          "use_spear_pose_1": {"loop": true, "animation_length": 1.0, "bones": {"right_arm": {"rotation": {"0": [71, 0, 0]}}}},
          "use_spear_pose_2": {"loop": true, "animation_length": 1.0, "bones": {"right_arm": {"rotation": {"0": [72, 0, 0]}}}},
          "new_inspect_right": {"loop": true, "animation_length": 4.0, "bones": {"right_arm": {"rotation": {"0": [81, 0, 0]}}}}
        }}""").getAsJsonObject(), "test"));

    private static Input moving(Move move) {
        return new Input(false, false, Use.NONE, false, Kind.EMPTY, false, false, move, Moment.NONE, 0, false);
    }

    @Test
    void sprintingLoopsAndGivesWayToAnActionAndBack() {
        HandClipPlayer player = new HandClipPlayer();
        player.update(0, MOVES, 1, true, moving(Move.SPRINT));
        assertEquals("handanim_moves_sprint", player.playing());
        // Far past the clip's length it still loops, and a strafe is the clip of its side.
        player.update(5.3, MOVES, 1, true, moving(Move.SPRINT));
        assertEquals("handanim_moves_sprint", player.playing());
        player.update(5.4, MOVES, 1, true, moving(Move.SPRINT_LEFT));
        assertEquals("handanim_moves_sprint_left", player.playing());
        player.update(5.5, MOVES, 1, true, new Input(true, false, Use.NONE, false, Kind.OTHER, false, false,
            Move.SPRINT, Moment.NONE, 0, false));
        assertEquals("attack_1", player.playing());
        player.update(8, MOVES, 1, true, moving(Move.SPRINT));
        assertEquals("handanim_moves_sprint", player.playing());
        player.update(8.1, MOVES, 1, true, moving(Move.NONE));
        assertNull(player.playing());
    }

    @Test
    void aLeftMainArmSwapsTheSidesOfAStrafe() {
        assertEquals("handanim_moves_sprint_right", HandClipPlayer.baseClip(Move.SPRINT_LEFT, true));
        assertEquals("handanim_moves_sprint_left", HandClipPlayer.baseClip(Move.SPRINT_LEFT, false));
    }

    @Test
    void aJumpPlaysOnceAndReturnsToTheMovement() {
        HandClipPlayer player = new HandClipPlayer();
        player.update(0, MOVES, 1, true, moving(Move.NONE));
        player.update(1, MOVES, 1, true, new Input(false, false, Use.NONE, false, Kind.EMPTY, false, false,
            Move.NONE, Moment.JUMP, 0, false));
        assertEquals("handanim_moves_jump", player.playing());
        player.update(2, MOVES, 1, true, moving(Move.NONE));
        assertNull(player.playing());
    }

    @Test
    void aMissingMovementClipLeavesTheArmsAtRest() {
        HandClipPlayer player = new HandClipPlayer();
        player.update(0, CLIPS, 1, true, moving(Move.SPRINT));
        assertNull(player.playing());
    }

    @Test
    void spearShearsAndFlintSwingWithTheirOwnClips() {
        HandClipPlayer player = new HandClipPlayer();
        player.update(0, MOVES, 1, true, new Input(true, false, Use.NONE, false, Kind.SPEAR, false, false));
        assertEquals("attack_spear_v2", player.playing());
        player.update(5, MOVES, 1, true, new Input(true, false, Use.NONE, false, Kind.SHEARS, false, false));
        assertEquals("shears_right", player.playing());
        // Written for each arm, so a left main arm plays its own clip and does not turn the right one over.
        player.update(10, MOVES, 1, true, new Input(true, false, Use.NONE, false, Kind.SHEARS, false, true));
        assertEquals("shears_left", player.playing());
        player.update(10.3, MOVES, 1, true, moving(Move.NONE));
        assertEquals(51, player.shown()[HandClipRig.offset(false)], 0.01f);
    }

    @Test
    void aTridentThrowsOnlyAfterItWasChargedAndASpearChangesPoseWithTheCharge() {
        HandClipPlayer player = new HandClipPlayer();
        Input drawing = new Input(false, false, Use.TRIDENT, false, Kind.TRIDENT, false, false, Move.NONE,
            Moment.NONE, 4, false);
        player.update(0, MOVES, 1, true, drawing);
        assertEquals("use_trident", player.playing());
        player.update(0.1, MOVES, 1, true, moving(Move.NONE));
        assertNull(player.playing(), "let go before the charge: nothing is thrown");
        player.update(1, MOVES, 1, true, new Input(false, false, Use.TRIDENT, false, Kind.TRIDENT, false, false,
            Move.NONE, Moment.NONE, 15, false));
        player.update(1.1, MOVES, 1, true, moving(Move.NONE));
        assertEquals("use_trident_throw", player.playing());
        assertEquals(0, HandClipPlayer.stageOf(Use.SPEAR, 3));
        assertEquals(1, HandClipPlayer.stageOf(Use.SPEAR, 12));
        assertEquals(2, HandClipPlayer.stageOf(Use.SPEAR, 40));
        player.update(5, MOVES, 1, true, new Input(false, false, Use.SPEAR, false, Kind.SPEAR, false, false,
            Move.NONE, Moment.NONE, 3, false));
        assertEquals("use_spear_pose_1", player.playing());
        player.update(5.5, MOVES, 1, true, new Input(false, false, Use.SPEAR, false, Kind.SPEAR, false, false,
            Move.NONE, Moment.NONE, 14, false));
        assertEquals("use_spear_pose_2", player.playing());
    }

    @Test
    void inspectingPlaysUntilTheInputStopsIt() {
        HandClipPlayer player = new HandClipPlayer();
        Input look = new Input(false, false, Use.NONE, false, Kind.OTHER, false, false, Move.NONE, Moment.NONE, 0, true);
        player.update(0, MOVES, 1, true, look);
        assertEquals("new_inspect_right", player.playing());
        player.update(1, MOVES, 1, true, look);
        assertEquals("new_inspect_right", player.playing());
        player.update(2, MOVES, 1, true, moving(Move.NONE));
        assertNull(player.playing());
    }
}
