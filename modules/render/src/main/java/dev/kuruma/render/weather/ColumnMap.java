package dev.kuruma.render.weather;

import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import java.nio.ByteBuffer;
import java.util.Arrays;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.lwjgl.system.MemoryUtil;

/**
 * The column map of the shader weather (ADR-0359's interface, ADR-0369): a 256 x 256 window of block columns around the
 * camera, addressed by {@code column & 255} (a torus), that tells the shaders where the sky is open. Per column: the height
 * of the top surface (the motion-blocking height map, refined by the top block's own shape, water's surface and the like) in
 * the texture's red and green as 16 bits, {@code (y + 256) * 64}, zero for a column not known; the flags of the top block in
 * blue (1 water, 2 lava, 4 leaves, 8 sand and snow, 16 grass, 32 see-through or a block entity, 64 not a full block); alpha 255.
 *
 * <p>Nothing is made until the first {@link #update}. The window moves in steps of 16 blocks; the columns that enter it are
 * cleared at once and filled by two sweeps, a slow one over the whole window and a quick one over the blocks around the
 * camera, each with a budget of columns per frame that follows the frame time, so a frame never pays for the whole map. The
 * texture is uploaded only when a column changed. The buffers are made once and reused: no allocation per frame. Render
 * thread only.
 */
public final class ColumnMap {

    public static final int SIZE = 256;
    /** The window moves by this many blocks at a time. */
    static final int STEP = 16;
    /** The blocks around the camera the quick sweep covers, a square of this side. */
    static final int NEAR = 64;
    static final int FLAG_WATER = 1;
    static final int FLAG_LAVA = 2;
    static final int FLAG_LEAVES = 4;
    static final int FLAG_POROUS = 8;
    static final int FLAG_GRASS = 16;
    static final int FLAG_SEE_THROUGH = 32;
    static final int FLAG_PARTIAL = 64;
    private static final int UNSET = Integer.MIN_VALUE;

    private final byte[] data = new byte[SIZE * SIZE * 4];
    private final int[] ownerX = new int[SIZE * SIZE];
    private final int[] ownerZ = new int[SIZE * SIZE];
    private final BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
    private final java.util.IdentityHashMap<BlockState, Float> shapeTops = new java.util.IdentityHashMap<>();
    private ByteBuffer upload;
    private GpuTexture texture;
    private GpuTextureView view;
    private ClientLevel level;
    private int minX = UNSET;
    private int minZ = UNSET;
    private int farCursor;
    private int nearCursor;
    private boolean dirty;

    /** The window's corner in blocks: what the shaders' {@code HeightMin} is. */
    public int minX() {
        return minX;
    }

    public int minZ() {
        return minZ;
    }

    /** Where in {@link #data} the column at world block (x, z) is, or -1 outside the window. */
    private int offsetOf(int wx, int wz) {
        if (minX == UNSET || wx < minX || wz < minZ || wx >= minX + SIZE || wz >= minZ + SIZE) {
            return -1;
        }
        return ((wz & (SIZE - 1)) * SIZE + (wx & (SIZE - 1))) * 4;
    }

    /** The height of the top surface of the column at world block (x, z), or NaN where it is not known or off the window. */
    public double topAt(int wx, int wz) {
        int o = offsetOf(wx, wz);
        if (o < 0) {
            return Double.NaN;
        }
        return decode(((data[o] & 0xFF) << 8) | (data[o + 1] & 0xFF));
    }

    /** The flags of the top block of the column at (x, z) ({@code FLAG_*}), 0 where it is not known or off the window. */
    public int flagsAt(int wx, int wz) {
        int o = offsetOf(wx, wz);
        return o < 0 ? 0 : data[o + 2] & 0xFF;
    }

    /** The map's texture view, or null before the first update. Do not close it. */
    public GpuTextureView view() {
        return view;
    }

    /**
     * Moves the window to the camera, refreshes columns and uploads what changed.
     *
     * @param seconds the last frame's time, for the budget
     */
    public void update(ClientLevel world, double cameraX, double cameraZ, float seconds) {
        if (world != level) {
            clear();
            level = world;
        }
        if (view == null) {
            create();
        }
        int wantX = Math.floorDiv((int) Math.floor(cameraX) - SIZE / 2 + STEP / 2, STEP) * STEP;
        int wantZ = Math.floorDiv((int) Math.floor(cameraZ) - SIZE / 2 + STEP / 2, STEP) * STEP;
        if (wantX != minX || wantZ != minZ) {
            move(wantX, wantZ);
        }
        int far = Math.max(256, Math.min(SIZE * SIZE, (int) (seconds * 60_000.0f)));
        int near = Math.max(128, Math.min(NEAR * NEAR, (int) (seconds * 20_000.0f)));
        for (int i = 0; i < far; i++) {
            farCursor = (farCursor + 1) & (SIZE * SIZE - 1);
            refresh(farCursor % SIZE, farCursor / SIZE);
        }
        int nearX = Math.floorMod((int) Math.floor(cameraX) - NEAR / 2 - minX, SIZE);
        int nearZ = Math.floorMod((int) Math.floor(cameraZ) - NEAR / 2 - minZ, SIZE);
        for (int i = 0; i < near; i++) {
            nearCursor = (nearCursor + 1) % (NEAR * NEAR);
            int tx = (minX + (nearX + nearCursor % NEAR) % SIZE) & (SIZE - 1);
            int tz = (minZ + (nearZ + nearCursor / NEAR) % SIZE) & (SIZE - 1);
            refresh(tx, tz);
        }
        if (dirty) {
            upload.clear();
            upload.put(data).flip();
            RenderSystem.getDevice().createCommandEncoder().writeToTexture(texture, upload, NativeImage.Format.RGBA, 0, 0, 0, 0,
                SIZE, SIZE);
            dirty = false;
        }
    }

    private void create() {
        var device = RenderSystem.getDevice();
        texture = device.createTexture(() -> "kuruma weather column map",
            GpuTexture.USAGE_COPY_DST | GpuTexture.USAGE_TEXTURE_BINDING, TextureFormat.RGBA8, SIZE, SIZE, 1, 1);
        view = device.createTextureView(texture);
        upload = MemoryUtil.memAlloc(data.length);
        Arrays.fill(ownerX, UNSET);
        Arrays.fill(ownerZ, UNSET);
        blank();
        dirty = true;
    }

    private void blank() {
        Arrays.fill(data, (byte) 0);
        for (int i = 3; i < data.length; i += 4) {
            data[i] = (byte) 255;
        }
    }

    /** Shifts the window; the texels whose column changed are cleared to "not known". */
    private void move(int x, int z) {
        minX = x;
        minZ = z;
        for (int tz = 0; tz < SIZE; tz++) {
            for (int tx = 0; tx < SIZE; tx++) {
                int at = tz * SIZE + tx;
                int wx = minX + Math.floorMod(tx - minX, SIZE);
                int wz = minZ + Math.floorMod(tz - minZ, SIZE);
                if (ownerX[at] != wx || ownerZ[at] != wz) {
                    ownerX[at] = wx;
                    ownerZ[at] = wz;
                    int o = at * 4;
                    data[o] = 0;
                    data[o + 1] = 0;
                    data[o + 2] = 0;
                    dirty = true;
                }
            }
        }
    }

    private void refresh(int tx, int tz) {
        int wx = minX + Math.floorMod(tx - minX, SIZE);
        int wz = minZ + Math.floorMod(tz - minZ, SIZE);
        int o = (tz * SIZE + tx) * 4;
        int code = 0;
        int flags = 0;
        if (level.hasChunk(wx >> 4, wz >> 4)) {
            int top = level.getHeight(Heightmap.Types.MOTION_BLOCKING, wx, wz) - 1;
            if (top > level.getMinY()) {
                pos.set(wx, top, wz);
                BlockState state = level.getBlockState(pos);
                FluidState fluid = state.getFluidState();
                float height;
                if (!fluid.isEmpty()) {
                    height = top + fluid.getHeight(level, pos);
                    flags |= fluid.is(FluidTags.LAVA) ? FLAG_LAVA : FLAG_WATER;
                } else {
                    double max = shapeTop(state);
                    height = (float) (top + max);
                    if (max < 0.999) {
                        flags |= FLAG_PARTIAL;
                    }
                }
                if (state.is(BlockTags.LEAVES)) {
                    flags |= FLAG_LEAVES;
                }
                if (state.is(BlockTags.SAND) || state.is(Blocks.SNOW) || state.is(Blocks.SNOW_BLOCK)
                    || state.is(Blocks.POWDER_SNOW)) {
                    flags |= FLAG_POROUS;
                }
                if (state.is(Blocks.GRASS_BLOCK)) {
                    flags |= FLAG_GRASS;
                }
                if (state.is(BlockTags.ICE) || state.is(BlockTags.IMPERMEABLE) || state.hasBlockEntity()) {
                    flags |= FLAG_SEE_THROUGH;
                }
                code = encode(height);
            }
        }
        byte hi = (byte) (code >> 8);
        byte lo = (byte) code;
        byte flag = (byte) flags;
        if (data[o] != hi || data[o + 1] != lo || data[o + 2] != flag) {
            data[o] = hi;
            data[o + 1] = lo;
            data[o + 2] = flag;
            dirty = true;
        }
    }

    /**
     * How high a block's collision shape reaches in its cell, 0 to 1 (1 for a shape with none). Asked once per block state: the shape's
     * own height query makes a list object each time, which a sweep of tens of thousands of columns a second cannot afford.
     */
    private double shapeTop(BlockState state) {
        Float known = shapeTops.get(state);
        if (known == null) {
            VoxelShape shape = state.getCollisionShape(level, pos);
            known = (float) (shape.isEmpty() ? 1.0 : Math.min(1.0, shape.max(Direction.Axis.Y)));
            shapeTops.put(state, known);
        }
        return known;
    }

    /** The 16 bit code of a surface height: 1 to 65535, so that 0 stays "not known". */
    static int encode(float y) {
        return Math.max(1, Math.min(65_535, Math.round((y + 256.0f) * 64.0f)));
    }

    /** The surface height a code stands for; {@code NaN} for 0. */
    static float decode(int code) {
        return code == 0 ? Float.NaN : code / 64.0f - 256.0f;
    }

    /** Forgets the columns (another level, the world is left). */
    private void clear() {
        minX = UNSET;
        minZ = UNSET;
        if (view != null) {
            Arrays.fill(ownerX, UNSET);
            Arrays.fill(ownerZ, UNSET);
            blank();
            dirty = true;
        }
    }

    /** Frees the texture and the buffer. */
    public void close() {
        if (view != null) {
            view.close();
            texture.close();
            view = null;
            texture = null;
            MemoryUtil.memFree(upload);
            upload = null;
        }
        level = null;
        minX = UNSET;
        minZ = UNSET;
    }
}
