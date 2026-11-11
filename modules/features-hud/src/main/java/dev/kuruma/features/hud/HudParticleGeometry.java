package dev.kuruma.features.hud;

/**
 * Shared wireframe geometry for the TargetHud and Trinket cube/pyramid particles.
 *
 * <p>Soup projects the same eight cube corners and four pyramid vertices for both features. Keeping
 * the vertices, edge lists and projection in one place makes the two HUDs stay identical and lets
 * callers reuse their projection buffers instead of allocating every frame.</p>
 */
public final class HudParticleGeometry {
    /** Cube edge pairs indexing the eight projected corners. */
    public static final int[][] CUBE_EDGES = {
        {0, 1}, {1, 2}, {2, 3}, {3, 0},
        {4, 5}, {5, 6}, {6, 7}, {7, 4},
        {0, 4}, {1, 5}, {2, 6}, {3, 7}
    };

    /** Pyramid edge pairs indexing the four projected vertices. */
    public static final int[][] PYRAMID_EDGES = {
        {0, 1}, {1, 2}, {2, 0}, {3, 0}, {3, 1}, {3, 2}
    };

    /** Soup's HUD wireframe line width in GUI pixels. */
    public static final float LINE_THICKNESS = 0.5f;

    /** Number of floats written by {@link #projectCube}. */
    public static final int CUBE_PROJECTION_LENGTH = 16;

    /** Number of floats written by {@link #projectPyramid}. */
    public static final int PYRAMID_PROJECTION_LENGTH = 8;

    private static final float[] CUBE_CORNERS = {
        -0.5f, -0.5f, -0.5f,
        0.5f, -0.5f, -0.5f,
        0.5f, 0.5f, -0.5f,
        -0.5f, 0.5f, -0.5f,
        -0.5f, -0.5f, 0.5f,
        0.5f, -0.5f, 0.5f,
        0.5f, 0.5f, 0.5f,
        -0.5f, 0.5f, 0.5f
    };

    private static final float[] PYRAMID_VERTICES = buildPyramidVertices();

    private HudParticleGeometry() {
    }

    /**
     * Projects the cube corners into 2D HUD space.
     *
     * @param size            edge length in GUI pixels
     * @param rotationDegrees rotation around the projected Y axis
     * @param out             destination with at least {@value #CUBE_PROJECTION_LENGTH} floats
     * @return {@code out}
     */
    public static float[] projectCube(float size, float rotationDegrees, float[] out) {
        requireCapacity(out, CUBE_PROJECTION_LENGTH, "cube");
        float yaw = (float) Math.toRadians(rotationDegrees);
        float pitch = (float) Math.toRadians(rotationDegrees * 0.7f);
        float cosYaw = (float) Math.cos(yaw);
        float sinYaw = (float) Math.sin(yaw);
        float cosPitch = (float) Math.cos(pitch);
        float sinPitch = (float) Math.sin(pitch);
        for (int index = 0; index < 8; index++) {
            float x = CUBE_CORNERS[index * 3];
            float y = CUBE_CORNERS[index * 3 + 1];
            float z = CUBE_CORNERS[index * 3 + 2];
            float rotatedX = x * cosYaw + z * sinYaw;
            float rotatedZ = -x * sinYaw + z * cosYaw;
            float rotatedY = y * cosPitch - rotatedZ * sinPitch;
            out[index * 2] = rotatedX * size;
            out[index * 2 + 1] = rotatedY * size;
        }
        return out;
    }

    /**
     * Projects the pyramid vertices into 2D HUD space.
     *
     * @param size            base scale in GUI pixels
     * @param rotationDegrees rotation around the projected Y axis
     * @param out             destination with at least {@value #PYRAMID_PROJECTION_LENGTH} floats
     * @return {@code out}
     */
    public static float[] projectPyramid(float size, float rotationDegrees, float[] out) {
        requireCapacity(out, PYRAMID_PROJECTION_LENGTH, "pyramid");
        float yaw = (float) Math.toRadians(rotationDegrees);
        float pitch = (float) Math.toRadians(rotationDegrees * 0.7f);
        float cosYaw = (float) Math.cos(yaw);
        float sinYaw = (float) Math.sin(yaw);
        float cosPitch = (float) Math.cos(pitch);
        float sinPitch = (float) Math.sin(pitch);
        for (int index = 0; index < 4; index++) {
            float x = PYRAMID_VERTICES[index * 3] * size;
            float y = PYRAMID_VERTICES[index * 3 + 1] * size;
            float z = PYRAMID_VERTICES[index * 3 + 2] * size;
            float rotatedX = x * cosYaw + z * sinYaw;
            float rotatedZ = -x * sinYaw + z * cosYaw;
            float rotatedY = y * cosPitch - rotatedZ * sinPitch;
            out[index * 2] = rotatedX;
            out[index * 2 + 1] = rotatedY;
        }
        return out;
    }

    private static float[] buildPyramidVertices() {
        float sqrt3 = (float) Math.sqrt(3.0);
        float sqrt6 = (float) Math.sqrt(6.0);
        return new float[]{
            0.0f, 0.0f, sqrt6 / 4.0f,
            -0.5f, -sqrt3 / 6.0f, -sqrt6 / 12.0f,
            0.5f, -sqrt3 / 6.0f, -sqrt6 / 12.0f,
            0.0f, sqrt3 / 3.0f, -sqrt6 / 12.0f
        };
    }

    private static void requireCapacity(float[] out, int required, String shape) {
        if (out.length < required) {
            throw new IllegalArgumentException(
                shape + " projection needs " + required + " floats, got " + out.length
            );
        }
    }
}
