package dev.kuruma.features.visuals;

/**
 * Strange Visuals' selectable shader themes, as its particles colour themselves by them: a primary
 * and an accent colour, a speed, and whether the colour pulses towards white.
 */
public enum StrangeShaderTheme {
    NEBULA(0xFF6C3BFF, 0xFFFF87E8, 0.92f, true),
    STARFIELD(0xFF2E68FF, 0xFFBFE6FF, 1.16f, true),
    COBWEB(0xFFEEE9FF, 0xFFA27BFF, 0.62f, true),
    PLASMA(0xFFFF7A42, 0xFFFFF17A, 1.22f, true),
    COSMOS(0xFF6A0DAD, 0xFFB45CFF, 1.00f, false),
    AURORA(0xFF2DE1C2, 0xFFB2FFF2, 0.82f, false),
    OCEAN(0xFF0E6BFF, 0xFF68F3FF, 0.68f, false),
    TOXIN(0xFF73FF2F, 0xFFE2FF74, 0.92f, false),
    THUNDER(0xFF436CFF, 0xFFE6F2FF, 1.28f, false),
    SUNSET(0xFFFF6B6B, 0xFFFFD36E, 0.76f, false),
    VOID(0xFF140A2A, 0xFF6A3DFF, 0.58f, false),
    SOLARIS(0xFFFFA100, 0xFFFFF0A6, 1.08f, false),
    FRACTAL(0xFF6D4CFF, 0xFFFF7CE8, 0.88f, false),
    MONSOON(0xFF2F68C7, 0xFFBCE8FF, 1.04f, false),
    BLOOM(0xFFFF74C6, 0xFFFFF4A8, 0.82f, false);

    private final int primary;
    private final int accent;
    private final float speed;
    private final boolean pulse;

    StrangeShaderTheme(int primary, int accent, float speed, boolean pulse) {
        this.primary = primary;
        this.accent = accent;
        this.speed = speed;
        this.pulse = pulse;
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
