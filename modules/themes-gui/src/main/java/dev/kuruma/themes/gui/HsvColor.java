package dev.kuruma.themes.gui;

/**
 * Mutable HSV state for the color picker.
 *
 * <p>The GUI setting stores a packed ARGB value, but an ARGB round-trip destroys the hue when
 * saturation or brightness reaches zero. Soup keeps HSV channels separately for exactly that
 * reason; this class provides the same behavior without adding a second persisted value. The
 * picker owns one instance and only re-reads ARGB when the value was changed externally.</p>
 *
 * <p>All channels are normalized to {@code [0, 1]}. Instances are client-thread confined.</p>
 */
final class HsvColor {
    private float hue;
    private float saturation;
    private float brightness;
    private float alpha = 1.0f;

    /**
     * Replaces all channels from a packed ARGB value.
     *
     * @param argb packed ARGB value
     */
    void setFromArgb(int argb) {
        int red = (argb >> 16) & 0xFF;
        int green = (argb >> 8) & 0xFF;
        int blue = argb & 0xFF;

        float redUnit = red / 255.0f;
        float greenUnit = green / 255.0f;
        float blueUnit = blue / 255.0f;
        float maximum = Math.max(redUnit, Math.max(greenUnit, blueUnit));
        float minimum = Math.min(redUnit, Math.min(greenUnit, blueUnit));
        float delta = maximum - minimum;

        brightness = maximum;
        saturation = maximum == 0.0f ? 0.0f : delta / maximum;

        if (delta == 0.0f) {
            hue = 0.0f;
        } else if (redUnit == maximum) {
            hue = ((greenUnit - blueUnit) / delta) / 6.0f;
        } else if (greenUnit == maximum) {
            hue = (2.0f + (blueUnit - redUnit) / delta) / 6.0f;
        } else {
            hue = (4.0f + (redUnit - greenUnit) / delta) / 6.0f;
        }
        if (hue < 0.0f) {
            hue += 1.0f;
        }
        alpha = ((argb >>> 24) & 0xFF) / 255.0f;
    }

    /**
     * Packs the current HSV state into an ARGB value.
     *
     * @return packed ARGB value
     */
    int toArgb() {
        return pack(hue, saturation, brightness, alpha);
    }

    /**
     * Packs arbitrary HSV channels into an ARGB value.
     *
     * @param hue        hue in {@code [0, 1)}
     * @param saturation saturation in {@code [0, 1]}
     * @param brightness brightness in {@code [0, 1]}
     * @param alpha      alpha in {@code [0, 1]}
     * @return packed ARGB value
     */
    static int pack(float hue, float saturation, float brightness, float alpha) {
        float normalizedHue = hue - (float) Math.floor(hue);
        float sector = normalizedHue * 6.0f;
        int wholeSector = (int) sector;
        float fraction = sector - wholeSector;
        float p = brightness * (1.0f - saturation);
        float q = brightness * (1.0f - saturation * fraction);
        float t = brightness * (1.0f - saturation * (1.0f - fraction));

        float red;
        float green;
        float blue;
        switch (wholeSector) {
            case 0 -> {
                red = brightness;
                green = t;
                blue = p;
            }
            case 1 -> {
                red = q;
                green = brightness;
                blue = p;
            }
            case 2 -> {
                red = p;
                green = brightness;
                blue = t;
            }
            case 3 -> {
                red = p;
                green = q;
                blue = brightness;
            }
            case 4 -> {
                red = t;
                green = p;
                blue = brightness;
            }
            default -> {
                red = brightness;
                green = p;
                blue = q;
            }
        }

        int packedAlpha = Math.round(alpha * 255.0f);
        int packedRed = Math.round(red * 255.0f);
        int packedGreen = Math.round(green * 255.0f);
        int packedBlue = Math.round(blue * 255.0f);
        return (packedAlpha << 24) | (packedRed << 16) | (packedGreen << 8) | packedBlue;
    }

    /**
     * Returns the hue channel.
     *
     * @return hue in {@code [0, 1)}
     */
    float hue() {
        return hue;
    }

    /**
     * Returns the saturation channel.
     *
     * @return saturation in {@code [0, 1]}
     */
    float saturation() {
        return saturation;
    }

    /**
     * Returns the brightness channel.
     *
     * @return brightness in {@code [0, 1]}
     */
    float brightness() {
        return brightness;
    }

    /**
     * Returns the alpha channel.
     *
     * @return alpha in {@code [0, 1]}
     */
    float alpha() {
        return alpha;
    }

    /**
     * Sets the hue channel.
     *
     * @param value hue in {@code [0, 1]}; values outside are wrapped or clamped
     */
    void hue(float value) {
        float wrapped = value - (float) Math.floor(value);
        hue = wrapped < 0.0f ? wrapped + 1.0f : wrapped;
    }

    /**
     * Sets saturation and brightness together.
     *
     * @param saturation saturation in {@code [0, 1]}
     * @param brightness brightness in {@code [0, 1]}
     */
    void saturationBrightness(float saturation, float brightness) {
        this.saturation = clamp01(saturation);
        this.brightness = clamp01(brightness);
    }

    /**
     * Sets the alpha channel.
     *
     * @param value alpha in {@code [0, 1]}
     */
    void alpha(float value) {
        alpha = clamp01(value);
    }

    /**
     * Returns an opaque hue color for the hue ruler.
     *
     * @param hue hue in {@code [0, 1]}
     * @return opaque ARGB color with saturation and brightness set to one
     */
    static int hueColor(float hue) {
        return pack(hue, 1.0f, 1.0f, 1.0f);
    }

    private static float clamp01(float value) {
        return Math.max(0.0f, Math.min(1.0f, value));
    }
}
