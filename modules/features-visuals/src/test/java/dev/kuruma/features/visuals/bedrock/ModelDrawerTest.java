package dev.kuruma.features.visuals.bedrock;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import com.google.gson.JsonParser;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.renderer.texture.OverlayTexture;
import org.junit.jupiter.api.Test;

/** Vertices as drawn: bone hierarchy, pivots, rotations, animated position, texture frame, light. */
final class ModelDrawerTest {

    private static final float EPS = 1.0e-5f;

    /** Writes down each vertex: position, uv, overlay, light, normal. */
    private static final class Vertices implements VertexConsumer {
        final List<float[]> positions = new ArrayList<>();
        final List<float[]> uvs = new ArrayList<>();
        final List<float[]> normals = new ArrayList<>();
        int color;
        int overlay;
        int light;

        @Override
        public VertexConsumer addVertex(float x, float y, float z) {
            positions.add(new float[] {x, y, z});
            return this;
        }

        @Override
        public VertexConsumer setColor(int r, int g, int b, int a) {
            color = a << 24 | r << 16 | g << 8 | b;
            return this;
        }

        @Override
        public VertexConsumer setColor(int argb) {
            color = argb;
            return this;
        }

        @Override
        public VertexConsumer setUv(float u, float v) {
            uvs.add(new float[] {u, v});
            return this;
        }

        @Override
        public VertexConsumer setUv1(int u, int v) {
            overlay = u | v << 16;
            return this;
        }

        @Override
        public VertexConsumer setUv2(int u, int v) {
            light = u | v << 16;
            return this;
        }

        @Override
        public VertexConsumer setNormal(float x, float y, float z) {
            normals.add(new float[] {x, y, z});
            return this;
        }

        @Override
        public VertexConsumer setLineWidth(float width) {
            return this;
        }
    }

    private static Vertices draw(String bones, String animations, WearerMotion motion, float frameV) {
        var model = BedrockGeometry.read(BedrockGeometryTest.geometry(16, 16, bones));
        var set = animations == null ? BedrockAnimations.NONE : BedrockAnimations.read(
            JsonParser.parseString("{\"animations\": {" + animations + "}}").getAsJsonObject(), model, "test");
        var pose = new ModelPose(model, set);
        pose.update(motion, 0L);
        var drawer = new ModelDrawer(model, pose);
        drawer.prepare(0x00F000F0, frameV);
        var out = new Vertices();
        drawer.render(new PoseStack().last(), out);
        return out;
    }

    @Test
    void aChildTurnsAboutItsPivotInsideItsParent() {
        // Parent turned 90 degrees about z at the origin; the child's cube corner (-1/16, 1/16, 0)
        // turns with it to (-1/16, -1/16, 0).
        var out = draw("""
            {"name": "root", "pivot": [0, 0, 0], "rotation": [0, 0, 90]},
            {"name": "leaf", "parent": "root", "pivot": [0, 0, 0],
             "cubes": [{"origin": [0, 0, 0], "size": [1, 1, 1], "uv": {"north": {"uv": [0, 0], "uv_size": [1, 1]}}}]}""",
            null, WearerMotion.IDLE, 0.0f);
        assertEquals(4, out.positions.size());
        assertArrayEquals(new float[] {-0.0625f, -0.0625f, 0.0f}, out.positions.get(0), EPS);
        assertArrayEquals(new float[] {0.0f, 0.0f, -1.0f}, out.normals.get(0), EPS);
        assertEquals(-1, out.color, "white, opaque");
        assertEquals(OverlayTexture.NO_OVERLAY, out.overlay);
        assertEquals(0x00F000F0, out.light);
    }

    @Test
    void theAnimatedPositionMovesTheBoneAndTheFrameShiftsTheTexture() {
        var out = draw("""
            {"name": "b", "pivot": [8, 0, 0],
             "cubes": [{"origin": [0, 0, 0], "size": [1, 1, 1], "uv": {"north": {"uv": [0, 0], "uv_size": [1, 1]}}}]}""",
            """
            "idle": {"loop": true, "animation_length": 1, "bones": {"b": {"position": [16, 0, 0], "scale": [2, 2, 2]}}}""",
            WearerMotion.IDLE, 0.25f);
        // Scaled twice about the pivot (-8/16, 0, 0), then moved by -16/16 on x: corner (-1/16, 1/16, 0)
        // goes to -0.5 + 2 * (-0.0625 + 0.5) - 1 = -0.625 on x and 0.125 on y.
        assertArrayEquals(new float[] {-0.625f, 0.125f, 0.0f}, out.positions.get(0), EPS);
        assertArrayEquals(new float[] {0.0625f, 0.25f}, out.uvs.get(0), EPS);
    }

    @Test
    void aHiddenBoneHidesItsChildren() {
        var out = draw("""
            {"name": "root", "neverRender": true},
            {"name": "leaf", "parent": "root",
             "cubes": [{"origin": [0, 0, 0], "size": [1, 1, 1], "uv": [0, 0]}]}""", null, WearerMotion.IDLE, 0.0f);
        assertEquals(0, out.positions.size());
    }
}
