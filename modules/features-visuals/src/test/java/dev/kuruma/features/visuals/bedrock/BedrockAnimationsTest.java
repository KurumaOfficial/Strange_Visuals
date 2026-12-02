package dev.kuruma.features.visuals.bedrock;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.google.gson.JsonParser;
import dev.kuruma.api.anim.bedrock.KeyChannel;
import dev.kuruma.api.anim.bedrock.KeyEasing;
import org.junit.jupiter.api.Test;

/** Keyframe sampling and the choice of animation, against values worked out by hand. */
final class BedrockAnimationsTest {

    private static final float EPS = 1.0e-5f;

    static final BedrockGeometry BONES = BedrockGeometry.read(BedrockGeometryTest.geometry(16, 16,
        """
        {"name": "a"}, {"name": "b"}"""));

    static BedrockAnimations animations(String body) {
        return BedrockAnimations.read(JsonParser.parseString("{\"format_version\": \"1.8.0\", \"animations\": {" + body + "}}")
            .getAsJsonObject(), BONES, "test");
    }

    static KeyChannel channel(String json) {
        return KeyChannel.read(JsonParser.parseString(json), "test");
    }

    static float[] at(KeyChannel channel, float time) {
        float[] out = new float[3];
        channel.sample(time, out, 0);
        return out;
    }

    @Test
    void plainKeyframesAreSmoothedAndHeldOutsideTheirSpan() {
        var channel = channel("{\"0\": [0, 0, 0], \"1\": [10, 20, 30], \"3\": [10, 20, 30]}");
        // Catmull-Rom with p0 = p1 = 0, p2 = p3 = 10 at t = 0.25: 0.5 * (2.5 + 30 / 16 - 20 / 64) = 2.03125.
        assertArrayEquals(new float[] {2.03125f, 4.0625f, 6.09375f}, at(channel, 0.25f), EPS);
        assertArrayEquals(new float[] {0, 0, 0}, at(channel, -1), EPS);
        // Smoothing runs on past a flat end, as the reference's does: CR(0, 10, 10, 10, 0.5) = 10.625.
        assertArrayEquals(new float[] {10.625f, 21.25f, 31.875f}, at(channel, 2), EPS);
        assertArrayEquals(new float[] {10, 20, 30}, at(channel, 9), EPS);
    }

    @Test
    void linearOnBothEndsIsStraight() {
        var channel = channel("""
            {"0": {"vector": [0, 0, 0], "lerp_mode": "linear"}, "1": {"vector": [10, 20, 30], "lerp_mode": "linear"}}""");
        assertArrayEquals(new float[] {2.5f, 5, 7.5f}, at(channel, 0.25f), EPS);
    }

    @Test
    void catmullRomUsesTheNeighboursOfASegment() {
        var channel = channel("""
            {"0": {"post": [0, 0, 0], "lerp_mode": "catmullrom"}, "1": {"post": [10, 0, 0], "lerp_mode": "catmullrom"},
             "2": {"post": [0, 0, 0], "lerp_mode": "catmullrom"}}""");
        // p0 = p1 = 0 (clamped), p2 = 10, p3 = 0, t = 0.5: 0.5 * (5 + 40 * 0.25 - 30 * 0.125) = 5.625.
        assertEquals(5.625f, at(channel, 0.5f)[0], EPS);
        assertEquals(10.0f, at(channel, 1.0f)[0], EPS);
        assertEquals(5.625f, at(channel, 1.5f)[0], EPS);
    }

    @Test
    void stepHoldsAndEasingShapesTheWayIn() {
        var step = channel("{\"0\": {\"vector\": [1, 1, 1], \"lerp_mode\": \"step\"}, \"1\": [5, 5, 5]}");
        assertArrayEquals(new float[] {1, 1, 1}, at(step, 0.99f), EPS);
        var eased = channel("{\"0\": {\"vector\": [0, 0, 0]}, \"1\": {\"vector\": [10, 10, 10], \"easing\": \"easeInOutQuad\"}}");
        assertEquals(1.25f, at(eased, 0.25f)[0], EPS);
        assertEquals(8.75f, at(eased, 0.75f)[0], EPS);
        assertEquals(KeyEasing.IN_OUT_QUAD, KeyEasing.named("easeInOutQuad", "test"));
        assertEquals(KeyEasing.OUT_BOUNCE, KeyEasing.named("easeOutBounce", "test"));
        assertEquals(KeyEasing.LINEAR, KeyEasing.named("easeSideways", "test"));
        assertEquals(1.0f, KeyEasing.OUT_BOUNCE.apply(1.0f), EPS);
        assertEquals(0.0f, KeyEasing.IN_EXPO.apply(0.0f), EPS);
        assertEquals(0.5f, KeyEasing.IN_OUT_SINE.apply(0.5f), EPS);
    }

    @Test
    void aKeyframeIsReachedWithPreAndLeftWithPost() {
        var channel = channel("""
            {"0": {"vector": [0, 0, 0], "lerp_mode": "linear"},
             "1": {"pre": [10, 10, 10], "post": [20, 20, 20], "lerp_mode": "linear"},
             "2": {"vector": [20, 20, 20], "lerp_mode": "linear"}}""");
        assertEquals(5.0f, at(channel, 0.5f)[0], EPS);
        assertEquals(20.0f, at(channel, 1.5f)[0], EPS);
    }

    @Test
    void constantsNumbersAndExpressions() {
        assertArrayEquals(new float[] {0.45f, 0.45f, 0.45f}, at(channel("0.45"), 3), EPS);
        assertArrayEquals(new float[] {1, 2, 3}, at(channel("[1, 2, 3]"), 3), EPS);
        assertArrayEquals(new float[] {1, 2, 3}, at(channel("[\"1\", \"2\", \"3\"]"), 0), EPS);
        assertNull(channel("{\"0\": [\"math.sin(query.anim_time * 90)\", 0, 0]}"), "expressions are not evaluated");
    }

    @Test
    void clipsKnowTheirStateLengthAndLoop() {
        var set = animations("""
            "animation.pet.walk": {"loop": true, "bones": {"a": {"rotation": {"0": [0, 0, 0], "2": [0, 90, 0]}},
              "ghost": {"rotation": [1, 1, 1]}}},
            "idle": {"loop": "hold_on_last_frame", "animation_length": 4, "bones": {"b": {"scale": 2}}}""");
        var walk = set.clips().get(0);
        assertEquals("moving", walk.state());
        assertTrue(walk.loop());
        assertEquals(2.0f, walk.length(), EPS, "length runs to the last keyframe");
        assertEquals(1, walk.tracks().size(), "a bone the model lacks is dropped");
        assertEquals(0.5f, BedrockAnimations.time(walk, 2.5f), EPS);
        var idle = set.clips().get(1);
        assertFalse(idle.loop());
        assertEquals(4.0f, BedrockAnimations.time(idle, 9.0f), EPS);
        assertEquals(1, idle.tracks().get(0).bone());
    }

    @Test
    void eachMotionPlaysItsStateThenItsFallbackThenIdleThenTheFirst() {
        var set = animations("""
            "animation.x.idle": {}, "walk": {}, "elytra": {}, "elytra.water": {}, "water": {}""");
        assertSame(set.clips().get(1), set.clip(WearerMotion.MOVING));
        assertSame(set.clips().get(3), set.clip(WearerMotion.ELYTRA), "the later of two clips of one state");
        assertSame(set.clips().get(4), set.clip(WearerMotion.SWIMMING), "swimming falls back to water");
        assertSame(set.clips().get(0), set.clip(WearerMotion.AFK));
        var hat = animations("""
            "4leaf_hat": {}, "4leaf_hat.sneak": {}""");
        assertSame(hat.clips().get(0), hat.clip(WearerMotion.IDLE), "no idle: the first clip's state");
        assertSame(hat.clips().get(1), hat.clip(WearerMotion.SNEAK));
        assertNull(BedrockAnimations.NONE.clip(WearerMotion.IDLE));
    }

    @Test
    void animationNamesMapToStates() {
        String[][] cases = {
            {"animation.angel_pet.water_deep", "water_deep"}, {"in_water_surface", "water_surface"},
            {"swimmings.water", "swimming"}, {"flying", "flying"}, {"animation.x.fly", "elytra"},
            {"elytra.sneak", "elytra"}, {"idle.sneak", "sneak"}, {"walking.water", "water"}, {"afk", "afk"},
            {"Moving", "moving"}, {"run", "moving"}, {"gui", "gui"}, {"main", "idle"}, {"Idle", "idle"},
            {"animation.wings.spin", "spin"}, {"anim", "anim"},
        };
        for (String[] pair : cases) {
            assertEquals(pair[1], WearerMotion.stateOf(pair[0]), pair[0]);
        }
    }
}
