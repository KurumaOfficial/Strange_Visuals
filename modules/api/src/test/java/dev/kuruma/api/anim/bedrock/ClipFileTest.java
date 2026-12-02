package dev.kuruma.api.anim.bedrock;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.google.gson.JsonParser;
import java.util.List;
import org.junit.jupiter.api.Test;

/** Clips of a Bedrock animation file by bone name: length, loop, speed and the channels of each bone. */
class ClipFileTest {

    private static List<ClipFile.Clip> read(String json) {
        return ClipFile.read(JsonParser.parseString(json).getAsJsonObject(), "test");
    }

    @Test
    void aFileWithoutAnimationsHasNoClips() {
        assertTrue(read("{\"format_version\": \"1.8.0\"}").isEmpty());
    }

    @Test
    void theDualHandedTagIsReadFromTheTimelineAndNotMistakenForALongerOne() {
        List<ClipFile.Clip> clips = read("""
            {"animations": {
              "a": {"timeline": {"0.0": "anim_speed_1.1;dual_handed;use_keyframes_v2;"}},
              "b": {"timeline": {"0.0": "dual_handed_if_has_off_item;"}},
              "c": {}}}""");
        assertTrue(clips.get(0).dualHanded());
        assertTrue(!clips.get(1).dualHanded());
        assertTrue(!clips.get(2).dualHanded());
    }

    @Test
    void theLengthIsTheGivenOneOrTheLastKeyAndTheSpeedComesFromTheTimeline() {
        List<ClipFile.Clip> clips = read("""
            {"animations": {
              "a": {"animation_length": 2.5, "loop": true, "timeline": {"0.0": "keep_arm_tuning;anim_speed_2.2;"},
                    "bones": {"right_arm": {"rotation": {"0": [0, 0, 0], "1": [1, 2, 3]}}}},
              "b": {"bones": {"left_arm": {"position": {"0": [0, 0, 0], "0.75": [1, 1, 1]}}}},
              "c": {"timeline": {"0.0": "anim_speed_0;"}}}}""");
        assertEquals(3, clips.size());
        ClipFile.Clip a = clips.get(0);
        assertEquals("a", a.name());
        assertEquals(2.5f, a.length(), 1.0e-6f);
        assertTrue(a.loop());
        assertEquals(2.2f, a.speed(), 1.0e-6f);
        float[] out = new float[3];
        a.bones().get("right_arm").rotation().sample(0.5f, out, 0);
        assertEquals(0.5f, out[0], 0.2f);
        assertNull(a.bones().get("right_arm").position());
        ClipFile.Clip b = clips.get(1);
        assertEquals(0.75f, b.length(), 1.0e-6f);
        assertEquals(1.0f, b.speed(), 1.0e-6f);
        assertNotNull(b.bones().get("left_arm").position());
        // A speed that is not positive is not a speed.
        assertEquals(1.0f, clips.get(2).speed(), 1.0e-6f);
    }
}
