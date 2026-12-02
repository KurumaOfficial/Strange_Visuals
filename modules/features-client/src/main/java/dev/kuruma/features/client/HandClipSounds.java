package dev.kuruma.features.client;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/**
 * The sounds the hand clips' cues ask for (ADR-0389). A clip names a cue ({@code sound_effects}) and the client plays
 * the recording of that name if it has one; a cue with no recording is silent, as in the reference, whose files for the
 * other cues are not in the snapshots.
 */
final class HandClipSounds {

    /** The cues that have a recording ({@code assets/kuruma/sounds/handclip/<cue>.ogg}). */
    static final Set<String> RECORDED = Set.of("firstspinv2", "lastspinv2", "load_bow", "move3", "spin2",
        "sword-attack2");

    /** The cues the clips name that have no recording in the reference's files. */
    static final Set<String> UNRECORDED = Set.of("diamond", "hitrockv2", "move1", "move2", "move32", "move4");

    private static final Map<String, String> EVENTS = events();

    private HandClipSounds() {
    }

    private static Map<String, String> events() {
        Map<String, String> events = new HashMap<>();
        for (String cue : RECORDED) {
            events.put(cue, "handclip/" + cue);
        }
        return Map.copyOf(events);
    }

    /** The {@code sounds.json} event of a cue, or {@code null} when the cue is silent. */
    static String event(String cue) {
        return EVENTS.get(cue);
    }
}
