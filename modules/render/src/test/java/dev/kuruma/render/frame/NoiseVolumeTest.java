package dev.kuruma.render.frame;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/** The noise volume and its atlas: the same every run, tiling, at the levels the shaders expect (ADR-0359). */
class NoiseVolumeTest {

    private static final NoiseVolume VOLUME = NoiseVolume.generate(0x6B75_7275_6D61L);
    private static final int N = NoiseVolume.SIZE;

    private static int at(int x, int y, int z) {
        return (Math.floorMod(z, N) * N + Math.floorMod(y, N)) * N + Math.floorMod(x, N);
    }

    private static double[] meanAndSpread(byte[] channel) {
        double sum = 0;
        for (byte value : channel) {
            sum += (value & 255) / 255.0;
        }
        double mean = sum / channel.length;
        double square = 0;
        for (byte value : channel) {
            double d = (value & 255) / 255.0 - mean;
            square += d * d;
        }
        return new double[] {mean, Math.sqrt(square / channel.length)};
    }

    @Test
    void theVolumeIsTheSameEveryRunAndDependsOnTheSeed() {
        NoiseVolume again = NoiseVolume.generate(0x6B75_7275_6D61L);
        assertArrayEquals(VOLUME.perlin, again.perlin);
        assertArrayEquals(VOLUME.worley, again.worley);
        assertTrue(!java.util.Arrays.equals(VOLUME.perlin, NoiseVolume.generate(1L).perlin));
    }

    @Test
    void bothChannelsSitWhereTheShadersExpectThem() {
        double[] perlin = meanAndSpread(VOLUME.perlin);
        double[] worley = meanAndSpread(VOLUME.worley);
        assertEquals(NoiseVolume.PERLIN_MEAN, perlin[0], 0.01);
        assertEquals(NoiseVolume.PERLIN_SPREAD, perlin[1], 0.01);
        assertEquals(NoiseVolume.WORLEY_MEAN, worley[0], 0.01);
        assertEquals(NoiseVolume.WORLEY_SPREAD, worley[1], 0.01);
    }

    @Test
    void theVolumeTilesWithoutASeamInAllThreeDirections() {
        for (byte[] channel : new byte[][] {VOLUME.perlin, VOLUME.worley}) {
            double inside = 0;
            double[] seam = new double[3];
            int count = 0;
            for (int a = 0; a < N; a++) {
                for (int b = 0; b < N; b++) {
                    seam[0] += Math.abs((channel[at(N - 1, a, b)] & 255) - (channel[at(0, a, b)] & 255));
                    seam[1] += Math.abs((channel[at(a, N - 1, b)] & 255) - (channel[at(a, 0, b)] & 255));
                    seam[2] += Math.abs((channel[at(a, b, N - 1)] & 255) - (channel[at(a, b, 0)] & 255));
                    for (int x = 0; x < N - 1; x++) {
                        inside += Math.abs((channel[at(x, a, b)] & 255) - (channel[at(x + 1, a, b)] & 255));
                        count++;
                    }
                }
            }
            double typical = inside / count;
            for (double edge : seam) {
                assertTrue(edge / (N * N) < typical * 1.5, "a seam step " + edge / (N * N) + " against " + typical);
            }
        }
    }

    @Test
    void theAtlasHoldsEveryVoxelAndABorderCopiedFromTheOppositeEdge() {
        byte[] atlas = NoiseAtlas.pack(VOLUME);
        assertEquals(NoiseAtlas.SIZE * NoiseAtlas.SIZE * 4, atlas.length);
        for (int z : new int[] {0, 7, 8, 63}) {
            int ox = z % NoiseAtlas.COLUMNS * NoiseAtlas.TILE;
            int oy = z / NoiseAtlas.COLUMNS * NoiseAtlas.TILE;
            for (int[] voxel : new int[][] {{0, 0}, {63, 63}, {10, 40}, {63, 0}}) {
                int index = (oy + voxel[1] + 1) * NoiseAtlas.SIZE + ox + voxel[0] + 1;
                assertEquals(VOLUME.perlin[at(voxel[0], voxel[1], z)], atlas[index * 4]);
                assertEquals(VOLUME.worley[at(voxel[0], voxel[1], z)], atlas[index * 4 + 1]);
                assertEquals((byte) 255, atlas[index * 4 + 3]);
            }
            int left = (oy + 20) * NoiseAtlas.SIZE + ox;
            int right = (oy + 20) * NoiseAtlas.SIZE + ox + NoiseAtlas.TILE - 1;
            assertEquals(VOLUME.perlin[at(63, 19, z)], atlas[left * 4], "the left border is the last column");
            assertEquals(VOLUME.perlin[at(0, 19, z)], atlas[right * 4], "the right border is the first column");
            int top = oy * NoiseAtlas.SIZE + ox + 30;
            assertEquals(VOLUME.worley[at(29, 63, z)], atlas[top * 4 + 1], "the top border is the last row");
        }
    }

    /** With KURUMA_NOISE_DUMP set to a file, writes the atlas as raw RGBA bytes for tools/verify/style6_shahed_volume_study.py. */
    @Test
    void theAtlasCanBeDumpedForTheOffscreenChecks() throws java.io.IOException {
        String file = System.getenv("KURUMA_NOISE_DUMP");
        if (file != null) {
            java.nio.file.Files.write(java.nio.file.Path.of(file), NoiseAtlas.pack(VOLUME));
        }
    }
}
