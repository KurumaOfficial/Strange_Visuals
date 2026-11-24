package dev.kuruma.features.world;

import java.util.List;
import java.util.SplittableRandom;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.Vec3;
import org.junit.jupiter.api.Test;

/**
 * The oracle of the GPS route (ADR-0134): every point of a few hundred routes, both ways of
 * laying them, over made-up ground - hills, water, slabs, carpets, fences, flowers that are not
 * stood on, unloaded chunks, columns with nothing in them - and where each route ends at its
 * waypoint. Recorded from the earlier code and compared bit for bit.
 */
final class GpsRouteOracleTest {

    /** Ground made of formulas, so that every column is known without a world. */
    static final class Ground implements GpsRoute.Terrain {
        @Override
        public int minY() {
            return -64;
        }

        int surface(int x, int z) {
            if (Math.floorMod(x * 7 + z * 13, 97) == 0) {
                return -64;
            }
            return 64 + (int) Math.floor(4 * Math.sin(x * 0.13) + 3 * Math.cos(z * 0.17) + (Math.abs(x - z) % 40 < 3 ? 6 : 0));
        }

        boolean water(int x, int z) {
            return surface(x, z) < 63 && surface(x, z) > -64;
        }

        @Override
        public int height(int x, int z) {
            if (water(x, z)) {
                return 63;
            }
            int top = surface(x, z);
            return top == -64 ? -64 : top + (Math.floorMod(x * 3 + z, 11) == 0 ? 1 : 0);
        }

        @Override
        public boolean hasChunk(int chunkX, int chunkZ) {
            return Math.floorMod(chunkX * 31 + chunkZ * 17, 7) != 0;
        }

        @Override
        public double top(int x, int y, int z) {
            int top = surface(x, z);
            if (water(x, z)) {
                return y == 62 ? 0.875 : y < 62 ? 1.0 : Double.NaN;
            }
            if (y > top) {
                return Double.NaN;
            }
            if (y == top) {
                return switch (Math.floorMod(x + z * 5, 9)) {
                    case 0 -> 0.5;
                    case 1 -> 0.0625;
                    case 2 -> 1.5;
                    case 3 -> Double.NaN;
                    default -> 1.0;
                };
            }
            return 1.0;
        }
    }

    @Test
    void laysTheRoutesTheEarlierCodeLaid() {
        OracleTrace trace = new OracleTrace();
        Ground ground = new Ground();
        GpsRoute routes = new GpsRoute();
        SplittableRandom random = new SplittableRandom(11);
        for (int i = 0; i < 260; i++) {
            double reach = new double[] {0.6, 8, 40, 150, 420}[i % 5];
            Vec3 start = new Vec3(random.nextDouble(-200, 200), random.nextDouble(55, 80), random.nextDouble(-200, 200));
            BlockPos target = BlockPos.containing(start.x + random.nextDouble(-reach, reach), random.nextInt(40, 100),
                start.z + random.nextDouble(-reach, reach));
            boolean anyHeight = i % 3 == 0;
            double fallback = i % 17 == 0 ? Double.NaN : i % 19 == 0 ? Double.POSITIVE_INFINITY : start.y;
            Vec3 goal = routes.goal(ground, target, anyHeight, fallback);
            trace.line("route", i, start.x, start.y, start.z, target.toShortString(), anyHeight, fallback, "goal", goal.x, goal.y,
                goal.z);
            for (GpsRoute.Mode mode : GpsRoute.Mode.values()) {
                List<Vec3> route = routes.build(ground, start, goal, mode);
                trace.line(mode, route.size());
                StringBuilder points = new StringBuilder();
                for (Vec3 point : route) {
                    points.append(OracleTrace.word(point.x)).append(' ').append(OracleTrace.word(point.y)).append(' ')
                        .append(OracleTrace.word(point.z)).append(" | ");
                }
                trace.line(points);
            }
        }
        trace.line("lift", GpsRoute.LIFT);
        trace.verify("gps-route");
    }
}
