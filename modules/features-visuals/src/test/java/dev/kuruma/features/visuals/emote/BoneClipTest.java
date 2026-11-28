package dev.kuruma.features.visuals.emote;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

final class BoneClipTest {

    private static final String TEXT = """
        an other
        ao body
        ag location 0
        kf 0 99 LINEAR
        an wave
        ao body
        ag location 0
        kf 0 0 LINEAR
        kf 10 10 CONSTANT
        kf 20 30 BEZIER 18 30 22 30
        ag location 0
        kf 0 5 LINEAR
        ag rotation 2
        kf 0 0 BEZIER 0 0 3.3333333 0
        kf 10 1 BEZIER 6.6666667 1 15 1
        ag spin 0
        kf 0 7
        an later
        ao body
        ag location 0
        kf 0 42
        """;

    @Test
    void readsOnlyTheNamedActionAndKeepsTheFirstChannelOfASlot() {
        BoneClip clip = RigReader.clip(TEXT, "wave", 40, true);
        BoneClip.Channel[] body = clipChannels(clip);
        assertEquals(3, body[0].size());
        assertEquals(0.0f, BoneClip.sample(body[1], 5, 0));
        assertEquals(1.0f, BoneClip.sample(body[BoneClip.SCALE], 5, 1));
        assertThrows(IllegalArgumentException.class, () -> RigReader.clip(TEXT, "missing", 1, false));
    }

    @Test
    void holdsTheEndsAndFollowsEachSegmentsMode() {
        BoneClip.Channel x = clipChannels(RigReader.clip(TEXT, "wave", 40, true))[0];
        assertEquals(0.0f, x.at(-3));
        assertEquals(5.0f, x.at(5));
        assertEquals(10.0f, x.at(10));
        assertEquals(10.0f, x.at(15), "a constant key holds until the next key");
        assertEquals(30.0f, x.at(25));
    }

    @Test
    void solvesBezierSegmentsByTheirFrameCurve() {
        BoneClip.Channel z = clipChannels(RigReader.clip(TEXT, "wave", 40, true))[BoneClip.ROTATION + 2];
        // Handles at a third of the frames make the frame curve x(t) = 10 t, so y(t) is the ease-in-out cubic.
        float t = 0.25f;
        float expected = 3 * (1 - t) * t * t + t * t * t;
        assertEquals(0.0f, z.at(0));
        assertEquals(expected, z.at(2.5f), 1.0e-4f);
        assertEquals(0.5f, z.at(5), 1.0e-4f);
        assertEquals(1.0f, z.at(10));
    }

    @Test
    void wrapsLoopingClipsAndHoldsOthersAtTheirEnd() {
        assertEquals(5.0f, RigReader.clip(TEXT, "wave", 40, true).time(45), 1.0e-6f);
        assertEquals(40.0f, RigReader.clip(TEXT, "wave", 40, false).time(45));
        assertEquals(12.0f, RigReader.clip(TEXT, "wave", 40, false).time(12));
    }

    @Test
    void rejectsKeysOutOfOrder() {
        assertThrows(IllegalArgumentException.class,
            () -> RigReader.clip("an a\nao b\nag location 0\nkf 5 0\nkf 2 1\n", "a", 5, false));
    }

    private static BoneClip.Channel[] clipChannels(BoneClip clip) {
        RiggedMesh rig = RigReader.mesh("arm_bone body 0 0 0 1 0 0 0 0 1 0 0 0 0 1 0 0 0 0 1\n");
        return clip.bind(rig)[0];
    }
}
