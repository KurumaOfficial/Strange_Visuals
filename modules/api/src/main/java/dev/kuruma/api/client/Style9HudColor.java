package dev.kuruma.api.client;

/**
 * How style 9's HUD text takes its colour (ADR-0411, ADR-0435): the colour of its reference's "Fade" setting. A line is coloured by
 * the time and by how far down its element it stands, so the lines of one element run through the colours one after
 * another.
 *
 * <ul>
 *   <li>{@link Mode#NONE} - the one colour of {@link Style9Colors#hudText()};
 *   <li>{@link Mode#BREATHE} - a triangle swing between {@link #second()} (at the start) and it (in the middle) over
 *       two seconds, as in the reference;
 *   <li>{@link Mode#RAINBOW} - the hue turns round while the colour's saturation and brightness stay; the length of the
 *       turn (six seconds) is an assumption, the reference takes it from a setting it keeps out of reach;
 *   <li>{@link Mode#RAW} - the first {@link #amount()} of the player's own colours, one after the other, in steps of
 *       {@link #steps()} between two neighbours, a step every {@link #speed()} milliseconds; {@link #mix()} blends
 *       neighbours, otherwise a step takes the colour whole.
 * </ul>
 *
 * <p>Immutable and allocation-free to read: {@link #at} is a pure function of its arguments, so a frame that colours a
 * line builds nothing. The colours array is the creator's and is not copied; do not change it afterwards.
 */
public final class Style9HudColor {

    /** The kinds of colouring, in the order of the reference's setting. */
    public enum Mode {
        NONE, BREATHE, RAINBOW, RAW
    }

    /** The reference's HUD colours: one lavender, the second colour of the pulse, five white custom colours. */
    public static final Style9HudColor DEFAULT = new Style9HudColor(Mode.NONE, 0xFF69568F, 5, 50, 5, true,
        new int[] {-1, -1, -1, -1, -1, -1, -1, -1, -1});

    /** The longest list of own colours the setting offers. */
    public static final int MAX_COLORS = 9;
    private static final float BREATHE_MILLIS = 2000f;
    private static final float RAINBOW_MILLIS = 6000f;
    /** The reference's factor from a line's distance to its steps: ten over the text height plus two. */
    private static final float STEP_PER_UNIT = 10f / 14f;

    private final Mode mode;
    private final int second;
    private final int steps;
    private final int speed;
    private final int amount;
    private final boolean mix;
    private final int[] colors;

    /**
     * @param mode the kind of colouring
     * @param second the pulse's other colour (ARGB)
     * @param steps the reference's "FadeOffset" 1-30: how far apart in time the lines are, and in raw mode the number of
     *     steps between two colours
     * @param speed the reference's "FadeSpeed" 20-100: milliseconds of a raw step
     * @param amount how many of {@code colors} count, 2 to {@link #MAX_COLORS}
     * @param mix whether raw steps blend the two colours between them
     * @param colors the player's own colours (ARGB), {@link #MAX_COLORS} of them
     */
    public Style9HudColor(Mode mode, int second, int steps, int speed, int amount, boolean mix, int[] colors) {
        if (colors.length < MAX_COLORS) {
            throw new IllegalArgumentException("need " + MAX_COLORS + " colours, got " + colors.length);
        }
        this.mode = mode;
        this.second = second;
        this.steps = Math.max(1, steps);
        this.speed = Math.max(1, speed);
        this.amount = Math.max(2, Math.min(MAX_COLORS, amount));
        this.mix = mix;
        this.colors = colors;
    }

    public Mode mode() {
        return mode;
    }

    public int second() {
        return second;
    }

    public int steps() {
        return steps;
    }

    public int speed() {
        return speed;
    }

    public int amount() {
        return amount;
    }

    public boolean mix() {
        return mix;
    }

    /** The own colour {@code index} (0 to {@link #MAX_COLORS} - 1). */
    public int colorAt(int index) {
        return colors[index];
    }

    /** Whether the colour changes with the time, so that a frame colours each line anew. */
    public boolean moves() {
        return mode != Mode.NONE;
    }

    /** Equal when every setting is; the creator compares to keep a value across frames. */
    public boolean sameAs(Style9HudColor other) {
        if (mode != other.mode || second != other.second || steps != other.steps || speed != other.speed
            || amount != other.amount || mix != other.mix) {
            return false;
        }
        for (int i = 0; i < MAX_COLORS; i++) {
            if (colors[i] != other.colors[i]) {
                return false;
            }
        }
        return true;
    }

    /**
     * The colour of a line.
     *
     * @param base the colour of {@link Style9Colors#hudText()}, ARGB
     * @param nowMillis the time, in milliseconds
     * @param down how far below the top of its element the line is, in GUI units
     * @return ARGB, the alpha of the colour it comes from
     */
    public int at(int base, long nowMillis, float down) {
        return switch (mode) {
            case NONE -> base;
            case BREATHE -> {
                // The reference's pulse is a triangle over two seconds: the second colour at the start of the period,
                // the base colour in the middle (its two halves each scale the position by two), and a line lower down
                // is later by its distance times the steps, in milliseconds.
                double period = (nowMillis + (double) (down * STEP_PER_UNIT * steps)) % BREATHE_MILLIS;
                if (period < 0) {
                    period += BREATHE_MILLIS;
                }
                yield blend(base, second, (float) Math.abs(period / (BREATHE_MILLIS / 2) - 1.0));
            }
            case RAINBOW -> {
                // The reference adds five times that distance to the clock before it turns the hue.
                // The clock is cut to one turn in whole milliseconds first: a float holds the wall clock only to about
                // two minutes, which would freeze the hue.
                float turn = (nowMillis % (long) RAINBOW_MILLIS + down * STEP_PER_UNIT * steps * 5f) / RAINBOW_MILLIS;
                yield rainbow(base, turn - (float) Math.floor(turn));
            }
            case RAW -> raw(nowMillis, down);
        };
    }

    private int raw(long nowMillis, float down) {
        // The reference counts whole steps: the clock's steps wrap round the whole run of colours, a line's distance
        // is added to them, and the integer part of the step over the steps per colour picks the colour.
        long clock = nowMillis / speed % ((long) amount * steps);
        int step = (int) (clock + down / STEP_PER_UNIT);
        if (step < 0) {
            step = 0;
        }
        int index = step / steps;
        int from = colors[index % amount];
        if (!mix) {
            return from;
        }
        int to = colors[(index + 1) % amount];
        return blend(from, to, (step - index * steps) / (float) steps);
    }

    private static int blend(int from, int to, float amount) {
        int a = channel(from >>> 24, to >>> 24, amount);
        int r = channel(from >> 16 & 0xFF, to >> 16 & 0xFF, amount);
        int g = channel(from >> 8 & 0xFF, to >> 8 & 0xFF, amount);
        int b = channel(from & 0xFF, to & 0xFF, amount);
        return a << 24 | r << 16 | g << 8 | b;
    }

    private static int channel(int from, int to, float amount) {
        return Math.round(from + (to - from) * amount);
    }

    /** The colour with its hue turned to {@code hue} (0-1), keeping the saturation, brightness and alpha. */
    private static int rainbow(int base, float hue) {
        float r = (base >> 16 & 0xFF) / 255f;
        float g = (base >> 8 & 0xFF) / 255f;
        float b = (base & 0xFF) / 255f;
        float max = Math.max(r, Math.max(g, b));
        float min = Math.min(r, Math.min(g, b));
        float saturation = max == 0 ? 0 : (max - min) / max;
        float sector = hue * 6f;
        int i = (int) Math.floor(sector);
        float f = sector - i;
        float p = max * (1 - saturation);
        float q = max * (1 - saturation * f);
        float t = max * (1 - saturation * (1 - f));
        float outR;
        float outG;
        float outB;
        switch (i % 6) {
            case 0 -> { outR = max; outG = t; outB = p; }
            case 1 -> { outR = q; outG = max; outB = p; }
            case 2 -> { outR = p; outG = max; outB = t; }
            case 3 -> { outR = p; outG = q; outB = max; }
            case 4 -> { outR = t; outG = p; outB = max; }
            default -> { outR = max; outG = p; outB = q; }
        }
        return base & 0xFF000000 | Math.round(outR * 255) << 16 | Math.round(outG * 255) << 8 | Math.round(outB * 255);
    }
}
