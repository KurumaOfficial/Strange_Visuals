package dev.kuruma.features.world;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;

/**
 * Style 2's GPS route: a line over the ground from the player to the waypoint, laid by its
 * rules. "Optimized" samples the straight way every 2.25-5.5 blocks, at each sample picks the best
 * standing point within two blocks (close to the straight way, little climbing, less falling, not
 * backwards, loaded), softens drops to 3.25 blocks a step and then cuts corners where the line
 * stays 0.2 above the ground for up to nine blocks. "By blocks" walks block by block towards the
 * waypoint, one axis at a time, with square steps up and down. Points float 0.2 above what one
 * stands on (or the top of water).
 */
final class GpsRoute {

    enum Mode { OPTIMIZED, BLOCKS }

    static final double LIFT = 0.20;
    private static final double SAME_POINT_SQ = 0.010;
    private static final int OPTIMIZED_MAX_SAMPLES = 192;
    private static final int OPTIMIZED_RADIUS = 2;
    private static final double OPTIMIZED_MAX_FALL = 3.25;
    private static final double BLOCK_MAX_FALL = 1.25;
    private static final int SCAN_DEPTH = 8;
    private static final int BLOCK_MAX_STEPS = 4096;
    private static final double SHORTCUT_MAX = 9.0;
    private static final double SHORTCUT_CLEARANCE = 0.20;
    private static final int SHORTCUT_LOOK_AHEAD = 8;

    /** Test seam (ADR-0133): what the route reads of the world. */
    interface Terrain {
        int minY();

        /** The motion-blocking (no leaves) height of the column. */
        int height(int x, int z);

        boolean hasChunk(int chunkX, int chunkZ);

        /**
         * What one stands on in the block: the top of its fluid ({@code 0.875}) when it holds one,
         * else its collision shape's top; {@code NaN} for air or a block without collision.
         */
        double top(int x, int y, int z);
    }

    /** The client world as {@link Terrain}. */
    static Terrain of(ClientLevel level) {
        BlockPos.MutableBlockPos probe = new BlockPos.MutableBlockPos();
        return new Terrain() {
            @Override
            public int minY() {
                return level.getMinY();
            }

            @Override
            public int height(int x, int z) {
                return level.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, x, z);
            }

            @Override
            public boolean hasChunk(int chunkX, int chunkZ) {
                return level.getChunkSource().hasChunk(chunkX, chunkZ);
            }

            @Override
            public double top(int x, int y, int z) {
                probe.set(x, y, z);
                BlockState state = level.getBlockState(probe);
                if (state.isAir()) {
                    return Double.NaN;
                }
                if (!state.getFluidState().isEmpty()) {
                    return 0.875;
                }
                VoxelShape shape = state.getCollisionShape(level, probe);
                return shape.isEmpty() ? Double.NaN : shape.max(Direction.Axis.Y);
            }
        };
    }

    private final java.util.Map<Long, Vec3> grounds = new java.util.HashMap<>(256);
    private Terrain level;

    /**
     * The route from {@code start} to {@code goal} in {@code level}: at least the two ends.
     */
    List<Vec3> build(ClientLevel level, Vec3 start, Vec3 goal, Mode mode) {
        return build(of(level), start, goal, mode);
    }

    List<Vec3> build(Terrain level, Vec3 start, Vec3 goal, Mode mode) {
        this.level = level;
        grounds.clear();
        List<Vec3> route = mode == Mode.BLOCKS ? blocks(start, goal) : optimized(start, goal);
        route = withoutRepeats(route);
        if (mode == Mode.OPTIMIZED) {
            route = shortcut(route);
        }
        if (route.size() < 2) {
            route = new ArrayList<>(List.of(start, goal));
        }
        this.level = null;
        return route;
    }

    /** Where the waypoint's line ends: on the ground at it, never below the waypoint plus the lift. */
    Vec3 goal(ClientLevel level, BlockPos target, boolean anyHeight, double fallbackY) {
        return goal(of(level), target, anyHeight, fallbackY);
    }

    Vec3 goal(Terrain level, BlockPos target, boolean anyHeight, double fallbackY) {
        this.level = level;
        grounds.clear();
        double reference = anyHeight ? fallbackY : Math.max(fallbackY, target.getY());
        Vec3 ground = ground(target.getX(), target.getZ(), reference);
        double y = anyHeight ? ground.y : Math.max(ground.y, target.getY() + LIFT);
        this.level = null;
        return new Vec3(target.getX() + 0.5, y, target.getZ() + 0.5);
    }

    private List<Vec3> optimized(Vec3 start, Vec3 goal) {
        List<Vec3> points = new ArrayList<>(96);
        points.add(start);
        double reach = flatDistance(start.x, start.z, goal.x, goal.z);
        if (reach >= 1.0 || Double.isNaN(reach)) {
            double stride = Mth.clamp(reach / 72.0, 2.25, 5.50);
            int sections = Math.clamp((int) Math.ceil(reach / stride), 2, OPTIMIZED_MAX_SAMPLES);
            for (int section = 1; section < sections; section++) {
                double fraction = section / (double) sections;
                Vec3 previous = points.getLast();
                Vec3 chosen = chooseSample(start, goal, previous, fraction);
                double floor = previous.y - OPTIMIZED_MAX_FALL;
                if (chosen.y < floor) {
                    chosen = new Vec3(chosen.x, floor, chosen.z);
                }
                if (chosen.distanceToSqr(previous) > SAME_POINT_SQ) {
                    points.add(chosen);
                }
            }
        }
        points.add(goal);
        return points;
    }

    private Vec3 chooseSample(Vec3 start, Vec3 end, Vec3 previous, double fraction) {
        double x = Mth.lerp(fraction, start.x, end.x);
        double z = Mth.lerp(fraction, start.z, end.z);
        int firstX = Mth.floor(x) - OPTIMIZED_RADIUS;
        int firstZ = Mth.floor(z) - OPTIMIZED_RADIUS;
        int diameter = 2 * OPTIMIZED_RADIUS + 1;
        Vec3 selected = approximate(x, z, previous.y);
        double lowScore = Double.MAX_VALUE;
        for (int column = 0; column < diameter * diameter; column++) {
            int blockX = firstX + column / diameter;
            int blockZ = firstZ + column % diameter;
            Vec3 candidate = ground(blockX, blockZ, previous.y);
            double score = scoreSample(candidate, x, z, previous, end);
            if (!loaded(blockX, blockZ)) {
                score += 2.0;
            }
            if (score < lowScore) {
                lowScore = score;
                selected = candidate;
            }
        }
        return selected;
    }

    private static double scoreSample(Vec3 ground, double x, double z, Vec3 previous, Vec3 end) {
        double score = flatDistanceSq(ground.x, ground.z, x, z) * 1.65;
        double rise = ground.y - previous.y;
        if (rise > 0) {
            score += 0.80 * rise;
        } else if (rise < 0) {
            score += -rise * 1.35;
            if (rise < -OPTIMIZED_MAX_FALL) {
                score += 5.0 * Math.abs(rise + OPTIMIZED_MAX_FALL);
            }
        }
        double dot = (ground.x - previous.x) * (end.x - previous.x) + (ground.z - previous.z) * (end.z - previous.z);
        if (dot < 0) {
            score += -dot * 0.60 + 24.0;
        }
        return score;
    }

    private List<Vec3> blocks(Vec3 start, Vec3 goal) {
        List<Vec3> route = new ArrayList<>(256);
        route.add(start);
        int x = Mth.floor(start.x);
        int z = Mth.floor(start.z);
        int goalX = Mth.floor(goal.x);
        int goalZ = Mth.floor(goal.z);
        Vec3 here = new Vec3(x + 0.5, start.y, z + 0.5);
        for (int steps = 0; (x != goalX || z != goalZ) && steps < BLOCK_MAX_STEPS; steps++) {
            int stepX = Integer.compare(goalX, x);
            int stepZ = Integer.compare(goalZ, z);
            Vec3 viaX = stepX != 0 ? ground(x + stepX, z, here.y) : null;
            Vec3 viaZ = stepZ != 0 ? ground(x, z + stepZ, here.y) : null;
            double costX = viaX != null ? stepCost(viaX, x + stepX, z, here, goalX, goalZ) : Double.MAX_VALUE;
            double costZ = viaZ != null ? stepCost(viaZ, x, z + stepZ, here, goalX, goalZ) : Double.MAX_VALUE;
            if (viaX == null && viaZ == null) {
                break;
            }
            Vec3 next;
            if (viaX != null && costX <= costZ) {
                x += stepX;
                next = viaX;
            } else {
                z += stepZ;
                next = viaZ;
            }
            square(route, here, next);
            here = next;
        }
        if (route.get(route.size() - 1).distanceToSqr(goal) > SAME_POINT_SQ) {
            square(route, here, goal);
        }
        return route;
    }

    private double stepCost(Vec3 point, int x, int z, Vec3 here, int goalX, int goalZ) {
        double leftX = goalX - x;
        double leftZ = goalZ - z;
        double rise = point.y - here.y;
        double climb = rise > 0 ? rise * 1.8 : 0;
        double fall = rise < 0 ? -rise * 2.8 : 0;
        double steep = Math.abs(rise) > BLOCK_MAX_FALL ? Math.abs(rise) * 8.0 : 0;
        double unloaded = loaded(x, z) ? 0 : 6.0;
        return leftX * leftX + leftZ * leftZ + climb + fall + steep + unloaded;
    }

    /** Adds the step from {@code from} to {@code to} with a square corner: up before moving, down after. */
    private static void square(List<Vec3> route, Vec3 from, Vec3 to) {
        if (from.distanceToSqr(to) <= SAME_POINT_SQ) {
            return;
        }
        if (Math.abs(from.y - to.y) > 0.001) {
            route.add(to.y > from.y ? new Vec3(from.x, to.y, from.z) : new Vec3(to.x, from.y, to.z));
        }
        route.add(to);
    }

    private static List<Vec3> withoutRepeats(List<Vec3> route) {
        List<Vec3> kept = new ArrayList<>(route.size());
        for (Vec3 point : route) {
            if (kept.isEmpty() || point.distanceToSqr(kept.get(kept.size() - 1)) > SAME_POINT_SQ) {
                kept.add(point);
            }
        }
        return kept;
    }

    /** Skips points while the straight line to a later one (within eight) stays clear of the ground. */
    private List<Vec3> shortcut(List<Vec3> route) {
        if (route.size() < 3) {
            return route;
        }
        List<Vec3> kept = new ArrayList<>(route.size());
        kept.add(route.get(0));
        int index = 0;
        while (index < route.size() - 1) {
            int next = index + 1;
            for (int far = Math.min(route.size() - 1, index + SHORTCUT_LOOK_AHEAD); far > index + 1; far--) {
                if (clear(route.get(index), route.get(far))) {
                    next = far;
                    break;
                }
            }
            kept.add(route.get(next));
            index = next;
        }
        return kept;
    }

    private boolean clear(Vec3 from, Vec3 to) {
        double horizontal = flatDistance(from.x, from.z, to.x, to.z);
        if (!(horizontal > SHORTCUT_MAX)) {
            int sections = Math.max(1, (int) Math.ceil(horizontal));
            for (int sample = 1; sample < sections; sample++) {
                if (intersectsGround(from, to, sample / (double) sections)) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    private boolean intersectsGround(Vec3 from, Vec3 to, double fraction) {
        int x = Mth.floor(Mth.lerp(fraction, from.x, to.x));
        int z = Mth.floor(Mth.lerp(fraction, from.z, to.z));
        double alongY = Mth.lerp(fraction, from.y, to.y);
        return alongY < ground(x, z, alongY).y + SHORTCUT_CLEARANCE;
    }

    /** The standing point of a column, remembered for this build. */
    private Vec3 ground(int x, int z, double fallbackY) {
        long key = (long) x << 32 ^ z & 0xFFFFFFFFL;
        Vec3 known = grounds.get(key);
        if (known == null) {
            known = scan(x, z, fallbackY);
            grounds.put(key, known);
        }
        return known;
    }

    private Vec3 scan(int x, int z, double fallbackY) {
        if (!loaded(x, z)) {
            return approximate(x + 0.5, z + 0.5, fallbackY);
        }
        int bottom = level.minY();
        int top = Math.max(bottom, level.height(x, z) - 1);
        for (int y = top; y >= Math.max(bottom, top - SCAN_DEPTH); y--) {
            double stand = level.top(x, y, z);
            if (!Double.isNaN(stand)) {
                return new Vec3(x + 0.5, y + stand + LIFT, z + 0.5);
            }
        }
        return approximate(x + 0.5, z + 0.5, fallbackY);
    }

    private Vec3 approximate(double x, double z, double fallbackY) {
        double y = Double.isFinite(fallbackY) ? fallbackY : 64.0;
        if (level != null) {
            y = Math.max(level.minY() + 1.0, y);
        }
        return new Vec3(Mth.floor(x) + 0.5, y, Mth.floor(z) + 0.5);
    }

    private boolean loaded(int x, int z) {
        return level != null && level.hasChunk(x >> 4, z >> 4);
    }

    private static double flatDistance(double ax, double az, double bx, double bz) {
        return Math.sqrt(flatDistanceSq(ax, az, bx, bz));
    }

    private static double flatDistanceSq(double ax, double az, double bx, double bz) {
        double dx = ax - bx;
        double dz = az - bz;
        return dx * dx + dz * dz;
    }
}
