package dev.kuruma.features.visuals;

import net.minecraft.util.Mth;

/**
 * Where the three glowing spheres of the orbiting-spheres cosmetic are at a moment (ADR-0300): standing
 * round the player, circling at the waist, winding up and down a column (two versions, the second with a
 * second set of three on the far side), or riding a wave over the head. Formulas and constants are the
 * reference's; the editor that moved each sphere on its own is one offset for all.
 */
final class OrbitSpheres {

    enum Mode { STATIC, ORBIT, SPIRAL, SPIRAL_V2, WAVES }

    enum Effect { NONE, TRAIL, FIRE_TRAIL }

    /** What a placement reads from the settings. */
    record Params(float radius, float height, float speed, float breathe, float spiralHeight, float waveAmp,
                  float waveFreq, float size, float side, float forward) {
    }

    static final float[] PHASE = {0.0f, 2.0943951f, 4.1887903f};
    private static final float[] STATIC_DEGREES = {180f, -90f, 360f};

    private OrbitSpheres() {
    }

    /** How many spheres the mode shows. */
    static int count(Mode mode) {
        return mode == Mode.SPIRAL_V2 ? 6 : 3;
    }

    /**
     * Puts sphere {@code index} (0 to 2; 3 to 5 for the second set of the second spiral) into {@code out}:
     * x, y, z in the world, then the brightness it is drawn with (0 to 1).
     *
     * @param seconds the clock of the animation
     * @param player the player's position and body yaw in degrees and height
     */
    static void place(Mode mode, int index, float seconds, double px, double py, double pz, float bodyYawDeg,
                      float playerHeight, Params p, double[] out) {
        int i = index % 3;
        float phase = PHASE[i];
        double bodyYaw = Math.toRadians(bodyYawDeg);
        double forwardX = -Math.sin(bodyYaw);
        double forwardZ = Math.cos(bodyYaw);
        double rightX = forwardZ;
        double rightZ = -forwardX;
        double baseY = py + playerHeight * 0.5 + p.height;
        double headY = py + playerHeight + p.height;
        float bob = Mth.clamp(p.size * 0.85f, 0.0f, 0.18f);
        float breathe = 1.0f + (float) (Math.sin(seconds * 2.1f + phase) * p.breathe);
        float radius = p.radius * breathe;
        double x;
        double y;
        double z;
        float brightness = 1.0f;
        switch (mode) {
            case ORBIT -> {
                float angle = seconds * p.speed + phase + (float) bodyYaw;
                x = px + Math.cos(angle) * radius;
                z = pz + Math.sin(angle) * radius;
                y = baseY + Math.sin(seconds * 2.8f + phase) * bob;
            }
            case SPIRAL -> {
                double top = headY + p.spiralHeight;
                double bottom = py + p.height - p.spiralHeight;
                double span = Math.max(0.001, top - bottom);
                float progress = frac(seconds * (0.18f * p.speed) + i * 0.33333334f);
                float angle = seconds * (2.10f * p.speed) + phase + (float) bodyYaw;
                x = px + Math.cos(angle) * radius;
                z = pz + Math.sin(angle) * radius;
                y = top - progress * span;
                brightness = spiralFade((float) ((y - bottom) / span));
            }
            case SPIRAL_V2 -> {
                double top = headY + p.spiralHeight;
                double bottom = py + p.height - p.spiralHeight;
                double span = Math.max(0.001, top - bottom);
                float progress = frac(seconds * (0.22f * p.speed) + i * 0.33333334f);
                float swing = radius * (0.80f + 0.20f * (float) Math.sin(seconds * 1.7f + phase));
                float angle = seconds * (2.65f * p.speed) + phase * 1.15f + (float) bodyYaw
                    + (index >= 3 ? (float) Math.PI : 0.0f);
                x = px + Math.cos(angle) * swing;
                z = pz + Math.sin(angle) * swing;
                y = top - progress * span + Math.sin(seconds * 1.35f + phase) * (span * 0.04);
                brightness = spiralFade((float) ((y - bottom) / span));
            }
            case WAVES -> {
                float angle = seconds * p.speed + phase + (float) bodyYaw;
                float wave = (float) Math.sin(angle * p.waveFreq + seconds * 1.20f);
                x = px + Math.cos(angle) * radius;
                z = pz + Math.sin(angle) * radius;
                y = headY + wave * p.waveAmp + Math.sin(seconds * 2.8f + phase) * bob;
            }
            default -> {
                double angle = Math.toRadians(bodyYawDeg + STATIC_DEGREES[i]);
                x = px + Math.cos(angle) * radius;
                z = pz + Math.sin(angle) * radius;
                y = baseY + Math.sin(seconds * 2.8f + phase) * bob;
            }
        }
        out[0] = x + rightX * p.side + forwardX * p.forward;
        out[1] = y;
        out[2] = z + rightZ * p.side + forwardZ * p.forward;
        out[3] = brightness;
    }

    /** The fade at the ends of a column: 0 at either end, 1 in the middle, smooth over 14% of it. */
    static float spiralFade(float along) {
        float p0 = Mth.clamp(along, 0.0f, 1.0f);
        float edge = 0.14f;
        float a = Math.min(Mth.clamp(p0 / edge, 0.0f, 1.0f), Mth.clamp((1.0f - p0) / edge, 0.0f, 1.0f));
        return a * a * (3.0f - 2.0f * a);
    }

    /** The colour of a node of a sphere: darker at the edge as seen from the camera, with a faint bright rim. */
    static int shade(float nx, float ny, float nz, double viewX, double viewY, double viewZ, int argb) {
        double dot = Mth.clamp(nx * viewX + ny * viewY + nz * viewZ, 0.0, 1.0);
        double rim = 1.0 - dot;
        double rim2 = rim * rim;
        double light = Math.min(1.0, 0.40 + 0.60 * dot + 0.22 * rim2 * rim2);
        int r = Mth.clamp((int) ((argb >> 16 & 0xFF) * light), 0, 255);
        int g = Mth.clamp((int) ((argb >> 8 & 0xFF) * light), 0, 255);
        int b = Mth.clamp((int) ((argb & 0xFF) * light), 0, 255);
        return (argb >>> 24) << 24 | r << 16 | g << 8 | b;
    }

    /** {@code argb} with its alpha multiplied by {@code factor}. */
    static int fade(int argb, float factor) {
        int alpha = Mth.clamp((int) ((argb >>> 24) * factor), 0, 255);
        return alpha << 24 | (argb & 0xFFFFFF);
    }

    private static float frac(float value) {
        return value - (float) Math.floor(value);
    }

    /** The trail's colour of the {@code k}-th of {@code n} points back, for the plain or the fiery trail (r, g, b, a in 0 to 1). */
    static void trailColor(int argb, int k, int n, float power, boolean fire, float[] out) {
        float t = n <= 1 ? 0.0f : k / (float) (n - 1);
        float fade = (1.0f - t) * (1.0f - t);
        float alpha = Mth.clamp((argb >>> 24) / 255.0f * (0.60f * fade) * power, 0.0f, 1.0f);
        float r = (argb >> 16 & 0xFF) / 255.0f;
        float g = (argb >> 8 & 0xFF) / 255.0f;
        float b = (argb & 0xFF) / 255.0f;
        if (fire) {
            float heat = Mth.clamp(0.22f + 0.78f * fade, 0.0f, 1.0f);
            r = r * (1.0f - heat) + heat;
            g = g * (1.0f - heat) + 0.78f * heat;
            b = b * (1.0f - heat) + 0.32f * heat;
            alpha = Mth.clamp(alpha * 1.18f, 0.0f, 1.0f);
        }
        out[0] = r;
        out[1] = g;
        out[2] = b;
        out[3] = alpha;
    }

    /** The size of a trail sprite {@code k} of {@code n} points back for spheres of {@code size}. */
    static float trailSize(float size, int k, int n) {
        float t = n <= 1 ? 0.0f : k / (float) (n - 1);
        float fade = (1.0f - t) * (1.0f - t);
        return size * 4.8f * (0.55f + 0.70f * fade);
    }
}
