package dev.kuruma.features.visuals;

import static dev.kuruma.api.anim.Smoothstep.smooth;

import dev.kuruma.render.ShahedVolume;
import java.util.Random;

/**
 * The blast of the drone scene as the volume shader wants it (ADR-0375): for the seconds after the hit, the dust dome,
 * the burning fuel cloud that rolls upwards, the thrown soil, the dust wave along the ground and the smoke column, each
 * as the size, density and fire the shader reads, and the sphere and cylinder that hold them. Numbers and timing are
 * this client's own; what the shader makes of them (cauliflower edges, white core, orange pockets, soil needles) is the
 * reference's. Lengths are blocks, in the scene's axes: the origin is the point on the ground under the hit.
 */
final class ShahedBlast {

    /** The dome's final radius, in blocks, before its slow drift. */
    static final float DOME_RADIUS = 6.2f;
    private static final float HIT_HEIGHT = 0.5f;
    /** The shader marches inside the shapes' unit radius times these: dome 1.3 (and 1.15 flattened), puff sqrt(1.82). */
    private static final float DOME_REACH = 1.3f;
    private static final float PUFF_REACH = 1.35f;
    /** The densities go to nothing over this many seconds before the end, so nothing pops. */
    private static final float FADE_START = 4.3f;
    private static final float FADE_END = 5.25f;

    final ShahedVolume.Params params = new ShahedVolume.Params();
    private final float[] jetAzimuth = new float[8];
    private final float[] jetElevation = new float[8];
    private final float[] jetLength = new float[8];
    private final float[] jetThick = new float[8];
    private final float windAngle;

    ShahedBlast(float seed) {
        Random random = new Random(Float.floatToIntBits(seed) * 0x9E3779B97F4A7C15L + 5L);
        float turn = random.nextFloat() * (float) (Math.PI * 2.0);
        for (int i = 0; i < 8; i++) {
            jetAzimuth[i] = turn + (i + 0.35f * (random.nextFloat() - 0.5f)) * (float) (Math.PI / 4.0);
            jetElevation[i] = (float) Math.toRadians(36.0 + 28.0 * random.nextFloat());
            jetLength[i] = 6.5f + 3.0f * random.nextFloat();
            jetThick[i] = 0.8f + 0.5f * random.nextFloat();
        }
        windAngle = random.nextFloat() * (float) (Math.PI * 2.0);
        params.seed = seed * 10.0f;
        params.windX = 0.3f * (float) Math.cos(windAngle);
        params.windZ = 0.3f * (float) Math.sin(windAngle);
    }

    /** Whether the blast has anything to show at {@code tau} seconds after the hit. */
    static boolean running(float tau) {
        return tau >= 0.0f && tau < FADE_END;
    }

    /** Sets everything that changes with time; the light and the camera are the caller's. */
    void update(float tau) {
        ShahedVolume.Params p = params;
        p.tau = tau;
        if (!running(tau)) {
            p.domeDensity = 0.0f;
            p.puffDensity = 0.0f;
            p.surgeDensity = 0.0f;
            p.jetDensity = 0.0f;
            p.column = 0.0f;
            return;
        }
        float fade = 1.0f - smooth(FADE_START, FADE_END, tau);
        p.craterX = 0.0f;
        p.craterY = 0.0f;
        p.craterZ = 0.0f;

        // the dust dome: out in a third of a second, then a slow drift; dense, fiery at first, a white flash in the first frames
        float grow = 1.0f - (float) Math.pow(1.0f - Math.min(tau / 0.45f, 1.0f), 3.0);
        p.domeR = DOME_RADIUS * grow + 0.25f * tau + 0.3f;
        p.domeX = 0.0f;
        p.domeZ = 0.0f;
        p.domeY = 0.3f * p.domeR + 0.25f * tau;
        p.domeDensity = (2.2f * (float) Math.exp(-tau / 2.2) + 0.2f) * fade;
        p.domeFire = (float) Math.exp(-tau / 0.9);
        float flash = Math.max(0.0f, 1.0f - tau / 0.22f);
        p.domeFlash = flash * flash;

        // the burning fuel cloud: rises out of the dome, cools and blackens
        float rise = 1.0f - (float) Math.exp(-tau / 1.6);
        p.puffX = 0.0f;
        p.puffZ = 0.0f;
        p.puffY = HIT_HEIGHT + 1.0f + 9.5f * rise;
        p.puffR = 1.6f + 3.4f * (1.0f - (float) Math.exp(-tau / 0.9));
        p.puffDensity = 1.8f * Math.min(1.0f, tau / 0.15f) * (float) Math.exp(-Math.max(tau - 1.5f, 0.0f) / 2.5f) * fade;
        p.puffFire = (float) Math.exp(-tau / 1.6);

        // the dust wave along the ground
        p.surgeFront = 14.0f * (1.0f - (float) Math.exp(-tau / 0.7));
        p.surgeHeight = 0.9f + 0.5f * tau;
        p.surgeWidth = 1.2f + 0.4f * tau;
        float wave = 0.9f * (float) Math.exp(-tau / 1.6) * Math.min(1.0f, tau / 0.08f) * fade;
        p.surgeDensity = wave < 0.01f ? 0.0f : wave;
        p.surgeCx = 0.0f;
        p.surgeCz = 0.0f;
        p.surgeR = p.surgeFront + 2.5f * p.surgeWidth + 0.5f;
        p.surgeH = p.surgeHeight * 3.5f;

        // the soil needles: out fast, then they settle
        float shot = 1.0f - (float) Math.pow(1.0f - Math.min(tau / 0.5f, 1.0f), 2.0);
        float reachSquared = 0.0f;
        for (int i = 0; i < 8; i++) {
            float horizontal = jetLength[i] * (float) Math.cos(jetElevation[i]) * shot;
            float vertical = Math.max(0.2f, jetLength[i] * (float) Math.sin(jetElevation[i]) * shot - 2.6f * tau * tau);
            p.jet[i * 4] = horizontal * (float) Math.cos(jetAzimuth[i]);
            p.jet[i * 4 + 1] = vertical;
            p.jet[i * 4 + 2] = horizontal * (float) Math.sin(jetAzimuth[i]);
            p.jet[i * 4 + 3] = jetThick[i];
            reachSquared = Math.max(reachSquared, horizontal * horizontal + vertical * vertical);
        }
        p.jetRoot = 0.9f;
        p.jetEnd = 0.3f;
        float soil = 1.6f * (float) Math.exp(-tau / 0.7) * fade;
        p.jetDensity = soil < 0.02f ? 0.0f : soil;

        // the smoke column out of the crater, leaning with the wind
        p.column = 1.1f * smooth(0.3f, 1.0f, tau) * fade;
        p.erode = smooth(2.4f, 5.0f, tau);

        // the sphere that holds all of it: the merge of the dome's, the cloud's, the needles' and the column's
        float cx = p.domeX;
        float cy = p.domeY;
        float cz = p.domeZ;
        float cr = p.domeR * DOME_REACH;
        float[] sphere = SPHERE;
        sphere[0] = cx;
        sphere[1] = cy;
        sphere[2] = cz;
        sphere[3] = cr;
        merge(sphere, p.puffX, p.puffY, p.puffZ, p.puffR * PUFF_REACH);
        if (p.jetDensity > 0.0f) {
            merge(sphere, 0.0f, 0.0f, 0.0f, (float) Math.sqrt(reachSquared) + 1.3f * 0.9f * 1.3f);
        }
        if (p.column > 0.0f) {
            float top = p.puffY;
            float lean = Math.abs(p.windX) + Math.abs(p.windZ);
            float radius = 1.6f * (0.25f + 0.14f * top) + 0.8f * top * lean;
            merge(sphere, 0.0f, top * 0.5f, 0.0f, (float) Math.sqrt(top * top * 0.25f + radius * radius));
        }
        p.boundX = sphere[0];
        p.boundY = sphere[1];
        p.boundZ = sphere[2];
        p.boundR = sphere[3] + 0.1f;
    }

    private static final float[] SPHERE = new float[4];

    /** Grows the sphere {@code s} (x, y, z, r) to hold the sphere at (x, y, z) of radius r. */
    static void merge(float[] s, float x, float y, float z, float r) {
        float dx = x - s[0];
        float dy = y - s[1];
        float dz = z - s[2];
        float d = (float) Math.sqrt(dx * dx + dy * dy + dz * dz);
        if (d + r <= s[3]) {
            return;
        }
        if (d + s[3] <= r) {
            s[0] = x;
            s[1] = y;
            s[2] = z;
            s[3] = r;
            return;
        }
        float radius = (d + s[3] + r) * 0.5f;
        float k = (radius - s[3]) / d;
        s[0] += dx * k;
        s[1] += dy * k;
        s[2] += dz * k;
        s[3] = radius;
    }
}
