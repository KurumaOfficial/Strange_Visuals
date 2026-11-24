package dev.kuruma.api.client;

import java.util.Arrays;

/**
 * The panel look of the style 4 style: the colours and gradient its rounded panels are shaded with.
 *
 * <p>A panel is filled with a radial gradient of four colours and lit by a border whose four colours
 * run from its top edge downwards; the small light controls (a switch's knob, a slider's fill) have
 * a gradient of four colours of their own. Colours are kept as floats, red, green, blue and alpha
 * from 0 to 1, because a change of theme blends them over a few seconds and the steps between are
 * not whole 8-bit values. The gradient is placed by its centre (fractions of the panel, y from the
 * top), its scale (fractions of the panel's longer side) and its radius.
 *
 * <p>In the LiquidGlass look ({@link #liquidGlass()}) panels are glass instead: the screen behind
 * them refracted towards the edges with the {@linkplain #fresnel() fresnel power} and lit by the
 * {@linkplain #brightness() brightness}; the colours and gradient then go unused.
 *
 * <p>Instances are immutable; {@link #STANDARD} is the default.
 */
public final class PanelTheme {

    /** Fill colours, first to fourth. */
    public static final int FILL = 0;
    /** Border colours, top to bottom. */
    public static final int BORDER = 4;
    /** Colours of the light controls. */
    public static final int KNOB = 8;
    /** Number of colour slots. */
    public static final int SLOTS = 12;

    /** The style 4 style's own theme ("Стандарт"). */
    public static final PanelTheme STANDARD = new PanelTheme(rgba(
        0xFF2B2E32, 0xFF191A1D, 0xFF0F0F11, 0xFF040404,
        0xFF484C53, 0xFF262626, 0x00101010, 0x00000000,
        0xFF1F1F1F, 0xFF181818, 0xFF1F1F1F, 0xFF1C1C1C),
        1.0f, 0.0f, 0.7f, -0.4f, 1.9f, 1.0f, true);

    private final float[] colors;
    private final float centerX;
    private final float centerY;
    private final float scaleX;
    private final float scaleY;
    private final float radius;
    private final float noise;
    private final boolean textShadow;
    private final boolean liquidGlass;
    private final float fresnel;
    private final float brightness;

    /** The LiquidGlass look's defaults: the reference's fresnel power and brightness. */
    public static final float FRESNEL = 4.5f;
    public static final float BRIGHTNESS = 0.8f;

    /**
     * A shaded theme (not glass).
     *
     * @param colors {@link #SLOTS} colours of four floats each, in slot order
     */
    public PanelTheme(float[] colors, float centerX, float centerY, float scaleX, float scaleY,
        float radius, float noise, boolean textShadow) {
        this(colors, centerX, centerY, scaleX, scaleY, radius, noise, textShadow, false, FRESNEL, BRIGHTNESS);
    }

    /**
     * @param colors {@link #SLOTS} colours of four floats each, in slot order
     * @param liquidGlass whether panels are glass
     */
    public PanelTheme(float[] colors, float centerX, float centerY, float scaleX, float scaleY,
        float radius, float noise, boolean textShadow, boolean liquidGlass, float fresnel, float brightness) {
        if (colors.length != SLOTS * 4) {
            throw new IllegalArgumentException("A panel theme has " + SLOTS * 4 + " colour components");
        }
        this.colors = colors.clone();
        this.centerX = centerX;
        this.centerY = centerY;
        this.scaleX = scaleX;
        this.scaleY = scaleY;
        this.radius = radius;
        this.noise = noise;
        this.textShadow = textShadow;
        this.liquidGlass = liquidGlass;
        this.fresnel = fresnel;
        this.brightness = brightness;
    }

    /** Colour components of ARGB colours, four floats each. */
    public static float[] rgba(int... argb) {
        float[] out = new float[argb.length * 4];
        for (int i = 0; i < argb.length; i++) {
            out[i * 4] = (argb[i] >>> 16 & 0xFF) / 255.0f;
            out[i * 4 + 1] = (argb[i] >>> 8 & 0xFF) / 255.0f;
            out[i * 4 + 2] = (argb[i] & 0xFF) / 255.0f;
            out[i * 4 + 3] = (argb[i] >>> 24) / 255.0f;
        }
        return out;
    }

    /** One component (0 red, 1 green, 2 blue, 3 alpha) of the colour in {@code slot}. */
    public float color(int slot, int channel) {
        return colors[slot * 4 + channel];
    }

    /** All colour components, a copy. */
    public float[] colors() {
        return colors.clone();
    }

    public float centerX() {
        return centerX;
    }

    public float centerY() {
        return centerY;
    }

    public float scaleX() {
        return scaleX;
    }

    public float scaleY() {
        return scaleY;
    }

    public float radius() {
        return radius;
    }

    /** Strength of the dark grain over panels. */
    public float noise() {
        return noise;
    }

    /** Whether text casts its soft shadow. */
    public boolean textShadow() {
        return textShadow;
    }

    /** Whether panels are the LiquidGlass look. */
    public boolean liquidGlass() {
        return liquidGlass;
    }

    /** How sharply the glass refracts towards its edges: the power of its fresnel term. */
    public float fresnel() {
        return fresnel;
    }

    /** How bright the glass shows the screen behind it. */
    public float brightness() {
        return brightness;
    }

    @Override
    public boolean equals(Object other) {
        return other instanceof PanelTheme theme && Arrays.equals(colors, theme.colors)
            && centerX == theme.centerX && centerY == theme.centerY && scaleX == theme.scaleX
            && scaleY == theme.scaleY && radius == theme.radius && noise == theme.noise
            && textShadow == theme.textShadow && liquidGlass == theme.liquidGlass
            && fresnel == theme.fresnel && brightness == theme.brightness;
    }

    @Override
    public int hashCode() {
        return Arrays.hashCode(colors) * 31 + Float.hashCode(centerX + centerY + scaleX + scaleY + radius + noise);
    }
}
