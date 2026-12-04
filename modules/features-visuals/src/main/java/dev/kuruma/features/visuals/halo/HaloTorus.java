package dev.kuruma.features.visuals.halo;

/**
 * The shaded torus of the torus halo: tables of the angles of a grid of nodes and, for a view and a light,
 * how bright each node is (ADR-0426). The tables are made once for a grid size and kept; the brightness is
 * worked out once per frame and shared by the solid ring and its glow passes, which differ only in the width
 * of the tube. Nothing here allocates once the grid exists.
 */
public final class HaloTorus {

    /** How fine the ring is made and how many glow rings are laid over it. */
    public enum Quality {
        LOW(64, 18, 1),
        MEDIUM(96, 24, 2),
        HIGH(128, 30, 3),
        ULTRA(160, 36, 3);

        private final int major;
        private final int minor;
        private final int glow;

        Quality(int major, int minor, int glow) {
            this.major = major;
            this.minor = minor;
            this.glow = glow;
        }

        /** Nodes round the ring. */
        public int major() {
            return major;
        }

        /** Nodes round the tube. */
        public int minor() {
            return minor;
        }

        /** Glow rings over the solid one. */
        public int glow() {
            return glow;
        }
    }

    /** The tube widths of the glow rings, as a multiple of the solid one, and their opacity. */
    public static final float[] GLOW_WIDTH = {1.55f, 2.35f, 3.25f};
    public static final float[] GLOW_ALPHA = {0.34f, 0.16f, 0.08f};

    private int major;
    private int minor;
    private float[] majorCos = new float[0];
    private float[] majorSin = new float[0];
    private float[] minorCos = new float[0];
    private float[] minorSin = new float[0];
    private float[] light = new float[0];

    /**
     * The grid size to draw at, by the quality and the distance to the ring: a ring tens of blocks away is a
     * few pixels wide, so past 12 blocks it gets about half the nodes and one glow ring, and past 32 a coarse
     * grid and none. {@code out} gets the major nodes, minor nodes and glow rings.
     */
    public static void level(Quality quality, double distance, int[] out) {
        int majorNodes = quality.major();
        int minorNodes = quality.minor();
        int glow = quality.glow();
        if (distance >= 32.0) {
            majorNodes = 32;
            minorNodes = 10;
            glow = 0;
        } else if (distance >= 12.0) {
            majorNodes = Math.max(24, majorNodes * 55 / 100);
            minorNodes = Math.max(10, minorNodes * 55 / 100);
            glow = Math.min(glow, 1);
        }
        out[0] = majorNodes;
        out[1] = minorNodes;
        out[2] = glow;
    }

    /** Makes the tables for a grid of {@code majorNodes} by {@code minorNodes}, unless that is the grid already. */
    public void ensure(int majorNodes, int minorNodes) {
        if (majorNodes == major && minorNodes == minor) {
            return;
        }
        major = majorNodes;
        minor = minorNodes;
        majorCos = new float[majorNodes];
        majorSin = new float[majorNodes];
        minorCos = new float[minorNodes];
        minorSin = new float[minorNodes];
        light = new float[majorNodes * minorNodes];
        for (int i = 0; i < majorNodes; i++) {
            double angle = Math.PI * 2.0 * i / majorNodes;
            majorCos[i] = (float) Math.cos(angle);
            majorSin[i] = (float) Math.sin(angle);
        }
        for (int j = 0; j < minorNodes; j++) {
            double angle = Math.PI * 2.0 * j / minorNodes;
            minorCos[j] = (float) Math.cos(angle);
            minorSin[j] = (float) Math.sin(angle);
        }
    }

    public int major() {
        return major;
    }

    public int minor() {
        return minor;
    }

    /**
     * Works out the brightness of every node for a unit view direction (to the eye) and a unit light direction:
     * a base, the light's share of the surface facing it, a rim where the surface turns edge-on to the eye and
     * a glint where it faces the eye.
     */
    public void shade(float viewX, float viewY, float viewZ, float lightX, float lightY, float lightZ) {
        int node = 0;
        for (int i = 0; i < major; i++) {
            float ca = majorCos[i];
            float sa = majorSin[i];
            for (int j = 0; j < minor; j++, node++) {
                float nx = minorCos[j] * ca;
                float ny = minorSin[j];
                float nz = minorCos[j] * sa;
                float facing = Math.max(0.0f, Math.min(1.0f, nx * viewX + ny * viewY + nz * viewZ));
                float lit = Math.max(0.0f, Math.min(1.0f, (nx * lightX + ny * lightY + nz * lightZ + 1.0f) * 0.5f));
                float rim = (1.0f - facing) * (1.0f - facing);
                float f2 = facing * facing;
                float f4 = f2 * f2;
                float f10 = f4 * f4 * f2;
                light[node] = Math.min(1.0f, 0.22f + 0.68f * lit + rim * 0.30f + f10 * 0.20f);
            }
        }
    }

    /** How bright the node at ({@code i}, {@code j}) is; both wrap round. */
    public float brightness(int i, int j) {
        return light[(i % major) * minor + (j % minor)];
    }

    /** Where the node at ({@code i}, {@code j}) is along X for a ring of {@code ringRadius} and a tube of {@code tube}. */
    public float x(int i, int j, float ringRadius, float tube) {
        return (ringRadius + tube * minorCos[j % minor]) * majorCos[i % major];
    }

    public float y(int j, float tube) {
        return tube * minorSin[j % minor];
    }

    public float z(int i, int j, float ringRadius, float tube) {
        return (ringRadius + tube * minorCos[j % minor]) * majorSin[i % major];
    }
}
