package dev.kuruma.render.frame;

/**
 * A tiling 64 x 64 x 64 noise volume with two channels: Perlin-type fractal noise and Worley-type (nearest feature
 * point) fractal noise, each as bytes. Written here from the usual definitions, not read out of any file: the volumes
 * that effects such as clouds, smoke and precipitation take their shapes from were not taken from a reference, so the two
 * channels are matched to the numbers the reference's shaders expect (raw values around 0.46 with a spread of about
 * 0.14, Worley around 0.475) rather than copied (ADR-0359).
 *
 * <p>Tiling: the lattice of every octave repeats with the tile, so the volume continues without a seam in all three
 * directions. The volume is the same on every run.
 */
final class NoiseVolume {

    static final int SIZE = 64;
    static final int VOXELS = SIZE * SIZE * SIZE;

    /**
     * Where the channels sit once made: the mean and the standard deviation of the values in 0..1. The Perlin spread was 0.07 in
     * ADR-0359 and is 0.10 since the weather (ADR-0371): with 0.07 a soaked ground carried puddles on 11 % of its top faces and a half-wet
     * one on 0.2 %, with 0.10 on 21 % and 3 % (NoiseWeatherLevelsTest), which is what the puddle level of weather_scene.fsh
     * (0.86 dry to 0.6 soaked) was made for; the shaders' own thresholds (0.45 to 0.95 for the autumn litter) need values this wide too.
     */
    static final double PERLIN_MEAN = 0.46;
    static final double PERLIN_SPREAD = 0.10;
    static final double WORLEY_MEAN = 0.475;
    static final double WORLEY_SPREAD = 0.075;

    private static final int[][] GRADIENTS = {
        {1, 1, 0}, {-1, 1, 0}, {1, -1, 0}, {-1, -1, 0}, {1, 0, 1}, {-1, 0, 1},
        {1, 0, -1}, {-1, 0, -1}, {0, 1, 1}, {0, -1, 1}, {0, 1, -1}, {0, -1, -1}};

    final byte[] perlin = new byte[VOXELS];
    final byte[] worley = new byte[VOXELS];

    static NoiseVolume generate(long seed) {
        NoiseVolume volume = new NoiseVolume();
        double[] perlin = new double[VOXELS];
        double[] worley = new double[VOXELS];
        for (int z = 0; z < SIZE; z++) {
            for (int y = 0; y < SIZE; y++) {
                for (int x = 0; x < SIZE; x++) {
                    double u = x / (double) SIZE;
                    double v = y / (double) SIZE;
                    double w = z / (double) SIZE;
                    int i = (z * SIZE + y) * SIZE + x;
                    perlin[i] = perlinFractal(u, v, w, seed);
                    worley[i] = worleyFractal(u, v, w, seed);
                }
            }
        }
        quantise(perlin, PERLIN_MEAN, PERLIN_SPREAD, volume.perlin);
        quantise(worley, WORLEY_MEAN, WORLEY_SPREAD, volume.worley);
        return volume;
    }

    /** Four octaves, 4 to 32 cells across the tile, each half the weight of the one before. */
    private static double perlinFractal(double u, double v, double w, long seed) {
        double sum = 0;
        double amplitude = 1;
        for (int octave = 0, cells = 4; octave < 4; octave++, cells *= 2) {
            sum += amplitude * perlin(u * cells, v * cells, w * cells, cells, seed + octave * 7919L);
            amplitude *= 0.5;
        }
        return sum;
    }

    private static double perlin(double x, double y, double z, int period, long seed) {
        int x0 = (int) Math.floor(x);
        int y0 = (int) Math.floor(y);
        int z0 = (int) Math.floor(z);
        double fx = x - x0;
        double fy = y - y0;
        double fz = z - z0;
        double sx = fade(fx);
        double sy = fade(fy);
        double sz = fade(fz);
        double[] along = new double[4];
        for (int dz = 0; dz < 2; dz++) {
            for (int dy = 0; dy < 2; dy++) {
                double a = corner(x0, y0 + dy, z0 + dz, fx, fy - dy, fz - dz, period, seed);
                double b = corner(x0 + 1, y0 + dy, z0 + dz, fx - 1, fy - dy, fz - dz, period, seed);
                along[dz * 2 + dy] = a + (b - a) * sx;
            }
        }
        double low = along[0] + (along[1] - along[0]) * sy;
        double high = along[2] + (along[3] - along[2]) * sy;
        return low + (high - low) * sz;
    }

    private static double corner(int ix, int iy, int iz, double dx, double dy, double dz, int period, long seed) {
        int[] g = GRADIENTS[(int) (hash(Math.floorMod(ix, period), Math.floorMod(iy, period), Math.floorMod(iz, period), seed)
            % GRADIENTS.length)];
        return g[0] * dx + g[1] * dy + g[2] * dz;
    }

    private static double fade(double t) {
        return t * t * t * (t * (t * 6 - 15) + 10);
    }

    /** Three octaves, 4 to 16 cells across the tile: one jittered feature point in each cell, 1 - the distance to the nearest. */
    private static double worleyFractal(double u, double v, double w, long seed) {
        double sum = 0;
        double amplitude = 1;
        for (int octave = 0, cells = 4; octave < 3; octave++, cells *= 2) {
            sum += amplitude * worley(u * cells, v * cells, w * cells, cells, seed + 104_729L * (octave + 1));
            amplitude *= 0.5;
        }
        return sum;
    }

    private static double worley(double x, double y, double z, int period, long seed) {
        int cx = (int) Math.floor(x);
        int cy = (int) Math.floor(y);
        int cz = (int) Math.floor(z);
        double nearest = 4;
        for (int dz = -1; dz <= 1; dz++) {
            for (int dy = -1; dy <= 1; dy++) {
                for (int dx = -1; dx <= 1; dx++) {
                    int ix = cx + dx;
                    int iy = cy + dy;
                    int iz = cz + dz;
                    long h = hash(Math.floorMod(ix, period), Math.floorMod(iy, period), Math.floorMod(iz, period), seed);
                    double px = ix + unit(h, 0);
                    double py = iy + unit(h, 1);
                    double pz = iz + unit(h, 2);
                    double d = (px - x) * (px - x) + (py - y) * (py - y) + (pz - z) * (pz - z);
                    nearest = Math.min(nearest, d);
                }
            }
        }
        return 1.0 - Math.min(1.0, Math.sqrt(nearest));
    }

    private static double unit(long hash, int channel) {
        long bits = hash >>> (channel * 16) & 0xFFFF;
        return bits / 65536.0;
    }

    /** A 64-bit mix of a lattice point and a seed; non-negative. */
    private static long hash(int x, int y, int z, long seed) {
        long h = seed * 0x9E3779B97F4A7C15L + x * 0xBF58476D1CE4E5B9L + y * 0x94D049BB133111EBL + z * 0xD6E8FEB86659FD93L;
        h ^= h >>> 30;
        h *= 0xBF58476D1CE4E5B9L;
        h ^= h >>> 27;
        h *= 0x94D049BB133111EBL;
        h ^= h >>> 31;
        return h & Long.MAX_VALUE;
    }

    /** Moves the values to the wanted mean and spread, clamps them to 0..1 and rounds them to bytes. */
    private static void quantise(double[] values, double mean, double spread, byte[] out) {
        double sum = 0;
        for (double value : values) {
            sum += value;
        }
        double average = sum / values.length;
        double square = 0;
        for (double value : values) {
            square += (value - average) * (value - average);
        }
        double deviation = Math.sqrt(square / values.length);
        for (int i = 0; i < values.length; i++) {
            double scaled = mean + (values[i] - average) / deviation * spread;
            out[i] = (byte) Math.round(Math.max(0, Math.min(1, scaled)) * 255);
        }
    }
}
