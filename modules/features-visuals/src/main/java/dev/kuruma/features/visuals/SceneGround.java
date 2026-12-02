package dev.kuruma.features.visuals;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.VoxelShape;

/**
 * The ground a kill scene lies on: the top of each block column round the target, as flat squares a hair above
 * it, in scene coordinates (from the point on the ground under the target). The scene's own shader paints
 * cracks, a crater or soot on them (ADR-0270, ADR-0271).
 */
final class SceneGround {

    /** Columns each way from the target. */
    static final int RADIUS = 7;
    private static final float LIFT = 0.012f;

    private SceneGround() {
    }

    /** The y of the ground under {@code (x, y, z)}: the top of the highest block within four below it, else {@code y}. */
    static double groundY(ClientLevel level, double x, double y, double z) {
        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
        int bx = (int) Math.floor(x);
        int bz = (int) Math.floor(z);
        int by = (int) Math.floor(y + 0.01);
        for (int down = 0; down <= 4; down++) {
            double top = top(level, pos.set(bx, by - down, bz));
            if (!Double.isNaN(top)) {
                return top;
            }
        }
        return y;
    }

    private static double top(ClientLevel level, BlockPos.MutableBlockPos pos) {
        BlockState state = level.getBlockState(pos);
        if (state.isAir()) {
            return Double.NaN;
        }
        VoxelShape shape = state.getCollisionShape(level, pos);
        return shape.isEmpty() ? Double.NaN : pos.getY() + shape.max(Direction.Axis.Y);
    }

    /**
     * Squares of the ground within {@link #RADIUS} columns of {@code (x, z)}, two triangles each, five floats a
     * vertex (position, then texture coordinates that stay zero); {@code originY} is the scene's ground.
     */
    static float[] build(ClientLevel level, double x, double originY, double z) {
        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
        int cx = (int) Math.floor(x);
        int cz = (int) Math.floor(z);
        int by = (int) Math.floor(originY + 0.01);
        float[] out = new float[(2 * RADIUS + 1) * (2 * RADIUS + 1) * 6 * 5];
        int n = 0;
        for (int dx = -RADIUS; dx <= RADIUS; dx++) {
            for (int dz = -RADIUS; dz <= RADIUS; dz++) {
                if (dx * dx + dz * dz > (RADIUS + 1) * (RADIUS + 1)) {
                    continue;
                }
                double top = Double.NaN;
                for (int dy = 2; dy >= -4 && Double.isNaN(top); dy--) {
                    top = top(level, pos.set(cx + dx, by + dy, cz + dz));
                }
                if (Double.isNaN(top)) {
                    continue;
                }
                float x0 = (float) (cx + dx - x);
                float z0 = (float) (cz + dz - z);
                float y = (float) (top - originY) + LIFT;
                n = vertex(out, n, x0, y, z0 + 1.0f);
                n = vertex(out, n, x0 + 1.0f, y, z0 + 1.0f);
                n = vertex(out, n, x0 + 1.0f, y, z0);
                n = vertex(out, n, x0, y, z0 + 1.0f);
                n = vertex(out, n, x0 + 1.0f, y, z0);
                n = vertex(out, n, x0, y, z0);
            }
        }
        return java.util.Arrays.copyOf(out, n);
    }

    private static int vertex(float[] out, int n, float x, float y, float z) {
        out[n] = x;
        out[n + 1] = y;
        out[n + 2] = z;
        out[n + 3] = 0.0f;
        out[n + 4] = 0.0f;
        return n + 5;
    }
}
