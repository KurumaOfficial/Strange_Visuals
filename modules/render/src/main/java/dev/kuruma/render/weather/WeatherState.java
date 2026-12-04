package dev.kuruma.render.weather;

import java.util.SplittableRandom;

/**
 * What the shader weather keeps from frame to frame, with no game classes in it (ADR-0369): how present downpour, storm, snow
 * and blizzard are (they follow what is wanted, so the weather fades and never jumps), how wet the world is and how deep the
 * snow lies (they gather while it downpours or snows and dry slowly), the wind, the clock the shaders' patterns run on, the
 * drift of the lattices the falling particles live in, and the lightning of a storm: when it strikes, the flash and the
 * bolt's polyline. The reference works these out in native code, so the rates are the client's own and are tuned by eye
 * (ADR-0369 lists them). All fields are plain numbers; {@link #step} allocates nothing except for a bolt, which a storm
 * makes now and then.
 */
final class WeatherState {

    /** The clock wraps here, in seconds, so the shaders' float time keeps its precision (about 18 hours). */
    static final double CLOCK_WRAP = 65_536.0;
    /** The tint of lightning light. */
    static final float[] FLASH_COLOR = {0.72f, 0.80f, 1.0f};
    /** How fast presences follow what is wanted, per second. */
    static final float FOLLOW = 1.6f;
    /** The sound of light, in blocks per second: thunder is heard this much later than the flash is seen. */
    static final float SOUND_SPEED = 343.0f;
    /** How fast autumn's clouds go, against the wind's blocks per second. */
    static final float CLOUD_DRIFT = 0.8f;
    private static final float BOLT_TOP = 130.0f;
    private static final float BOLT_BOTTOM = -40.0f;
    private static final int BOLT_LEVELS = 5;

    /** What the game says this frame. */
    static final class Wanted {
        float precipitation;
        float thunder;
        boolean snowing;
        boolean blizzard;
        float strength = 1.0f;
        float wind = 1.0f;
        /** Halloween (ADR-0407): shown whatever else falls. */
        boolean spooky;
        /** Autumn (ADR-0407). */
        boolean autumn;
    }

    /** The heights of the ground the wisps float over: the top of the column at (x, z), or NaN where it is not known. */
    interface Ground {
        double top(int x, int z);
    }

    // Presences, 0 to 1.
    float downpour;
    float storm;
    float snow;
    float blizzard;
    /** Halloween and autumn, 0 to 1: they come in and go out like the other weathers. */
    float spooky;
    float autumn;
    float wet;
    float cover;
    // The wind, blocks per second; the drift of snow along the ground and of the clouds.
    float windX;
    float windZ;
    float sweepX;
    float sweepZ;
    float deckX;
    float deckZ;
    /** Where autumn's clouds have been carried to by the wind, in blocks, modulo 512 (twice the 256 their pattern repeats at). */
    float cloudX;
    float cloudZ;
    double clock;
    // Lightning: the flash now (0 to 1), and the strike that is on.
    float flash;
    Bolt bolt;
    /** Seconds until the thunder of the last strike is heard, or negative when none is on its way. */
    float thunderIn = -1.0f;
    float thunderVolume;
    /** Set when the thunder of a strike is due; the drawer plays it and clears this. */
    boolean thunderDue;
    private float nextStrike = 6.0f;
    private float sinceStrike = 100.0f;
    private final SplittableRandom random;
    // The lattices of the four particle layers: where each has drifted to, in blocks.
    final double[] latticeX = new double[4];
    final double[] latticeY = new double[4];
    final double[] latticeZ = new double[4];

    WeatherState(long seed) {
        this.random = new SplittableRandom(seed);
    }

    /** The jagged line of one strike, relative to the point on the ground it hit; the camera is added by the drawer. */
    static final class Bolt {
        /** From and to of each segment, x y z x y z, relative to the strike's foot; the first ones are the trunk. */
        float[] segments = new float[0];
        int count;
        /** Where it hit, in the world, horizontally. */
        double footX;
        double footZ;
    }

    /** The particle layers' fall speeds, blocks per second, with the wind added by the caller. */
    static float fallSpeed(int layer, float storm) {
        return switch (layer) {
            case 0 -> 13.0f + 5.0f * storm;
            case 1 -> 1.35f;
            // Halloween's embers rise (a negative fall); autumn's leaves come down slower than snow, tumbling.
            case 2 -> -1.0f;
            case 3 -> 1.1f;
            default -> 0.0f;
        };
    }

    /** Autumn's sky, 0 to 1: it gives way to what falls (it is the sky of a dry autumn, shower and snow have their own clouds). */
    float autumnSky() {
        float falling = Math.max(Math.max(downpour, storm), Math.max(snow, blizzard));
        return autumn * (1.0f - Math.min(1.0f, falling));
    }

    /** Moves everything on by {@code seconds} towards what is wanted. */
    void step(float seconds, Wanted wanted, double cameraX, double cameraZ) {
        float s = Math.min(seconds, 1.0f);
        clock = (clock + s) % CLOCK_WRAP;
        float follow = Math.min(1.0f, s * FOLLOW);
        float p = Math.max(0.0f, Math.min(1.0f, wanted.precipitation));
        float downpourWanted = wanted.snowing ? 0.0f : p;
        downpour += (downpourWanted - downpour) * follow;
        storm += ((wanted.snowing ? 0.0f : wanted.thunder * p) - storm) * follow;
        snow += ((wanted.snowing ? p : 0.0f) - snow) * follow;
        blizzard += ((wanted.blizzard ? 1.0f : 0.0f) - blizzard) * follow;
        spooky += ((wanted.spooky ? 1.0f : 0.0f) - spooky) * follow;
        autumn += ((wanted.autumn ? 1.0f : 0.0f) - autumn) * follow;
        // Wet gathers as it downpours and dries slowly; snow dries it faster.
        if (downpour > 0.05f) {
            wet += downpour * 0.08f * s;
        } else {
            wet -= (snow > 0.2f ? 0.2f : 0.011f) * s;
        }
        wet = Math.max(0.0f, Math.min(1.0f, wet));
        // Snow lies deeper while it falls; downpour melts it, and it settles slowly when dry.
        if (snow > 0.05f) {
            cover += snow * 0.03f * s;
        } else {
            cover -= (downpour > 0.3f ? 0.05f : 0.006f) * s;
        }
        cover = Math.max(0.0f, Math.min(1.0f, cover));
        wind(s, wanted.wind);
        sweepX = wrap(sweepX + windX * s, 512.0f);
        sweepZ = wrap(sweepZ + windZ * s, 512.0f);
        deckX = wrap(deckX + windX * 0.004f * s, 64.0f);
        deckZ = wrap(deckZ + windZ * 0.004f * s, 64.0f);
        cloudX = wrap(cloudX + windX * CLOUD_DRIFT * s, 512.0f);
        cloudZ = wrap(cloudZ + windZ * CLOUD_DRIFT * s, 512.0f);
        for (int layer = 0; layer < 4; layer++) {
            double fall = fallSpeed(layer, storm);
            latticeX[layer] += windX * (layer == 0 ? 0.45 : 0.8) * s;
            latticeY[layer] -= fall * s;
            latticeZ[layer] += windZ * (layer == 0 ? 0.45 : 0.8) * s;
        }
        lightning(s, cameraX, cameraZ);
    }

    // ---------------------------------------------------------------- wisps (Halloween)

    /** The most wisps the shaders light the ground with: the length of their uniform arrays. */
    static final int WISPS = 8;
    /** The tints of the wisps: pumpkin orange, amber, violet, ghost green. */
    static final float[][] WISP_TINTS = {{1.0f, 0.5f, 0.18f}, {1.0f, 0.72f, 0.2f}, {0.62f, 0.32f, 1.0f}, {0.42f, 1.0f, 0.55f}};
    private static final float WISP_FADE = 1.5f;
    final double[] wispX = new double[WISPS];
    final double[] wispY = new double[WISPS];
    final double[] wispZ = new double[WISPS];
    /** How bright each wisp is now (what the shader multiplies its tint by); 0 for one that is not there. */
    final float[] wispLight = new float[WISPS];
    final int[] wispTint = new int[WISPS];
    private final float[] wispAge = new float[WISPS];
    private final float[] wispLife = new float[WISPS];
    private final float[] wispPhase = new float[WISPS];
    private final float[] wispBase = new float[WISPS];
    private final float[] wispPresent = new float[WISPS];
    /** One more than the last wisp with any light: the shader reads this many. */
    int wispCount;

    /**
     * Moves the wisps on. Each lives for 18 to 42 seconds: it appears 5 to 26 blocks from the camera, floats about a block
     * above the ground (where {@code ground} knows it), wanders with the wind, and fades in and out over a second and a half;
     * one that drifts more than 36 blocks away fades out and is born again. Only the first {@code wanted} slots live, and they
     * are as bright as Halloween is present.
     */
    void wisps(float seconds, double cameraX, double cameraY, double cameraZ, int wanted, Ground ground) {
        float s = Math.min(seconds, 1.0f);
        int count = 0;
        for (int i = 0; i < WISPS; i++) {
            boolean want = i < wanted && spooky > 0.02f;
            wispPresent[i] += ((want ? 1.0f : 0.0f) - wispPresent[i]) * Math.min(1.0f, s * 1.2f);
            if (wispLife[i] <= 0.0f) {
                if (!want) {
                    wispLight[i] = 0.0f;
                    continue;
                }
                born(i, cameraX, cameraY, cameraZ, ground);
            }
            wispAge[i] += s;
            float t = wispAge[i];
            float phase = wispPhase[i];
            wispX[i] += (Math.cos(phase + t * 0.31) * 0.7 + windX * 0.08) * s;
            wispZ[i] += (Math.sin(phase * 1.7 + t * 0.27) * 0.7 + windZ * 0.08) * s;
            double top = ground == null ? Double.NaN : ground.top((int) Math.floor(wispX[i]), (int) Math.floor(wispZ[i]));
            double aim = (Double.isNaN(top) ? cameraY - 1.0 : top) + 1.1 + 0.5 * Math.sin(phase * 2.3 + t * 0.8);
            wispY[i] += (aim - wispY[i]) * Math.min(1.0, s * 2.0);
            double dx = wispX[i] - cameraX;
            double dz = wispZ[i] - cameraZ;
            if (dx * dx + dz * dz > 36.0 * 36.0) {
                wispAge[i] = Math.max(wispAge[i], wispLife[i] - WISP_FADE);
            }
            float in = Math.min(1.0f, wispAge[i] / WISP_FADE);
            float out = Math.min(1.0f, Math.max(0.0f, (wispLife[i] - wispAge[i]) / WISP_FADE));
            float flicker = 0.88f + 0.12f * (float) Math.sin(phase * 5.0 + t * 7.3);
            wispLight[i] = wispBase[i] * in * out * wispPresent[i] * flicker * spooky;
            if (!want && wispPresent[i] < 0.01f) {
                wispLife[i] = 0.0f;
                wispAge[i] = 0.0f;
                wispLight[i] = 0.0f;
                continue;
            }
            if (wispAge[i] >= wispLife[i]) {
                wispLife[i] = 0.0f;
                wispAge[i] = 0.0f;
                wispLight[i] = 0.0f;
                if (!want) {
                    continue;
                }
            }
            if (wispLight[i] > 0.001f || wispLife[i] > 0.0f) {
                count = i + 1;
            }
        }
        wispCount = count;
    }

    private void born(int i, double cameraX, double cameraY, double cameraZ, Ground ground) {
        double angle = random.nextDouble() * Math.PI * 2.0;
        double radius = 5.0 + random.nextDouble() * 21.0;
        wispX[i] = cameraX + Math.cos(angle) * radius;
        wispZ[i] = cameraZ + Math.sin(angle) * radius;
        double top = ground == null ? Double.NaN : ground.top((int) Math.floor(wispX[i]), (int) Math.floor(wispZ[i]));
        wispY[i] = (Double.isNaN(top) ? cameraY - 1.0 : top) + 1.1;
        wispAge[i] = 0.0f;
        wispLife[i] = 18.0f + (float) random.nextDouble() * 24.0f;
        wispPhase[i] = (float) (random.nextDouble() * Math.PI * 2.0);
        wispBase[i] = 0.7f + 0.3f * (float) random.nextDouble();
        wispTint[i] = random.nextInt(WISP_TINTS.length);
    }

    private void wind(float s, float scale) {
        double t = clock;
        double angle = 0.9 + 0.5 * Math.sin(t * 0.031) + 0.25 * Math.sin(t * 0.083 + 1.3);
        double gust = 0.75 + 0.25 * Math.sin(t * 0.4) + 0.15 * Math.sin(t * 1.1 + 0.6);
        double base = 2.5 * downpour + 4.5 * storm + 1.5 * snow + 9.5 * blizzard + 1.2 * spooky + 2.0 * autumn;
        double speed = base * gust * scale;
        // The wind follows its target, so that a change of weather does not snap it.
        float follow = Math.min(1.0f, s * 1.5f);
        windX += ((float) (Math.cos(angle) * speed) - windX) * follow;
        windZ += ((float) (Math.sin(angle) * speed) - windZ) * follow;
    }

    static float wrap(float value, float period) {
        float r = value % period;
        return r < 0.0f ? r + period : r;
    }

    /** The flash of a strike {@code age} seconds old: a sharp flare, a dip and a second, softer flare, then it fades. */
    static float flashAt(float age) {
        if (age < 0.0f) {
            return 0.0f;
        }
        float first = (float) Math.exp(-age * 7.0);
        float second = age > 0.16f ? 0.7f * (float) Math.exp(-(age - 0.16f) * 4.5) : 0.0f;
        return Math.min(1.0f, Math.max(first, second));
    }

    /** Dev only, -Dkuruma.weatherhold=bolt: one strike due east at 90 blocks that stays lit, so a frame can be taken of it. */
    private static final boolean HOLD = "bolt".equals(System.getProperty("kuruma.weatherhold"));

    private void lightning(float s, double cameraX, double cameraZ) {
        sinceStrike += s;
        if (HOLD && bolt != null) {
            sinceStrike = Math.min(sinceStrike, 0.05f);
        }
        flash = flashAt(sinceStrike);
        if (thunderIn >= 0.0f) {
            thunderIn -= s;
            if (thunderIn < 0.0f) {
                thunderDue = true;
            }
        }
        if (storm < 0.35f) {
            nextStrike = Math.max(nextStrike, 3.0f);
            return;
        }
        nextStrike -= s * (0.5f + storm);
        if (nextStrike > 0.0f) {
            return;
        }
        nextStrike = 5.0f + (float) random.nextDouble() * 11.0f;
        double angle = HOLD ? 0.0 : random.nextDouble() * Math.PI * 2.0;
        double distance = HOLD ? 90.0 : 70.0 + random.nextDouble() * 130.0;
        Bolt next = new Bolt();
        next.footX = cameraX + Math.cos(angle) * distance;
        next.footZ = cameraZ + Math.sin(angle) * distance;
        build(next);
        bolt = next;
        sinceStrike = 0.0f;
        flash = 1.0f;
        thunderIn = (float) (distance / SOUND_SPEED);
        thunderVolume = (float) (0.6 + 0.4 * Math.max(0.0, 1.0 - distance / 220.0));
    }

    /** A trunk by midpoint displacement, from the cloud down below the ground (the depth test hides what is under it), and branches. */
    private void build(Bolt out) {
        int trunk = 1 << BOLT_LEVELS;
        float[] xs = new float[trunk + 1];
        float[] zs = new float[trunk + 1];
        float[] ys = new float[trunk + 1];
        for (int i = 0; i <= trunk; i++) {
            ys[i] = BOLT_TOP + (BOLT_BOTTOM - BOLT_TOP) * i / trunk;
        }
        float spread = 24.0f;
        xs[0] = (float) (random.nextDouble() - 0.5) * 30.0f;
        zs[0] = (float) (random.nextDouble() - 0.5) * 30.0f;
        for (int step = trunk; step > 1; step >>= 1) {
            for (int i = step / 2; i < trunk; i += step) {
                xs[i] = (xs[i - step / 2] + xs[i + step / 2]) * 0.5f + (float) (random.nextDouble() - 0.5) * spread;
                zs[i] = (zs[i - step / 2] + zs[i + step / 2]) * 0.5f + (float) (random.nextDouble() - 0.5) * spread;
            }
            spread *= 0.52f;
        }
        int branches = 3;
        float[] segments = new float[(trunk + branches * 6) * 6];
        int n = 0;
        for (int i = 0; i < trunk; i++) {
            n = segment(segments, n, xs[i], ys[i], zs[i], xs[i + 1], ys[i + 1], zs[i + 1]);
        }
        for (int b = 0; b < branches; b++) {
            int from = 4 + random.nextInt(trunk - 12);
            float dx = (float) (random.nextDouble() - 0.5) * 9.0f;
            float dz = (float) (random.nextDouble() - 0.5) * 9.0f;
            float x = xs[from];
            float y = ys[from];
            float z = zs[from];
            for (int k = 0; k < 6; k++) {
                float nx = x + dx + (float) (random.nextDouble() - 0.5) * 5.0f;
                float ny = y - 4.5f;
                float nz = z + dz + (float) (random.nextDouble() - 0.5) * 5.0f;
                n = segment(segments, n, x, y, z, nx, ny, nz);
                x = nx;
                y = ny;
                z = nz;
            }
        }
        out.segments = segments;
        out.count = n / 6;
        // The trunk reaches the ground at index trunk * (130 / 170); shift it so that the foot is at (0, ground).
    }

    private static int segment(float[] to, int at, float x0, float y0, float z0, float x1, float y1, float z1) {
        to[at] = x0;
        to[at + 1] = y0;
        to[at + 2] = z0;
        to[at + 3] = x1;
        to[at + 4] = y1;
        to[at + 5] = z1;
        return at + 6;
    }
}
