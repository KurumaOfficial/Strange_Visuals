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
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;

/** The item and arm marks of the clips' timelines (ADR-0441) as the player gives them out frame by frame. */
class HandClipMarksTest {

    private static final HandClipSet CLIPS = new HandClipSet(ClipFile.read(JsonParser.parseString("""
        {"animations": {
          "use_bow_right": {"animation_length": 2.0, "loop": true,
            "timeline": {"0.0": "dual_handed;left_switch_item_minecraft:arrow;",
                         "0.5": "start_mesh_animation;hide_left_switch_item_minecraft:arrow;"},
            "bones": {"right_arm": {"rotation": {"0": [0, 0, 0], "2": [1, 0, 0]}}}},
          "use_bow_left": {"animation_length": 2.0, "loop": true,
            "timeline": {"0.0": "dual_handed;right_switch_item_minecraft:arrow;"},
            "bones": {"right_arm": {"rotation": {"0": [0, 0, 0], "2": [1, 0, 0]}}}},
          "new_inspect_pickaxe_right": {"animation_length": 20.0,
            "timeline": {"0.0": "dual_handed;hide_offhand_if_empty;",
                         "0.7083": "left_switch_item_minecraft:diamond_ore;show_offhand_if_empty;",
                         "7.4167": "left_switch_item_minecraft:diamond;",
                         "12.0": "show_left_switch_item;hide_offhand_if_empty;"},
            "bones": {"right_arm": {"rotation": {"0": [0, 0, 0], "20": [1, 0, 0]}}}},
          "use_crossbow_right": {"animation_length": 1.0, "loop": true, "timeline": {"0.0": "dual_handed;"},
            "bones": {"right_arm": {"rotation": {"0": [0, 0, 0], "1": [1, 0, 0]}}}},
          "use_shield": {"animation_length": 1.0, "loop": true, "timeline": {"0.0": "dual_handed;"},
            "bones": {"right_arm": {"rotation": {"0": [0, 0, 0], "1": [1, 0, 0]}}}},
          "use_trident": {"animation_length": 1.0, "loop": true,
            "bones": {"right_arm": {"rotation": {"0": [0, 0, 0], "1": [1, 0, 0]}}}},
          "use_trident_throw": {"animation_length": 0.5,
            "bones": {"right_arm": {"rotation": {"0": [0, 0, 0], "0.5": [1, 0, 0]}}}}
        }}""").getAsJsonObject(), "test"));

    private static Input using(Use use, boolean left, int ticks) {
        return new Input(false, false, use, left, Kind.OTHER, false, left, Move.NONE, Moment.NONE, ticks, false);
    }

    @Test
    void aTwoHandedUseTakesTheOtherHandsOwnItemButNotTheShieldsClip() {
        HandClipPlayer player = new HandClipPlayer();
        // ADR-0472: the crossbow in the right hand needs both hands, so the left hand's item goes.
        player.update(0, CLIPS, 1, true, using(Use.CROSSBOW, false, 2));
        assertEquals("use_crossbow_right", player.playing());
        assertTrue(player.baseItemHidden(1));
        assertFalse(player.baseItemHidden(0));
        // The shield's clip moves both arms too, but leaves the other hand's item alone.
        player.update(0.1, CLIPS, 1, true, using(Use.SHIELD, false, 2));
        assertEquals("use_shield", player.playing());
        assertFalse(player.baseItemHidden(1));
        assertFalse(player.baseItemHidden(0));
        // Using nothing: nothing is hidden.
        player.update(0.2, CLIPS, 1, true, using(Use.NONE, false, 0));
        assertFalse(player.baseItemHidden(1));
    }

    @Test
    void theThrowingHandIsEmptyWhileTheTridentsThrowPlays() {
        HandClipPlayer player = new HandClipPlayer();
        player.update(0, CLIPS, 1, true, using(Use.TRIDENT, false, 20));
        assertEquals("use_trident", player.playing());
        // Not dual_handed: neither hand loses its item while the trident is held back.
        assertFalse(player.baseItemHidden(0));
        assertFalse(player.baseItemHidden(1));
        player.update(0.1, CLIPS, 1, true, using(Use.NONE, false, 0));
        assertEquals("use_trident_throw", player.playing());
        assertTrue(player.baseItemHidden(0));
        assertFalse(player.baseItemHidden(1));
        // The throw is over: the hand shows its item again.
        player.update(0.8, CLIPS, 1, true, using(Use.NONE, false, 0));
        assertFalse(player.baseItemHidden(0));
    }

    private static Input bow(boolean left) {
        return new Input(false, false, Use.BOW, left, Kind.OTHER, false, left, Move.NONE, Moment.NONE, 4, false);
    }

    @Test
    void anArrowIsInTheFreeHandWhileTheBowIsDrawnAndGoesAtHalfASecond() {
        HandClipPlayer player = new HandClipPlayer();
        player.update(0, CLIPS, 1, true, bow(false));
        assertEquals("use_bow_right", player.playing());
        // The right hand holds the bow, the left one the arrow.
        assertEquals("minecraft:arrow", player.markedItem(1));
        assertNull(player.markedItem(0));
        assertFalse(player.markedHidden(1));
        player.update(0.25, CLIPS, 1, true, bow(false));
        assertEquals("minecraft:arrow", player.markedItem(1));
        player.update(0.6, CLIPS, 1, true, bow(false));
        assertNull(player.markedItem(1));
        assertTrue(player.markedHidden(1));
        assertFalse(player.markedHidden(0));
        // The loop comes round: the arrow is back.
        player.update(2.1, CLIPS, 1, true, bow(false));
        assertEquals("minecraft:arrow", player.markedItem(1));
        assertTrue(player.bothArmsShown());
    }

    @Test
    void aLeftHandedBowHasTheArrowInTheRightHand() {
        HandClipPlayer player = new HandClipPlayer();
        player.update(0, CLIPS, 1, true, bow(true));
        assertEquals("use_bow_left", player.playing());
        assertEquals("minecraft:arrow", player.markedItem(0));
        assertNull(player.markedItem(1));
    }

    @Test
    void theOffHandArmComesAndGoesWithItsMarksAndItemsFollowTheirOwn() {
        HandClipPlayer player = new HandClipPlayer();
        player.update(0, CLIPS, 1, true,
            new Input(false, false, Use.NONE, false, Kind.PICKAXE, false, false, Move.NONE, Moment.NONE, 0, true));
        assertEquals("new_inspect_pickaxe_right", player.playing());
        assertTrue(player.offhandArmHidden());
        assertNull(player.markedItem(1));
        Input inspect = new Input(false, false, Use.NONE, false, Kind.PICKAXE, false, false, Move.NONE, Moment.NONE, 0, true);
        player.update(1.0, CLIPS, 1, true, inspect);
        assertFalse(player.offhandArmHidden());
        assertEquals("minecraft:diamond_ore", player.markedItem(1));
        player.update(8.0, CLIPS, 1, true, inspect);
        assertEquals("minecraft:diamond", player.markedItem(1));
        player.update(12.5, CLIPS, 1, true, inspect);
        // The off hand's own item is shown again, and the empty off hand's arm is out of sight.
        assertNull(player.markedItem(1));
        assertFalse(player.markedHidden(1));
        assertTrue(player.offhandArmHidden());
    }

    @Test
    void aClipWithoutMarksChangesNothingAndNoClipHasNoMarks() {
        HandClipPlayer player = new HandClipPlayer();
        assertNull(player.markedItem(0));
        assertFalse(player.markedHidden(1));
        assertFalse(player.offhandArmHidden());
        assertFalse(player.bothArmsShown());
    }

    @Test
    void everyMarkOfTheShippedSetsIsReadAndTheBowOnesAreTheOnesTheDataHas() throws IOException {
        for (String set : new String[] {"set1", "set2"}) {
            try (InputStream in = HandClipMarksTest.class.getResourceAsStream(
                "/assets/kuruma/handclips/" + set + ".animation.json")) {
                var clips = ClipFile.read(JsonParser.parseReader(new InputStreamReader(in, StandardCharsets.UTF_8))
                    .getAsJsonObject(), set);
                int withMarks = 0;
                for (var clip : clips) {
                    if (clip.marks().any()) {
                        withMarks++;
                    }
                }
                var bow = clips.stream().filter(c -> c.name().equals("use_bow_right")).findFirst().orElseThrow();
                assertEquals("minecraft:arrow", bow.marks().item(1, 0.0f), set);
                assertTrue(bow.marks().hidden(1, 0.6f), set);
                assertNull(bow.marks().item(1, 0.6f), set);
                var shoot = clips.stream().filter(c -> c.name().equals("use_bow_shoot_left")).findFirst();
                shoot.ifPresent(c -> assertEquals("minecraft:arrow", c.marks().item(0, 0.0f), set));
                var inspect = clips.stream().filter(c -> c.name().equals("new_inspect_right")).findFirst().orElseThrow();
                assertTrue(inspect.marks().offhandArmHidden(0.0f), set);
                assertFalse(inspect.marks().offhandArmHidden(4.0f), set);
                assertTrue(inspect.marks().offhandArmHidden(9.5f), set);
                // The data's own count of clips whose timeline has these marks: 19 in the first set, 17 in the second.
                assertEquals(set.equals("set1") ? 19 : 17, withMarks, set);
            }
        }
    }
}
