package dev.kuruma.api.anim;

/**
 * Strange Visuals' selectable shader themes, as its particles colour themselves by them: a primary
 * and an accent colour, a speed, and whether the colour pulses towards white. For the cosmos paint
 * (the render module's {@code Cosmos}) each also has its place in the reference's list of shader
 * fields and the reference's scales of star density, field intensity, edge glow, pattern, sparkle
 * and star mix.
 */
public enum StrangeShaderTheme {
    NEBULA(0xFF6C3BFF, 0xFFFF87E8, 0.92f, true, 23, 0.92f, 1.08f, 1.04f, 1.18f, 0.72f, 0.22f),
    STARFIELD(0xFF2E68FF, 0xFFBFE6FF, 1.16f, true, 24, 1.18f, 1.22f, 1.06f, 1.10f, 1.28f, 0.96f),
    COBWEB(0xFFEEE9FF, 0xFFA27BFF, 0.62f, true, 25, 0.34f, 1.02f, 1.16f, 1.68f, 0.10f, 0.02f),
    PLASMA(0xFFFF7A42, 0xFFFFF17A, 1.22f, true, 26, 0.82f, 1.28f, 1.08f, 1.08f, 0.92f, 0.34f),
    COSMOS(0xFF6A0DAD, 0xFFB45CFF, 1.00f, false, 0, 1.00f, 1.00f, 1.00f, 1.00f, 1.00f, 1.00f),
    AURORA(0xFF2DE1C2, 0xFFB2FFF2, 0.82f, false, 1, 0.75f, 1.18f, 1.08f, 0.80f, 0.60f, 0.28f),
    OCEAN(0xFF0E6BFF, 0xFF68F3FF, 0.68f, false, 3, 0.92f, 1.02f, 0.86f, 0.96f, 0.72f, 0.16f),
    TOXIN(0xFF73FF2F, 0xFFE2FF74, 0.92f, false, 5, 0.82f, 1.16f, 1.02f, 1.14f, 0.56f, 0.08f),
    THUNDER(0xFF436CFF, 0xFFE6F2FF, 1.28f, false, 6, 1.12f, 0.96f, 1.34f, 1.42f, 1.06f, 0.18f),
    SUNSET(0xFFFF6B6B, 0xFFFFD36E, 0.76f, false, 8, 0.62f, 1.20f, 0.92f, 0.86f, 0.46f, 0.06f),
    VOID(0xFF140A2A, 0xFF6A3DFF, 0.58f, false, 11, 0.48f, 1.34f, 1.12f, 0.92f, 0.28f, 0.42f),
    SOLARIS(0xFFFFA100, 0xFFFFF0A6, 1.08f, false, 15, 0.34f, 1.34f, 1.02f, 1.54f, 0.18f, 0.05f),
    FRACTAL(0xFF6D4CFF, 0xFFFF7CE8, 0.88f, false, 16, 0.78f, 1.30f, 1.10f, 1.68f, 0.74f, 0.18f),
    MONSOON(0xFF2F68C7, 0xFFBCE8FF, 1.04f, false, 21, 0.46f, 1.12f, 1.18f, 1.18f, 0.24f, 0.12f),
    BLOOM(0xFFFF74C6, 0xFFFFF4A8, 0.82f, false, 22, 0.58f, 1.14f, 0.90f, 1.34f, 0.42f, 0.10f);

    private final int primary;
    private final int accent;
    private final float speed;
    private final boolean pulse;
    private final int index;
    private final float density;
    private final float intensity;
    private final float edge;
    private final float pattern;
    private final float sparkle;
    private final float starMix;

    StrangeShaderTheme(int primary, int accent, float speed, boolean pulse, int index, float density, float intensity,
                       float edge, float pattern, float sparkle, float starMix) {
        this.primary = primary;
        this.accent = accent;
        this.speed = speed;
        this.pulse = pulse;
        this.index = index;
        this.density = density;
        this.intensity = intensity;
        this.edge = edge;
        this.pattern = pattern;
        this.sparkle = sparkle;
        this.starMix = starMix;
    }

    public int primary() {
        return primary;
    }

    public int accent() {
        return accent;
    }

    public float speed() {
        return speed;
    }

    public boolean pulse() {
        return pulse;
    }

    /** Its place in the reference's list of shader fields. */
    public int index() {
        return index;
    }

    public float density() {
        return density;
    }

    public float intensity() {
        return intensity;
    }

    public float edge() {
        return edge;
    }

    public float pattern() {
        return pattern;
    }

    public float sparkle() {
        return sparkle;
    }

    public float starMix() {
        return starMix;
    }

    /** The reference's colour mix: every channel, alpha too, truncated. */
    public static int mixColors(int first, int second, float amount) {
        return mix(first, second, amount);
    }

    /**
     * The theme's colour at {@code phase}, as the reference's animated primary colour. The clock
     * is the reference's: seconds as a {@code float}, which at today's epoch moves in steps of 128 s,
     * so the colour changes with the phase, not with time.
     */
    public int color(long nowMillis, double phase) {
        float time = (float) (nowMillis / 1000.0);
        float wave = 0.5f + 0.5f * (float) Math.sin(time * (0.9f + speed * 0.35f) + phase);
        int mixed = mix(primary, accent, wave);
        if (pulse) {
            float beat = 0.5f + 0.5f * (float) Math.sin(time * 2.4f + phase * 1.37f);
            mixed = mix(mixed, 0xFFFFFFFF, 0.12f + 0.18f * beat);
        }
        return mixed;
    }

    private static int mix(int first, int second, float amount) {
        float t = Math.max(0, Math.min(1, amount));
        int a = (int) ((first >>> 24) + ((second >>> 24) - (first >>> 24)) * t);
        int r = (int) ((first >> 16 & 0xFF) + ((second >> 16 & 0xFF) - (first >> 16 & 0xFF)) * t);
        int g = (int) ((first >> 8 & 0xFF) + ((second >> 8 & 0xFF) - (first >> 8 & 0xFF)) * t);
        int b = (int) ((first & 0xFF) + ((second & 0xFF) - (first & 0xFF)) * t);
        return a << 24 | r << 16 | g << 8 | b;
    }
}
