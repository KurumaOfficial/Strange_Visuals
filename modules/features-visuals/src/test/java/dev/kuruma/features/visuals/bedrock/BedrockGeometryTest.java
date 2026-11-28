package dev.kuruma.features.visuals.bedrock;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import org.junit.jupiter.api.Test;

/**
 * Vertices, UVs and normals of read cubes against values worked out by hand from the Bedrock
 * format and the mirrored frame (x → −x) the cosmetics draw in.
 */
final class BedrockGeometryTest {

    private static final float EPS = 1.0e-6f;

    static JsonObject geometry(int width, int height, String bones) {
        return JsonParser.parseString("""
            {"format_version": "1.12.0", "minecraft:geometry": [{"description":
              {"identifier": "geometry.test", "texture_width": %d, "texture_height": %d}, "bones": [%s]}]}
            """.formatted(width, height, bones)).getAsJsonObject();
    }

    /** Vertex {@code k} of quad {@code q}: x, y, z, u, v, nx, ny, nz. */
    static float[] vertex(float[] quads, int q, int k) {
        float[] out = new float[BedrockGeometry.VERTEX];
        System.arraycopy(quads, q * BedrockGeometry.QUAD + k * BedrockGeometry.VERTEX, out, 0, out.length);
        return out;
    }

    @Test
    void perFaceUvPlacesEachCornerAndRotatesTheUv() {
        var model = BedrockGeometry.read(geometry(64, 32, """
            {"name": "b", "pivot": [0, 0, 0], "cubes": [{"origin": [1, 2, 3], "size": [4, 5, 6], "uv": {
              "north": {"uv": [8, 4], "uv_size": [4, 5]},
              "up": {"uv": [0, 0], "uv_size": [4, 6], "uv_rotation": 90}}}]}
            """));
        float[] quads = model.bones().get(0).quads();
        assertEquals(2 * BedrockGeometry.QUAD, quads.length, "only the faces the UV lists");
        float x0 = -0.3125f;
        float x1 = -0.0625f;
        float y0 = 0.125f;
        float y1 = 0.4375f;
        float z0 = 0.1875f;
        float z1 = 0.5625f;
        // North: corners (x0 y1 z0) (x1 y1 z0) (x1 y0 z0) (x0 y0 z0); u from right to left, v top to bottom.
        assertArrayEquals(new float[] {x0, y1, z0, 0.1875f, 0.125f, 0, 0, -1}, vertex(quads, 0, 0), EPS);
        assertArrayEquals(new float[] {x1, y1, z0, 0.125f, 0.125f, 0, 0, -1}, vertex(quads, 0, 1), EPS);
        assertArrayEquals(new float[] {x1, y0, z0, 0.125f, 0.28125f, 0, 0, -1}, vertex(quads, 0, 2), EPS);
        assertArrayEquals(new float[] {x0, y0, z0, 0.1875f, 0.28125f, 0, 0, -1}, vertex(quads, 0, 3), EPS);
        // Up, turned 90 degrees: every corner takes the UV of the next one.
        assertArrayEquals(new float[] {x0, y1, z1, 0.0f, 0.0f, 0, 1, 0}, vertex(quads, 1, 0), EPS);
        assertArrayEquals(new float[] {x1, y1, z1, 0.0f, 0.1875f, 0, 1, 0}, vertex(quads, 1, 1), EPS);
        assertArrayEquals(new float[] {x1, y1, z0, 0.0625f, 0.1875f, 0, 1, 0}, vertex(quads, 1, 2), EPS);
        assertArrayEquals(new float[] {x0, y1, z0, 0.0625f, 0.0f, 0, 1, 0}, vertex(quads, 1, 3), EPS);
    }

    @Test
    void uvRotationsOfAHalfAndThreeQuarterTurn() {
        var model = BedrockGeometry.read(geometry(16, 16, """
            {"name": "b", "cubes": [{"origin": [0, 0, 0], "size": [1, 1, 1], "uv": {
              "south": {"uv": [0, 0], "uv_size": [16, 16], "uv_rotation": 180},
              "east": {"uv": [0, 0], "uv_size": [16, 16], "uv_rotation": 270}}}]}
            """));
        float[] quads = model.bones().get(0).quads();
        // East comes first (file face order west, east, north, south, up, down). Unturned the corners
        // take (1,0) (0,0) (0,1) (1,1); a turn of n quarters gives corner k the UV of corner k + n.
        assertArrayEquals(new float[] {1, 1}, uv(quads, 0, 0), EPS);
        assertArrayEquals(new float[] {1, 0}, uv(quads, 0, 1), EPS);
        assertArrayEquals(new float[] {0, 0}, uv(quads, 0, 2), EPS);
        assertArrayEquals(new float[] {0, 1}, uv(quads, 0, 3), EPS);
        assertArrayEquals(new float[] {0, 1}, uv(quads, 1, 0), EPS);
        assertArrayEquals(new float[] {1, 1}, uv(quads, 1, 1), EPS);
        assertArrayEquals(new float[] {1, 0}, uv(quads, 1, 2), EPS);
        assertArrayEquals(new float[] {0, 0}, uv(quads, 1, 3), EPS);
    }

    private static float[] uv(float[] quads, int q, int k) {
        float[] v = vertex(quads, q, k);
        return new float[] {v[3], v[4]};
    }

    @Test
    void boxUvLaysTheSixRectanglesOutAroundTheOrigin() {
        var model = BedrockGeometry.read(geometry(32, 32, """
            {"name": "b", "cubes": [{"origin": [0, 0, 0], "size": [2, 3, 4], "uv": [0, 0]}]}
            """));
        float[] quads = model.bones().get(0).quads();
        assertEquals(6 * BedrockGeometry.QUAD, quads.length);
        // w 2, h 3, d 4. Each face: first corner's u is the rectangle's right edge, second corner's the left.
        float[][] rectangles = {
            {6, 4, 10, 7},  // west: (u + d + w, v + d), d by h
            {0, 4, 4, 7},   // east: (u, v + d)
            {4, 4, 6, 7},   // north: (u + d, v + d), w by h
            {10, 4, 12, 7}, // south: (u + d + w + d, v + d)
            {4, 0, 6, 4},   // up: (u + d, v), w by d
            {6, 4, 8, 0},   // down: (u + d + w, v + d), w by -d
        };
        for (int face = 0; face < 6; face++) {
            float[] r = rectangles[face];
            assertEquals(r[2] / 32, vertex(quads, face, 0)[3], EPS, "face " + face + " right");
            assertEquals(r[1] / 32, vertex(quads, face, 0)[4], EPS, "face " + face + " top");
            assertEquals(r[0] / 32, vertex(quads, face, 2)[3], EPS, "face " + face + " left");
            assertEquals(r[3] / 32, vertex(quads, face, 2)[4], EPS, "face " + face + " bottom");
        }
    }

    @Test
    void mirroredBoxUvSwapsEastAndWestAndFlipsEveryFace() {
        var model = BedrockGeometry.read(geometry(32, 32, """
            {"name": "b", "mirror": true, "cubes": [{"origin": [0, 0, 0], "size": [2, 3, 4], "uv": [0, 0]}]}
            """));
        float[] quads = model.bones().get(0).quads();
        float[] west = vertex(quads, 0, 0);
        assertEquals(0.0f, west[3], EPS, "the west side shows the east rectangle, from its left edge");
        assertEquals(4.0f / 32, vertex(quads, 0, 1)[3], EPS);
        assertEquals(-1.0f, west[5], EPS, "normals stay geometric");
        assertEquals(10.0f / 32, vertex(quads, 1, 1)[3], EPS, "east shows the west rectangle, flipped");
        assertEquals(4.0f / 32, vertex(quads, 2, 0)[3], EPS, "north flipped");
        assertEquals(6.0f / 32, vertex(quads, 2, 1)[3], EPS);
    }

    @Test
    void inflateGrowsTheCubeAndComesFromTheBoneWhenTheCubeHasNone() {
        var model = BedrockGeometry.read(geometry(16, 16, """
            {"name": "own", "cubes": [{"origin": [0, 0, 0], "size": [2, 2, 2], "inflate": 0.5, "uv": [0, 0]}]},
            {"name": "inherited", "inflate": 1, "cubes": [{"origin": [0, 0, 0], "size": [2, 2, 2], "uv": [0, 0]}]}
            """));
        float[] own = vertex(model.bones().get(0).quads(), 0, 2);
        assertArrayEquals(new float[] {-0.15625f, -0.03125f, -0.03125f}, new float[] {own[0], own[1], own[2]}, EPS);
        float[] east = vertex(model.bones().get(0).quads(), 1, 0);
        assertEquals(0.03125f, east[0], EPS);
        float[] inherited = vertex(model.bones().get(1).quads(), 0, 2);
        assertEquals(-0.1875f, inherited[0], EPS);
    }

    @Test
    void aFlatCubeIsWidenedToASliverAndItsSideNormalsPointThePositiveWay() {
        var model = BedrockGeometry.read(geometry(16, 16, """
            {"name": "b", "cubes": [{"origin": [0, 0, 0], "size": [2, 2, 0], "uv": {
              "north": {"uv": [0, 0], "uv_size": [2, 2]},
              "west": {"uv": [0, 0], "uv_size": [2, 2]},
              "down": {"uv": [0, 0], "uv_size": [2, 2]},
              "up": {"uv": [0, 0], "uv_size": [2, 0]}}}]}
            """));
        float[] quads = model.bones().get(0).quads();
        assertEquals(3 * BedrockGeometry.QUAD, quads.length, "a face with no UV area is left out");
        float[] west = vertex(quads, 0, 0);
        assertEquals(1.0f, west[5], EPS, "x normal of a cube flat in z is not negative");
        assertEquals(0.001f, west[2], EPS, "z widened to the middle plus 0.001");
        assertEquals(-0.001f, vertex(quads, 0, 2)[2], EPS);
        assertEquals(-1.0f, vertex(quads, 1, 0)[7], EPS, "z normal of a cube flat in z keeps its sign");
        assertEquals(1.0f, vertex(quads, 2, 0)[6], EPS, "y normal of a cube flat in z is not negative");
    }

    @Test
    void aCubeRotationIsAppliedAboutItsPivotToPositionsAndNormals() {
        var model = BedrockGeometry.read(geometry(16, 16, """
            {"name": "b", "cubes": [{"origin": [0, 0, 0], "size": [1, 1, 1], "pivot": [0, 0, 0], "rotation": [0, 90, 0],
              "uv": {"north": {"uv": [0, 0], "uv_size": [1, 1]}}},
             {"origin": [0, 0, 0], "size": [1, 1, 1], "pivot": [1, 0, 0], "rotation": [0, 0, 90],
              "uv": {"north": {"uv": [0, 0], "uv_size": [1, 1]}}}]}
            """));
        float[] quads = model.bones().get(0).quads();
        // Yaw -90 degrees in the mirrored frame maps (x, y, z) to (-z, y, x): corner (-1/16, 1/16, 0).
        assertArrayEquals(new float[] {0.0f, 0.0625f, -0.0625f, 0.0625f, 0, 1, 0, 0}, vertex(quads, 0, 0), EPS);
        // Roll 90 about (-1/16, 0, 0) maps (x, y) to (-y, x) about the pivot: corner (-1/16, 1/16, 0) -> (-2/16, 0, 0).
        float[] rolled = vertex(quads, 1, 0);
        assertArrayEquals(new float[] {-0.125f, 0.0f, 0.0f}, new float[] {rolled[0], rolled[1], rolled[2]}, EPS);
        assertArrayEquals(new float[] {0.0f, 0.0f, -1.0f}, new float[] {rolled[5], rolled[6], rolled[7]}, EPS);
    }

    @Test
    void bonesComeParentFirstWithMirroredPivotsAndRotations() {
        var model = BedrockGeometry.read(geometry(16, 16, """
            {"name": "child", "parent": "root", "pivot": [1, 2, 3], "rotation": [10, 20, 30]},
            {"name": "root", "pivot": [0, 24, 0], "neverRender": true},
            {"name": "orphan", "parent": "missing"}
            """));
        assertEquals("root", model.bones().get(0).name());
        assertEquals("child", model.bones().get(1).name());
        assertEquals("orphan", model.bones().get(2).name());
        assertArrayEquals(new int[] {0, 2}, model.roots());
        assertArrayEquals(new int[] {1}, model.bones().get(0).children());
        assertEquals(1, model.bone("child"));
        assertEquals(-1, model.bone("nobody"));
        var child = model.bones().get(1);
        assertArrayEquals(new float[] {-1, 2, 3}, new float[] {child.pivotX(), child.pivotY(), child.pivotZ()}, EPS);
        assertArrayEquals(new float[] {(float) Math.toRadians(-10), (float) Math.toRadians(-20), (float) Math.toRadians(30)},
            new float[] {child.pitch(), child.yaw(), child.roll()}, EPS);
        assertEquals(true, model.bones().get(0).hidden());
    }

    @Test
    void readsTheOlderFormatAndRejectsWhatItCannotDraw() {
        var legacy = JsonParser.parseString("""
            {"format_version": "1.10.0", "geometry.old": {"texturewidth": 16, "textureheight": 16,
              "bones": [{"name": "b", "cubes": [{"origin": [0, 0, 0], "size": [1, 1, 1], "uv": [4, 0]}]}]}}
            """).getAsJsonObject();
        float[] quads = BedrockGeometry.read(legacy).bones().get(0).quads();
        assertEquals(6 * BedrockGeometry.QUAD, quads.length);
        assertEquals(7.0f / 16, vertex(quads, 0, 0)[3], EPS, "west: right edge at u + d + w + d, over the width of 16");
        assertThrows(IllegalArgumentException.class, () -> BedrockGeometry.read(geometry(16, 16, """
            {"name": "same"}, {"name": "same"}""")));
        assertThrows(IllegalArgumentException.class, () -> BedrockGeometry.read(geometry(16, 16, """
            {"name": "a", "parent": "b"}, {"name": "b", "parent": "a"}""")));
        assertThrows(IllegalArgumentException.class, () -> BedrockGeometry.read(new JsonObject()));
    }
}
