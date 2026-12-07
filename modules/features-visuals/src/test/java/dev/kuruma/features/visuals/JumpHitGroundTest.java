package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.sun.management.ThreadMXBean;
import java.lang.management.ManagementFactory;
import net.minecraft.SharedConstants;
import net.minecraft.core.BlockPos;
import net.minecraft.server.Bootstrap;
import net.minecraft.util.Mth;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.shapes.CollisionContext;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

class JumpHitGroundTest {

    private static final double X = -3.5;
    private static final double Z = -5.5;
    private static final double SURFACE = 64.0;
    private static final float RADIUS = 8.0f;
    private static final int FRAMES = 48;
    private static final JumpHitFeature.Pattern FILLED_DISK = (dist, normalized, turn) -> 1.0f - normalized;
    private static final ThreadMXBean THREADS = (ThreadMXBean) ManagementFactory.getThreadMXBean();

    @BeforeAll
    static void bootstrap() {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
    }

    @Test
    void captureKeepsTheHighestValidShapeAndFreezesItForTheEffect() {
        Ground ground = new Ground();
        var columns = JumpHitFeature.captureGround(ground, X, Z, SURFACE, RADIUS);
        var center = java.util.Arrays.stream(columns).filter(column -> column.dist() == 0.0).findFirst().orElseThrow();
        assertEquals(1, center.boxes().size());
        assertEquals(64.502, center.boxes().getFirst().maxY, 0.00001);
        assertEquals(-4.002, center.boxes().getFirst().minX, 0.00001);
        var tall = java.util.Arrays.stream(columns).filter(column -> column.dist() == 1.0
            && column.angNorm() == 0.0f).findFirst().orElseThrow();
        assertEquals(64.002, tall.boxes().getFirst().maxY, 0.00001);

        float[] alphas = new float[columns.length];
        assertTrue(JumpHitFeature.lightColumns(columns, alphas, FILLED_DISK));
        ground.open = true;
        assertEquals(0, JumpHitFeature.captureGround(ground, X, Z, SURFACE, RADIUS).length);
        assertTrue(JumpHitFeature.lightColumns(columns, alphas, FILLED_DISK));
        assertFalse(JumpHitFeature.lightColumns(columns, alphas, (dist, normalized, turn) -> 0.0f));
    }

    @Test
    void oneCaptureAndFortyEightFramesAllocateLessThanRescanning() {
        Ground ground = new Ground();
        for (int i = 0; i < 48; i++) {
            assertEquals(repeatOldPath(ground), captureAndLight(ground));
        }

        long thread = Thread.currentThread().threadId();
        int samples = 32;
        long start = THREADS.getThreadAllocatedBytes(thread);
        int oldCount = 0;
        for (int i = 0; i < samples; i++) {
            oldCount += repeatOldPath(ground);
        }
        long oldBytes = THREADS.getThreadAllocatedBytes(thread) - start;

        start = THREADS.getThreadAllocatedBytes(thread);
        int newCount = 0;
        for (int i = 0; i < samples; i++) {
            newCount += captureAndLight(ground);
        }
        long newBytes = THREADS.getThreadAllocatedBytes(thread) - start;

        assertEquals(oldCount, newCount);
        System.out.printf("Jump Hit surface preparation, %,d frames/effect: %,d -> %,d bytes/effect%n",
            FRAMES, oldBytes / samples, newBytes / samples);
        assertTrue(newBytes < oldBytes / 2, () -> "Old: " + oldBytes + " B, cached: " + newBytes + " B");
    }

    private static int captureAndLight(BlockGetter level) {
        var columns = JumpHitFeature.captureGround(level, X, Z, SURFACE, RADIUS);
        float[] alphas = new float[columns.length];
        int lit = 0;
        for (int frame = 0; frame < FRAMES; frame++) {
            JumpHitFeature.lightColumns(columns, alphas, FILLED_DISK);
            for (float alpha : alphas) {
                if (alpha >= 0.01f) {
                    lit++;
                }
            }
        }
        return lit;
    }

    // The previous frame searched only lit columns. This counts just that search, before the five draw passes.
    private static int repeatOldPath(BlockGetter level) {
        int lit = 0;
        int scan = Mth.ceil(RADIUS + 3.5f);
        int cx = Mth.floor(X);
        int cz = Mth.floor(Z);
        for (int frame = 0; frame < FRAMES; frame++) {
            for (int x = cx - scan; x <= cx + scan; x++) {
                for (int z = cz - scan; z <= cz + scan; z++) {
                    double distance = Math.hypot(x + 0.5 - X, z + 0.5 - Z);
                    float norm = (float) Mth.clamp(distance / RADIUS, 0.0, 1.0);
                    if (FILLED_DISK.alpha(distance, norm, 0.0f) >= 0.01f && oldGround(level, x, z) != null) {
                        lit++;
                    }
                }
            }
        }
        return lit;
    }

    private static BlockPos oldGround(BlockGetter level, int x, int z) {
        int top = Mth.floor(SURFACE + 1.25);
        for (int y = top; y >= top - 16; y--) {
            BlockPos pos = new BlockPos(x, y, z);
            BlockState state = level.getBlockState(pos);
            if (state.isAir()) {
                continue;
            }
            var shape = state.getCollisionShape(level, pos, CollisionContext.empty());
            if (shape.isEmpty()) {
                continue;
            }
            double highest = Double.NEGATIVE_INFINITY;
            for (AABB box : shape.toAabbs()) {
                highest = Math.max(highest, box.maxY + y);
            }
            if (highest <= SURFACE + 1.05) {
                return pos;
            }
        }
        return null;
    }

    private static final class Ground implements BlockGetter {
        boolean open;

        @Override
        public BlockState getBlockState(BlockPos pos) {
            if (!open && pos.getY() == 63) {
                return Blocks.STONE.defaultBlockState();
            }
            if (!open && pos.getY() == 64 && pos.getX() == -4) {
                return Blocks.STONE_SLAB.defaultBlockState();
            }
            if (!open && pos.getY() == 65 && pos.getX() == -3) {
                return Blocks.STONE.defaultBlockState();
            }
            return Blocks.AIR.defaultBlockState();
        }

        @Override public int getMinY() { return -64; }
        @Override public int getHeight() { return 384; }
        @Override public BlockEntity getBlockEntity(BlockPos pos) { return null; }
        @Override public FluidState getFluidState(BlockPos pos) { return Fluids.EMPTY.defaultFluidState(); }
    }
}
