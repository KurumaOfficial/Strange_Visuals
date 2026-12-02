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
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

/** What a playing clip carries besides its bones: cues, the arm tuning it keeps, the item it hides (ADR-0386, 0389). */
class HandClipCuesTest {

    private static final HandClipSet CLIPS = new HandClipSet(ClipFile.read(JsonParser.parseString("""
        {"animations": {
          "attack_1": {"animation_length": 1.0, "timeline": {"0.0": "anim_speed_1;"},
            "sound_effects": {"0.5": {"effect": "spin2"}, "0.0": {"effect": "move3"}, "0.9": {"effect": "move1"}},
            "bones": {"right_arm": {"rotation": {"0": [0, 0, 0], "1": [1, 0, 0]}}}},
          "new_punch_attack": {"animation_length": 1.0, "timeline": {"0.0": "keep_arm_tuning;"},
            "bones": {"right_arm": {"rotation": {"0": [0, 0, 0], "1": [1, 0, 0]}}}},
          "use_spear_pose_3_right": {"animation_length": 2.0, "timeline": {"0.0": "dual_handed;hide_item;"},
            "bones": {"right_arm": {"rotation": {"0": [0, 0, 0], "2": [1, 0, 0]}}}},
          "use_spear_pose_1": {"loop": true, "animation_length": 2.0, "timeline": {"0.0": "dual_handed;hide_item;"},
            "bones": {"right_arm": {"rotation": {"0": [0, 0, 0], "2": [1, 0, 0]}}}},
          "late_hide": {"animation_length": 2.0, "timeline": {"0.0": "dual_handed;", "1.0": "hide_item;"},
            "bones": {"right_arm": {"rotation": {"0": [0, 0, 0], "2": [1, 0, 0]}}}},
          "new_mining_forward_loop": {"loop": true, "animation_length": 1.0,
            "sound_effects": {"0.25": {"effect": "move3"}},
            "bones": {"right_arm": {"rotation": {"0": [0, 0, 0], "1": [2, 0, 0]}}}},
          "new_inspect_right": {"loop": true, "animation_length": 4.0, "bones": {"right_arm": {"rotation": {"0": [81, 0, 0]}}}},
          "new_inspect_left": {"loop": true, "animation_length": 4.0, "bones": {"left_arm": {"rotation": {"0": [81, 0, 0]}}}},
          "sword_inspect_rework_right": {"loop": true, "animation_length": 4.0, "bones": {"right_arm": {"rotation": {"0": [82, 0, 0]}}}},
          "sword_inspect_old": {"loop": true, "animation_length": 4.0, "bones": {"right_arm": {"rotation": {"0": [83, 0, 0]}}}}
        }}""").getAsJsonObject(), "test"));

    private static Input swing(Kind kind, boolean mainLeft) {
        return new Input(true, false, Use.NONE, false, kind, false, mainLeft);
    }

    private static Input still(Kind kind) {
        return new Input(false, false, Use.NONE, false, kind, false, false);
    }

    @Test
    void theTimelineTagsAndCuesAreReadInTimeOrder() {
        ClipFile.Clip attack = CLIPS.clip("attack_1");
        assertEquals(List.of("move3", "spin2", "move1"), List.of(attack.soundNames()));
        assertEquals(0.5f, attack.soundTimes()[1], 0);
        assertFalse(attack.keepsArmTuning(0.5f));
        assertTrue(CLIPS.clip("new_punch_attack").keepsArmTuning(0));
        assertFalse(CLIPS.clip("late_hide").hidesItem(0.9f));
        assertTrue(CLIPS.clip("late_hide").hidesItem(1.0f));
        assertTrue(CLIPS.clip("use_spear_pose_3_right").hidesItem(0));
    }

    @Test
    void aClipsCuesComeOnceEachAsItsTimePasses() {
        HandClipPlayer player = new HandClipPlayer();
        List<String> heard = new ArrayList<>();
        player.setCues(heard::add);
        player.update(0, CLIPS, 1, true, still(Kind.SWORD));
        player.update(1, CLIPS, 1, true, swing(Kind.SWORD, false));
        assertEquals(List.of("move3"), heard, "the cue at the very start comes with the first frame");
        player.update(1.3, CLIPS, 1, true, still(Kind.SWORD));
        assertEquals(List.of("move3"), heard);
        player.update(1.6, CLIPS, 1, true, still(Kind.SWORD));
        assertEquals(List.of("move3", "spin2"), heard);
        player.update(1.6, CLIPS, 1, true, still(Kind.SWORD));
        assertEquals(List.of("move3", "spin2"), heard, "the same frame does not repeat a cue");
        // One long frame passes the last cue and the clip's end together.
        player.update(3, CLIPS, 1, true, still(Kind.SWORD));
        assertEquals(List.of("move3", "spin2", "move1"), heard);
    }

    @Test
    void aLoopsCueComesOnEveryRoundAndNoneWithoutASink() {
        HandClipPlayer player = new HandClipPlayer();
        List<String> heard = new ArrayList<>();
        player.setCues(heard::add);
        Input mining = new Input(false, true, Use.NONE, false, Kind.PICKAXE, false, false);
        player.update(0, CLIPS, 1, true, mining);
        player.update(0.3, CLIPS, 1, true, mining);
        assertEquals(1, heard.size());
        player.update(0.9, CLIPS, 1, true, mining);
        assertEquals(1, heard.size());
        player.update(1.3, CLIPS, 1, true, mining);
        assertEquals(2, heard.size(), "round two: the cue at 0.25 s");
        player.update(2.28, CLIPS, 1, true, mining);
        assertEquals(3, heard.size());
        HandClipPlayer silent = new HandClipPlayer();
        silent.update(0, CLIPS, 1, true, mining);
        silent.update(0.3, CLIPS, 1, true, mining);
        assertEquals(3, heard.size());
    }

    @Test
    void aClipTakesTheArmsTuningOffInTheTimeItHasAndGivesItBack() {
        HandClipPlayer player = new HandClipPlayer();
        player.update(0.95, CLIPS, 1, true, still(Kind.SWORD));
        assertEquals(1, player.tuningShown(0), 0);
        player.update(1.0, CLIPS, 1, true, swing(Kind.SWORD, false));
        float out = player.tuningShown(0);
        assertTrue(out > 0.5f && out < 1.0f, "on the way out: " + out);
        player.update(1.1, CLIPS, 1, true, still(Kind.SWORD));
        assertTrue(player.tuningShown(0) < out);
        player.update(1.3, CLIPS, 1, true, still(Kind.SWORD));
        assertEquals(0, player.tuningShown(0), 1.0e-4f);
        // A clip that is not dual_handed leaves the other arm's tuning alone.
        assertEquals(1, player.tuningShown(1), 0);
        // The clip is over; the tuning comes back, over the longer time.
        player.update(1.9, CLIPS, 1, true, still(Kind.SWORD));
        player.update(2.1, CLIPS, 1, true, still(Kind.SWORD));
        assertNull(player.playing());
        float back = player.tuningShown(0);
        assertTrue(back > 0.0f && back < 1.0f, "on the way back: " + back);
        player.update(2.3, CLIPS, 1, true, still(Kind.SWORD));
        assertTrue(player.tuningShown(0) > back);
        player.update(2.5, CLIPS, 1, true, still(Kind.SWORD));
        player.update(2.7, CLIPS, 1, true, still(Kind.SWORD));
        assertEquals(1, player.tuningShown(0), 1.0e-4f);
    }

    @Test
    void aClipThatKeepsTheArmTuningLeavesItBe() {
        HandClipPlayer player = new HandClipPlayer();
        player.update(0.95, CLIPS, 1, true, still(Kind.EMPTY));
        player.update(1, CLIPS, 1, true, swing(Kind.EMPTY, false));
        assertEquals("new_punch_attack", player.playing());
        player.update(1.1, CLIPS, 1, true, still(Kind.EMPTY));
        assertEquals(1, player.tuningShown(0), 0);
    }

    @Test
    void aBothHandedClipTakesTheTuningOffBothArmsAndHidesTheOtherHandsItem() {
        HandClipPlayer player = new HandClipPlayer();
        Input use = new Input(false, false, Use.SPEAR, false, Kind.SPEAR, false, false, Move.NONE, Moment.NONE, 5, false);
        player.update(0, CLIPS, 1, true, use);
        assertEquals("use_spear_pose_1", player.playing());
        player.update(0.2, CLIPS, 1, true, use);
        player.update(0.4, CLIPS, 1, true, use);
        assertEquals(0, player.tuningShown(0), 1.0e-4f);
        assertEquals(0, player.tuningShown(1), 1.0e-4f);
        // The right arm uses the spear, so the left hand's item is the one that goes.
        assertFalse(player.itemHidden(0));
        assertTrue(player.itemHidden(1));
        // The left arm using it: the right hand's item goes.
        HandClipPlayer left = new HandClipPlayer();
        left.update(0, CLIPS, 1, true, new Input(false, false, Use.SPEAR, true, Kind.SPEAR, false, true, Move.NONE,
            Moment.NONE, 5, false));
        assertTrue(left.itemHidden(0));
        assertFalse(left.itemHidden(1));
        // A clip that says so only later hides it only later.
        HandClipPlayer none = new HandClipPlayer();
        none.update(0, CLIPS, 1, true, still(Kind.SWORD));
        assertFalse(none.itemHidden(0) || none.itemHidden(1));
    }

    @Test
    void theSwordHasTwoLooksOfItsOwnAndEveryOtherItemOne() {
        HandClipPlayer player = new HandClipPlayer();
        Input rework = new Input(false, false, Use.NONE, false, Kind.SWORD, false, false, Move.NONE, Moment.NONE, 0,
            false, HandClipPlayer.SWORD_REWORK);
        player.update(0, CLIPS, 1, true, rework);
        assertEquals("sword_inspect_rework_right", player.playing());
        HandClipPlayer old = new HandClipPlayer();
        old.update(0, CLIPS, 1, true, new Input(false, false, Use.NONE, false, Kind.SWORD, false, false, Move.NONE,
            Moment.NONE, 0, false, HandClipPlayer.SWORD_OLD));
        assertEquals("sword_inspect_old", old.playing());
        HandClipPlayer general = new HandClipPlayer();
        general.update(0, CLIPS, 1, true, new Input(false, false, Use.NONE, false, Kind.SWORD, false, false, Move.NONE,
            Moment.NONE, 0, true, HandClipPlayer.SWORD_NONE));
        assertEquals("new_inspect_right", general.playing());
        HandClipPlayer pickaxe = new HandClipPlayer();
        pickaxe.update(0, CLIPS, 1, true, new Input(false, false, Use.NONE, false, Kind.PICKAXE, false, false, Move.NONE,
            Moment.NONE, 0, false, HandClipPlayer.SWORD_OLD));
        assertEquals("new_inspect_right", pickaxe.playing(), "the sword's looks are the sword's alone");
    }

    @Test
    void aSprintLeansWhenTheSidewaysPushIsAtLeastHalfTheForwardOne() {
        assertFalse(HandTweaksFeature.sprintStrafes(0, 1), "straight ahead");
        float diagonal = (float) Math.sqrt(0.5);
        assertTrue(HandTweaksFeature.sprintStrafes(diagonal, diagonal), "the game's normalised W+A");
        assertTrue(HandTweaksFeature.sprintStrafes(-diagonal, diagonal), "W+D");
        assertFalse(HandTweaksFeature.sprintStrafes(0.2f, 1), "a nudge");
        assertTrue(HandTweaksFeature.sprintStrafes(1, 0));
    }
}
