package dev.kuruma.render.weather;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/**
 * Footprints in lying snow (ADR-0407): the two maps the weather scene shader reads, kept on the CPU with no game classes.
 *
 * <p>{@code Tracks} is one float per pixel of the model (a sixteenth of a block) over a window of 64 x 64 blocks that moves with
 * the camera and is addressed by {@code texel & 1023}, a torus. A float's size is the moment, on the snowfall clock, until which
 * the print lasts; its sign tells the shader what it is: positive a pit, negative the ridge of snow pushed up round it. The
 * shader fills a print over {@link #FILL} clock seconds before that moment, so a print keeps its depth for the first
 * {@link #LIFE} - {@link #FILL} seconds of snowfall, then fills. {@code TrackCoarse} is one float per block, the latest moment
 * any print in or beside the block lasts: it lets the shader skip the ground that has none. The shader reads floats as the four
 * bytes of an {@code RGBA8} texel, least significant first, which is how the buffers here are laid out.
 *
 * <p>The snowfall clock moves only while it snows, in proportion to how hard: a blizzard fills prints sooner than a flurry, and
 * a still night keeps them. Nothing here allocates after construction; the buffers are made once. The pit and the ridge are the
 * client's own shape (the reference's native code is not in its snapshot): a foot is an ellipse along the way walked, two of
 * them alternate to each side of the path, the pit is the ellipse and the ridge a ring round it. Render thread only.
 */
final class SnowTracks {

    /** Pixels of the model in a block: the shader's {@code TRACK_RES}. */
    static final int PER_BLOCK = 16;
    /** Blocks across the window: the shader's {@code TRACK_BLOCKS}. */
    static final int BLOCKS = 64;
    /** Texels across the fine map: the shader's {@code TRACK_SIZE}. */
    static final int SIZE = PER_BLOCK * BLOCKS;
    /** The fine map is uploaded in squares of this many texels. */
    static final int TILE = 64;
    static final int TILES = SIZE / TILE;
    /** The window moves in steps of this many blocks, so that it always reaches at least 30 blocks all round the camera. */
    static final int STEP = 4;
    /** How long a print lasts, in seconds of full snowfall. */
    static final float LIFE = 150.0f;
    /** Over how many seconds before that a print fills in: the shader's {@code TrackFill}. */
    static final float FILL = 60.0f;
    /** Walkers followed at once. */
    static final int SLOTS = 32;
    private static final double JUMP = 6.0;
    private static final float RING = 2.4f;

    private final ByteBuffer fine = ByteBuffer.allocate(SIZE * SIZE * 4).order(ByteOrder.LITTLE_ENDIAN);
    private final ByteBuffer coarse = ByteBuffer.allocate(BLOCKS * BLOCKS * 4).order(ByteOrder.LITTLE_ENDIAN);
    private final boolean[] dirtyTiles = new boolean[TILES * TILES];
    private boolean dirtyCoarse;
    private int dirtyCount;
    private boolean placed;
    private int originX;
    private int originZ;
    private float clock;
    private float liveUntil = -1.0f;
    private int prints;

    private final int[] ids = new int[SLOTS];
    private final double[] lastX = new double[SLOTS];
    private final double[] lastZ = new double[SLOTS];
    private final double[] carry = new double[SLOTS];
    private final int[] side = new int[SLOTS];
    private final int[] seen = new int[SLOTS];
    private int used;
    private int pass;

    /** The window's corner, in blocks. */
    int originBlockX() {
        return originX;
    }

    int originBlockZ() {
        return originZ;
    }

    /** The window's corner in texels: the shader's {@code TrackMin}. */
    int minTexelX() {
        return originX * PER_BLOCK;
    }

    int minTexelZ() {
        return originZ * PER_BLOCK;
    }

    /** The snowfall clock, in seconds: the shader's {@code TrackClock}. */
    float clock() {
        return clock;
    }

    /** Whether any print still shows, so that the shader has anything to read. */
    boolean live() {
        return placed && liveUntil > clock;
    }

    /** How many prints have been made since the last reset. */
    int prints() {
        return prints;
    }

    /** Moves the snowfall clock on by {@code seconds} at {@code snow} strength, 0 to 1. */
    void advance(float seconds, float snow) {
        if (snow > 0.0f) {
            clock += seconds * Math.min(snow, 1.0f);
        }
    }

    /** Forgets everything; the buffers are zeroed, the next {@link #moveTo} places the window again. */
    void reset() {
        java.util.Arrays.fill(fine.array(), (byte) 0);
        java.util.Arrays.fill(coarse.array(), (byte) 0);
        placed = false;
        liveUntil = -1.0f;
        clock = 0.0f;
        prints = 0;
        used = 0;
        dirtyCount = 0;
        java.util.Arrays.fill(dirtyTiles, false);
        dirtyCoarse = false;
    }

    /** Marks every tile and the coarse map as changed, for the first upload of a new texture. */
    void markAllDirty() {
        java.util.Arrays.fill(dirtyTiles, true);
        dirtyCount = dirtyTiles.length;
        dirtyCoarse = true;
    }

    /** Moves the window so that it is centred on the camera's block, in steps; the blocks that enter it are cleared. */
    void moveTo(int cameraBlockX, int cameraBlockZ) {
        int wantX = Math.floorDiv(cameraBlockX - BLOCKS / 2 + STEP / 2, STEP) * STEP;
        int wantZ = Math.floorDiv(cameraBlockZ - BLOCKS / 2 + STEP / 2, STEP) * STEP;
        if (!placed) {
            originX = wantX;
            originZ = wantZ;
            placed = true;
            return;
        }
        if (wantX != originX) {
            clearEntering(originX, wantX, true);
            originX = wantX;
        }
        if (wantZ != originZ) {
            clearEntering(originZ, wantZ, false);
            originZ = wantZ;
        }
    }

    /** Clears the block rows or columns that the window takes in when its corner goes from {@code from} to {@code to}. */
    private void clearEntering(int from, int to, boolean columns) {
        int shift = to - from;
        if (Math.abs(shift) >= BLOCKS) {
            java.util.Arrays.fill(fine.array(), (byte) 0);
            java.util.Arrays.fill(coarse.array(), (byte) 0);
            markAllDirty();
            return;
        }
        int first = shift > 0 ? from + BLOCKS : to;
        int count = Math.abs(shift);
        for (int i = 0; i < count; i++) {
            int block = (first + i) & (BLOCKS - 1);
            if (columns) {
                for (int z = 0; z < SIZE; z++) {
                    int at = (z * SIZE + block * PER_BLOCK) * 4;
                    java.util.Arrays.fill(fine.array(), at, at + PER_BLOCK * 4, (byte) 0);
                }
                for (int z = 0; z < BLOCKS; z++) {
                    coarse.putInt((z * BLOCKS + block) * 4, 0);
                }
                for (int tz = 0; tz < TILES; tz++) {
                    markTile(block * PER_BLOCK / TILE, tz);
                }
            } else {
                int at = block * PER_BLOCK * SIZE * 4;
                java.util.Arrays.fill(fine.array(), at, at + PER_BLOCK * SIZE * 4, (byte) 0);
                java.util.Arrays.fill(coarse.array(), block * BLOCKS * 4, (block + 1) * BLOCKS * 4, (byte) 0);
                for (int tx = 0; tx < TILES; tx++) {
                    markTile(tx, block * PER_BLOCK / TILE);
                }
            }
            dirtyCoarse = true;
        }
    }

    private void markTile(int tx, int tz) {
        int t = tz * TILES + tx;
        if (!dirtyTiles[t]) {
            dirtyTiles[t] = true;
            dirtyCount++;
        }
    }

    // ---------------------------------------------------------------- walkers

    /** Starts a pass over the walkers: those not seen in this and the one before are forgotten by {@link #endPass}. */
    void beginPass() {
        pass++;
    }

    /** Drops the walkers that were not seen for two passes. */
    void endPass() {
        for (int i = used - 1; i >= 0; i--) {
            if (pass - seen[i] > 1) {
                used--;
                ids[i] = ids[used];
                lastX[i] = lastX[used];
                lastZ[i] = lastZ[used];
                carry[i] = carry[used];
                side[i] = side[used];
                seen[i] = seen[used];
            }
        }
    }

    /** How many walkers are followed. */
    int walkers() {
        return used;
    }

    /**
     * One look at a walker.
     *
     * @param id the entity's id
     * @param x where its feet are, in blocks
     * @param z where its feet are, in blocks
     * @param width the entity's width in blocks (a player's 0.6)
     * @param pressing whether its feet are on lying snow now: on the ground, on the top of a snow-covered column
     */
    void walker(int id, double x, double z, double width, boolean pressing) {
        int slot = -1;
        for (int i = 0; i < used; i++) {
            if (ids[i] == id) {
                slot = i;
                break;
            }
        }
        if (slot < 0) {
            if (used == SLOTS) {
                return;
            }
            slot = used++;
            ids[slot] = id;
            lastX[slot] = x;
            lastZ[slot] = z;
            carry[slot] = 0.0;
            side[slot] = (id & 1) == 0 ? 1 : -1;
            seen[slot] = pass;
            return;
        }
        seen[slot] = pass;
        double dx = x - lastX[slot];
        double dz = z - lastZ[slot];
        double length = Math.sqrt(dx * dx + dz * dz);
        lastX[slot] = x;
        lastZ[slot] = z;
        if (length < 1.0e-4) {
            return;
        }
        if (length > JUMP || !pressing) {
            // A jump of place, or the feet are in the air or off the snow: no prints, and the next stride starts afresh.
            if (length > JUMP) {
                carry[slot] = 0.0;
            }
            return;
        }
        double stride = stride(width);
        double ux = dx / length;
        double uz = dz / length;
        double cursor = stride - carry[slot];
        double startX = x - dx;
        double startZ = z - dz;
        while (cursor <= length) {
            double lateral = width * 0.2 * side[slot];
            print(startX + ux * cursor - uz * lateral, startZ + uz * cursor + ux * lateral, ux, uz, width);
            side[slot] = -side[slot];
            cursor += stride;
        }
        carry[slot] = length - (cursor - stride);
    }

    /** The distance walked between one print and the next (the other foot's). */
    static double stride(double width) {
        return Math.max(0.45, width * 1.15);
    }

    /** The foot's length along the way, in blocks. */
    static double footLength(double width) {
        return Math.min(0.45, Math.max(0.14, width * 0.5));
    }

    /** The foot's width across the way, in blocks. */
    static double footWidth(double width) {
        return footLength(width) * 0.5;
    }

    // ---------------------------------------------------------------- prints

    /**
     * One print: a pit shaped as an ellipse with its long side along (ux, uz), the ridge of pushed snow a ring round it. A
     * texel already holding a live pit keeps it where the ridge would go.
     */
    private void print(double footX, double footZ, double ux, double uz, double width) {
        double halfLong = Math.max(1.2, footLength(width) * PER_BLOCK * 0.5);
        double halfAcross = Math.max(0.9, footWidth(width) * PER_BLOCK * 0.5);
        double centreX = footX * PER_BLOCK;
        double centreZ = footZ * PER_BLOCK;
        double reach = Math.max(halfLong, halfAcross) * Math.sqrt(RING) + 1.0;
        int minX = (int) Math.floor(centreX - reach);
        int maxX = (int) Math.floor(centreX + reach);
        int minZ = (int) Math.floor(centreZ - reach);
        int maxZ = (int) Math.floor(centreZ + reach);
        float until = clock + LIFE;
        int windowX = minTexelX();
        int windowZ = minTexelZ();
        boolean any = false;
        for (int tz = minZ; tz <= maxZ; tz++) {
            int rz = tz - windowZ;
            if (rz < 0 || rz >= SIZE) {
                continue;
            }
            for (int tx = minX; tx <= maxX; tx++) {
                int rx = tx - windowX;
                if (rx < 0 || rx >= SIZE) {
                    continue;
                }
                double px = tx + 0.5 - centreX;
                double pz = tz + 0.5 - centreZ;
                double u = (px * ux + pz * uz) / halfLong;
                double v = (-px * uz + pz * ux) / halfAcross;
                double e = u * u + v * v;
                if (e > RING) {
                    continue;
                }
                int at = ((tz & (SIZE - 1)) * SIZE + (tx & (SIZE - 1))) * 4;
                if (e <= 1.0) {
                    fine.putFloat(at, until);
                } else if (!(fine.getFloat(at) > clock)) {
                    fine.putFloat(at, -until);
                }
                any = true;
            }
        }
        if (!any) {
            return;
        }
        prints++;
        liveUntil = Math.max(liveUntil, until);
        // Every block the print or its ridge reaches into, and the ones next to them: the ray of the shader walks over edges.
        int blockMinX = Math.floorDiv(minX, PER_BLOCK) - 1;
        int blockMaxX = Math.floorDiv(maxX, PER_BLOCK) + 1;
        int blockMinZ = Math.floorDiv(minZ, PER_BLOCK) - 1;
        int blockMaxZ = Math.floorDiv(maxZ, PER_BLOCK) + 1;
        for (int bz = blockMinZ; bz <= blockMaxZ; bz++) {
            int rz = bz - originZ;
            if (rz < 0 || rz >= BLOCKS) {
                continue;
            }
            for (int bx = blockMinX; bx <= blockMaxX; bx++) {
                int rx = bx - originX;
                if (rx < 0 || rx >= BLOCKS) {
                    continue;
                }
                int at = ((bz & (BLOCKS - 1)) * BLOCKS + (bx & (BLOCKS - 1))) * 4;
                if (coarse.getFloat(at) < until) {
                    coarse.putFloat(at, until);
                }
            }
        }
        dirtyCoarse = true;
        for (int tz = Math.floorDiv(minZ, TILE); tz <= Math.floorDiv(maxZ, TILE); tz++) {
            for (int tx = Math.floorDiv(minX, TILE); tx <= Math.floorDiv(maxX, TILE); tx++) {
                markTile(tx & (TILES - 1), tz & (TILES - 1));
            }
        }
    }

    // ---------------------------------------------------------------- reading, for the shader and the tests

    /** The float at a world texel of the fine map, or 0 outside the window. */
    float fineAt(int texelX, int texelZ) {
        int rx = texelX - minTexelX();
        int rz = texelZ - minTexelZ();
        if (rx < 0 || rz < 0 || rx >= SIZE || rz >= SIZE) {
            return 0.0f;
        }
        return fine.getFloat(((texelZ & (SIZE - 1)) * SIZE + (texelX & (SIZE - 1))) * 4);
    }

    /** The float at a world block of the coarse map, or 0 outside the window. */
    float coarseAt(int blockX, int blockZ) {
        int rx = blockX - originX;
        int rz = blockZ - originZ;
        if (rx < 0 || rz < 0 || rx >= BLOCKS || rz >= BLOCKS) {
            return 0.0f;
        }
        return coarse.getFloat(((blockZ & (BLOCKS - 1)) * BLOCKS + (blockX & (BLOCKS - 1))) * 4);
    }

    /** How the shader reads a float of the fine map: the depth of the print there, -1 (a pit to the ground) to 1 (a ridge). */
    float shown(int texelX, int texelZ) {
        float v = fineAt(texelX, texelZ);
        float k = Math.max(0.0f, Math.min(1.0f, (Math.abs(v) - clock) / FILL));
        return v > 0.0f ? -k : k;
    }

    int dirtyTiles() {
        return dirtyCount;
    }

    boolean coarseDirty() {
        return dirtyCoarse;
    }

    /**
     * Copies a dirty tile's rows into {@code to} (TILE rows of TILE texels, contiguous, from its position) and clears the mark.
     *
     * @return the tile's index {@code tz * TILES + tx}, or -1 when none is dirty from {@code from} on
     */
    int nextDirty(int from, ByteBuffer to) {
        for (int t = from; t < dirtyTiles.length; t++) {
            if (dirtyTiles[t]) {
                dirtyTiles[t] = false;
                dirtyCount--;
                int tx = t % TILES;
                int tz = t / TILES;
                for (int row = 0; row < TILE; row++) {
                    int src = ((tz * TILE + row) * SIZE + tx * TILE) * 4;
                    to.put(row * TILE * 4, fine, src, TILE * 4);
                }
                to.limit(TILE * TILE * 4).position(0);
                return t;
            }
        }
        return -1;
    }

    /** Copies the coarse map into {@code to} and clears its mark. */
    void copyCoarse(ByteBuffer to) {
        to.put(0, coarse, 0, coarse.capacity());
        to.limit(coarse.capacity()).position(0);
        dirtyCoarse = false;
    }
}
