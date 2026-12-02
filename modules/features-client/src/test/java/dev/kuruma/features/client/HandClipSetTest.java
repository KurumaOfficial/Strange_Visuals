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
                    for (boolean left : new boolean[] {false, true}) {
                        assertNotNull(set.clip(HandClipPlayer.attackClip(kind, combo, false, left)),
                            choice + " attack " + kind);
                    }
                }
            }
            assertNotNull(set.clip("attack_critical"), choice.name());
            assertNotNull(set.clip("hand_out"), choice.name());
            for (HandClipPlayer.Use use : HandClipPlayer.Use.values()) {
                for (boolean left : new boolean[] {false, true}) {
                    for (int stage = 0; stage < 3; stage++) {
                        for (String name : HandClipPlayer.useClips(use, left, stage)) {
                            if (name != null) {
                                assertNotNull(set.clip(name), choice + " " + name);
                            }
                        }
                    }
                }
            }
        }
    }

    @Test
    void theNewActionClipsAreInBothSetsAndTheMovementOnesInTheFirst() {
        for (HandClipSet.Choice choice : HandClipSet.Choice.values()) {
            HandClipSet set = choice.get();
            for (HandClipPlayer.Moment moment : HandClipPlayer.Moment.values()) {
                String name = HandClipPlayer.momentClip(moment);
                if (name != null && moment != HandClipPlayer.Moment.JUMP && moment != HandClipPlayer.Moment.LAND
                    && moment != HandClipPlayer.Moment.MOUNT) {
                    assertNotNull(set.clip(name), choice + " " + name);
                }
            }
            for (HandClipPlayer.Kind kind : HandClipPlayer.Kind.values()) {
                for (boolean left : new boolean[] {false, true}) {
                    assertNotNull(set.clip(HandClipPlayer.inspectClip(kind, left, set)), choice + " inspect " + kind);
                }
            }
            assertNotNull(set.clip("hand_in"), choice.name());
            assertNotNull(set.clip("hand_in_spear"), choice.name());
        }
        HandClipSet first = HandClipSet.Choice.SET1.get();
        for (HandClipPlayer.Move move : HandClipPlayer.Move.values()) {
            for (boolean swap : new boolean[] {false, true}) {
                String name = HandClipPlayer.baseClip(move, swap);
                if (name != null) {
                    assertNotNull(first.clip(name), name);
                }
            }
        }
        for (HandClipPlayer.Moment moment : HandClipPlayer.Moment.values()) {
            String name = HandClipPlayer.momentClip(moment);
            if (name != null) {
                assertNotNull(first.clip(name), name);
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

    @Test
    void everyCueOfEveryClipIsRecordedOrKnownToBeSilentAndEveryRecordingExists() throws Exception {
        java.util.Set<String> used = new java.util.HashSet<>();
        for (HandClipSet.Choice choice : HandClipSet.Choice.values()) {
            for (ClipFile.Clip clip : choice.get().all()) {
                for (String cue : clip.soundNames()) {
                    used.add(cue);
                    assertTrue(HandClipSounds.RECORDED.contains(cue) || HandClipSounds.UNRECORDED.contains(cue),
                        choice + " " + clip.name() + " asks for an unknown cue " + cue);
                }
            }
        }
        assertEquals(used, java.util.stream.Stream.concat(HandClipSounds.RECORDED.stream(),
            HandClipSounds.UNRECORDED.stream()).collect(java.util.stream.Collectors.toSet()));
        java.nio.file.Path sounds = java.nio.file.Path.of("..", "hooks", "src", "main", "resources", "assets", "kuruma");
        var table = com.google.gson.JsonParser.parseString(java.nio.file.Files.readString(sounds.resolve("sounds.json"),
            java.nio.charset.StandardCharsets.UTF_8)).getAsJsonObject();
        for (String cue : HandClipSounds.RECORDED) {
            String event = HandClipSounds.event(cue);
            assertNotNull(event, cue);
            assertTrue(table.has(event), event + " is not in sounds.json");
            assertTrue(java.nio.file.Files.size(sounds.resolve("sounds").resolve(event + ".ogg")) > 0, cue);
        }
        for (String cue : HandClipSounds.UNRECORDED) {
            assertEquals(null, HandClipSounds.event(cue), cue);
        }
    }
}
