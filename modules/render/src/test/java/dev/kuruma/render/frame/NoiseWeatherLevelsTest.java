package dev.kuruma.render.frame;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * What the noise volume gives the weather shaders, measured the way they read it (ADR-0371): the puddle test of weather_scene.fsh
 * ({@code perlin(L.xz / 64, 0.21) * 0.62 + perlin(L.xz / 16, 0.63) * 0.38} against a level that falls from 0.86 dry to 0.6 soaked)
 * and the cloud deck's density. The reference's own volume is built by native code and cannot be read, so these are the numbers
 * the volume is held to: a soaked ground carries puddles on an eighth to a third of its top faces, a barely wet one on next to none.
 */
class NoiseWeatherLevelsTest {

    private static final NoiseVolume VOLUME = NoiseVolume.generate(0x6B75_7275_6D61L);
    private static final int N = NoiseVolume.SIZE;

    private static double voxel(int x, int y, int z) {
        return (VOLUME.perlin[(Math.floorMod(z, N) * N + Math.floorMod(y, N)) * N + Math.floorMod(x, N)] & 255) / 255.0;
    }

    /** noise3d(p).r with LINEAR filtering and REPEAT on all axes; the voxel centres sit at (i + 0.5) / 64. */
    static double raw(double px, double py, double pz) {
        double x = (px - Math.floor(px)) * N - 0.5;
        double y = (py - Math.floor(py)) * N - 0.5;
        double z = (pz - Math.floor(pz)) * N - 0.5;
        int x0 = (int) Math.floor(x);
        int y0 = (int) Math.floor(y);
        int z0 = (int) Math.floor(z);
        double fx = x - x0;
        double fy = y - y0;
        double fz = z - z0;
        double sum = 0;
        for (int i = 0; i < 8; i++) {
            int dx = i & 1;
            int dy = i >> 1 & 1;
            int dz = i >> 2 & 1;
            double w = (dx == 0 ? 1 - fx : fx) * (dy == 0 ? 1 - fy : fy) * (dz == 0 ? 1 - fz : fz);
            sum += w * voxel(x0 + dx, y0 + dy, z0 + dz);
        }
        return sum;
    }

    static double perlin(double x, double y, double z) {
        return Math.max(0, Math.min(1, (raw(x, y, z) - 0.46) * 1.7 + 0.5));
    }

    private static double smoothstep(double a, double b, double x) {
        double t = Math.max(0, Math.min(1, (x - a) / (b - a)));
        return t * t * (3 - 2 * t);
    }

    /** Share of top faces under a puddle (mean of the smoothstep) over a square of blocks. */
    static double puddleShare(double wet) {
        double level = 0.86 + (0.6 - 0.86) * wet;
        double sum = 0;
        int count = 0;
        for (int bx = 0; bx < 256; bx += 1) {
            for (int bz = 0; bz < 256; bz += 1) {
                double x = bx + 0.5;
                double z = bz + 0.5;
                double pn = perlin(x / 64, z / 64, 0.21) * 0.62 + perlin(x / 16, z / 16, 0.63) * 0.38;
                sum += smoothstep(level, level + 0.05, pn);
                count++;
            }
        }
        return sum / count;
    }

    @Test
    void aSoakedGroundCarriesPuddlesOnAboutAFifthOfItsTopFaces() {
        double soaked = puddleShare(1.0);
        double damp = puddleShare(0.5);
        double dry = puddleShare(0.1);
        System.out.printf("puddle share: wet 1.0 = %.3f, 0.5 = %.3f, 0.1 = %.3f%n", soaked, damp, dry);
        assertTrue(soaked > 0.12 && soaked < 0.32, "soaked: " + soaked);
        assertTrue(damp < soaked);
        assertTrue(dry < 0.02, "barely wet: " + dry);
    }
}
