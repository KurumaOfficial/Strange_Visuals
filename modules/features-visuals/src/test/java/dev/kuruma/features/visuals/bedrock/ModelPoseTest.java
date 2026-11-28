package dev.kuruma.features.visuals.bedrock;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.google.gson.JsonParser;
import org.junit.jupiter.api.Test;

/** The animated pose: channel conventions, the per-state clocks and the blend between states. */
final class ModelPoseTest {

    private static final float EPS = 1.0e-5f;

    private static final BedrockGeometry MODEL = BedrockGeometry.read(BedrockGeometryTest.geometry(16, 16, """
        {"name": "wing", "rotation": [0, 0, 10]}"""));

    private static ModelPose pose(String animations) {
        var set = BedrockAnimations.read(JsonParser.parseString("{\"animations\": {" + animations + "}}").getAsJsonObject(),
            MODEL, "test");
        return new ModelPose(MODEL, set);
    }

    @Test
    void channelsAddToTheRestPoseInTheMirroredFrame() {
        var pose = pose("""
            "idle": {"loop": true, "animation_length": 1, "bones": {"wing": {
              "rotation": [10, 20, 30], "position": [1, 2, 3], "scale": [2, 3, 4]}}}""");
        pose.update(WearerMotion.IDLE, 1000L);
        assertEquals((float) Math.toRadians(-10), pose.value(0, 0), EPS);
        assertEquals((float) Math.toRadians(-20), pose.value(0, 1), EPS);
        assertEquals((float) Math.toRadians(10) + (float) Math.toRadians(30), pose.value(0, 2), EPS);
        assertEquals(1.0f, pose.value(0, 3), EPS);
        assertEquals(2.0f, pose.value(0, 4), EPS);
        assertEquals(3.0f, pose.value(0, 5), EPS);
        assertEquals(2.0f, pose.value(0, 6), EPS);
        assertEquals(4.0f, pose.value(0, 8), EPS);
    }

    @Test
    void eachStateKeepsItsClockAndAChangeBlendsOverHalfASecond() {
        var pose = pose("""
            "idle": {"loop": true, "animation_length": 4, "bones": {"wing": {"position": {
              "0": {"vector": [0, 0, 0], "lerp_mode": "linear"}, "4": {"vector": [40, 0, 0], "lerp_mode": "linear"}}}}},
            "walk": {"loop": true, "animation_length": 4, "bones": {"wing": {"position": {"0": [0, 100, 0], "4": [0, 100, 0]}}}}""");
        pose.update(WearerMotion.IDLE, 0L);
        pose.update(WearerMotion.IDLE, 1000L);
        assertEquals(10.0f, pose.value(0, 3), EPS);
        pose.update(WearerMotion.MOVING, 1000L);
        assertEquals(10.0f, pose.value(0, 3), EPS, "the blend starts where the pose was");
        pose.update(WearerMotion.MOVING, 1250L);
        assertEquals(5.0f, pose.value(0, 3), EPS, "smoothstep(0.5) = 0.5 of the way");
        assertEquals(50.0f, pose.value(0, 4), EPS);
        pose.update(WearerMotion.MOVING, 1500L);
        assertEquals(100.0f, pose.value(0, 4), EPS);
        pose.update(WearerMotion.IDLE, 3000L);
        pose.update(WearerMotion.IDLE, 3500L);
        assertEquals(35.0f, pose.value(0, 3), EPS, "idle's clock ran on from its start at 0");
    }

    @Test
    void withoutAnimationsTheModelRests() {
        var pose = new ModelPose(MODEL, BedrockAnimations.NONE);
        pose.update(WearerMotion.MOVING, 5L);
        assertEquals((float) Math.toRadians(10), pose.value(0, 2), EPS);
        assertEquals(1.0f, pose.value(0, 7), EPS);
    }
}
